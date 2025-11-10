// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Library.java

package org.jfree.base;


public class Library
{

    public Library(String name, String version, String licence, String info)
    {
        this.name = name;
        this.version = version;
        licenceName = licence;
        this.info = info;
    }

    protected Library()
    {
    }

    public String getName()
    {
        return name;
    }

    public String getVersion()
    {
        return version;
    }

    public String getLicenceName()
    {
        return licenceName;
    }

    public String getInfo()
    {
        return info;
    }

    protected void setInfo(String info)
    {
        this.info = info;
    }

    protected void setLicenceName(String licenceName)
    {
        this.licenceName = licenceName;
    }

    protected void setName(String name)
    {
        this.name = name;
    }

    protected void setVersion(String version)
    {
        this.version = version;
    }

    public boolean equals(Object o)
    {
        if(this == o)
            return true;
        if(o == null || getClass() != o.getClass())
            return false;
        Library library = (Library)o;
        return name == null ? library.name == null : name.equals(library.name);
    }

    public int hashCode()
    {
        return name == null ? 0 : name.hashCode();
    }

    private String name;
    private String version;
    private String licenceName;
    private String info;
}
