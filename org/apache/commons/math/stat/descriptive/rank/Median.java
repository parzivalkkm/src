// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Median.java

package org.apache.commons.math.stat.descriptive.rank;

import java.io.Serializable;

// Referenced classes of package org.apache.commons.math.stat.descriptive.rank:
//            Percentile

public class Median extends Percentile
    implements Serializable
{

    public Median()
    {
        super(50D);
    }

    public Median(Median original)
    {
        super(original);
    }

    private static final long serialVersionUID = 0xc906019ea7fd5099L;
}
