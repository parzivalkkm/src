// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LoggerRemoteView.java

package ch.qos.logback.classic.spi;

import ch.qos.logback.classic.LoggerContext;
import java.io.Serializable;

// Referenced classes of package ch.qos.logback.classic.spi:
//            LoggerContextVO

public class LoggerRemoteView
    implements Serializable
{

    public LoggerRemoteView(String name, LoggerContext lc)
    {
        this.name = name;
        if(!$assertionsDisabled && lc.getLoggerContextRemoteView() == null)
        {
            throw new AssertionError();
        } else
        {
            loggerContextView = lc.getLoggerContextRemoteView();
            return;
        }
    }

    public LoggerContextVO getLoggerContextView()
    {
        return loggerContextView;
    }

    public String getName()
    {
        return name;
    }

    private static final long serialVersionUID = 0x45c7d6c89d9f4ae0L;
    final LoggerContextVO loggerContextView;
    final String name;
    static final boolean $assertionsDisabled = !ch/qos/logback/classic/spi/LoggerRemoteView.desiredAssertionStatus();

}
