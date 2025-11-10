// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Predef.scala

package scala;

import scala.collection.IndexedSeq;
import scala.collection.Seq;
import scala.collection.generic.CanBuildFrom;
import scala.collection.immutable.List;
import scala.collection.immutable.List$;
import scala.collection.immutable.Map$;
import scala.collection.immutable.Set$;
import scala.collection.immutable.StringLike;
import scala.collection.immutable.StringOps;
import scala.collection.mutable.ArrayOps;
import scala.collection.mutable.StringBuilder;
import scala.reflect.ClassManifestFactory$;
import scala.reflect.ClassTag;
import scala.reflect.Manifest;
import scala.reflect.ManifestFactory$;
import scala.reflect.NoManifest$;
import scala.reflect.OptManifest;
import scala.runtime.ArrayCharSequence;
import scala.runtime.BoxedUnit;
import scala.runtime.Nothing$;
import scala.runtime.RichException;
import scala.runtime.SeqCharSequence;
import scala.sys.package$;
import scala.xml.TopScope$;

// Referenced classes of package scala:
//            LowPriorityImplicits, Function0, NotImplementedError, Console$, 
//            MatchError, package$, Predef, Tuple2, 
//            Tuple3

public final class Predef$ extends LowPriorityImplicits
{

    public Class classOf()
    {
        return null;
    }

    public Map$ Map()
    {
        return Map;
    }

    public Set$ Set()
    {
        return Set;
    }

    /**
     * @deprecated Method ClassManifest is deprecated
     */

    public ClassManifestFactory$ ClassManifest()
    {
        return ClassManifest;
    }

    public ManifestFactory$ Manifest()
    {
        return Manifest;
    }

    public NoManifest$ NoManifest()
    {
        return NoManifest;
    }

    public Manifest manifest(Manifest m)
    {
        return m;
    }

    /**
     * @deprecated Method classManifest is deprecated
     */

    public ClassTag classManifest(ClassTag m)
    {
        return m;
    }

    public OptManifest optManifest(OptManifest m)
    {
        return m;
    }

    public Object identity(Object x)
    {
        return x;
    }

    public Object implicitly(Object e)
    {
        return e;
    }

    public Object locally(Object x)
    {
        return x;
    }

    public TopScope$ $scope()
    {
        return $scope;
    }

    /**
     * @deprecated Method error is deprecated
     */

    public Nothing$ error(String message)
    {
        return package$.MODULE$.error(message);
    }

    /**
     * @deprecated Method exit is deprecated
     */

    public Nothing$ exit()
    {
        return package$.MODULE$.exit();
    }

    /**
     * @deprecated Method exit is deprecated
     */

    public Nothing$ exit(int status)
    {
        return package$.MODULE$.exit(status);
    }

    /**
     * @deprecated Method format is deprecated
     */

    public String format(String text, Seq xs)
    {
        return (new StringOps(text)).format(xs);
    }

    public void assert(boolean assertion)
    {
        if(assertion)
            return;
        else
            throw new AssertionError("assertion failed");
    }

    public final void assert(boolean assertion, Function0 message)
    {
        if(assertion)
            return;
        else
            throw new AssertionError((new StringBuilder()).append("assertion failed: ").append(message.apply()).toString());
    }

    public void assume(boolean assumption)
    {
        if(assumption)
            return;
        else
            throw new AssertionError("assumption failed");
    }

    public final void assume(boolean assumption, Function0 message)
    {
        if(assumption)
            return;
        else
            throw new AssertionError((new StringBuilder()).append("assumption failed: ").append(message.apply()).toString());
    }

    public void require(boolean requirement)
    {
        if(requirement)
            return;
        else
            throw new IllegalArgumentException("requirement failed");
    }

    public final void require(boolean requirement, Function0 message)
    {
        if(requirement)
            return;
        else
            throw new IllegalArgumentException((new StringBuilder()).append("requirement failed: ").append(message.apply()).toString());
    }

