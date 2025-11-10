// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce;

import java.security.BasicPermission;
import java.security.Permission;
import java.util.StringTokenizer;
import org.bouncycastle.util.Strings;

public class ProviderConfigurationPermission extends BasicPermission
{

    public ProviderConfigurationPermission(String s)
    {
        super(s);
        actions = "all";
        permissionMask = 3;
    }

    public ProviderConfigurationPermission(String s, String s1)
    {
        super(s, s1);
        actions = s1;
        permissionMask = calculateMask(s1);
    }

    private int calculateMask(String s)
    {
        StringTokenizer stringtokenizer = new StringTokenizer(Strings.toLowerCase(s), " ,");
        int i = 0;
        do
        {
            if(!stringtokenizer.hasMoreTokens())
                break;
            String s1 = stringtokenizer.nextToken();
            if(s1.equals("threadlocalecimplicitlyca"))
                i |= 1;
            else
            if(s1.equals("ecimplicitlyca"))
                i |= 2;
            else
            if(s1.equals("all"))
                i |= 3;
        } while(true);
        if(i == 0)
            throw new IllegalArgumentException("unknown permissions passed to mask");
        else
            return i;
    }

    public String getActions()
    {
        return actions;
    }

    public boolean implies(Permission permission)
    {
        if(!(permission instanceof ProviderConfigurationPermission))
            return false;
        if(!getName().equals(permission.getName()))
        {
            return false;
        } else
        {
            ProviderConfigurationPermission providerconfigurationpermission = (ProviderConfigurationPermission)permission;
            return (permissionMask & providerconfigurationpermission.permissionMask) == providerconfigurationpermission.permissionMask;
        }
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(obj instanceof ProviderConfigurationPermission)
        {
            ProviderConfigurationPermission providerconfigurationpermission = (ProviderConfigurationPermission)obj;
            return permissionMask == providerconfigurationpermission.permissionMask && getName().equals(providerconfigurationpermission.getName());
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return getName().hashCode() + permissionMask;
    }

    private static final int THREAD_LOCAL_EC_IMPLICITLY_CA = 1;
    private static final int EC_IMPLICITLY_CA = 2;
    private static final int ALL = 3;
    private static final String THREAD_LOCAL_EC_IMPLICITLY_CA_STR = "threadlocalecimplicitlyca";
    private static final String EC_IMPLICITLY_CA_STR = "ecimplicitlyca";
    private static final String ALL_STR = "all";
    private final String actions;
    private final int permissionMask;
}
