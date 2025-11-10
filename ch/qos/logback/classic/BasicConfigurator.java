// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BasicConfigurator.java

package ch.qos.logback.classic;

import ch.qos.logback.classic.layout.TTLLLayout;
import ch.qos.logback.classic.spi.Configurator;
import ch.qos.logback.core.ConsoleAppender;
import ch.qos.logback.core.encoder.LayoutWrappingEncoder;
import ch.qos.logback.core.spi.ContextAwareBase;

// Referenced classes of package ch.qos.logback.classic:
//            Logger, LoggerContext

public class BasicConfigurator extends ContextAwareBase
    implements Configurator
{

    public BasicConfigurator()
    {
    }

    public ch.qos.logback.classic.spi.Configurator.ExecutionStatus configure(LoggerContext loggerContext)
    {
        addInfo("Setting up default configuration.");
        ConsoleAppender ca = new ConsoleAppender();
        ca.setContext(context);
        ca.setName("console");
        LayoutWrappingEncoder encoder = new LayoutWrappingEncoder();
        encoder.setContext(context);
        TTLLLayout layout = new TTLLLayout();
        layout.setContext(context);
        layout.start();
        encoder.setLayout(layout);
        ca.setEncoder(encoder);
        ca.start();
        Logger rootLogger = loggerContext.getLogger("ROOT");
        rootLogger.addAppender(ca);
        return ch.qos.logback.classic.spi.Configurator.ExecutionStatus.NEUTRAL;
    }
}
