// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CodeDecl.java

package polyglot.ast;

import polyglot.types.CodeInstance;

// Referenced classes of package polyglot.ast:
//            ClassMember, Block

public interface CodeDecl
    extends ClassMember
{

    public abstract Block body();

    public abstract CodeDecl body(Block block);

    public abstract CodeInstance codeInstance();
}
