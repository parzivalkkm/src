// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package javax.xml.validation;

import java.io.*;
import java.net.URL;
import java.util.*;

// Referenced classes of package javax.xml.validation:
//            SchemaFactory, SecuritySupport

final class SchemaFactoryFinder
{
    private static abstract class SingleIterator
        implements Iterator
    {

        public final void remove()
        {
            throw new UnsupportedOperationException();
        }

        public final boolean hasNext()
        {
            return !seen;
        }

        public final Object next()
        {
            if(seen)
            {
                throw new NoSuchElementException();
            } else
            {
                seen = true;
                return value();
            }
        }

        protected abstract Object value();

        private boolean seen;

        private SingleIterator()
        {
            seen = false;
        }

    }


    private static void debugPrintln(String s)
    {
        if(debug)
            System.err.println("JAXP: " + s);
    }

    public SchemaFactoryFinder(ClassLoader classloader)
    {
        classLoader = classloader;
        if(debug)
            debugDisplayClassLoader();
    }

    private void debugDisplayClassLoader()
    {
        try
        {
            if(classLoader == SecuritySupport.getContextClassLoader())
            {
                debugPrintln("using thread context class loader (" + classLoader + ") for search");
                return;
            }
        }
        catch(Throwable throwable) { }
        if(classLoader == ClassLoader.getSystemClassLoader())
        {
            debugPrintln("using system class loader (" + classLoader + ") for search");
            return;
        } else
        {
            debugPrintln("using class loader (" + classLoader + ") for search");
            return;
        }
    }

    public SchemaFactory newFactory(String s)
    {
        if(s == null)
            throw new NullPointerException();
        SchemaFactory schemafactory = _newFactory(s);
        if(debug)
            if(schemafactory != null)
                debugPrintln("factory '" + schemafactory.getClass().getName() + "' was found for " + s);
            else
                debugPrintln("unable to find a factory for " + s);
        return schemafactory;
    }

    private SchemaFactory _newFactory(String s)
    {
        String s1 = SERVICE_CLASS.getName() + ":" + s;
        try
        {
            if(debug)
                debugPrintln("Looking up system property '" + s1 + "'");
            String s2 = SecuritySupport.getSystemProperty(s1);
            if(s2 != null)
            {
                if(debug)
                    debugPrintln("The value is '" + s2 + "'");
                SchemaFactory schemafactory = createInstance(s2);
                if(schemafactory != null)
                    return schemafactory;
            } else
            if(debug)
                debugPrintln("The property is undefined.");
        }
        catch(Throwable throwable)
        {
            if(debug)
            {
                debugPrintln("failed to look up system property '" + s1 + "'");
                throwable.printStackTrace();
            }
        }
        String s3 = SecuritySupport.getSystemProperty("java.home");
        String s4 = s3 + File.separator + "lib" + File.separator + "jaxp.properties";
        Object obj = null;
        try
        {
            if(firstTime)
                synchronized(cacheProps)
                {
                    if(firstTime)
                    {
                        File file = new File(s4);
                        firstTime = false;
                        if(SecuritySupport.doesFileExist(file))
                        {
                            if(debug)
                                debugPrintln("Read properties file " + file);
                            cacheProps.load(SecuritySupport.getFileInputStream(file));
                        }
                    }
                }
            String s5 = cacheProps.getProperty(s1);
            if(debug)
                debugPrintln("found " + s5 + " in $java.home/jaxp.properties");
            if(s5 != null)
            {
                SchemaFactory schemafactory1 = createInstance(s5);
                if(schemafactory1 != null)
                    return schemafactory1;
            }
        }
        catch(Exception exception)
        {
            if(debug)
                exception.printStackTrace();
        }
        for(Iterator iterator = createServiceFileIterator(); iterator.hasNext();)
        {
            URL url = (URL)iterator.next();
            if(debug)
                debugPrintln("looking into " + url);
            try
            {
                SchemaFactory schemafactory2 = loadFromServicesFile(s, url.toExternalForm(), SecuritySupport.getURLInputStream(url));
                if(schemafactory2 != null)
                    return schemafactory2;
            }
            catch(IOException ioexception)
            {
                if(debug)
                {
                    debugPrintln("failed to read " + url);
                    ioexception.printStackTrace();
                }
            }
        }

        if(s.equals("http://www.w3.org/2001/XMLSchema"))
        {
            if(debug)
                debugPrintln("attempting to use the platform default XML Schema validator");
            return createInstance("org.apache.xerces.jaxp.validation.XMLSchemaFactory");
        }
        if(debug)
            debugPrintln("all things were tried, but none was found. bailing out.");
        return null;
    }

