// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Space.java

package org.apache.commons.math3.geometry;

import java.io.Serializable;
import org.apache.commons.math3.exception.MathUnsupportedOperationException;

public interface Space
    extends Serializable
{

    public abstract int getDimension();

    public abstract Space getSubSpace()
        throws MathUnsupportedOperationException;
}
