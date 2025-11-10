// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Predef.scala

package scala;

import scala.collection.IndexedSeq;
import scala.collection.Seq;
import scala.collection.generic.CanBuildFrom;
import scala.collection.immutable.List;
import scala.collection.immutable.Map$;
import scala.collection.immutable.Set$;
import scala.collection.immutable.WrappedString;
import scala.collection.mutable.ArrayOps;
import scala.collection.mutable.Builder;
import scala.collection.mutable.StringBuilder;
import scala.collection.mutable.StringBuilder$;
import scala.collection.mutable.WrappedArray;
import scala.reflect.ClassManifestFactory$;
import scala.reflect.ClassTag;
import scala.reflect.Manifest;
import scala.reflect.ManifestFactory$;
import scala.reflect.NoManifest$;
import scala.reflect.OptManifest;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;
import scala.runtime.Nothing$;
import scala.runtime.Null$;
import scala.runtime.RichException;
import scala.xml.TopScope$;

// Referenced classes of package scala:
//            Predef$, Tuple3, Tuple2, Function0, 
//            Some, Option, Function1, Serializable

public final class Predef
{
    public static class Pair.
    {

        public Tuple2 apply(Object x, Object y)
        {
            return new Tuple2(x, y);
        }

        public Option unapply(Tuple2 x)
        {
            return new Some(x);
        }

        public static final Pair. MODULE$ = this;

        static 
        {
            new Pair.();
        }

        public Pair.()
        {
        }
    }

    public static class Triple.
    {

        public Tuple3 apply(Object x, Object y, Object z)
        {
            return new Tuple3(x, y, z);
        }

        public Option unapply(Tuple3 x)
        {
            return new Some(x);
        }

        public static final Triple. MODULE$ = this;

        static 
        {
            new Triple.();
        }

        public Triple.()
        {
        }
    }

    public static class Ensuring
    {

        public Object __resultOfEnsuring()
        {
            return __resultOfEnsuring;
        }

        /**
         * @deprecated Method x is deprecated
         */

        public Object x()
        {
            return .MODULE..extension(__resultOfEnsuring());
        }

        public Object ensuring(boolean cond)
        {
            return .MODULE..extension0(__resultOfEnsuring(), cond);
        }

        public Object ensuring(boolean cond, Function0 msg)
        {
            Object obj = __resultOfEnsuring();
             1 = .MODULE.;
            Predef$ predef$ = Predef$.MODULE$;
            if(cond)
                return obj;
            else
                throw new AssertionError((new StringBuilder()).append("assertion failed: ").append(msg.apply()).toString());
        }

        public Object ensuring(Function1 cond)
        {
            Object obj = __resultOfEnsuring();
             1 = .MODULE.;
            Predef$.MODULE$.assert(BoxesRunTime.unboxToBoolean(cond.apply(obj)));
            return obj;
        }

        public Object ensuring(Function1 cond, Function0 msg)
        {
            Object obj = __resultOfEnsuring();
             1 = .MODULE.;
            boolean flag = BoxesRunTime.unboxToBoolean(cond.apply(obj));
            Predef$ predef$ = Predef$.MODULE$;
            if(flag)
                return obj;
            else
                throw new AssertionError((new StringBuilder()).append("assertion failed: ").append(msg.apply()).toString());
        }

        public int hashCode()
        {
            return .MODULE..extension(__resultOfEnsuring());
        }

        public boolean equals(Object x$1)
        {
            return .MODULE..extension(__resultOfEnsuring(), x$1);
        }

        private final Object __resultOfEnsuring;

        public Ensuring(Object __resultOfEnsuring)
        {
            this.__resultOfEnsuring = __resultOfEnsuring;
            super();
        }
    }

    public static class Ensuring.
    {

        /**
         * @deprecated Method x$extension is deprecated
         */

        public final Object x$extension(Object $this)
        {
            return $this;
        }

        public final Object ensuring$extension0(Object $this, boolean cond)
        {
            Predef$.MODULE$.assert(cond);
            return $this;
        }

        public final Object ensuring$extension1(Object $this, boolean cond, Function0 msg)
        {
            Predef$ predef$ = Predef$.MODULE$;
            if(cond)
                return $this;
            else
                throw new AssertionError((new StringBuilder()).append("assertion failed: ").append(msg.apply()).toString());
        }

        public final Object ensuring$extension2(Object $this, Function1 cond)
        {
            Predef$.MODULE$.assert(BoxesRunTime.unboxToBoolean(cond.apply($this)));
            return $this;
        }

        public final Object ensuring$extension3(Object $this, Function1 cond, Function0 msg)
        {
            boolean flag = BoxesRunTime.unboxToBoolean(cond.apply($this));
            Predef$ predef$ = Predef$.MODULE$;
            if(flag)
                return $this;
            else
                throw new AssertionError((new StringBuilder()).append("assertion failed: ").append(msg.apply()).toString());
        }

        public final int hashCode$extension(Object $this)
        {
            return $this.hashCode();
        }

