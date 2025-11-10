// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MapFieldSchemaFull.java

package com.google.protobuf;

import java.util.*;

// Referenced classes of package com.google.protobuf:
//            MapField, MapEntry, MapFieldSchema, CodedOutputStream, 
//            MapEntryLite

class MapFieldSchemaFull
    implements MapFieldSchema
{

    MapFieldSchemaFull()
    {
    }

    public Map forMutableMapData(Object mapField)
    {
        return ((MapField)mapField).getMutableMap();
    }

    public Map forMapData(Object mapField)
    {
        return ((MapField)mapField).getMap();
    }

    public boolean isImmutable(Object mapField)
    {
        return !((MapField)mapField).isMutable();
    }

    public Object toImmutable(Object mapField)
    {
        ((MapField)mapField).makeImmutable();
        return mapField;
    }

    public Object newMapField(Object mapDefaultEntry)
    {
        return MapField.newMapField((MapEntry)mapDefaultEntry);
    }

    public MapEntryLite.Metadata forMapMetadata(Object mapDefaultEntry)
    {
        return ((MapEntry)mapDefaultEntry).getMetadata();
    }

    public Object mergeFrom(Object destMapField, Object srcMapField)
    {
        return mergeFromFull(destMapField, srcMapField);
    }

    private static Object mergeFromFull(Object destMapField, Object srcMapField)
    {
        MapField mine = (MapField)destMapField;
        MapField other = (MapField)srcMapField;
        if(!mine.isMutable())
            mine.copy();
        mine.mergeFrom(other);
        return mine;
    }

    public int getSerializedSize(int number, Object mapField, Object mapDefaultEntry)
    {
        return getSerializedSizeFull(number, mapField, mapDefaultEntry);
    }

    private static int getSerializedSizeFull(int number, Object mapField, Object defaultEntryObject)
    {
        if(mapField == null)
            return 0;
        Map map = ((MapField)mapField).getMap();
        MapEntry defaultEntry = (MapEntry)defaultEntryObject;
        if(map.isEmpty())
            return 0;
        int size = 0;
        for(Iterator iterator = map.entrySet().iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            size += CodedOutputStream.computeTagSize(number) + CodedOutputStream.computeLengthDelimitedFieldSize(MapEntryLite.computeSerializedSize(defaultEntry.getMetadata(), entry.getKey(), entry.getValue()));
        }

        return size;
    }
}
