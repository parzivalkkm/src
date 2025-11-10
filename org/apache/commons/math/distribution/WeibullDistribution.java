// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WeibullDistribution.java

package org.apache.commons.math.distribution;


// Referenced classes of package org.apache.commons.math.distribution:
//            ContinuousDistribution

public interface WeibullDistribution
    extends ContinuousDistribution
{

    public abstract double getShape();

    public abstract double getScale();

    /**
     * @deprecated Method setShape is deprecated
     */

    public abstract void setShape(double d);

    /**
     * @deprecated Method setScale is deprecated
     */

    public abstract void setScale(double d);
}
