// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultThrowableRenderer.java

package ch.qos.logback.classic.html;

import ch.qos.logback.classic.spi.*;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.helpers.Transform;
import ch.qos.logback.core.html.IThrowableRenderer;

public class DefaultThrowableRenderer
    implements IThrowableRenderer
{

    public DefaultThrowableRenderer()
    {
    }

    public void render(StringBuilder sbuf, ILoggingEvent event)
    {
        IThrowableProxy tp = event.getThrowableProxy();
        sbuf.append("<tr><td class=\"Exception\" colspan=\"6\">");
        for(; tp != null; tp = tp.getCause())
            render(sbuf, tp);

        sbuf.append("</td></tr>");
    }

    void render(StringBuilder sbuf, IThrowableProxy tp)
    {
        printFirstLine(sbuf, tp);
        int commonFrames = tp.getCommonFrames();
        StackTraceElementProxy stepArray[] = tp.getStackTraceElementProxyArray();
        for(int i = 0; i < stepArray.length - commonFrames; i++)
        {
            StackTraceElementProxy step = stepArray[i];
            sbuf.append("<br />&nbsp;&nbsp;&nbsp;&nbsp;");
            sbuf.append(Transform.escapeTags(step.toString()));
            sbuf.append(CoreConstants.LINE_SEPARATOR);
        }

        if(commonFrames > 0)
        {
            sbuf.append("<br />&nbsp;&nbsp;&nbsp;&nbsp;");
            sbuf.append("\t... ").append(commonFrames).append(" common frames omitted").append(CoreConstants.LINE_SEPARATOR);
        }
    }

    public void printFirstLine(StringBuilder sb, IThrowableProxy tp)
    {
        int commonFrames = tp.getCommonFrames();
        if(commonFrames > 0)
            sb.append("<br />").append("Caused by: ");
        sb.append(tp.getClassName()).append(": ").append(Transform.escapeTags(tp.getMessage()));
        sb.append(CoreConstants.LINE_SEPARATOR);
    }

    public volatile void render(StringBuilder stringbuilder, Object obj)
    {
        render(stringbuilder, (ILoggingEvent)obj);
    }

    static final String TRACE_PREFIX = "<br />&nbsp;&nbsp;&nbsp;&nbsp;";
}
