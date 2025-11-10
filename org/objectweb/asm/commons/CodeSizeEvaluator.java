// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CodeSizeEvaluator.java

package org.objectweb.asm.commons;

import org.objectweb.asm.*;

public class CodeSizeEvaluator extends MethodVisitor
    implements Opcodes
{

    public CodeSizeEvaluator(MethodVisitor methodVisitor)
    {
        this(0x90000, methodVisitor);
    }

    protected CodeSizeEvaluator(int api, MethodVisitor methodVisitor)
    {
        super(api, methodVisitor);
    }

    public int getMinSize()
    {
        return minSize;
    }

    public int getMaxSize()
    {
        return maxSize;
    }

    public void visitInsn(int opcode)
    {
        minSize++;
        maxSize++;
        super.visitInsn(opcode);
    }

    public void visitIntInsn(int opcode, int operand)
    {
        if(opcode == 17)
        {
            minSize += 3;
            maxSize += 3;
        } else
        {
            minSize += 2;
            maxSize += 2;
        }
        super.visitIntInsn(opcode, operand);
    }

    public void visitVarInsn(int opcode, int varIndex)
    {
        if(varIndex < 4 && opcode != 169)
        {
            minSize++;
            maxSize++;
        } else
        if(varIndex >= 256)
        {
            minSize += 4;
            maxSize += 4;
        } else
        {
            minSize += 2;
            maxSize += 2;
        }
        super.visitVarInsn(opcode, varIndex);
    }

    public void visitTypeInsn(int opcode, String type)
    {
        minSize += 3;
        maxSize += 3;
        super.visitTypeInsn(opcode, type);
    }

    public void visitFieldInsn(int opcode, String owner, String name, String descriptor)
    {
        minSize += 3;
        maxSize += 3;
        super.visitFieldInsn(opcode, owner, name, descriptor);
    }

    public void visitMethodInsn(int opcodeAndSource, String owner, String name, String descriptor, boolean isInterface)
    {
        if(api < 0x50000 && (opcodeAndSource & 0x100) == 0)
        {
            super.visitMethodInsn(opcodeAndSource, owner, name, descriptor, isInterface);
            return;
        }
        int opcode = opcodeAndSource & 0xfffffeff;
        if(opcode == 185)
        {
            minSize += 5;
            maxSize += 5;
        } else
        {
            minSize += 3;
            maxSize += 3;
        }
        super.visitMethodInsn(opcodeAndSource, owner, name, descriptor, isInterface);
    }

    public transient void visitInvokeDynamicInsn(String name, String descriptor, Handle bootstrapMethodHandle, Object bootstrapMethodArguments[])
    {
        minSize += 5;
        maxSize += 5;
        super.visitInvokeDynamicInsn(name, descriptor, bootstrapMethodHandle, bootstrapMethodArguments);
    }

    public void visitJumpInsn(int opcode, Label label)
    {
        minSize += 3;
        if(opcode == 167 || opcode == 168)
            maxSize += 5;
        else
            maxSize += 8;
        super.visitJumpInsn(opcode, label);
    }

    public void visitLdcInsn(Object value)
    {
        if((value instanceof Long) || (value instanceof Double) || (value instanceof ConstantDynamic) && ((ConstantDynamic)value).getSize() == 2)
        {
            minSize += 3;
            maxSize += 3;
        } else
        {
            minSize += 2;
            maxSize += 3;
        }
        super.visitLdcInsn(value);
    }

    public void visitIincInsn(int varIndex, int increment)
    {
        if(varIndex > 255 || increment > 127 || increment < -128)
        {
            minSize += 6;
            maxSize += 6;
        } else
        {
            minSize += 3;
            maxSize += 3;
        }
        super.visitIincInsn(varIndex, increment);
    }

    public transient void visitTableSwitchInsn(int min, int max, Label dflt, Label labels[])
    {
        minSize += 13 + labels.length * 4;
        maxSize += 16 + labels.length * 4;
        super.visitTableSwitchInsn(min, max, dflt, labels);
    }

    public void visitLookupSwitchInsn(Label dflt, int keys[], Label labels[])
    {
        minSize += 9 + keys.length * 8;
        maxSize += 12 + keys.length * 8;
        super.visitLookupSwitchInsn(dflt, keys, labels);
    }

    public void visitMultiANewArrayInsn(String descriptor, int numDimensions)
    {
        minSize += 4;
        maxSize += 4;
        super.visitMultiANewArrayInsn(descriptor, numDimensions);
    }

    private int minSize;
    private int maxSize;
}
