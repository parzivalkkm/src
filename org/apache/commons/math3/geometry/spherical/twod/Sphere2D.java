// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Sphere2D.java

package org.apache.commons.math3.geometry.spherical.twod;

import java.io.Serializable;
import org.apache.commons.math3.exception.MathUnsupportedOperationException;
import org.apache.commons.math3.geometry.Space;
import org.apache.commons.math3.geometry.spherical.oned.Sphere1D;

public class Sphere2D
    implements Serializable, Space
{
    private static class LazyHolder
    {

        private static final Sphere2D INSTANCE = new Sphere2D();



        private LazyHolder()
        {
        }
    }


    private Sphere2D()
    {
    }

    public static Sphere2D getInstance()
    {
        return LazyHolder.INSTANCE;
    }

    public int getDimension()
    {
        return 2;
    }

    public Sphere1D getSubSpace()
    {
        return Sphere1D.getInstance();
    }

    private Object readResolve()
    {
        return LazyHolder.INSTANCE;
    }

    public volatile Space getSubSpace()
        throws MathUnsupportedOperationException
    {
        return getSubSpace();
    }


    private static final long serialVersionUID = 0x1332d92L;
}
