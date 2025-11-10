// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NodeEvent.java

package org.yaml.snakeyaml.events;

import org.yaml.snakeyaml.error.Mark;

// Referenced classes of package org.yaml.snakeyaml.events:
//            Event

public abstract class NodeEvent extends Event
{

    public NodeEvent(String anchor, Mark startMark, Mark endMark)
    {
        super(startMark, endMark);
        this.anchor = anchor;
    }

    public String getAnchor()
    {
        return anchor;
    }

    protected String getArguments()
    {
        return (new StringBuilder()).append("anchor=").append(anchor).toString();
    }

    private final String anchor;
}
