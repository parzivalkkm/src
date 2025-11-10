// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayBoundsCheckerAnalysis.java

package soot.jimple.toolkits.annotation.arraycheck;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.options.Options;
import soot.toolkits.graph.*;

// Referenced classes of package soot.jimple.toolkits.annotation.arraycheck:
//            IntContainer, ArrayIndexLivenessAnalysis, MethodLocal, FlowGraphEdge, 
//            WeightedDirectedSparseGraph, BoundedPriorityList, Array2ndDimensionSymbol, IntValueContainer, 
//            RectangularArrayFinder, ClassFieldAnalysis

class ArrayBoundsCheckerAnalysis
{

    public ArrayBoundsCheckerAnalysis(Body body, boolean takeClassField, boolean takeFieldRef, boolean takeArrayRef, boolean takeCSE, boolean takeRectArray)
    {
        fieldin = false;
        arrayin = false;
        csin = false;
        classfieldin = false;
        rectarray = false;
        classfieldin = takeClassField;
        fieldin = takeFieldRef;
        arrayin = takeArrayRef;
        csin = takeCSE;
        rectarray = takeRectArray;
        SootMethod thismethod = body.getMethod();
        if(Options.v().debug())
            logger.debug((new StringBuilder()).append("ArrayBoundsCheckerAnalysis started on  ").append(thismethod.getName()).toString());
        ailanalysis = new ArrayIndexLivenessAnalysis(ExceptionalUnitGraphFactory.createExceptionalUnitGraph(body), fieldin, arrayin, csin, rectarray);
        if(fieldin)
        {
            localToFieldRef = ailanalysis.getLocalToFieldRef();
            fieldToFieldRef = ailanalysis.getFieldToFieldRef();
        }
        if(arrayin && rectarray)
        {
            multiarraylocals = ailanalysis.getMultiArrayLocals();
            rectarrayset = new HashSet();
            RectangularArrayFinder pgbuilder = RectangularArrayFinder.v();
            Iterator localIt = multiarraylocals.iterator();
            do
            {
                if(!localIt.hasNext())
                    break;
                Local local = (Local)localIt.next();
                MethodLocal mlocal = new MethodLocal(thismethod, local);
                if(pgbuilder.isRectangular(mlocal))
                    rectarrayset.add(local);
            } while(true);
        }
        if(csin)
            localToExpr = ailanalysis.getLocalToExpr();
        if(classfieldin)
            cfield = ClassFieldAnalysis.v();
        graph = new ArrayRefBlockGraph(body);
        blockToBeforeFlow = new HashMap(graph.size() * 2 + 1, 0.7F);
        edgeMap = new HashMap(graph.size() * 2 + 1, 0.7F);
        edgeSet = buildEdgeSet(graph);
        doAnalysis();
        convertToUnitEntry();
        if(Options.v().debug())
            logger.debug("ArrayBoundsCheckerAnalysis finished.");
    }

    private void convertToUnitEntry()
    {
        unitToBeforeFlow = new HashMap();
        Block block;
        Unit first;
        for(Iterator blockIt = blockToBeforeFlow.keySet().iterator(); blockIt.hasNext(); unitToBeforeFlow.put(first, blockToBeforeFlow.get(block)))
        {
            block = (Block)blockIt.next();
            first = block.getHead();
        }

    }

    public Set buildEdgeSet(DirectedGraph dg)
    {
        HashSet edges = new HashSet();
        for(Iterator blockIt = dg.iterator(); blockIt.hasNext();)
        {
            Block s = (Block)blockIt.next();
            List preds = graph.getPredsOf(s);
            List succs = graph.getSuccsOf(s);
            if(preds.size() == 0)
                edges.add(new FlowGraphEdge(s, s));
            if(succs.size() == 0)
            {
                edges.add(new FlowGraphEdge(s, s));
            } else
            {
                Iterator succIt = succs.iterator();
                while(succIt.hasNext()) 
                    edges.add(new FlowGraphEdge(s, succIt.next()));
            }
        }

        return edges;
    }

    public Object getFlowBefore(Object s)
    {
        return unitToBeforeFlow.get(s);
    }

