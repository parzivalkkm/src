// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TickUnitSource.java

package org.jfree.chart.axis;


// Referenced classes of package org.jfree.chart.axis:
//            TickUnit

public interface TickUnitSource
{

    public abstract TickUnit getLargerTickUnit(TickUnit tickunit);

    public abstract TickUnit getCeilingTickUnit(TickUnit tickunit);

    public abstract TickUnit getCeilingTickUnit(double d);
}
