// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IOExceptionList.java

package org.apache.commons.io;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

public class IOExceptionList extends IOException
{

    public IOExceptionList(List causeList)
    {
        super(String.format("%,d exceptions: %s", new Object[] {
            Integer.valueOf(causeList != null ? causeList.size() : 0), causeList
        }), causeList != null ? (Throwable)causeList.get(0) : null);
        this.causeList = causeList != null ? causeList : Collections.emptyList();
    }

    public List getCauseList()
    {
        return causeList;
    }

    public Throwable getCause(int index)
    {
        return (Throwable)causeList.get(index);
    }

    public Throwable getCause(int index, Class clazz)
    {
        return (Throwable)causeList.get(index);
    }

    public List getCauseList(Class clazz)
    {
        return causeList;
    }

    private static final long serialVersionUID = 1L;
    private final List causeList;
}