    public Object any2Ensuring(Object x)
    {
        return x;
    }

    public Nothing$ $qmark$qmark$qmark()
    {
        throw new NotImplementedError();
    }

    public Object any2ArrowAssoc(Object x)
    {
        return x;
    }

    public void print(Object x)
    {
        Console$.MODULE$.print(x);
    }

    public void println()
    {
        Console$.MODULE$.println();
    }

    public void println(Object x)
    {
        Console$.MODULE$.println(x);
    }

    public void printf(String text, Seq xs)
    {
        Console$.MODULE$.print((new StringOps(text)).format(xs));
    }

    public String readLine()
    {
        return Console$.MODULE$.readLine();
    }

    public String readLine(String text, Seq args)
    {
        return Console$.MODULE$.readLine(text, args);
    }

    public boolean readBoolean()
    {
        return Console$.MODULE$.readBoolean();
    }

    public byte readByte()
    {
        return Console$.MODULE$.readByte();
    }

    public short readShort()
    {
        return Console$.MODULE$.readShort();
    }

    public char readChar()
    {
        return Console$.MODULE$.readChar();
    }

    public int readInt()
    {
        return Console$.MODULE$.readInt();
    }

    public long readLong()
    {
        return Console$.MODULE$.readLong();
    }

    public float readFloat()
    {
        return Console$.MODULE$.readFloat();
    }

    public double readDouble()
    {
        return Console$.MODULE$.readDouble();
    }

    public List readf(String format)
    {
        return Console$.MODULE$.readf(format);
    }

    public Object readf1(String format)
    {
        return Console$.MODULE$.readf1(format);
    }

    public Tuple2 readf2(String format)
    {
        return Console$.MODULE$.readf2(format);
    }

    public Tuple3 readf3(String format)
    {
        return Console$.MODULE$.readf3(format);
    }

    public RichException exceptionWrapper(Throwable exc)
    {
        return new RichException(exc);
    }

    public Tuple2 tuple2ToZippedOps(Tuple2 x)
    {
        return x;
    }

    public Tuple3 tuple3ToZippedOps(Tuple3 x)
    {
        return x;
    }

    public CharSequence seqToCharSequence(IndexedSeq xs)
    {
        return new SeqCharSequence(xs);
    }

    public CharSequence arrayToCharSequence(char xs[])
    {
        return new ArrayCharSequence(xs, 0, xs.length);
    }

    public ArrayOps genericArrayOps(Object xs)
    {
label0:
        {
            ArrayOps arrayops;
            if(xs instanceof Object[])
            {
                Object aobj[] = (Object[])xs;
                arrayops = refArrayOps(aobj);
            } else
            if(xs instanceof boolean[])
            {
                boolean aflag[] = (boolean[])xs;
                arrayops = booleanArrayOps(aflag);
            } else
            if(xs instanceof byte[])
            {
                byte abyte0[] = (byte[])xs;
                arrayops = byteArrayOps(abyte0);
            } else
            if(xs instanceof char[])
            {
                char ac[] = (char[])xs;
                arrayops = charArrayOps(ac);
            } else
            if(xs instanceof double[])
            {
                double ad[] = (double[])xs;
                arrayops = doubleArrayOps(ad);
            } else
            if(xs instanceof float[])
            {
                float af[] = (float[])xs;
                arrayops = floatArrayOps(af);
            } else
            if(xs instanceof int[])
            {
                int ai[] = (int[])xs;
                arrayops = intArrayOps(ai);
            } else
            if(xs instanceof long[])
            {
                long al[] = (long[])xs;
                arrayops = longArrayOps(al);
            } else
            if(xs instanceof short[])
            {
                short aword0[] = (short[])xs;
                arrayops = shortArrayOps(aword0);
            } else
            if(xs instanceof BoxedUnit[])
            {
                BoxedUnit aboxedunit[] = (BoxedUnit[])xs;
                arrayops = unitArrayOps(aboxedunit);
            } else
            {
                if(xs != null)
                    break label0;
                arrayops = null;
            }
            return arrayops;
        }
        throw new MatchError(xs);
    }

