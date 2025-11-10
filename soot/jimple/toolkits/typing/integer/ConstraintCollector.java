// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstraintCollector.java

package soot.jimple.toolkits.typing.integer;

import soot.*;
import soot.jimple.*;

// Referenced classes of package soot.jimple.toolkits.typing.integer:
//            TypeVariable, TypeResolver

class ConstraintCollector extends AbstractStmtSwitch
{

    public ConstraintCollector(TypeResolver resolver, boolean uses)
    {
        this.resolver = resolver;
        this.uses = uses;
    }

    public void collect(Stmt stmt, JimpleBody stmtBody)
    {
        this.stmtBody = stmtBody;
        stmt.apply(this);
    }

    private void handleInvokeExpr(InvokeExpr ie)
    {
        if(!uses)
            return;
        SootMethodRef method = ie.getMethodRef();
        for(int i = 0; i < ie.getArgCount(); i++)
        {
            Value arg = ie.getArg(i);
            if(!(arg instanceof Local))
                continue;
            Local local = (Local)arg;
            if(local.getType() instanceof IntegerType)
            {
                TypeVariable localType = resolver.typeVariable(local);
                localType.addParent(resolver.typeVariable(method.parameterType(i)));
            }
        }

        if(ie instanceof DynamicInvokeExpr)
        {
            DynamicInvokeExpr die = (DynamicInvokeExpr)ie;
            SootMethodRef bootstrapMethod = die.getBootstrapMethodRef();
            for(int i = 0; i < die.getBootstrapArgCount(); i++)
            {
                Value arg = die.getBootstrapArg(i);
                if(!(arg instanceof Local))
                    continue;
                Local local = (Local)arg;
                if(local.getType() instanceof IntegerType)
                {
                    TypeVariable localType = resolver.typeVariable(local);
                    localType.addParent(resolver.typeVariable(bootstrapMethod.parameterType(i)));
                }
            }

        }
    }

    public void caseBreakpointStmt(BreakpointStmt breakpointstmt)
    {
    }

    public void caseInvokeStmt(InvokeStmt stmt)
    {
        handleInvokeExpr(stmt.getInvokeExpr());
    }

