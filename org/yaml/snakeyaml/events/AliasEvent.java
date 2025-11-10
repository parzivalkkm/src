// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AliasEvent.java

package org.yaml.snakeyaml.events;

import org.yaml.snakeyaml.error.Mark;

// Referenced classes of package org.yaml.snakeyaml.events:
//            NodeEvent, Event

public final class AliasEvent extends NodeEvent
{

    public AliasEvent(String anchor, Mark startMark, Mark endMark)
    {
        super(anchor, startMark, endMark);
        if(anchor == null)
            throw new NullPointerException("anchor is not specified for alias");
        else
            return;
    }

    public Event.ID getEventId()
    {
        return Event.ID.Alias;
    }
}
