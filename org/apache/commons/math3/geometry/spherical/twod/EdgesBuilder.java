// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EdgesBuilder.java

package org.apache.commons.math3.geometry.spherical.twod;

import java.util.*;
import org.apache.commons.math3.exception.MathIllegalStateException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.geometry.euclidean.threed.Vector3D;
import org.apache.commons.math3.geometry.partitioning.*;
import org.apache.commons.math3.geometry.spherical.oned.*;

// Referenced classes of package org.apache.commons.math3.geometry.spherical.twod:
//            SubCircle, Circle, Vertex, Edge, 
//            S2Point

class EdgesBuilder
    implements BSPTreeVisitor
{

    public EdgesBuilder(BSPTree root, double tolerance)
    {
        this.root = root;
        this.tolerance = tolerance;
    }

    public org.apache.commons.math3.geometry.partitioning.BSPTreeVisitor.Order visitOrder(BSPTree node)
    {
        return org.apache.commons.math3.geometry.partitioning.BSPTreeVisitor.Order.MINUS_SUB_PLUS;
    }

    public void visitInternalNode(BSPTree node)
    {
        nodeToEdgesList.put(node, new ArrayList());
        BoundaryAttribute attribute = (BoundaryAttribute)node.getAttribute();
        if(attribute.getPlusOutside() != null)
            addContribution((SubCircle)attribute.getPlusOutside(), false, node);
        if(attribute.getPlusInside() != null)
            addContribution((SubCircle)attribute.getPlusInside(), true, node);
    }

    public void visitLeafNode(BSPTree bsptree)
    {
    }

    private void addContribution(SubCircle sub, boolean reversed, BSPTree node)
    {
        Circle circle = (Circle)sub.getHyperplane();
        List arcs = ((ArcsSet)sub.getRemainingRegion()).asList();
        Edge edge;
        for(Iterator i$ = arcs.iterator(); i$.hasNext(); ((List)nodeToEdgesList.get(node)).add(edge))
        {
            Arc a = (Arc)i$.next();
            Vertex start = new Vertex(circle.toSpace(new S1Point(a.getInf())));
            Vertex end = new Vertex(circle.toSpace(new S1Point(a.getSup())));
            start.bindWith(circle);
            end.bindWith(circle);
            if(reversed)
                edge = new Edge(end, start, a.getSize(), circle.getReverse());
            else
                edge = new Edge(start, end, a.getSize(), circle);
            edgeToNode.put(edge, node);
        }

    }

    private Edge getFollowingEdge(Edge previous)
        throws MathIllegalStateException
    {
        S2Point point = previous.getEnd().getLocation();
        List candidates = root.getCloseCuts(point, tolerance);
        double closest = tolerance;
        Edge following = null;
        for(Iterator i$ = candidates.iterator(); i$.hasNext();)
        {
            BSPTree node = (BSPTree)i$.next();
            Iterator i$ = ((List)nodeToEdgesList.get(node)).iterator();
            while(i$.hasNext()) 
            {
                Edge edge = (Edge)i$.next();
                if(edge != previous && edge.getStart().getIncoming() == null)
                {
                    Vector3D edgeStart = edge.getStart().getLocation().getVector();
                    double gap = Vector3D.angle(point.getVector(), edgeStart);
                    if(gap <= closest)
                    {
                        closest = gap;
                        following = edge;
                    }
                }
            }
        }

        if(following == null)
        {
            Vector3D previousStart = previous.getStart().getLocation().getVector();
            if(Vector3D.angle(point.getVector(), previousStart) <= tolerance)
                return previous;
            else
                throw new MathIllegalStateException(LocalizedFormats.OUTLINE_BOUNDARY_LOOP_OPEN, new Object[0]);
        } else
        {
            return following;
        }
    }

    public List getEdges()
        throws MathIllegalStateException
    {
        Edge previous;
        for(Iterator i$ = edgeToNode.keySet().iterator(); i$.hasNext(); previous.setNextEdge(getFollowingEdge(previous)))
            previous = (Edge)i$.next();

        return new ArrayList(edgeToNode.keySet());
    }

    private final BSPTree root;
    private final double tolerance;
    private final Map edgeToNode = new IdentityHashMap();
    private final Map nodeToEdgesList = new IdentityHashMap();
}
