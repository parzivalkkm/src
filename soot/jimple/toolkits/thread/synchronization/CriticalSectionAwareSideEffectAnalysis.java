// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CriticalSectionAwareSideEffectAnalysis.java

package soot.jimple.toolkits.thread.synchronization;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.callgraph.*;
import soot.jimple.toolkits.pointer.*;
import soot.jimple.toolkits.thread.EncapsulatedObjectAnalysis;
import soot.jimple.toolkits.thread.ThreadLocalObjectsAnalysis;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.thread.synchronization:
//            CriticalSection, CriticalSectionVisibleEdgesPred

public class CriticalSectionAwareSideEffectAnalysis
{

    public void findNTRWSets(SootMethod method)
    {
        if(methodToNTReadSet.containsKey(method) && methodToNTWriteSet.containsKey(method))
            return;
        CodeBlockRWSet read = null;
        CodeBlockRWSet write = null;
        Iterator sIt = method.retrieveActiveBody().getUnits().iterator();
label0:
        do
        {
            Stmt s;
            boolean ignore;
label1:
            {
                if(!sIt.hasNext())
                    break label0;
                s = (Stmt)sIt.next();
                ignore = false;
                if(criticalSections == null)
                    break label1;
                Iterator tnIt = criticalSections.iterator();
                CriticalSection tn;
                do
                {
                    if(!tnIt.hasNext())
                        break label1;
                    tn = (CriticalSection)tnIt.next();
                } while(!tn.units.contains(s) && tn.prepStmt != s);
                ignore = true;
            }
            if(!ignore)
            {
                RWSet ntr = ntReadSet(method, s);
                if(ntr != null)
                {
                    if(read == null)
                        read = new CodeBlockRWSet();
                    read.union(ntr);
                }
                RWSet ntw = ntWriteSet(method, s);
                if(ntw != null)
                {
                    if(write == null)
                        write = new CodeBlockRWSet();
                    write.union(ntw);
                }
                if(s.containsInvokeExpr())
                {
                    InvokeExpr ie = s.getInvokeExpr();
                    SootMethod calledMethod = ie.getMethod();
                    if(calledMethod.getDeclaringClass().toString().startsWith("java.util") || calledMethod.getDeclaringClass().toString().startsWith("java.lang"))
                    {
                        Local base = null;
                        if(ie instanceof InstanceInvokeExpr)
                            base = (Local)((InstanceInvokeExpr)ie).getBase();
                        if(tlo == null || base == null || !tlo.isObjectThreadLocal(base, method))
                        {
                            RWSet r = approximatedReadSet(method, s, base, true);
                            if(read == null)
                                read = new CodeBlockRWSet();
                            if(r != null)
                                read.union(r);
                            RWSet w = approximatedWriteSet(method, s, base, true);
                            if(write == null)
                                write = new CodeBlockRWSet();
                            if(w != null)
                                write.union(w);
                        }
                    }
                }
            }
        } while(true);
        methodToNTReadSet.put(method, read);
        methodToNTWriteSet.put(method, write);
    }

    public void setExemptTransaction(CriticalSection tn)
    {
        tve.setExemptTransaction(tn);
    }

    public RWSet nonTransitiveReadSet(SootMethod method)
    {
        findNTRWSets(method);
        return (RWSet)methodToNTReadSet.get(method);
    }

    public RWSet nonTransitiveWriteSet(SootMethod method)
    {
        findNTRWSets(method);
        return (RWSet)methodToNTWriteSet.get(method);
    }

    public CriticalSectionAwareSideEffectAnalysis(PointsToAnalysis pa, CallGraph cg, Collection criticalSections, ThreadLocalObjectsAnalysis tlo)
    {
        methodToNTReadSet = new HashMap();
        methodToNTWriteSet = new HashMap();
        rwsetcount = 0;
        RCache = new HashMap();
        WCache = new HashMap();
        this.pa = pa;
        this.cg = cg;
        tve = new CriticalSectionVisibleEdgesPred(criticalSections);
        tt = new TransitiveTargets(cg, new Filter(tve));
        normaltt = new TransitiveTargets(cg, null);
        normalsea = new SideEffectAnalysis(pa, cg);
        this.criticalSections = criticalSections;
        eoa = new EncapsulatedObjectAnalysis();
        this.tlo = tlo;
        sigBlacklist = new Vector();
        sigReadGraylist = new Vector();
        sigWriteGraylist = new Vector();
        subSigBlacklist = new Vector();
    }

