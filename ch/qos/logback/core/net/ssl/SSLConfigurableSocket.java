// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SSLConfigurableSocket.java

package ch.qos.logback.core.net.ssl;

import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

// Referenced classes of package ch.qos.logback.core.net.ssl:
//            SSLConfigurable

public class SSLConfigurableSocket
    implements SSLConfigurable
{

    public SSLConfigurableSocket(SSLSocket delegate)
    {
        _flddelegate = delegate;
    }

    public String[] getDefaultProtocols()
    {
        return _flddelegate.getEnabledProtocols();
    }

    public String[] getSupportedProtocols()
    {
        return _flddelegate.getSupportedProtocols();
    }

    public void setEnabledProtocols(String protocols[])
    {
        _flddelegate.setEnabledProtocols(protocols);
    }

    public String[] getDefaultCipherSuites()
    {
        return _flddelegate.getEnabledCipherSuites();
    }

    public String[] getSupportedCipherSuites()
    {
        return _flddelegate.getSupportedCipherSuites();
    }

    public void setEnabledCipherSuites(String suites[])
    {
        _flddelegate.setEnabledCipherSuites(suites);
    }

    public void setNeedClientAuth(boolean state)
    {
        _flddelegate.setNeedClientAuth(state);
    }

    public void setWantClientAuth(boolean state)
    {
        _flddelegate.setWantClientAuth(state);
    }

    public void setHostnameVerification(boolean hostnameVerification)
    {
        if(!hostnameVerification)
        {
            return;
        } else
        {
            SSLParameters sslParameters = _flddelegate.getSSLParameters();
            sslParameters.setEndpointIdentificationAlgorithm("HTTPS");
            _flddelegate.setSSLParameters(sslParameters);
            return;
        }
    }

    private final SSLSocket _flddelegate;
}
