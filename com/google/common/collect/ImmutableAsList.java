// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableAsList.java

package com.google.common.collect;

import java.io.*;

// Referenced classes of package com.google.common.collect:
//            ImmutableList, ImmutableCollection

abstract class ImmutableAsList extends ImmutableList
{
    static class SerializedForm
        implements Serializable
    {

        Object readResolve()
        {
            return collection.asList();
        }

        final ImmutableCollection collection;
        private static final long serialVersionUID = 0L;

        SerializedForm(ImmutableCollection collection)
        {
            this.collection = collection;
        }
    }


    ImmutableAsList()
    {
    }

    abstract ImmutableCollection delegateCollection();

    public boolean contains(Object target)
    {
        return delegateCollection().contains(target);
    }

    public int size()
    {
        return delegateCollection().size();
    }

    public boolean isEmpty()
    {
        return delegateCollection().isEmpty();
    }

    boolean isPartialView()
    {
        return delegateCollection().isPartialView();
    }

    private void readObject(ObjectInputStream stream)
        throws InvalidObjectException
    {
        throw new InvalidObjectException("Use SerializedForm");
    }

    Object writeReplace()
    {
        return new SerializedForm(delegateCollection());
    }
}
