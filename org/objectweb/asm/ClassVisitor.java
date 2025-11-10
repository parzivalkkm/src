// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassVisitor.java

package org.objectweb.asm;


// Referenced classes of package org.objectweb.asm:
//            Constants, ModuleVisitor, AnnotationVisitor, TypePath, 
//            Attribute, RecordComponentVisitor, FieldVisitor, MethodVisitor

public abstract class ClassVisitor
{

    protected ClassVisitor(int api)
    {
        this(api, null);
    }

    protected ClassVisitor(int api, ClassVisitor classVisitor)
    {
        if(api != 0x90000 && api != 0x80000 && api != 0x70000 && api != 0x60000 && api != 0x50000 && api != 0x40000 && api != 0x10a0000)
            throw new IllegalArgumentException((new StringBuilder()).append("Unsupported api ").append(api).toString());
        if(api == 0x10a0000)
            Constants.checkAsmExperimental(this);
        this.api = api;
        cv = classVisitor;
    }

    public ClassVisitor getDelegate()
    {
        return cv;
    }

    public void visit(int version, int access, String name, String signature, String superName, String interfaces[])
    {
        if(api < 0x80000 && (access & 0x10000) != 0)
            throw new UnsupportedOperationException("Records requires ASM8");
        if(cv != null)
            cv.visit(version, access, name, signature, superName, interfaces);
    }

    public void visitSource(String source, String debug)
    {
        if(cv != null)
            cv.visitSource(source, debug);
    }

    public ModuleVisitor visitModule(String name, int access, String version)
    {
        if(api < 0x60000)
            throw new UnsupportedOperationException("Module requires ASM6");
        if(cv != null)
            return cv.visitModule(name, access, version);
        else
            return null;
    }

    public void visitNestHost(String nestHost)
    {
        if(api < 0x70000)
            throw new UnsupportedOperationException("NestHost requires ASM7");
        if(cv != null)
            cv.visitNestHost(nestHost);
    }

    public void visitOuterClass(String owner, String name, String descriptor)
    {
        if(cv != null)
            cv.visitOuterClass(owner, name, descriptor);
    }

    public AnnotationVisitor visitAnnotation(String descriptor, boolean visible)
    {
        if(cv != null)
            return cv.visitAnnotation(descriptor, visible);
        else
            return null;
    }

    public AnnotationVisitor visitTypeAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        if(api < 0x50000)
            throw new UnsupportedOperationException("TypeAnnotation requires ASM5");
        if(cv != null)
            return cv.visitTypeAnnotation(typeRef, typePath, descriptor, visible);
        else
            return null;
    }

    public void visitAttribute(Attribute attribute)
    {
        if(cv != null)
            cv.visitAttribute(attribute);
    }

    public void visitNestMember(String nestMember)
    {
        if(api < 0x70000)
            throw new UnsupportedOperationException("NestMember requires ASM7");
        if(cv != null)
            cv.visitNestMember(nestMember);
    }

    public void visitPermittedSubclass(String permittedSubclass)
    {
        if(api < 0x90000)
            throw new UnsupportedOperationException("PermittedSubclasses requires ASM9");
        if(cv != null)
            cv.visitPermittedSubclass(permittedSubclass);
    }

    public void visitInnerClass(String name, String outerName, String innerName, int access)
    {
        if(cv != null)
            cv.visitInnerClass(name, outerName, innerName, access);
    }

    public RecordComponentVisitor visitRecordComponent(String name, String descriptor, String signature)
    {
        if(api < 0x80000)
            throw new UnsupportedOperationException("Record requires ASM8");
        if(cv != null)
            return cv.visitRecordComponent(name, descriptor, signature);
        else
            return null;
    }

    public FieldVisitor visitField(int access, String name, String descriptor, String signature, Object value)
    {
        if(cv != null)
            return cv.visitField(access, name, descriptor, signature, value);
        else
            return null;
    }

    public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String exceptions[])
    {
        if(cv != null)
            return cv.visitMethod(access, name, descriptor, signature, exceptions);
        else
            return null;
    }

    public void visitEnd()
    {
        if(cv != null)
            cv.visitEnd();
    }

    protected final int api;
    protected ClassVisitor cv;
}
