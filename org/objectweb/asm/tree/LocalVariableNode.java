// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalVariableNode.java

package org.objectweb.asm.tree;

import org.objectweb.asm.MethodVisitor;

// Referenced classes of package org.objectweb.asm.tree:
//            LabelNode

public class LocalVariableNode
{

    public LocalVariableNode(String name, String descriptor, String signature, LabelNode start, LabelNode end, int index)
    {
        this.name = name;
        desc = descriptor;
        this.signature = signature;
        this.start = start;
        this.end = end;
        this.index = index;
    }

    public void accept(MethodVisitor methodVisitor)
    {
        methodVisitor.visitLocalVariable(name, desc, signature, start.getLabel(), end.getLabel(), index);
    }

    public String name;
    public String desc;
    public String signature;
    public LabelNode start;
    public LabelNode end;
    public int index;
}
