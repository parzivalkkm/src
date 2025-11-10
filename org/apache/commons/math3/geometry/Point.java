// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Point.java

package org.apache.commons.math3.geometry;

import java.io.Serializable;

// Referenced classes of package org.apache.commons.math3.geometry:
//            Space

public interface Point
    extends Serializable
{

    public abstract Space getSpace();

    public abstract boolean isNaN();

    public abstract double distance(Point point);
}
