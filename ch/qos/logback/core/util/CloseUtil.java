// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CloseUtil.java

package ch.qos.logback.core.util;

import java.io.Closeable;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class CloseUtil
{

    public CloseUtil()
    {
    }

    public static void closeQuietly(Closeable closeable)
    {
        if(closeable == null)
            return;
        try
        {
            closeable.close();
        }
        catch(IOException ioexception) { }
    }

    public static void closeQuietly(Socket socket)
    {
        if(socket == null)
            return;
        try
        {
            socket.close();
        }
        catch(IOException ioexception) { }
    }

    public static void closeQuietly(ServerSocket serverSocket)
    {
        if(serverSocket == null)
            return;
        try
        {
            serverSocket.close();
        }
        catch(IOException ioexception) { }
    }
}
