// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultiANewArrayInsnNode.java

package org.objectweb.asm.tree;

import java.util.Map;
import org.objectweb.asm.MethodVisitor;

// Referenced classes of package org.objectweb.asm.tree:
//            AbstractInsnNode

public class MultiANewArrayInsnNode extends AbstractInsnNode
{

    public MultiANewArrayInsnNode(String descriptor, int numDimensions)
    {
        super(197);
        desc = descriptor;
        dims = numDimensions;
    }

    public int getType()
    {
        return 13;
    }

    public void accept(MethodVisitor methodVisitor)
    {
        methodVisitor.visitMultiANewArrayInsn(desc, dims);
        acceptAnnotations(methodVisitor);
    }

    public AbstractInsnNode clone(Map clonedLabels)
    {
        return (new MultiANewArrayInsnNode(desc, dims)).cloneAnnotations(this);
    }

    public String desc;
    public int dims;
}
