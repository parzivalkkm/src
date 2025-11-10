// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Node.java

package org.yaml.snakeyaml.nodes;

import java.util.List;
import org.yaml.snakeyaml.error.Mark;

// Referenced classes of package org.yaml.snakeyaml.nodes:
//            Tag, NodeId

public abstract class Node
{

    public Node(Tag tag, Mark startMark, Mark endMark)
    {
        setTag(tag);
        this.startMark = startMark;
        this.endMark = endMark;
        type = java/lang/Object;
        twoStepsConstruction = false;
        resolved = true;
        useClassConstructor = null;
        inLineComments = null;
        blockComments = null;
        endComments = null;
    }

    public Tag getTag()
    {
        return tag;
    }

    public Mark getEndMark()
    {
        return endMark;
    }

    public abstract NodeId getNodeId();

    public Mark getStartMark()
    {
        return startMark;
    }

    public void setTag(Tag tag)
    {
        if(tag == null)
        {
            throw new NullPointerException("tag in a Node is required.");
        } else
        {
            this.tag = tag;
            return;
        }
    }

    public final boolean equals(Object obj)
    {
        return super.equals(obj);
    }

    public Class getType()
    {
        return type;
    }

    public void setType(Class type)
    {
        if(!type.isAssignableFrom(this.type))
            this.type = type;
    }

    public void setTwoStepsConstruction(boolean twoStepsConstruction)
    {
        this.twoStepsConstruction = twoStepsConstruction;
    }

    public boolean isTwoStepsConstruction()
    {
        return twoStepsConstruction;
    }

    public final int hashCode()
    {
        return super.hashCode();
    }

    public boolean useClassConstructor()
    {
        if(useClassConstructor == null)
        {
            if(!tag.isSecondary() && resolved && !java/lang/Object.equals(type) && !tag.equals(Tag.NULL))
                return true;
            else
                return tag.isCompatible(getType());
        } else
        {
            return useClassConstructor.booleanValue();
        }
    }

    public void setUseClassConstructor(Boolean useClassConstructor)
    {
        this.useClassConstructor = useClassConstructor;
    }

    public String getAnchor()
    {
        return anchor;
    }

    public void setAnchor(String anchor)
    {
        this.anchor = anchor;
    }

    public List getInLineComments()
    {
        return inLineComments;
    }

    public void setInLineComments(List inLineComments)
    {
        this.inLineComments = inLineComments;
    }

    public List getBlockComments()
    {
        return blockComments;
    }

    public void setBlockComments(List blockComments)
    {
        this.blockComments = blockComments;
    }

    public List getEndComments()
    {
        return endComments;
    }

    public void setEndComments(List endComments)
    {
        this.endComments = endComments;
    }

    private Tag tag;
    private final Mark startMark;
    protected Mark endMark;
    private Class type;
    private boolean twoStepsConstruction;
    private String anchor;
    private List inLineComments;
    private List blockComments;
    private List endComments;
    protected boolean resolved;
    protected Boolean useClassConstructor;
}
