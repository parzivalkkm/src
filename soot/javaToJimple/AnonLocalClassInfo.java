// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnonLocalClassInfo.java

package soot.javaToJimple;

import java.util.ArrayList;

public class AnonLocalClassInfo
{

    public AnonLocalClassInfo()
    {
    }

    public boolean inStaticMethod()
    {
        return inStaticMethod;
    }

    public void inStaticMethod(boolean b)
    {
        inStaticMethod = b;
    }

    public ArrayList finalLocalsAvail()
    {
        return finalLocalsAvail;
    }

    public void finalLocalsAvail(ArrayList list)
    {
        finalLocalsAvail = list;
    }

    public ArrayList finalLocalsUsed()
    {
        return finalLocalsUsed;
    }

    public void finalLocalsUsed(ArrayList list)
    {
        finalLocalsUsed = list;
    }

    public String toString()
    {
        StringBuffer sb = new StringBuffer();
        sb.append("static: ");
        sb.append(inStaticMethod);
        sb.append(" finalLocalsAvail: ");
        sb.append(finalLocalsAvail);
        sb.append(" finalLocalsUsed: ");
        sb.append(finalLocalsUsed);
        return sb.toString();
    }

    private boolean inStaticMethod;
    private ArrayList finalLocalsAvail;
    private ArrayList finalLocalsUsed;
}
