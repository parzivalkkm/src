// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExceptionContext.java

package org.apache.commons.math3.exception.util;

import java.io.*;
import java.text.MessageFormat;
import java.util.*;

// Referenced classes of package org.apache.commons.math3.exception.util:
//            Localizable, ArgUtils

public class ExceptionContext
    implements Serializable
{

    public ExceptionContext(Throwable throwable)
    {
        this.throwable = throwable;
        msgPatterns = new ArrayList();
        msgArguments = new ArrayList();
        context = new HashMap();
    }

    public Throwable getThrowable()
    {
        return throwable;
    }

    public transient void addMessage(Localizable pattern, Object arguments[])
    {
        msgPatterns.add(pattern);
        msgArguments.add(((Object) (ArgUtils.flatten(arguments))));
    }

    public void setValue(String key, Object value)
    {
        context.put(key, value);
    }

    public Object getValue(String key)
    {
        return context.get(key);
    }

    public Set getKeys()
    {
        return context.keySet();
    }

    public String getMessage()
    {
        return getMessage(Locale.US);
    }

    public String getLocalizedMessage()
    {
        return getMessage(Locale.getDefault());
    }

    public String getMessage(Locale locale)
    {
        return buildMessage(locale, ": ");
    }

    public String getMessage(Locale locale, String separator)
    {
        return buildMessage(locale, separator);
    }

    private String buildMessage(Locale locale, String separator)
    {
        StringBuilder sb = new StringBuilder();
        int count = 0;
        int len = msgPatterns.size();
        for(int i = 0; i < len; i++)
        {
            Localizable pat = (Localizable)msgPatterns.get(i);
            Object args[] = (Object[])msgArguments.get(i);
            MessageFormat fmt = new MessageFormat(pat.getLocalizedString(locale), locale);
            sb.append(fmt.format(((Object) (args))));
            if(++count < len)
                sb.append(separator);
        }

        return sb.toString();
    }

    private void writeObject(ObjectOutputStream out)
        throws IOException
    {
        out.writeObject(throwable);
        serializeMessages(out);
        serializeContext(out);
    }

    private void readObject(ObjectInputStream in)
        throws IOException, ClassNotFoundException
    {
        throwable = (Throwable)in.readObject();
        deSerializeMessages(in);
        deSerializeContext(in);
    }

    private void serializeMessages(ObjectOutputStream out)
        throws IOException
    {
        int len = msgPatterns.size();
        out.writeInt(len);
        for(int i = 0; i < len; i++)
        {
            Localizable pat = (Localizable)msgPatterns.get(i);
            out.writeObject(pat);
            Object args[] = (Object[])msgArguments.get(i);
            int aLen = args.length;
            out.writeInt(aLen);
            for(int j = 0; j < aLen; j++)
                if(args[j] instanceof Serializable)
                    out.writeObject(args[j]);
                else
                    out.writeObject(nonSerializableReplacement(args[j]));

        }

    }

    private void deSerializeMessages(ObjectInputStream in)
        throws IOException, ClassNotFoundException
    {
        int len = in.readInt();
        msgPatterns = new ArrayList(len);
        msgArguments = new ArrayList(len);
        for(int i = 0; i < len; i++)
        {
            Localizable pat = (Localizable)in.readObject();
            msgPatterns.add(pat);
            int aLen = in.readInt();
            Object args[] = new Object[aLen];
            for(int j = 0; j < aLen; j++)
                args[j] = in.readObject();

            msgArguments.add(((Object) (args)));
        }

    }

    private void serializeContext(ObjectOutputStream out)
        throws IOException
    {
        int len = context.keySet().size();
        out.writeInt(len);
        for(Iterator i$ = context.keySet().iterator(); i$.hasNext();)
        {
            String key = (String)i$.next();
            out.writeObject(key);
            Object value = context.get(key);
            if(value instanceof Serializable)
                out.writeObject(value);
            else
                out.writeObject(nonSerializableReplacement(value));
        }

    }

    private void deSerializeContext(ObjectInputStream in)
        throws IOException, ClassNotFoundException
    {
        int len = in.readInt();
        context = new HashMap();
        for(int i = 0; i < len; i++)
        {
            String key = (String)in.readObject();
            Object value = in.readObject();
            context.put(key, value);
        }

    }

    private String nonSerializableReplacement(Object obj)
    {
        return (new StringBuilder()).append("[Object could not be serialized: ").append(obj.getClass().getName()).append("]").toString();
    }

    private static final long serialVersionUID = 0xac633757fcbb3b02L;
    private Throwable throwable;
    private List msgPatterns;
    private List msgArguments;
    private Map context;
}
