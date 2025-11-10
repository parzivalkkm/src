// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Protobuf.java

package com.google.protobuf;

import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

// Referenced classes of package com.google.protobuf:
//            Schema, ManifestSchemaFactory, MessageSchema, ExtensionRegistryLite, 
//            Internal, SchemaFactory, Writer, Reader

final class Protobuf
{

    public static Protobuf getInstance()
    {
        return INSTANCE;
    }

    public void writeTo(Object message, Writer writer)
        throws IOException
    {
        schemaFor(message).writeTo(message, writer);
    }

    public void mergeFrom(Object message, Reader reader)
        throws IOException
    {
        mergeFrom(message, reader, ExtensionRegistryLite.getEmptyRegistry());
    }

    public void mergeFrom(Object message, Reader reader, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        schemaFor(message).mergeFrom(message, reader, extensionRegistry);
    }

    public void makeImmutable(Object message)
    {
        schemaFor(message).makeImmutable(message);
    }

    boolean isInitialized(Object message)
    {
        return schemaFor(message).isInitialized(message);
    }

    public Schema schemaFor(Class messageType)
    {
        Internal.checkNotNull(messageType, "messageType");
        Schema schema = (Schema)schemaCache.get(messageType);
        if(schema == null)
        {
            schema = schemaFactory.createSchema(messageType);
            Schema previous = registerSchema(messageType, schema);
            if(previous != null)
                schema = previous;
        }
        return schema;
    }

    public Schema schemaFor(Object message)
    {
        return schemaFor(message.getClass());
    }

    public Schema registerSchema(Class messageType, Schema schema)
    {
        Internal.checkNotNull(messageType, "messageType");
        Internal.checkNotNull(schema, "schema");
        return (Schema)schemaCache.putIfAbsent(messageType, schema);
    }

    public Schema registerSchemaOverride(Class messageType, Schema schema)
    {
        Internal.checkNotNull(messageType, "messageType");
        Internal.checkNotNull(schema, "schema");
        return (Schema)schemaCache.put(messageType, schema);
    }

    private Protobuf()
    {
    }

    int getTotalSchemaSize()
    {
        int result = 0;
        Iterator iterator = schemaCache.values().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Schema schema = (Schema)iterator.next();
            if(schema instanceof MessageSchema)
                result += ((MessageSchema)schema).getSchemaSize();
        } while(true);
        return result;
    }

    private static final Protobuf INSTANCE = new Protobuf();
    private final SchemaFactory schemaFactory = new ManifestSchemaFactory();
    private final ConcurrentMap schemaCache = new ConcurrentHashMap();

}
