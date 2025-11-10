// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RealTransformer.java

package org.apache.commons.math3.transform;

import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.exception.*;

// Referenced classes of package org.apache.commons.math3.transform:
//            TransformType

public interface RealTransformer
{

    public abstract double[] transform(double ad[], TransformType transformtype)
        throws MathIllegalArgumentException;

    public abstract double[] transform(UnivariateFunction univariatefunction, double d, double d1, int i, TransformType transformtype)
        throws NonMonotonicSequenceException, NotStrictlyPositiveException, MathIllegalArgumentException;
}
