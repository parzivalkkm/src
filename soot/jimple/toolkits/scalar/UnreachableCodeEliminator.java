// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnreachableCodeEliminator.java

package soot.jimple.toolkits.scalar;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.options.Options;
import soot.toolkits.exceptions.PedanticThrowAnalysis;
import soot.toolkits.exceptions.ThrowAnalysis;
import soot.toolkits.graph.DirectedGraph;
import soot.toolkits.graph.ExceptionalUnitGraphFactory;
import soot.util.Chain;

public class UnreachableCodeEliminator extends BodyTransformer
{

    public static UnreachableCodeEliminator v()
    {
        return G.v().soot_jimple_toolkits_scalar_UnreachableCodeEliminator();
    }

    public UnreachableCodeEliminator(soot.Singletons.Global g)
    {
        throwAnalysis = null;
    }

    public UnreachableCodeEliminator(ThrowAnalysis ta)
    {
        throwAnalysis = null;
        throwAnalysis = ta;
    }

    protected void internalTransform(Body body, String phaseName, Map options)
    {
        boolean verbose = Options.v().verbose();
        if(verbose)
            logger.debug((new StringBuilder()).append("[").append(body.getMethod().getName()).append("] Eliminating unreachable code...").toString());
        if(throwAnalysis == null)
        {
            boolean opt = PhaseOptions.getBoolean(options, "remove-unreachable-traps", true);
            throwAnalysis = ((ThrowAnalysis) (opt ? Scene.v().getDefaultThrowAnalysis() : ((ThrowAnalysis) (PedanticThrowAnalysis.v()))));
        }
        Chain units = body.getUnits();
        int origSize = units.size();
        Set reachable = origSize != 0 ? reachable(units.getFirst(), ExceptionalUnitGraphFactory.createExceptionalUnitGraph(body, throwAnalysis, false)) : Collections.emptySet();
        Chain traps = body.getTraps();
        Iterator it = traps.iterator();
        do
        {
            if(!it.hasNext())
                break;
            Trap trap = (Trap)it.next();
            if(trap.getBeginUnit() == trap.getEndUnit() || !reachable.contains(trap.getHandlerUnit()))
                it.remove();
        } while(true);
        Unit lastUnit = (Unit)units.getLast();
        Iterator iterator = traps.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Trap t = (Trap)iterator.next();
            if(t.getEndUnit() != lastUnit)
                continue;
            reachable.add(lastUnit);
            break;
        } while(true);
        Set notReachable = null;
        if(verbose)
        {
            notReachable = new HashSet();
            Iterator iterator1 = units.iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                Unit u = (Unit)iterator1.next();
                if(!reachable.contains(u))
                    notReachable.add(u);
            } while(true);
        }
        units.retainAll(reachable);
        if(verbose)
        {
            String name = body.getMethod().getName();
            logger.debug((new StringBuilder()).append("[").append(name).append("]\t Removed ").append(origSize - units.size()).append(" statements: ").toString());
            Unit u;
            for(Iterator iterator2 = notReachable.iterator(); iterator2.hasNext(); logger.debug((new StringBuilder()).append("[").append(name).append("]\t         ").append(u).toString()))
                u = (Unit)iterator2.next();

        }
    }

    private Set reachable(Object first, DirectedGraph g)
    {
        if(first == null || g == null)
            return Collections.emptySet();
        Set visited = new HashSet(g.size());
        Deque q = new ArrayDeque();
        q.addFirst(first);
        do
        {
            Object t = q.removeFirst();
            if(visited.add(t))
                q.addAll(g.getSuccsOf(t));
        } while(!q.isEmpty());
        return visited;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/scalar/UnreachableCodeEliminator);
    protected ThrowAnalysis throwAnalysis;

}
