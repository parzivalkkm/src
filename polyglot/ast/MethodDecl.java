// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodDecl.java

package polyglot.ast;

import java.util.List;
import polyglot.types.Flags;
import polyglot.types.MethodInstance;

// Referenced classes of package polyglot.ast:
//            ProcedureDecl, TypeNode

public interface MethodDecl
    extends ProcedureDecl
{

    public abstract Flags flags();

    public abstract MethodDecl flags(Flags flags1);

    public abstract TypeNode returnType();

    public abstract MethodDecl returnType(TypeNode typenode);

    public abstract String name();

    public abstract MethodDecl name(String s);

    public abstract List formals();

    public abstract MethodDecl formals(List list);

    public abstract List throwTypes();

    public abstract MethodDecl throwTypes(List list);

    public abstract MethodInstance methodInstance();

    public abstract MethodDecl methodInstance(MethodInstance methodinstance);
}
