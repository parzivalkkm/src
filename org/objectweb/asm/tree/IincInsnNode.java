// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IincInsnNode.java

package org.objectweb.asm.tree;

import java.util.Map;
import org.objectweb.asm.MethodVisitor;

// Referenced classes of package org.objectweb.asm.tree:
//            AbstractInsnNode

public class IincInsnNode extends AbstractInsnNode
{

    public IincInsnNode(int varIndex, int incr)
    {
        super(132);
        var = varIndex;
        this.incr = incr;
    }

    public int getType()
    {
        return 10;
    }

    public void accept(MethodVisitor methodVisitor)
    {
        methodVisitor.visitIincInsn(var, incr);
        acceptAnnotations(methodVisitor);
    }

    public AbstractInsnNode clone(Map clonedLabels)
    {
        return (new IincInsnNode(var, incr)).cloneAnnotations(this);
    }

    public int var;
    public int incr;
}
