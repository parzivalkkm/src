// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CollectionTypeAdapterFactory.java

package com.google.gson.internal.bind;

import com.google.gson.*;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.*;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;

// Referenced classes of package com.google.gson.internal.bind:
//            TypeAdapterRuntimeTypeWrapper

public final class CollectionTypeAdapterFactory
    implements TypeAdapterFactory
{
    private static final class Adapter extends TypeAdapter
    {

        public Collection read(JsonReader in)
            throws IOException
        {
            if(in.peek() == JsonToken.NULL)
            {
                in.nextNull();
                return null;
            }
            Collection collection = (Collection)constructor.construct();
            in.beginArray();
            Object instance;
            for(; in.hasNext(); collection.add(instance))
                instance = elementTypeAdapter.read(in);

            in.endArray();
            return collection;
        }

        public void write(JsonWriter out, Collection collection)
            throws IOException
        {
            if(collection == null)
            {
                out.nullValue();
                return;
            }
            out.beginArray();
            Object element;
            for(Iterator iterator = collection.iterator(); iterator.hasNext(); elementTypeAdapter.write(out, element))
                element = iterator.next();

            out.endArray();
        }

        public volatile Object read(JsonReader jsonreader)
            throws IOException
        {
            return read(jsonreader);
        }

        public volatile void write(JsonWriter jsonwriter, Object obj)
            throws IOException
        {
            write(jsonwriter, (Collection)obj);
        }

        private final TypeAdapter elementTypeAdapter;
        private final ObjectConstructor constructor;

        public Adapter(Gson context, Type elementType, TypeAdapter elementTypeAdapter, ObjectConstructor constructor)
        {
            this.elementTypeAdapter = new TypeAdapterRuntimeTypeWrapper(context, elementTypeAdapter, elementType);
            this.constructor = constructor;
        }
    }


    public CollectionTypeAdapterFactory(ConstructorConstructor constructorConstructor)
    {
        this.constructorConstructor = constructorConstructor;
    }

    public TypeAdapter create(Gson gson, TypeToken typeToken)
    {
        Type type = typeToken.getType();
        Class rawType = typeToken.getRawType();
        if(!java/util/Collection.isAssignableFrom(rawType))
        {
            return null;
        } else
        {
            Type elementType = com.google.gson.internal..Gson.Types.getCollectionElementType(type, rawType);
            TypeAdapter elementTypeAdapter = gson.getAdapter(TypeToken.get(elementType));
            ObjectConstructor constructor = constructorConstructor.get(typeToken);
            TypeAdapter result = new Adapter(gson, elementType, elementTypeAdapter, constructor);
            return result;
        }
    }

    private final ConstructorConstructor constructorConstructor;
}
