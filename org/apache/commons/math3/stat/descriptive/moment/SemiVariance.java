// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SemiVariance.java

package org.apache.commons.math3.stat.descriptive.moment;

import java.io.Serializable;
import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.NullArgumentException;
import org.apache.commons.math3.stat.descriptive.AbstractUnivariateStatistic;
import org.apache.commons.math3.stat.descriptive.UnivariateStatistic;
import org.apache.commons.math3.util.MathUtils;

// Referenced classes of package org.apache.commons.math3.stat.descriptive.moment:
//            Mean

public class SemiVariance extends AbstractUnivariateStatistic
    implements Serializable
{
    public static final class Direction extends Enum
    {

        public static Direction[] values()
        {
            return (Direction[])$VALUES.clone();
        }

        public static Direction valueOf(String name)
        {
            return (Direction)Enum.valueOf(org/apache/commons/math3/stat/descriptive/moment/SemiVariance$Direction, name);
        }

        boolean getDirection()
        {
            return direction;
        }

        public static final Direction UPSIDE;
        public static final Direction DOWNSIDE;
        private boolean direction;
        private static final Direction $VALUES[];

        static 
        {
            UPSIDE = new Direction("UPSIDE", 0, true);
            DOWNSIDE = new Direction("DOWNSIDE", 1, false);
            $VALUES = (new Direction[] {
                UPSIDE, DOWNSIDE
            });
        }

        private Direction(String s, int i, boolean b)
        {
            super(s, i);
            direction = b;
        }
    }


    public SemiVariance()
    {
        biasCorrected = true;
        varianceDirection = Direction.DOWNSIDE;
    }

    public SemiVariance(boolean biasCorrected)
    {
        this.biasCorrected = true;
        varianceDirection = Direction.DOWNSIDE;
        this.biasCorrected = biasCorrected;
    }

    public SemiVariance(Direction direction)
    {
        biasCorrected = true;
        varianceDirection = Direction.DOWNSIDE;
        varianceDirection = direction;
    }

    public SemiVariance(boolean corrected, Direction direction)
    {
        biasCorrected = true;
        varianceDirection = Direction.DOWNSIDE;
        biasCorrected = corrected;
        varianceDirection = direction;
    }

    public SemiVariance(SemiVariance original)
        throws NullArgumentException
    {
        biasCorrected = true;
        varianceDirection = Direction.DOWNSIDE;
        copy(original, this);
    }

    public SemiVariance copy()
    {
        SemiVariance result = new SemiVariance();
        copy(this, result);
        return result;
    }

    public static void copy(SemiVariance source, SemiVariance dest)
        throws NullArgumentException
    {
        MathUtils.checkNotNull(source);
        MathUtils.checkNotNull(dest);
        dest.setData(source.getDataRef());
        dest.biasCorrected = source.biasCorrected;
        dest.varianceDirection = source.varianceDirection;
    }

    public double evaluate(double values[], int start, int length)
        throws MathIllegalArgumentException
    {
        double m = (new Mean()).evaluate(values, start, length);
        return evaluate(values, m, varianceDirection, biasCorrected, 0, values.length);
    }

    public double evaluate(double values[], Direction direction)
        throws MathIllegalArgumentException
    {
        double m = (new Mean()).evaluate(values);
        return evaluate(values, m, direction, biasCorrected, 0, values.length);
    }

    public double evaluate(double values[], double cutoff)
        throws MathIllegalArgumentException
    {
        return evaluate(values, cutoff, varianceDirection, biasCorrected, 0, values.length);
    }

    public double evaluate(double values[], double cutoff, Direction direction)
        throws MathIllegalArgumentException
    {
        return evaluate(values, cutoff, direction, biasCorrected, 0, values.length);
    }

    public double evaluate(double values[], double cutoff, Direction direction, boolean corrected, int start, int length)
        throws MathIllegalArgumentException
    {
        test(values, start, length);
        if(values.length == 0)
            return (0.0D / 0.0D);
        if(values.length == 1)
            return 0.0D;
        boolean booleanDirection = direction.getDirection();
        double dev = 0.0D;
        double sumsq = 0.0D;
        for(int i = start; i < length; i++)
            if((values[i] > cutoff) == booleanDirection)
            {
                dev = values[i] - cutoff;
                sumsq += dev * dev;
            }

        if(corrected)
            return sumsq / ((double)length - 1.0D);
        else
            return sumsq / (double)length;
    }

    public boolean isBiasCorrected()
    {
        return biasCorrected;
    }

    public void setBiasCorrected(boolean biasCorrected)
    {
        this.biasCorrected = biasCorrected;
    }

    public Direction getVarianceDirection()
    {
        return varianceDirection;
    }

    public void setVarianceDirection(Direction varianceDirection)
    {
        this.varianceDirection = varianceDirection;
    }

    public volatile UnivariateStatistic copy()
    {
        return copy();
    }

    public static final Direction UPSIDE_VARIANCE;
    public static final Direction DOWNSIDE_VARIANCE;
    private static final long serialVersionUID = 0xdb2d1f23c98628deL;
    private boolean biasCorrected;
    private Direction varianceDirection;

    static 
    {
        UPSIDE_VARIANCE = Direction.UPSIDE;
        DOWNSIDE_VARIANCE = Direction.DOWNSIDE;
    }
}
