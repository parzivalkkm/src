// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PointVectorValuePair.java

package org.apache.commons.math3.optimization;

import java.io.Serializable;
import org.apache.commons.math3.util.Pair;

/**
 * @deprecated Class PointVectorValuePair is deprecated
 */

public class PointVectorValuePair extends Pair
    implements Serializable
{
    private static class DataTransferObject
        implements Serializable
    {

        private Object readResolve()
        {
            return new PointVectorValuePair(point, value, false);
        }

        private static final long serialVersionUID = 0x13303c1L;
        private final double point[];
        private final double value[];

        public DataTransferObject(double point[], double value[])
        {
            this.point = (double[])point.clone();
            this.value = (double[])value.clone();
        }
    }


    public PointVectorValuePair(double point[], double value[])
    {
        this(point, value, true);
    }

    public PointVectorValuePair(double point[], double value[], boolean copyArray)
    {
        super(copyArray ? ((Object) (point != null ? ((Object) ((double[])point.clone())) : null)) : ((Object) (point)), copyArray ? ((Object) (value != null ? ((Object) ((double[])value.clone())) : null)) : ((Object) (value)));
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

    public double[] getValue()
    {
        double v[] = (double[])super.getValue();
        return v != null ? (double[])v.clone() : null;
    }

    public double[] getValueRef()
    {
        return (double[])super.getValue();
    }

    private Object writeReplace()
    {
        return new DataTransferObject((double[])getKey(), getValue());
    }

    public volatile Object getValue()
    {
        return getValue();
    }

    private static final long serialVersionUID = 0x13303c1L;
}
