// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CardanEulerSingularityException.java

package org.apache.commons.math.geometry;

import org.apache.commons.math.MathException;

public class CardanEulerSingularityException extends MathException
{

    public CardanEulerSingularityException(boolean isCardan)
    {
        super(isCardan ? "Cardan angles singularity" : "Euler angles singularity", new Object[0]);
    }

    private static final long serialVersionUID = 0xed1cec98fb03f8ceL;
}
