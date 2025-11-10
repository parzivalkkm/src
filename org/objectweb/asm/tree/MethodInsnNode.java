// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodInsnNode.java

package org.objectweb.asm.tree;

import java.util.Map;
import org.objectweb.asm.MethodVisitor;

// Referenced classes of package org.objectweb.asm.tree:
//            AbstractInsnNode

public class MethodInsnNode extends AbstractInsnNode
{

    public MethodInsnNode(int opcode, String owner, String name, String descriptor)
    {
        this(opcode, owner, name, descriptor, opcode == 185);
    }

    public MethodInsnNode(int opcode, String owner, String name, String descriptor, boolean isInterface)
    {
        super(opcode);
        this.owner = owner;
        this.name = name;
        desc = descriptor;
        itf = isInterface;
    }

    public void setOpcode(int opcode)
    {
        this.opcode = opcode;
    }

    public int getType()
    {
        return 5;
    }

    public void accept(MethodVisitor methodVisitor)
    {
        methodVisitor.visitMethodInsn(opcode, owner, name, desc, itf);
        acceptAnnotations(methodVisitor);
    }

    public AbstractInsnNode clone(Map clonedLabels)
    {
        return (new MethodInsnNode(opcode, owner, name, desc, itf)).cloneAnnotations(this);
    }

    public String owner;
    public String name;
    public String desc;
    public boolean itf;
}
