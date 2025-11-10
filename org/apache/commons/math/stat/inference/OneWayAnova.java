// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OneWayAnova.java

package org.apache.commons.math.stat.inference;

import java.util.Collection;
import org.apache.commons.math.MathException;

public interface OneWayAnova
{

    public abstract double anovaFValue(Collection collection)
        throws IllegalArgumentException, MathException;

    public abstract double anovaPValue(Collection collection)
        throws IllegalArgumentException, MathException;

    public abstract boolean anovaTest(Collection collection, double d)
        throws IllegalArgumentException, MathException;
}