    private RWSet ntReadSet(SootMethod method, Stmt stmt)
    {
        if(stmt instanceof AssignStmt)
        {
            AssignStmt a = (AssignStmt)stmt;
            Value r = a.getRightOp();
            if(r instanceof NewExpr)
                return null;
            else
                return addValue(r, method, stmt);
        } else
        {
            return null;
        }
    }

    public RWSet approximatedReadSet(SootMethod method, Stmt stmt, Value specialRead, boolean allFields)
    {
        CodeBlockRWSet ret = new CodeBlockRWSet();
        if(specialRead != null)
            if(specialRead instanceof Local)
            {
                Local vLocal = (Local)specialRead;
                PointsToSet base = pa.reachingObjects(vLocal);
                Type pType = vLocal.getType();
                if(pType instanceof RefType)
                {
                    SootClass baseTypeClass = ((RefType)pType).getSootClass();
                    if(!baseTypeClass.isInterface())
                    {
                        List baseClasses = Scene.v().getActiveHierarchy().getSuperclassesOfIncluding(baseTypeClass);
                        if(!baseClasses.contains(RefType.v("java.lang.Exception").getSootClass()))
                        {
                            for(Iterator iterator = baseClasses.iterator(); iterator.hasNext();)
                            {
                                SootClass baseClass = (SootClass)iterator.next();
                                Iterator baseFieldIt = baseClass.getFields().iterator();
                                while(baseFieldIt.hasNext()) 
                                {
                                    SootField baseField = (SootField)baseFieldIt.next();
                                    if(!baseField.isStatic())
                                        ret.addFieldRef(base, baseField);
                                }
                            }

                        }
                    }
                }
                if(!allFields)
                {
                    CodeBlockRWSet allRW = ret;
                    ret = new CodeBlockRWSet();
                    RWSet normalRW;
                    if(RCache.containsKey(stmt))
                    {
                        normalRW = (RWSet)RCache.get(stmt);
                    } else
                    {
                        normalRW = normalsea.readSet(method, stmt);
                        RCache.put(stmt, normalRW);
                    }
                    if(normalRW != null)
                    {
                        Iterator fieldsIt = normalRW.getFields().iterator();
                        do
                        {
                            if(!fieldsIt.hasNext())
                                break;
                            Object field = fieldsIt.next();
                            if(allRW.containsField(field))
                            {
                                PointsToSet otherBase = normalRW.getBaseForField(field);
                                if(otherBase instanceof FullObjectSet)
                                    ret.addFieldRef(otherBase, field);
                                else
                                if(base.hasNonEmptyIntersection(otherBase))
                                    ret.addFieldRef(base, field);
                            }
                        } while(true);
                    }
                }
            } else
            if(specialRead instanceof FieldRef)
                ret.union(addValue(specialRead, method, stmt));
        if(stmt.containsInvokeExpr())
        {
            int argCount = stmt.getInvokeExpr().getArgCount();
            for(int i = 0; i < argCount; i++)
                ret.union(addValue(stmt.getInvokeExpr().getArg(i), method, stmt));

        }
        if(stmt instanceof AssignStmt)
        {
            AssignStmt a = (AssignStmt)stmt;
            Value r = a.getRightOp();
            ret.union(addValue(r, method, stmt));
        }
        return ret;
    }

