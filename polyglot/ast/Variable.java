// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Variable.java

package polyglot.ast;

import polyglot.types.Flags;

// Referenced classes of package polyglot.ast:
//            Expr

public interface Variable
    extends Expr
{

    public abstract Flags flags();
}
