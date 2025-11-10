// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexNullTransformer.java

package soot.dexpler;

import java.util.*;
import soot.*;
import soot.dexpler.tags.ObjectOpTag;
import soot.jimple.*;
import soot.jimple.internal.AbstractInstanceInvokeExpr;
import soot.jimple.internal.AbstractInvokeExpr;

// Referenced classes of package soot.dexpler:
//            AbstractNullTransformer, DexDefUseAnalysis

public class DexNullTransformer extends AbstractNullTransformer
{

    public DexNullTransformer()
    {
        doBreak = false;
        l = null;
    }

    public static DexNullTransformer v()
    {
        return new DexNullTransformer();
    }

    protected void internalTransform(final Body body, String phaseName, Map options)
    {
        DexDefUseAnalysis localDefs = new DexDefUseAnalysis(body);
        AbstractStmtSwitch checkDef = new AbstractStmtSwitch() {

            public void caseAssignStmt(AssignStmt stmt)
            {
                Value r = stmt.getRightOp();
                if(r instanceof FieldRef)
                {
                    usedAsObject = AbstractNullTransformer.isObject(((FieldRef)r).getFieldRef().type());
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
                    doBreak = true;
                    return;
                }
                if((r instanceof StringConstant) || (r instanceof NewExpr) || (r instanceof NewArrayExpr) || (r instanceof ClassConstant))
                {
                    usedAsObject = true;
                    doBreak = true;
                    return;
                }
                if(r instanceof CastExpr)
                {
                    usedAsObject = AbstractNullTransformer.isObject(((CastExpr)r).getCastType());
                    doBreak = true;
                    return;
                }
                if(r instanceof InvokeExpr)
                {
                    usedAsObject = AbstractNullTransformer.isObject(((InvokeExpr)r).getType());
                    doBreak = true;
                    return;
                }
                if(r instanceof LengthExpr)
                {
                    usedAsObject = false;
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
                    doBreak = true;
                    return;
                } else
                {
                    return;
                }
            }

            final DexNullTransformer this$0;

            
            {
                this.this$0 = DexNullTransformer.this;
                super();
            }
        }
;
        AbstractStmtSwitch checkUse = new AbstractStmtSwitch() {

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
                doBreak = true;
            }

            public void caseAssignStmt(AssignStmt stmt)
            {
                Value left = stmt.getLeftOp();
                Value r = stmt.getRightOp();
                if(left instanceof ArrayRef)
                {
                    ArrayRef ar = (ArrayRef)left;
                    if(ar.getIndex() == DexNullTransformer.this.l)
                    {
                        doBreak = true;
                        return;
                    }
                    if(ar.getBase() == DexNullTransformer.this.l)
                    {
                        usedAsObject = true;
                        doBreak = true;
                        return;
                    }
                }
                if(left instanceof InstanceFieldRef)
                {
                    InstanceFieldRef ifr = (InstanceFieldRef)left;
                    if(ifr.getBase() == DexNullTransformer.this.l)
                    {
                        usedAsObject = true;
                        doBreak = true;
                        return;
                    }
                }
                if(stmt.getRightOp() == DexNullTransformer.this.l)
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
                    if(ar.getBase() == DexNullTransformer.this.l)
                        usedAsObject = true;
                    else
                        usedAsObject = false;
                    doBreak = true;
                    return;
                }
                if((r instanceof StringConstant) || (r instanceof NewExpr))
                    throw new RuntimeException((new StringBuilder()).append("NOT POSSIBLE StringConstant or NewExpr at ").append(stmt).toString());
                if(r instanceof NewArrayExpr)
                {
                    usedAsObject = false;
                    doBreak = true;
                    return;
                }
                if(r instanceof CastExpr)
                {
                    usedAsObject = AbstractNullTransformer.isObject(((CastExpr)r).getCastType());
                    doBreak = true;
                    return;
                }
                if(r instanceof InvokeExpr)
                {
                    usedAsObject = examineInvokeExpr((InvokeExpr)stmt.getRightOp());
                    doBreak = true;
                    return;
                }
                if(r instanceof LengthExpr)
                {
                    usedAsObject = true;
                    doBreak = true;
                    return;
                }
                if(r instanceof BinopExpr)
                {
                    usedAsObject = false;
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
                doBreak = true;
            }

            public void caseExitMonitorStmt(ExitMonitorStmt stmt)
            {
                usedAsObject = stmt.getOp() == l;
                doBreak = true;
            }

            public void caseReturnStmt(ReturnStmt stmt)
            {
                usedAsObject = stmt.getOp() == l && AbstractNullTransformer.isObject(body.getMethod().getReturnType());
                doBreak = true;
            }

            public void caseThrowStmt(ThrowStmt stmt)
            {
                usedAsObject = stmt.getOp() == l;
                doBreak = true;
            }

            static final boolean $assertionsDisabled = !soot/dexpler/DexNullTransformer.desiredAssertionStatus();
            final Body val$body;
            final DexNullTransformer this$0;


            
            {
                this.this$0 = DexNullTransformer.this;
                body = body1;
                super();
            }
        }
;
        for(Iterator iterator = getNullCandidates(body).iterator(); iterator.hasNext();)
        {
            Local loc = (Local)iterator.next();
            usedAsObject = false;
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
                if(u instanceof IfStmt)
                    throw new RuntimeException((new StringBuilder()).append("ERROR: def can not be something else than Assign or Identity statement! (def: ").append(u).append(" class: ").append(u.getClass()).append("").toString());
                u.apply(checkDef);
                if(doBreak)
                    break;
                Iterator iterator4 = localDefs.getUsesOf(this.l).iterator();
                do
                {
                    if(!iterator4.hasNext())
                        break;
                    Unit use = (Unit)iterator4.next();
                    use.apply(checkUse);
                } while(!doBreak);
            } while(!doBreak);
            if(usedAsObject)
            {
                Iterator iterator3 = defs.iterator();
                while(iterator3.hasNext()) 
                {
                    Unit u = (Unit)iterator3.next();
                    replaceWithNull(u);
                    Set defLocals = new HashSet();
                    ValueBox vb;
                    for(Iterator iterator5 = u.getDefBoxes().iterator(); iterator5.hasNext(); defLocals.add(vb.getValue()))
                        vb = (ValueBox)iterator5.next();

                    Local l = (Local)((DefinitionStmt)u).getLeftOp();
                    Iterator iterator6 = localDefs.getUsesOf(l).iterator();
                    while(iterator6.hasNext()) 
                    {
                        Unit uuse = (Unit)iterator6.next();
                        Stmt use = (Stmt)uuse;
                        if(!use.containsArrayRef() || !defLocals.contains(use.getArrayRef().getBase()))
                            replaceWithNull(use);
                    }
                }
            }
        }

        AbstractStmtSwitch inlinedZeroValues = new AbstractStmtSwitch() {

            public void caseAssignStmt(AssignStmt stmt)
            {
                if(AbstractNullTransformer.isObject(stmt.getLeftOp().getType()) && isConstZero(stmt.getRightOp()))
                {
                    stmt.setRightOp(nullConstant);
                    return;
                }
                if(stmt.getRightOp() instanceof CastExpr)
                {
                    CastExpr ce = (CastExpr)stmt.getRightOp();
                    if(AbstractNullTransformer.isObject(ce.getCastType()) && isConstZero(ce.getOp()))
                        stmt.setRightOp(nullConstant);
                }
                if((stmt.getLeftOp() instanceof ArrayRef) && isConstZero(stmt.getRightOp()))
                {
                    ArrayRef ar = (ArrayRef)stmt.getLeftOp();
                    if(objects == null)
                        objects = DexNullTransformer.getObjectArray(body);
                    if(objects.contains(ar.getBase()) || stmt.hasTag("ObjectOpTag"))
                        stmt.setRightOp(nullConstant);
                }
            }

            private boolean isConstZero(Value rightOp)
            {
                return (rightOp instanceof IntConstant) && ((IntConstant)rightOp).value == 0 || (rightOp instanceof LongConstant) && ((LongConstant)rightOp).value == 0L;
            }

            public void caseReturnStmt(ReturnStmt stmt)
            {
                if((stmt.getOp() instanceof IntConstant) && AbstractNullTransformer.isObject(body.getMethod().getReturnType()))
                {
                    IntConstant iconst = (IntConstant)stmt.getOp();
                    if(!$assertionsDisabled && iconst.value != 0)
                        throw new AssertionError();
                    stmt.setOp(nullConstant);
                }
            }

            public void caseEnterMonitorStmt(EnterMonitorStmt stmt)
            {
                if((stmt.getOp() instanceof IntConstant) && ((IntConstant)stmt.getOp()).value == 0)
                    stmt.setOp(nullConstant);
            }

            public void caseExitMonitorStmt(ExitMonitorStmt stmt)
            {
                if((stmt.getOp() instanceof IntConstant) && ((IntConstant)stmt.getOp()).value == 0)
                    stmt.setOp(nullConstant);
            }

            final NullConstant nullConstant = NullConstant.v();
            Set objects;
            static final boolean $assertionsDisabled = !soot/dexpler/DexNullTransformer.desiredAssertionStatus();
            final Body val$body;
            final DexNullTransformer this$0;


            
            {
                this.this$0 = DexNullTransformer.this;
                body = body1;
                super();
                objects = null;
            }
        }
