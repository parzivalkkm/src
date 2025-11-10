// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NPEAppender.java

package ch.qos.logback.core.testUtil;

import ch.qos.logback.core.AppenderBase;

public class NPEAppender extends AppenderBase
{

    public NPEAppender()
    {
    }

    protected void append(Object eventObject)
    {
        throw new NullPointerException();
    }
}