    private void mergebunch(Object ins[], Object s, Object prevOut, Object out)
    {
        WeightedDirectedSparseGraph prevgraph = (WeightedDirectedSparseGraph)prevOut;
        WeightedDirectedSparseGraph outgraph = (WeightedDirectedSparseGraph)out;
        WeightedDirectedSparseGraph ingraphs[] = new WeightedDirectedSparseGraph[ins.length];
        for(int i = 0; i < ins.length; i++)
            ingraphs[i] = (WeightedDirectedSparseGraph)ins[i];

        outgraph.addBoundedAll(ingraphs[0]);
        for(int i = 1; i < ingraphs.length; i++)
        {
            outgraph.unionSelf(ingraphs[i]);
            outgraph.makeShortestPathGraph();
        }

        outgraph.widenEdges(prevgraph);
    }

    private void doAnalysis()
    {
        Date start = new Date();
        if(Options.v().debug())
            logger.debug((new StringBuilder()).append("Building PseudoTopological order list on ").append(start).toString());
        LinkedList allUnits = (LinkedList)SlowPseudoTopologicalOrderer.v().newList(graph, false);
        BoundedPriorityList changedUnits = new BoundedPriorityList(allUnits);
        Date finish = new Date();
        if(Options.v().debug())
        {
            long runtime = finish.getTime() - start.getTime();
            long mins = runtime / 60000L;
            long secs = (runtime % 60000L) / 1000L;
            logger.debug((new StringBuilder()).append("Building PseudoTopological order finished. It took ").append(mins).append(" mins and ").append(secs).append(" secs.").toString());
        }
        start = new Date();
        HashSet changedUnitsSet = new HashSet(allUnits);
        FlowGraphEdge tmpEdge = new FlowGraphEdge();
        HashSet unvisitedNodes = new HashSet(graph.size() * 2 + 1, 0.7F);
        HashSet livelocals;
        for(Iterator blockIt = graph.iterator(); blockIt.hasNext(); livelocals.add(zero))
        {
            Block block = (Block)blockIt.next();
            livelocals = (HashSet)ailanalysis.getFlowBefore(block.getHead());
        }

        stableRoundOfUnits = new HashMap();
        Block block;
        HashSet livelocals;
        for(Iterator it = graph.iterator(); it.hasNext(); blockToBeforeFlow.put(block, new WeightedDirectedSparseGraph(livelocals, false)))
        {
            block = (Block)it.next();
            unvisitedNodes.add(block);
            stableRoundOfUnits.put(block, new Integer(0));
            livelocals = (HashSet)ailanalysis.getFlowBefore(block.getHead());
        }

        FlowGraphEdge edge;
        HashSet livelocals;
        for(Iterator edgeIt = edgeSet.iterator(); edgeIt.hasNext(); edgeMap.put(edge, new WeightedDirectedSparseGraph(livelocals, false)))
        {
            edge = (FlowGraphEdge)edgeIt.next();
            Block target = (Block)edge.to;
            livelocals = (HashSet)ailanalysis.getFlowBefore(target.getHead());
        }

        List headlist = graph.getHeads();
        WeightedDirectedSparseGraph initgraph;
        for(Iterator headIt = headlist.iterator(); headIt.hasNext(); initgraph.setTop())
        {
            Object head = headIt.next();
            FlowGraphEdge edge = new FlowGraphEdge(head, head);
            initgraph = (WeightedDirectedSparseGraph)edgeMap.get(edge);
        }

        WeightedDirectedSparseGraph beforeFlow = new WeightedDirectedSparseGraph(null, false);
        Block s;
        for(; !changedUnits.isEmpty(); unvisitedNodes.remove(s))
        {
            s = (Block)changedUnits.removeFirst();
            changedUnitsSet.remove(s);
            WeightedDirectedSparseGraph previousBeforeFlow = (WeightedDirectedSparseGraph)blockToBeforeFlow.get(s);
            beforeFlow.setVertexes(previousBeforeFlow.getVertexes());
            List preds = graph.getPredsOf(s);
            if(preds.size() == 0)
            {
                tmpEdge.changeEndUnits(s, s);
                copy(edgeMap.get(tmpEdge), beforeFlow);
            } else
            if(preds.size() == 1)
            {
                tmpEdge.changeEndUnits(preds.get(0), s);
                copy(edgeMap.get(tmpEdge), beforeFlow);
            } else
            {
                Object predFlows[] = new Object[preds.size()];
                boolean allUnvisited = true;
                Iterator predIt = preds.iterator();
                int index = 0;
                int lastVisited = 0;
                while(predIt.hasNext()) 
                {
                    Object pred = predIt.next();
                    tmpEdge.changeEndUnits(pred, s);
                    if(!unvisitedNodes.contains(pred))
                    {
                        allUnvisited = false;
                        lastVisited = index;
                    }
                    predFlows[index++] = edgeMap.get(tmpEdge);
                }
                if(allUnvisited)
                {
                    logger.debug("Warning : see all unvisited node");
                } else
                {
                    Object tmp = predFlows[0];
                    predFlows[0] = predFlows[lastVisited];
                    predFlows[lastVisited] = tmp;
                }
                mergebunch(predFlows, s, previousBeforeFlow, beforeFlow);
            }
            copy(beforeFlow, previousBeforeFlow);
            List changedSuccs = flowThrough(beforeFlow, s);
            for(int i = 0; i < changedSuccs.size(); i++)
            {
                Object succ = changedSuccs.get(i);
                if(!changedUnitsSet.contains(succ))
                {
                    changedUnits.add(succ);
                    changedUnitsSet.add(succ);
                }
            }

        }

        finish = new Date();
        if(Options.v().debug())
        {
            long runtime = finish.getTime() - start.getTime();
            long mins = runtime / 60000L;
            long secs = runtime / 60000L / 1000L;
            logger.debug((new StringBuilder()).append("Doing analysis finished. It took ").append(mins).append(" mins and ").append(secs).append("secs.").toString());
        }
    }

