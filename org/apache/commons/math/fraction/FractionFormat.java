// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FractionFormat.java

package org.apache.commons.math.fraction;

import java.text.*;
import java.util.Locale;
import org.apache.commons.math.ConvergenceException;
import org.apache.commons.math.MathRuntimeException;

// Referenced classes of package org.apache.commons.math.fraction:
//            AbstractFormat, ProperFractionFormat, Fraction

public class FractionFormat extends AbstractFormat
{

    public FractionFormat()
    {
    }

    public FractionFormat(NumberFormat format)
    {
        super(format);
    }

    public FractionFormat(NumberFormat numeratorFormat, NumberFormat denominatorFormat)
    {
        super(numeratorFormat, denominatorFormat);
    }

    public static Locale[] getAvailableLocales()
    {
        return NumberFormat.getAvailableLocales();
    }

    public static String formatFraction(Fraction f)
    {
        return getImproperInstance().format(f);
    }

    public static FractionFormat getImproperInstance()
    {
        return getImproperInstance(Locale.getDefault());
    }

    public static FractionFormat getImproperInstance(Locale locale)
    {
        return new FractionFormat(getDefaultNumberFormat(locale));
    }

    public static FractionFormat getProperInstance()
    {
        return getProperInstance(Locale.getDefault());
    }

    public static FractionFormat getProperInstance(Locale locale)
    {
        return new ProperFractionFormat(getDefaultNumberFormat(locale));
    }

    protected static NumberFormat getDefaultNumberFormat()
    {
        return getDefaultNumberFormat(Locale.getDefault());
    }

    public StringBuffer format(Fraction fraction, StringBuffer toAppendTo, FieldPosition pos)
    {
        pos.setBeginIndex(0);
        pos.setEndIndex(0);
        getNumeratorFormat().format(fraction.getNumerator(), toAppendTo, pos);
        toAppendTo.append(" / ");
        getDenominatorFormat().format(fraction.getDenominator(), toAppendTo, pos);
        return toAppendTo;
    }

    public StringBuffer format(Object obj, StringBuffer toAppendTo, FieldPosition pos)
    {
        StringBuffer ret = null;
        if(obj instanceof Fraction)
            ret = format((Fraction)obj, toAppendTo, pos);
        else
        if(obj instanceof Number)
            try
            {
                ret = format(new Fraction(((Number)obj).doubleValue()), toAppendTo, pos);
            }
            catch(ConvergenceException ex)
            {
                throw MathRuntimeException.createIllegalArgumentException("cannot convert given object to a fraction number: {0}", new Object[] {
                    ex.getLocalizedMessage()
                });
            }
        else
            throw MathRuntimeException.createIllegalArgumentException("cannot format given object as a fraction number", new Object[0]);
        return ret;
    }

    public Fraction parse(String source)
        throws ParseException
    {
        ParsePosition parsePosition = new ParsePosition(0);
        Fraction result = parse(source, parsePosition);
        if(parsePosition.getIndex() == 0)
            throw MathRuntimeException.createParseException(parsePosition.getErrorIndex(), "unparseable fraction number: \"{0}\"", new Object[] {
                source
            });
        else
            return result;
    }

    public Fraction parse(String source, ParsePosition pos)
    {
        int initialIndex = pos.getIndex();
        parseAndIgnoreWhitespace(source, pos);
        Number num = getNumeratorFormat().parse(source, pos);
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
            return new Fraction(num.intValue(), 1);

        default:
            pos.setIndex(initialIndex);
            pos.setErrorIndex(startIndex);
            return null;

        case 47: // '/'
            parseAndIgnoreWhitespace(source, pos);
            break;
        }
        Number den = getDenominatorFormat().parse(source, pos);
        if(den == null)
        {
            pos.setIndex(initialIndex);
            return null;
        } else
        {
            return new Fraction(num.intValue(), den.intValue());
        }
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

    private static final long serialVersionUID = 0x29c0e46fb61745c3L;
}
