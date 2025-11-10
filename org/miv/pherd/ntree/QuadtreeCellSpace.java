// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   QuadtreeCellSpace.java

package org.miv.pherd.ntree;

import org.miv.pherd.Particle;
import org.miv.pherd.geom.Point3;

// Referenced classes of package org.miv.pherd.ntree:
//            CellSpace, Anchor

public class QuadtreeCellSpace extends CellSpace
{

    public QuadtreeCellSpace(Anchor lo, Anchor hi)
    {
        super(lo, hi);
    }

    public int getDivisions()
    {
        return 4;
    }

    public boolean contains(Particle particle)
    {
        Point3 pos = particle.getPosition();
        return contains(pos.x, pos.y);
    }

    public boolean contains(double x, double y, double z)
    {
        if(x < lo.x || x >= hi.x)
            return false;
        return y >= lo.y && y < hi.y;
    }

    public boolean contains(double x, double y)
    {
        if(x < lo.x || x >= hi.x)
            return false;
        return y >= lo.y && y < hi.y;
    }

    public CellSpace newSubCellSpace(int i)
    {
        if(C == null)
        {
            double cx = lo.x + (hi.x - lo.x) / 2D;
            double cy = lo.y + (hi.y - lo.y) / 2D;
            C = new Anchor(cx, cy, hi.z);
        }
        Anchor BL = lo;
        Anchor TR = hi;
        switch(i)
        {
        case 0: // '\0'
            C.z = hi.z;
            return new QuadtreeCellSpace(BL, C);

        case 1: // '\001'
            Anchor BR1 = new Anchor(C.x, BL.y, lo.z);
            Anchor BR2 = new Anchor(TR.x, C.y, hi.z);
            return new QuadtreeCellSpace(BR1, BR2);

        case 2: // '\002'
            Anchor TL1 = new Anchor(BL.x, C.y, lo.z);
            Anchor TL2 = new Anchor(C.x, TR.y, hi.z);
            return new QuadtreeCellSpace(TL1, TL2);

        case 3: // '\003'
            C.z = lo.z;
            return new QuadtreeCellSpace(C, TR);
        }
        throw new RuntimeException((new StringBuilder()).append("invalid subcell space index '").append(i).append("' for quad tree").toString());
    }

    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        sb.append(lo.x);
        sb.append(", ");
        sb.append(lo.y);
        sb.append(" -> ");
        sb.append(hi.x);
        sb.append(", ");
        sb.append(hi.y);
        sb.append("]");
        return sb.toString();
    }

    public void resize(Point3 min, Point3 max)
    {
        super.resize(min, max);
        double cx = lo.x + (hi.x - lo.x) / 2D;
        double cy = lo.y + (hi.y - lo.y) / 2D;
        double cz = lo.z + (hi.z - lo.z) / 2D;
        C = new Anchor(cx, cy, cz);
    }

    protected Anchor C;
}
