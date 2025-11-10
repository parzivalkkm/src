// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package javax.xml.transform.stream;

import java.io.*;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URL;
import javax.xml.transform.Result;

public class StreamResult
    implements Result
{

    public StreamResult()
    {
    }

    public StreamResult(OutputStream outputstream)
    {
        setOutputStream(outputstream);
    }

    public StreamResult(Writer writer1)
    {
        setWriter(writer1);
    }

    public StreamResult(String s)
    {
        systemId = s;
    }

    public StreamResult(File file)
    {
        setSystemId(file);
    }

    public void setOutputStream(OutputStream outputstream)
    {
        outputStream = outputstream;
    }

    public OutputStream getOutputStream()
    {
        return outputStream;
    }

    public void setWriter(Writer writer1)
    {
        writer = writer1;
    }

    public Writer getWriter()
    {
        return writer;
    }

    public void setSystemId(String s)
    {
        systemId = s;
    }

    public void setSystemId(File file)
    {
        try
        {
            Method method = file.getClass().getMethod("toURI", (Class[])null);
            Object obj = method.invoke(file, (Object[])null);
            Method method1 = obj.getClass().getMethod("toString", (Class[])null);
            systemId = (String)method1.invoke(obj, (Object[])null);
        }
        catch(Exception exception)
        {
            try
            {
                systemId = file.toURL().toString();
            }
            catch(MalformedURLException malformedurlexception)
            {
                systemId = null;
                throw new RuntimeException("javax.xml.transform.stream.StreamResult#setSystemId(File f) with MalformedURLException: " + malformedurlexception.toString());
            }
        }
    }

    public String getSystemId()
    {
        return systemId;
    }

    public static final String FEATURE = "http://javax.xml.transform.stream.StreamResult/feature";
    private String systemId;
    private OutputStream outputStream;
    private Writer writer;
}
