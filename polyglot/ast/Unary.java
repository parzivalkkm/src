// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Unary.java

package polyglot.ast;

import polyglot.util.Enum;

// Referenced classes of package polyglot.ast:
//            Expr

public interface Unary
    extends Expr
{
    public static class Operator extends Enum
    {

        public boolean isPrefix()
        {
            return prefix;
        }

        public String toString()
        {
            return name;
        }

        boolean prefix;
        String name;

        public Operator(String name, boolean prefix)
        {
            super(name + (prefix ? "" : "post"));
            this.name = name;
            this.prefix = prefix;
        }
    }


    public abstract Expr expr();

    public abstract Unary expr(Expr expr1);

    public abstract Operator operator();

    public abstract Unary operator(Operator operator1);

    public static final Operator BIT_NOT = new Operator("~", true);
    public static final Operator NEG = new Operator("-", true);
    public static final Operator POST_INC = new Operator("++", false);
    public static final Operator POST_DEC = new Operator("--", false);
    public static final Operator PRE_INC = new Operator("++", true);
    public static final Operator PRE_DEC = new Operator("--", true);
    public static final Operator POS = new Operator("+", true);
    public static final Operator NOT = new Operator("!", true);

}
