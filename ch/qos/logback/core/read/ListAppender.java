// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ListAppender.java

package ch.qos.logback.core.read;

import ch.qos.logback.core.AppenderBase;
import java.util.ArrayList;
import java.util.List;

public class ListAppender extends AppenderBase
{

    public ListAppender()
    {
        list = new ArrayList();
    }

    protected void append(Object e)
    {
        list.add(e);
    }

    public List list;
}
