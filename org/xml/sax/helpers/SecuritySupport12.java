// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.xml.sax.helpers;

import java.io.*;
import java.security.*;

// Referenced classes of package org.xml.sax.helpers:
//            SecuritySupport

class SecuritySupport12 extends SecuritySupport
{

    SecuritySupport12()
    {
    }

    public ClassLoader getContextClassLoader()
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

    public String getSystemProperty(final String propName)
    {
        return (String)AccessController.doPrivileged(new PrivilegedAction() {

            public Object run()
            {
                return System.getProperty(propName);
            }

        }
);
    }

    public FileInputStream getFileInputStream(final File file)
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

    public InputStream getResourceAsStream(final ClassLoader cl, final String name)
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
}
