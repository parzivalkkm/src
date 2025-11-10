// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HostSpecifier.java

package com.google.common.net;

import com.google.common.base.Preconditions;
import java.net.InetAddress;
import java.text.ParseException;

// Referenced classes of package com.google.common.net:
//            HostAndPort, InternetDomainName, InetAddresses

public final class HostSpecifier
{

    private HostSpecifier(String canonicalForm)
    {
        this.canonicalForm = canonicalForm;
    }

    public static HostSpecifier fromValid(String specifier)
    {
        HostAndPort parsedHost = HostAndPort.fromString(specifier);
        Preconditions.checkArgument(!parsedHost.hasPort());
        String host = parsedHost.getHost();
        InetAddress addr = null;
        try
        {
            addr = InetAddresses.forString(host);
        }
        catch(IllegalArgumentException illegalargumentexception) { }
        if(addr != null)
            return new HostSpecifier(InetAddresses.toUriString(addr));
        InternetDomainName domain = InternetDomainName.from(host);
        if(domain.hasPublicSuffix())
            return new HostSpecifier(domain.toString());
        else
            throw new IllegalArgumentException((new StringBuilder()).append("Domain name does not have a recognized public suffix: ").append(host).toString());
    }

    public static HostSpecifier from(String specifier)
        throws ParseException
    {
        try
        {
            return fromValid(specifier);
        }
        catch(IllegalArgumentException e)
        {
            ParseException parseException = new ParseException((new StringBuilder()).append("Invalid host specifier: ").append(specifier).toString(), 0);
            parseException.initCause(e);
            throw parseException;
        }
    }

    public static boolean isValid(String specifier)
    {
        try
        {
            fromValid(specifier);
            return true;
        }
        catch(IllegalArgumentException e)
        {
            return false;
        }
    }

    public boolean equals(Object other)
    {
        if(this == other)
            return true;
        if(other instanceof HostSpecifier)
        {
            HostSpecifier that = (HostSpecifier)other;
            return canonicalForm.equals(that.canonicalForm);
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return canonicalForm.hashCode();
    }

    public String toString()
    {
        return canonicalForm;
    }

    private final String canonicalForm;
}
