// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PolyhedronsSet.java

package org.apache.commons.math3.geometry.euclidean.threed;

import java.awt.geom.AffineTransform;
import java.util.Collection;
import org.apache.commons.math3.geometry.Point;
import org.apache.commons.math3.geometry.euclidean.twod.*;
import org.apache.commons.math3.geometry.partitioning.*;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.geometry.euclidean.threed:
//            Plane, Vector3D, SubPlane, Line, 
//            Rotation

public class PolyhedronsSet extends AbstractRegion
{
    private static class TranslationTransform
        implements Transform
    {

        public Vector3D apply(Point point)
        {
            return new Vector3D(1.0D, (Vector3D)point, 1.0D, translation);
        }

        public Plane apply(Hyperplane hyperplane)
        {
            return ((Plane)hyperplane).translate(translation);
        }

        public SubHyperplane apply(SubHyperplane sub, Hyperplane original, Hyperplane transformed)
        {
            if(original != cachedOriginal)
            {
                Plane oPlane = (Plane)original;
                Plane tPlane = (Plane)transformed;
                Vector2D shift = tPlane.toSubSpace(apply(((Point) (oPlane.getOrigin()))));
                AffineTransform at = AffineTransform.getTranslateInstance(shift.getX(), shift.getY());
                cachedOriginal = (Plane)original;
                cachedTransform = Line.getTransform(at);
            }
            return ((SubLine)sub).applyTransform(cachedTransform);
        }

        public volatile Hyperplane apply(Hyperplane x0)
        {
            return apply(x0);
        }

        public volatile Point apply(Point x0)
        {
            return apply(x0);
        }

        private Vector3D translation;
        private Plane cachedOriginal;
        private Transform cachedTransform;

        public TranslationTransform(Vector3D translation)
        {
            this.translation = translation;
        }
    }

    private static class RotationTransform
        implements Transform
    {

        public Vector3D apply(Point point)
        {
            Vector3D delta = ((Vector3D)point).subtract(center);
            return new Vector3D(1.0D, center, 1.0D, rotation.applyTo(delta));
        }

        public Plane apply(Hyperplane hyperplane)
        {
            return ((Plane)hyperplane).rotate(center, rotation);
        }

        public SubHyperplane apply(SubHyperplane sub, Hyperplane original, Hyperplane transformed)
        {
            if(original != cachedOriginal)
            {
                Plane oPlane = (Plane)original;
                Plane tPlane = (Plane)transformed;
                Vector3D p00 = oPlane.getOrigin();
                Vector3D p10 = oPlane.toSpace(new Vector2D(1.0D, 0.0D));
                Vector3D p01 = oPlane.toSpace(new Vector2D(0.0D, 1.0D));
                Vector2D tP00 = tPlane.toSubSpace(apply(((Point) (p00))));
                Vector2D tP10 = tPlane.toSubSpace(apply(((Point) (p10))));
                Vector2D tP01 = tPlane.toSubSpace(apply(((Point) (p01))));
                AffineTransform at = new AffineTransform(tP10.getX() - tP00.getX(), tP10.getY() - tP00.getY(), tP01.getX() - tP00.getX(), tP01.getY() - tP00.getY(), tP00.getX(), tP00.getY());
                cachedOriginal = (Plane)original;
                cachedTransform = Line.getTransform(at);
            }
            return ((SubLine)sub).applyTransform(cachedTransform);
        }

        public volatile Hyperplane apply(Hyperplane x0)
        {
            return apply(x0);
        }

        public volatile Point apply(Point x0)
        {
            return apply(x0);
        }

        private Vector3D center;
        private Rotation rotation;
        private Plane cachedOriginal;
        private Transform cachedTransform;

        public RotationTransform(Vector3D center, Rotation rotation)
        {
            this.center = center;
            this.rotation = rotation;
        }
    }

    private class FacetsContributionVisitor
        implements BSPTreeVisitor
    {

        public org.apache.commons.math3.geometry.partitioning.BSPTreeVisitor.Order visitOrder(BSPTree node)
        {
            return org.apache.commons.math3.geometry.partitioning.BSPTreeVisitor.Order.MINUS_SUB_PLUS;
        }

        public void visitInternalNode(BSPTree node)
        {
            BoundaryAttribute attribute = (BoundaryAttribute)node.getAttribute();
            if(attribute.getPlusOutside() != null)
                addContribution(attribute.getPlusOutside(), false);
            if(attribute.getPlusInside() != null)
                addContribution(attribute.getPlusInside(), true);
        }

        public void visitLeafNode(BSPTree bsptree)
        {
        }

        private void addContribution(SubHyperplane facet, boolean reversed)
        {
            Region polygon = ((SubPlane)facet).getRemainingRegion();
            double area = polygon.getSize();
            if(Double.isInfinite(area))
            {
                setSize((1.0D / 0.0D));
                setBarycenter(Vector3D.NaN);
            } else
            {
                Plane plane = (Plane)facet.getHyperplane();
                Vector3D facetB = plane.toSpace(polygon.getBarycenter());
                double scaled = area * facetB.dotProduct(plane.getNormal());
                if(reversed)
                    scaled = -scaled;
                setSize(getSize() + scaled);
                setBarycenter(new Vector3D(1.0D, (Vector3D)getBarycenter(), scaled, facetB));
            }
        }

        final PolyhedronsSet this$0;

        public FacetsContributionVisitor()
        {
            this$0 = PolyhedronsSet.this;
            super();
            setSize(0.0D);
            setBarycenter(new Vector3D(0.0D, 0.0D, 0.0D));
        }
    }


    public PolyhedronsSet(double tolerance)
    {
        super(tolerance);
    }

    public PolyhedronsSet(BSPTree tree, double tolerance)
    {
        super(tree, tolerance);
    }

