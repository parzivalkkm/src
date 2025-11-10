// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EnumNameSerializer.java

package com.esotericsoftware.kryo.serializers;

import com.esotericsoftware.kryo.Kryo;
import com.esotericsoftware.kryo.KryoException;
import com.esotericsoftware.kryo.io.Input;
import com.esotericsoftware.kryo.io.Output;

// Referenced classes of package com.esotericsoftware.kryo.serializers:
//            ImmutableSerializer

public class EnumNameSerializer extends ImmutableSerializer
{

    public EnumNameSerializer(Class enumType)
    {
        this.enumType = enumType;
    }

    public void write(Kryo kryo, Output output, Enum object)
    {
        output.writeString(object.name());
    }

    public Enum read(Kryo kryo, Input input, Class type)
    {
        String name = input.readString();
        try
        {
            return Enum.valueOf(enumType, name);
        }
        catch(IllegalArgumentException ex)
        {
            throw new KryoException((new StringBuilder()).append("Enum value not found with name: ").append(name).toString(), ex);
        }
    }

    public volatile Object read(Kryo kryo, Input input, Class class1)
    {
        return read(kryo, input, class1);
    }

    public volatile void write(Kryo kryo, Output output, Object obj)
    {
        write(kryo, output, (Enum)obj);
    }

    private final Class enumType;
}
