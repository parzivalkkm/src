// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Assign.java

package polyglot.ast;

import polyglot.util.Enum;

// Referenced classes of package polyglot.ast:
//            Expr

public interface Assign
    extends Expr
{
    public static class Operator extends Enum
    {

        public Operator(String name)
        {
            super(name);
        }
    }


    public abstract Expr left();

    public abstract Assign left(Expr expr);

    public abstract Operator operator();

    public abstract Assign operator(Operator operator1);

    public abstract Expr right();

    public abstract Assign right(Expr expr);

    public abstract boolean throwsArithmeticException();

    public static final Operator ASSIGN = new Operator("=");
    public static final Operator ADD_ASSIGN = new Operator("+=");
    public static final Operator SUB_ASSIGN = new Operator("-=");
    public static final Operator MUL_ASSIGN = new Operator("*=");
    public static final Operator DIV_ASSIGN = new Operator("/=");
    public static final Operator MOD_ASSIGN = new Operator("%=");
    public static final Operator BIT_AND_ASSIGN = new Operator("&=");
    public static final Operator BIT_OR_ASSIGN = new Operator("|=");
    public static final Operator BIT_XOR_ASSIGN = new Operator("^=");
    public static final Operator SHL_ASSIGN = new Operator("<<=");
    public static final Operator SHR_ASSIGN = new Operator(">>=");
    public static final Operator USHR_ASSIGN = new Operator(">>>=");

}
