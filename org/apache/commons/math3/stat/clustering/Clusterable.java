// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Clusterable.java

package org.apache.commons.math3.stat.clustering;

import java.util.Collection;

/**
 * @deprecated Interface Clusterable is deprecated
 */

public interface Clusterable
{

    public abstract double distanceFrom(Object obj);

    public abstract Object centroidOf(Collection collection);
}
