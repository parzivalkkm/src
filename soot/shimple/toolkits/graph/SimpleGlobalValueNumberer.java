// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpleGlobalValueNumberer.java

package soot.shimple.toolkits.graph;

import java.io.PrintStream;
import java.util.*;
import soot.*;
import soot.shimple.Shimple;
import soot.toolkits.graph.BlockGraph;
import soot.toolkits.graph.CompleteBlockGraph;
import soot.util.Chain;

// Referenced classes of package soot.shimple.toolkits.graph:
//            ValueGraph, GlobalValueNumberer

public class SimpleGlobalValueNumberer
    implements GlobalValueNumberer
{
    protected class Partition extends ArrayList
    {

        protected int getPartitionNumber()
        {
            return partitionNumber;
        }

        protected int partitionNumber;
        final SimpleGlobalValueNumberer this$0;

        protected Partition()
        {
            this.this$0 = SimpleGlobalValueNumberer.this;
            super();
            partitionNumber = currentPartitionNumber++;
        }
    }


    public SimpleGlobalValueNumberer(BlockGraph cfg)
    {
        this.cfg = cfg;
        vg = new ValueGraph(cfg);
        partitions = new HashSet();
        nodeToPartition = new HashMap();
        currentPartitionNumber = 0;
        initPartition();
        iterPartition();
    }

    public static void main(String args[])
    {
        Scene.v().loadClassAndSupport(args[0]);
        SootClass sc = Scene.v().getSootClass(args[0]);
        SootMethod sm = sc.getMethod(args[1]);
        Body b = sm.retrieveActiveBody();
        soot.shimple.ShimpleBody sb = Shimple.v().newBody(b);
        CompleteBlockGraph cfg = new CompleteBlockGraph(sb);
        SimpleGlobalValueNumberer sgvn = new SimpleGlobalValueNumberer(cfg);
        System.out.println(sgvn);
    }

    public int getGlobalValueNumber(Local local)
    {
        ValueGraph.Node node = vg.getNode(local);
        return ((Partition)nodeToPartition.get(node)).getPartitionNumber();
    }

    public boolean areEqual(Local local1, Local local2)
    {
        ValueGraph.Node node1 = vg.getNode(local1);
        ValueGraph.Node node2 = vg.getNode(local2);
        return nodeToPartition.get(node1) == nodeToPartition.get(node2);
    }

    protected void initPartition()
    {
        Map labelToPartition = new HashMap();
        ValueGraph.Node node;
        Partition partition;
        for(Iterator topNodesIt = vg.getTopNodes().iterator(); topNodesIt.hasNext(); nodeToPartition.put(node, partition))
        {
            node = (ValueGraph.Node)topNodesIt.next();
            String label = node.getLabel();
            partition = (Partition)labelToPartition.get(label);
            if(partition == null)
            {
                partition = new Partition();
                partitions.add(partition);
                labelToPartition.put(label, partition);
            }
            partition.add(node);
        }

    }

    protected void iterPartition()
    {
        newPartitions = new ArrayList();
        Partition partition;
        for(Iterator partitionsIt = partitions.iterator(); partitionsIt.hasNext(); processPartition(partition))
            partition = (Partition)partitionsIt.next();

        partitions.addAll(newPartitions);
    }

    protected void processPartition(Partition partition)
    {
        int size = partition.size();
        if(size == 0)
            return;
        ValueGraph.Node firstNode = (ValueGraph.Node)partition.get(0);
        Partition newPartition = new Partition();
        boolean processNewPartition = false;
        for(int i = 1; i < size; i++)
        {
            ValueGraph.Node node = (ValueGraph.Node)partition.get(i);
            if(!childrenAreInSamePartition(firstNode, node))
            {
                partition.remove(i);
                size--;
                newPartition.add(node);
                newPartitions.add(newPartition);
                nodeToPartition.put(node, newPartition);
                processNewPartition = true;
            }
        }

        if(processNewPartition)
            processPartition(newPartition);
    }

    protected boolean childrenAreInSamePartition(ValueGraph.Node node1, ValueGraph.Node node2)
    {
        boolean ordered = node1.isOrdered();
        if(ordered != node2.isOrdered())
            throw new RuntimeException("Assertion failed.");
        List children1 = node1.getChildren();
        List children2 = node2.getChildren();
        int numberOfChildren = children1.size();
        if(children2.size() != numberOfChildren)
            return false;
        if(ordered)
        {
            for(int i = 0; i < numberOfChildren; i++)
            {
                ValueGraph.Node child1 = (ValueGraph.Node)children1.get(i);
                ValueGraph.Node child2 = (ValueGraph.Node)children2.get(i);
                if(nodeToPartition.get(child1) != nodeToPartition.get(child2))
                    return false;
            }

        } else
        {
label0:
            for(int i = 0; i < numberOfChildren; i++)
            {
                ValueGraph.Node child1 = (ValueGraph.Node)children1.get(i);
                int j = i;
                do
                {
                    if(j >= numberOfChildren)
                        continue label0;
                    ValueGraph.Node child2 = (ValueGraph.Node)children2.get(j);
                    if(nodeToPartition.get(child1) == nodeToPartition.get(child2))
                    {
                        if(j != i)
                        {
                            children2.remove(j);
                            children2.add(i, child2);
                        }
                        continue label0;
                    }
                    if(j + 1 == numberOfChildren)
                        return false;
                    j++;
                } while(true);
            }

        }
        return true;
    }

    public String toString()
    {
        StringBuffer tmp = new StringBuffer();
        Body b = cfg.getBody();
        Local local;
        for(Iterator localsIt = b.getLocals().iterator(); localsIt.hasNext(); tmp.append((new StringBuilder()).append(local).append("\t").append(getGlobalValueNumber(local)).append("\n").toString()))
            local = (Local)localsIt.next();

        return tmp.toString();
    }

    protected BlockGraph cfg;
    protected ValueGraph vg;
    protected Set partitions;
    protected Map nodeToPartition;
    protected int currentPartitionNumber;
    protected List newPartitions;
}
