// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.json.simple;

import java.io.*;
import java.util.List;
import java.util.Map;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

// Referenced classes of package org.json.simple:
//            JSONStreamAware, JSONAware, JSONObject, JSONArray

public class JSONValue
{

    public JSONValue()
    {
    }

    public static Object parse(Reader reader)
    {
        JSONParser jsonparser = new JSONParser();
        return jsonparser.parse(reader);
        Exception exception;
        exception;
        return null;
    }

    public static Object parse(String s)
    {
        StringReader stringreader = new StringReader(s);
        return parse(((Reader) (stringreader)));
    }

    public static Object parseWithException(Reader reader)
        throws IOException, ParseException
    {
        JSONParser jsonparser = new JSONParser();
        return jsonparser.parse(reader);
    }

    public static Object parseWithException(String s)
        throws ParseException
    {
        JSONParser jsonparser = new JSONParser();
        return jsonparser.parse(s);
    }

    public static void writeJSONString(Object obj, Writer writer)
        throws IOException
    {
        if(obj == null)
        {
            writer.write("null");
            return;
        }
        if(obj instanceof String)
        {
            writer.write(34);
            writer.write(escape((String)obj));
            writer.write(34);
            return;
        }
        if(obj instanceof Double)
        {
            if(((Double)obj).isInfinite() || ((Double)obj).isNaN())
                writer.write("null");
            else
                writer.write(obj.toString());
            return;
        }
        if(obj instanceof Float)
        {
            if(((Float)obj).isInfinite() || ((Float)obj).isNaN())
                writer.write("null");
            else
                writer.write(obj.toString());
            return;
        }
        if(obj instanceof Number)
        {
            writer.write(obj.toString());
            return;
        }
        if(obj instanceof Boolean)
        {
            writer.write(obj.toString());
            return;
        }
        if(obj instanceof JSONStreamAware)
        {
            ((JSONStreamAware)obj).writeJSONString(writer);
            return;
        }
        if(obj instanceof JSONAware)
        {
            writer.write(((JSONAware)obj).toJSONString());
            return;
        }
        if(obj instanceof Map)
        {
            JSONObject.writeJSONString((Map)obj, writer);
            return;
        }
        if(obj instanceof List)
        {
            JSONArray.writeJSONString((List)obj, writer);
            return;
        } else
        {
            writer.write(obj.toString());
            return;
        }
    }

    public static String toJSONString(Object obj)
    {
        if(obj == null)
            return "null";
        if(obj instanceof String)
            return "\"" + escape((String)obj) + "\"";
        if(obj instanceof Double)
            if(((Double)obj).isInfinite() || ((Double)obj).isNaN())
                return "null";
            else
                return obj.toString();
        if(obj instanceof Float)
            if(((Float)obj).isInfinite() || ((Float)obj).isNaN())
                return "null";
            else
                return obj.toString();
        if(obj instanceof Number)
            return obj.toString();
        if(obj instanceof Boolean)
            return obj.toString();
        if(obj instanceof JSONAware)
            return ((JSONAware)obj).toJSONString();
        if(obj instanceof Map)
            return JSONObject.toJSONString((Map)obj);
        if(obj instanceof List)
            return JSONArray.toJSONString((List)obj);
        else
            return obj.toString();
    }

    public static String escape(String s)
    {
        if(s == null)
        {
            return null;
        } else
        {
            StringBuffer stringbuffer = new StringBuffer();
            escape(s, stringbuffer);
            return stringbuffer.toString();
        }
    }

    static void escape(String s, StringBuffer stringbuffer)
    {
        for(int i = 0; i < s.length(); i++)
        {
            char c = s.charAt(i);
            switch(c)
            {
            case 34: // '"'
                stringbuffer.append("\\\"");
                break;

            case 92: // '\\'
                stringbuffer.append("\\\\");
                break;

            case 8: // '\b'
                stringbuffer.append("\\b");
                break;

            case 12: // '\f'
                stringbuffer.append("\\f");
                break;

            case 10: // '\n'
                stringbuffer.append("\\n");
                break;

            case 13: // '\r'
                stringbuffer.append("\\r");
                break;

            case 9: // '\t'
                stringbuffer.append("\\t");
                break;

            case 47: // '/'
                stringbuffer.append("\\/");
                break;

            default:
                if(c >= 0 && c <= '\037' || c >= '\177' && c <= '\237' || c >= '\u2000' && c <= '\u20FF')
                {
                    String s1 = Integer.toHexString(c);
                    stringbuffer.append("\\u");
                    for(int j = 0; j < 4 - s1.length(); j++)
                        stringbuffer.append('0');

                    stringbuffer.append(s1.toUpperCase());
                } else
                {
                    stringbuffer.append(c);
                }
                break;
            }
        }

    }
}
