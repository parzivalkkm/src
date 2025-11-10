// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SolutionCallback.java

package org.apache.commons.math3.optim.linear;

import org.apache.commons.math3.optim.OptimizationData;
import org.apache.commons.math3.optim.PointValuePair;

// Referenced classes of package org.apache.commons.math3.optim.linear:
//            SimplexTableau

public class SolutionCallback
    implements OptimizationData
{

    public SolutionCallback()
    {
    }

    void setTableau(SimplexTableau tableau)
    {
        this.tableau = tableau;
    }

    public PointValuePair getSolution()
    {
        return tableau == null ? null : tableau.getSolution();
    }

    public boolean isSolutionOptimal()
    {
        return tableau == null ? false : tableau.isOptimal();
    }

    private SimplexTableau tableau;
}
