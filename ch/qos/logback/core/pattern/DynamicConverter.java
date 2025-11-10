// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DynamicConverter.java

package ch.qos.logback.core.pattern;

import ch.qos.logback.core.Context;
import ch.qos.logback.core.spi.*;
import ch.qos.logback.core.status.Status;
import java.util.List;

// Referenced classes of package ch.qos.logback.core.pattern:
//            FormattingConverter

public abstract class DynamicConverter extends FormattingConverter
    implements LifeCycle, ContextAware
{

    public DynamicConverter()
    {
        cab = new ContextAwareBase(this);
        started = false;
    }

    public void start()
    {
        started = true;
    }

    public void stop()
    {
        started = false;
    }

    public boolean isStarted()
    {
        return started;
    }

    public void setOptionList(List optionList)
    {
        this.optionList = optionList;
    }

    public String getFirstOption()
    {
        if(optionList == null || optionList.size() == 0)
            return null;
        else
            return (String)optionList.get(0);
    }

    protected List getOptionList()
    {
        return optionList;
    }

    public void setContext(Context context)
    {
        cab.setContext(context);
    }

    public Context getContext()
    {
        return cab.getContext();
    }

    public void addStatus(Status status)
    {
        cab.addStatus(status);
    }

    public void addInfo(String msg)
    {
        cab.addInfo(msg);
    }

    public void addInfo(String msg, Throwable ex)
    {
        cab.addInfo(msg, ex);
    }

    public void addWarn(String msg)
    {
        cab.addWarn(msg);
    }

    public void addWarn(String msg, Throwable ex)
    {
        cab.addWarn(msg, ex);
    }

    public void addError(String msg)
    {
        cab.addError(msg);
    }

    public void addError(String msg, Throwable ex)
    {
        cab.addError(msg, ex);
    }

    ContextAwareBase cab;
    private List optionList;
    protected boolean started;
}
