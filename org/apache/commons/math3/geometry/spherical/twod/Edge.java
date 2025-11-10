// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Edge.java

package org.apache.commons.math3.geometry.spherical.twod;

import java.util.List;
import org.apache.commons.math3.geometry.euclidean.threed.Vector3D;
import org.apache.commons.math3.geometry.spherical.oned.Arc;
import org.apache.commons.math3.util.MathUtils;

// Referenced classes of package org.apache.commons.math3.geometry.spherical.twod:
//            Vertex, S2Point, Circle

public class Edge
{

    Edge(Vertex start, Vertex end, double length, Circle circle)
    {
        this.start = start;
        this.end = end;
        this.length = length;
        this.circle = circle;
        start.setOutgoing(this);
        end.setIncoming(this);
    }

    public Vertex getStart()
    {
        return start;
    }

    public Vertex getEnd()
    {
        return end;
    }

    public double getLength()
    {
        return length;
    }

    public Circle getCircle()
    {
        return circle;
    }

    public Vector3D getPointAt(double alpha)
    {
        return circle.getPointAt(alpha + circle.getPhase(start.getLocation().getVector()));
    }

    void setNextEdge(Edge next)
    {
        end = next.getStart();
        end.setIncoming(this);
        end.bindWith(getCircle());
    }

    void split(Circle splitCircle, List outsideList, List insideList)
    {
        double edgeStart = circle.getPhase(start.getLocation().getVector());
        Arc arc = circle.getInsideArc(splitCircle);
        double arcRelativeStart = MathUtils.normalizeAngle(arc.getInf(), edgeStart + 3.1415926535897931D) - edgeStart;
        double arcRelativeEnd = arcRelativeStart + arc.getSize();
        double unwrappedEnd = arcRelativeEnd - 6.2831853071795862D;
        double tolerance = circle.getTolerance();
        Vertex previousVertex = start;
        if(unwrappedEnd >= length - tolerance)
        {
            insideList.add(this);
        } else
        {
            double alreadyManagedLength = 0.0D;
            if(unwrappedEnd >= 0.0D)
            {
                previousVertex = addSubEdge(previousVertex, new Vertex(new S2Point(circle.getPointAt(edgeStart + unwrappedEnd))), unwrappedEnd, insideList, splitCircle);
                alreadyManagedLength = unwrappedEnd;
            }
            if(arcRelativeStart >= length - tolerance)
            {
                if(unwrappedEnd >= 0.0D)
                    previousVertex = addSubEdge(previousVertex, end, length - alreadyManagedLength, outsideList, splitCircle);
                else
                    outsideList.add(this);
            } else
            {
                previousVertex = addSubEdge(previousVertex, new Vertex(new S2Point(circle.getPointAt(edgeStart + arcRelativeStart))), arcRelativeStart - alreadyManagedLength, outsideList, splitCircle);
                alreadyManagedLength = arcRelativeStart;
                if(arcRelativeEnd >= length - tolerance)
                {
                    previousVertex = addSubEdge(previousVertex, end, length - alreadyManagedLength, insideList, splitCircle);
                } else
                {
                    previousVertex = addSubEdge(previousVertex, new Vertex(new S2Point(circle.getPointAt(edgeStart + arcRelativeStart))), arcRelativeStart - alreadyManagedLength, insideList, splitCircle);
                    alreadyManagedLength = arcRelativeStart;
                    previousVertex = addSubEdge(previousVertex, end, length - alreadyManagedLength, outsideList, splitCircle);
                }
            }
        }
    }

    private Vertex addSubEdge(Vertex subStart, Vertex subEnd, double subLength, List list, Circle splitCircle)
    {
        if(subLength <= circle.getTolerance())
        {
            return subStart;
        } else
        {
            subEnd.bindWith(splitCircle);
            Edge edge = new Edge(subStart, subEnd, subLength, circle);
            list.add(edge);
            return subEnd;
        }
    }

    private final Vertex start;
    private Vertex end;
    private final double length;
    private final Circle circle;
}
