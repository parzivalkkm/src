// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Median.java

package org.apache.commons.math3.stat.descriptive.rank;

import java.io.Serializable;
import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.NullArgumentException;
import org.apache.commons.math3.stat.ranking.NaNStrategy;
import org.apache.commons.math3.util.KthSelector;

// Referenced classes of package org.apache.commons.math3.stat.descriptive.rank:
//            Percentile

public class Median extends Percentile
    implements Serializable
{

    public Median()
    {
        super(50D);
    }

    public Median(Median original)
        throws NullArgumentException
    {
        super(original);
    }

    private Median(Percentile.EstimationType estimationType, NaNStrategy nanStrategy, KthSelector kthSelector)
        throws MathIllegalArgumentException
    {
        super(50D, estimationType, nanStrategy, kthSelector);
    }

    public Median withEstimationType(Percentile.EstimationType newEstimationType)
    {
        return new Median(newEstimationType, getNaNStrategy(), getKthSelector());
    }

    public Median withNaNStrategy(NaNStrategy newNaNStrategy)
    {
        return new Median(getEstimationType(), newNaNStrategy, getKthSelector());
    }

    public Median withKthSelector(KthSelector newKthSelector)
    {
        return new Median(getEstimationType(), getNaNStrategy(), newKthSelector);
    }

    public volatile Percentile withKthSelector(KthSelector x0)
    {
        return withKthSelector(x0);
    }

    public volatile Percentile withNaNStrategy(NaNStrategy x0)
    {
        return withNaNStrategy(x0);
    }

    public volatile Percentile withEstimationType(Percentile.EstimationType x0)
    {
        return withEstimationType(x0);
    }

    private static final long serialVersionUID = 0xc906019ea7fd5099L;
    private static final double FIXED_QUANTILE_50 = 50D;
}
