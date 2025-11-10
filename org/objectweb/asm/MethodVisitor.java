// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodVisitor.java

package org.objectweb.asm;


// Referenced classes of package org.objectweb.asm:
//            Constants, Handle, Type, ConstantDynamic, 
//            AnnotationVisitor, TypePath, Attribute, Label

public abstract class MethodVisitor
{

    protected MethodVisitor(int api)
    {
        this(api, null);
    }

    protected MethodVisitor(int api, MethodVisitor methodVisitor)
    {
        if(api != 0x90000 && api != 0x80000 && api != 0x70000 && api != 0x60000 && api != 0x50000 && api != 0x40000 && api != 0x10a0000)
            throw new IllegalArgumentException((new StringBuilder()).append("Unsupported api ").append(api).toString());
        if(api == 0x10a0000)
            Constants.checkAsmExperimental(this);
        this.api = api;
        mv = methodVisitor;
    }

    public MethodVisitor getDelegate()
    {
        return mv;
    }

    public void visitParameter(String name, int access)
    {
        if(api < 0x50000)
            throw new UnsupportedOperationException("This feature requires ASM5");
        if(mv != null)
            mv.visitParameter(name, access);
    }

    public AnnotationVisitor visitAnnotationDefault()
    {
        if(mv != null)
            return mv.visitAnnotationDefault();
        else
            return null;
    }

    public AnnotationVisitor visitAnnotation(String descriptor, boolean visible)
    {
        if(mv != null)
            return mv.visitAnnotation(descriptor, visible);
        else
            return null;
    }

