// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CentralPivotingStrategy.java

package org.apache.commons.math3.util;

import java.io.Serializable;
import org.apache.commons.math3.exception.MathIllegalArgumentException;

// Referenced classes of package org.apache.commons.math3.util:
//            PivotingStrategyInterface, MathArrays

public class CentralPivotingStrategy
    implements PivotingStrategyInterface, Serializable
{

    public CentralPivotingStrategy()
    {
    }

    public int pivotIndex(double work[], int begin, int end)
        throws MathIllegalArgumentException
    {
        MathArrays.verifyValues(work, begin, end - begin);
        return begin + (end - begin) / 2;
    }

    private static final long serialVersionUID = 0x13352a9L;
}
