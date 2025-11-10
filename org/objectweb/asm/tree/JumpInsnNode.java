// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JumpInsnNode.java

package org.objectweb.asm.tree;

import java.util.Map;
import org.objectweb.asm.MethodVisitor;

// Referenced classes of package org.objectweb.asm.tree:
//            AbstractInsnNode, LabelNode

public class JumpInsnNode extends AbstractInsnNode
{

    public JumpInsnNode(int opcode, LabelNode label)
    {
        super(opcode);
        this.label = label;
    }

    public void setOpcode(int opcode)
    {
        this.opcode = opcode;
    }

    public int getType()
    {
        return 7;
    }

    public void accept(MethodVisitor methodVisitor)
    {
        methodVisitor.visitJumpInsn(opcode, label.getLabel());
        acceptAnnotations(methodVisitor);
    }

    public AbstractInsnNode clone(Map clonedLabels)
    {
        return (new JumpInsnNode(opcode, clone(label, clonedLabels))).cloneAnnotations(this);
    }

    public LabelNode label;
}
