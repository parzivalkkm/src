// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GeneratedMessageInfoFactory.java

package com.google.protobuf;


// Referenced classes of package com.google.protobuf:
//            GeneratedMessageLite, MessageInfo, MessageInfoFactory

class GeneratedMessageInfoFactory
    implements MessageInfoFactory
{

    private GeneratedMessageInfoFactory()
    {
    }

    public static GeneratedMessageInfoFactory getInstance()
    {
        return instance;
    }

    public boolean isSupported(Class messageType)
    {
        return com/google/protobuf/GeneratedMessageLite.isAssignableFrom(messageType);
    }

    public MessageInfo messageInfoFor(Class messageType)
    {
        if(!com/google/protobuf/GeneratedMessageLite.isAssignableFrom(messageType))
            throw new IllegalArgumentException((new StringBuilder()).append("Unsupported message type: ").append(messageType.getName()).toString());
        try
        {
            return (MessageInfo)GeneratedMessageLite.getDefaultInstance(messageType.asSubclass(com/google/protobuf/GeneratedMessageLite)).buildMessageInfo();
        }
        catch(Exception e)
        {
            throw new RuntimeException((new StringBuilder()).append("Unable to get message info for ").append(messageType.getName()).toString(), e);
        }
    }

    private static final GeneratedMessageInfoFactory instance = new GeneratedMessageInfoFactory();

}
