// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BoolValue.java

package soot.jimple.toolkits.annotation.arraycheck;


class BoolValue
{

    public BoolValue(boolean v)
    {
        isRectangular = v;
    }

    public static BoolValue v(boolean v)
    {
        if(v)
            return trueValue;
        else
            return falseValue;
    }

    public boolean getValue()
    {
        return isRectangular;
    }

    public boolean or(BoolValue other)
    {
        if(other.getValue())
            isRectangular = true;
        return isRectangular;
    }

    public boolean or(boolean other)
    {
        if(other)
            isRectangular = true;
        return isRectangular;
    }

    public boolean and(BoolValue other)
    {
        if(!other.getValue())
            isRectangular = false;
        return isRectangular;
    }

    public boolean and(boolean other)
    {
        if(!other)
            isRectangular = false;
        return isRectangular;
    }

    public int hashCode()
    {
        return !isRectangular ? 0 : 1;
    }

    public boolean equals(Object other)
    {
        if(other instanceof BoolValue)
            return isRectangular == ((BoolValue)other).getValue();
        else
            return false;
    }

    public String toString()
    {
        return (new StringBuilder()).append("[").append(isRectangular).append("]").toString();
    }

    private boolean isRectangular;
    private static final BoolValue trueValue = new BoolValue(true);
    private static final BoolValue falseValue = new BoolValue(false);

}
