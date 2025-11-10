// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   KMeansPlusPlusClusterer.java

package org.apache.commons.math3.ml.clustering;

import java.util.*;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.ml.distance.DistanceMeasure;
import org.apache.commons.math3.ml.distance.EuclideanDistance;
import org.apache.commons.math3.random.JDKRandomGenerator;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.stat.descriptive.moment.Variance;
import org.apache.commons.math3.util.MathUtils;

// Referenced classes of package org.apache.commons.math3.ml.clustering:
//            Clusterer, CentroidCluster, Clusterable, Cluster, 
//            DoublePoint

public class KMeansPlusPlusClusterer extends Clusterer
{
    public static final class EmptyClusterStrategy extends Enum
    {

        public static EmptyClusterStrategy[] values()
        {
            return (EmptyClusterStrategy[])$VALUES.clone();
        }

        public static EmptyClusterStrategy valueOf(String name)
        {
            return (EmptyClusterStrategy)Enum.valueOf(org/apache/commons/math3/ml/clustering/KMeansPlusPlusClusterer$EmptyClusterStrategy, name);
        }

        public static final EmptyClusterStrategy LARGEST_VARIANCE;
        public static final EmptyClusterStrategy LARGEST_POINTS_NUMBER;
        public static final EmptyClusterStrategy FARTHEST_POINT;
        public static final EmptyClusterStrategy ERROR;
        private static final EmptyClusterStrategy $VALUES[];

        static 
        {
            LARGEST_VARIANCE = new EmptyClusterStrategy("LARGEST_VARIANCE", 0);
            LARGEST_POINTS_NUMBER = new EmptyClusterStrategy("LARGEST_POINTS_NUMBER", 1);
            FARTHEST_POINT = new EmptyClusterStrategy("FARTHEST_POINT", 2);
            ERROR = new EmptyClusterStrategy("ERROR", 3);
            $VALUES = (new EmptyClusterStrategy[] {
                LARGEST_VARIANCE, LARGEST_POINTS_NUMBER, FARTHEST_POINT, ERROR
            });
        }

        private EmptyClusterStrategy(String s, int i)
        {
            super(s, i);
        }
    }


    public KMeansPlusPlusClusterer(int k)
    {
        this(k, -1);
    }

    public KMeansPlusPlusClusterer(int k, int maxIterations)
    {
        this(k, maxIterations, ((DistanceMeasure) (new EuclideanDistance())));
    }

    public KMeansPlusPlusClusterer(int k, int maxIterations, DistanceMeasure measure)
    {
        this(k, maxIterations, measure, ((RandomGenerator) (new JDKRandomGenerator())));
    }

    public KMeansPlusPlusClusterer(int k, int maxIterations, DistanceMeasure measure, RandomGenerator random)
    {
        this(k, maxIterations, measure, random, EmptyClusterStrategy.LARGEST_VARIANCE);
    }

    public KMeansPlusPlusClusterer(int k, int maxIterations, DistanceMeasure measure, RandomGenerator random, EmptyClusterStrategy emptyStrategy)
    {
        super(measure);
        this.k = k;
        this.maxIterations = maxIterations;
        this.random = random;
        this.emptyStrategy = emptyStrategy;
    }

    public int getK()
    {
        return k;
    }

    public int getMaxIterations()
    {
        return maxIterations;
    }

    public RandomGenerator getRandomGenerator()
    {
        return random;
    }

    public EmptyClusterStrategy getEmptyClusterStrategy()
    {
        return emptyStrategy;
    }

