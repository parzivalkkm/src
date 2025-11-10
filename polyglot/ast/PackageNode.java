// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PackageNode.java

package polyglot.ast;

import polyglot.types.Package;

// Referenced classes of package polyglot.ast:
//            Node, Prefix, QualifierNode

public interface PackageNode
    extends Node, Prefix, QualifierNode
{

    public abstract Package package_();

    public abstract PackageNode package_(Package package1);
}
