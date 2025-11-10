// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MutableTypeToInstanceMap.java

package com.google.common.reflect;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.*;
import java.util.*;

// Referenced classes of package com.google.common.reflect:
//            TypeToken, TypeToInstanceMap

public final class MutableTypeToInstanceMap extends ForwardingMap
    implements TypeToInstanceMap
{
    private static final class UnmodifiableEntry extends ForwardingMapEntry
    {

        static Set transformEntries(Set entries)
        {
            return new ForwardingSet(entries) {

                protected Set _mthdelegate()
                {
                    return entries;
                }

                public Iterator iterator()
                {
                    return UnmodifiableEntry.transformEntries(iterator());
                }

                public Object[] toArray()
                {
                    return standardToArray();
                }

                public Object[] toArray(Object array[])
                {
                    return standardToArray(array);
                }

                protected volatile Collection _mthdelegate()
                {
                    return _mthdelegate();
                }

                protected volatile Object _mthdelegate()
                {
                    return _mthdelegate();
                }

                final Set val$entries;

                
                {
                    entries = set;
                    super();
                }
            }
;
        }

        private static Iterator transformEntries(Iterator entries)
        {
            return Iterators.transform(entries, new Function() {

                public java.util.Map.Entry apply(java.util.Map.Entry entry)
                {
                    return new UnmodifiableEntry(entry);
                }

                public volatile Object apply(Object obj)
                {
                    return apply((java.util.Map.Entry)obj);
                }

            }
);
        }

        protected java.util.Map.Entry _mthdelegate()
        {
            return _flddelegate;
        }

        public Object setValue(Object value)
        {
            throw new UnsupportedOperationException();
        }

        protected volatile Object _mthdelegate()
        {
            return _mthdelegate();
        }

        private final java.util.Map.Entry _flddelegate;


        private UnmodifiableEntry(java.util.Map.Entry delegate)
        {
            _flddelegate = (java.util.Map.Entry)Preconditions.checkNotNull(delegate);
        }

    }


    public MutableTypeToInstanceMap()
    {
    }

    public Object getInstance(Class type)
    {
        return trustedGet(TypeToken.of(type));
    }

    public Object getInstance(TypeToken type)
    {
        return trustedGet(type.rejectTypeVariables());
    }

    public Object putInstance(Class type, Object value)
    {
        return trustedPut(TypeToken.of(type), value);
    }

    public Object putInstance(TypeToken type, Object value)
    {
        return trustedPut(type.rejectTypeVariables(), value);
    }

    /**
     * @deprecated Method put is deprecated
     */

    public Object put(TypeToken key, Object value)
    {
        throw new UnsupportedOperationException("Please use putInstance() instead.");
    }

    /**
     * @deprecated Method putAll is deprecated
     */

    public void putAll(Map map)
    {
        throw new UnsupportedOperationException("Please use putInstance() instead.");
    }

    public Set entrySet()
    {
        return UnmodifiableEntry.transformEntries(super.entrySet());
    }

    protected Map _mthdelegate()
    {
        return backingMap;
    }

    private Object trustedPut(TypeToken type, Object value)
    {
        return backingMap.put(type, value);
    }

    private Object trustedGet(TypeToken type)
    {
        return backingMap.get(type);
    }

    public volatile Object put(Object obj, Object obj1)
    {
        return put((TypeToken)obj, obj1);
    }

    protected volatile Object _mthdelegate()
    {
        return _mthdelegate();
    }

    private final Map backingMap = Maps.newHashMap();
}
