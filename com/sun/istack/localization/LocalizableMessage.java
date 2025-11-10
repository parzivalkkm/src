// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalizableMessage.java

package com.sun.istack.localization;

import java.util.*;

// Referenced classes of package com.sun.istack.localization:
//            Localizable, LocalizableMessageFactory

public final class LocalizableMessage
    implements Localizable
{

    /**
     * @deprecated Method LocalizableMessage is deprecated
     */

    public transient LocalizableMessage(String bundlename, String key, Object args[])
    {
        this(bundlename, null, key, args);
    }

    public transient LocalizableMessage(String bundlename, LocalizableMessageFactory.ResourceBundleSupplier rbSupplier, String key, Object args[])
    {
        _bundlename = bundlename;
        _rbSupplier = rbSupplier;
        _key = key;
        if(args == null)
            args = new Object[0];
        _args = args;
    }

    public String getKey()
    {
        return _key;
    }

    public Object[] getArguments()
    {
        return Arrays.copyOf(_args, _args.length);
    }

    public String getResourceBundleName()
    {
        return _bundlename;
    }

    public ResourceBundle getResourceBundle(Locale locale)
    {
        if(_rbSupplier == null)
            return null;
        else
            return _rbSupplier.getResourceBundle(locale);
    }

    private final String _bundlename;
    private final LocalizableMessageFactory.ResourceBundleSupplier _rbSupplier;
    private final String _key;
    private final Object _args[];
}
