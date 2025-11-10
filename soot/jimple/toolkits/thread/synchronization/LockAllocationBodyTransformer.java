// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LockAllocationBodyTransformer.java

package soot.jimple.toolkits.thread.synchronization;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.infoflow.FakeJimpleLocal;
import soot.toolkits.scalar.FlowSet;
import soot.toolkits.scalar.Pair;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.thread.synchronization:
//            CriticalSectionGroup, SynchronizedRegionFlowPair, SynchronizedRegion, LockableReferenceAnalysis, 
//            NewStaticLock, DeadlockAvoidanceEdge, CriticalSection

public class LockAllocationBodyTransformer extends BodyTransformer
{

    private LockAllocationBodyTransformer()
    {
    }

    public static LockAllocationBodyTransformer v()
    {
        return instance;
    }

    protected void internalTransform(Body b, String phase, Map opts)
    {
        throw new RuntimeException("Not Supported");
    }

    protected void internalTransform(Body b, FlowSet fs, List groups, boolean insertedGlobalLock[])
    {
        JimpleBody j = (JimpleBody)b;
        SootMethod thisMethod = b.getMethod();
        PatchingChain units = b.getUnits();
        Iterator unitIt = units.iterator();
        Unit firstUnit = j.getFirstNonIdentityStmt();
        Unit lastUnit = units.getLast();
        Local lockObj[] = new Local[groups.size()];
        boolean addedLocalLockObj[] = new boolean[groups.size()];
        SootField globalLockObj[] = new SootField[groups.size()];
        for(int i = 1; i < groups.size(); i++)
        {
            lockObj[i] = Jimple.v().newLocal((new StringBuilder()).append("lockObj").append(i).toString(), RefType.v("java.lang.Object"));
            addedLocalLockObj[i] = false;
            globalLockObj[i] = null;
        }

        for(int i = 1; i < groups.size(); i++)
        {
            CriticalSectionGroup tnGroup = (CriticalSectionGroup)groups.get(i);
            if(tnGroup.useDynamicLock || tnGroup.useLocksets)
                continue;
            if(!insertedGlobalLock[i])
            {
                try
                {
                    globalLockObj[i] = Scene.v().getMainClass().getFieldByName((new StringBuilder()).append("globalLockObj").append(i).toString());
                }
                catch(RuntimeException re)
                {
                    globalLockObj[i] = Scene.v().makeSootField((new StringBuilder()).append("globalLockObj").append(i).toString(), RefType.v("java.lang.Object"), 9);
                    Scene.v().getMainClass().addField(globalLockObj[i]);
                }
                insertedGlobalLock[i] = true;
            } else
            {
                globalLockObj[i] = Scene.v().getMainClass().getFieldByName((new StringBuilder()).append("globalLockObj").append(i).toString());
            }
        }

        if(!addedGlobalLockDefs)
        {
            SootClass mainClass = Scene.v().getMainClass();
            SootMethod clinitMethod = null;
            JimpleBody clinitBody = null;
            Stmt firstStmt = null;
            boolean addingNewClinit = !mainClass.declaresMethod("void <clinit>()");
            if(addingNewClinit)
            {
                clinitMethod = Scene.v().makeSootMethod("<clinit>", new ArrayList(), VoidType.v(), 9);
                clinitBody = Jimple.v().newBody(clinitMethod);
                clinitMethod.setActiveBody(clinitBody);
                mainClass.addMethod(clinitMethod);
            } else
            {
                clinitMethod = mainClass.getMethod("void <clinit>()");
                clinitBody = (JimpleBody)clinitMethod.getActiveBody();
                firstStmt = clinitBody.getFirstNonIdentityStmt();
            }
            PatchingChain clinitUnits = clinitBody.getUnits();
            for(int i = 1; i < groups.size(); i++)
            {
                CriticalSectionGroup tnGroup = (CriticalSectionGroup)groups.get(i);
                if(tnGroup.useDynamicLock || tnGroup.useLocksets)
                    continue;
                clinitBody.getLocals().add(lockObj[i]);
                Stmt newStmt = Jimple.v().newAssignStmt(lockObj[i], Jimple.v().newNewExpr(RefType.v("java.lang.Object")));
                if(addingNewClinit)
                    clinitUnits.add(newStmt);
                else
                    clinitUnits.insertBeforeNoRedirect(newStmt, firstStmt);
                SootClass objectClass = Scene.v().loadClassAndSupport("java.lang.Object");
                RefType type = RefType.v(objectClass);
                SootMethod initMethod = objectClass.getMethod("void <init>()");
                Stmt initStmt = Jimple.v().newInvokeStmt(Jimple.v().newSpecialInvokeExpr(lockObj[i], initMethod.makeRef(), Collections.EMPTY_LIST));
                if(addingNewClinit)
                    clinitUnits.add(initStmt);
                else
                    clinitUnits.insertBeforeNoRedirect(initStmt, firstStmt);
                Stmt assignStmt = Jimple.v().newAssignStmt(Jimple.v().newStaticFieldRef(globalLockObj[i].makeRef()), lockObj[i]);
                if(addingNewClinit)
                    clinitUnits.add(assignStmt);
                else
                    clinitUnits.insertBeforeNoRedirect(assignStmt, firstStmt);
            }

            if(addingNewClinit)
                clinitUnits.add(Jimple.v().newReturnVoidStmt());
            addedGlobalLockDefs = true;
        }
        int tempNum = 1;
        Iterator fsIt = fs.iterator();
        Stmt newPrep = null;
        while(fsIt.hasNext()) 
        {
            CriticalSection tn = ((SynchronizedRegionFlowPair)fsIt.next()).tn;
            if(tn.setNumber != -1)
            {
                if(tn.wholeMethod)
                    thisMethod.setModifiers(thisMethod.getModifiers() & 0xffffffdf);
                Local clo = null;
                SynchronizedRegion csr = null;
                int lockNum = 0;
                for(boolean moreLocks = true; moreLocks; lockNum++)
                {
                    if(tn.group.useDynamicLock)
                    {
                        Value lock = getLockFor((EquivalentValue)tn.lockObject);
                        if(lock instanceof Ref)
                        {
                            if(lock instanceof InstanceFieldRef)
                            {
                                InstanceFieldRef ifr = (InstanceFieldRef)lock;
                                if(ifr.getBase() instanceof FakeJimpleLocal)
                                    lock = reconstruct(b, units, ifr, tn.entermonitor == null ? tn.beginning : tn.entermonitor, tn.entermonitor != null);
                            }
                            if(!b.getLocals().contains(lockObj[tn.setNumber]))
                                b.getLocals().add(lockObj[tn.setNumber]);
                            newPrep = Jimple.v().newAssignStmt(lockObj[tn.setNumber], lock);
                            if(tn.wholeMethod)
                                units.insertBeforeNoRedirect(newPrep, firstUnit);
                            else
                                units.insertBefore(newPrep, tn.entermonitor);
                            clo = lockObj[tn.setNumber];
                        } else
                        if(lock instanceof Local)
                            clo = (Local)lock;
                        else
                            throw new RuntimeException((new StringBuilder()).append("Unknown type of lock (").append(lock).append("): expected Ref or Local").toString());
                        csr = tn;
                        moreLocks = false;
                    } else
                    if(tn.group.useLocksets)
                    {
                        Value lock = getLockFor((EquivalentValue)tn.lockset.get(lockNum));
                        if(lock instanceof FieldRef)
                        {
                            if(lock instanceof InstanceFieldRef)
                            {
                                InstanceFieldRef ifr = (InstanceFieldRef)lock;
                                if(ifr.getBase() instanceof FakeJimpleLocal)
                                    lock = reconstruct(b, units, ifr, tn.entermonitor == null ? tn.beginning : tn.entermonitor, tn.entermonitor != null);
                            }
                            Local lockLocal = Jimple.v().newLocal((new StringBuilder()).append("locksetObj").append(tempNum).toString(), RefType.v("java.lang.Object"));
                            tempNum++;
                            b.getLocals().add(lockLocal);
                            newPrep = Jimple.v().newAssignStmt(lockLocal, lock);
                            if(tn.entermonitor != null)
                                units.insertBefore(newPrep, tn.entermonitor);
                            else
                                units.insertBeforeNoRedirect(newPrep, tn.beginning);
                            clo = lockLocal;
                        } else
                        if(lock instanceof Local)
                            clo = (Local)lock;
                        else
                            throw new RuntimeException((new StringBuilder()).append("Unknown type of lock (").append(lock).append("): expected FieldRef or Local").toString());
                        if(lockNum + 1 >= tn.lockset.size())
                            moreLocks = false;
                        else
                            moreLocks = true;
                        if(lockNum > 0)
                        {
                            SynchronizedRegion nsr = new SynchronizedRegion();
                            nsr.beginning = csr.beginning;
                            Stmt earlyExitmonitor;
                            for(Iterator iterator2 = csr.earlyEnds.iterator(); iterator2.hasNext(); nsr.earlyEnds.add(new Pair(earlyExitmonitor, null)))
                            {
                                Pair earlyEnd = (Pair)iterator2.next();
                                earlyExitmonitor = (Stmt)earlyEnd.getO2();
                            }

                            nsr.last = csr.last;
                            if(csr.end != null)
                            {
                                Stmt endExitmonitor = (Stmt)csr.end.getO2();
                                nsr.after = endExitmonitor;
                            }
                            csr = nsr;
                        } else
                        {
                            csr = tn;
                        }
                    } else
                    {
                        if(!addedLocalLockObj[tn.setNumber])
                            b.getLocals().add(lockObj[tn.setNumber]);
                        addedLocalLockObj[tn.setNumber] = true;
                        newPrep = Jimple.v().newAssignStmt(lockObj[tn.setNumber], Jimple.v().newStaticFieldRef(globalLockObj[tn.setNumber].makeRef()));
                        if(tn.wholeMethod)
                            units.insertBeforeNoRedirect(newPrep, firstUnit);
                        else
                            units.insertBefore(newPrep, tn.entermonitor);
                        clo = lockObj[tn.setNumber];
                        csr = tn;
                        moreLocks = false;
                    }
                    if(csr.prepStmt == null);
                    Stmt newEntermonitor = Jimple.v().newEnterMonitorStmt(clo);
                    if(csr.entermonitor != null)
                    {
                        units.insertBefore(newEntermonitor, csr.entermonitor);
                        units.remove(csr.entermonitor);
                        csr.entermonitor = newEntermonitor;
                    } else
                    {
                        units.insertBeforeNoRedirect(newEntermonitor, csr.beginning);
                        csr.entermonitor = newEntermonitor;
                    }
                    List newEarlyEnds = new ArrayList();
                    for(Iterator iterator3 = csr.earlyEnds.iterator(); iterator3.hasNext();)
                    {
                        Pair end = (Pair)iterator3.next();
                        Stmt earlyEnd = (Stmt)end.getO1();
                        Stmt exitmonitor = (Stmt)end.getO2();
                        Stmt newExitmonitor = Jimple.v().newExitMonitorStmt(clo);
                        if(exitmonitor != null)
                        {
                            if(newPrep != null)
                            {
                                Stmt tmp = (Stmt)newPrep.clone();
                                units.insertBefore(tmp, exitmonitor);
                            }
                            units.insertBefore(newExitmonitor, exitmonitor);
                            units.remove(exitmonitor);
                            newEarlyEnds.add(new Pair(earlyEnd, newExitmonitor));
                        } else
                        {
                            if(newPrep != null)
                            {
                                Stmt tmp = (Stmt)newPrep.clone();
                                units.insertBefore(tmp, earlyEnd);
                            }
                            units.insertBefore(newExitmonitor, earlyEnd);
                            newEarlyEnds.add(new Pair(earlyEnd, newExitmonitor));
                        }
                    }

                    csr.earlyEnds = newEarlyEnds;
                    Stmt newExitmonitor;
                    if(csr.after != null)
                    {
                        newExitmonitor = Jimple.v().newExitMonitorStmt(clo);
                        if(csr.end != null)
                        {
                            Stmt exitmonitor = (Stmt)csr.end.getO2();
                            if(newPrep != null)
                            {
                                Stmt tmp = (Stmt)newPrep.clone();
                                units.insertBefore(tmp, exitmonitor);
                            }
                            units.insertBefore(newExitmonitor, exitmonitor);
                            units.remove(exitmonitor);
                            csr.end = new Pair(csr.end.getO1(), newExitmonitor);
                        } else
                        {
                            if(newPrep != null)
                            {
                                Stmt tmp = (Stmt)newPrep.clone();
                                units.insertBefore(tmp, csr.after);
                            }
                            units.insertBefore(newExitmonitor, csr.after);
                            Stmt newGotoStmt = Jimple.v().newGotoStmt(csr.after);
                            units.insertBeforeNoRedirect(newGotoStmt, csr.after);
                            csr.end = new Pair(newGotoStmt, newExitmonitor);
                            csr.last = newGotoStmt;
                        }
                    }
                    newExitmonitor = Jimple.v().newExitMonitorStmt(clo);
                    if(csr.exceptionalEnd != null)
                    {
                        Stmt exitmonitor = (Stmt)csr.exceptionalEnd.getO2();
                        if(newPrep != null)
                        {
                            Stmt tmp = (Stmt)newPrep.clone();
                            units.insertBefore(tmp, exitmonitor);
                        }
                        units.insertBefore(newExitmonitor, exitmonitor);
                        units.remove(exitmonitor);
                        csr.exceptionalEnd = new Pair(csr.exceptionalEnd.getO1(), newExitmonitor);
                        continue;
                    }
                    Stmt lastEnd = null;
                    if(csr.end != null)
                    {
                        lastEnd = (Stmt)csr.end.getO1();
                    } else
                    {
                        Iterator iterator4 = csr.earlyEnds.iterator();
                        do
                        {
                            if(!iterator4.hasNext())
                                break;
                            Pair earlyEnd = (Pair)iterator4.next();
                            Stmt end = (Stmt)earlyEnd.getO1();
                            if(lastEnd == null || units.contains(lastEnd) && units.contains(end) && units.follows(end, lastEnd))
                                lastEnd = end;
                        } while(true);
                    }
                    if(csr.last == null)
                        csr.last = lastEnd;
                    if(lastEnd == null)
                        throw new RuntimeException("Lock Region has no ends!  Where should we put the exception handling???");
                    Local throwableLocal = Jimple.v().newLocal((new StringBuilder()).append("throwableLocal").append(throwableNum++).toString(), RefType.v("java.lang.Throwable"));
                    b.getLocals().add(throwableLocal);
                    Stmt newCatch = Jimple.v().newIdentityStmt(throwableLocal, Jimple.v().newCaughtExceptionRef());
                    if(csr.last == null)
                        throw new RuntimeException("WHY IS clr.last NULL???");
                    if(newCatch == null)
                        throw new RuntimeException("WHY IS newCatch NULL???");
                    units.insertAfter(newCatch, csr.last);
                    units.insertAfter(newExitmonitor, newCatch);
                    Stmt newThrow = Jimple.v().newThrowStmt(throwableLocal);
                    units.insertAfter(newThrow, newExitmonitor);
                    SootClass throwableClass = Scene.v().loadClassAndSupport("java.lang.Throwable");
                    b.getTraps().addFirst(Jimple.v().newTrap(throwableClass, newExitmonitor, newThrow, newCatch));
                    b.getTraps().addFirst(Jimple.v().newTrap(throwableClass, csr.beginning, lastEnd, newCatch));
                    csr.exceptionalEnd = new Pair(newThrow, newExitmonitor);
                }

                Stmt sNotify;
                for(Iterator iterator = tn.notifys.iterator(); iterator.hasNext(); units.remove(sNotify))
                {
                    Unit uNotify = (Unit)iterator.next();
                    sNotify = (Stmt)uNotify;
                    Stmt newNotify = Jimple.v().newInvokeStmt(Jimple.v().newVirtualInvokeExpr(clo, sNotify.getInvokeExpr().getMethodRef().declaringClass().getMethod("void notifyAll()").makeRef(), Collections.EMPTY_LIST));
                    if(newPrep != null)
                    {
                        Stmt tmp = (Stmt)newPrep.clone();
                        units.insertBefore(tmp, sNotify);
                        units.insertBefore(newNotify, tmp);
                    } else
                    {
                        units.insertBefore(newNotify, sNotify);
                    }
                    redirectTraps(b, sNotify, newNotify);
                }

                Iterator iterator1 = tn.waits.iterator();
                while(iterator1.hasNext()) 
                {
                    Unit uWait = (Unit)iterator1.next();
                    Stmt sWait = (Stmt)uWait;
                    ((InstanceInvokeExpr)sWait.getInvokeExpr()).setBase(clo);
                    if(newPrep != null)
                        units.insertBefore((Stmt)newPrep.clone(), sWait);
                }
            }
        }
    }

