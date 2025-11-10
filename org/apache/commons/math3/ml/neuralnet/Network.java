// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Network.java

package org.apache.commons.math3.ml.neuralnet;

import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.exception.MathIllegalStateException;

// Referenced classes of package org.apache.commons.math3.ml.neuralnet:
//            Neuron

public class Network
    implements Iterable, Serializable
{
    private static class SerializationProxy
        implements Serializable
    {

        private Object readResolve()
        {
            return new Network(nextId, featureSize, neuronList, neighbourIdList);
        }

        private static final long serialVersionUID = 0x133299fL;
        private final long nextId;
        private final int featureSize;
        private final Neuron neuronList[];
        private final long neighbourIdList[][];

        SerializationProxy(long nextId, int featureSize, Neuron neuronList[], long neighbourIdList[][])
        {
            this.nextId = nextId;
            this.featureSize = featureSize;
            this.neuronList = neuronList;
            this.neighbourIdList = neighbourIdList;
        }
    }

    public static class NeuronIdentifierComparator
        implements Comparator, Serializable
    {

        public int compare(Neuron a, Neuron b)
        {
            long aId = a.getIdentifier();
            long bId = b.getIdentifier();
            return aId >= bId ? ((int) (aId <= bId ? 0 : 1)) : -1;
        }

        public volatile int compare(Object x0, Object x1)
        {
            return compare((Neuron)x0, (Neuron)x1);
        }

        private static final long serialVersionUID = 0x133299fL;

        public NeuronIdentifierComparator()
        {
        }
    }


    Network(long nextId, int featureSize, Neuron neuronList[], long neighbourIdList[][])
    {
        neuronMap = new ConcurrentHashMap();
        linkMap = new ConcurrentHashMap();
        int numNeurons = neuronList.length;
        if(numNeurons != neighbourIdList.length)
            throw new MathIllegalStateException();
        for(int i = 0; i < numNeurons; i++)
        {
            Neuron n = neuronList[i];
            long id = n.getIdentifier();
            if(id >= nextId)
                throw new MathIllegalStateException();
            neuronMap.put(Long.valueOf(id), n);
            linkMap.put(Long.valueOf(id), new HashSet());
        }

        for(int i = 0; i < numNeurons; i++)
        {
            long aId = neuronList[i].getIdentifier();
            Set aLinks = (Set)linkMap.get(Long.valueOf(aId));
            long arr$[] = neighbourIdList[i];
            int len$ = arr$.length;
            for(int i$ = 0; i$ < len$; i$++)
            {
                Long bId = Long.valueOf(arr$[i$]);
                if(neuronMap.get(bId) == null)
                    throw new MathIllegalStateException();
                addLinkToLinkSet(aLinks, bId.longValue());
            }

        }

        this.nextId = new AtomicLong(nextId);
        this.featureSize = featureSize;
    }

    public Network(long initialIdentifier, int featureSize)
    {
        neuronMap = new ConcurrentHashMap();
        linkMap = new ConcurrentHashMap();
        nextId = new AtomicLong(initialIdentifier);
        this.featureSize = featureSize;
    }

    public Iterator iterator()
    {
        return neuronMap.values().iterator();
    }

    public Collection getNeurons(Comparator comparator)
    {
        List neurons = new ArrayList();
        neurons.addAll(neuronMap.values());
        Collections.sort(neurons, comparator);
        return neurons;
    }

    public long createNeuron(double features[])
    {
        if(features.length != featureSize)
        {
            throw new DimensionMismatchException(features.length, featureSize);
        } else
        {
            long id = createNextId().longValue();
            neuronMap.put(Long.valueOf(id), new Neuron(id, features));
            linkMap.put(Long.valueOf(id), new HashSet());
            return id;
        }
    }

    public void deleteNeuron(Neuron neuron)
    {
        Collection neighbours = getNeighbours(neuron);
        Neuron n;
        for(Iterator i$ = neighbours.iterator(); i$.hasNext(); deleteLink(n, neuron))
            n = (Neuron)i$.next();

        neuronMap.remove(Long.valueOf(neuron.getIdentifier()));
    }

    public int getFeaturesSize()
    {
        return featureSize;
    }

    public void addLink(Neuron a, Neuron b)
    {
        long aId = a.getIdentifier();
        long bId = b.getIdentifier();
        if(a != getNeuron(aId))
            throw new NoSuchElementException(Long.toString(aId));
        if(b != getNeuron(bId))
        {
            throw new NoSuchElementException(Long.toString(bId));
        } else
        {
            addLinkToLinkSet((Set)linkMap.get(Long.valueOf(aId)), bId);
            return;
        }
    }

    private void addLinkToLinkSet(Set linkSet, long id)
    {
        linkSet.add(Long.valueOf(id));
    }

    public void deleteLink(Neuron a, Neuron b)
    {
        long aId = a.getIdentifier();
        long bId = b.getIdentifier();
        if(a != getNeuron(aId))
            throw new NoSuchElementException(Long.toString(aId));
        if(b != getNeuron(bId))
        {
            throw new NoSuchElementException(Long.toString(bId));
        } else
        {
            deleteLinkFromLinkSet((Set)linkMap.get(Long.valueOf(aId)), bId);
            return;
        }
    }

    private void deleteLinkFromLinkSet(Set linkSet, long id)
    {
        linkSet.remove(Long.valueOf(id));
    }

    public Neuron getNeuron(long id)
    {
        Neuron n = (Neuron)neuronMap.get(Long.valueOf(id));
        if(n == null)
            throw new NoSuchElementException(Long.toString(id));
        else
            return n;
    }

    public Collection getNeighbours(Iterable neurons)
    {
        return getNeighbours(neurons, null);
    }

    public Collection getNeighbours(Iterable neurons, Iterable exclude)
    {
        Set idList = new HashSet();
        Neuron n;
        for(Iterator i$ = neurons.iterator(); i$.hasNext(); idList.addAll((Collection)linkMap.get(Long.valueOf(n.getIdentifier()))))
            n = (Neuron)i$.next();

        if(exclude != null)
        {
            Neuron n;
            for(Iterator i$ = exclude.iterator(); i$.hasNext(); idList.remove(Long.valueOf(n.getIdentifier())))
                n = (Neuron)i$.next();

        }
        List neuronList = new ArrayList();
        Long id;
        for(Iterator i$ = idList.iterator(); i$.hasNext(); neuronList.add(getNeuron(id.longValue())))
            id = (Long)i$.next();

        return neuronList;
    }

    public Collection getNeighbours(Neuron neuron)
    {
        return getNeighbours(neuron, null);
    }

    public Collection getNeighbours(Neuron neuron, Iterable exclude)
    {
        Set idList = (Set)linkMap.get(Long.valueOf(neuron.getIdentifier()));
        if(exclude != null)
        {
            Neuron n;
            for(Iterator i$ = exclude.iterator(); i$.hasNext(); idList.remove(Long.valueOf(n.getIdentifier())))
                n = (Neuron)i$.next();

        }
        List neuronList = new ArrayList();
        Long id;
        for(Iterator i$ = idList.iterator(); i$.hasNext(); neuronList.add(getNeuron(id.longValue())))
            id = (Long)i$.next();

        return neuronList;
    }

    private Long createNextId()
    {
        return Long.valueOf(nextId.getAndIncrement());
    }

    private void readObject(ObjectInputStream in)
    {
        throw new IllegalStateException();
    }

    private Object writeReplace()
    {
        Neuron neuronList[] = (Neuron[])neuronMap.values().toArray(new Neuron[0]);
        long neighbourIdList[][] = new long[neuronList.length][];
        for(int i = 0; i < neuronList.length; i++)
        {
            Collection neighbours = getNeighbours(neuronList[i]);
            long neighboursId[] = new long[neighbours.size()];
            int count = 0;
            for(Iterator i$ = neighbours.iterator(); i$.hasNext();)
            {
                Neuron n = (Neuron)i$.next();
                neighboursId[count] = n.getIdentifier();
                count++;
            }

            neighbourIdList[i] = neighboursId;
        }

        return new SerializationProxy(nextId.get(), featureSize, neuronList, neighbourIdList);
    }

    private static final long serialVersionUID = 0x133299fL;
    private final ConcurrentHashMap neuronMap;
    private final AtomicLong nextId;
    private final int featureSize;
    private final ConcurrentHashMap linkMap;
}
