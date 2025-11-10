// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeRegistry.java

package com.google.protobuf;

import java.util.*;
import java.util.logging.Logger;

// Referenced classes of package com.google.protobuf:
//            InvalidProtocolBufferException, Descriptors

public class TypeRegistry
{
    public static final class Builder
    {

        public Builder add(Descriptors.Descriptor messageType)
        {
            if(types == null)
            {
                throw new IllegalStateException("A TypeRegistry.Builder can only be used once.");
            } else
            {
                addFile(messageType.getFile());
                return this;
            }
        }

        public Builder add(Iterable messageTypes)
        {
            if(types == null)
                throw new IllegalStateException("A TypeRegistry.Builder can only be used once.");
            Descriptors.Descriptor type;
            for(Iterator iterator = messageTypes.iterator(); iterator.hasNext(); addFile(type.getFile()))
                type = (Descriptors.Descriptor)iterator.next();

            return this;
        }

        public TypeRegistry build()
        {
            TypeRegistry result = new TypeRegistry(types);
            types = null;
            return result;
        }

        private void addFile(Descriptors.FileDescriptor file)
        {
            if(!files.add(file.getFullName()))
                return;
            Descriptors.FileDescriptor dependency;
            for(Iterator iterator = file.getDependencies().iterator(); iterator.hasNext(); addFile(dependency))
                dependency = (Descriptors.FileDescriptor)iterator.next();

            Descriptors.Descriptor message;
            for(Iterator iterator1 = file.getMessageTypes().iterator(); iterator1.hasNext(); addMessage(message))
                message = (Descriptors.Descriptor)iterator1.next();

        }

        private void addMessage(Descriptors.Descriptor message)
        {
            Descriptors.Descriptor nestedType;
            for(Iterator iterator = message.getNestedTypes().iterator(); iterator.hasNext(); addMessage(nestedType))
                nestedType = (Descriptors.Descriptor)iterator.next();

            if(types.containsKey(message.getFullName()))
            {
                TypeRegistry.logger.warning((new StringBuilder()).append("Type ").append(message.getFullName()).append(" is added multiple times.").toString());
                return;
            } else
            {
                types.put(message.getFullName(), message);
                return;
            }
        }

        private final Set files;
        private Map types;

        private Builder()
        {
            files = new HashSet();
            types = new HashMap();
        }

    }

    private static class EmptyTypeRegistryHolder
    {

        private static final TypeRegistry EMPTY = new TypeRegistry(Collections.emptyMap());



        private EmptyTypeRegistryHolder()
        {
        }
    }


    public static TypeRegistry getEmptyTypeRegistry()
    {
        return EmptyTypeRegistryHolder.EMPTY;
    }

    public static Builder newBuilder()
    {
        return new Builder();
    }

    public Descriptors.Descriptor find(String name)
    {
        return (Descriptors.Descriptor)types.get(name);
    }

    public final Descriptors.Descriptor getDescriptorForTypeUrl(String typeUrl)
        throws InvalidProtocolBufferException
    {
        return find(getTypeName(typeUrl));
    }

    TypeRegistry(Map types)
    {
        this.types = types;
    }

    private static String getTypeName(String typeUrl)
        throws InvalidProtocolBufferException
    {
        String parts[] = typeUrl.split("/");
        if(parts.length == 1)
            throw new InvalidProtocolBufferException((new StringBuilder()).append("Invalid type url found: ").append(typeUrl).toString());
        else
            return parts[parts.length - 1];
    }

    private static final Logger logger = Logger.getLogger(com/google/protobuf/TypeRegistry.getName());
    private final Map types;


}
