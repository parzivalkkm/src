// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ZipfDistribution.java

package org.apache.commons.math.distribution;


// Referenced classes of package org.apache.commons.math.distribution:
//            IntegerDistribution

public interface ZipfDistribution
    extends IntegerDistribution
{

    public abstract int getNumberOfElements();

    /**
     * @deprecated Method setNumberOfElements is deprecated
     */

    public abstract void setNumberOfElements(int i);

    public abstract double getExponent();

    /**
     * @deprecated Method setExponent is deprecated
     */

    public abstract void setExponent(double d);
}
