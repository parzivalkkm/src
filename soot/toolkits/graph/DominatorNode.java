// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DominatorNode.java

package soot.toolkits.graph;

import java.util.ArrayList;
import java.util.List;

public class DominatorNode
{

    protected DominatorNode(Object gode)
    {
        this.gode = gode;
        children = new ArrayList();
    }

    public void setParent(DominatorNode parent)
    {
        this.parent = parent;
    }

    public boolean addChild(DominatorNode child)
    {
        if(children.contains(child))
        {
            return false;
        } else
        {
            children.add(child);
            return true;
        }
    }

    public Object getGode()
    {
        return gode;
    }

    public DominatorNode getParent()
    {
        return parent;
    }

    public List getChildren()
    {
        return children;
    }

    public boolean isHead()
    {
        return parent == null;
    }

    public boolean isTail()
    {
        return children.isEmpty();
    }

    public String toString()
    {
        return gode.toString();
    }

    protected Object gode;
    protected DominatorNode parent;
    protected List children;
}
