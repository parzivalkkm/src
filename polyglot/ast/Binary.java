// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Binary.java

package polyglot.ast;

import polyglot.util.Enum;

// Referenced classes of package polyglot.ast:
//            Expr, Precedence

public interface Binary
    extends Expr
{
    public static class Operator extends Enum
    {

        public Precedence precedence()
        {
            return prec;
        }

        Precedence prec;

        public Operator(String name, Precedence prec)
        {
            super(name);
            this.prec = prec;
        }
    }


    public abstract Expr left();

    public abstract Binary left(Expr expr);

    public abstract Operator operator();

    public abstract Binary operator(Operator operator1);

    public abstract Expr right();

    public abstract Binary right(Expr expr);

    public abstract boolean throwsArithmeticException();

    public abstract Binary precedence(Precedence precedence1);

    public static final Operator GT = new Operator(">", Precedence.RELATIONAL);
    public static final Operator LT = new Operator("<", Precedence.RELATIONAL);
    public static final Operator EQ = new Operator("==", Precedence.EQUAL);
    public static final Operator LE = new Operator("<=", Precedence.RELATIONAL);
    public static final Operator GE = new Operator(">=", Precedence.RELATIONAL);
    public static final Operator NE = new Operator("!=", Precedence.EQUAL);
    public static final Operator COND_OR = new Operator("||", Precedence.COND_OR);
    public static final Operator COND_AND = new Operator("&&", Precedence.COND_AND);
    public static final Operator ADD = new Operator("+", Precedence.ADD);
    public static final Operator SUB = new Operator("-", Precedence.ADD);
    public static final Operator MUL = new Operator("*", Precedence.MUL);
    public static final Operator DIV = new Operator("/", Precedence.MUL);
    public static final Operator MOD = new Operator("%", Precedence.MUL);
    public static final Operator BIT_OR = new Operator("|", Precedence.BIT_OR);
    public static final Operator BIT_AND = new Operator("&", Precedence.BIT_AND);
    public static final Operator BIT_XOR = new Operator("^", Precedence.BIT_XOR);
    public static final Operator SHL = new Operator("<<", Precedence.SHIFT);
    public static final Operator SHR = new Operator(">>", Precedence.SHIFT);
    public static final Operator USHR = new Operator(">>>", Precedence.SHIFT);

}
