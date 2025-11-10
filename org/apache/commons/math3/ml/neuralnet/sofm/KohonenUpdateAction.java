// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   KohonenUpdateAction.java

package org.apache.commons.math3.ml.neuralnet.sofm;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import org.apache.commons.math3.analysis.function.Gaussian;
import org.apache.commons.math3.linear.ArrayRealVector;
import org.apache.commons.math3.linear.RealVector;
import org.apache.commons.math3.ml.distance.DistanceMeasure;
import org.apache.commons.math3.ml.neuralnet.*;

// Referenced classes of package org.apache.commons.math3.ml.neuralnet.sofm:
//            LearningFactorFunction, NeighbourhoodSizeFunction

public class KohonenUpdateAction
    implements UpdateAction
{

    public KohonenUpdateAction(DistanceMeasure distance, LearningFactorFunction learningFactor, NeighbourhoodSizeFunction neighbourhoodSize)
    {
        this.distance = distance;
        this.learningFactor = learningFactor;
        this.neighbourhoodSize = neighbourhoodSize;
    }

    public void update(Network net, double features[])
    {
        long numCalls = numberOfCalls.incrementAndGet();
        double currentLearning = learningFactor.value(numCalls);
        Neuron best = findAndUpdateBestNeuron(net, features, currentLearning);
        int currentNeighbourhood = neighbourhoodSize.value(numCalls);
        Gaussian neighbourhoodDecay = new Gaussian(currentLearning, 0.0D, 1.0D / (double)currentNeighbourhood);
        if(currentNeighbourhood > 0)
        {
            Collection neighbours = new HashSet();
            neighbours.add(best);
            HashSet exclude = new HashSet();
            exclude.add(best);
            int radius = 1;
            do
            {
                neighbours = net.getNeighbours(neighbours, exclude);
                Neuron n;
                for(Iterator i$ = neighbours.iterator(); i$.hasNext(); updateNeighbouringNeuron(n, features, neighbourhoodDecay.value(radius)))
                    n = (Neuron)i$.next();

                exclude.addAll(neighbours);
            } while(++radius <= currentNeighbourhood);
        }
    }

    public long getNumberOfCalls()
    {
        return numberOfCalls.get();
    }

    private void updateNeighbouringNeuron(Neuron n, double features[], double learningRate)
    {
        double expect[];
        double update[];
        do
        {
            expect = n.getFeatures();
            update = computeFeatures(expect, features, learningRate);
        } while(!n.compareAndSetFeatures(expect, update));
    }

    private Neuron findAndUpdateBestNeuron(Network net, double features[], double learningRate)
    {
        Neuron best;
        double expect[];
        double update[];
        do
        {
            best = MapUtils.findBest(features, net, distance);
            expect = best.getFeatures();
            update = computeFeatures(expect, features, learningRate);
        } while(!best.compareAndSetFeatures(expect, update));
        return best;
    }

    private double[] computeFeatures(double current[], double sample[], double learningRate)
    {
        ArrayRealVector c = new ArrayRealVector(current, false);
        ArrayRealVector s = new ArrayRealVector(sample, false);
        return s.subtract(c).mapMultiplyToSelf(learningRate).add(c).toArray();
    }

    private final DistanceMeasure distance;
    private final LearningFactorFunction learningFactor;
    private final NeighbourhoodSizeFunction neighbourhoodSize;
    private final AtomicLong numberOfCalls = new AtomicLong(-1L);
}
