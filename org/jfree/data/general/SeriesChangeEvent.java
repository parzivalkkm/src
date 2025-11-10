// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SeriesChangeEvent.java

package org.jfree.data.general;

import java.io.Serializable;
import java.util.EventObject;

public class SeriesChangeEvent extends EventObject
    implements Serializable
{

    public SeriesChangeEvent(Object source)
    {
        super(source);
    }

    private static final long serialVersionUID = 0x161e8cc2847d665cL;
}
