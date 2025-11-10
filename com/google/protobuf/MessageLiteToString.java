// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MessageLiteToString.java

package com.google.protobuf;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.*;

// Referenced classes of package com.google.protobuf:
//            GeneratedMessageLite, ByteString, MessageLite, FieldSet, 
//            UnknownFieldSetLite, TextFormatEscaper

final class MessageLiteToString
{

    private MessageLiteToString()
    {
    }

    static String toString(MessageLite messageLite, String commentString)
    {
        StringBuilder buffer = new StringBuilder();
        buffer.append("# ").append(commentString);
        reflectivePrintWithIndent(messageLite, buffer, 0);
        return buffer.toString();
    }

    private static void reflectivePrintWithIndent(MessageLite messageLite, StringBuilder buffer, int indent)
    {
        Set setters = new HashSet();
        Map hazzers = new HashMap();
        Map getters = new TreeMap();
        Method amethod[] = messageLite.getClass().getDeclaredMethods();
        int i = amethod.length;
        for(int j = 0; j < i; j++)
        {
            Method method = amethod[j];
            if(Modifier.isStatic(method.getModifiers()) || method.getName().length() < 3)
                continue;
            if(method.getName().startsWith("set"))
            {
                setters.add(method.getName());
                continue;
            }
            if(!Modifier.isPublic(method.getModifiers()) || method.getParameterTypes().length != 0)
                continue;
            if(method.getName().startsWith("has"))
            {
                hazzers.put(method.getName(), method);
                continue;
            }
            if(method.getName().startsWith("get"))
                getters.put(method.getName(), method);
        }

        Iterator iterator = getters.entrySet().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            java.util.Map.Entry getter = (java.util.Map.Entry)iterator.next();
            String suffix = ((String)getter.getKey()).substring(3);
            if(suffix.endsWith("List") && !suffix.endsWith("OrBuilderList") && !suffix.equals("List"))
            {
                Method listMethod = (Method)getter.getValue();
                if(listMethod != null && listMethod.getReturnType().equals(java/util/List))
                {
                    printField(buffer, indent, suffix.substring(0, suffix.length() - "List".length()), GeneratedMessageLite.invokeOrDie(listMethod, messageLite, new Object[0]));
                    continue;
                }
            }
            if(suffix.endsWith("Map") && !suffix.equals("Map"))
            {
                Method mapMethod = (Method)getter.getValue();
                if(mapMethod != null && mapMethod.getReturnType().equals(java/util/Map) && !mapMethod.isAnnotationPresent(java/lang/Deprecated) && Modifier.isPublic(mapMethod.getModifiers()))
                {
                    printField(buffer, indent, suffix.substring(0, suffix.length() - "Map".length()), GeneratedMessageLite.invokeOrDie(mapMethod, messageLite, new Object[0]));
                    continue;
                }
            }
            if(setters.contains((new StringBuilder()).append("set").append(suffix).toString()) && (!suffix.endsWith("Bytes") || !getters.containsKey((new StringBuilder()).append("get").append(suffix.substring(0, suffix.length() - "Bytes".length())).toString())))
            {
                Method getMethod = (Method)getter.getValue();
                Method hasMethod = (Method)hazzers.get((new StringBuilder()).append("has").append(suffix).toString());
                if(getMethod != null)
                {
                    Object value = GeneratedMessageLite.invokeOrDie(getMethod, messageLite, new Object[0]);
                    boolean hasValue = hasMethod != null ? ((Boolean)GeneratedMessageLite.invokeOrDie(hasMethod, messageLite, new Object[0])).booleanValue() : !isDefaultValue(value);
                    if(hasValue)
                        printField(buffer, indent, suffix, value);
                }
            }
        } while(true);
        if(messageLite instanceof GeneratedMessageLite.ExtendableMessage)
        {
            java.util.Map.Entry entry;
            for(Iterator iter = ((GeneratedMessageLite.ExtendableMessage)messageLite).extensions.iterator(); iter.hasNext(); printField(buffer, indent, (new StringBuilder()).append("[").append(((GeneratedMessageLite.ExtensionDescriptor)entry.getKey()).getNumber()).append("]").toString(), entry.getValue()))
                entry = (java.util.Map.Entry)iter.next();

        }
        if(((GeneratedMessageLite)messageLite).unknownFields != null)
            ((GeneratedMessageLite)messageLite).unknownFields.printWithIndent(buffer, indent);
    }

    private static boolean isDefaultValue(Object o)
    {
        if(o instanceof Boolean)
            return !((Boolean)o).booleanValue();
        if(o instanceof Integer)
            return ((Integer)o).intValue() == 0;
        if(o instanceof Float)
            return Float.floatToRawIntBits(((Float)o).floatValue()) == 0;
        if(o instanceof Double)
            return Double.doubleToRawLongBits(((Double)o).doubleValue()) == 0L;
        if(o instanceof String)
            return o.equals("");
        if(o instanceof ByteString)
            return o.equals(ByteString.EMPTY);
        if(o instanceof MessageLite)
            return o == ((MessageLite)o).getDefaultInstanceForType();
        if(o instanceof Enum)
            return ((Enum)o).ordinal() == 0;
        else
            return false;
    }

    static void printField(StringBuilder buffer, int indent, String name, Object object)
    {
        if(object instanceof List)
        {
            List list = (List)object;
            Object entry;
            for(Iterator iterator = list.iterator(); iterator.hasNext(); printField(buffer, indent, name, entry))
                entry = iterator.next();

            return;
        }
        if(object instanceof Map)
        {
            Map map = (Map)object;
            java.util.Map.Entry entry;
            for(Iterator iterator1 = map.entrySet().iterator(); iterator1.hasNext(); printField(buffer, indent, name, entry))
                entry = (java.util.Map.Entry)iterator1.next();

            return;
        }
        buffer.append('\n');
        indent(indent, buffer);
        buffer.append(pascalCaseToSnakeCase(name));
        if(object instanceof String)
            buffer.append(": \"").append(TextFormatEscaper.escapeText((String)object)).append('"');
        else
        if(object instanceof ByteString)
            buffer.append(": \"").append(TextFormatEscaper.escapeBytes((ByteString)object)).append('"');
        else
        if(object instanceof GeneratedMessageLite)
        {
            buffer.append(" {");
            reflectivePrintWithIndent((GeneratedMessageLite)object, buffer, indent + 2);
            buffer.append("\n");
            indent(indent, buffer);
            buffer.append("}");
        } else
        if(object instanceof java.util.Map.Entry)
        {
            buffer.append(" {");
            java.util.Map.Entry entry = (java.util.Map.Entry)object;
            printField(buffer, indent + 2, "key", entry.getKey());
            printField(buffer, indent + 2, "value", entry.getValue());
            buffer.append("\n");
            indent(indent, buffer);
            buffer.append("}");
        } else
        {
            buffer.append(": ").append(object);
        }
    }

    private static void indent(int indent, StringBuilder buffer)
    {
        int partialIndent;
        for(; indent > 0; indent -= partialIndent)
        {
            partialIndent = indent;
            if(partialIndent > INDENT_BUFFER.length)
                partialIndent = INDENT_BUFFER.length;
            buffer.append(INDENT_BUFFER, 0, partialIndent);
        }

    }

    private static String pascalCaseToSnakeCase(String pascalCase)
    {
        if(pascalCase.isEmpty())
            return pascalCase;
        StringBuilder builder = new StringBuilder();
        builder.append(Character.toLowerCase(pascalCase.charAt(0)));
        for(int i = 1; i < pascalCase.length(); i++)
        {
            char ch = pascalCase.charAt(i);
            if(Character.isUpperCase(ch))
                builder.append("_");
            builder.append(Character.toLowerCase(ch));
        }

        return builder.toString();
    }

    private static final String LIST_SUFFIX = "List";
    private static final String BUILDER_LIST_SUFFIX = "OrBuilderList";
    private static final String MAP_SUFFIX = "Map";
    private static final String BYTES_SUFFIX = "Bytes";
    private static final char INDENT_BUFFER[];

    static 
    {
        INDENT_BUFFER = new char[80];
        Arrays.fill(INDENT_BUFFER, ' ');
    }
}
