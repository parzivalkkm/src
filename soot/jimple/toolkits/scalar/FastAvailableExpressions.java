// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FastAvailableExpressions.java

package soot.jimple.toolkits.scalar;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.AssignStmt;
import soot.jimple.Stmt;
import soot.options.Options;
import soot.toolkits.graph.ExceptionalUnitGraphFactory;
import soot.toolkits.scalar.FlowSet;
import soot.toolkits.scalar.UnitValueBoxPair;
import soot.util.Chain;
import soot.util.HashChain;

// Referenced classes of package soot.jimple.toolkits.scalar:
//            FastAvailableExpressionsAnalysis, ToppedSet, AvailableExpressions

public class FastAvailableExpressions
    implements AvailableExpressions
{

    public FastAvailableExpressions(Body b, SideEffectTester st)
    {
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(b.getMethod().getName()).append("] Finding available expressions...").toString());
        Chain units = b.getUnits();
        unitToPairsAfter = new HashMap(units.size() * 2 + 1, 0.7F);
        unitToPairsBefore = new HashMap(units.size() * 2 + 1, 0.7F);
        unitToEquivsAfter = new HashMap(units.size() * 2 + 1, 0.7F);
        unitToEquivsBefore = new HashMap(units.size() * 2 + 1, 0.7F);
        FastAvailableExpressionsAnalysis analysis = new FastAvailableExpressionsAnalysis(ExceptionalUnitGraphFactory.createExceptionalUnitGraph(b), b.getMethod(), st);
        Unit s;
        Chain equivsAfter;
        for(Iterator iterator = units.iterator(); iterator.hasNext(); unitToEquivsAfter.put(s, equivsAfter))
        {
            s = (Unit)iterator.next();
            FlowSet set = (FlowSet)analysis.getFlowBefore(s);
            if((set instanceof ToppedSet) && ((ToppedSet)set).isTop())
                throw new RuntimeException((new StringBuilder()).append("top! on ").append(s).toString());
            List pairsBefore = new ArrayList();
            Chain equivsBefore = new HashChain();
            Iterator iterator1 = set.iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                Value v = (Value)iterator1.next();
                Stmt containingStmt = (Stmt)analysis.rhsToContainingStmt.get(v);
                pairsBefore.add(new UnitValueBoxPair(containingStmt, ((AssignStmt)containingStmt).getRightOpBox()));
                EquivalentValue ev = new EquivalentValue(v);
                if(!equivsBefore.contains(ev))
                    equivsBefore.add(ev);
            } while(true);
            unitToPairsBefore.put(s, pairsBefore);
            unitToEquivsBefore.put(s, equivsBefore);
            List pairsAfter = new ArrayList();
            equivsAfter = new HashChain();
            iterator1 = ((FlowSet)analysis.getFlowAfter(s)).iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                Value v = (Value)iterator1.next();
                Stmt containingStmt = (Stmt)analysis.rhsToContainingStmt.get(v);
                pairsAfter.add(new UnitValueBoxPair(containingStmt, ((AssignStmt)containingStmt).getRightOpBox()));
                EquivalentValue ev = new EquivalentValue(v);
                if(!equivsAfter.contains(ev))
                    equivsAfter.add(ev);
            } while(true);
            unitToPairsAfter.put(s, pairsAfter);
        }

        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(b.getMethod().getName()).append("]     Found available expressions...").toString());
    }

    public List getAvailablePairsBefore(Unit u)
    {
        return (List)unitToPairsBefore.get(u);
    }

    public Chain getAvailableEquivsBefore(Unit u)
    {
        return (Chain)unitToEquivsBefore.get(u);
    }

    public List getAvailablePairsAfter(Unit u)
    {
        return (List)unitToPairsAfter.get(u);
    }

    public Chain getAvailableEquivsAfter(Unit u)
    {
        return (Chain)unitToEquivsAfter.get(u);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/scalar/FastAvailableExpressions);
    protected final Map unitToPairsAfter;
    protected final Map unitToPairsBefore;
    protected final Map unitToEquivsAfter;
    protected final Map unitToEquivsBefore;

}
