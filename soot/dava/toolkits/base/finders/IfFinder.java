// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IfFinder.java

package soot.dava.toolkits.base.finders;

import java.util.*;
import soot.G;
import soot.Singletons;
import soot.dava.*;
import soot.dava.internal.SET.SETIfElseNode;
import soot.dava.internal.SET.SETNode;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.internal.asg.AugmentedStmtGraph;
import soot.jimple.IfStmt;
import soot.jimple.Stmt;
import soot.util.IterableSet;

// Referenced classes of package soot.dava.toolkits.base.finders:
//            ExceptionNode, FactFinder

public class IfFinder
    implements FactFinder
{

    public IfFinder(soot.Singletons.Global g)
    {
    }

    public static IfFinder v()
    {
        return G.v().soot_dava_toolkits_base_finders_IfFinder();
    }

    public void find(DavaBody body, AugmentedStmtGraph asg, SETNode SET)
        throws RetriggerAnalysisException
    {
        Dava.v().log("IfFinder::find()");
        Iterator asgit = asg.iterator();
        do
        {
            if(!asgit.hasNext())
                break;
            AugmentedStmt as = (AugmentedStmt)asgit.next();
            Stmt s = as.get_Stmt();
            if(!(s instanceof IfStmt))
                continue;
            IfStmt ifs = (IfStmt)s;
            if(body.get_ConsumedConditions().contains(as))
                continue;
            body.consume_Condition(as);
            AugmentedStmt succIf = asg.get_AugStmt(ifs.getTarget());
            AugmentedStmt succElse = (AugmentedStmt)as.bsuccs.get(0);
            if(succIf == succElse)
                succElse = (AugmentedStmt)as.bsuccs.get(1);
            asg.calculate_Reachability(succIf, succElse, as);
            asg.calculate_Reachability(succElse, succIf, as);
            IterableSet fullBody = new IterableSet();
            IterableSet ifBody = find_Body(succIf, succElse);
            IterableSet elseBody = find_Body(succElse, succIf);
            fullBody.add(as);
            fullBody.addAll(ifBody);
            fullBody.addAll(elseBody);
            for(Iterator enlit = body.get_ExceptionFacts().iterator(); enlit.hasNext();)
            {
                ExceptionNode en = (ExceptionNode)enlit.next();
                IterableSet tryBody = en.get_TryBody();
                if(tryBody.contains(as))
                {
                    Iterator fbit = fullBody.snapshotIterator();
                    while(fbit.hasNext()) 
                    {
                        AugmentedStmt fbas = (AugmentedStmt)fbit.next();
                        if(!tryBody.contains(fbas))
                        {
                            fullBody.remove(fbas);
                            if(ifBody.contains(fbas))
                                ifBody.remove(fbas);
                            if(elseBody.contains(fbas))
                                elseBody.remove(fbas);
                        }
                    }
                }
            }

            SET.nest(new SETIfElseNode(as, fullBody, ifBody, elseBody));
        } while(true);
    }

    private IterableSet find_Body(AugmentedStmt targetBranch, AugmentedStmt otherBranch)
    {
        IterableSet body = new IterableSet();
        if(targetBranch.get_Reachers().contains(otherBranch))
            return body;
        LinkedList worklist = new LinkedList();
        worklist.addLast(targetBranch);
        while(!worklist.isEmpty()) 
        {
            AugmentedStmt as = (AugmentedStmt)worklist.removeFirst();
            if(!body.contains(as))
            {
                body.add(as);
                Iterator sit = as.csuccs.iterator();
                while(sit.hasNext()) 
                {
                    AugmentedStmt sas = (AugmentedStmt)sit.next();
                    if(!sas.get_Reachers().contains(otherBranch) && sas.get_Dominators().contains(targetBranch))
                        worklist.addLast(sas);
                }
            }
        }
        return body;
    }
}
