// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OctreeCellSpace.java

package org.miv.pherd.ntree;

import org.miv.pherd.geom.Point3;

// Referenced classes of package org.miv.pherd.ntree:
//            CellSpace, Anchor

public class OctreeCellSpace extends CellSpace
{

    public OctreeCellSpace(Anchor lo, Anchor hi)
    {
        super(lo, hi);
    }

    public int getDivisions()
    {
        return 8;
    }

    public CellSpace newSubCellSpace(int i)
    {
        if(C == null)
        {
            double cx = lo.x + (hi.x - lo.x) / 2D;
            double cy = lo.y + (hi.y - lo.y) / 2D;
            double cz = lo.z + (hi.z - lo.z) / 2D;
            C = new Anchor(cx, cy, cz);
        }
        Anchor BLF1 = lo;
        Anchor TRB2 = hi;
        switch(i)
        {
        case 0: // '\0'
            return new OctreeCellSpace(BLF1, C);

        case 1: // '\001'
            Anchor BRF1 = new Anchor(C.x, lo.y, lo.z);
            Anchor BRF2 = new Anchor(hi.x, C.y, C.z);
            return new OctreeCellSpace(BRF1, BRF2);

        case 2: // '\002'
            Anchor TRF1 = new Anchor(C.x, C.y, lo.z);
            Anchor TRF2 = new Anchor(hi.x, hi.y, C.z);
            return new OctreeCellSpace(TRF1, TRF2);

        case 3: // '\003'
            Anchor TLF1 = new Anchor(lo.x, C.y, lo.z);
            Anchor TLF2 = new Anchor(C.x, hi.y, C.z);
            return new OctreeCellSpace(TLF1, TLF2);

        case 4: // '\004'
            Anchor BLB1 = new Anchor(lo.x, lo.y, C.z);
            Anchor BLB2 = new Anchor(C.x, C.y, hi.z);
            return new OctreeCellSpace(BLB1, BLB2);

        case 5: // '\005'
            Anchor BRB1 = new Anchor(C.x, lo.y, C.z);
            Anchor BRB2 = new Anchor(hi.x, C.y, hi.z);
            return new OctreeCellSpace(BRB1, BRB2);

        case 6: // '\006'
            return new OctreeCellSpace(C, TRB2);

        case 7: // '\007'
            Anchor TLB1 = new Anchor(lo.x, C.y, C.z);
            Anchor TLB2 = new Anchor(C.x, hi.y, hi.z);
            return new OctreeCellSpace(TLB1, TLB2);
        }
        throw new RuntimeException((new StringBuilder()).append("invalid subcell space index '").append(i).append("' for oct tree").toString());
    }

    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        sb.append(lo.x);
        sb.append(", ");
        sb.append(lo.y);
        sb.append(", ");
        sb.append(lo.z);
        sb.append(" -> ");
        sb.append(hi.x);
        sb.append(", ");
        sb.append(hi.y);
        sb.append(", ");
        sb.append(hi.z);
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
