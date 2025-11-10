// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LdcInsnNode.java

package org.objectweb.asm.tree;

import java.util.Map;
import org.objectweb.asm.MethodVisitor;

// Referenced classes of package org.objectweb.asm.tree:
//            AbstractInsnNode

public class LdcInsnNode extends AbstractInsnNode
{

    public LdcInsnNode(Object value)
    {
        super(18);
        cst = value;
    }

    public int getType()
    {
        return 9;
    }

    public void accept(MethodVisitor methodVisitor)
    {
        methodVisitor.visitLdcInsn(cst);
        acceptAnnotations(methodVisitor);
    }

    public AbstractInsnNode clone(Map clonedLabels)
    {
        return (new LdcInsnNode(cst)).cloneAnnotations(this);
    }

    public Object cst;
}
