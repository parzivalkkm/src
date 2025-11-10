// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TraceFieldVisitor.java

package org.objectweb.asm.util;

import org.objectweb.asm.*;

// Referenced classes of package org.objectweb.asm.util:
//            Printer, TraceAnnotationVisitor

public final class TraceFieldVisitor extends FieldVisitor
{

    public TraceFieldVisitor(Printer printer)
    {
        this(null, printer);
    }

    public TraceFieldVisitor(FieldVisitor fieldVisitor, Printer printer)
    {
        super(0x90000, fieldVisitor);
        p = printer;
    }

    public AnnotationVisitor visitAnnotation(String descriptor, boolean visible)
    {
        Printer annotationPrinter = p.visitFieldAnnotation(descriptor, visible);
        return new TraceAnnotationVisitor(super.visitAnnotation(descriptor, visible), annotationPrinter);
    }

    public AnnotationVisitor visitTypeAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        Printer annotationPrinter = p.visitFieldTypeAnnotation(typeRef, typePath, descriptor, visible);
        return new TraceAnnotationVisitor(super.visitTypeAnnotation(typeRef, typePath, descriptor, visible), annotationPrinter);
    }

    public void visitAttribute(Attribute attribute)
    {
        p.visitFieldAttribute(attribute);
        super.visitAttribute(attribute);
    }

    public void visitEnd()
    {
        p.visitFieldEnd();
        super.visitEnd();
    }

    public final Printer p;
}
