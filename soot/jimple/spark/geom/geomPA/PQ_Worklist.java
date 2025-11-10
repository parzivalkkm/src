// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PQ_Worklist.java

package soot.jimple.spark.geom.geomPA;


// Referenced classes of package soot.jimple.spark.geom.geomPA:
//            IVarAbstraction, IWorklist

public class PQ_Worklist
    implements IWorklist
{

    public PQ_Worklist()
    {
        heap = null;
        cur_tail = 0;
    }

    public void initialize(int size)
    {
        heap = new IVarAbstraction[size];
        cur_tail = 1;
    }

    public boolean has_job()
    {
        return cur_tail > 1;
    }

    public IVarAbstraction next()
    {
        IVarAbstraction ret = heap[1];
        cur_tail--;
        if(cur_tail > 1)
        {
            IVarAbstraction e = heap[cur_tail];
            int k = 1;
            do
            {
                if(k * 2 >= cur_tail)
                    break;
                int kk = k * 2;
                if(kk + 1 < cur_tail && heap[kk + 1].lessThan(heap[kk]))
                    kk++;
                if(e.lessThan(heap[kk]))
                    break;
                heap[k] = heap[kk];
                heap[k].Qpos = k;
                k = kk;
            } while(true);
            e.Qpos = k;
            heap[k] = e;
        }
        ret.Qpos = 0;
        return ret;
    }

    public void push(IVarAbstraction e)
    {
        e.lrf_value++;
        if(e.Qpos == 0)
        {
            int k = cur_tail;
            do
            {
                if(k <= 1)
                    break;
                int kk = k / 2;
                if(heap[kk].lessThan(e))
                    break;
                heap[k] = heap[kk];
                heap[k].Qpos = k;
                k /= 2;
            } while(true);
            e.Qpos = k;
            heap[k] = e;
            cur_tail++;
        } else
        {
            int k = e.Qpos;
            do
            {
                if(k * 2 >= cur_tail)
                    break;
                int kk = k * 2;
                if(kk + 1 < cur_tail && heap[kk + 1].lessThan(heap[kk]))
                    kk++;
                if(e.lessThan(heap[kk]))
                    break;
                heap[k] = heap[kk];
                heap[kk].Qpos = k;
                k = kk;
            } while(true);
            e.Qpos = k;
            heap[k] = e;
        }
    }

    public int size()
    {
        return cur_tail - 1;
    }

    public void clear()
    {
        cur_tail = 1;
    }

    private IVarAbstraction heap[];
    int cur_tail;
}
