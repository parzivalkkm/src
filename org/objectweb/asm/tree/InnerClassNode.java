// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InnerClassNode.java

package org.objectweb.asm.tree;

import org.objectweb.asm.ClassVisitor;

public class InnerClassNode
{

    public InnerClassNode(String name, String outerName, String innerName, int access)
    {
        this.name = name;
        this.outerName = outerName;
        this.innerName = innerName;
        this.access = access;
    }

    public void accept(ClassVisitor classVisitor)
    {
        classVisitor.visitInnerClass(name, outerName, innerName, access);
    }

    public String name;
    public String outerName;
    public String innerName;
    public int access;
}
