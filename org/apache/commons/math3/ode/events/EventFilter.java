// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EventFilter.java

package org.apache.commons.math3.ode.events;

import java.util.Arrays;

// Referenced classes of package org.apache.commons.math3.ode.events:
//            Transformer, EventHandler, FilterType

public class EventFilter
    implements EventHandler
{

    public EventFilter(EventHandler rawHandler, FilterType filter)
    {
        this.rawHandler = rawHandler;
        this.filter = filter;
    }

    public void init(double t0, double y0[], double t)
    {
        rawHandler.init(t0, y0, t);
        forward = t >= t0;
        extremeT = forward ? (-1.0D / 0.0D) : (1.0D / 0.0D);
        Arrays.fill(transformers, Transformer.UNINITIALIZED);
        Arrays.fill(updates, extremeT);
    }

    public double g(double t, double y[])
    {
        double rawG = rawHandler.g(t, y);
        if(forward)
        {
            int last = transformers.length - 1;
            if(extremeT < t)
            {
                Transformer previous = transformers[last];
                Transformer next = filter.selectTransformer(previous, rawG, forward);
                if(next != previous)
                {
                    System.arraycopy(updates, 1, updates, 0, last);
                    System.arraycopy(transformers, 1, transformers, 0, last);
                    updates[last] = extremeT;
                    transformers[last] = next;
                }
                extremeT = t;
                return next.transformed(rawG);
            }
            for(int i = last; i > 0; i--)
                if(updates[i] <= t)
                    return transformers[i].transformed(rawG);

            return transformers[0].transformed(rawG);
        }
        if(t < extremeT)
        {
            Transformer previous = transformers[0];
            Transformer next = filter.selectTransformer(previous, rawG, forward);
            if(next != previous)
            {
                System.arraycopy(updates, 0, updates, 1, updates.length - 1);
                System.arraycopy(transformers, 0, transformers, 1, transformers.length - 1);
                updates[0] = extremeT;
                transformers[0] = next;
            }
            extremeT = t;
            return next.transformed(rawG);
        }
        for(int i = 0; i < updates.length - 1; i++)
            if(t <= updates[i])
                return transformers[i].transformed(rawG);

        return transformers[updates.length - 1].transformed(rawG);
    }

    public EventHandler.Action eventOccurred(double t, double y[], boolean increasing)
    {
        return rawHandler.eventOccurred(t, y, filter.getTriggeredIncreasing());
    }

    public void resetState(double t, double y[])
    {
        rawHandler.resetState(t, y);
    }

    private static final int HISTORY_SIZE = 100;
    private final EventHandler rawHandler;
    private final FilterType filter;
    private final Transformer transformers[] = new Transformer[100];
    private final double updates[] = new double[100];
    private boolean forward;
    private double extremeT;
}
