package e2;

import d2.q;
import java.io.IOException;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.ConcurrentModificationException;
import java.util.Currency;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class o {
    public static final u A;
    public static final e2.s B;
    public static final w C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e2.p f3092a = new e2.p(Class.class, new b2.t(new k()));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e2.p f3093b = new e2.p(BitSet.class, new b2.t(new v()));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final y f3094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e2.q f3095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e2.q f3096e;
    public static final e2.q f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e2.q f3097g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final e2.p f3098h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e2.p f3099i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e2.p f3100j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f3101k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final e2.p f3102l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final e2.q f3103m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final h f3104n;
    public static final i o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final e2.p f3105p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final e2.p f3106q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final e2.p f3107r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final e2.p f3108s;
    public static final e2.p t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final e2.s f3109u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final e2.p f3110v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final e2.p f3111w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final r f3112x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final e2.r f3113y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final e2.p f3114z;

    public class a extends b2.u<AtomicIntegerArray> {
        @Override // b2.u
        public final AtomicIntegerArray a(i2.a aVar) {
            ArrayList arrayList = new ArrayList();
            aVar.a();
            while (aVar.u()) {
                try {
                    arrayList.add(Integer.valueOf(aVar.B()));
                } catch (NumberFormatException e5) {
                    throw new b2.s(e5);
                }
            }
            aVar.h();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i5 = 0; i5 < size; i5++) {
                atomicIntegerArray.set(i5, ((Integer) arrayList.get(i5)).intValue());
            }
            return atomicIntegerArray;
        }

        @Override // b2.u
        public final void b(i2.b bVar, AtomicIntegerArray atomicIntegerArray) throws IOException {
            bVar.b();
            int length = atomicIntegerArray.length();
            for (int i5 = 0; i5 < length; i5++) {
                bVar.z(r6.get(i5));
            }
            bVar.h();
        }
    }

    public class a0 extends b2.u<Number> {
        @Override // b2.u
        public final Number a(i2.a aVar) {
            if (aVar.Y() == 9) {
                aVar.K();
                return null;
            }
            try {
                return Short.valueOf((short) aVar.B());
            } catch (NumberFormatException e5) {
                throw new b2.s(e5);
            }
        }

        @Override // b2.u
        public final void b(i2.b bVar, Number number) throws IOException {
            bVar.B(number);
        }
    }

    public class b extends b2.u<Number> {
        @Override // b2.u
        public final Number a(i2.a aVar) {
            if (aVar.Y() == 9) {
                aVar.K();
                return null;
            }
            try {
                return Long.valueOf(aVar.E());
            } catch (NumberFormatException e5) {
                throw new b2.s(e5);
            }
        }

        @Override // b2.u
        public final void b(i2.b bVar, Number number) throws IOException {
            bVar.B(number);
        }
    }

    public class b0 extends b2.u<Number> {
        @Override // b2.u
        public final Number a(i2.a aVar) {
            if (aVar.Y() == 9) {
                aVar.K();
                return null;
            }
            try {
                return Integer.valueOf(aVar.B());
            } catch (NumberFormatException e5) {
                throw new b2.s(e5);
            }
        }

        @Override // b2.u
        public final void b(i2.b bVar, Number number) throws IOException {
            bVar.B(number);
        }
    }

    public class c extends b2.u<Number> {
        @Override // b2.u
        public final Number a(i2.a aVar) {
            if (aVar.Y() != 9) {
                return Float.valueOf((float) aVar.A());
            }
            aVar.K();
            return null;
        }

        @Override // b2.u
        public final void b(i2.b bVar, Number number) throws IOException {
            bVar.B(number);
        }
    }

    public class c0 extends b2.u<AtomicInteger> {
        @Override // b2.u
        public final AtomicInteger a(i2.a aVar) {
            try {
                return new AtomicInteger(aVar.B());
            } catch (NumberFormatException e5) {
                throw new b2.s(e5);
            }
        }

        @Override // b2.u
        public final void b(i2.b bVar, AtomicInteger atomicInteger) throws IOException {
            bVar.z(atomicInteger.get());
        }
    }

    public class d extends b2.u<Number> {
        @Override // b2.u
        public final Number a(i2.a aVar) {
            if (aVar.Y() != 9) {
                return Double.valueOf(aVar.A());
            }
            aVar.K();
            return null;
        }

        @Override // b2.u
        public final void b(i2.b bVar, Number number) throws IOException {
            bVar.B(number);
        }
    }

    public class d0 extends b2.u<AtomicBoolean> {
        @Override // b2.u
        public final AtomicBoolean a(i2.a aVar) {
            return new AtomicBoolean(aVar.z());
        }

        @Override // b2.u
        public final void b(i2.b bVar, AtomicBoolean atomicBoolean) throws IOException {
            bVar.F(atomicBoolean.get());
        }
    }

    public class e extends b2.u<Number> {
        @Override // b2.u
        public final Number a(i2.a aVar) {
            int iY = aVar.Y();
            int iD = p.f.d(iY);
            if (iD == 5 || iD == 6) {
                return new d2.p(aVar.P());
            }
            if (iD != 8) {
                throw new b2.s("Expecting number, got: ".concat(androidx.activity.b.t(iY)));
            }
            aVar.K();
            return null;
        }

        @Override // b2.u
        public final void b(i2.b bVar, Number number) throws IOException {
            bVar.B(number);
        }
    }

    public static final class e0<T extends Enum<T>> extends b2.u<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashMap f3115a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final HashMap f3116b = new HashMap();

        public e0(Class<T> cls) {
            try {
                for (T t : cls.getEnumConstants()) {
                    String strName = t.name();
                    c2.b bVar = (c2.b) cls.getField(strName).getAnnotation(c2.b.class);
                    if (bVar != null) {
                        strName = bVar.value();
                        for (String str : bVar.alternate()) {
                            this.f3115a.put(str, t);
                        }
                    }
                    this.f3115a.put(strName, t);
                    this.f3116b.put(t, strName);
                }
            } catch (NoSuchFieldException e5) {
                throw new AssertionError(e5);
            }
        }

        @Override // b2.u
        public final Object a(i2.a aVar) {
            if (aVar.Y() != 9) {
                return (Enum) this.f3115a.get(aVar.P());
            }
            aVar.K();
            return null;
        }

        @Override // b2.u
        public final void b(i2.b bVar, Object obj) throws IOException {
            Enum r3 = (Enum) obj;
            bVar.E(r3 == null ? null : (String) this.f3116b.get(r3));
        }
    }

    public class f extends b2.u<Character> {
        @Override // b2.u
        public final Character a(i2.a aVar) {
            if (aVar.Y() == 9) {
                aVar.K();
                return null;
            }
            String strP = aVar.P();
            if (strP.length() == 1) {
                return Character.valueOf(strP.charAt(0));
            }
            throw new b2.s("Expecting character, got: ".concat(strP));
        }

        @Override // b2.u
        public final void b(i2.b bVar, Character ch) throws IOException {
            Character ch2 = ch;
            bVar.E(ch2 == null ? null : String.valueOf(ch2));
        }
    }

    public class g extends b2.u<String> {
        @Override // b2.u
        public final String a(i2.a aVar) {
            int iY = aVar.Y();
            if (iY != 9) {
                return iY == 8 ? Boolean.toString(aVar.z()) : aVar.P();
            }
            aVar.K();
            return null;
        }

        @Override // b2.u
        public final void b(i2.b bVar, String str) throws IOException {
            bVar.E(str);
        }
    }

    public class h extends b2.u<BigDecimal> {
        @Override // b2.u
        public final BigDecimal a(i2.a aVar) {
            if (aVar.Y() == 9) {
                aVar.K();
                return null;
            }
            try {
                return new BigDecimal(aVar.P());
            } catch (NumberFormatException e5) {
                throw new b2.s(e5);
            }
        }

        @Override // b2.u
        public final void b(i2.b bVar, BigDecimal bigDecimal) throws IOException {
            bVar.B(bigDecimal);
        }
    }

    public class i extends b2.u<BigInteger> {
        @Override // b2.u
        public final BigInteger a(i2.a aVar) {
            if (aVar.Y() == 9) {
                aVar.K();
                return null;
            }
            try {
                return new BigInteger(aVar.P());
            } catch (NumberFormatException e5) {
                throw new b2.s(e5);
            }
        }

        @Override // b2.u
        public final void b(i2.b bVar, BigInteger bigInteger) throws IOException {
            bVar.B(bigInteger);
        }
    }

    public class j extends b2.u<StringBuilder> {
        @Override // b2.u
        public final StringBuilder a(i2.a aVar) {
            if (aVar.Y() != 9) {
                return new StringBuilder(aVar.P());
            }
            aVar.K();
            return null;
        }

        @Override // b2.u
        public final void b(i2.b bVar, StringBuilder sb) throws IOException {
            StringBuilder sb2 = sb;
            bVar.E(sb2 == null ? null : sb2.toString());
        }
    }

    public class k extends b2.u<Class> {
        @Override // b2.u
        public final Class a(i2.a aVar) {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }

        @Override // b2.u
        public final void b(i2.b bVar, Class cls) {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?");
        }
    }

    public class l extends b2.u<StringBuffer> {
        @Override // b2.u
        public final StringBuffer a(i2.a aVar) {
            if (aVar.Y() != 9) {
                return new StringBuffer(aVar.P());
            }
            aVar.K();
            return null;
        }

        @Override // b2.u
        public final void b(i2.b bVar, StringBuffer stringBuffer) throws IOException {
            StringBuffer stringBuffer2 = stringBuffer;
            bVar.E(stringBuffer2 == null ? null : stringBuffer2.toString());
        }
    }

    public class m extends b2.u<URL> {
        @Override // b2.u
        public final URL a(i2.a aVar) {
            if (aVar.Y() == 9) {
                aVar.K();
            } else {
                String strP = aVar.P();
                if (!"null".equals(strP)) {
                    return new URL(strP);
                }
            }
            return null;
        }

        @Override // b2.u
        public final void b(i2.b bVar, URL url) throws IOException {
            URL url2 = url;
            bVar.E(url2 == null ? null : url2.toExternalForm());
        }
    }

    public class n extends b2.u<URI> {
        @Override // b2.u
        public final URI a(i2.a aVar) {
            if (aVar.Y() == 9) {
                aVar.K();
            } else {
                try {
                    String strP = aVar.P();
                    if (!"null".equals(strP)) {
                        return new URI(strP);
                    }
                } catch (URISyntaxException e5) {
                    throw new b2.n(e5);
                }
            }
            return null;
        }

        @Override // b2.u
        public final void b(i2.b bVar, URI uri) throws IOException {
            URI uri2 = uri;
            bVar.E(uri2 == null ? null : uri2.toASCIIString());
        }
    }

    /* JADX INFO: renamed from: e2.o$o, reason: collision with other inner class name */
    public class C0039o extends b2.u<InetAddress> {
        @Override // b2.u
        public final InetAddress a(i2.a aVar) {
            if (aVar.Y() != 9) {
                return InetAddress.getByName(aVar.P());
            }
            aVar.K();
            return null;
        }

        @Override // b2.u
        public final void b(i2.b bVar, InetAddress inetAddress) throws IOException {
            InetAddress inetAddress2 = inetAddress;
            bVar.E(inetAddress2 == null ? null : inetAddress2.getHostAddress());
        }
    }

    public class p extends b2.u<UUID> {
        @Override // b2.u
        public final UUID a(i2.a aVar) {
            if (aVar.Y() != 9) {
                return UUID.fromString(aVar.P());
            }
            aVar.K();
            return null;
        }

        @Override // b2.u
        public final void b(i2.b bVar, UUID uuid) throws IOException {
            UUID uuid2 = uuid;
            bVar.E(uuid2 == null ? null : uuid2.toString());
        }
    }

    public class q extends b2.u<Currency> {
        @Override // b2.u
        public final Currency a(i2.a aVar) {
            return Currency.getInstance(aVar.P());
        }

        @Override // b2.u
        public final void b(i2.b bVar, Currency currency) throws IOException {
            bVar.E(currency.getCurrencyCode());
        }
    }

    public class r implements b2.v {

        public class a extends b2.u<Timestamp> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ b2.u f3117a;

            public a(b2.u uVar) {
                this.f3117a = uVar;
            }

            @Override // b2.u
            public final Timestamp a(i2.a aVar) {
                Date date = (Date) this.f3117a.a(aVar);
                if (date != null) {
                    return new Timestamp(date.getTime());
                }
                return null;
            }

            @Override // b2.u
            public final void b(i2.b bVar, Timestamp timestamp) {
                this.f3117a.b(bVar, timestamp);
            }
        }

        @Override // b2.v
        public final <T> b2.u<T> a(b2.i iVar, h2.a<T> aVar) {
            if (aVar.f3364a != Timestamp.class) {
                return null;
            }
            iVar.getClass();
            return new a(iVar.f(new h2.a<>(Date.class)));
        }
    }

    public class s extends b2.u<Calendar> {
        @Override // b2.u
        public final Calendar a(i2.a aVar) {
            if (aVar.Y() == 9) {
                aVar.K();
                return null;
            }
            aVar.b();
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            int i9 = 0;
            int i10 = 0;
            while (aVar.Y() != 4) {
                String strF = aVar.F();
                int iB = aVar.B();
                if ("year".equals(strF)) {
                    i5 = iB;
                } else if ("month".equals(strF)) {
                    i6 = iB;
                } else if ("dayOfMonth".equals(strF)) {
                    i7 = iB;
                } else if ("hourOfDay".equals(strF)) {
                    i8 = iB;
                } else if ("minute".equals(strF)) {
                    i9 = iB;
                } else if ("second".equals(strF)) {
                    i10 = iB;
                }
            }
            aVar.k();
            return new GregorianCalendar(i5, i6, i7, i8, i9, i10);
        }

        @Override // b2.u
        public final void b(i2.b bVar, Calendar calendar) throws IOException {
            if (calendar == null) {
                bVar.u();
                return;
            }
            bVar.d();
            bVar.o("year");
            bVar.z(r4.get(1));
            bVar.o("month");
            bVar.z(r4.get(2));
            bVar.o("dayOfMonth");
            bVar.z(r4.get(5));
            bVar.o("hourOfDay");
            bVar.z(r4.get(11));
            bVar.o("minute");
            bVar.z(r4.get(12));
            bVar.o("second");
            bVar.z(r4.get(13));
            bVar.k();
        }
    }

    public class t extends b2.u<Locale> {
        @Override // b2.u
        public final Locale a(i2.a aVar) {
            if (aVar.Y() == 9) {
                aVar.K();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(aVar.P(), "_");
            String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            if (strNextToken2 == null && strNextToken3 == null) {
                return new Locale(strNextToken);
            }
            return strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
        }

        @Override // b2.u
        public final void b(i2.b bVar, Locale locale) throws IOException {
            Locale locale2 = locale;
            bVar.E(locale2 == null ? null : locale2.toString());
        }
    }

    public class u extends b2.u<b2.m> {
        @Override // b2.u
        public final /* bridge */ /* synthetic */ b2.m a(i2.a aVar) {
            return c(aVar);
        }

        @Override // b2.u
        public final /* bridge */ /* synthetic */ void b(i2.b bVar, b2.m mVar) {
            d(mVar, bVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static void d(b2.m mVar, i2.b bVar) throws IOException {
            if (mVar == null || (mVar instanceof b2.o)) {
                bVar.u();
                return;
            }
            boolean z5 = mVar instanceof b2.q;
            if (z5) {
                if (!z5) {
                    throw new IllegalStateException("Not a JSON Primitive: " + mVar);
                }
                b2.q qVar = (b2.q) mVar;
                Serializable serializable = qVar.f1916a;
                if (serializable instanceof Number) {
                    bVar.B(qVar.b());
                    return;
                } else if (serializable instanceof Boolean) {
                    bVar.F(qVar.a());
                    return;
                } else {
                    bVar.E(qVar.c());
                    return;
                }
            }
            boolean z6 = mVar instanceof b2.k;
            if (z6) {
                bVar.b();
                if (!z6) {
                    throw new IllegalStateException("Not a JSON Array: " + mVar);
                }
                Iterator<b2.m> it = ((b2.k) mVar).iterator();
                while (it.hasNext()) {
                    d(it.next(), bVar);
                }
                bVar.h();
                return;
            }
            boolean z7 = mVar instanceof b2.p;
            if (!z7) {
                throw new IllegalArgumentException("Couldn't write " + mVar.getClass());
            }
            bVar.d();
            if (!z7) {
                throw new IllegalStateException("Not a JSON Object: " + mVar);
            }
            d2.q qVar2 = d2.q.this;
            q.e eVar = qVar2.f.f2948e;
            int i5 = qVar2.f2936e;
            while (true) {
                q.e eVar2 = qVar2.f;
                if (!(eVar != eVar2)) {
                    bVar.k();
                    return;
                }
                if (eVar == eVar2) {
                    throw new NoSuchElementException();
                }
                if (qVar2.f2936e != i5) {
                    throw new ConcurrentModificationException();
                }
                q.e eVar3 = eVar.f2948e;
                bVar.o((String) eVar.f2949g);
                d((b2.m) eVar.f2950h, bVar);
                eVar = eVar3;
            }
        }

        public static b2.m c(i2.a aVar) {
            int iD = p.f.d(aVar.Y());
            if (iD != 0) {
                if (iD != 2) {
                    if (iD != 5) {
                        if (iD != 6) {
                            if (iD != 7) {
                                if (iD == 8) {
                                    aVar.K();
                                    return b2.o.f1914a;
                                }
                                throw new IllegalArgumentException();
                            }
                            return new b2.q(Boolean.valueOf(aVar.z()));
                        }
                        return new b2.q(new d2.p(aVar.P()));
                    }
                    return new b2.q(aVar.P());
                }
                b2.p pVar = new b2.p();
                aVar.b();
                while (aVar.u()) {
                    String strF = aVar.F();
                    b2.m mVarC = c(aVar);
                    if (mVarC == null) {
                        mVarC = b2.o.f1914a;
                    }
                    pVar.f1915a.put(strF, mVarC);
                }
                aVar.k();
                return pVar;
            }
            b2.k kVar = new b2.k();
            aVar.a();
            while (aVar.u()) {
                Object objC = c(aVar);
                if (objC == null) {
                    objC = b2.o.f1914a;
                }
                kVar.f1913a.add(objC);
            }
            aVar.h();
            return kVar;
        }
    }

    public class v extends b2.u<BitSet> {
        /* JADX WARN: Removed duplicated region for block: B:21:0x0045  */
        @Override // b2.u
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final BitSet a(i2.a aVar) {
            boolean z5;
            BitSet bitSet = new BitSet();
            aVar.a();
            int iY = aVar.Y();
            int i5 = 0;
            while (iY != 2) {
                int iD = p.f.d(iY);
                boolean z6 = true;
                if (iD == 5) {
                    String strP = aVar.P();
                    try {
                        if (Integer.parseInt(strP) == 0) {
                        }
                        z5 = z6;
                    } catch (NumberFormatException unused) {
                        throw new b2.s(androidx.activity.b.k("Error: Expecting: bitset number value (1, 0), Found: ", strP));
                    }
                } else if (iD == 6) {
                    if (aVar.B() == 0) {
                        z6 = false;
                    }
                    z5 = z6;
                } else {
                    if (iD != 7) {
                        throw new b2.s("Invalid bitset value type: ".concat(androidx.activity.b.t(iY)));
                    }
                    z5 = aVar.z();
                }
                if (z5) {
                    bitSet.set(i5);
                }
                i5++;
                iY = aVar.Y();
            }
            aVar.h();
            return bitSet;
        }

        @Override // b2.u
        public final void b(i2.b bVar, BitSet bitSet) throws IOException {
            BitSet bitSet2 = bitSet;
            bVar.b();
            int length = bitSet2.length();
            for (int i5 = 0; i5 < length; i5++) {
                bVar.z(bitSet2.get(i5) ? 1L : 0L);
            }
            bVar.h();
        }
    }

    public class w implements b2.v {
        @Override // b2.v
        public final <T> b2.u<T> a(b2.i iVar, h2.a<T> aVar) {
            Class<? super T> superclass = aVar.f3364a;
            if (!Enum.class.isAssignableFrom(superclass) || superclass == Enum.class) {
                return null;
            }
            if (!superclass.isEnum()) {
                superclass = superclass.getSuperclass();
            }
            return new e0(superclass);
        }
    }

    public class x extends b2.u<Boolean> {
        @Override // b2.u
        public final Boolean a(i2.a aVar) {
            int iY = aVar.Y();
            if (iY != 9) {
                return Boolean.valueOf(iY == 6 ? Boolean.parseBoolean(aVar.P()) : aVar.z());
            }
            aVar.K();
            return null;
        }

        @Override // b2.u
        public final void b(i2.b bVar, Boolean bool) throws IOException {
            bVar.A(bool);
        }
    }

    public class y extends b2.u<Boolean> {
        @Override // b2.u
        public final Boolean a(i2.a aVar) {
            if (aVar.Y() != 9) {
                return Boolean.valueOf(aVar.P());
            }
            aVar.K();
            return null;
        }

        @Override // b2.u
        public final void b(i2.b bVar, Boolean bool) throws IOException {
            Boolean bool2 = bool;
            bVar.E(bool2 == null ? "null" : bool2.toString());
        }
    }

    public class z extends b2.u<Number> {
        @Override // b2.u
        public final Number a(i2.a aVar) {
            if (aVar.Y() == 9) {
                aVar.K();
                return null;
            }
            try {
                return Byte.valueOf((byte) aVar.B());
            } catch (NumberFormatException e5) {
                throw new b2.s(e5);
            }
        }

        @Override // b2.u
        public final void b(i2.b bVar, Number number) throws IOException {
            bVar.B(number);
        }
    }

    static {
        x xVar = new x();
        f3094c = new y();
        f3095d = new e2.q(Boolean.TYPE, Boolean.class, xVar);
        f3096e = new e2.q(Byte.TYPE, Byte.class, new z());
        f = new e2.q(Short.TYPE, Short.class, new a0());
        f3097g = new e2.q(Integer.TYPE, Integer.class, new b0());
        f3098h = new e2.p(AtomicInteger.class, new b2.t(new c0()));
        f3099i = new e2.p(AtomicBoolean.class, new b2.t(new d0()));
        f3100j = new e2.p(AtomicIntegerArray.class, new b2.t(new a()));
        f3101k = new b();
        new c();
        new d();
        f3102l = new e2.p(Number.class, new e());
        f3103m = new e2.q(Character.TYPE, Character.class, new f());
        g gVar = new g();
        f3104n = new h();
        o = new i();
        f3105p = new e2.p(String.class, gVar);
        f3106q = new e2.p(StringBuilder.class, new j());
        f3107r = new e2.p(StringBuffer.class, new l());
        f3108s = new e2.p(URL.class, new m());
        t = new e2.p(URI.class, new n());
        f3109u = new e2.s(InetAddress.class, new C0039o());
        f3110v = new e2.p(UUID.class, new p());
        f3111w = new e2.p(Currency.class, new b2.t(new q()));
        f3112x = new r();
        f3113y = new e2.r(new s());
        f3114z = new e2.p(Locale.class, new t());
        u uVar = new u();
        A = uVar;
        B = new e2.s(b2.m.class, uVar);
        C = new w();
    }
}
