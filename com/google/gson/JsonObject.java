// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JsonObject.java

package com.google.gson;

import com.google.gson.internal.LinkedTreeMap;
import java.util.*;

// Referenced classes of package com.google.gson:
//            JsonElement, JsonPrimitive, JsonArray, JsonNull

public final class JsonObject extends JsonElement
{

    public JsonObject()
    {
    }

    public JsonObject deepCopy()
    {
        JsonObject result = new JsonObject();
        java.util.Map.Entry entry;
        for(Iterator iterator = members.entrySet().iterator(); iterator.hasNext(); result.add((String)entry.getKey(), ((JsonElement)entry.getValue()).deepCopy()))
            entry = (java.util.Map.Entry)iterator.next();

        return result;
    }

    public void add(String property, JsonElement value)
    {
        members.put(property, value != null ? ((Object) (value)) : ((Object) (JsonNull.INSTANCE)));
    }

    public JsonElement remove(String property)
    {
        return (JsonElement)members.remove(property);
    }

    public void addProperty(String property, String value)
    {
        add(property, ((JsonElement) (value != null ? ((JsonElement) (new JsonPrimitive(value))) : ((JsonElement) (JsonNull.INSTANCE)))));
    }

    public void addProperty(String property, Number value)
    {
        add(property, ((JsonElement) (value != null ? ((JsonElement) (new JsonPrimitive(value))) : ((JsonElement) (JsonNull.INSTANCE)))));
    }

    public void addProperty(String property, Boolean value)
    {
        add(property, ((JsonElement) (value != null ? ((JsonElement) (new JsonPrimitive(value))) : ((JsonElement) (JsonNull.INSTANCE)))));
    }

    public void addProperty(String property, Character value)
    {
        add(property, ((JsonElement) (value != null ? ((JsonElement) (new JsonPrimitive(value))) : ((JsonElement) (JsonNull.INSTANCE)))));
    }

    public Set entrySet()
    {
        return members.entrySet();
    }

    public Set keySet()
    {
        return members.keySet();
    }

    public int size()
    {
        return members.size();
    }

    public boolean has(String memberName)
    {
        return members.containsKey(memberName);
    }

    public JsonElement get(String memberName)
    {
        return (JsonElement)members.get(memberName);
    }

    public JsonPrimitive getAsJsonPrimitive(String memberName)
    {
        return (JsonPrimitive)members.get(memberName);
    }

    public JsonArray getAsJsonArray(String memberName)
    {
        return (JsonArray)members.get(memberName);
    }

    public JsonObject getAsJsonObject(String memberName)
    {
        return (JsonObject)members.get(memberName);
    }

    public boolean equals(Object o)
    {
        return o == this || (o instanceof JsonObject) && ((JsonObject)o).members.equals(members);
    }

    public int hashCode()
    {
        return members.hashCode();
    }

    public volatile JsonElement deepCopy()
    {
        return deepCopy();
    }

    private final LinkedTreeMap members = new LinkedTreeMap();
}