    public void caseAssignStmt(AssignStmt stmt)
    {
        Value l = stmt.getLeftOp();
        Value r = stmt.getRightOp();
        TypeVariable left = null;
        TypeVariable right = null;
        if(l instanceof ArrayRef)
        {
            ArrayRef ref = (ArrayRef)l;
            Type baset = ((Local)ref.getBase()).getType();
            if(baset instanceof ArrayType)
            {
                ArrayType base = (ArrayType)baset;
                Value index = ref.getIndex();
                if(uses)
                {
                    if(base.numDimensions == 1 && (base.baseType instanceof IntegerType))
                        left = resolver.typeVariable(base.baseType);
                    if(index instanceof Local)
                        resolver.typeVariable((Local)index).addParent(resolver.INT);
                }
            }
        } else
        if(l instanceof Local)
        {
            Local loc = (Local)l;
            if(loc.getType() instanceof IntegerType)
                left = resolver.typeVariable(loc);
        } else
        if(l instanceof InstanceFieldRef)
        {
            if(uses)
            {
                InstanceFieldRef ref = (InstanceFieldRef)l;
                Type fieldType = ref.getFieldRef().type();
                if(fieldType instanceof IntegerType)
                    left = resolver.typeVariable(fieldType);
            }
        } else
        if(l instanceof StaticFieldRef)
        {
            if(uses)
            {
                StaticFieldRef ref = (StaticFieldRef)l;
                Type fieldType = ref.getFieldRef().type();
                if(fieldType instanceof IntegerType)
                    left = resolver.typeVariable(fieldType);
            }
        } else
        {
            throw new RuntimeException((new StringBuilder()).append("Unhandled assignment left hand side type: ").append(l.getClass()).toString());
        }
        if(r instanceof ArrayRef)
        {
            ArrayRef ref = (ArrayRef)r;
            Type baset = ((Local)ref.getBase()).getType();
            if(!(baset instanceof NullType))
            {
                Value index = ref.getIndex();
                if(baset instanceof ArrayType)
                {
                    ArrayType base = (ArrayType)baset;
                    if(base.numDimensions == 1 && (base.baseType instanceof IntegerType))
                        right = resolver.typeVariable(base.baseType);
                } else
                if(baset instanceof IntegerType)
                    right = resolver.typeVariable(baset);
                if(uses && (index instanceof Local))
                    resolver.typeVariable((Local)index).addParent(resolver.INT);
            }
        } else
        if(!(r instanceof DoubleConstant) && !(r instanceof FloatConstant))
            if(r instanceof IntConstant)
            {
                int value = ((IntConstant)r).value;
                if(value < -32768)
                    right = resolver.INT;
                else
                if(value < -128)
                    right = resolver.SHORT;
                else
                if(value < 0)
                    right = resolver.BYTE;
                else
                if(value < 2)
                    right = resolver.R0_1;
                else
                if(value < 128)
                    right = resolver.R0_127;
                else
                if(value < 32768)
                    right = resolver.R0_32767;
                else
                if(value < 0x10000)
                    right = resolver.CHAR;
                else
                    right = resolver.INT;
            } else
            if(!(r instanceof LongConstant) && !(r instanceof NullConstant) && !(r instanceof StringConstant) && !(r instanceof ClassConstant))
                if(r instanceof BinopExpr)
                {
                    BinopExpr be = (BinopExpr)r;
                    Value lv = be.getOp1();
                    Value rv = be.getOp2();
                    TypeVariable lop = null;
                    TypeVariable rop = null;
                    if(lv instanceof Local)
                    {
                        Local loc = (Local)lv;
                        if(loc.getType() instanceof IntegerType)
                            lop = resolver.typeVariable(loc);
                    } else
                    if(!(lv instanceof DoubleConstant) && !(lv instanceof FloatConstant))
                        if(lv instanceof IntConstant)
                        {
                            int value = ((IntConstant)lv).value;
                            if(value < -32768)
                                lop = resolver.INT;
                            else
                            if(value < -128)
                                lop = resolver.SHORT;
                            else
                            if(value < 0)
                                lop = resolver.BYTE;
                            else
                            if(value < 2)
                                lop = resolver.R0_1;
                            else
                            if(value < 128)
                                lop = resolver.R0_127;
                            else
                            if(value < 32768)
                                lop = resolver.R0_32767;
                            else
                            if(value < 0x10000)
                                lop = resolver.CHAR;
                            else
                                lop = resolver.INT;
                        } else
                        if(!(lv instanceof LongConstant) && !(lv instanceof NullConstant) && !(lv instanceof StringConstant) && !(lv instanceof ClassConstant))
                            throw new RuntimeException((new StringBuilder()).append("Unhandled binary expression left operand type: ").append(lv.getClass()).toString());
                    if(rv instanceof Local)
                    {
                        Local loc = (Local)rv;
                        if(loc.getType() instanceof IntegerType)
                            rop = resolver.typeVariable(loc);
                    } else
                    if(!(rv instanceof DoubleConstant) && !(rv instanceof FloatConstant))
                        if(rv instanceof IntConstant)
                        {
                            int value = ((IntConstant)rv).value;
                            if(value < -32768)
                                rop = resolver.INT;
                            else
                            if(value < -128)
                                rop = resolver.SHORT;
                            else
                            if(value < 0)
                                rop = resolver.BYTE;
                            else
                            if(value < 2)
                                rop = resolver.R0_1;
                            else
                            if(value < 128)
                                rop = resolver.R0_127;
                            else
                            if(value < 32768)
                                rop = resolver.R0_32767;
                            else
                            if(value < 0x10000)
                                rop = resolver.CHAR;
                            else
                                rop = resolver.INT;
                        } else
                        if(!(rv instanceof LongConstant) && !(rv instanceof NullConstant) && !(rv instanceof StringConstant) && !(rv instanceof ClassConstant))
                            throw new RuntimeException((new StringBuilder()).append("Unhandled binary expression right operand type: ").append(rv.getClass()).toString());
                    if((be instanceof AddExpr) || (be instanceof SubExpr) || (be instanceof DivExpr) || (be instanceof RemExpr) || (be instanceof MulExpr))
                    {
                        if(lop != null && rop != null)
                        {
                            if(uses)
                            {
                                if(lop.type() == null)
                                    lop.addParent(resolver.INT);
                                if(rop.type() == null)
                                    rop.addParent(resolver.INT);
                            }
                            right = resolver.INT;
                        }
                    } else
                    if((be instanceof AndExpr) || (be instanceof OrExpr) || (be instanceof XorExpr))
                    {
                        if(lop != null && rop != null)
                        {
                            right = resolver.typeVariable();
                            rop.addParent(right);
                            lop.addParent(right);
                        }
                    } else
                    if(be instanceof ShlExpr)
                    {
                        if(uses)
                        {
                            if(lop != null && lop.type() == null)
                                lop.addParent(resolver.INT);
                            if(rop.type() == null)
                                rop.addParent(resolver.INT);
                        }
                        right = lop != null ? resolver.INT : null;
                    } else
                    if((be instanceof ShrExpr) || (be instanceof UshrExpr))
                    {
                        if(uses)
                        {
                            if(lop != null && lop.type() == null)
                                lop.addParent(resolver.INT);
                            if(rop.type() == null)
                                rop.addParent(resolver.INT);
                        }
                        right = lop;
                    } else
                    if((be instanceof CmpExpr) || (be instanceof CmpgExpr) || (be instanceof CmplExpr))
                        right = resolver.BYTE;
                    else
                    if((be instanceof EqExpr) || (be instanceof GeExpr) || (be instanceof GtExpr) || (be instanceof LeExpr) || (be instanceof LtExpr) || (be instanceof NeExpr))
                    {
                        if(uses)
                        {
                            TypeVariable common = resolver.typeVariable();
                            if(rop != null)
                                rop.addParent(common);
                            if(lop != null)
                                lop.addParent(common);
                        }
                        right = resolver.BOOLEAN;
                    } else
                    {
                        throw new RuntimeException((new StringBuilder()).append("Unhandled binary expression type: ").append(be.getClass()).toString());
                    }
                } else
                if(r instanceof CastExpr)
                {
                    Type ty = ((CastExpr)r).getCastType();
                    if(ty instanceof IntegerType)
                        right = resolver.typeVariable(ty);
                } else
                if(r instanceof InstanceOfExpr)
                    right = resolver.BOOLEAN;
                else
                if(r instanceof InvokeExpr)
                {
                    InvokeExpr ie = (InvokeExpr)r;
                    handleInvokeExpr(ie);
                    Type returnType = ie.getMethodRef().getReturnType();
                    if(returnType instanceof IntegerType)
                        right = resolver.typeVariable(returnType);
                } else
                if(r instanceof NewArrayExpr)
                {
                    NewArrayExpr nae = (NewArrayExpr)r;
                    if(uses)
                    {
                        Value size = nae.getSize();
                        if(size instanceof Local)
                        {
                            TypeVariable var = resolver.typeVariable((Local)size);
                            var.addParent(resolver.INT);
                        }
                    }
                } else
                if(!(r instanceof NewExpr))
                    if(r instanceof NewMultiArrayExpr)
                    {
                        NewMultiArrayExpr nmae = (NewMultiArrayExpr)r;
                        if(uses)
                        {
                            for(int i = 0; i < nmae.getSizeCount(); i++)
                            {
                                Value size = nmae.getSize(i);
                                if(size instanceof Local)
                                {
                                    TypeVariable var = resolver.typeVariable((Local)size);
                                    var.addParent(resolver.INT);
                                }
                            }

                        }
                    } else
                    if(r instanceof LengthExpr)
                        right = resolver.INT;
                    else
                    if(r instanceof NegExpr)
                    {
                        NegExpr ne = (NegExpr)r;
                        if(ne.getOp() instanceof Local)
                        {
                            Local local = (Local)ne.getOp();
                            if(local.getType() instanceof IntegerType)
                            {
                                if(uses)
                                    resolver.typeVariable(local).addParent(resolver.INT);
                                right = resolver.typeVariable();
                                right.addChild(resolver.BYTE);
                                right.addChild(resolver.typeVariable(local));
                            }
                        } else
                        if(!(ne.getOp() instanceof DoubleConstant) && !(ne.getOp() instanceof FloatConstant))
                            if(ne.getOp() instanceof IntConstant)
                            {
                                int value = ((IntConstant)ne.getOp()).value;
                                if(value < -32768)
                                    right = resolver.INT;
                                else
                                if(value < -128)
                                    right = resolver.SHORT;
                                else
                                if(value < 0)
                                    right = resolver.BYTE;
                                else
                                if(value < 2)
                                    right = resolver.BYTE;
                                else
                                if(value < 128)
                                    right = resolver.BYTE;
                                else
                                if(value < 32768)
                                    right = resolver.SHORT;
                                else
                                if(value < 0x10000)
                                    right = resolver.INT;
                                else
                                    right = resolver.INT;
                            } else
                            if(!(ne.getOp() instanceof LongConstant))
                                throw new RuntimeException((new StringBuilder()).append("Unhandled neg expression operand type: ").append(ne.getOp().getClass()).toString());
                    } else
                    if(r instanceof Local)
                    {
                        Local local = (Local)r;
                        if(local.getType() instanceof IntegerType)
                            right = resolver.typeVariable(local);
                    } else
                    if(r instanceof InstanceFieldRef)
                    {
                        Type type = ((InstanceFieldRef)r).getFieldRef().type();
                        if(type instanceof IntegerType)
                            right = resolver.typeVariable(type);
                    } else
                    if(r instanceof StaticFieldRef)
                    {
                        Type type = ((StaticFieldRef)r).getFieldRef().type();
                        if(type instanceof IntegerType)
                            right = resolver.typeVariable(type);
                    } else
                    {
                        throw new RuntimeException((new StringBuilder()).append("Unhandled assignment right hand side type: ").append(r.getClass()).toString());
                    }
        if(left != null && right != null && (left.type() == null || right.type() == null))
            right.addParent(left);
    }

