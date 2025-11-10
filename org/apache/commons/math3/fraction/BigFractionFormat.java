// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BigFractionFormat.java

package org.apache.commons.math3.fraction;

import java.io.Serializable;
import java.math.BigInteger;
import java.text.*;
import java.util.Locale;
import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.MathParseException;
import org.apache.commons.math3.exception.util.LocalizedFormats;

// Referenced classes of package org.apache.commons.math3.fraction:
//            AbstractFormat, ProperBigFractionFormat, BigFraction

public class BigFractionFormat extends AbstractFormat
    implements Serializable
{

    public BigFractionFormat()
    {
    }

    public BigFractionFormat(NumberFormat format)
    {
        super(format);
    }

    public BigFractionFormat(NumberFormat numeratorFormat, NumberFormat denominatorFormat)
    {
        super(numeratorFormat, denominatorFormat);
    }

    public static Locale[] getAvailableLocales()
    {
        return NumberFormat.getAvailableLocales();
    }

    public static String formatBigFraction(BigFraction f)
    {
        return getImproperInstance().format(f);
    }

    public static BigFractionFormat getImproperInstance()
    {
        return getImproperInstance(Locale.getDefault());
    }

    public static BigFractionFormat getImproperInstance(Locale locale)
    {
        return new BigFractionFormat(getDefaultNumberFormat(locale));
    }

    public static BigFractionFormat getProperInstance()
    {
        return getProperInstance(Locale.getDefault());
    }

    public static BigFractionFormat getProperInstance(Locale locale)
    {
        return new ProperBigFractionFormat(getDefaultNumberFormat(locale));
    }

    public StringBuffer format(BigFraction BigFraction, StringBuffer toAppendTo, FieldPosition pos)
    {
        pos.setBeginIndex(0);
        pos.setEndIndex(0);
        getNumeratorFormat().format(BigFraction.getNumerator(), toAppendTo, pos);
        toAppendTo.append(" / ");
        getDenominatorFormat().format(BigFraction.getDenominator(), toAppendTo, pos);
        return toAppendTo;
    }

    public StringBuffer format(Object obj, StringBuffer toAppendTo, FieldPosition pos)
    {
        StringBuffer ret;
        if(obj instanceof BigFraction)
            ret = format((BigFraction)obj, toAppendTo, pos);
        else
        if(obj instanceof BigInteger)
            ret = format(new BigFraction((BigInteger)obj), toAppendTo, pos);
        else
        if(obj instanceof Number)
            ret = format(new BigFraction(((Number)obj).doubleValue()), toAppendTo, pos);
        else
            throw new MathIllegalArgumentException(LocalizedFormats.CANNOT_FORMAT_OBJECT_TO_FRACTION, new Object[0]);
        return ret;
    }

    public BigFraction parse(String source)
        throws MathParseException
    {
        ParsePosition parsePosition = new ParsePosition(0);
        BigFraction result = parse(source, parsePosition);
        if(parsePosition.getIndex() == 0)
            throw new MathParseException(source, parsePosition.getErrorIndex(), org/apache/commons/math3/fraction/BigFraction);
        else
            return result;
    }

    public BigFraction parse(String source, ParsePosition pos)
    {
        int initialIndex = pos.getIndex();
        parseAndIgnoreWhitespace(source, pos);
        BigInteger num = parseNextBigInteger(source, pos);
        if(num == null)
        {
            pos.setIndex(initialIndex);
            return null;
        }
        int startIndex = pos.getIndex();
        char c = parseNextCharacter(source, pos);
        switch(c)
        {
        case 0: // '\0'
            return new BigFraction(num);

        default:
            pos.setIndex(initialIndex);
            pos.setErrorIndex(startIndex);
            return null;

        case 47: // '/'
            parseAndIgnoreWhitespace(source, pos);
            break;
        }
        BigInteger den = parseNextBigInteger(source, pos);
        if(den == null)
        {
            pos.setIndex(initialIndex);
            return null;
        } else
        {
            return new BigFraction(num, den);
        }
    }

    protected BigInteger parseNextBigInteger(String source, ParsePosition pos)
    {
        int start = pos.getIndex();
        int end;
        for(end = source.charAt(start) != '-' ? start : start + 1; end < source.length() && Character.isDigit(source.charAt(end)); end++);
        try
        {
            BigInteger n = new BigInteger(source.substring(start, end));
            pos.setIndex(end);
            return n;
        }
        catch(NumberFormatException nfe)
        {
            pos.setErrorIndex(start);
        }
        return null;
    }

    public volatile Number parse(String x0)
        throws ParseException
    {
        return parse(x0);
    }

    public volatile Number parse(String x0, ParsePosition x1)
    {
        return parse(x0, x1);
    }

    private static final long serialVersionUID = 0xd74ed8ce99262020L;
}
