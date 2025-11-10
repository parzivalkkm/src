// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.events;


// Referenced classes of package org.w3c.dom.events:
//            EventException, EventListener, Event

public interface EventTarget
{

    public abstract void addEventListener(String s, EventListener eventlistener, boolean flag);

    public abstract void removeEventListener(String s, EventListener eventlistener, boolean flag);

    public abstract boolean dispatchEvent(Event event)
        throws EventException;
}
