// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexIfTransformer.java

package soot.dexpler;

import java.util.*;
import soot.*;
import soot.dexpler.tags.ObjectOpTag;
import soot.jimple.*;
import soot.jimple.internal.AbstractInstanceInvokeExpr;
import soot.jimple.internal.AbstractInvokeExpr;

// Referenced classes of package soot.dexpler:
//            AbstractNullTransformer, DexDefUseAnalysis

public class DexIfTransformer extends AbstractNullTransformer
{

    public DexIfTransformer()
    {
        doBreak = false;
        l = null;
    }

    public static DexIfTransformer v()
    {
        return new DexIfTransformer();
    }

    protected void internalTransform(final Body body, String phaseName, Map options)
    {
        DexDefUseAnalysis localDefs = new DexDefUseAnalysis(body);
        Set ifSet = getNullIfCandidates(body);
        for(Iterator iterator = ifSet.iterator(); iterator.hasNext();)
        {
            IfStmt ifs = (IfStmt)iterator.next();
            ConditionExpr ifCondition = (ConditionExpr)ifs.getCondition();
            Local twoIfLocals[] = {
                (Local)ifCondition.getOp1(), (Local)ifCondition.getOp2()
            };
            usedAsObject = false;
            Local alocal[] = twoIfLocals;
            int i = alocal.length;
            int j = 0;
            do
            {
                if(j >= i)
                    break;
                Local loc = alocal[j];
                Set defs = localDefs.collectDefinitionsWithAliases(loc);
                doBreak = false;
                Iterator iterator2 = defs.iterator();
                do
                {
                    if(!iterator2.hasNext())
                        break;
                    Unit u = (Unit)iterator2.next();
                    if(u instanceof DefinitionStmt)
                        this.l = (Local)((DefinitionStmt)u).getLeftOp();
                    else
                        throw new RuntimeException((new StringBuilder()).append("ERROR: def can not be something else than Assign or Identity statement! (def: ").append(u).append(" class: ").append(u.getClass()).append("").toString());
                    u.apply(new AbstractStmtSwitch() {

                        public void caseAssignStmt(AssignStmt stmt)
                        {
                            Value r = stmt.getRightOp();
                            if(r instanceof FieldRef)
                            {
                                usedAsObject = AbstractNullTransformer.isObject(((FieldRef)r).getFieldRef().type());
                                if(usedAsObject)
                                    doBreak = true;
                                return;
                            }
                            if(r instanceof ArrayRef)
                            {
                                ArrayRef ar = (ArrayRef)r;
                                if(ar.getType() instanceof UnknownType)
                                    usedAsObject = stmt.hasTag("ObjectOpTag");
                                else
                                    usedAsObject = AbstractNullTransformer.isObject(ar.getType());
                                if(usedAsObject)
                                    doBreak = true;
                                return;
                            }
                            if((r instanceof StringConstant) || (r instanceof NewExpr) || (r instanceof NewArrayExpr))
                            {
                                usedAsObject = true;
                                if(usedAsObject)
                                    doBreak = true;
                                return;
                            }
                            if(r instanceof CastExpr)
                            {
                                usedAsObject = AbstractNullTransformer.isObject(((CastExpr)r).getCastType());
                                if(usedAsObject)
                                    doBreak = true;
                                return;
                            }
                            if(r instanceof InvokeExpr)
                            {
                                usedAsObject = AbstractNullTransformer.isObject(((InvokeExpr)r).getType());
                                if(usedAsObject)
                                    doBreak = true;
                                return;
                            }
                            if(r instanceof LengthExpr)
                            {
                                usedAsObject = false;
                                if(usedAsObject)
                                    doBreak = true;
                                return;
                            } else
                            {
                                return;
                            }
                        }

                        public void caseIdentityStmt(IdentityStmt stmt)
                        {
                            if(stmt.getLeftOp() == l)
                            {
                                usedAsObject = AbstractNullTransformer.isObject(stmt.getRightOp().getType());
                                if(usedAsObject)
                                    doBreak = true;
                                return;
                            } else
                            {
                                return;
                            }
                        }

                        final DexIfTransformer this$0;

            
            {
                this.this$0 = DexIfTransformer.this;
                super();
            }
                    }
);
                    if(doBreak)
                        break;
                    Iterator iterator4 = localDefs.getUsesOf(this.l).iterator();
                    do
                    {
                        if(!iterator4.hasNext())
                            break;
                        Unit use = (Unit)iterator4.next();
                        use.apply(new AbstractStmtSwitch() {

                            private boolean examineInvokeExpr(InvokeExpr e)
                            {
                                List args = e.getArgs();
                                List argTypes = e.getMethodRef().parameterTypes();
                                if(!$assertionsDisabled && args.size() != argTypes.size())
                                    throw new AssertionError();
                                for(int i = 0; i < args.size(); i++)
                                    if(args.get(i) == l && AbstractNullTransformer.isObject((Type)argTypes.get(i)))
                                        return true;

                                SootMethodRef sm = e.getMethodRef();
                                if(!sm.isStatic() && (e instanceof AbstractInvokeExpr))
                                {
                                    AbstractInstanceInvokeExpr aiiexpr = (AbstractInstanceInvokeExpr)e;
                                    Value b = aiiexpr.getBase();
                                    if(b == l)
                                        return true;
                                }
                                return false;
                            }

                            public void caseInvokeStmt(InvokeStmt stmt)
                            {
                                InvokeExpr e = stmt.getInvokeExpr();
                                usedAsObject = examineInvokeExpr(e);
                                if(usedAsObject)
                                    doBreak = true;
                            }

                            public void caseAssignStmt(AssignStmt stmt)
                            {
                                Value left = stmt.getLeftOp();
                                Value r = stmt.getRightOp();
                                if((left instanceof ArrayRef) && ((ArrayRef)left).getIndex() == DexIfTransformer.this.l)
                                    return;
                                if(stmt.getRightOp() == DexIfTransformer.this.l)
                                {
                                    Value l = stmt.getLeftOp();
                                    if((l instanceof StaticFieldRef) && AbstractNullTransformer.isObject(((StaticFieldRef)l).getFieldRef().type()))
                                    {
                                        usedAsObject = true;
                                        doBreak = true;
                                        return;
                                    }
                                    if((l instanceof InstanceFieldRef) && AbstractNullTransformer.isObject(((InstanceFieldRef)l).getFieldRef().type()))
                                    {
                                        usedAsObject = true;
                                        doBreak = true;
                                        return;
                                    }
                                    if(l instanceof ArrayRef)
                                    {
                                        Type aType = ((ArrayRef)l).getType();
                                        if(aType instanceof UnknownType)
                                            usedAsObject = stmt.hasTag("ObjectOpTag");
                                        else
                                            usedAsObject = AbstractNullTransformer.isObject(aType);
                                        if(usedAsObject)
                                            doBreak = true;
                                        return;
                                    }
                                }
                                if(r instanceof FieldRef)
                                {
                                    usedAsObject = true;
                                    doBreak = true;
                                    return;
                                }
                                if(r instanceof ArrayRef)
                                {
                                    ArrayRef ar = (ArrayRef)r;
                                    if(ar.getBase() == DexIfTransformer.this.l)
                                    {
                                        usedAsObject = true;
                                        doBreak = true;
                                    } else
                                    {
                                        usedAsObject = false;
                                    }
                                    return;
                                }
                                if((r instanceof StringConstant) || (r instanceof NewExpr))
                                    throw new RuntimeException((new StringBuilder()).append("NOT POSSIBLE StringConstant or NewExpr at ").append(stmt).toString());
                                if(r instanceof NewArrayExpr)
                                {
                                    usedAsObject = false;
                                    if(usedAsObject)
                                        doBreak = true;
                                    return;
                                }
                                if(r instanceof CastExpr)
                                {
                                    usedAsObject = AbstractNullTransformer.isObject(((CastExpr)r).getCastType());
                                    if(usedAsObject)
                                        doBreak = true;
                                    return;
                                }
                                if(r instanceof InvokeExpr)
                                {
                                    usedAsObject = examineInvokeExpr((InvokeExpr)stmt.getRightOp());
                                    if(usedAsObject)
                                        doBreak = true;
                                    return;
                                }
                                if(r instanceof LengthExpr)
                                {
                                    usedAsObject = true;
                                    if(usedAsObject)
                                        doBreak = true;
                                    return;
                                }
                                if(r instanceof BinopExpr)
                                {
                                    usedAsObject = false;
                                    if(usedAsObject)
                                        doBreak = true;
                                    return;
                                } else
                                {
                                    return;
                                }
                            }

                            public void caseIdentityStmt(IdentityStmt stmt)
                            {
                                if(stmt.getLeftOp() == l)
                                    throw new RuntimeException("IMPOSSIBLE 0");
                                else
                                    return;
                            }

                            public void caseEnterMonitorStmt(EnterMonitorStmt stmt)
                            {
                                usedAsObject = stmt.getOp() == l;
                                if(usedAsObject)
                                    doBreak = true;
                            }

                            public void caseExitMonitorStmt(ExitMonitorStmt stmt)
                            {
                                usedAsObject = stmt.getOp() == l;
                                if(usedAsObject)
                                    doBreak = true;
                            }

                            public void caseReturnStmt(ReturnStmt stmt)
                            {
                                usedAsObject = stmt.getOp() == l && AbstractNullTransformer.isObject(body.getMethod().getReturnType());
                                if(usedAsObject)
                                    doBreak = true;
                            }

                            public void caseThrowStmt(ThrowStmt stmt)
                            {
                                usedAsObject = stmt.getOp() == l;
                                if(usedAsObject)
                                    doBreak = true;
                            }

                            static final boolean $assertionsDisabled = !soot/dexpler/DexIfTransformer.desiredAssertionStatus();
                            final Body val$body;
                            final DexIfTransformer this$0;


            
            {
                this.this$0 = DexIfTransformer.this;
                body = body1;
                super();
            }
                        }
);
                    } while(!doBreak);
                } while(!doBreak);
                if(doBreak)
                    break;
                j++;
            } while(true);
            if(usedAsObject)
            {
                Set defsOp1 = localDefs.collectDefinitionsWithAliases(twoIfLocals[0]);
                Set defsOp2 = localDefs.collectDefinitionsWithAliases(twoIfLocals[1]);
                defsOp1.addAll(defsOp2);
                Iterator iterator1 = defsOp1.iterator();
                while(iterator1.hasNext()) 
                {
                    Unit u = (Unit)iterator1.next();
                    Stmt s = (Stmt)u;
                    if(!s.containsArrayRef() || !defsOp1.contains(s.getArrayRef().getBase()) && !defsOp2.contains(s.getArrayRef().getBase()))
                        replaceWithNull(u);
                    Local l = (Local)((DefinitionStmt)u).getLeftOp();
                    Iterator iterator3 = localDefs.getUsesOf(l).iterator();
                    while(iterator3.hasNext()) 
                    {
                        Unit uuse = (Unit)iterator3.next();
                        Stmt use = (Stmt)uuse;
                        if(!use.containsArrayRef() || twoIfLocals[0] != use.getArrayRef().getBase() && twoIfLocals[1] != use.getArrayRef().getBase())
                            replaceWithNull(use);
                    }
                }
            }
        }

    }

    private Set getNullIfCandidates(Body body)
    {
        Set candidates = new HashSet();
        Iterator i = body.getUnits().iterator();
        do
        {
            if(!i.hasNext())
                break;
            Unit u = (Unit)i.next();
            if(u instanceof IfStmt)
            {
                ConditionExpr expr = (ConditionExpr)((IfStmt)u).getCondition();
                boolean isTargetIf = false;
                if(((expr instanceof EqExpr) || (expr instanceof NeExpr)) && (expr.getOp1() instanceof Local) && (expr.getOp2() instanceof Local))
                    isTargetIf = true;
                if(isTargetIf)
                    candidates.add((IfStmt)u);
            }
        } while(true);
        return candidates;
    }

    private boolean usedAsObject;
    private boolean doBreak;
    Local l;



}
