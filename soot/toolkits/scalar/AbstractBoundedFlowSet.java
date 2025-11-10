// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractBoundedFlowSet.java

package soot.toolkits.scalar;


// Referenced classes of package soot.toolkits.scalar:
//            AbstractFlowSet, BoundedFlowSet, FlowSet

public abstract class AbstractBoundedFlowSet extends AbstractFlowSet
    implements BoundedFlowSet
{

    public AbstractBoundedFlowSet()
    {
    }

    public void complement()
    {
        complement(((FlowSet) (this)));
    }

    public void complement(FlowSet dest)
    {
        if(this == dest)
        {
            complement();
        } else
        {
            BoundedFlowSet tmp = (BoundedFlowSet)topSet();
            tmp.difference(this, dest);
        }
    }

    public FlowSet topSet()
    {
        BoundedFlowSet tmp = (BoundedFlowSet)emptySet();
        tmp.complement();
        return tmp;
    }
}
