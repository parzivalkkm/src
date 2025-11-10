// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.i18n;

import java.io.UnsupportedEncodingException;
import java.util.Locale;
import java.util.TimeZone;

// Referenced classes of package org.bouncycastle.i18n:
//            MessageBundle, MissingEntryException

public class ErrorBundle extends MessageBundle
{

    public ErrorBundle(String s, String s1)
        throws NullPointerException
    {
        super(s, s1);
    }

    public ErrorBundle(String s, String s1, String s2)
        throws NullPointerException, UnsupportedEncodingException
    {
        super(s, s1, s2);
    }

    public ErrorBundle(String s, String s1, Object aobj[])
        throws NullPointerException
    {
        super(s, s1, aobj);
    }

    public ErrorBundle(String s, String s1, String s2, Object aobj[])
        throws NullPointerException, UnsupportedEncodingException
    {
        super(s, s1, s2, aobj);
    }

    public String getSummary(Locale locale, TimeZone timezone)
        throws MissingEntryException
    {
        return getEntry("summary", locale, timezone);
    }

    public String getSummary(Locale locale)
        throws MissingEntryException
    {
        return getEntry("summary", locale, TimeZone.getDefault());
    }

    public String getDetail(Locale locale, TimeZone timezone)
        throws MissingEntryException
    {
        return getEntry("details", locale, timezone);
    }

    public String getDetail(Locale locale)
        throws MissingEntryException
    {
        return getEntry("details", locale, TimeZone.getDefault());
    }

    public static final String SUMMARY_ENTRY = "summary";
    public static final String DETAIL_ENTRY = "details";
}
