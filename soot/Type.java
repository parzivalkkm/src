// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Type.java

package soot;

import java.io.Serializable;
import soot.util.IterableNumberer;
import soot.util.Numberable;
import soot.util.Switch;
import soot.util.Switchable;

// Referenced classes of package soot:
//            Scene, ShortType, ByteType, BooleanType, 
//            CharType, IntType, ArrayType

public abstract class Type
    implements Switchable, Serializable, Numberable
{

    public Type()
    {
        number = 0;
        Scene.v().getTypeNumberer().add(this);
    }

    public abstract String toString();

    public String toQuotedString()
    {
        return toString();
    }

    /**
     * @deprecated Method getEscapedName is deprecated
     */

    public String getEscapedName()
    {
        return toQuotedString();
    }

    public static Type toMachineType(Type t)
    {
        if(t.equals(ShortType.v()) || t.equals(ByteType.v()) || t.equals(BooleanType.v()) || t.equals(CharType.v()))
            return IntType.v();
        else
            return t;
    }

    public Type merge(Type other, Scene cm)
    {
        throw new RuntimeException((new StringBuilder()).append("illegal type merge: ").append(this).append(" and ").append(other).toString());
    }

    public void apply(Switch switch1)
    {
    }

    public void setArrayType(ArrayType at)
    {
        arrayType = at;
    }

    public ArrayType getArrayType()
    {
        return arrayType;
    }

    public ArrayType makeArrayType()
    {
        return ArrayType.v(this, 1);
    }

    public boolean isAllowedInFinalCode()
    {
        return false;
    }

    public final int getNumber()
    {
        return number;
    }

    public final void setNumber(int number)
    {
        this.number = number;
    }

    public Type getDefaultFinalType()
    {
        return this;
    }

    protected ArrayType arrayType;
    private int number;
}
