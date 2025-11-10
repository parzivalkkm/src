// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GraphDiff.java

package org.graphstream.util;

import java.io.*;
import java.lang.reflect.Array;
import java.util.*;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.graphstream.graph.*;
import org.graphstream.graph.implementations.AdjacencyListGraph;
import org.graphstream.stream.Sink;
import org.graphstream.stream.file.FileSinkDGS;
import org.graphstream.stream.file.FileSourceDGS;

public class GraphDiff
{
    private class Bridge
        implements Sink
    {

        void end()
        {
            g.removeSink(this);
        }

        public void graphAttributeAdded(String sourceId, long timeId, String attribute, Object value)
        {
            Event e = new AttributeAdded(ElementType.GRAPH, null, attribute, value);
            events.add(e);
        }

        public void graphAttributeChanged(String sourceId, long timeId, String attribute, Object oldValue, Object newValue)
        {
            Event e = new AttributeChanged(ElementType.GRAPH, null, attribute, newValue, g.getAttribute(attribute));
            events.add(e);
        }

        public void graphAttributeRemoved(String sourceId, long timeId, String attribute)
        {
            Event e = new AttributeRemoved(ElementType.GRAPH, null, attribute, g.getAttribute(attribute));
            events.add(e);
        }

        public void nodeAttributeAdded(String sourceId, long timeId, String nodeId, String attribute, Object value)
        {
            Event e = new AttributeAdded(ElementType.NODE, nodeId, attribute, value);
            events.add(e);
        }

        public void nodeAttributeChanged(String sourceId, long timeId, String nodeId, String attribute, Object oldValue, Object newValue)
        {
            Event e = new AttributeChanged(ElementType.NODE, nodeId, attribute, newValue, g.getNode(nodeId).getAttribute(attribute));
            events.add(e);
        }

        public void nodeAttributeRemoved(String sourceId, long timeId, String nodeId, String attribute)
        {
            Event e = new AttributeRemoved(ElementType.NODE, nodeId, attribute, g.getNode(nodeId).getAttribute(attribute));
            events.add(e);
        }

        public void edgeAttributeAdded(String sourceId, long timeId, String edgeId, String attribute, Object value)
        {
            Event e = new AttributeAdded(ElementType.EDGE, edgeId, attribute, value);
            events.add(e);
        }

        public void edgeAttributeChanged(String sourceId, long timeId, String edgeId, String attribute, Object oldValue, Object newValue)
        {
            Event e = new AttributeChanged(ElementType.EDGE, edgeId, attribute, newValue, g.getEdge(edgeId).getAttribute(attribute));
            events.add(e);
        }

        public void edgeAttributeRemoved(String sourceId, long timeId, String edgeId, String attribute)
        {
            Event e = new AttributeRemoved(ElementType.EDGE, edgeId, attribute, g.getEdge(edgeId).getAttribute(attribute));
            events.add(e);
        }

        public void nodeAdded(String sourceId, long timeId, String nodeId)
        {
            Event e = new NodeAdded(nodeId);
            events.add(e);
        }

        public void nodeRemoved(String sourceId, long timeId, String nodeId)
        {
            Node n = g.getNode(nodeId);
            String key;
            for(Iterator i$ = n.getAttributeKeySet().iterator(); i$.hasNext(); nodeAttributeRemoved(sourceId, timeId, nodeId, key))
                key = (String)i$.next();

            Event e = new NodeRemoved(nodeId);
            events.add(e);
        }

        public void edgeAdded(String sourceId, long timeId, String edgeId, String fromNodeId, String toNodeId, boolean directed)
        {
            Event e = new EdgeAdded(edgeId, fromNodeId, toNodeId, directed);
            events.add(e);
        }

        public void edgeRemoved(String sourceId, long timeId, String edgeId)
        {
            Edge edge = g.getEdge(edgeId);
            String key;
            for(Iterator i$ = edge.getAttributeKeySet().iterator(); i$.hasNext(); edgeAttributeRemoved(sourceId, timeId, edgeId, key))
                key = (String)i$.next();

            Event e = new EdgeRemoved(edgeId, edge.getSourceNode().getId(), edge.getTargetNode().getId(), edge.isDirected());
            events.add(e);
        }

        public void graphCleared(String sourceId, long timeId)
        {
            Event e = new GraphCleared(g);
            events.add(e);
        }

        public void stepBegins(String sourceId, long timeId, double step)
        {
            Event e = new StepBegins(g.getStep(), step);
            events.add(e);
        }

        Graph g;
        final GraphDiff this$0;

        Bridge(Graph g)
        {
            this$0 = GraphDiff.this;
            super();
            this.g = g;
            g.addSink(this);
        }
    }

