// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ModuleInitializeException.java

package org.jfree.base.modules;

import org.jfree.util.StackableException;

public class ModuleInitializeException extends StackableException
{

    public ModuleInitializeException()
    {
    }

    public ModuleInitializeException(String s, Exception e)
    {
        super(s, e);
    }

    public ModuleInitializeException(String s)
    {
        super(s);
    }
}
