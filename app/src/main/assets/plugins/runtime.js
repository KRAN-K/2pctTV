/*
 * ClipBox: the host for external plugins (Nuvio's format), inside a hidden, locked-down WebView
 * (plugins/PluginRuntime.kt). The page itself can load nothing from the network; a plugin's only way
 * out is fetch(), which goes through the app (CBNative.fetch) with its own limits. It cannot reach
 * the app, its files, its accounts or the ClipBox plugin.
 */
(function () {
  'use strict';
  var pending = {}, seq = 0;

  function Headers(obj) {
    var map = {};
    if (obj) Object.keys(obj).forEach(function (k) { map[k.toLowerCase()] = String(obj[k]); });
    this.get = function (k) { var v = map[String(k).toLowerCase()]; return v === undefined ? null : v; };
    this.has = function (k) { return String(k).toLowerCase() in map; };
    this.forEach = function (fn) { Object.keys(map).forEach(function (k) { fn(map[k], k); }); };
    this.entries = function () { return Object.keys(map).map(function (k) { return [k, map[k]]; })[Symbol.iterator](); };
    this.raw = function () { return map; };
  }

  function Response(r) {
    var body = r.body || '';
    this.status = r.status; this.statusText = r.statusText || '';
    this.ok = r.status >= 200 && r.status < 300;
    this.url = r.url; this.redirected = !!r.redirected;
    this.headers = new Headers(r.headers);
    this.text = function () { return Promise.resolve(body); };
    this.json = function () { try { return Promise.resolve(JSON.parse(body)); } catch (e) { return Promise.reject(e); } };
    this.arrayBuffer = function () {
      var b = new Uint8Array(body.length);
      for (var i = 0; i < body.length; i++) b[i] = body.charCodeAt(i) & 255;
      return Promise.resolve(b.buffer);
    };
    this.clone = function () { return new Response(r); };
  }

  function cbFetch(input, init) {
    init = init || {};
    var url = typeof input === 'string' ? input : (input && input.url) || String(input);
    var headers = {};
    var h = init.headers;
    if (h) {
      if (typeof h.forEach === 'function' && !(h instanceof Array)) h.forEach(function (v, k) { headers[k] = v; });
      else if (h instanceof Array) h.forEach(function (p) { headers[p[0]] = p[1]; });
      else Object.keys(h).forEach(function (k) { headers[k] = h[k]; });
    }
    var body = init.body;
    if (body != null && typeof body !== 'string') {
      if (body instanceof URLSearchParams) { body = body.toString(); if (!headers['Content-Type']) headers['Content-Type'] = 'application/x-www-form-urlencoded'; }
      else body = JSON.stringify(body);
    }
    var id = 'f' + (++seq);
    return new Promise(function (resolve, reject) {
      pending[id] = { resolve: resolve, reject: reject };
      CBNative.fetch(id, url, JSON.stringify({ method: init.method || 'GET', headers: headers, body: body == null ? null : body,
        redirect: init.redirect || 'follow' }));
    });
  }

  window.__cbFetchDone = function (id, json) {
    var p = pending[id]; if (!p) return; delete pending[id];
    var r = JSON.parse(json);
    if (r.error) p.reject(new TypeError(r.error)); else p.resolve(new Response(r));
  };

  window.fetch = cbFetch;

  function requireLib(name) {
    if (name === 'cheerio-without-node-native' || name === 'cheerio' || name === 'react-native-cheerio') return window.__cbCheerio;
    if (name === 'crypto-js') return window.CryptoJS;
    throw new Error('ClipBox plugins: module "' + name + '" is not available');
  }

  var compiled = {};

  /* Compile a plugin once: its own module, exports and global, so plugins cannot see each other. */
  function compile(id, code) {
    if (compiled[id]) return compiled[id];
    var scope = { SCRAPER_SETTINGS: {} };
    scope.fetch = cbFetch; scope.console = console; scope.setTimeout = setTimeout; scope.clearTimeout = clearTimeout;
    scope.atob = atob.bind(window); scope.btoa = btoa.bind(window);
    scope.URL = URL; scope.URLSearchParams = URLSearchParams; scope.TextDecoder = TextDecoder; scope.TextEncoder = TextEncoder;
    scope.Promise = Promise; scope.JSON = JSON; scope.Math = Math; scope.Date = Date;
    var module = { exports: {} };
    var fn = new Function('module', 'exports', 'require', 'global', 'globalThis', 'window', 'self', 'fetch', 'CBNative', code +
      "\n;if (typeof getStreams === 'function' && !module.exports.getStreams) module.exports.getStreams = getStreams;\nreturn module;");
    var m = fn(module, module.exports, requireLib, scope, scope, scope, scope, cbFetch, undefined);
    var getStreams = (m && m.exports && m.exports.getStreams) || scope.getStreams;
    if (typeof getStreams !== 'function') throw new Error('no getStreams');
    compiled[id] = { getStreams: getStreams, scope: scope };
    return compiled[id];
  }

  /* Run one plugin for one title; the answer goes back through CBNative.done(callId, json). */
  window.__cbRun = function (callId, id, code, tmdbId, mediaType, season, episode, settingsJson, timeoutMs) {
    var finished = false;
    function done(obj) { if (finished) return; finished = true; CBNative.done(callId, JSON.stringify(obj)); }
    setTimeout(function () { done({ error: 'timeout' }); }, timeoutMs);
    try {
      var p = compile(id, code);
      try { p.scope.SCRAPER_SETTINGS = JSON.parse(settingsJson || '{}'); } catch (e) { p.scope.SCRAPER_SETTINGS = {}; }
      Promise.resolve(p.getStreams(String(tmdbId), mediaType, season, episode))
        .then(function (list) { done({ streams: Array.isArray(list) ? list : [] }); })
        .catch(function (e) { done({ error: String(e && e.message || e).slice(0, 200) }); });
    } catch (e) {
      done({ error: String(e && e.message || e).slice(0, 200) });
    }
  };

  window.__cbForget = function (id) { delete compiled[id]; };
})();
