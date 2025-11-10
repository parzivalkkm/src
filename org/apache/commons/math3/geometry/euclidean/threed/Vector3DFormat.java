// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Vector3DFormat.java

package org.apache.commons.math3.geometry.euclidean.threed;

import java.text.*;
import java.util.Locale;
import org.apache.commons.math3.exception.MathParseException;
import org.apache.commons.math3.geometry.Vector;
import org.apache.commons.math3.geometry.VectorFormat;
import org.apache.commons.math3.util.CompositeFormat;

// Referenced classes of package org.apache.commons.math3.geometry.euclidean.threed:
//            Vector3D

public class Vector3DFormat extends VectorFormat
{

    public Vector3DFormat()
    {
        super("{", "}", "; ", CompositeFormat.getDefaultNumberFormat());
    }

    public Vector3DFormat(NumberFormat format)
    {
        super("{", "}", "; ", format);
    }

    public Vector3DFormat(String prefix, String suffix, String separator)
    {
        super(prefix, suffix, separator, CompositeFormat.getDefaultNumberFormat());
    }

    public Vector3DFormat(String prefix, String suffix, String separator, NumberFormat format)
    {
        super(prefix, suffix, separator, format);
    }

    public static Vector3DFormat getInstance()
    {
        return getInstance(Locale.getDefault());
    }

    public static Vector3DFormat getInstance(Locale locale)
    {
        return new Vector3DFormat(CompositeFormat.getDefaultNumberFormat(locale));
    }

    public StringBuffer format(Vector vector, StringBuffer toAppendTo, FieldPosition pos)
    {
        Vector3D v3 = (Vector3D)vector;
        return format(toAppendTo, pos, new double[] {
            v3.getX(), v3.getY(), v3.getZ()
        });
    }

    public Vector3D parse(String source)
        throws MathParseException
    {
        ParsePosition parsePosition = new ParsePosition(0);
        Vector3D result = parse(source, parsePosition);
        if(parsePosition.getIndex() == 0)
            throw new MathParseException(source, parsePosition.getErrorIndex(), org/apache/commons/math3/geometry/euclidean/threed/Vector3D);
        else
            return result;
    }

    public Vector3D parse(String source, ParsePosition pos)
    {
        double coordinates[] = parseCoordinates(3, source, pos);
        if(coordinates == null)
            return null;
        else
            return new Vector3D(coordinates[0], coordinates[1], coordinates[2]);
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
