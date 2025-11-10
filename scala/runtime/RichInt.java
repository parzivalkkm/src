// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RichInt.scala

package scala.runtime;

import scala.collection.immutable.IndexedSeq;
import scala.collection.immutable.Range;
import scala.math.Numeric;
import scala.math.Ordering;

// Referenced classes of package scala.runtime:
//            ScalaNumberProxy, RangedProxy, RichInt$, BoxesRunTime

public final class RichInt
    implements ScalaNumberProxy, RangedProxy
{

    public static boolean equals$extension(int i, Object obj)
    {
        return RichInt$.MODULE$.equals$extension(i, obj);
    }

    public static int hashCode$extension(int i)
    {
        return RichInt$.MODULE$.hashCode$extension(i);
    }

    public static String toOctalString$extension(int i)
    {
        return RichInt$.MODULE$.toOctalString$extension(i);
    }

    public static String toHexString$extension(int i)
    {
        return RichInt$.MODULE$.toHexString$extension(i);
    }

    public static String toBinaryString$extension(int i)
    {
        return RichInt$.MODULE$.toBinaryString$extension(i);
    }

    public static int abs$extension(int i)
    {
        return RichInt$.MODULE$.abs$extension(i);
    }

    public static int max$extension(int i, int j)
    {
        return RichInt$.MODULE$.max$extension(i, j);
    }

    public static int min$extension(int i, int j)
    {
        return RichInt$.MODULE$.min$extension(i, j);
    }

    public static scala.collection.immutable.Range.Inclusive to$extension1(int i, int j, int k)
    {
        return RichInt$.MODULE$.to$extension1(i, j, k);
    }

    public static scala.collection.immutable.Range.Inclusive to$extension0(int i, int j)
    {
        return RichInt$.MODULE$.to$extension0(i, j);
    }

    public static Range until$extension1(int i, int j, int k)
    {
        return RichInt$.MODULE$.until$extension1(i, j, k);
    }

    public static Range until$extension0(int i, int j)
    {
        return RichInt$.MODULE$.until$extension0(i, j);
    }

    public static boolean isWhole$extension(int i)
    {
        return RichInt$.MODULE$.isWhole$extension(i);
    }

    public static scala.math.Ordering.Int. ord$extension(int i)
    {
        return RichInt$.MODULE$.ord$extension(i);
    }

    public static scala.math.Numeric.IntIsIntegral. num$extension(int i)
    {
        return RichInt$.MODULE$.num$extension(i);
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

    public int self()
    {
        return self;
    }

    public scala.math.Numeric.IntIsIntegral. num()
    {
        return RichInt$.MODULE$.num$extension(self());
    }

    public scala.math.Ordering.Int. ord()
    {
        return RichInt$.MODULE$.ord$extension(self());
    }

    public boolean isWhole()
    {
        return RichInt$.MODULE$.isWhole$extension(self());
    }

    public Range until(int end)
    {
        return RichInt$.MODULE$.until$extension0(self(), end);
    }

    public Range until(int end, int step)
    {
        return RichInt$.MODULE$.until$extension1(self(), end, step);
    }

    public scala.collection.immutable.Range.Inclusive to(int end)
    {
        return RichInt$.MODULE$.to$extension0(self(), end);
    }

    public scala.collection.immutable.Range.Inclusive to(int end, int step)
    {
        return RichInt$.MODULE$.to$extension1(self(), end, step);
    }

    public int min(int that)
    {
        return RichInt$.MODULE$.min$extension(self(), that);
    }

    public int max(int that)
    {
        return RichInt$.MODULE$.max$extension(self(), that);
    }

    public int abs()
    {
        return RichInt$.MODULE$.abs$extension(self());
    }

    public String toBinaryString()
    {
        return RichInt$.MODULE$.toBinaryString$extension(self());
    }

    public String toHexString()
    {
        return RichInt$.MODULE$.toHexString$extension(self());
    }

    public String toOctalString()
    {
        return RichInt$.MODULE$.toOctalString$extension(self());
    }

    public int hashCode()
    {
        return RichInt$.MODULE$.hashCode$extension(self());
    }

    public boolean equals(Object x$1)
    {
        return RichInt$.MODULE$.equals$extension(self(), x$1);
    }

    public volatile Object abs()
    {
        return BoxesRunTime.boxToInteger(RichInt$.MODULE$.abs$extension(self()));
    }

    public volatile Object max(Object that)
    {
        return BoxesRunTime.boxToInteger(RichInt$.MODULE$.max$extension(self(), BoxesRunTime.unboxToInt(that)));
    }

    public volatile Object min(Object that)
    {
        return BoxesRunTime.boxToInteger(RichInt$.MODULE$.min$extension(self(), BoxesRunTime.unboxToInt(that)));
    }

    public volatile IndexedSeq to(Object end, Object step)
    {
        return RichInt$.MODULE$.to$extension1(self(), BoxesRunTime.unboxToInt(end), BoxesRunTime.unboxToInt(step));
    }

    public volatile Object to(Object end)
    {
        return RichInt$.MODULE$.to$extension0(self(), BoxesRunTime.unboxToInt(end));
    }

    public volatile IndexedSeq until(Object end, Object step)
    {
        return RichInt$.MODULE$.until$extension1(self(), BoxesRunTime.unboxToInt(end), BoxesRunTime.unboxToInt(step));
    }

    public volatile Object until(Object end)
    {
        return RichInt$.MODULE$.until$extension0(self(), BoxesRunTime.unboxToInt(end));
    }

    public volatile Ordering ord()
    {
        return RichInt$.MODULE$.ord$extension(self());
    }

    public volatile Numeric num()
    {
        return RichInt$.MODULE$.num$extension(self());
    }

    public volatile Object self()
    {
        return BoxesRunTime.boxToInteger(self());
    }

    public RichInt(int self)
    {
        this.self = self;
        super();
        scala.math.ScalaNumericAnyConversions.class.$init$(this);
        scala.Proxy.class.$init$(this);
        scala.math.Ordered.class.$init$(this);
    }

    private final int self;
}
