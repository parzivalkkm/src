// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MapFieldSchemas.java

package com.google.protobuf;

import java.lang.reflect.Constructor;

// Referenced classes of package com.google.protobuf:
//            MapFieldSchema, MapFieldSchemaLite

final class MapFieldSchemas
{

    MapFieldSchemas()
    {
    }

    static MapFieldSchema full()
    {
        return FULL_SCHEMA;
    }

    static MapFieldSchema lite()
    {
        return LITE_SCHEMA;
    }

    private static MapFieldSchema loadSchemaForFullRuntime()
    {
        try
        {
            Class clazz = Class.forName("com.google.protobuf.MapFieldSchemaFull");
            return (MapFieldSchema)clazz.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        }
        catch(Exception e)
        {
            return null;
        }
    }

    private static final MapFieldSchema FULL_SCHEMA = loadSchemaForFullRuntime();
    private static final MapFieldSchema LITE_SCHEMA = new MapFieldSchemaLite();

}
