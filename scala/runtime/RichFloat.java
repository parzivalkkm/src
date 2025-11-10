// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RichFloat.scala

package scala.runtime;

import scala.collection.immutable.*;
import scala.math.*;

// Referenced classes of package scala.runtime:
//            FractionalProxy, RichFloat$, BoxesRunTime

public final class RichFloat
    implements FractionalProxy
{

    public static boolean equals$extension(float f, Object obj)
    {
        return RichFloat$.MODULE$.equals$extension(f, obj);
    }

    public static int hashCode$extension(float f)
    {
        return RichFloat$.MODULE$.hashCode$extension(f);
    }

    public static boolean isWhole$extension(float f)
    {
        return RichFloat$.MODULE$.isWhole$extension(f);
    }

    public static boolean isValidInt$extension(float f)
    {
        return RichFloat$.MODULE$.isValidInt$extension(f);
    }

    public static boolean isValidChar$extension(float f)
    {
        return RichFloat$.MODULE$.isValidChar$extension(f);
    }

    public static boolean isValidShort$extension(float f)
    {
        return RichFloat$.MODULE$.isValidShort$extension(f);
    }

    public static boolean isValidByte$extension(float f)
    {
        return RichFloat$.MODULE$.isValidByte$extension(f);
    }

    public static boolean isNegInfinity$extension(float f)
    {
        return RichFloat$.MODULE$.isNegInfinity$extension(f);
    }

    public static boolean isPosInfinity$extension(float f)
    {
        return RichFloat$.MODULE$.isPosInfinity$extension(f);
    }

    public static boolean isInfinity$extension(float f)
    {
        return RichFloat$.MODULE$.isInfinity$extension(f);
    }

    public static float toDegrees$extension(float f)
    {
        return RichFloat$.MODULE$.toDegrees$extension(f);
    }

    public static float toRadians$extension(float f)
    {
        return RichFloat$.MODULE$.toRadians$extension(f);
    }

    public static float floor$extension(float f)
    {
        return RichFloat$.MODULE$.floor$extension(f);
    }

    public static float ceil$extension(float f)
    {
        return RichFloat$.MODULE$.ceil$extension(f);
    }

    public static int round$extension(float f)
    {
        return RichFloat$.MODULE$.round$extension(f);
    }

    public static scala.math.Numeric.FloatAsIfIntegral. integralNum$extension(float f)
    {
        return RichFloat$.MODULE$.integralNum$extension(f);
    }

    public static scala.math.Ordering.Float. ord$extension(float f)
    {
        return RichFloat$.MODULE$.ord$extension(f);
    }

    public static scala.math.Numeric.FloatIsFractional. num$extension(float f)
    {
        return RichFloat$.MODULE$.num$extension(f);
    }

    public scala.collection.immutable.Range.Partial until(Object end)
    {
        return FractionalProxy.class.until(this, end);
    }

    public scala.collection.immutable.NumericRange.Exclusive until(Object end, Object step)
    {
        return FractionalProxy.class.until(this, end, step);
    }

    public scala.collection.immutable.Range.Partial to(Object end)
    {
        return FractionalProxy.class.to(this, end);
    }

    public scala.collection.immutable.NumericRange.Inclusive to(Object end, Object step)
    {
        return FractionalProxy.class.to(this, end, step);
    }

    public Object underlying()
    {
        return ScalaNumberProxy.class.underlying(this);
    }

    public double doubleValue()
    {
        return ScalaNumberProxy.class.doubleValue(this);
    }

    public float floatValue()
    {
        return ScalaNumberProxy.class.floatValue(this);
    }

    public long longValue()
    {
        return ScalaNumberProxy.class.longValue(this);
    }

    public int intValue()
    {
        return ScalaNumberProxy.class.intValue(this);
    }

    public byte byteValue()
    {
        return ScalaNumberProxy.class.byteValue(this);
    }

    public short shortValue()
    {
        return ScalaNumberProxy.class.shortValue(this);
    }

    public Object min(Object that)
    {
        return ScalaNumberProxy.class.min(this, that);
    }

    public Object max(Object that)
    {
        return ScalaNumberProxy.class.max(this, that);
    }

    public Object abs()
    {
        return ScalaNumberProxy.class.abs(this);
    }

    public int signum()
    {
        return ScalaNumberProxy.class.signum(this);
    }

    public int compare(Object y)
    {
        return OrderedProxy.class.compare(this, y);
    }

    public boolean $less(Object that)
    {
        return scala.math.Ordered.class.$less(this, that);
    }

    public boolean $greater(Object that)
    {
        return scala.math.Ordered.class.$greater(this, that);
    }

    public boolean $less$eq(Object that)
    {
        return scala.math.Ordered.class.$less$eq(this, that);
    }

    public boolean $greater$eq(Object that)
    {
        return scala.math.Ordered.class.$greater$eq(this, that);
    }

    public int compareTo(Object that)
    {
        return scala.math.Ordered.class.compareTo(this, that);
    }

    public String toString()
    {
        return scala.Proxy.class.toString(this);
    }

    public char toChar()
    {
        return scala.math.ScalaNumericAnyConversions.class.toChar(this);
    }

    public byte toByte()
    {
        return scala.math.ScalaNumericAnyConversions.class.toByte(this);
    }

    public short toShort()
    {
        return scala.math.ScalaNumericAnyConversions.class.toShort(this);
    }

    public int toInt()
    {
        return scala.math.ScalaNumericAnyConversions.class.toInt(this);
    }

    public long toLong()
    {
        return scala.math.ScalaNumericAnyConversions.class.toLong(this);
    }

    public float toFloat()
    {
        return scala.math.ScalaNumericAnyConversions.class.toFloat(this);
    }

    public double toDouble()
    {
        return scala.math.ScalaNumericAnyConversions.class.toDouble(this);
    }

    public int unifiedPrimitiveHashcode()
    {
        return scala.math.ScalaNumericAnyConversions.class.unifiedPrimitiveHashcode(this);
    }

    public boolean unifiedPrimitiveEquals(Object x)
    {
        return scala.math.ScalaNumericAnyConversions.class.unifiedPrimitiveEquals(this, x);
    }

    public float self()
    {
        return self;
    }

    public scala.math.Numeric.FloatIsFractional. num()
    {
        return RichFloat$.MODULE$.num$extension(self());
    }

    public scala.math.Ordering.Float. ord()
    {
        return RichFloat$.MODULE$.ord$extension(self());
    }

    public scala.math.Numeric.FloatAsIfIntegral. integralNum()
    {
        return RichFloat$.MODULE$.integralNum$extension(self());
    }

    public int round()
    {
        return RichFloat$.MODULE$.round$extension(self());
    }

    public float ceil()
    {
        return RichFloat$.MODULE$.ceil$extension(self());
    }

    public float floor()
    {
        return RichFloat$.MODULE$.floor$extension(self());
    }

    public float toRadians()
    {
        return RichFloat$.MODULE$.toRadians$extension(self());
    }

    public float toDegrees()
    {
        return RichFloat$.MODULE$.toDegrees$extension(self());
    }

    public boolean isInfinity()
    {
        return RichFloat$.MODULE$.isInfinity$extension(self());
    }

    public boolean isPosInfinity()
    {
        return RichFloat$.MODULE$.isPosInfinity$extension(self());
    }

    public boolean isNegInfinity()
    {
        return RichFloat$.MODULE$.isNegInfinity$extension(self());
    }

    public boolean isValidByte()
    {
        return RichFloat$.MODULE$.isValidByte$extension(self());
    }

    public boolean isValidShort()
    {
        return RichFloat$.MODULE$.isValidShort$extension(self());
    }

    public boolean isValidChar()
    {
        return RichFloat$.MODULE$.isValidChar$extension(self());
    }

    public boolean isValidInt()
    {
        return RichFloat$.MODULE$.isValidInt$extension(self());
    }

    public boolean isWhole()
    {
        return RichFloat$.MODULE$.isWhole$extension(self());
    }

    public int hashCode()
    {
        return RichFloat$.MODULE$.hashCode$extension(self());
    }

    public boolean equals(Object x$1)
    {
        return RichFloat$.MODULE$.equals$extension(self(), x$1);
    }

    public volatile IndexedSeq to(Object end, Object step)
    {
        return to(end, step);
    }

    public volatile Object to(Object end)
    {
        return to(end);
    }

    public volatile IndexedSeq until(Object end, Object step)
    {
        return until(end, step);
    }

    public volatile Object until(Object end)
    {
        return until(end);
    }

    public volatile Integral integralNum()
    {
        return RichFloat$.MODULE$.integralNum$extension(self());
    }

    public volatile Ordering ord()
    {
        return RichFloat$.MODULE$.ord$extension(self());
    }

    public volatile Numeric num()
    {
        return RichFloat$.MODULE$.num$extension(self());
    }

    public volatile Fractional num()
    {
        return RichFloat$.MODULE$.num$extension(self());
    }

    public volatile Object self()
    {
        return BoxesRunTime.boxToFloat(self());
    }

    public RichFloat(float self)
    {
        this.self = self;
        super();
        scala.math.ScalaNumericAnyConversions.class.$init$(this);
        scala.Proxy.class.$init$(this);
        scala.math.Ordered.class.$init$(this);
    }

    private final float self;
}
