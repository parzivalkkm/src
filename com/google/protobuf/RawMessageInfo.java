// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RawMessageInfo.java

package com.google.protobuf;


// Referenced classes of package com.google.protobuf:
//            MessageInfo, MessageLite, ProtoSyntax

final class RawMessageInfo
    implements MessageInfo
{

    RawMessageInfo(MessageLite defaultInstance, String info, Object objects[])
    {
        this.defaultInstance = defaultInstance;
        this.info = info;
        this.objects = objects;
        int position = 0;
        int value = info.charAt(position++);
        if(value < 55296)
        {
            flags = value;
        } else
        {
            int result = value & 0x1fff;
            int shift;
            for(shift = 13; (value = info.charAt(position++)) >= '\uD800'; shift += 13)
                result |= (value & 0x1fff) << shift;

            flags = result | value << shift;
        }
    }

    String getStringInfo()
    {
        return info;
    }

    Object[] getObjects()
    {
        return objects;
    }

    public MessageLite getDefaultInstance()
    {
        return defaultInstance;
    }

    public ProtoSyntax getSyntax()
    {
        return (flags & 1) != 1 ? ProtoSyntax.PROTO3 : ProtoSyntax.PROTO2;
    }

    public boolean isMessageSetWireFormat()
    {
        return (flags & 2) == 2;
    }

    private final MessageLite defaultInstance;
    private final String info;
    private final Object objects[];
    private final int flags;
}
