// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CheckRecordComponentAdapter.java

package org.objectweb.asm.util;

import org.objectweb.asm.*;

// Referenced classes of package org.objectweb.asm.util:
//            CheckMethodAdapter, CheckAnnotationAdapter, CheckClassAdapter

public class CheckRecordComponentAdapter extends RecordComponentVisitor
{

    public CheckRecordComponentAdapter(RecordComponentVisitor recordComponentVisitor)
    {
        this(0x90000, recordComponentVisitor);
        if(getClass() != org/objectweb/asm/util/CheckRecordComponentAdapter)
            throw new IllegalStateException();
        else
            return;
    }

    protected CheckRecordComponentAdapter(int api, RecordComponentVisitor recordComponentVisitor)
    {
        super(api, recordComponentVisitor);
    }

    public AnnotationVisitor visitAnnotation(String descriptor, boolean visible)
    {
        checkVisitEndNotCalled();
        CheckMethodAdapter.checkDescriptor(49, descriptor, false);
        return new CheckAnnotationAdapter(super.visitAnnotation(descriptor, visible));
    }

    public AnnotationVisitor visitTypeAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        checkVisitEndNotCalled();
        int sort = (new TypeReference(typeRef)).getSort();
        if(sort != 19)
        {
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid type reference sort 0x").append(Integer.toHexString(sort)).toString());
        } else
        {
            CheckClassAdapter.checkTypeRef(typeRef);
            CheckMethodAdapter.checkDescriptor(49, descriptor, false);
            return new CheckAnnotationAdapter(super.visitTypeAnnotation(typeRef, typePath, descriptor, visible));
        }
    }

    public void visitAttribute(Attribute attribute)
    {
        checkVisitEndNotCalled();
        if(attribute == null)
        {
            throw new IllegalArgumentException("Invalid attribute (must not be null)");
        } else
        {
            super.visitAttribute(attribute);
            return;
        }
    }

    public void visitEnd()
    {
        checkVisitEndNotCalled();
        visitEndCalled = true;
        super.visitEnd();
    }

    private void checkVisitEndNotCalled()
    {
        if(visitEndCalled)
            throw new IllegalStateException("Cannot call a visit method after visitEnd has been called");
        else
            return;
    }

    private boolean visitEndCalled;
}
