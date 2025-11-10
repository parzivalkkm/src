// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CollectionNode.java

package org.yaml.snakeyaml.nodes;

import java.util.List;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.error.Mark;

// Referenced classes of package org.yaml.snakeyaml.nodes:
//            Node, Tag

public abstract class CollectionNode extends Node
{

    public CollectionNode(Tag tag, Mark startMark, Mark endMark, org.yaml.snakeyaml.DumperOptions.FlowStyle flowStyle)
    {
        super(tag, startMark, endMark);
        setFlowStyle(flowStyle);
    }

    public abstract List getValue();

    public org.yaml.snakeyaml.DumperOptions.FlowStyle getFlowStyle()
    {
        return flowStyle;
    }

    public void setFlowStyle(org.yaml.snakeyaml.DumperOptions.FlowStyle flowStyle)
    {
        if(flowStyle == null)
        {
            throw new NullPointerException("Flow style must be provided.");
        } else
        {
            this.flowStyle = flowStyle;
            return;
        }
    }

    public void setEndMark(Mark endMark)
    {
        this.endMark = endMark;
    }

    private org.yaml.snakeyaml.DumperOptions.FlowStyle flowStyle;
}
