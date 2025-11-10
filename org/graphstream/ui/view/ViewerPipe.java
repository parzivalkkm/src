// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ViewerPipe.java

package org.graphstream.ui.view;

import java.util.HashSet;
import java.util.Iterator;
import org.graphstream.stream.ProxyPipe;
import org.graphstream.stream.SourceBase;

// Referenced classes of package org.graphstream.ui.view:
//            ViewerListener

public class ViewerPipe extends SourceBase
    implements ProxyPipe
{

    protected ViewerPipe(String id, ProxyPipe pipeIn)
    {
        viewerListeners = new HashSet();
        this.id = id;
        this.pipeIn = pipeIn;
        pipeIn.addSink(this);
    }

    public String getId()
    {
        return id;
    }

    public void pump()
    {
        pipeIn.pump();
    }

    public void blockingPump()
        throws InterruptedException
    {
        pipeIn.blockingPump();
    }

    public void blockingPump(long timeout)
        throws InterruptedException
    {
        pipeIn.blockingPump(timeout);
    }

    public void addViewerListener(ViewerListener listener)
    {
        viewerListeners.add(listener);
    }

    public void removeViewerListener(ViewerListener listener)
    {
        viewerListeners.remove(listener);
    }

    public void edgeAttributeAdded(String sourceId, long timeId, String edgeId, String attribute, Object value)
    {
        sendEdgeAttributeAdded(sourceId, timeId, edgeId, attribute, value);
    }

    public void edgeAttributeChanged(String sourceId, long timeId, String edgeId, String attribute, Object oldValue, Object newValue)
    {
        sendEdgeAttributeChanged(sourceId, timeId, edgeId, attribute, oldValue, newValue);
    }

    public void edgeAttributeRemoved(String sourceId, long timeId, String edgeId, String attribute)
    {
        sendEdgeAttributeRemoved(sourceId, timeId, edgeId, attribute);
    }

    public void graphAttributeAdded(String sourceId, long timeId, String attribute, Object value)
    {
        sendGraphAttributeAdded(sourceId, timeId, attribute, value);
        if(attribute.equals("ui.viewClosed") && (value instanceof String))
        {
            ViewerListener listener;
            for(Iterator i$ = viewerListeners.iterator(); i$.hasNext(); listener.viewClosed((String)value))
                listener = (ViewerListener)i$.next();

            sendGraphAttributeRemoved(id, attribute);
        } else
        if(attribute.equals("ui.clicked") && (value instanceof String))
        {
            ViewerListener listener;
            for(Iterator i$ = viewerListeners.iterator(); i$.hasNext(); listener.buttonPushed((String)value))
                listener = (ViewerListener)i$.next();

            sendGraphAttributeRemoved(id, attribute);
        }
    }

    public void graphAttributeChanged(String sourceId, long timeId, String attribute, Object oldValue, Object newValue)
    {
        sendGraphAttributeChanged(sourceId, timeId, attribute, oldValue, newValue);
    }

    public void graphAttributeRemoved(String sourceId, long timeId, String attribute)
    {
        sendGraphAttributeRemoved(sourceId, timeId, attribute);
    }

    public void nodeAttributeAdded(String sourceId, long timeId, String nodeId, String attribute, Object value)
    {
        sendNodeAttributeAdded(sourceId, timeId, nodeId, attribute, value);
        if(attribute.equals("ui.clicked"))
        {
            ViewerListener listener;
            for(Iterator i$ = viewerListeners.iterator(); i$.hasNext(); listener.buttonPushed(nodeId))
                listener = (ViewerListener)i$.next();

        }
    }

    public void nodeAttributeChanged(String sourceId, long timeId, String nodeId, String attribute, Object oldValue, Object newValue)
    {
        sendNodeAttributeChanged(sourceId, timeId, nodeId, attribute, oldValue, newValue);
    }

    public void nodeAttributeRemoved(String sourceId, long timeId, String nodeId, String attribute)
    {
        sendNodeAttributeRemoved(sourceId, timeId, nodeId, attribute);
        if(attribute.equals("ui.clicked"))
        {
            ViewerListener listener;
            for(Iterator i$ = viewerListeners.iterator(); i$.hasNext(); listener.buttonReleased(nodeId))
                listener = (ViewerListener)i$.next();

        }
    }

    public void edgeAdded(String sourceId, long timeId, String edgeId, String fromNodeId, String toNodeId, boolean directed)
    {
        sendEdgeAdded(sourceId, timeId, edgeId, fromNodeId, toNodeId, directed);
    }

    public void edgeRemoved(String sourceId, long timeId, String edgeId)
    {
        sendEdgeRemoved(sourceId, timeId, edgeId);
    }

    public void graphCleared(String sourceId, long timeId)
    {
        sendGraphCleared(sourceId, timeId);
    }

    public void nodeAdded(String sourceId, long timeId, String nodeId)
    {
        sendNodeAdded(sourceId, timeId, nodeId);
    }

    public void nodeRemoved(String sourceId, long timeId, String nodeId)
    {
        sendNodeRemoved(sourceId, timeId, nodeId);
    }

    public void stepBegins(String sourceId, long timeId, double step)
    {
        sendStepBegins(sourceId, timeId, step);
    }

    private String id;
    protected ProxyPipe pipeIn;
    protected HashSet viewerListeners;
}
