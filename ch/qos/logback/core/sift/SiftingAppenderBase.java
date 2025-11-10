// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SiftingAppenderBase.java

package ch.qos.logback.core.sift;

import ch.qos.logback.core.Appender;
import ch.qos.logback.core.AppenderBase;
import ch.qos.logback.core.model.SiftModel;
import ch.qos.logback.core.util.Duration;
import java.util.Collection;
import java.util.Iterator;

// Referenced classes of package ch.qos.logback.core.sift:
//            AppenderTracker, Discriminator, AppenderFactory

public abstract class SiftingAppenderBase extends AppenderBase
{

    public SiftingAppenderBase()
    {
        timeout = new Duration(0x1b7740L);
        maxAppenderCount = 0x7fffffff;
    }

    public Duration getTimeout()
    {
        return timeout;
    }

    public void setTimeout(Duration timeout)
    {
        this.timeout = timeout;
    }

    public SiftModel getSiftModel()
    {
        return siftModel;
    }

    public void setSiftModel(SiftModel siftModel)
    {
        this.siftModel = siftModel;
    }

    public int getMaxAppenderCount()
    {
        return maxAppenderCount;
    }

    public void setMaxAppenderCount(int maxAppenderCount)
    {
        this.maxAppenderCount = maxAppenderCount;
    }

    public void setAppenderFactory(AppenderFactory appenderFactory)
    {
        this.appenderFactory = appenderFactory;
    }

    public void start()
    {
        int errors = 0;
        if(discriminator == null)
        {
            addError("Missing discriminator. Aborting");
            errors++;
        }
        if(!discriminator.isStarted())
        {
            addError("Discriminator has not started successfully. Aborting");
            errors++;
        }
        if(appenderFactory == null)
        {
            addError("AppenderFactory has not been set. Aborting");
            errors++;
        } else
        {
            appenderTracker = new AppenderTracker(context, appenderFactory);
            appenderTracker.setMaxComponents(maxAppenderCount);
            appenderTracker.setTimeout(timeout.getMilliseconds());
        }
        if(errors == 0)
            super.start();
    }

    public void stop()
    {
        if(!isStarted())
            return;
        Appender appender;
        for(Iterator iterator = appenderTracker.allComponents().iterator(); iterator.hasNext(); appender.stop())
            appender = (Appender)iterator.next();

    }

    protected abstract long getTimestamp(Object obj);

    protected void append(Object event)
    {
        if(!isStarted())
            return;
        String discriminatingValue = discriminator.getDiscriminatingValue(event);
        long timestamp = getTimestamp(event);
        Appender appender = (Appender)appenderTracker.getOrCreate(discriminatingValue, timestamp);
        if(eventMarksEndOfLife(event))
            appenderTracker.endOfLife(discriminatingValue);
        appenderTracker.removeStaleComponents(timestamp);
        appender.doAppend(event);
    }

    protected abstract boolean eventMarksEndOfLife(Object obj);

    public Discriminator getDiscriminator()
    {
        return discriminator;
    }

    public void setDiscriminator(Discriminator discriminator)
    {
        this.discriminator = discriminator;
    }

    public AppenderTracker getAppenderTracker()
    {
        return appenderTracker;
    }

    public String getDiscriminatorKey()
    {
        if(discriminator != null)
            return discriminator.getKey();
        else
            return null;
    }

    protected AppenderTracker appenderTracker;
    AppenderFactory appenderFactory;
    Duration timeout;
    int maxAppenderCount;
    SiftModel siftModel;
    Discriminator discriminator;
}
