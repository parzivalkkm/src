// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RealVectorFormat.java

package org.apache.commons.math3.linear;

import java.text.*;
import java.util.*;
import org.apache.commons.math3.exception.MathParseException;
import org.apache.commons.math3.util.CompositeFormat;

// Referenced classes of package org.apache.commons.math3.linear:
//            ArrayRealVector, RealVector

public class RealVectorFormat
{

    public RealVectorFormat()
    {
        this("{", "}", "; ", CompositeFormat.getDefaultNumberFormat());
    }

    public RealVectorFormat(NumberFormat format)
    {
        this("{", "}", "; ", format);
    }

    public RealVectorFormat(String prefix, String suffix, String separator)
    {
        this(prefix, suffix, separator, CompositeFormat.getDefaultNumberFormat());
    }

    public RealVectorFormat(String prefix, String suffix, String separator, NumberFormat format)
    {
        this.prefix = prefix;
        this.suffix = suffix;
        this.separator = separator;
        trimmedPrefix = prefix.trim();
        trimmedSuffix = suffix.trim();
        trimmedSeparator = separator.trim();
        this.format = format;
    }

    public static Locale[] getAvailableLocales()
    {
        return NumberFormat.getAvailableLocales();
    }

    public String getPrefix()
    {
        return prefix;
    }

    public String getSuffix()
    {
        return suffix;
    }

    public String getSeparator()
    {
        return separator;
    }

    public NumberFormat getFormat()
    {
        return format;
    }

    public static RealVectorFormat getInstance()
    {
        return getInstance(Locale.getDefault());
    }

    public static RealVectorFormat getInstance(Locale locale)
    {
        return new RealVectorFormat(CompositeFormat.getDefaultNumberFormat(locale));
    }

    public String format(RealVector v)
    {
        return format(v, new StringBuffer(), new FieldPosition(0)).toString();
    }

    public StringBuffer format(RealVector vector, StringBuffer toAppendTo, FieldPosition pos)
    {
        pos.setBeginIndex(0);
        pos.setEndIndex(0);
        toAppendTo.append(prefix);
        for(int i = 0; i < vector.getDimension(); i++)
        {
            if(i > 0)
                toAppendTo.append(separator);
            CompositeFormat.formatDouble(vector.getEntry(i), format, toAppendTo, pos);
        }

        toAppendTo.append(suffix);
        return toAppendTo;
    }

    public ArrayRealVector parse(String source)
    {
        ParsePosition parsePosition = new ParsePosition(0);
        ArrayRealVector result = parse(source, parsePosition);
        if(parsePosition.getIndex() == 0)
            throw new MathParseException(source, parsePosition.getErrorIndex(), org/apache/commons/math3/linear/ArrayRealVector);
        else
            return result;
    }

    public ArrayRealVector parse(String source, ParsePosition pos)
    {
        int initialIndex = pos.getIndex();
        CompositeFormat.parseAndIgnoreWhitespace(source, pos);
        if(!CompositeFormat.parseFixedstring(source, trimmedPrefix, pos))
            return null;
        List components = new ArrayList();
        boolean loop = true;
        do
        {
            if(!loop)
                break;
            if(!components.isEmpty())
            {
                CompositeFormat.parseAndIgnoreWhitespace(source, pos);
                if(!CompositeFormat.parseFixedstring(source, trimmedSeparator, pos))
                    loop = false;
            }
            if(loop)
            {
                CompositeFormat.parseAndIgnoreWhitespace(source, pos);
                Number component = CompositeFormat.parseNumber(source, format, pos);
                if(component != null)
                {
                    components.add(component);
                } else
                {
                    pos.setIndex(initialIndex);
                    return null;
                }
            }
        } while(true);
        CompositeFormat.parseAndIgnoreWhitespace(source, pos);
        if(!CompositeFormat.parseFixedstring(source, trimmedSuffix, pos))
            return null;
        double data[] = new double[components.size()];
        for(int i = 0; i < data.length; i++)
            data[i] = ((Number)components.get(i)).doubleValue();

        return new ArrayRealVector(data, false);
    }

    private static final String DEFAULT_PREFIX = "{";
    private static final String DEFAULT_SUFFIX = "}";
    private static final String DEFAULT_SEPARATOR = "; ";
    private final String prefix;
    private final String suffix;
    private final String separator;
    private final String trimmedPrefix;
    private final String trimmedSuffix;
    private final String trimmedSeparator;
    private final NumberFormat format;
}
