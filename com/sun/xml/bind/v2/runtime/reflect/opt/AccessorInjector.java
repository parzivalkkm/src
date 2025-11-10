// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AccessorInjector.java

package com.sun.xml.bind.v2.runtime.reflect.opt;

import com.sun.xml.bind.Util;
import com.sun.xml.bind.v2.bytecode.ClassTailor;
import java.io.InputStream;
import java.util.logging.Logger;

// Referenced classes of package com.sun.xml.bind.v2.runtime.reflect.opt:
//            SecureLoader

class AccessorInjector
{

    AccessorInjector()
    {
    }

    private static transient byte[] tailor(String templateClassName, String newClassName, String replacements[])
    {
        InputStream resource;
        if(CLASS_LOADER != null)
            resource = CLASS_LOADER.getResourceAsStream((new StringBuilder()).append(templateClassName).append(".class").toString());
        else
            resource = ClassLoader.getSystemResourceAsStream((new StringBuilder()).append(templateClassName).append(".class").toString());
        if(resource == null)
            return null;
        else
            return ClassTailor.tailor(resource, templateClassName, newClassName, replacements);
    }

    private static final Logger logger;
    protected static final boolean noOptimize;
    private static final ClassLoader CLASS_LOADER = SecureLoader.getClassClassLoader(com/sun/xml/bind/v2/runtime/reflect/opt/AccessorInjector);

    static 
    {
        logger = Util.getClassLogger();
        noOptimize = Util.getSystemProperty((new StringBuilder()).append(com/sun/xml/bind/v2/bytecode/ClassTailor.getName()).append(".noOptimize").toString()) != null;
        if(noOptimize)
            logger.info("The optimized code generation is disabled");
    }
}
