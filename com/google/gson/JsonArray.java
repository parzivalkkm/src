// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JsonArray.java

package com.google.gson;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.*;

// Referenced classes of package com.google.gson:
//            JsonElement, JsonPrimitive, JsonNull

public final class JsonArray extends JsonElement
    implements Iterable
{

    public JsonArray()
    {
        elements = new ArrayList();
    }

    public JsonArray(int capacity)
    {
        elements = new ArrayList(capacity);
    }

    public JsonArray deepCopy()
    {
        if(!elements.isEmpty())
        {
            JsonArray result = new JsonArray(elements.size());
            JsonElement element;
            for(Iterator iterator1 = elements.iterator(); iterator1.hasNext(); result.add(element.deepCopy()))
                element = (JsonElement)iterator1.next();

            return result;
        } else
        {
            return new JsonArray();
        }
    }

    public void add(Boolean bool)
    {
        elements.add(bool != null ? ((Object) (new JsonPrimitive(bool))) : ((Object) (JsonNull.INSTANCE)));
    }

    public void add(Character character)
    {
        elements.add(character != null ? ((Object) (new JsonPrimitive(character))) : ((Object) (JsonNull.INSTANCE)));
    }

    public void add(Number number)
    {
        elements.add(number != null ? ((Object) (new JsonPrimitive(number))) : ((Object) (JsonNull.INSTANCE)));
    }

    public void add(String string)
    {
        elements.add(string != null ? ((Object) (new JsonPrimitive(string))) : ((Object) (JsonNull.INSTANCE)));
    }

    public void add(JsonElement element)
    {
        if(element == null)
            element = JsonNull.INSTANCE;
        elements.add(element);
    }

    public void addAll(JsonArray array)
    {
        elements.addAll(array.elements);
    }

    public JsonElement set(int index, JsonElement element)
    {
        return (JsonElement)elements.set(index, element);
    }

    public boolean remove(JsonElement element)
    {
        return elements.remove(element);
    }

    public JsonElement remove(int index)
    {
        return (JsonElement)elements.remove(index);
    }

    public boolean contains(JsonElement element)
    {
        return elements.contains(element);
    }

    public int size()
    {
        return elements.size();
    }

    public boolean isEmpty()
    {
        return elements.isEmpty();
    }

    public Iterator iterator()
    {
        return elements.iterator();
    }

    public JsonElement get(int i)
    {
        return (JsonElement)elements.get(i);
    }

    public Number getAsNumber()
    {
        if(elements.size() == 1)
            return ((JsonElement)elements.get(0)).getAsNumber();
        else
            throw new IllegalStateException();
    }

    public String getAsString()
    {
        if(elements.size() == 1)
            return ((JsonElement)elements.get(0)).getAsString();
        else
            throw new IllegalStateException();
    }

    public double getAsDouble()
    {
        if(elements.size() == 1)
            return ((JsonElement)elements.get(0)).getAsDouble();
        else
            throw new IllegalStateException();
    }

    public BigDecimal getAsBigDecimal()
    {
        if(elements.size() == 1)
            return ((JsonElement)elements.get(0)).getAsBigDecimal();
        else
            throw new IllegalStateException();
    }

    public BigInteger getAsBigInteger()
    {
        if(elements.size() == 1)
            return ((JsonElement)elements.get(0)).getAsBigInteger();
        else
            throw new IllegalStateException();
    }

    public float getAsFloat()
    {
        if(elements.size() == 1)
            return ((JsonElement)elements.get(0)).getAsFloat();
        else
            throw new IllegalStateException();
    }

    public long getAsLong()
    {
        if(elements.size() == 1)
            return ((JsonElement)elements.get(0)).getAsLong();
        else
            throw new IllegalStateException();
    }

    public int getAsInt()
    {
        if(elements.size() == 1)
            return ((JsonElement)elements.get(0)).getAsInt();
        else
            throw new IllegalStateException();
    }

    public byte getAsByte()
    {
        if(elements.size() == 1)
            return ((JsonElement)elements.get(0)).getAsByte();
        else
            throw new IllegalStateException();
    }

    public char getAsCharacter()
    {
        if(elements.size() == 1)
            return ((JsonElement)elements.get(0)).getAsCharacter();
        else
            throw new IllegalStateException();
    }

    public short getAsShort()
    {
        if(elements.size() == 1)
            return ((JsonElement)elements.get(0)).getAsShort();
        else
            throw new IllegalStateException();
    }

    public boolean getAsBoolean()
    {
        if(elements.size() == 1)
            return ((JsonElement)elements.get(0)).getAsBoolean();
        else
            throw new IllegalStateException();
    }

    public boolean equals(Object o)
    {
        return o == this || (o instanceof JsonArray) && ((JsonArray)o).elements.equals(elements);
    }

    public int hashCode()
    {
        return elements.hashCode();
    }

    public volatile JsonElement deepCopy()
    {
        return deepCopy();
    }

    private final List elements;
}
