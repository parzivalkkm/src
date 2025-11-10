// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractResourceBundle.java

package com.sun.xml.fastinfoset;

import java.text.MessageFormat;
import java.util.*;

public abstract class AbstractResourceBundle extends ResourceBundle
{

    public AbstractResourceBundle()
    {
    }

    public String getString(String key, Object args[])
    {
        String pattern = getBundle().getString(key);
        return MessageFormat.format(pattern, args);
    }

    public static Locale parseLocale(String localeString)
    {
        Locale locale = null;
        if(localeString == null)
            locale = Locale.getDefault();
        else
            try
            {
                String args[] = localeString.split("_");
                if(args.length == 1)
                    locale = new Locale(args[0]);
                else
                if(args.length == 2)
                    locale = new Locale(args[0], args[1]);
                else
                if(args.length == 3)
                    locale = new Locale(args[0], args[1], args[2]);
            }
            catch(Throwable t)
            {
                locale = Locale.getDefault();
            }
        return locale;
    }

    public abstract ResourceBundle getBundle();

    protected Object handleGetObject(String key)
    {
        return getBundle().getObject(key);
    }

    public final Enumeration getKeys()
    {
        return getBundle().getKeys();
    }

    public static final String LOCALE = "com.sun.xml.fastinfoset.locale";
}
