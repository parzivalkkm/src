// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SequenceNode.java

package org.yaml.snakeyaml.nodes;

import java.util.Iterator;
import java.util.List;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.error.Mark;

// Referenced classes of package org.yaml.snakeyaml.nodes:
//            CollectionNode, Node, Tag, NodeId

public class SequenceNode extends CollectionNode
{

    public SequenceNode(Tag tag, boolean resolved, List value, Mark startMark, Mark endMark, org.yaml.snakeyaml.DumperOptions.FlowStyle flowStyle)
    {
        super(tag, startMark, endMark, flowStyle);
        if(value == null)
        {
            throw new NullPointerException("value in a Node is required.");
        } else
        {
            this.value = value;
            this.resolved = resolved;
            return;
        }
    }

    public SequenceNode(Tag tag, List value, org.yaml.snakeyaml.DumperOptions.FlowStyle flowStyle)
    {
        this(tag, true, value, null, null, flowStyle);
    }

    public NodeId getNodeId()
    {
        return NodeId.sequence;
    }

    public List getValue()
    {
        return value;
    }

    public void setListType(Class listType)
    {
        Node node;
        for(Iterator iterator = value.iterator(); iterator.hasNext(); node.setType(listType))
            node = (Node)iterator.next();

    }

    public String toString()
    {
        return (new StringBuilder()).append("<").append(getClass().getName()).append(" (tag=").append(getTag()).append(", value=").append(getValue()).append(")>").toString();
    }

    private final List value;
}
