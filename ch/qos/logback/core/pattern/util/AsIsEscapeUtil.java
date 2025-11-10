// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AsIsEscapeUtil.java

package ch.qos.logback.core.pattern.util;


// Referenced classes of package ch.qos.logback.core.pattern.util:
//            IEscapeUtil

public class AsIsEscapeUtil
    implements IEscapeUtil
{

    public AsIsEscapeUtil()
    {
    }

    public void escape(String escapeChars, StringBuffer buf, char next, int pointer)
    {
        buf.append("\\");
        buf.append(next);
    }
}
