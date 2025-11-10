// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   KeyValuePair.java

package org.slf4j.event;


public class KeyValuePair
{

    public KeyValuePair(String key, Object value)
    {
        this.key = key;
        this.value = value;
    }

    public String toString()
    {
        return (new StringBuilder()).append(String.valueOf(key)).append("=\"").append(String.valueOf(value)).append("\"").toString();
    }

    public final String key;
    public final Object value;
}
