// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SwitchFinder.java

package soot.dava.toolkits.base.finders;

import java.util.*;
import soot.*;
import soot.dava.*;
import soot.dava.internal.SET.SETNode;
import soot.dava.internal.SET.SETSwitchNode;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.internal.asg.AugmentedStmtGraph;
import soot.jimple.*;
import soot.util.IterableSet;

// Referenced classes of package soot.dava.toolkits.base.finders:
//            SwitchNode, SwitchNodeGraph, ExceptionNode, IndexComparator, 
//            FactFinder

public class SwitchFinder
    implements FactFinder
{

    public SwitchFinder(soot.Singletons.Global g)
    {
    }

    public static SwitchFinder v()
    {
        return G.v().soot_dava_toolkits_base_finders_SwitchFinder();
    }

    public void find(DavaBody davaBody, AugmentedStmtGraph asg, SETNode SET)
        throws RetriggerAnalysisException
    {
        Dava.v().log("SwitchFinder::find()");
        String defaultStr = "default";
        Iterator asgit = asg.iterator();
label0:
        do
        {
            AugmentedStmt as;
            Value key;
            LinkedList switchNodeList;
            IterableSet body;
label1:
            {
                if(!asgit.hasNext())
                    break label0;
                as = (AugmentedStmt)asgit.next();
                Stmt s = as.get_Stmt();
                if(!(s instanceof TableSwitchStmt) && !(s instanceof LookupSwitchStmt))
                    continue;
                key = null;
                junkBody = new IterableSet();
                targetSet = new HashSet();
                targetList = new LinkedList();
                snTargetList = new LinkedList();
                tSuccList = new LinkedList();
                index2target = new HashMap();
                tSucc2indexSet = new HashMap();
                tSucc2target = new HashMap();
                tSucc2Body = new HashMap();
                if(s instanceof TableSwitchStmt)
                {
                    TableSwitchStmt tss = (TableSwitchStmt)s;
                    int target_count = (tss.getHighIndex() - tss.getLowIndex()) + 1;
                    for(int i = 0; i < target_count; i++)
                        build_Bindings(as, new Integer(i + tss.getLowIndex()), asg.get_AugStmt((Stmt)tss.getTarget(i)));

                    build_Bindings(as, "default", asg.get_AugStmt((Stmt)tss.getDefaultTarget()));
                    key = tss.getKey();
                } else
                if(s instanceof LookupSwitchStmt)
                {
                    LookupSwitchStmt lss = (LookupSwitchStmt)s;
                    int target_count = lss.getTargetCount();
                    for(int i = 0; i < target_count; i++)
                        build_Bindings(as, new Integer(lss.getLookupValue(i)), asg.get_AugStmt((Stmt)lss.getTarget(i)));

                    build_Bindings(as, "default", asg.get_AugStmt((Stmt)lss.getDefaultTarget()));
                    key = lss.getKey();
                }
                AugmentedStmt tSucc;
                AugmentedStmt target;
                for(Iterator tsit = tSuccList.iterator(); tsit.hasNext(); snTargetList.addLast(new SwitchNode(target, (TreeSet)tSucc2indexSet.get(tSucc), (IterableSet)tSucc2Body.get(tSucc))))
                {
                    tSucc = (AugmentedStmt)tsit.next();
                    target = (AugmentedStmt)tSucc2target.get(tSucc);
                }

                TreeSet targetHeads = new TreeSet();
                TreeSet killBodies = new TreeSet();
                asg.calculate_Reachability(targetList, targetSet, as);
                SwitchNodeGraph sng = new SwitchNodeGraph(snTargetList);
                killBodies.addAll(snTargetList);
                snTargetList = new LinkedList();
                LinkedList worklist = new LinkedList();
                worklist.addAll(sng.getHeads());
                do
                {
                    if(worklist.isEmpty())
                        break;
                    SwitchNode sn = (SwitchNode)worklist.removeFirst();
                    snTargetList.addLast(sn);
                    killBodies.remove(sn);
                    SwitchNode champ = null;
                    Iterator sit = sn.get_Succs().iterator();
                    do
                    {
                        if(!sit.hasNext())
                            break;
                        SwitchNode ssn = (SwitchNode)sit.next();
                        if(champ == null || champ.get_Score() < ssn.get_Score())
                            champ = ssn;
                    } while(true);
                    if(champ != null && champ.get_Score() > 0)
                        worklist.addLast(champ);
                } while(true);
                SwitchNode sn;
                IterableSet snBody;
                for(Iterator kit = killBodies.iterator(); kit.hasNext(); snBody.add(sn.get_AugStmt()))
                {
                    sn = (SwitchNode)kit.next();
                    snBody = sn.get_Body();
                    snBody.clear();
                }

                sng = new SwitchNodeGraph(snTargetList);
                targetHeads.addAll(sng.getHeads());
                switchNodeList = new LinkedList();
                do
                {
                    if(targetHeads.isEmpty() && killBodies.isEmpty())
                        break;
                    if(targetHeads.isEmpty() || !targetHeads.isEmpty() && !killBodies.isEmpty() && ((SwitchNode)targetHeads.first()).compareTo(killBodies.first()) > 0)
                    {
                        SwitchNode nextNode = (SwitchNode)killBodies.first();
                        killBodies.remove(nextNode);
                        switchNodeList.addLast(nextNode);
                    } else
                    {
                        SwitchNode nextNode = (SwitchNode)targetHeads.first();
                        targetHeads.remove(nextNode);
                        do
                        {
                            switchNodeList.addLast(nextNode);
                            if(nextNode.get_Succs().isEmpty())
                                break;
                            nextNode = (SwitchNode)nextNode.get_Succs().get(0);
                        } while(true);
                    }
                } while(true);
                body = new IterableSet();
                body.add(as);
                Iterator iterator = switchNodeList.iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    SwitchNode sn = (SwitchNode)iterator.next();
                    body.addAll(sn.get_Body());
                    if(sn.get_IndexSet().contains("default"))
                    {
                        sn.get_IndexSet().clear();
                        sn.get_IndexSet().add("default");
                    }
                } while(true);
                body.addAll(junkBody);
                iterator = davaBody.get_ExceptionFacts().iterator();
                do
                {
                    IterableSet tryBody;
                    do
                    {
                        if(!iterator.hasNext())
                            break label1;
                        ExceptionNode en = (ExceptionNode)iterator.next();
                        tryBody = en.get_TryBody();
                    } while(!tryBody.contains(as));
                    Iterator fbit = body.snapshotIterator();
label2:
                    do
                    {
                        if(!fbit.hasNext())
                            break;
                        AugmentedStmt fbas = (AugmentedStmt)fbit.next();
                        if(tryBody.contains(fbas))
                            continue;
                        body.remove(fbas);
                        Iterator iterator1 = switchNodeList.iterator();
                        IterableSet switchBody;
                        do
                        {
                            if(!iterator1.hasNext())
                                continue label2;
                            SwitchNode sn = (SwitchNode)iterator1.next();
                            switchBody = sn.get_Body();
                        } while(!switchBody.contains(fbas));
                        switchBody.remove(fbas);
                    } while(true);
                } while(true);
            }
            SET.nest(new SETSwitchNode(as, key, body, switchNodeList, junkBody));
        } while(true);
    }

    private IterableSet find_SubBody(AugmentedStmt switchAS, AugmentedStmt branchS)
    {
        IterableSet subBody = new IterableSet();
        LinkedList worklist = new LinkedList();
        subBody.add(branchS);
        branchS = (AugmentedStmt)branchS.bsuccs.get(0);
        if(branchS.get_Dominators().contains(switchAS))
        {
            worklist.addLast(branchS);
            subBody.add(branchS);
        }
        while(!worklist.isEmpty()) 
        {
            AugmentedStmt as = (AugmentedStmt)worklist.removeFirst();
            Iterator sit = as.csuccs.iterator();
            while(sit.hasNext()) 
            {
                AugmentedStmt sas = (AugmentedStmt)sit.next();
                if(!subBody.contains(sas) && sas.get_Dominators().contains(branchS))
                {
                    worklist.addLast(sas);
                    subBody.add(sas);
                }
            }
        }
        return subBody;
    }

    private void build_Bindings(AugmentedStmt swAs, Object index, AugmentedStmt target)
    {
        AugmentedStmt tSucc = (AugmentedStmt)target.bsuccs.get(0);
        if(targetSet.add(tSucc))
            targetList.addLast(tSucc);
        index2target.put(index, target);
        TreeSet indices = null;
        if((indices = (TreeSet)tSucc2indexSet.get(tSucc)) == null)
        {
            indices = new TreeSet(new IndexComparator());
            tSucc2indexSet.put(tSucc, indices);
            tSucc2target.put(tSucc, target);
            tSucc2Body.put(tSucc, find_SubBody(swAs, target));
            tSuccList.add(tSucc);
        } else
        {
            junkBody.add(target);
            for(Iterator sit = target.bsuccs.iterator(); sit.hasNext(); ((AugmentedStmt)sit.next()).bpreds.remove(target));
            for(Iterator sit = target.csuccs.iterator(); sit.hasNext(); ((AugmentedStmt)sit.next()).cpreds.remove(target));
            target.bsuccs.clear();
            target.csuccs.clear();
        }
        indices.add(index);
    }

    private IterableSet junkBody;
    private HashSet targetSet;
    private LinkedList targetList;
    private LinkedList snTargetList;
    private LinkedList tSuccList;
    private HashMap index2target;
    private HashMap tSucc2indexSet;
    private HashMap tSucc2target;
    private HashMap tSucc2Body;
}
