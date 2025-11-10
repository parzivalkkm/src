// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DirectedGraphConnections.java

package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.*;
import java.util.*;

// Referenced classes of package com.google.common.graph:
//            GraphConstants, GraphConnections, Graphs

final class DirectedGraphConnections
    implements GraphConnections
{
    private static final class PredAndSucc
    {

        private final Object successorValue;


        PredAndSucc(Object successorValue)
        {
            this.successorValue = successorValue;
        }
    }


    private DirectedGraphConnections(Map adjacentNodeValues, int predecessorCount, int successorCount)
    {
        this.adjacentNodeValues = (Map)Preconditions.checkNotNull(adjacentNodeValues);
        this.predecessorCount = Graphs.checkNonNegative(predecessorCount);
        this.successorCount = Graphs.checkNonNegative(successorCount);
        Preconditions.checkState(predecessorCount <= adjacentNodeValues.size() && successorCount <= adjacentNodeValues.size());
    }

    static DirectedGraphConnections of()
    {
        int initialCapacity = 4;
        return new DirectedGraphConnections(new HashMap(initialCapacity, 1.0F), 0, 0);
    }

    static DirectedGraphConnections ofImmutable(Set predecessors, Map successorValues)
    {
        Map adjacentNodeValues = new HashMap();
        adjacentNodeValues.putAll(successorValues);
        Iterator iterator = predecessors.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Object predecessor = iterator.next();
            Object value = adjacentNodeValues.put(predecessor, PRED);
            if(value != null)
                adjacentNodeValues.put(predecessor, new PredAndSucc(value));
        } while(true);
        return new DirectedGraphConnections(ImmutableMap.copyOf(adjacentNodeValues), predecessors.size(), successorValues.size());
    }

    public Set adjacentNodes()
    {
        return Collections.unmodifiableSet(adjacentNodeValues.keySet());
    }

    public Set predecessors()
    {
        return new AbstractSet() {

            public UnmodifiableIterator iterator()
            {
                final Iterator entries = adjacentNodeValues.entrySet().iterator();
                return new AbstractIterator() {

                    protected Object computeNext()
                    {
                        while(entries.hasNext()) 
                        {
                            java.util.Map.Entry entry = (java.util.Map.Entry)entries.next();
                            if(DirectedGraphConnections.isPredecessor(entry.getValue()))
                                return entry.getKey();
                        }
                        return endOfData();
                    }

                    final Iterator val$entries;
                    final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        entries = iterator1;
                        super();
                    }
                }
;
            }

            public int size()
            {
                return predecessorCount;
            }

            public boolean contains(Object obj)
            {
                return DirectedGraphConnections.isPredecessor(adjacentNodeValues.get(obj));
            }

            public volatile Iterator iterator()
            {
                return iterator();
            }

            final DirectedGraphConnections this$0;

            
            {
                this.this$0 = DirectedGraphConnections.this;
                super();
            }
        }
;
    }

    public Set successors()
    {
        return new AbstractSet() {

            public UnmodifiableIterator iterator()
            {
                final Iterator entries = adjacentNodeValues.entrySet().iterator();
                return new AbstractIterator() {

                    protected Object computeNext()
                    {
                        while(entries.hasNext()) 
                        {
                            java.util.Map.Entry entry = (java.util.Map.Entry)entries.next();
                            if(DirectedGraphConnections.isSuccessor(entry.getValue()))
                                return entry.getKey();
                        }
                        return endOfData();
                    }

                    final Iterator val$entries;
                    final _cls2 this$1;

                    
                    {
                        this.this$1 = _cls2.this;
                        entries = iterator1;
                        super();
                    }
                }
;
            }

            public int size()
            {
                return successorCount;
            }

            public boolean contains(Object obj)
            {
                return DirectedGraphConnections.isSuccessor(adjacentNodeValues.get(obj));
            }

            public volatile Iterator iterator()
            {
                return iterator();
            }

            final DirectedGraphConnections this$0;

            
            {
                this.this$0 = DirectedGraphConnections.this;
                super();
            }
        }
;
    }

    public Object value(Object node)
    {
        Object value = adjacentNodeValues.get(node);
        if(value == PRED)
            return null;
        if(value instanceof PredAndSucc)
            return ((PredAndSucc)value).successorValue;
        else
            return value;
    }

    public void removePredecessor(Object node)
    {
        Object previousValue = adjacentNodeValues.get(node);
        if(previousValue == PRED)
        {
            adjacentNodeValues.remove(node);
            Graphs.checkNonNegative(--predecessorCount);
        } else
        if(previousValue instanceof PredAndSucc)
        {
            adjacentNodeValues.put(node, ((PredAndSucc)previousValue).successorValue);
            Graphs.checkNonNegative(--predecessorCount);
        }
    }

    public Object removeSuccessor(Object node)
    {
        Object previousValue = adjacentNodeValues.get(node);
        if(previousValue == null || previousValue == PRED)
            return null;
        if(previousValue instanceof PredAndSucc)
        {
            adjacentNodeValues.put(node, PRED);
            Graphs.checkNonNegative(--successorCount);
            return ((PredAndSucc)previousValue).successorValue;
        } else
        {
            adjacentNodeValues.remove(node);
            Graphs.checkNonNegative(--successorCount);
            return previousValue;
        }
    }

    public void addPredecessor(Object node, Object unused)
    {
        Object previousValue = adjacentNodeValues.put(node, PRED);
        if(previousValue == null)
            Graphs.checkPositive(++predecessorCount);
        else
        if(previousValue instanceof PredAndSucc)
            adjacentNodeValues.put(node, previousValue);
        else
        if(previousValue != PRED)
        {
            adjacentNodeValues.put(node, new PredAndSucc(previousValue));
            Graphs.checkPositive(++predecessorCount);
        }
    }

    public Object addSuccessor(Object node, Object value)
    {
        Object previousValue = adjacentNodeValues.put(node, value);
        if(previousValue == null)
        {
            Graphs.checkPositive(++successorCount);
            return null;
        }
        if(previousValue instanceof PredAndSucc)
        {
            adjacentNodeValues.put(node, new PredAndSucc(value));
            return ((PredAndSucc)previousValue).successorValue;
        }
        if(previousValue == PRED)
        {
            adjacentNodeValues.put(node, new PredAndSucc(value));
            Graphs.checkPositive(++successorCount);
            return null;
        } else
        {
            return previousValue;
        }
    }

    private static boolean isPredecessor(Object value)
    {
        return value == PRED || (value instanceof PredAndSucc);
    }

    private static boolean isSuccessor(Object value)
    {
        return value != PRED && value != null;
    }

    private static final Object PRED = new Object();
    private final Map adjacentNodeValues;
    private int predecessorCount;
    private int successorCount;






}
