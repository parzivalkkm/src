// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExtensionRegistry.java

package com.google.protobuf;

import java.util.*;

// Referenced classes of package com.google.protobuf:
//            ExtensionRegistryLite, Extension, Descriptors, GeneratedMessage, 
//            DescriptorProtos, Message

public class ExtensionRegistry extends ExtensionRegistryLite
{
    private static final class DescriptorIntPair
    {

        public int hashCode()
        {
            return descriptor.hashCode() * 65535 + number;
        }

        public boolean equals(Object obj)
        {
            if(!(obj instanceof DescriptorIntPair))
            {
                return false;
            } else
            {
                DescriptorIntPair other = (DescriptorIntPair)obj;
                return descriptor == other.descriptor && number == other.number;
            }
        }

        private final Descriptors.Descriptor descriptor;
        private final int number;


        DescriptorIntPair(Descriptors.Descriptor descriptor, int number)
        {
            this.descriptor = descriptor;
            this.number = number;
        }
    }

    public static final class ExtensionInfo
    {

        public final Descriptors.FieldDescriptor descriptor;
        public final Message defaultInstance;

        private ExtensionInfo(Descriptors.FieldDescriptor descriptor)
        {
            this.descriptor = descriptor;
            defaultInstance = null;
        }

        private ExtensionInfo(Descriptors.FieldDescriptor descriptor, Message defaultInstance)
        {
            this.descriptor = descriptor;
            this.defaultInstance = defaultInstance;
        }

    }


    public static ExtensionRegistry newInstance()
    {
        return new ExtensionRegistry();
    }

    public static ExtensionRegistry getEmptyRegistry()
    {
        return EMPTY_REGISTRY;
    }

    public ExtensionRegistry getUnmodifiable()
    {
        return new ExtensionRegistry(this);
    }

    /**
     * @deprecated Method findExtensionByName is deprecated
     */

    public ExtensionInfo findExtensionByName(String fullName)
    {
        return findImmutableExtensionByName(fullName);
    }

    public ExtensionInfo findImmutableExtensionByName(String fullName)
    {
        return (ExtensionInfo)immutableExtensionsByName.get(fullName);
    }

    public ExtensionInfo findMutableExtensionByName(String fullName)
    {
        return (ExtensionInfo)mutableExtensionsByName.get(fullName);
    }

    /**
     * @deprecated Method findExtensionByNumber is deprecated
     */

    public ExtensionInfo findExtensionByNumber(Descriptors.Descriptor containingType, int fieldNumber)
    {
        return findImmutableExtensionByNumber(containingType, fieldNumber);
    }

    public ExtensionInfo findImmutableExtensionByNumber(Descriptors.Descriptor containingType, int fieldNumber)
    {
        return (ExtensionInfo)immutableExtensionsByNumber.get(new DescriptorIntPair(containingType, fieldNumber));
    }

    public ExtensionInfo findMutableExtensionByNumber(Descriptors.Descriptor containingType, int fieldNumber)
    {
        return (ExtensionInfo)mutableExtensionsByNumber.get(new DescriptorIntPair(containingType, fieldNumber));
    }

