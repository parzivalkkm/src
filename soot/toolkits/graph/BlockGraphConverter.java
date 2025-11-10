// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BlockGraphConverter.java

package soot.toolkits.graph;

import java.io.PrintStream;
import java.util.*;
import soot.*;

// Referenced classes of package soot.toolkits.graph:
//            DummyBlock, Block, CompleteBlockGraph, BlockGraph

public class BlockGraphConverter
{

    public BlockGraphConverter()
    {
    }

    public static void addStartStopNodesTo(BlockGraph graph)
    {
        List heads = graph.getHeads();
        int headCount = heads.size();
        if(headCount != 0 && (headCount != 1 || !(heads.get(0) instanceof DummyBlock)))
        {
            List blocks = graph.getBlocks();
            DummyBlock head = new DummyBlock(graph.getBody(), 0);
            head.makeHeadBlock(heads);
            graph.mHeads = Collections.singletonList(head);
            Block block;
            for(Iterator iterator = blocks.iterator(); iterator.hasNext(); block.setIndexInMethod(block.getIndexInMethod() + 1))
                block = (Block)iterator.next();

            List newBlocks = new ArrayList();
            newBlocks.add(head);
            newBlocks.addAll(blocks);
            graph.mBlocks = newBlocks;
        }
        List tails = graph.getTails();
        int tailCount = tails.size();
        if(tailCount != 0 && (tailCount != 1 || !(tails.get(0) instanceof DummyBlock)))
        {
            List blocks = graph.getBlocks();
            DummyBlock tail = new DummyBlock(graph.getBody(), blocks.size());
            tail.makeTailBlock(tails);
            graph.mTails = Collections.singletonList(tail);
            blocks.add(tail);
        }
    }

    public static void reverse(BlockGraph graph)
    {
        Block block;
        List succs;
        for(Iterator iterator = graph.getBlocks().iterator(); iterator.hasNext(); block.setPreds(succs))
        {
            block = (Block)iterator.next();
            succs = block.getSuccs();
            List preds = block.getPreds();
            block.setSuccs(preds);
        }

        List heads = graph.getHeads();
        List tails = graph.getTails();
        graph.mHeads = new ArrayList(tails);
        graph.mTails = new ArrayList(heads);
    }

    public static void main(String args[])
    {
        Scene.v().loadClassAndSupport(args[0]);
        SootClass sc = Scene.v().getSootClass(args[0]);
        SootMethod sm = sc.getMethod(args[1]);
        soot.Body b = sm.retrieveActiveBody();
        CompleteBlockGraph cfg = new CompleteBlockGraph(b);
        System.out.println(cfg);
        addStartStopNodesTo(cfg);
        System.out.println(cfg);
        reverse(cfg);
        System.out.println(cfg);
    }
}