    public void caseIdentityStmt(IdentityStmt stmt)
    {
        Value l = stmt.getLeftOp();
        if(l instanceof Local)
        {
            Local loc = (Local)l;
            if(loc.getType() instanceof IntegerType)
            {
                TypeVariable left = resolver.typeVariable(loc);
                TypeVariable right = resolver.typeVariable(stmt.getRightOp().getType());
                right.addParent(left);
            }
        }
    }

    public void caseEnterMonitorStmt(EnterMonitorStmt entermonitorstmt)
    {
    }

    public void caseExitMonitorStmt(ExitMonitorStmt exitmonitorstmt)
    {
    }

    public void caseGotoStmt(GotoStmt gotostmt)
    {
    }

    public void caseIfStmt(IfStmt stmt)
    {
        if(uses)
        {
            ConditionExpr expr = (ConditionExpr)stmt.getCondition();
            Value lv = expr.getOp1();
            Value rv = expr.getOp2();
            TypeVariable lop = null;
            TypeVariable rop = null;
            if(lv instanceof Local)
            {
                Local loc = (Local)lv;
                if(loc.getType() instanceof IntegerType)
                    lop = resolver.typeVariable(loc);
            } else
            if(!(lv instanceof DoubleConstant) && !(lv instanceof FloatConstant))
                if(lv instanceof IntConstant)
                {
                    int value = ((IntConstant)lv).value;
                    if(value < -32768)
                        lop = resolver.INT;
                    else
                    if(value < -128)
                        lop = resolver.SHORT;
                    else
                    if(value < 0)
                        lop = resolver.BYTE;
                    else
                    if(value < 2)
                        lop = resolver.R0_1;
                    else
                    if(value < 128)
                        lop = resolver.R0_127;
                    else
                    if(value < 32768)
                        lop = resolver.R0_32767;
                    else
                    if(value < 0x10000)
                        lop = resolver.CHAR;
                    else
                        lop = resolver.INT;
                } else
                if(!(lv instanceof LongConstant) && !(lv instanceof NullConstant) && !(lv instanceof StringConstant) && !(lv instanceof ClassConstant))
                    throw new RuntimeException((new StringBuilder()).append("Unhandled binary expression left operand type: ").append(lv.getClass()).toString());
            if(rv instanceof Local)
            {
                Local loc = (Local)rv;
                if(loc.getType() instanceof IntegerType)
                    rop = resolver.typeVariable(loc);
            } else
            if(!(rv instanceof DoubleConstant) && !(rv instanceof FloatConstant))
                if(rv instanceof IntConstant)
                {
                    int value = ((IntConstant)rv).value;
                    if(value < -32768)
                        rop = resolver.INT;
                    else
                    if(value < -128)
                        rop = resolver.SHORT;
                    else
                    if(value < 0)
                        rop = resolver.BYTE;
                    else
                    if(value < 2)
                        rop = resolver.R0_1;
                    else
                    if(value < 128)
                        rop = resolver.R0_127;
                    else
                    if(value < 32768)
                        rop = resolver.R0_32767;
                    else
                    if(value < 0x10000)
                        rop = resolver.CHAR;
                    else
                        rop = resolver.INT;
                } else
                if(!(rv instanceof LongConstant) && !(rv instanceof NullConstant) && !(rv instanceof StringConstant) && !(rv instanceof ClassConstant))
                    throw new RuntimeException((new StringBuilder()).append("Unhandled binary expression right operand type: ").append(rv.getClass()).toString());
            if(rop != null && lop != null)
            {
                TypeVariable common = resolver.typeVariable();
                rop.addParent(common);
                lop.addParent(common);
            }
        }
    }

