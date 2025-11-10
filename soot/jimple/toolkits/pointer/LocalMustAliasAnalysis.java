// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalMustAliasAnalysis.java

package soot.jimple.toolkits.pointer;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.callgraph.ReachableMethods;
import soot.toolkits.graph.DirectedGraph;
import soot.toolkits.graph.UnitGraph;
import soot.toolkits.scalar.ForwardFlowAnalysis;
import soot.util.Chain;

public class LocalMustAliasAnalysis extends ForwardFlowAnalysis
{

    public LocalMustAliasAnalysis(UnitGraph g)
    {
        this(g, false);
    }

    public LocalMustAliasAnalysis(UnitGraph g, boolean tryTrackFieldAssignments)
    {
        super(g);
        nextNumber = 1;
        container = g.getBody().getMethod();
        localsAndFieldRefs = new HashSet();
        Iterator iterator = g.getBody().getLocals().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Local l = (Local)iterator.next();
            if(l.getType() instanceof RefLikeType)
                localsAndFieldRefs.add(l);
        } while(true);
        if(tryTrackFieldAssignments)
            localsAndFieldRefs.addAll(trackableFields());
        rhsToNumber = new HashMap();
        mergePointToValueToNumber = new HashMap();
        doAnalysis();
        rhsToNumber = null;
        mergePointToValueToNumber = null;
    }

    private Set trackableFields()
    {
        Set usedFieldRefs = new HashSet();
        for(Iterator iterator1 = graph.iterator(); iterator1.hasNext();)
        {
            Unit unit = (Unit)iterator1.next();
            Iterator iterator2 = unit.getUseBoxes().iterator();
            while(iterator2.hasNext()) 
            {
                ValueBox useBox = (ValueBox)iterator2.next();
                Value val = useBox.getValue();
                if(val instanceof FieldRef)
                {
                    FieldRef fieldRef = (FieldRef)val;
                    if(fieldRef.getType() instanceof RefLikeType)
                        usedFieldRefs.add(new EquivalentValue(fieldRef));
                }
            }
        }

        if(!usedFieldRefs.isEmpty())
        {
            if(!Scene.v().hasCallGraph())
                throw new IllegalStateException("No call graph found!");
            ReachableMethods reachableMethods = new ReachableMethods(Scene.v().getCallGraph(), Collections.singletonList(container));
            reachableMethods.update();
            for(Iterator iterator = reachableMethods.listener(); iterator.hasNext();)
            {
                SootMethod m = (SootMethod)iterator.next();
                if(m.hasActiveBody() && (!"<clinit>".equals(m.getName()) || !m.getDeclaringClass().equals(container.getDeclaringClass())))
                {
                    Iterator iterator3 = m.getActiveBody().getUnits().iterator();
                    while(iterator3.hasNext()) 
                    {
                        Unit u = (Unit)iterator3.next();
                        Iterator iterator4 = u.getDefBoxes().iterator();
                        while(iterator4.hasNext()) 
                        {
                            ValueBox defBox = (ValueBox)iterator4.next();
                            Value value = defBox.getValue();
                            if(value instanceof FieldRef)
                                usedFieldRefs.remove(new EquivalentValue(value));
                        }
                    }
                }
            }

        }
        return usedFieldRefs;
    }

    protected void merge(Unit succUnit, HashMap inMap1, HashMap inMap2, HashMap outMap)
    {
        for(Iterator iterator = localsAndFieldRefs.iterator(); iterator.hasNext();)
        {
            Value l = (Value)iterator.next();
            Integer i1 = (Integer)inMap1.get(l);
            Integer i2 = (Integer)inMap2.get(l);
            if(i1 == null)
                outMap.put(l, i2);
            else
            if(i2 == null)
                outMap.put(l, i1);
            else
            if(i1.equals(i2))
            {
                outMap.put(l, i1);
            } else
            {
                Integer number = null;
                Map valueToNumber = (Map)mergePointToValueToNumber.get(succUnit);
                if(valueToNumber == null)
                {
                    valueToNumber = new HashMap();
                    mergePointToValueToNumber.put(succUnit, valueToNumber);
                } else
                {
                    number = (Integer)valueToNumber.get(l);
                }
                if(number == null)
                {
                    number = Integer.valueOf(nextNumber++);
                    valueToNumber.put(l, number);
                }
                outMap.put(l, number);
            }
        }

    }

    protected void flowThrough(HashMap in, Unit u, HashMap out)
    {
        out.clear();
        out.putAll(in);
        if(u instanceof DefinitionStmt)
        {
            DefinitionStmt ds = (DefinitionStmt)u;
            Value lhs = ds.getLeftOp();
            Value rhs = ds.getRightOp();
            if(rhs instanceof CastExpr)
                rhs = ((CastExpr)rhs).getOp();
            if(((lhs instanceof Local) || (lhs instanceof FieldRef) && localsAndFieldRefs.contains(new EquivalentValue(lhs))) && (lhs.getType() instanceof RefLikeType))
                if(rhs instanceof Local)
                {
                    Integer val = (Integer)in.get(rhs);
                    if(val != null)
                        out.put(lhs, val);
                } else
                if(rhs instanceof ThisRef)
                    out.put(lhs, Integer.valueOf(thisRefNumber()));
                else
                if(rhs instanceof ParameterRef)
                    out.put(lhs, Integer.valueOf(parameterRefNumber((ParameterRef)rhs)));
                else
                    out.put(lhs, numberOfRhs(rhs));
        } else
        if(!$assertionsDisabled && !u.getDefBoxes().isEmpty())
            throw new AssertionError();
    }

    private Integer numberOfRhs(Value rhs)
    {
        EquivalentValue equivValue = new EquivalentValue(rhs);
        if(localsAndFieldRefs.contains(equivValue))
            rhs = equivValue;
        Integer num = (Integer)rhsToNumber.get(rhs);
        if(num == null)
        {
            num = Integer.valueOf(nextNumber++);
            rhsToNumber.put(rhs, num);
        }
        return num;
    }

    public static int thisRefNumber()
    {
        return 0;
    }

    public static int parameterRefNumber(ParameterRef r)
    {
        return -1 - r.getIndex();
    }

    protected void copy(HashMap sourceMap, HashMap destMap)
    {
        destMap.clear();
        destMap.putAll(sourceMap);
    }

    protected HashMap entryInitialFlow()
    {
        return new HashMap();
    }

    protected HashMap newInitialFlow()
    {
        return new HashMap();
    }

    public String instanceKeyString(Local l, Stmt s)
    {
        Integer ln = (Integer)((HashMap)getFlowBefore(s)).get(l);
        return ln != null ? ln.toString() : null;
    }

    public boolean hasInfoOn(Local l, Stmt s)
    {
        return getFlowBefore(s) != null;
    }

    public boolean mustAlias(Local l1, Stmt s1, Local l2, Stmt s2)
    {
        Integer l1n = (Integer)((HashMap)getFlowBefore(s1)).get(l1);
        Integer l2n = (Integer)((HashMap)getFlowBefore(s2)).get(l2);
        return l1n != null && l2n != null && l1n.equals(l2n);
    }

    protected void merge(HashMap in1, HashMap in2, HashMap out)
    {
        out.putAll(in1);
        for(Iterator iterator = in2.keySet().iterator(); iterator.hasNext();)
        {
            Value val = (Value)iterator.next();
            Integer i1 = (Integer)in1.get(val);
            Integer i2 = (Integer)in2.get(val);
            if(i2.equals(i1))
                out.put(val, i2);
            else
                throw new RuntimeException("Merge of different IDs not supported");
        }

    }

    protected volatile void flowThrough(Object obj, Object obj1, Object obj2)
    {
        flowThrough((HashMap)obj, (Unit)obj1, (HashMap)obj2);
    }

    protected volatile void copy(Object obj, Object obj1)
    {
        copy((HashMap)obj, (HashMap)obj1);
    }

    protected volatile void merge(Object obj, Object obj1, Object obj2, Object obj3)
    {
        merge((Unit)obj, (HashMap)obj1, (HashMap)obj2, (HashMap)obj3);
    }

    protected volatile void merge(Object obj, Object obj1, Object obj2)
    {
        merge((HashMap)obj, (HashMap)obj1, (HashMap)obj2);
    }

    protected volatile Object entryInitialFlow()
    {
        return entryInitialFlow();
    }

    protected volatile Object newInitialFlow()
    {
        return newInitialFlow();
    }

    protected Set localsAndFieldRefs;
    protected transient Map rhsToNumber;
    protected transient Map mergePointToValueToNumber;
    protected int nextNumber;
    protected SootMethod container;
    static final boolean $assertionsDisabled = !soot/jimple/toolkits/pointer/LocalMustAliasAnalysis.desiredAssertionStatus();

}
