// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ModuleProvideNode.java

package org.objectweb.asm.tree;

import java.util.List;
import org.objectweb.asm.ModuleVisitor;

public class ModuleProvideNode
{

    public ModuleProvideNode(String service, List providers)
    {
        this.service = service;
        this.providers = providers;
    }

    public void accept(ModuleVisitor moduleVisitor)
    {
        moduleVisitor.visitProvide(service, (String[])providers.toArray(new String[0]));
    }

    public String service;
    public List providers;
}
