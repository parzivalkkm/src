// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableTypeToInstanceMap.java

package com.google.common.reflect;

import com.google.common.collect.ForwardingMap;
import com.google.common.collect.ImmutableMap;
import java.util.Map;

// Referenced classes of package com.google.common.reflect:
//            TypeToken, TypeToInstanceMap

public final class ImmutableTypeToInstanceMap extends ForwardingMap
    implements TypeToInstanceMap
{
    public static final class Builder
    {

        public Builder put(Class key, Object value)
        {
            mapBuilder.put(TypeToken.of(key), value);
            return this;
        }

        public Builder put(TypeToken key, Object value)
        {
            mapBuilder.put(key.rejectTypeVariables(), value);
            return this;
        }

        public ImmutableTypeToInstanceMap build()
        {
            return new ImmutableTypeToInstanceMap(mapBuilder.build());
        }

        private final com.google.common.collect.ImmutableMap.Builder mapBuilder;

        private Builder()
        {
            mapBuilder = ImmutableMap.builder();
        }

    }


    public static ImmutableTypeToInstanceMap of()
    {
        return new ImmutableTypeToInstanceMap(ImmutableMap.of());
    }

    public static Builder builder()
    {
        return new Builder();
    }

    private ImmutableTypeToInstanceMap(ImmutableMap delegate)
    {
        _flddelegate = delegate;
    }

    public Object getInstance(TypeToken type)
    {
        return trustedGet(type.rejectTypeVariables());
    }

    public Object getInstance(Class type)
    {
        return trustedGet(TypeToken.of(type));
    }

    /**
     * @deprecated Method putInstance is deprecated
     */

    public Object putInstance(TypeToken type, Object value)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method putInstance is deprecated
     */

    public Object putInstance(Class type, Object value)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method put is deprecated
     */

    public Object put(TypeToken key, Object value)
    {
        throw new UnsupportedOperationException();
    }

    /**
     * @deprecated Method putAll is deprecated
     */

    public void putAll(Map map)
    {
        throw new UnsupportedOperationException();
    }

    protected Map _mthdelegate()
    {
        return _flddelegate;
    }

    private Object trustedGet(TypeToken type)
    {
        return _flddelegate.get(type);
    }

    public volatile Object put(Object obj, Object obj1)
    {
        return put((TypeToken)obj, obj1);
    }

    protected volatile Object _mthdelegate()
    {
        return _mthdelegate();
    }


    private final ImmutableMap _flddelegate;
}
