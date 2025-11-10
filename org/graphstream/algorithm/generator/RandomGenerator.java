// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RandomGenerator.java

package org.graphstream.algorithm.generator;

import java.util.*;
import org.graphstream.algorithm.util.RandomTools;

// Referenced classes of package org.graphstream.algorithm.generator:
//            BaseGenerator

public class RandomGenerator extends BaseGenerator
{

    public RandomGenerator()
    {
        this(1.0D, true, false);
    }

    public RandomGenerator(double averageDegree)
    {
        this(averageDegree, true, false);
    }

    public RandomGenerator(double averageDegree, boolean allowRemove)
    {
        this(averageDegree, allowRemove, false);
    }

    public RandomGenerator(double averageDegree, boolean allowRemove, boolean directed)
    {
        super(directed, true);
        init(averageDegree, allowRemove);
    }

    public RandomGenerator(double averageDegree, boolean allowRemove, boolean directed, String nodeAttribute, String edgeAttribute)
    {
        super(directed, true, nodeAttribute, edgeAttribute);
        init(averageDegree, allowRemove);
    }

    public void begin()
    {
        if(allowRemove)
            edgeIds = new ArrayList();
        subset = new HashSet();
        for(nodeCount = 0; nodeCount <= (int)averageDegree; nodeCount++)
            addNode((new StringBuilder()).append(nodeCount).append("").toString());

        for(int i = 0; i < nodeCount; i++)
        {
            for(int j = i + 1; j < nodeCount; j++)
            {
                String edgeId = (new StringBuilder()).append(i).append("_").append(j).toString();
                addEdge(edgeId, (new StringBuilder()).append(i).append("").toString(), (new StringBuilder()).append(j).append("").toString());
                if(allowRemove)
                    edgeIds.add(edgeId);
            }

        }

    }

    public boolean nextEvents()
    {
        double addProbability = averageDegree / (double)nodeCount;
        if(allowRemove)
            removeExistingEdges(1.0D / (double)nodeCount);
        else
            addProbability /= 2D;
        addNode((new StringBuilder()).append(nodeCount).append("").toString());
        addNewEdges(addProbability);
        nodeCount++;
        return true;
    }

    public void end()
    {
        super.end();
        if(allowRemove)
        {
            edgeIds.clear();
            edgeIds = null;
        }
        subset.clear();
        subset = null;
    }

    protected void init(double averageDegree, boolean allowRemove)
    {
        if(averageDegree < 0.0D)
        {
            throw new IllegalArgumentException("The average degree must be non negative");
        } else
        {
            this.averageDegree = averageDegree;
            this.allowRemove = allowRemove;
            return;
        }
    }

    protected void addNewEdges(double p)
    {
        RandomTools.randomPsubset(nodeCount, p, subset, random);
        String nodeId = (new StringBuilder()).append(nodeCount).append("").toString();
        Iterator i$ = subset.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            int i = ((Integer)i$.next()).intValue();
            String edgeId = (new StringBuilder()).append(i).append("_").append(nodeId).toString();
            addEdge(edgeId, (new StringBuilder()).append(i).append("").toString(), nodeId);
            if(allowRemove)
                edgeIds.add(edgeId);
        } while(true);
    }

    protected void removeExistingEdges(double p)
    {
        RandomTools.randomPsubset(edgeIds.size(), p, subset, random);
        for(int last = edgeIds.size() - 1; !subset.isEmpty(); last--)
        {
            if(subset.contains(Integer.valueOf(last)))
            {
                subset.remove(Integer.valueOf(last));
                delEdge((String)edgeIds.get(last));
            } else
            {
                Iterator it = subset.iterator();
                int i = ((Integer)it.next()).intValue();
                it.remove();
                delEdge((String)edgeIds.get(i));
                edgeIds.set(i, edgeIds.get(last));
            }
            edgeIds.remove(last);
        }

    }

    protected double averageDegree;
    protected boolean allowRemove;
    protected List edgeIds;
    protected Set subset;
    protected int nodeCount;
}
