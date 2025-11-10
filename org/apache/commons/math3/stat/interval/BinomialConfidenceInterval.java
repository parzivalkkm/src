// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BinomialConfidenceInterval.java

package org.apache.commons.math3.stat.interval;

import org.apache.commons.math3.exception.*;

// Referenced classes of package org.apache.commons.math3.stat.interval:
//            ConfidenceInterval

public interface BinomialConfidenceInterval
{

    public abstract ConfidenceInterval createInterval(int i, int j, double d)
        throws NotStrictlyPositiveException, NotPositiveException, NumberIsTooLargeException, OutOfRangeException;
}
