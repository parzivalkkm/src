// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DocumentStartEvent.java

package org.yaml.snakeyaml.events;

import java.util.Map;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.error.Mark;

// Referenced classes of package org.yaml.snakeyaml.events:
//            Event

public final class DocumentStartEvent extends Event
{

    public DocumentStartEvent(Mark startMark, Mark endMark, boolean explicit, org.yaml.snakeyaml.DumperOptions.Version version, Map tags)
    {
        super(startMark, endMark);
        this.explicit = explicit;
        this.version = version;
        this.tags = tags;
    }

    public boolean getExplicit()
    {
        return explicit;
    }

    public org.yaml.snakeyaml.DumperOptions.Version getVersion()
    {
        return version;
    }

    public Map getTags()
    {
        return tags;
    }

    public Event.ID getEventId()
    {
        return Event.ID.DocumentStart;
    }

    private final boolean explicit;
    private final org.yaml.snakeyaml.DumperOptions.Version version;
    private final Map tags;
}
