// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ScalarNode.java

package org.yaml.snakeyaml.nodes;

import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.error.Mark;

// Referenced classes of package org.yaml.snakeyaml.nodes:
//            Node, Tag, NodeId

public class ScalarNode extends Node
{

    public ScalarNode(Tag tag, String value, Mark startMark, Mark endMark, org.yaml.snakeyaml.DumperOptions.ScalarStyle style)
    {
        this(tag, true, value, startMark, endMark, style);
    }

    public ScalarNode(Tag tag, boolean resolved, String value, Mark startMark, Mark endMark, org.yaml.snakeyaml.DumperOptions.ScalarStyle style)
    {
        super(tag, startMark, endMark);
        if(value == null)
            throw new NullPointerException("value in a Node is required.");
        this.value = value;
        if(style == null)
        {
            throw new NullPointerException("Scalar style must be provided.");
        } else
        {
            this.style = style;
            this.resolved = resolved;
            return;
        }
    }

    public org.yaml.snakeyaml.DumperOptions.ScalarStyle getScalarStyle()
    {
        return style;
    }

    public NodeId getNodeId()
    {
        return NodeId.scalar;
    }

    public String getValue()
    {
        return value;
    }

    public String toString()
    {
        return (new StringBuilder()).append("<").append(getClass().getName()).append(" (tag=").append(getTag()).append(", value=").append(getValue()).append(")>").toString();
    }

    public boolean isPlain()
    {
        return style == org.yaml.snakeyaml.DumperOptions.ScalarStyle.PLAIN;
    }

    private final org.yaml.snakeyaml.DumperOptions.ScalarStyle style;
    private final String value;
}
