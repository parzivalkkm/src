// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ResourceBundleWrapper.java

package org.jfree.chart.util;

import java.net.URL;
import java.net.URLClassLoader;
import java.util.*;

public class ResourceBundleWrapper
{

    private ResourceBundleWrapper()
    {
    }

    public static void removeCodeBase(URL codeBase, URLClassLoader urlClassLoader)
    {
        List urlsNoBase = new ArrayList();
        URL urls[] = urlClassLoader.getURLs();
        for(int i = 0; i < urls.length; i++)
            if(!urls[i].sameFile(codeBase))
                urlsNoBase.add(urls[i]);

        URL urlsNoBaseArray[] = (URL[])(URL[])urlsNoBase.toArray(new URL[0]);
        noCodeBaseClassLoader = URLClassLoader.newInstance(urlsNoBaseArray);
    }

    public static final ResourceBundle getBundle(String baseName)
    {
        if(noCodeBaseClassLoader != null)
            return ResourceBundle.getBundle(baseName, Locale.getDefault(), noCodeBaseClassLoader);
        else
            return ResourceBundle.getBundle(baseName);
    }

    public static final ResourceBundle getBundle(String baseName, Locale locale)
    {
        if(noCodeBaseClassLoader != null)
            return ResourceBundle.getBundle(baseName, locale, noCodeBaseClassLoader);
        else
            return ResourceBundle.getBundle(baseName, locale);
    }

    public static ResourceBundle getBundle(String baseName, Locale locale, ClassLoader loader)
    {
        return ResourceBundle.getBundle(baseName, locale, loader);
    }

    private static URLClassLoader noCodeBaseClassLoader;
}
