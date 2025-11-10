// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FindDuplicateSequences.java

package soot.jbco.bafTransformations;

import java.io.PrintStream;
import java.util.*;
import soot.*;
import soot.baf.*;
import soot.jbco.IJbcoTransform;
import soot.jbco.Main;
import soot.jbco.util.Rand;
import soot.jimple.*;
import soot.toolkits.graph.BriefUnitGraph;
import soot.util.Chain;

// Referenced classes of package soot.jbco.bafTransformations:
//            StackTypeHeightCalculator

public class FindDuplicateSequences extends BodyTransformer
    implements IJbcoTransform
{

    public FindDuplicateSequences()
    {
        totalcounts = new int[512];
    }

    public String[] getDependencies()
    {
        return dependancies;
    }

    public String getName()
    {
        return name;
    }

    public void outputSummary()
    {
        out.println("Duplicate Sequences:");
        for(int count = totalcounts.length - 1; count >= 0; count--)
            if(totalcounts[count] > 0)
                out.println((new StringBuilder()).append("\t").append(count).append(" total: ").append(totalcounts[count]).toString());

    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        int weight = Main.getWeight(phaseName, b.getMethod().getSignature());
        if(weight == 0)
            return;
        if(output)
            out.println((new StringBuilder()).append("Checking ").append(b.getMethod().getName()).append(" for duplicate sequences..").toString());
        List illegalUnits = new ArrayList();
        List seenUnits = new ArrayList();
        List workList = new ArrayList();
        PatchingChain units = b.getUnits();
        BriefUnitGraph bug = new BriefUnitGraph(b);
        workList.addAll(bug.getHeads());
        do
        {
            if(workList.size() <= 0)
                break;
            Unit u = (Unit)workList.remove(0);
            if(!seenUnits.contains(u))
            {
                if(u instanceof NewInst)
                {
                    RefType t = ((NewInst)u).getBaseType();
                    List tmpWorkList = new ArrayList();
                    tmpWorkList.add(u);
                    Unit v;
                    for(; tmpWorkList.size() > 0; illegalUnits.add(v))
                    {
                        v = (Unit)tmpWorkList.remove(0);
                        if(v instanceof SpecialInvokeInst)
                        {
                            SpecialInvokeInst si = (SpecialInvokeInst)v;
                            if(si.getMethodRef().getSignature().indexOf("void <init>") < 0 || si.getMethodRef().declaringClass() != t.getSootClass())
                                tmpWorkList.addAll(bug.getSuccsOf(v));
                        } else
                        {
                            tmpWorkList.addAll(bug.getSuccsOf(v));
                        }
                    }

                }
                seenUnits.add(u);
                workList.addAll(bug.getSuccsOf(u));
            }
        } while(true);
        seenUnits = null;
        int controlLocalIndex = 0;
        int longestSeq = units.size() / 2 - 1;
        if(longestSeq > 20)
            longestSeq = 20;
        Local controlLocal = null;
        Collection bLocals = b.getLocals();
        int counts[] = new int[longestSeq + 1];
        Map bafToJLocals = (Map)Main.methods2Baf2JLocals.get(b.getMethod());
        boolean changed = true;
        Map stackHeightsBefore = null;
label0:
        for(int count = longestSeq; count > 2; count--)
        {
            Unit uArry[] = (Unit[])units.toArray(new Unit[units.size()]);
            if(uArry.length <= 0)
                return;
            List candidates = new ArrayList();
            List unitIDs = new ArrayList();
            if(changed)
            {
                stackHeightsBefore = StackTypeHeightCalculator.calculateStackHeights(b, bafToJLocals);
                bug = StackTypeHeightCalculator.bug;
                changed = false;
            }
label1:
            for(int i = 0; i < uArry.length; i++)
            {
                unitIDs.add(uArry[i]);
                if(i + count > uArry.length)
                    continue;
                List seq = new ArrayList();
label2:
                for(int j = 0; j < count; j++)
                {
                    Unit u;
label3:
                    {
                        List preds;
                        int found;
label4:
                        {
                            u = uArry[i + j];
                            if((u instanceof IdentityInst) || (u instanceof ReturnInst) || illegalUnits.contains(u))
                                break label2;
                            if(j <= 0)
                                break label3;
                            preds = bug.getPredsOf(u);
                            if(preds.size() <= 0)
                                break label3;
                            found = 0;
                            Iterator pit = preds.iterator();
                            do
                            {
                                if(!pit.hasNext())
                                    break label4;
                                Unit p = (Unit)pit.next();
                                int jj = 0;
                                do
                                {
                                    if(jj < count)
                                    {
label5:
                                        {
                                            if(p != uArry[i + jj])
                                                break label5;
                                            found++;
                                        }
                                    }
                                    if(true)
                                        break;
                                    jj++;
                                } while(true);
                            } while(true);
                        }
                        if(found < preds.size())
                            continue label1;
                    }
                    seq.add(u);
                }

                if(seq.size() == count && ((Unit)seq.get(seq.size() - 1)).fallsThrough())
                    candidates.add(seq);
            }

            Map selected = new HashMap();
            for(int i = 0; i < candidates.size(); i++)
            {
                List seq = (List)candidates.get(i);
                List matches = new ArrayList();
                for(int j = 0; j < uArry.length - count; j++)
                {
                    if(overlap(uArry, seq, j, count))
                        continue;
                    boolean found = false;
                    int k = 0;
label6:
                    do
                    {
                        Unit u;
                        Unit v;
label7:
                        {
                            List preds;
                            int fcount;
label8:
                            {
                                if(k >= count)
                                    break label6;
                                u = (Unit)seq.get(k);
                                found = false;
                                v = uArry[j + k];
                                if(!equalUnits(u, v, b) || illegalUnits.contains(v))
                                    break label6;
                                if(k <= 0)
                                    break label7;
                                preds = bug.getPredsOf(v);
                                if(preds.size() <= 0)
                                    break label7;
                                fcount = 0;
                                Iterator pit = preds.iterator();
                                do
                                {
                                    if(!pit.hasNext())
                                        break label8;
                                    Unit p = (Unit)pit.next();
                                    int jj = 0;
                                    do
                                    {
                                        if(jj < count)
                                        {
label9:
                                            {
                                                if(p != uArry[j + jj])
                                                    break label9;
                                                fcount++;
                                            }
                                        }
                                        if(true)
                                            break;
                                        jj++;
                                    } while(true);
                                } while(true);
                            }
                            if(fcount < preds.size())
                                break label6;
                        }
                        if(!((Stack)stackHeightsBefore.get(u)).equals(stackHeightsBefore.get(v)))
                            break;
                        found = true;
                        k++;
                    } while(true);
                    if(!found)
                        continue;
                    List foundSeq = new ArrayList();
                    for(int m = 0; m < count; m++)
                        foundSeq.add(uArry[j + m]);

                    matches.add(foundSeq);
                }

                if(matches.size() <= 0)
                    continue;
                boolean done = false;
                for(int x = 0; x < seq.size(); x++)
                    if(!unitIDs.contains(seq.get(x)))
                        done = true;
                    else
                        unitIDs.remove(seq.get(x));

                if(done)
                    continue;
                matches = cullOverlaps(b, unitIDs, matches);
                if(matches.size() > 0)
                    selected.put(seq, matches);
            }

            if(selected.size() <= 0)
                continue;
            Iterator keys = selected.keySet().iterator();
            do
            {
                List key;
                List avalues;
                do
                {
                    if(!keys.hasNext())
                        continue label0;
                    key = (List)keys.next();
                    avalues = (List)selected.get(key);
                } while(avalues.size() < 1 || Rand.getInt(10) <= weight);
                changed = true;
                controlLocal = Baf.v().newLocal((new StringBuilder()).append("controlLocalfordups").append(controlLocalIndex).toString(), IntType.v());
                bLocals.add(controlLocal);
                bafToJLocals.put(controlLocal, Jimple.v().newLocal((new StringBuilder()).append("controlLocalfordups").append(controlLocalIndex++).toString(), IntType.v()));
                counts[key.size()] += avalues.size();
                List jumps = new ArrayList();
                Unit first = (Unit)key.get(0);
                Unit store = Baf.v().newStoreInst(IntType.v(), controlLocal);
                units.insertBefore(store, first);
                Unit pushUnit = Baf.v().newPushInst(IntConstant.v(0));
                units.insertBefore(pushUnit, store);
                int index = 1;
                Iterator values;
                Unit jump;
                for(values = avalues.iterator(); values.hasNext(); jumps.add(jump))
                {
                    List next = (List)values.next();
                    jump = units.getSuccOf((Unit)next.get(next.size() - 1));
                    Unit firstt = (Unit)next.get(0);
                    Unit storet = (Unit)store.clone();
                    units.insertBefore(storet, firstt);
                    pushUnit = Baf.v().newPushInst(IntConstant.v(index++));
                    units.insertBefore(pushUnit, storet);
                    Unit goUnit = Baf.v().newGotoInst(first);
                    units.insertAfter(goUnit, storet);
                }

                Unit insertAfter = (Unit)key.get(key.size() - 1);
                Unit swUnit = Baf.v().newTableSwitchInst(units.getSuccOf(insertAfter), 1, jumps.size(), jumps);
                units.insertAfter(swUnit, insertAfter);
                Unit loadUnit = Baf.v().newLoadInst(IntType.v(), controlLocal);
                units.insertAfter(loadUnit, insertAfter);
                values = avalues.iterator();
                while(values.hasNext()) 
                {
                    List next = (List)values.next();
                    units.removeAll(next);
                }
            } while(true);
        }

        boolean dupsExist = false;
        if(output)
            System.out.println((new StringBuilder()).append("Duplicate Sequences for ").append(b.getMethod().getName()).toString());
        for(int count = longestSeq; count >= 0; count--)
        {
            if(counts[count] <= 0)
                continue;
            if(output)
                out.println((new StringBuilder()).append(count).append(" total: ").append(counts[count]).toString());
            dupsExist = true;
            totalcounts[count] += counts[count];
        }

        if(!dupsExist)
        {
            if(output)
                out.println("\tnone");
        } else
        if(debug)
            StackTypeHeightCalculator.calculateStackHeights(b);
    }

    private boolean equalUnits(Object o1, Object o2, Body b)
    {
        if(o1.getClass() != o2.getClass())
            return false;
        List l1 = getTrapsForUnit(o1, b);
        List l2 = getTrapsForUnit(o2, b);
        if(l1.size() != l2.size())
            return false;
        for(int i = 0; i < l1.size(); i++)
            if(l1.get(i) != l2.get(i))
                return false;

        if(o1 instanceof NoArgInst)
            return true;
        if(o1 instanceof TargetArgInst)
            if(o1 instanceof OpTypeArgInst)
                return ((TargetArgInst)o1).getTarget() == ((TargetArgInst)o2).getTarget() && ((OpTypeArgInst)o1).getOpType() == ((OpTypeArgInst)o2).getOpType();
            else
                return ((TargetArgInst)o1).getTarget() == ((TargetArgInst)o2).getTarget();
        if(o1 instanceof OpTypeArgInst)
            return ((OpTypeArgInst)o1).getOpType() == ((OpTypeArgInst)o2).getOpType();
        if(o1 instanceof MethodArgInst)
            return ((MethodArgInst)o1).getMethod() == ((MethodArgInst)o2).getMethod();
        if(o1 instanceof FieldArgInst)
            return ((FieldArgInst)o1).getField() == ((FieldArgInst)o2).getField();
        if(o1 instanceof PrimitiveCastInst)
            return ((PrimitiveCastInst)o1).getFromType() == ((PrimitiveCastInst)o2).getFromType() && ((PrimitiveCastInst)o1).getToType() == ((PrimitiveCastInst)o2).getToType();
        if(o1 instanceof DupInst)
            return compareDups(o1, o2);
        if(o1 instanceof LoadInst)
            return ((LoadInst)o1).getLocal() == ((LoadInst)o2).getLocal();
        if(o1 instanceof StoreInst)
            return ((StoreInst)o1).getLocal() == ((StoreInst)o2).getLocal();
        if(o1 instanceof PushInst)
            return equalConstants(((PushInst)o1).getConstant(), ((PushInst)o2).getConstant());
        if((o1 instanceof IncInst) && equalConstants(((IncInst)o1).getConstant(), ((IncInst)o2).getConstant()))
            return ((IncInst)o1).getLocal() == ((IncInst)o2).getLocal();
        if(o1 instanceof InstanceCastInst)
            return equalTypes(((InstanceCastInst)o1).getCastType(), ((InstanceCastInst)o2).getCastType());
        if(o1 instanceof InstanceOfInst)
            return equalTypes(((InstanceOfInst)o1).getCheckType(), ((InstanceOfInst)o2).getCheckType());
        if(o1 instanceof NewArrayInst)
            return equalTypes(((NewArrayInst)o1).getBaseType(), ((NewArrayInst)o2).getBaseType());
        if(o1 instanceof NewInst)
            return equalTypes(((NewInst)o1).getBaseType(), ((NewInst)o2).getBaseType());
        if(o1 instanceof NewMultiArrayInst)
            return equalTypes(((NewMultiArrayInst)o1).getBaseType(), ((NewMultiArrayInst)o2).getBaseType()) && ((NewMultiArrayInst)o1).getDimensionCount() == ((NewMultiArrayInst)o2).getDimensionCount();
        if(o1 instanceof PopInst)
            return ((PopInst)o1).getWordCount() == ((PopInst)o2).getWordCount();
        if(o1 instanceof SwapInst)
            return ((SwapInst)o1).getFromType() == ((SwapInst)o2).getFromType() && ((SwapInst)o1).getToType() == ((SwapInst)o2).getToType();
        else
            return false;
    }

    private List getTrapsForUnit(Object o, Body b)
    {
        ArrayList list = new ArrayList();
        Chain traps = b.getTraps();
        if(traps.size() != 0)
        {
            PatchingChain units = b.getUnits();
            Iterator it = traps.iterator();
label0:
            do
            {
                if(!it.hasNext())
                    break;
                Trap t = (Trap)it.next();
                Iterator tit = units.iterator(t.getBeginUnit(), t.getEndUnit());
                do
                    if(!tit.hasNext())
                        continue label0;
                while(tit.next() != o);
                list.add(t);
            } while(true);
        }
        return list;
    }

    private boolean overlap(Object units[], List list, int idx, int count)
    {
        if(idx < 0 || list == null || list.size() == 0)
            return false;
        Object first = list.get(0);
        Object last = list.get(list.size() - 1);
        for(int i = idx; i < idx + count; i++)
            if(i < units.length && (first == units[i] || last == units[i]))
                return true;

        return false;
    }

    private boolean equalConstants(Constant c1, Constant c2)
    {
        Type t = c1.getType();
        if(t != c2.getType())
            return false;
        if(t instanceof IntType)
            return ((IntConstant)c1).value == ((IntConstant)c2).value;
        if(t instanceof FloatType)
            return ((FloatConstant)c1).value == ((FloatConstant)c2).value;
        if(t instanceof LongType)
            return ((LongConstant)c1).value == ((LongConstant)c2).value;
        if(t instanceof DoubleType)
            return ((DoubleConstant)c1).value == ((DoubleConstant)c2).value;
        if((c1 instanceof StringConstant) && (c2 instanceof StringConstant))
            return ((StringConstant)c1).value == ((StringConstant)c2).value;
        else
            return (c1 instanceof NullConstant) && (c2 instanceof NullConstant);
    }

    private boolean compareDups(Object o1, Object o2)
    {
        DupInst d1 = (DupInst)o1;
        DupInst d2 = (DupInst)o2;
        List l1 = d1.getOpTypes();
        List l2 = d2.getOpTypes();
        for(int k = 0; k < 2; k++)
        {
            if(k == 1)
            {
                l1 = d1.getUnderTypes();
                l2 = d2.getUnderTypes();
            }
            if(l1.size() != l2.size())
                return false;
            for(int i = 0; i < l1.size(); i++)
                if(l1.get(i) != l2.get(i))
                    return false;

        }

        return true;
    }

    private boolean equalTypes(Type t1, Type t2)
    {
        if(t1 instanceof RefType)
            if(t2 instanceof RefType)
            {
                RefType rt1 = (RefType)t1;
                RefType rt2 = (RefType)t2;
                return rt1.compareTo(rt2) == 0;
            } else
            {
                return false;
            }
        if((t1 instanceof PrimType) && (t2 instanceof PrimType))
            return t1.getClass() == t2.getClass();
        else
            return false;
    }

    private static List cullOverlaps(Body b, List ids, List matches)
    {
        List newMatches = new ArrayList();
        for(int i = 0; i < matches.size(); i++)
        {
            List match = (List)matches.get(i);
            Iterator it = match.iterator();
            boolean clean = true;
            do
            {
                if(!it.hasNext())
                    break;
                if(ids.contains(it.next()))
                    continue;
                clean = false;
                break;
            } while(true);
            if(clean)
            {
                List targs = b.getUnitBoxes(true);
label0:
                for(int j = 0; j < targs.size() && clean; j++)
                {
                    Unit u = ((UnitBox)targs.get(j)).getUnit();
                    it = match.iterator();
                    do
                        if(!it.hasNext())
                            continue label0;
                    while(u != it.next());
                    clean = false;
                }

            }
            if(!clean)
                continue;
            for(it = match.iterator(); it.hasNext(); ids.remove(it.next()));
            newMatches.add(match);
        }

        return newMatches;
    }

    int totalcounts[];
    public static String dependancies[] = {
        "bb.jbco_j2bl", "bb.jbco_rds", "bb.jbco_ful", "bb.lp"
    };
    public static String name = "bb.jbco_rds";

}
