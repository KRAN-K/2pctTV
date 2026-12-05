package defpackage;

import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.adapters.AppAdapter;
import com.streamflixreborn.streamflix.models.Episode;
import com.streamflixreborn.streamflix.models.Movie;
import com.streamflixreborn.streamflix.models.Season;
import com.streamflixreborn.streamflix.models.TvShow;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.providers.HostGated;
import com.streamflixreborn.streamflix.providers.Provider;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class zd3 {
    public static volatile int g;
    public static final zd3 a = new zd3();
    public static final f74 b = di5.e(id3.R);
    public static final ConcurrentHashMap c = new ConcurrentHashMap();
    public static final nj0 d = e86.a(y76.c(new l44(), jw0.b).J(new yd3(df6.W)));
    public static final ConcurrentHashMap e = new ConcurrentHashMap();
    public static final ConcurrentHashMap f = new ConcurrentHashMap();
    public static final Set h = cu3.i("the", "a", "an", TranslateLanguage.GREEK, "la", "los", "las", "lo", "le", "les", "l", "il", "i", "gli", "der", "die", "das", "den", TranslateLanguage.GERMAN, "het", "een", "un", "una", "une", "o", "os", "as", "um", "uma");
    public static final mi3 i = new mi3("(?i)\\bS(\\d{1,2})\\s*E(\\d{1,3})\\b");

    /* JADX WARN: Code duplicated, block: B:103:0x0184  */
    /* JADX WARN: Code duplicated, block: B:105:0x018a  */
    /* JADX WARN: Code duplicated, block: B:106:0x0194  */
    /* JADX WARN: Code duplicated, block: B:108:0x0197  */
    /* JADX WARN: Code duplicated, block: B:109:0x019c  */
    /* JADX WARN: Code duplicated, block: B:115:0x01b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:117:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:119:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:120:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:124:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:134:0x0205  */
    /* JADX WARN: Code duplicated, block: B:173:0x01eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x01e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00de  */
    /* JADX WARN: Code duplicated, block: B:69:0x0119  */
    /* JADX WARN: Code duplicated, block: B:73:0x0121  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:99:0x017c  */
    public static final Serializable a(Provider provider, Object obj, String str, boolean z, Integer num, Integer num2, sj0 sj0Var) {
        jd3 jd3Var;
        Integer num3;
        Integer num4;
        Object tvShow;
        Movie movie;
        Object movie2;
        Throwable th;
        Object objA;
        Movie movie3;
        Calendar released;
        Integer num5;
        Integer numK;
        Calendar released2;
        String strValueOf;
        Object objA2;
        TvShow tvShow2;
        Calendar released3;
        Integer num6;
        Integer numK2;
        int iIntValue;
        int iIntValue2;
        Iterator<T> it;
        Object next;
        Season season;
        int i2;
        Season season2;
        TvShow tvShow3;
        Object episodesBySeason;
        Object objA3;
        Object next2;
        Provider provider2 = provider;
        String str2 = str;
        zd3 zd3Var = a;
        if (sj0Var instanceof jd3) {
            jd3Var = (jd3) sj0Var;
            int i3 = jd3Var.Y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                jd3Var.Y = i3 - Integer.MIN_VALUE;
            } else {
                jd3Var = new jd3(sj0Var);
            }
        } else {
            jd3Var = new jd3(sj0Var);
        }
        Object obj2 = jd3Var.X;
        tk0 tk0Var = tk0.R;
        int i4 = jd3Var.Y;
        if (i4 == 0) {
            o56.d(obj2);
            if (z) {
                TvShow tvShow4 = obj instanceof TvShow ? (TvShow) obj : null;
                if (tvShow4 != null) {
                    try {
                        String id = tvShow4.getId();
                        jd3Var.R = zd3Var;
                        jd3Var.S = provider2;
                        jd3Var.T = str2;
                        num3 = num;
                        try {
                            jd3Var.U = num3;
                            num4 = num2;
                            try {
                                jd3Var.V = num4;
                                jd3Var.Y = 2;
                                tvShow = provider2.getTvShow(id, jd3Var);
                                if (tvShow == tk0Var) {
                                    return tk0Var;
                                }
                                objA2 = (TvShow) tvShow;
                            } catch (Throwable th2) {
                                th = th2;
                                objA2 = o56.a(th);
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            num4 = num2;
                            objA2 = o56.a(th);
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        num3 = num;
                    }
                    if (objA2 instanceof dm3) {
                        objA2 = null;
                    }
                    tvShow2 = (TvShow) objA2;
                    if (tvShow2 != null) {
                        released3 = tvShow2.getReleased();
                        if (released3 != null) {
                            num6 = new Integer(released3.get(1));
                        } else {
                            num6 = null;
                        }
                        if (str2 != null) {
                            numK2 = j24.k(str2);
                        } else {
                            numK2 = null;
                        }
                        if (numK2 != null) {
                            if (num3 != null) {
                                iIntValue = num3.intValue();
                            } else {
                                iIntValue = 1;
                            }
                            if (num4 != null) {
                                iIntValue2 = num4.intValue();
                            } else {
                                iIntValue2 = 1;
                            }
                            it = tvShow2.getSeasons().iterator();
                            do {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                            } while (((Season) next).getNumber() != iIntValue);
                            season = (Season) next;
                            if (season != null) {
                                String id2 = season.getId();
                                jd3Var.R = tvShow2;
                                jd3Var.S = season;
                                jd3Var.T = null;
                                jd3Var.U = null;
                                jd3Var.V = null;
                                jd3Var.W = iIntValue2;
                                jd3Var.Y = 3;
                                episodesBySeason = provider2.getEpisodesBySeason(id2, jd3Var);
                                if (episodesBySeason == tk0Var) {
                                    return tk0Var;
                                }
                                i2 = iIntValue2;
                                season2 = season;
                                tvShow3 = tvShow2;
                                obj2 = episodesBySeason;
                                objA3 = (List) obj2;
                            }
                        } else {
                            if (num3 != null) {
                                iIntValue = num3.intValue();
                            } else {
                                iIntValue = 1;
                            }
                            if (num4 != null) {
                                iIntValue2 = num4.intValue();
                            } else {
                                iIntValue2 = 1;
                            }
                            it = tvShow2.getSeasons().iterator();
                            do {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                            } while (((Season) next).getNumber() != iIntValue);
                            season = (Season) next;
                            if (season != null) {
                                String id3 = season.getId();
                                jd3Var.R = tvShow2;
                                jd3Var.S = season;
                                jd3Var.T = null;
                                jd3Var.U = null;
                                jd3Var.V = null;
                                jd3Var.W = iIntValue2;
                                jd3Var.Y = 3;
                                episodesBySeason = provider2.getEpisodesBySeason(id3, jd3Var);
                                if (episodesBySeason == tk0Var) {
                                    return tk0Var;
                                }
                                i2 = iIntValue2;
                                season2 = season;
                                tvShow3 = tvShow2;
                                obj2 = episodesBySeason;
                                objA3 = (List) obj2;
                            }
                        }
                    }
                    return null;
                }
            } else {
                movie = obj instanceof Movie ? (Movie) obj : null;
                if (movie != null) {
                    try {
                        String id4 = movie.getId();
                        jd3Var.R = provider2;
                        jd3Var.S = str2;
                        jd3Var.T = movie;
                        jd3Var.Y = 1;
                        movie2 = provider2.getMovie(id4, jd3Var);
                        if (movie2 == tk0Var) {
                            return tk0Var;
                        }
                        objA = (Movie) movie2;
                    } catch (Throwable th5) {
                        th = th5;
                        objA = o56.a(th);
                    }
                    if (objA instanceof dm3) {
                        objA = null;
                    }
                    movie3 = (Movie) objA;
                    if (movie3 != null) {
                        movie = movie3;
                    }
                    released = movie.getReleased();
                    if (released != null) {
                        num5 = new Integer(released.get(1));
                    } else {
                        num5 = null;
                    }
                    if (str2 != null) {
                        numK = j24.k(str2);
                    } else {
                        numK = null;
                    }
                    if (numK == null) {
                    }
                    String id5 = movie.getId();
                    String id6 = movie.getId();
                    String title = movie.getTitle();
                    released2 = movie.getReleased();
                    if (released2 != null) {
                        strValueOf = "";
                    } else {
                        strValueOf = "";
                    }
                    String poster = movie.getPoster();
                    return new qw2(id5, new Video.Type.Movie(id6, title, strValueOf, poster != null ? poster : "", movie.getImdbId()));
                }
            }
            return null;
        }
        if (i4 == 1) {
            Movie movie4 = (Movie) jd3Var.T;
            str2 = (String) jd3Var.S;
            Provider provider3 = (Provider) jd3Var.R;
            try {
                o56.d(obj2);
                movie2 = obj2;
                movie = movie4;
                provider2 = provider3;
                objA = (Movie) movie2;
            } catch (Throwable th6) {
                th = th6;
                movie = movie4;
                provider2 = provider3;
                objA = o56.a(th);
            }
            if (objA instanceof dm3) {
                objA = null;
            }
            movie3 = (Movie) objA;
            if (movie3 != null) {
                movie = movie3;
            }
            released = movie.getReleased();
            if (released != null) {
                num5 = new Integer(released.get(1));
            } else {
                num5 = null;
            }
            if (str2 != null) {
                numK = j24.k(str2);
            } else {
                numK = null;
            }
            if (numK == null && num5 != null && Math.abs(numK.intValue() - num5.intValue()) > 1) {
                provider2.getName();
                movie.getTitle();
                return null;
            }
            String id7 = movie.getId();
            String id8 = movie.getId();
            String title2 = movie.getTitle();
            released2 = movie.getReleased();
            if (released2 != null || (strValueOf = String.valueOf(released2.get(1))) == null) {
                strValueOf = "";
            }
            String poster2 = movie.getPoster();
            return new qw2(id7, new Video.Type.Movie(id8, title2, strValueOf, poster2 != null ? poster2 : "", movie.getImdbId()));
        }
        if (i4 == 2) {
            Integer num7 = jd3Var.V;
            Integer num8 = jd3Var.U;
            String str3 = (String) jd3Var.T;
            Provider provider4 = (Provider) jd3Var.S;
            try {
                o56.d(obj2);
                tvShow = obj2;
                num3 = num8;
                str2 = str3;
                num4 = num7;
                provider2 = provider4;
                objA2 = (TvShow) tvShow;
            } catch (Throwable th7) {
                th = th7;
                num3 = num8;
                str2 = str3;
                num4 = num7;
                provider2 = provider4;
                objA2 = o56.a(th);
            }
            if (objA2 instanceof dm3) {
                objA2 = null;
            }
            tvShow2 = (TvShow) objA2;
            if (tvShow2 != null) {
                released3 = tvShow2.getReleased();
                if (released3 != null) {
                    num6 = new Integer(released3.get(1));
                } else {
                    num6 = null;
                }
                if (str2 != null) {
                    numK2 = j24.k(str2);
                } else {
                    numK2 = null;
                }
                if (numK2 != null || num6 == null || Math.abs(numK2.intValue() - num6.intValue()) <= 1) {
                    if (num3 != null) {
                        iIntValue = num3.intValue();
                    } else {
                        iIntValue = 1;
                    }
                    if (num4 != null) {
                        iIntValue2 = num4.intValue();
                    } else {
                        iIntValue2 = 1;
                    }
                    it = tvShow2.getSeasons().iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (((Season) next).getNumber() != iIntValue);
                    season = (Season) next;
                    if (season != null) {
                        try {
                            String id9 = season.getId();
                            jd3Var.R = tvShow2;
                            jd3Var.S = season;
                            jd3Var.T = null;
                            jd3Var.U = null;
                            jd3Var.V = null;
                            jd3Var.W = iIntValue2;
                            jd3Var.Y = 3;
                            episodesBySeason = provider2.getEpisodesBySeason(id9, jd3Var);
                            if (episodesBySeason == tk0Var) {
                                return tk0Var;
                            }
                            i2 = iIntValue2;
                            season2 = season;
                            tvShow3 = tvShow2;
                            obj2 = episodesBySeason;
                            objA3 = (List) obj2;
                        } catch (Throwable th8) {
                            th = th8;
                            i2 = iIntValue2;
                            season2 = season;
                            tvShow3 = tvShow2;
                            objA3 = o56.a(th);
                        }
                    }
                } else {
                    provider2.getName();
                    tvShow2.getTitle();
                }
            }
            return null;
        }
        if (i4 != 3) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i2 = jd3Var.W;
        season2 = (Season) jd3Var.S;
        tvShow3 = (TvShow) jd3Var.R;
        try {
            o56.d(obj2);
            objA3 = (List) obj2;
        } catch (Throwable th9) {
            th = th9;
            objA3 = o56.a(th);
        }
        if (objA3 instanceof dm3) {
            objA3 = null;
        }
        Iterable iterable = (List) objA3;
        if (iterable == null) {
            iterable = j21.R;
        }
        Iterator it2 = iterable.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (((Episode) next2).getNumber() != i2);
        Episode episode = (Episode) next2;
        if (episode != null) {
            String id10 = episode.getId();
            String id11 = episode.getId();
            int number = episode.getNumber();
            String title3 = episode.getTitle();
            String poster3 = episode.getPoster();
            String overview = episode.getOverview();
            String id12 = tvShow3.getId();
            String title4 = tvShow3.getTitle();
            String poster4 = tvShow3.getPoster();
            String banner = tvShow3.getBanner();
            Calendar released4 = tvShow3.getReleased();
            return new qw2(id10, new Video.Type.Episode(id11, number, title3, poster3, overview, new Video.Type.Episode.TvShow(id12, title4, poster4, banner, released4 != null ? String.valueOf(released4.get(1)) : null, tvShow3.getImdbId()), new Video.Type.Episode.Season(season2.getNumber(), season2.getTitle())));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(Provider provider, Video.Server server, Integer num, long j, sj0 sj0Var) {
        kd3 kd3Var;
        zd3 zd3Var;
        Double d2;
        if (sj0Var instanceof kd3) {
            kd3Var = (kd3) sj0Var;
            int i2 = kd3Var.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                kd3Var.W = i2 - Integer.MIN_VALUE;
            } else {
                kd3Var = new kd3(sj0Var);
            }
        } else {
            kd3Var = new kd3(sj0Var);
        }
        Object objF = kd3Var.V;
        tk0 tk0Var = tk0.R;
        int i3 = kd3Var.W;
        qj0 qj0Var = null;
        if (i3 == 0) {
            o56.d(objF);
            md3 md3Var = new md3(provider, server);
            zd3 zd3Var2 = a;
            kd3Var.R = zd3Var2;
            kd3Var.S = provider;
            kd3Var.T = server;
            kd3Var.U = num;
            kd3Var.W = 1;
            ce0 ce0Var = new ce0();
            l46.c(d, null, new pp(ce0Var, md3Var, (qj0) null), 3);
            objF = d96.f(j, new p3(ce0Var, qj0Var, 7), kd3Var);
            if (objF == tk0Var) {
                return tk0Var;
            }
            zd3Var = zd3Var2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            num = kd3Var.U;
            server = kd3Var.T;
            provider = kd3Var.S;
            zd3Var = kd3Var.R;
            o56.d(objF);
        }
        Video video = (Video) objF;
        if (video == null || c24.J(video.getSource())) {
            return null;
        }
        g14 g14VarF = h76.f(video.getSource());
        ConcurrentHashMap concurrentHashMap = w04.a;
        zd3Var.getClass();
        String strI = i(provider);
        List list = g14VarF != null ? g14VarF.c : null;
        if (list == null) {
            list = j21.R;
        }
        if (strI != null && !c24.J(strI) && !list.isEmpty()) {
            w04.a.putIfAbsent(strI, list);
        }
        if (g14VarF != null && (d2 = g14VarF.b) != null) {
            double dDoubleValue = d2.doubleValue();
            if (dDoubleValue > 0.0d) {
                if (dDoubleValue >= 300.0d) {
                    if (num != null) {
                        if (num.intValue() <= 0) {
                            num = null;
                        }
                        if (num != null) {
                            double dIntValue = dDoubleValue / (((double) num.intValue()) * 60.0d);
                            if (dIntValue < 0.5d) {
                                String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(dIntValue)}, 1));
                            }
                        }
                    }
                }
                provider.getName();
                c24.m0(18, server.getName());
                return null;
            }
        }
        String source = video.getSource();
        Map<String, String> headers = video.getHeaders();
        if (headers == null) {
            headers = k21.R;
        }
        List<Video.Subtitle> subtitles = video.getSubtitles();
        ArrayList arrayList = new ArrayList(kc0.B(subtitles, 10));
        for (Video.Subtitle subtitle : subtitles) {
            arrayList.add(new qw2(subtitle.getLabel(), subtitle.getFile()));
        }
        String string = c24.p0(server.getName()).toString();
        if (c24.J(string)) {
            string = provider.getName();
        }
        return new hd3(source, headers, arrayList, string);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0081  */
    /* JADX WARN: Code duplicated, block: B:19:0x00b4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:22:0x00c0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00b5 -> B:21:0x00be). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at java.base/java.util.Collections.eq(Collections.java:5719)
        	at java.base/java.util.Collections$SingletonList.contains(Collections.java:5176)
        	at jadx.core.utils.BlockUtils.isPathExists(BlockUtils.java:842)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.isCandidateForOutBlock(IfRegionMaker.java:303)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.findOutBlock(IfRegionMaker.java:267)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.restructureIf(IfRegionMaker.java:191)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        */
    public static final java.lang.Object c(com.streamflixreborn.streamflix.providers.Provider r12, java.lang.String r13, java.lang.String r14, boolean r15, java.util.Map r16, java.lang.Integer r17, java.lang.Integer r18, defpackage.sj0 r19) {
        /*
            r0 = r19
            boolean r1 = r0 instanceof defpackage.nd3
            if (r1 == 0) goto L15
            r1 = r0
            nd3 r1 = (defpackage.nd3) r1
            int r2 = r1.Z
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.Z = r2
            goto L1a
        L15:
            nd3 r1 = new nd3
            r1.<init>(r0)
        L1a:
            java.lang.Object r0 = r1.Y
            tk0 r2 = defpackage.tk0.R
            int r3 = r1.Z
            r4 = 1
            if (r3 == 0) goto L46
            if (r3 != r4) goto L3e
            boolean r3 = r1.X
            java.util.Iterator r5 = r1.W
            java.lang.Integer r6 = r1.V
            java.lang.Integer r7 = r1.U
            java.lang.String r8 = r1.T
            com.streamflixreborn.streamflix.providers.Provider r9 = r1.S
            zd3 r10 = r1.R
            defpackage.o56.d(r0)
            r11 = r7
            r7 = r1
            r1 = r8
            r8 = r10
            r10 = r5
            r5 = r11
            goto Lbe
        L3e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L46:
            defpackage.o56.d(r0)
            java.lang.String r0 = r12.getLanguage()
            java.util.Locale r3 = java.util.Locale.US
            java.lang.String r5 = "US"
            java.lang.String r6 = "toLowerCase(...)"
            java.lang.String r0 = defpackage.sc0.j(r3, r5, r0, r3, r6)
            r3 = r16
            java.lang.Object r0 = r3.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String[] r0 = new java.lang.String[]{r0, r13}
            java.util.List r0 = defpackage.yg.v(r0)
            java.util.List r0 = defpackage.ic0.O(r0)
            java.util.Iterator r0 = r0.iterator()
            zd3 r3 = defpackage.zd3.a
            r5 = r17
            r6 = r18
            r9 = r0
            r7 = r1
            r8 = r3
            r0 = r12
            r1 = r14
            r3 = r15
        L7b:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto Lc4
            java.lang.Object r10 = r9.next()
            java.lang.String r10 = (java.lang.String) r10
            r7.R = r8
            r7.S = r0
            r7.T = r1
            r7.U = r5
            r7.V = r6
            r7.W = r9
            r7.X = r3
            r7.Z = r4
            r13 = r0
            r15 = r1
            r16 = r3
            r17 = r5
            r18 = r6
            r19 = r7
            r12 = r8
            r14 = r10
            java.lang.Object r0 = r12.n(r13, r14, r15, r16, r17, r18, r19)
            r10 = r12
            r1 = r13
            r3 = r15
            r5 = r16
            r6 = r17
            r7 = r18
            r8 = r19
            if (r0 != r2) goto Lb5
            return r2
        Lb5:
            r11 = r9
            r9 = r1
            r1 = r3
            r3 = r5
            r5 = r6
            r6 = r7
            r7 = r8
            r8 = r10
            r10 = r11
        Lbe:
            if (r0 == 0) goto Lc1
            return r0
        Lc1:
            r0 = r9
            r9 = r10
            goto L7b
        Lc4:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zd3.c(com.streamflixreborn.streamflix.providers.Provider, java.lang.String, java.lang.String, boolean, java.util.Map, java.lang.Integer, java.lang.Integer, sj0):java.lang.Object");
    }

    public static Provider d(String str) {
        Object obj;
        xv1.f(str, "name");
        ArrayList arrayListH = h();
        int size = arrayListH.size();
        int i2 = 0;
        while (i2 < size) {
            obj = arrayListH.get(i2);
            i2++;
            if (xv1.a(((Provider) obj).getName(), str)) {
                return (Provider) obj;
            }
        }
        obj = null;
        return (Provider) obj;
    }

    public static hd3 e(String str) {
        Object next;
        hd3 hd3Var;
        xv1.f(str, "providerName");
        List list = (List) e.get(str);
        if (list == null || list.isEmpty()) {
            return (hd3) c.get(str);
        }
        Integer num = (Integer) f.get(str);
        if (num != null && (hd3Var = (hd3) ic0.W(num.intValue(), list)) != null) {
            return hd3Var;
        }
        Iterator it = list.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int iL = l(((hd3) next).d);
                do {
                    Object next2 = it.next();
                    int iL2 = l(((hd3) next2).d);
                    if (iL < iL2) {
                        next = next2;
                        iL = iL2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        return (hd3) next;
    }

    public static List f(String str) {
        xv1.f(str, "providerName");
        List list = (List) e.get(str);
        return list == null ? j21.R : list;
    }

    public static ArrayList g(boolean z) {
        ArrayList arrayListH = h();
        ArrayList arrayList = new ArrayList();
        int size = arrayListH.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListH.get(i2);
            i2++;
            Provider provider = (Provider) obj;
            Provider.Companion companion = Provider.Companion;
            if (z ? companion.supportsTvShows(provider) : companion.supportsMovies(provider)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static ArrayList h() {
        List list = (List) b.getValue();
        b41 b41VarD = c41.d();
        List listD = b41VarD != null ? b41VarD.d() : null;
        if (listD == null) {
            listD = j21.R;
        }
        int i2 = 0;
        ArrayList arrayListI0 = ic0.i0(ic0.o0(d76.a(p93.V, p93.W), listD), list);
        ArrayList arrayList = new ArrayList();
        int size = arrayListI0.size();
        while (i2 < size) {
            Object obj = arrayListI0.get(i2);
            i2++;
            Provider provider = (Provider) obj;
            HostGated hostGated = provider instanceof HostGated ? (HostGated) provider : null;
            if (hostGated == null || hostGated.getHostKnown()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static String i(Provider provider) {
        xv1.f(provider, "p");
        String language = provider.getLanguage();
        Locale locale = Locale.US;
        xv1.e(locale, "US");
        String upperCase = language.toUpperCase(locale);
        xv1.e(upperCase, "toUpperCase(...)");
        return sc0.g("[", upperCase, "] ", provider.getName());
    }

    public static boolean j(String str, String str2) {
        int iH;
        int i2;
        int i3;
        String strK = k(str);
        String strK2 = k(str2);
        if (strK.length() != 0 && strK2.length() != 0 && !strK.equals(strK2) && (iH = c24.H(strK2, strK, 0, false, 6)) > 0) {
            String strSubstring = strK2.substring(0, iH);
            xv1.e(strSubstring, "substring(...)");
            String string = c24.p0(strSubstring).toString();
            if (string.length() != 0 && !k24.m(string, " s", false) && !string.equals("s")) {
                List<String> listZ = c24.Z(string, new char[]{' '}, 6);
                if (listZ.isEmpty()) {
                    i2 = 0;
                } else {
                    i2 = 0;
                    for (String str3 : listZ) {
                        if (!c24.J(str3) && !h.contains(str3) && (i2 = i2 + 1) < 0) {
                            jc0.z();
                            throw null;
                        }
                    }
                }
                List listZ2 = c24.Z(strK, new char[]{' '}, 6);
                if (listZ2.isEmpty()) {
                    i3 = 0;
                } else {
                    Iterator it = listZ2.iterator();
                    i3 = 0;
                    while (it.hasNext()) {
                        if (!c24.J((String) it.next()) && (i3 = i3 + 1) < 0) {
                            jc0.z();
                            throw null;
                        }
                    }
                }
                if (i2 >= i3) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String k(String str) {
        Locale locale = Locale.US;
        String strJ = sc0.j(locale, "US", str, locale, "toLowerCase(...)");
        Pattern patternCompile = Pattern.compile("[^a-z0-9]+");
        xv1.e(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(strJ).replaceAll(" ");
        xv1.e(strReplaceAll, "replaceAll(...)");
        return c24.p0(strReplaceAll).toString();
    }

    public static int l(String str) {
        Locale locale = Locale.US;
        String strJ = sc0.j(locale, "US", str, locale, "toLowerCase(...)");
        if (c24.w(strJ, "2160", false) || c24.w(strJ, "4k", false) || c24.w(strJ, "uhd", false)) {
            return 5;
        }
        if (c24.w(strJ, "1440", false) || c24.w(strJ, "2k", false)) {
            return 4;
        }
        if (c24.w(strJ, "1080", false) || c24.w(strJ, "fhd", false) || c24.w(strJ, "full h", false)) {
            return 3;
        }
        if (c24.w(strJ, "720", false)) {
            return 2;
        }
        Pattern patternCompile = Pattern.compile("\\bhd\\b");
        xv1.e(patternCompile, "compile(...)");
        if (patternCompile.matcher(strJ).find()) {
            return 2;
        }
        return (c24.w(strJ, "480", false) || c24.w(strJ, "sd", false)) ? 1 : 0;
    }

    public static Object m(String str, String str2, String str3, boolean z, Integer num, Integer num2, Map map, Integer num3, v54 v54Var) {
        return l46.g(jw0.b, new wd3(false, str, str2, str3, z, map, num, num2, num3, null), v54Var);
    }

    public static String o(String str) {
        List listZ = c24.Z(str, new char[]{' '}, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listZ) {
            if (!c24.J((String) obj)) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        List listP = arrayList;
        if (size > 1) {
            boolean zContains = h.contains(arrayList.get(0));
            listP = arrayList;
            if (zContains) {
                listP = ic0.P(arrayList, 1);
            }
        }
        return ic0.a0(listP, " ", null, null, null, 62);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x016a  */
    /* JADX WARN: Code duplicated, block: B:102:0x017a  */
    /* JADX WARN: Code duplicated, block: B:104:0x0184  */
    /* JADX WARN: Code duplicated, block: B:106:0x018a  */
    /* JADX WARN: Code duplicated, block: B:108:0x0197  */
    /* JADX WARN: Code duplicated, block: B:109:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:114:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:116:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:120:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:123:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:125:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:126:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:128:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:134:0x020d  */
    /* JADX WARN: Code duplicated, block: B:135:0x020f  */
    /* JADX WARN: Code duplicated, block: B:138:0x0218  */
    /* JADX WARN: Code duplicated, block: B:147:0x0232  */
    /* JADX WARN: Code duplicated, block: B:150:0x0238  */
    /* JADX WARN: Code duplicated, block: B:159:0x024e  */
    /* JADX WARN: Code duplicated, block: B:160:0x0253  */
    /* JADX WARN: Code duplicated, block: B:163:0x025a  */
    /* JADX WARN: Code duplicated, block: B:164:0x025f  */
    /* JADX WARN: Code duplicated, block: B:167:0x0267  */
    /* JADX WARN: Code duplicated, block: B:168:0x026d  */
    /* JADX WARN: Code duplicated, block: B:170:0x0270  */
    /* JADX WARN: Code duplicated, block: B:171:0x0276  */
    /* JADX WARN: Code duplicated, block: B:181:0x02a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:182:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:185:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:187:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:189:0x02be  */
    /* JADX WARN: Code duplicated, block: B:190:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:191:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:193:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:197:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:198:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:200:0x02ee A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:205:0x0304 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:206:0x0306  */
    /* JADX WARN: Code duplicated, block: B:207:0x030e  */
    /* JADX WARN: Code duplicated, block: B:209:0x0312  */
    /* JADX WARN: Code duplicated, block: B:212:0x032a  */
    /* JADX WARN: Code duplicated, block: B:215:0x034a  */
    /* JADX WARN: Code duplicated, block: B:221:0x037c  */
    /* JADX WARN: Code duplicated, block: B:226:0x0397  */
    /* JADX WARN: Code duplicated, block: B:230:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:236:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:237:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:239:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:243:0x03d9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:258:0x00cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x00b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:263:0x0144 A[EDGE_INSN: B:263:0x0144->B:95:0x0144 BREAK  A[LOOP:1: B:67:0x00d9->B:265:0x00d9], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x0140 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:0x0295 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:270:0x0293 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:0x028a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x0357 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:278:0x0344 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:281:0x0389 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:283:0x0376 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:285:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:286:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:287:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:289:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x009b  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a8 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ea A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:86:0x010d  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:97:0x0151  */
    /* JADX WARN: Code duplicated, block: B:99:0x015d  */
    public final Object n(Provider provider, String str, String str2, boolean z, Integer num, Integer num2, sj0 sj0Var) {
        xd3 xd3Var;
        String str3;
        Integer num3;
        Integer num4;
        String str4;
        zd3 zd3Var;
        Object objA;
        List list;
        ArrayList arrayList;
        ArrayList arrayList2;
        int size;
        int i2;
        String title;
        int size2;
        AppAdapter.Item item;
        int i3;
        double d2;
        ArrayList arrayList3;
        AppAdapter.Item item2;
        boolean z2;
        Calendar released;
        Integer num5;
        Integer numK;
        String title2;
        ArrayList arrayList4;
        Set setB0;
        ArrayList arrayList5;
        double size3;
        Calendar released2;
        AppAdapter.Item item3;
        double d3;
        ArrayList arrayList6;
        Calendar released3;
        String string;
        qw2 qw2Var;
        String str5;
        String str6;
        String strK;
        String strK2;
        double dB;
        double d4;
        Integer numK2;
        int iIntValue;
        Integer numK3;
        int iIntValue2;
        int iAbs;
        double d5;
        Calendar released4;
        String string2;
        Object obj;
        boolean z3;
        AppAdapter.Item item4;
        boolean z4;
        if (sj0Var instanceof xd3) {
            xd3Var = (xd3) sj0Var;
            int i4 = xd3Var.Z;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                xd3Var.Z = i4 - Integer.MIN_VALUE;
            } else {
                xd3Var = new xd3(this, sj0Var);
            }
        } else {
            xd3Var = new xd3(this, sj0Var);
        }
        xd3 xd3Var2 = xd3Var;
        Object objSearch$default = xd3Var2.X;
        tk0 tk0Var = tk0.R;
        int i5 = xd3Var2.Z;
        int i6 = 1;
        if (i5 == 0) {
            o56.d(objSearch$default);
            try {
                xd3Var2.R = this;
                xd3Var2.S = str;
                str3 = str2;
                try {
                    xd3Var2.T = str3;
                    num3 = num;
                    try {
                        xd3Var2.U = num3;
                        num4 = num2;
                        try {
                            xd3Var2.V = num4;
                            z = z;
                            try {
                                xd3Var2.W = z;
                                xd3Var2.Z = 1;
                                objSearch$default = Provider.DefaultImpls.search$default(provider, str, 0, xd3Var2, 2, null);
                                if (objSearch$default == tk0Var) {
                                    return tk0Var;
                                }
                                str4 = str;
                                zd3Var = this;
                                objA = (List) objSearch$default;
                            } catch (Throwable th) {
                                th = th;
                                str4 = str;
                                zd3Var = this;
                                objA = o56.a(th);
                                if (objA instanceof dm3) {
                                    objA = null;
                                }
                                list = (List) objA;
                                if (list == null) {
                                    list = j21.R;
                                }
                                if (list.isEmpty()) {
                                    return null;
                                }
                                arrayList = new ArrayList();
                                for (Object obj2 : list) {
                                    item4 = (AppAdapter.Item) obj2;
                                    if (z) {
                                        z4 = item4 instanceof TvShow;
                                    } else {
                                        z4 = item4 instanceof Movie;
                                    }
                                    if (z4) {
                                        arrayList.add(obj2);
                                    }
                                }
                                arrayList2 = new ArrayList();
                                size = arrayList.size();
                                i2 = 0;
                                while (true) {
                                    title = "";
                                    if (i2 >= size) {
                                        break;
                                        break;
                                    }
                                    obj = arrayList.get(i2);
                                    i2++;
                                    AppAdapter.Item item5 = (AppAdapter.Item) obj;
                                    if (z) {
                                        z3 = true;
                                    } else {
                                        z3 = true;
                                    }
                                    if (z3) {
                                        arrayList2.add(obj);
                                    }
                                }
                                size2 = arrayList2.size();
                                item = null;
                                i3 = 0;
                                d2 = 0.0d;
                                while (i3 < size2) {
                                    Object obj3 = arrayList2.get(i3);
                                    i3++;
                                    item3 = (AppAdapter.Item) obj3;
                                    if (item3 instanceof Movie) {
                                        Movie movie = (Movie) item3;
                                        String title3 = movie.getTitle();
                                        released4 = movie.getReleased();
                                        if (released4 != null) {
                                            d3 = 0.5d;
                                            string2 = new Integer(released4.get(i6)).toString();
                                        } else {
                                            d3 = 0.5d;
                                            string2 = null;
                                        }
                                        qw2Var = new qw2(title3, string2);
                                    } else {
                                        d3 = 0.5d;
                                        if (item3 instanceof TvShow) {
                                            TvShow tvShow = (TvShow) item3;
                                            String title4 = tvShow.getTitle();
                                            released3 = tvShow.getReleased();
                                            if (released3 != null) {
                                                string = new Integer(released3.get(i6)).toString();
                                            } else {
                                                string = null;
                                            }
                                            qw2Var = new qw2(title4, string);
                                        } else {
                                            arrayList6 = arrayList2;
                                        }
                                        arrayList2 = arrayList6;
                                        i6 = 1;
                                    }
                                    str5 = (String) qw2Var.R;
                                    str6 = (String) qw2Var.S;
                                    zd3Var.getClass();
                                    strK = k(str4);
                                    strK2 = k(str5);
                                    if (strK.length() == 0) {
                                        arrayList6 = arrayList2;
                                        dB = 0.0d;
                                    } else {
                                        if (strK.equals(strK2)) {
                                            arrayList6 = arrayList2;
                                        } else {
                                            arrayList6 = arrayList2;
                                            if (!o(strK).equals(o(strK2))) {
                                                if (j(str4, str5)) {
                                                    d4 = d3;
                                                } else if (!k24.u(strK2, strK, false)) {
                                                    if (k24.u(strK2, strK, false)) {
                                                    }
                                                    d4 = 0.8d;
                                                } else {
                                                    if (k24.u(strK2, strK, false)) {
                                                    }
                                                    d4 = 0.8d;
                                                }
                                            }
                                            if (str3 != null) {
                                                numK2 = j24.k(str3);
                                                if (numK2 != null) {
                                                    iIntValue = numK2.intValue();
                                                } else {
                                                    iIntValue = 0;
                                                }
                                                numK3 = j24.k(str6);
                                                if (numK3 != null) {
                                                    iIntValue2 = numK3.intValue();
                                                } else {
                                                    iIntValue2 = 0;
                                                }
                                                iAbs = Math.abs(iIntValue - iIntValue2);
                                                if (iAbs == 0) {
                                                    d5 = 0.15d;
                                                } else if (iAbs <= 1) {
                                                    d5 = 0.05d;
                                                } else {
                                                    d5 = -0.35d;
                                                }
                                                d4 += d5;
                                            }
                                            dB = q46.b(d4, 0.0d, 1.0d);
                                        }
                                        d4 = 1.0d;
                                        if (str3 != null) {
                                            numK2 = j24.k(str3);
                                            if (numK2 != null) {
                                                iIntValue = numK2.intValue();
                                            } else {
                                                iIntValue = 0;
                                            }
                                            numK3 = j24.k(str6);
                                            if (numK3 != null) {
                                                iIntValue2 = numK3.intValue();
                                            } else {
                                                iIntValue2 = 0;
                                            }
                                            iAbs = Math.abs(iIntValue - iIntValue2);
                                            if (iAbs == 0) {
                                                d5 = 0.15d;
                                            } else if (iAbs <= 1) {
                                                d5 = 0.05d;
                                            } else {
                                                d5 = -0.35d;
                                            }
                                            d4 += d5;
                                        }
                                        dB = q46.b(d4, 0.0d, 1.0d);
                                    }
                                    if (dB > d2) {
                                        d2 = dB;
                                        item = item3;
                                        arrayList2 = arrayList6;
                                        i6 = 1;
                                    } else {
                                        arrayList2 = arrayList6;
                                        i6 = 1;
                                    }
                                }
                                arrayList3 = arrayList2;
                                if (d2 >= 0.75d) {
                                    return item;
                                }
                                item2 = (AppAdapter.Item) ic0.V(arrayList3);
                                if (item2 == null) {
                                    return null;
                                }
                                z2 = item2 instanceof Movie;
                                if (z2) {
                                    released2 = ((Movie) item2).getReleased();
                                    if (released2 != null) {
                                        num5 = new Integer(released2.get(1));
                                    } else {
                                        num5 = null;
                                    }
                                } else if (item2 instanceof TvShow) {
                                    num5 = null;
                                } else {
                                    num5 = null;
                                }
                                if (str3 != null) {
                                    numK = j24.k(str3);
                                } else {
                                    numK = null;
                                }
                                if (numK == null) {
                                }
                                if (num5 == null) {
                                    if (z2) {
                                        title2 = ((Movie) item2).getTitle();
                                    } else {
                                        if (!(item2 instanceof TvShow)) {
                                            return null;
                                        }
                                        title2 = ((TvShow) item2).getTitle();
                                    }
                                    zd3Var.getClass();
                                    if (!xv1.a(k(str4), k(title2))) {
                                        List listZ = c24.Z(k(str4), new char[]{' '}, 6);
                                        arrayList4 = new ArrayList();
                                        for (Object obj4 : listZ) {
                                            if (!c24.J((String) obj4)) {
                                                arrayList4.add(obj4);
                                            }
                                        }
                                        setB0 = ic0.B0(arrayList4);
                                        List listZ2 = c24.Z(k(title2), new char[]{' '}, 6);
                                        arrayList5 = new ArrayList();
                                        for (Object obj5 : listZ2) {
                                            if (!c24.J((String) obj5)) {
                                                arrayList5.add(obj5);
                                            }
                                        }
                                        Set setB1 = ic0.B0(arrayList5);
                                        if (setB0.isEmpty()) {
                                            size3 = 0.0d;
                                        } else {
                                            size3 = 0.0d;
                                        }
                                        if (size3 < 0.5d) {
                                            return null;
                                        }
                                    }
                                }
                                zd3Var.getClass();
                                if (z2) {
                                    title = ((Movie) item2).getTitle();
                                } else if (item2 instanceof TvShow) {
                                    title = ((TvShow) item2).getTitle();
                                }
                                if (j(str4, title)) {
                                    return null;
                                }
                                return item2;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            z = z;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        num4 = num2;
                        str4 = str;
                        zd3Var = this;
                        objA = o56.a(th);
                        if (objA instanceof dm3) {
                            objA = null;
                        }
                        list = (List) objA;
                        if (list == null) {
                            list = j21.R;
                        }
                        if (list.isEmpty()) {
                            return null;
                        }
                        arrayList = new ArrayList();
                        while (r0.hasNext()) {
                            item4 = (AppAdapter.Item) obj2;
                            if (z) {
                                z4 = item4 instanceof TvShow;
                            } else {
                                z4 = item4 instanceof Movie;
                            }
                            if (z4) {
                                arrayList.add(obj2);
                            }
                        }
                        arrayList2 = new ArrayList();
                        size = arrayList.size();
                        i2 = 0;
                        while (true) {
                            title = "";
                            if (i2 >= size) {
                                break;
                                break;
                            }
                            obj = arrayList.get(i2);
                            i2++;
                            AppAdapter.Item item6 = (AppAdapter.Item) obj;
                            if (z) {
                                z3 = true;
                            } else {
                                z3 = true;
                            }
                            if (z3) {
                                arrayList2.add(obj);
                            }
                        }
                        size2 = arrayList2.size();
                        item = null;
                        i3 = 0;
                        d2 = 0.0d;
                        while (i3 < size2) {
                            Object obj6 = arrayList2.get(i3);
                            i3++;
                            item3 = (AppAdapter.Item) obj6;
                            if (item3 instanceof Movie) {
                                Movie movie2 = (Movie) item3;
                                String title5 = movie2.getTitle();
                                released4 = movie2.getReleased();
                                if (released4 != null) {
                                    d3 = 0.5d;
                                    string2 = new Integer(released4.get(i6)).toString();
                                } else {
                                    d3 = 0.5d;
                                    string2 = null;
                                }
                                qw2Var = new qw2(title5, string2);
                            } else {
                                d3 = 0.5d;
                                if (item3 instanceof TvShow) {
                                    TvShow tvShow2 = (TvShow) item3;
                                    String title6 = tvShow2.getTitle();
                                    released3 = tvShow2.getReleased();
                                    if (released3 != null) {
                                        string = new Integer(released3.get(i6)).toString();
                                    } else {
                                        string = null;
                                    }
                                    qw2Var = new qw2(title6, string);
                                } else {
                                    arrayList6 = arrayList2;
                                }
                                arrayList2 = arrayList6;
                                i6 = 1;
                            }
                            str5 = (String) qw2Var.R;
                            str6 = (String) qw2Var.S;
                            zd3Var.getClass();
                            strK = k(str4);
                            strK2 = k(str5);
                            if (strK.length() == 0) {
                                arrayList6 = arrayList2;
                                dB = 0.0d;
                            } else {
                                if (strK.equals(strK2)) {
                                    arrayList6 = arrayList2;
                                    if (!o(strK).equals(o(strK2))) {
                                        if (j(str4, str5)) {
                                            d4 = d3;
                                        } else if (!k24.u(strK2, strK, false)) {
                                            if (k24.u(strK2, strK, false)) {
                                            }
                                            d4 = 0.8d;
                                        } else {
                                            if (k24.u(strK2, strK, false)) {
                                            }
                                            d4 = 0.8d;
                                        }
                                    }
                                    if (str3 != null) {
                                        numK2 = j24.k(str3);
                                        if (numK2 != null) {
                                            iIntValue = numK2.intValue();
                                        } else {
                                            iIntValue = 0;
                                        }
                                        numK3 = j24.k(str6);
                                        if (numK3 != null) {
                                            iIntValue2 = numK3.intValue();
                                        } else {
                                            iIntValue2 = 0;
                                        }
                                        iAbs = Math.abs(iIntValue - iIntValue2);
                                        if (iAbs == 0) {
                                            d5 = 0.15d;
                                        } else if (iAbs <= 1) {
                                            d5 = 0.05d;
                                        } else {
                                            d5 = -0.35d;
                                        }
                                        d4 += d5;
                                    }
                                    dB = q46.b(d4, 0.0d, 1.0d);
                                } else {
                                    arrayList6 = arrayList2;
                                }
                                d4 = 1.0d;
                                if (str3 != null) {
                                    numK2 = j24.k(str3);
                                    if (numK2 != null) {
                                        iIntValue = numK2.intValue();
                                    } else {
                                        iIntValue = 0;
                                    }
                                    numK3 = j24.k(str6);
                                    if (numK3 != null) {
                                        iIntValue2 = numK3.intValue();
                                    } else {
                                        iIntValue2 = 0;
                                    }
                                    iAbs = Math.abs(iIntValue - iIntValue2);
                                    if (iAbs == 0) {
                                        d5 = 0.15d;
                                    } else if (iAbs <= 1) {
                                        d5 = 0.05d;
                                    } else {
                                        d5 = -0.35d;
                                    }
                                    d4 += d5;
                                }
                                dB = q46.b(d4, 0.0d, 1.0d);
                            }
                            if (dB > d2) {
                                d2 = dB;
                                item = item3;
                                arrayList2 = arrayList6;
                                i6 = 1;
                            } else {
                                arrayList2 = arrayList6;
                                i6 = 1;
                            }
                        }
                        arrayList3 = arrayList2;
                        if (d2 >= 0.75d) {
                            return item;
                        }
                        item2 = (AppAdapter.Item) ic0.V(arrayList3);
                        if (item2 == null) {
                            return null;
                        }
                        z2 = item2 instanceof Movie;
                        if (z2) {
                            released2 = ((Movie) item2).getReleased();
                            if (released2 != null) {
                                num5 = new Integer(released2.get(1));
                            } else {
                                num5 = null;
                            }
                        } else if (item2 instanceof TvShow) {
                            num5 = null;
                        } else {
                            num5 = null;
                        }
                        if (str3 != null) {
                            numK = j24.k(str3);
                        } else {
                            numK = null;
                        }
                        if (numK == null) {
                        }
                        if (num5 == null) {
                            if (z2) {
                                title2 = ((Movie) item2).getTitle();
                            } else {
                                if (!(item2 instanceof TvShow)) {
                                    return null;
                                }
                                title2 = ((TvShow) item2).getTitle();
                            }
                            zd3Var.getClass();
                            if (!xv1.a(k(str4), k(title2))) {
                                List listZ3 = c24.Z(k(str4), new char[]{' '}, 6);
                                arrayList4 = new ArrayList();
                                while (r3.hasNext()) {
                                    if (!c24.J((String) obj4)) {
                                        arrayList4.add(obj4);
                                    }
                                }
                                setB0 = ic0.B0(arrayList4);
                                List listZ4 = c24.Z(k(title2), new char[]{' '}, 6);
                                arrayList5 = new ArrayList();
                                while (r2.hasNext()) {
                                    if (!c24.J((String) obj5)) {
                                        arrayList5.add(obj5);
                                    }
                                }
                                Set setB2 = ic0.B0(arrayList5);
                                if (setB0.isEmpty()) {
                                    size3 = 0.0d;
                                } else {
                                    size3 = 0.0d;
                                }
                                if (size3 < 0.5d) {
                                    return null;
                                }
                            }
                        }
                        zd3Var.getClass();
                        if (z2) {
                            title = ((Movie) item2).getTitle();
                        } else if (item2 instanceof TvShow) {
                            title = ((TvShow) item2).getTitle();
                        }
                        if (j(str4, title)) {
                            return null;
                        }
                        return item2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    num3 = num;
                    num4 = num2;
                    str4 = str;
                    zd3Var = this;
                    objA = o56.a(th);
                    if (objA instanceof dm3) {
                        objA = null;
                    }
                    list = (List) objA;
                    if (list == null) {
                        list = j21.R;
                    }
                    if (list.isEmpty()) {
                        return null;
                    }
                    arrayList = new ArrayList();
                    while (r0.hasNext()) {
                        item4 = (AppAdapter.Item) obj2;
                        if (z) {
                            z4 = item4 instanceof TvShow;
                        } else {
                            z4 = item4 instanceof Movie;
                        }
                        if (z4) {
                            arrayList.add(obj2);
                        }
                    }
                    arrayList2 = new ArrayList();
                    size = arrayList.size();
                    i2 = 0;
                    while (true) {
                        title = "";
                        if (i2 >= size) {
                            break;
                            break;
                        }
                        obj = arrayList.get(i2);
                        i2++;
                        AppAdapter.Item item7 = (AppAdapter.Item) obj;
                        if (z) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (z3) {
                            arrayList2.add(obj);
                        }
                    }
                    size2 = arrayList2.size();
                    item = null;
                    i3 = 0;
                    d2 = 0.0d;
                    while (i3 < size2) {
                        Object obj7 = arrayList2.get(i3);
                        i3++;
                        item3 = (AppAdapter.Item) obj7;
                        if (item3 instanceof Movie) {
                            Movie movie3 = (Movie) item3;
                            String title7 = movie3.getTitle();
                            released4 = movie3.getReleased();
                            if (released4 != null) {
                                d3 = 0.5d;
                                string2 = new Integer(released4.get(i6)).toString();
                            } else {
                                d3 = 0.5d;
                                string2 = null;
                            }
                            qw2Var = new qw2(title7, string2);
                        } else {
                            d3 = 0.5d;
                            if (item3 instanceof TvShow) {
                                TvShow tvShow3 = (TvShow) item3;
                                String title8 = tvShow3.getTitle();
                                released3 = tvShow3.getReleased();
                                if (released3 != null) {
                                    string = new Integer(released3.get(i6)).toString();
                                } else {
                                    string = null;
                                }
                                qw2Var = new qw2(title8, string);
                            } else {
                                arrayList6 = arrayList2;
                            }
                            arrayList2 = arrayList6;
                            i6 = 1;
                        }
                        str5 = (String) qw2Var.R;
                        str6 = (String) qw2Var.S;
                        zd3Var.getClass();
                        strK = k(str4);
                        strK2 = k(str5);
                        if (strK.length() == 0) {
                            arrayList6 = arrayList2;
                            dB = 0.0d;
                        } else {
                            if (strK.equals(strK2)) {
                                arrayList6 = arrayList2;
                                if (!o(strK).equals(o(strK2))) {
                                    if (j(str4, str5)) {
                                        d4 = d3;
                                    } else if (!k24.u(strK2, strK, false)) {
                                        if (k24.u(strK2, strK, false)) {
                                        }
                                        d4 = 0.8d;
                                    } else {
                                        if (k24.u(strK2, strK, false)) {
                                        }
                                        d4 = 0.8d;
                                    }
                                }
                                if (str3 != null) {
                                    numK2 = j24.k(str3);
                                    if (numK2 != null) {
                                        iIntValue = numK2.intValue();
                                    } else {
                                        iIntValue = 0;
                                    }
                                    numK3 = j24.k(str6);
                                    if (numK3 != null) {
                                        iIntValue2 = numK3.intValue();
                                    } else {
                                        iIntValue2 = 0;
                                    }
                                    iAbs = Math.abs(iIntValue - iIntValue2);
                                    if (iAbs == 0) {
                                        d5 = 0.15d;
                                    } else if (iAbs <= 1) {
                                        d5 = 0.05d;
                                    } else {
                                        d5 = -0.35d;
                                    }
                                    d4 += d5;
                                }
                                dB = q46.b(d4, 0.0d, 1.0d);
                            } else {
                                arrayList6 = arrayList2;
                            }
                            d4 = 1.0d;
                            if (str3 != null) {
                                numK2 = j24.k(str3);
                                if (numK2 != null) {
                                    iIntValue = numK2.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                numK3 = j24.k(str6);
                                if (numK3 != null) {
                                    iIntValue2 = numK3.intValue();
                                } else {
                                    iIntValue2 = 0;
                                }
                                iAbs = Math.abs(iIntValue - iIntValue2);
                                if (iAbs == 0) {
                                    d5 = 0.15d;
                                } else if (iAbs <= 1) {
                                    d5 = 0.05d;
                                } else {
                                    d5 = -0.35d;
                                }
                                d4 += d5;
                            }
                            dB = q46.b(d4, 0.0d, 1.0d);
                        }
                        if (dB > d2) {
                            d2 = dB;
                            item = item3;
                            arrayList2 = arrayList6;
                            i6 = 1;
                        } else {
                            arrayList2 = arrayList6;
                            i6 = 1;
                        }
                    }
                    arrayList3 = arrayList2;
                    if (d2 >= 0.75d) {
                        return item;
                    }
                    item2 = (AppAdapter.Item) ic0.V(arrayList3);
                    if (item2 == null) {
                        return null;
                    }
                    z2 = item2 instanceof Movie;
                    if (z2) {
                        released2 = ((Movie) item2).getReleased();
                        if (released2 != null) {
                            num5 = new Integer(released2.get(1));
                        } else {
                            num5 = null;
                        }
                    } else if (item2 instanceof TvShow) {
                        num5 = null;
                    } else {
                        num5 = null;
                    }
                    if (str3 != null) {
                        numK = j24.k(str3);
                    } else {
                        numK = null;
                    }
                    if (numK == null) {
                    }
                    if (num5 == null) {
                        if (z2) {
                            title2 = ((Movie) item2).getTitle();
                        } else {
                            if (!(item2 instanceof TvShow)) {
                                return null;
                            }
                            title2 = ((TvShow) item2).getTitle();
                        }
                        zd3Var.getClass();
                        if (!xv1.a(k(str4), k(title2))) {
                            List listZ5 = c24.Z(k(str4), new char[]{' '}, 6);
                            arrayList4 = new ArrayList();
                            while (r3.hasNext()) {
                                if (!c24.J((String) obj4)) {
                                    arrayList4.add(obj4);
                                }
                            }
                            setB0 = ic0.B0(arrayList4);
                            List listZ6 = c24.Z(k(title2), new char[]{' '}, 6);
                            arrayList5 = new ArrayList();
                            while (r2.hasNext()) {
                                if (!c24.J((String) obj5)) {
                                    arrayList5.add(obj5);
                                }
                            }
                            Set setB3 = ic0.B0(arrayList5);
                            if (setB0.isEmpty()) {
                                size3 = 0.0d;
                            } else {
                                size3 = 0.0d;
                            }
                            if (size3 < 0.5d) {
                                return null;
                            }
                        }
                    }
                    zd3Var.getClass();
                    if (z2) {
                        title = ((Movie) item2).getTitle();
                    } else if (item2 instanceof TvShow) {
                        title = ((TvShow) item2).getTitle();
                    }
                    if (j(str4, title)) {
                        return null;
                    }
                    return item2;
                }
            } catch (Throwable th5) {
                th = th5;
                str3 = str2;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z5 = xd3Var2.W;
            Integer num6 = xd3Var2.V;
            Integer num7 = xd3Var2.U;
            String str7 = xd3Var2.T;
            str4 = xd3Var2.S;
            zd3Var = xd3Var2.R;
            try {
                o56.d(objSearch$default);
                z = z5;
                num4 = num6;
                num3 = num7;
                str3 = str7;
                try {
                    objA = (List) objSearch$default;
                } catch (Throwable th6) {
                    th = th6;
                    objA = o56.a(th);
                }
            } catch (Throwable th7) {
                th = th7;
                z = z5;
                num4 = num6;
                num3 = num7;
                str3 = str7;
                objA = o56.a(th);
                if (objA instanceof dm3) {
                    objA = null;
                }
                list = (List) objA;
                if (list == null) {
                    list = j21.R;
                }
                if (list.isEmpty()) {
                    return null;
                }
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    item4 = (AppAdapter.Item) obj2;
                    if (z) {
                        z4 = item4 instanceof TvShow;
                    } else {
                        z4 = item4 instanceof Movie;
                    }
                    if (z4) {
                        arrayList.add(obj2);
                    }
                }
                arrayList2 = new ArrayList();
                size = arrayList.size();
                i2 = 0;
                while (true) {
                    title = "";
                    if (i2 >= size) {
                        break;
                    }
                    obj = arrayList.get(i2);
                    i2++;
                    AppAdapter.Item item8 = (AppAdapter.Item) obj;
                    if (z) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (z3) {
                        arrayList2.add(obj);
                    }
                }
                size2 = arrayList2.size();
                item = null;
                i3 = 0;
                d2 = 0.0d;
                while (i3 < size2) {
                    Object obj8 = arrayList2.get(i3);
                    i3++;
                    item3 = (AppAdapter.Item) obj8;
                    if (item3 instanceof Movie) {
                        Movie movie4 = (Movie) item3;
                        String title9 = movie4.getTitle();
                        released4 = movie4.getReleased();
                        if (released4 != null) {
                            d3 = 0.5d;
                            string2 = new Integer(released4.get(i6)).toString();
                        } else {
                            d3 = 0.5d;
                            string2 = null;
                        }
                        qw2Var = new qw2(title9, string2);
                    } else {
                        d3 = 0.5d;
                        if (item3 instanceof TvShow) {
                            TvShow tvShow4 = (TvShow) item3;
                            String title10 = tvShow4.getTitle();
                            released3 = tvShow4.getReleased();
                            if (released3 != null) {
                                string = new Integer(released3.get(i6)).toString();
                            } else {
                                string = null;
                            }
                            qw2Var = new qw2(title10, string);
                        } else {
                            arrayList6 = arrayList2;
                        }
                        arrayList2 = arrayList6;
                        i6 = 1;
                    }
                    str5 = (String) qw2Var.R;
                    str6 = (String) qw2Var.S;
                    zd3Var.getClass();
                    strK = k(str4);
                    strK2 = k(str5);
                    if (strK.length() == 0) {
                        arrayList6 = arrayList2;
                        dB = 0.0d;
                    } else {
                        if (strK.equals(strK2)) {
                            arrayList6 = arrayList2;
                            if (!o(strK).equals(o(strK2))) {
                                if (j(str4, str5)) {
                                    d4 = d3;
                                } else if (!k24.u(strK2, strK, false)) {
                                    if (k24.u(strK2, strK, false)) {
                                    }
                                    d4 = 0.8d;
                                } else {
                                    if (k24.u(strK2, strK, false)) {
                                    }
                                    d4 = 0.8d;
                                }
                            }
                            if (str3 != null) {
                                numK2 = j24.k(str3);
                                if (numK2 != null) {
                                    iIntValue = numK2.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                numK3 = j24.k(str6);
                                if (numK3 != null) {
                                    iIntValue2 = numK3.intValue();
                                } else {
                                    iIntValue2 = 0;
                                }
                                iAbs = Math.abs(iIntValue - iIntValue2);
                                if (iAbs == 0) {
                                    d5 = 0.15d;
                                } else if (iAbs <= 1) {
                                    d5 = 0.05d;
                                } else {
                                    d5 = -0.35d;
                                }
                                d4 += d5;
                            }
                            dB = q46.b(d4, 0.0d, 1.0d);
                        } else {
                            arrayList6 = arrayList2;
                        }
                        d4 = 1.0d;
                        if (str3 != null) {
                            numK2 = j24.k(str3);
                            if (numK2 != null) {
                                iIntValue = numK2.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            numK3 = j24.k(str6);
                            if (numK3 != null) {
                                iIntValue2 = numK3.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            iAbs = Math.abs(iIntValue - iIntValue2);
                            if (iAbs == 0) {
                                d5 = 0.15d;
                            } else if (iAbs <= 1) {
                                d5 = 0.05d;
                            } else {
                                d5 = -0.35d;
                            }
                            d4 += d5;
                        }
                        dB = q46.b(d4, 0.0d, 1.0d);
                    }
                    if (dB > d2) {
                        d2 = dB;
                        item = item3;
                        arrayList2 = arrayList6;
                        i6 = 1;
                    } else {
                        arrayList2 = arrayList6;
                        i6 = 1;
                    }
                }
                arrayList3 = arrayList2;
                if (d2 >= 0.75d) {
                    return item;
                }
                item2 = (AppAdapter.Item) ic0.V(arrayList3);
                if (item2 == null) {
                    return null;
                }
                z2 = item2 instanceof Movie;
                if (z2) {
                    released2 = ((Movie) item2).getReleased();
                    if (released2 != null) {
                        num5 = new Integer(released2.get(1));
                    } else {
                        num5 = null;
                    }
                } else if (item2 instanceof TvShow) {
                    num5 = null;
                } else {
                    num5 = null;
                }
                if (str3 != null) {
                    numK = j24.k(str3);
                } else {
                    numK = null;
                }
                if (numK == null) {
                }
                if (num5 == null) {
                    if (z2) {
                        title2 = ((Movie) item2).getTitle();
                    } else {
                        if (!(item2 instanceof TvShow)) {
                            return null;
                        }
                        title2 = ((TvShow) item2).getTitle();
                    }
                    zd3Var.getClass();
                    if (!xv1.a(k(str4), k(title2))) {
                        List listZ7 = c24.Z(k(str4), new char[]{' '}, 6);
                        arrayList4 = new ArrayList();
                        while (r3.hasNext()) {
                            if (!c24.J((String) obj4)) {
                                arrayList4.add(obj4);
                            }
                        }
                        setB0 = ic0.B0(arrayList4);
                        List listZ8 = c24.Z(k(title2), new char[]{' '}, 6);
                        arrayList5 = new ArrayList();
                        while (r2.hasNext()) {
                            if (!c24.J((String) obj5)) {
                                arrayList5.add(obj5);
                            }
                        }
                        Set setB4 = ic0.B0(arrayList5);
                        if (setB0.isEmpty()) {
                            size3 = 0.0d;
                        } else {
                            size3 = 0.0d;
                        }
                        if (size3 < 0.5d) {
                            return null;
                        }
                    }
                }
                zd3Var.getClass();
                if (z2) {
                    title = ((Movie) item2).getTitle();
                } else if (item2 instanceof TvShow) {
                    title = ((TvShow) item2).getTitle();
                }
                if (j(str4, title)) {
                    return null;
                }
                return item2;
            }
        }
        if (objA instanceof dm3) {
            objA = null;
        }
        list = (List) objA;
        if (list == null) {
            list = j21.R;
        }
        if (list.isEmpty()) {
            return null;
        }
        arrayList = new ArrayList();
        while (r0.hasNext()) {
            item4 = (AppAdapter.Item) obj2;
            if (z) {
                z4 = item4 instanceof TvShow;
            } else {
                z4 = item4 instanceof Movie;
            }
            if (z4) {
                arrayList.add(obj2);
            }
        }
        arrayList2 = new ArrayList();
        size = arrayList.size();
        i2 = 0;
        while (true) {
            title = "";
            if (i2 >= size) {
                break;
                break;
            }
            obj = arrayList.get(i2);
            i2++;
            AppAdapter.Item item9 = (AppAdapter.Item) obj;
            if (z || num3 == null || num4 == null) {
                z3 = true;
            } else {
                TvShow tvShow5 = item9 instanceof TvShow ? (TvShow) item9 : null;
                String title11 = tvShow5 != null ? tvShow5.getTitle() : null;
                b92 b92VarB = i.b(title11 != null ? title11 : "");
                if (b92VarB == null || (Integer.parseInt((String) ((z82) b92VarB.a()).get(1)) == num3.intValue() && Integer.parseInt((String) ((z82) b92VarB.a()).get(2)) == num4.intValue())) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
            if (z3) {
                arrayList2.add(obj);
            }
        }
        size2 = arrayList2.size();
        item = null;
        i3 = 0;
        d2 = 0.0d;
        while (i3 < size2) {
            Object obj9 = arrayList2.get(i3);
            i3++;
            item3 = (AppAdapter.Item) obj9;
            if (item3 instanceof Movie) {
                Movie movie5 = (Movie) item3;
                String title12 = movie5.getTitle();
                released4 = movie5.getReleased();
                if (released4 != null) {
                    d3 = 0.5d;
                    string2 = new Integer(released4.get(i6)).toString();
                } else {
                    d3 = 0.5d;
                    string2 = null;
                }
                qw2Var = new qw2(title12, string2);
            } else {
                d3 = 0.5d;
                if (item3 instanceof TvShow) {
                    TvShow tvShow6 = (TvShow) item3;
                    String title13 = tvShow6.getTitle();
                    released3 = tvShow6.getReleased();
                    if (released3 != null) {
                        string = new Integer(released3.get(i6)).toString();
                    } else {
                        string = null;
                    }
                    qw2Var = new qw2(title13, string);
                } else {
                    arrayList6 = arrayList2;
                }
                arrayList2 = arrayList6;
                i6 = 1;
            }
            str5 = (String) qw2Var.R;
            str6 = (String) qw2Var.S;
            zd3Var.getClass();
            strK = k(str4);
            strK2 = k(str5);
            if (strK.length() == 0 && strK2.length() != 0) {
                if (strK.equals(strK2)) {
                    arrayList6 = arrayList2;
                    if (!o(strK).equals(o(strK2))) {
                        if (j(str4, str5)) {
                            d4 = d3;
                        } else if (!k24.u(strK2, strK, false) && !strK2.equals(strK) && (str6 == null || c24.J(str6))) {
                            d4 = 0.7d;
                        } else if (!k24.u(strK2, strK, false) || k24.u(strK, strK2, false)) {
                            d4 = 0.8d;
                        } else {
                            if (c24.w(strK2, strK, false) || c24.w(strK, strK2, false)) {
                                d4 = 0.7d;
                            }
                            if (dB > d2) {
                                d2 = dB;
                                item = item3;
                                arrayList2 = arrayList6;
                                i6 = 1;
                            } else {
                                arrayList2 = arrayList6;
                                i6 = 1;
                            }
                        }
                    }
                    if (str3 != null && !c24.J(str3) && str6 != null && !c24.J(str6)) {
                        numK2 = j24.k(str3);
                        if (numK2 != null) {
                            iIntValue = numK2.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        numK3 = j24.k(str6);
                        if (numK3 != null) {
                            iIntValue2 = numK3.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        iAbs = Math.abs(iIntValue - iIntValue2);
                        if (iAbs == 0) {
                            d5 = 0.15d;
                        } else if (iAbs <= 1) {
                            d5 = 0.05d;
                        } else {
                            d5 = -0.35d;
                        }
                        d4 += d5;
                    }
                    dB = q46.b(d4, 0.0d, 1.0d);
                    if (dB > d2) {
                        d2 = dB;
                        item = item3;
                        arrayList2 = arrayList6;
                        i6 = 1;
                    } else {
                        arrayList2 = arrayList6;
                        i6 = 1;
                    }
                } else {
                    arrayList6 = arrayList2;
                }
                d4 = 1.0d;
                if (str3 != null) {
                    numK2 = j24.k(str3);
                    if (numK2 != null) {
                        iIntValue = numK2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    numK3 = j24.k(str6);
                    if (numK3 != null) {
                        iIntValue2 = numK3.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    iAbs = Math.abs(iIntValue - iIntValue2);
                    if (iAbs == 0) {
                        d5 = 0.15d;
                    } else if (iAbs <= 1) {
                        d5 = 0.05d;
                    } else {
                        d5 = -0.35d;
                    }
                    d4 += d5;
                }
                dB = q46.b(d4, 0.0d, 1.0d);
                if (dB > d2) {
                    d2 = dB;
                    item = item3;
                    arrayList2 = arrayList6;
                    i6 = 1;
                } else {
                    arrayList2 = arrayList6;
                    i6 = 1;
                }
            } else {
                arrayList6 = arrayList2;
            }
            dB = 0.0d;
            if (dB > d2) {
                d2 = dB;
                item = item3;
                arrayList2 = arrayList6;
                i6 = 1;
            } else {
                arrayList2 = arrayList6;
                i6 = 1;
            }
        }
        arrayList3 = arrayList2;
        if (d2 >= 0.75d) {
            return item;
        }
        item2 = (AppAdapter.Item) ic0.V(arrayList3);
        if (item2 == null) {
            return null;
        }
        z2 = item2 instanceof Movie;
        if (z2) {
            released2 = ((Movie) item2).getReleased();
            if (released2 != null) {
                num5 = new Integer(released2.get(1));
            } else {
                num5 = null;
            }
        } else if ((item2 instanceof TvShow) || (released = ((TvShow) item2).getReleased()) == null) {
            num5 = null;
        } else {
            num5 = new Integer(released.get(1));
        }
        if (str3 != null) {
            numK = j24.k(str3);
        } else {
            numK = null;
        }
        if (numK == null && num5 != null && Math.abs(numK.intValue() - num5.intValue()) > 1) {
            return null;
        }
        if (num5 == null) {
            if (z2) {
                title2 = ((Movie) item2).getTitle();
            } else {
                if (!(item2 instanceof TvShow)) {
                    return null;
                }
                title2 = ((TvShow) item2).getTitle();
            }
            zd3Var.getClass();
            if (!xv1.a(k(str4), k(title2))) {
                List listZ9 = c24.Z(k(str4), new char[]{' '}, 6);
                arrayList4 = new ArrayList();
                while (r3.hasNext()) {
                    if (!c24.J((String) obj4)) {
                        arrayList4.add(obj4);
                    }
                }
                setB0 = ic0.B0(arrayList4);
                List listZ10 = c24.Z(k(title2), new char[]{' '}, 6);
                arrayList5 = new ArrayList();
                while (r2.hasNext()) {
                    if (!c24.J((String) obj5)) {
                        arrayList5.add(obj5);
                    }
                }
                Set setB5 = ic0.B0(arrayList5);
                if (setB0.isEmpty() || setB5.isEmpty()) {
                    size3 = 0.0d;
                } else {
                    size3 = ((double) ic0.X(setB0, setB5).size()) / ((double) ic0.C0(setB0, setB5).size());
                }
                if (size3 < 0.5d) {
                    return null;
                }
            }
        }
        zd3Var.getClass();
        if (z2) {
            title = ((Movie) item2).getTitle();
        } else if (item2 instanceof TvShow) {
            title = ((TvShow) item2).getTitle();
        }
        if (j(str4, title)) {
            return null;
        }
        return item2;
    }
}
