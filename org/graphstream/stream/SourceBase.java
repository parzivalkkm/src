// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SourceBase.java

package org.graphstream.stream;

import java.util.*;
import org.graphstream.graph.implementations.AbstractElement;
import org.graphstream.stream.sync.SourceTime;

// Referenced classes of package org.graphstream.stream:
//            ElementSink, AttributeSink, Source, Sink

public abstract class SourceBase
    implements Source
{
    class ClearListEvent extends GraphEvent
    {

        void trigger()
        {
            l.clear();
        }

        List l;
        final SourceBase this$0;

        ClearListEvent(List l)
        {
            this$0 = SourceBase.this;
            super(null, -1L);
            this.l = l;
        }
    }

    class RemoveFromListEvent extends GraphEvent
    {

        void trigger()
        {
            l.remove(obj);
        }

        List l;
        Object obj;
        final SourceBase this$0;

        RemoveFromListEvent(List l, Object obj)
        {
            this$0 = SourceBase.this;
            super(null, -1L);
            this.l = l;
            this.obj = obj;
        }
    }

    class AddToListEvent extends GraphEvent
    {

        void trigger()
        {
            l.add(obj);
        }

        List l;
        Object obj;
        final SourceBase this$0;

        AddToListEvent(List l, Object obj)
        {
            this$0 = SourceBase.this;
            super(null, -1L);
            this.l = l;
            this.obj = obj;
        }
    }

    class AttributeChangedEvent extends GraphEvent
    {

        void trigger()
        {
            static class _cls1
            {

                static final int $SwitchMap$org$graphstream$stream$SourceBase$ElementType[];
                static final int $SwitchMap$org$graphstream$graph$implementations$AbstractElement$AttributeChangeEvent[];

                static 
                {
                    $SwitchMap$org$graphstream$graph$implementations$AbstractElement$AttributeChangeEvent = new int[org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.values().length];
                    try
                    {
                        $SwitchMap$org$graphstream$graph$implementations$AbstractElement$AttributeChangeEvent[org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$graph$implementations$AbstractElement$AttributeChangeEvent[org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.REMOVE.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError ex) { }
                    $SwitchMap$org$graphstream$stream$SourceBase$ElementType = new int[ElementType.values().length];
                    try
                    {
                        $SwitchMap$org$graphstream$stream$SourceBase$ElementType[ElementType.NODE.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$SourceBase$ElementType[ElementType.EDGE.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError ex) { }
                }
            }

label0:
            switch(_cls1..SwitchMap.org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent[event.ordinal()])
            {
            case 1: // '\001'
            {
                switch(_cls1..SwitchMap.org.graphstream.stream.SourceBase.ElementType[eltType.ordinal()])
                {
                case 1: // '\001'
                {
                    for(int i = 0; i < attrSinks.size(); i++)
                        ((AttributeSink)attrSinks.get(i)).nodeAttributeAdded(sourceId, timeId, eltId, attribute, newValue);

                    break;
                }

                case 2: // '\002'
                {
                    for(int i = 0; i < attrSinks.size(); i++)
                        ((AttributeSink)attrSinks.get(i)).edgeAttributeAdded(sourceId, timeId, eltId, attribute, newValue);

                    break;
                }

                default:
                {
                    for(int i = 0; i < attrSinks.size(); i++)
                        ((AttributeSink)attrSinks.get(i)).graphAttributeAdded(sourceId, timeId, attribute, newValue);

                    break;
                }
                }
                break;
            }

            case 2: // '\002'
            {
                int i;
                switch(_cls1..SwitchMap.org.graphstream.stream.SourceBase.ElementType[eltType.ordinal()])
                {
                case 1: // '\001'
                    for(i = 0; i < attrSinks.size(); i++)
                        ((AttributeSink)attrSinks.get(i)).nodeAttributeRemoved(sourceId, timeId, eltId, attribute);

                    break label0;

                case 2: // '\002'
                    for(i = 0; i < attrSinks.size(); i++)
                        ((AttributeSink)attrSinks.get(i)).edgeAttributeRemoved(sourceId, timeId, eltId, attribute);

                    break label0;

                default:
                    i = 0;
                    break;
                }
                for(; i < attrSinks.size(); i++)
                    ((AttributeSink)attrSinks.get(i)).graphAttributeRemoved(sourceId, timeId, attribute);

                break;
            }

            default:
            {
                int i;
                switch(_cls1..SwitchMap.org.graphstream.stream.SourceBase.ElementType[eltType.ordinal()])
                {
                case 1: // '\001'
                    for(i = 0; i < attrSinks.size(); i++)
                        ((AttributeSink)attrSinks.get(i)).nodeAttributeChanged(sourceId, timeId, eltId, attribute, oldValue, newValue);

                    break label0;

                case 2: // '\002'
                    for(i = 0; i < attrSinks.size(); i++)
                        ((AttributeSink)attrSinks.get(i)).edgeAttributeChanged(sourceId, timeId, eltId, attribute, oldValue, newValue);

                    break label0;

                default:
                    i = 0;
                    break;
                }
                for(; i < attrSinks.size(); i++)
                    ((AttributeSink)attrSinks.get(i)).graphAttributeChanged(sourceId, timeId, attribute, oldValue, newValue);

                break;
            }
            }
        }

        ElementType eltType;
        String eltId;
        String attribute;
        org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent event;
        Object oldValue;
        Object newValue;
        final SourceBase this$0;

        AttributeChangedEvent(String sourceId, long timeId, String eltId, ElementType eltType, String attribute, 
                org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent event, Object oldValue, Object newValue)
        {
            this$0 = SourceBase.this;
            super(sourceId, timeId);
            this.eltType = eltType;
            this.eltId = eltId;
            this.attribute = attribute;
            this.event = event;
            this.oldValue = oldValue;
            this.newValue = newValue;
        }
    }

    class StepBeginsEvent extends GraphEvent
    {

        void trigger()
        {
            for(int i = 0; i < eltsSinks.size(); i++)
                ((ElementSink)eltsSinks.get(i)).stepBegins(sourceId, timeId, step);

        }

        double step;
        final SourceBase this$0;

        StepBeginsEvent(String sourceId, long timeId, double step)
        {
            this$0 = SourceBase.this;
            super(sourceId, timeId);
            this.step = step;
        }
    }

    class BeforeGraphClearEvent extends GraphEvent
    {

        void trigger()
        {
            for(int i = 0; i < eltsSinks.size(); i++)
                ((ElementSink)eltsSinks.get(i)).graphCleared(sourceId, timeId);

        }

        final SourceBase this$0;

        BeforeGraphClearEvent(String sourceId, long timeId)
        {
            this$0 = SourceBase.this;
            super(sourceId, timeId);
        }
    }

    class BeforeNodeRemoveEvent extends GraphEvent
    {

        void trigger()
        {
            for(int i = 0; i < eltsSinks.size(); i++)
                ((ElementSink)eltsSinks.get(i)).nodeRemoved(sourceId, timeId, nodeId);

        }

        String nodeId;
        final SourceBase this$0;

        BeforeNodeRemoveEvent(String sourceId, long timeId, String nodeId)
        {
            this$0 = SourceBase.this;
            super(sourceId, timeId);
            this.nodeId = nodeId;
        }
    }

    class AfterNodeAddEvent extends GraphEvent
    {

        void trigger()
        {
            for(int i = 0; i < eltsSinks.size(); i++)
                ((ElementSink)eltsSinks.get(i)).nodeAdded(sourceId, timeId, nodeId);

        }

        String nodeId;
        final SourceBase this$0;

        AfterNodeAddEvent(String sourceId, long timeId, String nodeId)
        {
            this$0 = SourceBase.this;
            super(sourceId, timeId);
            this.nodeId = nodeId;
        }
    }

    class BeforeEdgeRemoveEvent extends GraphEvent
    {

        void trigger()
        {
            for(int i = 0; i < eltsSinks.size(); i++)
                ((ElementSink)eltsSinks.get(i)).edgeRemoved(sourceId, timeId, edgeId);

        }

        String edgeId;
        final SourceBase this$0;

        BeforeEdgeRemoveEvent(String sourceId, long timeId, String edgeId)
        {
            this$0 = SourceBase.this;
            super(sourceId, timeId);
            this.edgeId = edgeId;
        }
    }

    class AfterEdgeAddEvent extends GraphEvent
    {

        void trigger()
        {
            for(int i = 0; i < eltsSinks.size(); i++)
                ((ElementSink)eltsSinks.get(i)).edgeAdded(sourceId, timeId, edgeId, fromNodeId, toNodeId, directed);

        }

        String edgeId;
        String fromNodeId;
        String toNodeId;
        boolean directed;
        final SourceBase this$0;

        AfterEdgeAddEvent(String sourceId, long timeId, String edgeId, String fromNodeId, String toNodeId, 
                boolean directed)
        {
            this$0 = SourceBase.this;
            super(sourceId, timeId);
            this.edgeId = edgeId;
            this.fromNodeId = fromNodeId;
            this.toNodeId = toNodeId;
            this.directed = directed;
        }
    }

    abstract class GraphEvent
    {

        abstract void trigger();

        String sourceId;
        long timeId;
        final SourceBase this$0;

        GraphEvent(String sourceId, long timeId)
        {
            this$0 = SourceBase.this;
            super();
            this.sourceId = sourceId;
            this.timeId = timeId;
        }
    }

    public static final class ElementType extends Enum
    {

        public static ElementType[] values()
        {
            return (ElementType[])$VALUES.clone();
        }

        public static ElementType valueOf(String name)
        {
            return (ElementType)Enum.valueOf(org/graphstream/stream/SourceBase$ElementType, name);
        }

        public static final ElementType NODE;
        public static final ElementType EDGE;
        public static final ElementType GRAPH;
        private static final ElementType $VALUES[];

        static 
        {
            NODE = new ElementType("NODE", 0);
            EDGE = new ElementType("EDGE", 1);
            GRAPH = new ElementType("GRAPH", 2);
            $VALUES = (new ElementType[] {
                NODE, EDGE, GRAPH
            });
        }

        private ElementType(String s, int i)
        {
            super(s, i);
        }
    }


    protected SourceBase()
    {
        this(String.format("sourceOnThread#%d_%d", new Object[] {
            Long.valueOf(Thread.currentThread().getId()), Long.valueOf(System.currentTimeMillis() + (long)(int)(Math.random() * 1000D))
        }));
    }

    protected SourceBase(String sourceId)
    {
        attrSinks = new ArrayList();
        eltsSinks = new ArrayList();
        eventQueue = new LinkedList();
        eventProcessing = false;
        this.sourceId = sourceId;
        sourceTime = new SourceTime(sourceId);
    }

    public Iterable attributeSinks()
    {
        return attrSinks;
    }

    public Iterable elementSinks()
    {
        return eltsSinks;
    }

    public void addSink(Sink sink)
    {
        addAttributeSink(sink);
        addElementSink(sink);
    }

    public void addAttributeSink(AttributeSink sink)
    {
        if(!eventProcessing)
        {
            eventProcessing = true;
            manageEvents();
            attrSinks.add(sink);
            manageEvents();
            eventProcessing = false;
        } else
        {
            eventQueue.add(new AddToListEvent(attrSinks, sink));
        }
    }

    public void addElementSink(ElementSink sink)
    {
        if(!eventProcessing)
        {
            eventProcessing = true;
            manageEvents();
            eltsSinks.add(sink);
            manageEvents();
            eventProcessing = false;
        } else
        {
            eventQueue.add(new AddToListEvent(eltsSinks, sink));
        }
    }

    public void clearSinks()
    {
        clearElementSinks();
        clearAttributeSinks();
    }

    public void clearElementSinks()
    {
        if(!eventProcessing)
        {
            eventProcessing = true;
            manageEvents();
            eltsSinks.clear();
            manageEvents();
            eventProcessing = false;
        } else
        {
            eventQueue.add(new ClearListEvent(eltsSinks));
        }
    }

    public void clearAttributeSinks()
    {
        if(!eventProcessing)
        {
            eventProcessing = true;
            manageEvents();
            attrSinks.clear();
            manageEvents();
            eventProcessing = false;
        } else
        {
            eventQueue.add(new ClearListEvent(attrSinks));
        }
    }

    public void removeSink(Sink sink)
    {
        removeAttributeSink(sink);
        removeElementSink(sink);
    }

    public void removeAttributeSink(AttributeSink sink)
    {
        if(!eventProcessing)
        {
            eventProcessing = true;
            manageEvents();
            attrSinks.remove(sink);
            manageEvents();
            eventProcessing = false;
        } else
        {
            eventQueue.add(new RemoveFromListEvent(attrSinks, sink));
        }
    }

    public void removeElementSink(ElementSink sink)
    {
        if(!eventProcessing)
        {
            eventProcessing = true;
            manageEvents();
            eltsSinks.remove(sink);
            manageEvents();
            eventProcessing = false;
        } else
        {
            eventQueue.add(new RemoveFromListEvent(eltsSinks, sink));
        }
    }

    public void sendGraphCleared(String sourceId)
    {
        sendGraphCleared(sourceId, sourceTime.newEvent());
    }

    public void sendGraphCleared(String sourceId, long timeId)
    {
        if(!eventProcessing)
        {
            eventProcessing = true;
            manageEvents();
            for(int i = 0; i < eltsSinks.size(); i++)
                ((ElementSink)eltsSinks.get(i)).graphCleared(sourceId, timeId);

            manageEvents();
            eventProcessing = false;
        } else
        {
            eventQueue.add(new BeforeGraphClearEvent(sourceId, timeId));
        }
    }

    public void sendStepBegins(String sourceId, double step)
    {
        sendStepBegins(sourceId, sourceTime.newEvent(), step);
    }

    public void sendStepBegins(String sourceId, long timeId, double step)
    {
        if(!eventProcessing)
        {
            eventProcessing = true;
            manageEvents();
            for(int i = 0; i < eltsSinks.size(); i++)
                ((ElementSink)eltsSinks.get(i)).stepBegins(sourceId, timeId, step);

            manageEvents();
            eventProcessing = false;
        } else
        {
            eventQueue.add(new StepBeginsEvent(sourceId, timeId, step));
        }
    }

    public void sendNodeAdded(String sourceId, String nodeId)
    {
        sendNodeAdded(sourceId, sourceTime.newEvent(), nodeId);
    }

    public void sendNodeAdded(String sourceId, long timeId, String nodeId)
    {
        if(!eventProcessing)
        {
            eventProcessing = true;
            manageEvents();
            for(int i = 0; i < eltsSinks.size(); i++)
                ((ElementSink)eltsSinks.get(i)).nodeAdded(sourceId, timeId, nodeId);

            manageEvents();
            eventProcessing = false;
        } else
        {
            eventQueue.add(new AfterNodeAddEvent(sourceId, timeId, nodeId));
        }
    }

    public void sendNodeRemoved(String sourceId, String nodeId)
    {
        sendNodeRemoved(sourceId, sourceTime.newEvent(), nodeId);
    }

    public void sendNodeRemoved(String sourceId, long timeId, String nodeId)
    {
        if(!eventProcessing)
        {
            eventProcessing = true;
            manageEvents();
            for(int i = 0; i < eltsSinks.size(); i++)
                ((ElementSink)eltsSinks.get(i)).nodeRemoved(sourceId, timeId, nodeId);

            manageEvents();
            eventProcessing = false;
        } else
        {
            eventQueue.add(new BeforeNodeRemoveEvent(sourceId, timeId, nodeId));
        }
    }

    public void sendEdgeAdded(String sourceId, String edgeId, String fromNodeId, String toNodeId, boolean directed)
    {
        sendEdgeAdded(sourceId, sourceTime.newEvent(), edgeId, fromNodeId, toNodeId, directed);
    }

    public void sendEdgeAdded(String sourceId, long timeId, String edgeId, String fromNodeId, String toNodeId, boolean directed)
    {
        if(!eventProcessing)
        {
            eventProcessing = true;
            manageEvents();
            for(int i = 0; i < eltsSinks.size(); i++)
                ((ElementSink)eltsSinks.get(i)).edgeAdded(sourceId, timeId, edgeId, fromNodeId, toNodeId, directed);

            manageEvents();
            eventProcessing = false;
        } else
        {
            eventQueue.add(new AfterEdgeAddEvent(sourceId, timeId, edgeId, fromNodeId, toNodeId, directed));
        }
    }

    public void sendEdgeRemoved(String sourceId, String edgeId)
    {
        sendEdgeRemoved(sourceId, sourceTime.newEvent(), edgeId);
    }

    public void sendEdgeRemoved(String sourceId, long timeId, String edgeId)
    {
        if(!eventProcessing)
        {
            eventProcessing = true;
            manageEvents();
            for(int i = 0; i < eltsSinks.size(); i++)
                ((ElementSink)eltsSinks.get(i)).edgeRemoved(sourceId, timeId, edgeId);

            manageEvents();
            eventProcessing = false;
        } else
        {
            eventQueue.add(new BeforeEdgeRemoveEvent(sourceId, timeId, edgeId));
        }
    }

    public void sendEdgeAttributeAdded(String sourceId, String edgeId, String attribute, Object value)
    {
        sendAttributeChangedEvent(sourceId, edgeId, ElementType.EDGE, attribute, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD, null, value);
    }

    public void sendEdgeAttributeAdded(String sourceId, long timeId, String edgeId, String attribute, Object value)
    {
        sendAttributeChangedEvent(sourceId, timeId, edgeId, ElementType.EDGE, attribute, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD, null, value);
    }

    public void sendEdgeAttributeChanged(String sourceId, String edgeId, String attribute, Object oldValue, Object newValue)
    {
        sendAttributeChangedEvent(sourceId, edgeId, ElementType.EDGE, attribute, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.CHANGE, oldValue, newValue);
    }

    public void sendEdgeAttributeChanged(String sourceId, long timeId, String edgeId, String attribute, Object oldValue, Object newValue)
    {
        sendAttributeChangedEvent(sourceId, timeId, edgeId, ElementType.EDGE, attribute, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.CHANGE, oldValue, newValue);
    }

    public void sendEdgeAttributeRemoved(String sourceId, String edgeId, String attribute)
    {
        sendAttributeChangedEvent(sourceId, edgeId, ElementType.EDGE, attribute, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.REMOVE, null, null);
    }

    public void sendEdgeAttributeRemoved(String sourceId, long timeId, String edgeId, String attribute)
    {
        sendAttributeChangedEvent(sourceId, timeId, edgeId, ElementType.EDGE, attribute, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.REMOVE, null, null);
    }

    public void sendGraphAttributeAdded(String sourceId, String attribute, Object value)
    {
        sendAttributeChangedEvent(sourceId, null, ElementType.GRAPH, attribute, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD, null, value);
    }

    public void sendGraphAttributeAdded(String sourceId, long timeId, String attribute, Object value)
    {
        sendAttributeChangedEvent(sourceId, timeId, null, ElementType.GRAPH, attribute, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD, null, value);
    }

    public void sendGraphAttributeChanged(String sourceId, String attribute, Object oldValue, Object newValue)
    {
        sendAttributeChangedEvent(sourceId, null, ElementType.GRAPH, attribute, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.CHANGE, oldValue, newValue);
    }

    public void sendGraphAttributeChanged(String sourceId, long timeId, String attribute, Object oldValue, Object newValue)
    {
        sendAttributeChangedEvent(sourceId, timeId, null, ElementType.GRAPH, attribute, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.CHANGE, oldValue, newValue);
    }

    public void sendGraphAttributeRemoved(String sourceId, String attribute)
    {
        sendAttributeChangedEvent(sourceId, null, ElementType.GRAPH, attribute, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.REMOVE, null, null);
    }

    public void sendGraphAttributeRemoved(String sourceId, long timeId, String attribute)
    {
        sendAttributeChangedEvent(sourceId, timeId, null, ElementType.GRAPH, attribute, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.REMOVE, null, null);
    }

    public void sendNodeAttributeAdded(String sourceId, String nodeId, String attribute, Object value)
    {
        sendAttributeChangedEvent(sourceId, nodeId, ElementType.NODE, attribute, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD, null, value);
    }

    public void sendNodeAttributeAdded(String sourceId, long timeId, String nodeId, String attribute, Object value)
    {
        sendAttributeChangedEvent(sourceId, timeId, nodeId, ElementType.NODE, attribute, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD, null, value);
    }

    public void sendNodeAttributeChanged(String sourceId, String nodeId, String attribute, Object oldValue, Object newValue)
    {
        sendAttributeChangedEvent(sourceId, nodeId, ElementType.NODE, attribute, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.CHANGE, oldValue, newValue);
    }

    public void sendNodeAttributeChanged(String sourceId, long timeId, String nodeId, String attribute, Object oldValue, Object newValue)
    {
        sendAttributeChangedEvent(sourceId, timeId, nodeId, ElementType.NODE, attribute, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.CHANGE, oldValue, newValue);
    }

    public void sendNodeAttributeRemoved(String sourceId, String nodeId, String attribute)
    {
        sendAttributeChangedEvent(sourceId, nodeId, ElementType.NODE, attribute, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.REMOVE, null, null);
    }

    public void sendNodeAttributeRemoved(String sourceId, long timeId, String nodeId, String attribute)
    {
        sendAttributeChangedEvent(sourceId, timeId, nodeId, ElementType.NODE, attribute, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.REMOVE, null, null);
    }

    public void sendAttributeChangedEvent(String sourceId, String eltId, ElementType eltType, String attribute, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent event, Object oldValue, Object newValue)
    {
        sendAttributeChangedEvent(sourceId, sourceTime.newEvent(), eltId, eltType, attribute, event, oldValue, newValue);
    }

    public void sendAttributeChangedEvent(String sourceId, long timeId, String eltId, ElementType eltType, String attribute, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent event, 
            Object oldValue, Object newValue)
    {
        if(!eventProcessing)
        {
            eventProcessing = true;
            manageEvents();
            if(event == org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD)
            {
                if(eltType == ElementType.NODE)
                {
                    for(int i = 0; i < attrSinks.size(); i++)
                        ((AttributeSink)attrSinks.get(i)).nodeAttributeAdded(sourceId, timeId, eltId, attribute, newValue);

                } else
                if(eltType == ElementType.EDGE)
                {
                    for(int i = 0; i < attrSinks.size(); i++)
                        ((AttributeSink)attrSinks.get(i)).edgeAttributeAdded(sourceId, timeId, eltId, attribute, newValue);

                } else
                {
                    for(int i = 0; i < attrSinks.size(); i++)
                        ((AttributeSink)attrSinks.get(i)).graphAttributeAdded(sourceId, timeId, attribute, newValue);

                }
            } else
            if(event == org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.REMOVE)
            {
                if(eltType == ElementType.NODE)
                {
                    for(int i = 0; i < attrSinks.size(); i++)
                        ((AttributeSink)attrSinks.get(i)).nodeAttributeRemoved(sourceId, timeId, eltId, attribute);

                } else
                if(eltType == ElementType.EDGE)
                {
                    for(int i = 0; i < attrSinks.size(); i++)
                        ((AttributeSink)attrSinks.get(i)).edgeAttributeRemoved(sourceId, timeId, eltId, attribute);

                } else
                {
                    for(int i = 0; i < attrSinks.size(); i++)
                        ((AttributeSink)attrSinks.get(i)).graphAttributeRemoved(sourceId, timeId, attribute);

                }
            } else
            if(eltType == ElementType.NODE)
            {
                for(int i = 0; i < attrSinks.size(); i++)
                    ((AttributeSink)attrSinks.get(i)).nodeAttributeChanged(sourceId, timeId, eltId, attribute, oldValue, newValue);

            } else
            if(eltType == ElementType.EDGE)
            {
                for(int i = 0; i < attrSinks.size(); i++)
                    ((AttributeSink)attrSinks.get(i)).edgeAttributeChanged(sourceId, timeId, eltId, attribute, oldValue, newValue);

            } else
            {
                for(int i = 0; i < attrSinks.size(); i++)
                    ((AttributeSink)attrSinks.get(i)).graphAttributeChanged(sourceId, timeId, attribute, oldValue, newValue);

            }
            manageEvents();
            eventProcessing = false;
        } else
        {
            eventQueue.add(new AttributeChangedEvent(sourceId, timeId, eltId, eltType, attribute, event, oldValue, newValue));
        }
    }

    protected void manageEvents()
    {
        if(eventProcessing)
            for(; !eventQueue.isEmpty(); ((GraphEvent)eventQueue.remove()).trigger());
    }

    protected ArrayList attrSinks;
    protected ArrayList eltsSinks;
    protected LinkedList eventQueue;
    protected boolean eventProcessing;
    protected String sourceId;
    protected SourceTime sourceTime;
}
