// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.apache.xmlcommons;

import java.io.PrintStream;

public class Version
{

    public Version()
    {
    }

    public static String getVersion()
    {
        return getProduct() + " " + getVersionNum();
    }

    public static String getProduct()
    {
        return "XmlCommonsExternal";
    }

    public static String getVersionNum()
    {
        return "1.3.04";
    }

    public static void main(String args[])
    {
        System.out.println(getVersion());
    }
}
