// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MappingNode.java

package org.yaml.snakeyaml.nodes;

import java.util.Iterator;
import java.util.List;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.error.Mark;

// Referenced classes of package org.yaml.snakeyaml.nodes:
//            CollectionNode, NodeTuple, Tag, NodeId, 
//            Node

public class MappingNode extends CollectionNode
{

    public MappingNode(Tag tag, boolean resolved, List value, Mark startMark, Mark endMark, org.yaml.snakeyaml.DumperOptions.FlowStyle flowStyle)
    {
        super(tag, startMark, endMark, flowStyle);
        merged = false;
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

    public MappingNode(Tag tag, List value, org.yaml.snakeyaml.DumperOptions.FlowStyle flowStyle)
    {
        this(tag, true, value, null, null, flowStyle);
    }

    public NodeId getNodeId()
    {
        return NodeId.mapping;
    }

    public List getValue()
    {
        return value;
    }

    public void setValue(List mergedValue)
    {
        value = mergedValue;
    }

    public void setOnlyKeyType(Class keyType)
    {
        NodeTuple nodes;
        for(Iterator iterator = value.iterator(); iterator.hasNext(); nodes.getKeyNode().setType(keyType))
            nodes = (NodeTuple)iterator.next();

    }

    public void setTypes(Class keyType, Class valueType)
    {
        NodeTuple nodes;
        for(Iterator iterator = value.iterator(); iterator.hasNext(); nodes.getKeyNode().setType(keyType))
        {
            nodes = (NodeTuple)iterator.next();
            nodes.getValueNode().setType(valueType);
        }

    }

    public String toString()
    {
        StringBuilder buf = new StringBuilder();
        for(Iterator iterator = getValue().iterator(); iterator.hasNext(); buf.append(" }"))
        {
            NodeTuple node = (NodeTuple)iterator.next();
            buf.append("{ key=");
            buf.append(node.getKeyNode());
            buf.append("; value=");
            if(node.getValueNode() instanceof CollectionNode)
                buf.append(System.identityHashCode(node.getValueNode()));
            else
                buf.append(node);
        }

        String values = buf.toString();
        return (new StringBuilder()).append("<").append(getClass().getName()).append(" (tag=").append(getTag()).append(", values=").append(values).append(")>").toString();
    }

    public void setMerged(boolean merged)
    {
        this.merged = merged;
    }

    public boolean isMerged()
    {
        return merged;
    }

    private List value;
    private boolean merged;
}
