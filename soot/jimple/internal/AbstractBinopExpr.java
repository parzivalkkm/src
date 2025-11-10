// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractBinopExpr.java

package soot.jimple.internal;

import java.util.ArrayList;
import java.util.List;
import soot.*;
import soot.dotnet.types.DotnetBasicTypes;
import soot.grimp.PrecedenceTest;
import soot.jimple.Expr;
import soot.options.Options;

public abstract class AbstractBinopExpr
    implements Expr
{
    public static final class BinopExprEnum extends Enum
    {

        public static BinopExprEnum[] values()
        {
            return (BinopExprEnum[])$VALUES.clone();
        }

        public static BinopExprEnum valueOf(String name)
        {
            return (BinopExprEnum)Enum.valueOf(soot/jimple/internal/AbstractBinopExpr$BinopExprEnum, name);
        }

        public static final BinopExprEnum ABASTRACT_INT_LONG_BINOP_EXPR;
        public static final BinopExprEnum ABSTRACT_FLOAT_BINOP_EXPR;
        private static final BinopExprEnum $VALUES[];

        static 
        {
            ABASTRACT_INT_LONG_BINOP_EXPR = new BinopExprEnum("ABASTRACT_INT_LONG_BINOP_EXPR", 0);
            ABSTRACT_FLOAT_BINOP_EXPR = new BinopExprEnum("ABSTRACT_FLOAT_BINOP_EXPR", 1);
            $VALUES = (new BinopExprEnum[] {
                ABASTRACT_INT_LONG_BINOP_EXPR, ABSTRACT_FLOAT_BINOP_EXPR
            });
        }

        private BinopExprEnum(String s, int i)
        {
            super(s, i);
        }
    }


    protected AbstractBinopExpr(ValueBox op1Box, ValueBox op2Box)
    {
        this.op1Box = op1Box;
        this.op2Box = op2Box;
    }

    protected abstract String getSymbol();

    public abstract Object clone();

    public Value getOp1()
    {
        return op1Box.getValue();
    }

    public Value getOp2()
    {
        return op2Box.getValue();
    }

    public ValueBox getOp1Box()
    {
        return op1Box;
    }

    public ValueBox getOp2Box()
    {
        return op2Box;
    }

    public void setOp1(Value op1)
    {
        op1Box.setValue(op1);
    }

    public void setOp2(Value op2)
    {
        op2Box.setValue(op2);
    }

    public final List getUseBoxes()
    {
        List list = new ArrayList();
        list.addAll(op1Box.getValue().getUseBoxes());
        list.add(op1Box);
        list.addAll(op2Box.getValue().getUseBoxes());
        list.add(op2Box);
        return list;
    }

    public boolean equivTo(Object o)
    {
        if(o instanceof AbstractBinopExpr)
        {
            AbstractBinopExpr abe = (AbstractBinopExpr)o;
            return op1Box.getValue().equivTo(abe.op1Box.getValue()) && op2Box.getValue().equivTo(abe.op2Box.getValue()) && getSymbol().equals(abe.getSymbol());
        } else
        {
            return false;
        }
    }

    public int equivHashCode()
    {
        return op1Box.getValue().equivHashCode() * 101 + op2Box.getValue().equivHashCode() + 17 ^ getSymbol().hashCode();
    }

    public String toString()
    {
        return (new StringBuilder()).append(op1Box.getValue().toString()).append(getSymbol()).append(op2Box.getValue().toString()).toString();
    }

    public void toString(UnitPrinter up)
    {
        boolean needsBrackets = PrecedenceTest.needsBrackets(op1Box, this);
        if(needsBrackets)
            up.literal("(");
        op1Box.toString(up);
        if(needsBrackets)
            up.literal(")");
        up.literal(getSymbol());
        needsBrackets = PrecedenceTest.needsBracketsRight(op2Box, this);
        if(needsBrackets)
            up.literal("(");
        op2Box.toString(up);
        if(needsBrackets)
            up.literal(")");
    }

    protected Type getType(BinopExprEnum exprTypes)
    {
        Type t1 = op1Box.getValue().getType();
        Type t2 = op2Box.getValue().getType();
        IntType tyInt = IntType.v();
        ByteType tyByte = ByteType.v();
        ShortType tyShort = ShortType.v();
        CharType tyChar = CharType.v();
        BooleanType tyBool = BooleanType.v();
        if((tyInt.equals(t1) || tyByte.equals(t1) || tyShort.equals(t1) || tyChar.equals(t1) || tyBool.equals(t1)) && (tyInt.equals(t2) || tyByte.equals(t2) || tyShort.equals(t2) || tyChar.equals(t2) || tyBool.equals(t2)))
            return tyInt;
        LongType tyLong = LongType.v();
        if(tyLong.equals(t1) || tyLong.equals(t2))
            return tyLong;
        if(exprTypes.equals(BinopExprEnum.ABSTRACT_FLOAT_BINOP_EXPR))
        {
            DoubleType tyDouble = DoubleType.v();
            if(tyDouble.equals(t1) || tyDouble.equals(t2))
                return tyDouble;
            FloatType tyFloat = FloatType.v();
            if(tyFloat.equals(t1) || tyFloat.equals(t2))
                return tyFloat;
        }
        if(Options.v().src_prec() == 7 && (isSuperclassSystemEnum(t1) || isSuperclassSystemEnum(t2)))
            return tyInt;
        else
            return UnknownType.v();
    }

    public boolean isSuperclassSystemEnum(Type t)
    {
        if(Options.v().src_prec() != 7 || !(t instanceof RefType))
            return false;
        SootClass sootClass = ((RefType)t).getSootClass();
        if(sootClass == null)
            return false;
        SootClass superclass = sootClass.getSuperclass();
        if(superclass == null)
            return false;
        return superclass.getName().equals("System.Enum");
    }

    protected final ValueBox op1Box;
    protected final ValueBox op2Box;
}
