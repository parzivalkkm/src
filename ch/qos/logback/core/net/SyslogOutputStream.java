// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SyslogOutputStream.java

package ch.qos.logback.core.net;

import java.io.*;
import java.net.*;

public class SyslogOutputStream extends OutputStream
{

    public SyslogOutputStream(String syslogHost, int port)
        throws UnknownHostException, SocketException
    {
        baos = new ByteArrayOutputStream();
        address = InetAddress.getByName(syslogHost);
        this.port = port;
        ds = new DatagramSocket();
    }

    public void write(byte byteArray[], int offset, int len)
        throws IOException
    {
        baos.write(byteArray, offset, len);
    }

    public void flush()
        throws IOException
    {
        byte bytes[] = baos.toByteArray();
        DatagramPacket packet = new DatagramPacket(bytes, bytes.length, address, port);
        if(baos.size() > 1024)
            baos = new ByteArrayOutputStream();
        else
            baos.reset();
        if(bytes.length == 0)
            return;
        if(ds != null)
            ds.send(packet);
    }

    public void close()
    {
        address = null;
        ds = null;
    }

    public int getPort()
    {
        return port;
    }

    public void write(int b)
        throws IOException
    {
        baos.write(b);
    }

    int getSendBufferSize()
        throws SocketException
    {
        return ds.getSendBufferSize();
    }

    private static final int MAX_LEN = 1024;
    private InetAddress address;
    private DatagramSocket ds;
    private ByteArrayOutputStream baos;
    private final int port;
}
