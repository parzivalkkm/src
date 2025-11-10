// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RemoteReceiverServerRunner.java

package ch.qos.logback.core.net.server;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Executor;

// Referenced classes of package ch.qos.logback.core.net.server:
//            ConcurrentServerRunner, RemoteReceiverClient, ServerListener, Client

class RemoteReceiverServerRunner extends ConcurrentServerRunner
{

    public RemoteReceiverServerRunner(ServerListener listener, Executor executor, int clientQueueSize)
    {
        super(listener, executor);
        this.clientQueueSize = clientQueueSize;
    }

    protected boolean configureClient(RemoteReceiverClient client)
    {
        client.setContext(getContext());
        client.setQueue(new ArrayBlockingQueue(clientQueueSize));
        return true;
    }

    protected volatile boolean configureClient(Client client)
    {
        return configureClient((RemoteReceiverClient)client);
    }

    private final int clientQueueSize;
}