        public final boolean equals$extension(Object $this, Object x$1)
        {
            boolean flag;
            if(x$1 instanceof Ensuring)
                flag = true;
            else
                flag = false;
            if(!flag) goto _L2; else goto _L1
_L1:
            Object obj = x$1 != null ? ((Ensuring)x$1).__resultOfEnsuring() : null;
            if($this != obj ? $this != null ? ($this instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)$this, obj) : ($this instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)$this, obj) : !$this.equals(obj) : true : false) goto _L2; else goto _L3
_L3:
            true;
              goto _L4
_L2:
            false;
_L4:
            return;
        }

        public static final Ensuring. MODULE$ = this;

        static 
        {
            new Ensuring.();
        }

        public Ensuring.()
        {
        }
    }

    public static class ArrowAssoc
    {

        public Object __leftOfArrow()
        {
            return __leftOfArrow;
        }

        /**
         * @deprecated Method x is deprecated
         */

        public Object x()
        {
            return .MODULE..extension(__leftOfArrow());
        }

        public Tuple2 $minus$greater(Object y)
        {
            return .MODULE..extension(__leftOfArrow(), y);
        }

        public Tuple2 $u2192(Object y)
        {
            return .MODULE..extension(__leftOfArrow(), y);
        }

        public int hashCode()
        {
            return .MODULE..extension(__leftOfArrow());
        }

        public boolean equals(Object x$1)
        {
            return .MODULE..extension(__leftOfArrow(), x$1);
        }

        private final Object __leftOfArrow;

        public ArrowAssoc(Object __leftOfArrow)
        {
            this.__leftOfArrow = __leftOfArrow;
            super();
        }
    }

    public static class ArrowAssoc.
    {

        /**
         * @deprecated Method x$extension is deprecated
         */

        public final Object x$extension(Object $this)
        {
            return $this;
        }

        public final Tuple2 $minus$greater$extension(Object $this, Object y)
        {
            return new Tuple2($this, y);
        }

        public final Tuple2 $u2192$extension(Object $this, Object y)
        {
            return new Tuple2($this, y);
        }

        public final int hashCode$extension(Object $this)
        {
            return $this.hashCode();
        }

        public final boolean equals$extension(Object $this, Object x$1)
        {
            boolean flag;
            if(x$1 instanceof ArrowAssoc)
                flag = true;
            else
                flag = false;
            if(!flag) goto _L2; else goto _L1
_L1:
            Object obj = x$1 != null ? ((ArrowAssoc)x$1).__leftOfArrow() : null;
            if($this != obj ? $this != null ? ($this instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)$this, obj) : ($this instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)$this, obj) : !$this.equals(obj) : true : false) goto _L2; else goto _L3
_L3:
            true;
              goto _L4
_L2:
            false;
