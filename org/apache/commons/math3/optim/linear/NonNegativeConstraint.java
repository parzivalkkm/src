// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NonNegativeConstraint.java

package org.apache.commons.math3.optim.linear;

import org.apache.commons.math3.optim.OptimizationData;

public class NonNegativeConstraint
    implements OptimizationData
{

    public NonNegativeConstraint(boolean restricted)
    {
        isRestricted = restricted;
    }

    public boolean isRestrictedToNonNegative()
    {
        return isRestricted;
    }

    private final boolean isRestricted;
}
