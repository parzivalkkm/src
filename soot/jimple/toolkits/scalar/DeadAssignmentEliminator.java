// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DeadAssignmentEliminator.java

package soot.jimple.toolkits.scalar;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.callgraph.CallGraph;
import soot.options.Options;
import soot.toolkits.scalar.*;
import soot.util.Chain;

public class DeadAssignmentEliminator extends BodyTransformer
{

    public DeadAssignmentEliminator(soot.Singletons.Global g)
    {
    }

    public static DeadAssignmentEliminator v()
    {
        return G.v().soot_jimple_toolkits_scalar_DeadAssignmentEliminator();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        boolean eliminateOnlyStackLocals = PhaseOptions.getBoolean(options, "only-stack-locals");
        Options soptions = Options.v();
        if(soptions.verbose())
            logger.debug((new StringBuilder()).append("[").append(b.getMethod().getName()).append("] Eliminating dead code...").toString());
        if(soptions.time())
            Timers.v().deadCodeTimer.start();
        Chain units = b.getUnits();
        Deque q = new ArrayDeque(units.size());
        boolean isStatic = b.getMethod().isStatic();
        boolean allEssential = true;
        boolean checkInvoke = false;
        Local thisLocal = null;
        Iterator it = units.iterator();
label0:
        do
        {
            Unit s;
            boolean isEssential;
label1:
            {
label2:
                {
                    boolean removeNop;
label3:
                    {
                        if(!it.hasNext())
                            break label0;
                        s = (Unit)it.next();
                        isEssential = true;
                        if(!(s instanceof NopStmt))
                            break label2;
                        removeNop = it.hasNext();
                        if(removeNop)
                            break label3;
                        removeNop = true;
                        Iterator iterator1 = b.getTraps().iterator();
                        Trap t;
                        do
                        {
                            if(!iterator1.hasNext())
                                break label3;
                            t = (Trap)iterator1.next();
                        } while(t.getEndUnit() != s);
                        removeNop = false;
                    }
                    if(removeNop)
                    {
                        it.remove();
                        continue;
                    }
                    break label1;
                }
                if(s instanceof AssignStmt)
                {
                    AssignStmt as = (AssignStmt)s;
                    Value lhs = as.getLeftOp();
                    Value rhs = as.getRightOp();
                    if(lhs == rhs && (lhs instanceof Local))
                    {
                        it.remove();
                        continue;
                    }
                    if((lhs instanceof Local) && (!eliminateOnlyStackLocals || ((Local)lhs).isStackLocal() || (lhs.getType() instanceof NullType)))
                    {
                        isEssential = false;
                        if(!checkInvoke)
                            checkInvoke = as.containsInvokeExpr();
                        if(rhs instanceof CastExpr)
                        {
                            CastExpr ce = (CastExpr)rhs;
                            Type t = ce.getCastType();
                            Value v = ce.getOp();
                            isEssential = !(v instanceof NullConstant) && (t instanceof RefLikeType);
                        } else
                        if((rhs instanceof InvokeExpr) || (rhs instanceof ArrayRef) || (rhs instanceof NewExpr) || (rhs instanceof NewArrayExpr) || (rhs instanceof NewMultiArrayExpr) || (rhs instanceof LengthExpr))
                            isEssential = true;
                        else
                        if(rhs instanceof FieldRef)
                        {
                            isEssential = true;
                            if(rhs instanceof InstanceFieldRef)
                            {
                                InstanceFieldRef ifr = (InstanceFieldRef)rhs;
                                if(!isStatic && thisLocal == null)
                                    thisLocal = b.getThisLocal();
                                isEssential = isStatic || thisLocal != ifr.getBase();
                            }
                        } else
                        if((rhs instanceof DivExpr) || (rhs instanceof RemExpr))
                        {
                            BinopExpr expr = (BinopExpr)rhs;
                            Type t1 = expr.getOp1().getType();
                            Type t2 = expr.getOp2().getType();
                            boolean t2Int = t2 instanceof IntType;
                            isEssential = t2Int || (t1 instanceof IntType) || (t1 instanceof LongType) || (t2 instanceof LongType) || (t1 instanceof UnknownType) || (t2 instanceof UnknownType);
                            if(isEssential && t2Int)
                            {
                                Value v = expr.getOp2();
                                if(v instanceof IntConstant)
                                {
                                    IntConstant i = (IntConstant)v;
                                    isEssential = i.value == 0;
                                } else
                                {
                                    isEssential = true;
                                }
                            }
                            if(isEssential && (t2 instanceof LongType))
                            {
                                Value v = expr.getOp2();
                                if(v instanceof LongConstant)
                                {
                                    LongConstant l = (LongConstant)v;
                                    isEssential = l.value == 0L;
                                } else
                                {
                                    isEssential = true;
                                }
                            }
                        }
                    }
                }
            }
            if(isEssential)
                q.addFirst(s);
            allEssential &= isEssential;
        } while(true);
        if(checkInvoke || !allEssential)
        {
            LocalDefs localDefs = G.v().soot_toolkits_scalar_LocalDefsFactory().newLocalDefs(b);
            if(!allEssential)
            {
                Set essential = new HashSet(units.size());
                while(!q.isEmpty()) 
                {
                    Unit s = (Unit)q.removeFirst();
                    if(essential.add(s))
                    {
                        Iterator iterator = s.getUseBoxes().iterator();
                        while(iterator.hasNext()) 
                        {
                            ValueBox box = (ValueBox)iterator.next();
                            Value v = box.getValue();
                            if(v instanceof Local)
                            {
                                Local l = (Local)v;
                                List defs = localDefs.getDefsOfAt(l, s);
                                if(defs != null)
                                    q.addAll(defs);
                            }
                        }
                    }
                }
                units.retainAll(essential);
            }
            if(checkInvoke)
            {
                LocalUses localUses = soot.toolkits.scalar.LocalUses.Factory.newLocalUses(b, localDefs);
                List postProcess = new ArrayList();
                Jimple jimple = units.iterator();
                do
                {
                    if(!jimple.hasNext())
                        break;
                    Unit u = (Unit)jimple.next();
                    if(!(u instanceof AssignStmt))
                        continue;
                    AssignStmt s = (AssignStmt)u;
                    if(!s.containsInvokeExpr())
                        continue;
                    boolean deadAssignment = true;
                    Iterator iterator3 = localUses.getUsesOf(s).iterator();
                    do
                    {
                        if(!iterator3.hasNext())
                            break;
                        UnitValueBoxPair pair = (UnitValueBoxPair)iterator3.next();
                        if(!units.contains(pair.unit))
                            continue;
                        deadAssignment = false;
                        break;
                    } while(true);
                    if(deadAssignment)
                        postProcess.add(s);
                } while(true);
                jimple = Jimple.v();
                Iterator iterator2 = postProcess.iterator();
                do
                {
                    if(!iterator2.hasNext())
                        break;
                    AssignStmt s = (AssignStmt)iterator2.next();
                    Stmt newInvoke = jimple.newInvokeStmt(s.getInvokeExpr());
                    newInvoke.addAllTagsOf(s);
                    units.swapWith(s, newInvoke);
                    if(Scene.v().hasCallGraph())
                        Scene.v().getCallGraph().swapEdgesOutOf(s, newInvoke);
                } while(true);
            }
        }
        if(soptions.time())
            Timers.v().deadCodeTimer.end();
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/scalar/DeadAssignmentEliminator);

}
