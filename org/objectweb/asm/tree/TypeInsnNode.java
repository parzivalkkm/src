// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeInsnNode.java

package org.objectweb.asm.tree;

import java.util.Map;
import org.objectweb.asm.MethodVisitor;

// Referenced classes of package org.objectweb.asm.tree:
//            AbstractInsnNode

public class TypeInsnNode extends AbstractInsnNode
{

    public TypeInsnNode(int opcode, String type)
    {
        super(opcode);
        desc = type;
    }

    public void setOpcode(int opcode)
    {
        this.opcode = opcode;
    }

    public int getType()
    {
        return 3;
    }

    public void accept(MethodVisitor methodVisitor)
    {
        methodVisitor.visitTypeInsn(opcode, desc);
        acceptAnnotations(methodVisitor);
    }

    public AbstractInsnNode clone(Map clonedLabels)
    {
        return (new TypeInsnNode(opcode, desc)).cloneAnnotations(this);
    }

    public String desc;
}
