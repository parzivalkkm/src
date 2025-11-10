// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GraphListeners.java

package org.graphstream.util;

import org.graphstream.graph.*;
import org.graphstream.graph.implementations.AbstractElement;
import org.graphstream.stream.Pipe;
import org.graphstream.stream.SourceBase;
import org.graphstream.stream.sync.SinkTime;
import org.graphstream.stream.sync.SourceTime;

public class GraphListeners extends SourceBase
    implements Pipe
{

    public GraphListeners(Graph g)
    {
        super(g.getId());
        sinkTime = new SinkTime();
        sourceTime.setSinkTime(sinkTime);
        passYourWay = false;
        this.g = g;
    }

    public long newEvent()
    {
        return sourceTime.newEvent();
    }

    public void sendAttributeChangedEvent(String eltId, org.graphstream.stream.SourceBase.ElementType eltType, String attribute, org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent event, Object oldValue, Object newValue)
    {
        if(passYourWay || attribute.charAt(0) == '.')
        {
            return;
        } else
        {
            sendAttributeChangedEvent(sourceId, newEvent(), eltId, eltType, attribute, event, oldValue, newValue);
            return;
        }
    }

    public void sendNodeAdded(String nodeId)
    {
        if(passYourWay)
        {
            return;
        } else
        {
            sendNodeAdded(sourceId, newEvent(), nodeId);
            return;
        }
    }

    public void sendNodeRemoved(String nodeId)
    {
        if(passYourWay)
        {
            return;
        } else
        {
            sendNodeRemoved(sourceId, newEvent(), nodeId);
            return;
        }
    }

    public void sendEdgeAdded(String edgeId, String source, String target, boolean directed)
    {
        if(passYourWay)
        {
            return;
        } else
        {
            sendEdgeAdded(sourceId, newEvent(), edgeId, source, target, directed);
            return;
        }
    }

    public void sendEdgeRemoved(String edgeId)
    {
        if(passYourWay)
        {
            return;
        } else
        {
            sendEdgeRemoved(sourceId, newEvent(), edgeId);
            return;
        }
    }

    public void sendGraphCleared()
    {
        if(passYourWay)
        {
            return;
        } else
        {
            sendGraphCleared(sourceId, newEvent());
            return;
        }
    }

    public void sendStepBegins(double step)
    {
        if(passYourWay)
        {
            return;
        } else
        {
            sendStepBegins(sourceId, newEvent(), step);
            return;
        }
    }

    public void edgeAttributeAdded(String sourceId, long timeId, String edgeId, String attribute, Object value)
    {
        Edge edge;
        if(!sinkTime.isNewEvent(sourceId, timeId))
            break MISSING_BLOCK_LABEL_83;
        edge = g.getEdge(edgeId);
        if(edge == null)
            break MISSING_BLOCK_LABEL_83;
        passYourWay = true;
        edge.addAttribute(attribute, new Object[] {
            value
        });
        passYourWay = false;
        break MISSING_BLOCK_LABEL_71;
        Exception exception;
        exception;
        passYourWay = false;
        throw exception;
        sendEdgeAttributeAdded(sourceId, timeId, edgeId, attribute, value);
    }

    public void edgeAttributeChanged(String sourceId, long timeId, String edgeId, String attribute, Object oldValue, Object newValue)
    {
        Edge edge;
        if(!sinkTime.isNewEvent(sourceId, timeId))
            break MISSING_BLOCK_LABEL_101;
        edge = g.getEdge(edgeId);
        if(edge == null)
            break MISSING_BLOCK_LABEL_101;
        passYourWay = true;
        if(oldValue == null)
            oldValue = edge.getAttribute(attribute);
        edge.changeAttribute(attribute, new Object[] {
            newValue
        });
        passYourWay = false;
        break MISSING_BLOCK_LABEL_87;
        Exception exception;
        exception;
        passYourWay = false;
        throw exception;
        sendEdgeAttributeChanged(sourceId, timeId, edgeId, attribute, oldValue, newValue);
    }

    public void edgeAttributeRemoved(String sourceId, long timeId, String edgeId, String attribute)
    {
        Edge edge;
        if(!sinkTime.isNewEvent(sourceId, timeId))
            break MISSING_BLOCK_LABEL_72;
        edge = g.getEdge(edgeId);
        if(edge == null)
            break MISSING_BLOCK_LABEL_72;
        sendEdgeAttributeRemoved(sourceId, timeId, edgeId, attribute);
        passYourWay = true;
        edge.removeAttribute(attribute);
        passYourWay = false;
        break MISSING_BLOCK_LABEL_72;
        Exception exception;
        exception;
        passYourWay = false;
        throw exception;
    }

    public void graphAttributeAdded(String sourceId, long timeId, String attribute, Object value)
    {
        if(!sinkTime.isNewEvent(sourceId, timeId))
            break MISSING_BLOCK_LABEL_65;
        passYourWay = true;
        g.addAttribute(attribute, new Object[] {
            value
        });
        passYourWay = false;
        break MISSING_BLOCK_LABEL_55;
        Exception exception;
        exception;
        passYourWay = false;
        throw exception;
        sendGraphAttributeAdded(sourceId, timeId, attribute, value);
    }

    public void graphAttributeChanged(String sourceId, long timeId, String attribute, Object oldValue, Object newValue)
    {
        if(!sinkTime.isNewEvent(sourceId, timeId))
            break MISSING_BLOCK_LABEL_85;
        passYourWay = true;
        if(oldValue == null)
            oldValue = g.getAttribute(attribute);
        g.changeAttribute(attribute, new Object[] {
            newValue
        });
        passYourWay = false;
        break MISSING_BLOCK_LABEL_73;
        Exception exception;
        exception;
        passYourWay = false;
        throw exception;
        sendGraphAttributeChanged(sourceId, timeId, attribute, oldValue, newValue);
    }

    public void graphAttributeRemoved(String sourceId, long timeId, String attribute)
    {
        if(!sinkTime.isNewEvent(sourceId, timeId))
            break MISSING_BLOCK_LABEL_54;
        sendGraphAttributeRemoved(sourceId, timeId, attribute);
        passYourWay = true;
        g.removeAttribute(attribute);
        passYourWay = false;
        break MISSING_BLOCK_LABEL_54;
        Exception exception;
        exception;
        passYourWay = false;
        throw exception;
    }

    public void nodeAttributeAdded(String sourceId, long timeId, String nodeId, String attribute, Object value)
    {
        Node node;
        if(!sinkTime.isNewEvent(sourceId, timeId))
            break MISSING_BLOCK_LABEL_83;
        node = g.getNode(nodeId);
        if(node == null)
            break MISSING_BLOCK_LABEL_83;
        passYourWay = true;
        node.addAttribute(attribute, new Object[] {
            value
        });
        passYourWay = false;
        break MISSING_BLOCK_LABEL_71;
        Exception exception;
        exception;
        passYourWay = false;
        throw exception;
        sendNodeAttributeAdded(sourceId, timeId, nodeId, attribute, value);
    }

    public void nodeAttributeChanged(String sourceId, long timeId, String nodeId, String attribute, Object oldValue, Object newValue)
    {
        Node node;
        if(!sinkTime.isNewEvent(sourceId, timeId))
            break MISSING_BLOCK_LABEL_101;
        node = g.getNode(nodeId);
        if(node == null)
            break MISSING_BLOCK_LABEL_101;
        passYourWay = true;
        if(oldValue == null)
            oldValue = node.getAttribute(attribute);
        node.changeAttribute(attribute, new Object[] {
            newValue
        });
        passYourWay = false;
        break MISSING_BLOCK_LABEL_87;
        Exception exception;
        exception;
        passYourWay = false;
        throw exception;
        sendNodeAttributeChanged(sourceId, timeId, nodeId, attribute, oldValue, newValue);
    }

    public void nodeAttributeRemoved(String sourceId, long timeId, String nodeId, String attribute)
    {
        Node node;
        if(!sinkTime.isNewEvent(sourceId, timeId))
            break MISSING_BLOCK_LABEL_72;
        node = g.getNode(nodeId);
        if(node == null)
            break MISSING_BLOCK_LABEL_72;
        sendNodeAttributeRemoved(sourceId, timeId, nodeId, attribute);
        passYourWay = true;
        node.removeAttribute(attribute);
        passYourWay = false;
        break MISSING_BLOCK_LABEL_72;
        Exception exception;
        exception;
        passYourWay = false;
        throw exception;
    }

    public void edgeAdded(String sourceId, long timeId, String edgeId, String fromNodeId, String toNodeId, boolean directed)
    {
        if(!sinkTime.isNewEvent(sourceId, timeId))
            break MISSING_BLOCK_LABEL_67;
        passYourWay = true;
        g.addEdge(edgeId, fromNodeId, toNodeId, directed);
        passYourWay = false;
        break MISSING_BLOCK_LABEL_53;
        Exception exception;
        exception;
        passYourWay = false;
        throw exception;
        sendEdgeAdded(sourceId, timeId, edgeId, fromNodeId, toNodeId, directed);
    }

    public void edgeRemoved(String sourceId, long timeId, String edgeId)
    {
        if(!sinkTime.isNewEvent(sourceId, timeId))
            break MISSING_BLOCK_LABEL_55;
        sendEdgeRemoved(sourceId, timeId, edgeId);
        passYourWay = true;
        g.removeEdge(edgeId);
        passYourWay = false;
        break MISSING_BLOCK_LABEL_55;
        Exception exception;
        exception;
        passYourWay = false;
        throw exception;
    }

    public void graphCleared(String sourceId, long timeId)
    {
        if(!sinkTime.isNewEvent(sourceId, timeId))
            break MISSING_BLOCK_LABEL_50;
        sendGraphCleared(sourceId, timeId);
        passYourWay = true;
        g.clear();
        passYourWay = false;
        break MISSING_BLOCK_LABEL_50;
        Exception exception;
        exception;
        passYourWay = false;
        throw exception;
    }

    public void nodeAdded(String sourceId, long timeId, String nodeId)
    {
        if(!sinkTime.isNewEvent(sourceId, timeId))
            break MISSING_BLOCK_LABEL_55;
        passYourWay = true;
        g.addNode(nodeId);
        passYourWay = false;
        break MISSING_BLOCK_LABEL_47;
        Exception exception;
        exception;
        passYourWay = false;
        throw exception;
        sendNodeAdded(sourceId, timeId, nodeId);
    }

    public void nodeRemoved(String sourceId, long timeId, String nodeId)
    {
        if(!sinkTime.isNewEvent(sourceId, timeId))
            break MISSING_BLOCK_LABEL_55;
        sendNodeRemoved(sourceId, timeId, nodeId);
        passYourWay = true;
        g.removeNode(nodeId);
        passYourWay = false;
        break MISSING_BLOCK_LABEL_55;
        Exception exception;
        exception;
        passYourWay = false;
        throw exception;
    }

    public void stepBegins(String sourceId, long timeId, double step)
    {
        if(!sinkTime.isNewEvent(sourceId, timeId))
            break MISSING_BLOCK_LABEL_54;
        passYourWay = true;
        g.stepBegins(step);
        passYourWay = false;
        break MISSING_BLOCK_LABEL_46;
        Exception exception;
        exception;
        passYourWay = false;
        throw exception;
        sendStepBegins(sourceId, timeId, step);
    }

    public String toString()
    {
        return String.format("GraphListeners of %s.%s", new Object[] {
            g.getClass().getSimpleName(), g.getId()
        });
    }

    SinkTime sinkTime;
    boolean passYourWay;
    Graph g;
}
