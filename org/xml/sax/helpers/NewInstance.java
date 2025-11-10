// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.xml.sax.helpers;


// Referenced classes of package org.xml.sax.helpers:
//            SecuritySupport

class NewInstance
{

    NewInstance()
    {
    }

    static Object newInstance(ClassLoader classloader, String s)
        throws ClassNotFoundException, IllegalAccessException, InstantiationException
    {
        Class class1;
        if(classloader == null)
            class1 = Class.forName(s);
        else
            try
            {
                class1 = classloader.loadClass(s);
            }
            catch(ClassNotFoundException classnotfoundexception)
            {
                classloader = (org.xml.sax.helpers.NewInstance.class).getClassLoader();
                if(classloader != null)
                    class1 = classloader.loadClass(s);
                else
                    class1 = Class.forName(s);
            }
        Object obj = class1.newInstance();
        return obj;
    }

    static ClassLoader getClassLoader()
    {
        SecuritySupport securitysupport = SecuritySupport.getInstance();
        ClassLoader classloader = securitysupport.getContextClassLoader();
        if(classloader == null)
            classloader = (org.xml.sax.helpers.NewInstance.class).getClassLoader();
        return classloader;
    }

    private static final boolean DO_FALLBACK = true;
}
