// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TraceRecordComponentVisitor.java

package org.objectweb.asm.util;

import org.objectweb.asm.*;

// Referenced classes of package org.objectweb.asm.util:
//            Printer, TraceAnnotationVisitor

public final class TraceRecordComponentVisitor extends RecordComponentVisitor
{

    public TraceRecordComponentVisitor(Printer printer)
    {
        this(null, printer);
    }

    public TraceRecordComponentVisitor(RecordComponentVisitor recordComponentVisitor, Printer printer)
    {
        super(0x90000, recordComponentVisitor);
        this.printer = printer;
    }

    public AnnotationVisitor visitAnnotation(String descriptor, boolean visible)
    {
        Printer annotationPrinter = printer.visitRecordComponentAnnotation(descriptor, visible);
        return new TraceAnnotationVisitor(super.visitAnnotation(descriptor, visible), annotationPrinter);
    }

    public AnnotationVisitor visitTypeAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        Printer annotationPrinter = printer.visitRecordComponentTypeAnnotation(typeRef, typePath, descriptor, visible);
        return new TraceAnnotationVisitor(super.visitTypeAnnotation(typeRef, typePath, descriptor, visible), annotationPrinter);
    }

    public void visitAttribute(Attribute attribute)
    {
        printer.visitRecordComponentAttribute(attribute);
        super.visitAttribute(attribute);
    }

    public void visitEnd()
    {
        printer.visitRecordComponentEnd();
        super.visitEnd();
    }

    public final Printer printer;
}
