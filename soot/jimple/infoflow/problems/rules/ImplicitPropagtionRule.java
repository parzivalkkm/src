// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImplicitPropagtionRule.java

package soot.jimple.infoflow.problems.rules;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.aliasing.Aliasing;
import soot.jimple.infoflow.collect.ConcurrentHashSet;
import soot.jimple.infoflow.collect.MyConcurrentHashMap;
import soot.jimple.infoflow.data.*;
import soot.jimple.infoflow.problems.TaintPropagationResults;
import soot.jimple.infoflow.solver.cfg.IInfoflowCFG;
import soot.jimple.infoflow.sourcesSinks.manager.ISourceSinkManager;
import soot.jimple.infoflow.sourcesSinks.manager.SinkInfo;
import soot.jimple.infoflow.util.ByReferenceBoolean;

// Referenced classes of package soot.jimple.infoflow.problems.rules:
//            AbstractTaintPropagationRule

public class ImplicitPropagtionRule extends AbstractTaintPropagationRule
{

    public ImplicitPropagtionRule(InfoflowManager manager, Abstraction zeroValue, TaintPropagationResults results)
    {
        super(manager, zeroValue, results);
    }

    public Collection propagateNormalFlow(Abstraction d1, Abstraction source, Stmt stmt, Stmt destStmt, ByReferenceBoolean killSource, ByReferenceBoolean killAll)
    {
        if(source == getZeroValue())
            return null;
        if(leavesConditionalBranch(stmt, source, killAll))
            return null;
        if(!source.isAbstractionActive())
            return null;
        if(source.getAccessPath().isEmpty())
            return null;
        Set values = new HashSet();
        if(getManager().getICFG().isExceptionalEdgeBetween(stmt, destStmt))
        {
            ValueBox box;
            for(Iterator iterator = stmt.getUseBoxes().iterator(); iterator.hasNext(); values.add(box.getValue()))
                box = (ValueBox)iterator.next();

        } else
        {
            Value condition;
            if(stmt instanceof IfStmt)
                condition = ((IfStmt)stmt).getCondition();
            else
            if(stmt instanceof LookupSwitchStmt)
                condition = ((LookupSwitchStmt)stmt).getKey();
            else
            if(stmt instanceof TableSwitchStmt)
                condition = ((TableSwitchStmt)stmt).getKey();
            else
                return null;
            if(condition instanceof Local)
            {
                values.add(condition);
            } else
            {
                ValueBox box;
                for(Iterator iterator1 = condition.getUseBoxes().iterator(); iterator1.hasNext(); values.add(box.getValue()))
                    box = (ValueBox)iterator1.next();

            }
        }
        Set res = null;
        Iterator iterator2 = values.iterator();
        do
        {
            if(!iterator2.hasNext())
                break;
            Value val = (Value)iterator2.next();
            if(!getAliasing().mayAlias(val, source.getAccessPath().getPlainValue()))
                continue;
            soot.jimple.infoflow.solver.cfg.IInfoflowCFG.UnitContainer postdom = getManager().getICFG().getPostdominatorOf(stmt);
            if(postdom.getMethod() == null && source.getTopPostdominator() != null && getManager().getICFG().getMethodOf(postdom.getUnit()) == source.getTopPostdominator().getMethod())
                continue;
            Abstraction newAbs = source.deriveConditionalAbstractionEnter(postdom, stmt);
            if(res == null)
                res = new HashSet();
            res.add(newAbs);
            break;
        } while(true);
        return res;
    }

    private boolean leavesConditionalBranch(Stmt stmt, Abstraction source, ByReferenceBoolean killAll)
    {
        if(source.isTopPostdominator(stmt))
        {
            source = source.dropTopPostdominator();
            if(source.getAccessPath().isEmpty() && source.getTopPostdominator() == null)
            {
                if(killAll != null)
                    killAll.value = true;
                return true;
            }
        }
        return false;
    }

    public Collection propagateCallFlow(Abstraction d1, Abstraction source, Stmt stmt, SootMethod dest, ByReferenceBoolean killAll)
    {
        if(source == getZeroValue())
            return null;
        if(leavesConditionalBranch(stmt, source, killAll))
            return null;
        if(implicitTargets.containsKey(stmt) && (d1 == null || ((Set)implicitTargets.get(stmt)).contains(d1)))
        {
            if(killAll != null)
                killAll.value = true;
            return null;
        }
        if(source.getAccessPath().isEmpty())
        {
            if(d1 != null)
            {
                Set callSites = (Set)implicitTargets.putIfAbsentElseGet(stmt, new ConcurrentHashSet());
                callSites.add(d1);
            }
            Abstraction abs = source.deriveConditionalAbstractionCall(stmt);
            return Collections.singleton(abs);
        }
        if(source.getTopPostdominator() != null)
        {
            if(killAll != null)
                killAll.value = true;
            return null;
        } else
        {
            return null;
        }
    }

