// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Aggregator.java

package soot.jimple.toolkits.base;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.options.Options;
import soot.toolkits.graph.*;
import soot.toolkits.scalar.*;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.base:
//            Zonation, Zone

public class Aggregator extends BodyTransformer
{

    public Aggregator(soot.Singletons.Global g)
    {
    }

    public static Aggregator v()
    {
        return G.v().soot_jimple_toolkits_base_Aggregator();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        StmtBody body = (StmtBody)b;
        boolean time = Options.v().time();
        if(time)
            Timers.v().aggregationTimer.start();
        Map boxToZone = new HashMap(body.getUnits().size() * 2 + 1, 0.7F);
        Zonation zonation = new Zonation(body);
        for(Iterator iterator = body.getUnits().iterator(); iterator.hasNext();)
        {
            Unit u = (Unit)iterator.next();
            Zone zone = zonation.getZoneOf(u);
            Iterator iterator1 = u.getUseAndDefBoxes().iterator();
            while(iterator1.hasNext()) 
            {
                ValueBox box = (ValueBox)iterator1.next();
                boxToZone.put(box, zone);
            }
        }

        boolean onlyStackVars = PhaseOptions.getBoolean(options, "only-stack-locals");
        int aggregateCount = Options.v().verbose() ? 1 : 0;
        do
            if(aggregateCount != 0)
            {
                logger.debug((new StringBuilder()).append("[").append(body.getMethod().getName()).append("] Aggregating iteration ").append(aggregateCount).append("...").toString());
                aggregateCount++;
            }
        while(internalAggregate(body, boxToZone, onlyStackVars));
        if(time)
            Timers.v().aggregationTimer.end();
    }

