// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExtendedConfiguration.java

package org.jfree.util;


// Referenced classes of package org.jfree.util:
//            Configuration

public interface ExtendedConfiguration
    extends Configuration
{

    public abstract boolean isPropertySet(String s);

    public abstract int getIntProperty(String s);

    public abstract int getIntProperty(String s, int i);

    public abstract boolean getBoolProperty(String s);

    public abstract boolean getBoolProperty(String s, boolean flag);
}
