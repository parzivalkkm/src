// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Util.java

package org.slf4j.helpers;

import java.io.PrintStream;

public final class Util
{
    private static final class ClassContextSecurityManager extends SecurityManager
    {

        protected Class[] getClassContext()
        {
            return super.getClassContext();
        }

        private ClassContextSecurityManager()
        {
        }

    }


    private Util()
    {
    }

    public static String safeGetSystemProperty(String key)
    {
        if(key == null)
            throw new IllegalArgumentException("null input");
        String result = null;
        try
        {
            result = System.getProperty(key);
        }
        catch(SecurityException securityexception) { }
        return result;
    }

    public static boolean safeGetBooleanSystemProperty(String key)
    {
        String value = safeGetSystemProperty(key);
        if(value == null)
            return false;
        else
            return value.equalsIgnoreCase("true");
    }

    private static ClassContextSecurityManager getSecurityManager()
    {
        if(SECURITY_MANAGER != null)
            return SECURITY_MANAGER;
        if(SECURITY_MANAGER_CREATION_ALREADY_ATTEMPTED)
        {
            return null;
        } else
        {
            SECURITY_MANAGER = safeCreateSecurityManager();
            SECURITY_MANAGER_CREATION_ALREADY_ATTEMPTED = true;
            return SECURITY_MANAGER;
        }
    }

    private static ClassContextSecurityManager safeCreateSecurityManager()
    {
        try
        {
            return new ClassContextSecurityManager();
        }
        catch(SecurityException sm)
        {
            return null;
        }
    }

    public static Class getCallingClass()
    {
        ClassContextSecurityManager securityManager = getSecurityManager();
        if(securityManager == null)
            return null;
        Class trace[] = securityManager.getClassContext();
        String thisClassName = org/slf4j/helpers/Util.getName();
        int i;
        for(i = 0; i < trace.length && !thisClassName.equals(trace[i].getName()); i++);
        if(i >= trace.length || i + 2 >= trace.length)
            throw new IllegalStateException("Failed to find org.slf4j.helpers.Util or its caller in the stack; this should not happen");
        else
            return trace[i + 2];
    }

    public static final void report(String msg, Throwable t)
    {
        System.err.println(msg);
        System.err.println("Reported exception:");
        t.printStackTrace();
    }

    public static final void report(String msg)
    {
        System.err.println((new StringBuilder()).append("SLF4J: ").append(msg).toString());
    }

    private static ClassContextSecurityManager SECURITY_MANAGER;
    private static boolean SECURITY_MANAGER_CREATION_ALREADY_ATTEMPTED = false;

}
