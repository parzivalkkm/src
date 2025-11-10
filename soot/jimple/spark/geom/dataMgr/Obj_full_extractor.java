// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Obj_full_extractor.java

package soot.jimple.spark.geom.dataMgr;

import java.util.*;
import soot.jimple.spark.geom.dataRep.IntervalContextVar;
import soot.jimple.spark.pag.Node;

// Referenced classes of package soot.jimple.spark.geom.dataMgr:
//            PtSensVisitor

public class Obj_full_extractor extends PtSensVisitor
{

    public Obj_full_extractor()
    {
        backupList = new ArrayList();
        tmp_icv = new IntervalContextVar();
    }

    public boolean visit(Node var, long L, long R, int sm_int)
    {
        if(readyToUse)
            return false;
        List resList = (List)tableView.get(var);
        if(resList == null)
        {
            resList = new ArrayList();
        } else
        {
            backupList.clear();
            tmp_icv.L = L;
            tmp_icv.R = R;
            List tmpList = resList.iterator();
            do
            {
                if(!tmpList.hasNext())
                    break;
                IntervalContextVar old_cv = (IntervalContextVar)tmpList.next();
                if(old_cv.contains(tmp_icv))
                    return false;
                if(!tmp_icv.merge(old_cv))
                    backupList.add(old_cv);
            } while(true);
            tmpList = backupList;
            backupList = resList;
            resList = tmpList;
            L = tmp_icv.L;
            R = tmp_icv.R;
        }
        IntervalContextVar icv = new IntervalContextVar(L, R, var);
        resList.add(icv);
        tableView.put(var, resList);
        return true;
    }

    private List backupList;
    private IntervalContextVar tmp_icv;
}
