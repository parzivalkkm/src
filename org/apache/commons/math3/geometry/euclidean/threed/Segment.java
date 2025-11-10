// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Segment.java

package org.apache.commons.math3.geometry.euclidean.threed;


// Referenced classes of package org.apache.commons.math3.geometry.euclidean.threed:
//            Vector3D, Line

public class Segment
{

    public Segment(Vector3D start, Vector3D end, Line line)
    {
        this.start = start;
        this.end = end;
        this.line = line;
    }

    public Vector3D getStart()
    {
        return start;
    }

    public Vector3D getEnd()
    {
        return end;
    }

    public Line getLine()
    {
        return line;
    }

    private final Vector3D start;
    private final Vector3D end;
    private final Line line;
}
