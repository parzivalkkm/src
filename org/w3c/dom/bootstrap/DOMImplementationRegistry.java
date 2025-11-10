// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.bootstrap;

import java.io.*;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.StringTokenizer;
import java.util.Vector;
import org.w3c.dom.*;

public final class DOMImplementationRegistry
{

    private DOMImplementationRegistry(Vector vector)
    {
        sources = vector;
    }

    public static DOMImplementationRegistry newInstance()
        throws ClassNotFoundException, InstantiationException, IllegalAccessException, ClassCastException
    {
        Vector vector = new Vector();
        ClassLoader classloader = getClassLoader();
        String s = getSystemProperty("org.w3c.dom.DOMImplementationSourceList");
        if(s == null)
            s = getServiceValue(classloader);
        if(s == null)
            s = "org.apache.xerces.dom.DOMXSImplementationSourceImpl";
        if(s != null)
        {
            DOMImplementationSource domimplementationsource;
            for(StringTokenizer stringtokenizer = new StringTokenizer(s); stringtokenizer.hasMoreTokens(); vector.addElement(domimplementationsource))
            {
                String s1 = stringtokenizer.nextToken();
                Class class1 = null;
                if(classloader != null)
                    class1 = classloader.loadClass(s1);
                else
                    class1 = Class.forName(s1);
                domimplementationsource = (DOMImplementationSource)class1.newInstance();
            }

        }
        return new DOMImplementationRegistry(vector);
    }

    public DOMImplementation getDOMImplementation(String s)
    {
        int i = sources.size();
        Object obj = null;
        for(int j = 0; j < i; j++)
        {
            DOMImplementationSource domimplementationsource = (DOMImplementationSource)sources.elementAt(j);
            DOMImplementation domimplementation = domimplementationsource.getDOMImplementation(s);
            if(domimplementation != null)
                return domimplementation;
        }

        return null;
    }

    public DOMImplementationList getDOMImplementationList(String s)
    {
        final Vector implementations = new Vector();
        int i = sources.size();
        for(int j = 0; j < i; j++)
        {
            DOMImplementationSource domimplementationsource = (DOMImplementationSource)sources.elementAt(j);
            DOMImplementationList domimplementationlist = domimplementationsource.getDOMImplementationList(s);
            for(int k = 0; k < domimplementationlist.getLength(); k++)
            {
                DOMImplementation domimplementation = domimplementationlist.item(k);
                implementations.addElement(domimplementation);
            }

        }

        return new DOMImplementationList() {

            public DOMImplementation item(int l)
            {
                if(l >= 0 && l < implementations.size())
                    try
                    {
                        return (DOMImplementation)implementations.elementAt(l);
                    }
                    catch(ArrayIndexOutOfBoundsException arrayindexoutofboundsexception)
                    {
                        return null;
                    }
                else
                    return null;
            }

            public int getLength()
            {
                return implementations.size();
            }

        }
;
    }

    public void addSource(DOMImplementationSource domimplementationsource)
    {
        if(domimplementationsource == null)
            throw new NullPointerException();
        if(!sources.contains(domimplementationsource))
            sources.addElement(domimplementationsource);
    }

    private static ClassLoader getClassLoader()
    {
        try
        {
            ClassLoader classloader = getContextClassLoader();
            if(classloader != null)
                return classloader;
        }
        catch(Exception exception)
        {
            return (org.w3c.dom.bootstrap.DOMImplementationRegistry.class).getClassLoader();
        }
        return (org.w3c.dom.bootstrap.DOMImplementationRegistry.class).getClassLoader();
    }

    private static String getServiceValue(ClassLoader classloader)
    {
        String s = "META-INF/services/org.w3c.dom.DOMImplementationSourceList";
        try
        {
            InputStream inputstream = getResourceAsStream(classloader, s);
            if(inputstream != null)
            {
                BufferedReader bufferedreader;
                try
                {
                    bufferedreader = new BufferedReader(new InputStreamReader(inputstream, "UTF-8"), 80);
                }
                catch(UnsupportedEncodingException unsupportedencodingexception)
                {
                    bufferedreader = new BufferedReader(new InputStreamReader(inputstream), 80);
                }
                String s1 = null;
                try
                {
                    s1 = bufferedreader.readLine();
                }
                finally
                {
                    bufferedreader.close();
                }
                if(s1 != null && s1.length() > 0)
                    return s1;
            }
        }
        catch(Exception exception)
        {
            return null;
        }
        return null;
    }

    private static boolean isJRE11()
    {
        try
        {
            Class class1 = Class.forName("java.security.AccessController");
            return false;
        }
        catch(Exception exception)
        {
            return true;
        }
    }

    private static ClassLoader getContextClassLoader()
    {
        return isJRE11() ? null : (ClassLoader)AccessController.doPrivileged(new PrivilegedAction() {

            public Object run()
            {
                ClassLoader classloader = null;
                try
                {
                    classloader = Thread.currentThread().getContextClassLoader();
                }
                catch(SecurityException securityexception) { }
                return classloader;
            }

        }
);
    }

    private static String getSystemProperty(final String name)
    {
        return isJRE11() ? System.getProperty(name) : (String)AccessController.doPrivileged(new PrivilegedAction() {

            public Object run()
            {
                return System.getProperty(name);
            }

        }
);
    }

    private static InputStream getResourceAsStream(final ClassLoader classLoader, final String name)
    {
        if(isJRE11())
        {
            InputStream inputstream;
            if(classLoader == null)
                inputstream = ClassLoader.getSystemResourceAsStream(name);
            else
                inputstream = classLoader.getResourceAsStream(name);
            return inputstream;
        } else
        {
            return (InputStream)AccessController.doPrivileged(new PrivilegedAction() {

                public Object run()
                {
                    InputStream inputstream1;
                    if(classLoader == null)
                        inputstream1 = ClassLoader.getSystemResourceAsStream(name);
                    else
                        inputstream1 = classLoader.getResourceAsStream(name);
                    return inputstream1;
                }

            }
);
        }
    }

    public static final String PROPERTY = "org.w3c.dom.DOMImplementationSourceList";
    private static final int DEFAULT_LINE_LENGTH = 80;
    private static final String DEFAULT_DOM_IMPLEMENTATION_SOURCE = "org.apache.xerces.dom.DOMXSImplementationSourceImpl";
    private Vector sources;
}
