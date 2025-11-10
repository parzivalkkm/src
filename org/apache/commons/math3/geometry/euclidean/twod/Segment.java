// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Segment.java

package org.apache.commons.math3.geometry.euclidean.twod;

import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.geometry.euclidean.twod:
//            Vector2D, Line

public class Segment
{

    public Segment(Vector2D start, Vector2D end, Line line)
    {
        this.start = start;
        this.end = end;
        this.line = line;
    }

    public Vector2D getStart()
    {
        return start;
    }

    public Vector2D getEnd()
    {
        return end;
    }

    public Line getLine()
    {
        return line;
    }

    public double distance(Vector2D p)
    {
        double deltaX = end.getX() - start.getX();
        double deltaY = end.getY() - start.getY();
        double r = ((p.getX() - start.getX()) * deltaX + (p.getY() - start.getY()) * deltaY) / (deltaX * deltaX + deltaY * deltaY);
        if(r < 0.0D || r > 1.0D)
        {
            double dist1 = getStart().distance(p);
            double dist2 = getEnd().distance(p);
            return FastMath.min(dist1, dist2);
        } else
        {
            double px = start.getX() + r * deltaX;
            double py = start.getY() + r * deltaY;
            Vector2D interPt = new Vector2D(px, py);
            return interPt.distance(p);
        }
    }

    private final Vector2D start;
    private final Vector2D end;
    private final Line line;
}
