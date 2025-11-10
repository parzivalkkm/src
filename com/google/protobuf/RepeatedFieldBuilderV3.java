// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RepeatedFieldBuilderV3.java

package com.google.protobuf;

import java.util.*;

// Referenced classes of package com.google.protobuf:
//            AbstractMessage, SingleFieldBuilderV3, MessageOrBuilder, Message, 
//            Internal

public class RepeatedFieldBuilderV3
    implements AbstractMessage.BuilderParent
{
    private static class MessageOrBuilderExternalList extends AbstractList
        implements List, RandomAccess
    {

        public int size()
        {
            return builder.getCount();
        }

        public MessageOrBuilder get(int index)
        {
            return builder.getMessageOrBuilder(index);
        }

        void incrementModCount()
        {
            modCount++;
        }

        public volatile Object get(int i)
        {
            return get(i);
        }

        RepeatedFieldBuilderV3 builder;

        MessageOrBuilderExternalList(RepeatedFieldBuilderV3 builder)
        {
            this.builder = builder;
        }
    }

    private static class BuilderExternalList extends AbstractList
        implements List, RandomAccess
    {

        public int size()
        {
            return builder.getCount();
        }

        public AbstractMessage.Builder get(int index)
        {
            return builder.getBuilder(index);
        }

        void incrementModCount()
        {
            modCount++;
        }

        public volatile Object get(int i)
        {
            return get(i);
        }

        RepeatedFieldBuilderV3 builder;

        BuilderExternalList(RepeatedFieldBuilderV3 builder)
        {
            this.builder = builder;
        }
    }

    private static class MessageExternalList extends AbstractList
        implements List, RandomAccess
    {

        public int size()
        {
            return builder.getCount();
        }

        public AbstractMessage get(int index)
        {
            return builder.getMessage(index);
        }

        void incrementModCount()
        {
            modCount++;
        }

        public volatile Object get(int i)
        {
            return get(i);
        }

        RepeatedFieldBuilderV3 builder;

        MessageExternalList(RepeatedFieldBuilderV3 builder)
        {
            this.builder = builder;
        }
    }


    public RepeatedFieldBuilderV3(List messages, boolean isMessagesListMutable, AbstractMessage.BuilderParent parent, boolean isClean)
    {
        this.messages = messages;
        this.isMessagesListMutable = isMessagesListMutable;
        this.parent = parent;
        this.isClean = isClean;
    }

    public void dispose()
    {
        parent = null;
    }

    private void ensureMutableMessageList()
    {
        if(!isMessagesListMutable)
        {
            messages = new ArrayList(messages);
            isMessagesListMutable = true;
        }
    }

    private void ensureBuilders()
    {
        if(builders == null)
        {
            builders = new ArrayList(messages.size());
            for(int i = 0; i < messages.size(); i++)
                builders.add(null);

        }
    }

    public int getCount()
    {
        return messages.size();
    }

    public boolean isEmpty()
    {
        return messages.isEmpty();
    }

    public AbstractMessage getMessage(int index)
    {
        return getMessage(index, false);
    }

    private AbstractMessage getMessage(int index, boolean forBuild)
    {
        if(builders == null)
            return (AbstractMessage)messages.get(index);
        SingleFieldBuilderV3 builder = (SingleFieldBuilderV3)builders.get(index);
        if(builder == null)
            return (AbstractMessage)messages.get(index);
        else
            return forBuild ? builder.build() : builder.getMessage();
    }

    public AbstractMessage.Builder getBuilder(int index)
    {
        ensureBuilders();
        SingleFieldBuilderV3 builder = (SingleFieldBuilderV3)builders.get(index);
        if(builder == null)
        {
            AbstractMessage message = (AbstractMessage)messages.get(index);
            builder = new SingleFieldBuilderV3(message, this, isClean);
            builders.set(index, builder);
        }
        return builder.getBuilder();
    }

    public MessageOrBuilder getMessageOrBuilder(int index)
    {
        if(builders == null)
            return (MessageOrBuilder)messages.get(index);
        SingleFieldBuilderV3 builder = (SingleFieldBuilderV3)builders.get(index);
        if(builder == null)
            return (MessageOrBuilder)messages.get(index);
        else
            return builder.getMessageOrBuilder();
    }

    public RepeatedFieldBuilderV3 setMessage(int index, AbstractMessage message)
    {
        Internal.checkNotNull(message);
        ensureMutableMessageList();
        messages.set(index, message);
        if(builders != null)
        {
            SingleFieldBuilderV3 entry = (SingleFieldBuilderV3)builders.set(index, null);
            if(entry != null)
                entry.dispose();
        }
        onChanged();
        incrementModCounts();
        return this;
    }

    public RepeatedFieldBuilderV3 addMessage(AbstractMessage message)
    {
        Internal.checkNotNull(message);
        ensureMutableMessageList();
        messages.add(message);
        if(builders != null)
            builders.add(null);
        onChanged();
        incrementModCounts();
        return this;
    }

    public RepeatedFieldBuilderV3 addMessage(int index, AbstractMessage message)
    {
        Internal.checkNotNull(message);
        ensureMutableMessageList();
        messages.add(index, message);
        if(builders != null)
            builders.add(index, null);
        onChanged();
        incrementModCounts();
        return this;
    }

    public RepeatedFieldBuilderV3 addAllMessages(Iterable values)
    {
        AbstractMessage value;
        for(Iterator iterator = values.iterator(); iterator.hasNext(); Internal.checkNotNull(value))
            value = (AbstractMessage)iterator.next();

        int size = -1;
        if(values instanceof Collection)
        {
            Collection collection = (Collection)values;
            if(collection.isEmpty())
                return this;
            size = collection.size();
        }
        ensureMutableMessageList();
        if(size >= 0 && (messages instanceof ArrayList))
            ((ArrayList)messages).ensureCapacity(messages.size() + size);
        AbstractMessage value;
        for(Iterator iterator1 = values.iterator(); iterator1.hasNext(); addMessage(value))
            value = (AbstractMessage)iterator1.next();

        onChanged();
        incrementModCounts();
        return this;
    }

    public AbstractMessage.Builder addBuilder(AbstractMessage message)
    {
        ensureMutableMessageList();
        ensureBuilders();
        SingleFieldBuilderV3 builder = new SingleFieldBuilderV3(message, this, isClean);
        messages.add(null);
        builders.add(builder);
        onChanged();
        incrementModCounts();
        return builder.getBuilder();
    }

    public AbstractMessage.Builder addBuilder(int index, AbstractMessage message)
    {
        ensureMutableMessageList();
        ensureBuilders();
        SingleFieldBuilderV3 builder = new SingleFieldBuilderV3(message, this, isClean);
        messages.add(index, null);
        builders.add(index, builder);
        onChanged();
        incrementModCounts();
        return builder.getBuilder();
    }

    public void remove(int index)
    {
        ensureMutableMessageList();
        messages.remove(index);
        if(builders != null)
        {
            SingleFieldBuilderV3 entry = (SingleFieldBuilderV3)builders.remove(index);
            if(entry != null)
                entry.dispose();
        }
        onChanged();
        incrementModCounts();
    }

    public void clear()
    {
        messages = Collections.emptyList();
        isMessagesListMutable = false;
        if(builders != null)
        {
            Iterator iterator = builders.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                SingleFieldBuilderV3 entry = (SingleFieldBuilderV3)iterator.next();
                if(entry != null)
                    entry.dispose();
            } while(true);
            builders = null;
        }
        onChanged();
        incrementModCounts();
    }

    public List build()
    {
        isClean = true;
        if(!isMessagesListMutable && builders == null)
            return messages;
        boolean allMessagesInSync = true;
        if(!isMessagesListMutable)
        {
            int i = 0;
            do
            {
                if(i >= messages.size())
                    break;
                Message message = (Message)messages.get(i);
                SingleFieldBuilderV3 builder = (SingleFieldBuilderV3)builders.get(i);
                if(builder != null && builder.build() != message)
                {
                    allMessagesInSync = false;
                    break;
                }
                i++;
            } while(true);
            if(allMessagesInSync)
                return messages;
        }
        ensureMutableMessageList();
        for(int i = 0; i < messages.size(); i++)
            messages.set(i, getMessage(i, true));

        messages = Collections.unmodifiableList(messages);
        isMessagesListMutable = false;
        return messages;
    }

    public List getMessageList()
    {
        if(externalMessageList == null)
            externalMessageList = new MessageExternalList(this);
        return externalMessageList;
    }

    public List getBuilderList()
    {
        if(externalBuilderList == null)
            externalBuilderList = new BuilderExternalList(this);
        return externalBuilderList;
    }

    public List getMessageOrBuilderList()
    {
        if(externalMessageOrBuilderList == null)
            externalMessageOrBuilderList = new MessageOrBuilderExternalList(this);
        return externalMessageOrBuilderList;
    }

    private void onChanged()
    {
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

    private void incrementModCounts()
    {
        if(externalMessageList != null)
            externalMessageList.incrementModCount();
        if(externalBuilderList != null)
            externalBuilderList.incrementModCount();
        if(externalMessageOrBuilderList != null)
            externalMessageOrBuilderList.incrementModCount();
    }

    private AbstractMessage.BuilderParent parent;
    private List messages;
    private boolean isMessagesListMutable;
    private List builders;
    private boolean isClean;
    private MessageExternalList externalMessageList;
    private BuilderExternalList externalBuilderList;
    private MessageOrBuilderExternalList externalMessageOrBuilderList;
}
