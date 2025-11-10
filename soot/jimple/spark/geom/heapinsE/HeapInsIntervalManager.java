// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HeapInsIntervalManager.java

package soot.jimple.spark.geom.heapinsE;

import soot.jimple.spark.geom.dataRep.RectangleNode;
import soot.jimple.spark.geom.dataRep.SegmentNode;
import soot.jimple.spark.geom.geomPA.Constants;
import soot.jimple.spark.geom.geomPA.IFigureManager;

public class HeapInsIntervalManager extends IFigureManager
{

    public HeapInsIntervalManager()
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
        for(int i = 0; i < Divisions; i++)
        {
            for(SegmentNode p = header[i]; p != null && p.is_new; p = p.next)
                p.is_new = false;

        }

    }

    public void clear()
    {
        for(int i = 0; i < Divisions; i++)
        {
            size[i] = 0;
            header[i] = null;
        }

        hasNewFigure = false;
    }

    public SegmentNode addNewFigure(int code, RectangleNode pnew)
    {
        SegmentNode p;
        if(code == -1)
        {
            if(header[0] != null && header[0].I2 == 0L)
                return null;
            p = new SegmentNode();
            code = 0;
            p.I1 = p.I2 = 0L;
            p.L = 0x7ffffffffffffffeL;
            for(int i = 0; i < Divisions; i++)
            {
                size[i] = 0;
                header[i] = null;
            }

        } else
        {
            if(code == 0 || code == 2)
                for(p = header[0]; p != null; p = p.next)
                    if(p.I2 <= pnew.I2 && p.I2 + p.L >= pnew.I2 + pnew.L)
                        return null;

            if(code == 1 || code == 2)
                for(p = header[1]; p != null; p = p.next)
                    if(p.I1 <= pnew.I1 && p.I1 + p.L >= pnew.I1 + pnew.L)
                        return null;

            if(code == 2)
                for(p = header[2]; p != null; p = p.next)
                    if(p.I1 - p.I2 == pnew.I1 - pnew.I2 && p.I1 <= pnew.I1 && p.I1 + p.L >= pnew.I1 + pnew.L)
                        return null;

            p = new SegmentNode(pnew);
            if(code == 0)
                clean_garbage_all_to_many(p);
            else
            if(code == 1)
                clean_garbage_many_to_all(p);
            else
                clean_garbage_one_to_one(p);
        }
        hasNewFigure = true;
        size[code]++;
        p.next = header[code];
        header[code] = p;
        return p;
    }

    public void mergeFigures(int upperSize)
    {
        if(!hasNewFigure)
            return;
        if(size[2] > upperSize && header[2].is_new)
        {
            SegmentNode p = generate_many_to_all(header[2]);
            clean_garbage_many_to_all(p);
            p.next = header[1];
            header[1] = p;
            header[2] = null;
            size[1]++;
            size[2] = 0;
        }
        if(size[1] > upperSize && header[1].is_new)
        {
            header[1] = generate_many_to_all(header[1]);
            size[1] = 1;
        }
        if(size[0] > upperSize && header[0].is_new)
        {
            header[0] = generate_all_to_many(header[0]);
            size[0] = 1;
        }
    }

    public void removeUselessSegments()
    {
        SegmentNode p = header[2];
        size[2] = 0;
        SegmentNode q = null;
        SegmentNode temp;
        for(; p != null; p = temp)
        {
            boolean contained = false;
            long L = p.L;
label0:
            for(int i = 0; i < 2; i++)
            {
                temp = header[i];
                do
                {
                    if(temp == null)
                        continue label0;
                    if((temp.I1 == 0L || temp.I1 <= p.I1 && temp.I1 + temp.L >= p.I1 + L) && (temp.I2 == 0L || temp.I2 <= p.I2 && temp.I2 + temp.L >= p.I2 + L))
                    {
                        contained = true;
                        continue label0;
                    }
                    temp = temp.next;
                } while(true);
            }

            temp = p.next;
            if(!contained)
            {
                p.next = q;
                q = p;
                size[2]++;
            }
        }

        header[2] = q;
    }

    private SegmentNode generate_all_to_many(SegmentNode mp)
    {
        long left = mp.I2;
        long right = left + mp.L;
        for(SegmentNode p = mp.next; p != null; p = p.next)
        {
            if(p.I2 < left)
                left = p.I2;
            long t = p.I2 + p.L;
            if(t > right)
                right = t;
        }

        mp.I1 = 0L;
        mp.I2 = left;
        mp.L = right - left;
        mp.next = null;
        return mp;
    }

    private SegmentNode generate_many_to_all(SegmentNode mp)
    {
        long left = mp.I1;
        long right = left + mp.L;
        for(SegmentNode p = mp.next; p != null; p = p.next)
        {
            if(p.I1 < left)
                left = p.I1;
            long t = p.I1 + p.L;
            if(t > right)
                right = t;
        }

        mp.I1 = left;
        mp.I2 = 0L;
        mp.L = right - left;
        mp.next = null;
        return mp;
    }

    private void clean_garbage_many_to_all(SegmentNode predator)
    {
        SegmentNode list = header[1];
        SegmentNode q;
        SegmentNode p = q = null;
        int num = 0;
        long left = predator.I1;
        long right = left + predator.L;
        do
        {
            if(list == null)
                break;
            if(list.I1 >= left)
            {
                if(list.I1 <= right)
                {
                    if(list.I1 + list.L > right)
                        right = list.I1 + list.L;
                    list = list.next;
                    continue;
                }
            } else
            if(list.I1 + list.L >= left)
            {
                left = list.I1;
                list = list.next;
                continue;
            }
            if(q == null)
            {
                p = q = list;
            } else
            {
                q.next = list;
                q = list;
            }
            num++;
            list = list.next;
        } while(true);
        predator.I1 = left;
        predator.L = right - left;
        if(q != null)
            q.next = null;
        header[1] = p;
        size[1] = num;
    }

    private void clean_garbage_all_to_many(SegmentNode predator)
    {
        SegmentNode list = header[0];
        SegmentNode q;
        SegmentNode p = q = null;
        int num = 0;
        long left = predator.I2;
        long right = predator.I2 + predator.L;
        do
        {
            if(list == null)
                break;
            if(list.I2 >= left)
            {
                if(list.I2 <= right)
                {
                    if(list.I2 + list.L > right)
                        right = list.I2 + list.L;
                    list = list.next;
                    continue;
                }
            } else
            if(list.I2 + list.L >= left)
            {
                left = list.I2;
                list = list.next;
                continue;
            }
            if(q == null)
            {
                p = q = list;
            } else
            {
                q.next = list;
                q = list;
            }
            num++;
            list = list.next;
        } while(true);
        predator.I2 = left;
        predator.L = right - left;
        if(q != null)
            q.next = null;
        header[0] = p;
        size[0] = num;
    }

    private void clean_garbage_one_to_one(SegmentNode predator)
    {
        SegmentNode list = header[2];
        SegmentNode q;
        SegmentNode p = q = null;
        int num = 0;
        for(; list != null; list = list.next)
        {
            long L = list.L;
            if(predator.I2 - predator.I1 == list.I2 - list.I1 && predator.I1 <= list.I1 && predator.I1 + predator.L >= list.I2 + L)
                continue;
            if(q == null)
            {
                p = q = list;
            } else
            {
                q.next = list;
                q = list;
            }
            num++;
        }

        if(q != null)
            q.next = null;
        header[2] = p;
        size[2] = num;
    }

    public static int Divisions = 3;
    public static final int ALL_TO_ALL = -1;
    public static final int ALL_TO_MANY = 0;
    public static final int MANY_TO_ALL = 1;
    public static final int ONE_TO_ONE = 2;
    private int size[] = {
        0, 0, 0
    };
    private SegmentNode header[] = {
        null, null, null
    };
    private boolean hasNewFigure;

}
