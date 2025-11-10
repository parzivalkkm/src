// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReachingDefsTagger.java

package soot.jimple.toolkits.annotation.defs;

import java.util.*;
import soot.*;
import soot.tagkit.LinkTag;
import soot.toolkits.scalar.LocalDefs;
import soot.toolkits.scalar.LocalDefsFactory;

public class ReachingDefsTagger extends BodyTransformer
{

    public ReachingDefsTagger(soot.Singletons.Global g)
    {
    }

    public static ReachingDefsTagger v()
    {
        return G.v().soot_jimple_toolkits_annotation_defs_ReachingDefsTagger();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        LocalDefs ld = G.v().soot_toolkits_scalar_LocalDefsFactory().newLocalDefs(b);
        for(Iterator iterator = b.getUnits().iterator(); iterator.hasNext();)
        {
            Unit s = (Unit)iterator.next();
            Iterator iterator1 = s.getUseBoxes().iterator();
            while(iterator1.hasNext()) 
            {
                ValueBox vbox = (ValueBox)iterator1.next();
                Value v = vbox.getValue();
                if(v instanceof Local)
                {
                    Local l = (Local)v;
                    Iterator iterator2 = ld.getDefsOfAt(l, s).iterator();
                    while(iterator2.hasNext()) 
                    {
                        Unit next = (Unit)iterator2.next();
                        String info = (new StringBuilder()).append(l).append(" has reaching def: ").append(next).toString();
                        String className = b.getMethod().getDeclaringClass().getName();
                        s.addTag(new LinkTag(info, next, className, "Reaching Defs"));
                    }
                }
            }
        }

    }
}
