// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProperBigFractionFormat.java

package org.apache.commons.math3.fraction;

import java.math.BigInteger;
import java.text.*;
import org.apache.commons.math3.exception.NullArgumentException;
import org.apache.commons.math3.exception.util.LocalizedFormats;

// Referenced classes of package org.apache.commons.math3.fraction:
//            BigFractionFormat, BigFraction

public class ProperBigFractionFormat extends BigFractionFormat
{

    public ProperBigFractionFormat()
    {
        this(getDefaultNumberFormat());
    }

    public ProperBigFractionFormat(NumberFormat format)
    {
        this(format, (NumberFormat)format.clone(), (NumberFormat)format.clone());
    }

    public ProperBigFractionFormat(NumberFormat wholeFormat, NumberFormat numeratorFormat, NumberFormat denominatorFormat)
    {
        super(numeratorFormat, denominatorFormat);
        setWholeFormat(wholeFormat);
    }

    public StringBuffer format(BigFraction fraction, StringBuffer toAppendTo, FieldPosition pos)
    {
        pos.setBeginIndex(0);
        pos.setEndIndex(0);
        BigInteger num = fraction.getNumerator();
        BigInteger den = fraction.getDenominator();
        BigInteger whole = num.divide(den);
        num = num.remainder(den);
        if(!BigInteger.ZERO.equals(whole))
        {
            getWholeFormat().format(whole, toAppendTo, pos);
            toAppendTo.append(' ');
            if(num.compareTo(BigInteger.ZERO) < 0)
                num = num.negate();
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

    public BigFraction parse(String source, ParsePosition pos)
    {
        BigFraction ret = super.parse(source, pos);
        if(ret != null)
            return ret;
        int initialIndex = pos.getIndex();
        parseAndIgnoreWhitespace(source, pos);
        BigInteger whole = parseNextBigInteger(source, pos);
        if(whole == null)
        {
            pos.setIndex(initialIndex);
            return null;
        }
        parseAndIgnoreWhitespace(source, pos);
        BigInteger num = parseNextBigInteger(source, pos);
        if(num == null)
        {
            pos.setIndex(initialIndex);
            return null;
        }
        if(num.compareTo(BigInteger.ZERO) < 0)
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
        }
        if(den.compareTo(BigInteger.ZERO) < 0)
        {
            pos.setIndex(initialIndex);
            return null;
        }
        boolean wholeIsNeg = whole.compareTo(BigInteger.ZERO) < 0;
        if(wholeIsNeg)
            whole = whole.negate();
        num = whole.multiply(den).add(num);
        if(wholeIsNeg)
            num = num.negate();
        return new BigFraction(num, den);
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

    private static final long serialVersionUID = 0xa80d38ae40d4b80dL;
    private NumberFormat wholeFormat;
}
