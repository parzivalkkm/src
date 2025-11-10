// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SSLSocketReceiver.java

package ch.qos.logback.classic.net;

import ch.qos.logback.core.net.ssl.*;
import javax.net.SocketFactory;
import javax.net.ssl.SSLContext;

// Referenced classes of package ch.qos.logback.classic.net:
//            SocketReceiver

public class SSLSocketReceiver extends SocketReceiver
    implements SSLComponent
{

    public SSLSocketReceiver()
    {
    }

    protected SocketFactory getSocketFactory()
    {
        return socketFactory;
    }

    protected boolean shouldStart()
    {
        try
        {
            SSLContext sslContext = getSsl().createContext(this);
            SSLParametersConfiguration parameters = getSsl().getParameters();
            parameters.setContext(getContext());
            socketFactory = new ConfigurableSSLSocketFactory(parameters, sslContext.getSocketFactory());
            return super.shouldStart();
        }
        catch(Exception ex)
        {
            addError(ex.getMessage(), ex);
        }
        return false;
    }

    public SSLConfiguration getSsl()
    {
        if(ssl == null)
            ssl = new SSLConfiguration();
        return ssl;
    }

    public void setSsl(SSLConfiguration ssl)
    {
        this.ssl = ssl;
    }

    private SSLConfiguration ssl;
    private SocketFactory socketFactory;
}
