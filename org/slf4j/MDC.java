// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MDC.java

package org.slf4j;

import java.io.Closeable;
import java.util.Deque;
import java.util.Map;
import org.slf4j.helpers.NOPMDCAdapter;
import org.slf4j.helpers.Util;
import org.slf4j.spi.MDCAdapter;
import org.slf4j.spi.SLF4JServiceProvider;

// Referenced classes of package org.slf4j:
//            LoggerFactory

public class MDC
{
    public static class MDCCloseable
        implements Closeable
    {

        public void close()
        {
            MDC.remove(key);
        }

        private final String key;

        private MDCCloseable(String key)
        {
            this.key = key;
        }

    }


    private MDC()
    {
    }

    public static void put(String key, String val)
        throws IllegalArgumentException
    {
        if(key == null)
            throw new IllegalArgumentException("key parameter cannot be null");
        if(mdcAdapter == null)
        {
            throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
        } else
        {
            mdcAdapter.put(key, val);
            return;
        }
    }

    public static MDCCloseable putCloseable(String key, String val)
        throws IllegalArgumentException
    {
        put(key, val);
        return new MDCCloseable(key);
    }

    public static String get(String key)
        throws IllegalArgumentException
    {
        if(key == null)
            throw new IllegalArgumentException("key parameter cannot be null");
        if(mdcAdapter == null)
            throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
        else
            return mdcAdapter.get(key);
    }

    public static void remove(String key)
        throws IllegalArgumentException
    {
        if(key == null)
            throw new IllegalArgumentException("key parameter cannot be null");
        if(mdcAdapter == null)
        {
            throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
        } else
        {
            mdcAdapter.remove(key);
            return;
        }
    }

    public static void clear()
    {
        if(mdcAdapter == null)
        {
            throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
        } else
        {
            mdcAdapter.clear();
            return;
        }
    }

    public static Map getCopyOfContextMap()
    {
        if(mdcAdapter == null)
            throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
        else
            return mdcAdapter.getCopyOfContextMap();
    }

    public static void setContextMap(Map contextMap)
    {
        if(mdcAdapter == null)
        {
            throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
        } else
        {
            mdcAdapter.setContextMap(contextMap);
            return;
        }
    }

    public static MDCAdapter getMDCAdapter()
    {
        return mdcAdapter;
    }

    public static void pushByKey(String key, String value)
    {
        if(mdcAdapter == null)
        {
            throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
        } else
        {
            mdcAdapter.pushByKey(key, value);
            return;
        }
    }

    public static String popByKey(String key)
    {
        if(mdcAdapter == null)
            throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
        else
            return mdcAdapter.popByKey(key);
    }

    public Deque getCopyOfDequeByKey(String key)
    {
        if(mdcAdapter == null)
            throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
        else
            return mdcAdapter.getCopyOfDequeByKey(key);
    }

    static final String NULL_MDCA_URL = "http://www.slf4j.org/codes.html#null_MDCA";
    private static final String MDC_APAPTER_CANNOT_BE_NULL_MESSAGE = "MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA";
    static final String NO_STATIC_MDC_BINDER_URL = "http://www.slf4j.org/codes.html#no_static_mdc_binder";
    static MDCAdapter mdcAdapter;

    static 
    {
        SLF4JServiceProvider provider = LoggerFactory.getProvider();
        if(provider != null)
        {
            mdcAdapter = provider.getMDCAdapter();
        } else
        {
            Util.report("Failed to find provider.");
            Util.report("Defaulting to no-operation MDCAdapter implementation.");
            mdcAdapter = new NOPMDCAdapter();
        }
    }
}
