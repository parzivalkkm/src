// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TraceModuleVisitor.java

package org.objectweb.asm.util;

import org.objectweb.asm.ModuleVisitor;

// Referenced classes of package org.objectweb.asm.util:
//            Printer

public final class TraceModuleVisitor extends ModuleVisitor
{

    public TraceModuleVisitor(Printer printer)
    {
        this(null, printer);
    }

    public TraceModuleVisitor(ModuleVisitor moduleVisitor, Printer printer)
    {
        super(0x90000, moduleVisitor);
        p = printer;
    }

    public void visitMainClass(String mainClass)
    {
        p.visitMainClass(mainClass);
        super.visitMainClass(mainClass);
    }

    public void visitPackage(String packaze)
    {
        p.visitPackage(packaze);
        super.visitPackage(packaze);
    }

    public void visitRequire(String module, int access, String version)
    {
        p.visitRequire(module, access, version);
        super.visitRequire(module, access, version);
    }

    public transient void visitExport(String packaze, int access, String modules[])
    {
        p.visitExport(packaze, access, modules);
        super.visitExport(packaze, access, modules);
    }

    public transient void visitOpen(String packaze, int access, String modules[])
    {
        p.visitOpen(packaze, access, modules);
        super.visitOpen(packaze, access, modules);
    }

    public void visitUse(String use)
    {
        p.visitUse(use);
        super.visitUse(use);
    }

    public transient void visitProvide(String service, String providers[])
    {
        p.visitProvide(service, providers);
        super.visitProvide(service, providers);
    }

    public void visitEnd()
    {
        p.visitModuleEnd();
        super.visitEnd();
    }

    public final Printer p;
}
