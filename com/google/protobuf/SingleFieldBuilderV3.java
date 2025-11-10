// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SingleFieldBuilderV3.java

package com.google.protobuf;


// Referenced classes of package com.google.protobuf:
//            AbstractMessage, Message, Internal, MessageOrBuilder

public class SingleFieldBuilderV3
    implements AbstractMessage.BuilderParent
{

    public SingleFieldBuilderV3(AbstractMessage message, AbstractMessage.BuilderParent parent, boolean isClean)
    {
        this.message = (AbstractMessage)Internal.checkNotNull(message);
        this.parent = parent;
        this.isClean = isClean;
    }

    public void dispose()
    {
        parent = null;
    }

    public AbstractMessage getMessage()
    {
        if(message == null)
            message = (AbstractMessage)builder.buildPartial();
        return message;
    }

    public AbstractMessage build()
    {
        isClean = true;
        return getMessage();
    }

    public AbstractMessage.Builder getBuilder()
    {
        if(builder == null)
        {
            builder = (AbstractMessage.Builder)message.newBuilderForType(this);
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

    public SingleFieldBuilderV3 setMessage(AbstractMessage message)
    {
        this.message = (AbstractMessage)Internal.checkNotNull(message);
        if(builder != null)
        {
            builder.dispose();
            builder = null;
        }
        onChanged();
        return this;
    }

    public SingleFieldBuilderV3 mergeFrom(AbstractMessage value)
    {
        if(builder == null && message == message.getDefaultInstanceForType())
            message = value;
        else
            getBuilder().mergeFrom(value);
        onChanged();
        return this;
    }

    public SingleFieldBuilderV3 clear()
    {
        message = (AbstractMessage)(AbstractMessage)(message == null ? builder.getDefaultInstanceForType() : message.getDefaultInstanceForType());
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

    private AbstractMessage.BuilderParent parent;
    private AbstractMessage.Builder builder;
    private AbstractMessage message;
    private boolean isClean;
}
