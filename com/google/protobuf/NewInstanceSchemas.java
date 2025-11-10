// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NewInstanceSchemas.java

package com.google.protobuf;

import java.lang.reflect.Constructor;

// Referenced classes of package com.google.protobuf:
//            NewInstanceSchema, NewInstanceSchemaLite

final class NewInstanceSchemas
{

    NewInstanceSchemas()
    {
    }

    static NewInstanceSchema full()
    {
        return FULL_SCHEMA;
    }

    static NewInstanceSchema lite()
    {
        return LITE_SCHEMA;
    }

    private static NewInstanceSchema loadSchemaForFullRuntime()
    {
        try
        {
            Class clazz = Class.forName("com.google.protobuf.NewInstanceSchemaFull");
            return (NewInstanceSchema)clazz.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        }
        catch(Exception e)
        {
            return null;
        }
    }

    private static final NewInstanceSchema FULL_SCHEMA = loadSchemaForFullRuntime();
    private static final NewInstanceSchema LITE_SCHEMA = new NewInstanceSchemaLite();

}
