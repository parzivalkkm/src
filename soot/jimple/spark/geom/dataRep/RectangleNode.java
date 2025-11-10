// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RectangleNode.java

package soot.jimple.spark.geom.dataRep;


// Referenced classes of package soot.jimple.spark.geom.dataRep:
//            SegmentNode

public class RectangleNode extends SegmentNode
{

    public RectangleNode()
    {
    }

    public RectangleNode(RectangleNode other)
    {
        copyRectangle(other);
    }

    public void copyRectangle(RectangleNode other)
    {
        I1 = other.I1;
        I2 = other.I2;
        L = other.L;
        L_prime = other.L_prime;
    }

    public RectangleNode(long I1, long I2, long L, long LL)
    {
        super(I1, I2, L);
        L_prime = LL;
    }

    public boolean equals(RectangleNode other)
    {
        return I1 == other.I1 && I2 == other.I2 && L == other.L && L_prime == other.L_prime;
    }

    public long yEnd()
    {
        return I2 + L_prime;
    }

    public boolean intersect(SegmentNode q)
    {
        RectangleNode p = this;
        if(q instanceof SegmentNode)
        {
            if(point_within_rectangle(q.I1, q.I2, p) || point_within_rectangle((q.I1 + q.L) - 1L, (q.I2 + q.L) - 1L, p))
                return true;
            RectangleNode rect_q;
            return diagonal_line_intersect_horizontal(q, p.I1, p.I2, p.L) || diagonal_line_intersect_horizontal(q, p.I1, (p.I2 + p.L_prime) - 1L, p.L) || diagonal_line_intersect_vertical(q, p.I1, p.I2, p.L_prime) || diagonal_line_intersect_vertical(q, (p.I1 + p.L) - 1L, p.I2, p.L_prime);
        }
        rect_q = (RectangleNode)q;
        return p.I2 < rect_q.I2 + rect_q.L_prime && p.I2 + p.L_prime > rect_q.I2 && p.I1 + p.L > rect_q.I1 && p.I1 < rect_q.I1 + rect_q.L;
    }

    private boolean point_within_rectangle(long x, long y, RectangleNode rect)
    {
        return x >= rect.I1 && x < rect.I1 + rect.L && y >= rect.I2 && y < rect.I2 + rect.L_prime;
    }

    private boolean diagonal_line_intersect_vertical(SegmentNode p, long x, long y, long L)
    {
        if(x >= p.I1 && x < p.I1 + p.L)
        {
            long y_cross = (x - p.I1) + p.I2;
            if(y_cross >= y && y_cross < y + L)
                return true;
        }
        return false;
    }

    private boolean diagonal_line_intersect_horizontal(SegmentNode p, long x, long y, long L)
    {
        if(y >= p.I2 && y < p.I2 + p.L)
        {
            long x_cross = (y - p.I2) + p.I1;
            if(x_cross >= x && x_cross < x + L)
                return true;
        }
        return false;
    }

    public long L_prime;
}
