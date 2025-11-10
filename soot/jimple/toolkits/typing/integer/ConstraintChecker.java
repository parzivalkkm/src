// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstraintChecker.java

package soot.jimple.toolkits.typing.integer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.typing.Util;

// Referenced classes of package soot.jimple.toolkits.typing.integer:
//            TypeException, ClassHierarchy, TypeNode, TypeResolver, 
//            TypeVariable

class ConstraintChecker extends AbstractStmtSwitch
{
    private static class RuntimeTypeException extends RuntimeException
    {

        RuntimeTypeException(String message)
        {
            super(message);
        }
    }


    public ConstraintChecker(TypeResolver resolver, boolean fix)
    {
        this.resolver = resolver;
        this.fix = fix;
    }

    public void check(Stmt stmt, JimpleBody stmtBody)
        throws TypeException
    {
        try
        {
            this.stmtBody = stmtBody;
            localGenerator = Scene.v().createLocalGenerator(stmtBody);
            stmt.apply(this);
        }
        catch(RuntimeTypeException e)
        {
            logger.error(e.getMessage(), e);
            throw new TypeException(e.getMessage(), e);
        }
    }

    static void error(String message)
    {
        throw new RuntimeTypeException(message);
    }

    private void handleInvokeExpr(InvokeExpr ie, Stmt invokestmt)
    {
        ClassHierarchy classHierarchy = ClassHierarchy.v();
        SootMethodRef method = ie.getMethodRef();
        int i = 0;
        for(int e = ie.getArgCount(); i < e; i++)
        {
            Value currArg = ie.getArg(i);
            if(!(currArg instanceof Local))
                continue;
            Local local = (Local)currArg;
            Type localType = local.getType();
            if(!(localType instanceof IntegerType))
                continue;
            Type currParamType = method.getParameterType(i);
            if(classHierarchy.typeNode(localType).hasAncestor_1(classHierarchy.typeNode(currParamType)))
                continue;
            if(fix)
                ie.setArg(i, insertCast(local, currParamType, invokestmt));
            else
                error("Type Error");
        }

        if(ie instanceof DynamicInvokeExpr)
        {
            DynamicInvokeExpr die = (DynamicInvokeExpr)ie;
            SootMethodRef bootstrapMethod = die.getBootstrapMethodRef();
            int i = 0;
            for(int e = die.getBootstrapArgCount(); i < e; i++)
            {
                Value currBootstrapArg = die.getBootstrapArg(i);
                if(!(currBootstrapArg instanceof Local))
                    continue;
                Local local = (Local)currBootstrapArg;
                Type localType = local.getType();
                if(!(localType instanceof IntegerType))
                    continue;
                Type currParamType = bootstrapMethod.getParameterType(i);
                if(classHierarchy.typeNode(localType).hasAncestor_1(classHierarchy.typeNode(currParamType)))
                    continue;
                if(fix)
                    die.setArg(i, insertCast(local, currParamType, invokestmt));
                else
                    error("Type Error");
            }

        }
    }

    public void caseBreakpointStmt(BreakpointStmt breakpointstmt)
    {
    }

    public void caseInvokeStmt(InvokeStmt stmt)
    {
        handleInvokeExpr(stmt.getInvokeExpr(), stmt);
    }

