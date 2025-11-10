// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseDescription.java

package org.hamcrest;

import java.util.Arrays;
import java.util.Iterator;
import org.hamcrest.internal.ArrayIterator;
import org.hamcrest.internal.SelfDescribingValueIterator;

// Referenced classes of package org.hamcrest:
//            SelfDescribing, Description

public abstract class BaseDescription
    implements Description
{

    public BaseDescription()
    {
    }

    public Description appendText(String text)
    {
        append(text);
        return this;
    }

    public Description appendDescriptionOf(SelfDescribing value)
    {
        value.describeTo(this);
        return this;
    }

    public Description appendValue(Object value)
    {
        if(value == null)
            append("null");
        else
        if(value instanceof String)
            toJavaSyntax((String)value);
        else
        if(value instanceof Character)
        {
            append('"');
            toJavaSyntax(((Character)value).charValue());
            append('"');
        } else
        if(value instanceof Short)
        {
            append('<');
            append(descriptionOf(value));
            append("s>");
        } else
        if(value instanceof Long)
        {
            append('<');
            append(descriptionOf(value));
            append("L>");
        } else
        if(value instanceof Float)
        {
            append('<');
            append(descriptionOf(value));
            append("F>");
        } else
        if(value.getClass().isArray())
        {
            appendValueList("[", ", ", "]", new ArrayIterator(value));
        } else
        {
            append('<');
            append(descriptionOf(value));
            append('>');
        }
        return this;
    }

    private String descriptionOf(Object value)
    {
        try
        {
            return String.valueOf(value);
        }
        catch(Exception e)
        {
            return (new StringBuilder()).append(value.getClass().getName()).append("@").append(Integer.toHexString(value.hashCode())).toString();
        }
    }

    public transient Description appendValueList(String start, String separator, String end, Object values[])
    {
        return appendValueList(start, separator, end, ((Iterable) (Arrays.asList(values))));
    }

    public Description appendValueList(String start, String separator, String end, Iterable values)
    {
        return appendValueList(start, separator, end, values.iterator());
    }

    private Description appendValueList(String start, String separator, String end, Iterator values)
    {
        return appendList(start, separator, end, new SelfDescribingValueIterator(values));
    }

    public Description appendList(String start, String separator, String end, Iterable values)
    {
        return appendList(start, separator, end, values.iterator());
    }

    private Description appendList(String start, String separator, String end, Iterator i)
    {
        boolean separate = false;
        append(start);
        while(i.hasNext()) 
        {
            if(separate)
                append(separator);
            appendDescriptionOf((SelfDescribing)i.next());
            separate = true;
        }
        append(end);
        return this;
    }

    protected void append(String str)
    {
        for(int i = 0; i < str.length(); i++)
            append(str.charAt(i));

    }

    protected abstract void append(char c);

    private void toJavaSyntax(String unformatted)
    {
        append('"');
        for(int i = 0; i < unformatted.length(); i++)
            toJavaSyntax(unformatted.charAt(i));

        append('"');
    }

    private void toJavaSyntax(char ch)
    {
        switch(ch)
        {
        case 34: // '"'
            append("\\\"");
            break;

        case 10: // '\n'
            append("\\n");
            break;

        case 13: // '\r'
            append("\\r");
            break;

        case 9: // '\t'
            append("\\t");
            break;

        default:
            append(ch);
            break;
        }
    }
}
