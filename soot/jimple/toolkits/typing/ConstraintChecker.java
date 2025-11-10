// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstraintChecker.java

package soot.jimple.toolkits.typing;

import java.util.Iterator;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;

// Referenced classes of package soot.jimple.toolkits.typing:
//            TypeException, InternalTypingException, TypeNode, TypeResolver, 
//            ClassHierarchy, Util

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
        this.fix = fix;
        hierarchy = resolver.hierarchy();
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
        SootMethodRef method = ie.getMethodRef();
        for(int i = 0; i < ie.getArgCount(); i++)
        {
            Value arg = ie.getArg(i);
            if(!(arg instanceof Local))
                continue;
            Local local = (Local)arg;
            Type parameterType = method.getParameterType(i);
            if(hierarchy.typeNode(local.getType()).hasAncestorOrSelf(hierarchy.typeNode(parameterType)))
                continue;
            if(fix)
                ie.setArg(i, insertCast(local, parameterType, invokestmt));
            else
                error("Type Error");
        }

        if(ie instanceof InterfaceInvokeExpr)
        {
            InterfaceInvokeExpr invoke = (InterfaceInvokeExpr)ie;
            Value base = invoke.getBase();
            if(base instanceof Local)
            {
                Local local = (Local)base;
                RefType classType = method.getDeclaringClass().getType();
                if(!hierarchy.typeNode(local.getType()).hasAncestorOrSelf(hierarchy.typeNode(classType)))
                    if(fix)
                        invoke.setBase(insertCast(local, classType, invokestmt));
                    else
                        error((new StringBuilder()).append("Type Error(7): local ").append(local).append(" is of incompatible type ").append(local.getType()).toString());
            }
        } else
        if(ie instanceof SpecialInvokeExpr)
        {
            SpecialInvokeExpr invoke = (SpecialInvokeExpr)ie;
            Value base = invoke.getBase();
            if(base instanceof Local)
            {
                Local local = (Local)base;
                RefType classType = method.getDeclaringClass().getType();
                if(!hierarchy.typeNode(local.getType()).hasAncestorOrSelf(hierarchy.typeNode(classType)))
                    if(fix)
                        invoke.setBase(insertCast(local, classType, invokestmt));
                    else
                        error("Type Error(9)");
            }
        } else
        if(ie instanceof VirtualInvokeExpr)
        {
            VirtualInvokeExpr invoke = (VirtualInvokeExpr)ie;
            Value base = invoke.getBase();
            if(base instanceof Local)
            {
                Local local = (Local)base;
                RefType classType = method.getDeclaringClass().getType();
                if(!hierarchy.typeNode(local.getType()).hasAncestorOrSelf(hierarchy.typeNode(classType)))
                    if(fix)
                        invoke.setBase(insertCast(local, classType, invokestmt));
                    else
                        error("Type Error(13)");
            }
        } else
        if(!(ie instanceof StaticInvokeExpr))
            if(ie instanceof DynamicInvokeExpr)
            {
                DynamicInvokeExpr die = (DynamicInvokeExpr)ie;
                SootMethodRef bootstrapMethod = die.getMethodRef();
                for(int i = 0; i < die.getBootstrapArgCount(); i++)
                    if(die.getBootstrapArg(i) instanceof Local)
                    {
                        Local local = (Local)die.getBootstrapArg(i);
                        Type parameterType = bootstrapMethod.getParameterType(i);
                        if(!hierarchy.typeNode(local.getType()).hasAncestorOrSelf(hierarchy.typeNode(parameterType)))
                            if(fix)
                                ie.setArg(i, insertCast(local, parameterType, invokestmt));
                            else
                                error("Type Error");
                    }

            } else
            {
                throw new RuntimeException((new StringBuilder()).append("Unhandled invoke expression type: ").append(ie.getClass()).toString());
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
        Value l = stmt.getLeftOp();
        Value r = stmt.getRightOp();
        TypeNode left = null;
        if(l instanceof ArrayRef)
        {
            ArrayRef ref = (ArrayRef)l;
            TypeNode base = hierarchy.typeNode(((Local)ref.getBase()).getType());
            if(!base.isArray())
                error("Type Error(16)");
            left = base.element();
            Value index = ref.getIndex();
            if((index instanceof Local) && !hierarchy.typeNode(((Local)index).getType()).hasAncestorOrSelf(hierarchy.typeNode(IntType.v())))
                error("Type Error(17)");
        } else
        if(l instanceof Local)
            try
            {
                left = hierarchy.typeNode(((Local)l).getType());
            }
            catch(InternalTypingException e)
            {
                logger.debug((new StringBuilder()).append("untyped local: ").append(l).toString());
                throw e;
            }
        else
        if(l instanceof InstanceFieldRef)
        {
            InstanceFieldRef ref = (InstanceFieldRef)l;
            Local base = (Local)ref.getBase();
            RefType classTy = ref.getField().getDeclaringClass().getType();
            if(!hierarchy.typeNode(base.getType()).hasAncestorOrSelf(hierarchy.typeNode(classTy)))
                if(fix)
                    ref.setBase(insertCast(base, classTy, stmt));
                else
                    error("Type Error(18)");
            left = hierarchy.typeNode(ref.getField().getType());
        } else
        if(l instanceof StaticFieldRef)
        {
            StaticFieldRef ref = (StaticFieldRef)l;
            left = hierarchy.typeNode(ref.getField().getType());
        } else
        {
            throw new RuntimeException((new StringBuilder()).append("Unhandled assignment left hand side type: ").append(l.getClass()).toString());
        }
        if(r instanceof ArrayRef)
        {
            ArrayRef ref = (ArrayRef)r;
            Local base = (Local)ref.getBase();
            TypeNode baseTy = hierarchy.typeNode(base.getType());
            if(!baseTy.isArray())
                error((new StringBuilder()).append("Type Error(19): ").append(baseTy).append(" is not an array type").toString());
            if(baseTy == hierarchy.NULL)
                return;
            if(!left.hasDescendantOrSelf(baseTy.element()))
                if(fix)
                {
                    Type lefttype = left.type();
                    if(lefttype instanceof ArrayType)
                    {
                        ArrayType atype = (ArrayType)lefttype;
                        ref.setBase(insertCast(base, ArrayType.v(atype.baseType, atype.numDimensions + 1), stmt));
                    } else
                    {
                        ref.setBase(insertCast(base, ArrayType.v(lefttype, 1), stmt));
                    }
                } else
                {
                    error("Type Error(20)");
                }
            Value index = ref.getIndex();
            if((index instanceof Local) && !hierarchy.typeNode(((Local)index).getType()).hasAncestorOrSelf(hierarchy.typeNode(IntType.v())))
                error("Type Error(21)");
        } else
        if(r instanceof DoubleConstant)
        {
            if(!left.hasDescendantOrSelf(hierarchy.typeNode(DoubleType.v())))
                error("Type Error(22)");
        } else
        if(r instanceof FloatConstant)
        {
            if(!left.hasDescendantOrSelf(hierarchy.typeNode(FloatType.v())))
                error("Type Error(45)");
        } else
        if(r instanceof IntConstant)
        {
            if(!left.hasDescendantOrSelf(hierarchy.typeNode(IntType.v())))
                error("Type Error(23)");
        } else
        if(r instanceof LongConstant)
        {
            if(!left.hasDescendantOrSelf(hierarchy.typeNode(LongType.v())))
                error("Type Error(24)");
        } else
        if(r instanceof NullConstant)
        {
            if(!left.hasDescendantOrSelf(hierarchy.typeNode(NullType.v())))
                error("Type Error(25)");
        } else
        if(r instanceof StringConstant)
        {
            if(!left.hasDescendantOrSelf(hierarchy.typeNode(RefType.v("java.lang.String"))))
                error("Type Error(26)");
        } else
        if(r instanceof ClassConstant)
        {
            if(!left.hasDescendantOrSelf(hierarchy.typeNode(RefType.v("java.lang.Class"))))
                error("Type Error(27)");
        } else
        if(r instanceof BinopExpr)
        {
            BinopExpr be = (BinopExpr)r;
            Value lv = be.getOp1();
            Value rv = be.getOp2();
            TypeNode lop;
            if(lv instanceof Local)
                lop = hierarchy.typeNode(((Local)lv).getType());
            else
            if(lv instanceof DoubleConstant)
                lop = hierarchy.typeNode(DoubleType.v());
            else
            if(lv instanceof FloatConstant)
                lop = hierarchy.typeNode(FloatType.v());
            else
            if(lv instanceof IntConstant)
                lop = hierarchy.typeNode(IntType.v());
            else
            if(lv instanceof LongConstant)
                lop = hierarchy.typeNode(LongType.v());
            else
            if(lv instanceof NullConstant)
                lop = hierarchy.typeNode(NullType.v());
            else
            if(lv instanceof StringConstant)
                lop = hierarchy.typeNode(RefType.v("java.lang.String"));
            else
            if(lv instanceof ClassConstant)
                lop = hierarchy.typeNode(RefType.v("java.lang.Class"));
            else
                throw new RuntimeException((new StringBuilder()).append("Unhandled binary expression left operand type: ").append(lv.getClass()).toString());
            TypeNode rop;
            if(rv instanceof Local)
                rop = hierarchy.typeNode(((Local)rv).getType());
            else
            if(rv instanceof DoubleConstant)
                rop = hierarchy.typeNode(DoubleType.v());
            else
            if(rv instanceof FloatConstant)
                rop = hierarchy.typeNode(FloatType.v());
            else
            if(rv instanceof IntConstant)
                rop = hierarchy.typeNode(IntType.v());
            else
            if(rv instanceof LongConstant)
                rop = hierarchy.typeNode(LongType.v());
            else
            if(rv instanceof NullConstant)
                rop = hierarchy.typeNode(NullType.v());
            else
            if(rv instanceof StringConstant)
                rop = hierarchy.typeNode(RefType.v("java.lang.String"));
            else
            if(rv instanceof ClassConstant)
                rop = hierarchy.typeNode(RefType.v("java.lang.Class"));
            else
                throw new RuntimeException((new StringBuilder()).append("Unhandled binary expression right operand type: ").append(rv.getClass()).toString());
            if((be instanceof AddExpr) || (be instanceof SubExpr) || (be instanceof MulExpr) || (be instanceof DivExpr) || (be instanceof RemExpr) || (be instanceof AndExpr) || (be instanceof OrExpr) || (be instanceof XorExpr))
            {
                if(!left.hasDescendantOrSelf(lop) || !left.hasDescendantOrSelf(rop))
                    error("Type Error(27)");
            } else
            if((be instanceof ShlExpr) || (be instanceof ShrExpr) || (be instanceof UshrExpr))
            {
                if(!left.hasDescendantOrSelf(lop) || !hierarchy.typeNode(IntType.v()).hasAncestorOrSelf(rop))
                    error("Type Error(28)");
            } else
            if((be instanceof CmpExpr) || (be instanceof CmpgExpr) || (be instanceof CmplExpr) || (be instanceof EqExpr) || (be instanceof GeExpr) || (be instanceof GtExpr) || (be instanceof LeExpr) || (be instanceof LtExpr) || (be instanceof NeExpr))
            {
                try
                {
                    lop.lca(rop);
                }
                catch(TypeException e)
                {
                    error(e.getMessage());
                }
                if(!left.hasDescendantOrSelf(hierarchy.typeNode(IntType.v())))
                    error("Type Error(29)");
            } else
            {
                throw new RuntimeException((new StringBuilder()).append("Unhandled binary expression type: ").append(be.getClass()).toString());
            }
        } else
        if(r instanceof CastExpr)
        {
            CastExpr ce = (CastExpr)r;
            TypeNode castTy = hierarchy.typeNode(ce.getCastType());
            Value op = ce.getOp();
            if(op instanceof Local)
            {
                TypeNode opTy = hierarchy.typeNode(((Local)op).getType());
                try
                {
                    if(castTy.isClassOrInterface() || opTy.isClassOrInterface())
                        castTy.lca(opTy);
                }
                catch(TypeException e)
                {
                    logger.debug((new StringBuilder()).append(r).append("[").append(opTy).append("<->").append(castTy).append("]").toString());
                    error(e.getMessage());
                }
            }
            if(!left.hasDescendantOrSelf(castTy))
                error("Type Error(30)");
        } else
        if(r instanceof InstanceOfExpr)
        {
            InstanceOfExpr ioe = (InstanceOfExpr)r;
            TypeNode type = hierarchy.typeNode(ioe.getCheckType());
            TypeNode op = hierarchy.typeNode(ioe.getOp().getType());
            try
            {
                op.lca(type);
            }
            catch(TypeException e)
            {
                logger.debug((new StringBuilder()).append(r).append("[").append(op).append("<->").append(type).append("]").toString());
                error(e.getMessage());
            }
            if(!left.hasDescendantOrSelf(hierarchy.typeNode(IntType.v())))
                error("Type Error(31)");
        } else
        if(r instanceof InvokeExpr)
        {
            InvokeExpr ie = (InvokeExpr)r;
            handleInvokeExpr(ie, stmt);
            if(!left.hasDescendantOrSelf(hierarchy.typeNode(ie.getMethodRef().getReturnType())))
                error("Type Error(32)");
        } else
        if(r instanceof NewArrayExpr)
        {
            NewArrayExpr nae = (NewArrayExpr)r;
            Type baseType = nae.getBaseType();
            TypeNode right;
            if(baseType instanceof ArrayType)
                right = hierarchy.typeNode(ArrayType.v(((ArrayType)baseType).baseType, ((ArrayType)baseType).numDimensions + 1));
            else
                right = hierarchy.typeNode(ArrayType.v(baseType, 1));
            if(!left.hasDescendantOrSelf(right))
                error("Type Error(33)");
            Value size = nae.getSize();
            if(size instanceof Local)
            {
                TypeNode var = hierarchy.typeNode(((Local)size).getType());
                if(!var.hasAncestorOrSelf(hierarchy.typeNode(IntType.v())))
                    error("Type Error(34)");
            }
        } else
        if(r instanceof NewExpr)
        {
            NewExpr ne = (NewExpr)r;
            if(!left.hasDescendantOrSelf(hierarchy.typeNode(ne.getBaseType())))
                error("Type Error(35)");
        } else
        if(r instanceof NewMultiArrayExpr)
        {
            NewMultiArrayExpr nmae = (NewMultiArrayExpr)r;
            if(!left.hasDescendantOrSelf(hierarchy.typeNode(nmae.getBaseType())))
                error("Type Error(36)");
            for(int i = 0; i < nmae.getSizeCount(); i++)
            {
                Value size = nmae.getSize(i);
                if(size instanceof Local)
                {
                    TypeNode var = hierarchy.typeNode(((Local)size).getType());
                    if(!var.hasAncestorOrSelf(hierarchy.typeNode(IntType.v())))
                        error("Type Error(37)");
                }
            }

        } else
        if(r instanceof LengthExpr)
        {
            LengthExpr le = (LengthExpr)r;
            if(!left.hasDescendantOrSelf(hierarchy.typeNode(IntType.v())))
                error("Type Error(38)");
            Value op = le.getOp();
            if((op instanceof Local) && !hierarchy.typeNode(((Local)op).getType()).isArray())
                error("Type Error(39)");
        } else
        if(r instanceof NegExpr)
        {
            NegExpr ne = (NegExpr)r;
            Value op = ne.getOp();
            TypeNode right;
            if(op instanceof Local)
                right = hierarchy.typeNode(((Local)op).getType());
            else
            if(op instanceof DoubleConstant)
                right = hierarchy.typeNode(DoubleType.v());
            else
            if(op instanceof FloatConstant)
                right = hierarchy.typeNode(FloatType.v());
            else
            if(op instanceof IntConstant)
                right = hierarchy.typeNode(IntType.v());
            else
            if(op instanceof LongConstant)
                right = hierarchy.typeNode(LongType.v());
            else
                throw new RuntimeException((new StringBuilder()).append("Unhandled neg expression operand type: ").append(op.getClass()).toString());
            if(!left.hasDescendantOrSelf(right))
                error("Type Error(40)");
        } else
        if(r instanceof Local)
        {
            Local loc = (Local)r;
            if(!left.hasDescendantOrSelf(hierarchy.typeNode(loc.getType())))
                if(fix)
                    stmt.setRightOp(insertCast(loc, left.type(), stmt));
                else
                    error("Type Error(41)");
        } else
        if(r instanceof InstanceFieldRef)
        {
            InstanceFieldRef ref = (InstanceFieldRef)r;
            Local base = (Local)ref.getBase();
            RefType classTy = ref.getField().getDeclaringClass().getType();
            if(!hierarchy.typeNode(base.getType()).hasAncestorOrSelf(hierarchy.typeNode(classTy)))
                if(fix)
                    ref.setBase(insertCast(base, classTy, stmt));
                else
                    error("Type Error(42)");
            if(!left.hasDescendantOrSelf(hierarchy.typeNode(ref.getField().getType())))
                error("Type Error(43)");
        } else
        if(r instanceof StaticFieldRef)
        {
            StaticFieldRef ref = (StaticFieldRef)r;
            if(!left.hasDescendantOrSelf(hierarchy.typeNode(ref.getField().getType())))
                error("Type Error(44)");
        } else
        {
            throw new RuntimeException((new StringBuilder()).append("Unhandled assignment right hand side type: ").append(r.getClass()).toString());
        }
    }

    public void caseIdentityStmt(IdentityStmt stmt)
    {
        TypeNode left = hierarchy.typeNode(((Local)stmt.getLeftOp()).getType());
        Value r = stmt.getRightOp();
        if(r instanceof CaughtExceptionRef)
        {
            Iterator iterator = TrapManager.getExceptionTypesOf(stmt, stmtBody).iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Type t = (Type)iterator.next();
                if(!left.hasDescendantOrSelf(hierarchy.typeNode(t)))
                    error("Type Error(47)");
            } while(true);
            if(!left.hasAncestorOrSelf(hierarchy.typeNode(Scene.v().getBaseExceptionType())))
                error("Type Error(48)");
        } else
        {
            TypeNode right = hierarchy.typeNode(r.getType());
            if(!left.hasDescendantOrSelf(right))
                error((new StringBuilder()).append("Type Error(46) [").append(left).append(" <- ").append(right).append("]").toString());
        }
    }

    public void caseEnterMonitorStmt(EnterMonitorStmt stmt)
    {
        Value op = stmt.getOp();
        if(op instanceof Local)
        {
            TypeNode opTy = hierarchy.typeNode(((Local)op).getType());
            if(!opTy.hasAncestorOrSelf(hierarchy.typeNode(RefType.v("java.lang.Object"))))
                error("Type Error(49)");
        }
    }

    public void caseExitMonitorStmt(ExitMonitorStmt stmt)
    {
        Value op = stmt.getOp();
        if(op instanceof Local)
        {
            TypeNode opTy = hierarchy.typeNode(((Local)op).getType());
            if(!opTy.hasAncestorOrSelf(hierarchy.typeNode(RefType.v("java.lang.Object"))))
                error("Type Error(49)");
        }
    }

    public void caseGotoStmt(GotoStmt gotostmt)
    {
    }

    public void caseIfStmt(IfStmt stmt)
    {
        ConditionExpr expr = (ConditionExpr)stmt.getCondition();
        Value lv = expr.getOp1();
        Value rv = expr.getOp2();
        TypeNode lop;
        if(lv instanceof Local)
            lop = hierarchy.typeNode(((Local)lv).getType());
        else
        if(lv instanceof DoubleConstant)
            lop = hierarchy.typeNode(DoubleType.v());
        else
        if(lv instanceof FloatConstant)
            lop = hierarchy.typeNode(FloatType.v());
        else
        if(lv instanceof IntConstant)
            lop = hierarchy.typeNode(IntType.v());
        else
        if(lv instanceof LongConstant)
            lop = hierarchy.typeNode(LongType.v());
        else
        if(lv instanceof NullConstant)
            lop = hierarchy.typeNode(NullType.v());
        else
        if(lv instanceof StringConstant)
            lop = hierarchy.typeNode(RefType.v("java.lang.String"));
        else
        if(lv instanceof ClassConstant)
            lop = hierarchy.typeNode(RefType.v("java.lang.Class"));
        else
            throw new RuntimeException((new StringBuilder()).append("Unhandled binary expression left operand type: ").append(lv.getClass()).toString());
        TypeNode rop;
        if(rv instanceof Local)
            rop = hierarchy.typeNode(((Local)rv).getType());
        else
        if(rv instanceof DoubleConstant)
            rop = hierarchy.typeNode(DoubleType.v());
        else
        if(rv instanceof FloatConstant)
            rop = hierarchy.typeNode(FloatType.v());
        else
        if(rv instanceof IntConstant)
            rop = hierarchy.typeNode(IntType.v());
        else
        if(rv instanceof LongConstant)
            rop = hierarchy.typeNode(LongType.v());
        else
        if(rv instanceof NullConstant)
            rop = hierarchy.typeNode(NullType.v());
        else
        if(rv instanceof StringConstant)
            rop = hierarchy.typeNode(RefType.v("java.lang.String"));
        else
        if(rv instanceof ClassConstant)
            rop = hierarchy.typeNode(RefType.v("java.lang.Class"));
        else
            throw new RuntimeException((new StringBuilder()).append("Unhandled binary expression right operand type: ").append(rv.getClass()).toString());
        try
        {
            lop.lca(rop);
        }
        catch(TypeException e)
        {
            error(e.getMessage());
        }
    }

    public void caseLookupSwitchStmt(LookupSwitchStmt stmt)
    {
        Value key = stmt.getKey();
        if((key instanceof Local) && !hierarchy.typeNode(((Local)key).getType()).hasAncestorOrSelf(hierarchy.typeNode(IntType.v())))
            error("Type Error(50)");
    }

    public void caseNopStmt(NopStmt nopstmt)
    {
    }

    public void caseReturnStmt(ReturnStmt stmt)
    {
        Value op = stmt.getOp();
        if(op instanceof Local)
        {
            Local opLocal = (Local)op;
            Type returnType = stmtBody.getMethod().getReturnType();
            if(!hierarchy.typeNode(opLocal.getType()).hasAncestorOrSelf(hierarchy.typeNode(returnType)))
                if(fix)
                    stmt.setOp(insertCast(opLocal, returnType, stmt));
                else
                    error("Type Error(51)");
        }
    }

    public void caseReturnVoidStmt(ReturnVoidStmt returnvoidstmt)
    {
    }

    public void caseTableSwitchStmt(TableSwitchStmt stmt)
    {
        Value key = stmt.getKey();
        if((key instanceof Local) && !hierarchy.typeNode(((Local)key).getType()).hasAncestorOrSelf(hierarchy.typeNode(IntType.v())))
            error("Type Error(52)");
    }

    public void caseThrowStmt(ThrowStmt stmt)
    {
        Value op = stmt.getOp();
        if(op instanceof Local)
        {
            Local opLocal = (Local)op;
            TypeNode opTy = hierarchy.typeNode(opLocal.getType());
            if(!opTy.hasAncestorOrSelf(hierarchy.typeNode(Scene.v().getBaseExceptionType())))
                if(fix)
                    stmt.setOp(insertCast(opLocal, Scene.v().getBaseExceptionType(), stmt));
                else
                    error("Type Error(53)");
        }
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

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/typing/ConstraintChecker);
    private final ClassHierarchy hierarchy;
    private final boolean fix;
    private JimpleBody stmtBody;
    private LocalGenerator localGenerator;

}
