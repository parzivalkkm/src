// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Euclidean3D.java

package org.apache.commons.math3.geometry.euclidean.threed;

import java.io.Serializable;
import org.apache.commons.math3.exception.MathUnsupportedOperationException;
import org.apache.commons.math3.geometry.Space;
import org.apache.commons.math3.geometry.euclidean.twod.Euclidean2D;

public class Euclidean3D
    implements Serializable, Space
{
    private static class LazyHolder
    {

        private static final Euclidean3D INSTANCE = new Euclidean3D();



        private LazyHolder()
        {
        }
    }


    private Euclidean3D()
    {
    }

    public static Euclidean3D getInstance()
    {
        return LazyHolder.INSTANCE;
    }

    public int getDimension()
    {
        return 3;
    }

    public Euclidean2D getSubSpace()
    {
        return Euclidean2D.getInstance();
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


    private static final long serialVersionUID = 0x56b93bf15eade9a1L;
}
