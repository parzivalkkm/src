// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BlockGraph.java

package soot.toolkits.graph;

import java.util.*;
import soot.*;
import soot.jimple.NopStmt;
import soot.util.Chain;

// Referenced classes of package soot.toolkits.graph:
//            Block, DirectedBodyGraph, UnitGraph

public abstract class BlockGraph
    implements DirectedBodyGraph
{

    protected BlockGraph(UnitGraph unitGraph)
    {
        mBody = unitGraph.getBody();
        mUnits = mBody.getUnits();
        buildBlocks(computeLeaders(unitGraph), unitGraph);
    }

    protected Set computeLeaders(UnitGraph unitGraph)
    {
        Body body = unitGraph.getBody();
        if(body != mBody)
            throw new RuntimeException("BlockGraph.computeLeaders() called with a UnitGraph that doesn't match its mBody.");
        Set leaders = new HashSet();
        Trap trap;
        for(Iterator iterator1 = body.getTraps().iterator(); iterator1.hasNext(); leaders.add(trap.getHandlerUnit()))
            trap = (Trap)iterator1.next();

        Iterator iterator2 = body.getUnits().iterator();
        do
        {
            if(!iterator2.hasNext())
                break;
            Unit u = (Unit)iterator2.next();
            if(unitGraph.getPredsOf(u).size() != 1)
                leaders.add(u);
            List successors = unitGraph.getSuccsOf(u);
            if(successors.size() > 1 || u.branches())
            {
                Iterator iterator3 = successors.iterator();
                while(iterator3.hasNext()) 
                {
                    Unit next = (Unit)iterator3.next();
                    leaders.add(next);
                }
            }
        } while(true);
        return leaders;
    }

    protected Map buildBlocks(Set leaders, UnitGraph unitGraph)
    {
        ArrayList blockList = new ArrayList(leaders.size());
        ArrayList headList = new ArrayList();
        ArrayList tailList = new ArrayList();
        Map unitToBlock = new HashMap();
        Unit blockHead = null;
        int blockLength = 0;
        Iterator unitIt = mUnits.iterator();
        if(unitIt.hasNext())
        {
            blockHead = (Unit)unitIt.next();
            if(!leaders.contains(blockHead))
                throw new RuntimeException("BlockGraph: first unit not a leader!");
            blockLength++;
        }
        Unit blockTail = blockHead;
        int indexInMethod = 0;
        while(unitIt.hasNext()) 
        {
            Unit u = (Unit)unitIt.next();
            if(leaders.contains(u))
            {
                addBlock(blockHead, blockTail, indexInMethod, blockLength, blockList, unitToBlock);
                indexInMethod++;
                blockHead = u;
                blockLength = 0;
            }
            blockTail = u;
            blockLength++;
        }
        if(blockLength > 0)
            addBlock(blockHead, blockTail, indexInMethod, blockLength, blockList, unitToBlock);
        for(Iterator iterator1 = unitGraph.getHeads().iterator(); iterator1.hasNext();)
        {
            Unit headUnit = (Unit)iterator1.next();
            Block headBlock = (Block)unitToBlock.get(headUnit);
            if(headBlock.getHead() == headUnit)
                headList.add(headBlock);
            else
                throw new RuntimeException("BlockGraph(): head Unit is not the first unit in the corresponding Block!");
        }

        for(Iterator iterator2 = unitGraph.getTails().iterator(); iterator2.hasNext();)
        {
            Unit tailUnit = (Unit)iterator2.next();
            Block tailBlock = (Block)unitToBlock.get(tailUnit);
            if(tailBlock.getTail() == tailUnit)
                tailList.add(tailBlock);
            else
                throw new RuntimeException("BlockGraph(): tail Unit is not the last unit in the corresponding Block!");
        }

        Iterator blockIt = blockList.iterator();
        do
        {
            if(!blockIt.hasNext())
                break;
            Block block = (Block)blockIt.next();
            List predUnits = unitGraph.getPredsOf(block.getHead());
            if(predUnits.isEmpty())
            {
                block.setPreds(Collections.emptyList());
            } else
            {
                List predBlocks = new ArrayList(predUnits.size());
                Block predBlock;
                for(Iterator iterator3 = predUnits.iterator(); iterator3.hasNext(); predBlocks.add(predBlock))
                {
                    Unit predUnit = (Unit)iterator3.next();
                    if(!$assertionsDisabled && predUnit == null)
                        throw new AssertionError();
                    predBlock = (Block)unitToBlock.get(predUnit);
                    if(predBlock == null)
                        throw new RuntimeException((new StringBuilder()).append("BlockGraph(): block head predecessor (").append(predUnit).append(") mapped to null block!").toString());
                }

                block.setPreds(Collections.unmodifiableList(predBlocks));
                if(block.getHead() == mUnits.getFirst())
                    headList.add(block);
            }
            List succUnits = unitGraph.getSuccsOf(block.getTail());
            if(succUnits.isEmpty())
            {
                block.setSuccs(Collections.emptyList());
                if(!tailList.contains(block))
                    if(block.getPreds().isEmpty() && block.getHead() == block.getTail() && (block.getHead() instanceof NopStmt))
                        blockIt.remove();
                    else
                        throw new RuntimeException((new StringBuilder()).append("Block with no successors is not a tail!: ").append(block.toString()).toString());
            } else
            {
                List succBlocks = new ArrayList(succUnits.size());
                Block succBlock;
                for(Iterator iterator4 = succUnits.iterator(); iterator4.hasNext(); succBlocks.add(succBlock))
                {
                    Unit succUnit = (Unit)iterator4.next();
                    if(!$assertionsDisabled && succUnit == null)
                        throw new AssertionError();
                    succBlock = (Block)unitToBlock.get(succUnit);
                    if(succBlock == null)
                        throw new RuntimeException((new StringBuilder()).append("BlockGraph(): block tail successor (").append(succUnit).append(") mapped to null block!").toString());
                }

                block.setSuccs(Collections.unmodifiableList(succBlocks));
            }
        } while(true);
        blockList.trimToSize();
        mBlocks = Collections.unmodifiableList(blockList);
        headList.trimToSize();
        mHeads = headList.isEmpty() ? Collections.emptyList() : Collections.unmodifiableList(headList);
        tailList.trimToSize();
        mTails = tailList.isEmpty() ? Collections.emptyList() : Collections.unmodifiableList(tailList);
        return unitToBlock;
    }

    private void addBlock(Unit head, Unit tail, int index, int length, List blockList, Map unitToBlock)
    {
        Block block = new Block(head, tail, mBody, index, length, this);
        blockList.add(block);
        unitToBlock.put(tail, block);
        unitToBlock.put(head, block);
    }

    public Body getBody()
    {
        return mBody;
    }

    public List getBlocks()
    {
        return mBlocks;
    }

    public String toString()
    {
        StringBuilder buf = new StringBuilder();
        Block someBlock;
        for(Iterator iterator1 = mBlocks.iterator(); iterator1.hasNext(); buf.append(someBlock.toString()).append('\n'))
            someBlock = (Block)iterator1.next();

        return buf.toString();
    }

    public List getHeads()
    {
        return mHeads;
    }

    public List getTails()
    {
        return mTails;
    }

    public List getPredsOf(Block b)
    {
        return b.getPreds();
    }

    public List getSuccsOf(Block b)
    {
        return b.getSuccs();
    }

    public int size()
    {
        return mBlocks.size();
    }

    public Iterator iterator()
    {
        return mBlocks.iterator();
    }

    public volatile List getSuccsOf(Object obj)
    {
        return getSuccsOf((Block)obj);
    }

    public volatile List getPredsOf(Object obj)
    {
        return getPredsOf((Block)obj);
    }

    protected Body mBody;
    protected Chain mUnits;
    protected List mBlocks;
    protected List mHeads;
    protected List mTails;
    static final boolean $assertionsDisabled = !soot/toolkits/graph/BlockGraph.desiredAssertionStatus();

}
