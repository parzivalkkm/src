// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SmartMethodInfoFlowAnalysis.java

package soot.jimple.toolkits.infoflow;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.internal.JCaughtExceptionRef;
import soot.toolkits.graph.*;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.infoflow:
//            CachedEquivalentValue, AbstractDataSource, FakeJimpleLocal, InfoFlowAnalysis

public class SmartMethodInfoFlowAnalysis
{

    public SmartMethodInfoFlowAnalysis(UnitGraph g, InfoFlowAnalysis dfa)
    {
        graph = g;
        sm = g.getBody().getMethod();
        if(sm.isStatic())
            thisLocal = null;
        else
            thisLocal = g.getBody().getThisLocal();
        this.dfa = dfa;
        refOnly = !dfa.includesPrimitiveInfoFlow();
        includeInnerFields = dfa.includesInnerFields();
        abbreviatedInfoFlowGraph = new MemoryEfficientGraph();
        infoFlowSummary = new MemoryEfficientGraph();
        returnRef = new ParameterRef(g.getBody().getMethod().getReturnType(), -1);
        printMessages = false;
        counter++;
        for(int i = 0; i < sm.getParameterCount(); i++)
        {
            EquivalentValue parameterRefEqVal = InfoFlowAnalysis.getNodeForParameterRef(sm, i);
            if(!infoFlowSummary.containsNode(parameterRefEqVal))
                infoFlowSummary.addNode(parameterRefEqVal);
        }

        Iterator it = sm.getDeclaringClass().getFields().iterator();
        do
        {
            if(!it.hasNext())
                break;
            SootField sf = (SootField)it.next();
            if(sf.isStatic() || !sm.isStatic())
            {
                EquivalentValue fieldRefEqVal;
                if(!sm.isStatic())
                    fieldRefEqVal = InfoFlowAnalysis.getNodeForFieldRef(sm, sf, sm.retrieveActiveBody().getThisLocal());
                else
                    fieldRefEqVal = InfoFlowAnalysis.getNodeForFieldRef(sm, sf);
                if(!infoFlowSummary.containsNode(fieldRefEqVal))
                    infoFlowSummary.addNode(fieldRefEqVal);
            }
        } while(true);
        SootClass superclass = sm.getDeclaringClass();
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
                    EquivalentValue fieldRefEqVal;
                    if(!sm.isStatic())
                        fieldRefEqVal = InfoFlowAnalysis.getNodeForFieldRef(sm, scField, sm.retrieveActiveBody().getThisLocal());
                    else
                        fieldRefEqVal = InfoFlowAnalysis.getNodeForFieldRef(sm, scField);
                    if(!infoFlowSummary.containsNode(fieldRefEqVal))
                        infoFlowSummary.addNode(fieldRefEqVal);
                }
            } while(true);
        }

        if(!sm.isStatic())
        {
            EquivalentValue thisRefEqVal = InfoFlowAnalysis.getNodeForThisRef(sm);
            if(!infoFlowSummary.containsNode(thisRefEqVal))
                infoFlowSummary.addNode(thisRefEqVal);
        }
        EquivalentValue returnRefEqVal = new CachedEquivalentValue(returnRef);
        if(returnRef.getType() != VoidType.v() && !infoFlowSummary.containsNode(returnRefEqVal))
            infoFlowSummary.addNode(returnRefEqVal);
        Date start = new Date();
        int counterSoFar = counter;
        if(printMessages)
            logger.debug((new StringBuilder()).append("STARTING SMART ANALYSIS FOR ").append(g.getBody().getMethod()).append(" -----").toString());
        generateAbbreviatedInfoFlowGraph();
        generateInfoFlowSummary();
        if(printMessages)
        {
            long longTime = (new Date()).getTime() - start.getTime();
            float time = (float)longTime / 1000F;
            logger.debug((new StringBuilder()).append("ENDING   SMART ANALYSIS FOR ").append(g.getBody().getMethod()).append(" ----- ").append((counter - counterSoFar) + 1).append(" analyses took: ").append(time).append("s").toString());
            logger.debug("  AbbreviatedDataFlowGraph:");
            InfoFlowAnalysis.printInfoFlowSummary(abbreviatedInfoFlowGraph);
            logger.debug("  DataFlowSummary:");
            InfoFlowAnalysis.printInfoFlowSummary(infoFlowSummary);
        }
    }

    public void generateAbbreviatedInfoFlowGraph()
    {
        Stmt s;
        for(Iterator stmtIt = graph.iterator(); stmtIt.hasNext(); addFlowToCdfg(s))
            s = (Stmt)stmtIt.next();

    }

    public void generateInfoFlowSummary()
    {
        for(Iterator nodeIt = infoFlowSummary.iterator(); nodeIt.hasNext();)
        {
            EquivalentValue node = (EquivalentValue)nodeIt.next();
            List sources = sourcesOf(node);
            Iterator sourcesIt = sources.iterator();
            while(sourcesIt.hasNext()) 
            {
                EquivalentValue source = (EquivalentValue)sourcesIt.next();
                if(source.getValue() instanceof Ref)
                    infoFlowSummary.addEdge(source, node);
            }
        }

    }

    public List sourcesOf(EquivalentValue node)
    {
        return sourcesOf(node, ((Set) (new HashSet())), ((Set) (new HashSet())));
    }

    private List sourcesOf(EquivalentValue node, Set visitedSources, Set visitedSinks)
    {
        visitedSources.add(node);
        List ret = new LinkedList();
        if(!abbreviatedInfoFlowGraph.containsNode(node))
            return ret;
        Set preds = abbreviatedInfoFlowGraph.getPredsOfAsSet(node);
        Iterator predsIt = preds.iterator();
        do
        {
            if(!predsIt.hasNext())
                break;
            EquivalentValue pred = (EquivalentValue)predsIt.next();
            if(!visitedSources.contains(pred))
            {
                ret.add(pred);
                ret.addAll(sourcesOf(pred, visitedSources, visitedSinks));
            }
        } while(true);
        List sinks = sinksOf(node, visitedSources, visitedSinks);
        Iterator sinksIt = sinks.iterator();
        do
        {
            if(!sinksIt.hasNext())
                break;
            EquivalentValue sink = (EquivalentValue)sinksIt.next();
            if(!visitedSources.contains(sink))
            {
                EquivalentValue flowsToSourcesOf = new CachedEquivalentValue(new AbstractDataSource(sink.getValue()));
                if(abbreviatedInfoFlowGraph.getPredsOfAsSet(sink).contains(flowsToSourcesOf))
                    ret.addAll(sourcesOf(flowsToSourcesOf, visitedSources, visitedSinks));
            }
        } while(true);
        return ret;
    }

    public List sinksOf(EquivalentValue node)
    {
        return sinksOf(node, ((Set) (new HashSet())), ((Set) (new HashSet())));
    }

    private List sinksOf(EquivalentValue node, Set visitedSources, Set visitedSinks)
    {
        List ret = new LinkedList();
        visitedSinks.add(node);
        if(!abbreviatedInfoFlowGraph.containsNode(node))
            return ret;
        Set succs = abbreviatedInfoFlowGraph.getSuccsOfAsSet(node);
        Iterator succsIt = succs.iterator();
        do
        {
            if(!succsIt.hasNext())
                break;
            EquivalentValue succ = (EquivalentValue)succsIt.next();
            if(!visitedSinks.contains(succ))
            {
                ret.add(succ);
                ret.addAll(sinksOf(succ, visitedSources, visitedSinks));
            }
        } while(true);
        succsIt = succs.iterator();
        do
        {
            if(!succsIt.hasNext())
                break;
            EquivalentValue succ = (EquivalentValue)succsIt.next();
            if(succ.getValue() instanceof AbstractDataSource)
            {
                Set vHolder = abbreviatedInfoFlowGraph.getSuccsOfAsSet(succ);
                EquivalentValue v = (EquivalentValue)vHolder.iterator().next();
                if(!visitedSinks.contains(v))
                    ret.addAll(sourcesOf(v, visitedSinks, visitedSinks));
            }
        } while(true);
        return ret;
    }

    public HashMutableDirectedGraph getMethodInfoFlowSummary()
    {
        return infoFlowSummary;
    }

    public HashMutableDirectedGraph getMethodAbbreviatedInfoFlowGraph()
    {
        return abbreviatedInfoFlowGraph;
    }

    protected boolean isNonRefType(Type type)
    {
        return !(type instanceof RefLikeType);
    }

    protected boolean ignoreThisDataType(Type type)
    {
        return refOnly && isNonRefType(type);
    }

    protected void handleFlowsToValue(Value sink, Value source)
    {
        EquivalentValue sinkEqVal;
        if(sink instanceof InstanceFieldRef)
        {
            InstanceFieldRef ifr = (InstanceFieldRef)sink;
            sinkEqVal = InfoFlowAnalysis.getNodeForFieldRef(sm, ifr.getField(), (Local)ifr.getBase());
        } else
        {
            sinkEqVal = new CachedEquivalentValue(sink);
        }
        EquivalentValue sourceEqVal;
        if(source instanceof InstanceFieldRef)
        {
            InstanceFieldRef ifr = (InstanceFieldRef)source;
            sourceEqVal = InfoFlowAnalysis.getNodeForFieldRef(sm, ifr.getField(), (Local)ifr.getBase());
        } else
        {
            sourceEqVal = new CachedEquivalentValue(source);
        }
        if((source instanceof Ref) && !infoFlowSummary.containsNode(sourceEqVal))
            infoFlowSummary.addNode(sourceEqVal);
        if((sink instanceof Ref) && !infoFlowSummary.containsNode(sinkEqVal))
            infoFlowSummary.addNode(sinkEqVal);
        if(!abbreviatedInfoFlowGraph.containsNode(sinkEqVal))
            abbreviatedInfoFlowGraph.addNode(sinkEqVal);
        if(!abbreviatedInfoFlowGraph.containsNode(sourceEqVal))
            abbreviatedInfoFlowGraph.addNode(sourceEqVal);
        abbreviatedInfoFlowGraph.addEdge(sourceEqVal, sinkEqVal);
    }

    protected void handleFlowsToDataStructure(Value base, Value source)
    {
        EquivalentValue sourcesOfBaseEqVal = new CachedEquivalentValue(new AbstractDataSource(base));
        EquivalentValue baseEqVal = new CachedEquivalentValue(base);
        EquivalentValue sourceEqVal;
        if(source instanceof InstanceFieldRef)
        {
            InstanceFieldRef ifr = (InstanceFieldRef)source;
            sourceEqVal = InfoFlowAnalysis.getNodeForFieldRef(sm, ifr.getField(), (Local)ifr.getBase());
        } else
        {
            sourceEqVal = new CachedEquivalentValue(source);
        }
        if((source instanceof Ref) && !infoFlowSummary.containsNode(sourceEqVal))
            infoFlowSummary.addNode(sourceEqVal);
        if(!abbreviatedInfoFlowGraph.containsNode(baseEqVal))
            abbreviatedInfoFlowGraph.addNode(baseEqVal);
        if(!abbreviatedInfoFlowGraph.containsNode(sourceEqVal))
            abbreviatedInfoFlowGraph.addNode(sourceEqVal);
        if(!abbreviatedInfoFlowGraph.containsNode(sourcesOfBaseEqVal))
            abbreviatedInfoFlowGraph.addNode(sourcesOfBaseEqVal);
        abbreviatedInfoFlowGraph.addEdge(sourceEqVal, sourcesOfBaseEqVal);
        abbreviatedInfoFlowGraph.addEdge(sourcesOfBaseEqVal, baseEqVal);
    }

    protected void handleInnerField(Value value)
    {
    }

    protected List handleInvokeExpr(InvokeExpr ie, Stmt is)
    {
        HashMutableDirectedGraph dataFlowSummary;
        List returnValueSources;
        Iterator nodeIt;
        dataFlowSummary = dfa.getInvokeInfoFlowSummary(ie, is, sm);
        returnValueSources = new ArrayList();
        nodeIt = dataFlowSummary.getNodes().iterator();
_L2:
        List sources;
        Iterator sinksIt;
        if(!nodeIt.hasNext())
            break MISSING_BLOCK_LABEL_904;
        EquivalentValue nodeEqVal = (EquivalentValue)nodeIt.next();
        if(!(nodeEqVal.getValue() instanceof Ref))
            throw new RuntimeException((new StringBuilder()).append("Illegal node type in data flow summary:").append(nodeEqVal.getValue()).append(" should be an object of type Ref.").toString());
        Ref node = (Ref)nodeEqVal.getValue();
        sources = new ArrayList();
        if(node instanceof ParameterRef)
        {
            ParameterRef param = (ParameterRef)node;
            if(param.getIndex() == -1)
                continue; /* Loop/switch isn't completed */
            sources.add(ie.getArg(param.getIndex()));
        } else
        if(node instanceof StaticFieldRef)
            sources.add(node);
        else
        if((node instanceof InstanceFieldRef) && (ie instanceof InstanceInvokeExpr))
        {
            InstanceInvokeExpr iie = (InstanceInvokeExpr)ie;
            if(iie.getBase() == thisLocal)
                sources.add(node);
            else
            if(includeInnerFields)
            {
                InstanceFieldRef ifr = (InstanceFieldRef)node;
                if(!(ifr.getBase() instanceof FakeJimpleLocal))
                    sources.add(ifr.getBase());
                sources.add(node);
            } else
            {
                sources.add(iie.getBase());
            }
        } else
        if((node instanceof InstanceFieldRef) && includeInnerFields)
        {
            InstanceFieldRef ifr = (InstanceFieldRef)node;
            if(!(ifr.getBase() instanceof FakeJimpleLocal))
                sources.add(ifr.getBase());
            sources.add(node);
        } else
        if((node instanceof ThisRef) && (ie instanceof InstanceInvokeExpr))
        {
            InstanceInvokeExpr iie = (InstanceInvokeExpr)ie;
            sources.add(iie.getBase());
        } else
        {
            throw new RuntimeException((new StringBuilder()).append("Unknown Node Type in Data Flow Graph: node ").append(node).append(" in InvokeExpr ").append(ie).toString());
        }
        sinksIt = dataFlowSummary.getSuccsOfAsSet(nodeEqVal).iterator();
_L4:
        Ref sink;
        while(sinksIt.hasNext()) 
        {
            EquivalentValue sinkEqVal = (EquivalentValue)sinksIt.next();
            sink = (Ref)sinkEqVal.getValue();
            if(sink instanceof ParameterRef)
            {
                ParameterRef param = (ParameterRef)sink;
                if(param.getIndex() == -1)
                {
                    returnValueSources.addAll(sources);
                } else
                {
                    Iterator sourcesIt = sources.iterator();
                    while(sourcesIt.hasNext()) 
                    {
                        Value source = (Value)sourcesIt.next();
                        handleFlowsToDataStructure(ie.getArg(param.getIndex()), source);
                    }
                }
            } else
            if(sink instanceof StaticFieldRef)
            {
                Iterator sourcesIt = sources.iterator();
                while(sourcesIt.hasNext()) 
                {
                    Value source = (Value)sourcesIt.next();
                    handleFlowsToValue(sink, source);
                }
            } else
            {
                if(!(sink instanceof InstanceFieldRef) || !(ie instanceof InstanceInvokeExpr))
                    continue; /* Loop/switch isn't completed */
                InstanceInvokeExpr iie = (InstanceInvokeExpr)ie;
                if(iie.getBase() == thisLocal)
                {
                    Iterator sourcesIt = sources.iterator();
                    while(sourcesIt.hasNext()) 
                    {
                        Value source = (Value)sourcesIt.next();
                        handleFlowsToValue(sink, source);
                    }
                } else
                if(includeInnerFields)
                {
                    Iterator sourcesIt = sources.iterator();
                    while(sourcesIt.hasNext()) 
                    {
                        Value source = (Value)sourcesIt.next();
                        handleFlowsToValue(sink, source);
                        handleInnerField(sink);
                    }
                } else
                {
                    Iterator sourcesIt = sources.iterator();
                    while(sourcesIt.hasNext()) 
                    {
                        Value source = (Value)sourcesIt.next();
                        handleFlowsToDataStructure(iie.getBase(), source);
                    }
                }
            }
        }
        if(true) goto _L2; else goto _L1
_L1:
        if(!(sink instanceof InstanceFieldRef) || !includeInnerFields) goto _L4; else goto _L3
_L3:
        Iterator sourcesIt = sources.iterator();
        while(sourcesIt.hasNext()) 
        {
            Value source = (Value)sourcesIt.next();
            handleFlowsToValue(sink, source);
            handleInnerField(sink);
        }
          goto _L4
        return returnValueSources;
    }

    protected void addFlowToCdfg(Stmt stmt)
    {
        if(stmt instanceof IdentityStmt)
        {
            IdentityStmt is = (IdentityStmt)stmt;
            IdentityRef ir = (IdentityRef)is.getRightOp();
            if(!(ir instanceof JCaughtExceptionRef))
                if(ir instanceof ParameterRef)
                {
                    if(!ignoreThisDataType(ir.getType()))
                        handleFlowsToValue(is.getLeftOp(), ir);
                } else
                if((ir instanceof ThisRef) && !ignoreThisDataType(ir.getType()))
                    handleFlowsToValue(is.getLeftOp(), ir);
        } else
        if(stmt instanceof ReturnStmt)
        {
            ReturnStmt rs = (ReturnStmt)stmt;
            Value rv = rs.getOp();
            if(!(rv instanceof Constant) && (rv instanceof Local) && !ignoreThisDataType(rv.getType()))
                handleFlowsToValue(returnRef, rv);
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
                    sink = lv;
                else
                if(includeInnerFields)
                {
                    sink = lv;
                    handleInnerField(sink);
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
                if(includeInnerFields)
                {
                    sources.add(ifr.getBase());
                    sources.add(rv);
                    handleInnerField(rv);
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
                sources.addAll(handleInvokeExpr(ie, as));
                interestingFlow = !ignoreThisDataType(ie.getType());
            }
            if(interestingFlow)
                if(flowsToDataStructure)
                {
                    Value source;
                    for(Iterator sourcesIt = sources.iterator(); sourcesIt.hasNext(); handleFlowsToDataStructure(sink, source))
                        source = (Value)sourcesIt.next();

                } else
                {
                    Value source;
                    for(Iterator sourcesIt = sources.iterator(); sourcesIt.hasNext(); handleFlowsToValue(sink, source))
                        source = (Value)sourcesIt.next();

                }
        } else
        if(stmt.containsInvokeExpr())
            handleInvokeExpr(stmt.getInvokeExpr(), stmt);
    }

    public Value getThisLocal()
    {
        return thisLocal;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/infoflow/SmartMethodInfoFlowAnalysis);
    UnitGraph graph;
    SootMethod sm;
    Value thisLocal;
    InfoFlowAnalysis dfa;
    boolean refOnly;
    boolean includeInnerFields;
    HashMutableDirectedGraph abbreviatedInfoFlowGraph;
    HashMutableDirectedGraph infoFlowSummary;
    Ref returnRef;
    boolean printMessages;
    public static int counter = 0;

}