    private List flowThrough(Object inValue, Object unit)
    {
        ArrayList changedSuccs = new ArrayList();
        WeightedDirectedSparseGraph ingraph = (WeightedDirectedSparseGraph)inValue;
        Block block = (Block)unit;
        List succs = block.getSuccs();
        Unit s = block.getHead();
        for(Unit nexts = block.getSuccOf(s); nexts != null; nexts = block.getSuccOf(nexts))
        {
            assertArrayRef(ingraph, s);
            assertNormalExpr(ingraph, s);
            s = nexts;
        }

        if(s instanceof IfStmt)
        {
            if(!assertBranchStmt(ingraph, s, block, succs, changedSuccs))
                updateOutEdges(ingraph, block, succs, changedSuccs);
        } else
        {
            assertArrayRef(ingraph, s);
            assertNormalExpr(ingraph, s);
            updateOutEdges(ingraph, block, succs, changedSuccs);
        }
        return changedSuccs;
    }

    private void assertArrayRef(Object in, Unit unit)
    {
        if(!(unit instanceof AssignStmt))
            return;
        Stmt s = (Stmt)unit;
        WeightedDirectedSparseGraph ingraph = (WeightedDirectedSparseGraph)in;
        if(!s.containsArrayRef())
            return;
        ArrayRef op = s.getArrayRef();
        Value base = op.getBase();
        Value index = op.getIndex();
        HashSet livelocals = (HashSet)ailanalysis.getFlowAfter(s);
        if(!livelocals.contains(base) && !livelocals.contains(index))
            return;
        if(index instanceof IntConstant)
        {
            int weight = ((IntConstant)index).value;
            weight = -1 - weight;
            ingraph.addEdge(base, zero, weight);
        } else
        {
            ingraph.addEdge(base, index, -1);
            ingraph.addEdge(index, zero, 0);
        }
    }