_L4:
            return;
        }

        public static final ArrowAssoc. MODULE$ = this;

        static 
        {
            new ArrowAssoc.();
        }

        public ArrowAssoc.()
        {
        }
    }

    public static class DummyImplicit
    {

        public DummyImplicit()
        {
        }
    }

    public static class DummyImplicit.
    {

        public DummyImplicit dummyImplicit()
        {
            return new DummyImplicit();
        }

        public static final DummyImplicit. MODULE$ = this;

        static 
        {
            new DummyImplicit.();
        }

        public DummyImplicit.()
        {
        }
    }


    public static .less.colon.less conforms()
    {
        return Predef$.MODULE$.conforms();
    }

    public static CanBuildFrom StringCanBuildFrom()
    {
        return Predef$.MODULE$.StringCanBuildFrom();
    }

    public static CanBuildFrom stringCanBuildFrom()
    {
        return Predef$.MODULE$.stringCanBuildFrom();
    }

    public static String unaugmentString(String s)
    {
        return Predef$.MODULE$.unaugmentString(s);
    }

    public static Object any2stringadd(Object obj)
    {
        return Predef$.MODULE$.any2stringadd(obj);
    }

    public static String augmentString(String s)
    {
        return Predef$.MODULE$.augmentString(s);
    }

    public static Object any2stringfmt(Object obj)
    {
        return Predef$.MODULE$.any2stringfmt(obj);
    }

    public static boolean Boolean2boolean(Boolean boolean1)
    {
        return Predef$.MODULE$.Boolean2boolean(boolean1);
    }

    public static double Double2double(Double double1)
    {
        return Predef$.MODULE$.Double2double(double1);
    }

    public static float Float2float(Float float1)
    {
        return Predef$.MODULE$.Float2float(float1);
    }

    public static long Long2long(Long long1)
    {
        return Predef$.MODULE$.Long2long(long1);
    }

    public static int Integer2int(Integer integer)
    {
        return Predef$.MODULE$.Integer2int(integer);
    }

    public static char Character2char(Character character)
    {
        return Predef$.MODULE$.Character2char(character);
    }

    public static short Short2short(Short short1)
    {
        return Predef$.MODULE$.Short2short(short1);
    }

    public static byte Byte2byte(Byte byte1)
    {
        return Predef$.MODULE$.Byte2byte(byte1);
    }

    public static Object boolean2BooleanConflict(boolean flag)
    {
        return Predef$.MODULE$.boolean2BooleanConflict(flag);
    }

    public static Object double2DoubleConflict(double d)
    {
        return Predef$.MODULE$.double2DoubleConflict(d);
    }

    public static Object float2FloatConflict(float f)
    {
        return Predef$.MODULE$.float2FloatConflict(f);
    }

    public static Object long2LongConflict(long l)
    {
        return Predef$.MODULE$.long2LongConflict(l);
    }

    public static Object int2IntegerConflict(int i)
    {
        return Predef$.MODULE$.int2IntegerConflict(i);
    }

    public static Object char2CharacterConflict(char c)
    {
        return Predef$.MODULE$.char2CharacterConflict(c);
    }

    public static Object short2ShortConflict(short word0)
    {
        return Predef$.MODULE$.short2ShortConflict(word0);
    }

    public static Object byte2ByteConflict(byte byte0)
    {
        return Predef$.MODULE$.byte2ByteConflict(byte0);
    }

    public static Boolean boolean2Boolean(boolean flag)
    {
        return Predef$.MODULE$.boolean2Boolean(flag);
    }

    public static Double double2Double(double d)
    {
        return Predef$.MODULE$.double2Double(d);
    }

    public static Float float2Float(float f)
    {
        return Predef$.MODULE$.float2Float(f);
    }

    public static Long long2Long(long l)
    {
        return Predef$.MODULE$.long2Long(l);
    }

    public static Integer int2Integer(int i)
    {
        return Predef$.MODULE$.int2Integer(i);
    }

    public static Character char2Character(char c)
    {
        return Predef$.MODULE$.char2Character(c);
    }

    public static Short short2Short(short word0)
    {
        return Predef$.MODULE$.short2Short(word0);
    }

    public static Byte byte2Byte(byte byte0)
    {
        return Predef$.MODULE$.byte2Byte(byte0);
    }

    public static double float2double(float f)
    {
        return Predef$.MODULE$.float2double(f);
    }

    public static double long2double(long l)
    {
        return Predef$.MODULE$.long2double(l);
    }

    public static float long2float(long l)
    {
        return Predef$.MODULE$.long2float(l);
    }

    public static double int2double(int i)
    {
        return Predef$.MODULE$.int2double(i);
    }

    public static float int2float(int i)
    {
        return Predef$.MODULE$.int2float(i);
    }

    public static long int2long(int i)
    {
        return Predef$.MODULE$.int2long(i);
    }

    public static double char2double(char c)
    {
        return Predef$.MODULE$.char2double(c);
    }

    public static float char2float(char c)
    {
        return Predef$.MODULE$.char2float(c);
    }

    public static long char2long(char c)
    {
        return Predef$.MODULE$.char2long(c);
    }

    public static int char2int(char c)
    {
        return Predef$.MODULE$.char2int(c);
    }

    public static double short2double(short word0)
    {
        return Predef$.MODULE$.short2double(word0);
    }

    public static float short2float(short word0)
    {
        return Predef$.MODULE$.short2float(word0);
    }

    public static long short2long(short word0)
    {
        return Predef$.MODULE$.short2long(word0);
    }

    public static int short2int(short word0)
    {
        return Predef$.MODULE$.short2int(word0);
    }

    public static double byte2double(byte byte0)
    {
        return Predef$.MODULE$.byte2double(byte0);
    }

    public static float byte2float(byte byte0)
    {
        return Predef$.MODULE$.byte2float(byte0);
    }

    public static long byte2long(byte byte0)
    {
        return Predef$.MODULE$.byte2long(byte0);
    }

    public static int byte2int(byte byte0)
    {
        return Predef$.MODULE$.byte2int(byte0);
    }

    public static short byte2short(byte byte0)
    {
        return Predef$.MODULE$.byte2short(byte0);
    }

    public static ArrayOps unitArrayOps(BoxedUnit aboxedunit[])
    {
        return Predef$.MODULE$.unitArrayOps(aboxedunit);
    }

    public static ArrayOps shortArrayOps(short aword0[])
    {
        return Predef$.MODULE$.shortArrayOps(aword0);
    }

    public static ArrayOps refArrayOps(Object aobj[])
    {
        return Predef$.MODULE$.refArrayOps(aobj);
    }

    public static ArrayOps longArrayOps(long al[])
    {
        return Predef$.MODULE$.longArrayOps(al);
    }

    public static ArrayOps intArrayOps(int ai[])
    {
        return Predef$.MODULE$.intArrayOps(ai);
    }

    public static ArrayOps floatArrayOps(float af[])
    {
        return Predef$.MODULE$.floatArrayOps(af);
    }

    public static ArrayOps doubleArrayOps(double ad[])
    {
        return Predef$.MODULE$.doubleArrayOps(ad);
    }

    public static ArrayOps charArrayOps(char ac[])
    {
        return Predef$.MODULE$.charArrayOps(ac);
    }

    public static ArrayOps byteArrayOps(byte abyte0[])
    {
        return Predef$.MODULE$.byteArrayOps(abyte0);
    }

    public static ArrayOps booleanArrayOps(boolean aflag[])
    {
        return Predef$.MODULE$.booleanArrayOps(aflag);
    }

    public static ArrayOps genericArrayOps(Object obj)
    {
        return Predef$.MODULE$.genericArrayOps(obj);
    }

    public static CharSequence arrayToCharSequence(char ac[])
    {
        return Predef$.MODULE$.arrayToCharSequence(ac);
    }

    public static CharSequence seqToCharSequence(IndexedSeq indexedseq)
    {
        return Predef$.MODULE$.seqToCharSequence(indexedseq);
    }

    public static Tuple3 tuple3ToZippedOps(Tuple3 tuple3)
    {
        return Predef$.MODULE$.tuple3ToZippedOps(tuple3);
    }

    public static Tuple2 tuple2ToZippedOps(Tuple2 tuple2)
    {
        return Predef$.MODULE$.tuple2ToZippedOps(tuple2);
    }

    public static RichException exceptionWrapper(Throwable throwable)
    {
        return Predef$.MODULE$.exceptionWrapper(throwable);
    }

    public static Tuple3 readf3(String s)
    {
        return Predef$.MODULE$.readf3(s);
    }

    public static Tuple2 readf2(String s)
    {
        return Predef$.MODULE$.readf2(s);
    }

    public static Object readf1(String s)
    {
        return Predef$.MODULE$.readf1(s);
    }

    public static List readf(String s)
    {
        return Predef$.MODULE$.readf(s);
    }

    public static double readDouble()
    {
        return Predef$.MODULE$.readDouble();
    }

    public static float readFloat()
    {
        return Predef$.MODULE$.readFloat();
    }

    public static long readLong()
    {
        return Predef$.MODULE$.readLong();
    }

    public static int readInt()
    {
        return Predef$.MODULE$.readInt();
    }

    public static char readChar()
    {
        return Predef$.MODULE$.readChar();
    }

    public static short readShort()
    {
        return Predef$.MODULE$.readShort();
    }

    public static byte readByte()
    {
        return Predef$.MODULE$.readByte();
    }

    public static boolean readBoolean()
    {
        return Predef$.MODULE$.readBoolean();
    }

    public static String readLine(String s, Seq seq)
    {
        return Predef$.MODULE$.readLine(s, seq);
    }

    public static String readLine()
    {
        return Predef$.MODULE$.readLine();
    }

    public static void printf(String s, Seq seq)
    {
        Predef$.MODULE$.printf(s, seq);
    }

    public static void println(Object obj)
    {
        Predef$.MODULE$.println(obj);
    }

    public static void println()
    {
        Predef$.MODULE$.println();
    }

    public static void print(Object obj)
    {
        Predef$.MODULE$.print(obj);
    }

    public static Object any2ArrowAssoc(Object obj)
    {
        return Predef$.MODULE$.any2ArrowAssoc(obj);
    }

    public static Nothing$ $qmark$qmark$qmark()
    {
        return Predef$.MODULE$.$qmark$qmark$qmark();
    }

    public static Object any2Ensuring(Object obj)
    {
        return Predef$.MODULE$.any2Ensuring(obj);
    }

    public static void require(boolean flag, Function0 function0)
    {
        Predef$.MODULE$.require(flag, function0);
    }

    public static void require(boolean flag)
    {
        Predef$.MODULE$.require(flag);
    }

    public static void assume(boolean flag, Function0 function0)
    {
        Predef$.MODULE$.assume(flag, function0);
    }

    public static void assume(boolean flag)
    {
        Predef$.MODULE$.assume(flag);
    }

    public static void assert(boolean flag, Function0 function0)
    {
        Predef$.MODULE$.assert(flag, function0);
    }

    public static void assert(boolean flag)
    {
        Predef$.MODULE$.assert(flag);
    }

    public static String format(String s, Seq seq)
    {
        return Predef$.MODULE$.format(s, seq);
    }

    public static Nothing$ exit(int i)
    {
        return Predef$.MODULE$.exit(i);
    }

    public static Nothing$ exit()
    {
        return Predef$.MODULE$.exit();
    }

    public static Nothing$ error(String s)
    {
        return Predef$.MODULE$.error(s);
    }

    public static TopScope$ $scope()
    {
        return Predef$.MODULE$.$scope();
    }

    public static Object locally(Object obj)
    {
        return Predef$.MODULE$.locally(obj);
    }

    public static Object implicitly(Object obj)
    {
        return Predef$.MODULE$.implicitly(obj);
    }

    public static Object identity(Object obj)
    {
        return Predef$.MODULE$.identity(obj);
    }

    public static OptManifest optManifest(OptManifest optmanifest)
    {
        return Predef$.MODULE$.optManifest(optmanifest);
    }

    public static ClassTag classManifest(ClassTag classtag)
    {
        return Predef$.MODULE$.classManifest(classtag);
    }

    public static Manifest manifest(Manifest manifest1)
    {
        return Predef$.MODULE$.manifest(manifest1);
    }

    public static NoManifest$ NoManifest()
    {
        return Predef$.MODULE$.NoManifest();
    }

    public static ManifestFactory$ Manifest()
    {
        return Predef$.MODULE$.Manifest();
    }

    public static ClassManifestFactory$ ClassManifest()
    {
        return Predef$.MODULE$.ClassManifest();
    }

    public static Set$ Set()
    {
        return Predef$.MODULE$.Set();
    }

    public static Map$ Map()
    {
        return Predef$.MODULE$.Map();
    }

    public static Class classOf()
    {
        return Predef$.MODULE$.classOf();
    }

    public static CanBuildFrom fallbackStringCanBuildFrom()
    {
        return Predef$.MODULE$.fallbackStringCanBuildFrom();
    }

    public static String unwrapString(WrappedString wrappedstring)
    {
        return Predef$.MODULE$.unwrapString(wrappedstring);
    }

    public static WrappedString wrapString(String s)
    {
        return Predef$.MODULE$.wrapString(s);
    }

    public static WrappedArray wrapUnitArray(BoxedUnit aboxedunit[])
    {
        return Predef$.MODULE$.wrapUnitArray(aboxedunit);
    }

    public static WrappedArray wrapBooleanArray(boolean aflag[])
    {
        return Predef$.MODULE$.wrapBooleanArray(aflag);
    }

    public static WrappedArray wrapShortArray(short aword0[])
    {
        return Predef$.MODULE$.wrapShortArray(aword0);
    }

    public static WrappedArray wrapByteArray(byte abyte0[])
    {
        return Predef$.MODULE$.wrapByteArray(abyte0);
    }

    public static WrappedArray wrapCharArray(char ac[])
    {
        return Predef$.MODULE$.wrapCharArray(ac);
    }

    public static WrappedArray wrapFloatArray(float af[])
    {
        return Predef$.MODULE$.wrapFloatArray(af);
    }

    public static WrappedArray wrapLongArray(long al[])
    {
        return Predef$.MODULE$.wrapLongArray(al);
    }

    public static WrappedArray wrapDoubleArray(double ad[])
    {
        return Predef$.MODULE$.wrapDoubleArray(ad);
    }

    public static WrappedArray wrapIntArray(int ai[])
    {
        return Predef$.MODULE$.wrapIntArray(ai);
    }

    public static WrappedArray wrapRefArray(Object aobj[])
    {
        return Predef$.MODULE$.wrapRefArray(aobj);
    }

    public static WrappedArray genericWrapArray(Object obj)
    {
        return Predef$.MODULE$.genericWrapArray(obj);
    }

    public static boolean Boolean2booleanNullConflict(Null$ null$)
    {
        return Predef$.MODULE$.Boolean2booleanNullConflict(null$);
    }

    public static double Double2doubleNullConflict(Null$ null$)
    {
        return Predef$.MODULE$.Double2doubleNullConflict(null$);
    }

    public static float Float2floatNullConflict(Null$ null$)
    {
        return Predef$.MODULE$.Float2floatNullConflict(null$);
    }

    public static long Long2longNullConflict(Null$ null$)
    {
        return Predef$.MODULE$.Long2longNullConflict(null$);
    }

    public static int Integer2intNullConflict(Null$ null$)
    {
        return Predef$.MODULE$.Integer2intNullConflict(null$);
    }

    public static char Character2charNullConflict(Null$ null$)
    {
        return Predef$.MODULE$.Character2charNullConflict(null$);
    }

    public static short Short2shortNullConflict(Null$ null$)
    {
        return Predef$.MODULE$.Short2shortNullConflict(null$);
    }

    public static byte Byte2byteNullConflict(Null$ null$)
    {
        return Predef$.MODULE$.Byte2byteNullConflict(null$);
    }

    public static boolean booleanWrapper(boolean flag)
    {
        return Predef$.MODULE$.booleanWrapper(flag);
    }

    public static double doubleWrapper(double d)
    {
        return Predef$.MODULE$.doubleWrapper(d);
    }

    public static float floatWrapper(float f)
    {
        return Predef$.MODULE$.floatWrapper(f);
    }

    public static long longWrapper(long l)
    {
        return Predef$.MODULE$.longWrapper(l);
    }

    public static char charWrapper(char c)
    {
        return Predef$.MODULE$.charWrapper(c);
    }

    public static int intWrapper(int i)
    {
        return Predef$.MODULE$.intWrapper(i);
    }

    public static short shortWrapper(short word0)
    {
        return Predef$.MODULE$.shortWrapper(word0);
    }

    public static byte byteWrapper(byte byte0)
    {
        return Predef$.MODULE$.byteWrapper(byte0);
    }

    // Unreferenced inner class scala/Predef$$anon$3

