// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NeuronSquareMesh2D.java

package org.apache.commons.math3.ml.neuralnet.twod;

import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.*;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.ml.neuralnet.*;

public class NeuronSquareMesh2D
    implements Serializable
{
    private static class SerializationProxy
        implements Serializable
    {

        private Object readResolve()
        {
            return new NeuronSquareMesh2D(wrapRows, wrapColumns, neighbourhood, featuresList);
        }

        private static final long serialVersionUID = 0x13329b2L;
        private final boolean wrapRows;
        private final boolean wrapColumns;
        private final SquareNeighbourhood neighbourhood;
        private final double featuresList[][][];

        SerializationProxy(boolean wrapRows, boolean wrapColumns, SquareNeighbourhood neighbourhood, double featuresList[][][])
        {
            this.wrapRows = wrapRows;
            this.wrapColumns = wrapColumns;
            this.neighbourhood = neighbourhood;
            this.featuresList = featuresList;
        }
    }


    NeuronSquareMesh2D(boolean wrapRowDim, boolean wrapColDim, SquareNeighbourhood neighbourhoodType, double featuresList[][][])
    {
        numberOfRows = featuresList.length;
        numberOfColumns = featuresList[0].length;
        if(numberOfRows < 2)
            throw new NumberIsTooSmallException(Integer.valueOf(numberOfRows), Integer.valueOf(2), true);
        if(numberOfColumns < 2)
            throw new NumberIsTooSmallException(Integer.valueOf(numberOfColumns), Integer.valueOf(2), true);
        wrapRows = wrapRowDim;
        wrapColumns = wrapColDim;
        neighbourhood = neighbourhoodType;
        int fLen = featuresList[0][0].length;
        network = new Network(0L, fLen);
        identifiers = new long[numberOfRows][numberOfColumns];
        for(int i = 0; i < numberOfRows; i++)
        {
            for(int j = 0; j < numberOfColumns; j++)
                identifiers[i][j] = network.createNeuron(featuresList[i][j]);

        }

        createLinks();
    }

    public NeuronSquareMesh2D(int numRows, boolean wrapRowDim, int numCols, boolean wrapColDim, SquareNeighbourhood neighbourhoodType, FeatureInitializer featureInit[])
    {
        if(numRows < 2)
            throw new NumberIsTooSmallException(Integer.valueOf(numRows), Integer.valueOf(2), true);
        if(numCols < 2)
            throw new NumberIsTooSmallException(Integer.valueOf(numCols), Integer.valueOf(2), true);
        numberOfRows = numRows;
        wrapRows = wrapRowDim;
        numberOfColumns = numCols;
        wrapColumns = wrapColDim;
        neighbourhood = neighbourhoodType;
        identifiers = new long[numberOfRows][numberOfColumns];
        int fLen = featureInit.length;
        network = new Network(0L, fLen);
        for(int i = 0; i < numRows; i++)
        {
            for(int j = 0; j < numCols; j++)
            {
                double features[] = new double[fLen];
                for(int fIndex = 0; fIndex < fLen; fIndex++)
                    features[fIndex] = featureInit[fIndex].value();

                identifiers[i][j] = network.createNeuron(features);
            }

        }

        createLinks();
    }

    public Network getNetwork()
    {
        return network;
    }

    public int getNumberOfRows()
    {
        return numberOfRows;
    }

    public int getNumberOfColumns()
    {
        return numberOfColumns;
    }

    public Neuron getNeuron(int i, int j)
    {
        if(i < 0 || i >= numberOfRows)
            throw new OutOfRangeException(Integer.valueOf(i), Integer.valueOf(0), Integer.valueOf(numberOfRows - 1));
        if(j < 0 || j >= numberOfColumns)
            throw new OutOfRangeException(Integer.valueOf(j), Integer.valueOf(0), Integer.valueOf(numberOfColumns - 1));
        else
            return network.getNeuron(identifiers[i][j]);
    }

    private void createLinks()
    {
        List linkEnd = new ArrayList();
        int iLast = numberOfRows - 1;
        int jLast = numberOfColumns - 1;
        for(int i = 0; i < numberOfRows; i++)
        {
            for(int j = 0; j < numberOfColumns; j++)
            {
                linkEnd.clear();
                static class _cls1
                {

                    static final int $SwitchMap$org$apache$commons$math3$ml$neuralnet$SquareNeighbourhood[];

                    static 
                    {
                        $SwitchMap$org$apache$commons$math3$ml$neuralnet$SquareNeighbourhood = new int[SquareNeighbourhood.values().length];
                        try
                        {
                            $SwitchMap$org$apache$commons$math3$ml$neuralnet$SquareNeighbourhood[SquareNeighbourhood.MOORE.ordinal()] = 1;
                        }
                        catch(NoSuchFieldError ex) { }
                        try
                        {
                            $SwitchMap$org$apache$commons$math3$ml$neuralnet$SquareNeighbourhood[SquareNeighbourhood.VON_NEUMANN.ordinal()] = 2;
                        }
                        catch(NoSuchFieldError ex) { }
                    }
                }

                switch(_cls1..SwitchMap.org.apache.commons.math3.ml.neuralnet.SquareNeighbourhood[neighbourhood.ordinal()])
                {
                case 1: // '\001'
                    if(i > 0)
                    {
                        if(j > 0)
                            linkEnd.add(Long.valueOf(identifiers[i - 1][j - 1]));
                        if(j < jLast)
                            linkEnd.add(Long.valueOf(identifiers[i - 1][j + 1]));
                    }
                    if(i < iLast)
                    {
                        if(j > 0)
                            linkEnd.add(Long.valueOf(identifiers[i + 1][j - 1]));
                        if(j < jLast)
                            linkEnd.add(Long.valueOf(identifiers[i + 1][j + 1]));
                    }
                    if(wrapRows)
                        if(i == 0)
                        {
                            if(j > 0)
                                linkEnd.add(Long.valueOf(identifiers[iLast][j - 1]));
                            if(j < jLast)
                                linkEnd.add(Long.valueOf(identifiers[iLast][j + 1]));
                        } else
                        if(i == iLast)
                        {
                            if(j > 0)
                                linkEnd.add(Long.valueOf(identifiers[0][j - 1]));
                            if(j < jLast)
                                linkEnd.add(Long.valueOf(identifiers[0][j + 1]));
                        }
                    if(wrapColumns)
                        if(j == 0)
                        {
                            if(i > 0)
                                linkEnd.add(Long.valueOf(identifiers[i - 1][jLast]));
                            if(i < iLast)
                                linkEnd.add(Long.valueOf(identifiers[i + 1][jLast]));
                        } else
                        if(j == jLast)
                        {
                            if(i > 0)
                                linkEnd.add(Long.valueOf(identifiers[i - 1][0]));
                            if(i < iLast)
                                linkEnd.add(Long.valueOf(identifiers[i + 1][0]));
                        }
                    if(wrapRows && wrapColumns)
                        if(i == 0 && j == 0)
                            linkEnd.add(Long.valueOf(identifiers[iLast][jLast]));
                        else
                        if(i == 0 && j == jLast)
                            linkEnd.add(Long.valueOf(identifiers[iLast][0]));
                        else
                        if(i == iLast && j == 0)
                            linkEnd.add(Long.valueOf(identifiers[0][jLast]));
                        else
                        if(i == iLast && j == jLast)
                            linkEnd.add(Long.valueOf(identifiers[0][0]));
                    // fall through

                case 2: // '\002'
                    if(i > 0)
                        linkEnd.add(Long.valueOf(identifiers[i - 1][j]));
                    if(i < iLast)
                        linkEnd.add(Long.valueOf(identifiers[i + 1][j]));
                    if(wrapRows)
                        if(i == 0)
                            linkEnd.add(Long.valueOf(identifiers[iLast][j]));
                        else
                        if(i == iLast)
                            linkEnd.add(Long.valueOf(identifiers[0][j]));
                    if(j > 0)
                        linkEnd.add(Long.valueOf(identifiers[i][j - 1]));
                    if(j < jLast)
                        linkEnd.add(Long.valueOf(identifiers[i][j + 1]));
                    if(wrapColumns)
                        if(j == 0)
                            linkEnd.add(Long.valueOf(identifiers[i][jLast]));
                        else
                        if(j == jLast)
                            linkEnd.add(Long.valueOf(identifiers[i][0]));
                    break;

                default:
                    throw new MathInternalError();
                }
                Neuron aNeuron = network.getNeuron(identifiers[i][j]);
                Neuron bNeuron;
                for(Iterator i$ = linkEnd.iterator(); i$.hasNext(); network.addLink(aNeuron, bNeuron))
                {
                    long b = ((Long)i$.next()).longValue();
                    bNeuron = network.getNeuron(b);
                }

            }

        }

    }

    private void readObject(ObjectInputStream in)
    {
        throw new IllegalStateException();
    }

    private Object writeReplace()
    {
        double featuresList[][][] = new double[numberOfRows][numberOfColumns][];
        for(int i = 0; i < numberOfRows; i++)
        {
            for(int j = 0; j < numberOfColumns; j++)
                featuresList[i][j] = getNeuron(i, j).getFeatures();

        }

        return new SerializationProxy(wrapRows, wrapColumns, neighbourhood, featuresList);
    }

    private final Network network;
    private final int numberOfRows;
    private final int numberOfColumns;
    private final boolean wrapRows;
    private final boolean wrapColumns;
    private final SquareNeighbourhood neighbourhood;
    private final long identifiers[][];
}
