// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NodeTuple.java

package org.yaml.snakeyaml.nodes;


// Referenced classes of package org.yaml.snakeyaml.nodes:
//            Node

public final class NodeTuple
{

    public NodeTuple(Node keyNode, Node valueNode)
    {
        if(keyNode == null || valueNode == null)
        {
            throw new NullPointerException("Nodes must be provided.");
        } else
        {
            this.keyNode = keyNode;
            this.valueNode = valueNode;
            return;
        }
    }

    public Node getKeyNode()
    {
        return keyNode;
    }

    public Node getValueNode()
    {
        return valueNode;
    }

    public String toString()
    {
        return (new StringBuilder()).append("<NodeTuple keyNode=").append(keyNode).append("; valueNode=").append(valueNode).append(">").toString();
    }

    private final Node keyNode;
    private final Node valueNode;
}