    public RWSet readSet(SootMethod method, Stmt stmt, CriticalSection tn, Set uses)
    {
        boolean ignore = false;
        if(stmt.containsInvokeExpr())
        {
            InvokeExpr ie = stmt.getInvokeExpr();
            SootMethod calledMethod = ie.getMethod();
            if(!(ie instanceof StaticInvokeExpr) && (ie instanceof InstanceInvokeExpr))
                if(calledMethod.getSubSignature().startsWith("void <init>") && eoa.isInitMethodPureOnObject(calledMethod))
                    ignore = true;
                else
                if(tlo != null && !tlo.hasNonThreadLocalEffects(method, ie))
                    ignore = true;
        }
        boolean inaccessibleUses = false;
        RWSet ret = new CodeBlockRWSet();
        tve.setExemptTransaction(tn);
        Iterator targets = tt.iterator(stmt);
        do
        {
            if(ignore || !targets.hasNext())
                break;
            SootMethod target = (SootMethod)targets.next();
            if(target.isConcrete() && !target.getDeclaringClass().toString().startsWith("java.util") && !target.getDeclaringClass().toString().startsWith("java.lang"))
            {
                RWSet ntr = nonTransitiveReadSet(target);
                if(ntr != null)
                    ret.union(ntr);
            }
        } while(true);
        RWSet ntr = ntReadSet(method, stmt);
        if(!inaccessibleUses && ntr != null && (stmt instanceof AssignStmt))
        {
            AssignStmt a = (AssignStmt)stmt;
            Value r = a.getRightOp();
            if(r instanceof InstanceFieldRef)
                uses.add(((InstanceFieldRef)r).getBase());
            else
            if(r instanceof StaticFieldRef)
                uses.add(r);
            else
            if(r instanceof ArrayRef)
                uses.add(((ArrayRef)r).getBase());
        }
        ret.union(ntr);
        if(stmt.containsInvokeExpr())
        {
            InvokeExpr ie = stmt.getInvokeExpr();
            SootMethod calledMethod = ie.getMethod();
            if(calledMethod.getDeclaringClass().toString().startsWith("java.util") || calledMethod.getDeclaringClass().toString().startsWith("java.lang"))
            {
                Local base = null;
                if(ie instanceof InstanceInvokeExpr)
                    base = (Local)((InstanceInvokeExpr)ie).getBase();
                if(tlo == null || base == null || !tlo.isObjectThreadLocal(base, method))
                {
                    RWSet r = approximatedReadSet(method, stmt, base, true);
                    if(r != null)
                        ret.union(r);
                    int argCount = stmt.getInvokeExpr().getArgCount();
                    for(int i = 0; i < argCount; i++)
                        uses.add(ie.getArg(i));

                    if(base != null)
                        uses.add(base);
                }
            }
        }
        return ret;
    }

    private RWSet ntWriteSet(SootMethod method, Stmt stmt)
    {
        if(stmt instanceof AssignStmt)
        {
            AssignStmt a = (AssignStmt)stmt;
            Value l = a.getLeftOp();
            return addValue(l, method, stmt);
        } else
        {
            return null;
        }
    }

    public RWSet approximatedWriteSet(SootMethod method, Stmt stmt, Value v, boolean allFields)
    {
        CodeBlockRWSet ret = new CodeBlockRWSet();
        if(v != null)
            if(v instanceof Local)
            {
                Local vLocal = (Local)v;
                PointsToSet base = pa.reachingObjects(vLocal);
                Type pType = vLocal.getType();
                if(pType instanceof RefType)
                {
                    SootClass baseTypeClass = ((RefType)pType).getSootClass();
                    if(!baseTypeClass.isInterface())
                    {
                        List baseClasses = Scene.v().getActiveHierarchy().getSuperclassesOfIncluding(baseTypeClass);
                        if(!baseClasses.contains(RefType.v("java.lang.Exception").getSootClass()))
                        {
                            for(Iterator iterator = baseClasses.iterator(); iterator.hasNext();)
                            {
                                SootClass baseClass = (SootClass)iterator.next();
                                Iterator baseFieldIt = baseClass.getFields().iterator();
                                while(baseFieldIt.hasNext()) 
                                {
                                    SootField baseField = (SootField)baseFieldIt.next();
                                    if(!baseField.isStatic())
                                        ret.addFieldRef(base, baseField);
                                }
                            }

                        }
                    }
                }
                if(!allFields)
                {
                    CodeBlockRWSet allRW = ret;
                    ret = new CodeBlockRWSet();
                    RWSet normalRW;
                    if(WCache.containsKey(stmt))
                    {
                        normalRW = (RWSet)WCache.get(stmt);
                    } else
                    {
                        normalRW = normalsea.writeSet(method, stmt);
                        WCache.put(stmt, normalRW);
                    }
                    if(normalRW != null)
                    {
                        Iterator fieldsIt = normalRW.getFields().iterator();
                        do
                        {
                            if(!fieldsIt.hasNext())
                                break;
                            Object field = fieldsIt.next();
                            if(allRW.containsField(field))
                            {
                                PointsToSet otherBase = normalRW.getBaseForField(field);
                                if(otherBase instanceof FullObjectSet)
                                    ret.addFieldRef(otherBase, field);
                                else
                                if(base.hasNonEmptyIntersection(otherBase))
                                    ret.addFieldRef(base, field);
                            }
                        } while(true);
                    }
                }
            } else
            if(v instanceof FieldRef)
                ret.union(addValue(v, method, stmt));
        if(stmt instanceof AssignStmt)
        {
            AssignStmt a = (AssignStmt)stmt;
            Value l = a.getLeftOp();
            ret.union(addValue(l, method, stmt));
        }
        return ret;
    }

