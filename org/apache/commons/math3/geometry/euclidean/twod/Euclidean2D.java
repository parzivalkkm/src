// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Euclidean2D.java

package org.apache.commons.math3.geometry.euclidean.twod;

import java.io.Serializable;
import org.apache.commons.math3.exception.MathUnsupportedOperationException;
import org.apache.commons.math3.geometry.Space;
import org.apache.commons.math3.geometry.euclidean.oned.Euclidean1D;

public class Euclidean2D
    implements Serializable, Space
{
    private static class LazyHolder
    {

        private static final Euclidean2D INSTANCE = new Euclidean2D();



        private LazyHolder()
        {
        }
    }


    private Euclidean2D()
    {
    }

    public static Euclidean2D getInstance()
    {
        return LazyHolder.INSTANCE;
    }

    public int getDimension()
    {
        return 2;
    }

    public Euclidean1D getSubSpace()
    {
        return Euclidean1D.getInstance();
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


    private static final long serialVersionUID = 0x4285b1c7b87e3a9eL;
}
