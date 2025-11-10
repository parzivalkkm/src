// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Euclidean1D.java

package org.apache.commons.math3.geometry.euclidean.oned;

import java.io.Serializable;
import org.apache.commons.math3.exception.MathUnsupportedOperationException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.geometry.Space;

public class Euclidean1D
    implements Serializable, Space
{
    public static class NoSubSpaceException extends MathUnsupportedOperationException
    {

        private static final long serialVersionUID = 0x13350c1L;

        public NoSubSpaceException()
        {
            super(LocalizedFormats.NOT_SUPPORTED_IN_DIMENSION_N, new Object[] {
                Integer.valueOf(1)
            });
        }
    }

    private static class LazyHolder
    {

        private static final Euclidean1D INSTANCE = new Euclidean1D();



        private LazyHolder()
        {
        }
    }


    private Euclidean1D()
    {
    }

    public static Euclidean1D getInstance()
    {
        return LazyHolder.INSTANCE;
    }

    public int getDimension()
    {
        return 1;
    }

    public Space getSubSpace()
        throws NoSubSpaceException
    {
        throw new NoSubSpaceException();
    }

    private Object readResolve()
    {
        return LazyHolder.INSTANCE;
    }


    private static final long serialVersionUID = 0xefa6c340edaf40faL;
}
