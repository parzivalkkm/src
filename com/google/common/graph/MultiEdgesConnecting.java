// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultiEdgesConnecting.java

package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.AbstractIterator;
import com.google.common.collect.UnmodifiableIterator;
import java.util.*;

abstract class MultiEdgesConnecting extends AbstractSet
{

    MultiEdgesConnecting(Map outEdgeToNode, Object targetNode)
    {
        this.outEdgeToNode = (Map)Preconditions.checkNotNull(outEdgeToNode);
        this.targetNode = Preconditions.checkNotNull(targetNode);
    }

    public UnmodifiableIterator iterator()
    {
        final Iterator entries = outEdgeToNode.entrySet().iterator();
        return new AbstractIterator() {

            protected Object computeNext()
            {
                while(entries.hasNext()) 
                {
                    java.util.Map.Entry entry = (java.util.Map.Entry)entries.next();
                    if(targetNode.equals(entry.getValue()))
                        return entry.getKey();
                }
                return endOfData();
            }

            final Iterator val$entries;
            final MultiEdgesConnecting this$0;

            
            {
                this.this$0 = MultiEdgesConnecting.this;
                entries = iterator1;
                super();
            }
        }
;
    }

    public boolean contains(Object edge)
    {
        return targetNode.equals(outEdgeToNode.get(edge));
    }

    public volatile Iterator iterator()
    {
        return iterator();
    }

    private final Map outEdgeToNode;
    private final Object targetNode;

}
