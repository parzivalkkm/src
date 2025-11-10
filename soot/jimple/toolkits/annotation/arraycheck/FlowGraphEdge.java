// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FlowGraphEdge.java

package soot.jimple.toolkits.annotation.arraycheck;


class FlowGraphEdge
{

    public FlowGraphEdge()
    {
        from = null;
        to = null;
    }

    public FlowGraphEdge(Object from, Object to)
    {
        this.from = from;
        this.to = to;
    }

    public int hashCode()
    {
        return from.hashCode() ^ to.hashCode();
    }

    public Object getStartUnit()
    {
        return from;
    }

    public Object getTargetUnit()
    {
        return to;
    }

    public void changeEndUnits(Object from, Object to)
    {
        this.from = from;
        this.to = to;
    }

    public boolean equals(Object other)
    {
        if(other == null)
            return false;
        if(other instanceof FlowGraphEdge)
        {
            Object otherstart = ((FlowGraphEdge)other).getStartUnit();
            Object othertarget = ((FlowGraphEdge)other).getTargetUnit();
            return from.equals(otherstart) && to.equals(othertarget);
        } else
        {
            return false;
        }
    }

    Object from;
    Object to;
}
