// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NodeId.java

package org.yaml.snakeyaml.nodes;


public final class NodeId extends Enum
{

    public static NodeId[] values()
    {
        return (NodeId[])$VALUES.clone();
    }

    public static NodeId valueOf(String name)
    {
        return (NodeId)Enum.valueOf(org/yaml/snakeyaml/nodes/NodeId, name);
    }

    private NodeId(String s, int i)
    {
        super(s, i);
    }

    public static final NodeId scalar;
    public static final NodeId sequence;
    public static final NodeId mapping;
    public static final NodeId anchor;
    private static final NodeId $VALUES[];

    static 
    {
        scalar = new NodeId("scalar", 0);
        sequence = new NodeId("sequence", 1);
        mapping = new NodeId("mapping", 2);
        anchor = new NodeId("anchor", 3);
        $VALUES = (new NodeId[] {
            scalar, sequence, mapping, anchor
        });
    }
}
