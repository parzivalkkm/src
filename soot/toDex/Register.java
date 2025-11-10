// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Register.java

package soot.toDex;

import soot.*;

// Referenced classes of package soot.toDex:
//            SootToDexUtils

public class Register
    implements Cloneable
{

    private static boolean fitsInto(int regNumber, int maxNumber, boolean isWide)
    {
        if(isWide)
            return regNumber >= 0 && regNumber < maxNumber;
        else
            return regNumber >= 0 && regNumber <= maxNumber;
    }

    public static boolean fitsUnconstrained(int regNumber, boolean isWide)
    {
        return fitsInto(regNumber, 65535, isWide);
    }

    public static boolean fitsShort(int regNumber, boolean isWide)
    {
        return fitsInto(regNumber, 255, isWide);
    }

    public static boolean fitsByte(int regNumber, boolean isWide)
    {
        return fitsInto(regNumber, 15, isWide);
    }

    public Register(Type type, int number)
    {
        this.type = type;
        this.number = number;
    }

    public boolean isEmptyReg()
    {
        return this == EMPTY_REGISTER;
    }

    public boolean isWide()
    {
        return SootToDexUtils.isWide(type);
    }

    public boolean isObject()
    {
        return SootToDexUtils.isObject(type);
    }

    public boolean isFloat()
    {
        return type instanceof FloatType;
    }

    public boolean isDouble()
    {
        return type instanceof DoubleType;
    }

    public Type getType()
    {
        return type;
    }

    public String getTypeString()
    {
        return type.toString();
    }

    public int getNumber()
    {
        return number;
    }

    public void setNumber(int number)
    {
        if(isEmptyReg())
        {
            return;
        } else
        {
            this.number = number;
            return;
        }
    }

    private boolean fitsInto(int maxNumber)
    {
        if(isEmptyReg())
            return true;
        else
            return fitsInto(number, maxNumber, isWide());
    }

    public boolean fitsUnconstrained()
    {
        return fitsInto(65535);
    }

    public boolean fitsShort()
    {
        return fitsInto(255);
    }

    public boolean fitsByte()
    {
        return fitsInto(15);
    }

    public Register clone()
    {
        return new Register(type, number);
    }

    public String toString()
    {
        if(isEmptyReg())
            return "the empty reg";
        else
            return (new StringBuilder()).append("reg(").append(number).append("):").append(type.toString()).toString();
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + number;
        result = 31 * result + (type != null ? type.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null || getClass() != obj.getClass())
            return false;
        Register other = (Register)obj;
        if(number != other.number)
            return false;
        if(type == null)
        {
            if(other.type != null)
                return false;
        } else
        if(!type.equals(other.type))
            return false;
        return true;
    }

    public volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public static final int MAX_REG_NUM_UNCONSTRAINED = 65535;
    public static final int MAX_REG_NUM_SHORT = 255;
    public static final int MAX_REG_NUM_BYTE = 15;
    public static final Register EMPTY_REGISTER = new Register(IntType.v(), 0);
    private final Type type;
    private int number;

}
