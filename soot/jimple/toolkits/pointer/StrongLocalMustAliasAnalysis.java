// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StrongLocalMustAliasAnalysis.java

package soot.jimple.toolkits.pointer;

import java.util.*;
import soot.*;
import soot.jimple.Stmt;
import soot.toolkits.graph.StronglyConnectedComponentsFast;
import soot.toolkits.graph.UnitGraph;

// Referenced classes of package soot.jimple.toolkits.pointer:
//            LocalMustAliasAnalysis

public class StrongLocalMustAliasAnalysis extends LocalMustAliasAnalysis
{

    public StrongLocalMustAliasAnalysis(UnitGraph g)
    {
        super(g);
        StronglyConnectedComponentsFast sccAnalysis = new StronglyConnectedComponentsFast(g);
        for(Iterator iterator = sccAnalysis.getTrueComponents().iterator(); iterator.hasNext();)
        {
            List scc = (List)iterator.next();
            Iterator iterator1 = scc.iterator();
            while(iterator1.hasNext()) 
            {
                Unit unit = (Unit)iterator1.next();
                Iterator iterator2 = unit.getDefBoxes().iterator();
                while(iterator2.hasNext()) 
                {
                    ValueBox vb = (ValueBox)iterator2.next();
                    soot.Value defValue = vb.getValue();
                    if(defValue instanceof Local)
                    {
                        Local defLocal = (Local)defValue;
                        if(defLocal.getType() instanceof RefLikeType)
                        {
                            invalidInstanceKeys.add(((HashMap)getFlowBefore(unit)).get(defLocal));
                            invalidInstanceKeys.add(((HashMap)getFlowAfter(unit)).get(defLocal));
                        }
                    }
                }
            }
        }

    }

    public boolean mustAlias(Local l1, Stmt s1, Local l2, Stmt s2)
    {
        Integer l1n = (Integer)((HashMap)getFlowBefore(s1)).get(l1);
        Integer l2n = (Integer)((HashMap)getFlowBefore(s2)).get(l2);
        return l1n != null && l2n != null && !invalidInstanceKeys.contains(l1n) && !invalidInstanceKeys.contains(l2n) && l1n.equals(l2n);
    }

    public String instanceKeyString(Local l, Stmt s)
    {
        return invalidInstanceKeys.contains(((HashMap)getFlowBefore(s)).get(l)) ? "UNKNOWN" : super.instanceKeyString(l, s);
    }

    protected final Set invalidInstanceKeys = new HashSet();
}
