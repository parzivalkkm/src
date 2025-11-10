// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VectorFormat.java

package org.apache.commons.math3.geometry;

import java.text.*;
import java.util.Locale;
import org.apache.commons.math3.exception.MathParseException;
import org.apache.commons.math3.util.CompositeFormat;

// Referenced classes of package org.apache.commons.math3.geometry:
//            Vector

public abstract class VectorFormat
{

    protected VectorFormat()
    {
        this("{", "}", "; ", CompositeFormat.getDefaultNumberFormat());
    }

    protected VectorFormat(NumberFormat format)
    {
        this("{", "}", "; ", format);
    }

    protected VectorFormat(String prefix, String suffix, String separator)
    {
        this(prefix, suffix, separator, CompositeFormat.getDefaultNumberFormat());
    }

    protected VectorFormat(String prefix, String suffix, String separator, NumberFormat format)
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

    public String format(Vector vector)
    {
        return format(vector, new StringBuffer(), new FieldPosition(0)).toString();
    }

    public abstract StringBuffer format(Vector vector, StringBuffer stringbuffer, FieldPosition fieldposition);

    protected transient StringBuffer format(StringBuffer toAppendTo, FieldPosition pos, double coordinates[])
    {
        pos.setBeginIndex(0);
        pos.setEndIndex(0);
        toAppendTo.append(prefix);
        for(int i = 0; i < coordinates.length; i++)
        {
            if(i > 0)
                toAppendTo.append(separator);
            CompositeFormat.formatDouble(coordinates[i], format, toAppendTo, pos);
        }

        toAppendTo.append(suffix);
        return toAppendTo;
    }

    public abstract Vector parse(String s)
        throws MathParseException;

    public abstract Vector parse(String s, ParsePosition parseposition);

    protected double[] parseCoordinates(int dimension, String source, ParsePosition pos)
    {
        int initialIndex = pos.getIndex();
        double coordinates[] = new double[dimension];
        CompositeFormat.parseAndIgnoreWhitespace(source, pos);
        if(!CompositeFormat.parseFixedstring(source, trimmedPrefix, pos))
            return null;
        for(int i = 0; i < dimension; i++)
        {
            CompositeFormat.parseAndIgnoreWhitespace(source, pos);
            if(i > 0 && !CompositeFormat.parseFixedstring(source, trimmedSeparator, pos))
                return null;
            CompositeFormat.parseAndIgnoreWhitespace(source, pos);
            Number c = CompositeFormat.parseNumber(source, format, pos);
            if(c == null)
            {
                pos.setIndex(initialIndex);
                return null;
            }
            coordinates[i] = c.doubleValue();
        }

        CompositeFormat.parseAndIgnoreWhitespace(source, pos);
        if(!CompositeFormat.parseFixedstring(source, trimmedSuffix, pos))
            return null;
        else
            return coordinates;
    }

    public static final String DEFAULT_PREFIX = "{";
    public static final String DEFAULT_SUFFIX = "}";
    public static final String DEFAULT_SEPARATOR = "; ";
    private final String prefix;
    private final String suffix;
    private final String separator;
    private final String trimmedPrefix;
    private final String trimmedSuffix;
    private final String trimmedSeparator;
    private final NumberFormat format;
}
