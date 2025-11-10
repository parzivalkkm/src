// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Neuron.java

package org.apache.commons.math3.ml.neuralnet;

import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReference;
import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.util.Precision;

public class Neuron
    implements Serializable
{
    private static class SerializationProxy
        implements Serializable
    {

        private Object readResolve()
        {
            return new Neuron(identifier, features);
        }

        private static final long serialVersionUID = 0x133299fL;
        private final double features[];
        private final long identifier;

        SerializationProxy(long identifier, double features[])
        {
            this.identifier = identifier;
            this.features = features;
        }
    }


    Neuron(long identifier, double features[])
    {
        this.identifier = identifier;
        size = features.length;
        this.features = new AtomicReference(features.clone());
    }

    public long getIdentifier()
    {
        return identifier;
    }

    public int getSize()
    {
        return size;
    }

    public double[] getFeatures()
    {
        return (double[])((double[])features.get()).clone();
    }

    public boolean compareAndSetFeatures(double expect[], double update[])
    {
        if(update.length != size)
            throw new DimensionMismatchException(update.length, size);
        double current[] = (double[])features.get();
        if(!containSameValues(current, expect))
            return false;
        return features.compareAndSet(current, update.clone());
    }

    private boolean containSameValues(double current[], double expect[])
    {
        if(expect.length != size)
            throw new DimensionMismatchException(expect.length, size);
        for(int i = 0; i < size; i++)
            if(!Precision.equals(current[i], expect[i]))
                return false;

        return true;
    }

    private void readObject(ObjectInputStream in)
    {
        throw new IllegalStateException();
    }

    private Object writeReplace()
    {
        return new SerializationProxy(identifier, (double[])features.get());
    }

    private static final long serialVersionUID = 0x133299fL;
    private final long identifier;
    private final int size;
    private final AtomicReference features;
}
