// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Config.java

package pxb.android.arsc;

import java.util.Map;
import java.util.TreeMap;

public class Config
{

    public Config(byte id[], int entryCount)
    {
        resources = new TreeMap();
        this.id = id;
        this.entryCount = entryCount;
    }

    public final int entryCount;
    public final byte id[];
    public Map resources;
    int wChunkSize;
    int wEntryStart;
    int wPosition;
}
