// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AlmostAsIsEscapeUtil.java

package ch.qos.logback.core.pattern.util;

import ch.qos.logback.core.CoreConstants;

// Referenced classes of package ch.qos.logback.core.pattern.util:
//            RestrictedEscapeUtil

public class AlmostAsIsEscapeUtil extends RestrictedEscapeUtil
{

    public AlmostAsIsEscapeUtil()
    {
    }

    public void escape(String escapeChars, StringBuffer buf, char next, int pointer)
    {
        super.escape("%)", buf, next, pointer);
    }
}
