// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LazyCodeMotion.java

package soot.jimple.toolkits.scalar.pre;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.graph.CriticalEdgeRemover;
import soot.jimple.toolkits.graph.LoopConditionUnroller;
import soot.jimple.toolkits.pointer.PASideEffectTester;
import soot.jimple.toolkits.scalar.LocalCreation;
import soot.options.LCMOptions;
import soot.options.Options;
import soot.toolkits.graph.BriefUnitGraph;
import soot.toolkits.graph.UnitGraph;
import soot.toolkits.scalar.*;
import soot.util.Chain;
import soot.util.UnitMap;

// Referenced classes of package soot.jimple.toolkits.scalar.pre:
//            UpSafetyAnalysis, DownSafetyAnalysis, EarliestnessComputation, DelayabilityAnalysis, 
//            LatestComputation, NotIsolatedAnalysis, SootFilter

public class LazyCodeMotion extends BodyTransformer
{

    public LazyCodeMotion(soot.Singletons.Global g)
    {
    }

    public static LazyCodeMotion v()
    {
        return G.v().soot_jimple_toolkits_scalar_pre_LazyCodeMotion();
    }

    protected void internalTransform(Body b, String phaseName, Map opts)
    {
        LCMOptions options = new LCMOptions(opts);
        HashMap expToHelper = new HashMap();
        Chain unitChain = b.getUnits();
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(b.getMethod().getName()).append("] Performing Lazy Code Motion...").toString());
        if(options.unroll())
            (new LoopConditionUnroller()).transform(b, (new StringBuilder()).append(phaseName).append(".lcu").toString());
        CriticalEdgeRemover.v().transform(b, (new StringBuilder()).append(phaseName).append(".cer").toString());
        UnitGraph graph = new BriefUnitGraph(b);
        Map unitToEquivRhs = new UnitMap(b, graph.size() + 1, 0.7F) {

            protected EquivalentValue mapTo(Unit unit)
            {
                Value tmp = SootFilter.noInvokeRhs(unit);
                Value tmp2 = SootFilter.binop(tmp);
                if(tmp2 == null)
                    tmp2 = SootFilter.concreteRef(tmp);
                return SootFilter.equiVal(tmp2);
            }

            protected volatile Object mapTo(Unit unit)
            {
                return mapTo(unit);
            }

            final LazyCodeMotion this$0;

            
            {
                this.this$0 = LazyCodeMotion.this;
                super(b, initialCapacity, loadFactor);
            }
        }
;
        Map unitToNoExceptionEquivRhs = new UnitMap(b, graph.size() + 1, 0.7F) {

            protected EquivalentValue mapTo(Unit unit)
            {
                return SootFilter.equiVal(SootFilter.noExceptionThrowing(SootFilter.binopRhs(unit)));
            }

            protected volatile Object mapTo(Unit unit)
            {
                return mapTo(unit);
            }

            final LazyCodeMotion this$0;

            
            {
                this.this$0 = LazyCodeMotion.this;
                super(b, initialCapacity, loadFactor);
            }
        }
;
        FlowUniverse universe = new CollectionFlowUniverse(unitToEquivRhs.values());
        BoundedFlowSet set = new ArrayPackedSet(universe);
        Scene sc = Scene.v();
        SideEffectTester sideEffect;
        if(sc.hasCallGraph() && !options.naive_side_effect())
            sideEffect = new PASideEffectTester();
        else
            sideEffect = new NaiveSideEffectTester();
        sideEffect.newMethod(b.getMethod());
        UpSafetyAnalysis upSafe;
        if(options.safety() == 1)
            upSafe = new UpSafetyAnalysis(graph, unitToNoExceptionEquivRhs, sideEffect, set);
        else
            upSafe = new UpSafetyAnalysis(graph, unitToEquivRhs, sideEffect, set);
        DownSafetyAnalysis downSafe;
        if(options.safety() == 3)
        {
            downSafe = new DownSafetyAnalysis(graph, unitToEquivRhs, sideEffect, set);
        } else
        {
            downSafe = new DownSafetyAnalysis(graph, unitToNoExceptionEquivRhs, sideEffect, set);
            Iterator iterator = unitChain.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Unit currentUnit = (Unit)iterator.next();
                EquivalentValue rhs = (EquivalentValue)unitToEquivRhs.get(currentUnit);
                if(rhs != null)
                    ((FlowSet)downSafe.getFlowBefore(currentUnit)).add(rhs);
            } while(true);
        }
        EarliestnessComputation earliest = new EarliestnessComputation(graph, upSafe, downSafe, sideEffect, set);
        DelayabilityAnalysis delay = new DelayabilityAnalysis(graph, earliest, unitToEquivRhs, set);
        LatestComputation latest = new LatestComputation(graph, delay, unitToEquivRhs, set);
        NotIsolatedAnalysis notIsolated = new NotIsolatedAnalysis(graph, latest, unitToEquivRhs, set);
        LocalCreation localCreation = sc.createLocalCreation(b.getLocals(), "$lcm");
        for(Iterator unitIt = unitChain.snapshotIterator(); unitIt.hasNext();)
        {
            Unit currentUnit = (Unit)unitIt.next();
            FlowSet latestSet = latest.getFlowBefore(currentUnit);
            FlowSet notIsolatedSet = (FlowSet)notIsolated.getFlowAfter(currentUnit);
            FlowSet insertHere = latestSet.clone();
            insertHere.intersection(notIsolatedSet);
            Iterator iterator2 = insertHere.iterator();
            while(iterator2.hasNext()) 
            {
                EquivalentValue equiVal = (EquivalentValue)iterator2.next();
                Local helper = (Local)expToHelper.get(equiVal);
                if(helper == null)
                {
                    helper = localCreation.newLocal(equiVal.getType());
                    expToHelper.put(equiVal, helper);
                }
                Value insertValue = Jimple.cloneIfNecessary(equiVal.getValue());
                Unit firstComp = Jimple.v().newAssignStmt(helper, insertValue);
                unitChain.insertBefore(firstComp, currentUnit);
            }
        }

        Iterator iterator1 = unitChain.iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            Unit currentUnit = (Unit)iterator1.next();
            EquivalentValue rhs = (EquivalentValue)unitToEquivRhs.get(currentUnit);
            if(rhs != null)
            {
                FlowSet latestSet = latest.getFlowBefore(currentUnit);
                FlowSet notIsolatedSet = (FlowSet)notIsolated.getFlowAfter(currentUnit);
                if(!latestSet.contains(rhs) && notIsolatedSet.contains(rhs))
                {
                    Local helper = (Local)expToHelper.get(rhs);
                    if(helper != null)
                        try
                        {
                            ((AssignStmt)currentUnit).setRightOp(helper);
                        }
                        catch(RuntimeException e)
                        {
                            logger.debug((new StringBuilder()).append("Error on ").append(b.getMethod().getName()).toString());
                            logger.debug(currentUnit.toString());
                            logger.debug(String.valueOf(latestSet));
                            logger.debug(String.valueOf(notIsolatedSet));
                            throw e;
                        }
                }
            }
        } while(true);
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(b.getMethod().getName()).append("]     Lazy Code Motion done.").toString());
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/scalar/pre/LazyCodeMotion);
    private static final String PREFIX = "$lcm";

}
