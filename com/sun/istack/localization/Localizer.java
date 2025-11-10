// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Localizer.java

package com.sun.istack.localization;

import java.text.MessageFormat;
import java.util.*;

// Referenced classes of package com.sun.istack.localization:
//            Localizable

public class Localizer
{

    public Localizer()
    {
        this(Locale.getDefault());
    }

    public Localizer(Locale l)
    {
        _locale = l;
        _resourceBundles = new HashMap();
    }

    public Locale getLocale()
    {
        return _locale;
    }

    public String localize(Localizable l)
    {
        String key;
        String bundlename;
        key = l.getKey();
        if(key == "\0")
            return (String)l.getArguments()[0];
        bundlename = l.getResourceBundleName();
        ResourceBundle bundle;
        bundle = (ResourceBundle)_resourceBundles.get(bundlename);
        if(bundle == null)
        {
            bundle = l.getResourceBundle(_locale);
            if(bundle != null)
                _resourceBundles.put(bundlename, bundle);
        }
        if(bundle != null)
            break MISSING_BLOCK_LABEL_176;
        try
        {
            bundle = ResourceBundle.getBundle(bundlename, _locale);
        }
        catch(MissingResourceException e)
        {
            int i = bundlename.lastIndexOf('.');
            if(i != -1)
            {
                String alternateBundleName = bundlename.substring(i + 1);
                try
                {
                    bundle = ResourceBundle.getBundle(alternateBundleName, _locale);
                }
                catch(MissingResourceException e2)
                {
                    try
                    {
                        bundle = ResourceBundle.getBundle(bundlename, _locale, Thread.currentThread().getContextClassLoader());
                    }
                    catch(MissingResourceException e3)
                    {
                        return getDefaultMessage(l);
                    }
                }
            }
        }
        _resourceBundles.put(bundlename, bundle);
        if(bundle == null)
            return getDefaultMessage(l);
        try
        {
            if(key == null)
                key = "undefined";
            String msg;
            try
            {
                msg = bundle.getString(key);
            }
            catch(MissingResourceException e)
            {
                msg = bundle.getString("undefined");
            }
            Object args[] = l.getArguments();
            for(int i = 0; i < args.length; i++)
                if(args[i] instanceof Localizable)
                    args[i] = localize((Localizable)args[i]);

            String message = MessageFormat.format(msg, args);
            return message;
        }
        catch(MissingResourceException e)
        {
            return getDefaultMessage(l);
        }
    }

    private String getDefaultMessage(Localizable l)
    {
        String key = l.getKey();
        Object args[] = l.getArguments();
        StringBuilder sb = new StringBuilder();
        sb.append("[failed to localize] ");
        sb.append(key);
        if(args != null)
        {
            sb.append('(');
            for(int i = 0; i < args.length; i++)
            {
                if(i != 0)
                    sb.append(", ");
                sb.append(String.valueOf(args[i]));
            }

            sb.append(')');
        }
        return sb.toString();
    }

    private final Locale _locale;
    private final HashMap _resourceBundles;
}
