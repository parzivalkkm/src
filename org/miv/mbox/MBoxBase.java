// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MBoxBase.java

package org.miv.mbox;

import java.util.ArrayList;

// Referenced classes of package org.miv.mbox:
//            MBox, MBoxListener

public abstract class MBoxBase
    implements MBox, MBoxListener
{
    public static class Message
    {

        public String getFrom()
        {
            return from;
        }

        public Object[] getData()
        {
            return data;
        }

        public String from;
        public Object data[];

        protected Message(String from, Object data[])
        {
            this.from = from;
            this.data = data;
        }
    }


    public MBoxBase()
    {
        mtmp = new ArrayList();
        messages = new ArrayList();
    }

    public synchronized boolean isMBoxEmpty()
    {
        return messages.size() <= 0;
    }

    public synchronized int getMessageCount()
    {
        return messages.size();
    }

    public synchronized transient void post(String from, Object data[])
    {
        messages.add(new Message(from, data));
    }

    public void processMessages()
    {
        int n;
        synchronized(this)
        {
            n = messages.size();
            if(n > 0)
            {
                mtmp.ensureCapacity(n);
                mtmp.addAll(messages);
                messages.clear();
            }
        }
        for(int i = 0; i < n; i++)
        {
            Message msg = (Message)mtmp.get(i);
            processMessage(msg.from, msg.data);
        }

        if(n > 0)
            mtmp.clear();
    }

    public ArrayList popPendingMessages()
    {
        ArrayList m = new ArrayList();
        synchronized(this)
        {
            int n = messages.size();
            if(n > 0)
            {
                m.ensureCapacity(n);
                m.addAll(messages);
                messages.clear();
            }
        }
        return m;
    }

    public abstract void processMessage(String s, Object aobj[]);

    protected ArrayList mtmp;
    protected ArrayList messages;
}
