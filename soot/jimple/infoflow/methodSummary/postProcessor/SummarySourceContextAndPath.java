// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SummarySourceContextAndPath.java

package soot.jimple.infoflow.methodSummary.postProcessor;

import heros.solver.Pair;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.*;
import soot.jimple.infoflow.methodSummary.util.AliasUtils;
import soot.jimple.infoflow.solver.cfg.IInfoflowCFG;
import soot.jimple.infoflow.taintWrappers.IReversibleTaintWrapper;
import soot.jimple.infoflow.taintWrappers.ITaintPropagationWrapper;
import soot.jimple.infoflow.util.BaseSelector;
import soot.jimple.infoflow.util.extensiblelist.ExtensibleList;

// Referenced classes of package soot.jimple.infoflow.methodSummary.postProcessor:
//            InvalidPathBuilderStateException, SummaryPathBuilderContext

class SummarySourceContextAndPath extends SourceContextAndPath
{

    public SummarySourceContextAndPath(InfoflowManager manager, AccessPath value, Stmt stmt, boolean isAlias, AccessPath curAP, List callees, SummaryPathBuilderContext context)
    {
        super(null, value, stmt);
        this.manager = manager;
        this.isAlias = isAlias;
        this.curAP = curAP;
        this.callees = callees;
        this.context = context;
    }

    public SummarySourceContextAndPath(InfoflowManager manager, AccessPath value, Stmt stmt, AccessPath curAP, boolean isAlias, int depth, List callees, 
            Object userData, SummaryPathBuilderContext context)
    {
        super(null, value, stmt, userData);
        this.manager = manager;
        this.isAlias = isAlias;
        this.curAP = curAP;
        this.callees = new ArrayList(callees);
        this.depth = depth;
        this.context = context;
    }

