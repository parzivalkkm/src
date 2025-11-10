// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ResSpec.java

package pxb.android.arsc;


public class ResSpec
{

    public ResSpec(int id)
    {
        this.id = id;
    }

    public void updateName(String s)
    {
        String name = this.name;
        if(name == null)
            this.name = s;
        else
        if(!s.equals(name))
            throw new RuntimeException();
    }

    public int flags;
    public final int id;
    public String name;
}
