// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassInfoFlowAnalysis.java

package soot.jimple.toolkits.infoflow;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.toolkits.graph.*;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.infoflow:
//            SmartMethodInfoFlowAnalysis, InfoFlowAnalysis

public class ClassInfoFlowAnalysis
{

    public ClassInfoFlowAnalysis(SootClass sootClass, InfoFlowAnalysis dfa)
    {
        this.sootClass = sootClass;
        this.dfa = dfa;
        methodToInfoFlowAnalysis = new HashMap();
        methodToInfoFlowSummary = new HashMap();
    }

    public SmartMethodInfoFlowAnalysis getMethodInfoFlowAnalysis(SootMethod method)
    {
        if(!methodToInfoFlowAnalysis.containsKey(method))
        {
            methodCount++;
            if(!methodToInfoFlowSummary.containsKey(method))
            {
                HashMutableDirectedGraph dataFlowGraph = simpleConservativeInfoFlowAnalysis(method);
                methodToInfoFlowSummary.put(method, dataFlowGraph);
            }
            if(method.isConcrete())
            {
                Body b = method.retrieveActiveBody();
                UnitGraph g = ExceptionalUnitGraphFactory.createExceptionalUnitGraph(b);
                SmartMethodInfoFlowAnalysis smdfa = new SmartMethodInfoFlowAnalysis(g, dfa);
                methodToInfoFlowAnalysis.put(method, smdfa);
                methodToInfoFlowSummary.remove(method);
                methodToInfoFlowSummary.put(method, smdfa.getMethodInfoFlowSummary());
                return smdfa;
            }
        }
        return (SmartMethodInfoFlowAnalysis)methodToInfoFlowAnalysis.get(method);
    }

    public MutableDirectedGraph getMethodInfoFlowSummary(SootMethod method)
    {
        return getMethodInfoFlowSummary(method, true);
    }

    public HashMutableDirectedGraph getMethodInfoFlowSummary(SootMethod method, boolean doFullAnalysis)
    {
        if(!methodToInfoFlowSummary.containsKey(method))
        {
            methodCount++;
            HashMutableDirectedGraph dataFlowGraph = simpleConservativeInfoFlowAnalysis(method);
            methodToInfoFlowSummary.put(method, dataFlowGraph);
            if(method.isConcrete() && doFullAnalysis)
            {
                Body b = method.retrieveActiveBody();
                UnitGraph g = ExceptionalUnitGraphFactory.createExceptionalUnitGraph(b);
                SmartMethodInfoFlowAnalysis smdfa = new SmartMethodInfoFlowAnalysis(g, dfa);
                methodToInfoFlowAnalysis.put(method, smdfa);
                methodToInfoFlowSummary.remove(method);
                methodToInfoFlowSummary.put(method, smdfa.getMethodInfoFlowSummary());
            }
        }
        return (HashMutableDirectedGraph)methodToInfoFlowSummary.get(method);
    }

