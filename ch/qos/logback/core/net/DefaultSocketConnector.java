// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultSocketConnector.java

package ch.qos.logback.core.net;

import ch.qos.logback.core.util.DelayStrategy;
import ch.qos.logback.core.util.FixedDelay;
import java.io.IOException;
import java.io.PrintStream;
import java.net.InetAddress;
import java.net.Socket;
import javax.net.SocketFactory;

// Referenced classes of package ch.qos.logback.core.net:
//            SocketConnector

public class DefaultSocketConnector
    implements SocketConnector
{
    private static class ConsoleExceptionHandler
        implements SocketConnector.ExceptionHandler
    {

        public void connectionFailed(SocketConnector connector, Exception ex)
        {
            System.out.println(ex);
        }

        private ConsoleExceptionHandler()
        {
        }
    }


    public DefaultSocketConnector(InetAddress address, int port, long initialDelay, long retryDelay)
    {
        this(address, port, ((DelayStrategy) (new FixedDelay(initialDelay, retryDelay))));
    }

    public DefaultSocketConnector(InetAddress address, int port, DelayStrategy delayStrategy)
    {
        this.address = address;
        this.port = port;
        this.delayStrategy = delayStrategy;
    }

    public Socket call()
        throws InterruptedException
    {
        useDefaultsForMissingFields();
        Socket socket;
        for(socket = createSocket(); socket == null && !Thread.currentThread().isInterrupted(); socket = createSocket())
            Thread.sleep(delayStrategy.nextDelay());

        return socket;
    }

    private Socket createSocket()
    {
        Socket newSocket = null;
        try
        {
            newSocket = socketFactory.createSocket(address, port);
        }
        catch(IOException ioex)
        {
            exceptionHandler.connectionFailed(this, ioex);
        }
        return newSocket;
    }

    private void useDefaultsForMissingFields()
    {
        if(exceptionHandler == null)
            exceptionHandler = new ConsoleExceptionHandler();
        if(socketFactory == null)
            socketFactory = SocketFactory.getDefault();
    }

    public void setExceptionHandler(SocketConnector.ExceptionHandler exceptionHandler)
    {
        this.exceptionHandler = exceptionHandler;
    }

    public void setSocketFactory(SocketFactory socketFactory)
    {
        this.socketFactory = socketFactory;
    }

    public volatile Object call()
        throws Exception
    {
        return call();
    }

    private final InetAddress address;
    private final int port;
    private final DelayStrategy delayStrategy;
    private SocketConnector.ExceptionHandler exceptionHandler;
    private SocketFactory socketFactory;
}
