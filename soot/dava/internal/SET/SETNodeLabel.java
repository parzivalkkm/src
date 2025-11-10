// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SETNodeLabel.java

package soot.dava.internal.SET;

import soot.G;

public class SETNodeLabel
{

    public SETNodeLabel()
    {
        name = null;
    }

    public void set_Name()
    {
        if(name == null)
            name = (new StringBuilder()).append("label_").append(Integer.toString(G.v().SETNodeLabel_uniqueId++)).toString();
    }

    public void set_Name(String name)
    {
        this.name = name;
    }

    public String toString()
    {
        return name;
    }

    public void clear_Name()
    {
        name = null;
    }

    private String name;
}
