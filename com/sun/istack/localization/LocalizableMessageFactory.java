// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalizableMessageFactory.java

package com.sun.istack.localization;

import java.util.Locale;
import java.util.ResourceBundle;

// Referenced classes of package com.sun.istack.localization:
//            LocalizableMessage, Localizable

public class LocalizableMessageFactory
{
    public static interface ResourceBundleSupplier
    {

        public abstract ResourceBundle getResourceBundle(Locale locale);
    }


    /**
     * @deprecated Method LocalizableMessageFactory is deprecated
     */

    public LocalizableMessageFactory(String bundlename)
    {
        _bundlename = bundlename;
        _rbSupplier = null;
    }

    public LocalizableMessageFactory(String bundlename, ResourceBundleSupplier rbSupplier)
    {
        _bundlename = bundlename;
        _rbSupplier = rbSupplier;
    }

    public transient Localizable getMessage(String key, Object args[])
    {
        return new LocalizableMessage(_bundlename, _rbSupplier, key, args);
    }

    private final String _bundlename;
    private final ResourceBundleSupplier _rbSupplier;
}
