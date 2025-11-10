// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpleMethodInfoFlowAnalysis.java

package soot.jimple.toolkits.infoflow;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.internal.JCaughtExceptionRef;
import soot.toolkits.graph.*;
import soot.toolkits.scalar.*;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.infoflow:
//            CachedEquivalentValue, InfoFlowAnalysis

public class SimpleMethodInfoFlowAnalysis extends ForwardFlowAnalysis
{

    public SimpleMethodInfoFlowAnalysis(UnitGraph g, InfoFlowAnalysis dfa, boolean ignoreNonRefTypeFlow)
    {
        this(g, dfa, ignoreNonRefTypeFlow, true);
        counter++;
        for(int i = 0; i < sm.getParameterCount(); i++)
        {
            EquivalentValue parameterRefEqVal = InfoFlowAnalysis.getNodeForParameterRef(sm, i);
            if(!infoFlowGraph.containsNode(parameterRefEqVal))
                infoFlowGraph.addNode(parameterRefEqVal);
        }

        SootClass superclass = sm.getDeclaringClass().getFields().iterator();
        do
        {
            if(!superclass.hasNext())
                break;
            SootField sf = (SootField)superclass.next();
            EquivalentValue fieldRefEqVal = InfoFlowAnalysis.getNodeForFieldRef(sm, sf);
            if(!infoFlowGraph.containsNode(fieldRefEqVal))
                infoFlowGraph.addNode(fieldRefEqVal);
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
                EquivalentValue fieldRefEqVal = InfoFlowAnalysis.getNodeForFieldRef(sm, scField);
                if(!infoFlowGraph.containsNode(fieldRefEqVal))
                    infoFlowGraph.addNode(fieldRefEqVal);
            } while(true);
        }