    private HashMutableDirectedGraph simpleConservativeInfoFlowAnalysis(SootMethod sm)
    {
        if(!sm.isConcrete())
            return triviallyConservativeInfoFlowAnalysis(sm);
        Body b = sm.retrieveActiveBody();
        UnitGraph g = ExceptionalUnitGraphFactory.createExceptionalUnitGraph(b);
        HashSet fieldsStaticsParamsAccessed = new HashSet();
        HashMutableDirectedGraph dataFlowGraph = g.iterator();
        do
        {
            if(!dataFlowGraph.hasNext())
                break;
            Unit u = (Unit)dataFlowGraph.next();
            Stmt s = (Stmt)u;
            if(s instanceof IdentityStmt)
            {
                IdentityStmt is = (IdentityStmt)s;
                IdentityRef ir = (IdentityRef)is.getRightOp();
                if(ir instanceof ParameterRef)
                {
                    ParameterRef pr = (ParameterRef)ir;
                    fieldsStaticsParamsAccessed.add(InfoFlowAnalysis.getNodeForParameterRef(sm, pr.getIndex()));
                }
            }
            if(s.containsFieldRef())
            {
                FieldRef ref = s.getFieldRef();
                if(ref instanceof StaticFieldRef)
                {
                    StaticFieldRef sfr = (StaticFieldRef)ref;
                    fieldsStaticsParamsAccessed.add(InfoFlowAnalysis.getNodeForFieldRef(sm, sfr.getField()));
                } else
                if(ref instanceof InstanceFieldRef)
                {
                    InstanceFieldRef ifr = (InstanceFieldRef)ref;
                    Value base = ifr.getBase();
                    if((base instanceof Local) && (dfa.includesInnerFields() || !sm.isStatic() && base.equivTo(b.getThisLocal())))
                        fieldsStaticsParamsAccessed.add(InfoFlowAnalysis.getNodeForFieldRef(sm, ifr.getField()));
                }
            }
        } while(true);
        dataFlowGraph = new MemoryEfficientGraph();
        Iterator accessedIt1;
        EquivalentValue o;
        for(accessedIt1 = fieldsStaticsParamsAccessed.iterator(); accessedIt1.hasNext(); dataFlowGraph.addNode(o))
            o = (EquivalentValue)accessedIt1.next();

        for(int i = 0; i < sm.getParameterCount(); i++)
        {
            EquivalentValue parameterRefEqVal = InfoFlowAnalysis.getNodeForParameterRef(sm, i);
            if(!dataFlowGraph.containsNode(parameterRefEqVal))
                dataFlowGraph.addNode(parameterRefEqVal);
        }

        SootClass superclass = sm.getDeclaringClass().getFields().iterator();
        do
        {
            if(!superclass.hasNext())
                break;
            SootField sf = (SootField)superclass.next();
            if(sf.isStatic() || !sm.isStatic())
            {
                EquivalentValue fieldRefEqVal = InfoFlowAnalysis.getNodeForFieldRef(sm, sf);
                if(!dataFlowGraph.containsNode(fieldRefEqVal))
                    dataFlowGraph.addNode(fieldRefEqVal);
            }
        } while(true);
        superclass = sm.getDeclaringClass();
        if(superclass.hasSuperclass())
            superclass = sm.getDeclaringClass().getSuperclass();
label0:
        for(; superclass.hasSuperclass(); superclass = superclass.getSuperclass())
        {
            Iterator iterator = superclass.getFields().iterator();
            do
            {
                if(!iterator.hasNext())
                    continue label0;
                SootField scField = (SootField)iterator.next();
                if(scField.isStatic() || !sm.isStatic())
                {
                    EquivalentValue fieldRefEqVal = InfoFlowAnalysis.getNodeForFieldRef(sm, scField);
                    if(!dataFlowGraph.containsNode(fieldRefEqVal))
                        dataFlowGraph.addNode(fieldRefEqVal);
                }
            } while(true);
        }

        ParameterRef returnValueRef = null;
        if(sm.getReturnType() != VoidType.v())
        {
            returnValueRef = new ParameterRef(sm.getReturnType(), -1);
            dataFlowGraph.addNode(InfoFlowAnalysis.getNodeForReturnRef(sm));
        }
        if(!sm.isStatic())
        {
            dataFlowGraph.addNode(InfoFlowAnalysis.getNodeForThisRef(sm));
            fieldsStaticsParamsAccessed.add(InfoFlowAnalysis.getNodeForThisRef(sm));
        }
        accessedIt1 = fieldsStaticsParamsAccessed.iterator();
        do
        {
            if(!accessedIt1.hasNext())
                break;
            EquivalentValue r = (EquivalentValue)accessedIt1.next();
            Ref rRef = (Ref)r.getValue();
            if((rRef.getType() instanceof RefLikeType) || dfa.includesPrimitiveInfoFlow())
            {
                Iterator accessedIt2 = fieldsStaticsParamsAccessed.iterator();
                do
                {
                    if(!accessedIt2.hasNext())
                        break;
                    EquivalentValue s = (EquivalentValue)accessedIt2.next();
                    Ref sRef = (Ref)s.getValue();
                    if((!(rRef instanceof ThisRef) || !(sRef instanceof InstanceFieldRef)) && (!(sRef instanceof ThisRef) || !(rRef instanceof InstanceFieldRef)) && (!(sRef instanceof ParameterRef) || !dfa.includesInnerFields()) && (sRef.getType() instanceof RefLikeType))
                        dataFlowGraph.addEdge(r, s);
                } while(true);
                if(returnValueRef != null && ((returnValueRef.getType() instanceof RefLikeType) || dfa.includesPrimitiveInfoFlow()))
                    dataFlowGraph.addEdge(r, InfoFlowAnalysis.getNodeForReturnRef(sm));
            }
        } while(true);
        return dataFlowGraph;
    }

