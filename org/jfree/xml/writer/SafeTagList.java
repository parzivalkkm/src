// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SafeTagList.java

package org.jfree.xml.writer;

import java.util.HashMap;

public class SafeTagList
{
    private static class SafeDescription
    {

        public boolean isOpen()
        {
            return open;
        }

        public boolean isClose()
        {
            return close;
        }

        private boolean open;
        private boolean close;

        public SafeDescription(boolean open, boolean close)
        {
            this.open = open;
            this.close = close;
        }
    }


    public SafeTagList()
    {
        safeTags = new HashMap();
    }

    public void add(String tag)
    {
        safeTags.put(tag, new SafeDescription(true, true));
    }

    public void add(String tag, boolean open, boolean closed)
    {
        safeTags.put(tag, new SafeDescription(open, closed));
    }

    public boolean isSafeForOpen(String tag)
    {
        SafeDescription sd = (SafeDescription)safeTags.get(tag);
        if(sd == null)
            return false;
        else
            return sd.isOpen();
    }

    public boolean isSafeForClose(String tag)
    {
        SafeDescription sd = (SafeDescription)safeTags.get(tag);
        if(sd == null)
            return false;
        else
            return sd.isClose();
    }

    private HashMap safeTags;
}
