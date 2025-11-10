// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MapFieldSchemaLite.java

package com.google.protobuf;

import java.util.*;

// Referenced classes of package com.google.protobuf:
//            MapFieldLite, MapEntryLite, MapFieldSchema

class MapFieldSchemaLite
    implements MapFieldSchema
{

    MapFieldSchemaLite()
    {
    }

    public Map forMutableMapData(Object mapField)
    {
        return (MapFieldLite)mapField;
    }

    public MapEntryLite.Metadata forMapMetadata(Object mapDefaultEntry)
    {
        return ((MapEntryLite)mapDefaultEntry).getMetadata();
    }

    public Map forMapData(Object mapField)
    {
        return (MapFieldLite)mapField;
    }

    public boolean isImmutable(Object mapField)
    {
        return !((MapFieldLite)mapField).isMutable();
    }

    public Object toImmutable(Object mapField)
    {
        ((MapFieldLite)mapField).makeImmutable();
        return mapField;
    }

    public Object newMapField(Object unused)
    {
        return MapFieldLite.emptyMapField().mutableCopy();
    }

    public Object mergeFrom(Object destMapField, Object srcMapField)
    {
        return mergeFromLite(destMapField, srcMapField);
    }

    private static MapFieldLite mergeFromLite(Object destMapField, Object srcMapField)
    {
        MapFieldLite mine = (MapFieldLite)destMapField;
        MapFieldLite other = (MapFieldLite)srcMapField;
        if(!other.isEmpty())
        {
            if(!mine.isMutable())
                mine = mine.mutableCopy();
            mine.mergeFrom(other);
        }
        return mine;
    }

    public int getSerializedSize(int fieldNumber, Object mapField, Object mapDefaultEntry)
    {
        return getSerializedSizeLite(fieldNumber, mapField, mapDefaultEntry);
    }

    private static int getSerializedSizeLite(int fieldNumber, Object mapField, Object defaultEntry)
    {
        MapFieldLite mapFieldLite = (MapFieldLite)mapField;
        MapEntryLite defaultEntryLite = (MapEntryLite)defaultEntry;
        if(mapFieldLite.isEmpty())
            return 0;
        int size = 0;
        for(Iterator iterator = mapFieldLite.entrySet().iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            size += defaultEntryLite.computeMessageSize(fieldNumber, entry.getKey(), entry.getValue());
        }

        return size;
    }
}
