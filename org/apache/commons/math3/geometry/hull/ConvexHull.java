// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConvexHull.java

package org.apache.commons.math3.geometry.hull;

import java.io.Serializable;
import org.apache.commons.math3.exception.InsufficientDataException;
import org.apache.commons.math3.geometry.Point;
import org.apache.commons.math3.geometry.partitioning.Region;

public interface ConvexHull
    extends Serializable
{

    public abstract Point[] getVertices();

    public abstract Region createRegion()
        throws InsufficientDataException;
}
