// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MBoxStandalone.java

package org.miv.mbox;

import java.util.ArrayList;
import java.util.Iterator;

// Referenced classes of package org.miv.mbox:
//            MBoxBase, MBoxListener

public class MBoxStandalone extends MBoxBase
{

    public MBoxStandalone(MBoxListener listener)
    {
        listeners = new ArrayList();
        notifyOnPost = false;
        listeners.add(listener);
    }

    public MBoxStandalone()
    {
        listeners = new ArrayList();
        notifyOnPost = false;
    }

    public boolean notifyOnPost()
    {
        return notifyOnPost;
    }

    public void setNotifyOnPost(boolean on)
    {
        notifyOnPost = on;
    }

    public synchronized transient void post(String from, Object data[])
    {
        super.post(from, data);
        if(notifyOnPost)
            notifyAll();
    }

    public void processMessage(String from, Object data[])
    {
        MBoxListener listener;
        for(Iterator i$ = listeners.iterator(); i$.hasNext(); listener.processMessage(from, data))
            listener = (MBoxListener)i$.next();

    }

    /**
     * @deprecated Method setListener is deprecated
     */

    public void setListener(MBoxListener listener)
    {
        listeners.add(listener);
    }

    public void addListener(MBoxListener listener)
    {
        listeners.add(listener);
    }

    public void removeListener(MBoxListener listener)
    {
        int index = listeners.indexOf(listener);
        if(index >= 0)
            listeners.remove(index);
    }

    protected ArrayList listeners;
    protected boolean notifyOnPost;
}
