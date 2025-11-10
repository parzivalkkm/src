// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpleRemapper.java

package org.objectweb.asm.commons;

import java.util.Collections;
import java.util.Map;

// Referenced classes of package org.objectweb.asm.commons:
//            Remapper

public class SimpleRemapper extends Remapper
{

    public SimpleRemapper(Map mapping)
    {
        this.mapping = mapping;
    }

    public SimpleRemapper(String oldName, String newName)
    {
        mapping = Collections.singletonMap(oldName, newName);
    }

    public String mapMethodName(String owner, String name, String descriptor)
    {
        String remappedName = map((new StringBuilder()).append(owner).append('.').append(name).append(descriptor).toString());
        return remappedName != null ? remappedName : name;
    }

    public String mapInvokeDynamicMethodName(String name, String descriptor)
    {
        String remappedName = map((new StringBuilder()).append('.').append(name).append(descriptor).toString());
        return remappedName != null ? remappedName : name;
    }

    public String mapAnnotationAttributeName(String descriptor, String name)
    {
        String remappedName = map((new StringBuilder()).append(descriptor).append('.').append(name).toString());
        return remappedName != null ? remappedName : name;
    }

    public String mapFieldName(String owner, String name, String descriptor)
    {
        String remappedName = map((new StringBuilder()).append(owner).append('.').append(name).toString());
        return remappedName != null ? remappedName : name;
    }

    public String map(String key)
    {
        return (String)mapping.get(key);
    }

    private final Map mapping;
}
