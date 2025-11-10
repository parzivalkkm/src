// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   QualifierNode.java

package polyglot.ast;

import polyglot.types.Qualifier;

// Referenced classes of package polyglot.ast:
//            Prefix

public interface QualifierNode
    extends Prefix
{

    public abstract Qualifier qualifier();
}
