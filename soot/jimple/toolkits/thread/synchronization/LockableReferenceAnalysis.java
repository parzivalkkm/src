// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LockableReferenceAnalysis.java

package soot.jimple.toolkits.thread.synchronization;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.infoflow.FakeJimpleLocal;
import soot.jimple.toolkits.pointer.CodeBlockRWSet;
import soot.jimple.toolkits.pointer.RWSet;
import soot.toolkits.graph.BriefUnitGraph;
import soot.toolkits.graph.UnitGraph;
import soot.toolkits.scalar.BackwardFlowAnalysis;

// Referenced classes of package soot.jimple.toolkits.thread.synchronization:
//            LocksetFlowInfo, CriticalSectionAwareSideEffectAnalysis, CriticalSection

public class LockableReferenceAnalysis extends BackwardFlowAnalysis
{

    public LockableReferenceAnalysis(UnitGraph g)
    {
        super(g);
        graph = g;
        method = g.getBody().getMethod();
        contributingRWSet = null;
        tn = null;
        begin = null;
        lostObjects = false;
        refToBase = new HashMap();
        refToIndex = new HashMap();
    }

    public void printMsg(String msg)
    {
        logger.debug("[wjtp.tn] ");
        for(int i = 0; i < analyzing.size() - 1; i++)
            logger.debug("  ");

        logger.debug((new StringBuilder()).append("").append(msg).toString());
    }

    public List getLocksetOf(CriticalSectionAwareSideEffectAnalysis tasea, RWSet contributingRWSet, CriticalSection tn)
    {
        analyzing.add(method);
        this.tasea = tasea;
        tasea.setExemptTransaction(tn);
        this.contributingRWSet = contributingRWSet;
        this.tn = tn;
        begin = tn != null ? tn.beginning : null;
        lostObjects = false;
        doAnalysis();
        if(lostObjects)
        {
            printMsg("Failed lockset:");
            analyzing.remove(method);
            return null;
        }
        List lockset = new ArrayList();
        LocksetFlowInfo resultsInfo = null;
        Map results = null;
        if(begin == null)
        {
            for(Iterator iterator = graph.iterator(); iterator.hasNext();)
            {
                Unit u = (Unit)iterator.next();
                resultsInfo = (LocksetFlowInfo)getFlowBefore(u);
            }

        } else
        {
            resultsInfo = (LocksetFlowInfo)getFlowBefore(begin);
        }
        if(resultsInfo == null)
        {
            analyzing.remove(method);
            throw new RuntimeException("Why is getFlowBefore null???");
        }
        results = resultsInfo.groups;
        Map reversed = new HashMap();
        EquivalentValue key;
        List keys;
        for(Iterator iterator1 = results.entrySet().iterator(); iterator1.hasNext(); keys.add(key))
        {
            java.util.Map.Entry e = (java.util.Map.Entry)iterator1.next();
            key = (EquivalentValue)e.getKey();
            Integer value = (Integer)e.getValue();
            if(!reversed.containsKey(value))
            {
                keys = new ArrayList();
                reversed.put(value, keys);
            } else
            {
                keys = (List)reversed.get(value);
            }
        }

        Iterator iterator2 = reversed.values().iterator();
        do
        {
            if(!iterator2.hasNext())
                break;
            List objects = (List)iterator2.next();
            EquivalentValue bestLock = null;
            Integer group = objects.iterator();
            do
            {
                if(!group.hasNext())
                    break;
                EquivalentValue object = (EquivalentValue)group.next();
                if(bestLock == null || (object.getValue() instanceof IdentityRef) || (object.getValue() instanceof Ref) && !(bestLock instanceof IdentityRef))
                    bestLock = object;
            } while(true);
            group = (Integer)results.get(bestLock);
            Iterator iterator3 = resultsInfo.refToBaseGroup.keySet().iterator();
            do
            {
                if(!iterator3.hasNext())
                    break;
                Ref ref = (Ref)iterator3.next();
                if(group == resultsInfo.refToBaseGroup.get(ref))
                    refToBase.put(ref, bestLock);
            } while(true);
            iterator3 = resultsInfo.refToIndexGroup.keySet().iterator();
            do
            {
                if(!iterator3.hasNext())
                    break;
                Ref ref = (Ref)iterator3.next();
                if(group == resultsInfo.refToIndexGroup.get(ref))
                    refToIndex.put(ref, bestLock);
            } while(true);
            if(group.intValue() >= 0)
                lockset.add(bestLock);
        } while(true);
        if(lockset.size() == 0)
        {
            printMsg((new StringBuilder()).append("Empty lockset: S").append(lockset.size()).append("/G").append(reversed.keySet().size()).append("/O").append(results.keySet().size()).append(" Method:").append(method).append(" Begin:").append(begin).append(" Result:").append(results).append(" RW:").append(contributingRWSet).toString());
            printMsg((new StringBuilder()).append("|= results:").append(results).append(" refToBaseGroup:").append(resultsInfo.refToBaseGroup).toString());
        } else
        {
            printMsg((new StringBuilder()).append("Healthy lockset: S").append(lockset.size()).append("/G").append(reversed.keySet().size()).append("/O").append(results.keySet().size()).append(" ").append(lockset).append(" refToBase:").append(refToBase).append(" refToIndex:").append(refToIndex).toString());
            printMsg((new StringBuilder()).append("|= results:").append(results).append(" refToBaseGroup:").append(resultsInfo.refToBaseGroup).toString());
        }
        analyzing.remove(method);
        return lockset;
    }