    public void caseLookupSwitchStmt(LookupSwitchStmt stmt)
    {
        if(uses)
        {
            Value key = stmt.getKey();
            if(key instanceof Local)
                resolver.typeVariable((Local)key).addParent(resolver.INT);
        }
    }

    public void caseNopStmt(NopStmt nopstmt)
    {
    }

    public void caseReturnStmt(ReturnStmt stmt)
    {
        if(uses)
        {
            Value op = stmt.getOp();
            if(op instanceof Local)
            {
                Local opLocal = (Local)op;
                if(opLocal.getType() instanceof IntegerType)
                    resolver.typeVariable(opLocal).addParent(resolver.typeVariable(stmtBody.getMethod().getReturnType()));
            }
        }
    }

    public void caseReturnVoidStmt(ReturnVoidStmt returnvoidstmt)
    {
    }

    public void caseTableSwitchStmt(TableSwitchStmt stmt)
    {
        if(uses)
        {
            Value key = stmt.getKey();
            if(key instanceof Local)
                resolver.typeVariable((Local)key).addParent(resolver.INT);
        }
    }

    public void caseThrowStmt(ThrowStmt throwstmt)
    {
    }

    public void defaultCase(Stmt stmt)
    {
        throw new RuntimeException((new StringBuilder()).append("Unhandled statement type: ").append(stmt.getClass()).toString());
    }

    private final TypeResolver resolver;
    private final boolean uses;
    private JimpleBody stmtBody;
}
