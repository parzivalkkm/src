// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SequenceFinder.java

package soot.dava.toolkits.base.finders;

import java.util.*;
import soot.G;
import soot.Singletons;
import soot.dava.*;
import soot.dava.internal.SET.SETNode;
import soot.dava.internal.SET.SETStatementSequenceNode;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.internal.asg.AugmentedStmtGraph;
import soot.util.IterableSet;

// Referenced classes of package soot.dava.toolkits.base.finders:
//            FactFinder

public class SequenceFinder
    implements FactFinder
{

    public SequenceFinder(soot.Singletons.Global g)
    {
    }

    public static SequenceFinder v()
    {
        return G.v().soot_dava_toolkits_base_finders_SequenceFinder();
    }

    public void find(DavaBody body, AugmentedStmtGraph asg, SETNode SET)
        throws RetriggerAnalysisException
    {
        Dava.v().log("SequenceFinder::find()");
        SET.find_StatementSequences(this, body);
    }

    public void find_StatementSequences(SETNode SETParent, IterableSet body, HashSet childUnion, DavaBody davaBody)
    {
        Iterator bit = body.iterator();
        do
        {
            if(!bit.hasNext())
                break;
            AugmentedStmt as = (AugmentedStmt)bit.next();
            if(!childUnion.contains(as))
            {
                IterableSet sequenceBody = new IterableSet();
                do
                {
                    if(as.bpreds.size() != 1)
                        break;
                    AugmentedStmt pas = (AugmentedStmt)as.bpreds.get(0);
                    if(!body.contains(pas) || childUnion.contains(pas))
                        break;
                    as = pas;
                } while(true);
                do
                {
                    if(!body.contains(as) || childUnion.contains(as))
                        break;
                    childUnion.add(as);
                    sequenceBody.addLast(as);
                    if(!as.bsuccs.isEmpty())
                        as = (AugmentedStmt)as.bsuccs.get(0);
                } while(as.bpreds.size() == 1);
                SETParent.add_Child(new SETStatementSequenceNode(sequenceBody, davaBody), (IterableSet)SETParent.get_Body2ChildChain().get(body));
            }
        } while(true);
    }
}
