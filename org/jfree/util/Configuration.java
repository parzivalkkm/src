// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Configuration.java

package org.jfree.util;

import java.io.Serializable;
import java.util.Enumeration;
import java.util.Iterator;

public interface Configuration
    extends Serializable, Cloneable
{

    public abstract String getConfigProperty(String s);

    public abstract String getConfigProperty(String s, String s1);

    public abstract Iterator findPropertyKeys(String s);

    public abstract Enumeration getConfigProperties();

    public abstract Object clone()
        throws CloneNotSupportedException;
}
