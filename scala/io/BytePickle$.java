// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BytePickle.scala

package scala.io;

import scala.*;
import scala.collection.LinearSeqOptimized;
import scala.collection.TraversableOnce;
import scala.collection.immutable.List;
import scala.collection.immutable.Nil$;
import scala.collection.mutable.*;
import scala.reflect.ClassTag$;
import scala.runtime.*;

// Referenced classes of package scala.io:
//            BytePickle, Codec$

/**
 * @deprecated Class BytePickle$ is deprecated
 */

public final class BytePickle$
{

    public byte[] pickle(BytePickle.SPU p, Object a)
    {
        return p.appP(a, new BytePickle.PicklerState(new byte[0], new BytePickle.PicklerEnv())).stream();
    }

    public Object unpickle(BytePickle.SPU p, byte stream[])
    {
        return p.appU(new BytePickle.UnPicklerState(stream, new BytePickle.UnPicklerEnv()))._1();
    }

    public byte[] upickle(BytePickle.PU p, Object a)
    {
        return p.appP(a, new byte[0]);
    }

    public Object uunpickle(BytePickle.PU p, byte stream[])
    {
        return p.appU(stream)._1();
    }

    public BytePickle.PU refDef()
    {
        return new BytePickle.PU() {

            public byte[] appP(BytePickle.RefDef b, byte s[])
            {
label0:
                {
                    byte abyte0[];
                    if(b instanceof BytePickle.Ref)
                    {
                        abyte0 = (byte[])Array$.MODULE$.concat(Predef$.MODULE$.wrapRefArray((Object[])(new byte[][] {
                            s, (byte[])Array$.MODULE$.apply(Predef$.MODULE$.wrapByteArray(new byte[] {
                                0
                            }), ClassTag$.MODULE$.Byte())
                        })), ClassTag$.MODULE$.Byte());
                    } else
                    {
                        if(!(b instanceof BytePickle.Def))
                            break label0;
                        abyte0 = (byte[])Array$.MODULE$.concat(Predef$.MODULE$.wrapRefArray((Object[])(new byte[][] {
                            s, (byte[])Array$.MODULE$.apply(Predef$.MODULE$.wrapByteArray(new byte[] {
                                1
                            }), ClassTag$.MODULE$.Byte())
                        })), ClassTag$.MODULE$.Byte());
                    }
                    return abyte0;
                }
                throw new MatchError(b);
            }

            public Tuple2 appU(byte s[])
            {
                return s[0] != 0 ? new Tuple2(new BytePickle.Def(), Predef$.MODULE$.byteArrayOps(s).slice(1, s.length)) : new Tuple2(new BytePickle.Ref(), Predef$.MODULE$.byteArrayOps(s).slice(1, s.length));
            }

            public volatile byte[] appP(Object a, byte state[])
            {
                return appP((BytePickle.RefDef)a, state);
            }

        }
;
    }

    public int REF()
    {
        return REF;
    }

    public int DEF()
    {
        return DEF;
    }

    public BytePickle.PU unat()
    {
        return new BytePickle.PU() {

            public byte[] appP(int n, byte s[])
            {
                return (byte[])Array$.MODULE$.concat(Predef$.MODULE$.wrapRefArray((Object[])(new byte[][] {
                    s, BytePickle$.MODULE$.nat2Bytes(n)
                })), ClassTag$.MODULE$.Byte());
            }

            public Tuple2 appU(byte s[])
            {
                IntRef num = new IntRef(0);
                return new Tuple2(BoxesRunTime.boxToInteger(readNat$1(s, num)), Predef$.MODULE$.byteArrayOps(s).slice(num.elem, s.length));
            }

            public volatile byte[] appP(Object a, byte state[])
            {
                return appP(BoxesRunTime.unboxToInt(a), state);
            }

            private final int readNat$1(byte s$1[], IntRef num$1)
            {
                int x = 0;
                int b;
                do
                {
                    b = s$1[num$1.elem];
                    num$1.elem = num$1.elem + 1;
                    x = (x << 7) + (b & 0x7f);
                } while((b & 0x80) != 0);
                return x;
            }

        }
;
    }

