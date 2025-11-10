// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ModuleVisitor.java

package org.objectweb.asm;


// Referenced classes of package org.objectweb.asm:
//            Constants

public abstract class ModuleVisitor
{

    protected ModuleVisitor(int api)
    {
        this(api, null);
    }

    protected ModuleVisitor(int api, ModuleVisitor moduleVisitor)
    {
        if(api != 0x90000 && api != 0x80000 && api != 0x70000 && api != 0x60000 && api != 0x50000 && api != 0x40000 && api != 0x10a0000)
            throw new IllegalArgumentException((new StringBuilder()).append("Unsupported api ").append(api).toString());
        if(api == 0x10a0000)
            Constants.checkAsmExperimental(this);
        this.api = api;
        mv = moduleVisitor;
    }

    public ModuleVisitor getDelegate()
    {
        return mv;
    }

    public void visitMainClass(String mainClass)
    {
        if(mv != null)
            mv.visitMainClass(mainClass);
    }

    public void visitPackage(String packaze)
    {
        if(mv != null)
            mv.visitPackage(packaze);
    }

    public void visitRequire(String module, int access, String version)
    {
        if(mv != null)
            mv.visitRequire(module, access, version);
    }

    public transient void visitExport(String packaze, int access, String modules[])
    {
        if(mv != null)
            mv.visitExport(packaze, access, modules);
    }

    public transient void visitOpen(String packaze, int access, String modules[])
    {
        if(mv != null)
            mv.visitOpen(packaze, access, modules);
    }

    public void visitUse(String service)
    {
        if(mv != null)
            mv.visitUse(service);
    }

    public transient void visitProvide(String service, String providers[])
    {
        if(mv != null)
            mv.visitProvide(service, providers);
    }

    public void visitEnd()
    {
        if(mv != null)
            mv.visitEnd();
    }

    protected final int api;
    protected ModuleVisitor mv;
}
