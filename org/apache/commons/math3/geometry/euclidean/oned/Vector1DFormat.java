// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Vector1DFormat.java

package org.apache.commons.math3.geometry.euclidean.oned;

import java.text.*;
import java.util.Locale;
import org.apache.commons.math3.exception.MathParseException;
import org.apache.commons.math3.geometry.Vector;
import org.apache.commons.math3.geometry.VectorFormat;
import org.apache.commons.math3.util.CompositeFormat;

// Referenced classes of package org.apache.commons.math3.geometry.euclidean.oned:
//            Vector1D

public class Vector1DFormat extends VectorFormat
{

    public Vector1DFormat()
    {
        super("{", "}", "; ", CompositeFormat.getDefaultNumberFormat());
    }

    public Vector1DFormat(NumberFormat format)
    {
        super("{", "}", "; ", format);
    }

    public Vector1DFormat(String prefix, String suffix)
    {
        super(prefix, suffix, "; ", CompositeFormat.getDefaultNumberFormat());
    }

    public Vector1DFormat(String prefix, String suffix, NumberFormat format)
    {
        super(prefix, suffix, "; ", format);
    }

    public static Vector1DFormat getInstance()
    {
        return getInstance(Locale.getDefault());
    }

    public static Vector1DFormat getInstance(Locale locale)
    {
        return new Vector1DFormat(CompositeFormat.getDefaultNumberFormat(locale));
    }

    public StringBuffer format(Vector vector, StringBuffer toAppendTo, FieldPosition pos)
    {
        Vector1D p1 = (Vector1D)vector;
        return format(toAppendTo, pos, new double[] {
            p1.getX()
        });
    }

    public Vector1D parse(String source)
        throws MathParseException
    {
        ParsePosition parsePosition = new ParsePosition(0);
        Vector1D result = parse(source, parsePosition);
        if(parsePosition.getIndex() == 0)
            throw new MathParseException(source, parsePosition.getErrorIndex(), org/apache/commons/math3/geometry/euclidean/oned/Vector1D);
        else
            return result;
    }

    public Vector1D parse(String source, ParsePosition pos)
    {
        double coordinates[] = parseCoordinates(1, source, pos);
        if(coordinates == null)
            return null;
        else
            return new Vector1D(coordinates[0]);
    }

    public volatile Vector parse(String x0, ParsePosition x1)
    {
        return parse(x0, x1);
    }

    public volatile Vector parse(String x0)
        throws MathParseException
    {
        return parse(x0);
    }
}
