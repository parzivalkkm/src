// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableCollectionsSerializers.java

package com.esotericsoftware.kryo.serializers;

import com.esotericsoftware.kryo.Kryo;
import com.esotericsoftware.kryo.io.Input;
import com.esotericsoftware.kryo.util.Util;
import java.util.*;

// Referenced classes of package com.esotericsoftware.kryo.serializers:
//            CollectionSerializer, MapSerializer

public final class ImmutableCollectionsSerializers
{
    static class JdkImmutableSetSerializer extends CollectionSerializer
    {

        protected Set create(Kryo kryo, Input input, Class type, int size)
        {
            return new HashSet();
        }

        protected Set createCopy(Kryo kryo, Set original)
        {
            return new HashSet();
        }

        public Set read(Kryo kryo, Input input, Class type)
        {
            Set set = (Set)super.read(kryo, input, type);
            if(set == null)
                return null;
            else
                return Set.of(set.toArray());
        }

        public Set copy(Kryo kryo, Set original)
        {
            Set copy = (Set)super.copy(kryo, original);
            return Set.copyOf(copy);
        }

        static void addDefaultSerializers(Kryo kryo)
        {
            JdkImmutableSetSerializer serializer = new JdkImmutableSetSerializer();
            kryo.addDefaultSerializer(Set.of().getClass(), serializer);
            kryo.addDefaultSerializer(Set.of(Integer.valueOf(1)).getClass(), serializer);
            kryo.addDefaultSerializer(Set.of(Integer.valueOf(1), Integer.valueOf(2), Integer.valueOf(3), Integer.valueOf(4)).getClass(), serializer);
        }

        public volatile Collection copy(Kryo kryo, Collection collection)
        {
            return copy(kryo, (Set)collection);
        }

        protected volatile Collection createCopy(Kryo kryo, Collection collection)
        {
            return createCopy(kryo, (Set)collection);
        }

        public volatile Collection read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        protected volatile Collection create(Kryo kryo, Input input, Class class1, int i)
        {
            return create(kryo, input, class1, i);
        }

        public volatile Object copy(Kryo kryo, Object obj)
        {
            return copy(kryo, (Set)obj);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        private JdkImmutableSetSerializer()
        {
            setElementsCanBeNull(false);
        }
    }

    static class JdkImmutableMapSerializer extends MapSerializer
    {

        protected Map create(Kryo kryo, Input input, Class type, int size)
        {
            return new HashMap();
        }

        protected Map createCopy(Kryo kryo, Map original)
        {
            return new HashMap();
        }

        public Map read(Kryo kryo, Input input, Class type)
        {
            Map map = super.read(kryo, input, type);
            if(map == null)
                return null;
            else
                return Map.copyOf(map);
        }

        public Map copy(Kryo kryo, Map original)
        {
            Map copy = super.copy(kryo, original);
            return Map.copyOf(copy);
        }

        static void addDefaultSerializers(Kryo kryo)
        {
            JdkImmutableMapSerializer serializer = new JdkImmutableMapSerializer();
            kryo.addDefaultSerializer(Map.of().getClass(), serializer);
            kryo.addDefaultSerializer(Map.of(Integer.valueOf(1), Integer.valueOf(2)).getClass(), serializer);
            kryo.addDefaultSerializer(Map.of(Integer.valueOf(1), Integer.valueOf(2), Integer.valueOf(3), Integer.valueOf(4)).getClass(), serializer);
        }

        public volatile Object copy(Kryo kryo, Object obj)
        {
            return copy(kryo, (Map)obj);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        private JdkImmutableMapSerializer()
        {
            setKeysCanBeNull(false);
            setValuesCanBeNull(false);
        }
    }

    static class JdkImmutableListSerializer extends CollectionSerializer
    {

        protected List create(Kryo kryo, Input input, Class type, int size)
        {
            return new ArrayList(size);
        }

        protected List createCopy(Kryo kryo, List original)
        {
            return new ArrayList(original.size());
        }

        public List read(Kryo kryo, Input input, Class type)
        {
            List list = (List)super.read(kryo, input, type);
            if(list == null)
                return null;
            else
                return List.of(list.toArray());
        }

        public List copy(Kryo kryo, List original)
        {
            List copy = (List)super.copy(kryo, original);
            return List.copyOf(copy);
        }

        static void addDefaultSerializers(Kryo kryo)
        {
            JdkImmutableListSerializer serializer = new JdkImmutableListSerializer();
            kryo.addDefaultSerializer(List.of().getClass(), serializer);
            kryo.addDefaultSerializer(List.of(Integer.valueOf(1)).getClass(), serializer);
            kryo.addDefaultSerializer(List.of(Integer.valueOf(1), Integer.valueOf(2), Integer.valueOf(3), Integer.valueOf(4)).getClass(), serializer);
            kryo.addDefaultSerializer(List.of(Integer.valueOf(1), Integer.valueOf(2), Integer.valueOf(3), Integer.valueOf(4)).subList(0, 2).getClass(), serializer);
        }

        public volatile Collection copy(Kryo kryo, Collection collection)
        {
            return copy(kryo, (List)collection);
        }

        protected volatile Collection createCopy(Kryo kryo, Collection collection)
        {
            return createCopy(kryo, (List)collection);
        }

        public volatile Collection read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        protected volatile Collection create(Kryo kryo, Input input, Class class1, int i)
        {
            return create(kryo, input, class1, i);
        }

        public volatile Object copy(Kryo kryo, Object obj)
        {
            return copy(kryo, (List)obj);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        private JdkImmutableListSerializer()
        {
            setElementsCanBeNull(false);
        }
    }


    public ImmutableCollectionsSerializers()
    {
    }

    public static void addDefaultSerializers(Kryo kryo)
    {
        if(Util.isClassAvailable("java.util.ImmutableCollections"))
        {
            JdkImmutableListSerializer.addDefaultSerializers(kryo);
            JdkImmutableMapSerializer.addDefaultSerializers(kryo);
            JdkImmutableSetSerializer.addDefaultSerializers(kryo);
        }
    }
}
