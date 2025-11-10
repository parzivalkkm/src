// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SETTryNode.java

package soot.dava.internal.SET;

import java.util.*;
import soot.dava.DavaBody;
import soot.dava.internal.AST.ASTNode;
import soot.dava.internal.AST.ASTTryNode;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.internal.asg.AugmentedStmtGraph;
import soot.dava.toolkits.base.finders.ExceptionFinder;
import soot.dava.toolkits.base.finders.ExceptionNode;
import soot.jimple.*;
import soot.util.IterableSet;

// Referenced classes of package soot.dava.internal.SET:
//            SETNode, SETControlFlowNode, SETUnconditionalWhileNode

public class SETTryNode extends SETNode
{

    public SETTryNode(IterableSet body, ExceptionNode en, AugmentedStmtGraph asg, DavaBody davaBody)
    {
        Iterator it;
        super(body);
        this.en = en;
        this.asg = asg;
        this.davaBody = davaBody;
        add_SubBody(en.get_TryBody());
        cb2clone = new HashMap();
        IterableSet clone;
        for(it = en.get_CatchList().iterator(); it.hasNext(); add_SubBody(clone))
        {
            IterableSet catchBody = (IterableSet)it.next();
            clone = (IterableSet)catchBody.clone();
            cb2clone.put(catchBody, clone);
        }

        entryStmt = null;
        it = body.iterator();
_L2:
        AugmentedStmt as;
        Iterator pit;
        if(!it.hasNext())
            break MISSING_BLOCK_LABEL_185;
        as = (AugmentedStmt)it.next();
        pit = as.cpreds.iterator();
_L4:
        if(!pit.hasNext()) goto _L2; else goto _L1
_L1:
        if(body.contains(pit.next())) goto _L4; else goto _L3
_L3:
        entryStmt = as;
    }

    public AugmentedStmt get_EntryStmt()
    {
        if(entryStmt != null)
            return entryStmt;
        else
            return (AugmentedStmt)en.get_TryBody().getFirst();
    }

    public IterableSet get_NaturalExits()
    {
        IterableSet c = new IterableSet();
        for(Iterator it = subBodies.iterator(); it.hasNext();)
        {
            Iterator eit = ((SETNode)((IterableSet)body2childChain.get(it.next())).getLast()).get_NaturalExits().iterator();
            while(eit.hasNext()) 
            {
                Object o = eit.next();
                if(!c.contains(o))
                    c.add(o);
            }
        }

        return c;
    }

    public ASTNode emit_AST()
    {
        LinkedList catchList = new LinkedList();
        HashMap exceptionMap = new HashMap();
        HashMap paramMap = new HashMap();
        Iterator it = en.get_CatchList().iterator();
label0:
        do
        {
            if(!it.hasNext())
                break;
            IterableSet originalCatchBody = (IterableSet)it.next();
            IterableSet catchBody = (IterableSet)cb2clone.get(originalCatchBody);
            List astBody = emit_ASTBody((IterableSet)body2childChain.get(catchBody));
            exceptionMap.put(astBody, en.get_Exception(originalCatchBody));
            catchList.addLast(astBody);
            Iterator bit = catchBody.iterator();
            soot.Value rightOp;
            soot.Value leftOp;
            do
            {
                Stmt s;
                do
                {
                    if(!bit.hasNext())
                        continue label0;
                    s = ((AugmentedStmt)bit.next()).get_Stmt();
                    if(s instanceof GotoStmt)
                        s = (Stmt)((GotoStmt)s).getTarget();
                } while(!(s instanceof IdentityStmt));
                IdentityStmt ids = (IdentityStmt)s;
                rightOp = ids.getRightOp();
                leftOp = ids.getLeftOp();
            } while(!(rightOp instanceof CaughtExceptionRef));
            paramMap.put(astBody, leftOp);
        } while(true);
        return new ASTTryNode(get_Label(), emit_ASTBody((IterableSet)body2childChain.get(en.get_TryBody())), catchList, exceptionMap, paramMap);
    }

    protected boolean resolve(SETNode parent)
    {
        Iterator sbit = parent.get_SubBodies().iterator();
        SETNode child;
        IterableSet childBody;
        IterableSet newTryBody;
label0:
        do
            if(sbit.hasNext())
            {
                IterableSet subBody = (IterableSet)sbit.next();
                if(!subBody.intersects(en.get_TryBody()))
                    continue;
                IterableSet childChain = (IterableSet)parent.get_Body2ChildChain().get(subBody);
                Iterator ccit = childChain.iterator();
                do
                {
                    if(!ccit.hasNext())
                        continue label0;
                    child = (SETNode)ccit.next();
                    childBody = child.get_Body();
                } while(!childBody.intersects(en.get_TryBody()) || childBody.isSubsetOf(en.get_TryBody()));
                break;
            } else
            {
                return true;
            }
        while(true);
        if(childBody.isSupersetOf(get_Body()))
            return true;
        newTryBody = childBody.intersection(en.get_TryBody());
        if(newTryBody.isStrictSubsetOf(en.get_TryBody()))
        {
            en.splitOff_ExceptionNode(newTryBody, asg, davaBody.get_ExceptionFacts());
            for(Iterator enlit = davaBody.get_ExceptionFacts().iterator(); enlit.hasNext(); ((ExceptionNode)enlit.next()).refresh_CatchBody(ExceptionFinder.v()));
            return false;
        }
        for(Iterator cit = en.get_CatchList().iterator(); cit.hasNext();)
        {
            Iterator bit = ((IterableSet)cb2clone.get(cit.next())).snapshotIterator();
            while(bit.hasNext()) 
            {
                AugmentedStmt as = (AugmentedStmt)bit.next();
                if(!childBody.contains(as))
                    remove_AugmentedStmt(as);
                else
                if((child instanceof SETControlFlowNode) && !(child instanceof SETUnconditionalWhileNode))
                {
                    SETControlFlowNode scfn = (SETControlFlowNode)child;
                    if(scfn.get_CharacterizingStmt() == as || as.cpreds.size() == 1 && (as.get_Stmt() instanceof GotoStmt) && scfn.get_CharacterizingStmt() == as.cpreds.get(0))
                        remove_AugmentedStmt(as);
                }
            }
        }

        return true;
    }

    private ExceptionNode en;
    private DavaBody davaBody;
    private AugmentedStmtGraph asg;
    private final HashMap cb2clone;
}
