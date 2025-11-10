// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Extension.java

package com.google.protobuf;


// Referenced classes of package com.google.protobuf:
//            ExtensionLite, Descriptors, Message, MessageLite

public abstract class Extension extends ExtensionLite
{
    public static final class MessageType extends Enum
    {

        public static MessageType[] values()
        {
            return (MessageType[])$VALUES.clone();
        }

        public static MessageType valueOf(String name)
        {
            return (MessageType)Enum.valueOf(com/google/protobuf/Extension$MessageType, name);
        }

        public static final MessageType PROTO1;
        public static final MessageType PROTO2;
        private static final MessageType $VALUES[];

        static 
        {
            PROTO1 = new MessageType("PROTO1", 0);
            PROTO2 = new MessageType("PROTO2", 1);
            $VALUES = (new MessageType[] {
                PROTO1, PROTO2
            });
        }

        private MessageType(String s, int i)
        {
            super(s, i);
        }
    }

    protected static final class ExtensionType extends Enum
    {

        public static ExtensionType[] values()
        {
            return (ExtensionType[])$VALUES.clone();
        }

        public static ExtensionType valueOf(String name)
        {
            return (ExtensionType)Enum.valueOf(com/google/protobuf/Extension$ExtensionType, name);
        }

        public static final ExtensionType IMMUTABLE;
        public static final ExtensionType MUTABLE;
        public static final ExtensionType PROTO1;
        private static final ExtensionType $VALUES[];

        static 
        {
            IMMUTABLE = new ExtensionType("IMMUTABLE", 0);
            MUTABLE = new ExtensionType("MUTABLE", 1);
            PROTO1 = new ExtensionType("PROTO1", 2);
            $VALUES = (new ExtensionType[] {
                IMMUTABLE, MUTABLE, PROTO1
            });
        }

        private ExtensionType(String s, int i)
        {
            super(s, i);
        }
    }


    public Extension()
    {
    }

    public abstract Message getMessageDefaultInstance();

    public abstract Descriptors.FieldDescriptor getDescriptor();

    final boolean isLite()
    {
        return false;
    }

    protected abstract ExtensionType getExtensionType();

    public MessageType getMessageType()
    {
        return MessageType.PROTO2;
    }

    protected abstract Object fromReflectionType(Object obj);

    protected abstract Object singularFromReflectionType(Object obj);

    protected abstract Object toReflectionType(Object obj);

    protected abstract Object singularToReflectionType(Object obj);

    public volatile MessageLite getMessageDefaultInstance()
    {
        return getMessageDefaultInstance();
    }
}
