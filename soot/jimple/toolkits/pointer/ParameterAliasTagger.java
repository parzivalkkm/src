// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParameterAliasTagger.java

package soot.jimple.toolkits.pointer;

import java.util.*;
import soot.*;
import soot.jimple.IdentityStmt;
import soot.jimple.ParameterRef;
import soot.tagkit.ColorTag;

public class ParameterAliasTagger extends BodyTransformer
{

    public ParameterAliasTagger(soot.Singletons.Global g)
    {
    }

    public static ParameterAliasTagger v()
    {
        return G.v().soot_jimple_toolkits_pointer_ParameterAliasTagger();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        Set parms = new HashSet();
        Iterator iterator = b.getUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit u = (Unit)iterator.next();
            if(u instanceof IdentityStmt)
            {
                IdentityStmt is = (IdentityStmt)u;
                soot.Value value = is.getRightOpBox().getValue();
                if((value instanceof ParameterRef) && (((ParameterRef)value).getType() instanceof RefLikeType))
                    parms.add(is);
            }
        } while(true);
        int colour = 0;
        PointsToAnalysis pa = Scene.v().getPointsToAnalysis();
        for(; !parms.isEmpty(); fill(parms, (IdentityStmt)parms.iterator().next(), colour++, pa));
    }

    private void fill(Set parms, IdentityStmt parm, int colour, PointsToAnalysis pa)
    {
        if(parms.contains(parm))
        {
            parm.getRightOpBox().addTag(new ColorTag(colour, "Parameter Alias"));
            parms.remove(parm);
            PointsToSet ps = pa.reachingObjects((Local)parm.getLeftOp());
            Iterator iterator = (new LinkedList(parms)).iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                IdentityStmt is = (IdentityStmt)iterator.next();
                if(ps.hasNonEmptyIntersection(pa.reachingObjects((Local)is.getLeftOp())))
                    fill(parms, is, colour, pa);
            } while(true);
        }
    }
}
