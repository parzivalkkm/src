// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AmbTypeNode.java

package polyglot.ast;


// Referenced classes of package polyglot.ast:
//            TypeNode, Ambiguous, QualifierNode

public interface AmbTypeNode
    extends TypeNode, Ambiguous
{

    public abstract QualifierNode qual();

    public abstract AmbTypeNode qual(QualifierNode qualifiernode);

    public abstract String name();

    public abstract AmbTypeNode name(String s);
}