    public Set getAllMutableExtensionsByExtendedType(String fullName)
    {
        HashSet extensions = new HashSet();
        Iterator iterator = mutableExtensionsByNumber.keySet().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            DescriptorIntPair pair = (DescriptorIntPair)iterator.next();
            if(pair.descriptor.getFullName().equals(fullName))
                extensions.add(mutableExtensionsByNumber.get(pair));
        } while(true);
        return extensions;
    }

    public Set getAllImmutableExtensionsByExtendedType(String fullName)
    {
        HashSet extensions = new HashSet();
        Iterator iterator = immutableExtensionsByNumber.keySet().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            DescriptorIntPair pair = (DescriptorIntPair)iterator.next();
            if(pair.descriptor.getFullName().equals(fullName))
                extensions.add(immutableExtensionsByNumber.get(pair));
        } while(true);
        return extensions;
    }

    public void add(Extension extension)
    {
        if(extension.getExtensionType() != Extension.ExtensionType.IMMUTABLE && extension.getExtensionType() != Extension.ExtensionType.MUTABLE)
        {
            return;
        } else
        {
            add(newExtensionInfo(extension), extension.getExtensionType());
            return;
        }
    }

    public void add(GeneratedMessage.GeneratedExtension extension)
    {
        add(((Extension) (extension)));
    }

    static ExtensionInfo newExtensionInfo(Extension extension)
    {
        if(extension.getDescriptor().getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE)
        {
            if(extension.getMessageDefaultInstance() == null)
                throw new IllegalStateException((new StringBuilder()).append("Registered message-type extension had null default instance: ").append(extension.getDescriptor().getFullName()).toString());
            else
                return new ExtensionInfo(extension.getDescriptor(), extension.getMessageDefaultInstance());
        } else
        {
            return new ExtensionInfo(extension.getDescriptor(), null);
        }
    }

    public void add(Descriptors.FieldDescriptor type)
    {
        if(type.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE)
        {
            throw new IllegalArgumentException("ExtensionRegistry.add() must be provided a default instance when adding an embedded message extension.");
        } else
        {
            ExtensionInfo info = new ExtensionInfo(type, null);
            add(info, Extension.ExtensionType.IMMUTABLE);
            add(info, Extension.ExtensionType.MUTABLE);
            return;
        }
    }

    public void add(Descriptors.FieldDescriptor type, Message defaultInstance)
    {
        if(type.getJavaType() != Descriptors.FieldDescriptor.JavaType.MESSAGE)
        {
            throw new IllegalArgumentException("ExtensionRegistry.add() provided a default instance for a non-message extension.");
        } else
        {
            add(new ExtensionInfo(type, defaultInstance), Extension.ExtensionType.IMMUTABLE);
            return;
        }
    }

    private ExtensionRegistry()
    {
        immutableExtensionsByName = new HashMap();
        mutableExtensionsByName = new HashMap();
        immutableExtensionsByNumber = new HashMap();
        mutableExtensionsByNumber = new HashMap();
    }

    private ExtensionRegistry(ExtensionRegistry other)
    {
        super(other);
        immutableExtensionsByName = Collections.unmodifiableMap(other.immutableExtensionsByName);
        mutableExtensionsByName = Collections.unmodifiableMap(other.mutableExtensionsByName);
        immutableExtensionsByNumber = Collections.unmodifiableMap(other.immutableExtensionsByNumber);
        mutableExtensionsByNumber = Collections.unmodifiableMap(other.mutableExtensionsByNumber);
    }

    ExtensionRegistry(boolean empty)
    {
        super(EMPTY_REGISTRY_LITE);
        immutableExtensionsByName = Collections.emptyMap();
        mutableExtensionsByName = Collections.emptyMap();
        immutableExtensionsByNumber = Collections.emptyMap();
        mutableExtensionsByNumber = Collections.emptyMap();
    }

    private void add(ExtensionInfo extension, Extension.ExtensionType extensionType)
    {
        if(!extension.descriptor.isExtension())
            throw new IllegalArgumentException("ExtensionRegistry.add() was given a FieldDescriptor for a regular (non-extension) field.");
        static class _cls1
        {

            static final int $SwitchMap$com$google$protobuf$Extension$ExtensionType[];

            static 
            {
                $SwitchMap$com$google$protobuf$Extension$ExtensionType = new int[Extension.ExtensionType.values().length];
                try
                {
                    $SwitchMap$com$google$protobuf$Extension$ExtensionType[Extension.ExtensionType.IMMUTABLE.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$com$google$protobuf$Extension$ExtensionType[Extension.ExtensionType.MUTABLE.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
            }
        }

        Map extensionsByName;
        Map extensionsByNumber;
        switch(_cls1..SwitchMap.com.google.protobuf.Extension.ExtensionType[extensionType.ordinal()])
        {
        case 1: // '\001'
            extensionsByName = immutableExtensionsByName;
            extensionsByNumber = immutableExtensionsByNumber;
            break;

        case 2: // '\002'
            extensionsByName = mutableExtensionsByName;
            extensionsByNumber = mutableExtensionsByNumber;
            break;

        default:
            return;
        }
        extensionsByName.put(extension.descriptor.getFullName(), extension);
        extensionsByNumber.put(new DescriptorIntPair(extension.descriptor.getContainingType(), extension.descriptor.getNumber()), extension);
        Descriptors.FieldDescriptor field = extension.descriptor;
        if(field.getContainingType().getOptions().getMessageSetWireFormat() && field.getType() == Descriptors.FieldDescriptor.Type.MESSAGE && field.isOptional() && field.getExtensionScope() == field.getMessageType())
            extensionsByName.put(field.getMessageType().getFullName(), extension);
    }

    public volatile ExtensionRegistryLite getUnmodifiable()
    {
        return getUnmodifiable();
    }

    private final Map immutableExtensionsByName;
    private final Map mutableExtensionsByName;
    private final Map immutableExtensionsByNumber;
    private final Map mutableExtensionsByNumber;
    static final ExtensionRegistry EMPTY_REGISTRY = new ExtensionRegistry(true);

}
