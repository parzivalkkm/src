// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Sender.java

package org.miv.mbox.net;

import java.io.*;
import java.net.*;
import java.nio.channels.SocketChannel;

// Referenced classes of package org.miv.mbox.net:
//            Packet, MBoxLocator

public class Sender
{

    public Sender(MBoxLocator locator)
        throws IOException, UnknownHostException
    {
        this(locator, false);
    }

    public Sender(MBoxLocator locator, boolean debug)
        throws IOException, UnknownHostException
    {
        this.debug = false;
        reset = 0;
        header = new byte[4];
        this.locator = locator;
        this.debug = debug;
        InetSocketAddress addr = new InetSocketAddress(locator.getHostname(), locator.getPort());
        socket = SocketChannel.open();
        socket.connect(addr);
        socket.configureBlocking(true);
        socket.finishConnect();
        if(debug)
            debug("connect from %s:%d to %s:%d", new Object[] {
                socket.socket().getLocalAddress(), Integer.valueOf(socket.socket().getLocalPort()), socket.socket().getInetAddress(), Integer.valueOf(socket.socket().getPort())
            });
        byteArrayOut = new ByteArrayOutputStream(4096);
        objectOut = new ObjectOutputStream(byteArrayOut);
        if(debug)
            debug("ready", new Object[0]);
    }

    public MBoxLocator getLocator()
    {
        return locator;
    }

    public void setDebugOn(boolean on)
    {
        debug = on;
    }

    public transient void send(String from, String to, Object messages[])
        throws IOException
    {
        send(new Packet(from, to, messages));
    }

    public void send(Packet packet)
        throws IOException
    {
        if(reset >= 10240)
        {
            reset = 0;
            objectOut.reset();
        }
        objectOut.writeObject(packet);
        int size = byteArrayOut.size();
        OutputStream out = socket.socket().getOutputStream();
        header[0] = (byte)(size >> 24 & 0xff);
        header[1] = (byte)(size >> 16 & 0xff);
        header[2] = (byte)(size >> 8 & 0xff);
        header[3] = (byte)(size & 0xff);
        if(debug)
            debug("send (%s -> %s)", new Object[] {
                packet.from, packet.to
            });
        out.write(header);
        byteArrayOut.writeTo(out);
        if(debug)
            debug("sent (%s -> %s)", new Object[] {
                packet.from, packet.to
            });
        reset++;
        byteArrayOut.reset();
    }

    protected transient void debug(String message, Object data[])
    {
        System.err.print("\033[32;1m");
        System.err.printf("[%s|", new Object[] {
            locator.toString()
        });
        System.err.print("\033[0m");
        System.err.printf(message, data);
        System.err.print("\033[32;1m");
        System.err.print("]");
        System.err.println("\033[0m");
    }

    protected SocketChannel socket;
    protected MBoxLocator locator;
    protected ObjectOutputStream objectOut;
    protected ByteArrayOutputStream byteArrayOut;
    protected boolean debug;
    protected int reset;
    protected byte header[];
    protected static final String LIGHT_GREEN = "\033[32;1m";
    protected static final String RESET = "\033[0m";
}
