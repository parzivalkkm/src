// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ThreadProxyPipeOld.java

package org.graphstream.stream.thread;

import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.graphstream.graph.*;
import org.graphstream.stream.*;
import org.graphstream.stream.sync.SourceTime;
import org.miv.mbox.*;

// Referenced classes of package org.graphstream.stream.thread:
//            ThreadProxyPipe

/**
 * @deprecated Class ThreadProxyPipeOld is deprecated
 */

public class ThreadProxyPipeOld extends SourceBase
    implements ProxyPipe, MBoxListener
{
    protected static final class GraphEvents extends Enum
    {

        public static GraphEvents[] values()
        {
            return (GraphEvents[])$VALUES.clone();
        }

        public static GraphEvents valueOf(String name)
        {
            return (GraphEvents)Enum.valueOf(org/graphstream/stream/thread/ThreadProxyPipeOld$GraphEvents, name);
        }

        public static final GraphEvents ADD_NODE;
        public static final GraphEvents DEL_NODE;
        public static final GraphEvents ADD_EDGE;
        public static final GraphEvents DEL_EDGE;
        public static final GraphEvents STEP;
        public static final GraphEvents CLEARED;
        public static final GraphEvents ADD_GRAPH_ATTR;
        public static final GraphEvents CHG_GRAPH_ATTR;
        public static final GraphEvents DEL_GRAPH_ATTR;
        public static final GraphEvents ADD_NODE_ATTR;
        public static final GraphEvents CHG_NODE_ATTR;
        public static final GraphEvents DEL_NODE_ATTR;
        public static final GraphEvents ADD_EDGE_ATTR;
        public static final GraphEvents CHG_EDGE_ATTR;
        public static final GraphEvents DEL_EDGE_ATTR;
        private static final GraphEvents $VALUES[];

        static 
        {
            ADD_NODE = new GraphEvents("ADD_NODE", 0);
            DEL_NODE = new GraphEvents("DEL_NODE", 1);
            ADD_EDGE = new GraphEvents("ADD_EDGE", 2);
            DEL_EDGE = new GraphEvents("DEL_EDGE", 3);
            STEP = new GraphEvents("STEP", 4);
            CLEARED = new GraphEvents("CLEARED", 5);
            ADD_GRAPH_ATTR = new GraphEvents("ADD_GRAPH_ATTR", 6);
            CHG_GRAPH_ATTR = new GraphEvents("CHG_GRAPH_ATTR", 7);
            DEL_GRAPH_ATTR = new GraphEvents("DEL_GRAPH_ATTR", 8);
            ADD_NODE_ATTR = new GraphEvents("ADD_NODE_ATTR", 9);
            CHG_NODE_ATTR = new GraphEvents("CHG_NODE_ATTR", 10);
            DEL_NODE_ATTR = new GraphEvents("DEL_NODE_ATTR", 11);
            ADD_EDGE_ATTR = new GraphEvents("ADD_EDGE_ATTR", 12);
            CHG_EDGE_ATTR = new GraphEvents("CHG_EDGE_ATTR", 13);
            DEL_EDGE_ATTR = new GraphEvents("DEL_EDGE_ATTR", 14);
            $VALUES = (new GraphEvents[] {
                ADD_NODE, DEL_NODE, ADD_EDGE, DEL_EDGE, STEP, CLEARED, ADD_GRAPH_ATTR, CHG_GRAPH_ATTR, DEL_GRAPH_ATTR, ADD_NODE_ATTR, 
                CHG_NODE_ATTR, DEL_NODE_ATTR, ADD_EDGE_ATTR, CHG_EDGE_ATTR, DEL_EDGE_ATTR
            });
        }

        private GraphEvents(String s, int i)
        {
            super(s, i);
        }
    }


    public ThreadProxyPipeOld()
    {
        this((Source)null);
    }

    public ThreadProxyPipeOld(Source input)
    {
        this(input, ((MBox) (new MBoxStandalone())));
    }

    public ThreadProxyPipeOld(Source input, MBox sharedMBox)
    {
        unregisterWhenPossible = false;
        events = sharedMBox;
        from = "<in>";
        this.input = input;
        if(input != null)
            input.addSink(this);
        ((MBoxStandalone)events).addListener(this);
    }

    public ThreadProxyPipeOld(Graph inputGraph)
    {
        this(inputGraph, true);
    }

    public ThreadProxyPipeOld(Graph inputGraph, boolean replayGraph)
    {
        this(inputGraph, null, replayGraph);
    }

    public ThreadProxyPipeOld(Graph inputGraph, Sink firstListener, boolean replayGraph)
    {
        this(inputGraph, firstListener, replayGraph, ((MBox) (new MBoxStandalone())));
    }

    public ThreadProxyPipeOld(Graph inputGraph, Sink firstListener, boolean replayGraph, MBox sharedMBox)
    {
        unregisterWhenPossible = false;
        events = sharedMBox;
        from = inputGraph.getId();
        input = inputGraph;
        if(firstListener != null)
            addSink(firstListener);
        if(replayGraph)
            replayGraph(inputGraph);
        input.addSink(this);
        ((MBoxStandalone)events).addListener(this);
    }

    public String toString()
    {
        String dest = "nil";
        if(attrSinks.size() > 0)
            dest = ((AttributeSink)attrSinks.get(0)).toString();
        return String.format("thread-proxy(from %s to %s)", new Object[] {
            from, dest
        });
    }

    public void unregisterFromSource()
    {
        unregisterWhenPossible = true;
    }

    public void pump()
    {
        ((MBoxStandalone)events).processMessages();
    }

    public void blockingPump()
        throws InterruptedException
    {
        throw new UnsupportedOperationException();
    }

    public void blockingPump(long timeout)
        throws InterruptedException
    {
        throw new UnsupportedOperationException();
    }

    protected void replayGraph(Graph graph)
    {
        try
        {
            String graphId = "@replay";
            if(graph.getAttributeKeySet() != null)
            {
                String key;
                for(Iterator i$ = graph.getAttributeKeySet().iterator(); i$.hasNext(); events.post(from, new Object[] {
    GraphEvents.ADD_GRAPH_ATTR, graphId, Long.valueOf(sourceTime.newEvent()), key, graph.getAttribute(key)
}))
                    key = (String)i$.next();

            }
            Thread.yield();
            for(Iterator i$ = graph.iterator(); i$.hasNext(); Thread.yield())
            {
                Node node = (Node)i$.next();
                events.post(from, new Object[] {
                    GraphEvents.ADD_NODE, graphId, Long.valueOf(sourceTime.newEvent()), node.getId()
                });
                if(node.getAttributeKeySet() == null)
                    continue;
                String key;
                for(Iterator i$ = node.getAttributeKeySet().iterator(); i$.hasNext(); events.post(from, new Object[] {
    GraphEvents.ADD_NODE_ATTR, graphId, Long.valueOf(sourceTime.newEvent()), node.getId(), key, node.getAttribute(key)
}))
                    key = (String)i$.next();

            }

            for(Iterator i$ = graph.getEachEdge().iterator(); i$.hasNext(); Thread.yield())
            {
                Edge edge = (Edge)i$.next();
                events.post(from, new Object[] {
                    GraphEvents.ADD_EDGE, graphId, Long.valueOf(sourceTime.newEvent()), edge.getId(), edge.getSourceNode().getId(), edge.getTargetNode().getId(), Boolean.valueOf(edge.isDirected())
                });
                if(edge.getAttributeKeySet() != null)
                {
                    String key;
                    for(Iterator i$ = edge.getAttributeKeySet().iterator(); i$.hasNext(); events.post(from, new Object[] {
    GraphEvents.ADD_EDGE_ATTR, graphId, Long.valueOf(sourceTime.newEvent()), edge.getId(), key, edge.getAttribute(key)
}))
                        key = (String)i$.next();

                }
            }

        }
        catch(CannotPostException e)
        {
            logger.log(Level.WARNING, "Unable to post message to listeners.", e);
        }
    }

    protected boolean maybeUnregister()
    {
        if(unregisterWhenPossible)
        {
            if(input != null)
                input.removeSink(this);
            return true;
        } else
        {
            return false;
        }
    }

    public void edgeAttributeAdded(String graphId, long timeId, String edgeId, String attribute, Object value)
    {
        if(maybeUnregister())
            return;
        try
        {
            events.post(from, new Object[] {
                GraphEvents.ADD_EDGE_ATTR, graphId, Long.valueOf(timeId), edgeId, attribute, value
            });
        }
        catch(CannotPostException e)
        {
            e.printStackTrace();
        }
    }

    public void edgeAttributeChanged(String graphId, long timeId, String edgeId, String attribute, Object oldValue, Object newValue)
    {
        if(maybeUnregister())
            return;
        try
        {
            events.post(from, new Object[] {
                GraphEvents.CHG_EDGE_ATTR, graphId, Long.valueOf(timeId), edgeId, attribute, oldValue, newValue
            });
        }
        catch(CannotPostException e)
        {
            e.printStackTrace();
        }
    }

    public void edgeAttributeRemoved(String graphId, long timeId, String edgeId, String attribute)
    {
        if(maybeUnregister())
            return;
        try
        {
            events.post(from, new Object[] {
                GraphEvents.DEL_EDGE_ATTR, graphId, Long.valueOf(timeId), edgeId, attribute
            });
        }
        catch(CannotPostException e)
        {
            e.printStackTrace();
        }
    }

    public void graphAttributeAdded(String graphId, long timeId, String attribute, Object value)
    {
        if(maybeUnregister())
            return;
        try
        {
            events.post(from, new Object[] {
                GraphEvents.ADD_GRAPH_ATTR, graphId, Long.valueOf(timeId), attribute, value
            });
        }
        catch(CannotPostException e)
        {
            e.printStackTrace();
        }
    }

    public void graphAttributeChanged(String graphId, long timeId, String attribute, Object oldValue, Object newValue)
    {
        if(maybeUnregister())
            return;
        try
        {
            events.post(from, new Object[] {
                GraphEvents.CHG_GRAPH_ATTR, graphId, Long.valueOf(timeId), attribute, oldValue, newValue
            });
        }
        catch(CannotPostException e)
        {
            e.printStackTrace();
        }
    }

    public void graphAttributeRemoved(String graphId, long timeId, String attribute)
    {
        if(maybeUnregister())
            return;
        try
        {
            events.post(from, new Object[] {
                GraphEvents.DEL_GRAPH_ATTR, graphId, Long.valueOf(timeId), attribute
            });
        }
        catch(CannotPostException e)
        {
            e.printStackTrace();
        }
    }

    public void nodeAttributeAdded(String graphId, long timeId, String nodeId, String attribute, Object value)
    {
        if(maybeUnregister())
            return;
        try
        {
            events.post(from, new Object[] {
                GraphEvents.ADD_NODE_ATTR, graphId, Long.valueOf(timeId), nodeId, attribute, value
            });
        }
        catch(CannotPostException e)
        {
            e.printStackTrace();
        }
    }

    public void nodeAttributeChanged(String graphId, long timeId, String nodeId, String attribute, Object oldValue, Object newValue)
    {
        if(maybeUnregister())
            return;
        try
        {
            events.post(from, new Object[] {
                GraphEvents.CHG_NODE_ATTR, graphId, Long.valueOf(timeId), nodeId, attribute, oldValue, newValue
            });
        }
        catch(CannotPostException e)
        {
            e.printStackTrace();
        }
    }

    public void nodeAttributeRemoved(String graphId, long timeId, String nodeId, String attribute)
    {
        if(maybeUnregister())
            return;
        try
        {
            events.post(from, new Object[] {
                GraphEvents.DEL_NODE_ATTR, graphId, Long.valueOf(timeId), nodeId, attribute
            });
        }
        catch(CannotPostException e)
        {
            e.printStackTrace();
        }
    }

    public void edgeAdded(String graphId, long timeId, String edgeId, String fromNodeId, String toNodeId, boolean directed)
    {
        if(maybeUnregister())
            return;
        try
        {
            events.post(from, new Object[] {
                GraphEvents.ADD_EDGE, graphId, Long.valueOf(timeId), edgeId, fromNodeId, toNodeId, Boolean.valueOf(directed)
            });
        }
        catch(CannotPostException e)
        {
            e.printStackTrace();
        }
    }

    public void edgeRemoved(String graphId, long timeId, String edgeId)
    {
        if(maybeUnregister())
            return;
        try
        {
            events.post(from, new Object[] {
                GraphEvents.DEL_EDGE, graphId, Long.valueOf(timeId), edgeId
            });
        }
        catch(CannotPostException e)
        {
            e.printStackTrace();
        }
    }

    public void graphCleared(String graphId, long timeId)
    {
        if(maybeUnregister())
            return;
        try
        {
            events.post(from, new Object[] {
                GraphEvents.CLEARED, graphId, Long.valueOf(timeId)
            });
        }
        catch(CannotPostException e)
        {
            e.printStackTrace();
        }
    }

    public void nodeAdded(String graphId, long timeId, String nodeId)
    {
        if(maybeUnregister())
            return;
        try
        {
            events.post(from, new Object[] {
                GraphEvents.ADD_NODE, graphId, Long.valueOf(timeId), nodeId
            });
        }
        catch(CannotPostException e)
        {
            e.printStackTrace();
        }
    }

    public void nodeRemoved(String graphId, long timeId, String nodeId)
    {
        if(maybeUnregister())
            return;
        try
        {
            events.post(from, new Object[] {
                GraphEvents.DEL_NODE, graphId, Long.valueOf(timeId), nodeId
            });
        }
        catch(CannotPostException e)
        {
            e.printStackTrace();
        }
    }

    public void stepBegins(String graphId, long timeId, double step)
    {
        if(maybeUnregister())
            return;
        try
        {
            events.post(from, new Object[] {
                GraphEvents.STEP, graphId, Long.valueOf(timeId), Double.valueOf(step)
            });
        }
        catch(CannotPostException e)
        {
            e.printStackTrace();
        }
    }

    public void processMessage(String from, Object data[])
    {
        if(data[0].equals(GraphEvents.ADD_NODE))
        {
            String graphId = (String)data[1];
            Long timeId = (Long)data[2];
            String nodeId = (String)data[3];
            sendNodeAdded(graphId, timeId.longValue(), nodeId);
        } else
        if(data[0].equals(GraphEvents.DEL_NODE))
        {
            String graphId = (String)data[1];
            Long timeId = (Long)data[2];
            String nodeId = (String)data[3];
            sendNodeRemoved(graphId, timeId.longValue(), nodeId);
        } else
        if(data[0].equals(GraphEvents.ADD_EDGE))
        {
            String graphId = (String)data[1];
            Long timeId = (Long)data[2];
            String edgeId = (String)data[3];
            String fromId = (String)data[4];
            String toId = (String)data[5];
            boolean directed = ((Boolean)data[6]).booleanValue();
            sendEdgeAdded(graphId, timeId.longValue(), edgeId, fromId, toId, directed);
        } else
        if(data[0].equals(GraphEvents.DEL_EDGE))
        {
            String graphId = (String)data[1];
            Long timeId = (Long)data[2];
            String edgeId = (String)data[3];
            sendEdgeRemoved(graphId, timeId.longValue(), edgeId);
        } else
        if(data[0].equals(GraphEvents.STEP))
        {
            String graphId = (String)data[1];
            Long timeId = (Long)data[2];
            double step = ((Double)data[3]).doubleValue();
            sendStepBegins(graphId, timeId.longValue(), step);
        } else
        if(data[0].equals(GraphEvents.ADD_GRAPH_ATTR))
        {
            String graphId = (String)data[1];
            Long timeId = (Long)data[2];
            String attribute = (String)data[3];
            Object value = data[4];
            sendGraphAttributeAdded(graphId, timeId.longValue(), attribute, value);
        } else
        if(data[0].equals(GraphEvents.CHG_GRAPH_ATTR))
        {
            String graphId = (String)data[1];
            Long timeId = (Long)data[2];
            String attribute = (String)data[3];
            Object oldValue = data[4];
            Object newValue = data[5];
            sendGraphAttributeChanged(graphId, timeId.longValue(), attribute, oldValue, newValue);
        } else
        if(data[0].equals(GraphEvents.DEL_GRAPH_ATTR))
        {
            String graphId = (String)data[1];
            Long timeId = (Long)data[2];
            String attribute = (String)data[3];
            sendGraphAttributeRemoved(graphId, timeId.longValue(), attribute);
        } else
        if(data[0].equals(GraphEvents.ADD_EDGE_ATTR))
        {
            String graphId = (String)data[1];
            Long timeId = (Long)data[2];
            String edgeId = (String)data[3];
            String attribute = (String)data[4];
            Object value = data[5];
            sendEdgeAttributeAdded(graphId, timeId.longValue(), edgeId, attribute, value);
        } else
        if(data[0].equals(GraphEvents.CHG_EDGE_ATTR))
        {
            String graphId = (String)data[1];
            Long timeId = (Long)data[2];
            String edgeId = (String)data[3];
            String attribute = (String)data[4];
            Object oldValue = data[5];
            Object newValue = data[6];
            sendEdgeAttributeChanged(graphId, timeId.longValue(), edgeId, attribute, oldValue, newValue);
        } else
        if(data[0].equals(GraphEvents.DEL_EDGE_ATTR))
        {
            String graphId = (String)data[1];
            Long timeId = (Long)data[2];
            String edgeId = (String)data[3];
            String attribute = (String)data[4];
            sendEdgeAttributeRemoved(graphId, timeId.longValue(), edgeId, attribute);
        } else
        if(data[0].equals(GraphEvents.ADD_NODE_ATTR))
        {
            String graphId = (String)data[1];
            Long timeId = (Long)data[2];
            String nodeId = (String)data[3];
            String attribute = (String)data[4];
            Object value = data[5];
            sendNodeAttributeAdded(graphId, timeId.longValue(), nodeId, attribute, value);
        } else
        if(data[0].equals(GraphEvents.CHG_NODE_ATTR))
        {
            String graphId = (String)data[1];
            Long timeId = (Long)data[2];
            String nodeId = (String)data[3];
            String attribute = (String)data[4];
            Object oldValue = data[5];
            Object newValue = data[6];
            sendNodeAttributeChanged(graphId, timeId.longValue(), nodeId, attribute, oldValue, newValue);
        } else
        if(data[0].equals(GraphEvents.DEL_NODE_ATTR))
        {
            String graphId = (String)data[1];
            Long timeId = (Long)data[2];
            String nodeId = (String)data[3];
            String attribute = (String)data[4];
            sendNodeAttributeRemoved(graphId, timeId.longValue(), nodeId, attribute);
        } else
        if(data[0].equals(GraphEvents.CLEARED))
        {
            String graphId = (String)data[1];
            Long timeId = (Long)data[2];
            sendGraphCleared(graphId, timeId.longValue());
        } else
        {
            logger.warning(String.format("Unknown message %s.", new Object[] {
                data[0]
            }));
        }
    }

    private static final Logger logger = Logger.getLogger(org/graphstream/stream/thread/ThreadProxyPipe.getSimpleName());
    protected String id;
    protected String from;
    protected MBox events;
    protected Source input;
    protected boolean unregisterWhenPossible;

}
