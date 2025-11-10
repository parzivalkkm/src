// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PointValuePair.java

package org.apache.commons.math3.optimization;

import java.io.Serializable;
import org.apache.commons.math3.util.Pair;

/**
 * @deprecated Class PointValuePair is deprecated
 */

public class PointValuePair extends Pair
    implements Serializable
{
    private static class DataTransferObject
        implements Serializable
    {

        private Object readResolve()
        {
            return new PointValuePair(point, value, false);
        }

        private static final long serialVersionUID = 0x13303c1L;
        private final double point[];
        private final double value;

        public DataTransferObject(double point[], double value)
        {
            this.point = (double[])point.clone();
            this.value = value;
        }
    }


    public PointValuePair(double point[], double value)
    {
        this(point, value, true);
    }

    public PointValuePair(double point[], double value, boolean copyArray)
    {
        super(copyArray ? ((Object) (point != null ? ((Object) ((double[])point.clone())) : null)) : ((Object) (point)), Double.valueOf(value));
    }

    public double[] getPoint()
    {
        double p[] = (double[])getKey();
        return p != null ? (double[])p.clone() : null;
    }

    public double[] getPointRef()
    {
        return (double[])getKey();
    }

    private Object writeReplace()
    {
        return new DataTransferObject((double[])getKey(), ((Double)getValue()).doubleValue());
    }

    private static final long serialVersionUID = 0x13303c1L;
}
