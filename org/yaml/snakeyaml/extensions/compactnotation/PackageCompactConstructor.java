// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PackageCompactConstructor.java

package org.yaml.snakeyaml.extensions.compactnotation;

import org.yaml.snakeyaml.LoaderOptions;

// Referenced classes of package org.yaml.snakeyaml.extensions.compactnotation:
//            CompactConstructor

public class PackageCompactConstructor extends CompactConstructor
{

    public PackageCompactConstructor(String packageName)
    {
        super(new LoaderOptions());
        this.packageName = packageName;
    }

    protected Class getClassForName(String name)
        throws ClassNotFoundException
    {
        if(name.indexOf('.') < 0)
            try
            {
                Class clazz = Class.forName((new StringBuilder()).append(packageName).append(".").append(name).toString());
                return clazz;
            }
            catch(ClassNotFoundException classnotfoundexception) { }
        return super.getClassForName(name);
    }

    private final String packageName;
}
