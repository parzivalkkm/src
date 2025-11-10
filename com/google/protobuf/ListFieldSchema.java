// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ListFieldSchema.java

package com.google.protobuf;

import java.util.*;

// Referenced classes of package com.google.protobuf:
//            AbstractProtobufList, UnsafeUtil, Internal, LazyStringList, 
//            PrimitiveNonBoxingCollection, LazyStringArrayList, UnmodifiableLazyStringList

abstract class ListFieldSchema
{
    private static final class ListFieldSchemaLite extends ListFieldSchema
    {

        List mutableListAt(Object message, long offset)
        {
            Internal.ProtobufList list = getProtobufList(message, offset);
            if(!list.isModifiable())
            {
                int size = list.size();
                list = list.mutableCopyWithCapacity(size != 0 ? size * 2 : 10);
                UnsafeUtil.putObject(message, offset, list);
            }
            return list;
        }

        void makeImmutableListAt(Object message, long offset)
        {
            Internal.ProtobufList list = getProtobufList(message, offset);
            list.makeImmutable();
        }

        void mergeListsAt(Object msg, Object otherMsg, long offset)
        {
            Internal.ProtobufList mine = getProtobufList(msg, offset);
            Internal.ProtobufList other = getProtobufList(otherMsg, offset);
            int size = mine.size();
            int otherSize = other.size();
            if(size > 0 && otherSize > 0)
            {
                if(!mine.isModifiable())
                    mine = mine.mutableCopyWithCapacity(size + otherSize);
                mine.addAll(other);
            }
            Internal.ProtobufList merged = size <= 0 ? other : mine;
            UnsafeUtil.putObject(msg, offset, merged);
        }

        static Internal.ProtobufList getProtobufList(Object message, long offset)
        {
            return (Internal.ProtobufList)UnsafeUtil.getObject(message, offset);
        }

        private ListFieldSchemaLite()
        {
        }

    }

    private static final class ListFieldSchemaFull extends ListFieldSchema
    {

        List mutableListAt(Object message, long offset)
        {
            return mutableListAt(message, offset, 10);
        }

        void makeImmutableListAt(Object message, long offset)
        {
            List list = (List)UnsafeUtil.getObject(message, offset);
            Object immutable = null;
            if(list instanceof LazyStringList)
            {
                immutable = ((LazyStringList)list).getUnmodifiableView();
            } else
            {
                if(UNMODIFIABLE_LIST_CLASS.isAssignableFrom(list.getClass()))
                    return;
                if((list instanceof PrimitiveNonBoxingCollection) && (list instanceof Internal.ProtobufList))
                {
                    if(((Internal.ProtobufList)list).isModifiable())
                        ((Internal.ProtobufList)list).makeImmutable();
                    return;
                }
                immutable = Collections.unmodifiableList(list);
            }
            UnsafeUtil.putObject(message, offset, immutable);
        }

        private static List mutableListAt(Object message, long offset, int additionalCapacity)
        {
            List list = getList(message, offset);
            if(list.isEmpty())
            {
                if(list instanceof LazyStringList)
                    list = new LazyStringArrayList(additionalCapacity);
                else
                if((list instanceof PrimitiveNonBoxingCollection) && (list instanceof Internal.ProtobufList))
                    list = ((Internal.ProtobufList)list).mutableCopyWithCapacity(additionalCapacity);
                else
                    list = new ArrayList(additionalCapacity);
                UnsafeUtil.putObject(message, offset, list);
            } else
            if(UNMODIFIABLE_LIST_CLASS.isAssignableFrom(list.getClass()))
            {
                ArrayList newList = new ArrayList(list.size() + additionalCapacity);
                newList.addAll(list);
                list = newList;
                UnsafeUtil.putObject(message, offset, list);
            } else
            if(list instanceof UnmodifiableLazyStringList)
            {
                LazyStringArrayList newList = new LazyStringArrayList(list.size() + additionalCapacity);
                newList.addAll((UnmodifiableLazyStringList)list);
                list = newList;
                UnsafeUtil.putObject(message, offset, list);
            } else
            if((list instanceof PrimitiveNonBoxingCollection) && (list instanceof Internal.ProtobufList) && !((Internal.ProtobufList)list).isModifiable())
            {
                list = ((Internal.ProtobufList)list).mutableCopyWithCapacity(list.size() + additionalCapacity);
                UnsafeUtil.putObject(message, offset, list);
            }
            return list;
        }

        void mergeListsAt(Object msg, Object otherMsg, long offset)
        {
            List other = getList(otherMsg, offset);
            List mine = mutableListAt(msg, offset, other.size());
            int size = mine.size();
            int otherSize = other.size();
            if(size > 0 && otherSize > 0)
                mine.addAll(other);
            List merged = size <= 0 ? other : mine;
            UnsafeUtil.putObject(msg, offset, merged);
        }

        static List getList(Object message, long offset)
        {
            return (List)UnsafeUtil.getObject(message, offset);
        }

        private static final Class UNMODIFIABLE_LIST_CLASS = Collections.unmodifiableList(Collections.emptyList()).getClass();


        private ListFieldSchemaFull()
        {
        }

    }


    private ListFieldSchema()
    {
    }

    abstract List mutableListAt(Object obj, long l);

    abstract void makeImmutableListAt(Object obj, long l);

    abstract void mergeListsAt(Object obj, Object obj1, long l);

    static ListFieldSchema full()
    {
        return FULL_INSTANCE;
    }

    static ListFieldSchema lite()
    {
        return LITE_INSTANCE;
    }


    private static final ListFieldSchema FULL_INSTANCE = new ListFieldSchemaFull();
    private static final ListFieldSchema LITE_INSTANCE = new ListFieldSchemaLite();

}
