// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LabeledBlockFinder.java

package soot.dava.toolkits.base.finders;

import java.util.*;
import soot.G;
import soot.Singletons;
import soot.dava.*;
import soot.dava.internal.SET.*;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.internal.asg.AugmentedStmtGraph;
import soot.util.IterableSet;

// Referenced classes of package soot.dava.toolkits.base.finders:
//            FactFinder

public class LabeledBlockFinder
    implements FactFinder
{

    public LabeledBlockFinder(soot.Singletons.Global g)
    {
    }

    public static LabeledBlockFinder v()
    {
        return G.v().soot_dava_toolkits_base_finders_LabeledBlockFinder();
    }

    public void find(DavaBody body, AugmentedStmtGraph asg, SETNode SET)
        throws RetriggerAnalysisException
    {
        Dava.v().log("LabeledBlockFinder::find()");
        for(Iterator bit = SET.get_Body().iterator(); bit.hasNext(); SET.find_SmallestSETNode((AugmentedStmt)bit.next()));
        SET.find_LabeledBlocks(this);
    }

    public void perform_ChildOrder(SETNode SETParent)
    {
        Iterator sbit;
        Dava.v().log("LabeledBlockFinder::perform_ChildOrder()");
        if(SETParent instanceof SETStatementSequenceNode)
            return;
        sbit = SETParent.get_SubBodies().iterator();
_L6:
        IterableSet body;
        IterableSet children;
        HashSet touchSet;
        IterableSet childOrdering;
        LinkedList worklist;
        SETNode startSETNode;
        Iterator bit;
        if(!sbit.hasNext())
            break; /* Loop/switch isn't completed */
        body = (IterableSet)sbit.next();
        children = (IterableSet)SETParent.get_Body2ChildChain().get(body);
        touchSet = new HashSet();
        childOrdering = new IterableSet();
        worklist = new LinkedList();
        List SETBasicBlocks = null;
        if(SETParent instanceof SETUnconditionalWhileNode)
        {
            for(startSETNode = ((SETUnconditionalWhileNode)SETParent).get_CharacterizingStmt().myNode; !children.contains(startSETNode); startSETNode = startSETNode.get_Parent());
            SETBasicBlocks = build_Connectivity(SETParent, body, startSETNode);
            worklist.add(SETBasicBlock.get_SETBasicBlock(startSETNode));
            break MISSING_BLOCK_LABEL_364;
        }
        if(!(SETParent instanceof SETTryNode))
            break MISSING_BLOCK_LABEL_301;
        startSETNode = null;
        bit = body.iterator();
_L2:
        AugmentedStmt as;
        Iterator pbit;
        if(!bit.hasNext())
            break MISSING_BLOCK_LABEL_240;
        as = (AugmentedStmt)bit.next();
        pbit = as.cpreds.iterator();
_L4:
        if(!pbit.hasNext()) goto _L2; else goto _L1
_L1:
        if(body.contains(pbit.next())) goto _L4; else goto _L3
_L3:
        startSETNode = as.myNode;
        if(startSETNode == null)
            startSETNode = ((SETTryNode)SETParent).get_EntryStmt().myNode;
        for(; !children.contains(startSETNode); startSETNode = startSETNode.get_Parent());
        List SETBasicBlocks = build_Connectivity(SETParent, body, startSETNode);
        worklist.add(SETBasicBlock.get_SETBasicBlock(startSETNode));
        break MISSING_BLOCK_LABEL_364;
        List SETBasicBlocks = build_Connectivity(SETParent, body, null);
        Iterator cit = children.iterator();
        do
        {
            if(!cit.hasNext())
                break;
            SETNode child = (SETNode)cit.next();
            if(child.get_Predecessors().isEmpty())
                worklist.add(SETBasicBlock.get_SETBasicBlock(child));
        } while(true);
        do
        {
            if(worklist.isEmpty())
                break;
            SETBasicBlock sbb = (SETBasicBlock)worklist.removeFirst();
            for(child = sbb.get_Body().iterator(); child.hasNext(); childOrdering.addLast(child.next()));
            touchSet.add(sbb);
            TreeSet sortedSuccessors = new TreeSet();
            Iterator sit = sbb.get_Successors().iterator();
label0:
            do
            {
                if(!sit.hasNext())
                    break;
                SETBasicBlock ssbb = (SETBasicBlock)sit.next();
                if(touchSet.contains(ssbb))
                    continue;
                for(Iterator psit = ssbb.get_Predecessors().iterator(); psit.hasNext();)
                    if(!touchSet.contains(psit.next()))
                        continue label0;

                sortedSuccessors.add(ssbb);
            } while(true);
            sit = sortedSuccessors.iterator();
            while(sit.hasNext()) 
                worklist.addFirst(sit.next());
        } while(true);
        int count = 0;
        for(Iterator it = childOrdering.iterator(); it.hasNext(); orderNumber.put((SETNode)it.next(), new Integer(count++)));
        children.clear();
        children.addAll(childOrdering);
        if(true) goto _L6; else goto _L5
_L5:
    }

    private List build_Connectivity(SETNode SETParent, IterableSet body, SETNode startSETNode)
    {
        Dava.v().log("LabeledBlockFinder::build_Connectivity()");
        IterableSet children = (IterableSet)SETParent.get_Body2ChildChain().get(body);
        for(Iterator it = body.iterator(); it.hasNext();)
        {
            AugmentedStmt as = (AugmentedStmt)it.next();
            Iterator sit = as.csuccs.iterator();
            while(sit.hasNext()) 
            {
                AugmentedStmt sas = (AugmentedStmt)sit.next();
                if(body.contains(sas))
                {
                    SETNode srcNode = as.myNode;
                    SETNode dstNode = sas.myNode;
                    for(; !children.contains(srcNode); srcNode = srcNode.get_Parent());
                    for(; !children.contains(dstNode); dstNode = dstNode.get_Parent());
                    if(srcNode != dstNode)
                    {
                        if(!srcNode.get_Successors().contains(dstNode))
                            srcNode.get_Successors().add(dstNode);
                        if(!dstNode.get_Predecessors().contains(srcNode))
                            dstNode.get_Predecessors().add(srcNode);
                    }
                }
            }
        }

        Dava.v().log("LabeledBlockFinder::build_Connectivity() - built connectivity");
        LinkedList basicBlockList = new LinkedList();
        Iterator cit = children.iterator();
        do
        {
            if(!cit.hasNext())
                break;
            SETNode child = (SETNode)cit.next();
            if(SETBasicBlock.get_SETBasicBlock(child) == null)
            {
                SETBasicBlock basicBlock = new SETBasicBlock();
                do
                {
                    if(child.get_Predecessors().size() != 1 || startSETNode != null && child == startSETNode)
                        break;
                    SETNode prev = (SETNode)child.get_Predecessors().getFirst();
                    if(SETBasicBlock.get_SETBasicBlock(prev) != null || prev.get_Successors().size() != 1)
                        break;
                    child = prev;
                } while(true);
                basicBlock.add(child);
                do
                {
                    if(child.get_Successors().size() != 1)
                        break;
                    child = (SETNode)child.get_Successors().getFirst();
                    if(SETBasicBlock.get_SETBasicBlock(child) != null || child.get_Predecessors().size() != 1)
                        break;
                    basicBlock.add(child);
                } while(true);
                basicBlockList.add(basicBlock);
            }
        } while(true);
        Dava.v().log("LabeledBlockFinder::build_Connectivity() - created basic blocks");
        for(Iterator bblit = basicBlockList.iterator(); bblit.hasNext();)
        {
            SETBasicBlock sbb = (SETBasicBlock)bblit.next();
            SETNode entryNode = sbb.get_EntryNode();
            Iterator pit = entryNode.get_Predecessors().iterator();
            while(pit.hasNext()) 
            {
                SETNode psn = (SETNode)pit.next();
                SETBasicBlock psbb = SETBasicBlock.get_SETBasicBlock(psn);
                if(!sbb.get_Predecessors().contains(psbb))
                    sbb.get_Predecessors().add(psbb);
                if(!psbb.get_Successors().contains(sbb))
                    psbb.get_Successors().add(sbb);
            }
        }

        Dava.v().log("LabeledBlockFinder::build_Connectivity() - done");
        return basicBlockList;
    }

    public void find_LabeledBlocks(SETNode SETParent)
    {
        Dava.v().log("LabeledBlockFinder::find_LabeledBlocks()");
        for(Iterator sbit = SETParent.get_SubBodies().iterator(); sbit.hasNext();)
        {
            IterableSet curBody = (IterableSet)sbit.next();
            IterableSet children = (IterableSet)SETParent.get_Body2ChildChain().get(curBody);
            Iterator it = children.snapshotIterator();
            if(it.hasNext())
            {
                SETNode curNode = (SETNode)it.next();
                SETNode prevNode = null;
                while(it.hasNext()) 
                {
                    prevNode = curNode;
                    curNode = (SETNode)it.next();
                    AugmentedStmt entryStmt = curNode.get_EntryStmt();
                    SETNode minNode = null;
                    boolean build = false;
                    Iterator pit = entryStmt.cpreds.iterator();
                    do
                    {
                        if(!pit.hasNext())
                            break;
                        AugmentedStmt pas = (AugmentedStmt)pit.next();
                        if(curBody.contains(pas))
                        {
                            SETNode srcNode;
                            for(srcNode = pas.myNode; !children.contains(srcNode); srcNode = srcNode.get_Parent());
                            if(srcNode != curNode && srcNode != prevNode)
                            {
                                build = true;
                                if(minNode == null || ((Integer)orderNumber.get(srcNode)).intValue() < ((Integer)orderNumber.get(minNode)).intValue())
                                    minNode = srcNode;
                            }
                        }
                    } while(true);
                    if(build)
                    {
                        IterableSet labeledBlockBody = new IterableSet();
                        Iterator cit = children.iterator(minNode);
                        do
                        {
                            if(!cit.hasNext())
                                break;
                            SETNode child = (SETNode)cit.next();
                            if(child == curNode)
                                break;
                            labeledBlockBody.addAll(child.get_Body());
                        } while(true);
                        SETLabeledBlockNode slbn = new SETLabeledBlockNode(labeledBlockBody);
                        orderNumber.put(slbn, orderNumber.get(minNode));
                        cit = children.snapshotIterator(minNode);
                        do
                        {
                            if(!cit.hasNext())
                                break;
                            SETNode child = (SETNode)cit.next();
                            if(child == curNode)
                                break;
                            SETParent.remove_Child(child, children);
                            slbn.add_Child(child, (IterableSet)slbn.get_Body2ChildChain().get(slbn.get_SubBodies().get(0)));
                        } while(true);
                        SETParent.insert_ChildBefore(slbn, curNode, children);
                    }
                }
            }
        }

    }

    private final HashMap orderNumber = new HashMap();
}
