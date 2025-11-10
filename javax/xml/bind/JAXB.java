// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JAXB.java

package javax.xml.bind;

import java.beans.Introspector;
import java.io.*;
import java.lang.ref.WeakReference;
import java.net.*;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.namespace.QName;
import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;

// Referenced classes of package javax.xml.bind:
//            JAXBException, DataBindingException, JAXBElement, Marshaller, 
//            JAXBContext, Unmarshaller

public final class JAXB
{
    private static final class Cache
    {

        final Class type;
        final JAXBContext context;

        public Cache(Class type)
            throws JAXBException
        {
            this.type = type;
            context = JAXBContext.newInstance(new Class[] {
                type
            });
        }
    }


    private JAXB()
    {
    }

    private static JAXBContext getContext(Class type)
        throws JAXBException
    {
        WeakReference c = cache;
        Cache d;
        if(c != null)
        {
            d = (Cache)c.get();
            if(d != null && d.type == type)
                return d.context;
        }
        d = new Cache(type);
        cache = new WeakReference(d);
        return d.context;
    }

    public static Object unmarshal(File xml, Class type)
    {
        try
        {
            JAXBElement item = getContext(type).createUnmarshaller().unmarshal(new StreamSource(xml), type);
            return item.getValue();
        }
        catch(JAXBException e)
        {
            throw new DataBindingException(e);
        }
    }

    public static Object unmarshal(URL xml, Class type)
    {
        try
        {
            JAXBElement item = getContext(type).createUnmarshaller().unmarshal(toSource(xml), type);
            return item.getValue();
        }
        catch(JAXBException e)
        {
            throw new DataBindingException(e);
        }
        catch(IOException e)
        {
            throw new DataBindingException(e);
        }
    }

    public static Object unmarshal(URI xml, Class type)
    {
        try
        {
            JAXBElement item = getContext(type).createUnmarshaller().unmarshal(toSource(xml), type);
            return item.getValue();
        }
        catch(JAXBException e)
        {
            throw new DataBindingException(e);
        }
        catch(IOException e)
        {
            throw new DataBindingException(e);
        }
    }

    public static Object unmarshal(String xml, Class type)
    {
        try
        {
            JAXBElement item = getContext(type).createUnmarshaller().unmarshal(toSource(xml), type);
            return item.getValue();
        }
        catch(JAXBException e)
        {
            throw new DataBindingException(e);
        }
        catch(IOException e)
        {
            throw new DataBindingException(e);
        }
    }

    public static Object unmarshal(InputStream xml, Class type)
    {
        try
        {
            JAXBElement item = getContext(type).createUnmarshaller().unmarshal(toSource(xml), type);
            return item.getValue();
        }
        catch(JAXBException e)
        {
            throw new DataBindingException(e);
        }
        catch(IOException e)
        {
            throw new DataBindingException(e);
        }
    }

    public static Object unmarshal(Reader xml, Class type)
    {
        try
        {
            JAXBElement item = getContext(type).createUnmarshaller().unmarshal(toSource(xml), type);
            return item.getValue();
        }
        catch(JAXBException e)
        {
            throw new DataBindingException(e);
        }
        catch(IOException e)
        {
            throw new DataBindingException(e);
        }
    }

    public static Object unmarshal(Source xml, Class type)
    {
        try
        {
            JAXBElement item = getContext(type).createUnmarshaller().unmarshal(toSource(xml), type);
            return item.getValue();
        }
        catch(JAXBException e)
        {
            throw new DataBindingException(e);
        }
        catch(IOException e)
        {
            throw new DataBindingException(e);
        }
    }