    public PolyhedronsSet(Collection boundary, double tolerance)
    {
        super(boundary, tolerance);
    }

    public PolyhedronsSet(double xMin, double xMax, double yMin, double yMax, double zMin, double zMax, double tolerance)
    {
        super(buildBoundary(xMin, xMax, yMin, yMax, zMin, zMax, tolerance), tolerance);
    }

    /**
     * @deprecated Method PolyhedronsSet is deprecated
     */

    public PolyhedronsSet()
    {
        this(1E-010D);
    }

    /**
     * @deprecated Method PolyhedronsSet is deprecated
     */

    public PolyhedronsSet(BSPTree tree)
    {
        this(tree, 1E-010D);
    }

    /**
     * @deprecated Method PolyhedronsSet is deprecated
     */

    public PolyhedronsSet(Collection boundary)
    {
        this(boundary, 1E-010D);
    }

    /**
     * @deprecated Method PolyhedronsSet is deprecated
     */

    public PolyhedronsSet(double xMin, double xMax, double yMin, double yMax, double zMin, double zMax)
    {
        this(xMin, xMax, yMin, yMax, zMin, zMax, 1E-010D);
    }

    private static BSPTree buildBoundary(double xMin, double xMax, double yMin, double yMax, 
            double zMin, double zMax, double tolerance)
    {
        if(xMin >= xMax - tolerance || yMin >= yMax - tolerance || zMin >= zMax - tolerance)
        {
            return new BSPTree(Boolean.FALSE);
        } else
        {
            Plane pxMin = new Plane(new Vector3D(xMin, 0.0D, 0.0D), Vector3D.MINUS_I, tolerance);
            Plane pxMax = new Plane(new Vector3D(xMax, 0.0D, 0.0D), Vector3D.PLUS_I, tolerance);
            Plane pyMin = new Plane(new Vector3D(0.0D, yMin, 0.0D), Vector3D.MINUS_J, tolerance);
            Plane pyMax = new Plane(new Vector3D(0.0D, yMax, 0.0D), Vector3D.PLUS_J, tolerance);
            Plane pzMin = new Plane(new Vector3D(0.0D, 0.0D, zMin), Vector3D.MINUS_K, tolerance);
            Plane pzMax = new Plane(new Vector3D(0.0D, 0.0D, zMax), Vector3D.PLUS_K, tolerance);
            Region boundary = (new RegionFactory()).buildConvex(new Hyperplane[] {
                pxMin, pxMax, pyMin, pyMax, pzMin, pzMax
            });
            return boundary.getTree(false);
        }
    }

    public PolyhedronsSet buildNew(BSPTree tree)
    {
        return new PolyhedronsSet(tree, getTolerance());
    }

    protected void computeGeometricalProperties()
    {
        getTree(true).visit(new FacetsContributionVisitor());
        if(getSize() < 0.0D)
        {
            setSize((1.0D / 0.0D));
            setBarycenter(Vector3D.NaN);
        } else
        {
            setSize(getSize() / 3D);
            setBarycenter(new Vector3D(1.0D / (4D * getSize()), (Vector3D)getBarycenter()));
        }
    }

    public SubHyperplane firstIntersection(Vector3D point, org.apache.commons.math3.geometry.euclidean.threed.Line line)
    {
        return recurseFirstIntersection(getTree(true), point, line);
    }

    private SubHyperplane recurseFirstIntersection(BSPTree node, Vector3D point, org.apache.commons.math3.geometry.euclidean.threed.Line line)
    {
        SubHyperplane cut = node.getCut();
        if(cut == null)
            return null;
        BSPTree minus = node.getMinus();
        BSPTree plus = node.getPlus();
        Plane plane = (Plane)cut.getHyperplane();
        double offset = plane.getOffset(point);
        boolean in = FastMath.abs(offset) < 1E-010D;
        BSPTree near;
        BSPTree far;
        if(offset < 0.0D)
        {
            near = minus;
            far = plus;
        } else
        {
            near = plus;
            far = minus;
        }
        if(in)
        {
            SubHyperplane facet = boundaryFacet(point, node);
            if(facet != null)
                return facet;
        }
        SubHyperplane crossed = recurseFirstIntersection(near, point, line);
        if(crossed != null)
            return crossed;
        if(!in)
        {
            Vector3D hit3D = plane.intersection(line);
            if(hit3D != null)
            {
                SubHyperplane facet = boundaryFacet(hit3D, node);
                if(facet != null)
                    return facet;
            }
        }
        return recurseFirstIntersection(far, point, line);
    }

    private SubHyperplane boundaryFacet(Vector3D point, BSPTree node)
    {
        Vector2D point2D = ((Plane)node.getCut().getHyperplane()).toSubSpace(point);
        BoundaryAttribute attribute = (BoundaryAttribute)node.getAttribute();
        if(attribute.getPlusOutside() != null && ((SubPlane)attribute.getPlusOutside()).getRemainingRegion().checkPoint(point2D) == org.apache.commons.math3.geometry.partitioning.Region.Location.INSIDE)
            return attribute.getPlusOutside();
        if(attribute.getPlusInside() != null && ((SubPlane)attribute.getPlusInside()).getRemainingRegion().checkPoint(point2D) == org.apache.commons.math3.geometry.partitioning.Region.Location.INSIDE)
            return attribute.getPlusInside();
        else
            return null;
    }

    public PolyhedronsSet rotate(Vector3D center, Rotation rotation)
    {
        return (PolyhedronsSet)applyTransform(new RotationTransform(center, rotation));
    }

    public PolyhedronsSet translate(Vector3D translation)
    {
        return (PolyhedronsSet)applyTransform(new TranslationTransform(translation));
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
