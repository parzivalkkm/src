// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VarDecl.java

package polyglot.ast;

import polyglot.types.*;

// Referenced classes of package polyglot.ast:
//            Term, TypeNode

public interface VarDecl
    extends Term
{

    public abstract Type declType();

    public abstract Flags flags();

    public abstract TypeNode type();

    public abstract String name();

    public abstract LocalInstance localInstance();
}
