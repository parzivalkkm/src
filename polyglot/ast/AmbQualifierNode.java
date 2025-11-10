// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AmbQualifierNode.java

package polyglot.ast;


// Referenced classes of package polyglot.ast:
//            Ambiguous, QualifierNode

public interface AmbQualifierNode
    extends Ambiguous, QualifierNode
{

    public abstract QualifierNode qual();

    public abstract String name();
}
