// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CycleFinder.java

package soot.dava.toolkits.base.finders;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.dava.*;
import soot.dava.internal.SET.*;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.internal.asg.AugmentedStmtGraph;
import soot.dava.internal.javaRep.DIntConstant;
import soot.dava.toolkits.base.misc.ConditionFlipper;
import soot.grimp.internal.GAssignStmt;
import soot.grimp.internal.GTableSwitchStmt;
import soot.jimple.*;
import soot.jimple.internal.JGotoStmt;
import soot.toolkits.graph.StronglyConnectedComponentsFast;
import soot.util.IterableSet;
import soot.util.StationaryArrayList;

// Referenced classes of package soot.dava.toolkits.base.finders:
//            ExceptionNode, FactFinder

public class CycleFinder
    implements FactFinder
{

    public CycleFinder(soot.Singletons.Global g)
    {
    }

    public static CycleFinder v()
    {
        return G.v().soot_dava_toolkits_base_finders_CycleFinder();
    }

    public void find(DavaBody body, AugmentedStmtGraph asg, SETNode SET)
        throws RetriggerAnalysisException
    {
        AugmentedStmtGraph wasg;
        List component_list;
        Dava.v().log("CycleFinder::find()");
        wasg = (AugmentedStmtGraph)asg.clone();
        component_list = build_component_list(wasg);
_L9:
        IterableSet node_list;
        Iterator iterator;
        if(component_list.isEmpty())
            break; /* Loop/switch isn't completed */
        node_list = new IterableSet();
        iterator = component_list.iterator();
_L7:
        if(!iterator.hasNext()) goto _L2; else goto _L1
_L1:
        AugmentedStmt entry_point;
        AugmentedStmt characterizing_stmt;
        IterableSet cycle_body;
        Iterator iterator4;
        List cal = (List)iterator.next();
        node_list.clear();
        node_list.addAll(cal);
        IterableSet entry_points = get_EntryPoint(node_list);
        if(entry_points.size() > 1)
        {
            LinkedList asgEntryPoints = new LinkedList();
            AugmentedStmt au;
            for(Iterator iterator1 = entry_points.iterator(); iterator1.hasNext(); asgEntryPoints.addLast(asg.get_AugStmt(au.get_Stmt())))
                au = (AugmentedStmt)iterator1.next();

            IterableSet asgScc = new IterableSet();
            AugmentedStmt au;
            for(Iterator iterator2 = node_list.iterator(); iterator2.hasNext(); asgScc.addLast(asg.get_AugStmt(au.get_Stmt())))
                au = (AugmentedStmt)iterator2.next();

            fix_MultiEntryPoint(body, asg, asgEntryPoints, asgScc);
            throw new RetriggerAnalysisException();
        }
        AugmentedStmt succ_stmt = null;
        entry_point = (AugmentedStmt)entry_points.getFirst();
        characterizing_stmt = find_CharacterizingStmt(entry_point, node_list, wasg);
        if(characterizing_stmt != null)
        {
            Iterator iterator3 = characterizing_stmt.bsuccs.iterator();
            do
            {
                if(!iterator3.hasNext())
                    break;
                AugmentedStmt au = (AugmentedStmt)iterator3.next();
                succ_stmt = au;
            } while(node_list.contains(succ_stmt));
        }
        wasg.calculate_Reachability(succ_stmt, new HashSet(), entry_point);
        cycle_body = get_CycleBody(entry_point, succ_stmt, asg, wasg);
        if(characterizing_stmt == null)
            break MISSING_BLOCK_LABEL_457;
        iterator4 = body.get_ExceptionFacts().iterator();
_L4:
        IterableSet tryBody;
        Iterator iterator5;
        do
        {
            if(!iterator4.hasNext())
                break MISSING_BLOCK_LABEL_457;
            ExceptionNode en = (ExceptionNode)iterator4.next();
            tryBody = en.get_TryBody();
        } while(!tryBody.contains(asg.get_AugStmt(characterizing_stmt.get_Stmt())));
        iterator5 = cycle_body.iterator();
_L6:
        if(!iterator5.hasNext()) goto _L4; else goto _L3
_L3:
        AugmentedStmt cbas = (AugmentedStmt)iterator5.next();
        if(tryBody.contains(cbas)) goto _L6; else goto _L5
_L5:
        characterizing_stmt = null;
        SETCycleNode newNode;
        if(characterizing_stmt == null)
        {
            wasg.remove_AugmentedStmt(entry_point);
            newNode = new SETUnconditionalWhileNode(cycle_body);
            continue; /* Loop/switch isn't completed */
        }
        body.consume_Condition(asg.get_AugStmt(characterizing_stmt.get_Stmt()));
        wasg.remove_AugmentedStmt(characterizing_stmt);
        IfStmt condition = (IfStmt)characterizing_stmt.get_Stmt();
        if(!cycle_body.contains(asg.get_AugStmt(condition.getTarget())))
            condition.setCondition(ConditionFlipper.flip((ConditionExpr)condition.getCondition()));
        if(characterizing_stmt == entry_point)
            newNode = new SETWhileNode(asg.get_AugStmt(characterizing_stmt.get_Stmt()), cycle_body);
        else
            newNode = new SETDoWhileNode(asg.get_AugStmt(characterizing_stmt.get_Stmt()), asg.get_AugStmt(entry_point.get_Stmt()), cycle_body);
        SET.nest(newNode);
          goto _L7
_L2:
        component_list = build_component_list(wasg);
        if(true) goto _L9; else goto _L8
_L8:
    }

    private IterableSet get_EntryPoint(IterableSet nodeList)
    {
        IterableSet entryPoints = new IterableSet();
        Iterator iterator = nodeList.iterator();
label0:
        do
        {
            if(!iterator.hasNext())
                break;
            AugmentedStmt as = (AugmentedStmt)iterator.next();
            Iterator iterator1 = as.cpreds.iterator();
            AugmentedStmt po;
            do
            {
                if(!iterator1.hasNext())
                    continue label0;
                po = (AugmentedStmt)iterator1.next();
            } while(nodeList.contains(po));
            entryPoints.add(as);
        } while(true);
        return entryPoints;
    }

    private List build_component_list(AugmentedStmtGraph asg)
    {
        List c_list = new LinkedList();
        Iterator iterator = (new StronglyConnectedComponentsFast(asg)).getComponents().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            List wcomp = (List)iterator.next();
            int size = wcomp.size();
            if(size > 1)
                c_list.add(wcomp);
            else
            if(size == 1)
            {
                AugmentedStmt as = (AugmentedStmt)wcomp.get(0);
                if(as.cpreds.contains(as) && as.csuccs.contains(as))
                {
                    List currentComponent = new StationaryArrayList();
                    currentComponent.add(as);
                    c_list.add(currentComponent);
                }
            }
        } while(true);
        return c_list;
    }

    private AugmentedStmt find_CharacterizingStmt(AugmentedStmt entry_point, IterableSet sc_component, AugmentedStmtGraph asg)
    {
label0:
        {
            if(!(entry_point.get_Stmt() instanceof IfStmt))
                break label0;
            Iterator iterator = entry_point.bsuccs.iterator();
            AugmentedStmt au;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                au = (AugmentedStmt)iterator.next();
            } while(sc_component.contains(au));
            return entry_point;
        }
        IterableSet candidates = new IterableSet();
        HashMap candSuccMap = new HashMap();
        HashSet blockers = new HashSet();
        IterableSet max_Reach_Set = entry_point.bpreds.iterator();
