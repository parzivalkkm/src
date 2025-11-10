// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LoggerContextFilter.java

package ch.qos.logback.classic.selector.servlet;

import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.classic.selector.ContextJNDISelector;
import ch.qos.logback.classic.selector.ContextSelector;
import ch.qos.logback.classic.util.ContextSelectorStaticBinder;
import jakarta.servlet.*;
import java.io.IOException;
import org.slf4j.LoggerFactory;

public class LoggerContextFilter
    implements Filter
{

    public LoggerContextFilter()
    {
    }

    public void destroy()
    {
    }

    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
        throws IOException, ServletException
    {
        ContextJNDISelector sel;
        LoggerContext lc = (LoggerContext)LoggerFactory.getILoggerFactory();
        ContextSelector selector = ContextSelectorStaticBinder.getSingleton().getContextSelector();
        sel = null;
        if(selector instanceof ContextJNDISelector)
        {
            sel = (ContextJNDISelector)selector;
            sel.setLocalContext(lc);
        }
        chain.doFilter(request, response);
        if(sel != null)
            sel.removeLocalContext();
        break MISSING_BLOCK_LABEL_77;
        Exception exception;
        exception;
        if(sel != null)
            sel.removeLocalContext();
        throw exception;
    }

    public void init(FilterConfig filterconfig)
        throws ServletException
    {
    }
}
