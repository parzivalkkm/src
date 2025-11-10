// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldVisitor.java

package org.objectweb.asm;


// Referenced classes of package org.objectweb.asm:
//            Constants, AnnotationVisitor, TypePath, Attribute

public abstract class FieldVisitor
{

    protected FieldVisitor(int api)
    {
        this(api, null);
    }

    protected FieldVisitor(int api, FieldVisitor fieldVisitor)
    {
        if(api != 0x90000 && api != 0x80000 && api != 0x70000 && api != 0x60000 && api != 0x50000 && api != 0x40000 && api != 0x10a0000)
            throw new IllegalArgumentException((new StringBuilder()).append("Unsupported api ").append(api).toString());
        if(api == 0x10a0000)
            Constants.checkAsmExperimental(this);
        this.api = api;
        fv = fieldVisitor;
    }

    public FieldVisitor getDelegate()
    {
        return fv;
    }

    public AnnotationVisitor visitAnnotation(String descriptor, boolean visible)
    {
        if(fv != null)
            return fv.visitAnnotation(descriptor, visible);
        else
            return null;
    }

    public AnnotationVisitor visitTypeAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        if(api < 0x50000)
            throw new UnsupportedOperationException("This feature requires ASM5");
        if(fv != null)
            return fv.visitTypeAnnotation(typeRef, typePath, descriptor, visible);
        else
            return null;
    }

    public void visitAttribute(Attribute attribute)
    {
        if(fv != null)
            fv.visitAttribute(attribute);
    }

    public void visitEnd()
    {
        if(fv != null)
            fv.visitEnd();
    }

    protected final int api;
    protected FieldVisitor fv;
}
