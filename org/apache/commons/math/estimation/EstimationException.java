// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EstimationException.java

package org.apache.commons.math.estimation;

import org.apache.commons.math.MathException;

/**
 * @deprecated Class EstimationException is deprecated
 */

public class EstimationException extends MathException
{

    public transient EstimationException(String specifier, Object parts[])
    {
        super(specifier, parts);
    }

    private static final long serialVersionUID = 0xf80c28723b76a607L;
}
