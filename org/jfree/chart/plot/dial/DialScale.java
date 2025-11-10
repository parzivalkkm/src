// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DialScale.java

package org.jfree.chart.plot.dial;


// Referenced classes of package org.jfree.chart.plot.dial:
//            DialLayer

public interface DialScale
    extends DialLayer
{

    public abstract double valueToAngle(double d);

    public abstract double angleToValue(double d);
}
