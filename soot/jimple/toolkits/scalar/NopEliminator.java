// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NopEliminator.java

package soot.jimple.toolkits.scalar;

import java.util.Iterator;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.options.Options;
import soot.util.Chain;

public class NopEliminator extends BodyTransformer
{

    public NopEliminator(soot.Singletons.Global g)
    {
    }

    public static NopEliminator v()
    {
        return G.v().soot_jimple_toolkits_scalar_NopEliminator();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(b.getMethod().getName()).append("] Removing nops...").toString());
        Chain traps = b.getTraps();
        Chain units = b.getUnits();
        Iterator stmtIt = units.snapshotIterator();
        do
        {
            if(!stmtIt.hasNext())
                break;
            Unit u = (Unit)stmtIt.next();
            if(u instanceof NopUnit)
            {
                boolean keepNop = false;
                if(units.getLast() == u)
                {
                    Iterator iterator = traps.iterator();
                    do
                    {
                        if(!iterator.hasNext())
                            break;
                        Trap t = (Trap)iterator.next();
                        if(t.getEndUnit() == u)
                            keepNop = true;
                    } while(true);
                }
                if(!keepNop)
                    units.remove(u);
            }
        } while(true);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/scalar/NopEliminator);

}
