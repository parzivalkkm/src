// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TraceAnnotationVisitor.java

package org.objectweb.asm.util;

import org.objectweb.asm.AnnotationVisitor;

// Referenced classes of package org.objectweb.asm.util:
//            Printer

public final class TraceAnnotationVisitor extends AnnotationVisitor
{

    public TraceAnnotationVisitor(Printer printer)
    {
        this(null, printer);
    }

    public TraceAnnotationVisitor(AnnotationVisitor annotationVisitor, Printer printer)
    {
        super(0x90000, annotationVisitor);
        this.printer = printer;
    }

    public void visit(String name, Object value)
    {
        printer.visit(name, value);
        super.visit(name, value);
    }

    public void visitEnum(String name, String descriptor, String value)
    {
        printer.visitEnum(name, descriptor, value);
        super.visitEnum(name, descriptor, value);
    }

    public AnnotationVisitor visitAnnotation(String name, String descriptor)
    {
        Printer annotationPrinter = printer.visitAnnotation(name, descriptor);
        return new TraceAnnotationVisitor(super.visitAnnotation(name, descriptor), annotationPrinter);
    }

    public AnnotationVisitor visitArray(String name)
    {
        Printer arrayPrinter = printer.visitArray(name);
        return new TraceAnnotationVisitor(super.visitArray(name), arrayPrinter);
    }

    public void visitEnd()
    {
        printer.visitAnnotationEnd();
        super.visitEnd();
    }

    private final Printer printer;
}
