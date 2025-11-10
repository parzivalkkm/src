// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JsonPrimitive.java

package com.google.gson;

import com.google.gson.internal.LazilyParsedNumber;
import java.math.BigDecimal;
import java.math.BigInteger;

// Referenced classes of package com.google.gson:
//            JsonElement

public final class JsonPrimitive extends JsonElement
{

    public JsonPrimitive(Boolean bool)
    {
        value = com.google.gson.internal..Gson.Preconditions.checkNotNull(bool);
    }

    public JsonPrimitive(Number number)
    {
        value = com.google.gson.internal..Gson.Preconditions.checkNotNull(number);
    }

    public JsonPrimitive(String string)
    {
        value = com.google.gson.internal..Gson.Preconditions.checkNotNull(string);
    }

    public JsonPrimitive(Character c)
    {
        value = ((Character)com.google.gson.internal..Gson.Preconditions.checkNotNull(c)).toString();
    }

    public JsonPrimitive deepCopy()
    {
        return this;
    }

    public boolean isBoolean()
    {
        return value instanceof Boolean;
    }

    public boolean getAsBoolean()
    {
        if(isBoolean())
            return ((Boolean)value).booleanValue();
        else
            return Boolean.parseBoolean(getAsString());
    }

    public boolean isNumber()
    {
        return value instanceof Number;
    }

    public Number getAsNumber()
    {
        return ((Number) ((value instanceof String) ? new LazilyParsedNumber((String)value) : (Number)value));
    }

    public boolean isString()
    {
        return value instanceof String;
    }

    public String getAsString()
    {
        if(isNumber())
            return getAsNumber().toString();
        if(isBoolean())
            return ((Boolean)value).toString();
        else
            return (String)value;
    }

    public double getAsDouble()
    {
        return isNumber() ? getAsNumber().doubleValue() : Double.parseDouble(getAsString());
    }

    public BigDecimal getAsBigDecimal()
    {
        return (value instanceof BigDecimal) ? (BigDecimal)value : new BigDecimal(value.toString());
    }

    public BigInteger getAsBigInteger()
    {
        return (value instanceof BigInteger) ? (BigInteger)value : new BigInteger(value.toString());
    }

    public float getAsFloat()
    {
        return isNumber() ? getAsNumber().floatValue() : Float.parseFloat(getAsString());
    }

    public long getAsLong()
    {
        return isNumber() ? getAsNumber().longValue() : Long.parseLong(getAsString());
    }

    public short getAsShort()
    {
        return isNumber() ? getAsNumber().shortValue() : Short.parseShort(getAsString());
    }

    public int getAsInt()
    {
        return isNumber() ? getAsNumber().intValue() : Integer.parseInt(getAsString());
    }

    public byte getAsByte()
    {
        return isNumber() ? getAsNumber().byteValue() : Byte.parseByte(getAsString());
    }

    public char getAsCharacter()
    {
        return getAsString().charAt(0);
    }

    public int hashCode()
    {
        if(this.value == null)
            return 31;
        if(isIntegral(this))
        {
            long value = getAsNumber().longValue();
            return (int)(value ^ value >>> 32);
        }
        if(this.value instanceof Number)
        {
            long value = Double.doubleToLongBits(getAsNumber().doubleValue());
            return (int)(value ^ value >>> 32);
        } else
        {
            return this.value.hashCode();
        }
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null || getClass() != obj.getClass())
            return false;
        JsonPrimitive other = (JsonPrimitive)obj;
        if(value == null)
            return other.value == null;
        if(isIntegral(this) && isIntegral(other))
            return getAsNumber().longValue() == other.getAsNumber().longValue();
        if((value instanceof Number) && (other.value instanceof Number))
        {
            double a = getAsNumber().doubleValue();
            double b = other.getAsNumber().doubleValue();
            return a == b || Double.isNaN(a) && Double.isNaN(b);
        } else
        {
            return value.equals(other.value);
        }
    }

    private static boolean isIntegral(JsonPrimitive primitive)
    {
        if(primitive.value instanceof Number)
        {
            Number number = (Number)primitive.value;
            return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
        } else
        {
            return false;
        }
    }

    public volatile JsonElement deepCopy()
    {
        return deepCopy();
    }

    private final Object value;
}
