// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RichLong.scala

package scala.runtime;

import scala.collection.immutable.IndexedSeq;
import scala.collection.immutable.NumericRange;
import scala.math.*;

// Referenced classes of package scala.runtime:
//            IntegralProxy, RichLong$, BoxesRunTime

public final class RichLong
    implements IntegralProxy
{

    public static boolean equals$extension(long l, Object obj)
    {
        return RichLong$.MODULE$.equals$extension(l, obj);
    }

    public static int hashCode$extension(long l)
    {
        return RichLong$.MODULE$.hashCode$extension(l);
    }

    public static boolean isValidInt$extension(long l)
    {
        return RichLong$.MODULE$.isValidInt$extension(l);
    }

    public static boolean isValidChar$extension(long l)
    {
        return RichLong$.MODULE$.isValidChar$extension(l);
    }

    public static boolean isValidShort$extension(long l)
    {
        return RichLong$.MODULE$.isValidShort$extension(l);
    }

    public static boolean isValidByte$extension(long l)
    {
        return RichLong$.MODULE$.isValidByte$extension(l);
    }

    public static String toOctalString$extension(long l)
    {
        return RichLong$.MODULE$.toOctalString$extension(l);
    }

    public static String toHexString$extension(long l)
    {
        return RichLong$.MODULE$.toHexString$extension(l);
    }

    public static String toBinaryString$extension(long l)
    {
        return RichLong$.MODULE$.toBinaryString$extension(l);
    }

    public static scala.math.Ordering.Long. ord$extension(long l)
    {
        return RichLong$.MODULE$.ord$extension(l);
    }

    public static scala.math.Numeric.LongIsIntegral. num$extension(long l)
    {
        return RichLong$.MODULE$.num$extension(l);
    }

    public scala.collection.immutable.NumericRange.Exclusive until(Object end)
    {
        return IntegralProxy.class.until(this, end);
    }

    public scala.collection.immutable.NumericRange.Exclusive until(Object end, Object step)
    {
        return IntegralProxy.class.until(this, end, step);
    }

    public scala.collection.immutable.NumericRange.Inclusive to(Object end)
    {
        return IntegralProxy.class.to(this, end);
    }

    public scala.collection.immutable.NumericRange.Inclusive to(Object end, Object step)
    {
        return IntegralProxy.class.to(this, end, step);
    }

    public boolean isWhole()
    {
        return ScalaWholeNumberProxy.class.isWhole(this);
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

    public long self()
    {
        return self;
    }

    public scala.math.Numeric.LongIsIntegral. num()
    {
        return RichLong$.MODULE$.num$extension(self());
    }

    public scala.math.Ordering.Long. ord()
    {
        return RichLong$.MODULE$.ord$extension(self());
    }

    public String toBinaryString()
    {
        return RichLong$.MODULE$.toBinaryString$extension(self());
    }

    public String toHexString()
    {
        return RichLong$.MODULE$.toHexString$extension(self());
    }

    public String toOctalString()
    {
        return RichLong$.MODULE$.toOctalString$extension(self());
    }

    public boolean isValidByte()
    {
        return RichLong$.MODULE$.isValidByte$extension(self());
    }

    public boolean isValidShort()
    {
        return RichLong$.MODULE$.isValidShort$extension(self());
    }

    public boolean isValidChar()
    {
        return RichLong$.MODULE$.isValidChar$extension(self());
    }

    public boolean isValidInt()
    {
        return RichLong$.MODULE$.isValidInt$extension(self());
    }

    public int hashCode()
    {
        return RichLong$.MODULE$.hashCode$extension(self());
    }

    public boolean equals(Object x$1)
    {
        return RichLong$.MODULE$.equals$extension(self(), x$1);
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

    public volatile Ordering ord()
    {
        return RichLong$.MODULE$.ord$extension(self());
    }

    public volatile Numeric num()
    {
        return RichLong$.MODULE$.num$extension(self());
    }

    public volatile Integral num()
    {
        return RichLong$.MODULE$.num$extension(self());
    }

    public volatile Object self()
    {
        return BoxesRunTime.boxToLong(self());
    }

    public RichLong(long self)
    {
        this.self = self;
        super();
        scala.math.ScalaNumericAnyConversions.class.$init$(this);
        scala.Proxy.class.$init$(this);
        scala.math.Ordered.class.$init$(this);
    }

    private final long self;
}
