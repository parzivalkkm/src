// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BytePickle.scala

package scala.io;

import scala.*;
import scala.collection.*;
import scala.collection.immutable.List;
import scala.collection.mutable.*;
import scala.reflect.ClassTag$;
import scala.runtime.*;

// Referenced classes of package scala.io:
//            BytePickle$, Codec$

public final class BytePickle
{
    public static abstract class PU
    {

        public abstract byte[] appP(Object obj, byte abyte0[]);

        public abstract Tuple2 appU(byte abyte0[]);

        public PU()
        {
        }
    }

    public static abstract class SPU
    {

        public abstract PicklerState appP(Object obj, PicklerState picklerstate);

        public abstract Tuple2 appU(UnPicklerState unpicklerstate);

        public SPU()
        {
        }
    }

    public static class Ref extends RefDef
        implements Product, Serializable
    {

        public Ref copy()
        {
            return new Ref();
        }

        public String productPrefix()
        {
            return "Ref";
        }

        public int productArity()
        {
            return 0;
        }

        public Object productElement(int x$1)
        {
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof Ref;
        }

        public int hashCode()
        {
            return ScalaRunTime$.MODULE$._hashCode(this);
        }

        public String toString()
        {
            return ScalaRunTime$.MODULE$._toString(this);
        }

        public boolean equals(Object x$1)
        {
            boolean flag;
            if(x$1 instanceof Ref)
                flag = true;
            else
                flag = false;
            return flag && ((Ref)x$1).canEqual(this);
        }

        public Ref()
        {
            scala.Product.class.$init$(this);
        }
    }

    public static class Ref. extends AbstractFunction0
        implements Serializable
    {

        public final String toString()
        {
            return "Ref";
        }

        public Ref apply()
        {
            return new Ref();
        }

        public boolean unapply(Ref x$0)
        {
            return x$0 != null;
        }

        private Object readResolve()
        {
            return MODULE$;
        }

        public volatile Object apply()
        {
            return apply();
        }

        public static final Ref. MODULE$ = this;

        static 
        {
            new Ref.();
        }

        public Ref.()
        {
        }
    }

    public static class Def extends RefDef
        implements Product, Serializable
    {

        public Def copy()
        {
            return new Def();
        }

        public String productPrefix()
        {
            return "Def";
        }

        public int productArity()
        {
            return 0;
        }

        public Object productElement(int x$1)
        {
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof Def;
        }

        public int hashCode()
        {
            return ScalaRunTime$.MODULE$._hashCode(this);
        }

        public String toString()
        {
            return ScalaRunTime$.MODULE$._toString(this);
        }

        public boolean equals(Object x$1)
        {
            boolean flag;
            if(x$1 instanceof Def)
                flag = true;
            else
                flag = false;
            return flag && ((Def)x$1).canEqual(this);
        }

        public Def()
        {
            scala.Product.class.$init$(this);
        }
    }

    public static class Def. extends AbstractFunction0
        implements Serializable
    {

        public final String toString()
        {
            return "Def";
        }

        public Def apply()
        {
            return new Def();
        }

        public boolean unapply(Def x$0)
        {
            return x$0 != null;
        }

        private Object readResolve()
        {
            return MODULE$;
        }

        public volatile Object apply()
        {
            return apply();
        }

        public static final Def. MODULE$ = this;

        static 
        {
            new Def.();
        }

        public Def.()
        {
        }
    }

    public static abstract class RefDef
    {

        public RefDef()
        {
        }
    }

    public static class PicklerEnv extends HashMap
    {

        private int cnt()
        {
            return cnt;
        }

        private void cnt_$eq(int x$1)
        {
            cnt = x$1;
        }

        public int nextLoc()
        {
            cnt_$eq(cnt() + 1);
            return cnt();
        }

        private int cnt;

        public PicklerEnv()
        {
            cnt = 64;
        }
    }

    public static class UnPicklerEnv extends HashMap
    {

        private int cnt()
        {
            return cnt;
        }

        private void cnt_$eq(int x$1)
        {
            cnt = x$1;
        }

        public int nextLoc()
        {
            cnt_$eq(cnt() + 1);
            return cnt();
        }

        private int cnt;

        public UnPicklerEnv()
        {
            cnt = 64;
        }
    }

