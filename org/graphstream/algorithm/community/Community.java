// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Community.java

package org.graphstream.algorithm.community;


public class Community
    implements Comparable
{

    public Community()
    {
        id = NEXT_COMMUNITY_ID;
        Integer integer = NEXT_COMMUNITY_ID;
        Integer integer1 = NEXT_COMMUNITY_ID = Integer.valueOf(NEXT_COMMUNITY_ID.intValue() + 1);
        Integer _tmp = integer;
    }

    public Integer id()
    {
        return id;
    }

    public String getId()
    {
        return id.toString();
    }

    public boolean equals(Community c)
    {
        return id == c.id();
    }

    public String toString()
    {
        return getId();
    }

    public int compareTo(Community o)
    {
        return id.compareTo(o.id());
    }

    public volatile int compareTo(Object x0)
    {
        return compareTo((Community)x0);
    }

    protected static Integer NEXT_COMMUNITY_ID = Integer.valueOf(0);
    protected Integer id;

}