        EquivalentValue thisRefEqVal = InfoFlowAnalysis.getNodeForThisRef(sm);
        if(!infoFlowGraph.containsNode(thisRefEqVal))
            infoFlowGraph.addNode(thisRefEqVal);
        EquivalentValue returnRefEqVal = new CachedEquivalentValue(returnRef);
        if(!infoFlowGraph.containsNode(returnRefEqVal))
            infoFlowGraph.addNode(returnRefEqVal);
        if(printMessages)
            logger.debug((new StringBuilder()).append("STARTING ANALYSIS FOR ").append(g.getBody().getMethod()).append(" -----").toString());
        doFlowInsensitiveAnalysis();
        if(printMessages)
            logger.debug((new StringBuilder()).append("ENDING   ANALYSIS FOR ").append(g.getBody().getMethod()).append(" -----").toString());
    }

    protected SimpleMethodInfoFlowAnalysis(UnitGraph g, InfoFlowAnalysis dfa, boolean ignoreNonRefTypeFlow, boolean dummyDontRunAnalysisYet)
    {
        super(g);
        sm = g.getBody().getMethod();
        if(sm.isStatic())
            thisLocal = null;
        else
            thisLocal = g.getBody().getThisLocal();
        this.dfa = dfa;
        refOnly = ignoreNonRefTypeFlow;
        infoFlowGraph = new MemoryEfficientGraph();
        returnRef = new ParameterRef(g.getBody().getMethod().getReturnType(), -1);
        entrySet = new ArraySparseSet();
        emptySet = new ArraySparseSet();
        printMessages = false;
    }

    public void doFlowInsensitiveAnalysis()
    {
        FlowSet fs = newInitialFlow();
        for(boolean flowSetChanged = true; flowSetChanged;)
        {
            int sizebefore = fs.size();
            Unit u;
            for(Iterator unitIt = graph.iterator(); unitIt.hasNext(); flowThrough(fs, u, fs))
                u = (Unit)unitIt.next();

            if(fs.size() > sizebefore)
                flowSetChanged = true;
            else
                flowSetChanged = false;
        }

    }

    public MutableDirectedGraph getMethodInfoFlowSummary()
    {
        return infoFlowGraph;
    }

    protected void merge(FlowSet in1, FlowSet in2, FlowSet out)
    {
        in1.union(in2, out);
    }

    protected boolean isNonRefType(Type type)
    {
        return !(type instanceof RefLikeType);
    }

    protected boolean ignoreThisDataType(Type type)
    {
        return refOnly && isNonRefType(type);
    }

    public boolean isInterestingSource(Value source)
    {
        return source instanceof Ref;
    }

    public boolean isTrackableSource(Value source)
    {
        return isInterestingSource(source) || (source instanceof Ref);
    }

    public boolean isInterestingSink(Value sink)
    {
        return sink instanceof Ref;
    }

    public boolean isTrackableSink(Value sink)
    {
        return isInterestingSink(sink) || (sink instanceof Ref) || (sink instanceof Local);
    }

    private ArrayList getDirectSources(Value v, FlowSet fs)
    {
        ArrayList ret = new ArrayList();
        EquivalentValue vEqVal = new CachedEquivalentValue(v);
        Iterator fsIt = fs.iterator();
        do
        {
            if(!fsIt.hasNext())
                break;
            Pair pair = (Pair)fsIt.next();
            if(((EquivalentValue)pair.getO1()).equals(vEqVal))
                ret.add(((EquivalentValue)pair.getO2()).getValue());
        } while(true);
        return ret;
    }

    protected void handleFlowsToValue(Value sink, Value initialSource, FlowSet fs)
    {
        if(!isTrackableSink(sink))
            return;
        List sources = getDirectSources(initialSource, fs);
        if(isTrackableSource(initialSource))
            sources.add(initialSource);
        Iterator sourcesIt = sources.iterator();
        do
        {
            if(!sourcesIt.hasNext())
                break;
            Value source = (Value)sourcesIt.next();
            EquivalentValue sinkEqVal = new CachedEquivalentValue(sink);
            EquivalentValue sourceEqVal = new CachedEquivalentValue(source);
            if(!sinkEqVal.equals(sourceEqVal))
            {
                Pair pair = new Pair(sinkEqVal, sourceEqVal);
                if(!fs.contains(pair))
                {
                    fs.add(pair);
                    if(isInterestingSource(source) && isInterestingSink(sink))
                    {
                        if(!infoFlowGraph.containsNode(sinkEqVal))
                            infoFlowGraph.addNode(sinkEqVal);
                        if(!infoFlowGraph.containsNode(sourceEqVal))
                            infoFlowGraph.addNode(sourceEqVal);
                        infoFlowGraph.addEdge(sourceEqVal, sinkEqVal);
                        if(printMessages)
                            logger.debug((new StringBuilder()).append("      Found ").append(source).append(" flows to ").append(sink).toString());
                    }
                }
            }
        } while(true);
    }

    protected void handleFlowsToDataStructure(Value base, Value initialSource, FlowSet fs)
    {
        List sinks = getDirectSources(base, fs);
        if(isTrackableSink(base))
            sinks.add(base);
        List sources = getDirectSources(initialSource, fs);
        if(isTrackableSource(initialSource))
            sources.add(initialSource);
        for(Iterator sourcesIt = sources.iterator(); sourcesIt.hasNext();)
        {
            Value source = (Value)sourcesIt.next();
            EquivalentValue sourceEqVal = new CachedEquivalentValue(source);
            Iterator sinksIt = sinks.iterator();
            while(sinksIt.hasNext()) 
            {
                Value sink = (Value)sinksIt.next();
                if(isTrackableSink(sink))
                {
                    EquivalentValue sinkEqVal = new CachedEquivalentValue(sink);
                    if(!sinkEqVal.equals(sourceEqVal))
                    {
                        Pair pair = new Pair(sinkEqVal, sourceEqVal);
                        if(!fs.contains(pair))
                        {
                            fs.add(pair);
                            if(isInterestingSource(source) && isInterestingSink(sink))
                            {
                                if(!infoFlowGraph.containsNode(sinkEqVal))
                                    infoFlowGraph.addNode(sinkEqVal);
                                if(!infoFlowGraph.containsNode(sourceEqVal))
                                    infoFlowGraph.addNode(sourceEqVal);
                                infoFlowGraph.addEdge(sourceEqVal, sinkEqVal);
                                if(printMessages)
                                    logger.debug((new StringBuilder()).append("      Found ").append(source).append(" flows to ").append(sink).toString());
                            }
                        }
                    }
                }
            }
        }

    }

    protected List handleInvokeExpr(InvokeExpr ie, Stmt is, FlowSet fs)
    {
        MutableDirectedGraph dataFlowGraph = dfa.getInvokeInfoFlowSummary(ie, is, sm);
        List returnValueSources = new ArrayList();
        Iterator nodeIt = dataFlowGraph.getNodes().iterator();
        do
        {
            if(!nodeIt.hasNext())
                break;
            EquivalentValue nodeEqVal = (EquivalentValue)nodeIt.next();
            if(!(nodeEqVal.getValue() instanceof Ref))
                throw new RuntimeException((new StringBuilder()).append("Illegal node type in data flow graph:").append(nodeEqVal.getValue()).append(" should be an object of type Ref.").toString());
            Ref node = (Ref)nodeEqVal.getValue();
            Value source = null;
            if(node instanceof ParameterRef)
            {
                ParameterRef param = (ParameterRef)node;
                if(param.getIndex() == -1)
                    continue;
                source = ie.getArg(param.getIndex());
            } else
            if(node instanceof StaticFieldRef)
                source = node;
            else
            if((ie instanceof InstanceInvokeExpr) && (node instanceof InstanceFieldRef))
            {
                InstanceInvokeExpr iie = (InstanceInvokeExpr)ie;
                source = iie.getBase();
            }
            Iterator sinksIt = dataFlowGraph.getSuccsOf(nodeEqVal).iterator();
            while(sinksIt.hasNext()) 
            {
                EquivalentValue sinkEqVal = (EquivalentValue)sinksIt.next();
                Ref sink = (Ref)sinkEqVal.getValue();
                if(sink instanceof ParameterRef)
                {
                    ParameterRef param = (ParameterRef)sink;
                    if(param.getIndex() == -1)
                        returnValueSources.add(source);
                    else
                        handleFlowsToDataStructure(ie.getArg(param.getIndex()), source, fs);
                } else
                if(sink instanceof StaticFieldRef)
                    handleFlowsToValue(sink, source, fs);
                else
                if((ie instanceof InstanceInvokeExpr) && (sink instanceof InstanceFieldRef))
                {
                    InstanceInvokeExpr iie = (InstanceInvokeExpr)ie;
                    handleFlowsToDataStructure(iie.getBase(), source, fs);
                }
            }
        } while(true);
        return returnValueSources;
    }

    protected void flowThrough(FlowSet in, Unit unit, FlowSet out)
    {
        Stmt stmt = (Stmt)unit;
        if(in != out)
            in.copy(out);
        FlowSet changedFlow = out;
        if(stmt instanceof IdentityStmt)
        {
            IdentityStmt is = (IdentityStmt)stmt;
            IdentityRef ir = (IdentityRef)is.getRightOp();
            if(!(ir instanceof JCaughtExceptionRef))
                if(ir instanceof ParameterRef)
                {
                    if(!ignoreThisDataType(ir.getType()))
                        handleFlowsToValue(is.getLeftOp(), ir, changedFlow);
                } else
                if((ir instanceof ThisRef) && !ignoreThisDataType(ir.getType()))
                    handleFlowsToValue(is.getLeftOp(), ir, changedFlow);
        } else
        if(stmt instanceof ReturnStmt)
        {
            ReturnStmt rs = (ReturnStmt)stmt;
            Value rv = rs.getOp();
            if(!(rv instanceof Constant) && (rv instanceof Local) && !ignoreThisDataType(rv.getType()))
                handleFlowsToValue(returnRef, rv, changedFlow);
        } else
        if(stmt instanceof AssignStmt)
        {
            AssignStmt as = (AssignStmt)stmt;
            Value lv = as.getLeftOp();
            Value rv = as.getRightOp();
            Value sink = null;
            boolean flowsToDataStructure = false;
            if(lv instanceof Local)
                sink = lv;
            else
            if(lv instanceof ArrayRef)
            {
                ArrayRef ar = (ArrayRef)lv;
                sink = ar.getBase();
                flowsToDataStructure = true;
            } else
            if(lv instanceof StaticFieldRef)
                sink = lv;
            else
            if(lv instanceof InstanceFieldRef)
            {
                InstanceFieldRef ifr = (InstanceFieldRef)lv;
                if(ifr.getBase() == thisLocal)
                {
                    sink = lv;
                } else
                {
                    sink = ifr.getBase();
                    flowsToDataStructure = true;
                }
            }
            List sources = new ArrayList();
            boolean interestingFlow = true;
            if(rv instanceof Local)
            {
                sources.add(rv);
                interestingFlow = !ignoreThisDataType(rv.getType());
            } else
            if(rv instanceof Constant)
            {
                sources.add(rv);
                interestingFlow = !ignoreThisDataType(rv.getType());
            } else
            if(rv instanceof ArrayRef)
            {
                ArrayRef ar = (ArrayRef)rv;
                sources.add(ar.getBase());
                interestingFlow = !ignoreThisDataType(ar.getType());
            } else
            if(rv instanceof StaticFieldRef)
            {
                sources.add(rv);
                interestingFlow = !ignoreThisDataType(rv.getType());
            } else
            if(rv instanceof InstanceFieldRef)
            {
                InstanceFieldRef ifr = (InstanceFieldRef)rv;
                if(ifr.getBase() == thisLocal)
                {
                    sources.add(rv);
                    interestingFlow = !ignoreThisDataType(rv.getType());
                } else
                {
                    sources.add(ifr.getBase());
                    interestingFlow = !ignoreThisDataType(ifr.getType());
                }
            } else
            if(rv instanceof AnyNewExpr)
            {
                sources.add(rv);
                interestingFlow = !ignoreThisDataType(rv.getType());
            } else
            if(rv instanceof BinopExpr)
            {
                BinopExpr be = (BinopExpr)rv;
                sources.add(be.getOp1());
                sources.add(be.getOp2());
                interestingFlow = !ignoreThisDataType(be.getType());
            } else
            if(rv instanceof CastExpr)
            {
                CastExpr ce = (CastExpr)rv;
                sources.add(ce.getOp());
                interestingFlow = !ignoreThisDataType(ce.getType());
            } else
            if(rv instanceof InstanceOfExpr)
            {
                InstanceOfExpr ioe = (InstanceOfExpr)rv;
                sources.add(ioe.getOp());
                interestingFlow = !ignoreThisDataType(ioe.getType());
            } else
            if(rv instanceof UnopExpr)
            {
                UnopExpr ue = (UnopExpr)rv;
                sources.add(ue.getOp());
                interestingFlow = !ignoreThisDataType(ue.getType());
            } else
            if(rv instanceof InvokeExpr)
            {
                InvokeExpr ie = (InvokeExpr)rv;
                sources.addAll(handleInvokeExpr(ie, as, changedFlow));
                interestingFlow = !ignoreThisDataType(ie.getType());
            }
            if(interestingFlow)
                if(flowsToDataStructure)
                {
                    Value source;
                    for(Iterator iterator = sources.iterator(); iterator.hasNext(); handleFlowsToDataStructure(sink, source, changedFlow))
                        source = (Value)iterator.next();

                } else
                {
                    Value source;
                    for(Iterator iterator1 = sources.iterator(); iterator1.hasNext(); handleFlowsToValue(sink, source, changedFlow))
                        source = (Value)iterator1.next();

                }
        } else
        if(stmt.containsInvokeExpr())
            handleInvokeExpr(stmt.getInvokeExpr(), stmt, changedFlow);
    }

    protected void copy(FlowSet source, FlowSet dest)
    {
        source.copy(dest);
    }

    protected FlowSet entryInitialFlow()
    {
        return entrySet.clone();
    }

    protected FlowSet newInitialFlow()
    {
        return emptySet.clone();
    }

    public void addToEntryInitialFlow(Value source, Value sink)
    {
        EquivalentValue sinkEqVal = new CachedEquivalentValue(sink);
        EquivalentValue sourceEqVal = new CachedEquivalentValue(source);
        if(sinkEqVal.equals(sourceEqVal))
            return;
        Pair pair = new Pair(sinkEqVal, sourceEqVal);
        if(!entrySet.contains(pair))
            entrySet.add(pair);
    }

    public void addToNewInitialFlow(Value source, Value sink)
    {
        EquivalentValue sinkEqVal = new CachedEquivalentValue(sink);
        EquivalentValue sourceEqVal = new CachedEquivalentValue(source);
        if(sinkEqVal.equals(sourceEqVal))
            return;
        Pair pair = new Pair(sinkEqVal, sourceEqVal);
        if(!emptySet.contains(pair))
            emptySet.add(pair);
    }

    public Value getThisLocal()
    {
        return thisLocal;
    }

    protected volatile void flowThrough(Object obj, Object obj1, Object obj2)
    {
        flowThrough((FlowSet)obj, (Unit)obj1, (FlowSet)obj2);
    }

    protected volatile void copy(Object obj, Object obj1)
    {
        copy((FlowSet)obj, (FlowSet)obj1);
    }

    protected volatile void merge(Object obj, Object obj1, Object obj2)
    {
        merge((FlowSet)obj, (FlowSet)obj1, (FlowSet)obj2);
    }

    protected volatile Object entryInitialFlow()
    {
        return entryInitialFlow();
    }

    protected volatile Object newInitialFlow()
    {
        return newInitialFlow();
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/infoflow/SimpleMethodInfoFlowAnalysis);
    SootMethod sm;
    Value thisLocal;
    InfoFlowAnalysis dfa;
    boolean refOnly;
    MutableDirectedGraph infoFlowGraph;
    Ref returnRef;
    FlowSet entrySet;
    FlowSet emptySet;
    boolean printMessages;
    public static int counter = 0;

}
