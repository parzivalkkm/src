// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CustomClassLoaderConstructor.java

package org.yaml.snakeyaml.constructor;

import org.yaml.snakeyaml.LoaderOptions;

// Referenced classes of package org.yaml.snakeyaml.constructor:
//            Constructor

public class CustomClassLoaderConstructor extends Constructor
{

    public CustomClassLoaderConstructor(ClassLoader loader, LoaderOptions loadingConfig)
    {
        this(java/lang/Object, loader, loadingConfig);
    }

    public CustomClassLoaderConstructor(Class theRoot, ClassLoader theLoader, LoaderOptions loadingConfig)
    {
        super(theRoot, loadingConfig);
        if(theLoader == null)
        {
            throw new NullPointerException("Loader must be provided.");
        } else
        {
            loader = theLoader;
            return;
        }
    }

    protected Class getClassForName(String name)
        throws ClassNotFoundException
    {
        return Class.forName(name, true, loader);
    }

    private final ClassLoader loader;
}
