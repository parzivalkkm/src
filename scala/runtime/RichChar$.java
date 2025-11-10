// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RichChar.scala

package scala.runtime;

import scala.math.Numeric;
import scala.math.Ordering;

// Referenced classes of package scala.runtime:
//            BoxesRunTime, RichChar

public final class RichChar$
{

    public final scala.math.Numeric.CharIsIntegral. num$extension(char $this)
    {
        return scala.math.Numeric.CharIsIntegral..MODULE$;
    }

    public final scala.math.Ordering.Char. ord$extension(char $this)
    {
        return scala.math.Ordering.Char..MODULE$;
    }

    public final int asDigit$extension(char $this)
    {
        return Character.digit($this, 36);
    }

    public final boolean isControl$extension(char $this)
    {
        return Character.isISOControl($this);
    }

    public final boolean isDigit$extension(char $this)
    {
        return Character.isDigit($this);
    }

    public final boolean isLetter$extension(char $this)
    {
        return Character.isLetter($this);
    }

    public final boolean isLetterOrDigit$extension(char $this)
    {
        return Character.isLetterOrDigit($this);
    }

    public final boolean isWhitespace$extension(char $this)
    {
        return Character.isWhitespace($this);
    }

    public final boolean isSpaceChar$extension(char $this)
    {
        return Character.isSpaceChar($this);
    }

    public final boolean isHighSurrogate$extension(char $this)
    {
        return Character.isHighSurrogate($this);
    }

    public final boolean isLowSurrogate$extension(char $this)
    {
        return Character.isLowSurrogate($this);
    }

    public final boolean isSurrogate$extension(char $this)
    {
        return isHighSurrogate$extension($this) || isLowSurrogate$extension($this);
    }

    public final boolean isUnicodeIdentifierStart$extension(char $this)
    {
        return Character.isUnicodeIdentifierStart($this);
    }

    public final boolean isUnicodeIdentifierPart$extension(char $this)
    {
        return Character.isUnicodeIdentifierPart($this);
    }

    public final boolean isIdentifierIgnorable$extension(char $this)
    {
        return Character.isIdentifierIgnorable($this);
    }

    public final boolean isMirrored$extension(char $this)
    {
        return Character.isMirrored($this);
    }

    public final boolean isLower$extension(char $this)
    {
        return Character.isLowerCase($this);
    }

    public final boolean isUpper$extension(char $this)
    {
        return Character.isUpperCase($this);
    }

    public final boolean isTitleCase$extension(char $this)
    {
        return Character.isTitleCase($this);
    }

    public final char toLower$extension(char $this)
    {
        return Character.toLowerCase($this);
    }

    public final char toUpper$extension(char $this)
    {
        return Character.toUpperCase($this);
    }

    public final char toTitleCase$extension(char $this)
    {
        return Character.toTitleCase($this);
    }

    public final int getType$extension(char $this)
    {
        return Character.getType($this);
    }

    public final int getNumericValue$extension(char $this)
    {
        return Character.getNumericValue($this);
    }

    public final byte getDirectionality$extension(char $this)
    {
        return Character.getDirectionality($this);
    }

    public final char reverseBytes$extension(char $this)
    {
        return Character.reverseBytes($this);
    }

    public final int hashCode$extension(char $this)
    {
        return BoxesRunTime.boxToCharacter($this).hashCode();
    }

    public final boolean equals$extension(char $this, Object x$1)
    {
        boolean flag;
        if(x$1 instanceof RichChar)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L2; else goto _L1
_L1:
        char c = ((RichChar)x$1).self();
        if($this != c) goto _L2; else goto _L3
_L3:
        true;
          goto _L4
_L2:
        false;
_L4:
        return;
    }

    private RichChar$()
    {
    }

    public static final RichChar$ MODULE$ = this;

    static 
    {
        new RichChar$();
    }
}
