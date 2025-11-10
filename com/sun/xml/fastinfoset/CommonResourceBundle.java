// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CommonResourceBundle.java

package com.sun.xml.fastinfoset;

import java.util.Locale;
import java.util.ResourceBundle;

// Referenced classes of package com.sun.xml.fastinfoset:
//            AbstractResourceBundle

public class CommonResourceBundle extends AbstractResourceBundle
{

    protected CommonResourceBundle()
    {
        bundle = null;
        bundle = ResourceBundle.getBundle("com.sun.xml.fastinfoset.resources.ResourceBundle");
    }

    protected CommonResourceBundle(Locale locale)
    {
        bundle = null;
        bundle = ResourceBundle.getBundle("com.sun.xml.fastinfoset.resources.ResourceBundle", locale);
    }

    public static CommonResourceBundle getInstance()
    {
        if(instance == null)
            synchronized(com/sun/xml/fastinfoset/CommonResourceBundle)
            {
                instance = new CommonResourceBundle();
                locale = parseLocale(null);
            }
        return instance;
    }

    public static CommonResourceBundle getInstance(Locale locale)
    {
        if(instance == null)
            synchronized(com/sun/xml/fastinfoset/CommonResourceBundle)
            {
                instance = new CommonResourceBundle(locale);
            }
        else
            synchronized(com/sun/xml/fastinfoset/CommonResourceBundle)
            {
                if(locale != locale)
                    instance = new CommonResourceBundle(locale);
            }
        return instance;
    }

    public ResourceBundle getBundle()
    {
        return bundle;
    }

    public ResourceBundle getBundle(Locale locale)
    {
        return ResourceBundle.getBundle("com.sun.xml.fastinfoset.resources.ResourceBundle", locale);
    }

    public static final String BASE_NAME = "com.sun.xml.fastinfoset.resources.ResourceBundle";
    private static volatile CommonResourceBundle instance = null;
    private static Locale locale = null;
    private ResourceBundle bundle;

}