    public HashMutableDirectedGraph triviallyConservativeInfoFlowAnalysis(SootMethod sm)
    {
        HashSet fieldsStaticsParamsAccessed = new HashSet();
        for(int i = 0; i < sm.getParameterCount(); i++)
        {
            EquivalentValue parameterRefEqVal = InfoFlowAnalysis.getNodeForParameterRef(sm, i);
            fieldsStaticsParamsAccessed.add(parameterRefEqVal);
        }

        Iterator it = sm.getDeclaringClass().getFields().iterator();
        do
        {
            if(!it.hasNext())
                break;
            SootField sf = (SootField)it.next();
            if(sf.isStatic() || !sm.isStatic())
            {
                EquivalentValue fieldRefEqVal = InfoFlowAnalysis.getNodeForFieldRef(sm, sf);
                fieldsStaticsParamsAccessed.add(fieldRefEqVal);
            }
        } while(true);
        SootClass superclass = sm.getDeclaringClass();
        if(superclass.hasSuperclass())
            superclass = sm.getDeclaringClass().getSuperclass();
label0:
        for(; superclass.hasSuperclass(); superclass = superclass.getSuperclass())
        {
            Iterator scFieldsIt = superclass.getFields().iterator();
            do
            {
                if(!scFieldsIt.hasNext())
                    continue label0;
                SootField scField = (SootField)scFieldsIt.next();
                if(scField.isStatic() || !sm.isStatic())
                {
                    EquivalentValue fieldRefEqVal = InfoFlowAnalysis.getNodeForFieldRef(sm, scField);
                    fieldsStaticsParamsAccessed.add(fieldRefEqVal);
                }
            } while(true);
        }

        HashMutableDirectedGraph dataFlowGraph = new MemoryEfficientGraph();
        Iterator accessedIt1;
        EquivalentValue o;
        for(accessedIt1 = fieldsStaticsParamsAccessed.iterator(); accessedIt1.hasNext(); dataFlowGraph.addNode(o))
            o = (EquivalentValue)accessedIt1.next();

        ParameterRef returnValueRef = null;
        if(sm.getReturnType() != VoidType.v())
        {
            returnValueRef = new ParameterRef(sm.getReturnType(), -1);
            dataFlowGraph.addNode(InfoFlowAnalysis.getNodeForReturnRef(sm));
        }
        if(!sm.isStatic())
        {
            dataFlowGraph.addNode(InfoFlowAnalysis.getNodeForThisRef(sm));
            fieldsStaticsParamsAccessed.add(InfoFlowAnalysis.getNodeForThisRef(sm));
        }
        accessedIt1 = fieldsStaticsParamsAccessed.iterator();
        do
        {
            if(!accessedIt1.hasNext())
                break;
            EquivalentValue r = (EquivalentValue)accessedIt1.next();
            Ref rRef = (Ref)r.getValue();
            if((rRef.getType() instanceof RefLikeType) || dfa.includesPrimitiveInfoFlow())
            {
                Iterator accessedIt2 = fieldsStaticsParamsAccessed.iterator();
                do
                {
                    if(!accessedIt2.hasNext())
                        break;
                    EquivalentValue s = (EquivalentValue)accessedIt2.next();
                    Ref sRef = (Ref)s.getValue();
                    if((!(rRef instanceof ThisRef) || !(sRef instanceof InstanceFieldRef)) && (!(sRef instanceof ThisRef) || !(rRef instanceof InstanceFieldRef)) && (sRef.getType() instanceof RefLikeType))
                        dataFlowGraph.addEdge(r, s);
                } while(true);
                if(returnValueRef != null && ((returnValueRef.getType() instanceof RefLikeType) || dfa.includesPrimitiveInfoFlow()))
                    dataFlowGraph.addEdge(r, InfoFlowAnalysis.getNodeForReturnRef(sm));
            }
        } while(true);
        return dataFlowGraph;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/infoflow/ClassInfoFlowAnalysis);
    SootClass sootClass;
    InfoFlowAnalysis dfa;
    Map methodToInfoFlowAnalysis;
    Map methodToInfoFlowSummary;
    public static int methodCount = 0;

}
