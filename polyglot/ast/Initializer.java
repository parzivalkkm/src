// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Initializer.java

package polyglot.ast;

import polyglot.types.Flags;
import polyglot.types.InitializerInstance;

// Referenced classes of package polyglot.ast:
//            CodeDecl

public interface Initializer
    extends CodeDecl
{

    public abstract Flags flags();

    public abstract Initializer flags(Flags flags1);

    public abstract InitializerInstance initializerInstance();

    public abstract Initializer initializerInstance(InitializerInstance initializerinstance);
}
