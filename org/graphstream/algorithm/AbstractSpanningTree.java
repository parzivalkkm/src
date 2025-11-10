// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractSpanningTree.java

package org.graphstream.algorithm;

import java.util.Iterator;
import org.graphstream.graph.Edge;
import org.graphstream.graph.Graph;

// Referenced classes of package org.graphstream.algorithm:
//            SpanningTree

public abstract class AbstractSpanningTree
    implements SpanningTree
{

    public AbstractSpanningTree()
    {
        this(null, null, null);
    }

    public AbstractSpanningTree(String flagAttribute)
    {
        this(flagAttribute, Boolean.valueOf(true), Boolean.valueOf(false));
    }

    public AbstractSpanningTree(String flagAttribute, Object flagOn, Object flagOff)
    {
        graph = null;
        this.flagAttribute = flagAttribute;
        this.flagOn = flagOn;
        this.flagOff = flagOff;
    }

    public String getFlagAttribute()
    {
        return flagAttribute;
    }

    public void setFlagAttribute(String flagAttribute)
    {
        if(graph != null)
        {
            throw new IllegalStateException("Flag attribute can be set only before the algorithm is initialized");
        } else
        {
            this.flagAttribute = flagAttribute;
            return;
        }
    }

    public Object getFlagOn()
    {
        return flagOn;
    }

    public void setFlagOn(Object flagOn)
    {
        if(graph != null)
        {
            throw new IllegalStateException("Flag values can be set only before the algorithm is initialized");
        } else
        {
            this.flagOn = flagOn;
            return;
        }
    }

    public Object getFlagOff()
    {
        return flagOff;
    }

    public void setFlagOff(Object flagOff)
    {
        if(graph != null)
        {
            throw new IllegalStateException("Flag values can be set only before the algorithm is initialized");
        } else
        {
            this.flagOff = flagOff;
            return;
        }
    }

    protected void edgeOn(Edge e)
    {
        if(flagAttribute != null)
            if(flagOn != null)
                e.changeAttribute(flagAttribute, new Object[] {
                    flagOn
                });
            else
                e.removeAttribute(flagAttribute);
    }

    protected void edgeOff(Edge e)
    {
        if(flagAttribute != null)
            if(flagOff != null)
                e.changeAttribute(flagAttribute, new Object[] {
                    flagOff
                });
            else
                e.removeAttribute(flagAttribute);
    }

    protected void resetFlags()
    {
        Edge edge;
        for(Iterator i$ = graph.getEachEdge().iterator(); i$.hasNext(); edgeOff(edge))
            edge = (Edge)i$.next();

    }

    protected abstract void makeTree();

    public abstract Iterator getTreeEdgesIterator();

    public Iterable getTreeEdges()
    {
        return new Iterable() {

            public Iterator iterator()
            {
                return getTreeEdgesIterator();
            }

            final AbstractSpanningTree this$0;

            
            {
                this$0 = AbstractSpanningTree.this;
                super();
            }
        }
;
    }

    public void clear()
    {
        if(flagAttribute != null)
        {
            Edge edge;
            for(Iterator i$ = graph.getEachEdge().iterator(); i$.hasNext(); edge.removeAttribute(flagAttribute))
                edge = (Edge)i$.next();

        }
    }

    public void init(Graph graph)
    {
        this.graph = graph;
    }

    public void compute()
    {
        if(graph == null)
        {
            return;
        } else
        {
            resetFlags();
            makeTree();
            return;
        }
    }

    protected Graph graph;
    protected String flagAttribute;
    protected Object flagOn;
    protected Object flagOff;
}
