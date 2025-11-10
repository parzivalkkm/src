// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RichDouble.scala

package scala.runtime;

import scala.collection.immutable.*;
import scala.math.*;

// Referenced classes of package scala.runtime:
//            FractionalProxy, RichDouble$, BoxesRunTime

public final class RichDouble
    implements FractionalProxy
{

    public static boolean equals$extension(double d, Object obj)
    {
        return RichDouble$.MODULE$.equals$extension(d, obj);
    }

    public static int hashCode$extension(double d)
    {
        return RichDouble$.MODULE$.hashCode$extension(d);
    }

    public static boolean isWhole$extension(double d)
    {
        return RichDouble$.MODULE$.isWhole$extension(d);
    }

    public static boolean isValidInt$extension(double d)
    {
        return RichDouble$.MODULE$.isValidInt$extension(d);
    }

    public static boolean isValidChar$extension(double d)
    {
        return RichDouble$.MODULE$.isValidChar$extension(d);
    }

    public static boolean isValidShort$extension(double d)
    {
        return RichDouble$.MODULE$.isValidShort$extension(d);
    }

    public static boolean isValidByte$extension(double d)
    {
        return RichDouble$.MODULE$.isValidByte$extension(d);
    }

    public static boolean isNegInfinity$extension(double d)
    {
        return RichDouble$.MODULE$.isNegInfinity$extension(d);
    }

    public static boolean isPosInfinity$extension(double d)
    {
        return RichDouble$.MODULE$.isPosInfinity$extension(d);
    }

    public static boolean isInfinity$extension(double d)
    {
        return RichDouble$.MODULE$.isInfinity$extension(d);
    }

    public static double toDegrees$extension(double d)
    {
        return RichDouble$.MODULE$.toDegrees$extension(d);
    }

    public static double toRadians$extension(double d)
    {
        return RichDouble$.MODULE$.toRadians$extension(d);
    }

    public static double floor$extension(double d)
    {
        return RichDouble$.MODULE$.floor$extension(d);
    }

    public static double ceil$extension(double d)
    {
        return RichDouble$.MODULE$.ceil$extension(d);
    }

    public static long round$extension(double d)
    {
        return RichDouble$.MODULE$.round$extension(d);
    }

    public static scala.math.Numeric.DoubleAsIfIntegral. integralNum$extension(double d)
    {
        return RichDouble$.MODULE$.integralNum$extension(d);
    }

    public static scala.math.Ordering.Double. ord$extension(double d)
    {
        return RichDouble$.MODULE$.ord$extension(d);
    }

    public static scala.math.Numeric.DoubleIsFractional. num$extension(double d)
    {
        return RichDouble$.MODULE$.num$extension(d);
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

    public double self()
    {
        return self;
    }

    public scala.math.Numeric.DoubleIsFractional. num()
    {
        return RichDouble$.MODULE$.num$extension(self());
    }

    public scala.math.Ordering.Double. ord()
    {
        return RichDouble$.MODULE$.ord$extension(self());
    }

    public scala.math.Numeric.DoubleAsIfIntegral. integralNum()
    {
        return RichDouble$.MODULE$.integralNum$extension(self());
    }

    public long round()
    {
        return RichDouble$.MODULE$.round$extension(self());
    }

    public double ceil()
    {
        return RichDouble$.MODULE$.ceil$extension(self());
    }

    public double floor()
    {
        return RichDouble$.MODULE$.floor$extension(self());
    }

    public double toRadians()
    {
        return RichDouble$.MODULE$.toRadians$extension(self());
    }

    public double toDegrees()
    {
        return RichDouble$.MODULE$.toDegrees$extension(self());
    }

    public boolean isInfinity()
    {
        return RichDouble$.MODULE$.isInfinity$extension(self());
    }

    public boolean isPosInfinity()
    {
        return RichDouble$.MODULE$.isPosInfinity$extension(self());
    }

    public boolean isNegInfinity()
    {
        return RichDouble$.MODULE$.isNegInfinity$extension(self());
    }

    public boolean isValidByte()
    {
        return RichDouble$.MODULE$.isValidByte$extension(self());
    }

    public boolean isValidShort()
    {
        return RichDouble$.MODULE$.isValidShort$extension(self());
    }

    public boolean isValidChar()
    {
        return RichDouble$.MODULE$.isValidChar$extension(self());
    }

    public boolean isValidInt()
    {
        return RichDouble$.MODULE$.isValidInt$extension(self());
    }

    public boolean isWhole()
    {
        return RichDouble$.MODULE$.isWhole$extension(self());
    }

    public int hashCode()
    {
        return RichDouble$.MODULE$.hashCode$extension(self());
    }

    public boolean equals(Object x$1)
    {
        return RichDouble$.MODULE$.equals$extension(self(), x$1);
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
        return RichDouble$.MODULE$.integralNum$extension(self());
    }

    public volatile Ordering ord()
    {
        return RichDouble$.MODULE$.ord$extension(self());
    }

    public volatile Numeric num()
    {
        return RichDouble$.MODULE$.num$extension(self());
    }

    public volatile Fractional num()
    {
        return RichDouble$.MODULE$.num$extension(self());
    }

    public volatile Object self()
    {
        return BoxesRunTime.boxToDouble(self());
    }

    public RichDouble(double self)
    {
        this.self = self;
        super();
        scala.math.ScalaNumericAnyConversions.class.$init$(this);
        scala.Proxy.class.$init$(this);
        scala.math.Ordered.class.$init$(this);
    }

    private final double self;
}
