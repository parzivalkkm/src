// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NeuronString.java

package org.apache.commons.math3.ml.neuralnet.oned;

import java.io.ObjectInputStream;
import java.io.Serializable;
import org.apache.commons.math3.exception.NumberIsTooSmallException;
import org.apache.commons.math3.exception.OutOfRangeException;
import org.apache.commons.math3.ml.neuralnet.*;

public class NeuronString
    implements Serializable
{
    private static class SerializationProxy
        implements Serializable
    {

        private Object readResolve()
        {
            return new NeuronString(wrap, featuresList);
        }

        private static final long serialVersionUID = 0x13329b2L;
        private final boolean wrap;
        private final double featuresList[][];

        SerializationProxy(boolean wrap, double featuresList[][])
        {
            this.wrap = wrap;
            this.featuresList = featuresList;
        }
    }


    NeuronString(boolean wrap, double featuresList[][])
    {
        size = featuresList.length;
        if(size < 2)
            throw new NumberIsTooSmallException(Integer.valueOf(size), Integer.valueOf(2), true);
        this.wrap = wrap;
        int fLen = featuresList[0].length;
        network = new Network(0L, fLen);
        identifiers = new long[size];
        for(int i = 0; i < size; i++)
            identifiers[i] = network.createNeuron(featuresList[i]);

        createLinks();
    }

    public NeuronString(int num, boolean wrap, FeatureInitializer featureInit[])
    {
        if(num < 2)
            throw new NumberIsTooSmallException(Integer.valueOf(num), Integer.valueOf(2), true);
        size = num;
        this.wrap = wrap;
        identifiers = new long[num];
        int fLen = featureInit.length;
        network = new Network(0L, fLen);
        for(int i = 0; i < num; i++)
        {
            double features[] = new double[fLen];
            for(int fIndex = 0; fIndex < fLen; fIndex++)
                features[fIndex] = featureInit[fIndex].value();

            identifiers[i] = network.createNeuron(features);
        }

        createLinks();
    }

    public Network getNetwork()
    {
        return network;
    }

    public int getSize()
    {
        return size;
    }

    public double[] getFeatures(int i)
    {
        if(i < 0 || i >= size)
            throw new OutOfRangeException(Integer.valueOf(i), Integer.valueOf(0), Integer.valueOf(size - 1));
        else
            return network.getNeuron(identifiers[i]).getFeatures();
    }

    private void createLinks()
    {
        for(int i = 0; i < size - 1; i++)
            network.addLink(network.getNeuron(i), network.getNeuron(i + 1));

        for(int i = size - 1; i > 0; i--)
            network.addLink(network.getNeuron(i), network.getNeuron(i - 1));

        if(wrap)
        {
            network.addLink(network.getNeuron(0L), network.getNeuron(size - 1));
            network.addLink(network.getNeuron(size - 1), network.getNeuron(0L));
        }
    }

    private void readObject(ObjectInputStream in)
    {
        throw new IllegalStateException();
    }

    private Object writeReplace()
    {
        double featuresList[][] = new double[size][];
        for(int i = 0; i < size; i++)
            featuresList[i] = getFeatures(i);

        return new SerializationProxy(wrap, featuresList);
    }

    private final Network network;
    private final int size;
    private final boolean wrap;
    private final long identifiers[];
}
