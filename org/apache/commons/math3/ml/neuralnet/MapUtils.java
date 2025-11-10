// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MapUtils.java

package org.apache.commons.math3.ml.neuralnet;

import java.util.*;
import org.apache.commons.math3.exception.NoDataException;
import org.apache.commons.math3.ml.distance.DistanceMeasure;
import org.apache.commons.math3.ml.neuralnet.twod.NeuronSquareMesh2D;
import org.apache.commons.math3.util.Pair;

// Referenced classes of package org.apache.commons.math3.ml.neuralnet:
//            Neuron, Network

public class MapUtils
{

    private MapUtils()
    {
    }

    public static Neuron findBest(double features[], Iterable neurons, DistanceMeasure distance)
    {
        Neuron best = null;
        double min = (1.0D / 0.0D);
        Iterator i$ = neurons.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Neuron n = (Neuron)i$.next();
            double d = distance.compute(n.getFeatures(), features);
            if(d < min)
            {
                min = d;
                best = n;
            }
        } while(true);
        return best;
    }

    public static Pair findBestAndSecondBest(double features[], Iterable neurons, DistanceMeasure distance)
    {
        Neuron best[] = {
            null, null
        };
        double min[] = {
            (1.0D / 0.0D), (1.0D / 0.0D)
        };
        Iterator i$ = neurons.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Neuron n = (Neuron)i$.next();
            double d = distance.compute(n.getFeatures(), features);
            if(d < min[0])
            {
                min[1] = min[0];
                best[1] = best[0];
                min[0] = d;
                best[0] = n;
            } else
            if(d < min[1])
            {
                min[1] = d;
                best[1] = n;
            }
        } while(true);
        return new Pair(best[0], best[1]);
    }

    public static double[][] computeU(NeuronSquareMesh2D map, DistanceMeasure distance)
    {
        int numRows = map.getNumberOfRows();
        int numCols = map.getNumberOfColumns();
        double uMatrix[][] = new double[numRows][numCols];
        Network net = map.getNetwork();
        for(int i = 0; i < numRows; i++)
        {
            for(int j = 0; j < numCols; j++)
            {
                Neuron neuron = map.getNeuron(i, j);
                Collection neighbours = net.getNeighbours(neuron);
                double features[] = neuron.getFeatures();
                double d = 0.0D;
                int count = 0;
                for(Iterator i$ = neighbours.iterator(); i$.hasNext();)
                {
                    Neuron n = (Neuron)i$.next();
                    count++;
                    d += distance.compute(features, n.getFeatures());
                }

                uMatrix[i][j] = d / (double)count;
            }

        }

        return uMatrix;
    }

    public static int[][] computeHitHistogram(Iterable data, NeuronSquareMesh2D map, DistanceMeasure distance)
    {
        HashMap hit = new HashMap();
        Network net = map.getNetwork();
        for(Iterator i$ = data.iterator(); i$.hasNext();)
        {
            double f[] = (double[])i$.next();
            Neuron best = findBest(f, net, distance);
            Integer count = (Integer)hit.get(best);
            if(count == null)
                hit.put(best, Integer.valueOf(1));
            else
                hit.put(best, Integer.valueOf(count.intValue() + 1));
        }

        int numRows = map.getNumberOfRows();
        int numCols = map.getNumberOfColumns();
        int histo[][] = new int[numRows][numCols];
        for(int i = 0; i < numRows; i++)
        {
            for(int j = 0; j < numCols; j++)
            {
                Neuron neuron = map.getNeuron(i, j);
                Integer count = (Integer)hit.get(neuron);
                if(count == null)
                    histo[i][j] = 0;
                else
                    histo[i][j] = count.intValue();
            }

        }

        return histo;
    }

    public static double computeQuantizationError(Iterable data, Iterable neurons, DistanceMeasure distance)
    {
        double d = 0.0D;
        int count = 0;
        for(Iterator i$ = data.iterator(); i$.hasNext();)
        {
            double f[] = (double[])i$.next();
            count++;
            d += distance.compute(f, findBest(f, neurons, distance).getFeatures());
        }

        if(count == 0)
            throw new NoDataException();
        else
            return d / (double)count;
    }

    public static double computeTopographicError(Iterable data, Network net, DistanceMeasure distance)
    {
        int notAdjacentCount = 0;
        int count = 0;
        Iterator i$ = data.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            double f[] = (double[])i$.next();
            count++;
            Pair p = findBestAndSecondBest(f, net, distance);
            if(!net.getNeighbours((Neuron)p.getFirst()).contains(p.getSecond()))
                notAdjacentCount++;
        } while(true);
        if(count == 0)
            throw new NoDataException();
        else
            return (double)notAdjacentCount / (double)count;
    }
}
