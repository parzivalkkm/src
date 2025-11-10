// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SingleFieldBuilder.java

package com.google.protobuf;


// Referenced classes of package com.google.protobuf:
//            GeneratedMessage, Message, Internal, AbstractMessage, 
//            MessageOrBuilder

public class SingleFieldBuilder
    implements GeneratedMessage.BuilderParent
{

    public SingleFieldBuilder(GeneratedMessage message, GeneratedMessage.BuilderParent parent, boolean isClean)
    {
        this.message = (GeneratedMessage)Internal.checkNotNull(message);
        this.parent = parent;
        this.isClean = isClean;
    }

    public void dispose()
    {
        parent = null;
    }

    public GeneratedMessage getMessage()
    {
        if(message == null)
            message = (GeneratedMessage)builder.buildPartial();
        return message;
    }

    public GeneratedMessage build()
    {
        isClean = true;
        return getMessage();
    }

    public GeneratedMessage.Builder getBuilder()
    {
        if(builder == null)
        {
            builder = (GeneratedMessage.Builder)message.newBuilderForType(this);
            builder.mergeFrom(message);
            builder.markClean();
        }
        return builder;
    }

    public MessageOrBuilder getMessageOrBuilder()
    {
        if(builder != null)
            return builder;
        else
            return message;
    }

    public SingleFieldBuilder setMessage(GeneratedMessage message)
    {
        this.message = (GeneratedMessage)Internal.checkNotNull(message);
        if(builder != null)
        {
            builder.dispose();
            builder = null;
        }
        onChanged();
        return this;
    }

    public SingleFieldBuilder mergeFrom(GeneratedMessage value)
    {
        if(builder == null && message == message.getDefaultInstanceForType())
            message = value;
        else
            getBuilder().mergeFrom(value);
        onChanged();
        return this;
    }

    public SingleFieldBuilder clear()
    {
        message = (GeneratedMessage)(GeneratedMessage)(message == null ? builder.getDefaultInstanceForType() : message.getDefaultInstanceForType());
        if(builder != null)
        {
            builder.dispose();
            builder = null;
        }
        onChanged();
        return this;
    }

    private void onChanged()
    {
        if(builder != null)
            message = null;
        if(isClean && parent != null)
        {
            parent.markDirty();
            isClean = false;
        }
    }

    public void markDirty()
    {
        onChanged();
    }

    private GeneratedMessage.BuilderParent parent;
    private GeneratedMessage.Builder builder;
    private GeneratedMessage message;
    private boolean isClean;
}
