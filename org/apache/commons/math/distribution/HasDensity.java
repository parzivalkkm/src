// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HasDensity.java

package org.apache.commons.math.distribution;

import org.apache.commons.math.MathException;

/**
 * @deprecated Interface HasDensity is deprecated
 */

public interface HasDensity
{

    public abstract double density(Object obj)
        throws MathException;
}