    public BytePickle.SPU share(BytePickle.SPU pa)
    {
        return new BytePickle.SPU(pa) {

            public BytePickle.PicklerState appP(Object v, BytePickle.PicklerState state)
            {
                BytePickle.PicklerEnv pe;
                Option option;
                pe = state.dict();
                option = pe.get(v);
                None$.MODULE$;
                if(None$.MODULE$ != null)
                    break MISSING_BLOCK_LABEL_30;
                JVM INSTR pop ;
                if(option != null)
                    break MISSING_BLOCK_LABEL_100;
                break MISSING_BLOCK_LABEL_38;
                option;
                equals();
                JVM INSTR ifeq 100;
                   goto _L1 _L2
_L1:
                break MISSING_BLOCK_LABEL_38;
_L2:
                break MISSING_BLOCK_LABEL_100;
                byte sPrime[] = BytePickle$.MODULE$.refDef().appP(new BytePickle.Def(), state.stream());
                int l = pe.nextLoc();
                BytePickle.PicklerState sPrimePrime = pa$1.appP(v, new BytePickle.PicklerState(sPrime, pe));
                pe.update(v, BoxesRunTime.boxToInteger(l));
                return sPrimePrime;
                if(option instanceof Some)
                {
                    Some some = (Some)option;
                    byte sPrime[] = BytePickle$.MODULE$.refDef().appP(new BytePickle.Ref(), state.stream());
                    return new BytePickle.PicklerState(BytePickle$.MODULE$.unat().appP(some.x(), sPrime), pe);
                } else
                {
                    throw new MatchError(option);
                }
            }

            public Tuple2 appU(BytePickle.UnPicklerState state)
            {
                Tuple2 res2;
                BytePickle.UnPicklerEnv upe;
                Option option;
                BytePickle.RefDef refdef;
                upe = state.dict();
                Tuple2 res = BytePickle$.MODULE$.refDef().appU(state.stream());
                refdef = (BytePickle.RefDef)res._1();
                if(refdef instanceof BytePickle.Def)
                {
                    int l = upe.nextLoc();
                    Tuple2 res2 = pa$1.appU(new BytePickle.UnPicklerState((byte[])res._2(), upe));
                    upe.update(BoxesRunTime.boxToInteger(l), res2._1());
                    return res2;
                }
                if(!(refdef instanceof BytePickle.Ref))
                    break MISSING_BLOCK_LABEL_216;
                res2 = BytePickle$.MODULE$.unat().appU((byte[])res._2());
                option = upe.get(BoxesRunTime.boxToInteger(res2._1$mcI$sp()));
                None$.MODULE$;
                if(None$.MODULE$ != null)
                    break MISSING_BLOCK_LABEL_143;
                JVM INSTR pop ;
                if(option != null)
                    break MISSING_BLOCK_LABEL_161;
                break MISSING_BLOCK_LABEL_151;
                option;
                equals();
                JVM INSTR ifeq 161;
                   goto _L1 _L2
_L1:
                break MISSING_BLOCK_LABEL_151;
_L2:
                break MISSING_BLOCK_LABEL_161;
                throw new IllegalArgumentException("invalid unpickler environment");
                if(option instanceof Some)
                {
                    Some some = (Some)option;
                    return new Tuple2(some.x(), new BytePickle.UnPicklerState((byte[])res2._2(), upe));
                } else
                {
                    throw new MatchError(option);
                }
                throw new MatchError(refdef);
            }

            private final BytePickle.SPU pa$1;

            public 
            {
                this.pa$1 = pa$1;
                super();
            }
        }
;
    }

    public BytePickle.PU ulift(Object x)
    {
        return new BytePickle.PU(x) {

            public byte[] appP(Object a, byte state[])
            {
                Object obj;
                if((obj = x$4) != a ? obj != null ? (obj instanceof Number) ? BoxesRunTime.equalsNumObject((Number)obj, a) : (obj instanceof Character) ? BoxesRunTime.equalsCharObject((Character)obj, a) : obj.equals(a) : false : true)
                    return state;
                else
                    throw new IllegalArgumentException((new StringBuilder()).append("value to be pickled (").append(a).append(") != ").append(x$4).toString());
            }

            public Tuple2 appU(byte state[])
            {
                return new Tuple2(x$4, state);
            }

            private final Object x$4;

            public 
            {
                this.x$4 = x$4;
                super();
            }
        }
;
    }

