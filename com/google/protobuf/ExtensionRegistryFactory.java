// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExtensionRegistryFactory.java

package com.google.protobuf;

import java.lang.reflect.Method;

// Referenced classes of package com.google.protobuf:
//            ExtensionRegistryLite

final class ExtensionRegistryFactory
{

    ExtensionRegistryFactory()
    {
    }

    static Class reflectExtensionRegistry()
    {
        try
        {
            return Class.forName("com.google.protobuf.ExtensionRegistry");
        }
        catch(ClassNotFoundException e)
        {
            return null;
        }
    }

    public static ExtensionRegistryLite create()
    {
        ExtensionRegistryLite result = invokeSubclassFactory("newInstance");
        return result == null ? new ExtensionRegistryLite() : result;
    }

    public static ExtensionRegistryLite createEmpty()
    {
        ExtensionRegistryLite result = invokeSubclassFactory("getEmptyRegistry");
        return result == null ? ExtensionRegistryLite.EMPTY_REGISTRY_LITE : result;
    }

    static boolean isFullRegistry(ExtensionRegistryLite registry)
    {
        return EXTENSION_REGISTRY_CLASS != null && EXTENSION_REGISTRY_CLASS.isAssignableFrom(registry.getClass());
    }

    private static final ExtensionRegistryLite invokeSubclassFactory(String methodName)
    {
        if(EXTENSION_REGISTRY_CLASS == null)
            return null;
        try
        {
            return (ExtensionRegistryLite)EXTENSION_REGISTRY_CLASS.getDeclaredMethod(methodName, new Class[0]).invoke(null, new Object[0]);
        }
        catch(Exception e)
        {
            return null;
        }
    }

    static final String FULL_REGISTRY_CLASS_NAME = "com.google.protobuf.ExtensionRegistry";
    static final Class EXTENSION_REGISTRY_CLASS = reflectExtensionRegistry();

}
