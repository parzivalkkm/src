// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DummyLocalizable.java

package org.apache.commons.math3.exception.util;

import java.util.Locale;

// Referenced classes of package org.apache.commons.math3.exception.util:
//            Localizable

public class DummyLocalizable
    implements Localizable
{

    public DummyLocalizable(String source)
    {
        this.source = source;
    }

    public String getSourceString()
    {
        return source;
    }

    public String getLocalizedString(Locale locale)
    {
        return source;
    }

    public String toString()
    {
        return source;
    }

    private static final long serialVersionUID = 0x7ab9a053a77cdca3L;
    private final String source;
}
