// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InsnNode.java

package org.objectweb.asm.tree;

import java.util.Map;
import org.objectweb.asm.MethodVisitor;

// Referenced classes of package org.objectweb.asm.tree:
//            AbstractInsnNode

public class InsnNode extends AbstractInsnNode
{

    public InsnNode(int opcode)
    {
        super(opcode);
    }

    public int getType()
    {
        return 0;
    }

    public void accept(MethodVisitor methodVisitor)
    {
        methodVisitor.visitInsn(opcode);
        acceptAnnotations(methodVisitor);
    }

    public AbstractInsnNode clone(Map clonedLabels)
    {
        return (new InsnNode(opcode)).cloneAnnotations(this);
    }
}
