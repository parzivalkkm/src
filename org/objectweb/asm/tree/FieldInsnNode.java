// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldInsnNode.java

package org.objectweb.asm.tree;

import java.util.Map;
import org.objectweb.asm.MethodVisitor;

// Referenced classes of package org.objectweb.asm.tree:
//            AbstractInsnNode

public class FieldInsnNode extends AbstractInsnNode
{

    public FieldInsnNode(int opcode, String owner, String name, String descriptor)
    {
        super(opcode);
        this.owner = owner;
        this.name = name;
        desc = descriptor;
    }

    public void setOpcode(int opcode)
    {
        this.opcode = opcode;
    }

    public int getType()
    {
        return 4;
    }

    public void accept(MethodVisitor methodVisitor)
    {
        methodVisitor.visitFieldInsn(opcode, owner, name, desc);
        acceptAnnotations(methodVisitor);
    }

    public AbstractInsnNode clone(Map clonedLabels)
    {
        return (new FieldInsnNode(opcode, owner, name, desc)).cloneAnnotations(this);
    }

    public String owner;
    public String name;
    public String desc;
}
