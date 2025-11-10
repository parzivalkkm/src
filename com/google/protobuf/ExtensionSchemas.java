// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExtensionSchemas.java

package com.google.protobuf;

import java.lang.reflect.Constructor;

// Referenced classes of package com.google.protobuf:
//            ExtensionSchema, ExtensionSchemaLite

final class ExtensionSchemas
{

    ExtensionSchemas()
    {
    }

    private static ExtensionSchema loadSchemaForFullRuntime()
    {
        try
        {
            Class clazz = Class.forName("com.google.protobuf.ExtensionSchemaFull");
            return (ExtensionSchema)clazz.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        }
        catch(Exception e)
        {
            return null;
        }
    }

    static ExtensionSchema lite()
    {
        return LITE_SCHEMA;
    }

    static ExtensionSchema full()
    {
        if(FULL_SCHEMA == null)
            throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
        else
            return FULL_SCHEMA;
    }

    private static final ExtensionSchema LITE_SCHEMA = new ExtensionSchemaLite();
    private static final ExtensionSchema FULL_SCHEMA = loadSchemaForFullRuntime();

}
