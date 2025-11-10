// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CollectionStartEvent.java

package org.yaml.snakeyaml.events;

import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.error.Mark;

// Referenced classes of package org.yaml.snakeyaml.events:
//            NodeEvent

public abstract class CollectionStartEvent extends NodeEvent
{

    public CollectionStartEvent(String anchor, String tag, boolean implicit, Mark startMark, Mark endMark, org.yaml.snakeyaml.DumperOptions.FlowStyle flowStyle)
    {
        super(anchor, startMark, endMark);
        this.tag = tag;
        this.implicit = implicit;
        if(flowStyle == null)
        {
            throw new NullPointerException("Flow style must be provided.");
        } else
        {
            this.flowStyle = flowStyle;
            return;
        }
    }

    public String getTag()
    {
        return tag;
    }

    public boolean getImplicit()
    {
        return implicit;
    }

    public org.yaml.snakeyaml.DumperOptions.FlowStyle getFlowStyle()
    {
        return flowStyle;
    }

    protected String getArguments()
    {
        return (new StringBuilder()).append(super.getArguments()).append(", tag=").append(tag).append(", implicit=").append(implicit).toString();
    }

    public boolean isFlow()
    {
        return org.yaml.snakeyaml.DumperOptions.FlowStyle.FLOW == flowStyle;
    }

    private final String tag;
    private final boolean implicit;
    private final org.yaml.snakeyaml.DumperOptions.FlowStyle flowStyle;
}
