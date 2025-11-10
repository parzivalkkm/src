// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.xml.sax.helpers;

import java.io.*;

// Referenced classes of package org.xml.sax.helpers:
//            SecuritySupport12

class SecuritySupport
{

    SecuritySupport()
    {
    }

    public static SecuritySupport getInstance()
    {
        return (SecuritySupport)securitySupport;
    }

    public ClassLoader getContextClassLoader()
    {
        return null;
    }

    public String getSystemProperty(String s)
    {
        return System.getProperty(s);
    }

    public FileInputStream getFileInputStream(File file)
        throws FileNotFoundException
    {
        return new FileInputStream(file);
    }

    public InputStream getResourceAsStream(ClassLoader classloader, String s)
    {
        InputStream inputstream;
        if(classloader == null)
            inputstream = ClassLoader.getSystemResourceAsStream(s);
        else
            inputstream = classloader.getResourceAsStream(s);
        return inputstream;
    }

    private static final Object securitySupport;

    static 
    {
        Object obj = null;
        try
        {
            Class class1 = Class.forName("java.security.AccessController");
            obj = new SecuritySupport12();
        }
        catch(Exception exception) { }
        finally
        {
            if(obj == null)
                obj = new SecuritySupport();
            securitySupport = obj;
        }
    }
}