    protected class GraphCleared extends Event
    {

        public void apply(String sourceId, long timeId, Sink g)
        {
            g.graphCleared(sourceId, timeId);
        }

        public void reverse(String sourceId, long timeId, Sink g)
        {
            try
            {
                ByteArrayInputStream bytes = new ByteArrayInputStream(data);
                GZIPInputStream in = new GZIPInputStream(bytes);
                FileSourceDGS dgs = new FileSourceDGS();
                dgs.addSink(g);
                dgs.readAll(in);
                dgs.removeSink(g);
                in.close();
            }
            catch(IOException e)
            {
                e.printStackTrace();
            }
        }

        public String toString()
        {
            return "cl";
        }

        byte data[];
        final GraphDiff this$0;

        public GraphCleared(Graph g)
        {
            this$0 = GraphDiff.this;
            super();
            data = null;
            try
            {
                FileSinkDGS sink = new FileSinkDGS();
                ByteArrayOutputStream bytes = new ByteArrayOutputStream();
                GZIPOutputStream out = new GZIPOutputStream(bytes);
                sink.writeAll(g, out);
                out.flush();
                out.close();
                data = bytes.toByteArray();
            }
            catch(IOException e)
            {
                e.printStackTrace();
            }
        }
    }

    protected class StepBegins extends Event
    {

        public void apply(String sourceId, long timeId, Sink g)
        {
            g.stepBegins(sourceId, timeId, newStep);
        }

        public void reverse(String sourceId, long timeId, Sink g)
        {
            g.stepBegins(sourceId, timeId, oldStep);
        }

        public String toString()
        {
            return String.format("st %f", new Object[] {
                Double.valueOf(newStep)
            });
        }

        double newStep;
        double oldStep;
        final GraphDiff this$0;

        public StepBegins(double oldStep, double newStep)
        {
            this$0 = GraphDiff.this;
            super();
            this.newStep = newStep;
            this.oldStep = oldStep;
        }
    }

    protected class EdgeRemoved extends EdgeAdded
    {

        public void apply(String sourceId, long timeId, Sink g)
        {
            super.reverse(sourceId, timeId, g);
        }

        public void reverse(String sourceId, long timeId, Sink g)
        {
            super.apply(sourceId, timeId, g);
        }

        public String toString()
        {
            return String.format("de \"%s\"", new Object[] {
                edgeId
            });
        }

        final GraphDiff this$0;

        public EdgeRemoved(String edgeId, String source, String target, boolean directed)
        {
            this$0 = GraphDiff.this;
            super(edgeId, source, target, directed);
        }
    }

    protected class EdgeAdded extends Event
    {

        public void apply(String sourceId, long timeId, Sink g)
        {
            g.edgeAdded(sourceId, timeId, edgeId, source, target, directed);
        }

        public void reverse(String sourceId, long timeId, Sink g)
        {
            g.edgeRemoved(sourceId, timeId, edgeId);
        }

        public String toString()
        {
            return String.format("ae \"%s\" \"%s\" %s \"%s\"", new Object[] {
                edgeId, source, directed ? ">" : "--", target
            });
        }

        String edgeId;
        String source;
        String target;
        boolean directed;
        final GraphDiff this$0;

        public EdgeAdded(String edgeId, String source, String target, boolean directed)
        {
            this$0 = GraphDiff.this;
            super();
            this.edgeId = edgeId;
            this.source = source;
            this.target = target;
            this.directed = directed;
        }
    }

