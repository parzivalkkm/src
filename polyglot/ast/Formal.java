// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Formal.java

package polyglot.ast;

import polyglot.types.Flags;
import polyglot.types.LocalInstance;

// Referenced classes of package polyglot.ast:
//            VarDecl, TypeNode

public interface Formal
    extends VarDecl
{

    public abstract Formal flags(Flags flags1);

    public abstract Formal type(TypeNode typenode);

    public abstract Formal name(String s);

    public abstract Formal localInstance(LocalInstance localinstance);
}
