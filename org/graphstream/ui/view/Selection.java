// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Selection.java

package org.graphstream.ui.view;


public class Selection
{

    public Selection()
    {
    }

    public boolean equals(Object o)
    {
        if(this == o)
            return true;
        if(o == null || getClass() != o.getClass())
            return false;
        Selection selection = (Selection)o;
        if(Double.compare(selection.x1, x1) != 0)
            return false;
        if(Double.compare(selection.x2, x2) != 0)
            return false;
        if(Double.compare(selection.y1, y1) != 0)
            return false;
        return Double.compare(selection.y2, y2) == 0;
    }

    public int hashCode()
    {
        long temp = Double.doubleToLongBits(x1);
        int result = (int)(temp ^ temp >>> 32);
        temp = Double.doubleToLongBits(y1);
        result = 31 * result + (int)(temp ^ temp >>> 32);
        temp = Double.doubleToLongBits(x2);
        result = 31 * result + (int)(temp ^ temp >>> 32);
        temp = Double.doubleToLongBits(y2);
        result = 31 * result + (int)(temp ^ temp >>> 32);
        return result;
    }

    public double x1;
    public double y1;
    public double x2;
    public double y2;
}
