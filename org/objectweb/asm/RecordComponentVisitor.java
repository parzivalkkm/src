// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RecordComponentVisitor.java

package org.objectweb.asm;


// Referenced classes of package org.objectweb.asm:
//            Constants, AnnotationVisitor, TypePath, Attribute

public abstract class RecordComponentVisitor
{

    protected RecordComponentVisitor(int api)
    {
        this(api, null);
    }

    protected RecordComponentVisitor(int api, RecordComponentVisitor recordComponentVisitor)
    {
        if(api != 0x90000 && api != 0x80000 && api != 0x70000 && api != 0x60000 && api != 0x50000 && api != 0x40000 && api != 0x10a0000)
            throw new IllegalArgumentException((new StringBuilder()).append("Unsupported api ").append(api).toString());
        if(api == 0x10a0000)
            Constants.checkAsmExperimental(this);
        this.api = api;
        _flddelegate = recordComponentVisitor;
    }

    public RecordComponentVisitor getDelegate()
    {
        return _flddelegate;
    }

    public AnnotationVisitor visitAnnotation(String descriptor, boolean visible)
    {
        if(_flddelegate != null)
            return _flddelegate.visitAnnotation(descriptor, visible);
        else
            return null;
    }

    public AnnotationVisitor visitTypeAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        if(_flddelegate != null)
            return _flddelegate.visitTypeAnnotation(typeRef, typePath, descriptor, visible);
        else
            return null;
    }

    public void visitAttribute(Attribute attribute)
    {
        if(_flddelegate != null)
            _flddelegate.visitAttribute(attribute);
    }

    public void visitEnd()
    {
        if(_flddelegate != null)
            _flddelegate.visitEnd();
    }

    protected final int api;
    protected RecordComponentVisitor _flddelegate;
}
