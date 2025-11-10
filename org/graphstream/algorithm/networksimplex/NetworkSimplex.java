// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NetworkSimplex.java

package org.graphstream.algorithm.networksimplex;

import java.io.PrintStream;
import java.io.Serializable;
import java.util.*;
import org.graphstream.algorithm.DynamicAlgorithm;
import org.graphstream.graph.*;
import org.graphstream.stream.SinkAdapter;

// Referenced classes of package org.graphstream.algorithm.networksimplex:
//            BigMNumber

public class NetworkSimplex extends SinkAdapter
    implements DynamicAlgorithm
{
    protected class NSArc
    {

        void computeReducedCost(BigMNumber reducedCost)
        {
            reducedCost.set(cost);
            reducedCost.minus(source.potential);
            reducedCost.plus(target.potential);
            if(status == ArcStatus.NONBASIC_UPPER)
                reducedCost.minus();
        }

        void computeAllowedFlowChange(NSNode first, BigMNumber flowChange)
        {
            if(first == source)
            {
                if(capacity == -1)
                    flowChange.set(0L, 1L);
                else
                    flowChange.set(capacity - flow);
            } else
            {
                flowChange.set(flow);
            }
        }

        void changeFlow(int delta, NSNode first)
        {
            if(first == source)
                flow += delta;
            else
                flow -= delta;
            if(animationDelay > 0L)
                setUIClass();
        }

        NSNode getOpposite(NSNode node)
        {
            if(node == source)
                return target;
            if(node == target)
                return source;
            else
                return null;
        }

        public boolean isArtificial()
        {
            return source == root || target == root;
        }

        String getOriginalId()
        {
            if(isArtificial())
                return null;
            if(id.startsWith("__NS_REVERSE_"))
                return id.substring("__NS_".length() + "REVERSE_".length());
            else
                return id;
        }

        void setUIClass()
        {
            if(isArtificial())
            {
                NSNode node = getOpposite(root);
                String uiClass = "trans";
                if(node.supply > 0)
                    uiClass = "supply";
                else
                if(node.supply < 0)
                    uiClass = "demand";
                uiClass = (new StringBuilder()).append(uiClass).append(flow != 0 ? "_unbalanced" : "_balanced").toString();
                Node x = graph.getNode(node.id);
                x.addAttribute("label", new Object[] {
                    Integer.valueOf(target != root ? -flow : flow)
                });
                x.addAttribute("ui.class", new Object[] {
                    uiClass
                });
            } else
            {
                String uiClass = "basic";
                if(status == ArcStatus.NONBASIC_LOWER)
                    uiClass = "nonbasic_lower";
                else
                if(status == ArcStatus.NONBASIC_UPPER)
                    uiClass = "nonbasic_upper";
                Edge e = graph.getEdge(getOriginalId());
                e.addAttribute("label", new Object[] {
                    Integer.valueOf(flow)
                });
                e.addAttribute("ui.class", new Object[] {
                    uiClass
                });
            }
        }

        void switchDirection()
        {
            NSNode tmp = source;
            source = target;
            target = tmp;
            flow = -flow;
            NSNode subtreeRoot = getOpposite(root);
            subtreeRoot.computePotential();
            for(NSNode node = subtreeRoot.thread; node.depth > subtreeRoot.depth; node = node.thread)
                node.computePotential();

        }

        String id;
        int capacity;
        BigMNumber cost;
        NSNode source;
        NSNode target;
        int flow;
        ArcStatus status;
        final NetworkSimplex this$0;

        NSArc(Edge edge, boolean sameDirection)
        {
            this$0 = NetworkSimplex.this;
            super();
            if(edge.getId().startsWith("__NS_"))
                throw new IllegalArgumentException("Edge ids must not start with __NS_");
            id = (new StringBuilder()).append(sameDirection ? "" : "__NS_REVERSE_").append(edge.getId()).toString();
            double v = edge.getNumber(capacityName);
            if(Double.isNaN(v) || v < 0.0D)
                v = -1D;
            capacity = (int)v;
            v = edge.getNumber(costName);
            if(Double.isNaN(v))
                v = 1.0D;
            cost = new BigMNumber((int)v);
            String sourceId = edge.getSourceNode().getId();
            String targetId = edge.getTargetNode().getId();
            source = (NSNode)nodes.get(sameDirection ? ((Object) (sourceId)) : ((Object) (targetId)));
            target = (NSNode)nodes.get(sameDirection ? ((Object) (targetId)) : ((Object) (sourceId)));
        }

        NSArc()
        {
            this$0 = NetworkSimplex.this;
            super();
            cost = new BigMNumber();
        }
    }

    public static final class ArcStatus extends Enum
    {

        public static ArcStatus[] values()
        {
            return (ArcStatus[])$VALUES.clone();
        }

        public static ArcStatus valueOf(String name)
        {
            return (ArcStatus)Enum.valueOf(org/graphstream/algorithm/networksimplex/NetworkSimplex$ArcStatus, name);
        }

        public static final ArcStatus BASIC;
        public static final ArcStatus NONBASIC_LOWER;
        public static final ArcStatus NONBASIC_UPPER;
        private static final ArcStatus $VALUES[];

        static 
        {
            BASIC = new ArcStatus("BASIC", 0);
            NONBASIC_LOWER = new ArcStatus("NONBASIC_LOWER", 1);
            NONBASIC_UPPER = new ArcStatus("NONBASIC_UPPER", 2);
            $VALUES = (new ArcStatus[] {
                BASIC, NONBASIC_LOWER, NONBASIC_UPPER
            });
        }

        private ArcStatus(String s, int i)
        {
            super(s, i);
        }
    }

    protected class NSNode
    {

        void createArtificialArc()
        {
            artificialArc = new NSArc();
            artificialArc.id = id;
            artificialArc.capacity = -1;
            artificialArc.cost.set(0L, 1L);
            artificialArc.status = ArcStatus.BASIC;
            if(supply > 0)
            {
                artificialArc.source = this;
                artificialArc.target = root;
                artificialArc.flow = supply;
            } else
            {
                artificialArc.source = root;
                artificialArc.target = this;
                artificialArc.flow = -supply;
            }
            parent = root;
            thread = root.thread;
            root.thread = this;
            depth = 1;
            arcToParent = artificialArc;
            computePotential();
            root.supply -= supply;
            objectiveValue.plusTimes(artificialArc.flow, artificialArc.cost);
            if(animationDelay > 0L)
                artificialArc.setUIClass();
        }

        NSNode previousInThread()
        {
            NSNode node;
            for(node = parent; node.thread != this; node = node.thread);
            return node;
        }

        NSNode lastSuccessor()
        {
            NSNode node;
            for(node = this; node.thread.depth > depth; node = node.thread);
            return node;
        }

        void computePotential()
        {
            potential.set(parent.potential);
            if(arcToParent.source == this)
                potential.plus(arcToParent.cost);
            else
                potential.minus(arcToParent.cost);
        }

        void changeParent(NSNode newParent, NSArc newArcToParent)
        {
            NSNode pred = previousInThread();
            NSNode succ = lastSuccessor();
            pred.thread = succ.thread;
            succ.thread = newParent.thread;
            newParent.thread = this;
            parent = newParent;
            arcToParent = newArcToParent;
            for(NSNode node = this; node != succ.thread; node = node.thread)
            {
                node.depth = node.parent.depth + 1;
                node.computePotential();
            }

        }

        String id;
        int supply;
        BigMNumber potential;
        NSNode parent;
        NSNode thread;
        int depth;
        NSArc arcToParent;
        NSArc artificialArc;
        final NetworkSimplex this$0;

        NSNode(Node node)
        {
            this$0 = NetworkSimplex.this;
            super();
            id = node.getId();
            double v = node.getNumber(supplyName);
            if(Double.isNaN(v))
                v = 0.0D;
            supply = (int)v;
            potential = new BigMNumber();
        }

        NSNode()
        {
            this$0 = NetworkSimplex.this;
            super();
            potential = new BigMNumber();
        }
    }

    public static final class SolutionStatus extends Enum
    {

        public static SolutionStatus[] values()
        {
            return (SolutionStatus[])$VALUES.clone();
        }

        public static SolutionStatus valueOf(String name)
        {
            return (SolutionStatus)Enum.valueOf(org/graphstream/algorithm/networksimplex/NetworkSimplex$SolutionStatus, name);
        }

        public static final SolutionStatus UNDEFINED;
        public static final SolutionStatus OPTIMAL;
        public static final SolutionStatus INFEASIBLE;
        public static final SolutionStatus UNBOUNDED;
        private static final SolutionStatus $VALUES[];

        static 
        {
            UNDEFINED = new SolutionStatus("UNDEFINED", 0);
            OPTIMAL = new SolutionStatus("OPTIMAL", 1);
            INFEASIBLE = new SolutionStatus("INFEASIBLE", 2);
            UNBOUNDED = new SolutionStatus("UNBOUNDED", 3);
            $VALUES = (new SolutionStatus[] {
                UNDEFINED, OPTIMAL, INFEASIBLE, UNBOUNDED
            });
        }

        private SolutionStatus(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class PricingStrategy extends Enum
    {

        public static PricingStrategy[] values()
        {
            return (PricingStrategy[])$VALUES.clone();
        }

        public static PricingStrategy valueOf(String name)
        {
            return (PricingStrategy)Enum.valueOf(org/graphstream/algorithm/networksimplex/NetworkSimplex$PricingStrategy, name);
        }

        public static final PricingStrategy FIRST_NEGATIVE;
        public static final PricingStrategy MOST_NEGATIVE;
        private static final PricingStrategy $VALUES[];

        static 
        {
            FIRST_NEGATIVE = new PricingStrategy("FIRST_NEGATIVE", 0);
            MOST_NEGATIVE = new PricingStrategy("MOST_NEGATIVE", 1);
            $VALUES = (new PricingStrategy[] {
                FIRST_NEGATIVE, MOST_NEGATIVE
            });
        }

        private PricingStrategy(String s, int i)
        {
            super(s, i);
        }
    }


    public NetworkSimplex(String supplyName, String capaciyName, String costName)
    {
        pricingStrategy = PricingStrategy.MOST_NEGATIVE;
        solutionStatus = SolutionStatus.UNDEFINED;
        animationDelay = 0L;
        fromSink = false;
        logFreq = 0;
        log = System.err;
        this.supplyName = supplyName;
        capacityName = capaciyName;
        this.costName = costName;
        objectiveValue = new BigMNumber();
        cycleFlowChange = new BigMNumber();
        work1 = new BigMNumber();
        work2 = new BigMNumber();
    }

    protected void cloneGraph()
    {
        nodes = new HashMap((4 * graph.getNodeCount()) / 3 + 2);
        NSNode copy;
        for(Iterator i$ = graph.iterator(); i$.hasNext(); nodes.put(copy.id, copy))
        {
            Node node = (Node)i$.next();
            copy = new NSNode(node);
        }

        int arcCount = graph.getEdgeCount();
        Iterator i$ = graph.getEachEdge().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Edge edge = (Edge)i$.next();
            if(!edge.isDirected())
                arcCount++;
        } while(true);
        arcs = new HashMap((4 * arcCount) / 3 + 1);
        i$ = graph.getEachEdge().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Edge edge = (Edge)i$.next();
            NSArc copy = new NSArc(edge, true);
            arcs.put(copy.id, copy);
            if(!edge.isDirected())
            {
                copy = new NSArc(edge, false);
                arcs.put(copy.id, copy);
            }
        } while(true);
    }

    protected void createInitialBFS()
    {
        nonBasicArcs = new HashSet((4 * arcs.size()) / 3 + 1);
        Iterator i$ = arcs.values().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            NSArc arc = (NSArc)i$.next();
            arc.flow = 0;
            arc.status = ArcStatus.NONBASIC_LOWER;
            nonBasicArcs.add(arc);
            if(animationDelay > 0L)
                arc.setUIClass();
        } while(true);
        root = new NSNode();
        root.id = "__NS_ROOT";
        root.potential.set(0L);
        root.parent = root;
        root.thread = root;
        root.depth = 0;
        root.supply = 0;
        root.artificialArc = null;
        objectiveValue.set(0L);
        NSNode node;
        for(i$ = nodes.values().iterator(); i$.hasNext(); node.createArtificialArc())
            node = (NSNode)i$.next();

        solutionStatus = SolutionStatus.UNDEFINED;
    }

    protected void selectEnteringArcFirstNegative()
    {
        enteringArc = null;
        BigMNumber reducedCost = work1;
        for(Iterator i$ = nonBasicArcs.iterator(); i$.hasNext();)
        {
            NSArc arc = (NSArc)i$.next();
            arc.computeReducedCost(reducedCost);
            if(reducedCost.isNegative())
            {
                enteringArc = arc;
                return;
            }
        }

        if(!objectiveValue.isInfinite())
            return;
        for(Iterator i$ = nodes.values().iterator(); i$.hasNext();)
        {
            NSNode node = (NSNode)i$.next();
            NSArc arc = node.artificialArc;
            if(arc.status == ArcStatus.NONBASIC_LOWER)
            {
                arc.computeReducedCost(reducedCost);
                if(reducedCost.isNegative())
                {
                    enteringArc = arc;
                    return;
                }
            }
        }

    }

    protected void selectEnteringArcMostNegative()
    {
        enteringArc = null;
        BigMNumber reducedCost = work1;
        BigMNumber bestReducedCost = work2;
        bestReducedCost.set(0L);
        Iterator i$ = nonBasicArcs.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            NSArc arc = (NSArc)i$.next();
            arc.computeReducedCost(reducedCost);
            if(reducedCost.compareTo(bestReducedCost) < 0)
            {
                bestReducedCost.set(reducedCost);
                enteringArc = arc;
            }
        } while(true);
        if(enteringArc != null)
            return;
        if(!objectiveValue.isInfinite())
            return;
        i$ = nodes.values().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            NSNode node = (NSNode)i$.next();
            NSArc arc = node.artificialArc;
            if(arc.status == ArcStatus.NONBASIC_LOWER)
            {
                arc.computeReducedCost(reducedCost);
                if(reducedCost.compareTo(bestReducedCost) < 0)
                {
                    bestReducedCost = reducedCost;
                    enteringArc = arc;
                }
            }
        } while(true);
    }

    protected void selectEnteringArc()
    {
        static class _cls1
        {

            static final int $SwitchMap$org$graphstream$algorithm$networksimplex$NetworkSimplex$PricingStrategy[];

            static 
            {
                $SwitchMap$org$graphstream$algorithm$networksimplex$NetworkSimplex$PricingStrategy = new int[PricingStrategy.values().length];
                try
                {
                    $SwitchMap$org$graphstream$algorithm$networksimplex$NetworkSimplex$PricingStrategy[PricingStrategy.FIRST_NEGATIVE.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$algorithm$networksimplex$NetworkSimplex$PricingStrategy[PricingStrategy.MOST_NEGATIVE.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        switch(_cls1..SwitchMap.org.graphstream.algorithm.networksimplex.NetworkSimplex.PricingStrategy[pricingStrategy.ordinal()])
        {
        case 1: // '\001'
            selectEnteringArcFirstNegative();
            break;

        case 2: // '\002'
            selectEnteringArcMostNegative();
            break;
        }
    }

    protected void findJoinNode()
    {
        NSNode i = enteringArc.source;
        NSNode j;
        for(j = enteringArc.target; i.depth > j.depth; i = i.parent);
        for(; j.depth > i.depth; j = j.parent);
        for(; i != j; j = j.parent)
            i = i.parent;

        join = i;
    }

    protected void selectLeavingArc()
    {
        findJoinNode();
        if(enteringArc.status == ArcStatus.NONBASIC_LOWER)
        {
            first = enteringArc.source;
            second = enteringArc.target;
        } else
        {
            first = enteringArc.target;
            second = enteringArc.source;
        }
        enteringArc.computeAllowedFlowChange(first, cycleFlowChange);
        leavingArc = enteringArc;
        BigMNumber arcFlowChange = work1;
        for(NSNode node = second; node != join; node = node.parent)
        {
            NSArc arc = node.arcToParent;
            arc.computeAllowedFlowChange(node, arcFlowChange);
            if(arcFlowChange.compareTo(cycleFlowChange) <= 0)
            {
                cycleFlowChange.set(arcFlowChange);
                oldSubtreeRoot = node;
                newSubtreeRoot = second;
                leavingArc = arc;
            }
        }

        for(NSNode node = first; node != join; node = node.parent)
        {
            NSArc arc = node.arcToParent;
            arc.computeAllowedFlowChange(node.parent, arcFlowChange);
            if(arcFlowChange.compareTo(cycleFlowChange) < 0)
            {
                cycleFlowChange.set(arcFlowChange);
                oldSubtreeRoot = node;
                newSubtreeRoot = first;
                leavingArc = arc;
            }
        }

    }

    protected void changeFlows()
    {
        int delta = (int)cycleFlowChange.getSmall();
        if(delta == 0)
            return;
        enteringArc.computeReducedCost(work1);
        objectiveValue.plusTimes(delta, work1);
        enteringArc.changeFlow(delta, first);
        for(NSNode node = second; node != join; node = node.parent)
            node.arcToParent.changeFlow(delta, node);

        for(NSNode node = first; node != join; node = node.parent)
            node.arcToParent.changeFlow(delta, node.parent);

    }

    protected void updateBFS()
    {
        NSNode stopNode = oldSubtreeRoot.parent;
        NSNode currentNode = newSubtreeRoot;
        NSNode oldParent = currentNode.parent;
        NSNode newParent = enteringArc.getOpposite(currentNode);
        NSArc oldArc = currentNode.arcToParent;
        NSArc newArc = enteringArc;
        while(currentNode != stopNode) 
        {
            currentNode.changeParent(newParent, newArc);
            newParent = currentNode;
            currentNode = oldParent;
            oldParent = currentNode.parent;
            newArc = oldArc;
            oldArc = currentNode.arcToParent;
        }
    }

    protected void pivot()
    {
        if(animationDelay > 0L && !fromSink)
            try
            {
                Thread.sleep(animationDelay);
            }
            catch(InterruptedException e) { }
        changeFlows();
        if(enteringArc == leavingArc)
        {
            if(enteringArc.status == ArcStatus.NONBASIC_LOWER)
                enteringArc.status = ArcStatus.NONBASIC_UPPER;
            else
                enteringArc.status = ArcStatus.NONBASIC_LOWER;
        } else
        {
            enteringArc.status = ArcStatus.BASIC;
            nonBasicArcs.remove(enteringArc);
            if(newSubtreeRoot == first && oldSubtreeRoot == leavingArc.target || newSubtreeRoot == second && oldSubtreeRoot == leavingArc.source)
                leavingArc.status = ArcStatus.NONBASIC_UPPER;
            else
                leavingArc.status = ArcStatus.NONBASIC_LOWER;
            if(!leavingArc.isArtificial())
                nonBasicArcs.add(leavingArc);
            updateBFS();
        }
        if(animationDelay > 0L)
        {
            enteringArc.setUIClass();
            leavingArc.setUIClass();
        }
    }

    protected void simplex()
    {
        int pivots = 0;
        if(logFreq > 0)
        {
            log.println("Starting simplex...");
            log.printf("%10s%30s%30s%10s%10s%10s%n", new Object[] {
                "pivot", "entering", "leaving", "delta", "cost", "infeas."
            });
        }
        do
        {
            selectEnteringArc();
            if(enteringArc == null)
            {
                if(objectiveValue.isInfinite())
                    solutionStatus = SolutionStatus.INFEASIBLE;
                else
                    solutionStatus = SolutionStatus.OPTIMAL;
                break;
            }
            selectLeavingArc();
            if(cycleFlowChange.isInfinite())
            {
                solutionStatus = SolutionStatus.UNBOUNDED;
                break;
            }
            pivot();
            pivots++;
            if(logFreq > 0 && pivots % logFreq == 0)
                log.printf("%10d%30s%30s%10d%10d%10d%n", new Object[] {
                    Integer.valueOf(pivots), enteringArc.id, leavingArc.id, Long.valueOf(cycleFlowChange.small), Long.valueOf(objectiveValue.small), Long.valueOf(objectiveValue.big)
                });
        } while(true);
        if(logFreq > 0)
            log.printf("Simplex finished (%d pivots). Cost: %d. Status: %s%n%n", new Object[] {
                Integer.valueOf(pivots), Long.valueOf(objectiveValue.small), solutionStatus
            });
    }

    public String getSupplyName()
    {
        return supplyName;
    }

    public String getCapacityName()
    {
        return capacityName;
    }

    public String getCostName()
    {
        return costName;
    }

    public PricingStrategy getPricingStrategy()
    {
        return pricingStrategy;
    }

    public void setPricingStrategy(PricingStrategy pricingStrategy)
    {
        this.pricingStrategy = pricingStrategy;
    }

    public void setAnimationDelay(long millis)
    {
        animationDelay = millis;
    }

    public Graph getGraph()
    {
        return graph;
    }

    public void setLogFrequency(int pivots)
    {
        logFreq = pivots;
    }

    public void setLogStream(PrintStream log)
    {
        this.log = log;
    }

    public int getNetworkBalance()
    {
        return -root.supply;
    }

    public SolutionStatus getSolutionStatus()
    {
        return solutionStatus;
    }

    public long getSolutionCost()
    {
        return objectiveValue.getSmall();
    }

    public long getSolutionInfeasibility()
    {
        return objectiveValue.big;
    }

    public int getInfeasibility(Node node)
    {
        NSArc artificial = ((NSNode)nodes.get(node.getId())).artificialArc;
        return artificial.target != root ? -artificial.flow : artificial.flow;
    }

    public Edge getEdgeFromParent(Node node)
    {
        NSArc arc = ((NSNode)nodes.get(node.getId())).arcToParent;
        if(arc.isArtificial())
            return null;
        else
            return graph.getEdge(arc.getOriginalId());
    }

    public Node getParent(Node node)
    {
        NSNode nsNode = (NSNode)nodes.get(node.getId());
        if(nsNode == root)
            return null;
        else
            return graph.getNode(nsNode.parent.id);
    }

    public int getFlow(Edge edge, boolean sameDirection)
    {
        if(edge.isDirected())
            return sameDirection ? ((NSArc)arcs.get(edge.getId())).flow : 0;
        else
            return ((NSArc)arcs.get((new StringBuilder()).append(sameDirection ? "" : "__NS_REVERSE_").append(edge.getId()).toString())).flow;
    }

    public int getFlow(Edge edge)
    {
        return getFlow(edge, true);
    }

    public ArcStatus getStatus(Edge edge, boolean sameDirection)
    {
        if(edge.isDirected())
            return sameDirection ? ((NSArc)arcs.get(edge.getId())).status : null;
        else
            return ((NSArc)arcs.get((new StringBuilder()).append(sameDirection ? "" : "__NS_REVERSE_").append(edge.getId()).toString())).status;
    }

    public ArcStatus getStatus(Edge edge)
    {
        return getStatus(edge, true);
    }

    public void setUIClasses()
    {
        Node node;
        for(Iterator i$ = graph.iterator(); i$.hasNext(); ((NSNode)nodes.get(node.getId())).artificialArc.setUIClass())
            node = (Node)i$.next();

        NSArc arc;
        for(Iterator i$ = graph.getEachEdge().iterator(); i$.hasNext(); arc.setUIClass())
        {
            Edge edge = (Edge)i$.next();
            arc = (NSArc)arcs.get(edge.getId());
            if(!edge.isDirected() && arc.status != ArcStatus.BASIC)
                arc = (NSArc)arcs.get((new StringBuilder()).append("__NS_REVERSE_").append(edge.getId()).toString());
        }

    }

    public void init(Graph graph)
    {
        this.graph = graph;
        cloneGraph();
        createInitialBFS();
        graph.addSink(this);
    }

    public void compute()
    {
        fromSink = false;
        if(solutionStatus == SolutionStatus.UNDEFINED)
            simplex();
    }

    public void terminate()
    {
        graph.removeSink(this);
        solutionStatus = SolutionStatus.UNDEFINED;
    }

    public void edgeAttributeAdded(String sourceId, long timeId, String edgeId, String attribute, Object value)
    {
        if(attribute.equals(costName))
        {
            double v = objectToDouble(value);
            if(Double.isNaN(v))
                v = 1.0D;
            NSArc arc = (NSArc)arcs.get(edgeId);
            work1.set((int)v);
            changeCost(arc, work1);
            arc = (NSArc)arcs.get((new StringBuilder()).append("__NS_REVERSE_").append(edgeId).toString());
            if(arc != null)
            {
                work1.set((int)v);
                changeCost(arc, work1);
            }
        } else
        if(attribute.equals(capacityName))
        {
            double v = objectToDouble(value);
            if(Double.isNaN(v) || v < 0.0D)
                v = -1D;
            NSArc arc = (NSArc)arcs.get(edgeId);
            changeCapacity(arc, (int)v);
            arc = (NSArc)arcs.get((new StringBuilder()).append("__NS_REVERSE_").append(edgeId).toString());
            if(arc != null)
                changeCapacity(arc, (int)v);
        }
    }

    public void edgeAttributeChanged(String sourceId, long timeId, String edgeId, String attribute, Object oldValue, Object newValue)
    {
        edgeAttributeAdded(sourceId, timeId, edgeId, attribute, newValue);
    }

    public void edgeAttributeRemoved(String sourceId, long timeId, String edgeId, String attribute)
    {
        edgeAttributeAdded(sourceId, timeId, edgeId, attribute, null);
    }

    public void nodeAttributeAdded(String sourceId, long timeId, String nodeId, String attribute, Object value)
    {
        if(attribute.equals(supplyName))
        {
            double v = objectToDouble(value);
            if(Double.isNaN(v))
                v = 0.0D;
            NSNode node = (NSNode)nodes.get(nodeId);
            changeSupply(node, (int)v);
        }
    }

    public void nodeAttributeChanged(String sourceId, long timeId, String nodeId, String attribute, Object oldValue, Object newValue)
    {
        nodeAttributeAdded(sourceId, timeId, nodeId, attribute, newValue);
    }

    public void nodeAttributeRemoved(String sourceId, long timeId, String nodeId, String attribute)
    {
        nodeAttributeAdded(sourceId, timeId, nodeId, attribute, null);
    }

    public void edgeAdded(String sourceId, long timeId, String edgeId, String fromNodeId, String toNodeId, boolean directed)
    {
        NSArc arc = new NSArc(graph.getEdge(edgeId), true);
        addArc(arc);
        if(!directed)
        {
            arc = new NSArc(graph.getEdge(edgeId), false);
            addArc(arc);
        }
    }

    public void edgeRemoved(String sourceId, long timeId, String edgeId)
    {
        NSArc arc = (NSArc)arcs.get(edgeId);
        removeArc(arc);
        arc = (NSArc)arcs.get((new StringBuilder()).append("__NS_REVERSE_").append(edgeId).toString());
        if(arc != null)
            removeArc(arc);
    }

    public void nodeAdded(String sourceId, long timeId, String nodeId)
    {
        addNode(new NSNode(graph.getNode(nodeId)));
    }

    public void nodeRemoved(String sourceId, long timeId, String nodeId)
    {
        removeNode((NSNode)nodes.get(nodeId));
    }

    public void graphCleared(String sourceId, long timeId)
    {
        clearGraph();
    }

    protected static double objectToDouble(Object o)
    {
        if(o != null)
        {
            if(o instanceof Number)
                return ((Number)o).doubleValue();
            if(o instanceof String)
                try
                {
                    return Double.parseDouble((String)o);
                }
                catch(NumberFormatException e) { }
        }
        return (0.0D / 0.0D);
    }

    protected void changeCost(NSArc arc, BigMNumber newCost)
    {
        if(arc.cost.compareTo(newCost) == 0)
            return;
        objectiveValue.plusTimes(-arc.flow, arc.cost);
        arc.cost.set(newCost);
        objectiveValue.plusTimes(arc.flow, arc.cost);
        if(arc.status == ArcStatus.BASIC)
        {
            NSNode subtreeRoot = arc.source.arcToParent != arc ? arc.target : arc.source;
            subtreeRoot.computePotential();
            for(NSNode node = subtreeRoot.thread; node.depth > subtreeRoot.depth; node = node.thread)
                node.computePotential();

            solutionStatus = SolutionStatus.UNDEFINED;
        } else
        {
            arc.computeReducedCost(work1);
            if(work1.isNegative())
                solutionStatus = SolutionStatus.UNDEFINED;
        }
    }

    protected void changeSupply(NSNode node, int newSupply)
    {
        if(node.supply == newSupply)
            return;
        NSArc artificial = node.artificialArc;
        if(artificial.status == ArcStatus.NONBASIC_LOWER)
        {
            enteringArc = artificial;
            selectLeavingArc();
            if(cycleFlowChange.isInfinite())
            {
                artificial.switchDirection();
                selectLeavingArc();
            }
            fromSink = true;
            pivot();
        }
        objectiveValue.plusTimes(-artificial.flow, artificial.cost);
        int delta = newSupply - node.supply;
        node.supply = newSupply;
        root.supply -= delta;
        if(node == artificial.source)
            artificial.flow += delta;
        else
            artificial.flow -= delta;
        if(artificial.flow < 0)
            artificial.switchDirection();
        objectiveValue.plusTimes(artificial.flow, artificial.cost);
        solutionStatus = SolutionStatus.UNDEFINED;
        if(animationDelay > 0L)
            artificial.setUIClass();
    }

    protected void changeCapacity(NSArc arc, int newCapacity)
    {
        if(arc.capacity == newCapacity)
            return;
        if(arc.status == ArcStatus.NONBASIC_LOWER)
        {
            arc.capacity = newCapacity;
            return;
        }
        if(arc.status == ArcStatus.NONBASIC_UPPER)
        {
            enteringArc = arc;
            selectLeavingArc();
            fromSink = true;
            pivot();
            solutionStatus = SolutionStatus.UNDEFINED;
        }
        if(newCapacity == -1 || arc.flow <= newCapacity)
        {
            arc.capacity = newCapacity;
            return;
        }
        int delta = arc.flow - newCapacity;
        arc.flow = arc.capacity = newCapacity;
        objectiveValue.plusTimes(-delta, arc.cost);
        arc.source.supply -= delta;
        arc.target.supply += delta;
        if(animationDelay > 0L)
            arc.setUIClass();
        changeSupply(arc.source, arc.source.supply + delta);
        changeSupply(arc.target, arc.target.supply - delta);
    }

    protected void addArc(NSArc arc)
    {
        arc.flow = 0;
        arc.status = ArcStatus.NONBASIC_LOWER;
        arcs.put(arc.id, arc);
        nonBasicArcs.add(arc);
        arc.computeReducedCost(work1);
        if(work1.isNegative())
            solutionStatus = SolutionStatus.UNDEFINED;
        if(animationDelay > 0L)
            arc.setUIClass();
    }

    protected void removeArc(NSArc arc)
    {
        changeCapacity(arc, 0);
        if(arc.status == ArcStatus.BASIC)
        {
            NSNode node = arc.source.arcToParent != arc ? arc.target : arc.source;
            enteringArc = node.artificialArc;
            if(enteringArc.source == root)
                enteringArc.switchDirection();
            selectLeavingArc();
            fromSink = true;
            pivot();
            solutionStatus = SolutionStatus.UNDEFINED;
        }
        arcs.remove(arc.id);
        nonBasicArcs.remove(arc);
    }

    protected void addNode(NSNode node)
    {
        nodes.put(node.id, node);
        node.createArtificialArc();
        solutionStatus = SolutionStatus.UNDEFINED;
    }

    protected void removeNode(NSNode node)
    {
        node.previousInThread().thread = node.thread;
        NSArc artificial = node.arcToParent;
        objectiveValue.plusTimes(-artificial.flow, artificial.cost);
        root.supply += node.supply;
        nodes.remove(node.id);
        solutionStatus = SolutionStatus.UNDEFINED;
    }

    protected void clearGraph()
    {
        nodes.clear();
        arcs.clear();
        nonBasicArcs.clear();
        root.thread = root;
        root.supply = 0;
        objectiveValue.set(0L);
        solutionStatus = SolutionStatus.OPTIMAL;
    }

    public void printBFS(PrintStream ps)
    {
        ps.println("=== Nodes ===");
        ps.printf("%20s%10s%10s%20s%20s%10s%n", new Object[] {
            "id", "supply", "potential", "parent", "thread", "depth"
        });
        ps.printf("%20s%10d%10s%20s%20s%10d%n", new Object[] {
            root.id, Integer.valueOf(root.supply), root.potential, "-", root.thread.id, Integer.valueOf(root.depth)
        });
        NSNode node;
        for(Iterator i$ = nodes.values().iterator(); i$.hasNext(); ps.printf("%20s%10d%10s%20s%20s%10d%n", new Object[] {
    node.id, Integer.valueOf(node.supply), node.potential, node.parent.id, node.thread.id, Integer.valueOf(node.depth)
}))
            node = (NSNode)i$.next();

        ps.println();
        ps.println("=== Arcs ===");
        ps.printf("%20s%10s%10s%10s%10s%20s%n", new Object[] {
            "id", "capacity", "cost", "flow", "r. cost", "status"
        });
        NSArc a;
        for(Iterator i$ = arcs.values().iterator(); i$.hasNext(); ps.printf("%20s%10s%10s%10s%10s%20s%n", new Object[] {
    a.id, a.capacity != -1 ? Integer.valueOf(a.capacity) : "Inf", a.cost, Integer.valueOf(a.flow), work1, a.status
}))
        {
            a = (NSArc)i$.next();
            a.computeReducedCost(work1);
        }

        NSArc a;
        for(Iterator i$ = nodes.values().iterator(); i$.hasNext(); ps.printf("%20s%10s%10s%10s%10s%20s%n", new Object[] {
    a.id, a.capacity != -1 ? Integer.valueOf(a.capacity) : "Inf", a.cost, Integer.valueOf(a.flow), work1, a.status
}))
        {
            NSNode node = (NSNode)i$.next();
            a = node.artificialArc;
            a.computeReducedCost(work1);
        }

        ps.println();
        ps.printf("=== Objective value %s. Solution status %s ===%n%n", new Object[] {
            objectiveValue, solutionStatus
        });
    }

    public static final String PREFIX = "__NS_";
    protected static final int INFINITE_CAPACITY = -1;
    protected String supplyName;
    protected String capacityName;
    protected String costName;
    protected PricingStrategy pricingStrategy;
    protected Graph graph;
    protected Map nodes;
    protected Map arcs;
    protected Set nonBasicArcs;
    protected NSNode root;
    protected BigMNumber objectiveValue;
    protected SolutionStatus solutionStatus;
    protected NSArc enteringArc;
    protected NSNode join;
    protected NSNode first;
    protected NSNode second;
    protected NSNode oldSubtreeRoot;
    protected NSNode newSubtreeRoot;
    protected BigMNumber cycleFlowChange;
    protected NSArc leavingArc;
    protected BigMNumber work1;
    protected BigMNumber work2;
    protected long animationDelay;
    protected boolean fromSink;
    protected int logFreq;
    protected PrintStream log;
}
