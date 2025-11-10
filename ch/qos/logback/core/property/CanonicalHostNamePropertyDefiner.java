// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CanonicalHostNamePropertyDefiner.java

package ch.qos.logback.core.property;

import ch.qos.logback.core.PropertyDefinerBase;
import ch.qos.logback.core.util.NetworkAddressUtil;

public class CanonicalHostNamePropertyDefiner extends PropertyDefinerBase
{

    public CanonicalHostNamePropertyDefiner()
    {
    }

    public String getPropertyValue()
    {
        return (new NetworkAddressUtil(getContext())).safelyGetCanonicalLocalHostName();
    }
}
