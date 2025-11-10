// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BlockParams.java

package org.jfree.chart.block;


// Referenced classes of package org.jfree.chart.block:
//            EntityBlockParams

public class BlockParams
    implements EntityBlockParams
{

    public BlockParams()
    {
        translateX = 0.0D;
        translateY = 0.0D;
        generateEntities = false;
    }

    public boolean getGenerateEntities()
    {
        return generateEntities;
    }

    public void setGenerateEntities(boolean generate)
    {
        generateEntities = generate;
    }

    public double getTranslateX()
    {
        return translateX;
    }

    public void setTranslateX(double x)
    {
        translateX = x;
    }

    public double getTranslateY()
    {
        return translateY;
    }

    public void setTranslateY(double y)
    {
        translateY = y;
    }

    private boolean generateEntities;
    private double translateX;
    private double translateY;
}
