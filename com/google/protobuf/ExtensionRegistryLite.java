// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExtensionRegistryLite.java

package com.google.protobuf;

import java.lang.reflect.Method;
import java.util.*;

// Referenced classes of package com.google.protobuf:
//            ExtensionRegistryFactory, GeneratedMessageLite, MessageLite, ExtensionLite

public class ExtensionRegistryLite
{
    private static final class ObjectIntPair
    {

        public int hashCode()
        {
            return System.identityHashCode(object) * 65535 + number;
        }

        public boolean equals(Object obj)
        {
            if(!(obj instanceof ObjectIntPair))
            {
                return false;
            } else
            {
                ObjectIntPair other = (ObjectIntPair)obj;
                return object == other.object && number == other.number;
            }
        }

        private final Object object;
        private final int number;

        ObjectIntPair(Object object, int number)
        {
            this.object = object;
            this.number = number;
        }
    }

    private static class ExtensionClassHolder
    {

        static Class resolveExtensionClass()
        {
            try
            {
                return Class.forName("com.google.protobuf.Extension");
            }
            catch(ClassNotFoundException e)
            {
                return null;
            }
        }

        static final Class INSTANCE = resolveExtensionClass();


        private ExtensionClassHolder()
        {
        }
    }


    public static boolean isEagerlyParseMessageSets()
    {
        return eagerlyParseMessageSets;
    }

    public static void setEagerlyParseMessageSets(boolean isEagerlyParse)
    {
        eagerlyParseMessageSets = isEagerlyParse;
    }

    public static ExtensionRegistryLite newInstance()
    {
        return doFullRuntimeInheritanceCheck ? ExtensionRegistryFactory.create() : new ExtensionRegistryLite();
    }

    public static ExtensionRegistryLite getEmptyRegistry()
    {
        ExtensionRegistryLite result = emptyRegistry;
        if(result == null)
            synchronized(com/google/protobuf/ExtensionRegistryLite)
            {
                result = emptyRegistry;
                if(result == null)
                    result = emptyRegistry = doFullRuntimeInheritanceCheck ? ExtensionRegistryFactory.createEmpty() : EMPTY_REGISTRY_LITE;
            }
        return result;
    }

    public ExtensionRegistryLite getUnmodifiable()
    {
        return new ExtensionRegistryLite(this);
    }

    public GeneratedMessageLite.GeneratedExtension findLiteExtensionByNumber(MessageLite containingTypeDefaultInstance, int fieldNumber)
    {
        return (GeneratedMessageLite.GeneratedExtension)extensionsByNumber.get(new ObjectIntPair(containingTypeDefaultInstance, fieldNumber));
    }

    public final void add(GeneratedMessageLite.GeneratedExtension extension)
    {
        extensionsByNumber.put(new ObjectIntPair(extension.getContainingTypeDefaultInstance(), extension.getNumber()), extension);
    }

    public final void add(ExtensionLite extension)
    {
        if(com/google/protobuf/GeneratedMessageLite$GeneratedExtension.isAssignableFrom(extension.getClass()))
            add((GeneratedMessageLite.GeneratedExtension)extension);
        if(doFullRuntimeInheritanceCheck && ExtensionRegistryFactory.isFullRegistry(this))
            try
            {
                getClass().getMethod("add", new Class[] {
                    ExtensionClassHolder.INSTANCE
                }).invoke(this, new Object[] {
                    extension
                });
            }
            catch(Exception e)
            {
                throw new IllegalArgumentException(String.format("Could not invoke ExtensionRegistry#add for %s", new Object[] {
                    extension
                }), e);
            }
    }

    ExtensionRegistryLite()
    {
        extensionsByNumber = new HashMap();
    }

    ExtensionRegistryLite(ExtensionRegistryLite other)
    {
        if(other == EMPTY_REGISTRY_LITE)
            extensionsByNumber = Collections.emptyMap();
        else
            extensionsByNumber = Collections.unmodifiableMap(other.extensionsByNumber);
    }

    ExtensionRegistryLite(boolean empty)
    {
        extensionsByNumber = Collections.emptyMap();
    }

    private static volatile boolean eagerlyParseMessageSets = false;
    private static boolean doFullRuntimeInheritanceCheck = true;
    static final String EXTENSION_CLASS_NAME = "com.google.protobuf.Extension";
    private static volatile ExtensionRegistryLite emptyRegistry;
    static final ExtensionRegistryLite EMPTY_REGISTRY_LITE = new ExtensionRegistryLite(true);
    private final Map extensionsByNumber;

}
