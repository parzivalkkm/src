// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractDistribution.java

package org.apache.commons.math.distribution;

import java.io.Serializable;
import org.apache.commons.math.MathException;
import org.apache.commons.math.MathRuntimeException;

// Referenced classes of package org.apache.commons.math.distribution:
//            Distribution

public abstract class AbstractDistribution
    implements Distribution, Serializable
{

    protected AbstractDistribution()
    {
    }

    public double cumulativeProbability(double x0, double x1)
        throws MathException
    {
        if(x0 > x1)
            throw MathRuntimeException.createIllegalArgumentException("lower endpoint ({0}) must be less than or equal to upper endpoint ({1})", new Object[] {
                Double.valueOf(x0), Double.valueOf(x1)
            });
        else
            return cumulativeProbability(x1) - cumulativeProbability(x0);
    }

    private static final long serialVersionUID = 0xff78dc981b341f3eL;
}
