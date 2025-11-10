// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GeometricManager.java

package soot.jimple.spark.geom.geomE;

import soot.jimple.spark.geom.dataRep.RectangleNode;
import soot.jimple.spark.geom.dataRep.SegmentNode;
import soot.jimple.spark.geom.geomPA.IFigureManager;

public class GeometricManager extends IFigureManager
{

    public GeometricManager()
    {
        hasNewFigure = false;
    }

    public SegmentNode[] getFigures()
    {
        return header;
    }

    public int[] getSizes()
    {
        return size;
    }

    public boolean isThereUnprocessedFigures()
    {
        return hasNewFigure;
    }

    public void flush()
    {
        hasNewFigure = false;
        for(int i = 0; i < 2; i++)
        {
            for(SegmentNode p = header[i]; p != null && p.is_new; p = p.next)
                p.is_new = false;

        }

    }

    public SegmentNode addNewFigure(int code, RectangleNode pnew)
    {
        if(checkRedundancy(code, pnew))
            return null;
        filterOutDuplicates(code, pnew);
        SegmentNode p;
        if(code == 0)
        {
            p = getSegmentNode();
            p.copySegment(pnew);
        } else
        {
            p = getRectangleNode();
            ((RectangleNode)p).copyRectangle(pnew);
        }
        hasNewFigure = true;
        p.next = header[code];
        header[code] = p;
        size[code]++;
        return p;
    }

    public void mergeFigures(int buget_size)
    {
        if(!hasNewFigure)
            return;
        for(int i = 0; i < 2; i++)
        {
            RectangleNode p = null;
            if(size[i] > buget_size && header[i].is_new)
                switch(i)
                {
                case 0: // '\0'
                    p = mergeOneToOne();
                    break;

                case 1: // '\001'
                    p = mergeManyToMany();
                    break;
                }
            if(p == null)
                continue;
            if(i == 0)
            {
                if(checkRedundancy(1, p))
                    continue;
                filterOutDuplicates(1, p);
            }
            p.next = header[1];
            header[1] = p;
            size[1]++;
        }

    }

    public void removeUselessSegments()
    {
        SegmentNode p = header[0];
        SegmentNode q = null;
        int countAll = 0;
        SegmentNode temp;
        for(; p != null; p = temp)
        {
            temp = p.next;
            if(!isContainedInRectangles(p))
            {
                p.next = q;
                q = p;
                countAll++;
            } else
            {
                reclaimSegmentNode(p);
            }
        }

        size[0] = countAll;
        header[0] = q;
    }

    private boolean isContainedInRectangles(SegmentNode pnew)
    {
        for(SegmentNode p = header[1]; p != null; p = p.next)
            if(pnew.I1 >= p.I1 && pnew.I2 >= p.I2 && pnew.I1 + pnew.L <= p.I1 + p.L && pnew.I2 + pnew.L <= p.I2 + ((RectangleNode)p).L_prime)
                return true;

        return false;
    }

    private boolean checkRedundancy(int code, RectangleNode pnew)
    {
        if(code == 0)
            pnew.L_prime = pnew.L;
        for(int i = code; i <= 1; i++)
        {
            for(SegmentNode p = header[i]; p != null; p = p.next)
                switch(i)
                {
                default:
                    break;

                case 0: // '\0'
                    if(p.I2 - p.I1 == pnew.I2 - pnew.I1 && pnew.I1 >= p.I1 && pnew.I1 + pnew.L <= p.I1 + p.L)
                        return true;
                    break;

                case 1: // '\001'
                    if(pnew.I1 >= p.I1 && pnew.I2 >= p.I2 && pnew.I1 + pnew.L <= p.I1 + p.L && pnew.I2 + pnew.L_prime <= p.I2 + ((RectangleNode)p).L_prime)
                        return true;
                    break;
                }

        }

        return false;
    }

    private void filterOutDuplicates(int code, SegmentNode p)
    {
        for(int i = code; i > -1; i--)
        {
            SegmentNode pold = header[i];
            SegmentNode q_head = null;
            SegmentNode q_tail = null;
            int countAll = 0;
            while(pold != null) 
            {
                boolean flag = false;
                switch(i)
                {
                case 0: // '\0'
                    if(code == 1)
                    {
                        if(pold.I1 >= p.I1 && pold.I2 >= p.I2 && pold.I1 + pold.L <= p.I1 + p.L && pold.I2 + pold.L <= p.I2 + ((RectangleNode)p).L_prime)
                            flag = true;
                    } else
                    if(p.I2 - p.I1 == pold.I2 - pold.I1 && pold.I1 >= p.I1 && pold.I1 + pold.L <= p.I1 + p.L)
                        flag = true;
                    break;

                case 1: // '\001'
                    if(pold.I1 >= p.I1 && pold.I2 >= p.I2 && pold.I1 + pold.L <= p.I1 + p.L && pold.I2 + ((RectangleNode)pold).L_prime <= p.I2 + ((RectangleNode)p).L_prime)
                        flag = true;
                    break;
                }
                if(!flag)
                {
                    if(q_head == null)
                        q_head = pold;
                    else
                        q_tail.next = pold;
                    q_tail = pold;
                    countAll++;
                    pold = pold.next;
                } else
                if(i == 0)
                    pold = reclaimSegmentNode(pold);
                else
                    pold = reclaimRectangleNode(pold);
            }
            if(q_tail != null)
                q_tail.next = null;
            header[i] = q_head;
            size[i] = countAll;
        }

    }

    private RectangleNode mergeManyToMany()
    {
        long x_min = 0x7fffffffffffffffL;
        long y_min = 0x7fffffffffffffffL;
        long x_max = 0x8000000000000000L;
        long y_max = 0x8000000000000000L;
        RectangleNode p = (RectangleNode)header[1];
        header[1] = null;
        size[1] = 0;
        for(; p != null; p = (RectangleNode)reclaimRectangleNode(p))
        {
            if(p.I1 < x_min)
                x_min = p.I1;
            if(p.I2 < y_min)
                y_min = p.I2;
            if(p.I1 + p.L > x_max)
                x_max = p.I1 + p.L;
            if(p.I2 + p.L_prime > y_max)
                y_max = p.I2 + p.L_prime;
        }

        p = getRectangleNode();
        p.I1 = x_min;
        p.I2 = y_min;
        p.L = x_max - x_min;
        p.L_prime = y_max - y_min;
        p.next = null;
        return p;
    }

    private RectangleNode mergeOneToOne()
    {
        long x_min = 0x7fffffffffffffffL;
        long y_min = 0x7fffffffffffffffL;
        long x_max = 0x8000000000000000L;
        long y_max = 0x8000000000000000L;
        SegmentNode p = header[0];
        header[0] = null;
        size[0] = 0;
        for(; p != null; p = reclaimSegmentNode(p))
        {
            if(p.I1 < x_min)
                x_min = p.I1;
            if(p.I2 < y_min)
                y_min = p.I2;
            if(p.I1 + p.L > x_max)
                x_max = p.I1 + p.L;
            if(p.I2 + p.L > y_max)
                y_max = p.I2 + p.L;
        }

        RectangleNode q = getRectangleNode();
        q.I1 = x_min;
        q.I2 = y_min;
        q.L = x_max - x_min;
        q.L_prime = y_max - y_min;
        return q;
    }

    public static final int Divisions = 2;
    public static final int ONE_TO_ONE = 0;
    public static final int MANY_TO_MANY = 1;
    public static final int Undefined_Mapping = -1;
    private SegmentNode header[] = {
        null, null
    };
    private int size[] = {
        0, 0
    };
    private boolean hasNewFigure;
}
