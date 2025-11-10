// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RMISink.java

package org.graphstream.stream.rmi;

import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.graphstream.stream.Sink;

// Referenced classes of package org.graphstream.stream.rmi:
//            RMIAdapterIn, RMIAdapterOut

public class RMISink extends UnicastRemoteObject
    implements RMIAdapterOut, Sink
{

    public RMISink()
        throws RemoteException
    {
        inputs = new ConcurrentHashMap();
    }

    public RMISink(String name)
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

    public void register(String url)
        throws RemoteException
    {
        try
        {
            RMIAdapterIn in = (RMIAdapterIn)Naming.lookup(url);
            if(in != null)
                inputs.put(url, in);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    public void unregister(String url)
        throws RemoteException
    {
        if(inputs.containsKey(url))
            inputs.remove(url);
    }

    public void edgeAttributeAdded(String graphId, long timeId, String edgeId, String attribute, Object value)
    {
        for(Iterator i$ = inputs.values().iterator(); i$.hasNext();)
        {
            RMIAdapterIn in = (RMIAdapterIn)i$.next();
            try
            {
                in.edgeAttributeAdded(graphId, timeId, edgeId, attribute, value);
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
        }

    }

    public void edgeAttributeChanged(String graphId, long timeId, String edgeId, String attribute, Object oldValue, Object newValue)
    {
        for(Iterator i$ = inputs.values().iterator(); i$.hasNext();)
        {
            RMIAdapterIn in = (RMIAdapterIn)i$.next();
            try
            {
                in.edgeAttributeChanged(graphId, timeId, edgeId, attribute, oldValue, newValue);
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
        }

    }

    public void edgeAttributeRemoved(String graphId, long timeId, String edgeId, String attribute)
    {
        for(Iterator i$ = inputs.values().iterator(); i$.hasNext();)
        {
            RMIAdapterIn in = (RMIAdapterIn)i$.next();
            try
            {
                in.edgeAttributeRemoved(graphId, timeId, edgeId, attribute);
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
        }

    }

    public void graphAttributeAdded(String graphId, long timeId, String attribute, Object value)
    {
        for(Iterator i$ = inputs.values().iterator(); i$.hasNext();)
        {
            RMIAdapterIn in = (RMIAdapterIn)i$.next();
            try
            {
                in.graphAttributeAdded(graphId, timeId, attribute, value);
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
        }

    }

    public void graphAttributeChanged(String graphId, long timeId, String attribute, Object oldValue, Object newValue)
    {
        for(Iterator i$ = inputs.values().iterator(); i$.hasNext();)
        {
            RMIAdapterIn in = (RMIAdapterIn)i$.next();
            try
            {
                in.graphAttributeChanged(graphId, timeId, attribute, oldValue, newValue);
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
        }

    }

    public void graphAttributeRemoved(String graphId, long timeId, String attribute)
    {
        for(Iterator i$ = inputs.values().iterator(); i$.hasNext();)
        {
            RMIAdapterIn in = (RMIAdapterIn)i$.next();
            try
            {
                in.graphAttributeRemoved(graphId, timeId, attribute);
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
        }

    }

    public void nodeAttributeAdded(String graphId, long timeId, String nodeId, String attribute, Object value)
    {
        for(Iterator i$ = inputs.values().iterator(); i$.hasNext();)
        {
            RMIAdapterIn in = (RMIAdapterIn)i$.next();
            try
            {
                in.nodeAttributeAdded(graphId, timeId, nodeId, attribute, value);
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
        }

    }

    public void nodeAttributeChanged(String graphId, long timeId, String nodeId, String attribute, Object oldValue, Object newValue)
    {
        for(Iterator i$ = inputs.values().iterator(); i$.hasNext();)
        {
            RMIAdapterIn in = (RMIAdapterIn)i$.next();
            try
            {
                in.nodeAttributeChanged(graphId, timeId, nodeId, attribute, oldValue, newValue);
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
        }

    }

    public void nodeAttributeRemoved(String graphId, long timeId, String nodeId, String attribute)
    {
        for(Iterator i$ = inputs.values().iterator(); i$.hasNext();)
        {
            RMIAdapterIn in = (RMIAdapterIn)i$.next();
            try
            {
                in.nodeAttributeRemoved(graphId, timeId, nodeId, attribute);
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
        }

    }

    public void edgeAdded(String graphId, long timeId, String edgeId, String fromNodeId, String toNodeId, boolean directed)
    {
        for(Iterator i$ = inputs.values().iterator(); i$.hasNext();)
        {
            RMIAdapterIn in = (RMIAdapterIn)i$.next();
            try
            {
                in.edgeAdded(graphId, timeId, edgeId, fromNodeId, toNodeId, directed);
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
        }

    }

    public void edgeRemoved(String graphId, long timeId, String edgeId)
    {
        for(Iterator i$ = inputs.values().iterator(); i$.hasNext();)
        {
            RMIAdapterIn in = (RMIAdapterIn)i$.next();
            try
            {
                in.edgeRemoved(graphId, timeId, edgeId);
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
        }

    }

    public void graphCleared(String graphId, long timeId)
    {
        for(Iterator i$ = inputs.values().iterator(); i$.hasNext();)
        {
            RMIAdapterIn in = (RMIAdapterIn)i$.next();
            try
            {
                in.graphCleared(graphId, timeId);
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
        }

    }

    public void nodeAdded(String graphId, long timeId, String nodeId)
    {
        for(Iterator i$ = inputs.values().iterator(); i$.hasNext();)
        {
            RMIAdapterIn in = (RMIAdapterIn)i$.next();
            try
            {
                in.nodeAdded(graphId, timeId, nodeId);
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
        }

    }

    public void nodeRemoved(String graphId, long timeId, String nodeId)
    {
        for(Iterator i$ = inputs.values().iterator(); i$.hasNext();)
        {
            RMIAdapterIn in = (RMIAdapterIn)i$.next();
            try
            {
                in.nodeRemoved(graphId, timeId, nodeId);
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
        }

    }

    public void stepBegins(String graphId, long timeId, double step)
    {
        for(Iterator i$ = inputs.values().iterator(); i$.hasNext();)
        {
            RMIAdapterIn in = (RMIAdapterIn)i$.next();
            try
            {
                in.stepBegins(graphId, timeId, step);
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
        }

    }

    private static final long serialVersionUID = 0x534ad9ec27259cL;
    ConcurrentHashMap inputs;
}
