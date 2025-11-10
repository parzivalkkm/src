// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AugEvalFunction.java

package soot.jimple.toolkits.typing.fast;

import java.util.*;
import soot.*;
import soot.jimple.*;

// Referenced classes of package soot.jimple.toolkits.typing.fast:
//            WeakObjectType, IEvalFunction, Typing, AugHierarchy, 
//            BytecodeHierarchy, BottomType, Integer1Type, Integer127Type, 
//            Integer32767Type

public class AugEvalFunction
    implements IEvalFunction
{

    public AugEvalFunction(JimpleBody jb)
    {
        this.jb = jb;
    }

    public static Type eval_(Typing tg, Value expr, Stmt stmt, JimpleBody jb)
    {
        if(expr instanceof ThisRef)
            return ((ThisRef)expr).getType();
        if(expr instanceof ParameterRef)
            return ((ParameterRef)expr).getType();
        if(expr instanceof Local)
            return tg != null ? tg.get((Local)expr) : null;
        if(expr instanceof BinopExpr)
        {
            BinopExpr be = (BinopExpr)expr;
            Type tl = eval_(tg, be.getOp1(), stmt, jb);
            Type tr = eval_(tg, be.getOp2(), stmt, jb);
            if((expr instanceof CmpExpr) || (expr instanceof CmpgExpr) || (expr instanceof CmplExpr))
                return ByteType.v();
            if((expr instanceof GeExpr) || (expr instanceof GtExpr) || (expr instanceof LeExpr) || (expr instanceof LtExpr) || (expr instanceof EqExpr) || (expr instanceof NeExpr))
                return BooleanType.v();
            if((expr instanceof ShlExpr) || (expr instanceof ShrExpr) || (expr instanceof UshrExpr))
                return ((Type) ((tl instanceof IntegerType) ? IntType.v() : tl));
            if((expr instanceof AddExpr) || (expr instanceof SubExpr) || (expr instanceof MulExpr) || (expr instanceof DivExpr) || (expr instanceof RemExpr))
                return ((Type) ((tl instanceof IntegerType) ? IntType.v() : tl));
            if((expr instanceof AndExpr) || (expr instanceof OrExpr) || (expr instanceof XorExpr))
            {
                if((tl instanceof IntegerType) && (tr instanceof IntegerType))
                {
                    if(tl instanceof BooleanType)
                        return ((Type) ((tr instanceof BooleanType) ? BooleanType.v() : tr));
                    if(tr instanceof BooleanType)
                        return tl;
                    Collection rs = AugHierarchy.lcas_(tl, tr, false);
                    if(rs.isEmpty())
                        throw new RuntimeException();
                    if(!$assertionsDisabled && rs.size() != 1)
                        throw new AssertionError();
                    else
                        return (Type)rs.iterator().next();
                } else
                {
                    return (tl instanceof RefLikeType) ? tr : tl;
                }
            } else
            {
                throw new RuntimeException((new StringBuilder()).append("Unhandled binary expression: ").append(expr).toString());
            }
        }
        if(expr instanceof NegExpr)
        {
            Type t = eval_(tg, ((NegExpr)expr).getOp(), stmt, jb);
            if(t instanceof IntegerType)
                return IntType.v();
            else
                return t;
        }
        if(expr instanceof CaughtExceptionRef)
        {
            RefType throwableType = Scene.v().getBaseExceptionType();
            RefType r = null;
            for(Iterator iterator = TrapManager.getExceptionTypesOf(stmt, jb).iterator(); iterator.hasNext();)
            {
                RefType t = (RefType)iterator.next();
                if(t.getSootClass().isPhantom())
                    r = throwableType;
                else
                if(r == null)
                    r = t;
                else
                    r = BytecodeHierarchy.lcsc(r, t, throwableType);
            }

            if(r == null)
                throw new RuntimeException("Exception reference used other than as the first statement of an exception handler.");
            else
                return r;
        }
        if(expr instanceof ArrayRef)
        {
            Type at = tg.get((Local)((ArrayRef)expr).getBase());
            if(at instanceof ArrayType)
                return ((ArrayType)at).getElementType();
            if(at instanceof WeakObjectType)
                return at;
            if(at instanceof RefType)
            {
                String name = ((RefType)at).getSootClass().getName();
                if(name.equals(Scene.v().getObjectType().toString()))
                    return new WeakObjectType(name);
                String s = name;
                byte byte0 = -1;
                switch(s.hashCode())
                {
                case -2034166429: 
                    if(s.equals("java.lang.Cloneable"))
                        byte0 = 0;
                    break;

                case 1063877011: 
                    if(s.equals("java.lang.Object"))
                        byte0 = 1;
                    break;

                case 1832181019: 
                    if(s.equals("java.io.Serializable"))
                        byte0 = 2;
                    break;

                case -1630038566: 
                    if(s.equals("System.Array"))
                        byte0 = 3;
                    break;
                }
                switch(byte0)
                {
                case 0: // '\0'
                case 1: // '\001'
                case 2: // '\002'
                case 3: // '\003'
                    return new WeakObjectType(name);
                }
                return BottomType.v();
            } else
            {
                return BottomType.v();
            }
        }
        if(expr instanceof NewArrayExpr)
            return ((NewArrayExpr)expr).getBaseType().makeArrayType();
        if(expr instanceof NewMultiArrayExpr)
            return ((NewMultiArrayExpr)expr).getBaseType();
        if(expr instanceof CastExpr)
            return ((CastExpr)expr).getCastType();
        if(expr instanceof InstanceOfExpr)
            return BooleanType.v();
        if(expr instanceof LengthExpr)
            return IntType.v();
        if(expr instanceof InvokeExpr)
            return ((InvokeExpr)expr).getMethodRef().getReturnType();
        if(expr instanceof NewExpr)
            return ((NewExpr)expr).getBaseType();
        if(expr instanceof FieldRef)
            return ((FieldRef)expr).getType();
        if(expr instanceof DoubleConstant)
            return DoubleType.v();
        if(expr instanceof FloatConstant)
            return FloatType.v();
        if(expr instanceof IntConstant)
        {
            int value = ((IntConstant)expr).value;
            if(value >= 0 && value < 2)
                return Integer1Type.v();
            if(value >= 2 && value < 128)
                return Integer127Type.v();
            if(value >= -128 && value < 0)
                return ByteType.v();
            if(value >= 128 && value < 32768)
                return Integer32767Type.v();
            if(value >= -32768 && value < -128)
                return ShortType.v();
            if(value >= 32768 && value < 0x10000)
                return CharType.v();
            else
                return IntType.v();
        }
        if(expr instanceof LongConstant)
            return LongType.v();
        if(expr instanceof NullConstant)
            return NullType.v();
        if(expr instanceof StringConstant)
            return RefType.v("java.lang.String");
        if(expr instanceof ClassConstant)
            return RefType.v("java.lang.Class");
        if(expr instanceof MethodHandle)
            return RefType.v("java.lang.invoke.MethodHandle");
        if(expr instanceof MethodType)
            return RefType.v("java.lang.invoke.MethodType");
        else
            throw new RuntimeException((new StringBuilder()).append("Unhandled expression: ").append(expr).toString());
    }

    public Collection eval(Typing tg, Value expr, Stmt stmt)
    {
        return Collections.singletonList(eval_(tg, expr, stmt, jb));
    }

    private final JimpleBody jb;
    static final boolean $assertionsDisabled = !soot/jimple/toolkits/typing/fast/AugEvalFunction.desiredAssertionStatus();

}
