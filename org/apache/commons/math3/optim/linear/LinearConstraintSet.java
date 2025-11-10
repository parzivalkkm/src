// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LinearConstraintSet.java

package org.apache.commons.math3.optim.linear;

import java.util.*;
import org.apache.commons.math3.optim.OptimizationData;

// Referenced classes of package org.apache.commons.math3.optim.linear:
//            LinearConstraint

public class LinearConstraintSet
    implements OptimizationData
{

    public transient LinearConstraintSet(LinearConstraint constraints[])
    {
        linearConstraints = new LinkedHashSet();
        LinearConstraint arr$[] = constraints;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            LinearConstraint c = arr$[i$];
            linearConstraints.add(c);
        }

    }

    public LinearConstraintSet(Collection constraints)
    {
        linearConstraints = new LinkedHashSet();
        linearConstraints.addAll(constraints);
    }

    public Collection getConstraints()
    {
        return Collections.unmodifiableSet(linearConstraints);
    }

    private final Set linearConstraints;
}
