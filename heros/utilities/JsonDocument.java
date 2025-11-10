// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JsonDocument.java

package heros.utilities;

import com.google.common.collect.Maps;
import java.util.*;

// Referenced classes of package heros.utilities:
//            JsonArray, DefaultValueMap

public class JsonDocument
{

    public JsonDocument()
    {
        documents = new DefaultValueMap() {

            protected JsonDocument createItem(String key)
            {
                return new JsonDocument();
            }

            protected volatile Object createItem(Object obj)
            {
                return createItem((String)obj);
            }

            final JsonDocument this$0;

            
            {
                this.this$0 = JsonDocument.this;
                super();
            }
        }
;
        arrays = new DefaultValueMap() {

            protected JsonArray createItem(String key)
            {
                return new JsonArray();
            }

            protected volatile Object createItem(Object obj)
            {
                return createItem((String)obj);
            }

            final JsonDocument this$0;

            
            {
                this.this$0 = JsonDocument.this;
                super();
            }
        }
;
        keyValuePairs = Maps.newHashMap();
    }

    public JsonDocument doc(String key)
    {
        return (JsonDocument)documents.getOrCreate(key);
    }

    public JsonDocument doc(String key, JsonDocument doc)
    {
        if(documents.containsKey(key))
        {
            throw new IllegalArgumentException((new StringBuilder()).append("There is already a document registered for key: ").append(key).toString());
        } else
        {
            documents.put(key, doc);
            return doc;
        }
    }

    public JsonArray array(String key)
    {
        return (JsonArray)arrays.getOrCreate(key);
    }

    public void keyValue(String key, String value)
    {
        keyValuePairs.put(key, value);
    }

    public String toString()
    {
        StringBuilder builder = new StringBuilder();
        write(builder, 0);
        return builder.toString();
    }

    public void write(StringBuilder builder, int tabs)
    {
        builder.append("{\n");
        java.util.Map.Entry entry;
        for(Iterator iterator = keyValuePairs.entrySet().iterator(); iterator.hasNext(); builder.append((new StringBuilder()).append("\"").append((String)entry.getKey()).append("\": \"").append((String)entry.getValue()).append("\",\n").toString()))
        {
            entry = (java.util.Map.Entry)iterator.next();
            tabs(tabs + 1, builder);
        }

        for(Iterator iterator1 = arrays.entrySet().iterator(); iterator1.hasNext(); builder.append(",\n"))
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator1.next();
            tabs(tabs + 1, builder);
            builder.append((new StringBuilder()).append("\"").append((String)entry.getKey()).append("\": ").toString());
            ((JsonArray)entry.getValue()).write(builder, tabs + 1);
        }

        for(Iterator iterator2 = documents.entrySet().iterator(); iterator2.hasNext(); builder.append(",\n"))
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator2.next();
            tabs(tabs + 1, builder);
            builder.append((new StringBuilder()).append("\"").append((String)entry.getKey()).append("\": ").toString());
            ((JsonDocument)entry.getValue()).write(builder, tabs + 1);
        }

        if(!keyValuePairs.isEmpty() || !arrays.isEmpty() || !documents.isEmpty())
            builder.delete(builder.length() - 2, builder.length() - 1);
        tabs(tabs, builder);
        builder.append("}");
    }

    static void tabs(int tabs, StringBuilder builder)
    {
        for(int i = 0; i < tabs; i++)
            builder.append("\t");

    }

    private DefaultValueMap documents;
    private DefaultValueMap arrays;
    private Map keyValuePairs;
}
