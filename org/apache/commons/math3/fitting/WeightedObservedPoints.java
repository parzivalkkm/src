// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WeightedObservedPoints.java

package org.apache.commons.math3.fitting;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// Referenced classes of package org.apache.commons.math3.fitting:
//            WeightedObservedPoint

public class WeightedObservedPoints
    implements Serializable
{

    public WeightedObservedPoints()
    {
    }

    public void add(double x, double y)
    {
        add(1.0D, x, y);
    }

    public void add(double weight, double x, double y)
    {
        observations.add(new WeightedObservedPoint(weight, x, y));
    }

    public void add(WeightedObservedPoint observed)
    {
        observations.add(observed);
    }

    public List toList()
    {
        return new ArrayList(observations);
    }

    public void clear()
    {
        observations.clear();
    }

    private static final long serialVersionUID = 0x1332bfdL;
    private final List observations = new ArrayList();
}
