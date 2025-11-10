// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   KMeansPlusPlusClusterer.java

package org.apache.commons.math.stat.clustering;

import java.util.*;

// Referenced classes of package org.apache.commons.math.stat.clustering:
//            Cluster, Clusterable

public class KMeansPlusPlusClusterer
{

    public KMeansPlusPlusClusterer(Random random)
    {
        this.random = random;
    }

    public List cluster(Collection points, int k, int maxIterations)
    {
        List clusters = chooseInitialCenters(points, k, random);
        assignPointsToClusters(clusters, points);
        int max = maxIterations >= 0 ? maxIterations : 0x7fffffff;
        for(int count = 0; count < max; count++)
        {
            boolean clusteringChanged = false;
            List newClusters = new ArrayList();
            Clusterable newCenter;
            for(Iterator i$ = clusters.iterator(); i$.hasNext(); newClusters.add(new Cluster(newCenter)))
            {
                Cluster cluster = (Cluster)i$.next();
                newCenter = (Clusterable)cluster.getCenter().centroidOf(cluster.getPoints());
                if(!newCenter.equals(cluster.getCenter()))
                    clusteringChanged = true;
            }

            if(!clusteringChanged)
                return clusters;
            assignPointsToClusters(newClusters, points);
            clusters = newClusters;
        }

        return clusters;
    }

    private static void assignPointsToClusters(Collection clusters, Collection points)
    {
        Clusterable p;
        Cluster cluster;
        for(Iterator i$ = points.iterator(); i$.hasNext(); cluster.addPoint(p))
        {
            p = (Clusterable)i$.next();
            cluster = getNearestCluster(clusters, p);
        }

    }

    private static List chooseInitialCenters(Collection points, int k, Random random)
    {
        List pointSet = new ArrayList(points);
        List resultSet = new ArrayList();
        Clusterable firstPoint = (Clusterable)pointSet.remove(random.nextInt(pointSet.size()));
        resultSet.add(new Cluster(firstPoint));
        double dx2[] = new double[pointSet.size()];
label0:
        do
        {
            if(resultSet.size() < k)
            {
                int sum = 0;
                for(int i = 0; i < pointSet.size(); i++)
                {
                    Clusterable p = (Clusterable)pointSet.get(i);
                    Cluster nearest = getNearestCluster(resultSet, p);
                    double d = p.distanceFrom(nearest.getCenter());
                    sum = (int)((double)sum + d * d);
                    dx2[i] = sum;
                }

                double r = random.nextDouble() * (double)sum;
                int i = 0;
                do
                {
                    if(i >= dx2.length)
                        continue label0;
                    if(dx2[i] >= r)
                    {
                        Clusterable p = (Clusterable)pointSet.remove(i);
                        resultSet.add(new Cluster(p));
                        continue label0;
                    }
                    i++;
                } while(true);
            }
            return resultSet;
        } while(true);
    }

    private static Cluster getNearestCluster(Collection clusters, Clusterable point)
    {
        double minDistance = 1.7976931348623157E+308D;
        Cluster minCluster = null;
        Iterator i$ = clusters.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Cluster c = (Cluster)i$.next();
            double distance = point.distanceFrom(c.getCenter());
            if(distance < minDistance)
            {
                minDistance = distance;
                minCluster = c;
            }
        } while(true);
        return minCluster;
    }

    private final Random random;
}
