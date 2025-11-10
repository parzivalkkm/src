// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TrapTightener.java

package soot.toolkits.exceptions;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.options.Options;
import soot.toolkits.graph.ExceptionalUnitGraph;
import soot.toolkits.graph.ExceptionalUnitGraphFactory;
import soot.util.Chain;

// Referenced classes of package soot.toolkits.exceptions:
//            TrapTransformer, ThrowAnalysis

public final class TrapTightener extends TrapTransformer
{

    public TrapTightener(soot.Singletons.Global g)
    {
        throwAnalysis = null;
    }

    public static TrapTightener v()
    {
        return G.v().soot_toolkits_exceptions_TrapTightener();
    }

    public TrapTightener(ThrowAnalysis ta)
    {
        throwAnalysis = null;
        throwAnalysis = ta;
    }

    protected void internalTransform(Body body, String phaseName, Map options)
    {
        if(throwAnalysis == null)
            throwAnalysis = Scene.v().getDefaultThrowAnalysis();
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(body.getMethod().getName()).append("] Tightening trap boundaries...").toString());
        Chain trapChain = body.getTraps();
        Chain unitChain = body.getUnits();
        if(trapChain.size() > 0)
        {
            ExceptionalUnitGraph graph = ExceptionalUnitGraphFactory.createExceptionalUnitGraph(body, throwAnalysis);
            Set unitsWithMonitor = getUnitsWithMonitor(graph);
            Iterator trapIt = trapChain.iterator();
            do
            {
                if(!trapIt.hasNext())
                    break;
                Trap trap = (Trap)trapIt.next();
                boolean isCatchAll = trap.getException().getName().equals(Scene.v().getBaseExceptionType().toString());
                Unit firstTrappedUnit = trap.getBeginUnit();
                Unit firstTrappedThrower = null;
                Unit firstUntrappedUnit = trap.getEndUnit();
                Unit lastTrappedUnit = (Unit)unitChain.getPredOf(firstUntrappedUnit);
                Unit lastTrappedThrower = null;
                Unit u = firstTrappedUnit;
                do
                {
                    if(u == null || u == firstUntrappedUnit)
                        break;
                    if(mightThrowTo(graph, u, trap))
                    {
                        firstTrappedThrower = u;
                        break;
                    }
                    if(isCatchAll && unitsWithMonitor.contains(u))
                    {
                        if(firstTrappedThrower == null)
                            firstTrappedThrower = u;
                        break;
                    }
                    u = (Unit)unitChain.getSuccOf(u);
                } while(true);
                if(firstTrappedThrower != null)
                {
                    u = lastTrappedUnit;
                    do
                    {
                        if(u == null)
                            break;
                        if(mightThrowTo(graph, u, trap) || isCatchAll && unitsWithMonitor.contains(u))
                        {
                            lastTrappedThrower = u;
                            break;
                        }
                        u = (Unit)unitChain.getPredOf(u);
                    } while(true);
                }
                if(firstTrappedThrower == null)
                {
                    trapIt.remove();
                } else
                {
                    if(firstTrappedThrower != null && firstTrappedUnit != firstTrappedThrower)
                        trap.setBeginUnit(firstTrappedThrower);
                    if(lastTrappedThrower == null)
                        lastTrappedThrower = firstTrappedUnit;
                    if(lastTrappedUnit != lastTrappedThrower)
                        trap.setEndUnit((Unit)unitChain.getSuccOf(lastTrappedThrower));
                }
            } while(true);
        }
    }

    protected boolean mightThrowTo(ExceptionalUnitGraph g, Unit u, Trap t)
    {
        for(Iterator iterator = g.getExceptionDests(u).iterator(); iterator.hasNext();)
        {
            soot.toolkits.graph.ExceptionalUnitGraph.ExceptionDest dest = (soot.toolkits.graph.ExceptionalUnitGraph.ExceptionDest)iterator.next();
            if(dest.getTrap() == t)
                return true;
        }

        return false;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/toolkits/exceptions/TrapTightener);
    protected ThrowAnalysis throwAnalysis;

}
