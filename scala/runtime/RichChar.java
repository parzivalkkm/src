// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RichChar.scala

package scala.runtime;

import scala.collection.immutable.IndexedSeq;
import scala.collection.immutable.NumericRange;
import scala.math.*;

// Referenced classes of package scala.runtime:
//            IntegralProxy, RichChar$, BoxesRunTime

public final class RichChar
    implements IntegralProxy
{

    public static boolean equals$extension(char c, Object obj)
    {
        return RichChar$.MODULE$.equals$extension(c, obj);
    }

    public static int hashCode$extension(char c)
    {
        return RichChar$.MODULE$.hashCode$extension(c);
    }

    public static char reverseBytes$extension(char c)
    {
        return RichChar$.MODULE$.reverseBytes$extension(c);
    }

    public static byte getDirectionality$extension(char c)
    {
        return RichChar$.MODULE$.getDirectionality$extension(c);
    }

    public static int getNumericValue$extension(char c)
    {
        return RichChar$.MODULE$.getNumericValue$extension(c);
    }

    public static int getType$extension(char c)
    {
        return RichChar$.MODULE$.getType$extension(c);
    }

    public static char toTitleCase$extension(char c)
    {
        return RichChar$.MODULE$.toTitleCase$extension(c);
    }

    public static char toUpper$extension(char c)
    {
        return RichChar$.MODULE$.toUpper$extension(c);
    }

    public static char toLower$extension(char c)
    {
        return RichChar$.MODULE$.toLower$extension(c);
    }

    public static boolean isTitleCase$extension(char c)
    {
        return RichChar$.MODULE$.isTitleCase$extension(c);
    }

    public static boolean isUpper$extension(char c)
    {
        return RichChar$.MODULE$.isUpper$extension(c);
    }

    public static boolean isLower$extension(char c)
    {
        return RichChar$.MODULE$.isLower$extension(c);
    }

    public static boolean isMirrored$extension(char c)
    {
        return RichChar$.MODULE$.isMirrored$extension(c);
    }

    public static boolean isIdentifierIgnorable$extension(char c)
    {
        return RichChar$.MODULE$.isIdentifierIgnorable$extension(c);
    }

    public static boolean isUnicodeIdentifierPart$extension(char c)
    {
        return RichChar$.MODULE$.isUnicodeIdentifierPart$extension(c);
    }

    public static boolean isUnicodeIdentifierStart$extension(char c)
    {
        return RichChar$.MODULE$.isUnicodeIdentifierStart$extension(c);
    }

    public static boolean isSurrogate$extension(char c)
    {
        return RichChar$.MODULE$.isSurrogate$extension(c);
    }

    public static boolean isLowSurrogate$extension(char c)
    {
        return RichChar$.MODULE$.isLowSurrogate$extension(c);
    }

    public static boolean isHighSurrogate$extension(char c)
    {
        return RichChar$.MODULE$.isHighSurrogate$extension(c);
    }

    public static boolean isSpaceChar$extension(char c)
    {
        return RichChar$.MODULE$.isSpaceChar$extension(c);
    }

    public static boolean isWhitespace$extension(char c)
    {
        return RichChar$.MODULE$.isWhitespace$extension(c);
    }

    public static boolean isLetterOrDigit$extension(char c)
    {
        return RichChar$.MODULE$.isLetterOrDigit$extension(c);
    }

    public static boolean isLetter$extension(char c)
    {
        return RichChar$.MODULE$.isLetter$extension(c);
    }

    public static boolean isDigit$extension(char c)
    {
        return RichChar$.MODULE$.isDigit$extension(c);
    }

    public static boolean isControl$extension(char c)
    {
        return RichChar$.MODULE$.isControl$extension(c);
    }

    public static int asDigit$extension(char c)
    {
        return RichChar$.MODULE$.asDigit$extension(c);
    }

    public static scala.math.Ordering.Char. ord$extension(char c)
    {
        return RichChar$.MODULE$.ord$extension(c);
    }

    public static scala.math.Numeric.CharIsIntegral. num$extension(char c)
    {
        return RichChar$.MODULE$.num$extension(c);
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

    public char self()
    {
        return self;
    }

    public scala.math.Numeric.CharIsIntegral. num()
    {
        return RichChar$.MODULE$.num$extension(self());
    }

    public scala.math.Ordering.Char. ord()
    {
        return RichChar$.MODULE$.ord$extension(self());
    }

    public int asDigit()
    {
        return RichChar$.MODULE$.asDigit$extension(self());
    }

    public boolean isControl()
    {
        return RichChar$.MODULE$.isControl$extension(self());
    }

    public boolean isDigit()
    {
        return RichChar$.MODULE$.isDigit$extension(self());
    }

    public boolean isLetter()
    {
        return RichChar$.MODULE$.isLetter$extension(self());
    }

    public boolean isLetterOrDigit()
    {
        return RichChar$.MODULE$.isLetterOrDigit$extension(self());
    }

    public boolean isWhitespace()
    {
        return RichChar$.MODULE$.isWhitespace$extension(self());
    }

    public boolean isSpaceChar()
    {
        return RichChar$.MODULE$.isSpaceChar$extension(self());
    }

    public boolean isHighSurrogate()
    {
        return RichChar$.MODULE$.isHighSurrogate$extension(self());
    }

    public boolean isLowSurrogate()
    {
        return RichChar$.MODULE$.isLowSurrogate$extension(self());
    }

    public boolean isSurrogate()
    {
        return RichChar$.MODULE$.isSurrogate$extension(self());
    }

    public boolean isUnicodeIdentifierStart()
    {
        return RichChar$.MODULE$.isUnicodeIdentifierStart$extension(self());
    }

    public boolean isUnicodeIdentifierPart()
    {
        return RichChar$.MODULE$.isUnicodeIdentifierPart$extension(self());
    }

    public boolean isIdentifierIgnorable()
    {
        return RichChar$.MODULE$.isIdentifierIgnorable$extension(self());
    }

    public boolean isMirrored()
    {
        return RichChar$.MODULE$.isMirrored$extension(self());
    }

    public boolean isLower()
    {
        return RichChar$.MODULE$.isLower$extension(self());
    }

    public boolean isUpper()
    {
        return RichChar$.MODULE$.isUpper$extension(self());
    }

    public boolean isTitleCase()
    {
        return RichChar$.MODULE$.isTitleCase$extension(self());
    }

    public char toLower()
    {
        return RichChar$.MODULE$.toLower$extension(self());
    }

    public char toUpper()
    {
        return RichChar$.MODULE$.toUpper$extension(self());
    }

    public char toTitleCase()
    {
        return RichChar$.MODULE$.toTitleCase$extension(self());
    }

    public int getType()
    {
        return RichChar$.MODULE$.getType$extension(self());
    }

    public int getNumericValue()
    {
        return RichChar$.MODULE$.getNumericValue$extension(self());
    }

    public byte getDirectionality()
    {
        return RichChar$.MODULE$.getDirectionality$extension(self());
    }

    public char reverseBytes()
    {
        return RichChar$.MODULE$.reverseBytes$extension(self());
    }

    public int hashCode()
    {
        return RichChar$.MODULE$.hashCode$extension(self());
    }

    public boolean equals(Object x$1)
    {
        return RichChar$.MODULE$.equals$extension(self(), x$1);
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
        return RichChar$.MODULE$.ord$extension(self());
    }

    public volatile Numeric num()
    {
        return RichChar$.MODULE$.num$extension(self());
    }

    public volatile Integral num()
    {
        return RichChar$.MODULE$.num$extension(self());
    }

    public volatile Object self()
    {
        return BoxesRunTime.boxToCharacter(self());
    }

    public RichChar(char self)
    {
        this.self = self;
        super();
        scala.math.ScalaNumericAnyConversions.class.$init$(this);
        scala.Proxy.class.$init$(this);
        scala.math.Ordered.class.$init$(this);
    }

    private final char self;
}
