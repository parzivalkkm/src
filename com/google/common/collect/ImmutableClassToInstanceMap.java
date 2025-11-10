// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableClassToInstanceMap.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.primitives.Primitives;
import java.io.Serializable;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ForwardingMap, ClassToInstanceMap, ImmutableMap

public final class ImmutableClassToInstanceMap extends ForwardingMap
    implements ClassToInstanceMap, Serializable
{
    public static final class Builder
    {

        public Builder put(Class key, Object value)
        {
            mapBuilder.put(key, value);
            return this;
        }

        public Builder putAll(Map map)
        {
            Class type;
            Object value;
            for(Iterator iterator = map.entrySet().iterator(); iterator.hasNext(); mapBuilder.put(type, cast(type, value)))
            {
                java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
                type = (Class)entry.getKey();
                value = entry.getValue();
            }

            return this;
        }

        private static Object cast(Class type, Object value)
        {
            return Primitives.wrap(type).cast(value);
        }

        public ImmutableClassToInstanceMap build()
        {
            ImmutableMap map = mapBuilder.build();
            if(map.isEmpty())
                return ImmutableClassToInstanceMap.of();
            else
                return new ImmutableClassToInstanceMap(map);
        }

        private final ImmutableMap.Builder mapBuilder = ImmutableMap.builder();

        public Builder()
        {
        }
    }


    public static ImmutableClassToInstanceMap of()
    {
        return EMPTY;
    }

    public static ImmutableClassToInstanceMap of(Class type, Object value)
    {
        ImmutableMap map = ImmutableMap.of(type, value);
        return new ImmutableClassToInstanceMap(map);
    }

    public static Builder builder()
    {
        return new Builder();
    }

    public static ImmutableClassToInstanceMap copyOf(Map map)
    {
        if(map instanceof ImmutableClassToInstanceMap)
        {
            ImmutableClassToInstanceMap cast = (ImmutableClassToInstanceMap)map;
            return cast;
        } else
        {
            return (new Builder()).putAll(map).build();
        }
    }

    private ImmutableClassToInstanceMap(ImmutableMap delegate)
    {
        _flddelegate = delegate;
    }

    protected Map _mthdelegate()
    {
        return _flddelegate;
    }

    public Object getInstance(Class type)
    {
        return _flddelegate.get(Preconditions.checkNotNull(type));
    }

    /**
     * @deprecated Method putInstance is deprecated
     */

    public Object putInstance(Class type, Object value)
    {
        throw new UnsupportedOperationException();
    }

    Object readResolve()
    {
        return isEmpty() ? of() : this;
    }

    protected volatile Object _mthdelegate()
    {
        return _mthdelegate();
    }


    private static final ImmutableClassToInstanceMap EMPTY = new ImmutableClassToInstanceMap(ImmutableMap.of());
    private final ImmutableMap _flddelegate;

}
