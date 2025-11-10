// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InfoFlowAnalysis.java

package soot.jimple.toolkits.infoflow;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.callgraph.CallGraph;
import soot.jimple.toolkits.callgraph.Edge;
import soot.toolkits.graph.*;
import soot.util.dot.*;

// Referenced classes of package soot.jimple.toolkits.infoflow:
//            ClassInfoFlowAnalysis, CachedEquivalentValue, FakeJimpleLocal, SmartMethodInfoFlowAnalysis

public class InfoFlowAnalysis
{

    public InfoFlowAnalysis(boolean includePrimitiveDataFlow, boolean includeInnerFields)
    {
        this(includePrimitiveDataFlow, includeInnerFields, false);
    }

    public InfoFlowAnalysis(boolean includePrimitiveDataFlow, boolean includeInnerFields, boolean printDebug)
    {
        includePrimitiveInfoFlow = includePrimitiveDataFlow;
        this.includeInnerFields = includeInnerFields;
        this.printDebug = printDebug;
        classToClassInfoFlowAnalysis = new HashMap();
    }

    public boolean includesPrimitiveInfoFlow()
    {
        return includePrimitiveInfoFlow;
    }

    public boolean includesInnerFields()
    {
        return includeInnerFields;
    }

    public boolean printDebug()
    {
        return printDebug;
    }

    private ClassInfoFlowAnalysis getClassInfoFlowAnalysis(SootClass sc)
    {
        if(!classToClassInfoFlowAnalysis.containsKey(sc))
        {
            ClassInfoFlowAnalysis cdfa = new ClassInfoFlowAnalysis(sc, this);
            classToClassInfoFlowAnalysis.put(sc, cdfa);
        }
        return (ClassInfoFlowAnalysis)classToClassInfoFlowAnalysis.get(sc);
    }

    public SmartMethodInfoFlowAnalysis getMethodInfoFlowAnalysis(SootMethod sm)
    {
        ClassInfoFlowAnalysis cdfa = getClassInfoFlowAnalysis(sm.getDeclaringClass());
        return cdfa.getMethodInfoFlowAnalysis(sm);
    }

    public HashMutableDirectedGraph getMethodInfoFlowSummary(SootMethod sm)
    {
        return getMethodInfoFlowSummary(sm, true);
    }

    public HashMutableDirectedGraph getMethodInfoFlowSummary(SootMethod sm, boolean doFullAnalysis)
    {
        ClassInfoFlowAnalysis cdfa = getClassInfoFlowAnalysis(sm.getDeclaringClass());
        return cdfa.getMethodInfoFlowSummary(sm, doFullAnalysis);
    }

    public static EquivalentValue getNodeForFieldRef(SootMethod sm, SootField sf)
    {
        return getNodeForFieldRef(sm, sf, null);
    }

    public static EquivalentValue getNodeForFieldRef(SootMethod sm, SootField sf, Local realLocal)
    {
        if(sf.isStatic())
            return new CachedEquivalentValue(Jimple.v().newStaticFieldRef(sf.makeRef()));
        if(sm.isConcrete() && !sm.isStatic() && sm.getDeclaringClass() == sf.getDeclaringClass() && realLocal == null)
        {
            soot.jimple.internal.JimpleLocal fakethis = new FakeJimpleLocal("fakethis", sf.getDeclaringClass().getType(), sm.retrieveActiveBody().getThisLocal());
            return new CachedEquivalentValue(Jimple.v().newInstanceFieldRef(fakethis, sf.makeRef()));
        } else
        {
            soot.jimple.internal.JimpleLocal fakethis = new FakeJimpleLocal("fakethis", sf.getDeclaringClass().getType(), realLocal);
            return new CachedEquivalentValue(Jimple.v().newInstanceFieldRef(fakethis, sf.makeRef()));
        }
    }

    public static EquivalentValue getNodeForParameterRef(SootMethod sm, int i)
    {
        return new CachedEquivalentValue(new ParameterRef(sm.getParameterType(i), i));
    }

    public static EquivalentValue getNodeForReturnRef(SootMethod sm)
    {
        return new CachedEquivalentValue(new ParameterRef(sm.getReturnType(), -1));
    }

    public static EquivalentValue getNodeForThisRef(SootMethod sm)
    {
        return new CachedEquivalentValue(new ThisRef(sm.getDeclaringClass().getType()));
    }

