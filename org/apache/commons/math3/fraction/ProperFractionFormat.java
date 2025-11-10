// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProperFractionFormat.java

package org.apache.commons.math3.fraction;

import java.text.*;
import org.apache.commons.math3.exception.NullArgumentException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.MathUtils;

// Referenced classes of package org.apache.commons.math3.fraction:
//            FractionFormat, Fraction

public class ProperFractionFormat extends FractionFormat
{

    public ProperFractionFormat()
    {
        this(getDefaultNumberFormat());
    }

    public ProperFractionFormat(NumberFormat format)
    {
        this(format, (NumberFormat)format.clone(), (NumberFormat)format.clone());
    }

    public ProperFractionFormat(NumberFormat wholeFormat, NumberFormat numeratorFormat, NumberFormat denominatorFormat)
    {
        super(numeratorFormat, denominatorFormat);
        setWholeFormat(wholeFormat);
    }

    public StringBuffer format(Fraction fraction, StringBuffer toAppendTo, FieldPosition pos)
    {
        pos.setBeginIndex(0);
        pos.setEndIndex(0);
        int num = fraction.getNumerator();
        int den = fraction.getDenominator();
        int whole = num / den;
        num %= den;
        if(whole != 0)
        {
            getWholeFormat().format(whole, toAppendTo, pos);
            toAppendTo.append(' ');
            num = FastMath.abs(num);
        }
        getNumeratorFormat().format(num, toAppendTo, pos);
        toAppendTo.append(" / ");
        getDenominatorFormat().format(den, toAppendTo, pos);
        return toAppendTo;
    }

    public NumberFormat getWholeFormat()
    {
        return wholeFormat;
    }

    public Fraction parse(String source, ParsePosition pos)
    {
        Fraction ret = super.parse(source, pos);
        if(ret != null)
            return ret;
        int initialIndex = pos.getIndex();
        parseAndIgnoreWhitespace(source, pos);
        Number whole = getWholeFormat().parse(source, pos);
        if(whole == null)
        {
            pos.setIndex(initialIndex);
            return null;
        }
        parseAndIgnoreWhitespace(source, pos);
        Number num = getNumeratorFormat().parse(source, pos);
        if(num == null)
        {
            pos.setIndex(initialIndex);
            return null;
        }
        if(num.intValue() < 0)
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
        }
        if(den.intValue() < 0)
        {
            pos.setIndex(initialIndex);
            return null;
        } else
        {
            int w = whole.intValue();
            int n = num.intValue();
            int d = den.intValue();
            return new Fraction((FastMath.abs(w) * d + n) * MathUtils.copySign(1, w), d);
        }
    }

    public void setWholeFormat(NumberFormat format)
    {
        if(format == null)
        {
            throw new NullArgumentException(LocalizedFormats.WHOLE_FORMAT, new Object[0]);
        } else
        {
            wholeFormat = format;
            return;
        }
    }

    public volatile Number parse(String x0, ParsePosition x1)
    {
        return parse(x0, x1);
    }

    private static final long serialVersionUID = 0xa8f621a0a61f4ddL;
    private NumberFormat wholeFormat;
}
