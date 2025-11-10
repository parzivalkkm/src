// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldInfo.java

package com.google.protobuf;

import java.lang.reflect.Field;

// Referenced classes of package com.google.protobuf:
//            Internal, FieldType, OneofInfo

final class FieldInfo
    implements Comparable
{
    public static final class Builder
    {

        public Builder withField(Field field)
        {
            if(oneof != null)
            {
                throw new IllegalStateException("Cannot set field when building a oneof.");
            } else
            {
                this.field = field;
                return this;
            }
        }

        public Builder withType(FieldType type)
        {
            this.type = type;
            return this;
        }

        public Builder withFieldNumber(int fieldNumber)
        {
            this.fieldNumber = fieldNumber;
            return this;
        }

        public Builder withPresence(Field presenceField, int presenceMask)
        {
            this.presenceField = (Field)Internal.checkNotNull(presenceField, "presenceField");
            this.presenceMask = presenceMask;
            return this;
        }

        public Builder withOneof(OneofInfo oneof, Class oneofStoredType)
        {
            if(field != null || presenceField != null)
            {
                throw new IllegalStateException("Cannot set oneof when field or presenceField have been provided");
            } else
            {
                this.oneof = oneof;
                this.oneofStoredType = oneofStoredType;
                return this;
            }
        }

        public Builder withRequired(boolean required)
        {
            this.required = required;
            return this;
        }

        public Builder withMapDefaultEntry(Object mapDefaultEntry)
        {
            this.mapDefaultEntry = mapDefaultEntry;
            return this;
        }

        public Builder withEnforceUtf8(boolean enforceUtf8)
        {
            this.enforceUtf8 = enforceUtf8;
            return this;
        }

        public Builder withEnumVerifier(Internal.EnumVerifier enumVerifier)
        {
            this.enumVerifier = enumVerifier;
            return this;
        }

        public Builder withCachedSizeField(Field cachedSizeField)
        {
            this.cachedSizeField = cachedSizeField;
            return this;
        }

        public FieldInfo build()
        {
            if(oneof != null)
                return FieldInfo.forOneofMemberField(fieldNumber, type, oneof, oneofStoredType, enforceUtf8, enumVerifier);
            if(mapDefaultEntry != null)
                return FieldInfo.forMapField(field, fieldNumber, mapDefaultEntry, enumVerifier);
            if(presenceField != null)
                if(required)
                    return FieldInfo.forProto2RequiredField(field, fieldNumber, type, presenceField, presenceMask, enforceUtf8, enumVerifier);
                else
                    return FieldInfo.forProto2OptionalField(field, fieldNumber, type, presenceField, presenceMask, enforceUtf8, enumVerifier);
            if(enumVerifier != null)
                if(cachedSizeField == null)
                    return FieldInfo.forFieldWithEnumVerifier(field, fieldNumber, type, enumVerifier);
                else
                    return FieldInfo.forPackedFieldWithEnumVerifier(field, fieldNumber, type, enumVerifier, cachedSizeField);
            if(cachedSizeField == null)
                return FieldInfo.forField(field, fieldNumber, type, enforceUtf8);
            else
                return FieldInfo.forPackedField(field, fieldNumber, type, cachedSizeField);
        }

        private Field field;
        private FieldType type;
        private int fieldNumber;
        private Field presenceField;
        private int presenceMask;
        private boolean required;
        private boolean enforceUtf8;
        private OneofInfo oneof;
        private Class oneofStoredType;
        private Object mapDefaultEntry;
        private Internal.EnumVerifier enumVerifier;
        private Field cachedSizeField;

        private Builder()
        {
        }

    }


    public static FieldInfo forField(Field field, int fieldNumber, FieldType fieldType, boolean enforceUtf8)
    {
        checkFieldNumber(fieldNumber);
        Internal.checkNotNull(field, "field");
        Internal.checkNotNull(fieldType, "fieldType");
        if(fieldType == FieldType.MESSAGE_LIST || fieldType == FieldType.GROUP_LIST)
            throw new IllegalStateException("Shouldn't be called for repeated message fields.");
        else
            return new FieldInfo(field, fieldNumber, fieldType, null, null, 0, false, enforceUtf8, null, null, null, null, null);
    }

    public static FieldInfo forPackedField(Field field, int fieldNumber, FieldType fieldType, Field cachedSizeField)
    {
        checkFieldNumber(fieldNumber);
        Internal.checkNotNull(field, "field");
        Internal.checkNotNull(fieldType, "fieldType");
        if(fieldType == FieldType.MESSAGE_LIST || fieldType == FieldType.GROUP_LIST)
            throw new IllegalStateException("Shouldn't be called for repeated message fields.");
        else
            return new FieldInfo(field, fieldNumber, fieldType, null, null, 0, false, false, null, null, null, null, cachedSizeField);
    }

    public static FieldInfo forRepeatedMessageField(Field field, int fieldNumber, FieldType fieldType, Class messageClass)
    {
        checkFieldNumber(fieldNumber);
        Internal.checkNotNull(field, "field");
        Internal.checkNotNull(fieldType, "fieldType");
        Internal.checkNotNull(messageClass, "messageClass");
        return new FieldInfo(field, fieldNumber, fieldType, messageClass, null, 0, false, false, null, null, null, null, null);
    }

    public static FieldInfo forFieldWithEnumVerifier(Field field, int fieldNumber, FieldType fieldType, Internal.EnumVerifier enumVerifier)
    {
        checkFieldNumber(fieldNumber);
        Internal.checkNotNull(field, "field");
        return new FieldInfo(field, fieldNumber, fieldType, null, null, 0, false, false, null, null, null, enumVerifier, null);
    }

    public static FieldInfo forPackedFieldWithEnumVerifier(Field field, int fieldNumber, FieldType fieldType, Internal.EnumVerifier enumVerifier, Field cachedSizeField)
    {
        checkFieldNumber(fieldNumber);
        Internal.checkNotNull(field, "field");
        return new FieldInfo(field, fieldNumber, fieldType, null, null, 0, false, false, null, null, null, enumVerifier, cachedSizeField);
    }

    public static FieldInfo forProto2OptionalField(Field field, int fieldNumber, FieldType fieldType, Field presenceField, int presenceMask, boolean enforceUtf8, Internal.EnumVerifier enumVerifier)
    {
        checkFieldNumber(fieldNumber);
        Internal.checkNotNull(field, "field");
        Internal.checkNotNull(fieldType, "fieldType");
        Internal.checkNotNull(presenceField, "presenceField");
        if(presenceField != null && !isExactlyOneBitSet(presenceMask))
            throw new IllegalArgumentException((new StringBuilder()).append("presenceMask must have exactly one bit set: ").append(presenceMask).toString());
        else
            return new FieldInfo(field, fieldNumber, fieldType, null, presenceField, presenceMask, false, enforceUtf8, null, null, null, enumVerifier, null);
    }

    public static FieldInfo forOneofMemberField(int fieldNumber, FieldType fieldType, OneofInfo oneof, Class oneofStoredType, boolean enforceUtf8, Internal.EnumVerifier enumVerifier)
    {
        checkFieldNumber(fieldNumber);
        Internal.checkNotNull(fieldType, "fieldType");
        Internal.checkNotNull(oneof, "oneof");
        Internal.checkNotNull(oneofStoredType, "oneofStoredType");
        if(!fieldType.isScalar())
            throw new IllegalArgumentException((new StringBuilder()).append("Oneof is only supported for scalar fields. Field ").append(fieldNumber).append(" is of type ").append(fieldType).toString());
        else
            return new FieldInfo(null, fieldNumber, fieldType, null, null, 0, false, enforceUtf8, oneof, oneofStoredType, null, enumVerifier, null);
    }

    private static void checkFieldNumber(int fieldNumber)
    {
        if(fieldNumber <= 0)
            throw new IllegalArgumentException((new StringBuilder()).append("fieldNumber must be positive: ").append(fieldNumber).toString());
        else
            return;
    }

    public static FieldInfo forProto2RequiredField(Field field, int fieldNumber, FieldType fieldType, Field presenceField, int presenceMask, boolean enforceUtf8, Internal.EnumVerifier enumVerifier)
    {
        checkFieldNumber(fieldNumber);
        Internal.checkNotNull(field, "field");
        Internal.checkNotNull(fieldType, "fieldType");
        Internal.checkNotNull(presenceField, "presenceField");
        if(presenceField != null && !isExactlyOneBitSet(presenceMask))
            throw new IllegalArgumentException((new StringBuilder()).append("presenceMask must have exactly one bit set: ").append(presenceMask).toString());
        else
            return new FieldInfo(field, fieldNumber, fieldType, null, presenceField, presenceMask, true, enforceUtf8, null, null, null, enumVerifier, null);
    }

    public static FieldInfo forMapField(Field field, int fieldNumber, Object mapDefaultEntry, Internal.EnumVerifier enumVerifier)
    {
        Internal.checkNotNull(mapDefaultEntry, "mapDefaultEntry");
        checkFieldNumber(fieldNumber);
        Internal.checkNotNull(field, "field");
        return new FieldInfo(field, fieldNumber, FieldType.MAP, null, null, 0, false, true, null, null, mapDefaultEntry, enumVerifier, null);
    }

    private FieldInfo(Field field, int fieldNumber, FieldType type, Class messageClass, Field presenceField, int presenceMask, boolean required, 
            boolean enforceUtf8, OneofInfo oneof, Class oneofStoredType, Object mapDefaultEntry, Internal.EnumVerifier enumVerifier, Field cachedSizeField)
    {
        this.field = field;
        this.type = type;
        this.messageClass = messageClass;
        this.fieldNumber = fieldNumber;
        this.presenceField = presenceField;
        this.presenceMask = presenceMask;
        this.required = required;
        this.enforceUtf8 = enforceUtf8;
        this.oneof = oneof;
        this.oneofStoredType = oneofStoredType;
        this.mapDefaultEntry = mapDefaultEntry;
        this.enumVerifier = enumVerifier;
        this.cachedSizeField = cachedSizeField;
    }

    public int getFieldNumber()
    {
        return fieldNumber;
    }

    public Field getField()
    {
        return field;
    }

    public FieldType getType()
    {
        return type;
    }

    public OneofInfo getOneof()
    {
        return oneof;
    }

    public Class getOneofStoredType()
    {
        return oneofStoredType;
    }

    public Internal.EnumVerifier getEnumVerifier()
    {
        return enumVerifier;
    }

    public int compareTo(FieldInfo o)
    {
        return fieldNumber - o.fieldNumber;
    }

    public Class getListElementType()
    {
        return messageClass;
    }

    public Field getPresenceField()
    {
        return presenceField;
    }

    public Object getMapDefaultEntry()
    {
        return mapDefaultEntry;
    }

    public int getPresenceMask()
    {
        return presenceMask;
    }

    public boolean isRequired()
    {
        return required;
    }

    public boolean isEnforceUtf8()
    {
        return enforceUtf8;
    }

    public Field getCachedSizeField()
    {
        return cachedSizeField;
    }

    public Class getMessageFieldClass()
    {
        static class _cls1
        {

            static final int $SwitchMap$com$google$protobuf$FieldType[];

            static 
            {
                $SwitchMap$com$google$protobuf$FieldType = new int[FieldType.values().length];
                try
                {
                    $SwitchMap$com$google$protobuf$FieldType[FieldType.MESSAGE.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$com$google$protobuf$FieldType[FieldType.GROUP.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$com$google$protobuf$FieldType[FieldType.MESSAGE_LIST.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$com$google$protobuf$FieldType[FieldType.GROUP_LIST.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
            }
        }

        switch(_cls1..SwitchMap.com.google.protobuf.FieldType[type.ordinal()])
        {
        case 1: // '\001'
        case 2: // '\002'
            return field == null ? oneofStoredType : field.getType();

        case 3: // '\003'
        case 4: // '\004'
            return messageClass;
        }
        return null;
    }

    public static Builder newBuilder()
    {
        return new Builder(null);
    }

    private static boolean isExactlyOneBitSet(int value)
    {
        return value != 0 && (value & value - 1) == 0;
    }

    public volatile int compareTo(Object obj)
    {
        return compareTo((FieldInfo)obj);
    }

    private final Field field;
    private final FieldType type;
    private final Class messageClass;
    private final int fieldNumber;
    private final Field presenceField;
    private final int presenceMask;
    private final boolean required;
    private final boolean enforceUtf8;
    private final OneofInfo oneof;
    private final Field cachedSizeField;
    private final Class oneofStoredType;
    private final Object mapDefaultEntry;
    private final Internal.EnumVerifier enumVerifier;
}