;
        NullConstant nullConstant = NullConstant.v();
        Iterator iterator1 = body.getUnits().iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            Unit u = (Unit)iterator1.next();
            u.apply(inlinedZeroValues);
            if(u instanceof Stmt)
            {
                Stmt stmt = (Stmt)u;
                if(stmt.containsInvokeExpr())
                {
                    InvokeExpr invExpr = stmt.getInvokeExpr();
                    int i = 0;
                    while(i < invExpr.getArgCount()) 
                    {
                        if(isObject(invExpr.getMethodRef().parameterType(i)) && (invExpr.getArg(i) instanceof IntConstant))
                        {
                            IntConstant iconst = (IntConstant)invExpr.getArg(i);
                            if(!$assertionsDisabled && iconst.value != 0)
                                throw new AssertionError();
                            invExpr.setArg(i, nullConstant);
                        }
                        i++;
                    }
                }
            }
        } while(true);
    }

    private static Set getObjectArray(Body body)
    {
        Set objArrays = new HashSet();
        Iterator iterator = body.getUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit u = (Unit)iterator.next();
            if(u instanceof AssignStmt)
            {
                AssignStmt assign = (AssignStmt)u;
                if(assign.getRightOp() instanceof NewArrayExpr)
                {
                    NewArrayExpr nea = (NewArrayExpr)assign.getRightOp();
                    if(isObject(nea.getBaseType()))
                        objArrays.add(assign.getLeftOp());
                } else
                if(assign.getRightOp() instanceof FieldRef)
                {
                    FieldRef fr = (FieldRef)assign.getRightOp();
                    if((fr.getType() instanceof ArrayType) && isObject(((ArrayType)fr.getType()).getArrayElementType()))
                        objArrays.add(assign.getLeftOp());
                }
            }
        } while(true);
        return objArrays;
    }

    private Set getNullCandidates(Body body)
    {
        Set candidates = null;
        Iterator iterator = body.getUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit u = (Unit)iterator.next();
            if(u instanceof AssignStmt)
            {
                AssignStmt a = (AssignStmt)u;
                if(a.getLeftOp() instanceof Local)
                {
                    Local l = (Local)a.getLeftOp();
                    Value r = a.getRightOp();
                    if((r instanceof IntConstant) && ((IntConstant)r).value == 0 || (r instanceof LongConstant) && ((LongConstant)r).value == 0L)
                    {
                        if(candidates == null)
                            candidates = new HashSet();
                        candidates.add(l);
                    }
                }
            } else
            if(u instanceof IfStmt)
            {
                ConditionExpr expr = (ConditionExpr)((IfStmt)u).getCondition();
                if(isZeroComparison(expr) && (expr.getOp1() instanceof Local))
                {
                    if(candidates == null)
                        candidates = new HashSet();
                    candidates.add((Local)expr.getOp1());
                }
            }
        } while(true);
        return candidates != null ? candidates : Collections.emptySet();
    }

    private boolean usedAsObject;
    private boolean doBreak;
    private Local l;
    static final boolean $assertionsDisabled = !soot/dexpler/DexNullTransformer.desiredAssertionStatus();





}
