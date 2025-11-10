// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationVisitor.java

package org.objectweb.asm;


// Referenced classes of package org.objectweb.asm:
//            Constants

public abstract class AnnotationVisitor
{

    protected AnnotationVisitor(int api)
    {
        this(api, null);
    }

    protected AnnotationVisitor(int api, AnnotationVisitor annotationVisitor)
    {
        if(api != 0x90000 && api != 0x80000 && api != 0x70000 && api != 0x60000 && api != 0x50000 && api != 0x40000 && api != 0x10a0000)
            throw new IllegalArgumentException((new StringBuilder()).append("Unsupported api ").append(api).toString());
        if(api == 0x10a0000)
            Constants.checkAsmExperimental(this);
        this.api = api;
        av = annotationVisitor;
    }

    public AnnotationVisitor getDelegate()
    {
        return av;
    }

    public void visit(String name, Object value)
    {
        if(av != null)
            av.visit(name, value);
    }

    public void visitEnum(String name, String descriptor, String value)
    {
        if(av != null)
            av.visitEnum(name, descriptor, value);
    }

    public AnnotationVisitor visitAnnotation(String name, String descriptor)
    {
        if(av != null)
            return av.visitAnnotation(name, descriptor);
        else
            return null;
    }

    public AnnotationVisitor visitArray(String name)
    {
        if(av != null)
            return av.visitArray(name);
        else
            return null;
    }

    public void visitEnd()
    {
        if(av != null)
            av.visitEnd();
    }

    protected final int api;
    protected AnnotationVisitor av;
}
