// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BarabasiAlbertGenerator.java

package org.graphstream.algorithm.generator;

import java.util.*;

// Referenced classes of package org.graphstream.algorithm.generator:
//            BaseGenerator

public class BarabasiAlbertGenerator extends BaseGenerator
{

    public BarabasiAlbertGenerator()
    {
        this(1, false);
    }

    public BarabasiAlbertGenerator(int maxLinksPerStep)
    {
        this(maxLinksPerStep, false);
    }

    public BarabasiAlbertGenerator(int maxLinksPerStep, boolean exactlyMaxLinksPerStep)
    {
        this.exactlyMaxLinksPerStep = false;
        directed = false;
        this.maxLinksPerStep = maxLinksPerStep;
        this.exactlyMaxLinksPerStep = exactlyMaxLinksPerStep;
    }

    public int getMaxLinksPerStep()
    {
        return maxLinksPerStep;
    }

    public boolean produceExactlyMaxLinkPerStep()
    {
        return exactlyMaxLinksPerStep;
    }

    public void setMaxLinksPerStep(int max)
    {
        maxLinksPerStep = max <= 0 ? 1 : max;
    }

    public void setExactlyMaxLinksPerStep(boolean on)
    {
        exactlyMaxLinksPerStep = on;
    }

    public void begin()
    {
        addNode("0");
        addNode("1");
        addEdge("0_1", "0", "1");
        degrees = new ArrayList();
        degrees.add(Integer.valueOf(1));
        degrees.add(Integer.valueOf(1));
        sumDeg = 2;
        connected = new HashSet();
    }

    public boolean nextEvents()
    {
        int nodeCount = degrees.size();
        String newId = (new StringBuilder()).append(nodeCount).append("").toString();
        addNode(newId);
        int n = maxLinksPerStep;
        if(!exactlyMaxLinksPerStep)
            n = random.nextInt(n) + 1;
        n = Math.min(n, nodeCount);
        sumDegRemaining = sumDeg;
        for(int i = 0; i < n; i++)
            chooseAnotherNode();

        int i;
        for(Iterator i$ = connected.iterator(); i$.hasNext(); degrees.set(i, Integer.valueOf(((Integer)degrees.get(i)).intValue() + 1)))
        {
            i = ((Integer)i$.next()).intValue();
            addEdge((new StringBuilder()).append(newId).append("_").append(i).toString(), newId, (new StringBuilder()).append(i).append("").toString());
        }

        connected.clear();
        degrees.add(Integer.valueOf(n));
        sumDeg += 2 * n;
        return true;
    }

    protected void chooseAnotherNode()
    {
        int r = random.nextInt(sumDegRemaining);
        int runningSum = 0;
        int i;
        for(i = 0; runningSum <= r; i++)
            if(!connected.contains(Integer.valueOf(i)))
                runningSum += ((Integer)degrees.get(i)).intValue();

        i--;
        connected.add(Integer.valueOf(i));
        sumDegRemaining -= ((Integer)degrees.get(i)).intValue();
    }

    public void end()
    {
        degrees.clear();
        degrees = null;
        connected = null;
        super.end();
    }

    protected ArrayList degrees;
    protected int maxLinksPerStep;
    protected boolean exactlyMaxLinksPerStep;
    protected int sumDeg;
    protected int sumDegRemaining;
    protected Set connected;
}