    public ArrayOps booleanArrayOps(boolean xs[])
    {
        return new scala.collection.mutable.ArrayOps.ofBoolean(xs);
    }

    public ArrayOps byteArrayOps(byte xs[])
    {
        return new scala.collection.mutable.ArrayOps.ofByte(xs);
    }

    public ArrayOps charArrayOps(char xs[])
    {
        return new scala.collection.mutable.ArrayOps.ofChar(xs);
    }

    public ArrayOps doubleArrayOps(double xs[])
    {
        return new scala.collection.mutable.ArrayOps.ofDouble(xs);
    }

    public ArrayOps floatArrayOps(float xs[])
    {
        return new scala.collection.mutable.ArrayOps.ofFloat(xs);
    }

    public ArrayOps intArrayOps(int xs[])
    {
        return new scala.collection.mutable.ArrayOps.ofInt(xs);
    }

    public ArrayOps longArrayOps(long xs[])
    {
        return new scala.collection.mutable.ArrayOps.ofLong(xs);
    }

    public ArrayOps refArrayOps(Object xs[])
    {
        return new scala.collection.mutable.ArrayOps.ofRef(xs);
    }

    public ArrayOps shortArrayOps(short xs[])
    {
        return new scala.collection.mutable.ArrayOps.ofShort(xs);
    }

    public ArrayOps unitArrayOps(BoxedUnit xs[])
    {
        return new scala.collection.mutable.ArrayOps.ofUnit(xs);
    }

    /**
     * @deprecated Method byte2short is deprecated
     */

    public short byte2short(byte x)
    {
        return x;
    }

    /**
     * @deprecated Method byte2int is deprecated
     */

    public int byte2int(byte x)
    {
        return x;
    }

    /**
     * @deprecated Method byte2long is deprecated
     */

    public long byte2long(byte x)
    {
        return (long)x;
    }

    /**
     * @deprecated Method byte2float is deprecated
     */

    public float byte2float(byte x)
    {
        return (float)x;
    }

    /**
     * @deprecated Method byte2double is deprecated
     */

    public double byte2double(byte x)
    {
        return (double)x;
    }

    /**
     * @deprecated Method short2int is deprecated
     */

    public int short2int(short x)
    {
        return x;
    }

    /**
     * @deprecated Method short2long is deprecated
     */

    public long short2long(short x)
    {
        return (long)x;
    }

    /**
     * @deprecated Method short2float is deprecated
     */

    public float short2float(short x)
    {
        return (float)x;
    }

    /**
     * @deprecated Method short2double is deprecated
     */

    public double short2double(short x)
    {
        return (double)x;
    }

    /**
     * @deprecated Method char2int is deprecated
     */

    public int char2int(char x)
    {
        return x;
    }

    /**
     * @deprecated Method char2long is deprecated
     */

    public long char2long(char x)
    {
        return (long)x;
    }

    /**
     * @deprecated Method char2float is deprecated
     */

    public float char2float(char x)
    {
        return (float)x;
    }

    /**
     * @deprecated Method char2double is deprecated
     */

    public double char2double(char x)
    {
        return (double)x;
    }

    /**
     * @deprecated Method int2long is deprecated
     */

    public long int2long(int x)
    {
        return (long)x;
    }

    /**
     * @deprecated Method int2float is deprecated
     */

    public float int2float(int x)
    {
        return (float)x;
    }

    /**
     * @deprecated Method int2double is deprecated
     */

    public double int2double(int x)
    {
        return (double)x;
    }

    /**
     * @deprecated Method long2float is deprecated
     */

    public float long2float(long x)
    {
        return (float)x;
    }

