// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OnPrintStreamStatusListenerBase.java

package ch.qos.logback.core.status;

import ch.qos.logback.core.Context;
import ch.qos.logback.core.spi.ContextAwareBase;
import ch.qos.logback.core.spi.LifeCycle;
import ch.qos.logback.core.util.StatusPrinter;
import java.io.PrintStream;
import java.util.Iterator;
import java.util.List;

// Referenced classes of package ch.qos.logback.core.status:
//            StatusManager, Status, StatusListener

public abstract class OnPrintStreamStatusListenerBase extends ContextAwareBase
    implements StatusListener, LifeCycle
{

    public OnPrintStreamStatusListenerBase()
    {
        isStarted = false;
        retrospectiveThresold = 300L;
        resetResistant = false;
    }

    protected abstract PrintStream getPrintStream();

    private void print(Status status)
    {
        StringBuilder sb = new StringBuilder();
        if(prefix != null)
            sb.append(prefix);
        StatusPrinter.buildStr(sb, "", status);
        getPrintStream().print(sb);
    }

    public void addStatusEvent(Status status)
    {
        if(!isStarted)
        {
            return;
        } else
        {
            print(status);
            return;
        }
    }

    private void retrospectivePrint()
    {
        if(context == null)
            return;
        long now = System.currentTimeMillis();
        StatusManager sm = context.getStatusManager();
        List statusList = sm.getCopyOfStatusList();
        Iterator iterator = statusList.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Status status = (Status)iterator.next();
            long timestampOfStatusMesage = status.getTimestamp();
            if(isElapsedTimeLongerThanThreshold(now, timestampOfStatusMesage))
                print(status);
        } while(true);
    }

    private boolean isElapsedTimeLongerThanThreshold(long now, long timestamp)
    {
        long elapsedTime = now - timestamp;
        return elapsedTime < retrospectiveThresold;
    }

    public void start()
    {
        isStarted = true;
        if(retrospectiveThresold > 0L)
            retrospectivePrint();
    }

    public String getPrefix()
    {
        return prefix;
    }

    public void setPrefix(String prefix)
    {
        this.prefix = prefix;
    }

    public void setRetrospective(long retrospective)
    {
        retrospectiveThresold = retrospective;
    }

    public long getRetrospective()
    {
        return retrospectiveThresold;
    }

    public void stop()
    {
        isStarted = false;
    }

    public boolean isStarted()
    {
        return isStarted;
    }

    public boolean isResetResistant()
    {
        return resetResistant;
    }

    public void setResetResistant(boolean resetResistant)
    {
        this.resetResistant = resetResistant;
    }

    boolean isStarted;
    static final long DEFAULT_RETROSPECTIVE = 300L;
    long retrospectiveThresold;
    boolean resetResistant;
    String prefix;
}