    public BytePickle.SPU lift(Object x)
    {
        return new BytePickle.SPU(x) {

            public BytePickle.PicklerState appP(Object a, BytePickle.PicklerState state)
            {
                Object obj;
                return ((obj = x$5) != a ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, a) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, a) : !obj.equals(a) : true : false) ? state : state;
            }

            public Tuple2 appU(BytePickle.UnPicklerState state)
            {
                return new Tuple2(x$5, state);
            }

            private final Object x$5;

            public 
            {
                this.x$5 = x$5;
                super();
            }
        }
;
    }

    public BytePickle.PU usequ(Function1 f, BytePickle.PU pa, Function1 k)
    {
        return new BytePickle.PU(f, pa, k) {

            public byte[] appP(Object b, byte s[])
            {
                Object a = f$1.apply(b);
                byte sPrime[] = pa$2.appP(a, s);
                BytePickle.PU pb = (BytePickle.PU)k$1.apply(a);
                byte sPrimePrime[] = pb.appP(b, sPrime);
                return sPrimePrime;
            }

            public Tuple2 appU(byte s[])
            {
                Tuple2 resPa = pa$2.appU(s);
                Object a = resPa._1();
                byte sPrime[] = (byte[])resPa._2();
                BytePickle.PU pb = (BytePickle.PU)k$1.apply(a);
                return pb.appU(sPrime);
            }

            private final Function1 f$1;
            private final BytePickle.PU pa$2;
            private final Function1 k$1;

            public 
            {
                this.f$1 = f$1;
                this.pa$2 = pa$2;
                this.k$1 = k$1;
                super();
            }
        }
;
    }

    public BytePickle.SPU sequ(Function1 f, BytePickle.SPU pa, Function1 k)
    {
        return new BytePickle.SPU(f, pa, k) {

            public BytePickle.PicklerState appP(Object b, BytePickle.PicklerState s)
            {
                Object a = f$2.apply(b);
                BytePickle.PicklerState sPrime = pa$3.appP(a, s);
                BytePickle.SPU pb = (BytePickle.SPU)k$2.apply(a);
                return pb.appP(b, sPrime);
            }

            public Tuple2 appU(BytePickle.UnPicklerState s)
            {
                Tuple2 resPa = pa$3.appU(s);
                Object a = resPa._1();
                BytePickle.UnPicklerState sPrime = (BytePickle.UnPicklerState)resPa._2();
                BytePickle.SPU pb = (BytePickle.SPU)k$2.apply(a);
                return pb.appU(sPrime);
            }

            private final Function1 f$2;
            private final BytePickle.SPU pa$3;
            private final Function1 k$2;

            public 
            {
                this.f$2 = f$2;
                this.pa$3 = pa$3;
                this.k$2 = k$2;
                super();
            }
        }
;
    }

    public BytePickle.PU upair(BytePickle.PU pa, BytePickle.PU pb)
    {
        Serializable serializable1 = new Serializable(pb) {

            public final BytePickle.PU apply(Object x)
            {
                return BytePickle$.MODULE$.usequ(new Serializable() {

                    public final Object apply(Tuple2 p)
                    {
                        return BytePickle$.MODULE$.scala$io$BytePickle$$snd$1(p);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply((Tuple2)v1);
                    }

                    public static final long serialVersionUID = 0L;

                }
, pb$1, new Serializable(x) {

                    public final BytePickle.PU apply(Object y)
                    {
                        return BytePickle$.MODULE$.ulift(new Tuple2(x$6, y));
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply(v1);
                    }

                    public static final long serialVersionUID = 0L;
                    private final Object x$6;

                    public 
                    {
                        this.x$6 = x$6;
                        super();
                    }
                }
);
            }

            public final volatile Object apply(Object v1)
            {
                return apply(v1);
            }

            public static final long serialVersionUID = 0L;
            private final BytePickle.PU pb$1;

            public 
            {
                this.pb$1 = pb$1;
                super();
            }
        }
;
        Serializable serializable = new anonfun.upair._cls1();
        return new anon._cls6(serializable, pa, serializable1);
    }

    public BytePickle.SPU pair(BytePickle.SPU pa, BytePickle.SPU pb)
    {
        Serializable serializable1 = new Serializable(pb) {

            public final BytePickle.SPU apply(Object x)
            {
                return BytePickle$.MODULE$.sequ(new Serializable() {

                    public final Object apply(Tuple2 p)
                    {
                        return BytePickle$.MODULE$.scala$io$BytePickle$$snd$2(p);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply((Tuple2)v1);
                    }

                    public static final long serialVersionUID = 0L;

                }
, pb$2, new Serializable(x) {

                    public final BytePickle.SPU apply(Object y)
                    {
                        return BytePickle$.MODULE$.lift(new Tuple2(x$7, y));
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply(v1);
                    }

                    public static final long serialVersionUID = 0L;
                    private final Object x$7;

                    public 
                    {
                        this.x$7 = x$7;
                        super();
                    }
                }
);
            }

            public final volatile Object apply(Object v1)
            {
                return apply(v1);
            }

            public static final long serialVersionUID = 0L;
            private final BytePickle.SPU pb$2;

            public 
            {
                this.pb$2 = pb$2;
                super();
            }
        }
;
        Serializable serializable = new anonfun.pair._cls1();
        return new anon._cls7(serializable, pa, serializable1);
    }

    public BytePickle.SPU triple(BytePickle.SPU pa, BytePickle.SPU pb, BytePickle.SPU pc)
    {
        Serializable serializable1 = new Serializable(pb, pc) {

            public final BytePickle.SPU apply(Object x)
            {
                return BytePickle$.MODULE$.sequ(new Serializable() {

                    public final Object apply(Tuple3 p)
                    {
                        return BytePickle$.MODULE$.scala$io$BytePickle$$snd$3(p);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply((Tuple3)v1);
                    }

                    public static final long serialVersionUID = 0L;

                }
, pb$3, new Serializable(x) {

                    public final BytePickle.SPU apply(Object y)
                    {
                        return BytePickle$.MODULE$.sequ(new Serializable() {

                            public final Object apply(Tuple3 p)
                            {
                                return BytePickle$.MODULE$.scala$io$BytePickle$$trd$1(p);
                            }

                            public final volatile Object apply(Object v1)
                            {
                                return apply((Tuple3)v1);
                            }

                            public static final long serialVersionUID = 0L;

                        }
, $outer._fld1, new Serializable(y) {

                            public final BytePickle.SPU apply(Object z)
                            {
                                return BytePickle$.MODULE$.lift(new Tuple3($outer._fld8, y$1, z));
                            }

                            public final volatile Object apply(Object v1)
                            {
                                return apply(v1);
                            }

                            public static final long serialVersionUID = 0L;
                            private final .anonfun.apply._cls6 $outer;
                            private final Object y$1;

                        public 
                        {
                            if(.anonfun.apply._cls6.this == null)
                            {
                                throw new NullPointerException();
                            } else
                            {
                                this.$outer = .anonfun.apply._cls6.this;
                                this.y$1 = y$1;
                                super();
                                return;
                            }
                        }
                        }
);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply(v1);
                    }

                    public static final long serialVersionUID = 0L;
                    private final anonfun.triple._cls2 $outer;
                    public final Object x$8;

                    public 
                    {
                        if(anonfun.triple._cls2.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = anonfun.triple._cls2.this;
                            this.x$8 = x$8;
                            super();
                            return;
                        }
                    }
                }
);
            }

            public final volatile Object apply(Object v1)
            {
                return apply(v1);
            }

            public static final long serialVersionUID = 0L;
            private final BytePickle.SPU pb$3;
            public final BytePickle.SPU pc$1;

            public 
            {
                this.pb$3 = pb$3;
                this.pc$1 = pc$1;
                super();
            }
        }
;
        Serializable serializable = new anonfun.triple._cls1();
        return new anon._cls7(serializable, pa, serializable1);
    }

    public BytePickle.PU uwrap(Function1 i, Function1 j, BytePickle.PU pa)
    {
        Serializable serializable = new Serializable(i) {

            public final BytePickle.PU apply(Object x)
            {
                return BytePickle$.MODULE$.ulift(i$1.apply(x));
            }

            public final volatile Object apply(Object v1)
            {
                return apply(v1);
            }

            public static final long serialVersionUID = 0L;
            private final Function1 i$1;

            public 
            {
                this.i$1 = i$1;
                super();
            }
        }
;
        return new anon._cls6(j, pa, serializable);
    }

    public BytePickle.SPU wrap(Function1 i, Function1 j, BytePickle.SPU pa)
    {
        Serializable serializable = new Serializable(i) {

            public final BytePickle.SPU apply(Object x)
            {
                return BytePickle$.MODULE$.lift(i$2.apply(x));
            }

            public final volatile Object apply(Object v1)
            {
                return apply(v1);
            }

            public static final long serialVersionUID = 0L;
            private final Function1 i$2;

            public 
            {
                this.i$2 = i$2;
                super();
            }
        }
;
        return new anon._cls7(j, pa, serializable);
    }

    public byte[] appendByte(byte a[], int b)
    {
        return (byte[])Array$.MODULE$.concat(Predef$.MODULE$.wrapRefArray((Object[])(new byte[][] {
            a, new byte[] {
                (byte)b
            }
        })), ClassTag$.MODULE$.Byte());
    }

    public byte[] nat2Bytes(int x)
    {
        ArrayBuffer buf = new ArrayBuffer();
        int y = x >>> 7;
        if(y != 0)
            writeNatPrefix$1(y, buf);
        buf.$plus$eq(BoxesRunTime.boxToByte((byte)(x & 0x7f)));
        return (byte[])buf.toArray(ClassTag$.MODULE$.Byte());
    }

    public BytePickle.SPU nat()
    {
        return new BytePickle.SPU() {

            public BytePickle.PicklerState appP(int n, BytePickle.PicklerState s)
            {
                return new BytePickle.PicklerState((byte[])Array$.MODULE$.concat(Predef$.MODULE$.wrapRefArray((Object[])(new byte[][] {
                    s.stream(), BytePickle$.MODULE$.nat2Bytes(n)
                })), ClassTag$.MODULE$.Byte()), s.dict());
            }

            public Tuple2 appU(BytePickle.UnPicklerState s)
            {
                IntRef num = new IntRef(0);
                return new Tuple2(BoxesRunTime.boxToInteger(readNat$2(s, num)), new BytePickle.UnPicklerState((byte[])Predef$.MODULE$.byteArrayOps(s.stream()).slice(num.elem, s.stream().length), s.dict()));
            }

            public volatile BytePickle.PicklerState appP(Object a, BytePickle.PicklerState state)
            {
                return appP(BoxesRunTime.unboxToInt(a), state);
            }

            private final int readNat$2(BytePickle.UnPicklerState s$2, IntRef num$2)
            {
                int x = 0;
                int b;
                do
                {
                    b = s$2.stream()[num$2.elem];
                    num$2.elem = num$2.elem + 1;
                    x = (x << 7) + (b & 0x7f);
                } while((b & 0x80) != 0);
                return x;
            }

        }
;
    }

    public BytePickle.SPU _mthbyte()
    {
        return new BytePickle.SPU() {

            public BytePickle.PicklerState appP(byte b, BytePickle.PicklerState s)
            {
                return new BytePickle.PicklerState((byte[])Array$.MODULE$.concat(Predef$.MODULE$.wrapRefArray((Object[])(new byte[][] {
                    s.stream(), new byte[] {
                        b
                    }
                })), ClassTag$.MODULE$.Byte()), s.dict());
            }

            public Tuple2 appU(BytePickle.UnPicklerState s)
            {
                return new Tuple2(BoxesRunTime.boxToByte(s.stream()[0]), new BytePickle.UnPicklerState((byte[])Predef$.MODULE$.byteArrayOps(s.stream()).slice(1, s.stream().length), s.dict()));
            }

            public volatile BytePickle.PicklerState appP(Object a, BytePickle.PicklerState state)
            {
                return appP(BoxesRunTime.unboxToByte(a), state);
            }

        }
;
    }

    public BytePickle.SPU string()
    {
        BytePickle.SPU spu = bytearray();
        Serializable serializable1 = new anonfun.string._cls2();
        Serializable serializable = new anonfun.string._cls1();
        Serializable serializable2 = new anonfun.wrap._cls1(serializable);
        BytePickle.SPU spu1 = new anon._cls7(serializable1, spu, serializable2);
        return new anon._cls3(spu1);
    }

    public BytePickle.SPU bytearray()
    {
        BytePickle.SPU spu = list(new anon._cls9());
        Serializable serializable1 = new anonfun.bytearray._cls2();
        Serializable serializable = new anonfun.bytearray._cls1();
        Serializable serializable2 = new anonfun.wrap._cls1(serializable);
        return new anon._cls7(serializable1, spu, serializable2);
    }

    public BytePickle.SPU bool()
    {
        BytePickle.SPU spu = new anon._cls8();
        Serializable serializable1 = new anonfun.bool._cls2();
        Serializable serializable = new anonfun.bool._cls1();
        Serializable serializable2 = new anonfun.wrap._cls1(serializable);
        return new anon._cls7(serializable1, spu, serializable2);
    }

    public BytePickle.PU ufixedList(BytePickle.PU pa, int n)
    {
        if(n != 0) goto _L2; else goto _L1
_L1:
        Nil$ nil$ = Nil$.MODULE$;
        new anon._cls4(nil$);
          goto _L3
_L2:
        Serializable serializable1;
        BytePickle.PU pu;
        Serializable serializable2;
        pu = upair(pa, ufixedList(pa, n - 1));
        serializable1 = new anonfun.ufixedList._cls2();
        Serializable serializable = new anonfun.ufixedList._cls1();
        serializable2 = new anonfun.uwrap._cls1(serializable);
        new anon._cls6(serializable1, pu, serializable2);
_L3:
        return;
    }

    public BytePickle.SPU fixedList(BytePickle.SPU pa, int n)
    {
        if(n != 0) goto _L2; else goto _L1
_L1:
        Nil$ nil$ = Nil$.MODULE$;
        new anon._cls5(nil$);
          goto _L3
_L2:
        Serializable serializable1;
        BytePickle.SPU spu;
        Serializable serializable2;
        spu = pair(pa, fixedList(pa, n - 1));
        serializable1 = new anonfun.fixedList._cls2();
        Serializable serializable = new anonfun.fixedList._cls1();
        serializable2 = new anonfun.wrap._cls1(serializable);
        new anon._cls7(serializable1, spu, serializable2);
_L3:
        return;
    }

    public BytePickle.SPU list(BytePickle.SPU pa)
    {
        Serializable serializable1 = new Serializable(pa) {

            public final BytePickle.SPU apply(int n)
            {
                return BytePickle$.MODULE$.fixedList(pa$4, n);
            }

            public final volatile Object apply(Object v1)
            {
                return apply(BoxesRunTime.unboxToInt(v1));
            }

            public static final long serialVersionUID = 0L;
            private final BytePickle.SPU pa$4;

            public 
            {
                this.pa$4 = pa$4;
                super();
            }
        }
;
        BytePickle.SPU spu = new anon._cls8();
        Serializable serializable = new anonfun.list._cls1();
        return new anon._cls7(serializable, spu, serializable1);
    }

    public BytePickle.PU ulist(BytePickle.PU pa)
    {
        Serializable serializable1 = new Serializable(pa) {

            public final BytePickle.PU apply(int n)
            {
                return BytePickle$.MODULE$.ufixedList(pa$5, n);
            }

            public final volatile Object apply(Object v1)
            {
                return apply(BoxesRunTime.unboxToInt(v1));
            }

            public static final long serialVersionUID = 0L;
            private final BytePickle.PU pa$5;

            public 
            {
                this.pa$5 = pa$5;
                super();
            }
        }
;
        BytePickle.PU pu = new anon._cls2();
        Serializable serializable = new anonfun.ulist._cls1();
        return new anon._cls6(serializable, pu, serializable1);
    }

    public BytePickle.SPU data(Function1 tag, List ps)
    {
        Serializable serializable = new Serializable(ps) {

            public final BytePickle.SPU apply(int x)
            {
                return (BytePickle.SPU)((Function0)ps$1.apply(x)).apply();
            }

            public final volatile Object apply(Object v1)
            {
                return apply(BoxesRunTime.unboxToInt(v1));
            }

            public static final long serialVersionUID = 0L;
            private final List ps$1;

            public 
            {
                this.ps$1 = ps$1;
                super();
            }
        }
;
        BytePickle.SPU spu = new anon._cls8();
        return new anon._cls7(tag, spu, serializable);
    }

    public final Object scala$io$BytePickle$$fst$1(Tuple2 p)
    {
        return p._1();
    }

    public final Object scala$io$BytePickle$$snd$1(Tuple2 p)
    {
        return p._2();
    }

    public final Object scala$io$BytePickle$$fst$2(Tuple2 p)
    {
        return p._1();
    }

    public final Object scala$io$BytePickle$$snd$2(Tuple2 p)
    {
        return p._2();
    }

    public final Object scala$io$BytePickle$$fst$3(Tuple3 p)
    {
        return p._1();
    }

    public final Object scala$io$BytePickle$$snd$3(Tuple3 p)
    {
        return p._2();
    }

    public final Object scala$io$BytePickle$$trd$1(Tuple3 p)
    {
        return p._3();
    }

    private final void writeNatPrefix$1(int x, ArrayBuffer buf$1)
    {
        int y = x >>> 7;
        if(y != 0)
            writeNatPrefix$1(y, buf$1);
        buf$1.$plus$eq(BoxesRunTime.boxToByte((byte)(x & 0x7f | 0x80)));
    }

    public final int scala$io$BytePickle$$toEnum$1(boolean b)
    {
        return b ? 1 : 0;
    }

    public final boolean scala$io$BytePickle$$fromEnum$1(int n)
    {
        return n != 0;
    }

    public final List scala$io$BytePickle$$pairToList$1(Tuple2 p)
    {
        Object obj = p._1();
        return ((List)p._2()).$colon$colon(obj);
    }

    public final Tuple2 scala$io$BytePickle$$listToPair$1(List l)
    {
        if(l instanceof scala.collection.immutable..colon.colon)
        {
            scala.collection.immutable..colon.colon colon = (scala.collection.immutable..colon.colon)l;
            return new Tuple2(colon.hd$1(), colon.tl$1());
        } else
        {
            throw new MatchError(l);
        }
    }

    public final List scala$io$BytePickle$$pairToList$2(Tuple2 p)
    {
        Object obj = p._1();
        return ((List)p._2()).$colon$colon(obj);
    }

    public final Tuple2 scala$io$BytePickle$$listToPair$2(List l)
    {
        if(l instanceof scala.collection.immutable..colon.colon)
        {
            scala.collection.immutable..colon.colon colon = (scala.collection.immutable..colon.colon)l;
            return new Tuple2(colon.hd$1(), colon.tl$1());
        } else
        {
            throw new MatchError(l);
        }
    }

    private BytePickle$()
    {
    }

    public static final BytePickle$ MODULE$ = this;
    private final int REF = 0;
    private final int DEF = 1;

    static 
    {
        new BytePickle$();
    }

    // Unreferenced inner class scala/io/BytePickle$$anonfun$pair$1