    /**
     * @deprecated Method long2double is deprecated
     */

    public double long2double(long x)
    {
        return (double)x;
    }

    /**
     * @deprecated Method float2double is deprecated
     */

    public double float2double(float x)
    {
        return (double)x;
    }

    public Byte byte2Byte(byte x)
    {
        return Byte.valueOf(x);
    }

    public Short short2Short(short x)
    {
        return Short.valueOf(x);
    }

    public Character char2Character(char x)
    {
        return Character.valueOf(x);
    }

    public Integer int2Integer(int x)
    {
        return Integer.valueOf(x);
    }

    public Long long2Long(long x)
    {
        return Long.valueOf(x);
    }

    public Float float2Float(float x)
    {
        return Float.valueOf(x);
    }

    public Double double2Double(double x)
    {
        return Double.valueOf(x);
    }

    public Boolean boolean2Boolean(boolean x)
    {
        return Boolean.valueOf(x);
    }

    public Object byte2ByteConflict(byte x)
    {
        return new Object();
    }

    public Object short2ShortConflict(short x)
    {
        return new Object();
    }

    public Object char2CharacterConflict(char x)
    {
        return new Object();
    }

    public Object int2IntegerConflict(int x)
    {
        return new Object();
    }

    public Object long2LongConflict(long x)
    {
        return new Object();
    }

    public Object float2FloatConflict(float x)
    {
        return new Object();
    }

    public Object double2DoubleConflict(double x)
    {
        return new Object();
    }

    public Object boolean2BooleanConflict(boolean x)
    {
        return new Object();
    }

    public byte Byte2byte(Byte x)
    {
        return x.byteValue();
    }

    public short Short2short(Short x)
    {
        return x.shortValue();
    }

    public char Character2char(Character x)
    {
        return x.charValue();
    }

    public int Integer2int(Integer x)
    {
        return x.intValue();
    }

    public long Long2long(Long x)
    {
        return x.longValue();
    }

    public float Float2float(Float x)
    {
        return x.floatValue();
    }

    public double Double2double(Double x)
    {
        return x.doubleValue();
    }

    public boolean Boolean2boolean(Boolean x)
    {
        return x.booleanValue();
    }

    public Object any2stringfmt(Object x)
    {
        return x;
    }

    public String augmentString(String x)
    {
        return x;
    }

    public Object any2stringadd(Object x)
    {
        return x;
    }

    public String unaugmentString(String x)
    {
        return x;
    }

    /**
     * @deprecated Method stringCanBuildFrom is deprecated
     */

    public CanBuildFrom stringCanBuildFrom()
    {
        return StringCanBuildFrom();
    }

    public CanBuildFrom StringCanBuildFrom()
    {
        return StringCanBuildFrom;
    }

    public less.colon.less conforms()
    {
        return singleton_$less$colon$less;
    }

    private Predef$()
    {
        scala.package$ _tmp = package$.MODULE$;
        List$ _tmp1 = List$.MODULE$;
        Map = Map$.MODULE$;
        Set = Set$.MODULE$;
        ClassManifest = scala.reflect.package$.MODULE$.ClassManifest();
        Manifest = scala.reflect.package$.MODULE$.Manifest();
        NoManifest = NoManifest$.MODULE$;
        $scope = TopScope$.MODULE$;
    }

    public static final Predef$ MODULE$ = this;
    private final Map$ Map;
    private final Set$ Set;
    private final ClassManifestFactory$ ClassManifest;
    private final ManifestFactory$ Manifest;
    private final NoManifest$ NoManifest;
    private final TopScope$ $scope;
    private final CanBuildFrom StringCanBuildFrom = new anon._cls3();
    private final less.colon.less singleton_$less$colon$less = new anon._cls1();
    public final eq.colon.eq scala$Predef$$singleton_$eq$colon$eq = new anon._cls2();

    static 
    {
        new Predef$();
    }
}
