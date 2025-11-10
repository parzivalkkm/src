// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RegistryInfo.java

package com.sun.xml.bind.v2.model.core;

import java.util.Set;

public interface RegistryInfo
{

    public abstract Set getReferences();

    public abstract Object getClazz();
}
