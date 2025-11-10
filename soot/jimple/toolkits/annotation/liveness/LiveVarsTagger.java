// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LiveVarsTagger.java

package soot.jimple.toolkits.annotation.liveness;

import java.util.*;
import soot.*;
import soot.jimple.Stmt;
import soot.tagkit.ColorTag;
import soot.tagkit.StringTag;
import soot.toolkits.graph.ExceptionalUnitGraphFactory;
import soot.toolkits.scalar.LiveLocals;
import soot.toolkits.scalar.SimpleLiveLocals;

public class LiveVarsTagger extends BodyTransformer
{

    public LiveVarsTagger(soot.Singletons.Global g)
    {
    }

    public static LiveVarsTagger v()
    {
        return G.v().soot_jimple_toolkits_annotation_liveness_LiveVarsTagger();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        LiveLocals sll = new SimpleLiveLocals(ExceptionalUnitGraphFactory.createExceptionalUnitGraph(b));
        for(Iterator it = b.getUnits().iterator(); it.hasNext();)
        {
            Stmt s = (Stmt)it.next();
            Iterator liveLocalsIt = sll.getLiveLocalsAfter(s).iterator();
            while(liveLocalsIt.hasNext()) 
            {
                Value v = (Value)liveLocalsIt.next();
                s.addTag(new StringTag((new StringBuilder()).append("Live Variable: ").append(v).toString(), "Live Variable"));
                Iterator usesIt = s.getUseBoxes().iterator();
                do
                {
                    if(!usesIt.hasNext())
                        break;
                    ValueBox use = (ValueBox)usesIt.next();
                    if(use.getValue().equals(v))
                        use.addTag(new ColorTag(1, "Live Variable"));
                } while(true);
                Iterator defsIt = s.getDefBoxes().iterator();
                while(defsIt.hasNext()) 
                {
                    ValueBox def = (ValueBox)defsIt.next();
                    if(def.getValue().equals(v))
                        def.addTag(new ColorTag(1, "Live Variable"));
                }
            }
        }

    }
}