    private void assertNormalExpr(Object in, Unit s)
    {
        WeightedDirectedSparseGraph ingraph = (WeightedDirectedSparseGraph)in;
        if(fieldin)
        {
            Stmt stmt = (Stmt)s;
            if(stmt.containsInvokeExpr())
            {
                HashSet tokills = new HashSet();
                Value expr = stmt.getInvokeExpr();
                List parameters = ((InvokeExpr)expr).getArgs();
                HashSet vertexes = ingraph.getVertexes();
                Iterator nodeIt = vertexes.iterator();
                do
                {
                    if(!nodeIt.hasNext())
                        break;
                    Object node = nodeIt.next();
                    if(node instanceof FieldRef)
                        ingraph.killNode(node);
                } while(true);
            }
        }
        if(arrayin)
        {
            Stmt stmt = (Stmt)s;
            if(stmt.containsInvokeExpr())
            {
                HashSet vertexes = ingraph.getVertexes();
                Iterator nodeIt = vertexes.iterator();
                do
                {
                    if(!nodeIt.hasNext())
                        break;
                    Object node = nodeIt.next();
                    if(node instanceof ArrayRef)
                        ingraph.killNode(node);
                } while(true);
            }
        }
        if(!(s instanceof AssignStmt))
            return;
        Value leftOp = ((AssignStmt)s).getLeftOp();
        Value rightOp = ((AssignStmt)s).getRightOp();
        HashSet livelocals = (HashSet)ailanalysis.getFlowAfter(s);
        if(fieldin)
            if(leftOp instanceof Local)
            {
                HashSet fieldrefs = (HashSet)localToFieldRef.get(leftOp);
                if(fieldrefs != null)
                {
                    Iterator refsIt = fieldrefs.iterator();
                    do
                    {
                        if(!refsIt.hasNext())
                            break;
                        Object ref = refsIt.next();
                        if(livelocals.contains(ref))
                            ingraph.killNode(ref);
                    } while(true);
                }
            } else
            if(leftOp instanceof InstanceFieldRef)
            {
                SootField field = ((InstanceFieldRef)leftOp).getField();
                HashSet fieldrefs = (HashSet)fieldToFieldRef.get(field);
                if(fieldrefs != null)
                {
                    Iterator refsIt = fieldrefs.iterator();
                    do
                    {
                        if(!refsIt.hasNext())
                            break;
                        Object ref = refsIt.next();
                        if(livelocals.contains(ref))
                            ingraph.killNode(ref);
                    } while(true);
                }
            }
        if(arrayin)
            if(leftOp instanceof Local)
            {
                HashSet vertexes = ingraph.getVertexes();
                Iterator nodeIt = vertexes.iterator();
                do
                {
                    if(!nodeIt.hasNext())
                        break;
                    Object node = nodeIt.next();
                    if(node instanceof ArrayRef)
                    {
                        Value base = ((ArrayRef)node).getBase();
                        Value index = ((ArrayRef)node).getIndex();
                        if(base.equals(leftOp) || index.equals(leftOp))
                            ingraph.killNode(node);
                    }
                    if(rectarray && (node instanceof Array2ndDimensionSymbol))
                    {
                        Object base = ((Array2ndDimensionSymbol)node).getVar();
                        if(base.equals(leftOp))
                            ingraph.killNode(node);
                    }
                } while(true);
            } else
            if(leftOp instanceof ArrayRef)
            {
                HashSet vertexes = ingraph.getVertexes();
                Iterator nodeIt = vertexes.iterator();
                do
                {
                    if(!nodeIt.hasNext())
                        break;
                    Object node = nodeIt.next();
                    if(node instanceof ArrayRef)
                        ingraph.killNode(node);
                } while(true);
            }
        if(!livelocals.contains(leftOp) && !livelocals.contains(rightOp) || rightOp.equals(leftOp))
            return;
        if(csin)
        {
            HashSet exprs = (HashSet)localToExpr.get(leftOp);
            if(exprs != null)
            {
                for(Iterator exprIt = exprs.iterator(); exprIt.hasNext(); ingraph.killNode(exprIt.next()));
            }
        }
        if(rightOp instanceof AddExpr)
        {
            Value op1 = ((AddExpr)rightOp).getOp1();
            Value op2 = ((AddExpr)rightOp).getOp2();
            if(op1 == leftOp && (op2 instanceof IntConstant))
            {
                int inc_w = ((IntConstant)op2).value;
                ingraph.updateWeight(leftOp, inc_w);
                return;
            }
            if(op2 == leftOp && (op1 instanceof IntConstant))
            {
                int inc_w = ((IntConstant)op1).value;
                ingraph.updateWeight(leftOp, inc_w);
                return;
            }
        }
        if(rightOp instanceof SubExpr)
        {
            Value op1 = ((SubExpr)rightOp).getOp1();
            Value op2 = ((SubExpr)rightOp).getOp2();
            if(op1 == leftOp && (op2 instanceof IntConstant))
            {
                int inc_w = -((IntConstant)op2).value;
                ingraph.updateWeight(leftOp, inc_w);
                return;
            }
        }
        ingraph.killNode(leftOp);
        if(rightOp instanceof IntConstant)
        {
            int inc_w = ((IntConstant)rightOp).value;
            ingraph.addMutualEdges(zero, leftOp, inc_w);
            return;
        }
        if(rightOp instanceof Local)
        {
            ingraph.addMutualEdges(rightOp, leftOp, 0);
            return;
        }
        if(rightOp instanceof FieldRef)
        {
            if(fieldin)
                ingraph.addMutualEdges(rightOp, leftOp, 0);
            if(classfieldin)
            {
                SootField field = ((FieldRef)rightOp).getField();
                IntValueContainer flength = (IntValueContainer)cfield.getFieldInfo(field);
                if(flength != null && flength.isInteger())
                    ingraph.addMutualEdges(zero, leftOp, flength.getValue());
            }
            return;
        }
        if(arrayin && (rightOp instanceof ArrayRef))
        {
            ingraph.addMutualEdges(rightOp, leftOp, 0);
            if(rectarray)
            {
                Value base = ((ArrayRef)rightOp).getBase();
                if(rectarrayset.contains(base))
                    ingraph.addMutualEdges(leftOp, Array2ndDimensionSymbol.v(base), 0);
            }
            return;
        }
        if(csin)
        {
            Value rhs = rightOp;
            if(rhs instanceof BinopExpr)
            {
                Value op1 = ((BinopExpr)rhs).getOp1();
                Value op2 = ((BinopExpr)rhs).getOp2();
                if(rhs instanceof AddExpr)
                {
                    if((op1 instanceof Local) && (op2 instanceof Local))
                    {
                        ingraph.addMutualEdges(rhs, leftOp, 0);
                        return;
                    }
                } else
                if(rhs instanceof MulExpr)
                {
                    if((op1 instanceof Local) || (op2 instanceof Local))
                    {
                        ingraph.addMutualEdges(rhs, leftOp, 0);
                        return;
                    }
                } else
                if((rhs instanceof SubExpr) && (op2 instanceof Local))
                {
                    ingraph.addMutualEdges(rhs, leftOp, 0);
                    return;
                }
            }
        }
        if(rightOp instanceof AddExpr)
        {
            Value op1 = ((AddExpr)rightOp).getOp1();
            Value op2 = ((AddExpr)rightOp).getOp2();
            if((op1 instanceof Local) && (op2 instanceof IntConstant))
            {
                int inc_w = ((IntConstant)op2).value;
                ingraph.addMutualEdges(op1, leftOp, inc_w);
                return;
            }
            if((op2 instanceof Local) && (op1 instanceof IntConstant))
            {
                int inc_w = ((IntConstant)op1).value;
                ingraph.addMutualEdges(op2, leftOp, inc_w);
                return;
            }
        }
        if(rightOp instanceof SubExpr)
        {
            Value op1 = ((SubExpr)rightOp).getOp1();
            Value op2 = ((SubExpr)rightOp).getOp2();
            if((op1 instanceof Local) && (op2 instanceof IntConstant))
            {
                int inc_w = -((IntConstant)op2).value;
                ingraph.addMutualEdges(op1, leftOp, inc_w);
                return;
            }
        }
        if(rightOp instanceof NewArrayExpr)
        {
            Value size = ((NewArrayExpr)rightOp).getSize();
            if(size instanceof Local)
            {
                ingraph.addMutualEdges(size, leftOp, 0);
                return;
            }
            if(size instanceof IntConstant)
            {
                int inc_w = ((IntConstant)size).value;
                ingraph.addMutualEdges(zero, leftOp, inc_w);
                return;
            }
        }
        if(rightOp instanceof NewMultiArrayExpr)
        {
            Value size = ((NewMultiArrayExpr)rightOp).getSize(0);
            if(size instanceof Local)
                ingraph.addMutualEdges(size, leftOp, 0);
            else
            if(size instanceof IntConstant)
            {
                int inc_w = ((IntConstant)size).value;
                ingraph.addMutualEdges(zero, leftOp, inc_w);
            }
            if(arrayin && rectarray && ((NewMultiArrayExpr)rightOp).getSizeCount() > 1)
            {
                size = ((NewMultiArrayExpr)rightOp).getSize(1);
                if(size instanceof Local)
                    ingraph.addMutualEdges(size, Array2ndDimensionSymbol.v(leftOp), 0);
                else
                if(size instanceof IntConstant)
                {
                    int inc_w = ((IntConstant)size).value;
                    ingraph.addMutualEdges(zero, Array2ndDimensionSymbol.v(leftOp), inc_w);
                }
            }
            return;
        }
        if(rightOp instanceof LengthExpr)
        {
            Value base = ((LengthExpr)rightOp).getOp();
            ingraph.addMutualEdges(base, leftOp, 0);
            return;
        } else
        {
            return;
        }
    }

