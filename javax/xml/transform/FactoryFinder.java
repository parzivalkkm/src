// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package javax.xml.transform;

import java.io.*;
import java.util.Properties;

// Referenced classes of package javax.xml.transform:
//            SecuritySupport

final class FactoryFinder
{
    static class ConfigurationError extends Error
    {

        Exception getException()
        {
            return exception;
        }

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

    private static void dPrint(String s)
    {
        if(debug)
            System.err.println("JAXP: " + s);
    }

    private static Object newInstance(String s, ClassLoader classloader, boolean flag)
        throws ConfigurationError
    {
        try
        {
            Class class1;
            if(classloader == null)
                class1 = Class.forName(s);
            else
                try
                {
                    class1 = classloader.loadClass(s);
                }
                catch(ClassNotFoundException classnotfoundexception1)
                {
                    if(flag)
                    {
                        classloader = (javax.xml.transform.FactoryFinder.class).getClassLoader();
                        if(classloader != null)
                            class1 = classloader.loadClass(s);
                        else
                            class1 = Class.forName(s);
                    } else
                    {
                        throw classnotfoundexception1;
                    }
                }
            Object obj = class1.newInstance();
            if(debug)
                dPrint("created new instance of " + class1 + " using ClassLoader: " + classloader);
            return obj;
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
        ClassLoader classloader = SecuritySupport.getContextClassLoader();
        if(classloader == null)
            classloader = (javax.xml.transform.FactoryFinder.class).getClassLoader();
        if(debug)
            dPrint("find factoryId =" + s);
        try
        {
            String s2 = SecuritySupport.getSystemProperty(s);
            if(s2 != null)
            {
                if(debug)
                    dPrint("found system property, value=" + s2);
                return newInstance(s2, classloader, true);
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
                                dPrint("Read properties file " + file);
                            cacheProps.load(SecuritySupport.getFileInputStream(file));
                        }
                    }
                }
            s5 = cacheProps.getProperty(s);
            if(s5 != null)
            {
                if(debug)
                    dPrint("found in $java.home/jaxp.properties, value=" + s5);
                return newInstance(s5, classloader, true);
            }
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
            dPrint("loaded from fallback value: " + s1);
        return newInstance(s1, classloader, true);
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
                classloader = (javax.xml.transform.FactoryFinder.class).getClassLoader();
                inputstream = SecuritySupport.getResourceAsStream(classloader, s1);
            }
        } else
        {
            classloader = (javax.xml.transform.FactoryFinder.class).getClassLoader();
            inputstream = SecuritySupport.getResourceAsStream(classloader, s1);
        }
        if(inputstream == null)
            return null;
        if(debug)
            dPrint("found jar resource=" + s1 + " using ClassLoader: " + classloader);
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
                dPrint("found in resource, value=" + s2);
            return newInstance(s2, classloader, false);
        } else
        {
            return null;
        }
    }

    private static boolean debug = false;
    static Properties cacheProps = new Properties();
    static boolean firstTime = true;
    private static final int DEFAULT_LINE_LENGTH = 80;

    static 
    {
        try
        {
            String s = SecuritySupport.getSystemProperty("jaxp.debug");
            debug = s != null && !"false".equals(s);
        }
        catch(SecurityException securityexception)
        {
            debug = false;
        }
    }
}