    protected HashMutableDirectedGraph getInvokeInfoFlowSummary(InvokeExpr ie, Stmt is, SootMethod context)
    {
        HashMutableDirectedGraph ret = null;
        SootMethodRef methodRef = ie.getMethodRef();
        String subSig = methodRef.resolve().getSubSignature();
        CallGraph cg = Scene.v().getCallGraph();
        Iterator edges = cg.edgesOutOf(is);
        do
        {
            if(!edges.hasNext())
                break;
            Edge e = (Edge)edges.next();
            SootMethod target = e.getTgt().method();
            if(target.getSubSignature().equals(subSig))
            {
                HashMutableDirectedGraph ifs = getMethodInfoFlowSummary(target, context.getDeclaringClass().isApplicationClass());
                if(ret == null)
                {
                    ret = ifs;
                } else
                {
                    Iterator iterator = ifs.getNodes().iterator();
                    while(iterator.hasNext()) 
                    {
                        EquivalentValue node = (EquivalentValue)iterator.next();
                        if(!ret.containsNode(node))
                            ret.addNode(node);
                        Iterator iterator1 = ifs.getSuccsOf(node).iterator();
                        while(iterator1.hasNext()) 
                        {
                            EquivalentValue succ = (EquivalentValue)iterator1.next();
                            ret.addEdge(node, succ);
                        }
                    }
                }
            }
        } while(true);
        return ret;
    }

    protected MutableDirectedGraph getInvokeAbbreviatedInfoFlowGraph(InvokeExpr ie, SootMethod context)
    {
        SootMethodRef methodRef = ie.getMethodRef();
        return getMethodInfoFlowAnalysis(methodRef.resolve()).getMethodAbbreviatedInfoFlowGraph();
    }

    public static void printInfoFlowSummary(DirectedGraph g)
    {
        if(g.size() > 0)
            logger.debug("     --> ");
        Iterator iterator = g.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            EquivalentValue node = (EquivalentValue)iterator.next();
            List sources = g.getPredsOf(node);
            if(!sources.isEmpty())
            {
                logger.debug("    [ ");
                int sourcesnamelength = 0;
                int lastnamelength = 0;
                int idx = 0;
                Iterator iterator1 = sources.iterator();
                do
                {
                    if(!iterator1.hasNext())
                        break;
                    EquivalentValue t = (EquivalentValue)iterator1.next();
                    Value v = t.getValue();
                    if(v instanceof FieldRef)
                    {
                        FieldRef fr = (FieldRef)v;
                        String name = fr.getFieldRef().name();
                        lastnamelength = name.length();
                        if(lastnamelength > sourcesnamelength)
                            sourcesnamelength = lastnamelength;
                        logger.debug((new StringBuilder()).append("").append(name).toString());
                    } else
                    if(v instanceof ParameterRef)
                    {
                        ParameterRef pr = (ParameterRef)v;
                        lastnamelength = 11;
                        if(lastnamelength > sourcesnamelength)
                            sourcesnamelength = lastnamelength;
                        logger.debug((new StringBuilder()).append("@parameter").append(pr.getIndex()).toString());
                    } else
                    {
                        String name = v.toString();
                        lastnamelength = name.length();
                        if(lastnamelength > sourcesnamelength)
                            sourcesnamelength = lastnamelength;
                        logger.debug((new StringBuilder()).append("").append(name).toString());
                    }
                    if(idx++ < sources.size())
                        logger.debug("\n      ");
                } while(true);
                for(int i = 0; i < sourcesnamelength - lastnamelength; i++)
                    logger.debug(" ");

                logger.debug((new StringBuilder()).append(" ] --> ").append(node.toString()).toString());
            }
        } while(true);
    }

    public static void printGraphToDotFile(String filename, DirectedGraph graph, String graphname, boolean onePage)
    {
        nodecount = 0;
        DotGraph canvas = new DotGraph(filename);
        if(!onePage)
            canvas.setPageSize(8.5D, 11D);
        canvas.setNodeShape("box");
        canvas.setGraphLabel(graphname);
        for(Iterator iterator = graph.iterator(); iterator.hasNext();)
        {
            EquivalentValue node = (EquivalentValue)iterator.next();
            canvas.drawNode(getNodeName(node));
            canvas.getNode(getNodeName(node)).setLabel(getNodeLabel(node));
            Iterator iterator1 = graph.getSuccsOf(node).iterator();
            while(iterator1.hasNext()) 
            {
                EquivalentValue s = (EquivalentValue)iterator1.next();
                canvas.drawNode(getNodeName(s));
                canvas.getNode(getNodeName(s)).setLabel(getNodeLabel(s));
                canvas.drawEdge(getNodeName(node), getNodeName(s));
            }
        }

        canvas.plot((new StringBuilder()).append(filename).append(".dot").toString());
    }

    public static String getNodeName(Object o)
    {
        return getNodeLabel(o);
    }

    public static String getNodeLabel(Object o)
    {
        Value node = ((EquivalentValue)o).getValue();
        if(node instanceof FieldRef)
        {
            FieldRef fr = (FieldRef)node;
            return (new StringBuilder()).append(fr.getField().getDeclaringClass().getShortName()).append(".").append(fr.getFieldRef().name()).toString();
        } else
        {
            return node.toString();
        }
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/infoflow/InfoFlowAnalysis);
    boolean includePrimitiveInfoFlow;
    boolean includeInnerFields;
    boolean printDebug;
    Map classToClassInfoFlowAnalysis;
    static int nodecount = 0;

}
