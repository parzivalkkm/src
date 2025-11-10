// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TrustManagerFactoryFactoryBean.java

package ch.qos.logback.core.net.ssl;

import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import javax.net.ssl.TrustManagerFactory;

public class TrustManagerFactoryFactoryBean
{

    public TrustManagerFactoryFactoryBean()
    {
    }

    public TrustManagerFactory createTrustManagerFactory()
        throws NoSuchProviderException, NoSuchAlgorithmException
    {
        return getProvider() == null ? TrustManagerFactory.getInstance(getAlgorithm()) : TrustManagerFactory.getInstance(getAlgorithm(), getProvider());
    }

    public String getAlgorithm()
    {
        if(algorithm == null)
            return TrustManagerFactory.getDefaultAlgorithm();
        else
            return algorithm;
    }

    public void setAlgorithm(String algorithm)
    {
        this.algorithm = algorithm;
    }

    public String getProvider()
    {
        return provider;
    }

    public void setProvider(String provider)
    {
        this.provider = provider;
    }

    private String algorithm;
    private String provider;
}