    private SchemaFactory createInstance(String s)
    {
        try
        {
            if(debug)
                debugPrintln("instanciating " + s);
            Class class1;
            if(classLoader != null)
                class1 = classLoader.loadClass(s);
            else
                class1 = Class.forName(s);
            if(debug)
                debugPrintln("loaded it from " + which(class1));
            Object obj = class1.newInstance();
            if(obj instanceof SchemaFactory)
                return (SchemaFactory)obj;
            if(debug)
                debugPrintln(s + " is not assignable to " + SERVICE_CLASS.getName());
        }
        catch(Throwable throwable)
        {
            debugPrintln("failed to instanciate " + s);
            if(debug)
                throwable.printStackTrace();
        }
        return null;
    }

    private Iterator createServiceFileIterator()
    {
        if(classLoader == null)
            return new SingleIterator() {

                protected Object value()
                {
                    ClassLoader classloader = (javax.xml.validation.SchemaFactoryFinder.class).getClassLoader();
                    return SecuritySupport.getResourceAsURL(classloader, SchemaFactoryFinder.SERVICE_ID);
                }

            }
;
        try
        {
            final Enumeration e = SecuritySupport.getResources(classLoader, SERVICE_ID);
            if(debug && !e.hasMoreElements())
                debugPrintln("no " + SERVICE_ID + " file was found");
            return new Iterator() {

                public void remove()
                {
                    throw new UnsupportedOperationException();
                }

                public boolean hasNext()
                {
                    return e.hasMoreElements();
                }

                public Object next()
                {
                    return e.nextElement();
                }

            }
;
        }
        catch(IOException ioexception)
        {
            if(debug)
            {
                debugPrintln("failed to enumerate resources " + SERVICE_ID);
                ioexception.printStackTrace();
            }
        }
        return (new ArrayList()).iterator();
    }

    private SchemaFactory loadFromServicesFile(String s, String s1, InputStream inputstream)
    {
        if(debug)
            debugPrintln("Reading " + s1);
        BufferedReader bufferedreader;
        try
        {
            bufferedreader = new BufferedReader(new InputStreamReader(inputstream, "UTF-8"), 80);
        }
        catch(UnsupportedEncodingException unsupportedencodingexception)
        {
            bufferedreader = new BufferedReader(new InputStreamReader(inputstream), 80);
        }
        Object obj = null;
        SchemaFactory schemafactory = null;
        do
        {
            String s2;
            try
            {
                s2 = bufferedreader.readLine();
            }
            catch(IOException ioexception)
            {
                break;
            }
            if(s2 == null)
                break;
            int i = s2.indexOf('#');
            if(i != -1)
                s2 = s2.substring(0, i);
            s2 = s2.trim();
            if(s2.length() == 0)
                continue;
            try
            {
                SchemaFactory schemafactory1 = createInstance(s2);
                if(!schemafactory1.isSchemaLanguageSupported(s))
                    continue;
                schemafactory = schemafactory1;
                break;
            }
            catch(Exception exception) { }
        } while(true);
        try
        {
            bufferedreader.close();
        }
        catch(IOException ioexception1) { }
        return schemafactory;
    }

    private static String which(Class class1)
    {
        return which(class1.getName(), class1.getClassLoader());
    }

    private static String which(String s, ClassLoader classloader)
    {
        String s1 = s.replace('.', '/') + ".class";
        if(classloader == null)
            classloader = ClassLoader.getSystemClassLoader();
        URL url = SecuritySupport.getResourceAsURL(classloader, s1);
        if(url != null)
            return url.toString();
        else
            return null;
    }

    static Class _mthclass$(String s)
    {
        try
        {
            return Class.forName(s);
        }
        catch(ClassNotFoundException classnotfoundexception)
        {
            throw new NoClassDefFoundError(classnotfoundexception.getMessage());
        }
    }

    private static boolean debug = false;
    private static Properties cacheProps = new Properties();
    private static boolean firstTime = true;
    private static final int DEFAULT_LINE_LENGTH = 80;
    private final ClassLoader classLoader;
    private static final Class SERVICE_CLASS;
    private static final String SERVICE_ID;

    static 
    {
        try
        {
            String s = SecuritySupport.getSystemProperty("jaxp.debug");
            debug = s != null && !"false".equals(s);
        }
        catch(Exception exception)
        {
            debug = false;
        }
        SERVICE_CLASS = javax.xml.validation.SchemaFactory.class;
        SERVICE_ID = "META-INF/services/" + SERVICE_CLASS.getName();
    }

}
