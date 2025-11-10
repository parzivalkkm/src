// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ObjWrapper.java

package soot.jimple.spark.ondemand.genericutil;


public class ObjWrapper
{

    public ObjWrapper(Object wrapped)
    {
        this.wrapped = wrapped;
    }

    public String toString()
    {
        return (new StringBuilder()).append("wrapped ").append(wrapped).toString();
    }

    public final Object wrapped;
}