/* anonymous class */
    public static class anonfun.pair._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Tuple2 p)
        {
            return BytePickle$.MODULE$.scala$io$BytePickle$$fst$2(p);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Tuple2)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/io/BytePickle$$anonfun$bool$1

/* anonymous class */
    public static class anonfun.bool._cls1 extends scala.runtime.AbstractFunction1.mcZI.sp
        implements Serializable
    {

        public final boolean apply(int n)
        {
            return BytePickle$.MODULE$.scala$io$BytePickle$$fromEnum$1(n);
        }

        public boolean apply$mcZI$sp(int n)
        {
            return BytePickle$.MODULE$.scala$io$BytePickle$$fromEnum$1(n);
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToInt(v1)));
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/io/BytePickle$$anonfun$bool$2

/* anonymous class */
    public static class anonfun.bool._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final int apply(boolean b)
        {
            return BytePickle$.MODULE$.scala$io$BytePickle$$toEnum$1(b);
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToBoolean(v1)));
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/io/BytePickle$$anonfun$list$1

/* anonymous class */
    public static class anonfun.list._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final int apply(List l)
        {
            return l.length();
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToInteger(apply((List)v1));
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/io/BytePickle$$anonfun$upair$1

/* anonymous class */
    public static class anonfun.upair._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Tuple2 p)
        {
            return BytePickle$.MODULE$.scala$io$BytePickle$$fst$1(p);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Tuple2)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/io/BytePickle$$anonfun$ulist$1

