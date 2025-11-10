// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstructorDecl.java

package polyglot.ast;

import java.util.List;
import polyglot.types.ConstructorInstance;
import polyglot.types.Flags;

// Referenced classes of package polyglot.ast:
//            ProcedureDecl

public interface ConstructorDecl
    extends ProcedureDecl
{

    public abstract Flags flags();

    public abstract ConstructorDecl flags(Flags flags1);

    public abstract String name();

    public abstract ConstructorDecl name(String s);

    public abstract List formals();

    public abstract ConstructorDecl formals(List list);

    public abstract List throwTypes();

    public abstract ConstructorDecl throwTypes(List list);

    public abstract ConstructorInstance constructorInstance();

    public abstract ConstructorDecl constructorInstance(ConstructorInstance constructorinstance);
}