    private static Source toSource(Object xml)
        throws IOException
    {
        if(xml == null)
            throw new IllegalArgumentException("no XML is given");
        if(xml instanceof String)
            try
            {
                xml = new URI((String)xml);
            }
            catch(URISyntaxException e)
            {
                xml = new File((String)xml);
            }
        if(xml instanceof File)
        {
            File file = (File)xml;
            return new StreamSource(file);
        }
        if(xml instanceof URI)
        {
            URI uri = (URI)xml;
            xml = uri.toURL();
        }
        if(xml instanceof URL)
        {
            URL url = (URL)xml;
            return new StreamSource(url.toExternalForm());
        }
        if(xml instanceof InputStream)
        {
            InputStream in = (InputStream)xml;
            return new StreamSource(in);
        }
        if(xml instanceof Reader)
        {
            Reader r = (Reader)xml;
            return new StreamSource(r);
        }
        if(xml instanceof Source)
            return (Source)xml;
        else
            throw new IllegalArgumentException((new StringBuilder()).append("I don't understand how to handle ").append(xml.getClass()).toString());
    }

    public static void marshal(Object jaxbObject, File xml)
    {
        _marshal(jaxbObject, xml);
    }

    public static void marshal(Object jaxbObject, URL xml)
    {
        _marshal(jaxbObject, xml);
    }

    public static void marshal(Object jaxbObject, URI xml)
    {
        _marshal(jaxbObject, xml);
    }

    public static void marshal(Object jaxbObject, String xml)
    {
        _marshal(jaxbObject, xml);
    }

    public static void marshal(Object jaxbObject, OutputStream xml)
    {
        _marshal(jaxbObject, xml);
    }

    public static void marshal(Object jaxbObject, Writer xml)
    {
        _marshal(jaxbObject, xml);
    }

    public static void marshal(Object jaxbObject, Result xml)
    {
        _marshal(jaxbObject, xml);
    }

    private static void _marshal(Object jaxbObject, Object xml)
    {
        try
        {
            JAXBContext context;
            if(jaxbObject instanceof JAXBElement)
            {
                context = getContext(((JAXBElement)jaxbObject).getDeclaredType());
            } else
            {
                Class clazz = jaxbObject.getClass();
                XmlRootElement r = (XmlRootElement)clazz.getAnnotation(javax/xml/bind/annotation/XmlRootElement);
                context = getContext(clazz);
                if(r == null)
                    jaxbObject = new JAXBElement(new QName(inferName(clazz)), clazz, jaxbObject);
            }
            Marshaller m = context.createMarshaller();
            m.setProperty("jaxb.formatted.output", Boolean.valueOf(true));
            m.marshal(jaxbObject, toResult(xml));
        }
        catch(JAXBException e)
        {
            throw new DataBindingException(e);
        }
        catch(IOException e)
        {
            throw new DataBindingException(e);
        }
    }

    private static String inferName(Class clazz)
    {
        return Introspector.decapitalize(clazz.getSimpleName());
    }

    private static Result toResult(Object xml)
        throws IOException
    {
        if(xml == null)
            throw new IllegalArgumentException("no XML is given");
        if(xml instanceof String)
            try
            {
                xml = new URI((String)xml);
            }
            catch(URISyntaxException e)
            {
                xml = new File((String)xml);
            }
        if(xml instanceof File)
        {
            File file = (File)xml;
            return new StreamResult(file);
        }
        if(xml instanceof URI)
        {
            URI uri = (URI)xml;
            xml = uri.toURL();
        }
        if(xml instanceof URL)
        {
            URL url = (URL)xml;
            URLConnection con = url.openConnection();
            con.setDoOutput(true);
            con.setDoInput(false);
            con.connect();
            return new StreamResult(con.getOutputStream());
        }
        if(xml instanceof OutputStream)
        {
            OutputStream os = (OutputStream)xml;
            return new StreamResult(os);
        }
        if(xml instanceof Writer)
        {
            Writer w = (Writer)xml;
            return new StreamResult(w);
        }
        if(xml instanceof Result)
            return (Result)xml;
        else
            throw new IllegalArgumentException((new StringBuilder()).append("I don't understand how to handle ").append(xml.getClass()).toString());
    }

    private static volatile WeakReference cache;
}
