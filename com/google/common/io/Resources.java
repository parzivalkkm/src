// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Resources.java

package com.google.common.io;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;
import java.io.*;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.List;

// Referenced classes of package com.google.common.io:
//            ByteSource, CharSource, LineProcessor

public final class Resources
{
    private static final class UrlByteSource extends ByteSource
    {

        public InputStream openStream()
            throws IOException
        {
            return url.openStream();
        }

        public String toString()
        {
            return (new StringBuilder()).append("Resources.asByteSource(").append(url).append(")").toString();
        }

        private final URL url;

        private UrlByteSource(URL url)
        {
            this.url = (URL)Preconditions.checkNotNull(url);
        }

    }


    private Resources()
    {
    }

    public static ByteSource asByteSource(URL url)
    {
        return new UrlByteSource(url);
    }

    public static CharSource asCharSource(URL url, Charset charset)
    {
        return asByteSource(url).asCharSource(charset);
    }

    public static byte[] toByteArray(URL url)
        throws IOException
    {
        return asByteSource(url).read();
    }

    public static String toString(URL url, Charset charset)
        throws IOException
    {
        return asCharSource(url, charset).read();
    }

    public static Object readLines(URL url, Charset charset, LineProcessor callback)
        throws IOException
    {
        return asCharSource(url, charset).readLines(callback);
    }

    public static List readLines(URL url, Charset charset)
        throws IOException
    {
        return (List)readLines(url, charset, new LineProcessor() {

            public boolean processLine(String line)
            {
                result.add(line);
                return true;
            }

            public List getResult()
            {
                return result;
            }

            public volatile Object getResult()
            {
                return getResult();
            }

            final List result = Lists.newArrayList();

        }
);
    }

    public static void copy(URL from, OutputStream to)
        throws IOException
    {
        asByteSource(from).copyTo(to);
    }

    public static URL getResource(String resourceName)
    {
        ClassLoader loader = (ClassLoader)MoreObjects.firstNonNull(Thread.currentThread().getContextClassLoader(), com/google/common/io/Resources.getClassLoader());
        URL url = loader.getResource(resourceName);
        Preconditions.checkArgument(url != null, "resource %s not found.", resourceName);
        return url;
    }

    public static URL getResource(Class contextClass, String resourceName)
    {
        URL url = contextClass.getResource(resourceName);
        Preconditions.checkArgument(url != null, "resource %s relative to %s not found.", resourceName, contextClass.getName());
        return url;
    }
}
