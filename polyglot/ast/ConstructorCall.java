// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstructorCall.java

package polyglot.ast;

import java.util.List;
import polyglot.types.ConstructorInstance;
import polyglot.util.Enum;

// Referenced classes of package polyglot.ast:
//            Stmt, ProcedureCall, Expr

public interface ConstructorCall
    extends Stmt, ProcedureCall
{
    public static class Kind extends Enum
    {

        public Kind(String name)
        {
            super(name);
        }
    }


    public abstract Expr qualifier();

    public abstract ConstructorCall qualifier(Expr expr);

    public abstract Kind kind();

    public abstract ConstructorCall kind(Kind kind1);

    public abstract List arguments();

    public abstract ProcedureCall arguments(List list);

    public abstract ConstructorInstance constructorInstance();

    public abstract ConstructorCall constructorInstance(ConstructorInstance constructorinstance);

    public static final Kind SUPER = new Kind("super");
    public static final Kind THIS = new Kind("this");

}
