// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DotnetClassConstant.java

package soot.dotnet.soot;

import soot.jimple.ClassConstant;

public class DotnetClassConstant extends ClassConstant
{

    private DotnetClassConstant(String s)
    {
        super(convertDotnetClassToJvmDescriptor(s));
    }

    private static String convertDotnetClassToJvmDescriptor(String s)
    {
        try
        {
            return (new StringBuilder()).append("L").append(s.replace(".", "/").replace("+", "$")).append(";").toString();
        }
        catch(Exception e)
        {
            throw new RuntimeException((new StringBuilder()).append("Cannot convert Dotnet class \"").append(s).append("\" to JVM Descriptor: ").append(e).toString());
        }
    }

    public static DotnetClassConstant v(String value)
    {
        return new DotnetClassConstant(value);
    }

    public boolean equals(Object c)
    {
        return (c instanceof ClassConstant) && ((ClassConstant)c).value.equals(value);
    }
}
