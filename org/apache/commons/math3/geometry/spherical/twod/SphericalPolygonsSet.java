// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SphericalPolygonsSet.java

package org.apache.commons.math3.geometry.spherical.twod;

import java.util.*;
import org.apache.commons.math3.exception.MathIllegalStateException;
import org.apache.commons.math3.geometry.enclosing.EnclosingBall;
import org.apache.commons.math3.geometry.enclosing.WelzlEncloser;
import org.apache.commons.math3.geometry.euclidean.threed.*;
import org.apache.commons.math3.geometry.partitioning.*;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.geometry.spherical.twod:
//            Circle, S2Point, Vertex, Edge, 
//            PropertiesComputer, EdgesBuilder

public class SphericalPolygonsSet extends AbstractRegion
{

    public SphericalPolygonsSet(double tolerance)
    {
        super(tolerance);
    }

    public SphericalPolygonsSet(Vector3D pole, double tolerance)
    {
        super(new BSPTree((new Circle(pole, tolerance)).wholeHyperplane(), new BSPTree(Boolean.FALSE), new BSPTree(Boolean.TRUE), null), tolerance);
    }

    public SphericalPolygonsSet(Vector3D center, Vector3D meridian, double outsideRadius, int n, double tolerance)
    {
        this(tolerance, createRegularPolygonVertices(center, meridian, outsideRadius, n));
    }

    public SphericalPolygonsSet(BSPTree tree, double tolerance)
    {
        super(tree, tolerance);
    }

    public SphericalPolygonsSet(Collection boundary, double tolerance)
    {
        super(boundary, tolerance);
    }

    public transient SphericalPolygonsSet(double hyperplaneThickness, S2Point vertices[])
    {
        super(verticesToTree(hyperplaneThickness, vertices), hyperplaneThickness);
    }

    private static S2Point[] createRegularPolygonVertices(Vector3D center, Vector3D meridian, double outsideRadius, int n)
    {
        S2Point array[] = new S2Point[n];
        Rotation r0 = new Rotation(Vector3D.crossProduct(center, meridian), outsideRadius);
        array[0] = new S2Point(r0.applyTo(center));
        Rotation r = new Rotation(center, 6.2831853071795862D / (double)n);
        for(int i = 1; i < n; i++)
            array[i] = new S2Point(r.applyTo(array[i - 1].getVector()));

        return array;
    }

    private static transient BSPTree verticesToTree(double hyperplaneThickness, S2Point vertices[])
    {
        int n = vertices.length;
        if(n == 0)
            return new BSPTree(Boolean.TRUE);
        Vertex vArray[] = new Vertex[n];
        for(int i = 0; i < n; i++)
            vArray[i] = new Vertex(vertices[i]);

        List edges = new ArrayList(n);
        Vertex end = vArray[n - 1];
        for(int i = 0; i < n; i++)
        {
            Vertex start = end;
            end = vArray[i];
            Circle circle = start.sharedCircleWith(end);
            if(circle == null)
                circle = new Circle(start.getLocation(), end.getLocation(), hyperplaneThickness);
            edges.add(new Edge(start, end, Vector3D.angle(start.getLocation().getVector(), end.getLocation().getVector()), circle));
            Vertex arr$[] = vArray;
            int len$ = arr$.length;
            for(int i$ = 0; i$ < len$; i$++)
            {
                Vertex vertex = arr$[i$];
                if(vertex != start && vertex != end && FastMath.abs(circle.getOffset(vertex.getLocation())) <= hyperplaneThickness)
                    vertex.bindWith(circle);
            }

        }

        BSPTree tree = new BSPTree();
        insertEdges(hyperplaneThickness, tree, edges);
        return tree;
    }

