// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Syntax.java

package com.google.protobuf;

import java.util.List;

// Referenced classes of package com.google.protobuf:
//            ProtocolMessageEnum, Descriptors, TypeProto, Internal

public final class Syntax extends Enum
    implements ProtocolMessageEnum
{

    public static Syntax[] values()
    {
        return (Syntax[])$VALUES.clone();
    }

    public static Syntax valueOf(String name)
    {
        return (Syntax)Enum.valueOf(com/google/protobuf/Syntax, name);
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

    public static Syntax valueOf(int value)
    {
        return forNumber(value);
    }

    public static Syntax forNumber(int value)
    {
        switch(value)
        {
        case 0: // '\0'
            return SYNTAX_PROTO2;

        case 1: // '\001'
            return SYNTAX_PROTO3;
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
        return (Descriptors.EnumDescriptor)TypeProto.getDescriptor().getEnumTypes().get(0);
    }

    public static Syntax valueOf(Descriptors.EnumValueDescriptor desc)
    {
        if(desc.getType() != getDescriptor())
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        if(desc.getIndex() == -1)
            return UNRECOGNIZED;
        else
            return VALUES[desc.getIndex()];
    }

    private Syntax(String s, int i, int value)
    {
        super(s, i);
        this.value = value;
    }

    public static final Syntax SYNTAX_PROTO2;
    public static final Syntax SYNTAX_PROTO3;
    public static final Syntax UNRECOGNIZED;
    public static final int SYNTAX_PROTO2_VALUE = 0;
    public static final int SYNTAX_PROTO3_VALUE = 1;
    private static final Internal.EnumLiteMap internalValueMap = new Internal.EnumLiteMap() {

        public Syntax findValueByNumber(int number)
        {
            return Syntax.forNumber(number);
        }

        public volatile Internal.EnumLite findValueByNumber(int i)
        {
            return findValueByNumber(i);
        }

    }
;
    private static final Syntax VALUES[] = values();
    private final int value;
    private static final Syntax $VALUES[];

    static 
    {
        SYNTAX_PROTO2 = new Syntax("SYNTAX_PROTO2", 0, 0);
        SYNTAX_PROTO3 = new Syntax("SYNTAX_PROTO3", 1, 1);
        UNRECOGNIZED = new Syntax("UNRECOGNIZED", 2, -1);
        $VALUES = (new Syntax[] {
            SYNTAX_PROTO2, SYNTAX_PROTO3, UNRECOGNIZED
        });
    }
}
