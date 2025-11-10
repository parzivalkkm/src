// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ModuleRemapper.java

package org.objectweb.asm.commons;

import org.objectweb.asm.ModuleVisitor;

// Referenced classes of package org.objectweb.asm.commons:
//            Remapper

public class ModuleRemapper extends ModuleVisitor
{

    public ModuleRemapper(ModuleVisitor moduleVisitor, Remapper remapper)
    {
        this(0x90000, moduleVisitor, remapper);
    }

    protected ModuleRemapper(int api, ModuleVisitor moduleVisitor, Remapper remapper)
    {
        super(api, moduleVisitor);
        this.remapper = remapper;
    }

    public void visitMainClass(String mainClass)
    {
        super.visitMainClass(remapper.mapType(mainClass));
    }

    public void visitPackage(String packaze)
    {
        super.visitPackage(remapper.mapPackageName(packaze));
    }

    public void visitRequire(String module, int access, String version)
    {
        super.visitRequire(remapper.mapModuleName(module), access, version);
    }

    public transient void visitExport(String packaze, int access, String modules[])
    {
        String remappedModules[] = null;
        if(modules != null)
        {
            remappedModules = new String[modules.length];
            for(int i = 0; i < modules.length; i++)
                remappedModules[i] = remapper.mapModuleName(modules[i]);

        }
        super.visitExport(remapper.mapPackageName(packaze), access, remappedModules);
    }

    public transient void visitOpen(String packaze, int access, String modules[])
    {
        String remappedModules[] = null;
        if(modules != null)
        {
            remappedModules = new String[modules.length];
            for(int i = 0; i < modules.length; i++)
                remappedModules[i] = remapper.mapModuleName(modules[i]);

        }
        super.visitOpen(remapper.mapPackageName(packaze), access, remappedModules);
    }

    public void visitUse(String service)
    {
        super.visitUse(remapper.mapType(service));
    }

    public transient void visitProvide(String service, String providers[])
    {
        String remappedProviders[] = new String[providers.length];
        for(int i = 0; i < providers.length; i++)
            remappedProviders[i] = remapper.mapType(providers[i]);

        super.visitProvide(remapper.mapType(service), remappedProviders);
    }

    protected final Remapper remapper;
}
