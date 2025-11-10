// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnusedLocalEliminator.java

package soot.toolkits.scalar;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.options.Options;
import soot.util.Chain;

public class UnusedLocalEliminator extends BodyTransformer
{

    public UnusedLocalEliminator(soot.Singletons.Global g)
    {
    }

    public static UnusedLocalEliminator v()
    {
        return G.v().soot_toolkits_scalar_UnusedLocalEliminator();
    }

    protected void internalTransform(Body body, String phaseName, Map options)
    {
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(body.getMethod().getName()).append("] Eliminating unused locals...").toString());
        Chain locals = body.getLocals();
        int numLocals = locals.size();
        int oldNumbers[] = new int[numLocals];
        int i = 0;
        for(Iterator iterator = locals.iterator(); iterator.hasNext();)
        {
            Local local = (Local)iterator.next();
            oldNumbers[i] = local.getNumber();
            local.setNumber(i);
            i++;
        }

        BitSet usedLocals = new BitSet(numLocals);
        for(Iterator iterator1 = body.getUnits().iterator(); iterator1.hasNext();)
        {
            Unit s = (Unit)iterator1.next();
            Iterator iterator2 = s.getUseBoxes().iterator();
            do
            {
                if(!iterator2.hasNext())
                    break;
                ValueBox vb = (ValueBox)iterator2.next();
                soot.Value v = vb.getValue();
                if(v instanceof Local)
                {
                    Local l = (Local)v;
                    usedLocals.set(l.getNumber());
                }
            } while(true);
            iterator2 = s.getDefBoxes().iterator();
            while(iterator2.hasNext()) 
            {
                ValueBox vb = (ValueBox)iterator2.next();
                soot.Value v = vb.getValue();
                if(v instanceof Local)
                {
                    Local l = (Local)v;
                    usedLocals.set(l.getNumber());
                }
            }
        }

        for(Iterator localIt = locals.iterator(); localIt.hasNext();)
        {
            Local local = (Local)localIt.next();
            int lno = local.getNumber();
            if(!usedLocals.get(lno))
                localIt.remove();
            else
                local.setNumber(oldNumbers[lno]);
        }

    }

    private static final Logger logger = LoggerFactory.getLogger(soot/toolkits/scalar/UnusedLocalEliminator);

}
