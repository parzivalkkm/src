// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConfigurableSSLSocketFactory.java

package ch.qos.logback.core.net.ssl;

import java.io.IOException;
import java.net.*;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

// Referenced classes of package ch.qos.logback.core.net.ssl:
//            SSLConfigurableSocket, SSLParametersConfiguration

public class ConfigurableSSLSocketFactory extends SocketFactory
{

    public ConfigurableSSLSocketFactory(SSLParametersConfiguration parameters, SSLSocketFactory delegate)
    {
        this.parameters = parameters;
        _flddelegate = delegate;
    }

    public Socket createSocket(InetAddress address, int port, InetAddress localAddress, int localPort)
        throws IOException
    {
        SSLSocket socket = (SSLSocket)_flddelegate.createSocket(address, port, localAddress, localPort);
        parameters.configure(new SSLConfigurableSocket(socket));
        return socket;
    }

    public Socket createSocket(InetAddress host, int port)
        throws IOException
    {
        SSLSocket socket = (SSLSocket)_flddelegate.createSocket(host, port);
        parameters.configure(new SSLConfigurableSocket(socket));
        return socket;
    }

    public Socket createSocket(String host, int port, InetAddress localHost, int localPort)
        throws IOException, UnknownHostException
    {
        SSLSocket socket = (SSLSocket)_flddelegate.createSocket(host, port, localHost, localPort);
        parameters.configure(new SSLConfigurableSocket(socket));
        return socket;
    }

    public Socket createSocket(String host, int port)
        throws IOException, UnknownHostException
    {
        SSLSocket socket = (SSLSocket)_flddelegate.createSocket(host, port);
        parameters.configure(new SSLConfigurableSocket(socket));
        return socket;
    }

    private final SSLParametersConfiguration parameters;
    private final SSLSocketFactory _flddelegate;
}
