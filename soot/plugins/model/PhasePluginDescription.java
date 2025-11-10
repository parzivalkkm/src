// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PhasePluginDescription.java

package soot.plugins.model;


// Referenced classes of package soot.plugins.model:
//            PluginDescription

public class PhasePluginDescription extends PluginDescription
{

    public PhasePluginDescription()
    {
    }

    public String getClassName()
    {
        return className;
    }

    public void setClassName(String name)
    {
        className = name;
    }

    public String getPhaseName()
    {
        return phaseName;
    }

    public void setPhaseName(String name)
    {
        phaseName = name;
    }

    public String toString()
    {
        return (new StringBuilder()).append("<PhasePluginDescription name=").append(getPhaseName()).append(" class= ").append(getClassName()).append(">").toString();
    }

    private String phaseName;
    private String className;
}