    public RWSet writeSet(SootMethod method, Stmt stmt, CriticalSection tn, Set uses)
    {
        boolean ignore = false;
        if(stmt.containsInvokeExpr())
        {
            InvokeExpr ie = stmt.getInvokeExpr();
            SootMethod calledMethod = ie.getMethod();
            if(!(ie instanceof StaticInvokeExpr) && (ie instanceof InstanceInvokeExpr))
                if(calledMethod.getSubSignature().startsWith("void <init>") && eoa.isInitMethodPureOnObject(calledMethod))
                    ignore = true;
                else
                if(tlo != null && !tlo.hasNonThreadLocalEffects(method, ie))
                    ignore = true;
        }
        boolean inaccessibleUses = false;
        RWSet ret = new CodeBlockRWSet();
        tve.setExemptTransaction(tn);
        Iterator targets = tt.iterator(stmt);
        do
        {
            if(ignore || !targets.hasNext())
                break;
            SootMethod target = (SootMethod)targets.next();
            if(target.isConcrete() && !target.getDeclaringClass().toString().startsWith("java.util") && !target.getDeclaringClass().toString().startsWith("java.lang"))
            {
                RWSet ntw = nonTransitiveWriteSet(target);
                if(ntw != null)
                    ret.union(ntw);
            }
        } while(true);
        RWSet ntw = ntWriteSet(method, stmt);
        if(!inaccessibleUses && ntw != null && (stmt instanceof AssignStmt))
        {
            AssignStmt a = (AssignStmt)stmt;
            Value l = a.getLeftOp();
            if(l instanceof InstanceFieldRef)
                uses.add(((InstanceFieldRef)l).getBase());
            else
            if(l instanceof StaticFieldRef)
                uses.add(l);
            else
            if(l instanceof ArrayRef)
                uses.add(((ArrayRef)l).getBase());
        }
        ret.union(ntw);
        if(stmt.containsInvokeExpr())
        {
            InvokeExpr ie = stmt.getInvokeExpr();
            SootMethod calledMethod = ie.getMethod();
            if(calledMethod.getDeclaringClass().toString().startsWith("java.util") || calledMethod.getDeclaringClass().toString().startsWith("java.lang"))
            {
                Local base = null;
                if(ie instanceof InstanceInvokeExpr)
                    base = (Local)((InstanceInvokeExpr)ie).getBase();
                if(tlo == null || base == null || !tlo.isObjectThreadLocal(base, method))
                {
                    RWSet w = approximatedWriteSet(method, stmt, base, true);
                    if(w != null)
                        ret.union(w);
                    if(base != null)
                        uses.add(base);
                }
            }
        }
        return ret;
    }

