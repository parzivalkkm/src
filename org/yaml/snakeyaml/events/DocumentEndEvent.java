// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DocumentEndEvent.java

package org.yaml.snakeyaml.events;

import org.yaml.snakeyaml.error.Mark;

// Referenced classes of package org.yaml.snakeyaml.events:
//            Event

public final class DocumentEndEvent extends Event
{

    public DocumentEndEvent(Mark startMark, Mark endMark, boolean explicit)
    {
        super(startMark, endMark);
        this.explicit = explicit;
    }

    public boolean getExplicit()
    {
        return explicit;
    }

    public Event.ID getEventId()
    {
        return Event.ID.DocumentEnd;
    }

    private final boolean explicit;
}
