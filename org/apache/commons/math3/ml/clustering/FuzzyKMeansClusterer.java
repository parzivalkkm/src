// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FuzzyKMeansClusterer.java

package org.apache.commons.math3.ml.clustering;

import java.util.*;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.linear.MatrixUtils;
import org.apache.commons.math3.linear.RealMatrix;
import org.apache.commons.math3.ml.distance.DistanceMeasure;
import org.apache.commons.math3.ml.distance.EuclideanDistance;
import org.apache.commons.math3.random.JDKRandomGenerator;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.util.*;

// Referenced classes of package org.apache.commons.math3.ml.clustering:
//            Clusterer, Clusterable, CentroidCluster, DoublePoint

public class FuzzyKMeansClusterer extends Clusterer
{

    public FuzzyKMeansClusterer(int k, double fuzziness)
        throws NumberIsTooSmallException
    {
        this(k, fuzziness, -1, ((DistanceMeasure) (new EuclideanDistance())));
    }

    public FuzzyKMeansClusterer(int k, double fuzziness, int maxIterations, DistanceMeasure measure)
        throws NumberIsTooSmallException
    {
        this(k, fuzziness, maxIterations, measure, 0.001D, ((RandomGenerator) (new JDKRandomGenerator())));
    }

    public FuzzyKMeansClusterer(int k, double fuzziness, int maxIterations, DistanceMeasure measure, double epsilon, 
            RandomGenerator random)
        throws NumberIsTooSmallException
    {
        super(measure);
        if(fuzziness <= 1.0D)
        {
            throw new NumberIsTooSmallException(Double.valueOf(fuzziness), Double.valueOf(1.0D), false);
        } else
        {
            this.k = k;
            this.fuzziness = fuzziness;
            this.maxIterations = maxIterations;
            this.epsilon = epsilon;
            this.random = random;
            membershipMatrix = (double[][])null;
            points = null;
            clusters = null;
            return;
        }
    }

    public int getK()
    {
        return k;
    }

    public double getFuzziness()
    {
        return fuzziness;
    }

    public int getMaxIterations()
    {
        return maxIterations;
    }

    public double getEpsilon()
    {
        return epsilon;
    }

    public RandomGenerator getRandomGenerator()
    {
        return random;
    }

    public RealMatrix getMembershipMatrix()
    {
        if(membershipMatrix == null)
            throw new MathIllegalStateException();
        else
            return MatrixUtils.createRealMatrix(membershipMatrix);
    }

    public List getDataPoints()
    {
        return points;
    }

    public List getClusters()
    {
        return clusters;
    }

    public double getObjectiveFunctionValue()
    {
        if(points == null || clusters == null)
            throw new MathIllegalStateException();
        int i = 0;
        double objFunction = 0.0D;
        for(Iterator i$ = points.iterator(); i$.hasNext();)
        {
            Clusterable point = (Clusterable)i$.next();
            int j = 0;
            for(Iterator i$ = clusters.iterator(); i$.hasNext();)
            {
                CentroidCluster cluster = (CentroidCluster)i$.next();
                double dist = distance(point, cluster.getCenter());
                objFunction += dist * dist * FastMath.pow(membershipMatrix[i][j], fuzziness);
                j++;
            }

            i++;
        }

        return objFunction;
    }

    public List cluster(Collection dataPoints)
        throws MathIllegalArgumentException
    {
        MathUtils.checkNotNull(dataPoints);
        int size = dataPoints.size();
        if(size < k)
            throw new NumberIsTooSmallException(Integer.valueOf(size), Integer.valueOf(k), false);
        points = Collections.unmodifiableList(new ArrayList(dataPoints));
        clusters = new ArrayList();
        membershipMatrix = new double[size][k];
        double oldMatrix[][] = new double[size][k];
        if(size == 0)
            return clusters;
        initializeMembershipMatrix();
        int pointDimension = ((Clusterable)points.get(0)).getPoint().length;
        for(int i = 0; i < k; i++)
            clusters.add(new CentroidCluster(new DoublePoint(new double[pointDimension])));

        int iteration = 0;
        int max = maxIterations >= 0 ? maxIterations : 0x7fffffff;
        double difference = 0.0D;
        do
        {
            saveMembershipMatrix(oldMatrix);
            updateClusterCenters();
            updateMembershipMatrix();
            difference = calculateMaxMembershipChange(oldMatrix);
        } while(difference > epsilon && ++iteration < max);
        return clusters;
    }

