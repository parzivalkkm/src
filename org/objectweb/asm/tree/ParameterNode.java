// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParameterNode.java

package org.objectweb.asm.tree;

import org.objectweb.asm.MethodVisitor;

public class ParameterNode
{

    public ParameterNode(String name, int access)
    {
        this.name = name;
        this.access = access;
    }

    public void accept(MethodVisitor methodVisitor)
    {
        methodVisitor.visitParameter(name, access);
    }

    public String name;
    public int access;
}
