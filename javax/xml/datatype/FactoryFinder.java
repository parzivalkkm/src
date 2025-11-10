// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package javax.xml.datatype;

import java.io.*;
import java.net.URL;
import java.util.Properties;

// Referenced classes of package javax.xml.datatype:
//            SecuritySupport

final class FactoryFinder
{
    static class ConfigurationError extends Error
    {

        Exception getException()
        {
            return exception;
        }

        private static final long serialVersionUID = 0xcd6c71a95be84d6dL;
        private Exception exception;

        ConfigurationError(String s, Exception exception1)
        {
            super(s);
            exception = exception1;
        }
    }


    private FactoryFinder()
    {
    }

    private static void debugPrintln(String s)
    {
        if(debug)
            System.err.println("javax.xml.datatype.FactoryFinder:" + s);
    }

    private static ClassLoader findClassLoader()
        throws ConfigurationError
    {
        ClassLoader classloader = SecuritySupport.getContextClassLoader();
        if(debug)
            debugPrintln("Using context class loader: " + classloader);
        if(classloader == null)
        {
            classloader = (javax.xml.datatype.FactoryFinder.class).getClassLoader();
            if(debug)
                debugPrintln("Using the class loader of FactoryFinder: " + classloader);
        }
        return classloader;
    }

    private static Object newInstance(String s, ClassLoader classloader)
        throws ConfigurationError
    {
        try
        {
            Class class1;
            if(classloader == null)
                class1 = Class.forName(s);
            else
                class1 = classloader.loadClass(s);
            if(debug)
                debugPrintln("Loaded " + s + " from " + which(class1));
            return class1.newInstance();
        }
        catch(ClassNotFoundException classnotfoundexception)
        {
            throw new ConfigurationError("Provider " + s + " not found", classnotfoundexception);
        }
        catch(Exception exception)
        {
            throw new ConfigurationError("Provider " + s + " could not be instantiated: " + exception, exception);
        }
    }

    static Object find(String s, String s1)
        throws ConfigurationError
    {
        ClassLoader classloader = findClassLoader();
        try
        {
            String s2 = SecuritySupport.getSystemProperty(s);
            if(s2 != null)
            {
                if(debug)
                    debugPrintln("found " + s2 + " in the system property " + s);
                return newInstance(s2, classloader);
            }
        }
        catch(SecurityException securityexception) { }
        try
        {
            String s3 = SecuritySupport.getSystemProperty("java.home");
            String s4 = s3 + File.separator + "lib" + File.separator + "jaxp.properties";
            String s5 = null;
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
            s5 = cacheProps.getProperty(s);
            if(debug)
                debugPrintln("found " + s5 + " in $java.home/jaxp.properties");
            if(s5 != null)
                return newInstance(s5, classloader);
        }
        catch(Exception exception)
        {
            if(debug)
                exception.printStackTrace();
        }
        Object obj = findJarServiceProvider(s);
        if(obj != null)
            return obj;
        if(s1 == null)
            throw new ConfigurationError("Provider for " + s + " cannot be found", null);
        if(debug)
            debugPrintln("loaded from fallback value: " + s1);
        return newInstance(s1, classloader);
    }

    private static Object findJarServiceProvider(String s)
        throws ConfigurationError
    {
        String s1 = "META-INF/services/" + s;
        java.io.InputStream inputstream = null;
        ClassLoader classloader = SecuritySupport.getContextClassLoader();
        if(classloader != null)
        {
            inputstream = SecuritySupport.getResourceAsStream(classloader, s1);
            if(inputstream == null)
            {
                classloader = (javax.xml.datatype.FactoryFinder.class).getClassLoader();
                inputstream = SecuritySupport.getResourceAsStream(classloader, s1);
            }
        } else
        {
            classloader = (javax.xml.datatype.FactoryFinder.class).getClassLoader();
            inputstream = SecuritySupport.getResourceAsStream(classloader, s1);
        }
        if(inputstream == null)
            return null;
        if(debug)
            debugPrintln("found jar resource=" + s1 + " using ClassLoader: " + classloader);
        BufferedReader bufferedreader;
        try
        {
            bufferedreader = new BufferedReader(new InputStreamReader(inputstream, "UTF-8"), 80);
        }
        catch(UnsupportedEncodingException unsupportedencodingexception)
        {
            bufferedreader = new BufferedReader(new InputStreamReader(inputstream), 80);
        }
        String s2 = null;
        try
        {
            s2 = bufferedreader.readLine();
        }
        catch(IOException ioexception)
        {
            Object obj = null;
            return obj;
        }
        finally
        {
            try
            {
                bufferedreader.close();
            }
            catch(IOException ioexception1) { }
        }
        if(s2 != null && !"".equals(s2))
        {
            if(debug)
                debugPrintln("found in resource, value=" + s2);
            return newInstance(s2, classloader);
        } else
        {
            return null;
        }
    }

    private static String which(Class class1)
    {
        try
        {
            String s = class1.getName().replace('.', '/') + ".class";
            ClassLoader classloader = class1.getClassLoader();
            URL url;
            if(classloader != null)
                url = classloader.getResource(s);
            else
                url = ClassLoader.getSystemResource(s);
            if(url != null)
                return url.toString();
        }
        catch(Throwable throwable)
        {
            if(debug)
                throwable.printStackTrace();
        }
        return "unknown location";
    }

    private static final String CLASS_NAME = "javax.xml.datatype.FactoryFinder";
    private static boolean debug = false;
    private static Properties cacheProps = new Properties();
    private static boolean firstTime = true;
    private static final int DEFAULT_LINE_LENGTH = 80;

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
    }
}
