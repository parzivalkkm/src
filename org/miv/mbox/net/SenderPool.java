// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SenderPool.java

package org.miv.mbox.net;

import java.io.IOException;
import java.net.UnknownHostException;
import java.util.HashMap;

// Referenced classes of package org.miv.mbox.net:
//            Sender, MBoxLocator, Packet

public class SenderPool
{

    public SenderPool()
    {
        senders = new HashMap();
    }

    public SenderPool(boolean debug)
    {
        senders = new HashMap();
        this.debug = debug;
    }

    public boolean hasSender(MBoxLocator locator)
    {
        return senders.get(locator.getHostId()) != null;
    }

    public Sender getSender(MBoxLocator locator)
    {
        return (Sender)senders.get(locator.getHostId());
    }

    public Sender getSender(String hostname, int port)
    {
        String id = (new StringBuilder()).append("//").append(hostname).append(":").append(port).toString();
        return (Sender)senders.get(id);
    }

    public Sender connect(String hostname, int port)
        throws IOException, UnknownHostException
    {
        String id = (new StringBuilder()).append("//").append(hostname).append(":").append(port).toString();
        Sender sender = (Sender)senders.get(id);
        if(sender == null)
        {
            sender = new Sender(new MBoxLocator(hostname, port), debug);
            senders.put(id, sender);
        }
        return sender;
    }

    public Sender connect(MBoxLocator locator)
        throws IOException, UnknownHostException
    {
        String id = locator.getHostId();
        Sender sender = (Sender)senders.get(id);
        if(sender == null)
        {
            sender = new Sender(new MBoxLocator(locator.getHostname(), locator.getPort()), debug);
            senders.put(id, sender);
        }
        return sender;
    }

    public transient void send(String from, String hostname, int port, String to, Object messages[])
        throws IOException, UnknownHostException
    {
        Sender sender = connect(hostname, port);
        sender.send(from, to, messages);
    }

    public transient void send(String from, MBoxLocator to, Object messages[])
        throws IOException, UnknownHostException
    {
        Sender sender = connect(to);
        sender.send(from, to.getName(), messages);
    }

    public void send(MBoxLocator to, Packet packet)
        throws IOException, UnknownHostException
    {
        Sender sender = connect(to);
        sender.send(packet);
    }

    protected HashMap senders;
    protected boolean debug;
}
