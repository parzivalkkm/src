// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GetPropertyAction.java

package javax.xml.bind;

import java.security.PrivilegedAction;

final class GetPropertyAction
    implements PrivilegedAction
{

    public GetPropertyAction(String propertyName)
    {
        this.propertyName = propertyName;
    }

    public String run()
    {
        return System.getProperty(propertyName);
    }

    public volatile Object run()
    {
        return run();
    }

    private final String propertyName;
}
