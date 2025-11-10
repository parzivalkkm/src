// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ModuleInfo.java

package org.jfree.base.modules;


public interface ModuleInfo
{

    public abstract String getModuleClass();

    public abstract String getMajorVersion();

    public abstract String getMinorVersion();

    public abstract String getPatchLevel();
}
