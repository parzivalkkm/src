// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VarInsnNode.java

package org.objectweb.asm.tree;

import java.util.Map;
import org.objectweb.asm.MethodVisitor;

// Referenced classes of package org.objectweb.asm.tree:
//            AbstractInsnNode

public class VarInsnNode extends AbstractInsnNode
{

    public VarInsnNode(int opcode, int varIndex)
    {
        super(opcode);
        var = varIndex;
    }

    public void setOpcode(int opcode)
    {
        this.opcode = opcode;
    }

    public int getType()
    {
        return 2;
    }

    public void accept(MethodVisitor methodVisitor)
    {
        methodVisitor.visitVarInsn(opcode, var);
        acceptAnnotations(methodVisitor);
    }

    public AbstractInsnNode clone(Map clonedLabels)
    {
        return (new VarInsnNode(opcode, var)).cloneAnnotations(this);
    }

    public int var;
}