    public InstanceFieldRef reconstruct(Body b, PatchingChain units, InstanceFieldRef lock, Stmt insertBefore, boolean redirect)
    {
        logger.debug((new StringBuilder()).append("Reconstructing ").append(lock).toString());
        if(!(lock.getBase() instanceof FakeJimpleLocal))
        {
            logger.debug("  base is not a FakeJimpleLocal");
            return lock;
        }
        FakeJimpleLocal fakeBase = (FakeJimpleLocal)lock.getBase();
        if(!(fakeBase.getInfo() instanceof LockableReferenceAnalysis))
            throw new RuntimeException((new StringBuilder()).append("InstanceFieldRef cannot be reconstructed due to missing LocksetAnalysis info: ").append(lock).toString());
        LockableReferenceAnalysis la = (LockableReferenceAnalysis)fakeBase.getInfo();
        EquivalentValue baseEqVal = la.baseFor(lock);
        if(baseEqVal == null)
            throw new RuntimeException("InstanceFieldRef cannot be reconstructed due to lost base from Lockset");
        Value base = baseEqVal.getValue();
        Local baseLocal;
        if(base instanceof InstanceFieldRef)
        {
            Value newBase = reconstruct(b, units, (InstanceFieldRef)base, insertBefore, redirect);
            baseLocal = Jimple.v().newLocal((new StringBuilder()).append("baseLocal").append(baseLocalNum++).toString(), newBase.getType());
            b.getLocals().add(baseLocal);
            Stmt baseAssign = Jimple.v().newAssignStmt(baseLocal, newBase);
            if(redirect)
                units.insertBefore(baseAssign, insertBefore);
            else
                units.insertBeforeNoRedirect(baseAssign, insertBefore);
        } else
        if(base instanceof Local)
            baseLocal = (Local)base;
        else
            throw new RuntimeException((new StringBuilder()).append("InstanceFieldRef cannot be reconstructed because it's base is of an unsupported type").append(base.getType()).append(": ").append(base).toString());
        InstanceFieldRef newLock = Jimple.v().newInstanceFieldRef(baseLocal, lock.getField().makeRef());
        logger.debug((new StringBuilder()).append("  as ").append(newLock).toString());
        return newLock;
    }