    private boolean assertBranchStmt(Object in, Unit s, Block current, List succs, List changedSuccs)
    {
        IfStmt ifstmt = (IfStmt)s;
        Value cmpcond = ifstmt.getCondition();
        if(!(cmpcond instanceof ConditionExpr) || succs.size() != 2)
            return false;
        Stmt targetUnit = ifstmt.getTarget();
        Block targetBlock = (Block)succs.get(0);
        Block nextBlock = (Block)succs.get(1);
        if(!targetUnit.equals(targetBlock.getHead()))
        {
            Block swap = targetBlock;
            targetBlock = nextBlock;
            nextBlock = swap;
        }
        Value op1 = ((ConditionExpr)cmpcond).getOp1();
        Value op2 = ((ConditionExpr)cmpcond).getOp2();
        HashSet livelocals = (HashSet)ailanalysis.getFlowAfter(s);
        if(!livelocals.contains(op1) && !livelocals.contains(op2))
            return false;
        WeightedDirectedSparseGraph ingraph = (WeightedDirectedSparseGraph)in;
        WeightedDirectedSparseGraph targetgraph = ingraph.dup();
        if((cmpcond instanceof EqExpr) || (cmpcond instanceof NeExpr))
        {
            Object node1 = op1;
            Object node2 = op2;
            int weight = 0;
            if(node1 instanceof IntConstant)
            {
                weight = ((IntConstant)node1).value;
                node1 = zero;
            }
            if(node2 instanceof IntConstant)
            {
                weight = ((IntConstant)node2).value;
                node2 = zero;
            }
            if(node1 == node2)
                return false;
            if(cmpcond instanceof EqExpr)
                targetgraph.addMutualEdges(node1, node2, weight);
            else
                ingraph.addMutualEdges(node1, node2, weight);
        } else
        if((cmpcond instanceof GtExpr) || (cmpcond instanceof GeExpr))
        {
            Object node1 = op1;
            Object node2 = op2;
            int weight = 0;
            if(node1 instanceof IntConstant)
            {
                weight += ((IntConstant)node1).value;
                node1 = zero;
            }
            if(node2 instanceof IntConstant)
            {
                weight -= ((IntConstant)node2).value;
                node2 = zero;
            }
            if(node1 == node2)
                return false;
            if(cmpcond instanceof GtExpr)
            {
                targetgraph.addEdge(node1, node2, weight - 1);
                ingraph.addEdge(node2, node1, -weight);
            } else
            {
                targetgraph.addEdge(node1, node2, weight);
                ingraph.addEdge(node2, node1, -weight - 1);
            }
        } else
        if((cmpcond instanceof LtExpr) || (cmpcond instanceof LeExpr))
        {
            Object node1 = op1;
            Object node2 = op2;
            int weight = 0;
            if(node1 instanceof IntConstant)
            {
                weight -= ((IntConstant)node1).value;
                node1 = zero;
            }
            if(node2 instanceof IntConstant)
            {
                weight += ((IntConstant)node2).value;
                node2 = zero;
            }
            if(node1 == node2)
                return false;
            if(cmpcond instanceof LtExpr)
            {
                targetgraph.addEdge(node2, node1, weight - 1);
                ingraph.addEdge(node1, node2, -weight);
            } else
            {
                targetgraph.addEdge(node2, node1, weight);
                ingraph.addEdge(node1, node2, -weight - 1);
            }
        } else
        {
            return false;
        }
        FlowGraphEdge targetEdge = new FlowGraphEdge(current, targetBlock);
        WeightedDirectedSparseGraph prevtarget = (WeightedDirectedSparseGraph)edgeMap.get(targetEdge);
        boolean changed = false;
        targetgraph.makeShortestPathGraph();
        WeightedDirectedSparseGraph tmpgraph = new WeightedDirectedSparseGraph(prevtarget.getVertexes(), true);
        copy(targetgraph, tmpgraph);
        if(!tmpgraph.equals(prevtarget))
        {
            prevtarget.replaceAllEdges(tmpgraph);
            changed = true;
        }
        if(changed)
            changedSuccs.add(targetBlock);
        FlowGraphEdge nextEdge = new FlowGraphEdge(current, nextBlock);
        WeightedDirectedSparseGraph prevnext = (WeightedDirectedSparseGraph)edgeMap.get(nextEdge);
        changed = false;
        ingraph.makeShortestPathGraph();
        tmpgraph = new WeightedDirectedSparseGraph(prevnext.getVertexes(), true);
        copy(ingraph, tmpgraph);
        if(!tmpgraph.equals(prevnext))
        {
            prevnext.replaceAllEdges(tmpgraph);
            changed = true;
        }
        if(changed)
            changedSuccs.add(nextBlock);
        return true;
    }

