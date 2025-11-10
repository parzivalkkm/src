// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Special.java

package polyglot.ast;

import polyglot.util.Enum;

// Referenced classes of package polyglot.ast:
//            Expr, TypeNode

public interface Special
    extends Expr
{
    public static class Kind extends Enum
    {

        public Kind(String name)
        {
            super(name);
        }
    }


    public abstract Kind kind();

    public abstract Special kind(Kind kind1);

    public abstract TypeNode qualifier();

    public abstract Special qualifier(TypeNode typenode);

    public static final Kind SUPER = new Kind("super");
    public static final Kind THIS = new Kind("this");

}