/* anonymous class */
    public static class anonfun.ulist._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final int apply(List l)
        {
            return l.length();
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToInteger(apply((List)v1));
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/io/BytePickle$$anonfun$triple$1

/* anonymous class */
    public static class anonfun.triple._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Tuple3 p)
        {
            return BytePickle$.MODULE$.scala$io$BytePickle$$fst$3(p);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Tuple3)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/io/BytePickle$$anonfun$string$1

/* anonymous class */
    public static class anonfun.string._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final String apply(byte a[])
        {
            return Predef$.MODULE$.charArrayOps(Codec$.MODULE$.fromUTF8(a)).mkString();
        }

        public final volatile Object apply(Object v1)
        {
            return apply((byte[])v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/io/BytePickle$$anonfun$string$2

/* anonymous class */
    public static class anonfun.string._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final byte[] apply(String s)
        {
            return Codec$.MODULE$.toUTF8(s);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((String)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/io/BytePickle$$anonfun$bytearray$1

/* anonymous class */
    public static class anonfun.bytearray._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final byte[] apply(List l)
        {
            return (byte[])l.toArray(ClassTag$.MODULE$.Byte());
        }

        public final volatile Object apply(Object v1)
        {
            return apply((List)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/io/BytePickle$$anonfun$bytearray$2

/* anonymous class */
    public static class anonfun.bytearray._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final List apply(byte x$1[])
        {
            return Predef$.MODULE$.byteArrayOps(x$1).toList();
        }

        public final volatile Object apply(Object v1)
        {
            return apply((byte[])v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/io/BytePickle$$anonfun$fixedList$1

/* anonymous class */
    public static class anonfun.fixedList._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final List apply(Tuple2 p)
        {
            return BytePickle$.MODULE$.scala$io$BytePickle$$pairToList$2(p);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Tuple2)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/io/BytePickle$$anonfun$fixedList$2

/* anonymous class */
    public static class anonfun.fixedList._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final Tuple2 apply(List l)
        {
            return BytePickle$.MODULE$.scala$io$BytePickle$$listToPair$2(l);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((List)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/io/BytePickle$$anonfun$ufixedList$1

/* anonymous class */
    public static class anonfun.ufixedList._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final List apply(Tuple2 p)
        {
            return BytePickle$.MODULE$.scala$io$BytePickle$$pairToList$1(p);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Tuple2)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/io/BytePickle$$anonfun$ufixedList$2

/* anonymous class */
    public static class anonfun.ufixedList._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final Tuple2 apply(List l)
        {
            return BytePickle$.MODULE$.scala$io$BytePickle$$listToPair$1(l);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((List)v1);
        }

        public static final long serialVersionUID = 0L;

    }

}
