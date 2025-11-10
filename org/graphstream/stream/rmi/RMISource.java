// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RMISource.java

package org.graphstream.stream.rmi;

import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.graphstream.stream.*;

// Referenced classes of package org.graphstream.stream.rmi:
//            RMIAdapterIn

public class RMISource extends UnicastRemoteObject
    implements RMIAdapterIn, Source
{

    public RMISource()
        throws RemoteException
    {
        attributesListeners = new ConcurrentLinkedQueue();
        elementsListeners = new ConcurrentLinkedQueue();
    }

    public RMISource(String name)
        throws RemoteException
    {
        this();
        bind(name);
    }

    public void bind(String name)
    {
        try
        {
            Naming.rebind(String.format("//localhost/%s", new Object[] {
                name
            }), this);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    public void edgeAdded(String graphId, long timeId, String edgeId, String fromNodeId, String toNodeId, boolean directed)
        throws RemoteException
    {
        ElementSink gel;
        for(Iterator i$ = elementsListeners.iterator(); i$.hasNext(); gel.edgeAdded(graphId, timeId, edgeId, fromNodeId, toNodeId, directed))
            gel = (ElementSink)i$.next();

    }

    public void edgeAttributeAdded(String graphId, long timeId, String edgeId, String attribute, Object value)
        throws RemoteException
    {
        AttributeSink gal;
        for(Iterator i$ = attributesListeners.iterator(); i$.hasNext(); gal.edgeAttributeAdded(graphId, timeId, edgeId, attribute, value))
            gal = (AttributeSink)i$.next();

    }

    public void edgeAttributeChanged(String graphId, long timeId, String edgeId, String attribute, Object oldValue, Object newValue)
        throws RemoteException
    {
        AttributeSink gal;
        for(Iterator i$ = attributesListeners.iterator(); i$.hasNext(); gal.edgeAttributeChanged(graphId, timeId, edgeId, attribute, oldValue, newValue))
            gal = (AttributeSink)i$.next();

    }

    public void edgeAttributeRemoved(String graphId, long timeId, String edgeId, String attribute)
        throws RemoteException
    {
        AttributeSink gal;
        for(Iterator i$ = attributesListeners.iterator(); i$.hasNext(); gal.edgeAttributeRemoved(graphId, timeId, edgeId, attribute))
            gal = (AttributeSink)i$.next();

    }

    public void edgeRemoved(String graphId, long timeId, String edgeId)
        throws RemoteException
    {
        ElementSink gel;
        for(Iterator i$ = elementsListeners.iterator(); i$.hasNext(); gel.edgeRemoved(graphId, timeId, edgeId))
            gel = (ElementSink)i$.next();

    }

    public void graphAttributeAdded(String graphId, long timeId, String attribute, Object value)
        throws RemoteException
    {
        AttributeSink gal;
        for(Iterator i$ = attributesListeners.iterator(); i$.hasNext(); gal.graphAttributeAdded(graphId, timeId, attribute, value))
            gal = (AttributeSink)i$.next();

    }

    public void graphAttributeChanged(String graphId, long timeId, String attribute, Object oldValue, Object newValue)
        throws RemoteException
    {
        AttributeSink gal;
        for(Iterator i$ = attributesListeners.iterator(); i$.hasNext(); gal.graphAttributeChanged(graphId, timeId, attribute, oldValue, newValue))
            gal = (AttributeSink)i$.next();

    }

    public void graphAttributeRemoved(String graphId, long timeId, String attribute)
        throws RemoteException
    {
        AttributeSink gal;
        for(Iterator i$ = attributesListeners.iterator(); i$.hasNext(); gal.graphAttributeRemoved(graphId, timeId, attribute))
            gal = (AttributeSink)i$.next();

    }

    public void graphCleared(String graphId, long timeId)
        throws RemoteException
    {
        ElementSink gel;
        for(Iterator i$ = elementsListeners.iterator(); i$.hasNext(); gel.graphCleared(graphId, timeId))
            gel = (ElementSink)i$.next();

    }

    public void nodeAdded(String graphId, long timeId, String nodeId)
        throws RemoteException
    {
        ElementSink gel;
        for(Iterator i$ = elementsListeners.iterator(); i$.hasNext(); gel.nodeAdded(graphId, timeId, nodeId))
            gel = (ElementSink)i$.next();

    }

    public void nodeAttributeAdded(String graphId, long timeId, String nodeId, String attribute, Object value)
        throws RemoteException
    {
        AttributeSink gal;
        for(Iterator i$ = attributesListeners.iterator(); i$.hasNext(); gal.nodeAttributeAdded(graphId, timeId, nodeId, attribute, value))
            gal = (AttributeSink)i$.next();

    }

    public void nodeAttributeChanged(String graphId, long timeId, String nodeId, String attribute, Object oldValue, Object newValue)
        throws RemoteException
    {
        AttributeSink gal;
        for(Iterator i$ = attributesListeners.iterator(); i$.hasNext(); gal.nodeAttributeChanged(graphId, timeId, nodeId, attribute, oldValue, newValue))
            gal = (AttributeSink)i$.next();

    }

    public void nodeAttributeRemoved(String graphId, long timeId, String nodeId, String attribute)
        throws RemoteException
    {
        AttributeSink gal;
        for(Iterator i$ = attributesListeners.iterator(); i$.hasNext(); gal.nodeAttributeRemoved(graphId, timeId, nodeId, attribute))
            gal = (AttributeSink)i$.next();

    }

    public void nodeRemoved(String graphId, long timeId, String nodeId)
        throws RemoteException
    {
        ElementSink gel;
        for(Iterator i$ = elementsListeners.iterator(); i$.hasNext(); gel.nodeRemoved(graphId, timeId, nodeId))
            gel = (ElementSink)i$.next();

    }

    public void stepBegins(String graphId, long timeId, double step)
        throws RemoteException
    {
        ElementSink gel;
        for(Iterator i$ = elementsListeners.iterator(); i$.hasNext(); gel.stepBegins(graphId, timeId, step))
            gel = (ElementSink)i$.next();

    }

    public void addAttributeSink(AttributeSink listener)
    {
        attributesListeners.add(listener);
    }

    public void addElementSink(ElementSink listener)
    {
        elementsListeners.add(listener);
    }

    public void addSink(Sink listener)
    {
        attributesListeners.add(listener);
        elementsListeners.add(listener);
    }

    public void removeAttributeSink(AttributeSink listener)
    {
        attributesListeners.remove(listener);
    }

    public void removeElementSink(ElementSink listener)
    {
        elementsListeners.remove(listener);
    }

    public void removeSink(Sink listener)
    {
        attributesListeners.remove(listener);
        elementsListeners.remove(listener);
    }

    public void clearAttributeSinks()
    {
        attributesListeners.clear();
        elementsListeners.clear();
    }

    public void clearElementSinks()
    {
        elementsListeners.clear();
    }

    public void clearSinks()
    {
        attributesListeners.clear();
    }

    private static final long serialVersionUID = 0x5c14c69037d5a910L;
    ConcurrentLinkedQueue attributesListeners;
    ConcurrentLinkedQueue elementsListeners;
}