    private void updateClusterCenters()
    {
        int j = 0;
        List newClusters = new ArrayList(k);
        for(Iterator i$ = clusters.iterator(); i$.hasNext();)
        {
            CentroidCluster cluster = (CentroidCluster)i$.next();
            Clusterable center = cluster.getCenter();
            int i = 0;
            double arr[] = new double[center.getPoint().length];
            double sum = 0.0D;
            for(Iterator i$ = points.iterator(); i$.hasNext();)
            {
                Clusterable point = (Clusterable)i$.next();
                double u = FastMath.pow(membershipMatrix[i][j], fuzziness);
                double pointArr[] = point.getPoint();
                for(int idx = 0; idx < arr.length; idx++)
                    arr[idx] += u * pointArr[idx];

                sum += u;
                i++;
            }

            MathArrays.scaleInPlace(1.0D / sum, arr);
            newClusters.add(new CentroidCluster(new DoublePoint(arr)));
            j++;
        }

        clusters.clear();
        clusters = newClusters;
    }

    private void updateMembershipMatrix()
    {
        for(int i = 0; i < points.size(); i++)
        {
            Clusterable point = (Clusterable)points.get(i);
            double maxMembership = 4.9406564584124654E-324D;
            int newCluster = -1;
            for(int j = 0; j < clusters.size(); j++)
            {
                double sum = 0.0D;
                double distA = FastMath.abs(distance(point, ((CentroidCluster)clusters.get(j)).getCenter()));
                if(distA != 0.0D)
                {
                    Iterator i$ = clusters.iterator();
                    do
                    {
                        if(!i$.hasNext())
                            break;
                        CentroidCluster c = (CentroidCluster)i$.next();
                        double distB = FastMath.abs(distance(point, c.getCenter()));
                        if(distB == 0.0D)
                        {
                            sum = (1.0D / 0.0D);
                            break;
                        }
                        sum += FastMath.pow(distA / distB, 2D / (fuzziness - 1.0D));
                    } while(true);
                }
                double membership;
                if(sum == 0.0D)
                    membership = 1.0D;
                else
                if(sum == (1.0D / 0.0D))
                    membership = 0.0D;
                else
                    membership = 1.0D / sum;
                membershipMatrix[i][j] = membership;
                if(membershipMatrix[i][j] > maxMembership)
                {
                    maxMembership = membershipMatrix[i][j];
                    newCluster = j;
                }
            }

            ((CentroidCluster)clusters.get(newCluster)).addPoint(point);
        }

    }

    private void initializeMembershipMatrix()
    {
        for(int i = 0; i < points.size(); i++)
        {
            for(int j = 0; j < k; j++)
                membershipMatrix[i][j] = random.nextDouble();

            membershipMatrix[i] = MathArrays.normalizeArray(membershipMatrix[i], 1.0D);
        }

    }

    private double calculateMaxMembershipChange(double matrix[][])
    {
        double maxMembership = 0.0D;
        for(int i = 0; i < points.size(); i++)
        {
            for(int j = 0; j < clusters.size(); j++)
            {
                double v = FastMath.abs(membershipMatrix[i][j] - matrix[i][j]);
                maxMembership = FastMath.max(v, maxMembership);
            }

        }

        return maxMembership;
    }

    private void saveMembershipMatrix(double matrix[][])
    {
        for(int i = 0; i < points.size(); i++)
            System.arraycopy(membershipMatrix[i], 0, matrix[i], 0, clusters.size());

    }

    private static final double DEFAULT_EPSILON = 0.001D;
    private final int k;
    private final int maxIterations;
    private final double fuzziness;
    private final double epsilon;
    private final RandomGenerator random;
    private double membershipMatrix[][];
    private List points;
    private List clusters;
}