    public RWSet valueRWSet(Value v, SootMethod m, Stmt s, CriticalSection tn)
    {
        RWSet ret = null;
        if(tlo != null)
            if(v instanceof InstanceFieldRef)
            {
                InstanceFieldRef ifr = (InstanceFieldRef)v;
                if(m.isConcrete() && !m.isStatic() && m.retrieveActiveBody().getThisLocal().equivTo(ifr.getBase()) && tlo.isObjectThreadLocal(ifr, m))
                    return null;
                if(tlo.isObjectThreadLocal(ifr.getBase(), m))
                    return null;
            } else
            if((v instanceof ArrayRef) && tlo.isObjectThreadLocal(((ArrayRef)v).getBase(), m))
                return null;
        if(v instanceof InstanceFieldRef)
        {
            InstanceFieldRef ifr = (InstanceFieldRef)v;
            PointsToSet base = pa.reachingObjects((Local)ifr.getBase());
            ret = new StmtRWSet();
            ret.addFieldRef(base, ifr.getField());
        } else
        if(v instanceof StaticFieldRef)
        {
            StaticFieldRef sfr = (StaticFieldRef)v;
            ret = new StmtRWSet();
            ret.addGlobal(sfr.getField());
        } else
        if(v instanceof ArrayRef)
        {
            ArrayRef ar = (ArrayRef)v;
            PointsToSet base = pa.reachingObjects((Local)ar.getBase());
            ret = new StmtRWSet();
            ret.addFieldRef(base, "ARRAY_ELEMENTS_NODE");
        } else
        if(v instanceof Local)
        {
            Local vLocal = (Local)v;
            PointsToSet base = pa.reachingObjects(vLocal);
            ret = new CodeBlockRWSet();
            CodeBlockRWSet stmtRW = new CodeBlockRWSet();
            RWSet rSet = readSet(m, s, tn, new HashSet());
            if(rSet != null)
                stmtRW.union(rSet);
            RWSet wSet = writeSet(m, s, tn, new HashSet());
            if(wSet != null)
                stmtRW.union(wSet);
            Iterator fieldsIt = stmtRW.getFields().iterator();
            do
            {
                if(!fieldsIt.hasNext())
                    break;
                Object field = fieldsIt.next();
                PointsToSet fieldBase = stmtRW.getBaseForField(field);
                if(base.hasNonEmptyIntersection(fieldBase))
                    ret.addFieldRef(base, field);
            } while(true);
        } else
        {
            return null;
        }
        return ret;
    }

    protected RWSet addValue(Value v, SootMethod m, Stmt s)
    {
        RWSet ret = null;
        if(tlo != null)
            if(v instanceof InstanceFieldRef)
            {
                InstanceFieldRef ifr = (InstanceFieldRef)v;
                if(m.isConcrete() && !m.isStatic() && m.retrieveActiveBody().getThisLocal().equivTo(ifr.getBase()) && tlo.isObjectThreadLocal(ifr, m))
                    return null;
                if(tlo.isObjectThreadLocal(ifr.getBase(), m))
                    return null;
            } else
            if((v instanceof ArrayRef) && tlo.isObjectThreadLocal(((ArrayRef)v).getBase(), m))
                return null;
        if(v instanceof InstanceFieldRef)
        {
            InstanceFieldRef ifr = (InstanceFieldRef)v;
            Local baseLocal = (Local)ifr.getBase();
            PointsToSet base = pa.reachingObjects(baseLocal);
            if(baseLocal.getType() instanceof RefType)
            {
                SootClass baseClass = ((RefType)baseLocal.getType()).getSootClass();
                if(Scene.v().getActiveHierarchy().isClassSubclassOfIncluding(baseClass, RefType.v("java.lang.Exception").getSootClass()))
                    return null;
            }
            ret = new StmtRWSet();
            ret.addFieldRef(base, ifr.getField());
        } else
        if(v instanceof StaticFieldRef)
        {
            StaticFieldRef sfr = (StaticFieldRef)v;
            ret = new StmtRWSet();
            ret.addGlobal(sfr.getField());
        } else
        if(v instanceof ArrayRef)
        {
            ArrayRef ar = (ArrayRef)v;
            PointsToSet base = pa.reachingObjects((Local)ar.getBase());
            ret = new StmtRWSet();
            ret.addFieldRef(base, "ARRAY_ELEMENTS_NODE");
        }
        return ret;
    }

    public String toString()
    {
        return (new StringBuilder()).append("TransactionAwareSideEffectAnalysis: PA=").append(pa).append(" CG=").append(cg).toString();
    }

    PointsToAnalysis pa;
    CallGraph cg;
    Map methodToNTReadSet;
    Map methodToNTWriteSet;
    int rwsetcount;
    CriticalSectionVisibleEdgesPred tve;
    TransitiveTargets tt;
    TransitiveTargets normaltt;
    SideEffectAnalysis normalsea;
    Collection criticalSections;
    EncapsulatedObjectAnalysis eoa;
    ThreadLocalObjectsAnalysis tlo;
    public Vector sigBlacklist;
    public Vector sigReadGraylist;
    public Vector sigWriteGraylist;
    public Vector subSigBlacklist;
    private HashMap RCache;
    private HashMap WCache;
}
