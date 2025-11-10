// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NullLocalizable.java

package com.sun.istack.localization;

import java.util.Locale;
import java.util.ResourceBundle;

// Referenced classes of package com.sun.istack.localization:
//            Localizable

public final class NullLocalizable
    implements Localizable
{

    public NullLocalizable(String msg)
    {
        if(msg == null)
        {
            throw new IllegalArgumentException();
        } else
        {
            this.msg = msg;
            return;
        }
    }

    public String getKey()
    {
        return "\0";
    }

    public Object[] getArguments()
    {
        return (new Object[] {
            msg
        });
    }

    public String getResourceBundleName()
    {
        return "";
    }

    public ResourceBundle getResourceBundle(Locale locale)
    {
        return null;
    }

    private final String msg;
}
