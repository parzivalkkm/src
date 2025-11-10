// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SegmentNode.java

package soot.jimple.spark.geom.dataRep;


// Referenced classes of package soot.jimple.spark.geom.dataRep:
//            RectangleNode

public class SegmentNode
    implements Comparable
{

    public SegmentNode()
    {
        next = null;
        is_new = true;
    }

    public SegmentNode(SegmentNode other)
    {
        next = null;
        is_new = true;
        copySegment(other);
    }

    public void copySegment(SegmentNode other)
    {
        I1 = other.I1;
        I2 = other.I2;
        L = other.L;
    }

    public SegmentNode(long i1, long i2, long l)
    {
        next = null;
        is_new = true;
        I1 = i1;
        I2 = i2;
        L = l;
    }

    public boolean equals(SegmentNode other)
    {
        if(other instanceof RectangleNode)
            return false;
        return I1 == other.I1 && I2 == other.I2 && L == other.L;
    }

    public int compareTo(SegmentNode o)
    {
        long d = I1 - o.I1;
        if(d != 0L)
            return d >= 0L ? 1 : -1;
        d = I2 - o.I2;
        if(d != 0L)
            return d >= 0L ? 1 : -1;
        d = L - o.L;
        if(d != 0L)
            return d >= 0L ? 1 : -1;
        if((this instanceof RectangleNode) && (o instanceof RectangleNode))
        {
            d = ((RectangleNode)this).L_prime - ((RectangleNode)o).L_prime;
            if(d != 0L)
                return d >= 0L ? 1 : -1;
        }
        return 0;
    }

    public long xEnd()
    {
        return I1 + L;
    }

    public long yEnd()
    {
        return I2 + L;
    }

    public boolean intersect(SegmentNode q)
    {
        if(q instanceof RectangleNode)
            return q.intersect(this);
        SegmentNode p = this;
        if(p.I2 - p.I1 == q.I2 - q.I1)
        {
            if(p.I1 <= q.I1)
                return q.I1 < p.I1 + p.L;
            else
                return p.I1 < q.I1 + q.L;
        } else
        {
            return false;
        }
    }

    public boolean projYIntersect(SegmentNode q)
    {
        long py1 = I2;
        long py2 = yEnd();
        long qy1 = q.I2;
        long qy2 = q.yEnd();
        if(py1 <= qy1)
            return qy1 < py2;
        else
            return py1 < qy2;
    }

    public volatile int compareTo(Object obj)
    {
        return compareTo((SegmentNode)obj);
    }

    public long I1;
    public long I2;
    public long L;
    public SegmentNode next;
    public boolean is_new;
}
