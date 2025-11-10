// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParamChecks.java

package org.jfree.chart.util;


public class ParamChecks
{

    public ParamChecks()
    {
    }

    public static void nullNotPermitted(Object param, String name)
    {
        if(param == null)
            throw new IllegalArgumentException("Null '" + name + "' argument");
        else
            return;
    }
}