    public static class PicklerState
    {

        public byte[] stream()
        {
            return stream;
        }

        public PicklerEnv dict()
        {
            return dict;
        }

        private final byte stream[];
        private final PicklerEnv dict;

        public PicklerState(byte stream[], PicklerEnv dict)
        {
            this.stream = stream;
            this.dict = dict;
            super();
        }
    }

    public static class UnPicklerState
    {

        public byte[] stream()
        {
            return stream;
        }

        public UnPicklerEnv dict()
        {
            return dict;
        }

        private final byte stream[];
        private final UnPicklerEnv dict;

        public UnPicklerState(byte stream[], UnPicklerEnv dict)
        {
            this.stream = stream;
            this.dict = dict;
            super();
        }
    }


    public static SPU data(Function1 function1, List list1)
    {
        return BytePickle$.MODULE$.data(function1, list1);
    }

    public static PU ulist(PU pu)
    {
        return BytePickle$.MODULE$.ulist(pu);
    }

    public static SPU list(SPU spu)
    {
        return BytePickle$.MODULE$.list(spu);
    }

    public static SPU fixedList(SPU spu, int i)
    {
        return BytePickle$.MODULE$.fixedList(spu, i);
    }

    public static PU ufixedList(PU pu, int i)
    {
        return BytePickle$.MODULE$.ufixedList(pu, i);
    }

    public static SPU bool()
    {
        return BytePickle$.MODULE$.bool();
    }

    public static SPU bytearray()
    {
        return BytePickle$.MODULE$.bytearray();
    }

    public static SPU string()
    {
        return BytePickle$.MODULE$.string();
    }

    public static SPU _mthbyte()
    {
        return BytePickle$.MODULE$._mthbyte();
    }

    public static SPU nat()
    {
        return BytePickle$.MODULE$.nat();
    }

    public static byte[] nat2Bytes(int i)
    {
        return BytePickle$.MODULE$.nat2Bytes(i);
    }

    public static byte[] appendByte(byte abyte0[], int i)
    {
        return BytePickle$.MODULE$.appendByte(abyte0, i);
    }

    public static SPU wrap(Function1 function1, Function1 function1_1, SPU spu)
    {
        return BytePickle$.MODULE$.wrap(function1, function1_1, spu);
    }

    public static PU uwrap(Function1 function1, Function1 function1_1, PU pu)
    {
        return BytePickle$.MODULE$.uwrap(function1, function1_1, pu);
    }

    public static SPU triple(SPU spu, SPU spu1, SPU spu2)
    {
        return BytePickle$.MODULE$.triple(spu, spu1, spu2);
    }

    public static SPU pair(SPU spu, SPU spu1)
    {
        return BytePickle$.MODULE$.pair(spu, spu1);
    }

    public static PU upair(PU pu, PU pu1)
    {
        return BytePickle$.MODULE$.upair(pu, pu1);
    }

    public static SPU sequ(Function1 function1, SPU spu, Function1 function1_1)
    {
        return BytePickle$.MODULE$.sequ(function1, spu, function1_1);
    }

    public static PU usequ(Function1 function1, PU pu, Function1 function1_1)
    {
        return BytePickle$.MODULE$.usequ(function1, pu, function1_1);
    }

    public static SPU lift(Object obj)
    {
        return BytePickle$.MODULE$.lift(obj);
    }

    public static PU ulift(Object obj)
    {
        return BytePickle$.MODULE$.ulift(obj);
    }

    public static SPU share(SPU spu)
    {
        return BytePickle$.MODULE$.share(spu);
    }

    public static PU unat()
    {
        return BytePickle$.MODULE$.unat();
    }

    public static int DEF()
    {
        return BytePickle$.MODULE$.DEF();
    }

    public static int REF()
    {
        return BytePickle$.MODULE$.REF();
    }

    public static PU refDef()
    {
        return BytePickle$.MODULE$.refDef();
    }

    public static Object uunpickle(PU pu, byte abyte0[])
    {
        return BytePickle$.MODULE$.uunpickle(pu, abyte0);
    }

    public static byte[] upickle(PU pu, Object obj)
    {
        return BytePickle$.MODULE$.upickle(pu, obj);
    }

    public static Object unpickle(SPU spu, byte abyte0[])
    {
        return BytePickle$.MODULE$.unpickle(spu, abyte0);
    }

