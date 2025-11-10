// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LinearOptimizer.java

package org.apache.commons.math.optimization.linear;

import java.util.Collection;
import org.apache.commons.math.optimization.*;

// Referenced classes of package org.apache.commons.math.optimization.linear:
//            LinearObjectiveFunction

public interface LinearOptimizer
{

    public abstract void setMaxIterations(int i);

    public abstract int getMaxIterations();

    public abstract int getIterations();

    public abstract RealPointValuePair optimize(LinearObjectiveFunction linearobjectivefunction, Collection collection, GoalType goaltype, boolean flag)
        throws OptimizationException;
}
