// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeNode.java

package polyglot.ast;

import polyglot.types.Type;

// Referenced classes of package polyglot.ast:
//            Receiver, QualifierNode

public interface TypeNode
    extends Receiver, QualifierNode
{

    public abstract TypeNode type(Type type1);
}
