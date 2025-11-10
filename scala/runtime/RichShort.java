// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RichShort.scala

package scala.runtime;

import scala.math.Numeric;
import scala.math.Ordering;

// Referenced classes of package scala.runtime:
//            ScalaWholeNumberProxy, RichShort$, BoxesRunTime

public final class RichShort
    implements ScalaWholeNumberProxy
{

    public static boolean equals$extension(short word0, Object obj)
    {
        return RichShort$.MODULE$.equals$extension(word0, obj);
    }

    public static int hashCode$extension(short word0)
    {
        return RichShort$.MODULE$.hashCode$extension(word0);
    }

    public static scala.math.Ordering.Short. ord$extension(short word0)
    {
        return RichShort$.MODULE$.ord$extension(word0);
    }

    public static scala.math.Numeric.ShortIsIntegral. num$extension(short word0)
    {
        return RichShort$.MODULE$.num$extension(word0);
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

    public boolean isValidByte()
    {
        return scala.math.ScalaNumericAnyConversions.class.isValidByte(this);
    }

    public boolean isValidShort()
    {
        return scala.math.ScalaNumericAnyConversions.class.isValidShort(this);
    }

    public boolean isValidInt()
    {
        return scala.math.ScalaNumericAnyConversions.class.isValidInt(this);
    }

    public boolean isValidChar()
    {
        return scala.math.ScalaNumericAnyConversions.class.isValidChar(this);
    }

    public int unifiedPrimitiveHashcode()
    {
        return scala.math.ScalaNumericAnyConversions.class.unifiedPrimitiveHashcode(this);
    }

    public boolean unifiedPrimitiveEquals(Object x)
    {
        return scala.math.ScalaNumericAnyConversions.class.unifiedPrimitiveEquals(this, x);
    }

    public short self()
    {
        return self;
    }

    public scala.math.Numeric.ShortIsIntegral. num()
    {
        return RichShort$.MODULE$.num$extension(self());
    }

    public scala.math.Ordering.Short. ord()
    {
        return RichShort$.MODULE$.ord$extension(self());
    }

    public int hashCode()
    {
        return RichShort$.MODULE$.hashCode$extension(self());
    }

    public boolean equals(Object x$1)
    {
        return RichShort$.MODULE$.equals$extension(self(), x$1);
    }

    public volatile Ordering ord()
    {
        return RichShort$.MODULE$.ord$extension(self());
    }

    public volatile Numeric num()
    {
        return RichShort$.MODULE$.num$extension(self());
    }

    public volatile Object self()
    {
        return BoxesRunTime.boxToShort(self());
    }

    public RichShort(short self)
    {
        this.self = self;
        super();
        scala.math.ScalaNumericAnyConversions.class.$init$(this);
        scala.Proxy.class.$init$(this);
        scala.math.Ordered.class.$init$(this);
    }

    private final short self;
}
