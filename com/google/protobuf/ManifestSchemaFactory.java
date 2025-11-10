// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ManifestSchemaFactory.java

package com.google.protobuf;

import java.lang.reflect.Method;

// Referenced classes of package com.google.protobuf:
//            MessageInfoFactory, GeneratedMessageLite, SchemaFactory, MessageInfo, 
//            MessageSchema, Internal, SchemaUtil, ExtensionSchemas, 
//            MessageSetSchema, NewInstanceSchemas, ListFieldSchema, MapFieldSchemas, 
//            ProtoSyntax, GeneratedMessageInfoFactory, Schema

final class ManifestSchemaFactory
    implements SchemaFactory
{
    private static class CompositeMessageInfoFactory
        implements MessageInfoFactory
    {

        public boolean isSupported(Class clazz)
        {
            MessageInfoFactory amessageinfofactory[] = factories;
            int i = amessageinfofactory.length;
            for(int j = 0; j < i; j++)
            {
                MessageInfoFactory factory = amessageinfofactory[j];
                if(factory.isSupported(clazz))
                    return true;
            }

            return false;
        }

        public MessageInfo messageInfoFor(Class clazz)
        {
            MessageInfoFactory amessageinfofactory[] = factories;
            int i = amessageinfofactory.length;
            for(int j = 0; j < i; j++)
            {
                MessageInfoFactory factory = amessageinfofactory[j];
                if(factory.isSupported(clazz))
                    return factory.messageInfoFor(clazz);
            }

            throw new UnsupportedOperationException((new StringBuilder()).append("No factory is available for message type: ").append(clazz.getName()).toString());
        }

        private MessageInfoFactory factories[];

        transient CompositeMessageInfoFactory(MessageInfoFactory factories[])
        {
            this.factories = factories;
        }
    }


    public ManifestSchemaFactory()
    {
        this(getDefaultMessageInfoFactory());
    }

    private ManifestSchemaFactory(MessageInfoFactory messageInfoFactory)
    {
        this.messageInfoFactory = (MessageInfoFactory)Internal.checkNotNull(messageInfoFactory, "messageInfoFactory");
    }

    public Schema createSchema(Class messageType)
    {
        SchemaUtil.requireGeneratedMessage(messageType);
        MessageInfo messageInfo = messageInfoFactory.messageInfoFor(messageType);
        if(messageInfo.isMessageSetWireFormat())
        {
            if(com/google/protobuf/GeneratedMessageLite.isAssignableFrom(messageType))
                return MessageSetSchema.newSchema(SchemaUtil.unknownFieldSetLiteSchema(), ExtensionSchemas.lite(), messageInfo.getDefaultInstance());
            else
                return MessageSetSchema.newSchema(SchemaUtil.proto2UnknownFieldSetSchema(), ExtensionSchemas.full(), messageInfo.getDefaultInstance());
        } else
        {
            return newSchema(messageType, messageInfo);
        }
    }

    private static Schema newSchema(Class messageType, MessageInfo messageInfo)
    {
        if(com/google/protobuf/GeneratedMessageLite.isAssignableFrom(messageType))
            return isProto2(messageInfo) ? MessageSchema.newSchema(messageType, messageInfo, NewInstanceSchemas.lite(), ListFieldSchema.lite(), SchemaUtil.unknownFieldSetLiteSchema(), ExtensionSchemas.lite(), MapFieldSchemas.lite()) : MessageSchema.newSchema(messageType, messageInfo, NewInstanceSchemas.lite(), ListFieldSchema.lite(), SchemaUtil.unknownFieldSetLiteSchema(), null, MapFieldSchemas.lite());
        else
            return isProto2(messageInfo) ? MessageSchema.newSchema(messageType, messageInfo, NewInstanceSchemas.full(), ListFieldSchema.full(), SchemaUtil.proto2UnknownFieldSetSchema(), ExtensionSchemas.full(), MapFieldSchemas.full()) : MessageSchema.newSchema(messageType, messageInfo, NewInstanceSchemas.full(), ListFieldSchema.full(), SchemaUtil.proto3UnknownFieldSetSchema(), null, MapFieldSchemas.full());
    }

    private static boolean isProto2(MessageInfo messageInfo)
    {
        return messageInfo.getSyntax() == ProtoSyntax.PROTO2;
    }

    private static MessageInfoFactory getDefaultMessageInfoFactory()
    {
        return new CompositeMessageInfoFactory(new MessageInfoFactory[] {
            GeneratedMessageInfoFactory.getInstance(), getDescriptorMessageInfoFactory()
        });
    }

    private static MessageInfoFactory getDescriptorMessageInfoFactory()
    {
        try
        {
            Class clazz = Class.forName("com.google.protobuf.DescriptorMessageInfoFactory");
            return (MessageInfoFactory)clazz.getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        }
        catch(Exception e)
        {
            return EMPTY_FACTORY;
        }
    }

    private final MessageInfoFactory messageInfoFactory;
    private static final MessageInfoFactory EMPTY_FACTORY = new MessageInfoFactory() {

        public boolean isSupported(Class clazz)
        {
            return false;
        }

        public MessageInfo messageInfoFor(Class clazz)
        {
            throw new IllegalStateException("This should never be called.");
        }

    }
;

}
