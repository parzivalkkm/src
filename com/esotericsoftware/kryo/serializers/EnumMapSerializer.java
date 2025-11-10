// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EnumMapSerializer.java

package com.esotericsoftware.kryo.serializers;

import com.esotericsoftware.kryo.Kryo;
import com.esotericsoftware.kryo.io.Input;
import java.util.EnumMap;
import java.util.Map;

// Referenced classes of package com.esotericsoftware.kryo.serializers:
//            MapSerializer

public class EnumMapSerializer extends MapSerializer
{

    public EnumMapSerializer(Class enumType)
    {
        this.enumType = enumType;
    }

    protected EnumMap create(Kryo kryo, Input input, Class type, int size)
    {
        return new EnumMap(enumType);
    }

    protected EnumMap createCopy(Kryo kryo, EnumMap original)
    {
        return new EnumMap(original);
    }

    protected volatile Map createCopy(Kryo kryo, Map map)
    {
        return createCopy(kryo, (EnumMap)map);
    }

    protected volatile Map create(Kryo kryo, Input input, Class class1, int i)
    {
        return create(kryo, input, class1, i);
    }

    private final Class enumType;
}
