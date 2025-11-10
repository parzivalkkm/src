// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Which.java

package com.sun.xml.bind.util;

import java.net.URL;

// Referenced classes of package com.sun.xml.bind.util:
//            SecureLoader

public class Which
{

    public Which()
    {
    }

    public static String which(Class clazz)
    {
        return which(clazz.getName(), SecureLoader.getClassClassLoader(clazz));
    }

    public static String which(String classname, ClassLoader loader)
    {
        String classnameAsResource = (new StringBuilder()).append(classname.replace('.', '/')).append(".class").toString();
        if(loader == null)
            loader = SecureLoader.getSystemClassLoader();
        URL it = loader.getResource(classnameAsResource);
        if(it != null)
            return it.toString();
        else
            return null;
    }
}
