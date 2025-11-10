// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StatusManager.java

package ch.qos.logback.core.status;

import java.util.List;

// Referenced classes of package ch.qos.logback.core.status:
//            Status, StatusListener

public interface StatusManager
{

    public abstract void add(Status status);

    public abstract List getCopyOfStatusList();

    public abstract int getCount();

    public abstract boolean add(StatusListener statuslistener);

    public abstract void remove(StatusListener statuslistener);

    public abstract void clear();

    public abstract List getCopyOfStatusListenerList();
}
