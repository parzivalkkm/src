// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ComplexFormat.java

package org.apache.commons.math3.complex;

import java.text.*;
import java.util.Locale;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.CompositeFormat;

// Referenced classes of package org.apache.commons.math3.complex:
//            Complex

public class ComplexFormat
{

    public ComplexFormat()
    {
        imaginaryCharacter = "i";
        imaginaryFormat = CompositeFormat.getDefaultNumberFormat();
        realFormat = imaginaryFormat;
    }

    public ComplexFormat(NumberFormat format)
        throws NullArgumentException
    {
        if(format == null)
        {
            throw new NullArgumentException(LocalizedFormats.IMAGINARY_FORMAT, new Object[0]);
        } else
        {
            imaginaryCharacter = "i";
            imaginaryFormat = format;
            realFormat = format;
            return;
        }
    }

    public ComplexFormat(NumberFormat realFormat, NumberFormat imaginaryFormat)
        throws NullArgumentException
    {
        if(imaginaryFormat == null)
            throw new NullArgumentException(LocalizedFormats.IMAGINARY_FORMAT, new Object[0]);
        if(realFormat == null)
        {
            throw new NullArgumentException(LocalizedFormats.REAL_FORMAT, new Object[0]);
        } else
        {
            imaginaryCharacter = "i";
            this.imaginaryFormat = imaginaryFormat;
            this.realFormat = realFormat;
            return;
        }
    }

    public ComplexFormat(String imaginaryCharacter)
        throws NullArgumentException, NoDataException
    {
        this(imaginaryCharacter, CompositeFormat.getDefaultNumberFormat());
    }

    public ComplexFormat(String imaginaryCharacter, NumberFormat format)
        throws NullArgumentException, NoDataException
    {
        this(imaginaryCharacter, format, format);
    }

    public ComplexFormat(String imaginaryCharacter, NumberFormat realFormat, NumberFormat imaginaryFormat)
        throws NullArgumentException, NoDataException
    {
        if(imaginaryCharacter == null)
            throw new NullArgumentException();
        if(imaginaryCharacter.length() == 0)
            throw new NoDataException();
        if(imaginaryFormat == null)
            throw new NullArgumentException(LocalizedFormats.IMAGINARY_FORMAT, new Object[0]);
        if(realFormat == null)
        {
            throw new NullArgumentException(LocalizedFormats.REAL_FORMAT, new Object[0]);
        } else
        {
            this.imaginaryCharacter = imaginaryCharacter;
            this.imaginaryFormat = imaginaryFormat;
            this.realFormat = realFormat;
            return;
        }
    }

    public static Locale[] getAvailableLocales()
    {
        return NumberFormat.getAvailableLocales();
    }

    public String format(Complex c)
    {
        return format(c, new StringBuffer(), new FieldPosition(0)).toString();
    }

    public String format(Double c)
    {
        return format(new Complex(c.doubleValue(), 0.0D), new StringBuffer(), new FieldPosition(0)).toString();
    }

    public StringBuffer format(Complex complex, StringBuffer toAppendTo, FieldPosition pos)
    {
        pos.setBeginIndex(0);
        pos.setEndIndex(0);
        double re = complex.getReal();
        CompositeFormat.formatDouble(re, getRealFormat(), toAppendTo, pos);
        double im = complex.getImaginary();
        if(im < 0.0D)
        {
            toAppendTo.append(" - ");
            StringBuffer imAppendTo = formatImaginary(-im, new StringBuffer(), pos);
            toAppendTo.append(imAppendTo);
            toAppendTo.append(getImaginaryCharacter());
        } else
        if(im > 0.0D || Double.isNaN(im))
        {
            toAppendTo.append(" + ");
            StringBuffer imAppendTo = formatImaginary(im, new StringBuffer(), pos);
            toAppendTo.append(imAppendTo);
            toAppendTo.append(getImaginaryCharacter());
        }
        return toAppendTo;
    }

    private StringBuffer formatImaginary(double absIm, StringBuffer toAppendTo, FieldPosition pos)
    {
        pos.setBeginIndex(0);
        pos.setEndIndex(0);
        CompositeFormat.formatDouble(absIm, getImaginaryFormat(), toAppendTo, pos);
        if(toAppendTo.toString().equals("1"))
            toAppendTo.setLength(0);
        return toAppendTo;
    }

    public StringBuffer format(Object obj, StringBuffer toAppendTo, FieldPosition pos)
        throws MathIllegalArgumentException
    {
        StringBuffer ret = null;
        if(obj instanceof Complex)
            ret = format((Complex)obj, toAppendTo, pos);
        else
        if(obj instanceof Number)
            ret = format(new Complex(((Number)obj).doubleValue(), 0.0D), toAppendTo, pos);
        else
            throw new MathIllegalArgumentException(LocalizedFormats.CANNOT_FORMAT_INSTANCE_AS_COMPLEX, new Object[] {
                obj.getClass().getName()
            });
        return ret;
    }

    public String getImaginaryCharacter()
    {
        return imaginaryCharacter;
    }

    public NumberFormat getImaginaryFormat()
    {
        return imaginaryFormat;
    }

    public static ComplexFormat getInstance()
    {
        return getInstance(Locale.getDefault());
    }

    public static ComplexFormat getInstance(Locale locale)
    {
        NumberFormat f = CompositeFormat.getDefaultNumberFormat(locale);
        return new ComplexFormat(f);
    }

    public static ComplexFormat getInstance(String imaginaryCharacter, Locale locale)
        throws NullArgumentException, NoDataException
    {
        NumberFormat f = CompositeFormat.getDefaultNumberFormat(locale);
        return new ComplexFormat(imaginaryCharacter, f);
    }

    public NumberFormat getRealFormat()
    {
        return realFormat;
    }

    public Complex parse(String source)
        throws MathParseException
    {
        ParsePosition parsePosition = new ParsePosition(0);
        Complex result = parse(source, parsePosition);
        if(parsePosition.getIndex() == 0)
            throw new MathParseException(source, parsePosition.getErrorIndex(), org/apache/commons/math3/complex/Complex);
        else
            return result;
    }

    public Complex parse(String source, ParsePosition pos)
    {
        int initialIndex = pos.getIndex();
        CompositeFormat.parseAndIgnoreWhitespace(source, pos);
        Number re = CompositeFormat.parseNumber(source, getRealFormat(), pos);
        if(re == null)
        {
            pos.setIndex(initialIndex);
            return null;
        }
        int startIndex = pos.getIndex();
        char c = CompositeFormat.parseNextCharacter(source, pos);
        int sign = 0;
        switch(c)
        {
        case 0: // '\0'
            return new Complex(re.doubleValue(), 0.0D);

        case 45: // '-'
            sign = -1;
            break;

        case 43: // '+'
            sign = 1;
            break;

        default:
            pos.setIndex(initialIndex);
            pos.setErrorIndex(startIndex);
            return null;
        }
        CompositeFormat.parseAndIgnoreWhitespace(source, pos);
        Number im = CompositeFormat.parseNumber(source, getRealFormat(), pos);
        if(im == null)
        {
            pos.setIndex(initialIndex);
            return null;
        }
        if(!CompositeFormat.parseFixedstring(source, getImaginaryCharacter(), pos))
            return null;
        else
            return new Complex(re.doubleValue(), im.doubleValue() * (double)sign);
    }

    private static final String DEFAULT_IMAGINARY_CHARACTER = "i";
    private final String imaginaryCharacter;
    private final NumberFormat imaginaryFormat;
    private final NumberFormat realFormat;
}
