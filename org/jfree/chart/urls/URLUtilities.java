// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   URLUtilities.java

package org.jfree.chart.urls;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URLEncoder;

public class URLUtilities
{

    public URLUtilities()
    {
    }

    public static String encode(String s, String encoding)
    {
        Class c = java.net.URLEncoder.class;
        String result = null;
        try
        {
            Method m = c.getDeclaredMethod("encode", STRING_ARGS_2);
            try
            {
                result = (String)m.invoke(null, new Object[] {
                    s, encoding
                });
            }
            catch(InvocationTargetException e)
            {
                e.printStackTrace();
            }
            catch(IllegalAccessException e)
            {
                e.printStackTrace();
            }
        }
        catch(NoSuchMethodException e)
        {
            result = URLEncoder.encode(s);
        }
        return result;
    }

    private static final Class STRING_ARGS_2[];

    static 
    {
        STRING_ARGS_2 = (new Class[] {
            java.lang.String.class, java.lang.String.class
        });
    }
}
