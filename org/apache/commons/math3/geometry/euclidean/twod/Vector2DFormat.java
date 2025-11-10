// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Vector2DFormat.java

package org.apache.commons.math3.geometry.euclidean.twod;

import java.text.*;
import java.util.Locale;
import org.apache.commons.math3.exception.MathParseException;
import org.apache.commons.math3.geometry.Vector;
import org.apache.commons.math3.geometry.VectorFormat;
import org.apache.commons.math3.util.CompositeFormat;

// Referenced classes of package org.apache.commons.math3.geometry.euclidean.twod:
//            Vector2D

public class Vector2DFormat extends VectorFormat
{

    public Vector2DFormat()
    {
        super("{", "}", "; ", CompositeFormat.getDefaultNumberFormat());
    }

    public Vector2DFormat(NumberFormat format)
    {
        super("{", "}", "; ", format);
    }

    public Vector2DFormat(String prefix, String suffix, String separator)
    {
        super(prefix, suffix, separator, CompositeFormat.getDefaultNumberFormat());
    }

    public Vector2DFormat(String prefix, String suffix, String separator, NumberFormat format)
    {
        super(prefix, suffix, separator, format);
    }

    public static Vector2DFormat getInstance()
    {
        return getInstance(Locale.getDefault());
    }

    public static Vector2DFormat getInstance(Locale locale)
    {
        return new Vector2DFormat(CompositeFormat.getDefaultNumberFormat(locale));
    }

    public StringBuffer format(Vector vector, StringBuffer toAppendTo, FieldPosition pos)
    {
        Vector2D p2 = (Vector2D)vector;
        return format(toAppendTo, pos, new double[] {
            p2.getX(), p2.getY()
        });
    }

    public Vector2D parse(String source)
        throws MathParseException
    {
        ParsePosition parsePosition = new ParsePosition(0);
        Vector2D result = parse(source, parsePosition);
        if(parsePosition.getIndex() == 0)
            throw new MathParseException(source, parsePosition.getErrorIndex(), org/apache/commons/math3/geometry/euclidean/twod/Vector2D);
        else
            return result;
    }

    public Vector2D parse(String source, ParsePosition pos)
    {
        double coordinates[] = parseCoordinates(2, source, pos);
        if(coordinates == null)
            return null;
        else
            return new Vector2D(coordinates[0], coordinates[1]);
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
