// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ThreadProxyPipe.java

package org.graphstream.stream.thread;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Logger;
import org.graphstream.graph.Graph;
import org.graphstream.stream.*;

public class ThreadProxyPipe extends SourceBase
    implements ProxyPipe
{
    protected static final class GraphEvents extends Enum
    {

        public static GraphEvents[] values()
        {
            return (GraphEvents[])$VALUES.clone();
        }

        public static GraphEvents valueOf(String name)
        {
            return (GraphEvents)Enum.valueOf(org/graphstream/stream/thread/ThreadProxyPipe$GraphEvents, name);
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


    public ThreadProxyPipe()
    {
        unregisterWhenPossible = false;
        events = new LinkedList();
        eventsData = new LinkedList();
        lock = new ReentrantLock();
        notEmpty = lock.newCondition();
        from = "<in>";
        input = null;
    }

    /**
     * @deprecated Method ThreadProxyPipe is deprecated
     */

    public ThreadProxyPipe(Source input)
    {
        this(input, null, input instanceof Replayable);
    }

    /**
     * @deprecated Method ThreadProxyPipe is deprecated
     */

    public ThreadProxyPipe(Source input, boolean replay)
    {
        this(input, null, replay);
    }

    /**
     * @deprecated Method ThreadProxyPipe is deprecated
     */

    public ThreadProxyPipe(Source input, Sink initialListener, boolean replay)
    {
        this();
        if(initialListener != null)
            addSink(initialListener);
        init(input, replay);
    }

    public void init()
    {
        init(null, false);
    }

    public void init(Source source)
    {
        init(source, source instanceof Replayable);
    }

    public void init(Source source, boolean replay)
    {
        lock.lock();
        if(input != null)
            input.removeSink(this);
        input = source;
        events.clear();
        eventsData.clear();
        lock.unlock();
        break MISSING_BLOCK_LABEL_63;
        Exception exception;
        exception;
        lock.unlock();
        throw exception;
        if(source != null)
        {
            if(source instanceof Graph)
                from = ((Graph)source).getId();
            input.addSink(this);
            if(replay && (source instanceof Replayable))
            {
                Replayable r = (Replayable)source;
                org.graphstream.stream.Replayable.Controller rc = r.getReplayController();
                rc.addSink(this);
                rc.replay();
            }
        }
        return;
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
        GraphEvents e;
        Object data[];
        e = null;
        data = null;
_L2:
        lock.lock();
        e = (GraphEvents)events.poll();
        data = (Object[])eventsData.poll();
        lock.unlock();
        break MISSING_BLOCK_LABEL_53;
        Exception exception;
        exception;
        lock.unlock();
        throw exception;
        if(e != null)
            processMessage(e, data);
        if(e == null)
            return;
        if(true) goto _L2; else goto _L1
_L1:
    }

    public void blockingPump()
        throws InterruptedException
    {
        blockingPump(0L);
    }

    public void blockingPump(long timeout)
        throws InterruptedException
    {
        lock.lock();
        if(timeout > 0L)
            for(; events.size() == 0; notEmpty.await(timeout, TimeUnit.MILLISECONDS));
        else
            for(; events.size() == 0; notEmpty.await());
        lock.unlock();
        break MISSING_BLOCK_LABEL_84;
        Exception exception;
        exception;
        lock.unlock();
        throw exception;
_L2:
        lock.lock();
        GraphEvents e;
        Object data[];
        e = (GraphEvents)events.poll();
        data = (Object[])eventsData.poll();
        lock.unlock();
        break MISSING_BLOCK_LABEL_136;
        Exception exception1;
        exception1;
        lock.unlock();
        throw exception1;
        if(e != null)
            processMessage(e, data);
        if(e == null)
            return;
        if(true) goto _L2; else goto _L1
_L1:
    }

    public boolean hasPostRemaining()
    {
        boolean r;
        r = true;
        lock.lock();
        r = events.size() > 0;
        lock.unlock();
        break MISSING_BLOCK_LABEL_45;
        Exception exception;
        exception;
        lock.unlock();
        throw exception;
        return r;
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

    protected transient void post(GraphEvents e, Object data[])
    {
        lock.lock();
        events.add(e);
        eventsData.add(((Object) (data)));
        notEmpty.signal();
        lock.unlock();
        break MISSING_BLOCK_LABEL_54;
        Exception exception;
        exception;
        lock.unlock();
        throw exception;
    }

    public void edgeAttributeAdded(String graphId, long timeId, String edgeId, String attribute, Object value)
    {
        if(maybeUnregister())
        {
            return;
        } else
        {
            post(GraphEvents.ADD_EDGE_ATTR, new Object[] {
                graphId, Long.valueOf(timeId), edgeId, attribute, value
            });
            return;
        }
    }

    public void edgeAttributeChanged(String graphId, long timeId, String edgeId, String attribute, Object oldValue, Object newValue)
    {
        if(maybeUnregister())
        {
            return;
        } else
        {
            post(GraphEvents.CHG_EDGE_ATTR, new Object[] {
                graphId, Long.valueOf(timeId), edgeId, attribute, oldValue, newValue
            });
            return;
        }
    }

    public void edgeAttributeRemoved(String graphId, long timeId, String edgeId, String attribute)
    {
        if(maybeUnregister())
        {
            return;
        } else
        {
            post(GraphEvents.DEL_EDGE_ATTR, new Object[] {
                graphId, Long.valueOf(timeId), edgeId, attribute
            });
            return;
        }
    }

    public void graphAttributeAdded(String graphId, long timeId, String attribute, Object value)
    {
        if(maybeUnregister())
        {
            return;
        } else
        {
            post(GraphEvents.ADD_GRAPH_ATTR, new Object[] {
                graphId, Long.valueOf(timeId), attribute, value
            });
            return;
        }
    }

    public void graphAttributeChanged(String graphId, long timeId, String attribute, Object oldValue, Object newValue)
    {
        if(maybeUnregister())
        {
            return;
        } else
        {
            post(GraphEvents.CHG_GRAPH_ATTR, new Object[] {
                graphId, Long.valueOf(timeId), attribute, oldValue, newValue
            });
            return;
        }
    }

    public void graphAttributeRemoved(String graphId, long timeId, String attribute)
    {
        if(maybeUnregister())
        {
            return;
        } else
        {
            post(GraphEvents.DEL_GRAPH_ATTR, new Object[] {
                graphId, Long.valueOf(timeId), attribute
            });
            return;
        }
    }

    public void nodeAttributeAdded(String graphId, long timeId, String nodeId, String attribute, Object value)
    {
        if(maybeUnregister())
        {
            return;
        } else
        {
            post(GraphEvents.ADD_NODE_ATTR, new Object[] {
                graphId, Long.valueOf(timeId), nodeId, attribute, value
            });
            return;
        }
    }

    public void nodeAttributeChanged(String graphId, long timeId, String nodeId, String attribute, Object oldValue, Object newValue)
    {
        if(maybeUnregister())
        {
            return;
        } else
        {
            post(GraphEvents.CHG_NODE_ATTR, new Object[] {
                graphId, Long.valueOf(timeId), nodeId, attribute, oldValue, newValue
            });
            return;
        }
    }

    public void nodeAttributeRemoved(String graphId, long timeId, String nodeId, String attribute)
    {
        if(maybeUnregister())
        {
            return;
        } else
        {
            post(GraphEvents.DEL_NODE_ATTR, new Object[] {
                graphId, Long.valueOf(timeId), nodeId, attribute
            });
            return;
        }
    }

    public void edgeAdded(String graphId, long timeId, String edgeId, String fromNodeId, String toNodeId, boolean directed)
    {
        if(maybeUnregister())
        {
            return;
        } else
        {
            post(GraphEvents.ADD_EDGE, new Object[] {
                graphId, Long.valueOf(timeId), edgeId, fromNodeId, toNodeId, Boolean.valueOf(directed)
            });
            return;
        }
    }

    public void edgeRemoved(String graphId, long timeId, String edgeId)
    {
        if(maybeUnregister())
        {
            return;
        } else
        {
            post(GraphEvents.DEL_EDGE, new Object[] {
                graphId, Long.valueOf(timeId), edgeId
            });
            return;
        }
    }

    public void graphCleared(String graphId, long timeId)
    {
        if(maybeUnregister())
        {
            return;
        } else
        {
            post(GraphEvents.CLEARED, new Object[] {
                graphId, Long.valueOf(timeId)
            });
            return;
        }
    }

    public void nodeAdded(String graphId, long timeId, String nodeId)
    {
        if(maybeUnregister())
        {
            return;
        } else
        {
            post(GraphEvents.ADD_NODE, new Object[] {
                graphId, Long.valueOf(timeId), nodeId
            });
            return;
        }
    }

    public void nodeRemoved(String graphId, long timeId, String nodeId)
    {
        if(maybeUnregister())
        {
            return;
        } else
        {
            post(GraphEvents.DEL_NODE, new Object[] {
                graphId, Long.valueOf(timeId), nodeId
            });
            return;
        }
    }

    public void stepBegins(String graphId, long timeId, double step)
    {
        if(maybeUnregister())
        {
            return;
        } else
        {
            post(GraphEvents.STEP, new Object[] {
                graphId, Long.valueOf(timeId), Double.valueOf(step)
            });
            return;
        }
    }

    protected void processMessage(GraphEvents e, Object data[])
    {
        static class _cls1
        {

            static final int $SwitchMap$org$graphstream$stream$thread$ThreadProxyPipe$GraphEvents[];

            static 
            {
                $SwitchMap$org$graphstream$stream$thread$ThreadProxyPipe$GraphEvents = new int[GraphEvents.values().length];
                try
                {
                    $SwitchMap$org$graphstream$stream$thread$ThreadProxyPipe$GraphEvents[GraphEvents.ADD_NODE.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$thread$ThreadProxyPipe$GraphEvents[GraphEvents.DEL_NODE.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$thread$ThreadProxyPipe$GraphEvents[GraphEvents.ADD_EDGE.ordinal()] = 3;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$thread$ThreadProxyPipe$GraphEvents[GraphEvents.DEL_EDGE.ordinal()] = 4;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$thread$ThreadProxyPipe$GraphEvents[GraphEvents.STEP.ordinal()] = 5;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$thread$ThreadProxyPipe$GraphEvents[GraphEvents.ADD_GRAPH_ATTR.ordinal()] = 6;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$thread$ThreadProxyPipe$GraphEvents[GraphEvents.CHG_GRAPH_ATTR.ordinal()] = 7;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$thread$ThreadProxyPipe$GraphEvents[GraphEvents.DEL_GRAPH_ATTR.ordinal()] = 8;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$thread$ThreadProxyPipe$GraphEvents[GraphEvents.ADD_EDGE_ATTR.ordinal()] = 9;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$thread$ThreadProxyPipe$GraphEvents[GraphEvents.CHG_EDGE_ATTR.ordinal()] = 10;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$thread$ThreadProxyPipe$GraphEvents[GraphEvents.DEL_EDGE_ATTR.ordinal()] = 11;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$thread$ThreadProxyPipe$GraphEvents[GraphEvents.ADD_NODE_ATTR.ordinal()] = 12;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$thread$ThreadProxyPipe$GraphEvents[GraphEvents.CHG_NODE_ATTR.ordinal()] = 13;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$thread$ThreadProxyPipe$GraphEvents[GraphEvents.DEL_NODE_ATTR.ordinal()] = 14;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$thread$ThreadProxyPipe$GraphEvents[GraphEvents.CLEARED.ordinal()] = 15;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        switch(_cls1..SwitchMap.org.graphstream.stream.thread.ThreadProxyPipe.GraphEvents[e.ordinal()])
        {
        case 1: // '\001'
        {
            String graphId = (String)data[0];
            Long timeId = (Long)data[1];
            String elementId = (String)data[2];
            sendNodeAdded(graphId, timeId.longValue(), elementId);
            break;
        }

        case 2: // '\002'
        {
            String graphId = (String)data[0];
            Long timeId = (Long)data[1];
            String elementId = (String)data[2];
            sendNodeRemoved(graphId, timeId.longValue(), elementId);
            break;
        }

        case 3: // '\003'
        {
            String graphId = (String)data[0];
            Long timeId = (Long)data[1];
            String elementId = (String)data[2];
            String fromId = (String)data[3];
            String toId = (String)data[4];
            boolean directed = ((Boolean)data[5]).booleanValue();
            sendEdgeAdded(graphId, timeId.longValue(), elementId, fromId, toId, directed);
            break;
        }

        case 4: // '\004'
        {
            String graphId = (String)data[0];
            Long timeId = (Long)data[1];
            String elementId = (String)data[2];
            sendEdgeRemoved(graphId, timeId.longValue(), elementId);
            break;
        }

        case 5: // '\005'
        {
            String graphId = (String)data[0];
            Long timeId = (Long)data[1];
            double step = ((Double)data[2]).doubleValue();
            sendStepBegins(graphId, timeId.longValue(), step);
            break;
        }

        case 6: // '\006'
        {
            String graphId = (String)data[0];
            Long timeId = (Long)data[1];
            String attribute = (String)data[2];
            Object newValue = data[3];
            sendGraphAttributeAdded(graphId, timeId.longValue(), attribute, newValue);
            break;
        }

        case 7: // '\007'
        {
            String graphId = (String)data[0];
            Long timeId = (Long)data[1];
            String attribute = (String)data[2];
            Object oldValue = data[3];
            Object newValue = data[4];
            sendGraphAttributeChanged(graphId, timeId.longValue(), attribute, oldValue, newValue);
            break;
        }

        case 8: // '\b'
        {
            String graphId = (String)data[0];
            Long timeId = (Long)data[1];
            String attribute = (String)data[2];
            sendGraphAttributeRemoved(graphId, timeId.longValue(), attribute);
            break;
        }

        case 9: // '\t'
        {
            String graphId = (String)data[0];
            Long timeId = (Long)data[1];
            String elementId = (String)data[2];
            String attribute = (String)data[3];
            Object newValue = data[4];
            sendEdgeAttributeAdded(graphId, timeId.longValue(), elementId, attribute, newValue);
            break;
        }

        case 10: // '\n'
        {
            String graphId = (String)data[0];
            Long timeId = (Long)data[1];
            String elementId = (String)data[2];
            String attribute = (String)data[3];
            Object oldValue = data[4];
            Object newValue = data[5];
            sendEdgeAttributeChanged(graphId, timeId.longValue(), elementId, attribute, oldValue, newValue);
            break;
        }

        case 11: // '\013'
        {
            String graphId = (String)data[0];
            Long timeId = (Long)data[1];
            String elementId = (String)data[2];
            String attribute = (String)data[3];
            sendEdgeAttributeRemoved(graphId, timeId.longValue(), elementId, attribute);
            break;
        }

        case 12: // '\f'
        {
            String graphId = (String)data[0];
            Long timeId = (Long)data[1];
            String elementId = (String)data[2];
            String attribute = (String)data[3];
            Object newValue = data[4];
            sendNodeAttributeAdded(graphId, timeId.longValue(), elementId, attribute, newValue);
            break;
        }

        case 13: // '\r'
        {
            String graphId = (String)data[0];
            Long timeId = (Long)data[1];
            String elementId = (String)data[2];
            String attribute = (String)data[3];
            Object oldValue = data[4];
            Object newValue = data[5];
            sendNodeAttributeChanged(graphId, timeId.longValue(), elementId, attribute, oldValue, newValue);
            break;
        }

        case 14: // '\016'
        {
            String graphId = (String)data[0];
            Long timeId = (Long)data[1];
            String elementId = (String)data[2];
            String attribute = (String)data[3];
            sendNodeAttributeRemoved(graphId, timeId.longValue(), elementId, attribute);
            break;
        }

        case 15: // '\017'
        {
            String graphId = (String)data[0];
            Long timeId = (Long)data[1];
            sendGraphCleared(graphId, timeId.longValue());
            break;
        }

        default:
        {
            logger.warning(String.format("Unknown message %s.", new Object[] {
                e
            }));
            break;
        }
        }
    }

    private static final Logger logger = Logger.getLogger(org/graphstream/stream/thread/ThreadProxyPipe.getSimpleName());
    protected String id;
    protected String from;
    protected LinkedList events;
    protected LinkedList eventsData;
    protected ReentrantLock lock;
    protected Condition notEmpty;
    protected Source input;
    protected boolean unregisterWhenPossible;

}