/* anonymous class */
    public static class .anon._cls3
        implements CanBuildFrom
    {

        public StringBuilder apply(String from)
        {
            return apply();
        }

        public StringBuilder apply()
        {
            return StringBuilder$.MODULE$.newBuilder();
        }

        public volatile Builder apply()
        {
            return apply();
        }

        public volatile Builder apply(Object from)
        {
            return apply((String)from);
        }

    }


    // Unreferenced inner class scala/Predef$$anon$1

/* anonymous class */
    public static class .anon._cls1 extends .less.colon.less
    {

        public Object apply(Object x)
        {
            return x;
        }

    }


    // Unreferenced inner class scala/Predef$$anon$2

/* anonymous class */
    public static class .anon._cls2 extends .eq.colon.eq
    {

        public Object apply(Object x)
        {
            return x;
        }

    }


    // Unreferenced inner class scala/Predef$$eq$colon$eq
    public static abstract class .eq.colon.eq
        implements Function1, Serializable
    {

        public boolean apply$mcZD$sp(double v1)
        {
            return Function1.class.apply$mcZD$sp(this, v1);
        }

        public double apply$mcDD$sp(double v1)
        {
            return Function1.class.apply$mcDD$sp(this, v1);
        }

        public float apply$mcFD$sp(double v1)
        {
            return Function1.class.apply$mcFD$sp(this, v1);
        }

        public int apply$mcID$sp(double v1)
        {
            return Function1.class.apply$mcID$sp(this, v1);
        }

        public long apply$mcJD$sp(double v1)
        {
            return Function1.class.apply$mcJD$sp(this, v1);
        }

        public void apply$mcVD$sp(double v1)
        {
            Function1.class.apply$mcVD$sp(this, v1);
        }

        public boolean apply$mcZF$sp(float v1)
        {
            return Function1.class.apply$mcZF$sp(this, v1);
        }

        public double apply$mcDF$sp(float v1)
        {
            return Function1.class.apply$mcDF$sp(this, v1);
        }

        public float apply$mcFF$sp(float v1)
        {
            return Function1.class.apply$mcFF$sp(this, v1);
        }

        public int apply$mcIF$sp(float v1)
        {
            return Function1.class.apply$mcIF$sp(this, v1);
        }

        public long apply$mcJF$sp(float v1)
        {
            return Function1.class.apply$mcJF$sp(this, v1);
        }

        public void apply$mcVF$sp(float v1)
        {
            Function1.class.apply$mcVF$sp(this, v1);
        }

        public boolean apply$mcZI$sp(int v1)
        {
            return Function1.class.apply$mcZI$sp(this, v1);
        }

        public double apply$mcDI$sp(int v1)
        {
            return Function1.class.apply$mcDI$sp(this, v1);
        }

        public float apply$mcFI$sp(int v1)
        {
            return Function1.class.apply$mcFI$sp(this, v1);
        }

        public int apply$mcII$sp(int v1)
        {
            return Function1.class.apply$mcII$sp(this, v1);
        }

        public long apply$mcJI$sp(int v1)
        {
            return Function1.class.apply$mcJI$sp(this, v1);
        }

        public void apply$mcVI$sp(int v1)
        {
            Function1.class.apply$mcVI$sp(this, v1);
        }

        public boolean apply$mcZJ$sp(long v1)
        {
            return Function1.class.apply$mcZJ$sp(this, v1);
        }

        public double apply$mcDJ$sp(long v1)
        {
            return Function1.class.apply$mcDJ$sp(this, v1);
        }

        public float apply$mcFJ$sp(long v1)
        {
            return Function1.class.apply$mcFJ$sp(this, v1);
        }

        public int apply$mcIJ$sp(long v1)
        {
            return Function1.class.apply$mcIJ$sp(this, v1);
        }

        public long apply$mcJJ$sp(long v1)
        {
            return Function1.class.apply$mcJJ$sp(this, v1);
        }

        public void apply$mcVJ$sp(long v1)
        {
            Function1.class.apply$mcVJ$sp(this, v1);
        }

        public Function1 compose(Function1 g)
        {
            return Function1.class.compose(this, g);
        }

        public Function1 compose$mcZD$sp(Function1 g)
        {
            return Function1.class.compose$mcZD$sp(this, g);
        }

        public Function1 compose$mcDD$sp(Function1 g)
        {
            return Function1.class.compose$mcDD$sp(this, g);
        }

        public Function1 compose$mcFD$sp(Function1 g)
        {
            return Function1.class.compose$mcFD$sp(this, g);
        }

        public Function1 compose$mcID$sp(Function1 g)
        {
            return Function1.class.compose$mcID$sp(this, g);
        }

        public Function1 compose$mcJD$sp(Function1 g)
        {
            return Function1.class.compose$mcJD$sp(this, g);
        }

        public Function1 compose$mcVD$sp(Function1 g)
        {
            return Function1.class.compose$mcVD$sp(this, g);
        }

        public Function1 compose$mcZF$sp(Function1 g)
        {
            return Function1.class.compose$mcZF$sp(this, g);
        }

        public Function1 compose$mcDF$sp(Function1 g)
        {
            return Function1.class.compose$mcDF$sp(this, g);
        }

        public Function1 compose$mcFF$sp(Function1 g)
        {
            return Function1.class.compose$mcFF$sp(this, g);
        }

        public Function1 compose$mcIF$sp(Function1 g)
        {
            return Function1.class.compose$mcIF$sp(this, g);
        }

        public Function1 compose$mcJF$sp(Function1 g)
        {
            return Function1.class.compose$mcJF$sp(this, g);
        }

        public Function1 compose$mcVF$sp(Function1 g)
        {
            return Function1.class.compose$mcVF$sp(this, g);
        }

        public Function1 compose$mcZI$sp(Function1 g)
        {
            return Function1.class.compose$mcZI$sp(this, g);
        }

        public Function1 compose$mcDI$sp(Function1 g)
        {
            return Function1.class.compose$mcDI$sp(this, g);
        }

        public Function1 compose$mcFI$sp(Function1 g)
        {
            return Function1.class.compose$mcFI$sp(this, g);
        }

        public Function1 compose$mcII$sp(Function1 g)
        {
            return Function1.class.compose$mcII$sp(this, g);
        }

        public Function1 compose$mcJI$sp(Function1 g)
        {
            return Function1.class.compose$mcJI$sp(this, g);
        }

        public Function1 compose$mcVI$sp(Function1 g)
        {
            return Function1.class.compose$mcVI$sp(this, g);
        }

        public Function1 compose$mcZJ$sp(Function1 g)
        {
            return Function1.class.compose$mcZJ$sp(this, g);
        }

        public Function1 compose$mcDJ$sp(Function1 g)
        {
            return Function1.class.compose$mcDJ$sp(this, g);
        }

        public Function1 compose$mcFJ$sp(Function1 g)
        {
            return Function1.class.compose$mcFJ$sp(this, g);
        }

        public Function1 compose$mcIJ$sp(Function1 g)
        {
            return Function1.class.compose$mcIJ$sp(this, g);
        }

        public Function1 compose$mcJJ$sp(Function1 g)
        {
            return Function1.class.compose$mcJJ$sp(this, g);
        }

        public Function1 compose$mcVJ$sp(Function1 g)
        {
            return Function1.class.compose$mcVJ$sp(this, g);
        }

        public Function1 andThen(Function1 g)
        {
            return Function1.class.andThen(this, g);
        }

        public Function1 andThen$mcZD$sp(Function1 g)
        {
            return Function1.class.andThen$mcZD$sp(this, g);
        }

        public Function1 andThen$mcDD$sp(Function1 g)
        {
            return Function1.class.andThen$mcDD$sp(this, g);
        }

        public Function1 andThen$mcFD$sp(Function1 g)
        {
            return Function1.class.andThen$mcFD$sp(this, g);
        }

        public Function1 andThen$mcID$sp(Function1 g)
        {
            return Function1.class.andThen$mcID$sp(this, g);
        }

        public Function1 andThen$mcJD$sp(Function1 g)
        {
            return Function1.class.andThen$mcJD$sp(this, g);
        }

        public Function1 andThen$mcVD$sp(Function1 g)
        {
            return Function1.class.andThen$mcVD$sp(this, g);
        }

        public Function1 andThen$mcZF$sp(Function1 g)
        {
            return Function1.class.andThen$mcZF$sp(this, g);
        }

        public Function1 andThen$mcDF$sp(Function1 g)
        {
            return Function1.class.andThen$mcDF$sp(this, g);
        }

        public Function1 andThen$mcFF$sp(Function1 g)
        {
            return Function1.class.andThen$mcFF$sp(this, g);
        }

        public Function1 andThen$mcIF$sp(Function1 g)
        {
            return Function1.class.andThen$mcIF$sp(this, g);
        }

        public Function1 andThen$mcJF$sp(Function1 g)
        {
            return Function1.class.andThen$mcJF$sp(this, g);
        }

        public Function1 andThen$mcVF$sp(Function1 g)
        {
            return Function1.class.andThen$mcVF$sp(this, g);
        }

        public Function1 andThen$mcZI$sp(Function1 g)
        {
            return Function1.class.andThen$mcZI$sp(this, g);
        }

        public Function1 andThen$mcDI$sp(Function1 g)
        {
            return Function1.class.andThen$mcDI$sp(this, g);
        }

        public Function1 andThen$mcFI$sp(Function1 g)
        {
            return Function1.class.andThen$mcFI$sp(this, g);
        }

        public Function1 andThen$mcII$sp(Function1 g)
        {
            return Function1.class.andThen$mcII$sp(this, g);
        }

        public Function1 andThen$mcJI$sp(Function1 g)
        {
            return Function1.class.andThen$mcJI$sp(this, g);
        }

        public Function1 andThen$mcVI$sp(Function1 g)
        {
            return Function1.class.andThen$mcVI$sp(this, g);
        }

        public Function1 andThen$mcZJ$sp(Function1 g)
        {
            return Function1.class.andThen$mcZJ$sp(this, g);
        }

        public Function1 andThen$mcDJ$sp(Function1 g)
        {
            return Function1.class.andThen$mcDJ$sp(this, g);
        }

        public Function1 andThen$mcFJ$sp(Function1 g)
        {
            return Function1.class.andThen$mcFJ$sp(this, g);
        }

        public Function1 andThen$mcIJ$sp(Function1 g)
        {
            return Function1.class.andThen$mcIJ$sp(this, g);
        }

        public Function1 andThen$mcJJ$sp(Function1 g)
        {
            return Function1.class.andThen$mcJJ$sp(this, g);
        }

        public Function1 andThen$mcVJ$sp(Function1 g)
        {
            return Function1.class.andThen$mcVJ$sp(this, g);
        }

        public String toString()
        {
            return Function1.class.toString(this);
        }

            public .eq.colon.eq()
            {
                Function1.class.$init$(this);
            }
    }


    // Unreferenced inner class scala/Predef$$eq$colon$eq$
    public static class .eq.colon.eq.
        implements Serializable
    {

        public .eq.colon.eq tpEquals()
        {
            return Predef$.MODULE$.scala$Predef$$singleton_$eq$colon$eq;
        }

        private Object readResolve()
        {
            return MODULE$;
        }

        public static final .eq.colon.eq. MODULE$ = this;

        static 
        {
            new .eq.colon.eq.();
        }

            public .eq.colon.eq.()
            {
            }
    }


    // Unreferenced inner class scala/Predef$$less$colon$less
    public static abstract class .less.colon.less
        implements Function1, Serializable
    {

        public boolean apply$mcZD$sp(double v1)
        {
            return Function1.class.apply$mcZD$sp(this, v1);
        }

        public double apply$mcDD$sp(double v1)
        {
            return Function1.class.apply$mcDD$sp(this, v1);
        }

        public float apply$mcFD$sp(double v1)
        {
            return Function1.class.apply$mcFD$sp(this, v1);
        }

        public int apply$mcID$sp(double v1)
        {
            return Function1.class.apply$mcID$sp(this, v1);
        }

        public long apply$mcJD$sp(double v1)
        {
            return Function1.class.apply$mcJD$sp(this, v1);
        }

        public void apply$mcVD$sp(double v1)
        {
            Function1.class.apply$mcVD$sp(this, v1);
        }

        public boolean apply$mcZF$sp(float v1)
        {
            return Function1.class.apply$mcZF$sp(this, v1);
        }

        public double apply$mcDF$sp(float v1)
        {
            return Function1.class.apply$mcDF$sp(this, v1);
        }

        public float apply$mcFF$sp(float v1)
        {
            return Function1.class.apply$mcFF$sp(this, v1);
        }

        public int apply$mcIF$sp(float v1)
        {
            return Function1.class.apply$mcIF$sp(this, v1);
        }

        public long apply$mcJF$sp(float v1)
        {
            return Function1.class.apply$mcJF$sp(this, v1);
        }

        public void apply$mcVF$sp(float v1)
        {
            Function1.class.apply$mcVF$sp(this, v1);
        }

        public boolean apply$mcZI$sp(int v1)
        {
            return Function1.class.apply$mcZI$sp(this, v1);
        }

        public double apply$mcDI$sp(int v1)
        {
            return Function1.class.apply$mcDI$sp(this, v1);
        }

        public float apply$mcFI$sp(int v1)
        {
            return Function1.class.apply$mcFI$sp(this, v1);
        }

        public int apply$mcII$sp(int v1)
        {
            return Function1.class.apply$mcII$sp(this, v1);
        }

        public long apply$mcJI$sp(int v1)
        {
            return Function1.class.apply$mcJI$sp(this, v1);
        }

        public void apply$mcVI$sp(int v1)
        {
            Function1.class.apply$mcVI$sp(this, v1);
        }

        public boolean apply$mcZJ$sp(long v1)
        {
            return Function1.class.apply$mcZJ$sp(this, v1);
        }

        public double apply$mcDJ$sp(long v1)
        {
            return Function1.class.apply$mcDJ$sp(this, v1);
        }

        public float apply$mcFJ$sp(long v1)
        {
            return Function1.class.apply$mcFJ$sp(this, v1);
        }

        public int apply$mcIJ$sp(long v1)
        {
            return Function1.class.apply$mcIJ$sp(this, v1);
        }

        public long apply$mcJJ$sp(long v1)
        {
            return Function1.class.apply$mcJJ$sp(this, v1);
        }

        public void apply$mcVJ$sp(long v1)
        {
            Function1.class.apply$mcVJ$sp(this, v1);
        }

        public Function1 compose(Function1 g)
        {
            return Function1.class.compose(this, g);
        }

        public Function1 compose$mcZD$sp(Function1 g)
        {
            return Function1.class.compose$mcZD$sp(this, g);
        }

        public Function1 compose$mcDD$sp(Function1 g)
        {
            return Function1.class.compose$mcDD$sp(this, g);
        }

        public Function1 compose$mcFD$sp(Function1 g)
        {
            return Function1.class.compose$mcFD$sp(this, g);
        }

        public Function1 compose$mcID$sp(Function1 g)
        {
            return Function1.class.compose$mcID$sp(this, g);
        }

        public Function1 compose$mcJD$sp(Function1 g)
        {
            return Function1.class.compose$mcJD$sp(this, g);
        }

        public Function1 compose$mcVD$sp(Function1 g)
        {
            return Function1.class.compose$mcVD$sp(this, g);
        }

        public Function1 compose$mcZF$sp(Function1 g)
        {
            return Function1.class.compose$mcZF$sp(this, g);
        }

        public Function1 compose$mcDF$sp(Function1 g)
        {
            return Function1.class.compose$mcDF$sp(this, g);
        }

        public Function1 compose$mcFF$sp(Function1 g)
        {
            return Function1.class.compose$mcFF$sp(this, g);
        }

        public Function1 compose$mcIF$sp(Function1 g)
        {
            return Function1.class.compose$mcIF$sp(this, g);
        }

        public Function1 compose$mcJF$sp(Function1 g)
        {
            return Function1.class.compose$mcJF$sp(this, g);
        }

        public Function1 compose$mcVF$sp(Function1 g)
        {
            return Function1.class.compose$mcVF$sp(this, g);
        }

        public Function1 compose$mcZI$sp(Function1 g)
        {
            return Function1.class.compose$mcZI$sp(this, g);
        }

        public Function1 compose$mcDI$sp(Function1 g)
        {
            return Function1.class.compose$mcDI$sp(this, g);
        }

        public Function1 compose$mcFI$sp(Function1 g)
        {
            return Function1.class.compose$mcFI$sp(this, g);
        }

        public Function1 compose$mcII$sp(Function1 g)
        {
            return Function1.class.compose$mcII$sp(this, g);
        }

        public Function1 compose$mcJI$sp(Function1 g)
        {
            return Function1.class.compose$mcJI$sp(this, g);
        }

        public Function1 compose$mcVI$sp(Function1 g)
        {
            return Function1.class.compose$mcVI$sp(this, g);
        }

        public Function1 compose$mcZJ$sp(Function1 g)
        {
            return Function1.class.compose$mcZJ$sp(this, g);
        }

        public Function1 compose$mcDJ$sp(Function1 g)
        {
            return Function1.class.compose$mcDJ$sp(this, g);
        }

        public Function1 compose$mcFJ$sp(Function1 g)
        {
            return Function1.class.compose$mcFJ$sp(this, g);
        }

        public Function1 compose$mcIJ$sp(Function1 g)
        {
            return Function1.class.compose$mcIJ$sp(this, g);
        }

        public Function1 compose$mcJJ$sp(Function1 g)
        {
            return Function1.class.compose$mcJJ$sp(this, g);
        }

        public Function1 compose$mcVJ$sp(Function1 g)
        {
            return Function1.class.compose$mcVJ$sp(this, g);
        }

        public Function1 andThen(Function1 g)
        {
            return Function1.class.andThen(this, g);
        }

        public Function1 andThen$mcZD$sp(Function1 g)
        {
            return Function1.class.andThen$mcZD$sp(this, g);
        }

        public Function1 andThen$mcDD$sp(Function1 g)
        {
            return Function1.class.andThen$mcDD$sp(this, g);
        }

        public Function1 andThen$mcFD$sp(Function1 g)
        {
            return Function1.class.andThen$mcFD$sp(this, g);
        }

        public Function1 andThen$mcID$sp(Function1 g)
        {
            return Function1.class.andThen$mcID$sp(this, g);
        }

        public Function1 andThen$mcJD$sp(Function1 g)
        {
            return Function1.class.andThen$mcJD$sp(this, g);
        }

        public Function1 andThen$mcVD$sp(Function1 g)
        {
            return Function1.class.andThen$mcVD$sp(this, g);
        }

        public Function1 andThen$mcZF$sp(Function1 g)
        {
            return Function1.class.andThen$mcZF$sp(this, g);
        }

        public Function1 andThen$mcDF$sp(Function1 g)
        {
            return Function1.class.andThen$mcDF$sp(this, g);
        }

        public Function1 andThen$mcFF$sp(Function1 g)
        {
            return Function1.class.andThen$mcFF$sp(this, g);
        }

        public Function1 andThen$mcIF$sp(Function1 g)
        {
            return Function1.class.andThen$mcIF$sp(this, g);
        }

        public Function1 andThen$mcJF$sp(Function1 g)
        {
            return Function1.class.andThen$mcJF$sp(this, g);
        }

        public Function1 andThen$mcVF$sp(Function1 g)
        {
            return Function1.class.andThen$mcVF$sp(this, g);
        }

        public Function1 andThen$mcZI$sp(Function1 g)
        {
            return Function1.class.andThen$mcZI$sp(this, g);
        }

        public Function1 andThen$mcDI$sp(Function1 g)
        {
            return Function1.class.andThen$mcDI$sp(this, g);
        }

        public Function1 andThen$mcFI$sp(Function1 g)
        {
            return Function1.class.andThen$mcFI$sp(this, g);
        }

        public Function1 andThen$mcII$sp(Function1 g)
        {
            return Function1.class.andThen$mcII$sp(this, g);
        }

        public Function1 andThen$mcJI$sp(Function1 g)
        {
            return Function1.class.andThen$mcJI$sp(this, g);
        }

        public Function1 andThen$mcVI$sp(Function1 g)
        {
            return Function1.class.andThen$mcVI$sp(this, g);
        }

        public Function1 andThen$mcZJ$sp(Function1 g)
        {
            return Function1.class.andThen$mcZJ$sp(this, g);
        }

        public Function1 andThen$mcDJ$sp(Function1 g)
        {
            return Function1.class.andThen$mcDJ$sp(this, g);
        }

        public Function1 andThen$mcFJ$sp(Function1 g)
        {
            return Function1.class.andThen$mcFJ$sp(this, g);
        }

        public Function1 andThen$mcIJ$sp(Function1 g)
        {
            return Function1.class.andThen$mcIJ$sp(this, g);
        }

        public Function1 andThen$mcJJ$sp(Function1 g)
        {
            return Function1.class.andThen$mcJJ$sp(this, g);
        }

        public Function1 andThen$mcVJ$sp(Function1 g)
        {
            return Function1.class.andThen$mcVJ$sp(this, g);
        }

        public String toString()
        {
            return Function1.class.toString(this);
        }

            public .less.colon.less()
            {
                Function1.class.$init$(this);
            }
    }

}
