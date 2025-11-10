// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExceptionFinder.java

package soot.dava.toolkits.base.finders;

import java.util.*;
import soot.*;
import soot.dava.*;
import soot.dava.internal.SET.SETNode;
import soot.dava.internal.SET.SETTryNode;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.internal.asg.AugmentedStmtGraph;
import soot.jimple.GotoStmt;
import soot.jimple.Stmt;
import soot.util.Chain;
import soot.util.IterableSet;

// Referenced classes of package soot.dava.toolkits.base.finders:
//            ExceptionNode, FactFinder

public class ExceptionFinder
    implements FactFinder
{

    public ExceptionFinder(soot.Singletons.Global g)
    {
    }

    public static ExceptionFinder v()
    {
        return G.v().soot_dava_toolkits_base_finders_ExceptionFinder();
    }

    public void find(DavaBody body, AugmentedStmtGraph asg, SETNode SET)
        throws RetriggerAnalysisException
    {
        Dava.v().log("ExceptionFinder::find()");
        IterableSet synchronizedBlockFacts = body.get_SynchronizedBlockFacts();
        for(Iterator iterator = body.get_ExceptionFacts().iterator(); iterator.hasNext();)
        {
            ExceptionNode en = (ExceptionNode)iterator.next();
            if(!synchronizedBlockFacts.contains(en))
            {
                IterableSet fullBody = new IterableSet();
                IterableSet is;
                for(Iterator iterator1 = en.get_CatchList().iterator(); iterator1.hasNext(); fullBody.addAll(is))
                    is = (IterableSet)iterator1.next();

                fullBody.addAll(en.get_TryBody());
                if(!SET.nest(new SETTryNode(fullBody, en, asg, body)))
                    throw new RetriggerAnalysisException();
            }
        }

    }

    public void preprocess(DavaBody body, AugmentedStmtGraph asg)
    {
        Dava.v().log("ExceptionFinder::preprocess()");
        IterableSet enlist = new IterableSet();
        Trap trap;
        IterableSet tryBody;
        for(Iterator iterator = body.getTraps().iterator(); iterator.hasNext(); enlist.add(new ExceptionNode(tryBody, trap.getException(), asg.get_AugStmt((Stmt)trap.getHandlerUnit()))))
        {
            trap = (Trap)iterator.next();
            tryBody = new IterableSet();
            Iterator it = body.getUnits().iterator(trap.getBeginUnit());
            Unit u = (Unit)it.next();
            for(Unit e = trap.getEndUnit(); u != e; u = (Unit)it.next())
                tryBody.add(asg.get_AugStmt((Stmt)u));

        }

        LinkedList reps = enlist.iterator();
        do
        {
            if(!reps.hasNext())
                break;
            ExceptionNode en = (ExceptionNode)reps.next();
            IterableSet try_body = en.get_TryBody();
            ArrayList toAdd = new ArrayList();
            for(Iterator iterator3 = try_body.iterator(); iterator3.hasNext();)
            {
                AugmentedStmt tras = (AugmentedStmt)iterator3.next();
                Iterator iterator4 = tras.cpreds.iterator();
                while(iterator4.hasNext()) 
                {
                    AugmentedStmt pas = (AugmentedStmt)iterator4.next();
                    if(!try_body.contains(pas) && (pas.get_Stmt() instanceof GotoStmt))
                    {
                        boolean add_it = true;
                        Iterator iterator7 = pas.cpreds.iterator();
                        do
                        {
                            if(!iterator7.hasNext())
                                break;
                            AugmentedStmt pred = (AugmentedStmt)iterator7.next();
                            add_it = try_body.contains(pred);
                        } while(add_it);
                        if(add_it)
                            toAdd.add(pas);
                    }
                }
            }

            en.add_TryStmts(toAdd);
        } while(true);
label0:
        do
        {
            ExceptionNode enode;
            for(reps = enlist.iterator(); reps.hasNext(); enode.refresh_CatchBody(this))
                enode = (ExceptionNode)reps.next();

            int size = enlist.size();
            ExceptionNode ena[] = new ExceptionNode[size];
            int i = 0;
            for(Iterator iterator1 = enlist.iterator(); iterator1.hasNext();)
            {
                ExceptionNode next = (ExceptionNode)iterator1.next();
                ena[i] = next;
                i++;
            }

label1:
            for(i = 0; i < size - 1; i++)
            {
                ExceptionNode eni = ena[i];
                int j = i + 1;
                do
                {
                    if(j >= size)
                        continue label1;
                    ExceptionNode enj = ena[j];
                    IterableSet eniTryBody = eni.get_TryBody();
                    IterableSet enjTryBody = enj.get_TryBody();
                    if(!eniTryBody.equals(enjTryBody) && eniTryBody.intersects(enjTryBody) && !eniTryBody.isSupersetOf(enj.get_Body()) && !enjTryBody.isSupersetOf(eni.get_Body()))
                    {
                        IterableSet newTryBody = eniTryBody.intersection(enjTryBody);
                        if(newTryBody.equals(enjTryBody))
                            eni.splitOff_ExceptionNode(newTryBody, asg, enlist);
                        else
                            enj.splitOff_ExceptionNode(newTryBody, asg, enlist);
                        continue label0;
                    }
                    j++;
                } while(true);
            }

            size = enlist.iterator();
            ExceptionNode en;
            LinkedList heads;
            IterableSet subTryBlock;
label2:
            do
            {
                if(!size.hasNext())
                    break label0;
                en = (ExceptionNode)size.next();
                IterableSet tryBody = en.get_TryBody();
                heads = new LinkedList();
                HashSet touchSet = tryBody.iterator();
label3:
                do
                {
                    if(!touchSet.hasNext())
                        break;
                    AugmentedStmt as = (AugmentedStmt)touchSet.next();
                    if(as.cpreds.isEmpty())
                    {
                        heads.add(as);
                        continue;
                    }
                    Iterator iterator5 = as.cpreds.iterator();
                    AugmentedStmt pred;
                    do
                    {
                        if(!iterator5.hasNext())
                            continue label3;
                        pred = (AugmentedStmt)iterator5.next();
                    } while(tryBody.contains(pred));
                    heads.add(as);
                } while(true);
                touchSet = new HashSet(heads);
                subTryBlock = new IterableSet();
                LinkedList worklist = new LinkedList();
                AugmentedStmt head = (AugmentedStmt)heads.removeFirst();
                worklist.add(head);
                do
                {
                    if(worklist.isEmpty())
                        continue label2;
                    AugmentedStmt as = (AugmentedStmt)worklist.removeFirst();
                    subTryBlock.add(as);
                    Iterator iterator8 = as.csuccs.iterator();
                    while(iterator8.hasNext()) 
                    {
                        AugmentedStmt sas = (AugmentedStmt)iterator8.next();
                        if(tryBody.contains(sas) && !touchSet.contains(sas))
                        {
                            touchSet.add(sas);
                            if(sas.get_Dominators().contains(head))
                                worklist.add(sas);
                            else
                                heads.addLast(sas);
                        }
                    }
                } while(true);
            } while(heads.isEmpty());
            en.splitOff_ExceptionNode(subTryBlock, asg, enlist);
        } while(true);
        size = new LinkedList();
        HashMap hCode2bucket = new HashMap();
        HashMap tryBody2exceptionNode = new HashMap();
        Iterator iterator2 = enlist.iterator();
        do
        {
            if(!iterator2.hasNext())
                break;
            ExceptionNode en = (ExceptionNode)iterator2.next();
            int hashCode = 0;
            IterableSet curTryBody = en.get_TryBody();
            for(Iterator iterator6 = curTryBody.iterator(); iterator6.hasNext();)
            {
                AugmentedStmt au = (AugmentedStmt)iterator6.next();
                hashCode ^= au.hashCode();
            }

            Integer I = new Integer(hashCode);
            LinkedList bucket = (LinkedList)hCode2bucket.get(I);
            if(bucket == null)
            {
                bucket = new LinkedList();
                hCode2bucket.put(I, bucket);
            }
            ExceptionNode repExceptionNode = null;
            Iterator iterator9 = bucket.iterator();
            do
            {
                if(!iterator9.hasNext())
                    break;
                IterableSet bucketTryBody = (IterableSet)iterator9.next();
                if(!curTryBody.equals(bucketTryBody))
                    continue;
                repExceptionNode = (ExceptionNode)tryBody2exceptionNode.get(bucketTryBody);
                break;
            } while(true);
            if(repExceptionNode == null)
            {
                tryBody2exceptionNode.put(curTryBody, en);
                bucket.add(curTryBody);
                size.add(en);
            } else
            {
                repExceptionNode.add_CatchBody(en);
            }
        } while(true);
        enlist.clear();
        enlist.addAll(size);
        IterableSet exceptionFacts = body.get_ExceptionFacts();
        exceptionFacts.clear();
        exceptionFacts.addAll(enlist);
    }

    public IterableSet get_CatchBody(AugmentedStmt handlerAugmentedStmt)
    {
        IterableSet catchBody = new IterableSet();
        catchBody.add(handlerAugmentedStmt);
        LinkedList catchQueue = new LinkedList(handlerAugmentedStmt.csuccs);
        do
        {
            if(catchQueue.isEmpty())
                break;
            AugmentedStmt as = (AugmentedStmt)catchQueue.removeFirst();
            if(!catchBody.contains(as) && as.get_Dominators().contains(handlerAugmentedStmt))
            {
                catchBody.add(as);
                catchQueue.addAll(as.csuccs);
            }
        } while(true);
        return catchBody;
    }
}