    public Collection propagateCallToReturnFlow(Abstraction d1, Abstraction source, Stmt stmt, ByReferenceBoolean killSource, ByReferenceBoolean killAll)
    {
        if(source == getZeroValue())
            return null;
        if(leavesConditionalBranch(stmt, source, killAll))
            return null;
        if(source.isAbstractionActive())
            if(source.getAccessPath().isEmpty() || source.getTopPostdominator() != null)
            {
                SinkInfo sinkInfo = getManager().getSourceSinkManager().getSinkInfo(stmt, getManager(), null);
                if(sinkInfo != null)
                    getResults().addResult(new AbstractionAtSink(sinkInfo.getDefinition(), source, stmt));
            } else
            {
                SootMethod curMethod = (SootMethod)getManager().getICFG().getMethodOf(stmt);
                if(!curMethod.isStatic() && source.getAccessPath().getFirstField() == null && getAliasing().mayAlias(curMethod.getActiveBody().getThisLocal(), source.getAccessPath().getPlainValue()))
                {
                    SinkInfo sinkInfo = getManager().getSourceSinkManager().getSinkInfo(stmt, getManager(), null);
                    if(sinkInfo != null)
                        getResults().addResult(new AbstractionAtSink(sinkInfo.getDefinition(), source, stmt));
                }
            }
        if(stmt instanceof DefinitionStmt)
        {
            boolean implicitTaint = source.getTopPostdominator() != null && source.getTopPostdominator().getUnit() != null;
            implicitTaint |= source.getAccessPath().isEmpty();
            if(implicitTaint)
            {
                Value leftVal = ((DefinitionStmt)stmt).getLeftOp();
                if((d1 == null || d1.getAccessPath().isEmpty()) && !(leftVal instanceof FieldRef))
                {
                    return null;
                } else
                {
                    Abstraction abs = source.deriveNewAbstraction(getManager().getAccessPathFactory().createAccessPath(leftVal, true), stmt);
                    return Collections.singleton(abs);
                }
            }
        }
        return null;
    }

    public Collection propagateReturnFlow(Collection callerD1s, Abstraction source, Stmt returnStmt, Stmt retSite, Stmt callSite, ByReferenceBoolean killAll)
    {
        boolean callerD1sConditional = false;
        Iterator iterator = callerD1s.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Abstraction d1 = (Abstraction)iterator.next();
            if(!d1.getAccessPath().isEmpty())
                continue;
            callerD1sConditional = true;
            break;
        } while(true);
        if(source.getAccessPath().isEmpty())
            if((returnStmt instanceof ReturnStmt) && (((ReturnStmt)returnStmt).getOp() instanceof Constant) && (callSite instanceof DefinitionStmt))
            {
                DefinitionStmt def = (DefinitionStmt)callSite;
                AccessPath ap = getManager().getAccessPathFactory().copyWithNewValue(source.getAccessPath(), def.getLeftOp());
                Abstraction abs = source.deriveNewAbstraction(ap, returnStmt);
                Set res = new HashSet();
                res.add(abs);
                if(manager.getAliasing().canHaveAliases(def, def.getLeftOp(), abs) && !callerD1sConditional)
                {
                    Abstraction d1;
                    for(Iterator iterator1 = callerD1s.iterator(); iterator1.hasNext(); getAliasing().computeAliases(d1, returnStmt, def.getLeftOp(), res, (SootMethod)getManager().getICFG().getMethodOf(callSite), abs))
                        d1 = (Abstraction)iterator1.next();

                }
                return res;
            } else
            {
                killAll.value = true;
                return null;
            }
        if((returnStmt instanceof ReturnStmt) && (callSite instanceof DefinitionStmt))
        {
            DefinitionStmt defnStmt = (DefinitionStmt)callSite;
            Value leftOp = defnStmt.getLeftOp();
            boolean insideConditional = source.getTopPostdominator() != null || source.getAccessPath().isEmpty();
            if(insideConditional && (leftOp instanceof FieldRef))
            {
                AccessPath ap = getManager().getAccessPathFactory().copyWithNewValue(source.getAccessPath(), leftOp);
                Abstraction abs = source.deriveNewAbstraction(ap, returnStmt);
                if(abs.isImplicit() && abs.getAccessPath().isFieldRef() && !callerD1sConditional)
                {
                    Set res = new HashSet();
                    res.add(abs);
                    Abstraction d1;
                    for(Iterator iterator2 = callerD1s.iterator(); iterator2.hasNext(); getAliasing().computeAliases(d1, callSite, leftOp, res, (SootMethod)getManager().getICFG().getMethodOf(callSite), abs))
                        d1 = (Abstraction)iterator2.next();

                }
                return Collections.singleton(abs);
            }
        }
        return null;
    }

    private final MyConcurrentHashMap implicitTargets = new MyConcurrentHashMap();
}
