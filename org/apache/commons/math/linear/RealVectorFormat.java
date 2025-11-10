// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RealVectorFormat.java

package org.apache.commons.math.linear;

import java.text.*;
import java.util.*;
import org.apache.commons.math.MathRuntimeException;
import org.apache.commons.math.util.CompositeFormat;

// Referenced classes of package org.apache.commons.math.linear:
//            RealVector, ArrayRealVector

public class RealVectorFormat extends CompositeFormat
{

    public RealVectorFormat()
    {
        this("{", "}", "; ", getDefaultNumberFormat());
    }

    public RealVectorFormat(NumberFormat format)
    {
        this("{", "}", "; ", format);
    }

    public RealVectorFormat(String prefix, String suffix, String separator)
    {
        this(prefix, suffix, separator, getDefaultNumberFormat());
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
        return new RealVectorFormat(getDefaultNumberFormat(locale));
    }

    public static String formatRealVector(RealVector v)
    {
        return getInstance().format(v);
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
            formatDouble(vector.getEntry(i), format, toAppendTo, pos);
        }

        toAppendTo.append(suffix);
        return toAppendTo;
    }

    public StringBuffer format(Object obj, StringBuffer toAppendTo, FieldPosition pos)
    {
        if(obj instanceof RealVector)
            return format((RealVector)obj, toAppendTo, pos);
        else
            throw MathRuntimeException.createIllegalArgumentException("cannot format a {0} instance as a real vector", new Object[] {
                obj.getClass().getName()
            });
    }

    public ArrayRealVector parse(String source)
        throws ParseException
    {
        ParsePosition parsePosition = new ParsePosition(0);
        ArrayRealVector result = parse(source, parsePosition);
        if(parsePosition.getIndex() == 0)
            throw MathRuntimeException.createParseException(parsePosition.getErrorIndex(), "unparseable real vector: \"{0}\"", new Object[] {
                source
            });
        else
            return result;
    }

    public ArrayRealVector parse(String source, ParsePosition pos)
    {
        int initialIndex = pos.getIndex();
        parseAndIgnoreWhitespace(source, pos);
        if(!parseFixedstring(source, trimmedPrefix, pos))
            return null;
        List components = new ArrayList();
        boolean loop = true;
        do
        {
            if(!loop)
                break;
            if(!components.isEmpty())
            {
                parseAndIgnoreWhitespace(source, pos);
                if(!parseFixedstring(source, trimmedSeparator, pos))
                    loop = false;
            }
            if(loop)
            {
                parseAndIgnoreWhitespace(source, pos);
                Number component = parseNumber(source, format, pos);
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
        parseAndIgnoreWhitespace(source, pos);
        if(!parseFixedstring(source, trimmedSuffix, pos))
            return null;
        double data[] = new double[components.size()];
        for(int i = 0; i < data.length; i++)
            data[i] = ((Number)components.get(i)).doubleValue();

        return new ArrayRealVector(data, false);
    }

    public Object parseObject(String source, ParsePosition pos)
    {
        return parse(source, pos);
    }

    private static final long serialVersionUID = 0xf629f36de3bfd506L;
    private static final String DEFAULT_PREFIX = "{";
    private static final String DEFAULT_SUFFIX = "}";
    private static final String DEFAULT_SEPARATOR = "; ";
    private final String prefix;
    private final String suffix;
    private final String separator;
    private final String trimmedPrefix;
    private final String trimmedSuffix;
    private final String trimmedSeparator;
    private NumberFormat format;
}
