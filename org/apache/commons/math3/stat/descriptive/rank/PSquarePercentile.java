// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PSquarePercentile.java

package org.apache.commons.math3.stat.descriptive.rank;

import java.io.*;
import java.text.DecimalFormat;
import java.util.*;
import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.analysis.interpolation.*;
import org.apache.commons.math3.exception.InsufficientDataException;
import org.apache.commons.math3.exception.OutOfRangeException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.stat.descriptive.*;
import org.apache.commons.math3.util.*;

public class PSquarePercentile extends AbstractStorelessUnivariateStatistic
    implements StorelessUnivariateStatistic, Serializable
{
    protected static interface PSquareMarkers
        extends Cloneable
    {

        public abstract double getPercentileValue();

        public abstract Object clone();

        public abstract double height(int i);

        public abstract double processDataPoint(double d);

        public abstract double estimate(int i);
    }

    private static class FixedCapacityList extends ArrayList
        implements Serializable
    {

        public boolean add(Object e)
        {
            return size() >= capacity ? false : super.add(e);
        }

        public boolean addAll(Collection collection)
        {
            boolean isCollectionLess = collection != null && collection.size() + size() <= capacity;
            return isCollectionLess ? super.addAll(collection) : false;
        }

        private static final long serialVersionUID = 0x1fb23a5193bdf8a7L;
        private final int capacity;

        public FixedCapacityList(int fixedCapacity)
        {
            super(fixedCapacity);
            capacity = fixedCapacity;
        }
    }

    private static class Marker
        implements Serializable, Cloneable
    {

        private Marker previous(Marker previousMarker)
        {
            MathUtils.checkNotNull(previousMarker);
            previous = previousMarker;
            return this;
        }

        private Marker next(Marker nextMarker)
        {
            MathUtils.checkNotNull(nextMarker);
            next = nextMarker;
            return this;
        }

        private Marker index(int indexOfMarker)
        {
            index = indexOfMarker;
            return this;
        }

        private void updateDesiredPosition()
        {
            desiredMarkerPosition += desiredMarkerIncrement;
        }

        private void incrementPosition(int d)
        {
            intMarkerPosition += d;
        }

        private double difference()
        {
            return desiredMarkerPosition - intMarkerPosition;
        }

        private double estimate()
        {
            double di = difference();
            boolean isNextHigher = next.intMarkerPosition - intMarkerPosition > 1.0D;
            boolean isPreviousLower = previous.intMarkerPosition - intMarkerPosition < -1D;
            if(di >= 1.0D && isNextHigher || di <= -1D && isPreviousLower)
            {
                int d = di < 0.0D ? -1 : 1;
                double xval[] = {
                    previous.intMarkerPosition, intMarkerPosition, next.intMarkerPosition
                };
                double yval[] = {
                    previous.markerHeight, markerHeight, next.markerHeight
                };
                double xD = intMarkerPosition + (double)d;
                UnivariateFunction univariateFunction = nonLinear.interpolate(xval, yval);
                markerHeight = univariateFunction.value(xD);
                if(isEstimateBad(yval, markerHeight))
                {
                    int delta = xD - xval[1] <= 0.0D ? -1 : 1;
                    double xBad[] = {
                        xval[1], xval[1 + delta]
                    };
                    double yBad[] = {
                        yval[1], yval[1 + delta]
                    };
                    MathArrays.sortInPlace(xBad, new double[][] {
                        yBad
                    });
                    univariateFunction = linear.interpolate(xBad, yBad);
                    markerHeight = univariateFunction.value(xD);
                }
                incrementPosition(d);
            }
            return markerHeight;
        }

        private boolean isEstimateBad(double y[], double yD)
        {
            return yD <= y[0] || yD >= y[2];
        }

        public boolean equals(Object o)
        {
            boolean result = false;
            if(this == o)
                result = true;
            else
            if(o != null && (o instanceof Marker))
            {
                Marker that = (Marker)o;
                result = Double.compare(markerHeight, that.markerHeight) == 0;
                result = result && Double.compare(intMarkerPosition, that.intMarkerPosition) == 0;
                result = result && Double.compare(desiredMarkerPosition, that.desiredMarkerPosition) == 0;
                result = result && Double.compare(desiredMarkerIncrement, that.desiredMarkerIncrement) == 0;
                result = result && next.index == that.next.index;
                result = result && previous.index == that.previous.index;
            }
            return result;
        }

        public int hashCode()
        {
            return Arrays.hashCode(new double[] {
                markerHeight, intMarkerPosition, desiredMarkerIncrement, desiredMarkerPosition, (double)previous.index, (double)next.index
            });
        }

        private void readObject(ObjectInputStream anInstream)
            throws ClassNotFoundException, IOException
        {
            anInstream.defaultReadObject();
            previous = next = this;
            linear = new LinearInterpolator();
        }

        public Object clone()
        {
            return new Marker(markerHeight, desiredMarkerPosition, desiredMarkerIncrement, intMarkerPosition);
        }

        public String toString()
        {
            return String.format("index=%.0f,n=%.0f,np=%.2f,q=%.2f,dn=%.2f,prev=%d,next=%d", new Object[] {
                Double.valueOf(index), Double.valueOf(Precision.round(intMarkerPosition, 0)), Double.valueOf(Precision.round(desiredMarkerPosition, 2)), Double.valueOf(Precision.round(markerHeight, 2)), Double.valueOf(Precision.round(desiredMarkerIncrement, 2)), Integer.valueOf(previous.index), Integer.valueOf(next.index)
            });
        }

        private static final long serialVersionUID = 0xce5fec8f7100a4c1L;
        private int index;
        private double intMarkerPosition;
        private double desiredMarkerPosition;
        private double markerHeight;
        private double desiredMarkerIncrement;
        private transient Marker next;
        private transient Marker previous;
        private final UnivariateInterpolator nonLinear;
        private transient UnivariateInterpolator linear;









        private Marker()
        {
            nonLinear = new NevilleInterpolator();
            linear = new LinearInterpolator();
            next = previous = this;
        }

        private Marker(double heightOfMarker, double makerPositionDesired, double markerPositionIncrement, double markerPositionNumber)
        {
            this();
            markerHeight = heightOfMarker;
            desiredMarkerPosition = makerPositionDesired;
            desiredMarkerIncrement = markerPositionIncrement;
            intMarkerPosition = markerPositionNumber;
        }


        Marker(double x0, double x1, double x2, double x3, _cls1 x4)
        {
            this(x0, x1, x2, x3);
        }
    }

    private static class Markers
        implements PSquareMarkers, Serializable
    {

        private static Marker[] createMarkerArray(List initialFive, double p)
        {
            int countObserved = initialFive != null ? initialFive.size() : -1;
            if(countObserved < 5)
            {
                throw new InsufficientDataException(LocalizedFormats.INSUFFICIENT_OBSERVED_POINTS_IN_SAMPLE, new Object[] {
                    Integer.valueOf(countObserved), Integer.valueOf(5)
                });
            } else
            {
                Collections.sort(initialFive);
                return (new Marker[] {
                    new Marker(), new Marker(((Double)initialFive.get(0)).doubleValue(), 1.0D, 0.0D, 1.0D), new Marker(((Double)initialFive.get(1)).doubleValue(), 1.0D + 2D * p, p / 2D, 2D), new Marker(((Double)initialFive.get(2)).doubleValue(), 1.0D + 4D * p, p, 3D), new Marker(((Double)initialFive.get(3)).doubleValue(), 3D + 2D * p, (1.0D + p) / 2D, 4D), new Marker(((Double)initialFive.get(4)).doubleValue(), 5D, 1.0D, 5D)
                });
            }
        }

        public int hashCode()
        {
            return Arrays.deepHashCode(markerArray);
        }

        public boolean equals(Object o)
        {
            boolean result = false;
            if(this == o)
                result = true;
            else
            if(o != null && (o instanceof Markers))
            {
                Markers that = (Markers)o;
                result = Arrays.deepEquals(markerArray, that.markerArray);
            }
            return result;
        }

        public double processDataPoint(double inputDataPoint)
        {
            int kthCell = findCellAndUpdateMinMax(inputDataPoint);
            incrementPositions(1, kthCell + 1, 5);
            updateDesiredPositions();
            adjustHeightsOfMarkers();
            return getPercentileValue();
        }

        public double getPercentileValue()
        {
            return height(3);
        }

        private int findCellAndUpdateMinMax(double observation)
        {
            k = -1;
            if(observation < height(1))
            {
                markerArray[1].markerHeight = observation;
                k = 1;
            } else
            if(observation < height(2))
                k = 1;
            else
            if(observation < height(3))
                k = 2;
            else
            if(observation < height(4))
                k = 3;
            else
            if(observation <= height(5))
            {
                k = 4;
            } else
            {
                markerArray[5].markerHeight = observation;
                k = 4;
            }
            return k;
        }

        private void adjustHeightsOfMarkers()
        {
            for(int i = 2; i <= 4; i++)
                estimate(i);

        }

        public double estimate(int index)
        {
            if(index < 2 || index > 4)
                throw new OutOfRangeException(Integer.valueOf(index), Integer.valueOf(2), Integer.valueOf(4));
            else
                return markerArray[index].estimate();
        }

        private void incrementPositions(int d, int startIndex, int endIndex)
        {
            for(int i = startIndex; i <= endIndex; i++)
                markerArray[i].incrementPosition(d);

        }

        private void updateDesiredPositions()
        {
            for(int i = 1; i < markerArray.length; i++)
                markerArray[i].updateDesiredPosition();

        }

        private void readObject(ObjectInputStream anInputStream)
            throws ClassNotFoundException, IOException
        {
            anInputStream.defaultReadObject();
            for(int i = 1; i < 5; i++)
                markerArray[i].previous(markerArray[i - 1]).super.next(markerArray[i + 1]).super.index(i);

            markerArray[0].previous(markerArray[0]).super.next(markerArray[1]).super.index(0);
            markerArray[5].previous(markerArray[4]).super.next(markerArray[5]).super.index(5);
        }

        public double height(int markerIndex)
        {
            if(markerIndex >= markerArray.length || markerIndex <= 0)
                throw new OutOfRangeException(Integer.valueOf(markerIndex), Integer.valueOf(1), Integer.valueOf(markerArray.length));
            else
                return markerArray[markerIndex].markerHeight;
        }

        public Object clone()
        {
            return new Markers(new Marker[] {
                new Marker(), (Marker)markerArray[1].clone(), (Marker)markerArray[2].clone(), (Marker)markerArray[3].clone(), (Marker)markerArray[4].clone(), (Marker)markerArray[5].clone()
            });
        }

        public String toString()
        {
            return String.format("m1=[%s],m2=[%s],m3=[%s],m4=[%s],m5=[%s]", new Object[] {
                markerArray[1].toString(), markerArray[2].toString(), markerArray[3].toString(), markerArray[4].toString(), markerArray[5].toString()
            });
        }

        private static final long serialVersionUID = 1L;
        private static final int LOW = 2;
        private static final int HIGH = 4;
        private final Marker markerArray[];
        private transient int k;

        private Markers(Marker theMarkerArray[])
        {
            k = -1;
            MathUtils.checkNotNull(theMarkerArray);
            markerArray = theMarkerArray;
            for(int i = 1; i < 5; i++)
                markerArray[i].previous(markerArray[i - 1]).super.next(markerArray[i + 1]).super.index(i);

            markerArray[0].previous(markerArray[0]).super.next(markerArray[1]).super.index(0);
            markerArray[5].previous(markerArray[4]).super.next(markerArray[5]).super.index(5);
        }

        private Markers(List initialFive, double p)
        {
            this(createMarkerArray(initialFive, p));
        }

        Markers(List x0, double x1, _cls1 x2)
        {
            this(x0, x1);
        }
    }


    public PSquarePercentile(double p)
    {
        initialFive = new FixedCapacityList(5);
        markers = null;
        pValue = (0.0D / 0.0D);
        if(p > 100D || p < 0.0D)
        {
            throw new OutOfRangeException(LocalizedFormats.OUT_OF_RANGE, Double.valueOf(p), Integer.valueOf(0), Integer.valueOf(100));
        } else
        {
            quantile = p / 100D;
            return;
        }
    }

    PSquarePercentile()
    {
        this(50D);
    }

    public int hashCode()
    {
        double result = getResult();
        result = Double.isNaN(result) ? 37D : result;
        double markersHash = markers != null ? markers.hashCode() : 0.0D;
        double toHash[] = {
            result, quantile, markersHash, (double)countOfObservations
        };
        return Arrays.hashCode(toHash);
    }

    public boolean equals(Object o)
    {
        boolean result = false;
        if(this == o)
            result = true;
        else
        if(o != null && (o instanceof PSquarePercentile))
        {
            PSquarePercentile that = (PSquarePercentile)o;
            boolean isNotNull = markers != null && that.markers != null;
            boolean isNull = markers == null && that.markers == null;
            result = isNotNull ? markers.equals(that.markers) : isNull;
            result = result && getN() == that.getN();
        }
        return result;
    }

    public void increment(double observation)
    {
        countOfObservations++;
        lastObservation = observation;
        if(markers == null)
        {
            if(initialFive.add(Double.valueOf(observation)))
            {
                Collections.sort(initialFive);
                pValue = ((Double)initialFive.get((int)(quantile * (double)(initialFive.size() - 1)))).doubleValue();
                return;
            }
            markers = newMarkers(initialFive, quantile);
        }
        pValue = markers.processDataPoint(observation);
    }

    public String toString()
    {
        if(markers == null)
            return String.format("obs=%s pValue=%s", new Object[] {
                DECIMAL_FORMAT.format(lastObservation), DECIMAL_FORMAT.format(pValue)
            });
        else
            return String.format("obs=%s markers=%s", new Object[] {
                DECIMAL_FORMAT.format(lastObservation), markers.toString()
            });
    }

    public long getN()
    {
        return countOfObservations;
    }

    public StorelessUnivariateStatistic copy()
    {
        PSquarePercentile copy = new PSquarePercentile(100D * quantile);
        if(markers != null)
            copy.markers = (PSquareMarkers)markers.clone();
        copy.countOfObservations = countOfObservations;
        copy.pValue = pValue;
        copy.initialFive.clear();
        copy.initialFive.addAll(initialFive);
        return copy;
    }

    public double quantile()
    {
        return quantile;
    }

    public void clear()
    {
        markers = null;
        initialFive.clear();
        countOfObservations = 0L;
        pValue = (0.0D / 0.0D);
    }

    public double getResult()
    {
        if(Double.compare(quantile, 1.0D) == 0)
            pValue = maximum();
        else
        if(Double.compare(quantile, 0.0D) == 0)
            pValue = minimum();
        return pValue;
    }

    private double maximum()
    {
        double val = (0.0D / 0.0D);
        if(markers != null)
            val = markers.height(5);
        else
        if(!initialFive.isEmpty())
            val = ((Double)initialFive.get(initialFive.size() - 1)).doubleValue();
        return val;
    }

    private double minimum()
    {
        double val = (0.0D / 0.0D);
        if(markers != null)
            val = markers.height(1);
        else
        if(!initialFive.isEmpty())
            val = ((Double)initialFive.get(0)).doubleValue();
        return val;
    }

    public static PSquareMarkers newMarkers(List initialFive, double p)
    {
        return new Markers(initialFive, p);
    }

    public volatile UnivariateStatistic copy()
    {
        return copy();
    }

    private static final int PSQUARE_CONSTANT = 5;
    private static final double DEFAULT_QUANTILE_DESIRED = 50D;
    private static final long serialVersionUID = 0x1fb215f05fe93297L;
    private static final DecimalFormat DECIMAL_FORMAT = new DecimalFormat("00.00");
    private final List initialFive;
    private final double quantile;
    private transient double lastObservation;
    private PSquareMarkers markers;
    private double pValue;
    private long countOfObservations;

}
