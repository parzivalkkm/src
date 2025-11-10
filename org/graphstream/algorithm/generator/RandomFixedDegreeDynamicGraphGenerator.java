// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RandomFixedDegreeDynamicGraphGenerator.java

package org.graphstream.algorithm.generator;

import java.util.Random;
import org.graphstream.algorithm.Toolkit;
import org.graphstream.graph.Graph;
import org.graphstream.graph.Node;

// Referenced classes of package org.graphstream.algorithm.generator:
//            BaseGenerator

public class RandomFixedDegreeDynamicGraphGenerator extends BaseGenerator
{

    public RandomFixedDegreeDynamicGraphGenerator()
    {
        this(50, 5D, 0.10000000149011612D);
    }

    public RandomFixedDegreeDynamicGraphGenerator(int nbVertices, double meanDegreeLimit, double nervousness)
    {
        step = 1;
        deltaStep = 100;
        currentNodeId = 0;
        setUseInternalGraph(true);
        this.nbVertices = nbVertices;
        this.meanDegreeLimit = meanDegreeLimit;
        this.nervousness = nervousness;
    }

    public double meanDegree()
    {
        return (2D * (double)internalGraph.getEdgeCount()) / (double)internalGraph.getNodeCount();
    }

    protected String getEdgeId(String src, String trg)
    {
        if(src.compareTo(trg) < 0)
            return String.format("%s_%s", new Object[] {
                src, trg
            });
        else
            return String.format("%s_%s", new Object[] {
                trg, src
            });
    }

    public void begin()
    {
        step = 0;
    }

    public boolean nextEvents()
    {
        sendStepBegins(sourceId, step);
        int nbSuppressions = (int)((double)random.nextFloat() * ((double)internalGraph.getNodeCount() * nervousness));
        for(int r = 1; r <= nbSuppressions; r++)
        {
            String dead = Toolkit.randomNode(internalGraph, random).getId();
            delNode(dead);
        }

        int nbCreations = (int)((double)random.nextFloat() * (((double)(nbVertices - internalGraph.getNodeCount()) * Math.log(step)) / Math.log(step + deltaStep)));
        for(int c = 1; c <= nbCreations; c++)
        {
            String nodeId = String.format("%d", new Object[] {
                Integer.valueOf(currentNodeId++)
            });
            addNode(nodeId);
        }

        double degreMoyen = meanDegree();
        int nbCreationsEdges = (int)((double)random.nextFloat() * (((meanDegreeLimit - degreMoyen) * (double)(internalGraph.getNodeCount() / 2) * Math.log(step)) / Math.log(step + deltaStep)));
        if(internalGraph.getNodeCount() > 1)
        {
            for(int c = 1; c <= nbCreationsEdges; c++)
            {
                String source;
                String dest;
                do
                {
                    source = Toolkit.randomNode(internalGraph, random).getId();
                    dest = Toolkit.randomNode(internalGraph, random).getId();
                } while(source.equals(dest));
                String idEdge;
                for(idEdge = getEdgeId(source, dest); internalGraph.getEdge(idEdge) != null || source.equals(dest); idEdge = getEdgeId(source, dest))
                    dest = Toolkit.randomNode(internalGraph, random).getId();

                addEdge(idEdge, source, dest);
            }

        }
        step++;
        return false;
    }

    public void end()
    {
        super.end();
    }

    protected int nbVertices;
    protected double meanDegreeLimit;
    protected double nervousness;
    protected int step;
    protected int deltaStep;
    protected int currentNodeId;
}
