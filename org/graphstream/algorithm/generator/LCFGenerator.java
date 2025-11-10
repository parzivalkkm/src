// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LCFGenerator.java

package org.graphstream.algorithm.generator;

import java.util.HashSet;
import java.util.Iterator;

// Referenced classes of package org.graphstream.algorithm.generator:
//            BaseGenerator

public class LCFGenerator extends BaseGenerator
{
    public static class LCF
    {

        int repeat;
        int steps[];

        public transient LCF(int repeat, int steps[])
        {
            this.repeat = repeat;
            this.steps = steps;
        }
    }


    public LCFGenerator(LCF lcf, int initialRingSize, boolean canBeExtended)
    {
        this.lcf = lcf;
        crossed = new HashSet();
        this.initialRingSize = initialRingSize;
        this.canBeExtended = canBeExtended;
    }

    public void begin()
    {
        addNode(getNodeId(0));
        addNode(getNodeId(1));
        addNode(getNodeId(2));
        addEdge(getEdgeId(0, 1), getNodeId(0), getNodeId(1));
        addEdge(getEdgeId(1, 2), getNodeId(1), getNodeId(2));
        addEdge(getEdgeId(2, 0), getNodeId(2), getNodeId(0));
        n = 3;
        for(int i = n; i < initialRingSize; i++)
            increaseRing();

        flushCoords();
        makeLCF();
    }

    public boolean nextEvents()
    {
        if(canBeExtended)
        {
            increaseRing();
            makeLCF();
            flushCoords();
        }
        return canBeExtended;
    }

    protected void increaseRing()
    {
        addNode(getNodeId(n));
        delEdge(getEdgeId(n - 1, 0));
        addEdge(getEdgeId(n - 1, n), getNodeId(n - 1), getNodeId(n));
        addEdge(getEdgeId(n, 0), getNodeId(n), getNodeId(0));
        n++;
    }

    protected void makeLCF()
    {
        int i = 0;
        int r = 0;
        HashSet added = new HashSet();
        for(; r < lcf.repeat && i < n; r++)
        {
            for(int k = 0; k < lcf.steps.length && i < n; k++)
            {
                int j;
                for(j = (i + lcf.steps[k]) % n; j < 0; j += n);
                String edge = getEdgeId(i, j);
                if(!crossed.contains(edge) && !added.contains(edge))
                    addEdge(edge, getNodeId(i), getNodeId(j));
                added.add(edge);
                i++;
            }

        }

        Iterator i$ = crossed.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            String edge = (String)i$.next();
            if(!added.contains(edge))
                delEdge(edge);
        } while(true);
        crossed.clear();
        crossed = added;
    }

    protected void flushCoords()
    {
        double d = 6.2831853071795862D / (double)n;
        for(int i = 0; i < n; i++)
        {
            sendNodeAttributeChanged(sourceId, getNodeId(i), "x", null, Double.valueOf(Math.cos((double)i * d)));
            sendNodeAttributeChanged(sourceId, getNodeId(i), "y", null, Double.valueOf(Math.sin((double)i * d)));
        }

    }

    protected String getNodeId(int i)
    {
        return String.format("%03d", new Object[] {
            Integer.valueOf(i)
        });
    }

    protected String getEdgeId(int i1, int i2)
    {
        if(i1 > i2)
        {
            int t = i1;
            i1 = i2;
            i2 = t;
        }
        return String.format("%03d_%03d", new Object[] {
            Integer.valueOf(i1), Integer.valueOf(i2)
        });
    }

    private int n;
    private int initialRingSize;
    private HashSet crossed;
    protected LCF lcf;
    protected boolean canBeExtended;
}
