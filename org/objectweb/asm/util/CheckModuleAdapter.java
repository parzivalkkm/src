// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CheckModuleAdapter.java

package org.objectweb.asm.util;

import java.util.HashSet;
import org.objectweb.asm.ModuleVisitor;

// Referenced classes of package org.objectweb.asm.util:
//            CheckMethodAdapter, CheckClassAdapter

public class CheckModuleAdapter extends ModuleVisitor
{
    private static class NameSet
    {

        void checkNameNotAlreadyDeclared(String name)
        {
            if(!names.add(name))
                throw new IllegalArgumentException((new StringBuilder()).append(type).append(" '").append(name).append("' already declared").toString());
            else
                return;
        }

        private final String type;
        private final HashSet names = new HashSet();

        NameSet(String type)
        {
            this.type = type;
        }
    }


    public CheckModuleAdapter(ModuleVisitor moduleVisitor, boolean isOpen)
    {
        this(0x90000, moduleVisitor, isOpen);
        if(getClass() != org/objectweb/asm/util/CheckModuleAdapter)
            throw new IllegalStateException();
        else
            return;
    }

    protected CheckModuleAdapter(int api, ModuleVisitor moduleVisitor, boolean isOpen)
    {
        super(api, moduleVisitor);
        requiredModules = new NameSet("Modules requires");
        exportedPackages = new NameSet("Module exports");
        openedPackages = new NameSet("Module opens");
        usedServices = new NameSet("Module uses");
        providedServices = new NameSet("Module provides");
        this.isOpen = isOpen;
    }

    public void visitMainClass(String mainClass)
    {
        CheckMethodAdapter.checkInternalName(53, mainClass, "module main class");
        super.visitMainClass(mainClass);
    }

    public void visitPackage(String packaze)
    {
        CheckMethodAdapter.checkInternalName(53, packaze, "module package");
        super.visitPackage(packaze);
    }

    public void visitRequire(String module, int access, String version)
    {
        checkVisitEndNotCalled();
        CheckClassAdapter.checkFullyQualifiedName(53, module, "required module");
        requiredModules.checkNameNotAlreadyDeclared(module);
        CheckClassAdapter.checkAccess(access, 36960);
        if(classVersion >= 54 && module.equals("java.base") && (access & 0x60) != 0)
        {
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid access flags: ").append(access).append(" java.base can not be declared ACC_TRANSITIVE or ACC_STATIC_PHASE").toString());
        } else
        {
            super.visitRequire(module, access, version);
            return;
        }
    }

    public transient void visitExport(String packaze, int access, String modules[])
    {
        checkVisitEndNotCalled();
        CheckMethodAdapter.checkInternalName(53, packaze, "package name");
        exportedPackages.checkNameNotAlreadyDeclared(packaze);
        CheckClassAdapter.checkAccess(access, 36864);
        if(modules != null)
        {
            String as[] = modules;
            int i = as.length;
            for(int j = 0; j < i; j++)
            {
                String module = as[j];
                CheckClassAdapter.checkFullyQualifiedName(53, module, "module export to");
            }

        }
        super.visitExport(packaze, access, modules);
    }

    public transient void visitOpen(String packaze, int access, String modules[])
    {
        checkVisitEndNotCalled();
        if(isOpen)
            throw new UnsupportedOperationException("An open module can not use open directive");
        CheckMethodAdapter.checkInternalName(53, packaze, "package name");
        openedPackages.checkNameNotAlreadyDeclared(packaze);
        CheckClassAdapter.checkAccess(access, 36864);
        if(modules != null)
        {
            String as[] = modules;
            int i = as.length;
            for(int j = 0; j < i; j++)
            {
                String module = as[j];
                CheckClassAdapter.checkFullyQualifiedName(53, module, "module open to");
            }

        }
        super.visitOpen(packaze, access, modules);
    }

    public void visitUse(String service)
    {
        checkVisitEndNotCalled();
        CheckMethodAdapter.checkInternalName(53, service, "service");
        usedServices.checkNameNotAlreadyDeclared(service);
        super.visitUse(service);
    }

    public transient void visitProvide(String service, String providers[])
    {
        checkVisitEndNotCalled();
        CheckMethodAdapter.checkInternalName(53, service, "service");
        providedServices.checkNameNotAlreadyDeclared(service);
        if(providers == null || providers.length == 0)
            throw new IllegalArgumentException("Providers cannot be null or empty");
        String as[] = providers;
        int i = as.length;
        for(int j = 0; j < i; j++)
        {
            String provider = as[j];
            CheckMethodAdapter.checkInternalName(53, provider, "provider");
        }

        super.visitProvide(service, providers);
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

    private final boolean isOpen;
    private final NameSet requiredModules;
    private final NameSet exportedPackages;
    private final NameSet openedPackages;
    private final NameSet usedServices;
    private final NameSet providedServices;
    int classVersion;
    private boolean visitEndCalled;
}
