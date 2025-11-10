// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MBoxLocator.java

package org.miv.mbox.net;

import java.io.Serializable;

public class MBoxLocator
    implements Serializable
{

    public MBoxLocator(String hostname, int port)
    {
        this(hostname, port, "");
    }

    public MBoxLocator(String hostname, int port, String name)
    {
        this.hostname = hostname;
        this.port = port;
        this.name = name;
        hostId = (new StringBuilder()).append("//").append(hostname).append(":").append(port).toString();
    }

    public MBoxLocator(String locator_string)
        throws IllegalArgumentException
    {
        int n1 = -1;
        int n2 = -1;
        int n3 = -1;
        int n4 = -1;
        String s_port = "0";
        n1 = locator_string.indexOf('/');
        if(n1 < 0)
            throw new IllegalArgumentException((new StringBuilder()).append("invalid locator string '").append(locator_string).append("'").toString());
        n2 = locator_string.indexOf('/', n1 + 1);
        if(n2 < 0)
            throw new IllegalArgumentException((new StringBuilder()).append("invalid locator string '").append(locator_string).append("'").toString());
        n3 = locator_string.indexOf(':', n2 + 1);
        if(n3 < 0)
        {
            n3 = locator_string.indexOf('/', n2 + 1);
            if(n3 < 0)
                throw new IllegalArgumentException((new StringBuilder()).append("invalid locator string '").append(locator_string).append("'").toString());
        } else
        {
            n4 = locator_string.indexOf('/', n3 + 1);
            if(n4 < 0)
                throw new IllegalArgumentException((new StringBuilder()).append("invalid locator string '").append(locator_string).append("'").toString());
        }
        hostname = locator_string.substring(n2 + 1, n3);
        if(n4 >= 0)
        {
            s_port = locator_string.substring(n3 + 1, n4);
            if(n4 < locator_string.length() - 1)
                name = locator_string.substring(n4 + 1);
            else
                name = "";
        } else
        if(n3 < locator_string.length() - 1)
            name = locator_string.substring(n3 + 1);
        else
            name = "";
        try
        {
            port = Integer.parseInt(s_port);
        }
        catch(NumberFormatException e)
        {
            throw new IllegalArgumentException((new StringBuilder()).append("invalid locator string (invalid port) '").append(locator_string).append("'").toString());
        }
        hostId = (new StringBuilder()).append("//").append(hostname).append(":").append(port).toString();
    }

    public String getHostname()
    {
        return hostname;
    }

    public int getPort()
    {
        return port;
    }

    public String getName()
    {
        return name;
    }

    public String getHostId()
    {
        return hostId;
    }

    public String toString()
    {
        if(port > 0)
            return (new StringBuilder()).append("//").append(hostname).append(":").append(port).append("/").append(name).toString();
        else
            return (new StringBuilder()).append("//").append(hostname).append("/").append(name).toString();
    }

    public void setHostname(String hostname)
    {
        this.hostname = hostname;
        hostId = (new StringBuilder()).append("//").append(hostname).append(":").append(port).toString();
    }

    public void setPort(int port)
    {
        this.port = port;
        hostId = (new StringBuilder()).append("//").append(hostname).append(":").append(port).toString();
    }

    public void setName(String name)
    {
        this.name = name;
    }

    private static final long serialVersionUID = 0x2063d57fdf008fdL;
    protected String hostname;
    protected int port;
    protected String name;
    protected String hostId;
}
