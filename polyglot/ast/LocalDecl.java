// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalDecl.java

package polyglot.ast;

import polyglot.types.Flags;
import polyglot.types.LocalInstance;

// Referenced classes of package polyglot.ast:
//            ForInit, VarDecl, TypeNode, Expr

public interface LocalDecl
    extends ForInit, VarDecl
{

    public abstract LocalDecl flags(Flags flags1);

    public abstract LocalDecl type(TypeNode typenode);

    public abstract LocalDecl name(String s);

    public abstract Expr init();

    public abstract LocalDecl init(Expr expr);

    public abstract LocalDecl localInstance(LocalInstance localinstance);
}