    public List cluster(Collection points)
        throws MathIllegalArgumentException, ConvergenceException
    {
        MathUtils.checkNotNull(points);
        if(points.size() < k)
            throw new NumberIsTooSmallException(Integer.valueOf(points.size()), Integer.valueOf(k), false);
        List clusters = chooseInitialCenters(points);
        int assignments[] = new int[points.size()];
        assignPointsToClusters(clusters, points, assignments);
        int max = maxIterations >= 0 ? maxIterations : 0x7fffffff;
        for(int count = 0; count < max; count++)
        {
            boolean emptyCluster = false;
            List newClusters = new ArrayList();
            Clusterable newCenter;
            for(Iterator i$ = clusters.iterator(); i$.hasNext(); newClusters.add(new CentroidCluster(newCenter)))
            {
                CentroidCluster cluster = (CentroidCluster)i$.next();
                if(cluster.getPoints().isEmpty())
                {
                    static class _cls1
                    {

                        static final int $SwitchMap$org$apache$commons$math3$ml$clustering$KMeansPlusPlusClusterer$EmptyClusterStrategy[];

                        static 
                        {
                            $SwitchMap$org$apache$commons$math3$ml$clustering$KMeansPlusPlusClusterer$EmptyClusterStrategy = new int[EmptyClusterStrategy.values().length];
                            try
                            {
                                $SwitchMap$org$apache$commons$math3$ml$clustering$KMeansPlusPlusClusterer$EmptyClusterStrategy[EmptyClusterStrategy.LARGEST_VARIANCE.ordinal()] = 1;
                            }
                            catch(NoSuchFieldError ex) { }
                            try
                            {
                                $SwitchMap$org$apache$commons$math3$ml$clustering$KMeansPlusPlusClusterer$EmptyClusterStrategy[EmptyClusterStrategy.LARGEST_POINTS_NUMBER.ordinal()] = 2;
                            }
                            catch(NoSuchFieldError ex) { }
                            try
                            {
                                $SwitchMap$org$apache$commons$math3$ml$clustering$KMeansPlusPlusClusterer$EmptyClusterStrategy[EmptyClusterStrategy.FARTHEST_POINT.ordinal()] = 3;
                            }
                            catch(NoSuchFieldError ex) { }
                        }
                    }

                    switch(_cls1..SwitchMap.org.apache.commons.math3.ml.clustering.KMeansPlusPlusClusterer.EmptyClusterStrategy[emptyStrategy.ordinal()])
                    {
                    case 1: // '\001'
                        newCenter = getPointFromLargestVarianceCluster(clusters);
                        break;

                    case 2: // '\002'
                        newCenter = getPointFromLargestNumberCluster(clusters);
                        break;

                    case 3: // '\003'
                        newCenter = getFarthestPoint(clusters);
                        break;

                    default:
                        throw new ConvergenceException(LocalizedFormats.EMPTY_CLUSTER_IN_K_MEANS, new Object[0]);
                    }
                    emptyCluster = true;
                } else
                {
                    newCenter = centroidOf(cluster.getPoints(), cluster.getCenter().getPoint().length);
                }
            }

            int changes = assignPointsToClusters(newClusters, points, assignments);
            clusters = newClusters;
            if(changes == 0 && !emptyCluster)
                return clusters;
        }

        return clusters;
    }

    private int assignPointsToClusters(List clusters, Collection points, int assignments[])
    {
        int assignedDifferently = 0;
        int pointIndex = 0;
        for(Iterator i$ = points.iterator(); i$.hasNext();)
        {
            Clusterable p = (Clusterable)i$.next();
            int clusterIndex = getNearestCluster(clusters, p);
            if(clusterIndex != assignments[pointIndex])
                assignedDifferently++;
            CentroidCluster cluster = (CentroidCluster)clusters.get(clusterIndex);
            cluster.addPoint(p);
            assignments[pointIndex++] = clusterIndex;
        }

        return assignedDifferently;
    }

    private List chooseInitialCenters(Collection points)
    {
        List pointList = Collections.unmodifiableList(new ArrayList(points));
        int numPoints = pointList.size();
        boolean taken[] = new boolean[numPoints];
        List resultSet = new ArrayList();
        int firstPointIndex = random.nextInt(numPoints);
        Clusterable firstPoint = (Clusterable)pointList.get(firstPointIndex);
        resultSet.add(new CentroidCluster(firstPoint));
        taken[firstPointIndex] = true;
        double minDistSquared[] = new double[numPoints];
        for(int i = 0; i < numPoints; i++)
            if(i != firstPointIndex)
            {
                double d = distance(firstPoint, (Clusterable)pointList.get(i));
                minDistSquared[i] = d * d;
            }

        do
        {
            if(resultSet.size() >= k)
                break;
            double distSqSum = 0.0D;
            for(int i = 0; i < numPoints; i++)
                if(!taken[i])
                    distSqSum += minDistSquared[i];

            double r = random.nextDouble() * distSqSum;
            int nextPointIndex = -1;
            double sum = 0.0D;
            for(int i = 0; i < numPoints; i++)
            {
                if(taken[i])
                    continue;
                sum += minDistSquared[i];
                if(sum < r)
                    continue;
                nextPointIndex = i;
                break;
            }

            if(nextPointIndex == -1)
            {
                int i = numPoints - 1;
                do
                {
                    if(i < 0)
                        break;
                    if(!taken[i])
                    {
                        nextPointIndex = i;
                        break;
                    }
                    i--;
                } while(true);
            }
            if(nextPointIndex < 0)
                break;
            Clusterable p = (Clusterable)pointList.get(nextPointIndex);
            resultSet.add(new CentroidCluster(p));
            taken[nextPointIndex] = true;
            if(resultSet.size() < k)
            {
                int j = 0;
                while(j < numPoints) 
                {
                    if(!taken[j])
                    {
                        double d = distance(p, (Clusterable)pointList.get(j));
                        double d2 = d * d;
                        if(d2 < minDistSquared[j])
                            minDistSquared[j] = d2;
                    }
                    j++;
                }
            }
        } while(true);
        return resultSet;
    }

