// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CheckAnnotationAdapter.java

package org.objectweb.asm.util;

import org.objectweb.asm.AnnotationVisitor;
import org.objectweb.asm.Type;

// Referenced classes of package org.objectweb.asm.util:
//            CheckMethodAdapter

public class CheckAnnotationAdapter extends AnnotationVisitor
{

    public CheckAnnotationAdapter(AnnotationVisitor annotationVisitor)
    {
        this(annotationVisitor, true);
    }

    CheckAnnotationAdapter(AnnotationVisitor annotationVisitor, boolean useNamedValues)
    {
        super(0x90000, annotationVisitor);
        useNamedValue = useNamedValues;
    }

    public void visit(String name, Object value)
    {
        checkVisitEndNotCalled();
        checkName(name);
        if(!(value instanceof Byte) && !(value instanceof Boolean) && !(value instanceof Character) && !(value instanceof Short) && !(value instanceof Integer) && !(value instanceof Long) && !(value instanceof Float) && !(value instanceof Double) && !(value instanceof String) && !(value instanceof Type) && !(value instanceof byte[]) && !(value instanceof boolean[]) && !(value instanceof char[]) && !(value instanceof short[]) && !(value instanceof int[]) && !(value instanceof long[]) && !(value instanceof float[]) && !(value instanceof double[]))
            throw new IllegalArgumentException("Invalid annotation value");
        if((value instanceof Type) && ((Type)value).getSort() == 11)
        {
            throw new IllegalArgumentException("Invalid annotation value");
        } else
        {
            super.visit(name, value);
            return;
        }
    }

    public void visitEnum(String name, String descriptor, String value)
    {
        checkVisitEndNotCalled();
        checkName(name);
        CheckMethodAdapter.checkDescriptor(49, descriptor, false);
        if(value == null)
        {
            throw new IllegalArgumentException("Invalid enum value");
        } else
        {
            super.visitEnum(name, descriptor, value);
            return;
        }
    }

    public AnnotationVisitor visitAnnotation(String name, String descriptor)
    {
        checkVisitEndNotCalled();
        checkName(name);
        CheckMethodAdapter.checkDescriptor(49, descriptor, false);
        return new CheckAnnotationAdapter(super.visitAnnotation(name, descriptor));
    }

    public AnnotationVisitor visitArray(String name)
    {
        checkVisitEndNotCalled();
        checkName(name);
        return new CheckAnnotationAdapter(super.visitArray(name), false);
    }

    public void visitEnd()
    {
        checkVisitEndNotCalled();
        visitEndCalled = true;
        super.visitEnd();
    }

    private void checkName(String name)
    {
        if(useNamedValue && name == null)
            throw new IllegalArgumentException("Annotation value name must not be null");
        else
            return;
    }

    private void checkVisitEndNotCalled()
    {
        if(visitEndCalled)
            throw new IllegalStateException("Cannot call a visit method after visitEnd has been called");
        else
            return;
    }

    private final boolean useNamedValue;
    private boolean visitEndCalled;
}
