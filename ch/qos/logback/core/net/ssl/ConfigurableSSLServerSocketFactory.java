// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConfigurableSSLServerSocketFactory.java

package ch.qos.logback.core.net.ssl;

import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import javax.net.ServerSocketFactory;
import javax.net.ssl.SSLServerSocket;
import javax.net.ssl.SSLServerSocketFactory;

// Referenced classes of package ch.qos.logback.core.net.ssl:
//            SSLConfigurableServerSocket, SSLParametersConfiguration

public class ConfigurableSSLServerSocketFactory extends ServerSocketFactory
{

    public ConfigurableSSLServerSocketFactory(SSLParametersConfiguration parameters, SSLServerSocketFactory delegate)
    {
        this.parameters = parameters;
        _flddelegate = delegate;
    }

    public ServerSocket createServerSocket(int port, int backlog, InetAddress ifAddress)
        throws IOException
    {
        SSLServerSocket socket = (SSLServerSocket)_flddelegate.createServerSocket(port, backlog, ifAddress);
        parameters.configure(new SSLConfigurableServerSocket(socket));
        return socket;
    }

    public ServerSocket createServerSocket(int port, int backlog)
        throws IOException
    {
        SSLServerSocket socket = (SSLServerSocket)_flddelegate.createServerSocket(port, backlog);
        parameters.configure(new SSLConfigurableServerSocket(socket));
        return socket;
    }

    public ServerSocket createServerSocket(int port)
        throws IOException
    {
        SSLServerSocket socket = (SSLServerSocket)_flddelegate.createServerSocket(port);
        parameters.configure(new SSLConfigurableServerSocket(socket));
        return socket;
    }

    private final SSLParametersConfiguration parameters;
    private final SSLServerSocketFactory _flddelegate;
}
