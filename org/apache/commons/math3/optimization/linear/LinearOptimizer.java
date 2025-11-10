// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LinearOptimizer.java

package org.apache.commons.math3.optimization.linear;

import java.util.Collection;
import org.apache.commons.math3.exception.MathIllegalStateException;
import org.apache.commons.math3.optimization.GoalType;
import org.apache.commons.math3.optimization.PointValuePair;

// Referenced classes of package org.apache.commons.math3.optimization.linear:
//            LinearObjectiveFunction

/**
 * @deprecated Interface LinearOptimizer is deprecated
 */

public interface LinearOptimizer
{

    public abstract void setMaxIterations(int i);

    public abstract int getMaxIterations();

    public abstract int getIterations();

    public abstract PointValuePair optimize(LinearObjectiveFunction linearobjectivefunction, Collection collection, GoalType goaltype, boolean flag)
        throws MathIllegalStateException;
}
