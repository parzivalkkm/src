// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StreamStartEvent.java

package org.yaml.snakeyaml.events;

import org.yaml.snakeyaml.error.Mark;

// Referenced classes of package org.yaml.snakeyaml.events:
//            Event

public final class StreamStartEvent extends Event
{

    public StreamStartEvent(Mark startMark, Mark endMark)
    {
        super(startMark, endMark);
    }

    public Event.ID getEventId()
    {
        return Event.ID.StreamStart;
    }
}
