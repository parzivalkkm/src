// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ModuleNode.java

package org.objectweb.asm.tree;

import java.util.ArrayList;
import java.util.List;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ModuleVisitor;

// Referenced classes of package org.objectweb.asm.tree:
//            ModuleRequireNode, ModuleExportNode, Util, ModuleOpenNode, 
//            ModuleProvideNode

public class ModuleNode extends ModuleVisitor
{

    public ModuleNode(String name, int access, String version)
    {
        super(0x90000);
        if(getClass() != org/objectweb/asm/tree/ModuleNode)
        {
            throw new IllegalStateException();
        } else
        {
            this.name = name;
            this.access = access;
            this.version = version;
            return;
        }
    }

    public ModuleNode(int api, String name, int access, String version, List requires, List exports, List opens, 
            List uses, List provides)
    {
        super(api);
        this.name = name;
        this.access = access;
        this.version = version;
        this.requires = requires;
        this.exports = exports;
        this.opens = opens;
        this.uses = uses;
        this.provides = provides;
    }

    public void visitMainClass(String mainClass)
    {
        this.mainClass = mainClass;
    }

    public void visitPackage(String packaze)
    {
        if(packages == null)
            packages = new ArrayList(5);
        packages.add(packaze);
    }

    public void visitRequire(String module, int access, String version)
    {
        if(requires == null)
            requires = new ArrayList(5);
        requires.add(new ModuleRequireNode(module, access, version));
    }

    public transient void visitExport(String packaze, int access, String modules[])
    {
        if(exports == null)
            exports = new ArrayList(5);
        exports.add(new ModuleExportNode(packaze, access, Util.asArrayList(modules)));
    }

    public transient void visitOpen(String packaze, int access, String modules[])
    {
        if(opens == null)
            opens = new ArrayList(5);
        opens.add(new ModuleOpenNode(packaze, access, Util.asArrayList(modules)));
    }

    public void visitUse(String service)
    {
        if(uses == null)
            uses = new ArrayList(5);
        uses.add(service);
    }

    public transient void visitProvide(String service, String providers[])
    {
        if(provides == null)
            provides = new ArrayList(5);
        provides.add(new ModuleProvideNode(service, Util.asArrayList(providers)));
    }

    public void visitEnd()
    {
    }

    public void accept(ClassVisitor classVisitor)
    {
        ModuleVisitor moduleVisitor = classVisitor.visitModule(name, access, version);
        if(moduleVisitor == null)
            return;
        if(mainClass != null)
            moduleVisitor.visitMainClass(mainClass);
        if(packages != null)
        {
            int i = 0;
            for(int n = packages.size(); i < n; i++)
                moduleVisitor.visitPackage((String)packages.get(i));

        }
        if(requires != null)
        {
            int i = 0;
            for(int n = requires.size(); i < n; i++)
                ((ModuleRequireNode)requires.get(i)).accept(moduleVisitor);

        }
        if(exports != null)
        {
            int i = 0;
            for(int n = exports.size(); i < n; i++)
                ((ModuleExportNode)exports.get(i)).accept(moduleVisitor);

        }
        if(opens != null)
        {
            int i = 0;
            for(int n = opens.size(); i < n; i++)
                ((ModuleOpenNode)opens.get(i)).accept(moduleVisitor);

        }
        if(uses != null)
        {
            int i = 0;
            for(int n = uses.size(); i < n; i++)
                moduleVisitor.visitUse((String)uses.get(i));

        }
        if(provides != null)
        {
            int i = 0;
            for(int n = provides.size(); i < n; i++)
                ((ModuleProvideNode)provides.get(i)).accept(moduleVisitor);

        }
    }

    public String name;
    public int access;
    public String version;
    public String mainClass;
    public List packages;
    public List requires;
    public List exports;
    public List opens;
    public List uses;
    public List provides;
}
