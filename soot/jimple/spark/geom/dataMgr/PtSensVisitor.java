// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PtSensVisitor.java

package soot.jimple.spark.geom.dataMgr;

import java.io.PrintStream;
import java.util.*;
import soot.PointsToSet;
import soot.Scene;
import soot.jimple.spark.geom.dataRep.ContextVar;
import soot.jimple.spark.geom.geomPA.GeomPointsTo;
import soot.jimple.spark.pag.Node;
import soot.jimple.spark.pag.VarNode;
import soot.jimple.spark.sets.PointsToSetInternal;

public abstract class PtSensVisitor
{

    public PtSensVisitor()
    {
        readyToUse = false;
        ptsProvider = (GeomPointsTo)Scene.v().getPointsToAnalysis();
        outList = new ArrayList();
        tableView = new HashMap();
    }

    public void prepare()
    {
        tableView.clear();
        readyToUse = false;
    }

    public void finish()
    {
        if(!readyToUse)
        {
            readyToUse = true;
            outList.clear();
            if(tableView.size() == 0)
                return;
            List resList;
            for(Iterator iterator = tableView.entrySet().iterator(); iterator.hasNext(); outList.addAll(resList))
            {
                java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
                resList = (List)entry.getValue();
            }

        }
    }

    public boolean getUsageState()
    {
        return readyToUse;
    }

    public int numOfDiffObjects()
    {
        return readyToUse ? outList.size() : tableView.size();
    }

    public boolean hasNonEmptyIntersection(PtSensVisitor other)
    {
        Iterator iterator = tableView.entrySet().iterator();
_L2:
        List list2;
        Iterator iterator1;
        List list1;
        do
        {
            if(!iterator.hasNext())
                break MISSING_BLOCK_LABEL_170;
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            Node var = (Node)entry.getKey();
            list1 = (List)entry.getValue();
            list2 = other.getCSList(var);
        } while(list1.size() == 0 || list2.size() == 0);
        iterator1 = list1.iterator();
_L4:
        if(!iterator1.hasNext()) goto _L2; else goto _L1
_L1:
        ContextVar cv1 = (ContextVar)iterator1.next();
        Iterator iterator2 = list2.iterator();
        ContextVar cv2;
        do
        {
            if(!iterator2.hasNext())
                continue; /* Loop/switch isn't completed */
            cv2 = (ContextVar)iterator2.next();
        } while(!cv1.intersect(cv2));
        break; /* Loop/switch isn't completed */
        if(true) goto _L4; else goto _L3
_L3:
        return true;
        return false;
    }

    public List getCSList(Node var)
    {
        return (List)tableView.get(var);
    }

    public PointsToSet toSparkCompatiableResult(VarNode vn)
    {
        if(!readyToUse)
            finish();
        PointsToSetInternal ptset = vn.makeP2Set();
        ContextVar cv;
        for(Iterator iterator = outList.iterator(); iterator.hasNext(); ptset.add(cv.var))
            cv = (ContextVar)iterator.next();

        return ptset;
    }

    public void debugPrint()
    {
        if(!readyToUse)
            finish();
        ContextVar cv;
        for(Iterator iterator = outList.iterator(); iterator.hasNext(); System.out.printf("\t%s\n", new Object[] {
    cv.toString()
}))
            cv = (ContextVar)iterator.next();

    }

    public abstract boolean visit(Node node, long l, long l1, int i);

    protected boolean readyToUse;
    protected GeomPointsTo ptsProvider;
    public List outList;
    protected Map tableView;
}
