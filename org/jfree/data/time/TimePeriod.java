// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TimePeriod.java

package org.jfree.data.time;

import java.util.Date;

public interface TimePeriod
    extends Comparable
{

    public abstract Date getStart();

    public abstract Date getEnd();
}