    protected class AttributeRemoved extends ElementEvent
    {

        public void apply(String sourceId, long timeId, Sink g)
        {
            static class _cls1
            {

                static final int $SwitchMap$org$graphstream$util$GraphDiff$ElementType[];

                static 
                {
                    $SwitchMap$org$graphstream$util$GraphDiff$ElementType = new int[ElementType.values().length];
                    try
                    {
                        $SwitchMap$org$graphstream$util$GraphDiff$ElementType[ElementType.NODE.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$util$GraphDiff$ElementType[ElementType.EDGE.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$util$GraphDiff$ElementType[ElementType.GRAPH.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError ex) { }
                }
            }

            switch(_cls1..SwitchMap.org.graphstream.util.GraphDiff.ElementType[type.ordinal()])
            {
            case 1: // '\001'
                g.nodeAttributeRemoved(sourceId, timeId, elementId, attrId);
                break;

            case 2: // '\002'
                g.edgeAttributeRemoved(sourceId, timeId, elementId, attrId);
                break;

            case 3: // '\003'
                g.graphAttributeRemoved(sourceId, timeId, attrId);
                break;
            }
        }

        public void reverse(String sourceId, long timeId, Sink g)
        {
            switch(_cls1..SwitchMap.org.graphstream.util.GraphDiff.ElementType[type.ordinal()])
            {
            case 1: // '\001'
                g.nodeAttributeAdded(sourceId, timeId, elementId, attrId, oldValue);
                break;

            case 2: // '\002'
                g.edgeAttributeAdded(sourceId, timeId, elementId, attrId, oldValue);
                break;

            case 3: // '\003'
                g.graphAttributeAdded(sourceId, timeId, attrId, oldValue);
                break;
            }
        }

        public String toString()
        {
            return String.format("%s -\"%s\":%s", new Object[] {
                toStringHeader(), attrId, toStringValue(oldValue)
            });
        }

        String attrId;
        Object oldValue;
        final GraphDiff this$0;

        public AttributeRemoved(ElementType type, String elementId, String attrId, Object oldValue)
        {
            this$0 = GraphDiff.this;
            super(type, elementId);
            this.attrId = attrId;
            this.oldValue = oldValue;
        }
    }

    protected class AttributeChanged extends ElementEvent
    {

        public void apply(String sourceId, long timeId, Sink g)
        {
            switch(_cls1..SwitchMap.org.graphstream.util.GraphDiff.ElementType[type.ordinal()])
            {
            case 1: // '\001'
                g.nodeAttributeChanged(sourceId, timeId, elementId, attrId, oldValue, newValue);
                break;

            case 2: // '\002'
                g.edgeAttributeChanged(sourceId, timeId, elementId, attrId, oldValue, newValue);
                break;

            case 3: // '\003'
                g.graphAttributeChanged(sourceId, timeId, attrId, oldValue, newValue);
                break;
            }
        }

        public void reverse(String sourceId, long timeId, Sink g)
        {
            switch(_cls1..SwitchMap.org.graphstream.util.GraphDiff.ElementType[type.ordinal()])
            {
            case 1: // '\001'
                g.nodeAttributeChanged(sourceId, timeId, elementId, attrId, newValue, oldValue);
                break;

            case 2: // '\002'
                g.edgeAttributeChanged(sourceId, timeId, elementId, attrId, newValue, oldValue);
                break;

            case 3: // '\003'
                g.graphAttributeChanged(sourceId, timeId, attrId, newValue, oldValue);
                break;
            }
        }

        public String toString()
        {
            return String.format("%s \"%s\":%s", new Object[] {
                toStringHeader(), attrId, toStringValue(newValue)
            });
        }

        String attrId;
        Object newValue;
        Object oldValue;
        final GraphDiff this$0;

        public AttributeChanged(ElementType type, String elementId, String attrId, Object newValue, Object oldValue)
        {
            this$0 = GraphDiff.this;
            super(type, elementId);
            this.attrId = attrId;
            this.newValue = newValue;
            this.oldValue = oldValue;
            if(newValue != null && newValue.getClass().isArray() && Array.getLength(newValue) > 0)
            {
                Object o = Array.newInstance(Array.get(newValue, 0).getClass(), Array.getLength(newValue));
                for(int i = 0; i < Array.getLength(newValue); i++)
                    Array.set(o, i, Array.get(newValue, i));

                this.newValue = o;
            }
            if(oldValue != null && oldValue.getClass().isArray() && Array.getLength(oldValue) > 0)
            {
                Object o = Array.newInstance(Array.get(oldValue, 0).getClass(), Array.getLength(oldValue));
                for(int i = 0; i < Array.getLength(oldValue); i++)
                    Array.set(o, i, Array.get(oldValue, i));

                this.oldValue = o;
            }
        }
    }

    protected class AttributeAdded extends ElementEvent
    {

        public void apply(String sourceId, long timeId, Sink g)
        {
            switch(_cls1..SwitchMap.org.graphstream.util.GraphDiff.ElementType[type.ordinal()])
            {
            case 1: // '\001'
                g.nodeAttributeAdded(sourceId, timeId, elementId, attrId, value);
                break;

            case 2: // '\002'
                g.edgeAttributeAdded(sourceId, timeId, elementId, attrId, value);
                break;

            case 3: // '\003'
                g.graphAttributeAdded(sourceId, timeId, attrId, value);
                break;
            }
        }

        public void reverse(String sourceId, long timeId, Sink g)
        {
            switch(_cls1..SwitchMap.org.graphstream.util.GraphDiff.ElementType[type.ordinal()])
            {
            case 1: // '\001'
                g.nodeAttributeRemoved(sourceId, timeId, elementId, attrId);
                break;

            case 2: // '\002'
                g.edgeAttributeRemoved(sourceId, timeId, elementId, attrId);
                break;

            case 3: // '\003'
                g.graphAttributeRemoved(sourceId, timeId, attrId);
                break;
            }
        }

        public String toString()
        {
            return String.format("%s +\"%s\":%s", new Object[] {
                toStringHeader(), attrId, toStringValue(value)
            });
        }

        String attrId;
        Object value;
        final GraphDiff this$0;

        public AttributeAdded(ElementType type, String elementId, String attrId, Object value)
        {
            this$0 = GraphDiff.this;
            super(type, elementId);
            this.attrId = attrId;
            this.value = value;
            if(value != null && value.getClass().isArray() && Array.getLength(value) > 0)
            {
                Object o = Array.newInstance(Array.get(value, 0).getClass(), Array.getLength(value));
                for(int i = 0; i < Array.getLength(value); i++)
                    Array.set(o, i, Array.get(value, i));

                this.value = o;
            }
        }
    }

    protected abstract class ElementEvent extends Event
    {

        protected Element getElement(Graph g)
        {
            Element e;
            switch(_cls1..SwitchMap.org.graphstream.util.GraphDiff.ElementType[type.ordinal()])
            {
            case 1: // '\001'
                e = g.getNode(elementId);
                break;

            case 2: // '\002'
                e = g.getEdge(elementId);
                break;

            case 3: // '\003'
                e = g;
                break;

            default:
                e = null;
                break;
            }
            if(e == null)
                throw new ElementNotFoundException();
            else
                return e;
        }

        protected String toStringHeader()
        {
            String header;
            switch(_cls1..SwitchMap.org.graphstream.util.GraphDiff.ElementType[type.ordinal()])
            {
            case 1: // '\001'
                header = "cn";
                break;

            case 2: // '\002'
                header = "ce";
                break;

            case 3: // '\003'
                header = "cg";
                break;

            default:
                header = "??";
                break;
            }
            return String.format("%s \"%s\"", new Object[] {
                header, elementId
            });
        }

        protected String toStringValue(Object o)
        {
            if(o == null)
                return "null";
            if(o instanceof String)
                return (new StringBuilder()).append("\"").append(o.toString()).append("\"").toString();
            if(o instanceof Number)
                return o.toString();
            else
                return o.toString();
        }

        ElementType type;
        String elementId;
        final GraphDiff this$0;

        protected ElementEvent(ElementType type, String elementId)
        {
            this$0 = GraphDiff.this;
            super();
            this.type = type;
            this.elementId = elementId;
        }
    }

    protected class NodeRemoved extends NodeAdded
    {

        public void apply(String sourceId, long timeId, Sink g)
        {
            super.reverse(sourceId, timeId, g);
        }

        public void reverse(String sourceId, long timeId, Sink g)
        {
            super.apply(sourceId, timeId, g);
        }

        public String toString()
        {
            return String.format("dn \"%s\"", new Object[] {
                nodeId
            });
        }

        final GraphDiff this$0;

        public NodeRemoved(String nodeId)
        {
            this$0 = GraphDiff.this;
            super(nodeId);
        }
    }

    protected class NodeAdded extends Event
    {

        public void apply(String sourceId, long timeId, Sink g)
        {
            g.nodeAdded(sourceId, timeId, nodeId);
        }

        public void reverse(String sourceId, long timeId, Sink g)
        {
            g.nodeRemoved(sourceId, timeId, nodeId);
        }

        public String toString()
        {
            return String.format("an \"%s\"", new Object[] {
                nodeId
            });
        }

        String nodeId;
        final GraphDiff this$0;

        public NodeAdded(String nodeId)
        {
            this$0 = GraphDiff.this;
            super();
            this.nodeId = nodeId;
        }
    }

    protected abstract class Event
    {

        abstract void apply(String s, long l, Sink sink);

        abstract void reverse(String s, long l, Sink sink);

        final GraphDiff this$0;

        protected Event()
        {
            this$0 = GraphDiff.this;
            super();
        }
    }

    protected static final class ElementType extends Enum
    {

        public static ElementType[] values()
        {
            return (ElementType[])$VALUES.clone();
        }

        public static ElementType valueOf(String name)
        {
            return (ElementType)Enum.valueOf(org/graphstream/util/GraphDiff$ElementType, name);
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


    public GraphDiff()
    {
        events = new LinkedList();
        bridge = null;
    }

    public GraphDiff(Graph g1, Graph g2)
    {
        this();
        if(g2.getNodeCount() == 0 && g2.getEdgeCount() == 0 && g2.getAttributeCount() == 0 && (g1.getNodeCount() > 0 || g1.getEdgeCount() > 0))
        {
            events.add(new GraphCleared(g1));
        } else
        {
            for(int idx = 0; idx < g2.getNodeCount(); idx++)
            {
                Node n2 = g2.getNode(idx);
                Node n1 = g1.getNode(n2.getId());
                if(n1 == null)
                    events.add(new NodeAdded(n2.getId()));
                attributeDiff(ElementType.NODE, n1, n2);
            }

            for(int idx = 0; idx < g1.getNodeCount(); idx++)
            {
                Node n1 = g1.getNode(idx);
                Node n2 = g2.getNode(n1.getId());
                if(n2 == null)
                {
                    attributeDiff(ElementType.NODE, n1, n2);
                    events.add(new NodeRemoved(n1.getId()));
                }
            }

            for(int idx = 0; idx < g2.getEdgeCount(); idx++)
            {
                Edge e2 = g2.getEdge(idx);
                Edge e1 = g1.getEdge(e2.getId());
                if(e1 == null)
                    events.add(new EdgeAdded(e2.getId(), e2.getSourceNode().getId(), e2.getTargetNode().getId(), e2.isDirected()));
                attributeDiff(ElementType.EDGE, e1, e2);
            }

            for(int idx = 0; idx < g1.getEdgeCount(); idx++)
            {
                Edge e1 = g1.getEdge(idx);
                Edge e2 = g2.getEdge(e1.getId());
                if(e2 == null)
                {
                    attributeDiff(ElementType.EDGE, e1, e2);
                    events.add(new EdgeRemoved(e1.getId(), e1.getSourceNode().getId(), e1.getTargetNode().getId(), e1.isDirected()));
                }
            }

            attributeDiff(ElementType.GRAPH, g1, g2);
        }
    }

    public void start(Graph g)
    {
        if(bridge != null)
            end();
        bridge = new Bridge(g);
    }

    public void end()
    {
        if(bridge != null)
        {
            bridge.end();
            bridge = null;
        }
    }

    public void reset()
    {
        events.clear();
    }

    public void apply(Sink g1)
    {
        String sourceId = String.format("GraphDiff@%x", new Object[] {
            Long.valueOf(System.nanoTime())
        });
        apply(sourceId, g1);
    }

    public void apply(String sourceId, Sink g1)
    {
        for(int i = 0; i < events.size(); i++)
            ((Event)events.get(i)).apply(sourceId, i, g1);

    }

    public void reverse(Sink g2)
    {
        String sourceId = String.format("GraphDiff@%x", new Object[] {
            Long.valueOf(System.nanoTime())
        });
        reverse(sourceId, g2);
    }

    public void reverse(String sourceId, Sink g2)
    {
        for(int i = events.size() - 1; i >= 0; i--)
            ((Event)events.get(i)).reverse(sourceId, (events.size() + 1) - i, g2);

    }

    private void attributeDiff(ElementType type, Element e1, Element e2)
    {
        if(e1 == null && e2 == null)
            return;
        if(e1 == null)
        {
            String key;
            for(Iterator i$ = e2.getAttributeKeySet().iterator(); i$.hasNext(); events.add(new AttributeAdded(type, e2.getId(), key, e2.getAttribute(key))))
                key = (String)i$.next();

        } else
        if(e2 == null)
        {
            String key;
            for(Iterator i$ = e1.getAttributeKeySet().iterator(); i$.hasNext(); events.add(new AttributeRemoved(type, e1.getId(), key, e1.getAttribute(key))))
                key = (String)i$.next();

        } else
        {
            Iterator i$ = e2.getAttributeKeySet().iterator();
            do
            {
                if(!i$.hasNext())
                    break;
                String key = (String)i$.next();
                if(e1.hasAttribute(key))
                {
                    Object o1 = e1.getAttribute(key);
                    Object o2 = e2.getAttribute(key);
                    if(o1 != null ? !o1.equals(o2) : o2 != null)
                        events.add(new AttributeChanged(type, e1.getId(), key, o2, o1));
                } else
                {
                    events.add(new AttributeAdded(type, e1.getId(), key, e2.getAttribute(key)));
                }
            } while(true);
            i$ = e1.getAttributeKeySet().iterator();
            do
            {
                if(!i$.hasNext())
                    break;
                String key = (String)i$.next();
                if(!e2.hasAttribute(key))
                    events.add(new AttributeRemoved(type, e1.getId(), key, e1.getAttribute(key)));
            } while(true);
        }
    }

    public String toString()
    {
        StringBuilder buffer = new StringBuilder();
        for(int i = 0; i < events.size(); i++)
            buffer.append(((Event)events.get(i)).toString()).append("\n");

        return buffer.toString();
    }

    public static transient void main(String args[])
        throws Exception
    {
        Graph g1 = new AdjacencyListGraph("g1");
        Graph g2 = new AdjacencyListGraph("g2");
        Node a1 = g1.addNode("A");
        a1.addAttribute("attr1", new Object[] {
            "test"
        });
        a1.addAttribute("attr2", new Object[] {
            Double.valueOf(10D)
        });
        a1.addAttribute("attr3", new Object[] {
            Integer.valueOf(12)
        });
        Node a2 = g2.addNode("A");
        a2.addAttribute("attr1", new Object[] {
            "test1"
        });
        a2.addAttribute("attr2", new Object[] {
            Double.valueOf(10D)
        });
        g2.addNode("B");
        g2.addNode("C");
        GraphDiff diff = new GraphDiff(g2, g1);
        System.out.println(diff);
    }

    private Bridge bridge;
    private final LinkedList events;

}
