// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnexpectedReflectiveCall.java

package soot.rtlib.tamiflex;

import java.lang.reflect.*;

// Referenced classes of package soot.rtlib.tamiflex:
//            IUnexpectedReflectiveCallHandler

public class UnexpectedReflectiveCall
{

    public UnexpectedReflectiveCall()
    {
    }

    public static void classNewInstance(Class c)
    {
        handler.classNewInstance(c);
    }

    public static void classForName(String typeName)
    {
        handler.classForName(typeName);
    }

    public static void constructorNewInstance(Constructor c)
    {
        handler.constructorNewInstance(c);
    }

    public static void methodInvoke(Object receiver, Method m)
    {
        handler.methodInvoke(receiver, m);
    }

    public static void fieldSet(Object receiver, Field f)
    {
        handler.fieldSet(receiver, f);
    }

    public static void fieldGet(Object receiver, Field f)
    {
        handler.fieldGet(receiver, f);
    }

    private static final IUnexpectedReflectiveCallHandler handler;

    static 
    {
        String listenerClassName = System.getProperty("BOOSTER_LISTENER", "soot.rtlib.tamiflex.DefaultHandler");
        try
        {
            handler = (IUnexpectedReflectiveCallHandler)Class.forName(listenerClassName).newInstance();
        }
        catch(Exception e)
        {
            throw new Error("Error instantiating listener for Booster.", e);
        }
    }
}
