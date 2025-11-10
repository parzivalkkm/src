// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ServerSocketListener.java

package ch.qos.logback.core.net.server;

import ch.qos.logback.core.util.CloseUtil;
import java.io.IOException;
import java.net.*;

// Referenced classes of package ch.qos.logback.core.net.server:
//            ServerListener, Client

public abstract class ServerSocketListener
    implements ServerListener
{

    public ServerSocketListener(ServerSocket serverSocket)
    {
        this.serverSocket = serverSocket;
    }

    public Client acceptClient()
        throws IOException
    {
        Socket socket = serverSocket.accept();
        return createClient(socketAddressToString(socket.getRemoteSocketAddress()), socket);
    }

    protected abstract Client createClient(String s, Socket socket)
        throws IOException;

    public void close()
    {
        CloseUtil.closeQuietly(serverSocket);
    }

    public String toString()
    {
        return socketAddressToString(serverSocket.getLocalSocketAddress());
    }

    private String socketAddressToString(SocketAddress address)
    {
        String addr = address.toString();
        int i = addr.indexOf("/");
        if(i >= 0)
            addr = addr.substring(i + 1);
        return addr;
    }

    private final ServerSocket serverSocket;
}
