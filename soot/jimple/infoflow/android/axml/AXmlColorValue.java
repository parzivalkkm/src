// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AXmlColorValue.java

package soot.jimple.infoflow.android.axml;


public class AXmlColorValue
{

    public AXmlColorValue(int a, int r, int g, int b)
    {
        this.a = a;
        this.r = r;
        this.g = g;
        this.b = b;
    }

    public AXmlColorValue(int r, int g, int b)
    {
        a = -1;
        this.r = r;
        this.g = g;
        this.b = b;
    }

    public int getA()
    {
        return a;
    }

    public int getR()
    {
        return r;
    }

    public int getG()
    {
        return g;
    }

    public int getB()
    {
        return b;
    }

    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append('#');
        if(a >= 0)
            sb.append(toHexComponent(a));
        sb.append(toHexComponent(r));
        sb.append(toHexComponent(g));
        sb.append(toHexComponent(b));
        return sb.toString();
    }

    public String toRGBString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append('#');
        sb.append(toHexComponent(r));
        sb.append(toHexComponent(g));
        sb.append(toHexComponent(b));
        return sb.toString();
    }

    private static String toHexComponent(int val)
    {
        String s = Integer.toHexString(val);
        if(s.length() < 2)
            s = (new StringBuilder()).append("0").append(s).toString();
        return s;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + a;
        result = 31 * result + b;
        result = 31 * result + g;
        result = 31 * result + r;
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null)
            return false;
        if(getClass() != obj.getClass())
            return false;
        AXmlColorValue other = (AXmlColorValue)obj;
        if(a != other.a)
            return false;
        if(b != other.b)
            return false;
        if(g != other.g)
            return false;
        return r == other.r;
    }

    private final int a;
    private final int r;
    private final int g;
    private final int b;
}