    public static byte[] pickle(SPU spu, Object obj)
    {
        return BytePickle$.MODULE$.pickle(spu, obj);
    }

    // Unreferenced inner class scala/io/BytePickle$$anon$1

/* anonymous class */
    public static class .anon._cls1 extends PU
    {

        public byte[] appP(RefDef b, byte s[])
        {
label0:
            {
                byte abyte0[];
                if(b instanceof Ref)
                {
                    abyte0 = (byte[])Array$.MODULE$.concat(Predef$.MODULE$.wrapRefArray((Object[])(new byte[][] {
                        s, (byte[])Array$.MODULE$.apply(Predef$.MODULE$.wrapByteArray(new byte[] {
                            0
                        }), ClassTag$.MODULE$.Byte())
                    })), ClassTag$.MODULE$.Byte());
                } else
                {
                    if(!(b instanceof Def))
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
            return s[0] != 0 ? new Tuple2(new Def(), Predef$.MODULE$.byteArrayOps(s).slice(1, s.length)) : new Tuple2(new Ref(), Predef$.MODULE$.byteArrayOps(s).slice(1, s.length));
        }

        public volatile byte[] appP(Object a, byte state[])
        {
            return appP((RefDef)a, state);
        }

    }


    // Unreferenced inner class scala/io/BytePickle$$anon$2

/* anonymous class */
    public static class .anon._cls2 extends PU
    {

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


    // Unreferenced inner class scala/io/BytePickle$$anon$3

/* anonymous class */
    public static class .anon._cls3 extends SPU
    {

        public PicklerState appP(Object v, PicklerState state)
        {
            PicklerEnv pe;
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
            byte sPrime[] = BytePickle$.MODULE$.refDef().appP(new Def(), state.stream());
            int l = pe.nextLoc();
            PicklerState sPrimePrime = pa$1.appP(v, new PicklerState(sPrime, pe));
            pe.update(v, BoxesRunTime.boxToInteger(l));
            return sPrimePrime;
            if(option instanceof Some)
            {
                Some some = (Some)option;
                byte sPrime[] = BytePickle$.MODULE$.refDef().appP(new Ref(), state.stream());
                return new PicklerState(BytePickle$.MODULE$.unat().appP(some.x(), sPrime), pe);
            } else
            {
                throw new MatchError(option);
            }
        }

        public Tuple2 appU(UnPicklerState state)
        {
            Tuple2 res2;
            UnPicklerEnv upe;
            Option option;
            RefDef refdef;
            upe = state.dict();
            Tuple2 res = BytePickle$.MODULE$.refDef().appU(state.stream());
            refdef = (RefDef)res._1();
            if(refdef instanceof Def)
            {
                int l = upe.nextLoc();
                Tuple2 res2 = pa$1.appU(new UnPicklerState((byte[])res._2(), upe));
                upe.update(BoxesRunTime.boxToInteger(l), res2._1());
                return res2;
            }
            if(!(refdef instanceof Ref))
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
                return new Tuple2(some.x(), new UnPicklerState((byte[])res2._2(), upe));
            } else
            {
                throw new MatchError(option);
            }
            throw new MatchError(refdef);
        }

        private final SPU pa$1;

            public 
            {
                this.pa$1 = pa$1;
                super();
            }
    }


    // Unreferenced inner class scala/io/BytePickle$$anon$4

/* anonymous class */
    public static class .anon._cls4 extends PU
    {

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


    // Unreferenced inner class scala/io/BytePickle$$anon$5

/* anonymous class */
    public static class .anon._cls5 extends SPU
    {

        public PicklerState appP(Object a, PicklerState state)
        {
            Object obj;
            return ((obj = x$5) != a ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, a) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, a) : !obj.equals(a) : true : false) ? state : state;
        }

        public Tuple2 appU(UnPicklerState state)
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


    // Unreferenced inner class scala/io/BytePickle$$anon$6

/* anonymous class */
    public static class .anon._cls6 extends PU
    {

        public byte[] appP(Object b, byte s[])
        {
            Object a = f$1.apply(b);
            byte sPrime[] = pa$2.appP(a, s);
            PU pb = (PU)k$1.apply(a);
            byte sPrimePrime[] = pb.appP(b, sPrime);
            return sPrimePrime;
        }

        public Tuple2 appU(byte s[])
        {
            Tuple2 resPa = pa$2.appU(s);
            Object a = resPa._1();
            byte sPrime[] = (byte[])resPa._2();
            PU pb = (PU)k$1.apply(a);
            return pb.appU(sPrime);
        }

        private final Function1 f$1;
        private final PU pa$2;
        private final Function1 k$1;

            public 
            {
                this.f$1 = f$1;
                this.pa$2 = pa$2;
                this.k$1 = k$1;
                super();
            }
    }


    // Unreferenced inner class scala/io/BytePickle$$anon$7

/* anonymous class */
    public static class .anon._cls7 extends SPU
    {

        public PicklerState appP(Object b, PicklerState s)
        {
            Object a = f$2.apply(b);
            PicklerState sPrime = pa$3.appP(a, s);
            SPU pb = (SPU)k$2.apply(a);
            return pb.appP(b, sPrime);
        }

        public Tuple2 appU(UnPicklerState s)
        {
            Tuple2 resPa = pa$3.appU(s);
            Object a = resPa._1();
            UnPicklerState sPrime = (UnPicklerState)resPa._2();
            SPU pb = (SPU)k$2.apply(a);
            return pb.appU(sPrime);
        }

        private final Function1 f$2;
        private final SPU pa$3;
        private final Function1 k$2;

            public 
            {
                this.f$2 = f$2;
                this.pa$3 = pa$3;
                this.k$2 = k$2;
                super();
            }
    }


    // Unreferenced inner class scala/io/BytePickle$$anon$8

/* anonymous class */
    public static class .anon._cls8 extends SPU
    {

        public PicklerState appP(int n, PicklerState s)
        {
            return new PicklerState((byte[])Array$.MODULE$.concat(Predef$.MODULE$.wrapRefArray((Object[])(new byte[][] {
                s.stream(), BytePickle$.MODULE$.nat2Bytes(n)
            })), ClassTag$.MODULE$.Byte()), s.dict());
        }

        public Tuple2 appU(UnPicklerState s)
        {
            IntRef num = new IntRef(0);
            return new Tuple2(BoxesRunTime.boxToInteger(readNat$2(s, num)), new UnPicklerState((byte[])Predef$.MODULE$.byteArrayOps(s.stream()).slice(num.elem, s.stream().length), s.dict()));
        }

        public volatile PicklerState appP(Object a, PicklerState state)
        {
            return appP(BoxesRunTime.unboxToInt(a), state);
        }

        private final int readNat$2(UnPicklerState s$2, IntRef num$2)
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


    // Unreferenced inner class scala/io/BytePickle$$anon$9

/* anonymous class */
    public static class .anon._cls9 extends SPU
    {

        public PicklerState appP(byte b, PicklerState s)
        {
            return new PicklerState((byte[])Array$.MODULE$.concat(Predef$.MODULE$.wrapRefArray((Object[])(new byte[][] {
                s.stream(), new byte[] {
                    b
                }
            })), ClassTag$.MODULE$.Byte()), s.dict());
        }

        public Tuple2 appU(UnPicklerState s)
        {
            return new Tuple2(BoxesRunTime.boxToByte(s.stream()[0]), new UnPicklerState((byte[])Predef$.MODULE$.byteArrayOps(s.stream()).slice(1, s.stream().length), s.dict()));
        }

        public volatile PicklerState appP(Object a, PicklerState state)
        {
            return appP(BoxesRunTime.unboxToByte(a), state);
        }

    }


    // Unreferenced inner class scala/io/BytePickle$$anonfun$pair$1

/* anonymous class */
    public static class .anonfun.pair._cls1 extends AbstractFunction1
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


    // Unreferenced inner class scala/io/BytePickle$$anonfun$pair$2

/* anonymous class */
    public static class .anonfun.pair._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final SPU apply(Object x)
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

                public final SPU apply(Object y)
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
        private final SPU pb$2;

            public 
            {
                this.pb$2 = pb$2;
                super();
            }
    }


    // Unreferenced inner class scala/io/BytePickle$$anonfun$wrap$1

/* anonymous class */
    public static class .anonfun.wrap._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final SPU apply(Object x)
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


    // Unreferenced inner class scala/io/BytePickle$$anonfun$bool$1

/* anonymous class */
    public static class .anonfun.bool._cls1 extends scala.runtime.AbstractFunction1.mcZI.sp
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
    public static class .anonfun.bool._cls2 extends AbstractFunction1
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
    public static class .anonfun.list._cls1 extends AbstractFunction1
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


    // Unreferenced inner class scala/io/BytePickle$$anonfun$list$2

/* anonymous class */
    public static class .anonfun.list._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final SPU apply(int n)
        {
            return BytePickle$.MODULE$.fixedList(pa$4, n);
        }

        public final volatile Object apply(Object v1)
        {
            return apply(BoxesRunTime.unboxToInt(v1));
        }

        public static final long serialVersionUID = 0L;
        private final SPU pa$4;

            public 
            {
                this.pa$4 = pa$4;
                super();
            }
    }


