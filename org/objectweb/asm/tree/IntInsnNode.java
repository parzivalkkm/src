// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntInsnNode.java

package org.objectweb.asm.tree;

import java.util.Map;
import org.objectweb.asm.MethodVisitor;

// Referenced classes of package org.objectweb.asm.tree:
//            AbstractInsnNode

public class IntInsnNode extends AbstractInsnNode
{

    public IntInsnNode(int opcode, int operand)
    {
        super(opcode);
        this.operand = operand;
    }

    public void setOpcode(int opcode)
    {
        this.opcode = opcode;
    }

    public int getType()
    {
        return 1;
    }

    public void accept(MethodVisitor methodVisitor)
    {
        methodVisitor.visitIntInsn(opcode, operand);
        acceptAnnotations(methodVisitor);
    }

    public AbstractInsnNode clone(Map clonedLabels)
    {
        return (new IntInsnNode(opcode, operand)).cloneAnnotations(this);
    }

    public int operand;
}
