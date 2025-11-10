// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BusyCodeMotion.java

package soot.jimple.toolkits.scalar.pre;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.graph.CriticalEdgeRemover;
import soot.jimple.toolkits.pointer.PASideEffectTester;
import soot.jimple.toolkits.scalar.LocalCreation;
import soot.options.BCMOptions;
import soot.options.Options;
import soot.toolkits.graph.BriefUnitGraph;
import soot.toolkits.graph.UnitGraph;
import soot.toolkits.scalar.FlowSet;
import soot.util.Chain;
import soot.util.UnitMap;

// Referenced classes of package soot.jimple.toolkits.scalar.pre:
//            UpSafetyAnalysis, DownSafetyAnalysis, EarliestnessComputation, SootFilter

public class BusyCodeMotion extends BodyTransformer
{

    public BusyCodeMotion(soot.Singletons.Global g)
    {
    }

    public static BusyCodeMotion v()
    {
        return G.v().soot_jimple_toolkits_scalar_pre_BusyCodeMotion();
    }

    protected void internalTransform(Body b, String phaseName, Map opts)
    {
        BCMOptions options = new BCMOptions(opts);
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(b.getMethod().getName()).append("]     performing Busy Code Motion...").toString());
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

            final BusyCodeMotion this$0;

            
            {
                this.this$0 = BusyCodeMotion.this;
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

            final BusyCodeMotion this$0;

            
            {
                this.this$0 = BusyCodeMotion.this;
                super(b, initialCapacity, loadFactor);
            }
        }
;
        Scene sc = Scene.v();
        SideEffectTester sideEffect;
        if(sc.hasCallGraph() && !options.naive_side_effect())
            sideEffect = new PASideEffectTester();
        else
            sideEffect = new NaiveSideEffectTester();
        sideEffect.newMethod(b.getMethod());
        UpSafetyAnalysis upSafe = new UpSafetyAnalysis(graph, unitToEquivRhs, sideEffect);
        DownSafetyAnalysis downSafe = new DownSafetyAnalysis(graph, unitToNoExceptionEquivRhs, sideEffect);
        EarliestnessComputation earliest = new EarliestnessComputation(graph, upSafe, downSafe, sideEffect);
        LocalCreation localCreation = sc.createLocalCreation(b.getLocals(), "$bcm");
        HashMap expToHelper = new HashMap();
        Chain unitChain = b.getUnits();
        for(Iterator unitIt = unitChain.snapshotIterator(); unitIt.hasNext();)
        {
            Unit currentUnit = (Unit)unitIt.next();
            Iterator iterator1 = earliest.getFlowBefore(currentUnit).iterator();
            while(iterator1.hasNext()) 
            {
                EquivalentValue equiVal = (EquivalentValue)iterator1.next();
                Local helper = (Local)expToHelper.get(equiVal);
                if(helper == null)
                {
                    helper = localCreation.newLocal(equiVal.getType());
                    expToHelper.put(equiVal, helper);
                }
                if(currentUnit instanceof IdentityStmt)
                    currentUnit = getFirstNonIdentityStmt(b);
                Value insertValue = Jimple.cloneIfNecessary(equiVal.getValue());
                Unit firstComp = Jimple.v().newAssignStmt(helper, insertValue);
                unitChain.insertBefore(firstComp, currentUnit);
            }
        }

        Iterator iterator = unitChain.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit currentUnit = (Unit)iterator.next();
            EquivalentValue rhs = (EquivalentValue)unitToEquivRhs.get(currentUnit);
            if(rhs != null)
            {
                Local helper = (Local)expToHelper.get(rhs);
                if(helper != null)
                    ((AssignStmt)currentUnit).setRightOp(helper);
            }
        } while(true);
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(b.getMethod().getName()).append("]     Busy Code Motion done!").toString());
    }

    private Unit getFirstNonIdentityStmt(Body b)
    {
        for(Iterator iterator = b.getUnits().iterator(); iterator.hasNext();)
        {
            Unit u = (Unit)iterator.next();
            if(!(u instanceof IdentityStmt))
                return u;
        }

        return null;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/scalar/pre/BusyCodeMotion);
    private static final String PREFIX = "$bcm";

}
