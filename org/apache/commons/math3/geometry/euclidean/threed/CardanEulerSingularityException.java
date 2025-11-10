// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CardanEulerSingularityException.java

package org.apache.commons.math3.geometry.euclidean.threed;

import org.apache.commons.math3.exception.MathIllegalStateException;
import org.apache.commons.math3.exception.util.LocalizedFormats;

public class CardanEulerSingularityException extends MathIllegalStateException
{

    public CardanEulerSingularityException(boolean isCardan)
    {
        super(isCardan ? ((org.apache.commons.math3.exception.util.Localizable) (LocalizedFormats.CARDAN_ANGLES_SINGULARITY)) : ((org.apache.commons.math3.exception.util.Localizable) (LocalizedFormats.EULER_ANGLES_SINGULARITY)), new Object[0]);
    }

    private static final long serialVersionUID = 0xed1cec98fb03f8ceL;
}
