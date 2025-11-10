// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PivotSelectionRule.java

package org.apache.commons.math3.optim.linear;

import org.apache.commons.math3.optim.OptimizationData;

public final class PivotSelectionRule extends Enum
    implements OptimizationData
{

    public static PivotSelectionRule[] values()
    {
        return (PivotSelectionRule[])$VALUES.clone();
    }

    public static PivotSelectionRule valueOf(String name)
    {
        return (PivotSelectionRule)Enum.valueOf(org/apache/commons/math3/optim/linear/PivotSelectionRule, name);
    }

    private PivotSelectionRule(String s, int i)
    {
        super(s, i);
    }

    public static final PivotSelectionRule DANTZIG;
    public static final PivotSelectionRule BLAND;
    private static final PivotSelectionRule $VALUES[];

    static 
    {
        DANTZIG = new PivotSelectionRule("DANTZIG", 0);
        BLAND = new PivotSelectionRule("BLAND", 1);
        $VALUES = (new PivotSelectionRule[] {
            DANTZIG, BLAND
        });
    }
}