    public static Value getLockFor(EquivalentValue lockEqVal)
    {
        Value lock = lockEqVal.getValue();
        if(lock instanceof InstanceFieldRef)
            return lock;
        if(lock instanceof ArrayRef)
            return ((ArrayRef)lock).getBase();
        if(lock instanceof Local)
            return lock;
        if((lock instanceof StaticFieldRef) || (lock instanceof NewStaticLock))
        {
            if(lockEqValToLock.containsKey(lockEqVal))
                return (Value)lockEqValToLock.get(lockEqVal);
            SootClass lockClass = null;
            if(lock instanceof StaticFieldRef)
            {
                StaticFieldRef sfrLock = (StaticFieldRef)lock;
                lockClass = sfrLock.getField().getDeclaringClass();
            } else
            if(lock instanceof NewStaticLock)
            {
                DeadlockAvoidanceEdge dae = (DeadlockAvoidanceEdge)lock;
                lockClass = dae.getLockClass();
            }
            SootMethod clinitMethod = null;
            JimpleBody clinitBody = null;
            Stmt firstStmt = null;
            boolean addingNewClinit = !lockClass.declaresMethod("void <clinit>()");
            if(addingNewClinit)
            {
                clinitMethod = Scene.v().makeSootMethod("<clinit>", new ArrayList(), VoidType.v(), 9);
                clinitBody = Jimple.v().newBody(clinitMethod);
                clinitMethod.setActiveBody(clinitBody);
                lockClass.addMethod(clinitMethod);
            } else
            {
                clinitMethod = lockClass.getMethod("void <clinit>()");
                clinitBody = (JimpleBody)clinitMethod.getActiveBody();
                firstStmt = clinitBody.getFirstNonIdentityStmt();
            }
            PatchingChain clinitUnits = clinitBody.getUnits();
            Local lockLocal = Jimple.v().newLocal((new StringBuilder()).append("objectLockLocal").append(lockNumber).toString(), RefType.v("java.lang.Object"));
            clinitBody.getLocals().add(lockLocal);
            Stmt newStmt = Jimple.v().newAssignStmt(lockLocal, Jimple.v().newNewExpr(RefType.v("java.lang.Object")));
            if(addingNewClinit)
                clinitUnits.add(newStmt);
            else
                clinitUnits.insertBeforeNoRedirect(newStmt, firstStmt);
            SootClass objectClass = Scene.v().loadClassAndSupport("java.lang.Object");
            RefType type = RefType.v(objectClass);
            SootMethod initMethod = objectClass.getMethod("void <init>()");
            Stmt initStmt = Jimple.v().newInvokeStmt(Jimple.v().newSpecialInvokeExpr(lockLocal, initMethod.makeRef(), Collections.EMPTY_LIST));
            if(addingNewClinit)
                clinitUnits.add(initStmt);
            else
                clinitUnits.insertBeforeNoRedirect(initStmt, firstStmt);
            SootField actualLockObject = Scene.v().makeSootField((new StringBuilder()).append("objectLockGlobal").append(lockNumber).toString(), RefType.v("java.lang.Object"), 9);
            lockNumber++;
            lockClass.addField(actualLockObject);
            StaticFieldRef actualLockSfr = Jimple.v().newStaticFieldRef(actualLockObject.makeRef());
            Stmt assignStmt = Jimple.v().newAssignStmt(actualLockSfr, lockLocal);
            if(addingNewClinit)
                clinitUnits.add(assignStmt);
            else
                clinitUnits.insertBeforeNoRedirect(assignStmt, firstStmt);
            if(addingNewClinit)
                clinitUnits.add(Jimple.v().newReturnVoidStmt());
            lockEqValToLock.put(lockEqVal, actualLockSfr);
            return actualLockSfr;
        } else
        {
            throw new RuntimeException((new StringBuilder()).append("Unknown type of lock (").append(lock).append("): expected FieldRef, ArrayRef, or Local").toString());
        }
    }

    public void redirectTraps(Body b, Unit oldUnit, Unit newUnit)
    {
        Chain traps = b.getTraps();
        Iterator iterator = traps.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Trap trap = (Trap)iterator.next();
            if(trap.getHandlerUnit() == oldUnit)
                trap.setHandlerUnit(newUnit);
            if(trap.getBeginUnit() == oldUnit)
                trap.setBeginUnit(newUnit);
            if(trap.getEndUnit() == oldUnit)
                trap.setEndUnit(newUnit);
        } while(true);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/thread/synchronization/LockAllocationBodyTransformer);
    private static final LockAllocationBodyTransformer instance = new LockAllocationBodyTransformer();
    private static boolean addedGlobalLockDefs = false;
    private static int throwableNum = 0;
    static int baseLocalNum = 0;
    static int lockNumber = 0;
    static Map lockEqValToLock = new HashMap();

}
