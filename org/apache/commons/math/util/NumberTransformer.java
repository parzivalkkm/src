// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NumberTransformer.java

package org.apache.commons.math.util;

import org.apache.commons.math.MathException;

public interface NumberTransformer
{

    public abstract double transform(Object obj)
        throws MathException;
}
