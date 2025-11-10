// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Context.java

package ch.qos.logback.core;

import ch.qos.logback.core.spi.ConfigurationEvent;
import ch.qos.logback.core.spi.ConfigurationEventListener;
import ch.qos.logback.core.spi.LifeCycle;
import ch.qos.logback.core.spi.PropertyContainer;
import ch.qos.logback.core.spi.SequenceNumberGenerator;
import ch.qos.logback.core.status.StatusManager;
import java.util.Map;
import java.util.concurrent.*;

public interface Context
    extends PropertyContainer
{

    public abstract StatusManager getStatusManager();

    public abstract Object getObject(String s);

    public abstract void putObject(String s, Object obj);

    public abstract String getProperty(String s);

    public abstract void putProperty(String s, String s1);

    public abstract Map getCopyOfPropertyMap();

    public abstract String getName();

    public abstract void setName(String s);

    public abstract long getBirthTime();

    public abstract Object getConfigurationLock();

    public abstract ScheduledExecutorService getScheduledExecutorService();

    public abstract ExecutorService getExecutorService();

    public abstract void register(LifeCycle lifecycle);

    public abstract void addScheduledFuture(ScheduledFuture scheduledfuture);

    public abstract SequenceNumberGenerator getSequenceNumberGenerator();

    public abstract void setSequenceNumberGenerator(SequenceNumberGenerator sequencenumbergenerator);

    public abstract void addConfigurationEventListener(ConfigurationEventListener configurationeventlistener);

    public abstract void fireConfigurationEvent(ConfigurationEvent configurationevent);
}