    private void updateOutEdges(Object in, Block current, List succs, List changedSuccs)
    {
        WeightedDirectedSparseGraph ingraph = (WeightedDirectedSparseGraph)in;
        ingraph.makeShortestPathGraph();
        for(int i = 0; i < succs.size(); i++)
        {
            Object next = succs.get(i);
            FlowGraphEdge nextEdge = new FlowGraphEdge(current, next);
            WeightedDirectedSparseGraph prevs = (WeightedDirectedSparseGraph)edgeMap.get(nextEdge);
            boolean changed = false;
            WeightedDirectedSparseGraph tmpgraph = new WeightedDirectedSparseGraph(prevs.getVertexes(), true);
            copy(ingraph, tmpgraph);
            if(!tmpgraph.equals(prevs))
            {
                prevs.replaceAllEdges(tmpgraph);
                changed = true;
            }
            if(changed)
                changedSuccs.add(next);
        }

    }

    protected void copy(Object from, Object to)
    {
        WeightedDirectedSparseGraph fromgraph = (WeightedDirectedSparseGraph)from;
        WeightedDirectedSparseGraph tograph = (WeightedDirectedSparseGraph)to;
        tograph.clear();
        tograph.addBoundedAll(fromgraph);
    }

    protected void widenGraphs(Object current, Object before)
    {
        WeightedDirectedSparseGraph curgraphs = (WeightedDirectedSparseGraph)current;
        WeightedDirectedSparseGraph pregraphs = (WeightedDirectedSparseGraph)before;
        curgraphs.widenEdges(pregraphs);
        curgraphs.makeShortestPathGraph();
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/annotation/arraycheck/ArrayBoundsCheckerAnalysis);
    protected Map blockToBeforeFlow;
    protected Map unitToBeforeFlow;
    private final Map edgeMap;
    private final Set edgeSet;
    private HashMap stableRoundOfUnits;
    private ArrayRefBlockGraph graph;
    private final IntContainer zero = new IntContainer(0);
    private boolean fieldin;
    private HashMap localToFieldRef;
    private HashMap fieldToFieldRef;
    private final int strictness = 2;
    private boolean arrayin;
    private boolean csin;
    private HashMap localToExpr;
    private boolean classfieldin;
    private ClassFieldAnalysis cfield;
    private boolean rectarray;
    private HashSet rectarrayset;
    private HashSet multiarraylocals;
    private final ArrayIndexLivenessAnalysis ailanalysis;

}
