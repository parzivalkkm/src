// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SSLServerSocketAppenderBase.java

package ch.qos.logback.core.net.server;

import ch.qos.logback.core.net.ssl.*;
import javax.net.ServerSocketFactory;
import javax.net.ssl.SSLContext;

// Referenced classes of package ch.qos.logback.core.net.server:
//            AbstractServerSocketAppender

public abstract class SSLServerSocketAppenderBase extends AbstractServerSocketAppender
    implements SSLComponent
{

    public SSLServerSocketAppenderBase()
    {
    }

    protected ServerSocketFactory getServerSocketFactory()
    {
        return socketFactory;
    }

    public void start()
    {
        try
        {
            SSLContext sslContext = getSsl().createContext(this);
            SSLParametersConfiguration parameters = getSsl().getParameters();
            parameters.setContext(getContext());
            socketFactory = new ConfigurableSSLServerSocketFactory(parameters, sslContext.getServerSocketFactory());
            super.start();
        }
        catch(Exception ex)
        {
            addError(ex.getMessage(), ex);
        }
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
    private ServerSocketFactory socketFactory;
}
