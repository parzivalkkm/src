// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayTypeNode.java

package polyglot.ast;


// Referenced classes of package polyglot.ast:
//            TypeNode

public interface ArrayTypeNode
    extends TypeNode
{

    public abstract TypeNode base();

    public abstract ArrayTypeNode base(TypeNode typenode);
}
