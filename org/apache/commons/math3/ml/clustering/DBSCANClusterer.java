// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DBSCANClusterer.java

package org.apache.commons.math3.ml.clustering;

import java.util.*;
import org.apache.commons.math3.exception.NotPositiveException;
import org.apache.commons.math3.exception.NullArgumentException;
import org.apache.commons.math3.ml.distance.DistanceMeasure;
import org.apache.commons.math3.ml.distance.EuclideanDistance;
import org.apache.commons.math3.util.MathUtils;

// Referenced classes of package org.apache.commons.math3.ml.clustering:
//            Clusterer, Clusterable, Cluster

public class DBSCANClusterer extends Clusterer
{
    private static final class PointStatus extends Enum
    {

        public static PointStatus[] values()
        {
            return (PointStatus[])$VALUES.clone();
        }

        public static PointStatus valueOf(String name)
        {
            return (PointStatus)Enum.valueOf(org/apache/commons/math3/ml/clustering/DBSCANClusterer$PointStatus, name);
        }

        public static final PointStatus NOISE;
        public static final PointStatus PART_OF_CLUSTER;
        private static final PointStatus $VALUES[];

        static 
        {
            NOISE = new PointStatus("NOISE", 0);
            PART_OF_CLUSTER = new PointStatus("PART_OF_CLUSTER", 1);
            $VALUES = (new PointStatus[] {
                NOISE, PART_OF_CLUSTER
            });
        }

        private PointStatus(String s, int i)
        {
            super(s, i);
        }
    }


    public DBSCANClusterer(double eps, int minPts)
        throws NotPositiveException
    {
        this(eps, minPts, ((DistanceMeasure) (new EuclideanDistance())));
    }

    public DBSCANClusterer(double eps, int minPts, DistanceMeasure measure)
        throws NotPositiveException
    {
        super(measure);
        if(eps < 0.0D)
            throw new NotPositiveException(Double.valueOf(eps));
        if(minPts < 0)
        {
            throw new NotPositiveException(Integer.valueOf(minPts));
        } else
        {
            this.eps = eps;
            this.minPts = minPts;
            return;
        }
    }

    public double getEps()
    {
        return eps;
    }

    public int getMinPts()
    {
        return minPts;
    }

    public List cluster(Collection points)
        throws NullArgumentException
    {
        MathUtils.checkNotNull(points);
        List clusters = new ArrayList();
        Map visited = new HashMap();
        Iterator i$ = points.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Clusterable point = (Clusterable)i$.next();
            if(visited.get(point) == null)
            {
                List neighbors = getNeighbors(point, points);
                if(neighbors.size() >= minPts)
                {
                    Cluster cluster = new Cluster();
                    clusters.add(expandCluster(cluster, point, neighbors, points, visited));
                } else
                {
                    visited.put(point, PointStatus.NOISE);
                }
            }
        } while(true);
        return clusters;
    }

    private Cluster expandCluster(Cluster cluster, Clusterable point, List neighbors, Collection points, Map visited)
    {
        cluster.addPoint(point);
        visited.put(point, PointStatus.PART_OF_CLUSTER);
        List seeds = new ArrayList(neighbors);
        for(int index = 0; index < seeds.size(); index++)
        {
            Clusterable current = (Clusterable)seeds.get(index);
            PointStatus pStatus = (PointStatus)visited.get(current);
            if(pStatus == null)
            {
                List currentNeighbors = getNeighbors(current, points);
                if(currentNeighbors.size() >= minPts)
                    seeds = merge(seeds, currentNeighbors);
            }
            if(pStatus != PointStatus.PART_OF_CLUSTER)
            {
                visited.put(current, PointStatus.PART_OF_CLUSTER);
                cluster.addPoint(current);
            }
        }

        return cluster;
    }

    private List getNeighbors(Clusterable point, Collection points)
    {
        List neighbors = new ArrayList();
        Iterator i$ = points.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Clusterable neighbor = (Clusterable)i$.next();
            if(point != neighbor && distance(neighbor, point) <= eps)
                neighbors.add(neighbor);
        } while(true);
        return neighbors;
    }

    private List merge(List one, List two)
    {
        Set oneSet = new HashSet(one);
        Iterator i$ = two.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Clusterable item = (Clusterable)i$.next();
            if(!oneSet.contains(item))
                one.add(item);
        } while(true);
        return one;
    }

    private final double eps;
    private final int minPts;
}
