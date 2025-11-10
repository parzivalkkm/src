// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JsonArray.java

package heros.utilities;

import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;

// Referenced classes of package heros.utilities:
//            JsonDocument

public class JsonArray
{

    public JsonArray()
    {
        items = Lists.newLinkedList();
    }

    public void add(String item)
    {
        items.add(item);
    }

    public void write(StringBuilder builder, int tabs)
    {
        builder.append("[\n");
        String item;
        for(Iterator iterator = items.iterator(); iterator.hasNext(); builder.append((new StringBuilder()).append("\"").append(item).append("\",\n").toString()))
        {
            item = (String)iterator.next();
            JsonDocument.tabs(tabs + 1, builder);
        }

        if(!items.isEmpty())
            builder.delete(builder.length() - 2, builder.length() - 1);
        JsonDocument.tabs(tabs, builder);
        builder.append("]");
    }

    private List items;
}
