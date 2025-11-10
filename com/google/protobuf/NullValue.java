// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NullValue.java

package com.google.protobuf;

import java.util.List;

// Referenced classes of package com.google.protobuf:
//            ProtocolMessageEnum, Descriptors, StructProto, Internal

public final class NullValue extends Enum
    implements ProtocolMessageEnum
{

    public static NullValue[] values()
    {
        return (NullValue[])$VALUES.clone();
    }

    public static NullValue valueOf(String name)
    {
        return (NullValue)Enum.valueOf(com/google/protobuf/NullValue, name);
    }

    public final int getNumber()
    {
        if(this == UNRECOGNIZED)
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        else
            return value;
    }

    /**
     * @deprecated Method valueOf is deprecated
     */

    public static NullValue valueOf(int value)
    {
        return forNumber(value);
    }

    public static NullValue forNumber(int value)
    {
        switch(value)
        {
        case 0: // '\0'
            return NULL_VALUE;
        }
        return null;
    }

    public static Internal.EnumLiteMap internalGetValueMap()
    {
        return internalValueMap;
    }

    public final Descriptors.EnumValueDescriptor getValueDescriptor()
    {
        if(this == UNRECOGNIZED)
            throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
        else
            return (Descriptors.EnumValueDescriptor)getDescriptor().getValues().get(ordinal());
    }

    public final Descriptors.EnumDescriptor getDescriptorForType()
    {
        return getDescriptor();
    }

    public static final Descriptors.EnumDescriptor getDescriptor()
    {
        return (Descriptors.EnumDescriptor)StructProto.getDescriptor().getEnumTypes().get(0);
    }

    public static NullValue valueOf(Descriptors.EnumValueDescriptor desc)
    {
        if(desc.getType() != getDescriptor())
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        if(desc.getIndex() == -1)
            return UNRECOGNIZED;
        else
            return VALUES[desc.getIndex()];
    }

    private NullValue(String s, int i, int value)
    {
        super(s, i);
        this.value = value;
    }

    public static final NullValue NULL_VALUE;
    public static final NullValue UNRECOGNIZED;
    public static final int NULL_VALUE_VALUE = 0;
    private static final Internal.EnumLiteMap internalValueMap = new Internal.EnumLiteMap() {

        public NullValue findValueByNumber(int number)
        {
            return NullValue.forNumber(number);
        }

        public volatile Internal.EnumLite findValueByNumber(int i)
        {
            return findValueByNumber(i);
        }

    }
;
    private static final NullValue VALUES[] = values();
    private final int value;
    private static final NullValue $VALUES[];

    static 
    {
        NULL_VALUE = new NullValue("NULL_VALUE", 0, 0);
        UNRECOGNIZED = new NullValue("UNRECOGNIZED", 1, -1);
        $VALUES = (new NullValue[] {
            NULL_VALUE, UNRECOGNIZED
        });
    }
}
