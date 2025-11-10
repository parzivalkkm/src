// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OutlineExtractor.java

package org.apache.commons.math3.geometry.euclidean.threed;

import java.util.ArrayList;
import org.apache.commons.math3.geometry.euclidean.twod.*;
import org.apache.commons.math3.geometry.partitioning.*;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.geometry.euclidean.threed:
//            Vector3D, PolyhedronsSet, Plane

public class OutlineExtractor
{
    private class BoundaryProjector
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
            AbstractSubHyperplane absFacet = (AbstractSubHyperplane)facet;
            Plane plane = (Plane)facet.getHyperplane();
            double scal = plane.getNormal().dotProduct(w);
            if(FastMath.abs(scal) > 0.001D)
            {
                Vector2D vertices[][] = ((PolygonsSet)absFacet.getRemainingRegion()).getVertices();
                if((scal < 0.0D) ^ reversed)
                {
                    Vector2D newVertices[][] = new Vector2D[vertices.length][];
                    for(int i = 0; i < vertices.length; i++)
                    {
                        Vector2D loop[] = vertices[i];
                        Vector2D newLoop[] = new Vector2D[loop.length];
                        if(loop[0] == null)
                        {
                            newLoop[0] = null;
                            for(int j = 1; j < loop.length; j++)
                                newLoop[j] = loop[loop.length - j];

                        } else
                        {
                            for(int j = 0; j < loop.length; j++)
                                newLoop[j] = loop[loop.length - (j + 1)];

                        }
                        newVertices[i] = newLoop;
                    }

                    vertices = newVertices;
                }
                ArrayList edges = new ArrayList();
                Vector2D arr$[][] = vertices;
                int len$ = arr$.length;
                for(int i$ = 0; i$ < len$; i$++)
                {
                    Vector2D loop[] = arr$[i$];
                    boolean closed = loop[0] != null;
                    int previous = closed ? loop.length - 1 : 1;
                    Vector3D previous3D = plane.toSpace(loop[previous]);
                    int current = (previous + 1) % loop.length;
                    Vector2D cPoint;
                    for(Vector2D pPoint = new Vector2D(previous3D.dotProduct(u), previous3D.dotProduct(v)); current < loop.length; pPoint = cPoint)
                    {
                        Vector3D current3D = plane.toSpace(loop[current]);
                        cPoint = new Vector2D(current3D.dotProduct(u), current3D.dotProduct(v));
                        Line line = new Line(pPoint, cPoint, tolerance);
                        SubHyperplane edge = line.wholeHyperplane();
                        if(closed || previous != 1)
                        {
                            double angle = line.getAngle() + 1.5707963267948966D;
                            Line l = new Line(pPoint, angle, tolerance);
                            edge = edge.split(l).getPlus();
                        }
                        if(closed || current != loop.length - 1)
                        {
                            double angle = line.getAngle() + 1.5707963267948966D;
                            Line l = new Line(cPoint, angle, tolerance);
                            edge = edge.split(l).getMinus();
                        }
                        edges.add(edge);
                        previous = current++;
                        previous3D = current3D;
                    }

                }

                PolygonsSet projectedFacet = new PolygonsSet(edges, tolerance);
                projected = (PolygonsSet)(new RegionFactory()).union(projected, projectedFacet);
            }
        }

        public PolygonsSet getProjected()
        {
            return projected;
        }

        private PolygonsSet projected;
        private final double tolerance;
        final OutlineExtractor this$0;

        public BoundaryProjector(double tolerance)
        {
            this$0 = OutlineExtractor.this;
            super();
            projected = new PolygonsSet(new BSPTree(Boolean.FALSE), tolerance);
            this.tolerance = tolerance;
        }
    }


    public OutlineExtractor(Vector3D u, Vector3D v)
    {
        this.u = u;
        this.v = v;
        w = Vector3D.crossProduct(u, v);
    }

    public Vector2D[][] getOutline(PolyhedronsSet polyhedronsSet)
    {
        BoundaryProjector projector = new BoundaryProjector(polyhedronsSet.getTolerance());
        polyhedronsSet.getTree(true).visit(projector);
        PolygonsSet projected = projector.getProjected();
        Vector2D outline[][] = projected.getVertices();
        for(int i = 0; i < outline.length; i++)
        {
            Vector2D rawLoop[] = outline[i];
            int end = rawLoop.length;
            for(int j = 0; j < end;)
                if(pointIsBetween(rawLoop, end, j))
                {
                    for(int k = j; k < end - 1; k++)
                        rawLoop[k] = rawLoop[k + 1];

                    end--;
                } else
                {
                    j++;
                }

            if(end != rawLoop.length)
            {
                outline[i] = new Vector2D[end];
                System.arraycopy(rawLoop, 0, outline[i], 0, end);
            }
        }

        return outline;
    }

    private boolean pointIsBetween(Vector2D loop[], int n, int i)
    {
        Vector2D previous = loop[((i + n) - 1) % n];
        Vector2D current = loop[i];
        Vector2D next = loop[(i + 1) % n];
        double dx1 = current.getX() - previous.getX();
        double dy1 = current.getY() - previous.getY();
        double dx2 = next.getX() - current.getX();
        double dy2 = next.getY() - current.getY();
        double cross = dx1 * dy2 - dx2 * dy1;
        double dot = dx1 * dx2 + dy1 * dy2;
        double d1d2 = FastMath.sqrt((dx1 * dx1 + dy1 * dy1) * (dx2 * dx2 + dy2 * dy2));
        return FastMath.abs(cross) <= 9.9999999999999995E-007D * d1d2 && dot >= 0.0D;
    }

    private Vector3D u;
    private Vector3D v;
    private Vector3D w;



}
