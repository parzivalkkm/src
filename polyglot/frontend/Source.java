// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Source.java

package polyglot.frontend;

import java.util.Date;

public class Source
{

    protected Source(String name)
    {
        this(name, null, null, false);
    }

    protected Source(String name, boolean userSpecified)
    {
        this(name, null, null, userSpecified);
    }

    public Source(String name, String path, Date lastModified)
    {
        this(name, path, lastModified, false);
    }

    public Source(String name, String path, Date lastModified, boolean userSpecified)
    {
        this.name = name;
        this.path = path;
        this.lastModified = lastModified;
        this.userSpecified = userSpecified;
    }

    public boolean equals(Object o)
    {
        if(o instanceof Source)
        {
            Source s = (Source)o;
            return name.equals(s.name) && path.equals(s.path);
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return path.hashCode() + name.hashCode();
    }

    public String name()
    {
        return name;
    }

    public String path()
    {
        return path;
    }

    public Date lastModified()
    {
        return lastModified;
    }

    public String toString()
    {
        return path;
    }

    public void setUserSpecified(boolean userSpecified)
    {
        this.userSpecified = userSpecified;
    }

    public boolean userSpecified()
    {
        return userSpecified;
    }

    protected String name;
    protected String path;
    protected Date lastModified;
    protected boolean userSpecified;
}
