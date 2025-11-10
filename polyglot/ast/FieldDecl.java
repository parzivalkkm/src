// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldDecl.java

package polyglot.ast;

import polyglot.types.*;

// Referenced classes of package polyglot.ast:
//            ClassMember, TypeNode, Expr

public interface FieldDecl
    extends ClassMember
{

    public abstract Type declType();

    public abstract Flags flags();

    public abstract FieldDecl flags(Flags flags1);

    public abstract TypeNode type();

    public abstract FieldDecl type(TypeNode typenode);

    public abstract String name();

    public abstract FieldDecl name(String s);

    public abstract Expr init();

    public abstract FieldDecl init(Expr expr);

    public abstract FieldInstance fieldInstance();

    public abstract FieldDecl fieldInstance(FieldInstance fieldinstance);

    public abstract InitializerInstance initializerInstance();

    public abstract FieldDecl initializerInstance(InitializerInstance initializerinstance);
}
