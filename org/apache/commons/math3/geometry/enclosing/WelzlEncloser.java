// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WelzlEncloser.java

package org.apache.commons.math3.geometry.enclosing;

import java.util.*;
import org.apache.commons.math3.exception.MathInternalError;
import org.apache.commons.math3.geometry.Point;
import org.apache.commons.math3.geometry.Space;

// Referenced classes of package org.apache.commons.math3.geometry.enclosing:
//            Encloser, SupportBallGenerator, EnclosingBall

public class WelzlEncloser
    implements Encloser
{

    public WelzlEncloser(double tolerance, SupportBallGenerator generator)
    {
        this.tolerance = tolerance;
        this.generator = generator;
    }

    public EnclosingBall enclose(Iterable points)
    {
        if(points == null || !points.iterator().hasNext())
            return generator.ballOnSupport(new ArrayList());
        else
            return pivotingBall(points);
    }

    private EnclosingBall pivotingBall(Iterable points)
    {
        Point first = (Point)points.iterator().next();
        List extreme = new ArrayList(first.getSpace().getDimension() + 1);
        List support = new ArrayList(first.getSpace().getDimension() + 1);
        extreme.add(first);
        EnclosingBall ball = moveToFrontBall(extreme, extreme.size(), support);
        do
        {
            Point farthest = selectFarthest(points, ball);
            if(ball.contains(farthest, tolerance))
                return ball;
            support.clear();
            support.add(farthest);
            EnclosingBall savedBall = ball;
            ball = moveToFrontBall(extreme, extreme.size(), support);
            if(ball.getRadius() < savedBall.getRadius())
                throw new MathInternalError();
            extreme.add(0, farthest);
            extreme.subList(ball.getSupportSize(), extreme.size()).clear();
        } while(true);
    }

    private EnclosingBall moveToFrontBall(List extreme, int nbExtreme, List support)
    {
        EnclosingBall ball = generator.ballOnSupport(support);
        if(ball.getSupportSize() <= ball.getCenter().getSpace().getDimension())
        {
            for(int i = 0; i < nbExtreme; i++)
            {
                Point pi = (Point)extreme.get(i);
                if(ball.contains(pi, tolerance))
                    continue;
                support.add(pi);
                ball = moveToFrontBall(extreme, i, support);
                support.remove(support.size() - 1);
                for(int j = i; j > 0; j--)
                    extreme.set(j, extreme.get(j - 1));

                extreme.set(0, pi);
            }

        }
        return ball;
    }

    public Point selectFarthest(Iterable points, EnclosingBall ball)
    {
        Point center = ball.getCenter();
        Point farthest = null;
        double dMax = -1D;
        Iterator i$ = points.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Point point = (Point)i$.next();
            double d = point.distance(center);
            if(d > dMax)
            {
                farthest = point;
                dMax = d;
            }
        } while(true);
        return farthest;
    }

    private final double tolerance;
    private final SupportBallGenerator generator;
}
