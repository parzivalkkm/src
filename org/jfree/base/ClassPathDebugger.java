// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassPathDebugger.java

package org.jfree.base;

import java.io.PrintStream;
import java.util.Enumeration;
import org.jfree.util.ObjectUtilities;

public class ClassPathDebugger
{

    public ClassPathDebugger()
    {
    }

    public static void main(String args[])
    {
        System.out.println("Listing the various classloaders:");
        System.out.println("Defined classloader source: " + ObjectUtilities.getClassLoaderSource());
        System.out.println("User classloader: " + ObjectUtilities.getClassLoader());
        System.out.println("Classloader for ObjectUtilities.class: " + ObjectUtilities.getClassLoader(org.jfree.util.ObjectUtilities.class));
        System.out.println("Classloader for String.class: " + ObjectUtilities.getClassLoader(java.lang.String.class));
        System.out.println("Thread-Context Classloader: " + Thread.currentThread().getContextClassLoader());
        System.out.println("Defined System classloader: " + ClassLoader.getSystemClassLoader());
        System.out.println();
        try
        {
            System.out.println("Listing sources for '/jcommon.properties':");
            for(Enumeration resources = ObjectUtilities.getClassLoader(org.jfree.util.ObjectUtilities.class).getResources("jcommon.properties"); resources.hasMoreElements(); System.out.println(" " + resources.nextElement()));
            System.out.println();
            System.out.println("Listing sources for 'org/jfree/JCommonInfo.class':");
            for(Enumeration resources = ObjectUtilities.getClassLoader(org.jfree.util.ObjectUtilities.class).getResources("org/jfree/JCommonInfo.class"); resources.hasMoreElements(); System.out.println(" " + resources.nextElement()));
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}