label1:
        do
        {
            if(!max_Reach_Set.hasNext())
                break;
            AugmentedStmt pas = (AugmentedStmt)max_Reach_Set.next();
            Stmt pasStmt = pas.get_Stmt();
            if((pasStmt instanceof GotoStmt) && pas.bpreds.size() == 1)
                pas = (AugmentedStmt)pas.bpreds.get(0);
            if(!sc_component.contains(pas) || !(pasStmt instanceof IfStmt))
                continue;
            Iterator iterator1 = pas.bsuccs.iterator();
            AugmentedStmt spas;
            do
            {
                if(!iterator1.hasNext())
                    continue label1;
                spas = (AugmentedStmt)iterator1.next();
            } while(sc_component.contains(spas));
            candidates.add(pas);
            candSuccMap.put(pas, spas);
            blockers.add(spas);
        } while(true);
        if(candidates.isEmpty())
            return null;
        if(candidates.size() == 1)
            return (AugmentedStmt)candidates.getFirst();
        asg.calculate_Reachability(candidates, blockers, entry_point);
        max_Reach_Set = null;
        int reachSize = 0;
        HashSet touchSet = candidates.iterator();
        do
        {
            if(!touchSet.hasNext())
                break;
            AugmentedStmt as = (AugmentedStmt)touchSet.next();
            int current_reach_size = ((AugmentedStmt)candSuccMap.get(as)).get_Reachers().intersection(candidates).size();
            if(current_reach_size > reachSize)
            {
                max_Reach_Set = new IterableSet();
                reachSize = current_reach_size;
            }
            if(current_reach_size == reachSize)
                max_Reach_Set.add(as);
        } while(true);
        candidates = max_Reach_Set;
        if(candidates == null)
            throw new RuntimeException("Did not find a suitable candidate");
        if(candidates.size() == 1)
            return (AugmentedStmt)candidates.getFirst();
        touchSet = new HashSet();
        LinkedList worklist = new LinkedList();
        worklist.addLast(entry_point);
        touchSet.add(entry_point);
        while(!worklist.isEmpty()) 
        {
            Iterator iterator2 = ((AugmentedStmt)worklist.removeFirst()).csuccs.iterator();
            while(iterator2.hasNext()) 
            {
                AugmentedStmt so = (AugmentedStmt)iterator2.next();
                if(candidates.contains(so))
                    return so;
                if(sc_component.contains(so) && !touchSet.contains(so))
                {
                    worklist.addLast(so);
                    touchSet.add(so);
                }
            }
        }
        throw new RuntimeException("Somehow didn't find a condition for a do-while loop!");
    }

    private IterableSet get_CycleBody(AugmentedStmt entry_point, AugmentedStmt boundary_stmt, AugmentedStmtGraph asg, AugmentedStmtGraph wasg)
    {
        IterableSet cycle_body = new IterableSet();
        LinkedList worklist = new LinkedList();
        AugmentedStmt asg_ep = asg.get_AugStmt(entry_point.get_Stmt());
        worklist.add(entry_point);
        cycle_body.add(asg_ep);
        while(!worklist.isEmpty()) 
        {
            AugmentedStmt as = (AugmentedStmt)worklist.removeFirst();
            Iterator iterator = as.csuccs.iterator();
            while(iterator.hasNext()) 
            {
                AugmentedStmt wsas = (AugmentedStmt)iterator.next();
                AugmentedStmt sas = asg.get_AugStmt(wsas.get_Stmt());
                if(!cycle_body.contains(sas) && (!cycle_body.contains(sas) && sas.get_Dominators().contains(asg_ep)) && (boundary_stmt == null || !wsas.get_Reachers().contains(boundary_stmt) && wsas != boundary_stmt))
                {
                    worklist.add(wsas);
                    cycle_body.add(sas);
                }
            }
        }
        return cycle_body;
    }

    private void fix_MultiEntryPoint(DavaBody body, AugmentedStmtGraph asg, LinkedList entry_points, IterableSet scc)
    {
        AugmentedStmt naturalEntryPoint = get_NaturalEntryPoint(entry_points, scc);
        Local controlLocal = body.get_ControlLocal();
        TableSwitchStmt tss = new GTableSwitchStmt(controlLocal, 0, entry_points.size() - 2, Collections.nCopies(entry_points.size(), null), naturalEntryPoint.get_Stmt());
        AugmentedStmt dispatchStmt = new AugmentedStmt(tss);
        IterableSet predecessorSet = new IterableSet();
        IterableSet indirectionStmtSet = new IterableSet();
        IterableSet directionStmtSet = new IterableSet();
        int count = 0;
        for(Iterator iterator = entry_points.iterator(); iterator.hasNext();)
        {
            AugmentedStmt entryPoint = (AugmentedStmt)iterator.next();
            GotoStmt gotoStmt = new JGotoStmt(entryPoint.get_Stmt());
            AugmentedStmt indirectionStmt = new AugmentedStmt(gotoStmt);
            indirectionStmtSet.add(indirectionStmt);
            tss.setTarget(count++, gotoStmt);
            dispatchStmt.add_BSucc(indirectionStmt);
            indirectionStmt.add_BPred(dispatchStmt);
            indirectionStmt.add_BSucc(entryPoint);
            entryPoint.add_BPred(indirectionStmt);
            asg.add_AugmentedStmt(indirectionStmt);
            LinkedList toRemove = new LinkedList();
            Iterator iterator4 = entryPoint.cpreds.iterator();
            do
            {
                if(!iterator4.hasNext())
                    break;
                AugmentedStmt pas = (AugmentedStmt)iterator4.next();
                if(pas != indirectionStmt && (entryPoint == naturalEntryPoint || !scc.contains(pas)))
                {
                    if(!scc.contains(pas))
                        predecessorSet.add(pas);
                    AssignStmt asnStmt = new GAssignStmt(controlLocal, DIntConstant.v(count, null));
                    AugmentedStmt directionStmt = new AugmentedStmt(asnStmt);
                    directionStmtSet.add(directionStmt);
                    patch_Stmt(pas.get_Stmt(), entryPoint.get_Stmt(), asnStmt);
                    toRemove.addLast(pas);
                    pas.csuccs.remove(entryPoint);
                    pas.csuccs.add(directionStmt);
                    if(pas.bsuccs.contains(entryPoint))
                    {
                        pas.bsuccs.remove(entryPoint);
                        pas.bsuccs.add(directionStmt);
                    }
                    directionStmt.cpreds.add(pas);
                    if(pas.bsuccs.contains(directionStmt))
                        directionStmt.bpreds.add(pas);
                    directionStmt.add_BSucc(dispatchStmt);
                    dispatchStmt.add_BPred(directionStmt);
                    asg.add_AugmentedStmt(directionStmt);
                }
            } while(true);
            iterator4 = toRemove.iterator();
            while(iterator4.hasNext()) 
            {
                AugmentedStmt ras = (AugmentedStmt)iterator4.next();
                entryPoint.cpreds.remove(ras);
                if(entryPoint.bpreds.contains(ras))
                    entryPoint.bpreds.remove(ras);
            }
        }

        asg.add_AugmentedStmt(dispatchStmt);
        Iterator iterator1 = body.get_ExceptionFacts().iterator();
label0:
        do
        {
            if(!iterator1.hasNext())
                break;
            ExceptionNode en = (ExceptionNode)iterator1.next();
            IterableSet tryBody = en.get_TryBody();
            for(Iterator iterator2 = entry_points.iterator(); iterator2.hasNext();)
            {
                AugmentedStmt au = (AugmentedStmt)iterator2.next();
                if(!tryBody.contains(au))
                    continue label0;
            }

            en.add_TryStmts(indirectionStmtSet);
            en.add_TryStmt(dispatchStmt);
            for(Iterator iterator3 = predecessorSet.iterator(); iterator3.hasNext();)
            {
                AugmentedStmt au = (AugmentedStmt)iterator3.next();
                if(!tryBody.contains(au))
                    continue label0;
            }

            en.add_TryStmts(directionStmtSet);
        } while(true);
    }

    private AugmentedStmt get_NaturalEntryPoint(LinkedList entry_points, IterableSet scc)
    {
        AugmentedStmt best_candidate = null;
        int minScore = 0;
        Iterator iterator = entry_points.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            AugmentedStmt entryPoint = (AugmentedStmt)iterator.next();
            HashSet touchSet = new HashSet();
            HashSet backTargets = new HashSet();
            touchSet.add(entryPoint);
            DFS(entryPoint, touchSet, backTargets, scc);
            if(best_candidate == null || backTargets.size() < minScore)
            {
                minScore = touchSet.size();
                best_candidate = entryPoint;
            }
        } while(true);
        return best_candidate;
    }

    private void DFS(AugmentedStmt as, HashSet touchSet, HashSet backTargets, IterableSet scc)
    {
        Iterator iterator = as.csuccs.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            AugmentedStmt sas = (AugmentedStmt)iterator.next();
            if(scc.contains(sas))
                if(touchSet.contains(sas))
                {
                    if(!backTargets.contains(sas))
                        backTargets.add(sas);
                } else
                {
                    touchSet.add(sas);
                    DFS(sas, touchSet, backTargets, scc);
                    touchSet.remove(sas);
                }
        } while(true);
    }

    private void patch_Stmt(Stmt src, Stmt oldDst, Stmt newDst)
    {
        if(src instanceof GotoStmt)
        {
            ((GotoStmt)src).setTarget(newDst);
            return;
        }
        if(src instanceof IfStmt)
        {
            IfStmt ifs = (IfStmt)src;
            if(ifs.getTarget() == oldDst)
                ifs.setTarget(newDst);
            return;
        }
        if(src instanceof TableSwitchStmt)
        {
            TableSwitchStmt tss = (TableSwitchStmt)src;
            if(tss.getDefaultTarget() == oldDst)
            {
                tss.setDefaultTarget(newDst);
                return;
            }
            int i = tss.getLowIndex();
            for(int e = tss.getHighIndex(); i <= e; i++)
                if(tss.getTarget(i) == oldDst)
                {
                    tss.setTarget(i, newDst);
                    return;
                }

        }
        if(src instanceof LookupSwitchStmt)
        {
            LookupSwitchStmt lss = (LookupSwitchStmt)src;
            if(lss.getDefaultTarget() == oldDst)
            {
                lss.setDefaultTarget(newDst);
                return;
            }
            int i = 0;
            for(int e = lss.getTargetCount(); i < e; i++)
                if(lss.getTarget(i) == oldDst)
                {
                    lss.setTarget(i, newDst);
                    return;
                }

        }
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/dava/toolkits/base/finders/CycleFinder);

}
