// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.json.simple;

import java.io.IOException;
import java.io.Writer;
import java.util.*;

// Referenced classes of package org.json.simple:
//            JSONAware, JSONStreamAware, JSONValue

public class JSONObject extends HashMap
    implements Map, JSONAware, JSONStreamAware
{

    public JSONObject()
    {
    }

    public static void writeJSONString(Map map, Writer writer)
        throws IOException
    {
        if(map == null)
        {
            writer.write("null");
            return;
        }
        boolean flag = true;
        Iterator iterator = map.entrySet().iterator();
        writer.write(123);
        java.util.Map.Entry entry;
        for(; iterator.hasNext(); JSONValue.writeJSONString(entry.getValue(), writer))
        {
            if(flag)
                flag = false;
            else
                writer.write(44);
            entry = (java.util.Map.Entry)iterator.next();
            writer.write(34);
            writer.write(escape(String.valueOf(entry.getKey())));
            writer.write(34);
            writer.write(58);
        }

        writer.write(125);
    }

    public void writeJSONString(Writer writer)
        throws IOException
    {
        writeJSONString(((Map) (this)), writer);
    }

    public static String toJSONString(Map map)
    {
        if(map == null)
            return "null";
        StringBuffer stringbuffer = new StringBuffer();
        boolean flag = true;
        Iterator iterator = map.entrySet().iterator();
        stringbuffer.append('{');
        java.util.Map.Entry entry;
        for(; iterator.hasNext(); toJSONString(String.valueOf(entry.getKey()), entry.getValue(), stringbuffer))
        {
            if(flag)
                flag = false;
            else
                stringbuffer.append(',');
            entry = (java.util.Map.Entry)iterator.next();
        }

        stringbuffer.append('}');
        return stringbuffer.toString();
    }

    public String toJSONString()
    {
        return toJSONString(((Map) (this)));
    }

    private static String toJSONString(String s, Object obj, StringBuffer stringbuffer)
    {
        stringbuffer.append('"');
        if(s == null)
            stringbuffer.append("null");
        else
            JSONValue.escape(s, stringbuffer);
        stringbuffer.append('"').append(':');
        stringbuffer.append(JSONValue.toJSONString(obj));
        return stringbuffer.toString();
    }

    public String toString()
    {
        return toJSONString();
    }

    public static String toString(String s, Object obj)
    {
        StringBuffer stringbuffer = new StringBuffer();
        toJSONString(s, obj, stringbuffer);
        return stringbuffer.toString();
    }

    public static String escape(String s)
    {
        return JSONValue.escape(s);
    }

    private static final long serialVersionUID = 0xf9036888bc188444L;
}
