// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CommunityDistribution.java

package org.graphstream.algorithm.measure;

import java.util.*;
import org.apache.commons.math.stat.descriptive.moment.Mean;
import org.apache.commons.math.stat.descriptive.moment.StandardDeviation;

// Referenced classes of package org.graphstream.algorithm.measure:
//            CommunityMeasure

public class CommunityDistribution extends CommunityMeasure
{

    public CommunityDistribution(String marker)
    {
        super(marker);
        biggestCommunity = null;
        smallestCommunity = null;
        avgSize = 0.0F;
        stdevSize = 0.0F;
    }

    public void compute()
    {
        if(graphChanged)
        {
            M = (float)communities.size();
            int maxSize = 0;
            int minSize = 0x7fffffff;
            double distribution[] = new double[(int)M];
            int k = 0;
            Mean mean = new Mean();
            StandardDeviation stdev = new StandardDeviation();
            Iterator i$ = communities.keySet().iterator();
            do
            {
                if(!i$.hasNext())
                    break;
                Object c = i$.next();
                distribution[k++] = ((HashSet)communities.get(c)).size();
                if(((HashSet)communities.get(c)).size() > maxSize)
                {
                    biggestCommunity = c;
                    maxSize = ((HashSet)communities.get(c)).size();
                }
                if(((HashSet)communities.get(c)).size() < minSize)
                {
                    smallestCommunity = c;
                    minSize = ((HashSet)communities.get(c)).size();
                }
            } while(true);
            avgSize = (float)mean.evaluate(distribution);
            stdevSize = (float)stdev.evaluate(distribution);
            graphChanged = false;
        }
    }

    public int number()
    {
        return (int)M;
    }

    public Object biggestCommunity()
    {
        return biggestCommunity;
    }

    public Object smallestCommunity()
    {
        return smallestCommunity;
    }

    public int maxCommunitySize()
    {
        if(communities.get(biggestCommunity) == null)
            return 0;
        else
            return ((HashSet)communities.get(biggestCommunity)).size();
    }

    public int minCommunitySize()
    {
        if(communities.get(smallestCommunity) == null)
            return 0;
        else
            return ((HashSet)communities.get(smallestCommunity)).size();
    }

    public float average()
    {
        return avgSize;
    }

    public float stdev()
    {
        return stdevSize;
    }

    public String toString()
    {
        compute();
        return (new StringBuilder()).append((int)M).append(" ").append(avgSize).append(" ").append(stdevSize).append(" ").append(minCommunitySize()).append(" (").append(smallestCommunity).append(") ").append(maxCommunitySize()).append(" (").append(biggestCommunity).append(")").toString();
    }

    protected Object biggestCommunity;
    protected Object smallestCommunity;
    protected float avgSize;
    protected float stdevSize;
}
