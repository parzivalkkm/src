// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Catch.java

package polyglot.ast;

import polyglot.types.Type;

// Referenced classes of package polyglot.ast:
//            CompoundStmt, Formal, Block

public interface Catch
    extends CompoundStmt
{

    public abstract Type catchType();

    public abstract Formal formal();

    public abstract Catch formal(Formal formal1);

    public abstract Block body();

    public abstract Catch body(Block block);
}
