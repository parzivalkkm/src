// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContentTypeUtil.java

package ch.qos.logback.core.util;


public class ContentTypeUtil
{

    public ContentTypeUtil()
    {
    }

    public static boolean isTextual(String contextType)
    {
        if(contextType == null)
            return false;
        else
            return contextType.startsWith("text");
    }

    public static String getSubType(String contextType)
    {
        if(contextType == null)
            return null;
        int index = contextType.indexOf('/');
        if(index == -1)
            return null;
        int subTypeStartIndex = index + 1;
        if(subTypeStartIndex < contextType.length())
            return contextType.substring(subTypeStartIndex);
        else
            return null;
    }
}
