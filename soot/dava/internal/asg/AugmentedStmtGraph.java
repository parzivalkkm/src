// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AugmentedStmtGraph.java

package soot.dava.internal.asg;

import java.util.*;
import soot.Unit;
import soot.dava.Dava;
import soot.jimple.*;
import soot.toolkits.graph.*;
import soot.util.IterableSet;

// Referenced classes of package soot.dava.internal.asg:
//            AugmentedStmt

public class AugmentedStmtGraph
    implements DirectedGraph
{

    public AugmentedStmtGraph(AugmentedStmtGraph other)
    {
        this();
        HashMap old2new = new HashMap();
        AugmentedStmt oas;
        AugmentedStmt nas;
        for(Iterator iterator1 = other.aug_list.iterator(); iterator1.hasNext(); old2new.put(oas, nas))
        {
            oas = (AugmentedStmt)iterator1.next();
            Stmt s = oas.get_Stmt();
            nas = new AugmentedStmt(s);
            aug_list.add(nas);
            stmt_list.add(s);
            binding.put(s, nas);
        }

        Iterator iterator2 = other.aug_list.iterator();
        do
        {
            if(!iterator2.hasNext())
                break;
            AugmentedStmt oas = (AugmentedStmt)iterator2.next();
            AugmentedStmt nas = (AugmentedStmt)old2new.get(oas);
            AugmentedStmt aug;
            for(Iterator iterator3 = oas.bpreds.iterator(); iterator3.hasNext(); nas.bpreds.add(old2new.get(aug)))
                aug = (AugmentedStmt)iterator3.next();

            if(nas.bpreds.isEmpty())
                bheads.add(nas);
            AugmentedStmt aug;
            for(Iterator iterator4 = oas.cpreds.iterator(); iterator4.hasNext(); nas.cpreds.add(old2new.get(aug)))
                aug = (AugmentedStmt)iterator4.next();

            if(nas.cpreds.isEmpty())
                cheads.add(nas);
            AugmentedStmt aug;
            for(Iterator iterator5 = oas.bsuccs.iterator(); iterator5.hasNext(); nas.bsuccs.add(old2new.get(aug)))
                aug = (AugmentedStmt)iterator5.next();

            if(nas.bsuccs.isEmpty())
                btails.add(nas);
            AugmentedStmt aug;
            for(Iterator iterator6 = oas.csuccs.iterator(); iterator6.hasNext(); nas.csuccs.add(old2new.get(aug)))
                aug = (AugmentedStmt)iterator6.next();

            if(nas.csuccs.isEmpty())
                ctails.add(nas);
        } while(true);
        find_Dominators();
    }

    public AugmentedStmtGraph(BriefUnitGraph bug, TrapUnitGraph cug)
    {
        this();
        Dava.v().log((new StringBuilder()).append("AugmentedStmtGraph::AugmentedStmtGraph() - cug.size() = ").append(cug.size()).toString());
        Stmt s;
        for(Iterator iterator1 = cug.iterator(); iterator1.hasNext(); add_StmtBinding(s, new AugmentedStmt(s)))
        {
            Unit u = (Unit)iterator1.next();
            s = (Stmt)u;
        }

        List cugList = (new PseudoTopologicalOrderer()).newList(cug, false);
        Stmt s;
        for(Iterator iterator2 = cugList.iterator(); iterator2.hasNext(); stmt_list.add(s))
        {
            Unit u = (Unit)iterator2.next();
            s = (Stmt)u;
            aug_list.add(get_AugStmt(s));
        }

        AugmentedStmt as;
        for(Iterator iterator3 = aug_list.iterator(); iterator3.hasNext(); mirror_PredsSuccs(as, cug))
        {
            as = (AugmentedStmt)iterator3.next();
            mirror_PredsSuccs(as, bug);
        }

        find_Dominators();
    }

    public AugmentedStmtGraph()
    {
        binding = new HashMap();
        original2clone = new HashMap();
        aug_list = new IterableSet();
        stmt_list = new IterableSet();
        bheads = new LinkedList();
        btails = new LinkedList();
        cheads = new LinkedList();
        ctails = new LinkedList();
    }

    public void add_AugmentedStmt(AugmentedStmt as)
    {
        Stmt s = as.get_Stmt();
        aug_list.add(as);
        stmt_list.add(s);
        add_StmtBinding(s, as);
        if(as.bpreds.isEmpty())
            bheads.add(as);
        if(as.cpreds.isEmpty())
            cheads.add(as);
        if(as.bsuccs.isEmpty())
            btails.add(as);
        if(as.csuccs.isEmpty())
            ctails.add(as);
        check_List(as.bpreds, btails);
        check_List(as.bsuccs, bheads);
        check_List(as.cpreds, ctails);
        check_List(as.csuccs, cheads);
    }

    public boolean contains(Object o)
    {
        return aug_list.contains(o);
    }

    public AugmentedStmt get_CloneOf(AugmentedStmt as)
    {
        return (AugmentedStmt)original2clone.get(as);
    }

    public int size()
    {
        return aug_list.size();
    }

    private void check_List(List psList, List htList)
    {
        Iterator iterator1 = psList.iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            Object t = iterator1.next();
            if(htList.contains(t))
                htList.remove(t);
        } while(true);
    }

    public void calculate_Reachability(AugmentedStmt source, Set blockers, AugmentedStmt dominator)
    {
        if(blockers == null)
            throw new RuntimeException("Tried to call AugmentedStmtGraph:calculate_Reachability() with null blockers.");
        if(source == null)
            return;
        LinkedList worklist = new LinkedList();
        HashSet touchSet = new HashSet();
        worklist.addLast(source);
        touchSet.add(source);
        while(!worklist.isEmpty()) 
        {
            AugmentedStmt as = (AugmentedStmt)worklist.removeFirst();
            Iterator iterator1 = as.csuccs.iterator();
            while(iterator1.hasNext()) 
            {
                AugmentedStmt sas = (AugmentedStmt)iterator1.next();
                if(!touchSet.contains(sas) && sas.get_Dominators().contains(dominator))
                {
                    touchSet.add(sas);
                    IterableSet reachers = sas.get_Reachers();
                    if(!reachers.contains(source))
                        reachers.add(source);
                    if(!blockers.contains(sas))
                        worklist.addLast(sas);
                }
            }
        }
    }

    public void calculate_Reachability(Collection sources, Set blockers, AugmentedStmt dominator)
    {
        AugmentedStmt next;
        for(Iterator iterator1 = sources.iterator(); iterator1.hasNext(); calculate_Reachability(next, blockers, dominator))
            next = (AugmentedStmt)iterator1.next();

    }

    public void calculate_Reachability(AugmentedStmt source, AugmentedStmt blocker, AugmentedStmt dominator)
    {
        HashSet h = new HashSet();
        h.add(blocker);
        calculate_Reachability(source, ((Set) (h)), dominator);
    }

    public void calculate_Reachability(Collection sources, AugmentedStmt blocker, AugmentedStmt dominator)
    {
        HashSet h = new HashSet();
        h.add(blocker);
        calculate_Reachability(sources, ((Set) (h)), dominator);
    }

    public void calculate_Reachability(AugmentedStmt source, AugmentedStmt dominator)
    {
        calculate_Reachability(source, Collections.emptySet(), dominator);
    }

    public void calculate_Reachability(Collection sources, AugmentedStmt dominator)
    {
        calculate_Reachability(sources, Collections.emptySet(), dominator);
    }

    public void calculate_Reachability(AugmentedStmt source)
    {
        calculate_Reachability(source, null);
    }

    public void calculate_Reachability(Collection sources)
    {
        calculate_Reachability(sources, null);
    }

    public void add_StmtBinding(Stmt s, AugmentedStmt as)
    {
        binding.put(s, as);
    }

    public AugmentedStmt get_AugStmt(Stmt s)
    {
        AugmentedStmt as = (AugmentedStmt)binding.get(s);
        if(as == null)
            throw new RuntimeException((new StringBuilder()).append("Could not find augmented statement for: ").append(s.toString()).toString());
        else
            return as;
    }

    public List getHeads()
    {
        return cheads;
    }

    public List getTails()
    {
        return ctails;
    }

    public Iterator iterator()
    {
        return aug_list.iterator();
    }

    public List getPredsOf(AugmentedStmt s)
    {
        return s.cpreds;
    }

    public List getPredsOf(Stmt s)
    {
        return get_AugStmt(s).cpreds;
    }

    public List getSuccsOf(AugmentedStmt s)
    {
        return s.csuccs;
    }

    public List getSuccsOf(Stmt s)
    {
        return get_AugStmt(s).csuccs;
    }

    public List get_BriefHeads()
    {
        return bheads;
    }

    public List get_BriefTails()
    {
        return btails;
    }

    public IterableSet get_ChainView()
    {
        return new IterableSet(aug_list);
    }

    public Object clone()
    {
        return new AugmentedStmtGraph(this);
    }

    public boolean remove_AugmentedStmt(AugmentedStmt toRemove)
    {
        if(!aug_list.contains(toRemove))
            return false;
        Iterator iterator1 = toRemove.bpreds.iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            AugmentedStmt pas = (AugmentedStmt)iterator1.next();
            if(pas.bsuccs.contains(toRemove))
                pas.bsuccs.remove(toRemove);
        } while(true);
        iterator1 = toRemove.cpreds.iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            AugmentedStmt pas = (AugmentedStmt)iterator1.next();
            if(pas.csuccs.contains(toRemove))
                pas.csuccs.remove(toRemove);
        } while(true);
        iterator1 = toRemove.bsuccs.iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            AugmentedStmt sas = (AugmentedStmt)iterator1.next();
            if(sas.bpreds.contains(toRemove))
                sas.bpreds.remove(toRemove);
        } while(true);
        iterator1 = toRemove.csuccs.iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            AugmentedStmt sas = (AugmentedStmt)iterator1.next();
            if(sas.cpreds.contains(toRemove))
                sas.cpreds.remove(toRemove);
        } while(true);
        aug_list.remove(toRemove);
        stmt_list.remove(toRemove.get_Stmt());
        bheads.remove(toRemove);
        btails.remove(toRemove);
        cheads.remove(toRemove);
        ctails.remove(toRemove);
        binding.remove(toRemove.get_Stmt());
        return true;
    }

    public String toString()
    {
        StringBuilder b = new StringBuilder();
        String cr = "\n";
        b.append("AugmentedStmtGraph (size: ").append(size()).append(" stmts)").append(cr);
        for(Iterator iterator1 = aug_list.iterator(); iterator1.hasNext(); b.append(cr).append("| `---").append(cr))
        {
            AugmentedStmt as = (AugmentedStmt)iterator1.next();
            b.append("| .---").append(cr).append("| | AugmentedStmt ").append(as.toString()).append(cr).append("| |").append(cr).append("| |  preds:");
            AugmentedStmt pas;
            for(Iterator iterator2 = as.cpreds.iterator(); iterator2.hasNext(); b.append(" ").append(pas.toString()))
                pas = (AugmentedStmt)iterator2.next();

            b.append(cr).append("| |").append(cr).append("| |  succs:");
            AugmentedStmt sas;
            for(Iterator iterator3 = as.csuccs.iterator(); iterator3.hasNext(); b.append(" ").append(sas.toString()))
                sas = (AugmentedStmt)iterator3.next();

            b.append(cr).append("| |").append(cr).append("| |  doms:");
            AugmentedStmt das;
            for(Iterator iterator4 = as.get_Dominators().iterator(); iterator4.hasNext(); b.append(" ").append(das.toString()))
                das = (AugmentedStmt)iterator4.next();

        }

        b.append("-").append(cr);
        return b.toString();
    }

    private void mirror_PredsSuccs(AugmentedStmt as, UnitGraph ug)
    {
        Stmt s = as.get_Stmt();
        LinkedList preds = new LinkedList();
        LinkedList succs = new LinkedList();
        Iterator iterator1 = ug.getPredsOf(s).iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            Unit u = (Unit)iterator1.next();
            AugmentedStmt po = get_AugStmt((Stmt)u);
            if(!preds.contains(po))
                preds.add(po);
        } while(true);
        iterator1 = ug.getSuccsOf(s).iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            Unit u = (Unit)iterator1.next();
            AugmentedStmt so = get_AugStmt((Stmt)u);
            if(!succs.contains(so))
                succs.add(so);
        } while(true);
        if(ug instanceof BriefUnitGraph)
        {
            as.bpreds = preds;
            as.bsuccs = succs;
            if(preds.isEmpty())
                bheads.add(as);
            if(succs.isEmpty())
                btails.add(as);
        } else
        if(ug instanceof TrapUnitGraph)
        {
            as.cpreds = preds;
            as.csuccs = succs;
            if(preds.isEmpty())
                cheads.add(as);
            if(succs.isEmpty())
                ctails.add(as);
        } else
        {
            throw new RuntimeException((new StringBuilder()).append("Unknown UnitGraph type: ").append(ug.getClass()).toString());
        }
    }

    public IterableSet clone_Body(IterableSet oldBody)
    {
        HashMap old2new = new HashMap();
        HashMap new2old = new HashMap();
        IterableSet newBody = new IterableSet();
        AugmentedStmt clone;
        for(Iterator iterator1 = oldBody.iterator(); iterator1.hasNext(); newBody.add(clone))
        {
            AugmentedStmt as = (AugmentedStmt)iterator1.next();
            clone = (AugmentedStmt)as.clone();
            original2clone.put(as, clone);
            old2new.put(as, clone);
            new2old.put(clone, as);
        }

        AugmentedStmt newAs;
        AugmentedStmt oldAs;
        for(Iterator iterator2 = newBody.iterator(); iterator2.hasNext(); mirror_PredsSuccs(oldAs, oldAs.csuccs, newAs.csuccs, old2new))
        {
            newAs = (AugmentedStmt)iterator2.next();
            oldAs = (AugmentedStmt)new2old.get(newAs);
            mirror_PredsSuccs(oldAs, oldAs.bpreds, newAs.bpreds, old2new);
            mirror_PredsSuccs(oldAs, oldAs.cpreds, newAs.cpreds, old2new);
            mirror_PredsSuccs(oldAs, oldAs.bsuccs, newAs.bsuccs, old2new);
        }

        AugmentedStmt au;
        for(Iterator iterator3 = newBody.iterator(); iterator3.hasNext(); add_AugmentedStmt(au))
            au = (AugmentedStmt)iterator3.next();

        HashMap so2n = new HashMap();
        Stmt os;
        Stmt ns;
        for(Iterator iterator4 = oldBody.iterator(); iterator4.hasNext(); so2n.put(os, ns))
        {
            AugmentedStmt as = (AugmentedStmt)iterator4.next();
            os = as.get_Stmt();
            ns = ((AugmentedStmt)old2new.get(as)).get_Stmt();
        }

        Iterator iterator5 = newBody.iterator();
        do
        {
            if(!iterator5.hasNext())
                break;
            AugmentedStmt nas = (AugmentedStmt)iterator5.next();
            AugmentedStmt oas = (AugmentedStmt)new2old.get(nas);
            Stmt ns = nas.get_Stmt();
            Stmt os = oas.get_Stmt();
            if(os instanceof IfStmt)
            {
                Unit target = ((IfStmt)os).getTarget();
                Unit newTgt = (Unit)so2n.get(target);
                ((IfStmt)ns).setTarget(newTgt != null ? newTgt : target);
            } else
            if(os instanceof TableSwitchStmt)
            {
                TableSwitchStmt otss = (TableSwitchStmt)os;
                TableSwitchStmt ntss = (TableSwitchStmt)ns;
                Unit target = otss.getDefaultTarget();
                Unit newTgt = (Unit)so2n.get(target);
                ntss.setDefaultTarget(newTgt != null ? newTgt : target);
                LinkedList new_target_list = new LinkedList();
                int target_count = (otss.getHighIndex() - otss.getLowIndex()) + 1;
                for(int i = 0; i < target_count; i++)
                {
                    target = otss.getTarget(i);
                    newTgt = (Unit)so2n.get(target);
                    new_target_list.add(newTgt != null ? ((Object) (newTgt)) : ((Object) (target)));
                }

                ntss.setTargets(new_target_list);
            } else
            if(os instanceof LookupSwitchStmt)
            {
                LookupSwitchStmt olss = (LookupSwitchStmt)os;
                LookupSwitchStmt nlss = (LookupSwitchStmt)ns;
                Unit target = olss.getDefaultTarget();
                Unit newTgt = (Unit)so2n.get(target);
                nlss.setDefaultTarget(newTgt != null ? newTgt : target);
                Unit new_target_list[] = new Unit[olss.getTargetCount()];
                for(int i = 0; i < new_target_list.length; i++)
                {
                    target = olss.getTarget(i);
                    newTgt = (Unit)so2n.get(target);
                    new_target_list[i] = newTgt != null ? newTgt : target;
                }

                nlss.setTargets(new_target_list);
                nlss.setLookupValues(olss.getLookupValues());
            }
        } while(true);
        return newBody;
    }

    private void mirror_PredsSuccs(AugmentedStmt originalAs, List oldList, List newList, Map old2new)
    {
        for(Iterator iterator1 = oldList.iterator(); iterator1.hasNext();)
        {
            AugmentedStmt oldAs = (AugmentedStmt)iterator1.next();
            AugmentedStmt newAs = (AugmentedStmt)old2new.get(oldAs);
            if(newAs != null)
            {
                newList.add(newAs);
            } else
            {
                newList.add(oldAs);
                AugmentedStmt clonedAs = (AugmentedStmt)old2new.get(originalAs);
                if(oldList == originalAs.bpreds)
                    oldAs.bsuccs.add(clonedAs);
                else
                if(oldList == originalAs.cpreds)
                    oldAs.csuccs.add(clonedAs);
                else
                if(oldList == originalAs.bsuccs)
                    oldAs.bpreds.add(clonedAs);
                else
                if(oldList == originalAs.csuccs)
                    oldAs.cpreds.add(clonedAs);
                else
                    throw new RuntimeException("Error mirroring preds and succs in Try block splitting.");
            }
        }

    }

    public void find_Dominators()
    {
        IterableSet worklist = aug_list.iterator();
        do
        {
            if(!worklist.hasNext())
                break;
            AugmentedStmt as = (AugmentedStmt)worklist.next();
            IterableSet doms = as.get_Dominators();
            doms.clear();
            if(!as.cpreds.isEmpty())
                doms.addAll(aug_list);
        } while(true);
        worklist = new IterableSet();
        worklist.addAll(aug_list);
        do
        {
            if(worklist.isEmpty())
                break;
            AugmentedStmt as = (AugmentedStmt)worklist.getFirst();
            worklist.removeFirst();
            IterableSet pred_intersection = new IterableSet();
            boolean first_pred = true;
            for(Iterator iterator1 = as.cpreds.iterator(); iterator1.hasNext();)
            {
                AugmentedStmt pas = (AugmentedStmt)iterator1.next();
                if(first_pred)
                {
                    pred_intersection.addAll(pas.get_Dominators());
                    if(!pred_intersection.contains(pas))
                        pred_intersection.add(pas);
                    first_pred = false;
                } else
                {
                    Iterator piit = pred_intersection.snapshotIterator();
                    while(piit.hasNext()) 
                    {
                        AugmentedStmt pid = (AugmentedStmt)piit.next();
                        if(!pas.get_Dominators().contains(pid) && pas != pid)
                            pred_intersection.remove(pid);
                    }
                }
            }

            if(!as.get_Dominators().equals(pred_intersection))
            {
                Iterator iterator2 = as.csuccs.iterator();
                do
                {
                    if(!iterator2.hasNext())
                        break;
                    AugmentedStmt o = (AugmentedStmt)iterator2.next();
                    if(!worklist.contains(o))
                        worklist.add(o);
                } while(true);
                as.get_Dominators().clear();
                as.get_Dominators().addAll(pred_intersection);
            }
        } while(true);
    }

    public volatile List getSuccsOf(Object obj)
    {
        return getSuccsOf((AugmentedStmt)obj);
    }

    public volatile List getPredsOf(Object obj)
    {
        return getPredsOf((AugmentedStmt)obj);
    }

    private HashMap binding;
    private HashMap original2clone;
    private IterableSet aug_list;
    private IterableSet stmt_list;
    private List bheads;
    private List btails;
    private List cheads;
    private List ctails;
}
