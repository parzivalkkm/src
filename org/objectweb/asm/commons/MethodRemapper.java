// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodRemapper.java

package org.objectweb.asm.commons;

import org.objectweb.asm.*;

// Referenced classes of package org.objectweb.asm.commons:
//            Remapper, AnnotationRemapper

public class MethodRemapper extends MethodVisitor
{

    public MethodRemapper(MethodVisitor methodVisitor, Remapper remapper)
    {
        this(0x90000, methodVisitor, remapper);
    }

    protected MethodRemapper(int api, MethodVisitor methodVisitor, Remapper remapper)
    {
        super(api, methodVisitor);
        this.remapper = remapper;
    }

    public AnnotationVisitor visitAnnotationDefault()
    {
        AnnotationVisitor annotationVisitor = super.visitAnnotationDefault();
        return annotationVisitor != null ? createAnnotationRemapper(null, annotationVisitor) : annotationVisitor;
    }

    public AnnotationVisitor visitAnnotation(String descriptor, boolean visible)
    {
        AnnotationVisitor annotationVisitor = super.visitAnnotation(remapper.mapDesc(descriptor), visible);
        return annotationVisitor != null ? createAnnotationRemapper(descriptor, annotationVisitor) : annotationVisitor;
    }

    public AnnotationVisitor visitTypeAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        AnnotationVisitor annotationVisitor = super.visitTypeAnnotation(typeRef, typePath, remapper.mapDesc(descriptor), visible);
        return annotationVisitor != null ? createAnnotationRemapper(descriptor, annotationVisitor) : annotationVisitor;
    }

    public AnnotationVisitor visitParameterAnnotation(int parameter, String descriptor, boolean visible)
    {
        AnnotationVisitor annotationVisitor = super.visitParameterAnnotation(parameter, remapper.mapDesc(descriptor), visible);
        return annotationVisitor != null ? createAnnotationRemapper(descriptor, annotationVisitor) : annotationVisitor;
    }

    public void visitFrame(int type, int numLocal, Object local[], int numStack, Object stack[])
    {
        super.visitFrame(type, numLocal, remapFrameTypes(numLocal, local), numStack, remapFrameTypes(numStack, stack));
    }

    private Object[] remapFrameTypes(int numTypes, Object frameTypes[])
    {
        if(frameTypes == null)
            return frameTypes;
        Object remappedFrameTypes[] = null;
        for(int i = 0; i < numTypes; i++)
        {
            if(!(frameTypes[i] instanceof String))
                continue;
            if(remappedFrameTypes == null)
            {
                remappedFrameTypes = new Object[numTypes];
                System.arraycopy(((Object) (frameTypes)), 0, ((Object) (remappedFrameTypes)), 0, numTypes);
            }
            remappedFrameTypes[i] = remapper.mapType((String)frameTypes[i]);
        }

        return remappedFrameTypes != null ? remappedFrameTypes : frameTypes;
    }

    public void visitFieldInsn(int opcode, String owner, String name, String descriptor)
    {
        super.visitFieldInsn(opcode, remapper.mapType(owner), remapper.mapFieldName(owner, name, descriptor), remapper.mapDesc(descriptor));
    }

    public void visitMethodInsn(int opcodeAndSource, String owner, String name, String descriptor, boolean isInterface)
    {
        if(api < 0x50000 && (opcodeAndSource & 0x100) == 0)
        {
            super.visitMethodInsn(opcodeAndSource, owner, name, descriptor, isInterface);
            return;
        } else
        {
            super.visitMethodInsn(opcodeAndSource, remapper.mapType(owner), remapper.mapMethodName(owner, name, descriptor), remapper.mapMethodDesc(descriptor), isInterface);
            return;
        }
    }

    public transient void visitInvokeDynamicInsn(String name, String descriptor, Handle bootstrapMethodHandle, Object bootstrapMethodArguments[])
    {
        Object remappedBootstrapMethodArguments[] = new Object[bootstrapMethodArguments.length];
        for(int i = 0; i < bootstrapMethodArguments.length; i++)
            remappedBootstrapMethodArguments[i] = remapper.mapValue(bootstrapMethodArguments[i]);

        super.visitInvokeDynamicInsn(remapper.mapInvokeDynamicMethodName(name, descriptor), remapper.mapMethodDesc(descriptor), (Handle)remapper.mapValue(bootstrapMethodHandle), remappedBootstrapMethodArguments);
    }

    public void visitTypeInsn(int opcode, String type)
    {
        super.visitTypeInsn(opcode, remapper.mapType(type));
    }

    public void visitLdcInsn(Object value)
    {
        super.visitLdcInsn(remapper.mapValue(value));
    }

    public void visitMultiANewArrayInsn(String descriptor, int numDimensions)
    {
        super.visitMultiANewArrayInsn(remapper.mapDesc(descriptor), numDimensions);
    }

    public AnnotationVisitor visitInsnAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        AnnotationVisitor annotationVisitor = super.visitInsnAnnotation(typeRef, typePath, remapper.mapDesc(descriptor), visible);
        return annotationVisitor != null ? createAnnotationRemapper(descriptor, annotationVisitor) : annotationVisitor;
    }

    public void visitTryCatchBlock(Label start, Label end, Label handler, String type)
    {
        super.visitTryCatchBlock(start, end, handler, type != null ? remapper.mapType(type) : null);
    }

    public AnnotationVisitor visitTryCatchAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        AnnotationVisitor annotationVisitor = super.visitTryCatchAnnotation(typeRef, typePath, remapper.mapDesc(descriptor), visible);
        return annotationVisitor != null ? createAnnotationRemapper(descriptor, annotationVisitor) : annotationVisitor;
    }

    public void visitLocalVariable(String name, String descriptor, String signature, Label start, Label end, int index)
    {
        super.visitLocalVariable(name, remapper.mapDesc(descriptor), remapper.mapSignature(signature, true), start, end, index);
    }

    public AnnotationVisitor visitLocalVariableAnnotation(int typeRef, TypePath typePath, Label start[], Label end[], int index[], String descriptor, boolean visible)
    {
        AnnotationVisitor annotationVisitor = super.visitLocalVariableAnnotation(typeRef, typePath, start, end, index, remapper.mapDesc(descriptor), visible);
        return annotationVisitor != null ? createAnnotationRemapper(descriptor, annotationVisitor) : annotationVisitor;
    }

    /**
     * @deprecated Method createAnnotationRemapper is deprecated
     */

    protected AnnotationVisitor createAnnotationRemapper(AnnotationVisitor annotationVisitor)
    {
        return new AnnotationRemapper(api, null, annotationVisitor, remapper);
    }

    protected AnnotationVisitor createAnnotationRemapper(String descriptor, AnnotationVisitor annotationVisitor)
    {
        return (new AnnotationRemapper(api, descriptor, annotationVisitor, remapper)).orDeprecatedValue(createAnnotationRemapper(annotationVisitor));
    }

    protected final Remapper remapper;
}
