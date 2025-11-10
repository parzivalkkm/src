// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.i18n;

import java.net.URLClassLoader;
import java.util.Locale;

public class MissingEntryException extends RuntimeException
{

    public MissingEntryException(String s, String s1, String s2, Locale locale1, ClassLoader classloader)
    {
        super(s);
        resource = s1;
        key = s2;
        locale = locale1;
        loader = classloader;
    }

    public MissingEntryException(String s, Throwable throwable, String s1, String s2, Locale locale1, ClassLoader classloader)
    {
        super(s, throwable);
        resource = s1;
        key = s2;
        locale = locale1;
        loader = classloader;
    }

    public String getKey()
    {
        return key;
    }

    public String getResource()
    {
        return resource;
    }

    public ClassLoader getClassLoader()
    {
        return loader;
    }

    public Locale getLocale()
    {
        return locale;
    }

    public String getDebugMsg()
    {
        if(debugMsg == null)
        {
            debugMsg = "Can not find entry " + key + " in resource file " + resource + " for the locale " + locale + ".";
            if(loader instanceof URLClassLoader)
            {
                java.net.URL aurl[] = ((URLClassLoader)loader).getURLs();
                debugMsg += " The following entries in the classpath were searched: ";
                for(int i = 0; i != aurl.length; i++)
                    debugMsg += aurl[i] + " ";

            }
        }
        return debugMsg;
    }

    protected final String resource;
    protected final String key;
    protected final ClassLoader loader;
    protected final Locale locale;
    private String debugMsg;
}
