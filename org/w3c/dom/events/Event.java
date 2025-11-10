// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.events;


// Referenced classes of package org.w3c.dom.events:
//            EventTarget

public interface Event
{

    public abstract String getType();

    public abstract EventTarget getTarget();

    public abstract EventTarget getCurrentTarget();

    public abstract short getEventPhase();

    public abstract boolean getBubbles();

    public abstract boolean getCancelable();

    public abstract long getTimeStamp();

    public abstract void stopPropagation();

    public abstract void preventDefault();

    public abstract void initEvent(String s, boolean flag, boolean flag1);

    public static final short CAPTURING_PHASE = 1;
    public static final short AT_TARGET = 2;
    public static final short BUBBLING_PHASE = 3;
}