    // Unreferenced inner class scala/io/BytePickle$$anonfun$data$1

/* anonymous class */
    public static class .anonfun.data._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final SPU apply(int x)
        {
            return (SPU)((Function0)ps$1.apply(x)).apply();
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


    // Unreferenced inner class scala/io/BytePickle$$anonfun$upair$1

/* anonymous class */
    public static class .anonfun.upair._cls1 extends AbstractFunction1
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


    // Unreferenced inner class scala/io/BytePickle$$anonfun$upair$2

/* anonymous class */
    public static class .anonfun.upair._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final PU apply(Object x)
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

                public final PU apply(Object y)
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
        private final PU pb$1;

            public 
            {
                this.pb$1 = pb$1;
                super();
            }
    }


    // Unreferenced inner class scala/io/BytePickle$$anonfun$uwrap$1

/* anonymous class */
    public static class .anonfun.uwrap._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final PU apply(Object x)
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


    // Unreferenced inner class scala/io/BytePickle$$anonfun$ulist$1

/* anonymous class */
    public static class .anonfun.ulist._cls1 extends AbstractFunction1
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


    // Unreferenced inner class scala/io/BytePickle$$anonfun$ulist$2

/* anonymous class */
    public static class .anonfun.ulist._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final PU apply(int n)
        {
            return BytePickle$.MODULE$.ufixedList(pa$5, n);
        }

