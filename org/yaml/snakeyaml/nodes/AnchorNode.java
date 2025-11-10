// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnchorNode.java

package org.yaml.snakeyaml.nodes;


// Referenced classes of package org.yaml.snakeyaml.nodes:
//            Node, NodeId

public class AnchorNode extends Node
{

    public AnchorNode(Node realNode)
    {
        super(realNode.getTag(), realNode.getStartMark(), realNode.getEndMark());
        this.realNode = realNode;
    }

    public NodeId getNodeId()
    {
        return NodeId.anchor;
    }

    public Node getRealNode()
    {
        return realNode;
    }

    private final Node realNode;
}
