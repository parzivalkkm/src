// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Zone.java

package soot.jimple.toolkits.base;


public class Zone
{

    public Zone(String name)
    {
        this.name = name;
    }

    public String toString()
    {
        return (new StringBuilder()).append("<zone: ").append(name).append(">").toString();
    }

    private final String name;
}
