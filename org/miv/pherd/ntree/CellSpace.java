// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CellSpace.java

package org.miv.pherd.ntree;

import java.io.PrintStream;
import org.miv.pherd.Particle;
import org.miv.pherd.geom.Point3;

// Referenced classes of package org.miv.pherd.ntree:
//            Anchor

public abstract class CellSpace
{

    public CellSpace(Anchor lo, Anchor hi)
    {
        this.lo = lo;
        this.hi = hi;
        diag = lo.distance(hi);
    }

    public Anchor getLoAnchor()
    {
        return lo;
    }

    public Anchor getHiAnchor()
    {
        return hi;
    }

    public abstract int getDivisions();

    public abstract CellSpace newSubCellSpace(int i);

    public boolean contains(Particle particle)
    {
        Point3 ppos = particle.getPosition();
        return contains(ppos.x, ppos.y, ppos.z);
    }

    public boolean contains(double x, double y, double z)
    {
        if(x < lo.x || x >= hi.x)
            return false;
        if(y < lo.y || y >= hi.y)
            return false;
        return z >= lo.z && z < hi.z;
    }

    public boolean contains2(double x, double y, double z)
    {
        System.err.printf("contains (%f,%f,%f)  %s %s%n", new Object[] {
            Double.valueOf(x), Double.valueOf(y), Double.valueOf(z), lo, hi
        });
        if(x < lo.x || x >= hi.x)
            return false;
        if(y < lo.y || y >= hi.y)
            return false;
        return z >= lo.z && z < hi.z;
    }

    public double getSize()
    {
        return diag;
    }

    public void resize(Point3 min, Point3 max)
    {
        lo = new Anchor(min.x, min.y, min.z);
        hi = new Anchor(max.x, max.y, max.z);
        diag = lo.distance(hi);
    }

    protected Anchor lo;
    protected Anchor hi;
    protected double diag;
}
