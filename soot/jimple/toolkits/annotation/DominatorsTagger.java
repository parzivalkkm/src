// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DominatorsTagger.java

package soot.jimple.toolkits.annotation;

import java.util.*;
import soot.*;
import soot.jimple.Stmt;
import soot.tagkit.LinkTag;
import soot.toolkits.graph.ExceptionalUnitGraphFactory;
import soot.toolkits.graph.MHGDominatorsFinder;

public class DominatorsTagger extends BodyTransformer
{

    public DominatorsTagger(soot.Singletons.Global g)
    {
    }

    public static DominatorsTagger v()
    {
        return G.v().soot_jimple_toolkits_annotation_DominatorsTagger();
    }

    protected void internalTransform(Body b, String phaseName, Map opts)
    {
        MHGDominatorsFinder analysis = new MHGDominatorsFinder(ExceptionalUnitGraphFactory.createExceptionalUnitGraph(b));
        for(Iterator it = b.getUnits().iterator(); it.hasNext();)
        {
            Stmt s = (Stmt)it.next();
            List dominators = analysis.getDominators(s);
            Iterator dIt = dominators.iterator();
            while(dIt.hasNext()) 
            {
                Stmt ds = (Stmt)dIt.next();
                String info = (new StringBuilder()).append(ds).append(" dominates ").append(s).toString();
                s.addTag(new LinkTag(info, ds, b.getMethod().getDeclaringClass().getName(), "Dominators"));
            }
        }

    }
}
