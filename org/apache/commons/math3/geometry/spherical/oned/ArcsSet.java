// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArcsSet.java

package org.apache.commons.math3.geometry.spherical.oned;

import java.util.*;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.geometry.Point;
import org.apache.commons.math3.geometry.partitioning.*;
import org.apache.commons.math3.util.*;

// Referenced classes of package org.apache.commons.math3.geometry.spherical.oned:
//            LimitAngle, S1Point, Arc

public class ArcsSet extends AbstractRegion
    implements Iterable
{
    public static class InconsistentStateAt2PiWrapping extends MathIllegalArgumentException
    {

        private static final long serialVersionUID = 0x133504bL;

        public InconsistentStateAt2PiWrapping()
        {
            super(LocalizedFormats.INCONSISTENT_STATE_AT_2_PI_WRAPPING, new Object[0]);
        }
    }

    public static class Split
    {

        public ArcsSet getPlus()
        {
            return plus;
        }

        public ArcsSet getMinus()
        {
            return minus;
        }

        private final ArcsSet plus;
        private final ArcsSet minus;

        private Split(ArcsSet plus, ArcsSet minus)
        {
            this.plus = plus;
            this.minus = minus;
        }

    }

    private class SubArcsIterator
        implements Iterator
    {

        private void selectPending()
        {
            BSPTree start;
            for(start = current; start != null && !isArcStart(start); start = nextInternalNode(start));
            if(start == null)
            {
                current = null;
                pending = null;
                return;
            }
            BSPTree end;
            for(end = start; end != null && !isArcEnd(end); end = nextInternalNode(end));
            if(end != null)
            {
                pending = (new double[] {
                    getAngle(start), getAngle(end)
                });
                current = end;
            } else
            {
                for(end = firstStart; end != null && !isArcEnd(end); end = previousInternalNode(end));
                if(end == null)
                    throw new MathInternalError();
                pending = (new double[] {
                    getAngle(start), getAngle(end) + 6.2831853071795862D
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

        private final BSPTree firstStart;
        private BSPTree current;
        private double pending[];
        final ArcsSet this$0;

        public SubArcsIterator()
        {
            this$0 = ArcsSet.this;
            super();
            firstStart = getFirstArcStart();
            current = firstStart;
            if(firstStart == null)
            {
                if(((Boolean)getFirstLeaf(getTree(false)).getAttribute()).booleanValue())
                    pending = (new double[] {
                        0.0D, 6.2831853071795862D
                    });
                else
                    pending = null;
            } else
            {
                selectPending();
            }
        }
    }


    public ArcsSet(double tolerance)
    {
        super(tolerance);
    }

    public ArcsSet(double lower, double upper, double tolerance)
        throws NumberIsTooLargeException
    {
        super(buildTree(lower, upper, tolerance), tolerance);
    }

    public ArcsSet(BSPTree tree, double tolerance)
        throws InconsistentStateAt2PiWrapping
    {
        super(tree, tolerance);
        check2PiConsistency();
    }

    public ArcsSet(Collection boundary, double tolerance)
        throws InconsistentStateAt2PiWrapping
    {
        super(boundary, tolerance);
        check2PiConsistency();
    }

    private static BSPTree buildTree(double lower, double upper, double tolerance)
        throws NumberIsTooLargeException
    {
        if(Precision.equals(lower, upper, 0) || upper - lower >= 6.2831853071795862D)
            return new BSPTree(Boolean.TRUE);
        if(lower > upper)
            throw new NumberIsTooLargeException(LocalizedFormats.ENDPOINTS_NOT_AN_INTERVAL, Double.valueOf(lower), Double.valueOf(upper), true);
        double normalizedLower = MathUtils.normalizeAngle(lower, 3.1415926535897931D);
        double normalizedUpper = normalizedLower + (upper - lower);
        SubHyperplane lowerCut = (new LimitAngle(new S1Point(normalizedLower), false, tolerance)).wholeHyperplane();
        if(normalizedUpper <= 6.2831853071795862D)
        {
            SubHyperplane upperCut = (new LimitAngle(new S1Point(normalizedUpper), true, tolerance)).wholeHyperplane();
            return new BSPTree(lowerCut, new BSPTree(Boolean.FALSE), new BSPTree(upperCut, new BSPTree(Boolean.FALSE), new BSPTree(Boolean.TRUE), null), null);
        } else
        {
            SubHyperplane upperCut = (new LimitAngle(new S1Point(normalizedUpper - 6.2831853071795862D), true, tolerance)).wholeHyperplane();
            return new BSPTree(lowerCut, new BSPTree(upperCut, new BSPTree(Boolean.FALSE), new BSPTree(Boolean.TRUE), null), new BSPTree(Boolean.TRUE), null);
        }
    }

    private void check2PiConsistency()
        throws InconsistentStateAt2PiWrapping
    {
        BSPTree root = getTree(false);
        if(root.getCut() == null)
            return;
        Boolean stateBefore = (Boolean)getFirstLeaf(root).getAttribute();
        Boolean stateAfter = (Boolean)getLastLeaf(root).getAttribute();
        if(stateBefore.booleanValue() ^ stateAfter.booleanValue())
            throw new InconsistentStateAt2PiWrapping();
        else
            return;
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

    private BSPTree getLastLeaf(BSPTree root)
    {
        if(root.getCut() == null)
            return root;
        BSPTree largest = null;
        for(BSPTree n = root; n != null; n = nextInternalNode(n))
            largest = n;

        return leafAfter(largest);
    }

    private BSPTree getFirstArcStart()
    {
        BSPTree node = getTree(false);
        if(node.getCut() == null)
            return null;
        for(node = getFirstLeaf(node).getParent(); node != null && !isArcStart(node); node = nextInternalNode(node));
        return node;
    }

    private boolean isArcStart(BSPTree node)
    {
        if(((Boolean)leafBefore(node).getAttribute()).booleanValue())
            return false;
        return ((Boolean)leafAfter(node).getAttribute()).booleanValue();
    }

    private boolean isArcEnd(BSPTree node)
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
        return ((LimitAngle)node.getCut().getHyperplane()).isDirect();
    }

    private double getAngle(BSPTree node)
    {
        return ((LimitAngle)node.getCut().getHyperplane()).getLocation().getAlpha();
    }

    public ArcsSet buildNew(BSPTree tree)
    {
        return new ArcsSet(tree, getTolerance());
    }

    protected void computeGeometricalProperties()
    {
        if(getTree(false).getCut() == null)
        {
            setBarycenter(S1Point.NaN);
            setSize(((Boolean)getTree(false).getAttribute()).booleanValue() ? 6.2831853071795862D : 0.0D);
        } else
        {
            double size = 0.0D;
            double sum = 0.0D;
            for(Iterator i$ = iterator(); i$.hasNext();)
            {
                double a[] = (double[])i$.next();
                double length = a[1] - a[0];
                size += length;
                sum += length * (a[0] + a[1]);
            }

            setSize(size);
            if(Precision.equals(size, 6.2831853071795862D, 0))
                setBarycenter(S1Point.NaN);
            else
            if(size >= Precision.SAFE_MIN)
            {
                setBarycenter(new S1Point(sum / (2D * size)));
            } else
            {
                LimitAngle limit = (LimitAngle)getTree(false).getCut().getHyperplane();
                setBarycenter(limit.getLocation());
            }
        }
    }

    public BoundaryProjection projectToBoundary(Point point)
    {
        double alpha = ((S1Point)point).getAlpha();
        boolean wrapFirst = false;
        double first = (0.0D / 0.0D);
        double previous = (0.0D / 0.0D);
        double a[];
        for(Iterator i$ = iterator(); i$.hasNext(); previous = a[1])
        {
            a = (double[])i$.next();
            if(Double.isNaN(first))
                first = a[0];
            if(wrapFirst)
                continue;
            if(alpha < a[0])
            {
                if(Double.isNaN(previous))
                {
                    wrapFirst = true;
                    continue;
                }
                double previousOffset = alpha - previous;
                double currentOffset = a[0] - alpha;
                if(previousOffset < currentOffset)
                    return new BoundaryProjection(point, new S1Point(previous), previousOffset);
                else
                    return new BoundaryProjection(point, new S1Point(a[0]), currentOffset);
            }
            if(alpha > a[1])
                continue;
            double offset0 = a[0] - alpha;
            double offset1 = alpha - a[1];
            if(offset0 < offset1)
                return new BoundaryProjection(point, new S1Point(a[1]), offset1);
            else
                return new BoundaryProjection(point, new S1Point(a[0]), offset0);
        }

        if(Double.isNaN(previous))
            return new BoundaryProjection(point, null, 6.2831853071795862D);
        double previousOffset;
        double currentOffset;
        if(wrapFirst)
        {
            previousOffset = alpha - (previous - 6.2831853071795862D);
            currentOffset = first - alpha;
            if(previousOffset < currentOffset)
                return new BoundaryProjection(point, new S1Point(previous), previousOffset);
            else
                return new BoundaryProjection(point, new S1Point(first), currentOffset);
        }
        previousOffset = alpha - previous;
        currentOffset = (first + 6.2831853071795862D) - alpha;
        if(previousOffset < currentOffset)
            return new BoundaryProjection(point, new S1Point(previous), previousOffset);
        else
            return new BoundaryProjection(point, new S1Point(first), currentOffset);
    }

    public List asList()
    {
        List list = new ArrayList();
        double a[];
        for(Iterator i$ = iterator(); i$.hasNext(); list.add(new Arc(a[0], a[1], getTolerance())))
            a = (double[])i$.next();

        return list;
    }

    public Iterator iterator()
    {
        return new SubArcsIterator();
    }

    public Side side(Arc arc)
    {
        double reference = 3.1415926535897931D + arc.getInf();
        double arcLength = arc.getSup() - arc.getInf();
        boolean inMinus = false;
        boolean inPlus = false;
        Iterator i$ = iterator();
        do
        {
            if(!i$.hasNext())
                break;
            double a[] = (double[])i$.next();
            double syncedStart = MathUtils.normalizeAngle(a[0], reference) - arc.getInf();
            double arcOffset = a[0] - syncedStart;
            double syncedEnd = a[1] - arcOffset;
            if(syncedStart <= arcLength - getTolerance() || syncedEnd >= 6.2831853071795862D + getTolerance())
                inMinus = true;
            if(syncedEnd >= arcLength + getTolerance())
                inPlus = true;
        } while(true);
        if(inMinus)
            if(inPlus)
                return Side.BOTH;
            else
                return Side.MINUS;
        if(inPlus)
            return Side.PLUS;
        else
            return Side.HYPER;
    }

    public Split split(Arc arc)
    {
        List minus = new ArrayList();
        List plus = new ArrayList();
        double reference = 3.1415926535897931D + arc.getInf();
        double arcLength = arc.getSup() - arc.getInf();
        for(Iterator i$ = iterator(); i$.hasNext();)
        {
            double a[] = (double[])i$.next();
            double syncedStart = MathUtils.normalizeAngle(a[0], reference) - arc.getInf();
            double arcOffset = a[0] - syncedStart;
            double syncedEnd = a[1] - arcOffset;
            if(syncedStart < arcLength)
            {
                minus.add(Double.valueOf(a[0]));
                if(syncedEnd > arcLength)
                {
                    double minusToPlus = arcLength + arcOffset;
                    minus.add(Double.valueOf(minusToPlus));
                    plus.add(Double.valueOf(minusToPlus));
                    if(syncedEnd > 6.2831853071795862D)
                    {
                        double plusToMinus = 6.2831853071795862D + arcOffset;
                        plus.add(Double.valueOf(plusToMinus));
                        minus.add(Double.valueOf(plusToMinus));
                        minus.add(Double.valueOf(a[1]));
                    } else
                    {
                        plus.add(Double.valueOf(a[1]));
                    }
                } else
                {
                    minus.add(Double.valueOf(a[1]));
                }
            } else
            {
                plus.add(Double.valueOf(a[0]));
                if(syncedEnd > 6.2831853071795862D)
                {
                    double plusToMinus = 6.2831853071795862D + arcOffset;
                    plus.add(Double.valueOf(plusToMinus));
                    minus.add(Double.valueOf(plusToMinus));
                    if(syncedEnd > 6.2831853071795862D + arcLength)
                    {
                        double minusToPlus = 6.2831853071795862D + arcLength + arcOffset;
                        minus.add(Double.valueOf(minusToPlus));
                        plus.add(Double.valueOf(minusToPlus));
                        plus.add(Double.valueOf(a[1]));
                    } else
                    {
                        minus.add(Double.valueOf(a[1]));
                    }
                } else
                {
                    plus.add(Double.valueOf(a[1]));
                }
            }
        }

        return new Split(createSplitPart(plus), createSplitPart(minus));
    }

    private void addArcLimit(BSPTree tree, double alpha, boolean isStart)
    {
        LimitAngle limit = new LimitAngle(new S1Point(alpha), !isStart, getTolerance());
        BSPTree node = tree.getCell(limit.getLocation(), getTolerance());
        if(node.getCut() != null)
        {
            throw new MathInternalError();
        } else
        {
            node.insertCut(limit);
            node.setAttribute(null);
            node.getPlus().setAttribute(Boolean.FALSE);
            node.getMinus().setAttribute(Boolean.TRUE);
            return;
        }
    }

    private ArcsSet createSplitPart(List limits)
    {
        if(limits.isEmpty())
            return null;
        for(int i = 0; i < limits.size(); i++)
        {
            int j = (i + 1) % limits.size();
            double lA = ((Double)limits.get(i)).doubleValue();
            double lB = MathUtils.normalizeAngle(((Double)limits.get(j)).doubleValue(), lA);
            if(FastMath.abs(lB - lA) > getTolerance())
                continue;
            if(j > 0)
            {
                limits.remove(j);
                limits.remove(i);
                i--;
                continue;
            }
            double lEnd = ((Double)limits.remove(limits.size() - 1)).doubleValue();
            double lStart = ((Double)limits.remove(0)).doubleValue();
            if(limits.isEmpty())
                if(lEnd - lStart > 3.1415926535897931D)
                    return new ArcsSet(new BSPTree(Boolean.TRUE), getTolerance());
                else
                    return null;
            limits.add(Double.valueOf(((Double)limits.remove(0)).doubleValue() + 6.2831853071795862D));
        }

        BSPTree tree = new BSPTree(Boolean.FALSE);
        for(int i = 0; i < limits.size() - 1; i += 2)
        {
            addArcLimit(tree, ((Double)limits.get(i)).doubleValue(), true);
            addArcLimit(tree, ((Double)limits.get(i + 1)).doubleValue(), false);
        }

        if(tree.getCut() == null)
            return null;
        else
            return new ArcsSet(tree, getTolerance());
    }

    public volatile AbstractRegion buildNew(BSPTree x0)
    {
        return buildNew(x0);
    }

    public volatile Region buildNew(BSPTree x0)
    {
        return buildNew(x0);
    }







}
