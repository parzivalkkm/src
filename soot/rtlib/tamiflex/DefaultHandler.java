// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultHandler.java

package soot.rtlib.tamiflex;

import java.io.PrintStream;
import java.lang.reflect.*;

// Referenced classes of package soot.rtlib.tamiflex:
//            IUnexpectedReflectiveCallHandler

public class DefaultHandler
    implements IUnexpectedReflectiveCallHandler
{

    public DefaultHandler()
    {
    }

    public void methodInvoke(Object receiver, Method m)
    {
        System.err.println((new StringBuilder()).append("Unexpected reflective call to method ").append(m).toString());
    }

    public void constructorNewInstance(Constructor c)
    {
        System.err.println((new StringBuilder()).append("Unexpected reflective instantiation via constructor ").append(c).toString());
    }

    public void classNewInstance(Class c)
    {
        System.err.println((new StringBuilder()).append("Unexpected reflective instantiation via Class.newInstance on class ").append(c).toString());
    }

    public void classForName(String typeName)
    {
        System.err.println((new StringBuilder()).append("Unexpected reflective loading of class ").append(typeName).toString());
    }

    public void fieldSet(Object receiver, Field f)
    {
        System.err.println((new StringBuilder()).append("Unexpected reflective field set: ").append(f).toString());
    }

    public void fieldGet(Object receiver, Field f)
    {
        System.err.println((new StringBuilder()).append("Unexpected reflective field get: ").append(f).toString());
    }
}
