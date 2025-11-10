// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   New.java

package polyglot.ast;

import java.util.List;
import polyglot.types.ConstructorInstance;
import polyglot.types.ParsedClassType;

// Referenced classes of package polyglot.ast:
//            Expr, ProcedureCall, TypeNode, ClassBody

public interface New
    extends Expr, ProcedureCall
{

    public abstract ParsedClassType anonType();

    public abstract New anonType(ParsedClassType parsedclasstype);

    public abstract ConstructorInstance constructorInstance();

    public abstract New constructorInstance(ConstructorInstance constructorinstance);

    public abstract Expr qualifier();

    public abstract New qualifier(Expr expr);

    public abstract TypeNode objectType();

    public abstract New objectType(TypeNode typenode);

    public abstract List arguments();

    public abstract ProcedureCall arguments(List list);

    public abstract ClassBody body();

    public abstract New body(ClassBody classbody);
}
