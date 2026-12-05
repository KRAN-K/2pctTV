/*
 * ClipBox: a small cheerio-compatible layer on the WebView's own HTML parser (DOMParser), for
 * external plugins in Nuvio's format, which call require('cheerio-without-node-native').
 * Covers what those plugins use: load, $(selector|node|html), find, attr, text, html, each, map, get,
 * toArray, first, last, eq, next, prev, nextAll, prevAll, parent, parents, closest, children,
 * siblings, filter, not, is, has, slice, hasClass, val, data, contents, length, and the jQuery
 * extension :contains(text).
 */
(function (root) {
  'use strict';

  function splitTop(sel) {
    var out = [], depth = 0, quote = null, cur = '';
    for (var i = 0; i < sel.length; i++) {
      var c = sel[i];
      if (quote) { cur += c; if (c === quote) quote = null; continue; }
      if (c === '"' || c === "'") { quote = c; cur += c; continue; }
      if (c === '(') depth++;
      if (c === ')') depth--;
      if (c === ',' && depth === 0) { out.push(cur); cur = ''; continue; }
      cur += c;
    }
    if (cur.trim()) out.push(cur);
    return out.map(function (s) { return s.trim(); });
  }

  function uniq(list) {
    var seen = [], out = [];
    for (var i = 0; i < list.length; i++) if (seen.indexOf(list[i]) < 0) { seen.push(list[i]); out.push(list[i]); }
    return out;
  }

  function qsaOne(ctx, sel) {
    var m = /^(.*?):contains\((["']?)(.*?)\2\)(.*)$/.exec(sel);
    if (!m) {
      try { return Array.prototype.slice.call(ctx.querySelectorAll(sel)); } catch (e) { return []; }
    }
    var before = m[1].trim(), text = m[3], after = m[4];
    if (!before || /[\s>+~]$/.test(before)) before += '*';
    var hits = qsaOne(ctx, before).filter(function (el) { return (el.textContent || '').indexOf(text) >= 0; });
    if (!after.trim()) return hits;
    var out = [];
    hits.forEach(function (el) {
      var rest = after.replace(/^\s*>\s*/, ':scope > ');
      out = out.concat(qsaOne(el, rest.trim()));
    });
    return out;
  }

  function qsa(ctxs, sel) {
    var out = [];
    splitTop(sel).forEach(function (part) { ctxs.forEach(function (c) { out = out.concat(qsaOne(c, part)); }); });
    return uniq(out);
  }

  function matches(el, sel) {
    if (!el || el.nodeType !== 1) return false;
    return splitTop(sel).some(function (part) {
      if (part.indexOf(':contains(') < 0) { try { return el.matches(part); } catch (e) { return false; } }
      var doc = el.ownerDocument || el;
      return qsaOne(doc, part).indexOf(el) >= 0;
    });
  }

  function W(els, $) {
    els = (els || []).filter(function (x) { return x != null; });
    this.length = els.length;
    for (var i = 0; i < els.length; i++) this[i] = els[i];
    this._els = els;
    this._$ = $;
  }
  var P = W.prototype;
  function wrap(self, els) { return new W(els, self._$); }
  function elementsOnly(list) { return list.filter(function (n) { return n && n.nodeType === 1; }); }

  P.toArray = function () { return this._els.slice(); };
  P.get = function (i) { return i === undefined ? this._els.slice() : this._els[i < 0 ? this._els.length + i : i]; };
  P.eq = function (i) { var e = this.get(i); return wrap(this, e ? [e] : []); };
  P.first = function () { return this.eq(0); };
  P.last = function () { return this.eq(-1); };
  P.slice = function (a, b) { return wrap(this, this._els.slice(a, b)); };
  P.each = function (fn) {
    for (var i = 0; i < this._els.length; i++) if (fn.call(this._els[i], i, this._els[i]) === false) break;
    return this;
  };
  P.map = function (fn) {
    var out = [];
    for (var i = 0; i < this._els.length; i++) {
      var r = fn.call(this._els[i], i, this._els[i]);
      if (r == null) continue;
      if (Array.isArray(r)) out = out.concat(r); else out.push(r);
    }
    return wrap(this, out);
  };
  P.find = function (sel) {
    if (sel instanceof W) { var mine = this._els; return wrap(this, sel._els.filter(function (n) { return mine.some(function (m) { return m !== n && m.contains(n); }); })); }
    return wrap(this, qsa(this._els, String(sel)));
  };
  P.filter = function (f) {
    if (typeof f === 'function') return wrap(this, this._els.filter(function (el, i) { return f.call(el, i, el); }));
    if (f instanceof W) return wrap(this, this._els.filter(function (el) { return f._els.indexOf(el) >= 0; }));
    return wrap(this, this._els.filter(function (el) { return matches(el, String(f)); }));
  };
  P.not = function (f) {
    var keep = this.filter(f)._els;
    return wrap(this, this._els.filter(function (el) { return keep.indexOf(el) < 0; }));
  };
  P.is = function (f) { return this.filter(f).length > 0; };
  P.has = function (sel) { return wrap(this, this._els.filter(function (el) { return qsa([el], String(sel)).length > 0; })); };
  P.attr = function (name, val) {
    if (val !== undefined) { this._els.forEach(function (el) { if (el.setAttribute) el.setAttribute(name, val); }); return this; }
    if (name === undefined) {
      var el0 = this._els[0], o = {};
      if (el0 && el0.attributes) for (var i = 0; i < el0.attributes.length; i++) o[el0.attributes[i].name] = el0.attributes[i].value;
      return o;
    }
    var el = this._els[0];
    if (!el || !el.getAttribute) return undefined;
    var v = el.getAttribute(name);
    return v === null ? undefined : v;
  };
  P.data = function (name) { return this.attr('data-' + name); };
  P.val = function () { var el = this._els[0]; return el ? (el.value !== undefined ? el.value : this.attr('value')) : undefined; };
  P.hasClass = function (c) { return this._els.some(function (el) { return el.classList && el.classList.contains(c); }); };
  P.text = function () { return this._els.map(function (el) { return el.textContent || ''; }).join(''); };
  P.html = function () {
    var el = this._els[0];
    if (!el) return null;
    if (el.nodeType === 9) return el.documentElement ? el.documentElement.outerHTML : '';
    return el.innerHTML !== undefined ? el.innerHTML : (el.textContent || '');
  };
  P.outerHtml = function () { var el = this._els[0]; return el ? el.outerHTML : null; };
  function rel(self, step, sel, all) {
    var out = [];
    self._els.forEach(function (el) {
      var n = el[step];
      while (n) {
        if (n.nodeType === 1 && (!sel || matches(n, sel))) { out.push(n); if (!all) break; }
        else if (!all && !sel) break;
        n = n[step];
      }
    });
    return wrap(self, uniq(out));
  }
  P.next = function (sel) {
    var out = [];
    this._els.forEach(function (el) { var n = el.nextElementSibling; if (n && (!sel || matches(n, sel))) out.push(n); });
    return wrap(this, out);
  };
  P.prev = function (sel) {
    var out = [];
    this._els.forEach(function (el) { var n = el.previousElementSibling; if (n && (!sel || matches(n, sel))) out.push(n); });
    return wrap(this, out);
  };
  P.nextAll = function (sel) { return rel(this, 'nextElementSibling', sel, true); };
  P.prevAll = function (sel) { return rel(this, 'previousElementSibling', sel, true); };
  P.parent = function (sel) {
    var out = [];
    this._els.forEach(function (el) { var p = el.parentElement; if (p && (!sel || matches(p, sel))) out.push(p); });
    return wrap(this, uniq(out));
  };
  P.parents = function (sel) { return rel(this, 'parentElement', sel, true); };
  P.closest = function (sel) {
    var out = [];
    this._els.forEach(function (el) { var c = el.closest ? el.closest(sel) : null; if (c) out.push(c); });
    return wrap(this, uniq(out));
  };
  P.children = function (sel) {
    var out = [];
    this._els.forEach(function (el) { out = out.concat(elementsOnly(Array.prototype.slice.call(el.children || []))); });
    return wrap(this, sel ? out.filter(function (c) { return matches(c, sel); }) : out);
  };
  P.siblings = function (sel) {
    var out = [];
    this._els.forEach(function (el) {
      var p = el.parentElement;
      if (!p) return;
      Array.prototype.forEach.call(p.children, function (c) { if (c !== el && (!sel || matches(c, sel))) out.push(c); });
    });
    return wrap(this, uniq(out));
  };
  P.contents = function () {
    var out = [];
    this._els.forEach(function (el) { out = out.concat(Array.prototype.slice.call(el.childNodes || [])); });
    return wrap(this, out);
  };
  P.index = function () { var el = this._els[0]; if (!el || !el.parentElement) return -1; return Array.prototype.indexOf.call(el.parentElement.children, el); };

  function load(html) {
    var doc = new DOMParser().parseFromString(String(html == null ? '' : html), 'text/html');
    var $ = function (sel, ctx) {
      if (sel instanceof W) return sel;
      if (sel == null) return new W([], $);
      if (typeof sel === 'string') {
        var t = sel.trim();
        if (t.charAt(0) === '<') {
          var frag = new DOMParser().parseFromString(t, 'text/html');
          return new W(Array.prototype.slice.call(frag.body.children), $);
        }
        var ctxs = ctx ? (ctx instanceof W ? ctx._els : (ctx.nodeType ? [ctx] : $(ctx)._els)) : [doc];
        return new W(qsa(ctxs, t), $);
      }
      if (sel.nodeType) return new W([sel], $);
      if (Array.isArray(sel)) return new W(sel, $);
      return new W([], $);
    };
    $.root = function () { return new W([doc], $); };
    $.html = function (x) { return x ? $(x).outerHtml() : doc.documentElement.outerHTML; };
    $.text = function (x) { return x ? $(x).text() : (doc.body ? doc.body.textContent : ''); };
    return $;
  }

  var api = { load: load };
  api['default'] = api;
  root.__cbCheerio = api;
})(this);
