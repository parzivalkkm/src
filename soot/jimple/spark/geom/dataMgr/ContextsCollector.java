// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContextsCollector.java

package soot.jimple.spark.geom.dataMgr;

import java.util.*;
import soot.jimple.spark.geom.dataRep.SimpleInterval;

public class ContextsCollector
{

    public ContextsCollector()
    {
        nBudget = -1;
        bars = new ArrayList();
        backupList = new ArrayList();
        tmp_si = new SimpleInterval();
    }

    public int getBudget()
    {
        return nBudget;
    }

    public int setBudget(int n)
    {
        int original = nBudget;
        nBudget = n;
        return original;
    }

    public boolean insert(long L, long R)
    {
        backupList.clear();
        tmp_si.L = L;
        tmp_si.R = R;
        long minL = L;
        long maxR = R;
        List tmpList = bars.iterator();
        do
        {
            if(!tmpList.hasNext())
                break;
            SimpleInterval old_si = (SimpleInterval)tmpList.next();
            if(old_si.contains(tmp_si))
                return false;
            if(!tmp_si.merge(old_si))
            {
                if(old_si.L < minL)
                    minL = old_si.L;
                if(old_si.R > maxR)
                    maxR = old_si.R;
                backupList.add(old_si);
            }
        } while(true);
        tmpList = backupList;
        backupList = bars;
        bars = tmpList;
        SimpleInterval new_si = new SimpleInterval(tmp_si);
        bars.add(new_si);
        if(nBudget != -1 && bars.size() > nBudget)
        {
            bars.clear();
            new_si.L = minL;
            new_si.R = maxR;
            bars.add(new_si);
        }
        return true;
    }

    public void clear()
    {
        bars.clear();
    }

    public List bars;
    protected List backupList;
    protected SimpleInterval tmp_si;
    protected int nBudget;
}
