// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractInsnNode.java

package org.objectweb.asm.tree;

import java.util.*;
import org.objectweb.asm.MethodVisitor;

// Referenced classes of package org.objectweb.asm.tree:
//            TypeAnnotationNode, LabelNode

public abstract class AbstractInsnNode
{

    protected AbstractInsnNode(int opcode)
    {
        this.opcode = opcode;
        index = -1;
    }

    public int getOpcode()
    {
        return opcode;
    }

    public abstract int getType();

    public AbstractInsnNode getPrevious()
    {
        return previousInsn;
    }

    public AbstractInsnNode getNext()
    {
        return nextInsn;
    }

    public abstract void accept(MethodVisitor methodvisitor);

    protected final void acceptAnnotations(MethodVisitor methodVisitor)
    {
        if(visibleTypeAnnotations != null)
        {
            int i = 0;
            for(int n = visibleTypeAnnotations.size(); i < n; i++)
            {
                TypeAnnotationNode typeAnnotation = (TypeAnnotationNode)visibleTypeAnnotations.get(i);
                typeAnnotation.accept(methodVisitor.visitInsnAnnotation(typeAnnotation.typeRef, typeAnnotation.typePath, typeAnnotation.desc, true));
            }

        }
        if(invisibleTypeAnnotations != null)
        {
            int i = 0;
            for(int n = invisibleTypeAnnotations.size(); i < n; i++)
            {
                TypeAnnotationNode typeAnnotation = (TypeAnnotationNode)invisibleTypeAnnotations.get(i);
                typeAnnotation.accept(methodVisitor.visitInsnAnnotation(typeAnnotation.typeRef, typeAnnotation.typePath, typeAnnotation.desc, false));
            }

        }
    }

    public abstract AbstractInsnNode clone(Map map);

    static LabelNode clone(LabelNode label, Map clonedLabels)
    {
        return (LabelNode)clonedLabels.get(label);
    }

    static LabelNode[] clone(List labels, Map clonedLabels)
    {
        LabelNode clones[] = new LabelNode[labels.size()];
        int i = 0;
        for(int n = clones.length; i < n; i++)
            clones[i] = (LabelNode)clonedLabels.get(labels.get(i));

        return clones;
    }

    protected final AbstractInsnNode cloneAnnotations(AbstractInsnNode insnNode)
    {
        if(insnNode.visibleTypeAnnotations != null)
        {
            visibleTypeAnnotations = new ArrayList();
            int i = 0;
            for(int n = insnNode.visibleTypeAnnotations.size(); i < n; i++)
            {
                TypeAnnotationNode sourceAnnotation = (TypeAnnotationNode)insnNode.visibleTypeAnnotations.get(i);
                TypeAnnotationNode cloneAnnotation = new TypeAnnotationNode(sourceAnnotation.typeRef, sourceAnnotation.typePath, sourceAnnotation.desc);
                sourceAnnotation.accept(cloneAnnotation);
                visibleTypeAnnotations.add(cloneAnnotation);
            }

        }
        if(insnNode.invisibleTypeAnnotations != null)
        {
            invisibleTypeAnnotations = new ArrayList();
            int i = 0;
            for(int n = insnNode.invisibleTypeAnnotations.size(); i < n; i++)
            {
                TypeAnnotationNode sourceAnnotation = (TypeAnnotationNode)insnNode.invisibleTypeAnnotations.get(i);
                TypeAnnotationNode cloneAnnotation = new TypeAnnotationNode(sourceAnnotation.typeRef, sourceAnnotation.typePath, sourceAnnotation.desc);
                sourceAnnotation.accept(cloneAnnotation);
                invisibleTypeAnnotations.add(cloneAnnotation);
            }

        }
        return this;
    }

    public static final int INSN = 0;
    public static final int INT_INSN = 1;
    public static final int VAR_INSN = 2;
    public static final int TYPE_INSN = 3;
    public static final int FIELD_INSN = 4;
    public static final int METHOD_INSN = 5;
    public static final int INVOKE_DYNAMIC_INSN = 6;
    public static final int JUMP_INSN = 7;
    public static final int LABEL = 8;
    public static final int LDC_INSN = 9;
    public static final int IINC_INSN = 10;
    public static final int TABLESWITCH_INSN = 11;
    public static final int LOOKUPSWITCH_INSN = 12;
    public static final int MULTIANEWARRAY_INSN = 13;
    public static final int FRAME = 14;
    public static final int LINE = 15;
    protected int opcode;
    public List visibleTypeAnnotations;
    public List invisibleTypeAnnotations;
    AbstractInsnNode previousInsn;
    AbstractInsnNode nextInsn;
    int index;
}
