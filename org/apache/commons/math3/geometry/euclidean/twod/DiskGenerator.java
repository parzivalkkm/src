// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DiskGenerator.java

package org.apache.commons.math3.geometry.euclidean.twod;

import java.util.List;
import org.apache.commons.math3.fraction.BigFraction;
import org.apache.commons.math3.geometry.enclosing.EnclosingBall;
import org.apache.commons.math3.geometry.enclosing.SupportBallGenerator;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.geometry.euclidean.twod:
//            Vector2D

public class DiskGenerator
    implements SupportBallGenerator
{

    public DiskGenerator()
    {
    }

    public EnclosingBall ballOnSupport(List support)
    {
        if(support.size() < 1)
            return new EnclosingBall(Vector2D.ZERO, (-1.0D / 0.0D), new Vector2D[0]);
        Vector2D vA = (Vector2D)support.get(0);
        if(support.size() < 2)
            return new EnclosingBall(vA, 0.0D, new Vector2D[] {
                vA
            });
        Vector2D vB = (Vector2D)support.get(1);
        if(support.size() < 3)
        {
            return new EnclosingBall(new Vector2D(0.5D, vA, 0.5D, vB), 0.5D * vA.distance(vB), new Vector2D[] {
                vA, vB
            });
        } else
        {
            Vector2D vC = (Vector2D)support.get(2);
            BigFraction c2[] = {
                new BigFraction(vA.getX()), new BigFraction(vB.getX()), new BigFraction(vC.getX())
            };
            BigFraction c3[] = {
                new BigFraction(vA.getY()), new BigFraction(vB.getY()), new BigFraction(vC.getY())
            };
            BigFraction c1[] = {
                c2[0].multiply(c2[0]).add(c3[0].multiply(c3[0])), c2[1].multiply(c2[1]).add(c3[1].multiply(c3[1])), c2[2].multiply(c2[2]).add(c3[2].multiply(c3[2]))
            };
            BigFraction twoM11 = minor(c2, c3).multiply(2);
            BigFraction m12 = minor(c1, c3);
            BigFraction m13 = minor(c1, c2);
            BigFraction centerX = m12.divide(twoM11);
            BigFraction centerY = m13.divide(twoM11).negate();
            BigFraction dx = c2[0].subtract(centerX);
            BigFraction dy = c3[0].subtract(centerY);
            BigFraction r2 = dx.multiply(dx).add(dy.multiply(dy));
            return new EnclosingBall(new Vector2D(centerX.doubleValue(), centerY.doubleValue()), FastMath.sqrt(r2.doubleValue()), new Vector2D[] {
                vA, vB, vC
            });
        }
    }

    private BigFraction minor(BigFraction c1[], BigFraction c2[])
    {
        return c2[0].multiply(c1[2].subtract(c1[1])).add(c2[1].multiply(c1[0].subtract(c1[2]))).add(c2[2].multiply(c1[1].subtract(c1[0])));
    }
}
