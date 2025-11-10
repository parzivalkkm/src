// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AXmlElement.java

package soot.jimple.infoflow.android.axml;


public abstract class AXmlElement
{

    public AXmlElement(String ns, boolean added)
    {
        include = true;
        this.ns = ns;
        this.added = added;
    }

    public String getNamespace()
    {
        return ns;
    }

    public void setNamespace(String ns)
    {
        this.ns = ns;
    }

    public void setAdded(boolean added)
    {
        this.added = added;
    }

    public boolean isAdded()
    {
        return added;
    }

    public boolean isIncluded()
    {
        return include;
    }

    public void include()
    {
        include(true);
    }

    public void exclude()
    {
        include(false);
    }

    protected void include(boolean include)
    {
        this.include = include;
    }

    protected boolean include;
    protected boolean added;
    String ns;
}