    private static void insertEdges(double hyperplaneThickness, BSPTree node, List edges)
    {
        int index = 0;
        Edge inserted = null;
        do
        {
            if(inserted != null || index >= edges.size())
                break;
            inserted = (Edge)edges.get(index++);
            if(!node.insertCut(inserted.getCircle()))
                inserted = null;
        } while(true);
        if(inserted == null)
        {
            BSPTree parent = node.getParent();
            if(parent == null || node == parent.getMinus())
                node.setAttribute(Boolean.TRUE);
            else
                node.setAttribute(Boolean.FALSE);
            return;
        }
        List outsideList = new ArrayList();
        List insideList = new ArrayList();
        Iterator i$ = edges.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Edge edge = (Edge)i$.next();
            if(edge != inserted)
                edge.split(inserted.getCircle(), outsideList, insideList);
        } while(true);
        if(!outsideList.isEmpty())
            insertEdges(hyperplaneThickness, node.getPlus(), outsideList);
        else
            node.getPlus().setAttribute(Boolean.FALSE);
        if(!insideList.isEmpty())
            insertEdges(hyperplaneThickness, node.getMinus(), insideList);
        else
            node.getMinus().setAttribute(Boolean.TRUE);
    }

    public SphericalPolygonsSet buildNew(BSPTree tree)
    {
        return new SphericalPolygonsSet(tree, getTolerance());
    }

    protected void computeGeometricalProperties()
        throws MathIllegalStateException
    {
        BSPTree tree = getTree(true);
        if(tree.getCut() == null)
        {
            if(tree.getCut() == null && ((Boolean)tree.getAttribute()).booleanValue())
            {
                setSize(12.566370614359172D);
                setBarycenter(new S2Point(0.0D, 0.0D));
            } else
            {
                setSize(0.0D);
                setBarycenter(S2Point.NaN);
            }
        } else
        {
            PropertiesComputer pc = new PropertiesComputer(getTolerance());
            tree.visit(pc);
            setSize(pc.getArea());
            setBarycenter(pc.getBarycenter());
        }
    }

    public List getBoundaryLoops()
        throws MathIllegalStateException
    {
        if(loops == null)
            if(getTree(false).getCut() == null)
            {
                loops = Collections.emptyList();
            } else
            {
                BSPTree root = getTree(true);
                EdgesBuilder visitor = new EdgesBuilder(root, getTolerance());
                root.visit(visitor);
                List edges = visitor.getEdges();
                loops = new ArrayList();
                while(!edges.isEmpty()) 
                {
                    Edge edge = (Edge)edges.get(0);
                    Vertex startVertex = edge.getStart();
                    loops.add(startVertex);
                    do
                    {
                        Iterator iterator = edges.iterator();
                        do
                        {
                            if(!iterator.hasNext())
                                break;
                            if(iterator.next() != edge)
                                continue;
                            iterator.remove();
                            break;
                        } while(true);
                        edge = edge.getEnd().getOutgoing();
                    } while(edge.getStart() != startVertex);
                }
            }
        return Collections.unmodifiableList(loops);
    }

    public EnclosingBall getEnclosingCap()
    {
        if(isEmpty())
            return new EnclosingBall(S2Point.PLUS_K, (-1.0D / 0.0D), new S2Point[0]);
        if(isFull())
            return new EnclosingBall(S2Point.PLUS_K, (1.0D / 0.0D), new S2Point[0]);
        BSPTree root = getTree(false);
        if(isEmpty(root.getMinus()) && isFull(root.getPlus()))
        {
            Circle circle = (Circle)root.getCut().getHyperplane();
            return new EnclosingBall((new S2Point(circle.getPole())).negate(), 1.5707963267948966D, new S2Point[0]);
        }
        if(isFull(root.getMinus()) && isEmpty(root.getPlus()))
        {
            Circle circle = (Circle)root.getCut().getHyperplane();
            return new EnclosingBall(new S2Point(circle.getPole()), 1.5707963267948966D, new S2Point[0]);
        }
        List points = getInsidePoints();
        List boundary = getBoundaryLoops();
        for(Iterator i$ = boundary.iterator(); i$.hasNext();)
        {
            Vertex loopStart = (Vertex)i$.next();
            int count = 0;
            Vertex v = loopStart;
            while(count == 0 || v != loopStart) 
            {
                count++;
                points.add(v.getLocation().getVector());
                v = v.getOutgoing().getEnd();
            }
        }

        SphereGenerator generator = new SphereGenerator();
        WelzlEncloser encloser = new WelzlEncloser(getTolerance(), generator);
        EnclosingBall enclosing3D = encloser.enclose(points);
        Vector3D support3D[] = (Vector3D[])enclosing3D.getSupport();
        double r = enclosing3D.getRadius();
        double h = ((Vector3D)enclosing3D.getCenter()).getNorm();
        if(h < getTolerance())
        {
            EnclosingBall enclosingS2 = new EnclosingBall(S2Point.PLUS_K, (1.0D / 0.0D), new S2Point[0]);
            Iterator i$ = getOutsidePoints().iterator();
            do
            {
                if(!i$.hasNext())
                    break;
                Vector3D outsidePoint = (Vector3D)i$.next();
                S2Point outsideS2 = new S2Point(outsidePoint);
                BoundaryProjection projection = projectToBoundary(outsideS2);
                if(3.1415926535897931D - projection.getOffset() < enclosingS2.getRadius())
                    enclosingS2 = new EnclosingBall(outsideS2.negate(), 3.1415926535897931D - projection.getOffset(), new S2Point[] {
                        (S2Point)projection.getProjected()
                    });
            } while(true);
            return enclosingS2;
        }
        S2Point support[] = new S2Point[support3D.length];
        for(int i = 0; i < support3D.length; i++)
            support[i] = new S2Point(support3D[i]);

        EnclosingBall enclosingS2 = new EnclosingBall(new S2Point((Vector3D)enclosing3D.getCenter()), FastMath.acos(((1.0D + h * h) - r * r) / (2D * h)), support);
        return enclosingS2;
    }

    private List getInsidePoints()
    {
        PropertiesComputer pc = new PropertiesComputer(getTolerance());
        getTree(true).visit(pc);
        return pc.getConvexCellsInsidePoints();
    }

    private List getOutsidePoints()
    {
        SphericalPolygonsSet complement = (SphericalPolygonsSet)(new RegionFactory()).getComplement(this);
        PropertiesComputer pc = new PropertiesComputer(getTolerance());
        complement.getTree(true).visit(pc);
        return pc.getConvexCellsInsidePoints();
    }

    public volatile AbstractRegion buildNew(BSPTree x0)
    {
        return buildNew(x0);
    }

    public volatile Region buildNew(BSPTree x0)
    {
        return buildNew(x0);
    }

    private List loops;
}
