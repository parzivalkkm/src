// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrimitiveType_c.java

package polyglot.ext.jl.types;

import polyglot.main.Options;
import polyglot.types.*;

// Referenced classes of package polyglot.ext.jl.types:
//            Type_c

public class PrimitiveType_c extends Type_c
    implements PrimitiveType
{

    protected PrimitiveType_c()
    {
    }

    public PrimitiveType_c(TypeSystem ts, polyglot.types.PrimitiveType.Kind kind)
    {
        super(ts);
        this.kind = kind;
    }

    public polyglot.types.PrimitiveType.Kind kind()
    {
        return kind;
    }

    public String toString()
    {
        return kind.toString();
    }

    public String translate(Resolver c)
    {
        String s = kind.toString();
        if(Options.global.cppBackend() && s.equals("boolean"))
            return "bool";
        else
            return s;
    }

    public boolean isCanonical()
    {
        return true;
    }

    public boolean isPrimitive()
    {
        return true;
    }

    public PrimitiveType toPrimitive()
    {
        return this;
    }

    public boolean isVoid()
    {
        return kind == PrimitiveType.VOID;
    }

    public boolean isBoolean()
    {
        return kind == PrimitiveType.BOOLEAN;
    }

    public boolean isChar()
    {
        return kind == PrimitiveType.CHAR;
    }

    public boolean isByte()
    {
        return kind == PrimitiveType.BYTE;
    }

    public boolean isShort()
    {
        return kind == PrimitiveType.SHORT;
    }

    public boolean isInt()
    {
        return kind == PrimitiveType.INT;
    }

    public boolean isLong()
    {
        return kind == PrimitiveType.LONG;
    }

    public boolean isFloat()
    {
        return kind == PrimitiveType.FLOAT;
    }

    public boolean isDouble()
    {
        return kind == PrimitiveType.DOUBLE;
    }

    public boolean isIntOrLess()
    {
        return kind == PrimitiveType.CHAR || kind == PrimitiveType.BYTE || kind == PrimitiveType.SHORT || kind == PrimitiveType.INT;
    }

    public boolean isLongOrLess()
    {
        return isIntOrLess() || kind == PrimitiveType.LONG;
    }

    public boolean isNumeric()
    {
        return isLongOrLess() || kind == PrimitiveType.FLOAT || kind == PrimitiveType.DOUBLE;
    }

    public int hashCode()
    {
        return kind.hashCode();
    }

    public boolean equalsImpl(TypeObject t)
    {
        if(t instanceof PrimitiveType)
        {
            PrimitiveType p = (PrimitiveType)t;
            return kind() == p.kind();
        } else
        {
            return false;
        }
    }

    public String wrapperTypeString(TypeSystem ts)
    {
        return ts.wrapperTypeString(this);
    }

    public String name()
    {
        return toString();
    }

    public String fullName()
    {
        return name();
    }

    public boolean descendsFromImpl(Type ancestor)
    {
        return false;
    }

    public boolean isImplicitCastValidImpl(Type toType)
    {
        if(!toType.isPrimitive())
            return false;
        PrimitiveType t = toType.toPrimitive();
        PrimitiveType f = this;
        if(t.isVoid())
            return false;
        if(f.isVoid())
            return false;
        if(ts.equals(t, f))
            return true;
        if(t.isBoolean())
            return f.isBoolean();
        if(f.isBoolean())
            return false;
        if(!f.isNumeric() || !t.isNumeric())
            return false;
        if(t.isDouble())
            return true;
        if(f.isDouble())
            return false;
        if(t.isFloat())
            return true;
        if(f.isFloat())
            return false;
        if(t.isLong())
            return true;
        if(f.isLong())
            return false;
        if(t.isInt())
            return true;
        if(f.isInt())
            return false;
        if(t.isShort())
            return f.isShort() || f.isByte();
        if(f.isShort())
            return false;
        if(t.isChar())
            return f.isChar();
        if(f.isChar())
            return false;
        if(t.isByte())
            return f.isByte();
        return !f.isByte() ? false : false;
    }

    public boolean isCastValidImpl(Type toType)
    {
        if(isVoid() || toType.isVoid())
            return false;
        if(ts.equals(this, toType))
            return true;
        return isNumeric() && toType.isNumeric();
    }

    public boolean numericConversionValidImpl(long value)
    {
        return numericConversionValidImpl(new Long(value));
    }

    public boolean numericConversionValidImpl(Object value)
    {
        if(value == null)
            return false;
        if((value instanceof Float) || (value instanceof Double))
            return false;
        long v;
        if(value instanceof Number)
            v = ((Number)value).longValue();
        else
        if(value instanceof Character)
            v = ((Character)value).charValue();
        else
            return false;
        if(isLong())
            return true;
        if(isInt())
            return 0xffffffff80000000L <= v && v <= 0x7fffffffL;
        if(isChar())
            return 0L <= v && v <= 65535L;
        if(isShort())
            return -32768L <= v && v <= 32767L;
        if(isByte())
            return -128L <= v && v <= 127L;
        else
            return false;
    }

    protected polyglot.types.PrimitiveType.Kind kind;
}