    public void caseAssignStmt(AssignStmt stmt)
    {
        ClassHierarchy classHierarchy = ClassHierarchy.v();
        Value l = stmt.getLeftOp();
        Value r = stmt.getRightOp();
        TypeNode left = null;
        TypeNode right = null;
        if(l instanceof ArrayRef)
        {
            ArrayRef ref = (ArrayRef)l;
            Type baset = ((Local)ref.getBase()).getType();
            if(baset instanceof ArrayType)
            {
                ArrayType base = (ArrayType)baset;
                Value index = ref.getIndex();
                if(base.numDimensions == 1 && (base.baseType instanceof IntegerType))
                    left = classHierarchy.typeNode(base.baseType);
                if((index instanceof Local) && !classHierarchy.typeNode(((Local)index).getType()).hasAncestor_1(classHierarchy.INT))
                    if(fix)
                        ref.setIndex(insertCast((Local)index, IntType.v(), stmt));
                    else
                        error("Type Error(5)");
            }
        } else
        if(l instanceof Local)
        {
            Type ty = ((Local)l).getType();
            if(ty instanceof IntegerType)
                left = classHierarchy.typeNode(ty);
        } else
        if(l instanceof InstanceFieldRef)
        {
            Type ty = ((InstanceFieldRef)l).getFieldRef().type();
            if(ty instanceof IntegerType)
                left = classHierarchy.typeNode(ty);
        } else
        if(l instanceof StaticFieldRef)
        {
            Type ty = ((StaticFieldRef)l).getFieldRef().type();
            if(ty instanceof IntegerType)
                left = classHierarchy.typeNode(ty);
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
                ArrayType base = (ArrayType)baset;
                Value index = ref.getIndex();
                if(base.numDimensions == 1 && (base.baseType instanceof IntegerType))
                    right = classHierarchy.typeNode(base.baseType);
                if((index instanceof Local) && !classHierarchy.typeNode(((Local)index).getType()).hasAncestor_1(classHierarchy.INT))
                    if(fix)
                        ref.setIndex(insertCast((Local)index, IntType.v(), stmt));
                    else
                        error("Type Error(6)");
            }
        } else
        if(!(r instanceof DoubleConstant) && !(r instanceof FloatConstant))
            if(r instanceof IntConstant)
            {
                int value = ((IntConstant)r).value;
                if(value < -32768)
                    right = classHierarchy.INT;
                else
                if(value < -128)
                    right = classHierarchy.SHORT;
                else
                if(value < 0)
                    right = classHierarchy.BYTE;
                else
                if(value < 2)
                    right = classHierarchy.R0_1;
                else
                if(value < 128)
                    right = classHierarchy.R0_127;
                else
                if(value < 32768)
                    right = classHierarchy.R0_32767;
                else
                if(value < 0x10000)
                    right = classHierarchy.CHAR;
                else
                    right = classHierarchy.INT;
            } else
            if(!(r instanceof LongConstant) && !(r instanceof NullConstant) && !(r instanceof StringConstant) && !(r instanceof ClassConstant))
                if(r instanceof BinopExpr)
                {
                    BinopExpr be = (BinopExpr)r;
                    Value lv = be.getOp1();
                    Value rv = be.getOp2();
                    TypeNode lop = null;
                    TypeNode rop = null;
                    if(lv instanceof Local)
                    {
                        if(((Local)lv).getType() instanceof IntegerType)
                            lop = classHierarchy.typeNode(((Local)lv).getType());
                    } else
                    if(!(lv instanceof DoubleConstant) && !(lv instanceof FloatConstant))
                        if(lv instanceof IntConstant)
                        {
                            int value = ((IntConstant)lv).value;
                            if(value < -32768)
                                lop = classHierarchy.INT;
                            else
                            if(value < -128)
                                lop = classHierarchy.SHORT;
                            else
                            if(value < 0)
                                lop = classHierarchy.BYTE;
                            else
                            if(value < 2)
                                lop = classHierarchy.R0_1;
                            else
                            if(value < 128)
                                lop = classHierarchy.R0_127;
                            else
                            if(value < 32768)
                                lop = classHierarchy.R0_32767;
                            else
                            if(value < 0x10000)
                                lop = classHierarchy.CHAR;
                            else
                                lop = classHierarchy.INT;
                        } else
                        if(!(lv instanceof LongConstant) && !(lv instanceof NullConstant) && !(lv instanceof StringConstant) && !(lv instanceof ClassConstant))
                            throw new RuntimeException((new StringBuilder()).append("Unhandled binary expression left operand type: ").append(lv.getClass()).toString());
                    if(rv instanceof Local)
                    {
                        if(((Local)rv).getType() instanceof IntegerType)
                            rop = classHierarchy.typeNode(((Local)rv).getType());
                    } else
                    if(!(rv instanceof DoubleConstant) && !(rv instanceof FloatConstant))
                        if(rv instanceof IntConstant)
                        {
                            int value = ((IntConstant)rv).value;
                            if(value < -32768)
                                rop = classHierarchy.INT;
                            else
                            if(value < -128)
                                rop = classHierarchy.SHORT;
                            else
                            if(value < 0)
                                rop = classHierarchy.BYTE;
                            else
                            if(value < 2)
                                rop = classHierarchy.R0_1;
                            else
                            if(value < 128)
                                rop = classHierarchy.R0_127;
                            else
                            if(value < 32768)
                                rop = classHierarchy.R0_32767;
                            else
                            if(value < 0x10000)
                                rop = classHierarchy.CHAR;
                            else
                                rop = classHierarchy.INT;
                        } else
                        if(!(rv instanceof LongConstant) && !(rv instanceof NullConstant) && !(rv instanceof StringConstant) && !(rv instanceof ClassConstant))
                            throw new RuntimeException((new StringBuilder()).append("Unhandled binary expression right operand type: ").append(rv.getClass()).toString());
                    if((be instanceof AddExpr) || (be instanceof SubExpr) || (be instanceof MulExpr) || (be instanceof DivExpr) || (be instanceof RemExpr))
                    {
                        if(lop != null && rop != null)
                        {
                            if(!lop.hasAncestor_1(classHierarchy.INT))
                                if(fix)
                                    be.setOp1(insertCast(be.getOp1(), getTypeForCast(lop), IntType.v(), stmt));
                                else
                                    error("Type Error(7)");
                            if(!rop.hasAncestor_1(classHierarchy.INT))
                                if(fix)
                                    be.setOp2(insertCast(be.getOp2(), getTypeForCast(rop), IntType.v(), stmt));
                                else
                                    error("Type Error(8)");
                        }
                        right = classHierarchy.INT;
                    } else
                    if((be instanceof AndExpr) || (be instanceof OrExpr) || (be instanceof XorExpr))
                    {
                        if(lop != null && rop != null)
                        {
                            TypeNode lca = lop.lca_1(rop);
                            if(lca == classHierarchy.TOP)
                                if(fix)
                                {
                                    if(!lop.hasAncestor_1(classHierarchy.INT))
                                    {
                                        be.setOp1(insertCast(be.getOp1(), getTypeForCast(lop), getTypeForCast(rop), stmt));
                                        lca = rop;
                                    }
                                    if(!rop.hasAncestor_1(classHierarchy.INT))
                                    {
                                        be.setOp2(insertCast(be.getOp2(), getTypeForCast(rop), getTypeForCast(lop), stmt));
                                        lca = lop;
                                    }
                                } else
                                {
                                    error("Type Error(11)");
                                }
                            right = lca;
                        }
                    } else
                    if(be instanceof ShlExpr)
                    {
                        if(lop != null && !lop.hasAncestor_1(classHierarchy.INT))
                            if(fix)
                                be.setOp1(insertCast(be.getOp1(), getTypeForCast(lop), IntType.v(), stmt));
                            else
                                error("Type Error(9)");
                        if(!rop.hasAncestor_1(classHierarchy.INT))
                            if(fix)
                                be.setOp2(insertCast(be.getOp2(), getTypeForCast(rop), IntType.v(), stmt));
                            else
                                error("Type Error(10)");
                        right = lop != null ? classHierarchy.INT : null;
                    } else
                    if((be instanceof ShrExpr) || (be instanceof UshrExpr))
                    {
                        if(lop != null && !lop.hasAncestor_1(classHierarchy.INT))
                            if(fix)
                            {
                                be.setOp1(insertCast(be.getOp1(), getTypeForCast(lop), ByteType.v(), stmt));
                                lop = classHierarchy.BYTE;
                            } else
                            {
                                error("Type Error(9)");
                            }
                        if(!rop.hasAncestor_1(classHierarchy.INT))
                            if(fix)
                                be.setOp2(insertCast(be.getOp2(), getTypeForCast(rop), IntType.v(), stmt));
                            else
                                error("Type Error(10)");
                        right = lop;
                    } else
                    if((be instanceof CmpExpr) || (be instanceof CmpgExpr) || (be instanceof CmplExpr))
                        right = classHierarchy.BYTE;
                    else
                    if((be instanceof EqExpr) || (be instanceof GeExpr) || (be instanceof GtExpr) || (be instanceof LeExpr) || (be instanceof LtExpr) || (be instanceof NeExpr))
                    {
                        if(rop != null)
                        {
                            TypeNode lca = lop.lca_1(rop);
                            if(lca == classHierarchy.TOP)
                                if(fix)
                                {
                                    if(!lop.hasAncestor_1(classHierarchy.INT))
                                        be.setOp1(insertCast(be.getOp1(), getTypeForCast(lop), getTypeForCast(rop), stmt));
                                    if(!rop.hasAncestor_1(classHierarchy.INT))
                                        be.setOp2(insertCast(be.getOp2(), getTypeForCast(rop), getTypeForCast(lop), stmt));
                                } else
                                {
                                    error("Type Error(11)");
                                }
                        }
                        right = classHierarchy.BOOLEAN;
                    } else
                    {
                        throw new RuntimeException((new StringBuilder()).append("Unhandled binary expression type: ").append(be.getClass()).toString());
                    }
                } else
                if(r instanceof CastExpr)
                {
                    Type ty = ((CastExpr)r).getCastType();
                    if(ty instanceof IntegerType)
                        right = classHierarchy.typeNode(ty);
                } else
                if(r instanceof InstanceOfExpr)
                    right = classHierarchy.BOOLEAN;
                else
                if(r instanceof InvokeExpr)
                {
                    InvokeExpr ie = (InvokeExpr)r;
                    handleInvokeExpr(ie, stmt);
                    Type retTy = ie.getMethodRef().getReturnType();
                    if(retTy instanceof IntegerType)
                        right = classHierarchy.typeNode(retTy);
                } else
                if(r instanceof NewArrayExpr)
                {
                    NewArrayExpr nae = (NewArrayExpr)r;
                    Value size = nae.getSize();
                    if((size instanceof Local) && !classHierarchy.typeNode(((Local)size).getType()).hasAncestor_1(classHierarchy.INT))
                        if(fix)
                            nae.setSize(insertCast((Local)size, IntType.v(), stmt));
                        else
                            error("Type Error(12)");
                } else
                if(!(r instanceof NewExpr))
                    if(r instanceof NewMultiArrayExpr)
                    {
                        NewMultiArrayExpr nmae = (NewMultiArrayExpr)r;
                        for(int i = 0; i < nmae.getSizeCount(); i++)
                        {
                            Value size = nmae.getSize(i);
                            if((size instanceof Local) && !classHierarchy.typeNode(((Local)size).getType()).hasAncestor_1(classHierarchy.INT))
                                if(fix)
                                    nmae.setSize(i, insertCast((Local)size, IntType.v(), stmt));
                                else
                                    error("Type Error(13)");
                        }

                    } else
                    if(r instanceof LengthExpr)
                        right = classHierarchy.INT;
                    else
                    if(r instanceof NegExpr)
                    {
                        NegExpr ne = (NegExpr)r;
                        Value op = ne.getOp();
                        if(op instanceof Local)
                        {
                            Local local = (Local)op;
                            if(local.getType() instanceof IntegerType)
                            {
                                TypeNode ltype = classHierarchy.typeNode(local.getType());
                                if(!ltype.hasAncestor_1(classHierarchy.INT))
                                    if(fix)
                                    {
                                        ne.setOp(insertCast(local, IntType.v(), stmt));
                                        ltype = classHierarchy.BYTE;
                                    } else
                                    {
                                        error("Type Error(14)");
                                    }
                                right = ltype != classHierarchy.CHAR ? ltype : classHierarchy.INT;
                            }
                        } else
                        if(!(op instanceof DoubleConstant) && !(op instanceof FloatConstant))
                            if(op instanceof IntConstant)
                                right = classHierarchy.INT;
                            else
                            if(!(op instanceof LongConstant))
                                throw new RuntimeException((new StringBuilder()).append("Unhandled neg expression operand type: ").append(op.getClass()).toString());
                    } else
                    if(r instanceof Local)
                    {
                        Type ty = ((Local)r).getType();
                        if(ty instanceof IntegerType)
                            right = classHierarchy.typeNode(ty);
                    } else
                    if(r instanceof InstanceFieldRef)
                    {
                        Type ty = ((InstanceFieldRef)r).getFieldRef().type();
                        if(ty instanceof IntegerType)
                            right = classHierarchy.typeNode(ty);
                    } else
                    if(r instanceof StaticFieldRef)
                    {
                        Type ty = ((StaticFieldRef)r).getFieldRef().type();
                        if(ty instanceof IntegerType)
                            right = classHierarchy.typeNode(ty);
                    } else
                    {
                        throw new RuntimeException((new StringBuilder()).append("Unhandled assignment right hand side type: ").append(r.getClass()).toString());
                    }
        if(left != null && right != null && !right.hasAncestor_1(left))
            if(fix)
                stmt.setRightOp(insertCast(stmt.getRightOp(), getTypeForCast(right), getTypeForCast(left), stmt));
            else
                error("Type Error(15)");
    }

    static Type getTypeForCast(TypeNode node)
    {
        if(node.type() == null)
        {
            if(node == ClassHierarchy.v().R0_1)
                return BooleanType.v();
            if(node == ClassHierarchy.v().R0_127)
                return ByteType.v();
            if(node == ClassHierarchy.v().R0_32767)
                return ShortType.v();
        }
        return node.type();
    }

    public void caseIdentityStmt(IdentityStmt stmt)
    {
        Value l = stmt.getLeftOp();
        Value r = stmt.getRightOp();
        if(l instanceof Local)
        {
            Type locType = ((Local)l).getType();
            if(locType instanceof IntegerType)
            {
                TypeNode left = ClassHierarchy.v().typeNode(locType);
                TypeNode right = ClassHierarchy.v().typeNode(r.getType());
                if(!right.hasAncestor_1(left))
                    if(fix)
                        stmt.setLeftOp(insertCastAfter((Local)l, getTypeForCast(left), getTypeForCast(right), stmt));
                    else
                        error("Type Error(16)");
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
        ConditionExpr cond = (ConditionExpr)stmt.getCondition();
        BinopExpr expr = cond;
        Value lv = expr.getOp1();
        Value rv = expr.getOp2();
        TypeNode lop = null;
        TypeNode rop = null;
        if(lv instanceof Local)
        {
            Type ty = ((Local)lv).getType();
            if(ty instanceof IntegerType)
                lop = ClassHierarchy.v().typeNode(ty);
        } else
        if(!(lv instanceof DoubleConstant) && !(lv instanceof FloatConstant))
            if(lv instanceof IntConstant)
            {
                int value = ((IntConstant)lv).value;
                if(value < -32768)
                    lop = ClassHierarchy.v().INT;
                else
                if(value < -128)
                    lop = ClassHierarchy.v().SHORT;
                else
                if(value < 0)
                    lop = ClassHierarchy.v().BYTE;
                else
                if(value < 2)
                    lop = ClassHierarchy.v().R0_1;
                else
                if(value < 128)
                    lop = ClassHierarchy.v().R0_127;
                else
                if(value < 32768)
                    lop = ClassHierarchy.v().R0_32767;
                else
                if(value < 0x10000)
                    lop = ClassHierarchy.v().CHAR;
                else
                    lop = ClassHierarchy.v().INT;
            } else
            if(!(lv instanceof LongConstant) && !(lv instanceof NullConstant) && !(lv instanceof StringConstant) && !(lv instanceof ClassConstant))
                throw new RuntimeException((new StringBuilder()).append("Unhandled binary expression left operand type: ").append(lv.getClass()).toString());
        if(rv instanceof Local)
        {
            Type ty = ((Local)rv).getType();
            if(ty instanceof IntegerType)
                rop = ClassHierarchy.v().typeNode(ty);
        } else
        if(!(rv instanceof DoubleConstant) && !(rv instanceof FloatConstant))
            if(rv instanceof IntConstant)
            {
                int value = ((IntConstant)rv).value;
                if(value < -32768)
                    rop = ClassHierarchy.v().INT;
                else
                if(value < -128)
                    rop = ClassHierarchy.v().SHORT;
                else
                if(value < 0)
                    rop = ClassHierarchy.v().BYTE;
                else
                if(value < 2)
                    rop = ClassHierarchy.v().R0_1;
                else
                if(value < 128)
                    rop = ClassHierarchy.v().R0_127;
                else
                if(value < 32768)
                    rop = ClassHierarchy.v().R0_32767;
                else
                if(value < 0x10000)
                    rop = ClassHierarchy.v().CHAR;
                else
                    rop = ClassHierarchy.v().INT;
            } else
            if(!(rv instanceof LongConstant) && !(rv instanceof NullConstant) && !(rv instanceof StringConstant) && !(rv instanceof ClassConstant))
                throw new RuntimeException((new StringBuilder()).append("Unhandled binary expression right operand type: ").append(rv.getClass()).toString());
        if(lop != null && rop != null && lop.lca_1(rop) == ClassHierarchy.v().TOP)
            if(fix)
            {
                if(!lop.hasAncestor_1(ClassHierarchy.v().INT))
                    expr.setOp1(insertCast(expr.getOp1(), getTypeForCast(lop), getTypeForCast(rop), stmt));
                if(!rop.hasAncestor_1(ClassHierarchy.v().INT))
                    expr.setOp2(insertCast(expr.getOp2(), getTypeForCast(rop), getTypeForCast(lop), stmt));
            } else
            {
                error("Type Error(17)");
            }
    }

    public void caseLookupSwitchStmt(LookupSwitchStmt stmt)
    {
        Value key = stmt.getKey();
        if((key instanceof Local) && !ClassHierarchy.v().typeNode(((Local)key).getType()).hasAncestor_1(ClassHierarchy.v().INT))
            if(fix)
                stmt.setKey(insertCast((Local)key, IntType.v(), stmt));
            else
                error("Type Error(18)");
    }

    public void caseNopStmt(NopStmt nopstmt)
    {
    }

    public void caseReturnStmt(ReturnStmt stmt)
    {
        Value op = stmt.getOp();
        if(op instanceof Local)
        {
            Type opType = ((Local)op).getType();
            if(opType instanceof IntegerType)
            {
                Type returnType = stmtBody.getMethod().getReturnType();
                if(!ClassHierarchy.v().typeNode(opType).hasAncestor_1(ClassHierarchy.v().typeNode(returnType)))
                    if(fix)
                        stmt.setOp(insertCast((Local)op, returnType, stmt));
                    else
                        error("Type Error(19)");
            }
        }
    }

    public void caseReturnVoidStmt(ReturnVoidStmt returnvoidstmt)
    {
    }

    public void caseTableSwitchStmt(TableSwitchStmt stmt)
    {
        Value key = stmt.getKey();
        if(key instanceof Local)
        {
            Local keyLocal = (Local)key;
            if(!ClassHierarchy.v().typeNode(keyLocal.getType()).hasAncestor_1(ClassHierarchy.v().INT))
                if(fix)
                    stmt.setKey(insertCast(keyLocal, IntType.v(), stmt));
                else
                    error("Type Error(20)");
            resolver.typeVariable(keyLocal).addParent(resolver.INT);
        }
    }

    public void caseThrowStmt(ThrowStmt throwstmt)
    {
    }

    public void defaultCase(Stmt stmt)
    {
        throw new RuntimeException((new StringBuilder()).append("Unhandled statement type: ").append(stmt.getClass()).toString());
    }

    private Local insertCast(Local oldlocal, Type type, Stmt stmt)
    {
        Jimple jimp = Jimple.v();
        Local newlocal = localGenerator.generateLocal(type);
        stmtBody.getUnits().insertBefore(jimp.newAssignStmt(newlocal, jimp.newCastExpr(oldlocal, type)), Util.findFirstNonIdentityUnit(stmtBody, stmt));
        return newlocal;
    }

    private Local insertCastAfter(Local leftlocal, Type lefttype, Type righttype, Stmt stmt)
    {
        Jimple jimp = Jimple.v();
        Local newlocal = localGenerator.generateLocal(righttype);
        stmtBody.getUnits().insertAfter(jimp.newAssignStmt(leftlocal, jimp.newCastExpr(newlocal, lefttype)), Util.findLastIdentityUnit(stmtBody, stmt));
        return newlocal;
    }

    private Local insertCast(Value oldvalue, Type oldtype, Type type, Stmt stmt)
    {
        Jimple jimp = Jimple.v();
        Local newlocal1 = localGenerator.generateLocal(oldtype);
        Local newlocal2 = localGenerator.generateLocal(type);
        soot.Unit u = Util.findFirstNonIdentityUnit(stmtBody, stmt);
        UnitPatchingChain units = stmtBody.getUnits();
        units.insertBefore(jimp.newAssignStmt(newlocal1, oldvalue), u);
        units.insertBefore(jimp.newAssignStmt(newlocal2, jimp.newCastExpr(newlocal1, type)), u);
        return newlocal2;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/typing/integer/ConstraintChecker);
    private final TypeResolver resolver;
    private final boolean fix;
    private JimpleBody stmtBody;
    private LocalGenerator localGenerator;

}
