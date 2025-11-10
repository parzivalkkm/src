// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GMLContext.java

package org.graphstream.stream.file.gml;


class Graphics
{

    Graphics()
    {
        position = null;
        style = null;
    }

    public void setX(double value)
    {
        if(position == null)
            position = new double[3];
        position[0] = value;
    }

    public void setY(double value)
    {
        if(position == null)
            position = new double[3];
        position[1] = value;
    }

    public void setZ(double value)
    {
        if(position == null)
            position = new double[3];
        position[2] = value;
    }

    public Object[] getPosition()
    {
        Object p[] = new Object[3];
        p[0] = Double.valueOf(position[0]);
        p[1] = Double.valueOf(position[1]);
        p[2] = Double.valueOf(position[2]);
        return p;
    }

    public double position[];
    public String style;
}