    private static boolean internalAggregate(StmtBody body, Map boxToZone, boolean onlyStackVars)
    {
        boolean hadAggregation;
        Chain units;
        ExceptionalUnitGraph graph;
        LocalDefs localDefs;
        LocalUses localUses;
        Iterator iterator;
        hadAggregation = false;
        units = body.getUnits();
        graph = ExceptionalUnitGraphFactory.createExceptionalUnitGraph(body);
        localDefs = G.v().soot_toolkits_scalar_LocalDefsFactory().newLocalDefs(graph);
        localUses = soot.toolkits.scalar.LocalUses.Factory.newLocalUses(body, localDefs);
        iterator = (new PseudoTopologicalOrderer()).newList(graph, false).iterator();
_L11:
        AssignStmt s;
        Unit usepairUnit;
        ValueBox usepairValueBox;
        boolean propagatingInvokeExpr;
        boolean propagatingFieldRef;
        boolean propagatingArrayRef;
        ArrayList fieldRefList;
        HashSet localsUsed;
        Iterator pathIt;
        if(!iterator.hasNext())
            break; /* Loop/switch isn't completed */
        Unit u = (Unit)iterator.next();
        if(!(u instanceof AssignStmt))
            continue; /* Loop/switch isn't completed */
        s = (AssignStmt)u;
        Value lhs = s.getLeftOp();
        if(!(lhs instanceof Local))
            continue; /* Loop/switch isn't completed */
        Local lhsLocal = (Local)lhs;
        if(onlyStackVars && !lhsLocal.isStackLocal())
            continue; /* Loop/switch isn't completed */
        List lu = localUses.getUsesOf(s);
        if(lu.size() != 1)
            continue; /* Loop/switch isn't completed */
        UnitValueBoxPair usepair = (UnitValueBoxPair)lu.get(0);
        usepairUnit = usepair.unit;
        usepairValueBox = usepair.valueBox;
        if(localDefs.getDefsOfAt(lhsLocal, usepairUnit).size() != 1 || boxToZone.get(s.getRightOpBox()) != boxToZone.get(usepairValueBox))
            continue; /* Loop/switch isn't completed */
        List path = graph.getExtendedBasicBlockPathBetween(s, usepairUnit);
        if(path == null)
            continue; /* Loop/switch isn't completed */
        propagatingInvokeExpr = false;
        propagatingFieldRef = false;
        propagatingArrayRef = false;
        fieldRefList = new ArrayList();
        localsUsed = new HashSet();
        pathIt = s.getUseBoxes().iterator();
        do
        {
            if(!pathIt.hasNext())
                break;
            ValueBox vb = (ValueBox)pathIt.next();
            Value v = vb.getValue();
            if(v instanceof Local)
                localsUsed.add(v);
            else
            if(v instanceof InvokeExpr)
                propagatingInvokeExpr = true;
            else
            if(v instanceof ArrayRef)
                propagatingArrayRef = true;
            else
            if(v instanceof FieldRef)
            {
                propagatingFieldRef = true;
                fieldRefList.add((FieldRef)v);
            }
        } while(true);
        pathIt = path.iterator();
        if(!$assertionsDisabled && !pathIt.hasNext())
            throw new AssertionError();
        pathIt.next();
_L5:
        Stmt between;
        Iterator iterator1;
        if(!pathIt.hasNext())
            break MISSING_BLOCK_LABEL_759;
        between = (Stmt)pathIt.next();
        if(between == usepairUnit)
            continue; /* Loop/switch isn't completed */
        if(propagatingInvokeExpr && (between instanceof MonitorStmt))
            break; /* Loop/switch isn't completed */
        iterator1 = between.getDefBoxes().iterator();
_L2:
        Value v;
        do
        {
            if(!iterator1.hasNext())
                continue; /* Loop/switch isn't completed */
            ValueBox vb = (ValueBox)iterator1.next();
            v = vb.getValue();
            if(localsUsed.contains(v))
                break;
            if(!(v instanceof FieldRef))
                continue; /* Loop/switch isn't completed */
            if(propagatingInvokeExpr)
                break;
        } while(!propagatingFieldRef);
        Iterator iterator2 = fieldRefList.iterator();
        FieldRef fieldRef;
        do
        {
            if(!iterator2.hasNext())
                continue; /* Loop/switch isn't completed */
            fieldRef = (FieldRef)iterator2.next();
        } while(!isSameField((FieldRef)v, fieldRef));
          goto _L1
        if(true) goto _L2; else goto _L1
_L1:
        break; /* Loop/switch isn't completed */
        if(!(v instanceof ArrayRef) || !propagatingInvokeExpr && !propagatingArrayRef) goto _L2; else goto _L3
_L3:
        break; /* Loop/switch isn't completed */
        if(!propagatingInvokeExpr && !propagatingFieldRef && !propagatingArrayRef) goto _L5; else goto _L4
_L4:
        iterator1 = between.getUseBoxes().iterator();
_L9:
        if(!iterator1.hasNext()) goto _L5; else goto _L6
_L6:
        ValueBox box = (ValueBox)iterator1.next();
        if(between != usepairUnit || box != usepairValueBox) goto _L7; else goto _L5
_L7:
        v = box.getValue();
        if(!(v instanceof InvokeExpr) && (!propagatingInvokeExpr || !(v instanceof FieldRef) && !(v instanceof ArrayRef))) goto _L9; else goto _L8
_L8:
        continue; /* Loop/switch isn't completed */
        Value aggregatee = s.getRightOp();
        if(usepairValueBox.canContainValue(aggregatee))
        {
            boolean wasSimpleCopy = isSimpleCopy(usepairUnit);
            usepairValueBox.setValue(aggregatee);
            units.remove(s);
            if(wasSimpleCopy)
                usepairUnit.addAllTagsOf(s);
            hadAggregation = true;
        }
        if(true) goto _L11; else goto _L10
_L10:
        return hadAggregation;
    }

    private static boolean isSameField(FieldRef ref1, FieldRef ref2)
    {
        return ref1 == ref2 || ref1.getFieldRef().equals(ref2.getFieldRef());
    }

    private static boolean isSimpleCopy(Unit u)
    {
        if(!(u instanceof DefinitionStmt))
        {
            return false;
        } else
        {
            DefinitionStmt defstmt = (DefinitionStmt)u;
            return (defstmt.getRightOp() instanceof Local) && (defstmt.getLeftOp() instanceof Local);
        }
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/base/Aggregator);
    static final boolean $assertionsDisabled = !soot/jimple/toolkits/base/Aggregator.desiredAssertionStatus();

}