    public EquivalentValue baseFor(Ref ref)
    {
        return (EquivalentValue)refToBase.get(ref);
    }

    public EquivalentValue indexFor(Ref ref)
    {
        return (EquivalentValue)refToIndex.get(ref);
    }

    protected void merge(LocksetFlowInfo in1, LocksetFlowInfo in2, LocksetFlowInfo out)
    {
        LocksetFlowInfo tmpInfo = new LocksetFlowInfo();
        copy(in1, out);
        copy(in2, tmpInfo);
label0:
        do
        {
            EquivalentValue key;
            Integer newvalue;
label1:
            do
            {
                for(Iterator iterator = tmpInfo.groups.keySet().iterator(); iterator.hasNext(); out.groups.put(key, newvalue))
                {
                    key = (EquivalentValue)iterator.next();
                    newvalue = (Integer)tmpInfo.groups.get(key);
                    if(out.groups.containsKey(key))
                        continue label1;
                }

                break label0;
            } while(out.groups.get(key) == tmpInfo.groups.get(key));
            Object oldvalue = out.groups.get(key);
            Iterator iterator2 = out.groups.entrySet().iterator();
            do
            {
                if(!iterator2.hasNext())
                    break;
                java.util.Map.Entry entry = (java.util.Map.Entry)iterator2.next();
                if(entry.getValue() == oldvalue)
                    entry.setValue(newvalue);
            } while(true);
            iterator2 = tmpInfo.groups.entrySet().iterator();
            do
            {
                if(!iterator2.hasNext())
                    break;
                java.util.Map.Entry entry = (java.util.Map.Entry)iterator2.next();
                if(entry.getValue() == oldvalue)
                    entry.setValue(newvalue);
            } while(true);
            iterator2 = out.refToBaseGroup.entrySet().iterator();
            do
            {
                if(!iterator2.hasNext())
                    break;
                java.util.Map.Entry entry = (java.util.Map.Entry)iterator2.next();
                if(entry.getValue() == oldvalue)
                    entry.setValue(newvalue);
            } while(true);
            iterator2 = out.refToIndexGroup.entrySet().iterator();
            do
            {
                if(!iterator2.hasNext())
                    break;
                java.util.Map.Entry entry = (java.util.Map.Entry)iterator2.next();
                if(entry.getValue() == oldvalue)
                    entry.setValue(newvalue);
            } while(true);
            iterator2 = tmpInfo.refToBaseGroup.entrySet().iterator();
            do
            {
                if(!iterator2.hasNext())
                    break;
                java.util.Map.Entry entry = (java.util.Map.Entry)iterator2.next();
                if(entry.getValue() == oldvalue)
                    entry.setValue(newvalue);
            } while(true);
            iterator2 = tmpInfo.refToIndexGroup.entrySet().iterator();
            while(iterator2.hasNext()) 
            {
                java.util.Map.Entry entry = (java.util.Map.Entry)iterator2.next();
                if(entry.getValue() == oldvalue)
                    entry.setValue(newvalue);
            }
        } while(true);
        Iterator iterator1 = tmpInfo.refToBaseGroup.keySet().iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            Ref ref = (Ref)iterator1.next();
            if(!out.refToBaseGroup.containsKey(ref))
                out.refToBaseGroup.put(ref, tmpInfo.refToBaseGroup.get(ref));
        } while(true);
        iterator1 = tmpInfo.refToIndexGroup.keySet().iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            Ref ref = (Ref)iterator1.next();
            if(!out.refToIndexGroup.containsKey(ref))
                out.refToIndexGroup.put(ref, tmpInfo.refToIndexGroup.get(ref));
        } while(true);
    }

    public Integer addFromSubanalysis(LocksetFlowInfo outInfo, LockableReferenceAnalysis la, Stmt stmt, Value lock)
    {
        Map out = outInfo.groups;
        InvokeExpr ie = stmt.getInvokeExpr();
        printMsg((new StringBuilder()).append("Attempting to bring up '").append(lock).append("' from inner lockset at (").append(stmt.hashCode()).append(") ").append(stmt).toString());
        if((lock instanceof ThisRef) && (ie instanceof InstanceInvokeExpr))
        {
            Value use = ((InstanceInvokeExpr)ie).getBase();
            if(!out.containsKey(new EquivalentValue(use)))
            {
                int newGroup = groupNum++;
                out.put(new EquivalentValue(use), Integer.valueOf(newGroup));
                return Integer.valueOf(newGroup);
            } else
            {
                return (Integer)out.get(new EquivalentValue(use));
            }
        }
        if(lock instanceof ParameterRef)
        {
            Value use = ie.getArg(((ParameterRef)lock).getIndex());
            if(!out.containsKey(new EquivalentValue(use)))
            {
                int newGroup = groupNum++;
                out.put(new EquivalentValue(use), Integer.valueOf(newGroup));
                return Integer.valueOf(newGroup);
            } else
            {
                return (Integer)out.get(new EquivalentValue(use));
            }
        }
        if(lock instanceof StaticFieldRef)
        {
            Value use = lock;
            if(!out.containsKey(new EquivalentValue(use)))
            {
                int newGroup = groupNum++;
                out.put(new EquivalentValue(use), Integer.valueOf(newGroup));
                return Integer.valueOf(newGroup);
            } else
            {
                return (Integer)out.get(new EquivalentValue(use));
            }
        }
        if(lock instanceof InstanceFieldRef)
        {
            if(((InstanceFieldRef)lock).getBase() instanceof FakeJimpleLocal)
                ((FakeJimpleLocal)((InstanceFieldRef)lock).getBase()).setInfo(this);
            EquivalentValue baseEqVal = la.baseFor((Ref)lock);
            if(baseEqVal == null)
            {
                printMsg((new StringBuilder()).append("Lost Object from inner Lockset (InstanceFieldRef w/ previously lost base) at ").append(stmt).toString());
                return Integer.valueOf(0);
            }
            Value base = baseEqVal.getValue();
            Integer baseGroup = addFromSubanalysis(outInfo, la, stmt, base);
            if(baseGroup.intValue() == 0)
            {
                printMsg((new StringBuilder()).append("Lost Object from inner Lockset (InstanceFieldRef w/ newly lost base) at ").append(stmt).toString());
                return Integer.valueOf(0);
            }
            outInfo.refToBaseGroup.put((Ref)lock, baseGroup);
            Value use = lock;
            if(!out.containsKey(new EquivalentValue(use)))
            {
                int newGroup = groupNum++;
                out.put(new EquivalentValue(use), Integer.valueOf(newGroup));
                return Integer.valueOf(newGroup);
            } else
            {
                return (Integer)out.get(new EquivalentValue(use));
            }
        }
        if(lock instanceof ArrayRef)
        {
            if(((ArrayRef)lock).getBase() instanceof FakeJimpleLocal)
                ((FakeJimpleLocal)((ArrayRef)lock).getBase()).setInfo(this);
            if(((ArrayRef)lock).getIndex() instanceof FakeJimpleLocal)
                ((FakeJimpleLocal)((ArrayRef)lock).getIndex()).setInfo(this);
            EquivalentValue baseEqVal = la.baseFor((Ref)lock);
            EquivalentValue indexEqVal = la.indexFor((Ref)lock);
            if(baseEqVal == null)
            {
                printMsg((new StringBuilder()).append("Lost Object from inner Lockset (InstanceFieldRef w/ previously lost base) at ").append(stmt).toString());
                return Integer.valueOf(0);
            }
            if(indexEqVal == null)
            {
                printMsg((new StringBuilder()).append("Lost Object from inner Lockset (InstanceFieldRef w/ previously lost index) at ").append(stmt).toString());
                return Integer.valueOf(0);
            }
            Value base = baseEqVal.getValue();
            Value index = indexEqVal.getValue();
            Integer baseGroup = addFromSubanalysis(outInfo, la, stmt, base);
            if(baseGroup.intValue() == 0)
            {
                printMsg((new StringBuilder()).append("Lost Object from inner Lockset (InstanceFieldRef w/ newly lost base) at ").append(stmt).toString());
                return Integer.valueOf(0);
            }
            Integer indexGroup = addFromSubanalysis(outInfo, la, stmt, index);
            if(indexGroup.intValue() == 0)
            {
                printMsg((new StringBuilder()).append("Lost Object from inner Lockset (InstanceFieldRef w/ newly lost index) at ").append(stmt).toString());
                return Integer.valueOf(0);
            }
            outInfo.refToBaseGroup.put((Ref)lock, baseGroup);
            outInfo.refToIndexGroup.put((Ref)lock, indexGroup);
            Value use = lock;
            if(!out.containsKey(new EquivalentValue(use)))
            {
                int newGroup = groupNum++;
                out.put(new EquivalentValue(use), Integer.valueOf(newGroup));
                return Integer.valueOf(newGroup);
            } else
            {
                return (Integer)out.get(new EquivalentValue(use));
            }
        }
        if(lock instanceof Constant)
        {
            Value use = lock;
            if(!out.containsKey(new EquivalentValue(use)))
            {
                int newGroup = groupNum++;
                out.put(new EquivalentValue(use), Integer.valueOf(newGroup));
                return Integer.valueOf(newGroup);
            } else
            {
                return (Integer)out.get(new EquivalentValue(use));
            }
        } else
        {
            printMsg((new StringBuilder()).append("Lost Object from inner Lockset (unknown or unhandled object type) at ").append(stmt).toString());
            return Integer.valueOf(0);
        }
    }

    protected void flowThrough(LocksetFlowInfo inInfo, Unit u, LocksetFlowInfo outInfo)
    {
        Stmt stmt;
        Map out;
label0:
        {
            List uses;
label1:
            {
                copy(inInfo, outInfo);
                stmt = (Stmt)u;
                out = outInfo.groups;
                if(tn != null && !tn.units.contains(stmt) || lostObjects)
                    break label0;
                CodeBlockRWSet stmtRW = null;
                Set allUses = new HashSet();
                RWSet stmtRead = tasea.readSet(method, stmt, tn, allUses);
                if(stmtRead != null)
                    stmtRW = (CodeBlockRWSet)stmtRead;
                RWSet stmtWrite = tasea.writeSet(method, stmt, tn, allUses);
                if(stmtWrite != null)
                    if(stmtRW != null)
                        stmtRW.union(stmtWrite);
                    else
                        stmtRW = (CodeBlockRWSet)stmtWrite;
                if(stmtRW == null || !stmtRW.hasNonEmptyIntersection(contributingRWSet))
                    break label0;
                uses = new ArrayList();
                Iterator allUsesIt = allUses.iterator();
                do
                {
                    if(!allUsesIt.hasNext())
                        break;
                    Value vEqVal = (Value)allUsesIt.next();
                    Value v = vEqVal;
                    if(stmt.containsFieldRef())
                    {
                        soot.jimple.FieldRef fr = stmt.getFieldRef();
                        if((fr instanceof InstanceFieldRef) && ((InstanceFieldRef)fr).getBase() == v)
                            v = fr;
                    }
                    if(stmt.containsArrayRef())
                    {
                        ArrayRef ar = stmt.getArrayRef();
                        if(ar.getBase() == v)
                            v = ar;
                    }
                    RWSet valRW = tasea.valueRWSet(v, method, stmt, tn);
                    if(valRW != null && valRW.hasNonEmptyIntersection(contributingRWSet))
                        uses.add(vEqVal);
                } while(true);
                if(stmt.containsInvokeExpr())
                {
                    InvokeExpr ie = stmt.getInvokeExpr();
                    SootMethod called = ie.getMethod();
                    if(called.isConcrete())
                    {
                        if(called.getDeclaringClass().toString().startsWith("java.util") || called.getDeclaringClass().toString().startsWith("java.lang"))
                        {
                            if(uses.size() <= 0)
                            {
                                printMsg((new StringBuilder()).append("Lost Object at library call at ").append(stmt).toString());
                                lostObjects = true;
                            }
                            break label1;
                        }
                        if(!analyzing.contains(called))
                        {
                            LockableReferenceAnalysis la = new LockableReferenceAnalysis(new BriefUnitGraph(called.retrieveActiveBody()));
                            List innerLockset = la.getLocksetOf(tasea, stmtRW, null);
                            if(innerLockset == null || innerLockset.size() <= 0)
                            {
                                printMsg((new StringBuilder()).append("innerLockset: ").append(innerLockset != null ? "Mysteriously Empty" : "Lost Objects").toString());
                                lostObjects = true;
                                break label1;
                            }
                            printMsg((new StringBuilder()).append("innerLockset: ").append(innerLockset.toString()).toString());
                            Iterator iterator2 = innerLockset.iterator();
                            Value lock;
                            do
                            {
                                if(!iterator2.hasNext())
                                    break label1;
                                EquivalentValue lockEqVal = (EquivalentValue)iterator2.next();
                                lock = lockEqVal.getValue();
                            } while(addFromSubanalysis(outInfo, la, stmt, lock).intValue() != 0);
                            lostObjects = true;
                            printMsg("Lost Object in addFromSubanalysis()");
                        } else
                        {
                            lostObjects = true;
                            printMsg((new StringBuilder()).append("Lost Object due to recursion ").append(stmt).toString());
                        }
                    } else
                    if(uses.size() <= 0)
                    {
                        lostObjects = true;
                        printMsg((new StringBuilder()).append("Lost Object from non-concrete method call at ").append(stmt).toString());
                    }
                } else
                if(uses.size() <= 0)
                {
                    lostObjects = true;
                    printMsg((new StringBuilder()).append("Lost Object SOMEHOW at ").append(stmt).toString());
                }
            }
            Iterator usesIt = uses.iterator();
            do
            {
                if(!usesIt.hasNext() || lostObjects)
                    break;
                Value use = (Value)usesIt.next();
                if(use instanceof InstanceFieldRef)
                {
                    InstanceFieldRef ifr = (InstanceFieldRef)use;
                    Local oldbase = (Local)ifr.getBase();
                    if(!(oldbase instanceof FakeJimpleLocal))
                    {
                        Local newbase = new FakeJimpleLocal("fakethis", oldbase.getType(), oldbase, this);
                        Value node = Jimple.v().newInstanceFieldRef(newbase, ifr.getField().makeRef());
                        EquivalentValue nodeEqVal = new EquivalentValue(node);
                        use = node;
                    }
                } else
                if(use instanceof ArrayRef)
                {
                    ArrayRef ar = (ArrayRef)use;
                    Local oldbase = (Local)ar.getBase();
                    Value oldindex = ar.getIndex();
                    if(!(oldbase instanceof FakeJimpleLocal))
                    {
                        Local newbase = new FakeJimpleLocal("fakethis", oldbase.getType(), oldbase, this);
                        Value newindex = ((Value) ((oldindex instanceof Local) ? ((Value) (new FakeJimpleLocal("fakeindex", oldindex.getType(), (Local)oldindex, this))) : oldindex));
                        Value node = Jimple.v().newArrayRef(newbase, newindex);
                        EquivalentValue nodeEqVal = new EquivalentValue(node);
                        use = node;
                    }
                }
                if(!out.containsKey(new EquivalentValue(use)))
                    out.put(new EquivalentValue(use), Integer.valueOf(groupNum++));
            } while(true);
        }
        if(graph.getBody().getUnits().getSuccOf(stmt) == begin)
            out.clear();
        if((tn == null || tn.units.contains(stmt)) && !out.isEmpty() && (stmt instanceof DefinitionStmt) && !lostObjects)
        {
            DefinitionStmt ds = (DefinitionStmt)stmt;
            EquivalentValue lvalue = new EquivalentValue(ds.getLeftOp());
            if(ds.getLeftOp() instanceof InstanceFieldRef)
            {
                InstanceFieldRef ifr = (InstanceFieldRef)ds.getLeftOp();
                Local oldbase = (Local)ifr.getBase();
                if(!(oldbase instanceof FakeJimpleLocal))
                {
                    Local newbase = new FakeJimpleLocal("fakethis", oldbase.getType(), oldbase, this);
                    Value node = Jimple.v().newInstanceFieldRef(newbase, ifr.getField().makeRef());
                    EquivalentValue nodeEqVal = new EquivalentValue(node);
                    lvalue = nodeEqVal;
                }
            } else
            if(ds.getLeftOp() instanceof ArrayRef)
            {
                ArrayRef ar = (ArrayRef)ds.getLeftOp();
                Local oldbase = (Local)ar.getBase();
                Value oldindex = ar.getIndex();
                if(!(oldbase instanceof FakeJimpleLocal))
                {
                    Local newbase = new FakeJimpleLocal("fakethis", oldbase.getType(), oldbase, this);
                    Value newindex = ((Value) ((oldindex instanceof Local) ? ((Value) (new FakeJimpleLocal("fakeindex", oldindex.getType(), (Local)oldindex, this))) : oldindex));
                    Value node = Jimple.v().newArrayRef(newbase, newindex);
                    EquivalentValue nodeEqVal = new EquivalentValue(node);
                    lvalue = nodeEqVal;
                }
            }
            EquivalentValue rvalue = new EquivalentValue(ds.getRightOp());
            if(ds.getRightOp() instanceof CastExpr)
                rvalue = new EquivalentValue(((CastExpr)ds.getRightOp()).getOp());
            else
            if(ds.getRightOp() instanceof InstanceFieldRef)
            {
                InstanceFieldRef ifr = (InstanceFieldRef)ds.getRightOp();
                Local oldbase = (Local)ifr.getBase();
                if(!(oldbase instanceof FakeJimpleLocal))
                {
                    Local newbase = new FakeJimpleLocal("fakethis", oldbase.getType(), oldbase, this);
                    Value node = Jimple.v().newInstanceFieldRef(newbase, ifr.getField().makeRef());
                    EquivalentValue nodeEqVal = new EquivalentValue(node);
                    rvalue = nodeEqVal;
                }
            } else
            if(ds.getRightOp() instanceof ArrayRef)
            {
                ArrayRef ar = (ArrayRef)ds.getRightOp();
                Local oldbase = (Local)ar.getBase();
                Value oldindex = ar.getIndex();
                if(!(oldbase instanceof FakeJimpleLocal))
                {
                    Local newbase = new FakeJimpleLocal("fakethis", oldbase.getType(), oldbase, this);
                    Value newindex = ((Value) ((oldindex instanceof Local) ? ((Value) (new FakeJimpleLocal("fakeindex", oldindex.getType(), (Local)oldindex, this))) : oldindex));
                    Value node = Jimple.v().newArrayRef(newbase, newindex);
                    EquivalentValue nodeEqVal = new EquivalentValue(node);
                    rvalue = nodeEqVal;
                }
            }
            if(out.containsKey(lvalue))
            {
                Integer lvaluevalue = (Integer)out.get(lvalue);
                if(stmt instanceof IdentityStmt)
                {
                    if(out.containsKey(rvalue))
                    {
                        Integer rvaluevalue = (Integer)out.get(rvalue);
                        Iterator iterator = out.entrySet().iterator();
                        do
                        {
                            if(!iterator.hasNext())
                                break;
                            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
                            if(entry.getValue() == lvaluevalue)
                                entry.setValue(rvaluevalue);
                        } while(true);
                        iterator = outInfo.refToBaseGroup.entrySet().iterator();
                        do
                        {
                            if(!iterator.hasNext())
                                break;
                            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
                            if(entry.getValue() == lvaluevalue)
                                entry.setValue(rvaluevalue);
                        } while(true);
                        iterator = outInfo.refToIndexGroup.entrySet().iterator();
                        do
                        {
                            if(!iterator.hasNext())
                                break;
                            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
                            if(entry.getValue() == lvaluevalue)
                                entry.setValue(rvaluevalue);
                        } while(true);
                    } else
                    {
                        out.put(rvalue, lvaluevalue);
                    }
                } else
                {
                    if(out.containsKey(rvalue))
                    {
                        Integer rvaluevalue = (Integer)out.get(rvalue);
                        Iterator iterator1 = out.entrySet().iterator();
                        do
                        {
                            if(!iterator1.hasNext())
                                break;
                            java.util.Map.Entry entry = (java.util.Map.Entry)iterator1.next();
                            if(entry.getValue() == lvaluevalue)
                                entry.setValue(rvaluevalue);
                        } while(true);
                        iterator1 = outInfo.refToBaseGroup.entrySet().iterator();
                        do
                        {
                            if(!iterator1.hasNext())
                                break;
                            java.util.Map.Entry entry = (java.util.Map.Entry)iterator1.next();
                            if(entry.getValue() == lvaluevalue)
                                entry.setValue(rvaluevalue);
                        } while(true);
                        iterator1 = outInfo.refToIndexGroup.entrySet().iterator();
                        do
                        {
                            if(!iterator1.hasNext())
                                break;
                            java.util.Map.Entry entry = (java.util.Map.Entry)iterator1.next();
                            if(entry.getValue() == lvaluevalue)
                                entry.setValue(rvaluevalue);
                        } while(true);
                    } else
                    if((rvalue.getValue() instanceof Local) || (rvalue.getValue() instanceof StaticFieldRef) || (rvalue.getValue() instanceof Constant))
                        out.put(rvalue, lvaluevalue);
                    else
                    if(rvalue.getValue() instanceof InstanceFieldRef)
                    {
                        InstanceFieldRef ifr = (InstanceFieldRef)rvalue.getValue();
                        FakeJimpleLocal newbase = (FakeJimpleLocal)ifr.getBase();
                        Local oldbase = newbase.getRealLocal();
                        out.put(rvalue, lvaluevalue);
                        Integer baseGroup;
                        if(out.containsKey(new EquivalentValue(oldbase)))
                            baseGroup = (Integer)out.get(new EquivalentValue(oldbase));
                        else
                            baseGroup = new Integer(-groupNum++);
                        if(!outInfo.refToBaseGroup.containsKey(ifr))
                            outInfo.refToBaseGroup.put(ifr, baseGroup);
                        out.put(new EquivalentValue(oldbase), baseGroup);
                    } else
                    if(rvalue.getValue() instanceof ArrayRef)
                    {
                        ArrayRef ar = (ArrayRef)rvalue.getValue();
                        FakeJimpleLocal newbase = (FakeJimpleLocal)ar.getBase();
                        Local oldbase = newbase.getRealLocal();
                        FakeJimpleLocal newindex = (ar.getIndex() instanceof FakeJimpleLocal) ? (FakeJimpleLocal)ar.getIndex() : null;
                        Value oldindex = ((Value) (newindex == null ? ar.getIndex() : ((Value) (newindex.getRealLocal()))));
                        out.put(rvalue, lvaluevalue);
                        Integer indexGroup;
                        if(out.containsKey(new EquivalentValue(oldindex)))
                            indexGroup = (Integer)out.get(new EquivalentValue(oldindex));
                        else
                            indexGroup = new Integer(-groupNum++);
                        if(!outInfo.refToIndexGroup.containsKey(ar))
                            outInfo.refToIndexGroup.put(ar, indexGroup);
                        out.put(new EquivalentValue(oldindex), indexGroup);
                        Integer baseGroup;
                        if(out.containsKey(new EquivalentValue(oldbase)))
                            baseGroup = (Integer)out.get(new EquivalentValue(oldbase));
                        else
                            baseGroup = new Integer(-groupNum++);
                        if(!outInfo.refToBaseGroup.containsKey(ar))
                            outInfo.refToBaseGroup.put(ar, baseGroup);
                        out.put(new EquivalentValue(oldbase), baseGroup);
                    } else
                    if(rvalue.getValue() instanceof AnyNewExpr)
                    {
                        printMsg((new StringBuilder()).append("Ignored Object (assigned new value) at ").append(stmt).toString());
                    } else
                    {
                        printMsg((new StringBuilder()).append("Lost Object (assigned unacceptable value) at ").append(stmt).toString());
                        lostObjects = true;
                    }
                    out.remove(lvalue);
                }
            }
        }
    }

    protected void copy(LocksetFlowInfo sourceInfo, LocksetFlowInfo destInfo)
    {
        destInfo.groups.clear();
        destInfo.groups.putAll(sourceInfo.groups);
        destInfo.refToBaseGroup.clear();
        destInfo.refToBaseGroup.putAll(sourceInfo.refToBaseGroup);
        destInfo.refToIndexGroup.clear();
        destInfo.refToIndexGroup.putAll(sourceInfo.refToIndexGroup);
    }

    protected LocksetFlowInfo newInitialFlow()
    {
        return new LocksetFlowInfo();
    }

    protected volatile void flowThrough(Object obj, Object obj1, Object obj2)
    {
        flowThrough((LocksetFlowInfo)obj, (Unit)obj1, (LocksetFlowInfo)obj2);
    }

    protected volatile void copy(Object obj, Object obj1)
    {
        copy((LocksetFlowInfo)obj, (LocksetFlowInfo)obj1);
    }

    protected volatile void merge(Object obj, Object obj1, Object obj2)
    {
        merge((LocksetFlowInfo)obj, (LocksetFlowInfo)obj1, (LocksetFlowInfo)obj2);
    }

    protected volatile Object newInitialFlow()
    {
        return newInitialFlow();
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/thread/synchronization/LockableReferenceAnalysis);
    UnitGraph graph;
    SootMethod method;
    CriticalSectionAwareSideEffectAnalysis tasea;
    RWSet contributingRWSet;
    CriticalSection tn;
    Stmt begin;
    boolean lostObjects;
    Map refToBase;
    Map refToIndex;
    static Set analyzing = new HashSet();
    static int groupNum = 1;

}
