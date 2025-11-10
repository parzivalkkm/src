// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpleSSLSocketServer.java

package ch.qos.logback.classic.net;

import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.core.net.ssl.ConfigurableSSLServerSocketFactory;
import ch.qos.logback.core.net.ssl.SSLParametersConfiguration;
import java.security.NoSuchAlgorithmException;
import javax.net.ServerSocketFactory;
import javax.net.ssl.SSLContext;

// Referenced classes of package ch.qos.logback.classic.net:
//            SimpleSocketServer

public class SimpleSSLSocketServer extends SimpleSocketServer
{

    public static void main(String argv[])
        throws Exception
    {
        doMain(ch/qos/logback/classic/net/SimpleSSLSocketServer, argv);
    }

    public SimpleSSLSocketServer(LoggerContext lc, int port)
        throws NoSuchAlgorithmException
    {
        this(lc, port, SSLContext.getDefault());
    }

    public SimpleSSLSocketServer(LoggerContext lc, int port, SSLContext sslContext)
    {
        super(lc, port);
        if(sslContext == null)
        {
            throw new NullPointerException("SSL context required");
        } else
        {
            SSLParametersConfiguration parameters = new SSLParametersConfiguration();
            parameters.setContext(lc);
            socketFactory = new ConfigurableSSLServerSocketFactory(parameters, sslContext.getServerSocketFactory());
            return;
        }
    }

    protected ServerSocketFactory getServerSocketFactory()
    {
        return socketFactory;
    }

    private final ServerSocketFactory socketFactory;
}
