// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Spectrum.java

package org.graphstream.algorithm;

import org.apache.commons.math3.linear.*;
import org.graphstream.algorithm.generator.BarabasiAlbertGenerator;
import org.graphstream.graph.*;
import org.graphstream.graph.implementations.AdjacencyListGraph;

// Referenced classes of package org.graphstream.algorithm:
//            NotInitializedException, Algorithm

public class Spectrum
    implements Algorithm
{
    public static final class EigenValuesAlgorithm extends Enum
    {

        public static EigenValuesAlgorithm[] values()
        {
            return (EigenValuesAlgorithm[])$VALUES.clone();
        }

        public static EigenValuesAlgorithm valueOf(String name)
        {
            return (EigenValuesAlgorithm)Enum.valueOf(org/graphstream/algorithm/Spectrum$EigenValuesAlgorithm, name);
        }

        public static final EigenValuesAlgorithm POWER_ITERATION;
        public static final EigenValuesAlgorithm INVERSE_ITERATION;
        private static final EigenValuesAlgorithm $VALUES[];

        static 
        {
            POWER_ITERATION = new EigenValuesAlgorithm("POWER_ITERATION", 0);
            INVERSE_ITERATION = new EigenValuesAlgorithm("INVERSE_ITERATION", 1);
            $VALUES = (new EigenValuesAlgorithm[] {
                POWER_ITERATION, INVERSE_ITERATION
            });
        }

        private EigenValuesAlgorithm(String s, int i)
        {
            super(s, i);
        }
    }


    public Spectrum()
    {
    }

    public void init(Graph graph)
    {
        if(graph == null)
        {
            throw new NullPointerException();
        } else
        {
            this.graph = graph;
            return;
        }
    }

    public void compute()
    {
        if(graph == null)
            throw new NotInitializedException(this);
        int m = graph.getNodeCount();
        RealMatrix a = new Array2DRowRealMatrix(m, m);
        for(int idx1 = 0; idx1 < m; idx1++)
        {
            for(int idx2 = 0; idx2 < m; idx2++)
            {
                Edge e = graph.getNode(idx1).getEdgeToward(idx2);
                a.setEntry(idx1, idx2, e == null ? 0.0D : 1.0D);
            }

        }

        decomposition = new EigenDecomposition(a, 0.0D);
    }

    public int getEigenvaluesCount()
    {
        double values[] = decomposition.getRealEigenvalues();
        return values != null ? values.length : 0;
    }

    public double getEigenvalue(int i)
    {
        return decomposition.getRealEigenvalue(i);
    }

    public double[] getEigenvalues()
    {
        return decomposition.getRealEigenvalues();
    }

    public double[] getEigenvector(int i)
    {
        return decomposition.getEigenvector(i).toArray();
    }

    public double getLargestEigenvalue()
    {
        double values[] = decomposition.getRealEigenvalues();
        double max = 4.9406564584124654E-324D;
        if(values != null)
        {
            for(int i = 0; i < values.length; i++)
                max = Math.max(max, values[i]);

        }
        return max;
    }

    public static transient void main(String args[])
    {
        Graph g = new AdjacencyListGraph("g");
        BarabasiAlbertGenerator gen = new BarabasiAlbertGenerator();
        gen.addSink(g);
        gen.begin();
        for(int i = 0; i < 200; i++)
            gen.nextEvents();

        gen.end();
        Spectrum spectrum = new Spectrum();
        spectrum.init(g);
        spectrum.compute();
    }

    protected EigenValuesAlgorithm mode;
    protected Graph graph;
    protected EigenDecomposition decomposition;
}
