// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InvokeDynamicInsnNode.java

package org.objectweb.asm.tree;

import java.util.Map;
import org.objectweb.asm.Handle;
import org.objectweb.asm.MethodVisitor;

// Referenced classes of package org.objectweb.asm.tree:
//            AbstractInsnNode

public class InvokeDynamicInsnNode extends AbstractInsnNode
{

    public transient InvokeDynamicInsnNode(String name, String descriptor, Handle bootstrapMethodHandle, Object bootstrapMethodArguments[])
    {
        super(186);
        this.name = name;
        desc = descriptor;
        bsm = bootstrapMethodHandle;
        bsmArgs = bootstrapMethodArguments;
    }

    public int getType()
    {
        return 6;
    }

    public void accept(MethodVisitor methodVisitor)
    {
        methodVisitor.visitInvokeDynamicInsn(name, desc, bsm, bsmArgs);
        acceptAnnotations(methodVisitor);
    }

    public AbstractInsnNode clone(Map clonedLabels)
    {
        return (new InvokeDynamicInsnNode(name, desc, bsm, bsmArgs)).cloneAnnotations(this);
    }

    public String name;
    public String desc;
    public Handle bsm;
    public Object bsmArgs[];
}
