// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NetworkAddressUtil.java

package ch.qos.logback.core.util;

import ch.qos.logback.core.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.spi.ContextAwareBase;
import java.net.*;
import java.util.Enumeration;

public class NetworkAddressUtil extends ContextAwareBase
{

    public NetworkAddressUtil(Context context)
    {
        setContext(context);
    }

    public static String getLocalHostName()
        throws UnknownHostException, SocketException
    {
        try
        {
            InetAddress localhost = InetAddress.getLocalHost();
            return localhost.getHostName();
        }
        catch(UnknownHostException e)
        {
            return getLocalAddressAsString();
        }
    }

    public static String getCanonicalLocalHostName()
        throws UnknownHostException, SocketException
    {
        try
        {
            InetAddress localhost = InetAddress.getLocalHost();
            return localhost.getCanonicalHostName();
        }
        catch(UnknownHostException e)
        {
            return getLocalAddressAsString();
        }
    }

    private static String getLocalAddressAsString()
        throws UnknownHostException, SocketException
    {
        Enumeration interfaces = NetworkInterface.getNetworkInterfaces();
        InetAddress address;
label0:
        do
            if(interfaces != null && interfaces.hasMoreElements())
            {
                Enumeration addresses = ((NetworkInterface)interfaces.nextElement()).getInetAddresses();
                do
                {
                    if(addresses == null || !addresses.hasMoreElements())
                        continue label0;
                    address = (InetAddress)addresses.nextElement();
                } while(!acceptableAddress(address));
                break;
            } else
            {
                throw new UnknownHostException();
            }
        while(true);
        return address.getHostAddress();
    }

    private static boolean acceptableAddress(InetAddress address)
    {
        return address != null && !address.isLoopbackAddress() && !address.isAnyLocalAddress() && !address.isLinkLocalAddress();
    }

    public String safelyGetLocalHostName()
    {
        try
        {
            String localhostName = getLocalHostName();
            return localhostName;
        }
        catch(Exception e)
        {
            addError("Failed to get local hostname", e);
        }
        return "UNKNOWN_LOCALHOST";
    }

    public String safelyGetCanonicalLocalHostName()
    {
        try
        {
            String localhostName = getCanonicalLocalHostName();
            return localhostName;
        }
        catch(Exception e)
        {
            addError("Failed to get canonical local hostname", e);
        }
        return "UNKNOWN_LOCALHOST";
    }
}
