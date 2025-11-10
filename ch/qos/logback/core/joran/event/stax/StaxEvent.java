// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StaxEvent.java

package ch.qos.logback.core.joran.event.stax;

import javax.xml.stream.Location;

public class StaxEvent
{

    StaxEvent(String name, Location location)
    {
        this.name = name;
        this.location = location;
    }

    public String getName()
    {
        return name;
    }

    public Location getLocation()
    {
        return location;
    }

    final String name;
    final Location location;
}
