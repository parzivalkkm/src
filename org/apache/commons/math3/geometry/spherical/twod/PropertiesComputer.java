// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PropertiesComputer.java

package org.apache.commons.math3.geometry.spherical.twod;

import java.util.ArrayList;
import java.util.List;
import org.apache.commons.math3.exception.MathInternalError;
import org.apache.commons.math3.geometry.euclidean.threed.Vector3D;
import org.apache.commons.math3.geometry.partitioning.BSPTree;
import org.apache.commons.math3.geometry.partitioning.BSPTreeVisitor;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.geometry.spherical.twod:
//            SphericalPolygonsSet, Vertex, S2Point, Edge, 
//            Circle

class PropertiesComputer
    implements BSPTreeVisitor
{

    public PropertiesComputer(double tolerance)
    {
        this.tolerance = tolerance;
        summedArea = 0.0D;
        summedBarycenter = Vector3D.ZERO;
    }

    public org.apache.commons.math3.geometry.partitioning.BSPTreeVisitor.Order visitOrder(BSPTree node)
    {
        return org.apache.commons.math3.geometry.partitioning.BSPTreeVisitor.Order.MINUS_SUB_PLUS;
    }

    public void visitInternalNode(BSPTree bsptree)
    {
    }

    public void visitLeafNode(BSPTree node)
    {
        if(((Boolean)node.getAttribute()).booleanValue())
        {
            SphericalPolygonsSet convex = new SphericalPolygonsSet(node.pruneAroundConvexCell(Boolean.TRUE, Boolean.FALSE, null), tolerance);
            List boundary = convex.getBoundaryLoops();
            if(boundary.size() != 1)
                throw new MathInternalError();
            double area = convexCellArea((Vertex)boundary.get(0));
            Vector3D barycenter = convexCellBarycenter((Vertex)boundary.get(0));
            convexCellsInsidePoints.add(barycenter);
            summedArea += area;
            summedBarycenter = new Vector3D(1.0D, summedBarycenter, area, barycenter);
        }
    }

    private double convexCellArea(Vertex start)
    {
        int n = 0;
        double sum = 0.0D;
        for(Edge e = start.getOutgoing(); n == 0 || e.getStart() != start; e = e.getEnd().getOutgoing())
        {
            Vector3D previousPole = e.getCircle().getPole();
            Vector3D nextPole = e.getEnd().getOutgoing().getCircle().getPole();
            Vector3D point = e.getEnd().getLocation().getVector();
            double alpha = FastMath.atan2(Vector3D.dotProduct(nextPole, Vector3D.crossProduct(point, previousPole)), -Vector3D.dotProduct(nextPole, previousPole));
            if(alpha < 0.0D)
                alpha += 6.2831853071795862D;
            sum += alpha;
            n++;
        }

        return sum - (double)(n - 2) * 3.1415926535897931D;
    }

    private Vector3D convexCellBarycenter(Vertex start)
    {
        int n = 0;
        Vector3D sumB = Vector3D.ZERO;
        for(Edge e = start.getOutgoing(); n == 0 || e.getStart() != start; e = e.getEnd().getOutgoing())
        {
            sumB = new Vector3D(1.0D, sumB, e.getLength(), e.getCircle().getPole());
            n++;
        }

        return sumB.normalize();
    }

    public double getArea()
    {
        return summedArea;
    }

    public S2Point getBarycenter()
    {
        if(summedBarycenter.getNormSq() == 0.0D)
            return S2Point.NaN;
        else
            return new S2Point(summedBarycenter);
    }

    public List getConvexCellsInsidePoints()
    {
        return convexCellsInsidePoints;
    }

    private final double tolerance;
    private double summedArea;
    private Vector3D summedBarycenter;
    private final List convexCellsInsidePoints = new ArrayList();
}
