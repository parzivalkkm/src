// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeListPool.java

package org.jf.dexlib2.writer.pool;

import com.google.common.collect.ImmutableList;
import java.util.*;
import org.jf.dexlib2.writer.DexWriter;
import org.jf.dexlib2.writer.TypeListSection;

// Referenced classes of package org.jf.dexlib2.writer.pool:
//            BaseNullableOffsetPool, TypePool, DexPool

public class TypeListPool extends BaseNullableOffsetPool
    implements TypeListSection
{
    public static class Key
        implements Comparable
    {

        public int hashCode()
        {
            int hashCode = 1;
            for(Iterator iterator = types.iterator(); iterator.hasNext();)
            {
                CharSequence type = (CharSequence)iterator.next();
                hashCode = hashCode * 31 + type.toString().hashCode();
            }

            return hashCode;
        }

        public boolean equals(Object o)
        {
            if(o instanceof Key)
            {
                Key other = (Key)o;
                if(types.size() != other.types.size())
                    return false;
                Iterator otherTypes = other.types.iterator();
                for(Iterator iterator = types.iterator(); iterator.hasNext();)
                {
                    CharSequence type = (CharSequence)iterator.next();
                    if(!type.toString().equals(((CharSequence)otherTypes.next()).toString()))
                        return false;
                }

                return true;
            } else
            {
                return false;
            }
        }

        public String toString()
        {
            StringBuilder sb = new StringBuilder();
            CharSequence type;
            for(Iterator iterator = types.iterator(); iterator.hasNext(); sb.append(type.toString()))
                type = (CharSequence)iterator.next();

            return sb.toString();
        }

        public int compareTo(Key o)
        {
            Iterator other = o.types.iterator();
            for(Iterator iterator = types.iterator(); iterator.hasNext();)
            {
                CharSequence type = (CharSequence)iterator.next();
                if(!other.hasNext())
                    return 1;
                int comparison = type.toString().compareTo(((CharSequence)other.next()).toString());
                if(comparison != 0)
                    return comparison;
            }

            return !other.hasNext() ? 0 : -1;
        }

        public volatile int compareTo(Object obj)
        {
            return compareTo((Key)obj);
        }

        Collection types;

        public Key(Collection types)
        {
            this.types = types;
        }
    }


    public TypeListPool(DexPool dexPool)
    {
        super(dexPool);
    }

    public void intern(Collection types)
    {
        if(types.size() > 0)
        {
            Key key = new Key(types);
            Integer prev = (Integer)internedItems.put(key, Integer.valueOf(0));
            if(prev == null)
            {
                CharSequence type;
                for(Iterator iterator = types.iterator(); iterator.hasNext(); ((TypePool)dexPool.typeSection).intern(type))
                    type = (CharSequence)iterator.next();

            }
        }
    }

    public Collection getTypes(Key typesKey)
    {
        if(typesKey == null)
            return ImmutableList.of();
        else
            return typesKey.types;
    }

    public int getNullableItemOffset(Key key)
    {
        if(key == null || key.types.size() == 0)
            return 0;
        else
            return super.getNullableItemOffset(key);
    }

    public volatile int getNullableItemOffset(Object obj)
    {
        return getNullableItemOffset((Key)obj);
    }

    public volatile Collection getTypes(Object obj)
    {
        return getTypes((Key)obj);
    }
}
