// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.json.simple;

import java.io.IOException;
import java.io.Writer;
import java.util.*;

// Referenced classes of package org.json.simple:
//            JSONAware, JSONStreamAware, JSONValue

public class JSONArray extends ArrayList
    implements List, JSONAware, JSONStreamAware
{

    public JSONArray()
    {
    }

    public static void writeJSONString(List list, Writer writer)
        throws IOException
    {
        if(list == null)
        {
            writer.write("null");
            return;
        }
        boolean flag = true;
        Iterator iterator = list.iterator();
        writer.write(91);
        while(iterator.hasNext()) 
        {
            if(flag)
                flag = false;
            else
                writer.write(44);
            Object obj = iterator.next();
            if(obj == null)
                writer.write("null");
            else
                JSONValue.writeJSONString(obj, writer);
        }
        writer.write(93);
    }

    public void writeJSONString(Writer writer)
        throws IOException
    {
        writeJSONString(((List) (this)), writer);
    }

    public static String toJSONString(List list)
    {
        if(list == null)
            return "null";
        boolean flag = true;
        StringBuffer stringbuffer = new StringBuffer();
        Iterator iterator = list.iterator();
        stringbuffer.append('[');
        while(iterator.hasNext()) 
        {
            if(flag)
                flag = false;
            else
                stringbuffer.append(',');
            Object obj = iterator.next();
            if(obj == null)
                stringbuffer.append("null");
            else
                stringbuffer.append(JSONValue.toJSONString(obj));
        }
        stringbuffer.append(']');
        return stringbuffer.toString();
    }

    public String toJSONString()
    {
        return toJSONString(((List) (this)));
    }

    public String toString()
    {
        return toJSONString();
    }

    private static final long serialVersionUID = 0x36ed996451b68eedL;
}
