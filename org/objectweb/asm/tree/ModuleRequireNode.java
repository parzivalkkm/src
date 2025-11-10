// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ModuleRequireNode.java

package org.objectweb.asm.tree;

import org.objectweb.asm.ModuleVisitor;

public class ModuleRequireNode
{

    public ModuleRequireNode(String module, int access, String version)
    {
        this.module = module;
        this.access = access;
        this.version = version;
    }

    public void accept(ModuleVisitor moduleVisitor)
    {
        moduleVisitor.visitRequire(module, access, version);
    }

    public String module;
    public int access;
    public String version;
}
