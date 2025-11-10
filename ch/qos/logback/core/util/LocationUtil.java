// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocationUtil.java

package ch.qos.logback.core.util;

import java.io.FileNotFoundException;
import java.net.MalformedURLException;
import java.net.URL;

// Referenced classes of package ch.qos.logback.core.util:
//            Loader

public class LocationUtil
{

    public LocationUtil()
    {
    }

    public static URL urlForResource(String location)
        throws MalformedURLException, FileNotFoundException
    {
        if(location == null)
            throw new NullPointerException("location is required");
        URL url = null;
        if(!location.matches("^\\p{Alpha}[\\p{Alnum}+.-]*:.*$"))
            url = Loader.getResourceBySelfClassLoader(location);
        else
        if(location.startsWith("classpath:"))
        {
            String path = location.substring("classpath:".length());
            if(path.startsWith("/"))
                path = path.substring(1);
            if(path.length() == 0)
                throw new MalformedURLException("path is required");
            url = Loader.getResourceBySelfClassLoader(path);
        } else
        {
            url = new URL(location);
        }
        if(url == null)
            throw new FileNotFoundException(location);
        else
            return url;
    }

    public static final String SCHEME_PATTERN = "^\\p{Alpha}[\\p{Alnum}+.-]*:.*$";
    public static final String CLASSPATH_SCHEME = "classpath:";
}
