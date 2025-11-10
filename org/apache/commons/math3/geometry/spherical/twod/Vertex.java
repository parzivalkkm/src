// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Vertex.java

package org.apache.commons.math3.geometry.spherical.twod;

import java.util.*;

// Referenced classes of package org.apache.commons.math3.geometry.spherical.twod:
//            Circle, Edge, S2Point

public class Vertex
{

    Vertex(S2Point location)
    {
        this.location = location;
        incoming = null;
        outgoing = null;
    }

    public S2Point getLocation()
    {
        return location;
    }

    void bindWith(Circle circle)
    {
        circles.add(circle);
    }

    Circle sharedCircleWith(Vertex vertex)
    {
        Iterator i$ = circles.iterator();
        Circle circle1;
label0:
        do
            if(i$.hasNext())
            {
                circle1 = (Circle)i$.next();
                Iterator i$ = vertex.circles.iterator();
                Circle circle2;
                do
                {
                    if(!i$.hasNext())
                        continue label0;
                    circle2 = (Circle)i$.next();
                } while(circle1 != circle2);
                break;
            } else
            {
                return null;
            }
        while(true);
        return circle1;
    }

    void setIncoming(Edge incoming)
    {
        this.incoming = incoming;
        bindWith(incoming.getCircle());
    }

    public Edge getIncoming()
    {
        return incoming;
    }

    void setOutgoing(Edge outgoing)
    {
        this.outgoing = outgoing;
        bindWith(outgoing.getCircle());
    }

    public Edge getOutgoing()
    {
        return outgoing;
    }

    private final S2Point location;
    private Edge incoming;
    private Edge outgoing;
    private final List circles = new ArrayList();
}
