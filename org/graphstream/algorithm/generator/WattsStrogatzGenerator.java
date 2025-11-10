// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WattsStrogatzGenerator.java

package org.graphstream.algorithm.generator;

import java.util.Random;
import org.graphstream.graph.Graph;

// Referenced classes of package org.graphstream.algorithm.generator:
//            BaseGenerator

public class WattsStrogatzGenerator extends BaseGenerator
{

    public WattsStrogatzGenerator(int n, int k, double beta)
    {
        setUseInternalGraph(true);
        if(n <= k)
            throw new RuntimeException("parameter n must be >> k");
        if(beta < 0.0D || beta > 1.0D)
            throw new RuntimeException("parameter beta must be between 0 and 1");
        if(k % 2 != 0)
            throw new RuntimeException("parameter k must be even");
        if(k < 2)
        {
            throw new RuntimeException("parameter k must be >= 2");
        } else
        {
            this.n = n;
            this.k = k;
            this.beta = beta;
            return;
        }
    }

    public void begin()
    {
        double step = 6.2831853071795862D / (double)n;
        double x = 0.0D;
        for(int i = 0; i < n; i++)
        {
            addNode(nodeId(i), Math.cos(x), Math.sin(x));
            x += step;
        }

        int kk = k / 2;
        for(int i = 0; i < n; i++)
        {
            for(int j = 1; j <= kk; j++)
            {
                int jj = (i + j) % n;
                addEdge(edgeId(i, jj), nodeId(i), nodeId(jj));
            }

        }

        current = 0;
    }

    public boolean nextEvents()
    {
        int kk = k / 2;
        if(current < n)
        {
            for(int j = 1; j <= kk; j++)
            {
                int jj = (current + j) % n;
                if(random.nextDouble() >= beta)
                    continue;
                delEdge(edgeId(current, jj));
                int newTarget = chooseNewNode(current, jj);
                String edgeId = edgeId(current, newTarget);
                if(internalGraph.getEdge(edgeId) == null)
                    addEdge(edgeId, nodeId(current), nodeId(newTarget));
            }

            current++;
            return true;
        } else
        {
            return false;
        }
    }

    public void end()
    {
        super.end();
    }

    protected String nodeId(int id)
    {
        return String.format("%d", new Object[] {
            Integer.valueOf(id)
        });
    }

    protected String edgeId(int from, int to)
    {
        if(from > to)
        {
            to += from;
            from = to - from;
            to -= from;
        }
        return String.format("%d_%d", new Object[] {
            Integer.valueOf(from), Integer.valueOf(to)
        });
    }

    protected int chooseNewNode(int avoid, int old)
    {
        int newId = 0;
        boolean exists = true;
        do
        {
            newId = random.nextInt(n);
            exists = internalGraph.getEdge(edgeId(avoid, newId)) != null;
        } while(newId == avoid || exists);
        return newId;
    }

    protected int n;
    protected int k;
    protected double beta;
    protected int current;
}
