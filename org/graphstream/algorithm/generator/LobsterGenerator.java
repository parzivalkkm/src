// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LobsterGenerator.java

package org.graphstream.algorithm.generator;

import java.util.*;

// Referenced classes of package org.graphstream.algorithm.generator:
//            BaseGenerator

public class LobsterGenerator extends BaseGenerator
{
    protected static class Data
    {

        int degree()
        {
            return connected.size();
        }

        String id;
        int distance;
        boolean path;
        LinkedList connected;

        Data(String id, int distance, boolean path)
        {
            this.id = id;
            this.distance = distance;
            connected = new LinkedList();
            this.path = path;
        }
    }


    public LobsterGenerator()
    {
        this(2, -1);
    }

    public LobsterGenerator(int maxDistance, int maxDegree)
    {
        this.maxDistance = 2;
        this.maxDegree = 10;
        delete = false;
        averageNodeCount = 200;
        currentIndex = 0;
        this.maxDistance = maxDistance;
        this.maxDegree = maxDegree;
        nodes = new LinkedList();
    }

    public LobsterGenerator(int maxDistance)
    {
        this(maxDistance, -1);
    }

    public void begin()
    {
        nodes.clear();
        add(new Data(newNodeId(), 0, true));
    }

    public boolean nextEvents()
    {
        Data connectTo = null;
        do
            connectTo = (Data)nodes.get(random.nextInt(nodes.size()));
        while(connectTo.distance >= maxDistance || maxDegree > 0 && connectTo.degree() >= maxDegree);
        Data newData = null;
        if(connectTo.path && connectTo.degree() <= 1)
            newData = new Data(newNodeId(), 0, true);
        else
            newData = new Data(newNodeId(), connectTo.distance + 1, false);
        add(newData);
        connect(connectTo, newData);
        if(this.delete && nodes.size() > 1)
        {
            double d = Math.min(nodes.size() - averageNodeCount, averageNodeCount / 10);
            d /= (double)averageNodeCount / 10D;
            if(d > 0.0D && (double)random.nextFloat() < d)
            {
                Data delete = null;
                do
                    delete = (Data)nodes.get(random.nextInt(nodes.size()));
                while(delete.degree() > 1);
                delNode(delete);
            }
        }
        return true;
    }

    protected void add(Data data)
    {
        nodes.add(data);
        addNode(data.id);
    }

    protected void connect(Data d1, Data d2)
    {
        d1.connected.add(d2);
        d2.connected.add(d1);
        addEdge(getEdgeId(d1, d2), d1.id, d2.id);
    }

    protected void delNode(Data d)
    {
        Data c;
        for(Iterator i$ = d.connected.iterator(); i$.hasNext(); c.connected.remove(d))
        {
            c = (Data)i$.next();
            delEdge(getEdgeId(d, c));
        }

        delNode(d.id);
        nodes.remove(d);
    }

    protected String newNodeId()
    {
        return String.format("%04d", new Object[] {
            Integer.valueOf(currentIndex++)
        });
    }

    protected String getEdgeId(Data d1, Data d2)
    {
        if(d1.hashCode() > d2.hashCode())
        {
            Data t = d1;
            d1 = d2;
            d2 = t;
        }
        return String.format("%s--%s", new Object[] {
            d1.id, d2.id
        });
    }

    protected int maxDistance;
    protected int maxDegree;
    protected boolean delete;
    protected int averageNodeCount;
    protected int currentIndex;
    protected LinkedList nodes;
}
