// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MDCInsertingServletFilter.java

package ch.qos.logback.classic.helpers;

import ch.qos.logback.classic.ClassicConstants;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import java.io.IOException;
import org.slf4j.MDC;

public class MDCInsertingServletFilter
    implements Filter
{

    public MDCInsertingServletFilter()
    {
    }

    public void destroy()
    {
    }

    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
        throws IOException, ServletException
    {
        insertIntoMDC(request);
        chain.doFilter(request, response);
        clearMDC();
        break MISSING_BLOCK_LABEL_29;
        Exception exception;
        exception;
        clearMDC();
        throw exception;
    }

    void insertIntoMDC(ServletRequest request)
    {
        MDC.put("req.remoteHost", request.getRemoteHost());
        if(request instanceof HttpServletRequest)
        {
            HttpServletRequest httpServletRequest = (HttpServletRequest)request;
            MDC.put("req.requestURI", httpServletRequest.getRequestURI());
            StringBuffer requestURL = httpServletRequest.getRequestURL();
            if(requestURL != null)
                MDC.put("req.requestURL", requestURL.toString());
            MDC.put("req.method", httpServletRequest.getMethod());
            MDC.put("req.queryString", httpServletRequest.getQueryString());
            MDC.put("req.userAgent", httpServletRequest.getHeader("User-Agent"));
            MDC.put("req.xForwardedFor", httpServletRequest.getHeader("X-Forwarded-For"));
        }
    }

    void clearMDC()
    {
        MDC.remove("req.remoteHost");
        MDC.remove("req.requestURI");
        MDC.remove("req.queryString");
        MDC.remove("req.requestURL");
        MDC.remove("req.method");
        MDC.remove("req.userAgent");
        MDC.remove("req.xForwardedFor");
    }

    public void init(FilterConfig filterconfig)
        throws ServletException
    {
    }
}
