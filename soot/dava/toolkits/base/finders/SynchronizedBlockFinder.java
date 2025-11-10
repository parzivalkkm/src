// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SynchronizedBlockFinder.java

package soot.dava.toolkits.base.finders;

import java.util.*;
import soot.*;
import soot.dava.*;
import soot.dava.internal.SET.SETNode;
import soot.dava.internal.SET.SETSynchronizedBlockNode;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.internal.asg.AugmentedStmtGraph;
import soot.jimple.*;
import soot.jimple.internal.JGotoStmt;
import soot.toolkits.graph.StronglyConnectedComponentsFast;
import soot.util.Chain;
import soot.util.IterableSet;

// Referenced classes of package soot.dava.toolkits.base.finders:
//            ExceptionNode, FactFinder

public class SynchronizedBlockFinder
    implements FactFinder
{

    public SynchronizedBlockFinder(soot.Singletons.Global g)
    {
    }

    public static SynchronizedBlockFinder v()
    {
        return G.v().soot_dava_toolkits_base_finders_SynchronizedBlockFinder();
    }

    public void find(DavaBody body, AugmentedStmtGraph asg, SETNode SET)
        throws RetriggerAnalysisException
    {
        davaBody = body;
        Dava.v().log("SynchronizedBlockFinder::find()");
        as2ml = new HashMap();
        IterableSet synchronizedBlockFacts = body.get_SynchronizedBlockFacts();
        synchronizedBlockFacts.clear();
        set_MonitorLevels(asg);
        Map as2synchSet = build_SynchSets();
        IterableSet usedMonitors = new IterableSet();
        AugmentedStmt previousStmt = null;
        AugmentedStmt as;
        for(Iterator asgit = asg.iterator(); asgit.hasNext(); previousStmt = as)
        {
            as = (AugmentedStmt)asgit.next();
            if(!(as.get_Stmt() instanceof EnterMonitorStmt))
                continue;
            IterableSet synchSet = (IterableSet)as2synchSet.get(as);
            if(synchSet == null)
                continue;
            IterableSet synchBody = get_BodyApproximation(as, synchSet);
            Value local = ((EnterMonitorStmt)as.get_Stmt()).getOp();
            Value copiedLocal = null;
            if(previousStmt != null)
            {
                Stmt previousS = previousStmt.get_Stmt();
                if(previousS instanceof DefinitionStmt)
                {
                    DefinitionStmt previousDef = (DefinitionStmt)previousS;
                    Value rightPrevious = previousDef.getRightOp();
                    if(rightPrevious.toString().compareTo(local.toString()) == 0)
                        copiedLocal = previousDef.getLeftOp();
                }
            }
            Integer level = (Integer)((Map)as2ml.get(as)).get(local);
            Iterator enit = body.get_ExceptionFacts().iterator();
            boolean done = false;
            IterableSet origSynchBody = synchBody;
            do
            {
                if(!enit.hasNext())
                    break;
                ExceptionNode en = (ExceptionNode)enit.next();
                synchBody = (IterableSet)origSynchBody.clone();
                if(!verify_CatchBody(en, synchBody, local, copiedLocal))
                    continue;
                if(SET.nest(new SETSynchronizedBlockNode(en, local)))
                {
                    done = true;
                    Iterator ssit = synchSet.iterator();
                    do
                    {
                        if(!ssit.hasNext())
                            break;
                        AugmentedStmt ssas = (AugmentedStmt)ssit.next();
                        Stmt sss = ssas.get_Stmt();
                        if(sss instanceof MonitorStmt)
                            if(((MonitorStmt)sss).getOp() == local && ((Integer)((Map)as2ml.get(ssas)).get(local)).equals(level) && !usedMonitors.contains(ssas))
                                usedMonitors.add(ssas);
                            else
                            if(((MonitorStmt)sss).getOp() == copiedLocal && !usedMonitors.contains(ssas))
                                usedMonitors.add(ssas);
                    } while(true);
                    synchronizedBlockFacts.add(en);
                }
                break;
            } while(true);
            if(!done)
                throw new RuntimeException((new StringBuilder()).append("Could not verify approximated Synchronized body!\nMethod:\n").append(body.getMethod()).append("Body:\n===============================================================\n").append(body.getUnits()).append("===============================================================\n").toString());
        }

        IterableSet monitorFacts = body.get_MonitorFacts();
        monitorFacts.clear();
        Iterator iterator = asg.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            AugmentedStmt as = (AugmentedStmt)iterator.next();
            if((as.get_Stmt() instanceof MonitorStmt) && !usedMonitors.contains(as))
                monitorFacts.add(as);
        } while(true);
    }

    private void find_VariableIncreasing(AugmentedStmtGraph asg, HashMap local2level_template, LinkedList viAugStmts, HashMap as2locals)
    {
        StronglyConnectedComponentsFast scc = new StronglyConnectedComponentsFast(asg);
        IterableSet viSeeds = new IterableSet();
        HashMap as2color = new HashMap();
        HashMap as2rml = new HashMap();
        for(Iterator asgit = asg.iterator(); asgit.hasNext(); as2rml.put(asgit.next(), local2level_template.clone()));
        IterableSet component;
        AugmentedStmt seedStmt;
        for(Iterator sccit = scc.getTrueComponents().iterator(); sccit.hasNext(); DFS_Scc(seedStmt, component, as2rml, as2color, seedStmt, viSeeds))
        {
            List componentList = (List)sccit.next();
            component = new IterableSet();
            component.addAll(componentList);
            for(Iterator cit = component.iterator(); cit.hasNext(); as2color.put(cit.next(), WHITE));
            seedStmt = (AugmentedStmt)component.getFirst();
        }

        IterableSet worklist = new IterableSet();
        worklist.addAll(viSeeds);
        while(!worklist.isEmpty()) 
        {
            AugmentedStmt as = (AugmentedStmt)worklist.getFirst();
            worklist.removeFirst();
            HashMap local2level = (HashMap)as2rml.get(as);
            Iterator sit = as.csuccs.iterator();
            while(sit.hasNext()) 
            {
                AugmentedStmt sas = (AugmentedStmt)sit.next();
                HashMap slocal2level = (HashMap)as2rml.get(sas);
                Iterator mlsit = monitorLocalSet.iterator();
                while(mlsit.hasNext()) 
                {
                    Value local = (Value)mlsit.next();
                    if(local2level.get(local) == VARIABLE_INCR && slocal2level.get(local) != VARIABLE_INCR)
                    {
                        slocal2level.put(local, VARIABLE_INCR);
                        if(!worklist.contains(sas))
                            worklist.addLast(sas);
                    }
                }
            }
        }
        for(Iterator asgit = asg.iterator(); asgit.hasNext();)
        {
            AugmentedStmt as = (AugmentedStmt)asgit.next();
            HashMap local2level = (HashMap)as2rml.get(as);
            Iterator mlsit = monitorLocalSet.iterator();
            while(mlsit.hasNext()) 
            {
                Value local = (Value)mlsit.next();
                if(local2level.get(local) == VARIABLE_INCR)
                {
                    if(!viAugStmts.isEmpty())
                    {
                        if(viAugStmts.getLast() != as)
                            viAugStmts.addLast(as);
                    } else
                    {
                        viAugStmts.addLast(as);
                    }
                    LinkedList locals = null;
                    if((locals = (LinkedList)as2locals.get(as)) == null)
                    {
                        locals = new LinkedList();
                        as2locals.put(as, locals);
                    }
                    locals.addLast(local);
                }
            }
        }

    }

    private void DFS_Scc(AugmentedStmt as, IterableSet component, HashMap as2rml, HashMap as2color, AugmentedStmt seedStmt, IterableSet viSeeds)
    {
        as2color.put(as, GRAY);
        Stmt s = as.get_Stmt();
        HashMap local2level = (HashMap)as2rml.get(as);
        if(s instanceof MonitorStmt)
        {
            Value local = ((MonitorStmt)s).getOp();
            if(s instanceof EnterMonitorStmt)
                local2level.put(local, new Integer(((Integer)local2level.get(local)).intValue() + 1));
            else
                local2level.put(local, new Integer(((Integer)local2level.get(local)).intValue() - 1));
        }
        for(Iterator sit = as.csuccs.iterator(); sit.hasNext();)
        {
            AugmentedStmt sas = (AugmentedStmt)sit.next();
            if(component.contains(sas))
            {
                HashMap slocal2level = (HashMap)as2rml.get(sas);
                Integer scolor = (Integer)as2color.get(sas);
                if(scolor.equals(WHITE))
                {
                    Value local;
                    for(Iterator mlsit = monitorLocalSet.iterator(); mlsit.hasNext(); slocal2level.put(local, local2level.get(local)))
                        local = (Value)mlsit.next();

                    DFS_Scc(sas, component, as2rml, as2color, seedStmt, viSeeds);
                } else
                {
                    Iterator mlsit = monitorLocalSet.iterator();
                    while(mlsit.hasNext()) 
                    {
                        Value local = (Value)mlsit.next();
                        if(((Integer)slocal2level.get(local)).intValue() < ((Integer)local2level.get(local)).intValue())
                        {
                            slocal2level.put(local, VARIABLE_INCR);
                            if(!viSeeds.contains(sas))
                                viSeeds.add(sas);
                        }
                    }
                }
            }
        }

        as2color.put(as, BLACK);
    }

    private Map build_SynchSets()
    {
        HashMap as2synchSet = new HashMap();
        Iterator mesit = monitorEnterSet.iterator();
label0:
        do
        {
            if(!mesit.hasNext())
                break;
            AugmentedStmt headAs = (AugmentedStmt)mesit.next();
            Value local = ((EnterMonitorStmt)headAs.get_Stmt()).getOp();
            IterableSet synchSet = new IterableSet();
            int monitorLevel = ((Integer)((Map)as2ml.get(headAs)).get(local)).intValue();
            IterableSet worklist = new IterableSet();
            worklist.add(headAs);
            while(!worklist.isEmpty()) 
            {
                AugmentedStmt as = (AugmentedStmt)worklist.getFirst();
                worklist.removeFirst();
                Stmt s = as.get_Stmt();
                if((s instanceof DefinitionStmt) && ((DefinitionStmt)s).getLeftOp() == local)
                    continue label0;
                synchSet.add(as);
                Iterator sit = as.csuccs.iterator();
                while(sit.hasNext()) 
                {
                    AugmentedStmt sas = (AugmentedStmt)sit.next();
                    int sml = ((Integer)((Map)as2ml.get(sas)).get(local)).intValue();
                    if(sas.get_Dominators().contains(headAs) && sml >= monitorLevel && !worklist.contains(sas) && !synchSet.contains(sas))
                        worklist.addLast(sas);
                }
            }
            as2synchSet.put(headAs, synchSet);
        } while(true);
        return as2synchSet;
    }

    private void set_MonitorLevels(AugmentedStmtGraph asg)
    {
        monitorLocalSet = new IterableSet();
        monitorEnterSet = new IterableSet();
        Iterator asgit = asg.iterator();
        do
        {
            if(!asgit.hasNext())
                break;
            AugmentedStmt as = (AugmentedStmt)asgit.next();
            Stmt s = as.get_Stmt();
            if(s instanceof MonitorStmt)
            {
                Value local = ((MonitorStmt)s).getOp();
                if(!monitorLocalSet.contains(local))
                    monitorLocalSet.add(local);
                if(s instanceof EnterMonitorStmt)
                    monitorEnterSet.add(as);
            }
        } while(true);
        HashMap local2level_template = new HashMap();
        for(Iterator mlsit = monitorLocalSet.iterator(); mlsit.hasNext(); local2level_template.put(mlsit.next(), new Integer(0)));
        for(asgit = asg.iterator(); asgit.hasNext(); as2ml.put(asgit.next(), (Map)local2level_template.clone()));
        LinkedList viAugStmts = new LinkedList();
        HashMap incrAs2locals = new HashMap();
        find_VariableIncreasing(asg, local2level_template, viAugStmts, incrAs2locals);
        for(Iterator viasit = viAugStmts.iterator(); viasit.hasNext();)
        {
            AugmentedStmt vias = (AugmentedStmt)viasit.next();
            Map local2level = (Map)as2ml.get(vias);
            Iterator lit = ((LinkedList)incrAs2locals.get(vias)).iterator();
            while(lit.hasNext()) 
                local2level.put(lit.next(), VARIABLE_INCR);
        }

        IterableSet worklist = new IterableSet();
        worklist.addAll(monitorEnterSet);
        while(!worklist.isEmpty()) 
        {
            AugmentedStmt as = (AugmentedStmt)worklist.getFirst();
            worklist.removeFirst();
            Map cur_local2level = (Map)as2ml.get(as);
            Iterator pit = as.cpreds.iterator();
            while(pit.hasNext()) 
            {
                AugmentedStmt pas = (AugmentedStmt)pit.next();
                Stmt s = as.get_Stmt();
                Map pred_local2level = (Map)as2ml.get(pas);
                Iterator mlsit = monitorLocalSet.iterator();
                while(mlsit.hasNext()) 
                {
                    Value local = (Value)mlsit.next();
                    int predLevel = ((Integer)pred_local2level.get(local)).intValue();
                    Stmt ps = pas.get_Stmt();
                    if(predLevel != 0xfffe7960)
                    {
                        if(ps instanceof ExitMonitorStmt)
                        {
                            ExitMonitorStmt ems = (ExitMonitorStmt)ps;
                            if(ems.getOp() == local && predLevel > 0)
                                predLevel--;
                        }
                        if(s instanceof EnterMonitorStmt)
                        {
                            EnterMonitorStmt ems = (EnterMonitorStmt)s;
                            if(ems.getOp() == local && predLevel >= 0)
                                predLevel++;
                        }
                        int curLevel = ((Integer)cur_local2level.get(local)).intValue();
                        if(predLevel > curLevel)
                        {
                            cur_local2level.put(local, new Integer(predLevel));
                            Iterator sit = as.csuccs.iterator();
                            while(sit.hasNext()) 
                            {
                                Object so = sit.next();
                                if(!worklist.contains(so))
                                    worklist.add(so);
                            }
                        }
                    }
                }
            }
        }
    }

    private void removeOtherDominatedStmts(IterableSet synchBody, AugmentedStmt sas)
    {
        ArrayList toRemove = new ArrayList();
        Iterator it = synchBody.iterator();
        do
        {
            if(!it.hasNext())
                break;
            AugmentedStmt as = (AugmentedStmt)it.next();
            IterableSet doms = as.get_Dominators();
            if(doms.contains(sas))
                toRemove.add(as);
        } while(true);
        AugmentedStmt as;
        for(it = toRemove.iterator(); it.hasNext(); synchBody.remove(as))
            as = (AugmentedStmt)it.next();

    }

    private boolean verify_CatchBody(ExceptionNode en, IterableSet synchBody, Value monitorVariable, Value copiedLocal)
    {
        IterableSet tryBodySet;
        Iterator tempIt;
        AugmentedStmt tempas;
        tryBodySet = en.get_TryBody();
        tempIt = tryBodySet.iterator();
        tempas = null;
_L2:
        Iterator succIt;
        if(!tempIt.hasNext())
            break; /* Loop/switch isn't completed */
        tempas = (AugmentedStmt)tempIt.next();
        succIt = tempas.bsuccs.iterator();
_L4:
        if(!succIt.hasNext()) goto _L2; else goto _L1
_L1:
        AugmentedStmt succAS = (AugmentedStmt)succIt.next();
        if(tryBodySet.contains(succAS)) goto _L4; else goto _L3
_L3:
        AugmentedStmt synchEnter;
        Iterator synchIt;
        if(tempas != null)
        {
            AugmentedStmt sas;
            for(Iterator sit = tempas.bsuccs.iterator(); sit.hasNext(); removeOtherDominatedStmts(synchBody, sas))
            {
                sas = (AugmentedStmt)sit.next();
                synchBody.remove(sas);
            }

        }
        for(Iterator tempIt = en.get_TryBody().iterator(); tempIt.hasNext();)
        {
            AugmentedStmt as = (AugmentedStmt)tempIt.next();
            if(as.get_Stmt() instanceof ExitMonitorStmt)
            {
                List csuccs = as.csuccs;
                csuccs.remove(as.bsuccs);
                sit = csuccs.iterator();
                while(sit.hasNext()) 
                {
                    AugmentedStmt as1 = (AugmentedStmt)sit.next();
                    if(as1.get_Stmt() instanceof GotoStmt)
                    {
                        Unit target = ((JGotoStmt)as1.get_Stmt()).getTarget();
                        if(target instanceof DefinitionStmt)
                        {
                            DefinitionStmt defStmt = (DefinitionStmt)target;
                            Value asnFrom = defStmt.getRightOp();
                            if(!(asnFrom instanceof CaughtExceptionRef))
                            {
                                synchBody.remove(as1);
                                removeOtherDominatedStmts(synchBody, as1);
                            } else
                            {
                                Value leftOp = defStmt.getLeftOp();
                                HashSet params = new HashSet();
                                params.addAll(davaBody.get_CaughtRefs());
                                Iterator localIt = davaBody.getLocals().iterator();
                                String typeName = "";
                                do
                                {
                                    if(!localIt.hasNext())
                                        break;
                                    Local local = (Local)localIt.next();
                                    if(local.toString().compareTo(leftOp.toString()) != 0)
                                        continue;
                                    Type t = local.getType();
                                    typeName = t.toString();
                                    break;
                                } while(true);
                                if(typeName.compareTo("java.lang.Throwable") != 0)
                                {
                                    synchBody.remove(as1);
                                    removeOtherDominatedStmts(synchBody, as1);
                                }
                            }
                        } else
                        {
                            synchBody.remove(as1);
                            synchBody.remove(as1.bsuccs.get(0));
                            removeOtherDominatedStmts(synchBody, as1);
                        }
                    }
                }
            }
        }

        synchEnter = null;
        synchIt = synchBody.iterator();
_L6:
        AugmentedStmt as;
        Iterator pit;
        if(!synchIt.hasNext())
            break MISSING_BLOCK_LABEL_587;
        as = (AugmentedStmt)synchIt.next();
        pit = as.cpreds.iterator();
_L8:
        if(!pit.hasNext()) goto _L6; else goto _L5
_L5:
        AugmentedStmt pas = (AugmentedStmt)pit.next();
        if(synchBody.contains(pas)) goto _L8; else goto _L7
_L7:
        Stmt pasStmt = pas.get_Stmt();
        if(!(pasStmt instanceof EnterMonitorStmt)) goto _L8; else goto _L9
_L9:
        synchEnter = as;
        IterableSet catchBody;
        AugmentedStmt entryPoint;
        Iterator it;
        if(synchEnter == null)
            throw new RuntimeException((new StringBuilder()).append("Could not find enter stmt of the synchBody: ").append(davaBody.getMethod().getSignature()).toString());
        boolean unChanged = false;
        do
        {
            if(unChanged)
                break;
            unChanged = true;
            List toRemove = new ArrayList();
            synchIt = synchBody.iterator();
            do
            {
                if(!synchIt.hasNext())
                    break;
                AugmentedStmt synchAs = (AugmentedStmt)synchIt.next();
                if(synchAs != synchEnter)
                {
                    Iterator pit = synchAs.cpreds.iterator();
                    boolean remove = true;
                    do
                    {
                        if(!pit.hasNext())
                            break;
                        AugmentedStmt pAs = (AugmentedStmt)pit.next();
                        if(synchBody.contains(pAs))
                            remove = false;
                    } while(true);
                    if(remove)
                        toRemove.add(synchAs);
                }
            } while(true);
            if(toRemove.size() > 0)
            {
                synchBody.removeAll(toRemove);
                unChanged = false;
            }
        } while(true);
        if(!en.get_Body().equals(synchBody) || !en.get_Exception().getName().equals("java.lang.Throwable") || en.get_CatchList().size() > 1)
            return false;
        catchBody = en.get_CatchBody();
        entryPoint = null;
        it = catchBody.iterator();
_L11:
        AugmentedStmt as;
        Iterator pit;
        if(!it.hasNext())
            break MISSING_BLOCK_LABEL_915;
        as = (AugmentedStmt)it.next();
        pit = as.cpreds.iterator();
_L13:
        if(!pit.hasNext()) goto _L11; else goto _L10
_L10:
        AugmentedStmt pas = (AugmentedStmt)pit.next();
        if(catchBody.contains(pas)) goto _L13; else goto _L12
_L12:
        entryPoint = as;
        AugmentedStmt as;
label0:
        {
            Unit entryPointTarget = null;
            if(entryPoint.get_Stmt() instanceof GotoStmt)
                entryPointTarget = ((JGotoStmt)entryPoint.get_Stmt()).getTarget();
            as = entryPoint;
            if(as.bsuccs.size() != 1)
                return false;
label1:
            do
            {
                do
                {
                    if(!(as.get_Stmt() instanceof GotoStmt))
                        break label0;
                    as = (AugmentedStmt)as.bsuccs.get(0);
                    if(as.bsuccs.size() != 1)
                        return false;
                    if(entryPointTarget == null)
                        continue label1;
                } while(as.get_Stmt() == entryPointTarget || as.cpreds.size() == 1 || as.cpreds.size() == 1);
                return false;
            } while(as == entryPoint || as.cpreds.size() == 1);
            return false;
        }
        Stmt s = as.get_Stmt();
        if(!(s instanceof DefinitionStmt))
            return false;
        DefinitionStmt ds = (DefinitionStmt)s;
        Value asnFrom = ds.getRightOp();
        if(!(asnFrom instanceof CaughtExceptionRef) || !((RefType)((CaughtExceptionRef)asnFrom).getType()).getSootClass().getName().equals("java.lang.Throwable"))
            return false;
        Value throwlocal = ds.getLeftOp();
        IterableSet esuccs = new IterableSet();
        esuccs.addAll(as.csuccs);
        esuccs.removeAll(as.bsuccs);
        as = (AugmentedStmt)as.bsuccs.get(0);
        for(s = as.get_Stmt(); (s instanceof DefinitionStmt) && ((DefinitionStmt)s).getRightOp().toString().compareTo(throwlocal.toString()) == 0; s = as.get_Stmt())
        {
            throwlocal = ((DefinitionStmt)s).getLeftOp();
            as = (AugmentedStmt)as.bsuccs.get(0);
        }

        if(as.bsuccs.size() != 1 || as.cpreds.size() != 1)
            return false;
        checkProtectionArea(as, ds);
        s = as.get_Stmt();
        if(!(s instanceof ExitMonitorStmt))
            return false;
        if(((ExitMonitorStmt)s).getOp() != monitorVariable && ((ExitMonitorStmt)s).getOp() != copiedLocal)
            return false;
        as = (AugmentedStmt)as.bsuccs.get(0);
        if(as.bsuccs.size() != 0 || as.cpreds.size() != 1 || !verify_ESuccs(as, esuccs))
            return false;
        s = as.get_Stmt();
        return (s instanceof ThrowStmt) && ((ThrowStmt)s).getOp() == throwlocal;
    }

    private boolean checkProtectionArea(AugmentedStmt as, DefinitionStmt s)
    {
label0:
        {
            IterableSet esuccs = new IterableSet();
            esuccs.addAll(as.csuccs);
            esuccs.removeAll(as.bsuccs);
            Iterator it = esuccs.iterator();
            Stmt temps;
label1:
            do
            {
                Unit target;
                do
                {
                    if(!it.hasNext())
                        break label0;
                    AugmentedStmt tempas = (AugmentedStmt)it.next();
                    temps = tempas.get_Stmt();
                    if(!(temps instanceof GotoStmt))
                        continue label1;
                    target = ((GotoStmt)temps).getTarget();
                } while(target == s);
                return false;
            } while(temps == s);
            return false;
        }
        return true;
    }

    private boolean verify_ESuccs(AugmentedStmt as, IterableSet ref)
    {
        IterableSet esuccs = new IterableSet();
        esuccs.addAll(as.csuccs);
        esuccs.removeAll(as.bsuccs);
        return esuccs.equals(ref);
    }

    private IterableSet get_BodyApproximation(AugmentedStmt head, IterableSet synchSet)
    {
        IterableSet body = (IterableSet)synchSet.clone();
        Value local = ((EnterMonitorStmt)head.get_Stmt()).getOp();
        Integer level = (Integer)((Map)as2ml.get(head)).get(local);
        body.remove(head);
        for(Iterator bit = body.snapshotIterator(); bit.hasNext();)
        {
            AugmentedStmt as = (AugmentedStmt)bit.next();
            Stmt s = as.get_Stmt();
            if((s instanceof ExitMonitorStmt) && ((ExitMonitorStmt)s).getOp() == local && ((Integer)((Map)as2ml.get(as)).get(local)).equals(level))
            {
                Iterator sit = as.csuccs.iterator();
                while(sit.hasNext()) 
                {
                    AugmentedStmt sas = (AugmentedStmt)sit.next();
                    if(sas.get_Dominators().contains(head))
                    {
                        Stmt ss = sas.get_Stmt();
                        if(((ss instanceof GotoStmt) || (ss instanceof ThrowStmt)) && !body.contains(sas))
                            body.add(sas);
                    }
                }
            }
        }

        return body;
    }

    private HashMap as2ml;
    private DavaBody davaBody;
    private IterableSet monitorLocalSet;
    private IterableSet monitorEnterSet;
    private final Integer WHITE = new Integer(0);
    private final Integer GRAY = new Integer(1);
    private final Integer BLACK = new Integer(2);
    private final int UNKNOWN = 0xfffe7960;
    private final Integer VARIABLE_INCR = new Integer(0xfffe7960);
    private final String THROWABLE = "java.lang.Throwable";
}
