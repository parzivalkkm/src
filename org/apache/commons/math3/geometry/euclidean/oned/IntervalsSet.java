// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntervalsSet.java

package org.apache.commons.math3.geometry.euclidean.oned;

import java.util.*;
import org.apache.commons.math3.geometry.Point;
import org.apache.commons.math3.geometry.partitioning.*;
import org.apache.commons.math3.util.Precision;

// Referenced classes of package org.apache.commons.math3.geometry.euclidean.oned:
//            OrientedPoint, Vector1D, Interval

public class IntervalsSet extends AbstractRegion
    implements Iterable
{
    private class SubIntervalsIterator
        implements Iterator
    {

        private void selectPending()
        {
            BSPTree start;
            for(start = current; start != null && !isIntervalStart(start); start = nextInternalNode(start));
            if(start == null)
            {
                current = null;
                pending = null;
                return;
            }
            BSPTree end;
            for(end = start; end != null && !isIntervalEnd(end); end = nextInternalNode(end));
            if(end != null)
            {
                pending = (new double[] {
                    getAngle(start), getAngle(end)
                });
                current = end;
            } else
            {
                pending = (new double[] {
                    getAngle(start), (1.0D / 0.0D)
                });
                current = null;
            }
        }

        public boolean hasNext()
        {
            return pending != null;
        }

        public double[] next()
        {
            if(pending == null)
            {
                throw new NoSuchElementException();
            } else
            {
                double next[] = pending;
                selectPending();
                return next;
            }
        }

        public void remove()
        {
            throw new UnsupportedOperationException();
        }

        public volatile Object next()
        {
            return next();
        }

        private BSPTree current;
        private double pending[];
        final IntervalsSet this$0;

        public SubIntervalsIterator()
        {
            this$0 = IntervalsSet.this;
            super();
            current = getFirstIntervalBoundary();
            if(current == null)
            {
                if(((Boolean)getFirstLeaf(getTree(false)).getAttribute()).booleanValue())
                    pending = (new double[] {
                        (-1.0D / 0.0D), (1.0D / 0.0D)
                    });
                else
                    pending = null;
            } else
            if(isIntervalEnd(current))
                pending = (new double[] {
                    (-1.0D / 0.0D), getAngle(current)
                });
            else
                selectPending();
        }
    }


    public IntervalsSet(double tolerance)
    {
        super(tolerance);
    }

    public IntervalsSet(double lower, double upper, double tolerance)
    {
        super(buildTree(lower, upper, tolerance), tolerance);
    }

    public IntervalsSet(BSPTree tree, double tolerance)
    {
        super(tree, tolerance);
    }

    public IntervalsSet(Collection boundary, double tolerance)
    {
        super(boundary, tolerance);
    }

    /**
     * @deprecated Method IntervalsSet is deprecated
     */

    public IntervalsSet()
    {
        this(1E-010D);
    }

    /**
     * @deprecated Method IntervalsSet is deprecated
     */

    public IntervalsSet(double lower, double upper)
    {
        this(lower, upper, 1E-010D);
    }

    /**
     * @deprecated Method IntervalsSet is deprecated
     */

    public IntervalsSet(BSPTree tree)
    {
        this(tree, 1E-010D);
    }

    /**
     * @deprecated Method IntervalsSet is deprecated
     */

    public IntervalsSet(Collection boundary)
    {
        this(boundary, 1E-010D);
    }

    private static BSPTree buildTree(double lower, double upper, double tolerance)
    {
        if(Double.isInfinite(lower) && lower < 0.0D)
            if(Double.isInfinite(upper) && upper > 0.0D)
            {
                return new BSPTree(Boolean.TRUE);
            } else
            {
                SubHyperplane upperCut = (new OrientedPoint(new Vector1D(upper), true, tolerance)).wholeHyperplane();
                return new BSPTree(upperCut, new BSPTree(Boolean.FALSE), new BSPTree(Boolean.TRUE), null);
            }
        SubHyperplane lowerCut = (new OrientedPoint(new Vector1D(lower), false, tolerance)).wholeHyperplane();
        if(Double.isInfinite(upper) && upper > 0.0D)
        {
            return new BSPTree(lowerCut, new BSPTree(Boolean.FALSE), new BSPTree(Boolean.TRUE), null);
        } else
        {
            SubHyperplane upperCut = (new OrientedPoint(new Vector1D(upper), true, tolerance)).wholeHyperplane();
            return new BSPTree(lowerCut, new BSPTree(Boolean.FALSE), new BSPTree(upperCut, new BSPTree(Boolean.FALSE), new BSPTree(Boolean.TRUE), null), null);
        }
    }

    public IntervalsSet buildNew(BSPTree tree)
    {
        return new IntervalsSet(tree, getTolerance());
    }

    protected void computeGeometricalProperties()
    {
        if(getTree(false).getCut() == null)
        {
            setBarycenter(Vector1D.NaN);
            setSize(((Boolean)getTree(false).getAttribute()).booleanValue() ? (1.0D / 0.0D) : 0.0D);
        } else
        {
            double size = 0.0D;
            double sum = 0.0D;
            for(Iterator i$ = asList().iterator(); i$.hasNext();)
            {
                Interval interval = (Interval)i$.next();
                size += interval.getSize();
                sum += interval.getSize() * interval.getBarycenter();
            }

            setSize(size);
            if(Double.isInfinite(size))
                setBarycenter(Vector1D.NaN);
            else
            if(size >= Precision.SAFE_MIN)
                setBarycenter(new Vector1D(sum / size));
            else
                setBarycenter(((OrientedPoint)getTree(false).getCut().getHyperplane()).getLocation());
        }
    }

    public double getInf()
    {
        BSPTree node = getTree(false);
        double inf = (1.0D / 0.0D);
        OrientedPoint op;
        for(; node.getCut() != null; node = op.isDirect() ? node.getMinus() : node.getPlus())
        {
            op = (OrientedPoint)node.getCut().getHyperplane();
            inf = op.getLocation().getX();
        }

        return ((Boolean)node.getAttribute()).booleanValue() ? (-1.0D / 0.0D) : inf;
    }

    public double getSup()
    {
        BSPTree node = getTree(false);
        double sup = (-1.0D / 0.0D);
        OrientedPoint op;
        for(; node.getCut() != null; node = op.isDirect() ? node.getPlus() : node.getMinus())
        {
            op = (OrientedPoint)node.getCut().getHyperplane();
            sup = op.getLocation().getX();
        }

        return ((Boolean)node.getAttribute()).booleanValue() ? (1.0D / 0.0D) : sup;
    }

    public BoundaryProjection projectToBoundary(Point point)
    {
        double x = ((Vector1D)point).getX();
        double previous = (-1.0D / 0.0D);
        for(Iterator i$ = iterator(); i$.hasNext();)
        {
            double a[] = (double[])i$.next();
            if(x < a[0])
            {
                double previousOffset = x - previous;
                double currentOffset = a[0] - x;
                if(previousOffset < currentOffset)
                    return new BoundaryProjection(point, finiteOrNullPoint(previous), previousOffset);
                else
                    return new BoundaryProjection(point, finiteOrNullPoint(a[0]), currentOffset);
            }
            if(x <= a[1])
            {
                double offset0 = a[0] - x;
                double offset1 = x - a[1];
                if(offset0 < offset1)
                    return new BoundaryProjection(point, finiteOrNullPoint(a[1]), offset1);
                else
                    return new BoundaryProjection(point, finiteOrNullPoint(a[0]), offset0);
            }
            previous = a[1];
        }

        return new BoundaryProjection(point, finiteOrNullPoint(previous), x - previous);
    }

    private Vector1D finiteOrNullPoint(double x)
    {
        return Double.isInfinite(x) ? null : new Vector1D(x);
    }

    public List asList()
    {
        List list = new ArrayList();
        double a[];
        for(Iterator i$ = iterator(); i$.hasNext(); list.add(new Interval(a[0], a[1])))
            a = (double[])i$.next();

        return list;
    }

    private BSPTree getFirstLeaf(BSPTree root)
    {
        if(root.getCut() == null)
            return root;
        BSPTree smallest = null;
        for(BSPTree n = root; n != null; n = previousInternalNode(n))
            smallest = n;

        return leafBefore(smallest);
    }

    private BSPTree getFirstIntervalBoundary()
    {
        BSPTree node = getTree(false);
        if(node.getCut() == null)
            return null;
        for(node = getFirstLeaf(node).getParent(); node != null && !isIntervalStart(node) && !isIntervalEnd(node); node = nextInternalNode(node));
        return node;
    }

    private boolean isIntervalStart(BSPTree node)
    {
        if(((Boolean)leafBefore(node).getAttribute()).booleanValue())
            return false;
        return ((Boolean)leafAfter(node).getAttribute()).booleanValue();
    }

    private boolean isIntervalEnd(BSPTree node)
    {
        if(!((Boolean)leafBefore(node).getAttribute()).booleanValue())
            return false;
        return !((Boolean)leafAfter(node).getAttribute()).booleanValue();
    }

    private BSPTree nextInternalNode(BSPTree node)
    {
        if(childAfter(node).getCut() != null)
            return leafAfter(node).getParent();
        for(; isAfterParent(node); node = node.getParent());
        return node.getParent();
    }

    private BSPTree previousInternalNode(BSPTree node)
    {
        if(childBefore(node).getCut() != null)
            return leafBefore(node).getParent();
        for(; isBeforeParent(node); node = node.getParent());
        return node.getParent();
    }

    private BSPTree leafBefore(BSPTree node)
    {
        for(node = childBefore(node); node.getCut() != null; node = childAfter(node));
        return node;
    }

    private BSPTree leafAfter(BSPTree node)
    {
        for(node = childAfter(node); node.getCut() != null; node = childBefore(node));
        return node;
    }

    private boolean isBeforeParent(BSPTree node)
    {
        BSPTree parent = node.getParent();
        if(parent == null)
            return false;
        else
            return node == childBefore(parent);
    }

    private boolean isAfterParent(BSPTree node)
    {
        BSPTree parent = node.getParent();
        if(parent == null)
            return false;
        else
            return node == childAfter(parent);
    }

    private BSPTree childBefore(BSPTree node)
    {
        if(isDirect(node))
            return node.getMinus();
        else
            return node.getPlus();
    }

    private BSPTree childAfter(BSPTree node)
    {
        if(isDirect(node))
            return node.getPlus();
        else
            return node.getMinus();
    }

    private boolean isDirect(BSPTree node)
    {
        return ((OrientedPoint)node.getCut().getHyperplane()).isDirect();
    }

    private double getAngle(BSPTree node)
    {
        return ((OrientedPoint)node.getCut().getHyperplane()).getLocation().getX();
    }

    public Iterator iterator()
    {
        return new SubIntervalsIterator();
    }

    public volatile AbstractRegion buildNew(BSPTree x0)
    {
        return buildNew(x0);
    }

    public volatile Region buildNew(BSPTree x0)
    {
        return buildNew(x0);
    }

    private static final double DEFAULT_TOLERANCE = 1E-010D;






}