    public AnnotationVisitor visitTypeAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        if(api < 0x50000)
            throw new UnsupportedOperationException("This feature requires ASM5");
        if(mv != null)
            return mv.visitTypeAnnotation(typeRef, typePath, descriptor, visible);
        else
            return null;
    }

    public void visitAnnotableParameterCount(int parameterCount, boolean visible)
    {
        if(mv != null)
            mv.visitAnnotableParameterCount(parameterCount, visible);
    }

    public AnnotationVisitor visitParameterAnnotation(int parameter, String descriptor, boolean visible)
    {
        if(mv != null)
            return mv.visitParameterAnnotation(parameter, descriptor, visible);
        else
            return null;
    }

    public void visitAttribute(Attribute attribute)
    {
        if(mv != null)
            mv.visitAttribute(attribute);
    }

    public void visitCode()
    {
        if(mv != null)
            mv.visitCode();
    }

    public void visitFrame(int type, int numLocal, Object local[], int numStack, Object stack[])
    {
        if(mv != null)
            mv.visitFrame(type, numLocal, local, numStack, stack);
    }

    public void visitInsn(int opcode)
    {
        if(mv != null)
            mv.visitInsn(opcode);
    }

    public void visitIntInsn(int opcode, int operand)
    {
        if(mv != null)
            mv.visitIntInsn(opcode, operand);
    }

    public void visitVarInsn(int opcode, int varIndex)
    {
        if(mv != null)
            mv.visitVarInsn(opcode, varIndex);
    }

    public void visitTypeInsn(int opcode, String type)
    {
        if(mv != null)
            mv.visitTypeInsn(opcode, type);
    }

    public void visitFieldInsn(int opcode, String owner, String name, String descriptor)
    {
        if(mv != null)
            mv.visitFieldInsn(opcode, owner, name, descriptor);
    }

    /**
     * @deprecated Method visitMethodInsn is deprecated
     */

    public void visitMethodInsn(int opcode, String owner, String name, String descriptor)
    {
        int opcodeAndSource = opcode | (api >= 0x50000 ? 0 : 0x100);
        visitMethodInsn(opcodeAndSource, owner, name, descriptor, opcode == 185);
    }

    public void visitMethodInsn(int opcode, String owner, String name, String descriptor, boolean isInterface)
    {
        if(api < 0x50000 && (opcode & 0x100) == 0)
            if(isInterface != (opcode == 185))
            {
                throw new UnsupportedOperationException("INVOKESPECIAL/STATIC on interfaces requires ASM5");
            } else
            {
                visitMethodInsn(opcode, owner, name, descriptor);
                return;
            }
        if(mv != null)
            mv.visitMethodInsn(opcode & 0xfffffeff, owner, name, descriptor, isInterface);
    }

    public transient void visitInvokeDynamicInsn(String name, String descriptor, Handle bootstrapMethodHandle, Object bootstrapMethodArguments[])
    {
        if(api < 0x50000)
            throw new UnsupportedOperationException("This feature requires ASM5");
        if(mv != null)
            mv.visitInvokeDynamicInsn(name, descriptor, bootstrapMethodHandle, bootstrapMethodArguments);
    }

    public void visitJumpInsn(int opcode, Label label)
    {
        if(mv != null)
            mv.visitJumpInsn(opcode, label);
    }

    public void visitLabel(Label label)
    {
        if(mv != null)
            mv.visitLabel(label);
    }

    public void visitLdcInsn(Object value)
    {
        if(api < 0x50000 && ((value instanceof Handle) || (value instanceof Type) && ((Type)value).getSort() == 11))
            throw new UnsupportedOperationException("This feature requires ASM5");
        if(api < 0x70000 && (value instanceof ConstantDynamic))
            throw new UnsupportedOperationException("This feature requires ASM7");
        if(mv != null)
            mv.visitLdcInsn(value);
    }

    public void visitIincInsn(int varIndex, int increment)
    {
        if(mv != null)
            mv.visitIincInsn(varIndex, increment);
    }

    public transient void visitTableSwitchInsn(int min, int max, Label dflt, Label labels[])
    {
        if(mv != null)
            mv.visitTableSwitchInsn(min, max, dflt, labels);
    }

    public void visitLookupSwitchInsn(Label dflt, int keys[], Label labels[])
    {
        if(mv != null)
            mv.visitLookupSwitchInsn(dflt, keys, labels);
    }

    public void visitMultiANewArrayInsn(String descriptor, int numDimensions)
    {
        if(mv != null)
            mv.visitMultiANewArrayInsn(descriptor, numDimensions);
    }

    public AnnotationVisitor visitInsnAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        if(api < 0x50000)
            throw new UnsupportedOperationException("This feature requires ASM5");
        if(mv != null)
            return mv.visitInsnAnnotation(typeRef, typePath, descriptor, visible);
        else
            return null;
    }

    public void visitTryCatchBlock(Label start, Label end, Label handler, String type)
    {
        if(mv != null)
            mv.visitTryCatchBlock(start, end, handler, type);
    }

    public AnnotationVisitor visitTryCatchAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        if(api < 0x50000)
            throw new UnsupportedOperationException("This feature requires ASM5");
        if(mv != null)
            return mv.visitTryCatchAnnotation(typeRef, typePath, descriptor, visible);
        else
            return null;
    }

    public void visitLocalVariable(String name, String descriptor, String signature, Label start, Label end, int index)
    {
        if(mv != null)
            mv.visitLocalVariable(name, descriptor, signature, start, end, index);
    }

    public AnnotationVisitor visitLocalVariableAnnotation(int typeRef, TypePath typePath, Label start[], Label end[], int index[], String descriptor, boolean visible)
    {
        if(api < 0x50000)
            throw new UnsupportedOperationException("This feature requires ASM5");
        if(mv != null)
            return mv.visitLocalVariableAnnotation(typeRef, typePath, start, end, index, descriptor, visible);
        else
            return null;
    }

    public void visitLineNumber(int line, Label start)
    {
        if(mv != null)
            mv.visitLineNumber(line, start);
    }

    public void visitMaxs(int maxStack, int maxLocals)
    {
        if(mv != null)
            mv.visitMaxs(maxStack, maxLocals);
    }

    public void visitEnd()
    {
        if(mv != null)
            mv.visitEnd();
    }

    private static final String REQUIRES_ASM5 = "This feature requires ASM5";
    protected final int api;
    protected MethodVisitor mv;
}
