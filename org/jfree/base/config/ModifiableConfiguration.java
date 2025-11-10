// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ModifiableConfiguration.java

package org.jfree.base.config;

import java.util.Enumeration;
import java.util.Iterator;
import org.jfree.util.Configuration;

public interface ModifiableConfiguration
    extends Configuration
{

    public abstract void setConfigProperty(String s, String s1);

    public abstract Enumeration getConfigProperties();

    public abstract Iterator findPropertyKeys(String s);
}