    private Clusterable getPointFromLargestVarianceCluster(Collection clusters)
        throws ConvergenceException
    {
        double maxVariance = (-1.0D / 0.0D);
        Cluster selected = null;
        Iterator i$ = clusters.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            CentroidCluster cluster = (CentroidCluster)i$.next();
            if(!cluster.getPoints().isEmpty())
            {
                Clusterable center = cluster.getCenter();
                Variance stat = new Variance();
                Clusterable point;
                for(Iterator i$ = cluster.getPoints().iterator(); i$.hasNext(); stat.increment(distance(point, center)))
                    point = (Clusterable)i$.next();

                double variance = stat.getResult();
                if(variance > maxVariance)
                {
                    maxVariance = variance;
                    selected = cluster;
                }
            }
        } while(true);
        if(selected == null)
        {
            throw new ConvergenceException(LocalizedFormats.EMPTY_CLUSTER_IN_K_MEANS, new Object[0]);
        } else
        {
            List selectedPoints = selected.getPoints();
            return (Clusterable)selectedPoints.remove(random.nextInt(selectedPoints.size()));
        }
    }

    private Clusterable getPointFromLargestNumberCluster(Collection clusters)
        throws ConvergenceException
    {
        int maxNumber = 0;
        Cluster selected = null;
        Iterator i$ = clusters.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Cluster cluster = (Cluster)i$.next();
            int number = cluster.getPoints().size();
            if(number > maxNumber)
            {
                maxNumber = number;
                selected = cluster;
            }
        } while(true);
        if(selected == null)
        {
            throw new ConvergenceException(LocalizedFormats.EMPTY_CLUSTER_IN_K_MEANS, new Object[0]);
        } else
        {
            List selectedPoints = selected.getPoints();
            return (Clusterable)selectedPoints.remove(random.nextInt(selectedPoints.size()));
        }
    }

    private Clusterable getFarthestPoint(Collection clusters)
        throws ConvergenceException
    {
        double maxDistance = (-1.0D / 0.0D);
        Cluster selectedCluster = null;
        int selectedPoint = -1;
        for(Iterator i$ = clusters.iterator(); i$.hasNext();)
        {
            CentroidCluster cluster = (CentroidCluster)i$.next();
            Clusterable center = cluster.getCenter();
            List points = cluster.getPoints();
            int i = 0;
            while(i < points.size()) 
            {
                double distance = distance((Clusterable)points.get(i), center);
                if(distance > maxDistance)
                {
                    maxDistance = distance;
                    selectedCluster = cluster;
                    selectedPoint = i;
                }
                i++;
            }
        }

        if(selectedCluster == null)
            throw new ConvergenceException(LocalizedFormats.EMPTY_CLUSTER_IN_K_MEANS, new Object[0]);
        else
            return (Clusterable)selectedCluster.getPoints().remove(selectedPoint);
    }

    private int getNearestCluster(Collection clusters, Clusterable point)
    {
        double minDistance = 1.7976931348623157E+308D;
        int clusterIndex = 0;
        int minCluster = 0;
        for(Iterator i$ = clusters.iterator(); i$.hasNext();)
        {
            CentroidCluster c = (CentroidCluster)i$.next();
            double distance = distance(point, c.getCenter());
            if(distance < minDistance)
            {
                minDistance = distance;
                minCluster = clusterIndex;
            }
            clusterIndex++;
        }

        return minCluster;
    }

    private Clusterable centroidOf(Collection points, int dimension)
    {
        double centroid[] = new double[dimension];
        for(Iterator i$ = points.iterator(); i$.hasNext();)
        {
            Clusterable p = (Clusterable)i$.next();
            double point[] = p.getPoint();
            int i = 0;
            while(i < centroid.length) 
            {
                centroid[i] += point[i];
                i++;
            }
        }

        for(int i = 0; i < centroid.length; i++)
            centroid[i] /= points.size();

        return new DoublePoint(centroid);
    }

    private final int k;
    private final int maxIterations;
    private final RandomGenerator random;
    private final EmptyClusterStrategy emptyStrategy;
}
