// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TopLevelDecl.java

package polyglot.ast;

import polyglot.types.Flags;
import polyglot.types.Named;

// Referenced classes of package polyglot.ast:
//            Node

public interface TopLevelDecl
    extends Node
{

    public abstract Flags flags();

    public abstract String name();

    public abstract Named declaration();
}
