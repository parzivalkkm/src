// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.io.*;
import java.security.Permission;
import org.bouncycastle.jce.ProviderConfigurationPermission;
import org.bouncycastle.jce.spec.ECParameterSpec;

class ProviderUtil
{

    ProviderUtil()
    {
    }

    static void setParameter(String s, Object obj)
    {
        SecurityManager securitymanager = System.getSecurityManager();
        if(s.equals("threadLocalEcImplicitlyCa"))
        {
            if(securitymanager != null)
                securitymanager.checkPermission(BC_EC_LOCAL_PERMISSION);
            ECParameterSpec ecparameterspec = (ECParameterSpec)obj;
            threadSpec.set(ecparameterspec);
        } else
        if(s.equals("ecImplicitlyCa"))
        {
            if(securitymanager != null)
                securitymanager.checkPermission(BC_EC_PERMISSION);
            ecImplicitCaParams = (ECParameterSpec)obj;
        }
    }

    static ECParameterSpec getEcImplicitlyCa()
    {
        ECParameterSpec ecparameterspec = (ECParameterSpec)threadSpec.get();
        if(ecparameterspec != null)
            return ecparameterspec;
        else
            return ecImplicitCaParams;
    }

    static int getReadLimit(InputStream inputstream)
        throws IOException
    {
        if(inputstream instanceof ByteArrayInputStream)
            return inputstream.available();
        if(MAX_MEMORY > 0x7fffffffL)
            return 0x7fffffff;
        else
            return (int)MAX_MEMORY;
    }

    private static final long MAX_MEMORY = Runtime.getRuntime().maxMemory();
    private static Permission BC_EC_LOCAL_PERMISSION = new ProviderConfigurationPermission("BC", "threadLocalEcImplicitlyCa");
    private static Permission BC_EC_PERMISSION = new ProviderConfigurationPermission("BC", "ecImplicitlyCa");
    private static ThreadLocal threadSpec = new ThreadLocal();
    private static volatile ECParameterSpec ecImplicitCaParams;

}