    public SourceContextAndPath extendPath(Abstraction abs, soot.jimple.infoflow.InfoflowConfiguration.PathConfiguration pathConfig)
    {
        SummarySourceContextAndPath scap;
        Stmt stmt;
        Stmt callSite;
        boolean matched;
label0:
        {
            Value newBase;
            boolean found;
label1:
            {
                if(abs == null)
                    return this;
                if(abs.getCurrentStmt() == null && abs.getCorrespondingCallSite() == null)
                    return this;
                if(abs.getSourceContext() != null)
                    return this;
                scap = clone();
                if(abs.getCorrespondingCallSite() != null && abs.getCorrespondingCallSite() != abs.getCurrentStmt())
                {
                    if(scap.callStack == null)
                        scap.callStack = new ExtensibleList();
                    else
                    if(!scap.callStack.isEmpty() && scap.callStack.getFirstSlow() == abs.getCorrespondingCallSite())
                        return null;
                    scap.callStack = scap.callStack.add(abs.getCorrespondingCallSite());
                }
                stmt = abs.getCurrentStmt();
                callSite = abs.getCorrespondingCallSite();
                matched = false;
                if(stmt == null && abs.getSourceContext() != null)
                {
                    scap.curAP = abs.getSourceContext().getAccessPath();
                    scap.validate();
                    return scap;
                }
                if(!stmt.containsInvokeExpr())
                    break label0;
                if(abs.getCorrespondingCallSite() != abs.getCurrentStmt())
                {
                    Pair pathAndItem = scap.popTopCallStackItem();
                    if(pathAndItem != null)
                    {
                        Stmt topCallStackItem = (Stmt)pathAndItem.getO2();
                        if(topCallStackItem != abs.getCurrentStmt())
                            return null;
                    }
                } else
                if(context != null)
                {
                    ITaintPropagationWrapper taintWrapper = context.getTaintWrapper();
                    if(taintWrapper != null && (taintWrapper instanceof IReversibleTaintWrapper))
                    {
                        IReversibleTaintWrapper reversibleWrapper = (IReversibleTaintWrapper)taintWrapper;
                        Set previousAbstractions = reversibleWrapper.getInverseTaintsForMethod(stmt, null, abs);
                        if(previousAbstractions != null && !previousAbstractions.isEmpty())
                        {
                            Iterator iterator2 = previousAbstractions.iterator();
                            do
                            {
                                if(!iterator2.hasNext())
                                    break;
                                Abstraction prevAbs = (Abstraction)iterator2.next();
                                if(prevAbs != abs)
                                {
                                    scap.curAP = prevAbs.getAccessPath();
                                    matched = true;
                                }
                            } while(true);
                        }
                    }
                }
                if(matched || callSite != stmt)
                    break label0;
                newBase = abs.getPredecessor() == null ? ((Value) (abs.getAccessPath().getPlainValue())) : ((Value) (abs.getPredecessor().getAccessPath().getPlainValue()));
                found = false;
                try
                {
                    Iterator iterator1 = stmt.getUseAndDefBoxes().iterator();
                    ValueBox vb;
                    do
                    {
                        if(!iterator1.hasNext())
                            break label1;
                        vb = (ValueBox)iterator1.next();
                    } while(vb.getValue() != scap.curAP.getPlainValue());
                    found = true;
                }
                catch(ConcurrentModificationException ex)
                {
                    logger.error(String.format("Found a glitch in Soot for statement %s", new Object[] {
                        stmt
                    }), ex);
                    throw ex;
                }
            }
            if(found)
            {
                AccessPath newAP = null;
                if((newBase.getType() instanceof PrimType) || (curAP.getBaseType() instanceof PrimType))
                    newAP = manager.getAccessPathFactory().createAccessPath(newBase, true);
                else
                    newAP = manager.getAccessPathFactory().copyWithNewValue(scap.curAP, newBase);
                if(newAP != null)
                {
                    scap.curAP = newAP;
                    scap.depth--;
                    matched = true;
                }
            }
        }
        if(matched)
        {
            scap.validate();
            return scap;
        }
        if(stmt.containsInvokeExpr())
        {
            Collection curCallees = scap.callees.isEmpty() ? null : ((Collection) (Collections.singleton(scap.callees.remove(0))));
            if(curCallees == null)
                curCallees = manager.getICFG().getCalleesOfCallAt(stmt);
            Iterator iterator = curCallees.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                SootMethod callee = (SootMethod)iterator.next();
                if(!callee.isConcrete())
                    continue;
                AccessPath newAP = mapAccessPathBackIntoCaller(scap.curAP, stmt, callee);
                if(newAP == null)
                    continue;
                scap.curAP = newAP;
                scap.depth--;
                matched = true;
                break;
            } while(true);
            if(!matched)
                return null;
        } else
        if(callSite != null && callSite.containsInvokeExpr())
        {
            SootMethod callee = (SootMethod)manager.getICFG().getMethodOf(stmt);
            scap.callees.add(0, callee);
            AccessPath newAP = mapAccessPathIntoCallee(scap.curAP, stmt, callSite, callee, !abs.isAbstractionActive());
            if(newAP != null)
            {
                scap.curAP = newAP;
                scap.depth++;
                matched = true;
            } else
            {
                return null;
            }
        } else
        if(stmt instanceof AssignStmt)
        {
            AssignStmt assignStmt = (AssignStmt)stmt;
            Value leftOp = BaseSelector.selectBase(assignStmt.getLeftOp(), false);
            Value rightOp = BaseSelector.selectBase(assignStmt.getRightOp(), false);
            if((leftOp instanceof Local) && leftOp == scap.curAP.getPlainValue() && !assignStmt.containsInvokeExpr())
            {
                Value rightOps[] = BaseSelector.selectBaseList(assignStmt.getRightOp(), false);
                Value rop = null;
                if(rightOps.length == 1)
                    rop = rightOps[0];
                else
                if(abs.getPredecessor() != null)
                {
                    Value base = abs.getPredecessor().getAccessPath().getPlainValue();
                    Value avalue[] = rightOps;
                    int i = avalue.length;
                    int k = 0;
                    do
                    {
                        if(k >= i)
                            break;
                        Value rv = avalue[k];
                        if(base == rv)
                        {
                            rop = rv;
                            break;
                        }
                        k++;
                    } while(true);
                }
                AccessPath newAP = null;
                if(assignStmt.getRightOp() instanceof NewArrayExpr)
                    newAP = manager.getAccessPathFactory().createAccessPath(rop, false);
                else
                    newAP = manager.getAccessPathFactory().copyWithNewValue(scap.curAP, rop, null, false);
                if(newAP != null)
                {
                    scap.curAP = newAP;
                    matched = true;
                }
            } else
            if(assignStmt.getLeftOp() instanceof InstanceFieldRef)
            {
                InstanceFieldRef ifref = (InstanceFieldRef)assignStmt.getLeftOp();
                AccessPath matchedAP = matchAccessPath(scap.curAP, ifref.getBase(), ifref.getField());
                if(matchedAP != null)
                {
                    AccessPath newAP = manager.getAccessPathFactory().copyWithNewValue(matchedAP, assignStmt.getRightOp(), matchedAP.getFirstFieldType(), true);
                    if(newAP != null)
                    {
                        scap.curAP = newAP;
                        matched = true;
                    }
                }
            }
            if(matched)
            {
                scap.validate();
                return scap;
            }
            if(abs.isAbstractionActive())
                return null;
            if((rightOp instanceof Local) && rightOp == scap.curAP.getPlainValue() && !assignStmt.containsInvokeExpr() && !(assignStmt.getRightOp() instanceof LengthExpr))
            {
                Value leftOps[] = BaseSelector.selectBaseList(assignStmt.getLeftOp(), false);
                Value lop = null;
                if(leftOps.length == 1)
                    lop = leftOps[0];
                else
                if(abs.getPredecessor() != null)
                {
                    Value base = abs.getPredecessor().getAccessPath().getPlainValue();
                    Value avalue1[] = leftOps;
                    int j = avalue1.length;
                    int l = 0;
                    do
                    {
                        if(l >= j)
                            break;
                        Value rv = avalue1[l];
                        if(base == rv)
                        {
                            lop = rv;
                            break;
                        }
                        l++;
                    } while(true);
                }
                scap.curAP = manager.getAccessPathFactory().copyWithNewValue(scap.curAP, lop, null, false);
                matched = true;
            } else
            if(assignStmt.getRightOp() instanceof InstanceFieldRef)
            {
                InstanceFieldRef ifref = (InstanceFieldRef)assignStmt.getRightOp();
                AccessPath matchedAP = matchAccessPath(scap.curAP, ifref.getBase(), ifref.getField());
                if(matchedAP != null)
                {
                    scap.curAP = manager.getAccessPathFactory().copyWithNewValue(matchedAP, assignStmt.getLeftOp(), matchedAP.getFirstFieldType(), true);
                    matched = true;
                }
            }
        }
        scap.isAlias &= AliasUtils.canAccessPathHaveAliases(scap.curAP);
        if(matched)
        {
            scap.validate();
            return scap;
        } else
        {
            return null;
        }
    }

    private void validate()
    {
        if(curAP == null)
            throw new InvalidPathBuilderStateException("No current access path");
        else
            return;
    }

    private AccessPath matchAccessPath(AccessPath curAP, Value base, SootField field)
    {
label0:
        {
            if(curAP.getPlainValue() != base)
                return null;
            if(curAP.isLocal() && (curAP.getTaintSubFields() || field == null))
                return manager.getAccessPathFactory().createAccessPath(base, new SootField[] {
                    field
                }, true);
            if(!curAP.isInstanceFieldRef())
                break label0;
            if(curAP.getFirstField() == field)
                return curAP;
            Collection bases = manager.getAccessPathFactory().getBaseForType(base.getType());
            if(bases == null)
                break label0;
            Iterator iterator = bases.iterator();
            soot.jimple.infoflow.data.AccessPathFactory.BasePair xbase;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                xbase = (soot.jimple.infoflow.data.AccessPathFactory.BasePair)iterator.next();
            } while(xbase.getFields()[0] != field);
            SootField cutFields[] = new SootField[curAP.getFieldCount() + xbase.getFields().length];
            Type cutFieldTypes[] = new Type[cutFields.length];
            System.arraycopy(xbase.getFields(), 0, cutFields, 0, xbase.getFields().length);
            System.arraycopy(curAP.getFields(), 0, cutFields, xbase.getFields().length, curAP.getFieldCount());
            System.arraycopy(xbase.getTypes(), 0, cutFieldTypes, 0, xbase.getTypes().length);
            System.arraycopy(curAP.getFieldTypes(), 0, cutFieldTypes, xbase.getFields().length, curAP.getFieldCount());
            return manager.getAccessPathFactory().createAccessPath(curAP.getPlainValue(), cutFields, curAP.getBaseType(), cutFieldTypes, curAP.getTaintSubFields(), false, false, curAP.getArrayTaintType());
        }
        return null;
    }

    private AccessPath mapAccessPathIntoCallee(AccessPath curAP, Stmt stmt, Stmt callSite, SootMethod callee, boolean isBackwards)
    {
        InvokeExpr iexpr = callSite.getInvokeExpr();
        SootMethod targetMethod = iexpr.getMethod();
        if(stmt instanceof ReturnStmt)
        {
            ReturnStmt retStmt = (ReturnStmt)stmt;
            if((callSite instanceof AssignStmt) && ((AssignStmt)callSite).getLeftOp() == curAP.getPlainValue())
                return manager.getAccessPathFactory().copyWithNewValue(curAP, retStmt.getOp());
        }
        if(!callee.isStatic() && (iexpr instanceof InstanceInvokeExpr))
        {
            InstanceInvokeExpr iiExpr = (InstanceInvokeExpr)iexpr;
            if(iiExpr.getBase() == curAP.getPlainValue())
            {
                Local thisLocal = callee.getActiveBody().getThisLocal();
                return manager.getAccessPathFactory().copyWithNewValue(curAP, thisLocal);
            }
        }
        if(!curAP.isLocal() || isBackwards)
            if(isThreadCall(targetMethod, callee) || isDoPrivilegedCall(targetMethod, callee))
            {
                if(iexpr.getArgCount() == 1 && iexpr.getArg(0) == curAP.getPlainValue())
                {
                    Local thisLocal = callee.getActiveBody().getThisLocal();
                    return manager.getAccessPathFactory().copyWithNewValue(curAP, thisLocal);
                }
            } else
            {
                for(int i = 0; i < iexpr.getArgCount(); i++)
                    if(iexpr.getArg(i) == curAP.getPlainValue())
                    {
                        Local paramLocal = callee.getActiveBody().getParameterLocal(i);
                        return manager.getAccessPathFactory().copyWithNewValue(curAP, paramLocal);
                    }

            }
        if(!curAP.isLocal() && !isBackwards)
        {
            SootMethod curMethod = (SootMethod)manager.getICFG().getMethodOf(stmt);
            if(isThreadCall(targetMethod, callee) || isDoPrivilegedCall(targetMethod, callee))
            {
                Local thisLocal = curMethod.getActiveBody().getThisLocal();
                if(iexpr.getArgCount() == 1 && thisLocal == curAP.getPlainValue())
                    return manager.getAccessPathFactory().copyWithNewValue(curAP, iexpr.getArg(0), curMethod.getParameterType(0), false);
            } else
            {
                for(int i = 0; i < iexpr.getArgCount(); i++)
                {
                    Local paramLocal = curMethod.getActiveBody().getParameterLocal(i);
                    if(paramLocal == curAP.getPlainValue())
                        return manager.getAccessPathFactory().copyWithNewValue(curAP, iexpr.getArg(i), curMethod.getParameterType(i), false);
                }

            }
        }
        return null;
    }

    private AccessPath mapAccessPathBackIntoCaller(AccessPath curAP, Stmt stmt, SootMethod callee)
    {
        boolean matched = false;
        if(callee.isStaticInitializer())
            return null;
        Local thisLocal = callee.isStatic() ? null : callee.getActiveBody().getThisLocal();
        SootMethod targetMethod = stmt.getInvokeExpr().getMethod();
        if(isThreadCall(targetMethod, callee) || isDoPrivilegedCall(targetMethod, callee))
            if(curAP.getPlainValue() == thisLocal)
                return manager.getAccessPathFactory().copyWithNewValue(curAP, stmt.getInvokeExpr().getArg(0));
            else
                return null;
        if(!callee.getSubSignature().equals(targetMethod.getSubSignature()) && !isThreadCall(targetMethod, callee))
        {
            logger.warn(String.format("Invalid callee on stack. Caller was %s, callee was %s", new Object[] {
                stmt.getInvokeExpr().getMethod().getSubSignature(), callee
            }));
            return null;
        }
        for(int i = 0; i < stmt.getInvokeExpr().getArgCount(); i++)
        {
            Local paramLocal = callee.getActiveBody().getParameterLocal(i);
            if(paramLocal != curAP.getPlainValue())
                continue;
            if(stmt.getInvokeExpr().getArg(i) instanceof Constant)
                return null;
            AccessPath newAP = manager.getAccessPathFactory().copyWithNewValue(curAP, stmt.getInvokeExpr().getArg(i));
            if(newAP != null)
            {
                curAP = newAP;
                matched = true;
            }
        }

        if(!callee.isStatic() && (stmt.getInvokeExpr() instanceof InstanceInvokeExpr) && thisLocal == curAP.getPlainValue())
        {
            AccessPath newAP = manager.getAccessPathFactory().copyWithNewValue(curAP, ((InstanceInvokeExpr)stmt.getInvokeExpr()).getBase());
            if(newAP != null)
            {
                curAP = newAP;
                matched = true;
            }
        }
        if(matched)
            return curAP;
        if(stmt instanceof AssignStmt)
        {
            AssignStmt assign = (AssignStmt)stmt;
            Iterator iterator = callee.getActiveBody().getUnits().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Unit u = (Unit)iterator.next();
                if(u instanceof ReturnStmt)
                {
                    ReturnStmt rStmt = (ReturnStmt)u;
                    if(rStmt.getOp() == curAP.getPlainValue())
                    {
                        AccessPath newAP = manager.getAccessPathFactory().copyWithNewValue(curAP, assign.getLeftOp());
                        if(newAP != null)
                        {
                            curAP = newAP;
                            matched = true;
                        }
                    }
                }
            } while(true);
        }
        return matched ? curAP : null;
    }

    private boolean isDoPrivilegedCall(SootMethod targetMethod, SootMethod callee)
    {
        return targetMethod.getName().equals("doPrivileged") && !callee.isStatic();
    }

    private boolean isThreadCall(SootMethod callSite, SootMethod callee)
    {
        if(callee.getName().equals("run") && !callee.isStatic())
        {
            String callSiteName = callSite.getName();
            return callSiteName.equals("start") || callSiteName.equals("post");
        } else
        {
            return false;
        }
    }

    public synchronized SummarySourceContextAndPath clone()
    {
        SummarySourceContextAndPath scap = new SummarySourceContextAndPath(manager, getAccessPath(), getStmt(), curAP, isAlias, depth, new ArrayList(callees), getUserData(), context);
        if(callStack != null)
            scap.callStack = new ExtensibleList(callStack);
        if(path != null)
            scap.path = new ExtensibleList(path);
        return scap;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        result = 31 * result + (callees != null ? callees.hashCode() : 0);
        result = 31 * result + (manager != null ? manager.hashCode() : 0);
        result = 31 * result + (curAP != null ? curAP.hashCode() : 0);
        result = 31 * result + (isAlias ? 1231 : '\u04D5');
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!super.equals(obj))
            return false;
        if(getClass() != obj.getClass())
            return false;
        SummarySourceContextAndPath other = (SummarySourceContextAndPath)obj;
        if(callees == null)
        {
            if(other.callees != null)
                return false;
        } else
        if(!callees.equals(other.callees))
            return false;
        if(manager == null)
        {
            if(other.manager != null)
                return false;
        } else
        if(!manager.equals(other.manager))
            return false;
        if(curAP == null)
        {
            if(other.curAP != null)
                return false;
        } else
        if(!curAP.equals(other.curAP))
            return false;
        return isAlias == other.isAlias;
    }

    public AccessPath getCurrentAccessPath()
    {
        return curAP;
    }

    public boolean getIsAlias()
    {
        return isAlias;
    }

    public int getDepth()
    {
        return depth;
    }

    public volatile SourceContextAndPath clone()
    {
        return clone();
    }

    public volatile SourceContext clone()
    {
        return clone();
    }

    public volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/infoflow/methodSummary/postProcessor/SummarySourceContextAndPath);
    private final InfoflowManager manager;
    private boolean isAlias;
    private AccessPath curAP;
    private int depth;
    private final List callees;
    private final SummaryPathBuilderContext context;

}
