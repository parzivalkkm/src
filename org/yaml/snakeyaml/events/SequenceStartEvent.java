// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SequenceStartEvent.java

package org.yaml.snakeyaml.events;

import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.error.Mark;

// Referenced classes of package org.yaml.snakeyaml.events:
//            CollectionStartEvent, Event

public final class SequenceStartEvent extends CollectionStartEvent
{

    public SequenceStartEvent(String anchor, String tag, boolean implicit, Mark startMark, Mark endMark, org.yaml.snakeyaml.DumperOptions.FlowStyle flowStyle)
    {
        super(anchor, tag, implicit, startMark, endMark, flowStyle);
    }

    public Event.ID getEventId()
    {
        return Event.ID.SequenceStart;
    }
}
