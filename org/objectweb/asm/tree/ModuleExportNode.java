// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ModuleExportNode.java

package org.objectweb.asm.tree;

import java.util.List;
import org.objectweb.asm.ModuleVisitor;

public class ModuleExportNode
{

    public ModuleExportNode(String packaze, int access, List modules)
    {
        this.packaze = packaze;
        this.access = access;
        this.modules = modules;
    }

    public void accept(ModuleVisitor moduleVisitor)
    {
        moduleVisitor.visitExport(packaze, access, modules != null ? (String[])modules.toArray(new String[0]) : null);
    }

    public String packaze;
    public int access;
    public List modules;
}
