// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package javax.xml.validation;

import java.io.*;
import java.net.URL;
import java.security.*;
import java.util.Enumeration;

final class SecuritySupport
{

    private SecuritySupport()
    {
    }

    static ClassLoader getContextClassLoader()
    {
        return (ClassLoader)AccessController.doPrivileged(new PrivilegedAction() {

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

    static String getSystemProperty(final String propName)
    {
        return (String)AccessController.doPrivileged(new PrivilegedAction() {

            public Object run()
            {
                return System.getProperty(propName);
            }

        }
);
    }

    static FileInputStream getFileInputStream(final File file)
        throws FileNotFoundException
    {
        try
        {
            return (FileInputStream)AccessController.doPrivileged(new PrivilegedExceptionAction() {

                public Object run()
                    throws FileNotFoundException
                {
                    return new FileInputStream(file);
                }

            }
);
        }
        catch(PrivilegedActionException privilegedactionexception)
        {
            throw (FileNotFoundException)privilegedactionexception.getException();
        }
    }

    static InputStream getURLInputStream(final URL url)
        throws IOException
    {
        try
        {
            return (InputStream)AccessController.doPrivileged(new PrivilegedExceptionAction() {

                public Object run()
                    throws IOException
                {
                    return url.openStream();
                }

            }
);
        }
        catch(PrivilegedActionException privilegedactionexception)
        {
            throw (IOException)privilegedactionexception.getException();
        }
    }

    static URL getResourceAsURL(final ClassLoader cl, final String name)
    {
        return (URL)AccessController.doPrivileged(new PrivilegedAction() {

            public Object run()
            {
                URL url;
                if(cl == null)
                {
                    url = ClassLoader.getSystemResource(name);
                } else
                {
                    _cls5 _tmp = this;
                    url = ClassLoader.getSystemResource(name);
                }
                return url;
            }

        }
);
    }

    static Enumeration getResources(final ClassLoader cl, final String name)
        throws IOException
    {
        try
        {
            return (Enumeration)AccessController.doPrivileged(new PrivilegedExceptionAction() {

                public Object run()
                    throws IOException
                {
                    Enumeration enumeration;
                    if(cl == null)
                    {
                        enumeration = ClassLoader.getSystemResources(name);
                    } else
                    {
                        _cls6 _tmp = this;
                        enumeration = ClassLoader.getSystemResources(name);
                    }
                    return enumeration;
                }

            }
);
        }
        catch(PrivilegedActionException privilegedactionexception)
        {
            throw (IOException)privilegedactionexception.getException();
        }
    }

    static InputStream getResourceAsStream(final ClassLoader cl, final String name)
    {
        return (InputStream)AccessController.doPrivileged(new PrivilegedAction() {

            public Object run()
            {
                InputStream inputstream;
                if(cl == null)
                    inputstream = ClassLoader.getSystemResourceAsStream(name);
                else
                    inputstream = cl.getResourceAsStream(name);
                return inputstream;
            }

        }
);
    }

    static boolean doesFileExist(final File f)
    {
        return ((Boolean)AccessController.doPrivileged(new PrivilegedAction() {

            public Object run()
            {
                return f.exists() ? Boolean.TRUE : Boolean.FALSE;
            }

        }
)).booleanValue();
    }
}