        public final volatile Object apply(Object v1)
        {
            return apply(BoxesRunTime.unboxToInt(v1));
        }

        public static final long serialVersionUID = 0L;
        private final PU pa$5;

            public 
            {
                this.pa$5 = pa$5;
                super();
            }
    }


    // Unreferenced inner class scala/io/BytePickle$$anonfun$triple$1

/* anonymous class */
    public static class .anonfun.triple._cls1 extends AbstractFunction1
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


    // Unreferenced inner class scala/io/BytePickle$$anonfun$triple$2

/* anonymous class */
    public static class .anonfun.triple._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final SPU apply(Object x)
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

                public final SPU apply(Object y)
                {
    public static class .anonfun.triple._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final SPU apply(Object x)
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
, pb$3, new Serializable(x)                     return BytePickle$.MODULE$.sequ(new Serializable() {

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

                        public final SPU apply(Object z)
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
                private final .anonfun.triple._cls2 $outer;
                public final Object x$8;

                    public 
                    {
                        if(.anonfun.triple._cls2.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.triple._cls2.this;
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
        private final SPU pb$3;
        public final SPU pc$1;

            public 
            {
                this.pb$3 = pb$3;
                this.pc$1 = pc$1;
                super();
            }
    }


    // Unreferenced inner class scala/io/BytePickle$$anonfun$string$1

/* anonymous class */
    public static class .anonfun.string._cls1 extends AbstractFunction1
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
    public static class .anonfun.string._cls2 extends AbstractFunction1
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
    public static class .anonfun.bytearray._cls1 extends AbstractFunction1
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
    public static class .anonfun.bytearray._cls2 extends AbstractFunction1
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
    public static class .anonfun.fixedList._cls1 extends AbstractFunction1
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
    public static class .anonfun.fixedList._cls2 extends AbstractFunction1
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
    public static class .anonfun.ufixedList._cls1 extends AbstractFunction1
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
    public static class .anonfun.ufixedList._cls2 extends AbstractFunction1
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
