// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MessageSchema.java

package com.google.protobuf;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.*;
import sun.misc.Unsafe;

// Referenced classes of package com.google.protobuf:
//            GeneratedMessageLite, RawMessageInfo, StructuralMessageInfo, ByteString, 
//            MessageLite, Reader, AbstractProtobufList, WireFormat, 
//            Schema, UnknownFieldSetLite, NewInstanceSchema, ListFieldSchema, 
//            UnknownFieldSchema, ExtensionSchema, MapFieldSchema, FieldInfo, 
//            OneofInfo, FieldType, Writer, FieldSet, 
//            ExtensionRegistryLite, CodedOutputStream, ProtoSyntax, UnsafeUtil, 
//            SchemaUtil, Internal, InvalidProtocolBufferException, ArrayDecoders, 
//            Protobuf, CodedInputStream, Utf8, MapEntryLite, 
//            MessageInfo

final class MessageSchema
    implements Schema
{

    private MessageSchema(int buffer[], Object objects[], int minFieldNumber, int maxFieldNumber, MessageLite defaultInstance, boolean proto3, boolean useCachedSizeField, 
            int intArray[], int checkInitialized, int mapFieldPositions, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, 
            MapFieldSchema mapFieldSchema)
    {
        this.buffer = buffer;
        this.objects = objects;
        this.minFieldNumber = minFieldNumber;
        this.maxFieldNumber = maxFieldNumber;
        lite = defaultInstance instanceof GeneratedMessageLite;
        this.proto3 = proto3;
        hasExtensions = extensionSchema != null && extensionSchema.hasExtensions(defaultInstance);
        this.useCachedSizeField = useCachedSizeField;
        this.intArray = intArray;
        checkInitializedCount = checkInitialized;
        repeatedFieldOffsetStart = mapFieldPositions;
        this.newInstanceSchema = newInstanceSchema;
        this.listFieldSchema = listFieldSchema;
        this.unknownFieldSchema = unknownFieldSchema;
        this.extensionSchema = extensionSchema;
        this.defaultInstance = defaultInstance;
        this.mapFieldSchema = mapFieldSchema;
    }

    static MessageSchema newSchema(Class messageClass, MessageInfo messageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, MapFieldSchema mapFieldSchema)
    {
        if(messageInfo instanceof RawMessageInfo)
            return newSchemaForRawMessageInfo((RawMessageInfo)messageInfo, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
        else
            return newSchemaForMessageInfo((StructuralMessageInfo)messageInfo, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    static MessageSchema newSchemaForRawMessageInfo(RawMessageInfo messageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, MapFieldSchema mapFieldSchema)
    {
        boolean isProto3 = messageInfo.getSyntax() == ProtoSyntax.PROTO3;
        String info = messageInfo.getStringInfo();
        int length = info.length();
        int i = 0;
        int next = info.charAt(i++);
        if(next >= 55296)
        {
            int result = next & 0x1fff;
            int shift;
            for(shift = 13; (next = info.charAt(i++)) >= '\uD800'; shift += 13)
                result |= (next & 0x1fff) << shift;

            next = result | next << shift;
        }
        int unusedFlags = next;
        next = info.charAt(i++);
        if(next >= 55296)
        {
            int result = next & 0x1fff;
            int shift;
            for(shift = 13; (next = info.charAt(i++)) >= '\uD800'; shift += 13)
                result |= (next & 0x1fff) << shift;

            next = result | next << shift;
        }
        int fieldCount = next;
        int oneofCount;
        int minFieldNumber;
        int maxFieldNumber;
        int numEntries;
        int mapFieldCount;
        int checkInitialized;
        int intArray[];
        int objectsPosition;
        if(fieldCount == 0)
        {
            oneofCount = 0;
            int hasBitsCount = 0;
            minFieldNumber = 0;
            maxFieldNumber = 0;
            numEntries = 0;
            mapFieldCount = 0;
            int repeatedFieldCount = 0;
            checkInitialized = 0;
            intArray = EMPTY_INT_ARRAY;
            objectsPosition = 0;
        } else
        {
            next = info.charAt(i++);
            if(next >= 55296)
            {
                int result = next & 0x1fff;
                int shift;
                for(shift = 13; (next = info.charAt(i++)) >= '\uD800'; shift += 13)
                    result |= (next & 0x1fff) << shift;

                next = result | next << shift;
            }
            oneofCount = next;
            next = info.charAt(i++);
            if(next >= 55296)
            {
                int result = next & 0x1fff;
                int shift;
                for(shift = 13; (next = info.charAt(i++)) >= '\uD800'; shift += 13)
                    result |= (next & 0x1fff) << shift;

                next = result | next << shift;
            }
            int hasBitsCount = next;
            next = info.charAt(i++);
            if(next >= 55296)
            {
                int result = next & 0x1fff;
                int shift;
                for(shift = 13; (next = info.charAt(i++)) >= '\uD800'; shift += 13)
                    result |= (next & 0x1fff) << shift;

                next = result | next << shift;
            }
            minFieldNumber = next;
            next = info.charAt(i++);
            if(next >= 55296)
            {
                int result = next & 0x1fff;
                int shift;
                for(shift = 13; (next = info.charAt(i++)) >= '\uD800'; shift += 13)
                    result |= (next & 0x1fff) << shift;

                next = result | next << shift;
            }
            maxFieldNumber = next;
            next = info.charAt(i++);
            if(next >= 55296)
            {
                int result = next & 0x1fff;
                int shift;
                for(shift = 13; (next = info.charAt(i++)) >= '\uD800'; shift += 13)
                    result |= (next & 0x1fff) << shift;

                next = result | next << shift;
            }
            numEntries = next;
            next = info.charAt(i++);
            if(next >= 55296)
            {
                int result = next & 0x1fff;
                int shift;
                for(shift = 13; (next = info.charAt(i++)) >= '\uD800'; shift += 13)
                    result |= (next & 0x1fff) << shift;

                next = result | next << shift;
            }
            mapFieldCount = next;
            next = info.charAt(i++);
            if(next >= 55296)
            {
                int result = next & 0x1fff;
                int shift;
                for(shift = 13; (next = info.charAt(i++)) >= '\uD800'; shift += 13)
                    result |= (next & 0x1fff) << shift;

                next = result | next << shift;
            }
            int repeatedFieldCount = next;
            next = info.charAt(i++);
            if(next >= 55296)
            {
                int result = next & 0x1fff;
                int shift;
                for(shift = 13; (next = info.charAt(i++)) >= '\uD800'; shift += 13)
                    result |= (next & 0x1fff) << shift;

                next = result | next << shift;
            }
            checkInitialized = next;
            intArray = new int[checkInitialized + mapFieldCount + repeatedFieldCount];
            objectsPosition = oneofCount * 2 + hasBitsCount;
        }
        Unsafe unsafe = UNSAFE;
        Object messageInfoObjects[] = messageInfo.getObjects();
        int checkInitializedPosition = 0;
        Class messageClass = messageInfo.getDefaultInstance().getClass();
        int buffer[] = new int[numEntries * 3];
        Object objects[] = new Object[numEntries * 2];
        int mapFieldIndex = checkInitialized;
        int repeatedFieldIndex = checkInitialized + mapFieldCount;
        int bufferIndex = 0;
        while(i < length) 
        {
            next = info.charAt(i++);
            if(next >= 55296)
            {
                int result = next & 0x1fff;
                int shift;
                for(shift = 13; (next = info.charAt(i++)) >= '\uD800'; shift += 13)
                    result |= (next & 0x1fff) << shift;

                next = result | next << shift;
            }
            int fieldNumber = next;
            next = info.charAt(i++);
            if(next >= 55296)
            {
                int result = next & 0x1fff;
                int shift;
                for(shift = 13; (next = info.charAt(i++)) >= '\uD800'; shift += 13)
                    result |= (next & 0x1fff) << shift;

                next = result | next << shift;
            }
            int fieldTypeWithExtraBits = next;
            int fieldType = fieldTypeWithExtraBits & 0xff;
            if((fieldTypeWithExtraBits & 0x400) != 0)
                intArray[checkInitializedPosition++] = bufferIndex;
            int fieldOffset;
            int presenceMaskShift;
            int presenceFieldOffset;
            if(fieldType >= 51)
            {
                next = info.charAt(i++);
                if(next >= 55296)
                {
                    int result = next & 0x1fff;
                    int shift;
                    for(shift = 13; (next = info.charAt(i++)) >= '\uD800'; shift += 13)
                        result |= (next & 0x1fff) << shift;

                    next = result | next << shift;
                }
                int oneofIndex = next;
                int oneofFieldType = fieldType - 51;
                if(oneofFieldType == 9 || oneofFieldType == 17)
                    objects[(bufferIndex / 3) * 2 + 1] = messageInfoObjects[objectsPosition++];
                else
                if(oneofFieldType == 12 && !isProto3)
                    objects[(bufferIndex / 3) * 2 + 1] = messageInfoObjects[objectsPosition++];
                int index = oneofIndex * 2;
                Object o = messageInfoObjects[index];
                Field oneofField;
                if(o instanceof Field)
                {
                    oneofField = (Field)o;
                } else
                {
                    oneofField = reflectField(messageClass, (String)o);
                    messageInfoObjects[index] = oneofField;
                }
                fieldOffset = (int)unsafe.objectFieldOffset(oneofField);
                index++;
                o = messageInfoObjects[index];
                Field oneofCaseField;
                if(o instanceof Field)
                {
                    oneofCaseField = (Field)o;
                } else
                {
                    oneofCaseField = reflectField(messageClass, (String)o);
                    messageInfoObjects[index] = oneofCaseField;
                }
                presenceFieldOffset = (int)unsafe.objectFieldOffset(oneofCaseField);
                presenceMaskShift = 0;
            } else
            {
                Field field = reflectField(messageClass, (String)messageInfoObjects[objectsPosition++]);
                if(fieldType == 9 || fieldType == 17)
                    objects[(bufferIndex / 3) * 2 + 1] = field.getType();
                else
                if(fieldType == 27 || fieldType == 49)
                    objects[(bufferIndex / 3) * 2 + 1] = messageInfoObjects[objectsPosition++];
                else
                if(fieldType == 12 || fieldType == 30 || fieldType == 44)
                {
                    if(!isProto3)
                        objects[(bufferIndex / 3) * 2 + 1] = messageInfoObjects[objectsPosition++];
                } else
                if(fieldType == 50)
                {
                    intArray[mapFieldIndex++] = bufferIndex;
                    objects[(bufferIndex / 3) * 2] = messageInfoObjects[objectsPosition++];
                    if((fieldTypeWithExtraBits & 0x800) != 0)
                        objects[(bufferIndex / 3) * 2 + 1] = messageInfoObjects[objectsPosition++];
                }
                fieldOffset = (int)unsafe.objectFieldOffset(field);
                boolean hasHasBit = (fieldTypeWithExtraBits & 0x1000) == 4096;
                if(hasHasBit && fieldType <= 17)
                {
                    next = info.charAt(i++);
                    if(next >= 55296)
                    {
                        int result = next & 0x1fff;
                        int shift;
                        for(shift = 13; (next = info.charAt(i++)) >= '\uD800'; shift += 13)
                            result |= (next & 0x1fff) << shift;

                        next = result | next << shift;
                    }
                    int hasBitsIndex = next;
                    int index = oneofCount * 2 + hasBitsIndex / 32;
                    Object o = messageInfoObjects[index];
                    Field hasBitsField;
                    if(o instanceof Field)
                    {
                        hasBitsField = (Field)o;
                    } else
                    {
                        hasBitsField = reflectField(messageClass, (String)o);
                        messageInfoObjects[index] = hasBitsField;
                    }
                    presenceFieldOffset = (int)unsafe.objectFieldOffset(hasBitsField);
                    presenceMaskShift = hasBitsIndex % 32;
                } else
                {
                    presenceFieldOffset = 0xfffff;
                    presenceMaskShift = 0;
                }
                if(fieldType >= 18 && fieldType <= 49)
                    intArray[repeatedFieldIndex++] = fieldOffset;
            }
            buffer[bufferIndex++] = fieldNumber;
            buffer[bufferIndex++] = ((fieldTypeWithExtraBits & 0x200) == 0 ? 0 : 0x20000000) | ((fieldTypeWithExtraBits & 0x100) == 0 ? 0 : 0x10000000) | fieldType << 20 | fieldOffset;
            buffer[bufferIndex++] = presenceMaskShift << 20 | presenceFieldOffset;
        }
        return new MessageSchema(buffer, objects, minFieldNumber, maxFieldNumber, messageInfo.getDefaultInstance(), isProto3, false, intArray, checkInitialized, checkInitialized + mapFieldCount, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    private static Field reflectField(Class messageClass, String fieldName)
    {
        Field fields[];
        Field afield[];
        int i;
        int j;
        try
        {
            return messageClass.getDeclaredField(fieldName);
        }
        catch(NoSuchFieldException e)
        {
            fields = messageClass.getDeclaredFields();
            afield = fields;
            i = afield.length;
            j = 0;
        }
        for(; j < i; j++)
        {
            Field field = afield[j];
            if(fieldName.equals(field.getName()))
                return field;
        }

        throw new RuntimeException((new StringBuilder()).append("Field ").append(fieldName).append(" for ").append(messageClass.getName()).append(" not found. Known fields are ").append(Arrays.toString(fields)).toString());
    }

    static MessageSchema newSchemaForMessageInfo(StructuralMessageInfo messageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, MapFieldSchema mapFieldSchema)
    {
        boolean isProto3 = messageInfo.getSyntax() == ProtoSyntax.PROTO3;
        FieldInfo fis[] = messageInfo.getFields();
        int minFieldNumber;
        int maxFieldNumber;
        if(fis.length == 0)
        {
            minFieldNumber = 0;
            maxFieldNumber = 0;
        } else
        {
            minFieldNumber = fis[0].getFieldNumber();
            maxFieldNumber = fis[fis.length - 1].getFieldNumber();
        }
        int numEntries = fis.length;
        int buffer[] = new int[numEntries * 3];
        Object objects[] = new Object[numEntries * 2];
        int mapFieldCount = 0;
        int repeatedFieldCount = 0;
        int mapFieldPositions[] = fis;
        int i = mapFieldPositions.length;
        for(int j = 0; j < i; j++)
        {
            FieldInfo fi = mapFieldPositions[j];
            if(fi.getType() == FieldType.MAP)
            {
                mapFieldCount++;
                continue;
            }
            if(fi.getType().id() >= 18 && fi.getType().id() <= 49)
                repeatedFieldCount++;
        }

        mapFieldPositions = mapFieldCount <= 0 ? null : new int[mapFieldCount];
        int repeatedFieldOffsets[] = repeatedFieldCount <= 0 ? null : new int[repeatedFieldCount];
        mapFieldCount = 0;
        repeatedFieldCount = 0;
        int checkInitialized[] = messageInfo.getCheckInitialized();
        if(checkInitialized == null)
            checkInitialized = EMPTY_INT_ARRAY;
        int checkInitializedIndex = 0;
        int fieldIndex = 0;
        for(int bufferIndex = 0; fieldIndex < fis.length; bufferIndex += 3)
        {
            FieldInfo fi = fis[fieldIndex];
            int fieldNumber = fi.getFieldNumber();
            storeFieldData(fi, buffer, bufferIndex, objects);
            if(checkInitializedIndex < checkInitialized.length && checkInitialized[checkInitializedIndex] == fieldNumber)
                checkInitialized[checkInitializedIndex++] = bufferIndex;
            if(fi.getType() == FieldType.MAP)
                mapFieldPositions[mapFieldCount++] = bufferIndex;
            else
            if(fi.getType().id() >= 18 && fi.getType().id() <= 49)
                repeatedFieldOffsets[repeatedFieldCount++] = (int)UnsafeUtil.objectFieldOffset(fi.getField());
            fieldIndex++;
        }

        if(mapFieldPositions == null)
            mapFieldPositions = EMPTY_INT_ARRAY;
        if(repeatedFieldOffsets == null)
            repeatedFieldOffsets = EMPTY_INT_ARRAY;
        int combined[] = new int[checkInitialized.length + mapFieldPositions.length + repeatedFieldOffsets.length];
        System.arraycopy(checkInitialized, 0, combined, 0, checkInitialized.length);
        System.arraycopy(mapFieldPositions, 0, combined, checkInitialized.length, mapFieldPositions.length);
        System.arraycopy(repeatedFieldOffsets, 0, combined, checkInitialized.length + mapFieldPositions.length, repeatedFieldOffsets.length);
        return new MessageSchema(buffer, objects, minFieldNumber, maxFieldNumber, messageInfo.getDefaultInstance(), isProto3, true, combined, checkInitialized.length, checkInitialized.length + mapFieldPositions.length, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    private static void storeFieldData(FieldInfo fi, int buffer[], int bufferIndex, Object objects[])
    {
        OneofInfo oneof = fi.getOneof();
        int fieldOffset;
        int typeId;
        int presenceMaskShift;
        int presenceFieldOffset;
        if(oneof != null)
        {
            typeId = fi.getType().id() + 51;
            fieldOffset = (int)UnsafeUtil.objectFieldOffset(oneof.getValueField());
            presenceFieldOffset = (int)UnsafeUtil.objectFieldOffset(oneof.getCaseField());
            presenceMaskShift = 0;
        } else
        {
            FieldType type = fi.getType();
            fieldOffset = (int)UnsafeUtil.objectFieldOffset(fi.getField());
            typeId = type.id();
            if(!type.isList() && !type.isMap())
            {
                Field presenceField = fi.getPresenceField();
                if(presenceField == null)
                    presenceFieldOffset = 0xfffff;
                else
                    presenceFieldOffset = (int)UnsafeUtil.objectFieldOffset(presenceField);
                presenceMaskShift = Integer.numberOfTrailingZeros(fi.getPresenceMask());
            } else
            if(fi.getCachedSizeField() == null)
            {
                presenceFieldOffset = 0;
                presenceMaskShift = 0;
            } else
            {
                presenceFieldOffset = (int)UnsafeUtil.objectFieldOffset(fi.getCachedSizeField());
                presenceMaskShift = 0;
            }
        }
        buffer[bufferIndex] = fi.getFieldNumber();
        buffer[bufferIndex + 1] = (fi.isEnforceUtf8() ? 0x20000000 : 0) | (fi.isRequired() ? 0x10000000 : 0) | typeId << 20 | fieldOffset;
        buffer[bufferIndex + 2] = presenceMaskShift << 20 | presenceFieldOffset;
        Object messageFieldClass = fi.getMessageFieldClass();
        if(fi.getMapDefaultEntry() != null)
        {
            objects[(bufferIndex / 3) * 2] = fi.getMapDefaultEntry();
            if(messageFieldClass != null)
                objects[(bufferIndex / 3) * 2 + 1] = messageFieldClass;
            else
            if(fi.getEnumVerifier() != null)
                objects[(bufferIndex / 3) * 2 + 1] = fi.getEnumVerifier();
        } else
        if(messageFieldClass != null)
            objects[(bufferIndex / 3) * 2 + 1] = messageFieldClass;
        else
        if(fi.getEnumVerifier() != null)
            objects[(bufferIndex / 3) * 2 + 1] = fi.getEnumVerifier();
    }

    public Object newInstance()
    {
        return newInstanceSchema.newInstance(defaultInstance);
    }

    public boolean equals(Object message, Object other)
    {
        int bufferLength = buffer.length;
        for(int pos = 0; pos < bufferLength; pos += 3)
            if(!equals(message, other, pos))
                return false;

        Object messageUnknown = unknownFieldSchema.getFromMessage(message);
        Object otherUnknown = unknownFieldSchema.getFromMessage(other);
        if(!messageUnknown.equals(otherUnknown))
            return false;
        if(hasExtensions)
        {
            FieldSet messageExtensions = extensionSchema.getExtensions(message);
            FieldSet otherExtensions = extensionSchema.getExtensions(other);
            return messageExtensions.equals(otherExtensions);
        } else
        {
            return true;
        }
    }

    private boolean equals(Object message, Object other, int pos)
    {
        int typeAndOffset = typeAndOffsetAt(pos);
        long offset = offset(typeAndOffset);
        switch(type(typeAndOffset))
        {
        case 0: // '\0'
            return arePresentForEquals(message, other, pos) && Double.doubleToLongBits(UnsafeUtil.getDouble(message, offset)) == Double.doubleToLongBits(UnsafeUtil.getDouble(other, offset));

        case 1: // '\001'
            return arePresentForEquals(message, other, pos) && Float.floatToIntBits(UnsafeUtil.getFloat(message, offset)) == Float.floatToIntBits(UnsafeUtil.getFloat(other, offset));

        case 2: // '\002'
            return arePresentForEquals(message, other, pos) && UnsafeUtil.getLong(message, offset) == UnsafeUtil.getLong(other, offset);

        case 3: // '\003'
            return arePresentForEquals(message, other, pos) && UnsafeUtil.getLong(message, offset) == UnsafeUtil.getLong(other, offset);

        case 4: // '\004'
            return arePresentForEquals(message, other, pos) && UnsafeUtil.getInt(message, offset) == UnsafeUtil.getInt(other, offset);

        case 5: // '\005'
            return arePresentForEquals(message, other, pos) && UnsafeUtil.getLong(message, offset) == UnsafeUtil.getLong(other, offset);

        case 6: // '\006'
            return arePresentForEquals(message, other, pos) && UnsafeUtil.getInt(message, offset) == UnsafeUtil.getInt(other, offset);

        case 7: // '\007'
            return arePresentForEquals(message, other, pos) && UnsafeUtil.getBoolean(message, offset) == UnsafeUtil.getBoolean(other, offset);

        case 8: // '\b'
            return arePresentForEquals(message, other, pos) && SchemaUtil.safeEquals(UnsafeUtil.getObject(message, offset), UnsafeUtil.getObject(other, offset));

        case 9: // '\t'
            return arePresentForEquals(message, other, pos) && SchemaUtil.safeEquals(UnsafeUtil.getObject(message, offset), UnsafeUtil.getObject(other, offset));

        case 10: // '\n'
            return arePresentForEquals(message, other, pos) && SchemaUtil.safeEquals(UnsafeUtil.getObject(message, offset), UnsafeUtil.getObject(other, offset));

        case 11: // '\013'
            return arePresentForEquals(message, other, pos) && UnsafeUtil.getInt(message, offset) == UnsafeUtil.getInt(other, offset);

        case 12: // '\f'
            return arePresentForEquals(message, other, pos) && UnsafeUtil.getInt(message, offset) == UnsafeUtil.getInt(other, offset);

        case 13: // '\r'
            return arePresentForEquals(message, other, pos) && UnsafeUtil.getInt(message, offset) == UnsafeUtil.getInt(other, offset);

        case 14: // '\016'
            return arePresentForEquals(message, other, pos) && UnsafeUtil.getLong(message, offset) == UnsafeUtil.getLong(other, offset);

        case 15: // '\017'
            return arePresentForEquals(message, other, pos) && UnsafeUtil.getInt(message, offset) == UnsafeUtil.getInt(other, offset);

        case 16: // '\020'
            return arePresentForEquals(message, other, pos) && UnsafeUtil.getLong(message, offset) == UnsafeUtil.getLong(other, offset);

        case 17: // '\021'
            return arePresentForEquals(message, other, pos) && SchemaUtil.safeEquals(UnsafeUtil.getObject(message, offset), UnsafeUtil.getObject(other, offset));

        case 18: // '\022'
        case 19: // '\023'
        case 20: // '\024'
        case 21: // '\025'
        case 22: // '\026'
        case 23: // '\027'
        case 24: // '\030'
        case 25: // '\031'
        case 26: // '\032'
        case 27: // '\033'
        case 28: // '\034'
        case 29: // '\035'
        case 30: // '\036'
        case 31: // '\037'
        case 32: // ' '
        case 33: // '!'
        case 34: // '"'
        case 35: // '#'
        case 36: // '$'
        case 37: // '%'
        case 38: // '&'
        case 39: // '\''
        case 40: // '('
        case 41: // ')'
        case 42: // '*'
        case 43: // '+'
        case 44: // ','
        case 45: // '-'
        case 46: // '.'
        case 47: // '/'
        case 48: // '0'
        case 49: // '1'
            return SchemaUtil.safeEquals(UnsafeUtil.getObject(message, offset), UnsafeUtil.getObject(other, offset));

        case 50: // '2'
            return SchemaUtil.safeEquals(UnsafeUtil.getObject(message, offset), UnsafeUtil.getObject(other, offset));

        case 51: // '3'
        case 52: // '4'
        case 53: // '5'
        case 54: // '6'
        case 55: // '7'
        case 56: // '8'
        case 57: // '9'
        case 58: // ':'
        case 59: // ';'
        case 60: // '<'
        case 61: // '='
        case 62: // '>'
        case 63: // '?'
        case 64: // '@'
        case 65: // 'A'
        case 66: // 'B'
        case 67: // 'C'
        case 68: // 'D'
            return isOneofCaseEqual(message, other, pos) && SchemaUtil.safeEquals(UnsafeUtil.getObject(message, offset), UnsafeUtil.getObject(other, offset));
        }
        return true;
    }

    public int hashCode(Object message)
    {
        int hashCode = 0;
        int bufferLength = buffer.length;
        for(int pos = 0; pos < bufferLength; pos += 3)
        {
            int typeAndOffset = typeAndOffsetAt(pos);
            int entryNumber = numberAt(pos);
            long offset = offset(typeAndOffset);
            switch(type(typeAndOffset))
            {
            default:
                break;

            case 0: // '\0'
            {
                hashCode = hashCode * 53 + Internal.hashLong(Double.doubleToLongBits(UnsafeUtil.getDouble(message, offset)));
                break;
            }

            case 1: // '\001'
            {
                hashCode = hashCode * 53 + Float.floatToIntBits(UnsafeUtil.getFloat(message, offset));
                break;
            }

            case 2: // '\002'
            {
                hashCode = hashCode * 53 + Internal.hashLong(UnsafeUtil.getLong(message, offset));
                break;
            }

            case 3: // '\003'
            {
                hashCode = hashCode * 53 + Internal.hashLong(UnsafeUtil.getLong(message, offset));
                break;
            }

            case 4: // '\004'
            {
                hashCode = hashCode * 53 + UnsafeUtil.getInt(message, offset);
                break;
            }

            case 5: // '\005'
            {
                hashCode = hashCode * 53 + Internal.hashLong(UnsafeUtil.getLong(message, offset));
                break;
            }

            case 6: // '\006'
            {
                hashCode = hashCode * 53 + UnsafeUtil.getInt(message, offset);
                break;
            }

            case 7: // '\007'
            {
                hashCode = hashCode * 53 + Internal.hashBoolean(UnsafeUtil.getBoolean(message, offset));
                break;
            }

            case 8: // '\b'
            {
                hashCode = hashCode * 53 + ((String)UnsafeUtil.getObject(message, offset)).hashCode();
                break;
            }

            case 9: // '\t'
            {
                int protoHash = 37;
                Object submessage = UnsafeUtil.getObject(message, offset);
                if(submessage != null)
                    protoHash = submessage.hashCode();
                hashCode = 53 * hashCode + protoHash;
                break;
            }

            case 10: // '\n'
            {
                hashCode = hashCode * 53 + UnsafeUtil.getObject(message, offset).hashCode();
                break;
            }

            case 11: // '\013'
            {
                hashCode = hashCode * 53 + UnsafeUtil.getInt(message, offset);
                break;
            }

            case 12: // '\f'
            {
                hashCode = hashCode * 53 + UnsafeUtil.getInt(message, offset);
                break;
            }

            case 13: // '\r'
            {
                hashCode = hashCode * 53 + UnsafeUtil.getInt(message, offset);
                break;
            }

            case 14: // '\016'
            {
                hashCode = hashCode * 53 + Internal.hashLong(UnsafeUtil.getLong(message, offset));
                break;
            }

            case 15: // '\017'
            {
                hashCode = hashCode * 53 + UnsafeUtil.getInt(message, offset);
                break;
            }

            case 16: // '\020'
            {
                hashCode = hashCode * 53 + Internal.hashLong(UnsafeUtil.getLong(message, offset));
                break;
            }

            case 17: // '\021'
            {
                int protoHash = 37;
                Object submessage = UnsafeUtil.getObject(message, offset);
                if(submessage != null)
                    protoHash = submessage.hashCode();
                hashCode = 53 * hashCode + protoHash;
                break;
            }

            case 18: // '\022'
            case 19: // '\023'
            case 20: // '\024'
            case 21: // '\025'
            case 22: // '\026'
            case 23: // '\027'
            case 24: // '\030'
            case 25: // '\031'
            case 26: // '\032'
            case 27: // '\033'
            case 28: // '\034'
            case 29: // '\035'
            case 30: // '\036'
            case 31: // '\037'
            case 32: // ' '
            case 33: // '!'
            case 34: // '"'
            case 35: // '#'
            case 36: // '$'
            case 37: // '%'
            case 38: // '&'
            case 39: // '\''
            case 40: // '('
            case 41: // ')'
            case 42: // '*'
            case 43: // '+'
            case 44: // ','
            case 45: // '-'
            case 46: // '.'
            case 47: // '/'
            case 48: // '0'
            case 49: // '1'
            {
                hashCode = hashCode * 53 + UnsafeUtil.getObject(message, offset).hashCode();
                break;
            }

            case 50: // '2'
            {
                hashCode = hashCode * 53 + UnsafeUtil.getObject(message, offset).hashCode();
                break;
            }

            case 51: // '3'
            {
                if(isOneofPresent(message, entryNumber, pos))
                    hashCode = hashCode * 53 + Internal.hashLong(Double.doubleToLongBits(oneofDoubleAt(message, offset)));
                break;
            }

            case 52: // '4'
            {
                if(isOneofPresent(message, entryNumber, pos))
                    hashCode = hashCode * 53 + Float.floatToIntBits(oneofFloatAt(message, offset));
                break;
            }

            case 53: // '5'
            {
                if(isOneofPresent(message, entryNumber, pos))
                    hashCode = hashCode * 53 + Internal.hashLong(oneofLongAt(message, offset));
                break;
            }

            case 54: // '6'
            {
                if(isOneofPresent(message, entryNumber, pos))
                    hashCode = hashCode * 53 + Internal.hashLong(oneofLongAt(message, offset));
                break;
            }

            case 55: // '7'
            {
                if(isOneofPresent(message, entryNumber, pos))
                    hashCode = hashCode * 53 + oneofIntAt(message, offset);
                break;
            }

            case 56: // '8'
            {
                if(isOneofPresent(message, entryNumber, pos))
                    hashCode = hashCode * 53 + Internal.hashLong(oneofLongAt(message, offset));
                break;
            }

            case 57: // '9'
            {
                if(isOneofPresent(message, entryNumber, pos))
                    hashCode = hashCode * 53 + oneofIntAt(message, offset);
                break;
            }

            case 58: // ':'
            {
                if(isOneofPresent(message, entryNumber, pos))
                    hashCode = hashCode * 53 + Internal.hashBoolean(oneofBooleanAt(message, offset));
                break;
            }

            case 59: // ';'
            {
                if(isOneofPresent(message, entryNumber, pos))
                    hashCode = hashCode * 53 + ((String)UnsafeUtil.getObject(message, offset)).hashCode();
                break;
            }

            case 60: // '<'
            {
                if(isOneofPresent(message, entryNumber, pos))
                {
                    Object submessage = UnsafeUtil.getObject(message, offset);
                    hashCode = 53 * hashCode + submessage.hashCode();
                }
                break;
            }

            case 61: // '='
            {
                if(isOneofPresent(message, entryNumber, pos))
                    hashCode = hashCode * 53 + UnsafeUtil.getObject(message, offset).hashCode();
                break;
            }

            case 62: // '>'
            {
                if(isOneofPresent(message, entryNumber, pos))
                    hashCode = hashCode * 53 + oneofIntAt(message, offset);
                break;
            }

            case 63: // '?'
            {
                if(isOneofPresent(message, entryNumber, pos))
                    hashCode = hashCode * 53 + oneofIntAt(message, offset);
                break;
            }

            case 64: // '@'
            {
                if(isOneofPresent(message, entryNumber, pos))
                    hashCode = hashCode * 53 + oneofIntAt(message, offset);
                break;
            }

            case 65: // 'A'
            {
                if(isOneofPresent(message, entryNumber, pos))
                    hashCode = hashCode * 53 + Internal.hashLong(oneofLongAt(message, offset));
                break;
            }

            case 66: // 'B'
            {
                if(isOneofPresent(message, entryNumber, pos))
                    hashCode = hashCode * 53 + oneofIntAt(message, offset);
                break;
            }

            case 67: // 'C'
            {
                if(isOneofPresent(message, entryNumber, pos))
                    hashCode = hashCode * 53 + Internal.hashLong(oneofLongAt(message, offset));
                break;
            }

            case 68: // 'D'
            {
                if(isOneofPresent(message, entryNumber, pos))
                {
                    Object submessage = UnsafeUtil.getObject(message, offset);
                    hashCode = 53 * hashCode + submessage.hashCode();
                }
                break;
            }
            }
        }

        hashCode = hashCode * 53 + unknownFieldSchema.getFromMessage(message).hashCode();
        if(hasExtensions)
            hashCode = hashCode * 53 + extensionSchema.getExtensions(message).hashCode();
        return hashCode;
    }

    public void mergeFrom(Object message, Object other)
    {
        checkMutable(message);
        if(other == null)
            throw new NullPointerException();
        for(int i = 0; i < buffer.length; i += 3)
            mergeSingleField(message, other, i);

        SchemaUtil.mergeUnknownFields(unknownFieldSchema, message, other);
        if(hasExtensions)
            SchemaUtil.mergeExtensions(extensionSchema, message, other);
    }

    private void mergeSingleField(Object message, Object other, int pos)
    {
        int typeAndOffset = typeAndOffsetAt(pos);
        long offset = offset(typeAndOffset);
        int number = numberAt(pos);
        switch(type(typeAndOffset))
        {
        default:
            break;

        case 0: // '\0'
            if(isFieldPresent(other, pos))
            {
                UnsafeUtil.putDouble(message, offset, UnsafeUtil.getDouble(other, offset));
                setFieldPresent(message, pos);
            }
            break;

        case 1: // '\001'
            if(isFieldPresent(other, pos))
            {
                UnsafeUtil.putFloat(message, offset, UnsafeUtil.getFloat(other, offset));
                setFieldPresent(message, pos);
            }
            break;

        case 2: // '\002'
            if(isFieldPresent(other, pos))
            {
                UnsafeUtil.putLong(message, offset, UnsafeUtil.getLong(other, offset));
                setFieldPresent(message, pos);
            }
            break;

        case 3: // '\003'
            if(isFieldPresent(other, pos))
            {
                UnsafeUtil.putLong(message, offset, UnsafeUtil.getLong(other, offset));
                setFieldPresent(message, pos);
            }
            break;

        case 4: // '\004'
            if(isFieldPresent(other, pos))
            {
                UnsafeUtil.putInt(message, offset, UnsafeUtil.getInt(other, offset));
                setFieldPresent(message, pos);
            }
            break;

        case 5: // '\005'
            if(isFieldPresent(other, pos))
            {
                UnsafeUtil.putLong(message, offset, UnsafeUtil.getLong(other, offset));
                setFieldPresent(message, pos);
            }
            break;

        case 6: // '\006'
            if(isFieldPresent(other, pos))
            {
                UnsafeUtil.putInt(message, offset, UnsafeUtil.getInt(other, offset));
                setFieldPresent(message, pos);
            }
            break;

        case 7: // '\007'
            if(isFieldPresent(other, pos))
            {
                UnsafeUtil.putBoolean(message, offset, UnsafeUtil.getBoolean(other, offset));
                setFieldPresent(message, pos);
            }
            break;

        case 8: // '\b'
            if(isFieldPresent(other, pos))
            {
                UnsafeUtil.putObject(message, offset, UnsafeUtil.getObject(other, offset));
                setFieldPresent(message, pos);
            }
            break;

        case 9: // '\t'
            mergeMessage(message, other, pos);
            break;

        case 10: // '\n'
            if(isFieldPresent(other, pos))
            {
                UnsafeUtil.putObject(message, offset, UnsafeUtil.getObject(other, offset));
                setFieldPresent(message, pos);
            }
            break;

        case 11: // '\013'
            if(isFieldPresent(other, pos))
            {
                UnsafeUtil.putInt(message, offset, UnsafeUtil.getInt(other, offset));
                setFieldPresent(message, pos);
            }
            break;

        case 12: // '\f'
            if(isFieldPresent(other, pos))
            {
                UnsafeUtil.putInt(message, offset, UnsafeUtil.getInt(other, offset));
                setFieldPresent(message, pos);
            }
            break;

        case 13: // '\r'
            if(isFieldPresent(other, pos))
            {
                UnsafeUtil.putInt(message, offset, UnsafeUtil.getInt(other, offset));
                setFieldPresent(message, pos);
            }
            break;

        case 14: // '\016'
            if(isFieldPresent(other, pos))
            {
                UnsafeUtil.putLong(message, offset, UnsafeUtil.getLong(other, offset));
                setFieldPresent(message, pos);
            }
            break;

        case 15: // '\017'
            if(isFieldPresent(other, pos))
            {
                UnsafeUtil.putInt(message, offset, UnsafeUtil.getInt(other, offset));
                setFieldPresent(message, pos);
            }
            break;

        case 16: // '\020'
            if(isFieldPresent(other, pos))
            {
                UnsafeUtil.putLong(message, offset, UnsafeUtil.getLong(other, offset));
                setFieldPresent(message, pos);
            }
            break;

        case 17: // '\021'
            mergeMessage(message, other, pos);
            break;

        case 18: // '\022'
        case 19: // '\023'
        case 20: // '\024'
        case 21: // '\025'
        case 22: // '\026'
        case 23: // '\027'
        case 24: // '\030'
        case 25: // '\031'
        case 26: // '\032'
        case 27: // '\033'
        case 28: // '\034'
        case 29: // '\035'
        case 30: // '\036'
        case 31: // '\037'
        case 32: // ' '
        case 33: // '!'
        case 34: // '"'
        case 35: // '#'
        case 36: // '$'
        case 37: // '%'
        case 38: // '&'
        case 39: // '\''
        case 40: // '('
        case 41: // ')'
        case 42: // '*'
        case 43: // '+'
        case 44: // ','
        case 45: // '-'
        case 46: // '.'
        case 47: // '/'
        case 48: // '0'
        case 49: // '1'
            listFieldSchema.mergeListsAt(message, other, offset);
            break;

        case 50: // '2'
            SchemaUtil.mergeMap(mapFieldSchema, message, other, offset);
            break;

        case 51: // '3'
        case 52: // '4'
        case 53: // '5'
        case 54: // '6'
        case 55: // '7'
        case 56: // '8'
        case 57: // '9'
        case 58: // ':'
        case 59: // ';'
            if(isOneofPresent(other, number, pos))
            {
                UnsafeUtil.putObject(message, offset, UnsafeUtil.getObject(other, offset));
                setOneofPresent(message, number, pos);
            }
            break;

        case 60: // '<'
            mergeOneofMessage(message, other, pos);
            break;

        case 61: // '='
        case 62: // '>'
        case 63: // '?'
        case 64: // '@'
        case 65: // 'A'
        case 66: // 'B'
        case 67: // 'C'
            if(isOneofPresent(other, number, pos))
            {
                UnsafeUtil.putObject(message, offset, UnsafeUtil.getObject(other, offset));
                setOneofPresent(message, number, pos);
            }
            break;

        case 68: // 'D'
            mergeOneofMessage(message, other, pos);
            break;
        }
    }

    private void mergeMessage(Object targetParent, Object sourceParent, int pos)
    {
        if(!isFieldPresent(sourceParent, pos))
            return;
        int typeAndOffset = typeAndOffsetAt(pos);
        long offset = offset(typeAndOffset);
        Object source = UNSAFE.getObject(sourceParent, offset);
        if(source == null)
            throw new IllegalStateException((new StringBuilder()).append("Source subfield ").append(numberAt(pos)).append(" is present but null: ").append(sourceParent).toString());
        Schema fieldSchema = getMessageFieldSchema(pos);
        if(!isFieldPresent(targetParent, pos))
        {
            if(!isMutable(source))
            {
                UNSAFE.putObject(targetParent, offset, source);
            } else
            {
                Object copyOfSource = fieldSchema.newInstance();
                fieldSchema.mergeFrom(copyOfSource, source);
                UNSAFE.putObject(targetParent, offset, copyOfSource);
            }
            setFieldPresent(targetParent, pos);
            return;
        }
        Object target = UNSAFE.getObject(targetParent, offset);
        if(!isMutable(target))
        {
            Object newInstance = fieldSchema.newInstance();
            fieldSchema.mergeFrom(newInstance, target);
            UNSAFE.putObject(targetParent, offset, newInstance);
            target = newInstance;
        }
        fieldSchema.mergeFrom(target, source);
    }

    private void mergeOneofMessage(Object targetParent, Object sourceParent, int pos)
    {
        int number = numberAt(pos);
        if(!isOneofPresent(sourceParent, number, pos))
            return;
        long offset = offset(typeAndOffsetAt(pos));
        Object source = UNSAFE.getObject(sourceParent, offset);
        if(source == null)
            throw new IllegalStateException((new StringBuilder()).append("Source subfield ").append(numberAt(pos)).append(" is present but null: ").append(sourceParent).toString());
        Schema fieldSchema = getMessageFieldSchema(pos);
        if(!isOneofPresent(targetParent, number, pos))
        {
            if(!isMutable(source))
            {
                UNSAFE.putObject(targetParent, offset, source);
            } else
            {
                Object copyOfSource = fieldSchema.newInstance();
                fieldSchema.mergeFrom(copyOfSource, source);
                UNSAFE.putObject(targetParent, offset, copyOfSource);
            }
            setOneofPresent(targetParent, number, pos);
            return;
        }
        Object target = UNSAFE.getObject(targetParent, offset);
        if(!isMutable(target))
        {
            Object newInstance = fieldSchema.newInstance();
            fieldSchema.mergeFrom(newInstance, target);
            UNSAFE.putObject(targetParent, offset, newInstance);
            target = newInstance;
        }
        fieldSchema.mergeFrom(target, source);
    }

    public int getSerializedSize(Object message)
    {
        return proto3 ? getSerializedSizeProto3(message) : getSerializedSizeProto2(message);
    }

    private int getSerializedSizeProto2(Object message)
    {
        int size = 0;
        Unsafe unsafe = UNSAFE;
        int currentPresenceFieldOffset = 0xfffff;
        int currentPresenceField = 0;
        for(int i = 0; i < buffer.length; i += 3)
        {
            int typeAndOffset = typeAndOffsetAt(i);
            int number = numberAt(i);
            int fieldType = type(typeAndOffset);
            int presenceMaskAndOffset = 0;
            int presenceMask = 0;
            if(fieldType <= 17)
            {
                presenceMaskAndOffset = buffer[i + 2];
                int presenceFieldOffset = presenceMaskAndOffset & 0xfffff;
                presenceMask = 1 << (presenceMaskAndOffset >>> 20);
                if(presenceFieldOffset != currentPresenceFieldOffset)
                {
                    currentPresenceFieldOffset = presenceFieldOffset;
                    currentPresenceField = unsafe.getInt(message, presenceFieldOffset);
                }
            } else
            if(useCachedSizeField && fieldType >= FieldType.DOUBLE_LIST_PACKED.id() && fieldType <= FieldType.SINT64_LIST_PACKED.id())
                presenceMaskAndOffset = buffer[i + 2] & 0xfffff;
            long offset = offset(typeAndOffset);
            switch(fieldType)
            {
            default:
                break;

            case 0: // '\0'
            {
                if((currentPresenceField & presenceMask) != 0)
                    size += CodedOutputStream.computeDoubleSize(number, 0.0D);
                break;
            }

            case 1: // '\001'
            {
                if((currentPresenceField & presenceMask) != 0)
                    size += CodedOutputStream.computeFloatSize(number, 0.0F);
                break;
            }

            case 2: // '\002'
            {
                if((currentPresenceField & presenceMask) != 0)
                    size += CodedOutputStream.computeInt64Size(number, unsafe.getLong(message, offset));
                break;
            }

            case 3: // '\003'
            {
                if((currentPresenceField & presenceMask) != 0)
                    size += CodedOutputStream.computeUInt64Size(number, unsafe.getLong(message, offset));
                break;
            }

            case 4: // '\004'
            {
                if((currentPresenceField & presenceMask) != 0)
                    size += CodedOutputStream.computeInt32Size(number, unsafe.getInt(message, offset));
                break;
            }

            case 5: // '\005'
            {
                if((currentPresenceField & presenceMask) != 0)
                    size += CodedOutputStream.computeFixed64Size(number, 0L);
                break;
            }

            case 6: // '\006'
            {
                if((currentPresenceField & presenceMask) != 0)
                    size += CodedOutputStream.computeFixed32Size(number, 0);
                break;
            }

            case 7: // '\007'
            {
                if((currentPresenceField & presenceMask) != 0)
                    size += CodedOutputStream.computeBoolSize(number, true);
                break;
            }

            case 8: // '\b'
            {
                if((currentPresenceField & presenceMask) == 0)
                    break;
                Object value = unsafe.getObject(message, offset);
                if(value instanceof ByteString)
                    size += CodedOutputStream.computeBytesSize(number, (ByteString)value);
                else
                    size += CodedOutputStream.computeStringSize(number, (String)value);
                break;
            }

            case 9: // '\t'
            {
                if((currentPresenceField & presenceMask) != 0)
                {
                    Object value = unsafe.getObject(message, offset);
                    size += SchemaUtil.computeSizeMessage(number, value, getMessageFieldSchema(i));
                }
                break;
            }

            case 10: // '\n'
            {
                if((currentPresenceField & presenceMask) != 0)
                {
                    ByteString value = (ByteString)unsafe.getObject(message, offset);
                    size += CodedOutputStream.computeBytesSize(number, value);
                }
                break;
            }

            case 11: // '\013'
            {
                if((currentPresenceField & presenceMask) != 0)
                    size += CodedOutputStream.computeUInt32Size(number, unsafe.getInt(message, offset));
                break;
            }

            case 12: // '\f'
            {
                if((currentPresenceField & presenceMask) != 0)
                    size += CodedOutputStream.computeEnumSize(number, unsafe.getInt(message, offset));
                break;
            }

            case 13: // '\r'
            {
                if((currentPresenceField & presenceMask) != 0)
                    size += CodedOutputStream.computeSFixed32Size(number, 0);
                break;
            }

            case 14: // '\016'
            {
                if((currentPresenceField & presenceMask) != 0)
                    size += CodedOutputStream.computeSFixed64Size(number, 0L);
                break;
            }

            case 15: // '\017'
            {
                if((currentPresenceField & presenceMask) != 0)
                    size += CodedOutputStream.computeSInt32Size(number, unsafe.getInt(message, offset));
                break;
            }

            case 16: // '\020'
            {
                if((currentPresenceField & presenceMask) != 0)
                    size += CodedOutputStream.computeSInt64Size(number, unsafe.getLong(message, offset));
                break;
            }

            case 17: // '\021'
            {
                if((currentPresenceField & presenceMask) != 0)
                    size += CodedOutputStream.computeGroupSize(number, (MessageLite)unsafe.getObject(message, offset), getMessageFieldSchema(i));
                break;
            }

            case 18: // '\022'
            {
                size += SchemaUtil.computeSizeFixed64List(number, (List)unsafe.getObject(message, offset), false);
                break;
            }

            case 19: // '\023'
            {
                size += SchemaUtil.computeSizeFixed32List(number, (List)unsafe.getObject(message, offset), false);
                break;
            }

            case 20: // '\024'
            {
                size += SchemaUtil.computeSizeInt64List(number, (List)unsafe.getObject(message, offset), false);
                break;
            }

            case 21: // '\025'
            {
                size += SchemaUtil.computeSizeUInt64List(number, (List)unsafe.getObject(message, offset), false);
                break;
            }

            case 22: // '\026'
            {
                size += SchemaUtil.computeSizeInt32List(number, (List)unsafe.getObject(message, offset), false);
                break;
            }

            case 23: // '\027'
            {
                size += SchemaUtil.computeSizeFixed64List(number, (List)unsafe.getObject(message, offset), false);
                break;
            }

            case 24: // '\030'
            {
                size += SchemaUtil.computeSizeFixed32List(number, (List)unsafe.getObject(message, offset), false);
                break;
            }

            case 25: // '\031'
            {
                size += SchemaUtil.computeSizeBoolList(number, (List)unsafe.getObject(message, offset), false);
                break;
            }

            case 26: // '\032'
            {
                size += SchemaUtil.computeSizeStringList(number, (List)unsafe.getObject(message, offset));
                break;
            }

            case 27: // '\033'
            {
                size += SchemaUtil.computeSizeMessageList(number, (List)unsafe.getObject(message, offset), getMessageFieldSchema(i));
                break;
            }

            case 28: // '\034'
            {
                size += SchemaUtil.computeSizeByteStringList(number, (List)unsafe.getObject(message, offset));
                break;
            }

            case 29: // '\035'
            {
                size += SchemaUtil.computeSizeUInt32List(number, (List)unsafe.getObject(message, offset), false);
                break;
            }

            case 30: // '\036'
            {
                size += SchemaUtil.computeSizeEnumList(number, (List)unsafe.getObject(message, offset), false);
                break;
            }

            case 31: // '\037'
            {
                size += SchemaUtil.computeSizeFixed32List(number, (List)unsafe.getObject(message, offset), false);
                break;
            }

            case 32: // ' '
            {
                size += SchemaUtil.computeSizeFixed64List(number, (List)unsafe.getObject(message, offset), false);
                break;
            }

            case 33: // '!'
            {
                size += SchemaUtil.computeSizeSInt32List(number, (List)unsafe.getObject(message, offset), false);
                break;
            }

            case 34: // '"'
            {
                size += SchemaUtil.computeSizeSInt64List(number, (List)unsafe.getObject(message, offset), false);
                break;
            }

            case 35: // '#'
            {
                int fieldSize = SchemaUtil.computeSizeFixed64ListNoTag((List)unsafe.getObject(message, offset));
                if(fieldSize <= 0)
                    break;
                if(useCachedSizeField)
                    unsafe.putInt(message, presenceMaskAndOffset, fieldSize);
                size += CodedOutputStream.computeTagSize(number) + CodedOutputStream.computeUInt32SizeNoTag(fieldSize) + fieldSize;
                break;
            }

            case 36: // '$'
            {
                int fieldSize = SchemaUtil.computeSizeFixed32ListNoTag((List)unsafe.getObject(message, offset));
                if(fieldSize <= 0)
                    break;
                if(useCachedSizeField)
                    unsafe.putInt(message, presenceMaskAndOffset, fieldSize);
                size += CodedOutputStream.computeTagSize(number) + CodedOutputStream.computeUInt32SizeNoTag(fieldSize) + fieldSize;
                break;
            }

            case 37: // '%'
            {
                int fieldSize = SchemaUtil.computeSizeInt64ListNoTag((List)unsafe.getObject(message, offset));
                if(fieldSize <= 0)
                    break;
                if(useCachedSizeField)
                    unsafe.putInt(message, presenceMaskAndOffset, fieldSize);
                size += CodedOutputStream.computeTagSize(number) + CodedOutputStream.computeUInt32SizeNoTag(fieldSize) + fieldSize;
                break;
            }

            case 38: // '&'
            {
                int fieldSize = SchemaUtil.computeSizeUInt64ListNoTag((List)unsafe.getObject(message, offset));
                if(fieldSize <= 0)
                    break;
                if(useCachedSizeField)
                    unsafe.putInt(message, presenceMaskAndOffset, fieldSize);
                size += CodedOutputStream.computeTagSize(number) + CodedOutputStream.computeUInt32SizeNoTag(fieldSize) + fieldSize;
                break;
            }

            case 39: // '\''
            {
                int fieldSize = SchemaUtil.computeSizeInt32ListNoTag((List)unsafe.getObject(message, offset));
                if(fieldSize <= 0)
                    break;
                if(useCachedSizeField)
                    unsafe.putInt(message, presenceMaskAndOffset, fieldSize);
                size += CodedOutputStream.computeTagSize(number) + CodedOutputStream.computeUInt32SizeNoTag(fieldSize) + fieldSize;
                break;
            }

            case 40: // '('
            {
                int fieldSize = SchemaUtil.computeSizeFixed64ListNoTag((List)unsafe.getObject(message, offset));
                if(fieldSize <= 0)
                    break;
                if(useCachedSizeField)
                    unsafe.putInt(message, presenceMaskAndOffset, fieldSize);
                size += CodedOutputStream.computeTagSize(number) + CodedOutputStream.computeUInt32SizeNoTag(fieldSize) + fieldSize;
                break;
            }

            case 41: // ')'
            {
                int fieldSize = SchemaUtil.computeSizeFixed32ListNoTag((List)unsafe.getObject(message, offset));
                if(fieldSize <= 0)
                    break;
                if(useCachedSizeField)
                    unsafe.putInt(message, presenceMaskAndOffset, fieldSize);
                size += CodedOutputStream.computeTagSize(number) + CodedOutputStream.computeUInt32SizeNoTag(fieldSize) + fieldSize;
                break;
            }

            case 42: // '*'
            {
                int fieldSize = SchemaUtil.computeSizeBoolListNoTag((List)unsafe.getObject(message, offset));
                if(fieldSize <= 0)
                    break;
                if(useCachedSizeField)
                    unsafe.putInt(message, presenceMaskAndOffset, fieldSize);
                size += CodedOutputStream.computeTagSize(number) + CodedOutputStream.computeUInt32SizeNoTag(fieldSize) + fieldSize;
                break;
            }

            case 43: // '+'
            {
                int fieldSize = SchemaUtil.computeSizeUInt32ListNoTag((List)unsafe.getObject(message, offset));
                if(fieldSize <= 0)
                    break;
                if(useCachedSizeField)
                    unsafe.putInt(message, presenceMaskAndOffset, fieldSize);
                size += CodedOutputStream.computeTagSize(number) + CodedOutputStream.computeUInt32SizeNoTag(fieldSize) + fieldSize;
                break;
            }

            case 44: // ','
            {
                int fieldSize = SchemaUtil.computeSizeEnumListNoTag((List)unsafe.getObject(message, offset));
                if(fieldSize <= 0)
                    break;
                if(useCachedSizeField)
                    unsafe.putInt(message, presenceMaskAndOffset, fieldSize);
                size += CodedOutputStream.computeTagSize(number) + CodedOutputStream.computeUInt32SizeNoTag(fieldSize) + fieldSize;
                break;
            }

            case 45: // '-'
            {
                int fieldSize = SchemaUtil.computeSizeFixed32ListNoTag((List)unsafe.getObject(message, offset));
                if(fieldSize <= 0)
                    break;
                if(useCachedSizeField)
                    unsafe.putInt(message, presenceMaskAndOffset, fieldSize);
                size += CodedOutputStream.computeTagSize(number) + CodedOutputStream.computeUInt32SizeNoTag(fieldSize) + fieldSize;
                break;
            }

            case 46: // '.'
            {
                int fieldSize = SchemaUtil.computeSizeFixed64ListNoTag((List)unsafe.getObject(message, offset));
                if(fieldSize <= 0)
                    break;
                if(useCachedSizeField)
                    unsafe.putInt(message, presenceMaskAndOffset, fieldSize);
                size += CodedOutputStream.computeTagSize(number) + CodedOutputStream.computeUInt32SizeNoTag(fieldSize) + fieldSize;
                break;
            }

            case 47: // '/'
            {
                int fieldSize = SchemaUtil.computeSizeSInt32ListNoTag((List)unsafe.getObject(message, offset));
                if(fieldSize <= 0)
                    break;
                if(useCachedSizeField)
                    unsafe.putInt(message, presenceMaskAndOffset, fieldSize);
                size += CodedOutputStream.computeTagSize(number) + CodedOutputStream.computeUInt32SizeNoTag(fieldSize) + fieldSize;
                break;
            }

            case 48: // '0'
            {
                int fieldSize = SchemaUtil.computeSizeSInt64ListNoTag((List)unsafe.getObject(message, offset));
                if(fieldSize <= 0)
                    break;
                if(useCachedSizeField)
                    unsafe.putInt(message, presenceMaskAndOffset, fieldSize);
                size += CodedOutputStream.computeTagSize(number) + CodedOutputStream.computeUInt32SizeNoTag(fieldSize) + fieldSize;
                break;
            }

            case 49: // '1'
            {
                size += SchemaUtil.computeSizeGroupList(number, (List)unsafe.getObject(message, offset), getMessageFieldSchema(i));
                break;
            }

            case 50: // '2'
            {
                size += mapFieldSchema.getSerializedSize(number, unsafe.getObject(message, offset), getMapFieldDefaultEntry(i));
                break;
            }

            case 51: // '3'
            {
                if(isOneofPresent(message, number, i))
                    size += CodedOutputStream.computeDoubleSize(number, 0.0D);
                break;
            }

            case 52: // '4'
            {
                if(isOneofPresent(message, number, i))
                    size += CodedOutputStream.computeFloatSize(number, 0.0F);
                break;
            }

            case 53: // '5'
            {
                if(isOneofPresent(message, number, i))
                    size += CodedOutputStream.computeInt64Size(number, oneofLongAt(message, offset));
                break;
            }

            case 54: // '6'
            {
                if(isOneofPresent(message, number, i))
                    size += CodedOutputStream.computeUInt64Size(number, oneofLongAt(message, offset));
                break;
            }

            case 55: // '7'
            {
                if(isOneofPresent(message, number, i))
                    size += CodedOutputStream.computeInt32Size(number, oneofIntAt(message, offset));
                break;
            }

            case 56: // '8'
            {
                if(isOneofPresent(message, number, i))
                    size += CodedOutputStream.computeFixed64Size(number, 0L);
                break;
            }

            case 57: // '9'
            {
                if(isOneofPresent(message, number, i))
                    size += CodedOutputStream.computeFixed32Size(number, 0);
                break;
            }

            case 58: // ':'
            {
                if(isOneofPresent(message, number, i))
                    size += CodedOutputStream.computeBoolSize(number, true);
                break;
            }

            case 59: // ';'
            {
                if(!isOneofPresent(message, number, i))
                    break;
                Object value = unsafe.getObject(message, offset);
                if(value instanceof ByteString)
                    size += CodedOutputStream.computeBytesSize(number, (ByteString)value);
                else
                    size += CodedOutputStream.computeStringSize(number, (String)value);
                break;
            }

            case 60: // '<'
            {
                if(isOneofPresent(message, number, i))
                {
                    Object value = unsafe.getObject(message, offset);
                    size += SchemaUtil.computeSizeMessage(number, value, getMessageFieldSchema(i));
                }
                break;
            }

            case 61: // '='
            {
                if(isOneofPresent(message, number, i))
                    size += CodedOutputStream.computeBytesSize(number, (ByteString)unsafe.getObject(message, offset));
                break;
            }

            case 62: // '>'
            {
                if(isOneofPresent(message, number, i))
                    size += CodedOutputStream.computeUInt32Size(number, oneofIntAt(message, offset));
                break;
            }

            case 63: // '?'
            {
                if(isOneofPresent(message, number, i))
                    size += CodedOutputStream.computeEnumSize(number, oneofIntAt(message, offset));
                break;
            }

            case 64: // '@'
            {
                if(isOneofPresent(message, number, i))
                    size += CodedOutputStream.computeSFixed32Size(number, 0);
                break;
            }

            case 65: // 'A'
            {
                if(isOneofPresent(message, number, i))
                    size += CodedOutputStream.computeSFixed64Size(number, 0L);
                break;
            }

            case 66: // 'B'
            {
                if(isOneofPresent(message, number, i))
                    size += CodedOutputStream.computeSInt32Size(number, oneofIntAt(message, offset));
                break;
            }

            case 67: // 'C'
            {
                if(isOneofPresent(message, number, i))
                    size += CodedOutputStream.computeSInt64Size(number, oneofLongAt(message, offset));
                break;
            }

            case 68: // 'D'
            {
                if(isOneofPresent(message, number, i))
                    size += CodedOutputStream.computeGroupSize(number, (MessageLite)unsafe.getObject(message, offset), getMessageFieldSchema(i));
                break;
            }
            }
        }

        size += getUnknownFieldsSerializedSize(unknownFieldSchema, message);
        if(hasExtensions)
            size += extensionSchema.getExtensions(message).getSerializedSize();
        return size;
    }

    private int getSerializedSizeProto3(Object message)
    {
        Unsafe unsafe = UNSAFE;
        int size = 0;
        for(int i = 0; i < buffer.length; i += 3)
        {
            int typeAndOffset = typeAndOffsetAt(i);
            int fieldType = type(typeAndOffset);
            int number = numberAt(i);
            long offset = offset(typeAndOffset);
            int cachedSizeOffset = fieldType < FieldType.DOUBLE_LIST_PACKED.id() || fieldType > FieldType.SINT64_LIST_PACKED.id() ? 0 : buffer[i + 2] & 0xfffff;
            switch(fieldType)
            {
            default:
                break;

            case 0: // '\0'
            {
                if(isFieldPresent(message, i))
                    size += CodedOutputStream.computeDoubleSize(number, 0.0D);
                break;
            }

            case 1: // '\001'
            {
                if(isFieldPresent(message, i))
                    size += CodedOutputStream.computeFloatSize(number, 0.0F);
                break;
            }

            case 2: // '\002'
            {
                if(isFieldPresent(message, i))
                    size += CodedOutputStream.computeInt64Size(number, UnsafeUtil.getLong(message, offset));
                break;
            }

            case 3: // '\003'
            {
                if(isFieldPresent(message, i))
                    size += CodedOutputStream.computeUInt64Size(number, UnsafeUtil.getLong(message, offset));
                break;
            }

            case 4: // '\004'
            {
                if(isFieldPresent(message, i))
                    size += CodedOutputStream.computeInt32Size(number, UnsafeUtil.getInt(message, offset));
                break;
            }

            case 5: // '\005'
            {
                if(isFieldPresent(message, i))
                    size += CodedOutputStream.computeFixed64Size(number, 0L);
                break;
            }

            case 6: // '\006'
            {
                if(isFieldPresent(message, i))
                    size += CodedOutputStream.computeFixed32Size(number, 0);
                break;
            }

            case 7: // '\007'
            {
                if(isFieldPresent(message, i))
                    size += CodedOutputStream.computeBoolSize(number, true);
                break;
            }

            case 8: // '\b'
            {
                if(!isFieldPresent(message, i))
                    break;
                Object value = UnsafeUtil.getObject(message, offset);
                if(value instanceof ByteString)
                    size += CodedOutputStream.computeBytesSize(number, (ByteString)value);
                else
                    size += CodedOutputStream.computeStringSize(number, (String)value);
                break;
            }

            case 9: // '\t'
            {
                if(isFieldPresent(message, i))
                {
                    Object value = UnsafeUtil.getObject(message, offset);
                    size += SchemaUtil.computeSizeMessage(number, value, getMessageFieldSchema(i));
                }
                break;
            }

            case 10: // '\n'
            {
                if(isFieldPresent(message, i))
                {
                    ByteString value = (ByteString)UnsafeUtil.getObject(message, offset);
                    size += CodedOutputStream.computeBytesSize(number, value);
                }
                break;
            }

            case 11: // '\013'
            {
                if(isFieldPresent(message, i))
                    size += CodedOutputStream.computeUInt32Size(number, UnsafeUtil.getInt(message, offset));
                break;
            }

            case 12: // '\f'
            {
                if(isFieldPresent(message, i))
                    size += CodedOutputStream.computeEnumSize(number, UnsafeUtil.getInt(message, offset));
                break;
            }

            case 13: // '\r'
            {
                if(isFieldPresent(message, i))
                    size += CodedOutputStream.computeSFixed32Size(number, 0);
                break;
            }

            case 14: // '\016'
            {
                if(isFieldPresent(message, i))
                    size += CodedOutputStream.computeSFixed64Size(number, 0L);
                break;
            }

            case 15: // '\017'
            {
                if(isFieldPresent(message, i))
                    size += CodedOutputStream.computeSInt32Size(number, UnsafeUtil.getInt(message, offset));
                break;
            }

            case 16: // '\020'
            {
                if(isFieldPresent(message, i))
                    size += CodedOutputStream.computeSInt64Size(number, UnsafeUtil.getLong(message, offset));
                break;
            }

            case 17: // '\021'
            {
                if(isFieldPresent(message, i))
                    size += CodedOutputStream.computeGroupSize(number, (MessageLite)UnsafeUtil.getObject(message, offset), getMessageFieldSchema(i));
                break;
            }

            case 18: // '\022'
            {
                size += SchemaUtil.computeSizeFixed64List(number, listAt(message, offset), false);
                break;
            }

            case 19: // '\023'
            {
                size += SchemaUtil.computeSizeFixed32List(number, listAt(message, offset), false);
                break;
            }

            case 20: // '\024'
            {
                size += SchemaUtil.computeSizeInt64List(number, listAt(message, offset), false);
                break;
            }

            case 21: // '\025'
            {
                size += SchemaUtil.computeSizeUInt64List(number, listAt(message, offset), false);
                break;
            }

            case 22: // '\026'
            {
                size += SchemaUtil.computeSizeInt32List(number, listAt(message, offset), false);
                break;
            }

            case 23: // '\027'
            {
                size += SchemaUtil.computeSizeFixed64List(number, listAt(message, offset), false);
                break;
            }

            case 24: // '\030'
            {
                size += SchemaUtil.computeSizeFixed32List(number, listAt(message, offset), false);
                break;
            }

            case 25: // '\031'
            {
                size += SchemaUtil.computeSizeBoolList(number, listAt(message, offset), false);
                break;
            }

            case 26: // '\032'
            {
                size += SchemaUtil.computeSizeStringList(number, listAt(message, offset));
                break;
            }

            case 27: // '\033'
            {
                size += SchemaUtil.computeSizeMessageList(number, listAt(message, offset), getMessageFieldSchema(i));
                break;
            }

            case 28: // '\034'
            {
                size += SchemaUtil.computeSizeByteStringList(number, listAt(message, offset));
                break;
            }

            case 29: // '\035'
            {
                size += SchemaUtil.computeSizeUInt32List(number, listAt(message, offset), false);
                break;
            }

            case 30: // '\036'
            {
                size += SchemaUtil.computeSizeEnumList(number, listAt(message, offset), false);
                break;
            }

            case 31: // '\037'
            {
                size += SchemaUtil.computeSizeFixed32List(number, listAt(message, offset), false);
                break;
            }

            case 32: // ' '
            {
                size += SchemaUtil.computeSizeFixed64List(number, listAt(message, offset), false);
                break;
            }

            case 33: // '!'
            {
                size += SchemaUtil.computeSizeSInt32List(number, listAt(message, offset), false);
                break;
            }

            case 34: // '"'
            {
                size += SchemaUtil.computeSizeSInt64List(number, listAt(message, offset), false);
                break;
            }

            case 35: // '#'
            {
                int fieldSize = SchemaUtil.computeSizeFixed64ListNoTag((List)unsafe.getObject(message, offset));
                if(fieldSize <= 0)
                    break;
                if(useCachedSizeField)
                    unsafe.putInt(message, cachedSizeOffset, fieldSize);
                size += CodedOutputStream.computeTagSize(number) + CodedOutputStream.computeUInt32SizeNoTag(fieldSize) + fieldSize;
                break;
            }

            case 36: // '$'
            {
                int fieldSize = SchemaUtil.computeSizeFixed32ListNoTag((List)unsafe.getObject(message, offset));
                if(fieldSize <= 0)
                    break;
                if(useCachedSizeField)
                    unsafe.putInt(message, cachedSizeOffset, fieldSize);
                size += CodedOutputStream.computeTagSize(number) + CodedOutputStream.computeUInt32SizeNoTag(fieldSize) + fieldSize;
                break;
            }

            case 37: // '%'
            {
                int fieldSize = SchemaUtil.computeSizeInt64ListNoTag((List)unsafe.getObject(message, offset));
                if(fieldSize <= 0)
                    break;
                if(useCachedSizeField)
                    unsafe.putInt(message, cachedSizeOffset, fieldSize);
                size += CodedOutputStream.computeTagSize(number) + CodedOutputStream.computeUInt32SizeNoTag(fieldSize) + fieldSize;
                break;
            }

            case 38: // '&'
            {
                int fieldSize = SchemaUtil.computeSizeUInt64ListNoTag((List)unsafe.getObject(message, offset));
                if(fieldSize <= 0)
                    break;
                if(useCachedSizeField)
                    unsafe.putInt(message, cachedSizeOffset, fieldSize);
                size += CodedOutputStream.computeTagSize(number) + CodedOutputStream.computeUInt32SizeNoTag(fieldSize) + fieldSize;
                break;
            }

            case 39: // '\''
            {
                int fieldSize = SchemaUtil.computeSizeInt32ListNoTag((List)unsafe.getObject(message, offset));
                if(fieldSize <= 0)
                    break;
                if(useCachedSizeField)
                    unsafe.putInt(message, cachedSizeOffset, fieldSize);
                size += CodedOutputStream.computeTagSize(number) + CodedOutputStream.computeUInt32SizeNoTag(fieldSize) + fieldSize;
                break;
            }

            case 40: // '('
            {
                int fieldSize = SchemaUtil.computeSizeFixed64ListNoTag((List)unsafe.getObject(message, offset));
                if(fieldSize <= 0)
                    break;
                if(useCachedSizeField)
                    unsafe.putInt(message, cachedSizeOffset, fieldSize);
                size += CodedOutputStream.computeTagSize(number) + CodedOutputStream.computeUInt32SizeNoTag(fieldSize) + fieldSize;
                break;
            }

            case 41: // ')'
            {
                int fieldSize = SchemaUtil.computeSizeFixed32ListNoTag((List)unsafe.getObject(message, offset));
                if(fieldSize <= 0)
                    break;
                if(useCachedSizeField)
                    unsafe.putInt(message, cachedSizeOffset, fieldSize);
                size += CodedOutputStream.computeTagSize(number) + CodedOutputStream.computeUInt32SizeNoTag(fieldSize) + fieldSize;
                break;
            }

            case 42: // '*'
            {
                int fieldSize = SchemaUtil.computeSizeBoolListNoTag((List)unsafe.getObject(message, offset));
                if(fieldSize <= 0)
                    break;
                if(useCachedSizeField)
                    unsafe.putInt(message, cachedSizeOffset, fieldSize);
                size += CodedOutputStream.computeTagSize(number) + CodedOutputStream.computeUInt32SizeNoTag(fieldSize) + fieldSize;
                break;
            }

            case 43: // '+'
            {
                int fieldSize = SchemaUtil.computeSizeUInt32ListNoTag((List)unsafe.getObject(message, offset));
                if(fieldSize <= 0)
                    break;
                if(useCachedSizeField)
                    unsafe.putInt(message, cachedSizeOffset, fieldSize);
                size += CodedOutputStream.computeTagSize(number) + CodedOutputStream.computeUInt32SizeNoTag(fieldSize) + fieldSize;
                break;
            }

            case 44: // ','
            {
                int fieldSize = SchemaUtil.computeSizeEnumListNoTag((List)unsafe.getObject(message, offset));
                if(fieldSize <= 0)
                    break;
                if(useCachedSizeField)
                    unsafe.putInt(message, cachedSizeOffset, fieldSize);
                size += CodedOutputStream.computeTagSize(number) + CodedOutputStream.computeUInt32SizeNoTag(fieldSize) + fieldSize;
                break;
            }

            case 45: // '-'
            {
                int fieldSize = SchemaUtil.computeSizeFixed32ListNoTag((List)unsafe.getObject(message, offset));
                if(fieldSize <= 0)
                    break;
                if(useCachedSizeField)
                    unsafe.putInt(message, cachedSizeOffset, fieldSize);
                size += CodedOutputStream.computeTagSize(number) + CodedOutputStream.computeUInt32SizeNoTag(fieldSize) + fieldSize;
                break;
            }

            case 46: // '.'
            {
                int fieldSize = SchemaUtil.computeSizeFixed64ListNoTag((List)unsafe.getObject(message, offset));
                if(fieldSize <= 0)
                    break;
                if(useCachedSizeField)
                    unsafe.putInt(message, cachedSizeOffset, fieldSize);
                size += CodedOutputStream.computeTagSize(number) + CodedOutputStream.computeUInt32SizeNoTag(fieldSize) + fieldSize;
                break;
            }

            case 47: // '/'
            {
                int fieldSize = SchemaUtil.computeSizeSInt32ListNoTag((List)unsafe.getObject(message, offset));
                if(fieldSize <= 0)
                    break;
                if(useCachedSizeField)
                    unsafe.putInt(message, cachedSizeOffset, fieldSize);
                size += CodedOutputStream.computeTagSize(number) + CodedOutputStream.computeUInt32SizeNoTag(fieldSize) + fieldSize;
                break;
            }

            case 48: // '0'
            {
                int fieldSize = SchemaUtil.computeSizeSInt64ListNoTag((List)unsafe.getObject(message, offset));
                if(fieldSize <= 0)
                    break;
                if(useCachedSizeField)
                    unsafe.putInt(message, cachedSizeOffset, fieldSize);
                size += CodedOutputStream.computeTagSize(number) + CodedOutputStream.computeUInt32SizeNoTag(fieldSize) + fieldSize;
                break;
            }

            case 49: // '1'
            {
                size += SchemaUtil.computeSizeGroupList(number, listAt(message, offset), getMessageFieldSchema(i));
                break;
            }

            case 50: // '2'
            {
                size += mapFieldSchema.getSerializedSize(number, UnsafeUtil.getObject(message, offset), getMapFieldDefaultEntry(i));
                break;
            }

            case 51: // '3'
            {
                if(isOneofPresent(message, number, i))
                    size += CodedOutputStream.computeDoubleSize(number, 0.0D);
                break;
            }

            case 52: // '4'
            {
                if(isOneofPresent(message, number, i))
                    size += CodedOutputStream.computeFloatSize(number, 0.0F);
                break;
            }

            case 53: // '5'
            {
                if(isOneofPresent(message, number, i))
                    size += CodedOutputStream.computeInt64Size(number, oneofLongAt(message, offset));
                break;
            }

            case 54: // '6'
            {
                if(isOneofPresent(message, number, i))
                    size += CodedOutputStream.computeUInt64Size(number, oneofLongAt(message, offset));
                break;
            }

            case 55: // '7'
            {
                if(isOneofPresent(message, number, i))
                    size += CodedOutputStream.computeInt32Size(number, oneofIntAt(message, offset));
                break;
            }

            case 56: // '8'
            {
                if(isOneofPresent(message, number, i))
                    size += CodedOutputStream.computeFixed64Size(number, 0L);
                break;
            }

            case 57: // '9'
            {
                if(isOneofPresent(message, number, i))
                    size += CodedOutputStream.computeFixed32Size(number, 0);
                break;
            }

            case 58: // ':'
            {
                if(isOneofPresent(message, number, i))
                    size += CodedOutputStream.computeBoolSize(number, true);
                break;
            }

            case 59: // ';'
            {
                if(!isOneofPresent(message, number, i))
                    break;
                Object value = UnsafeUtil.getObject(message, offset);
                if(value instanceof ByteString)
                    size += CodedOutputStream.computeBytesSize(number, (ByteString)value);
                else
                    size += CodedOutputStream.computeStringSize(number, (String)value);
                break;
            }

            case 60: // '<'
            {
                if(isOneofPresent(message, number, i))
                {
                    Object value = UnsafeUtil.getObject(message, offset);
                    size += SchemaUtil.computeSizeMessage(number, value, getMessageFieldSchema(i));
                }
                break;
            }

            case 61: // '='
            {
                if(isOneofPresent(message, number, i))
                    size += CodedOutputStream.computeBytesSize(number, (ByteString)UnsafeUtil.getObject(message, offset));
                break;
            }

            case 62: // '>'
            {
                if(isOneofPresent(message, number, i))
                    size += CodedOutputStream.computeUInt32Size(number, oneofIntAt(message, offset));
                break;
            }

            case 63: // '?'
            {
                if(isOneofPresent(message, number, i))
                    size += CodedOutputStream.computeEnumSize(number, oneofIntAt(message, offset));
                break;
            }

            case 64: // '@'
            {
                if(isOneofPresent(message, number, i))
                    size += CodedOutputStream.computeSFixed32Size(number, 0);
                break;
            }

            case 65: // 'A'
            {
                if(isOneofPresent(message, number, i))
                    size += CodedOutputStream.computeSFixed64Size(number, 0L);
                break;
            }

            case 66: // 'B'
            {
                if(isOneofPresent(message, number, i))
                    size += CodedOutputStream.computeSInt32Size(number, oneofIntAt(message, offset));
                break;
            }

            case 67: // 'C'
            {
                if(isOneofPresent(message, number, i))
                    size += CodedOutputStream.computeSInt64Size(number, oneofLongAt(message, offset));
                break;
            }

            case 68: // 'D'
            {
                if(isOneofPresent(message, number, i))
                    size += CodedOutputStream.computeGroupSize(number, (MessageLite)UnsafeUtil.getObject(message, offset), getMessageFieldSchema(i));
                break;
            }
            }
        }

        size += getUnknownFieldsSerializedSize(unknownFieldSchema, message);
        return size;
    }

    private int getUnknownFieldsSerializedSize(UnknownFieldSchema schema, Object message)
    {
        Object unknowns = schema.getFromMessage(message);
        return schema.getSerializedSize(unknowns);
    }

    private static List listAt(Object message, long offset)
    {
        return (List)UnsafeUtil.getObject(message, offset);
    }

    public void writeTo(Object message, Writer writer)
        throws IOException
    {
        if(writer.fieldOrder() == Writer.FieldOrder.DESCENDING)
            writeFieldsInDescendingOrder(message, writer);
        else
        if(proto3)
            writeFieldsInAscendingOrderProto3(message, writer);
        else
            writeFieldsInAscendingOrderProto2(message, writer);
    }

    private void writeFieldsInAscendingOrderProto2(Object message, Writer writer)
        throws IOException
    {
        Iterator extensionIterator = null;
        java.util.Map.Entry nextExtension = null;
        if(hasExtensions)
        {
            FieldSet extensions = extensionSchema.getExtensions(message);
            if(!extensions.isEmpty())
            {
                extensionIterator = extensions.iterator();
                nextExtension = (java.util.Map.Entry)extensionIterator.next();
            }
        }
        int currentPresenceFieldOffset = 0xfffff;
        int currentPresenceField = 0;
        int bufferLength = buffer.length;
        Unsafe unsafe = UNSAFE;
        for(int pos = 0; pos < bufferLength; pos += 3)
        {
            int typeAndOffset = typeAndOffsetAt(pos);
            int number = numberAt(pos);
            int fieldType = type(typeAndOffset);
            int presenceMaskAndOffset = 0;
            int presenceMask = 0;
            if(fieldType <= 17)
            {
                presenceMaskAndOffset = buffer[pos + 2];
                int presenceFieldOffset = presenceMaskAndOffset & 0xfffff;
                if(presenceFieldOffset != currentPresenceFieldOffset)
                {
                    currentPresenceFieldOffset = presenceFieldOffset;
                    currentPresenceField = unsafe.getInt(message, presenceFieldOffset);
                }
                presenceMask = 1 << (presenceMaskAndOffset >>> 20);
            }
            for(; nextExtension != null && extensionSchema.extensionNumber(nextExtension) <= number; nextExtension = extensionIterator.hasNext() ? (java.util.Map.Entry)extensionIterator.next() : null)
                extensionSchema.serializeExtension(writer, nextExtension);

            long offset = offset(typeAndOffset);
            switch(fieldType)
            {
            default:
                break;

            case 0: // '\0'
                if((currentPresenceField & presenceMask) != 0)
                    writer.writeDouble(number, doubleAt(message, offset));
                break;

            case 1: // '\001'
                if((currentPresenceField & presenceMask) != 0)
                    writer.writeFloat(number, floatAt(message, offset));
                break;

            case 2: // '\002'
                if((currentPresenceField & presenceMask) != 0)
                    writer.writeInt64(number, unsafe.getLong(message, offset));
                break;

            case 3: // '\003'
                if((currentPresenceField & presenceMask) != 0)
                    writer.writeUInt64(number, unsafe.getLong(message, offset));
                break;

            case 4: // '\004'
                if((currentPresenceField & presenceMask) != 0)
                    writer.writeInt32(number, unsafe.getInt(message, offset));
                break;

            case 5: // '\005'
                if((currentPresenceField & presenceMask) != 0)
                    writer.writeFixed64(number, unsafe.getLong(message, offset));
                break;

            case 6: // '\006'
                if((currentPresenceField & presenceMask) != 0)
                    writer.writeFixed32(number, unsafe.getInt(message, offset));
                break;

            case 7: // '\007'
                if((currentPresenceField & presenceMask) != 0)
                    writer.writeBool(number, booleanAt(message, offset));
                break;

            case 8: // '\b'
                if((currentPresenceField & presenceMask) != 0)
                    writeString(number, unsafe.getObject(message, offset), writer);
                break;

            case 9: // '\t'
                if((currentPresenceField & presenceMask) != 0)
                {
                    Object value = unsafe.getObject(message, offset);
                    writer.writeMessage(number, value, getMessageFieldSchema(pos));
                }
                break;

            case 10: // '\n'
                if((currentPresenceField & presenceMask) != 0)
                    writer.writeBytes(number, (ByteString)unsafe.getObject(message, offset));
                break;

            case 11: // '\013'
                if((currentPresenceField & presenceMask) != 0)
                    writer.writeUInt32(number, unsafe.getInt(message, offset));
                break;

            case 12: // '\f'
                if((currentPresenceField & presenceMask) != 0)
                    writer.writeEnum(number, unsafe.getInt(message, offset));
                break;

            case 13: // '\r'
                if((currentPresenceField & presenceMask) != 0)
                    writer.writeSFixed32(number, unsafe.getInt(message, offset));
                break;

            case 14: // '\016'
                if((currentPresenceField & presenceMask) != 0)
                    writer.writeSFixed64(number, unsafe.getLong(message, offset));
                break;

            case 15: // '\017'
                if((currentPresenceField & presenceMask) != 0)
                    writer.writeSInt32(number, unsafe.getInt(message, offset));
                break;

            case 16: // '\020'
                if((currentPresenceField & presenceMask) != 0)
                    writer.writeSInt64(number, unsafe.getLong(message, offset));
                break;

            case 17: // '\021'
                if((currentPresenceField & presenceMask) != 0)
                    writer.writeGroup(number, unsafe.getObject(message, offset), getMessageFieldSchema(pos));
                break;

            case 18: // '\022'
                SchemaUtil.writeDoubleList(numberAt(pos), (List)unsafe.getObject(message, offset), writer, false);
                break;

            case 19: // '\023'
                SchemaUtil.writeFloatList(numberAt(pos), (List)unsafe.getObject(message, offset), writer, false);
                break;

            case 20: // '\024'
                SchemaUtil.writeInt64List(numberAt(pos), (List)unsafe.getObject(message, offset), writer, false);
                break;

            case 21: // '\025'
                SchemaUtil.writeUInt64List(numberAt(pos), (List)unsafe.getObject(message, offset), writer, false);
                break;

            case 22: // '\026'
                SchemaUtil.writeInt32List(numberAt(pos), (List)unsafe.getObject(message, offset), writer, false);
                break;

            case 23: // '\027'
                SchemaUtil.writeFixed64List(numberAt(pos), (List)unsafe.getObject(message, offset), writer, false);
                break;

            case 24: // '\030'
                SchemaUtil.writeFixed32List(numberAt(pos), (List)unsafe.getObject(message, offset), writer, false);
                break;

            case 25: // '\031'
                SchemaUtil.writeBoolList(numberAt(pos), (List)unsafe.getObject(message, offset), writer, false);
                break;

            case 26: // '\032'
                SchemaUtil.writeStringList(numberAt(pos), (List)unsafe.getObject(message, offset), writer);
                break;

            case 27: // '\033'
                SchemaUtil.writeMessageList(numberAt(pos), (List)unsafe.getObject(message, offset), writer, getMessageFieldSchema(pos));
                break;

            case 28: // '\034'
                SchemaUtil.writeBytesList(numberAt(pos), (List)unsafe.getObject(message, offset), writer);
                break;

            case 29: // '\035'
                SchemaUtil.writeUInt32List(numberAt(pos), (List)unsafe.getObject(message, offset), writer, false);
                break;

            case 30: // '\036'
                SchemaUtil.writeEnumList(numberAt(pos), (List)unsafe.getObject(message, offset), writer, false);
                break;

            case 31: // '\037'
                SchemaUtil.writeSFixed32List(numberAt(pos), (List)unsafe.getObject(message, offset), writer, false);
                break;

            case 32: // ' '
                SchemaUtil.writeSFixed64List(numberAt(pos), (List)unsafe.getObject(message, offset), writer, false);
                break;

            case 33: // '!'
                SchemaUtil.writeSInt32List(numberAt(pos), (List)unsafe.getObject(message, offset), writer, false);
                break;

            case 34: // '"'
                SchemaUtil.writeSInt64List(numberAt(pos), (List)unsafe.getObject(message, offset), writer, false);
                break;

            case 35: // '#'
                SchemaUtil.writeDoubleList(numberAt(pos), (List)unsafe.getObject(message, offset), writer, true);
                break;

            case 36: // '$'
                SchemaUtil.writeFloatList(numberAt(pos), (List)unsafe.getObject(message, offset), writer, true);
                break;

            case 37: // '%'
                SchemaUtil.writeInt64List(numberAt(pos), (List)unsafe.getObject(message, offset), writer, true);
                break;

            case 38: // '&'
                SchemaUtil.writeUInt64List(numberAt(pos), (List)unsafe.getObject(message, offset), writer, true);
                break;

            case 39: // '\''
                SchemaUtil.writeInt32List(numberAt(pos), (List)unsafe.getObject(message, offset), writer, true);
                break;

            case 40: // '('
                SchemaUtil.writeFixed64List(numberAt(pos), (List)unsafe.getObject(message, offset), writer, true);
                break;

            case 41: // ')'
                SchemaUtil.writeFixed32List(numberAt(pos), (List)unsafe.getObject(message, offset), writer, true);
                break;

            case 42: // '*'
                SchemaUtil.writeBoolList(numberAt(pos), (List)unsafe.getObject(message, offset), writer, true);
                break;

            case 43: // '+'
                SchemaUtil.writeUInt32List(numberAt(pos), (List)unsafe.getObject(message, offset), writer, true);
                break;

            case 44: // ','
                SchemaUtil.writeEnumList(numberAt(pos), (List)unsafe.getObject(message, offset), writer, true);
                break;

            case 45: // '-'
                SchemaUtil.writeSFixed32List(numberAt(pos), (List)unsafe.getObject(message, offset), writer, true);
                break;

            case 46: // '.'
                SchemaUtil.writeSFixed64List(numberAt(pos), (List)unsafe.getObject(message, offset), writer, true);
                break;

            case 47: // '/'
                SchemaUtil.writeSInt32List(numberAt(pos), (List)unsafe.getObject(message, offset), writer, true);
                break;

            case 48: // '0'
                SchemaUtil.writeSInt64List(numberAt(pos), (List)unsafe.getObject(message, offset), writer, true);
                break;

            case 49: // '1'
                SchemaUtil.writeGroupList(numberAt(pos), (List)unsafe.getObject(message, offset), writer, getMessageFieldSchema(pos));
                break;

            case 50: // '2'
                writeMapHelper(writer, number, unsafe.getObject(message, offset), pos);
                break;

            case 51: // '3'
                if(isOneofPresent(message, number, pos))
                    writer.writeDouble(number, oneofDoubleAt(message, offset));
                break;

            case 52: // '4'
                if(isOneofPresent(message, number, pos))
                    writer.writeFloat(number, oneofFloatAt(message, offset));
                break;

            case 53: // '5'
                if(isOneofPresent(message, number, pos))
                    writer.writeInt64(number, oneofLongAt(message, offset));
                break;

            case 54: // '6'
                if(isOneofPresent(message, number, pos))
                    writer.writeUInt64(number, oneofLongAt(message, offset));
                break;

            case 55: // '7'
                if(isOneofPresent(message, number, pos))
                    writer.writeInt32(number, oneofIntAt(message, offset));
                break;

            case 56: // '8'
                if(isOneofPresent(message, number, pos))
                    writer.writeFixed64(number, oneofLongAt(message, offset));
                break;

            case 57: // '9'
                if(isOneofPresent(message, number, pos))
                    writer.writeFixed32(number, oneofIntAt(message, offset));
                break;

            case 58: // ':'
                if(isOneofPresent(message, number, pos))
                    writer.writeBool(number, oneofBooleanAt(message, offset));
                break;

            case 59: // ';'
                if(isOneofPresent(message, number, pos))
                    writeString(number, unsafe.getObject(message, offset), writer);
                break;

            case 60: // '<'
                if(isOneofPresent(message, number, pos))
                {
                    Object value = unsafe.getObject(message, offset);
                    writer.writeMessage(number, value, getMessageFieldSchema(pos));
                }
                break;

            case 61: // '='
                if(isOneofPresent(message, number, pos))
                    writer.writeBytes(number, (ByteString)unsafe.getObject(message, offset));
                break;

            case 62: // '>'
                if(isOneofPresent(message, number, pos))
                    writer.writeUInt32(number, oneofIntAt(message, offset));
                break;

            case 63: // '?'
                if(isOneofPresent(message, number, pos))
                    writer.writeEnum(number, oneofIntAt(message, offset));
                break;

            case 64: // '@'
                if(isOneofPresent(message, number, pos))
                    writer.writeSFixed32(number, oneofIntAt(message, offset));
                break;

            case 65: // 'A'
                if(isOneofPresent(message, number, pos))
                    writer.writeSFixed64(number, oneofLongAt(message, offset));
                break;

            case 66: // 'B'
                if(isOneofPresent(message, number, pos))
                    writer.writeSInt32(number, oneofIntAt(message, offset));
                break;

            case 67: // 'C'
                if(isOneofPresent(message, number, pos))
                    writer.writeSInt64(number, oneofLongAt(message, offset));
                break;

            case 68: // 'D'
                if(isOneofPresent(message, number, pos))
                    writer.writeGroup(number, unsafe.getObject(message, offset), getMessageFieldSchema(pos));
                break;
            }
        }

        for(; nextExtension != null; nextExtension = extensionIterator.hasNext() ? (java.util.Map.Entry)extensionIterator.next() : null)
            extensionSchema.serializeExtension(writer, nextExtension);

        writeUnknownInMessageTo(unknownFieldSchema, message, writer);
    }

    private void writeFieldsInAscendingOrderProto3(Object message, Writer writer)
        throws IOException
    {
        Iterator extensionIterator = null;
        java.util.Map.Entry nextExtension = null;
        if(hasExtensions)
        {
            FieldSet extensions = extensionSchema.getExtensions(message);
            if(!extensions.isEmpty())
            {
                extensionIterator = extensions.iterator();
                nextExtension = (java.util.Map.Entry)extensionIterator.next();
            }
        }
        int bufferLength = buffer.length;
        for(int pos = 0; pos < bufferLength; pos += 3)
        {
            int typeAndOffset = typeAndOffsetAt(pos);
            int number;
            for(number = numberAt(pos); nextExtension != null && extensionSchema.extensionNumber(nextExtension) <= number; nextExtension = extensionIterator.hasNext() ? (java.util.Map.Entry)extensionIterator.next() : null)
                extensionSchema.serializeExtension(writer, nextExtension);

            switch(type(typeAndOffset))
            {
            default:
                break;

            case 0: // '\0'
                if(isFieldPresent(message, pos))
                    writer.writeDouble(number, doubleAt(message, offset(typeAndOffset)));
                break;

            case 1: // '\001'
                if(isFieldPresent(message, pos))
                    writer.writeFloat(number, floatAt(message, offset(typeAndOffset)));
                break;

            case 2: // '\002'
                if(isFieldPresent(message, pos))
                    writer.writeInt64(number, longAt(message, offset(typeAndOffset)));
                break;

            case 3: // '\003'
                if(isFieldPresent(message, pos))
                    writer.writeUInt64(number, longAt(message, offset(typeAndOffset)));
                break;

            case 4: // '\004'
                if(isFieldPresent(message, pos))
                    writer.writeInt32(number, intAt(message, offset(typeAndOffset)));
                break;

            case 5: // '\005'
                if(isFieldPresent(message, pos))
                    writer.writeFixed64(number, longAt(message, offset(typeAndOffset)));
                break;

            case 6: // '\006'
                if(isFieldPresent(message, pos))
                    writer.writeFixed32(number, intAt(message, offset(typeAndOffset)));
                break;

            case 7: // '\007'
                if(isFieldPresent(message, pos))
                    writer.writeBool(number, booleanAt(message, offset(typeAndOffset)));
                break;

            case 8: // '\b'
                if(isFieldPresent(message, pos))
                    writeString(number, UnsafeUtil.getObject(message, offset(typeAndOffset)), writer);
                break;

            case 9: // '\t'
                if(isFieldPresent(message, pos))
                {
                    Object value = UnsafeUtil.getObject(message, offset(typeAndOffset));
                    writer.writeMessage(number, value, getMessageFieldSchema(pos));
                }
                break;

            case 10: // '\n'
                if(isFieldPresent(message, pos))
                    writer.writeBytes(number, (ByteString)UnsafeUtil.getObject(message, offset(typeAndOffset)));
                break;

            case 11: // '\013'
                if(isFieldPresent(message, pos))
                    writer.writeUInt32(number, intAt(message, offset(typeAndOffset)));
                break;

            case 12: // '\f'
                if(isFieldPresent(message, pos))
                    writer.writeEnum(number, intAt(message, offset(typeAndOffset)));
                break;

            case 13: // '\r'
                if(isFieldPresent(message, pos))
                    writer.writeSFixed32(number, intAt(message, offset(typeAndOffset)));
                break;

            case 14: // '\016'
                if(isFieldPresent(message, pos))
                    writer.writeSFixed64(number, longAt(message, offset(typeAndOffset)));
                break;

            case 15: // '\017'
                if(isFieldPresent(message, pos))
                    writer.writeSInt32(number, intAt(message, offset(typeAndOffset)));
                break;

            case 16: // '\020'
                if(isFieldPresent(message, pos))
                    writer.writeSInt64(number, longAt(message, offset(typeAndOffset)));
                break;

            case 17: // '\021'
                if(isFieldPresent(message, pos))
                    writer.writeGroup(number, UnsafeUtil.getObject(message, offset(typeAndOffset)), getMessageFieldSchema(pos));
                break;

            case 18: // '\022'
                SchemaUtil.writeDoubleList(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                break;

            case 19: // '\023'
                SchemaUtil.writeFloatList(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                break;

            case 20: // '\024'
                SchemaUtil.writeInt64List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                break;

            case 21: // '\025'
                SchemaUtil.writeUInt64List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                break;

            case 22: // '\026'
                SchemaUtil.writeInt32List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                break;

            case 23: // '\027'
                SchemaUtil.writeFixed64List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                break;

            case 24: // '\030'
                SchemaUtil.writeFixed32List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                break;

            case 25: // '\031'
                SchemaUtil.writeBoolList(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                break;

            case 26: // '\032'
                SchemaUtil.writeStringList(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer);
                break;

            case 27: // '\033'
                SchemaUtil.writeMessageList(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, getMessageFieldSchema(pos));
                break;

            case 28: // '\034'
                SchemaUtil.writeBytesList(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer);
                break;

            case 29: // '\035'
                SchemaUtil.writeUInt32List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                break;

            case 30: // '\036'
                SchemaUtil.writeEnumList(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                break;

            case 31: // '\037'
                SchemaUtil.writeSFixed32List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                break;

            case 32: // ' '
                SchemaUtil.writeSFixed64List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                break;

            case 33: // '!'
                SchemaUtil.writeSInt32List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                break;

            case 34: // '"'
                SchemaUtil.writeSInt64List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                break;

            case 35: // '#'
                SchemaUtil.writeDoubleList(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                break;

            case 36: // '$'
                SchemaUtil.writeFloatList(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                break;

            case 37: // '%'
                SchemaUtil.writeInt64List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                break;

            case 38: // '&'
                SchemaUtil.writeUInt64List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                break;

            case 39: // '\''
                SchemaUtil.writeInt32List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                break;

            case 40: // '('
                SchemaUtil.writeFixed64List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                break;

            case 41: // ')'
                SchemaUtil.writeFixed32List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                break;

            case 42: // '*'
                SchemaUtil.writeBoolList(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                break;

            case 43: // '+'
                SchemaUtil.writeUInt32List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                break;

            case 44: // ','
                SchemaUtil.writeEnumList(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                break;

            case 45: // '-'
                SchemaUtil.writeSFixed32List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                break;

            case 46: // '.'
                SchemaUtil.writeSFixed64List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                break;

            case 47: // '/'
                SchemaUtil.writeSInt32List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                break;

            case 48: // '0'
                SchemaUtil.writeSInt64List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                break;

            case 49: // '1'
                SchemaUtil.writeGroupList(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, getMessageFieldSchema(pos));
                break;

            case 50: // '2'
                writeMapHelper(writer, number, UnsafeUtil.getObject(message, offset(typeAndOffset)), pos);
                break;

            case 51: // '3'
                if(isOneofPresent(message, number, pos))
                    writer.writeDouble(number, oneofDoubleAt(message, offset(typeAndOffset)));
                break;

            case 52: // '4'
                if(isOneofPresent(message, number, pos))
                    writer.writeFloat(number, oneofFloatAt(message, offset(typeAndOffset)));
                break;

            case 53: // '5'
                if(isOneofPresent(message, number, pos))
                    writer.writeInt64(number, oneofLongAt(message, offset(typeAndOffset)));
                break;

            case 54: // '6'
                if(isOneofPresent(message, number, pos))
                    writer.writeUInt64(number, oneofLongAt(message, offset(typeAndOffset)));
                break;

            case 55: // '7'
                if(isOneofPresent(message, number, pos))
                    writer.writeInt32(number, oneofIntAt(message, offset(typeAndOffset)));
                break;

            case 56: // '8'
                if(isOneofPresent(message, number, pos))
                    writer.writeFixed64(number, oneofLongAt(message, offset(typeAndOffset)));
                break;

            case 57: // '9'
                if(isOneofPresent(message, number, pos))
                    writer.writeFixed32(number, oneofIntAt(message, offset(typeAndOffset)));
                break;

            case 58: // ':'
                if(isOneofPresent(message, number, pos))
                    writer.writeBool(number, oneofBooleanAt(message, offset(typeAndOffset)));
                break;

            case 59: // ';'
                if(isOneofPresent(message, number, pos))
                    writeString(number, UnsafeUtil.getObject(message, offset(typeAndOffset)), writer);
                break;

            case 60: // '<'
                if(isOneofPresent(message, number, pos))
                {
                    Object value = UnsafeUtil.getObject(message, offset(typeAndOffset));
                    writer.writeMessage(number, value, getMessageFieldSchema(pos));
                }
                break;

            case 61: // '='
                if(isOneofPresent(message, number, pos))
                    writer.writeBytes(number, (ByteString)UnsafeUtil.getObject(message, offset(typeAndOffset)));
                break;

            case 62: // '>'
                if(isOneofPresent(message, number, pos))
                    writer.writeUInt32(number, oneofIntAt(message, offset(typeAndOffset)));
                break;

            case 63: // '?'
                if(isOneofPresent(message, number, pos))
                    writer.writeEnum(number, oneofIntAt(message, offset(typeAndOffset)));
                break;

            case 64: // '@'
                if(isOneofPresent(message, number, pos))
                    writer.writeSFixed32(number, oneofIntAt(message, offset(typeAndOffset)));
                break;

            case 65: // 'A'
                if(isOneofPresent(message, number, pos))
                    writer.writeSFixed64(number, oneofLongAt(message, offset(typeAndOffset)));
                break;

            case 66: // 'B'
                if(isOneofPresent(message, number, pos))
                    writer.writeSInt32(number, oneofIntAt(message, offset(typeAndOffset)));
                break;

            case 67: // 'C'
                if(isOneofPresent(message, number, pos))
                    writer.writeSInt64(number, oneofLongAt(message, offset(typeAndOffset)));
                break;

            case 68: // 'D'
                if(isOneofPresent(message, number, pos))
                    writer.writeGroup(number, UnsafeUtil.getObject(message, offset(typeAndOffset)), getMessageFieldSchema(pos));
                break;
            }
        }

        for(; nextExtension != null; nextExtension = extensionIterator.hasNext() ? (java.util.Map.Entry)extensionIterator.next() : null)
            extensionSchema.serializeExtension(writer, nextExtension);

        writeUnknownInMessageTo(unknownFieldSchema, message, writer);
    }

    private void writeFieldsInDescendingOrder(Object message, Writer writer)
        throws IOException
    {
        writeUnknownInMessageTo(unknownFieldSchema, message, writer);
        Iterator extensionIterator = null;
        java.util.Map.Entry nextExtension = null;
        if(hasExtensions)
        {
            FieldSet extensions = extensionSchema.getExtensions(message);
            if(!extensions.isEmpty())
            {
                extensionIterator = extensions.descendingIterator();
                nextExtension = (java.util.Map.Entry)extensionIterator.next();
            }
        }
        for(int pos = buffer.length - 3; pos >= 0; pos -= 3)
        {
            int typeAndOffset = typeAndOffsetAt(pos);
            int number;
            for(number = numberAt(pos); nextExtension != null && extensionSchema.extensionNumber(nextExtension) > number; nextExtension = extensionIterator.hasNext() ? (java.util.Map.Entry)extensionIterator.next() : null)
                extensionSchema.serializeExtension(writer, nextExtension);

            switch(type(typeAndOffset))
            {
            default:
                break;

            case 0: // '\0'
                if(isFieldPresent(message, pos))
                    writer.writeDouble(number, doubleAt(message, offset(typeAndOffset)));
                break;

            case 1: // '\001'
                if(isFieldPresent(message, pos))
                    writer.writeFloat(number, floatAt(message, offset(typeAndOffset)));
                break;

            case 2: // '\002'
                if(isFieldPresent(message, pos))
                    writer.writeInt64(number, longAt(message, offset(typeAndOffset)));
                break;

            case 3: // '\003'
                if(isFieldPresent(message, pos))
                    writer.writeUInt64(number, longAt(message, offset(typeAndOffset)));
                break;

            case 4: // '\004'
                if(isFieldPresent(message, pos))
                    writer.writeInt32(number, intAt(message, offset(typeAndOffset)));
                break;

            case 5: // '\005'
                if(isFieldPresent(message, pos))
                    writer.writeFixed64(number, longAt(message, offset(typeAndOffset)));
                break;

            case 6: // '\006'
                if(isFieldPresent(message, pos))
                    writer.writeFixed32(number, intAt(message, offset(typeAndOffset)));
                break;

            case 7: // '\007'
                if(isFieldPresent(message, pos))
                    writer.writeBool(number, booleanAt(message, offset(typeAndOffset)));
                break;

            case 8: // '\b'
                if(isFieldPresent(message, pos))
                    writeString(number, UnsafeUtil.getObject(message, offset(typeAndOffset)), writer);
                break;

            case 9: // '\t'
                if(isFieldPresent(message, pos))
                {
                    Object value = UnsafeUtil.getObject(message, offset(typeAndOffset));
                    writer.writeMessage(number, value, getMessageFieldSchema(pos));
                }
                break;

            case 10: // '\n'
                if(isFieldPresent(message, pos))
                    writer.writeBytes(number, (ByteString)UnsafeUtil.getObject(message, offset(typeAndOffset)));
                break;

            case 11: // '\013'
                if(isFieldPresent(message, pos))
                    writer.writeUInt32(number, intAt(message, offset(typeAndOffset)));
                break;

            case 12: // '\f'
                if(isFieldPresent(message, pos))
                    writer.writeEnum(number, intAt(message, offset(typeAndOffset)));
                break;

            case 13: // '\r'
                if(isFieldPresent(message, pos))
                    writer.writeSFixed32(number, intAt(message, offset(typeAndOffset)));
                break;

            case 14: // '\016'
                if(isFieldPresent(message, pos))
                    writer.writeSFixed64(number, longAt(message, offset(typeAndOffset)));
                break;

            case 15: // '\017'
                if(isFieldPresent(message, pos))
                    writer.writeSInt32(number, intAt(message, offset(typeAndOffset)));
                break;

            case 16: // '\020'
                if(isFieldPresent(message, pos))
                    writer.writeSInt64(number, longAt(message, offset(typeAndOffset)));
                break;

            case 17: // '\021'
                if(isFieldPresent(message, pos))
                    writer.writeGroup(number, UnsafeUtil.getObject(message, offset(typeAndOffset)), getMessageFieldSchema(pos));
                break;

            case 18: // '\022'
                SchemaUtil.writeDoubleList(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                break;

            case 19: // '\023'
                SchemaUtil.writeFloatList(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                break;

            case 20: // '\024'
                SchemaUtil.writeInt64List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                break;

            case 21: // '\025'
                SchemaUtil.writeUInt64List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                break;

            case 22: // '\026'
                SchemaUtil.writeInt32List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                break;

            case 23: // '\027'
                SchemaUtil.writeFixed64List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                break;

            case 24: // '\030'
                SchemaUtil.writeFixed32List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                break;

            case 25: // '\031'
                SchemaUtil.writeBoolList(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                break;

            case 26: // '\032'
                SchemaUtil.writeStringList(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer);
                break;

            case 27: // '\033'
                SchemaUtil.writeMessageList(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, getMessageFieldSchema(pos));
                break;

            case 28: // '\034'
                SchemaUtil.writeBytesList(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer);
                break;

            case 29: // '\035'
                SchemaUtil.writeUInt32List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                break;

            case 30: // '\036'
                SchemaUtil.writeEnumList(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                break;

            case 31: // '\037'
                SchemaUtil.writeSFixed32List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                break;

            case 32: // ' '
                SchemaUtil.writeSFixed64List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                break;

            case 33: // '!'
                SchemaUtil.writeSInt32List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                break;

            case 34: // '"'
                SchemaUtil.writeSInt64List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                break;

            case 35: // '#'
                SchemaUtil.writeDoubleList(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                break;

            case 36: // '$'
                SchemaUtil.writeFloatList(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                break;

            case 37: // '%'
                SchemaUtil.writeInt64List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                break;

            case 38: // '&'
                SchemaUtil.writeUInt64List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                break;

            case 39: // '\''
                SchemaUtil.writeInt32List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                break;

            case 40: // '('
                SchemaUtil.writeFixed64List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                break;

            case 41: // ')'
                SchemaUtil.writeFixed32List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                break;

            case 42: // '*'
                SchemaUtil.writeBoolList(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                break;

            case 43: // '+'
                SchemaUtil.writeUInt32List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                break;

            case 44: // ','
                SchemaUtil.writeEnumList(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                break;

            case 45: // '-'
                SchemaUtil.writeSFixed32List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                break;

            case 46: // '.'
                SchemaUtil.writeSFixed64List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                break;

            case 47: // '/'
                SchemaUtil.writeSInt32List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                break;

            case 48: // '0'
                SchemaUtil.writeSInt64List(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                break;

            case 49: // '1'
                SchemaUtil.writeGroupList(numberAt(pos), (List)UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, getMessageFieldSchema(pos));
                break;

            case 50: // '2'
                writeMapHelper(writer, number, UnsafeUtil.getObject(message, offset(typeAndOffset)), pos);
                break;

            case 51: // '3'
                if(isOneofPresent(message, number, pos))
                    writer.writeDouble(number, oneofDoubleAt(message, offset(typeAndOffset)));
                break;

            case 52: // '4'
                if(isOneofPresent(message, number, pos))
                    writer.writeFloat(number, oneofFloatAt(message, offset(typeAndOffset)));
                break;

            case 53: // '5'
                if(isOneofPresent(message, number, pos))
                    writer.writeInt64(number, oneofLongAt(message, offset(typeAndOffset)));
                break;

            case 54: // '6'
                if(isOneofPresent(message, number, pos))
                    writer.writeUInt64(number, oneofLongAt(message, offset(typeAndOffset)));
                break;

            case 55: // '7'
                if(isOneofPresent(message, number, pos))
                    writer.writeInt32(number, oneofIntAt(message, offset(typeAndOffset)));
                break;

            case 56: // '8'
                if(isOneofPresent(message, number, pos))
                    writer.writeFixed64(number, oneofLongAt(message, offset(typeAndOffset)));
                break;

            case 57: // '9'
                if(isOneofPresent(message, number, pos))
                    writer.writeFixed32(number, oneofIntAt(message, offset(typeAndOffset)));
                break;

            case 58: // ':'
                if(isOneofPresent(message, number, pos))
                    writer.writeBool(number, oneofBooleanAt(message, offset(typeAndOffset)));
                break;

            case 59: // ';'
                if(isOneofPresent(message, number, pos))
                    writeString(number, UnsafeUtil.getObject(message, offset(typeAndOffset)), writer);
                break;

            case 60: // '<'
                if(isOneofPresent(message, number, pos))
                {
                    Object value = UnsafeUtil.getObject(message, offset(typeAndOffset));
                    writer.writeMessage(number, value, getMessageFieldSchema(pos));
                }
                break;

            case 61: // '='
                if(isOneofPresent(message, number, pos))
                    writer.writeBytes(number, (ByteString)UnsafeUtil.getObject(message, offset(typeAndOffset)));
                break;

            case 62: // '>'
                if(isOneofPresent(message, number, pos))
                    writer.writeUInt32(number, oneofIntAt(message, offset(typeAndOffset)));
                break;

            case 63: // '?'
                if(isOneofPresent(message, number, pos))
                    writer.writeEnum(number, oneofIntAt(message, offset(typeAndOffset)));
                break;

            case 64: // '@'
                if(isOneofPresent(message, number, pos))
                    writer.writeSFixed32(number, oneofIntAt(message, offset(typeAndOffset)));
                break;

            case 65: // 'A'
                if(isOneofPresent(message, number, pos))
                    writer.writeSFixed64(number, oneofLongAt(message, offset(typeAndOffset)));
                break;

            case 66: // 'B'
                if(isOneofPresent(message, number, pos))
                    writer.writeSInt32(number, oneofIntAt(message, offset(typeAndOffset)));
                break;

            case 67: // 'C'
                if(isOneofPresent(message, number, pos))
                    writer.writeSInt64(number, oneofLongAt(message, offset(typeAndOffset)));
                break;

            case 68: // 'D'
                if(isOneofPresent(message, number, pos))
                    writer.writeGroup(number, UnsafeUtil.getObject(message, offset(typeAndOffset)), getMessageFieldSchema(pos));
                break;
            }
        }

        for(; nextExtension != null; nextExtension = extensionIterator.hasNext() ? (java.util.Map.Entry)extensionIterator.next() : null)
            extensionSchema.serializeExtension(writer, nextExtension);

    }

    private void writeMapHelper(Writer writer, int number, Object mapField, int pos)
        throws IOException
    {
        if(mapField != null)
            writer.writeMap(number, mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(pos)), mapFieldSchema.forMapData(mapField));
    }

    private void writeUnknownInMessageTo(UnknownFieldSchema schema, Object message, Writer writer)
        throws IOException
    {
        schema.writeTo(schema.getFromMessage(message), writer);
    }

    public void mergeFrom(Object message, Reader reader, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        if(extensionRegistry == null)
        {
            throw new NullPointerException();
        } else
        {
            checkMutable(message);
            mergeFromHelper(unknownFieldSchema, extensionSchema, message, reader, extensionRegistry);
            return;
        }
    }

    private void mergeFromHelper(UnknownFieldSchema unknownFieldSchema, ExtensionSchema extensionSchema, Object message, Reader reader, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        Object unknownFields;
        FieldSet extensions;
        unknownFields = null;
        extensions = null;
_L1:
        int number;
        int pos;
        number = reader.getFieldNumber();
        pos = positionForFieldNumber(number);
        if(pos >= 0)
            break MISSING_BLOCK_LABEL_251;
        if(number == 0x7fffffff)
        {
            for(int i = checkInitializedCount; i < repeatedFieldOffsetStart; i++)
                unknownFields = filterMapUnknownEnumValues(message, intArray[i], unknownFields, unknownFieldSchema, message);

            if(unknownFields != null)
                unknownFieldSchema.setBuilderToMessage(message, unknownFields);
            return;
        }
label0:
        {
            Object extension = hasExtensions ? extensionSchema.findExtensionByNumber(extensionRegistry, defaultInstance, number) : null;
            if(extension == null)
                break label0;
            if(extensions == null)
                extensions = extensionSchema.getMutableExtensions(message);
            unknownFields = extensionSchema.parseExtension(message, reader, extension, extensionRegistry, extensions, unknownFields, unknownFieldSchema);
        }
          goto _L1
        if(!unknownFieldSchema.shouldDiscardUnknownFields(reader)) goto _L3; else goto _L2
_L2:
        if(!reader.skipField()) goto _L4; else goto _L1
_L3:
        if(unknownFields == null)
            unknownFields = unknownFieldSchema.getBuilderFromMessage(message);
        if(!unknownFieldSchema.mergeOneFieldFrom(unknownFields, reader)) goto _L4; else goto _L1
_L4:
        for(int i = checkInitializedCount; i < repeatedFieldOffsetStart; i++)
            unknownFields = filterMapUnknownEnumValues(message, intArray[i], unknownFields, unknownFieldSchema, message);

        if(unknownFields != null)
            unknownFieldSchema.setBuilderToMessage(message, unknownFields);
        return;
        int typeAndOffset = typeAndOffsetAt(pos);
        type(typeAndOffset);
        JVM INSTR tableswitch 0 68: default 2498
    //                   0 556
    //                   1 582
    //                   2 608
    //                   3 634
    //                   4 660
    //                   5 686
    //                   6 712
    //                   7 738
    //                   8 764
    //                   9 783
    //                   10 824
    //                   11 850
    //                   12 876
    //                   13 947
    //                   14 973
    //                   15 999
    //                   16 1025
    //                   17 1051
    //                   18 1092
    //                   19 1115
    //                   20 1138
    //                   21 1161
    //                   22 1184
    //                   23 1207
    //                   24 1230
    //                   25 1253
    //                   26 1276
    //                   27 1288
    //                   28 1308
    //                   29 1331
    //                   30 1354
    //                   31 1400
    //                   32 1423
    //                   33 1446
    //                   34 1469
    //                   35 1492
    //                   36 1515
    //                   37 1538
    //                   38 1561
    //                   39 1584
    //                   40 1607
    //                   41 1630
    //                   42 1653
    //                   43 1676
    //                   44 1699
    //                   45 1745
    //                   46 1768
    //                   47 1791
    //                   48 1814
    //                   49 1837
    //                   50 1860
    //                   51 1880
    //                   52 1911
    //                   53 1942
    //                   54 1973
    //                   55 2004
    //                   56 2035
    //                   57 2066
    //                   58 2097
    //                   59 2128
    //                   60 2149
    //                   61 2194
    //                   62 2222
    //                   63 2253
    //                   64 2329
    //                   65 2360
    //                   66 2391
    //                   67 2422
    //                   68 2453;
           goto _L5 _L6 _L7 _L8 _L9 _L10 _L11 _L12 _L13 _L14 _L15 _L16 _L17 _L18 _L19 _L20 _L21 _L22 _L23 _L24 _L25 _L26 _L27 _L28 _L29 _L30 _L31 _L32 _L33 _L34 _L35 _L36 _L37 _L38 _L39 _L40 _L41 _L42 _L43 _L44 _L45 _L46 _L47 _L48 _L49 _L50 _L51 _L52 _L53 _L54 _L55 _L56 _L57 _L58 _L59 _L60 _L61 _L62 _L63 _L64 _L65 _L66 _L67 _L68 _L69 _L70 _L71 _L72 _L73 _L74
_L6:
        UnsafeUtil.putDouble(message, offset(typeAndOffset), reader.readDouble());
        setFieldPresent(message, pos);
          goto _L1
_L7:
        UnsafeUtil.putFloat(message, offset(typeAndOffset), reader.readFloat());
        setFieldPresent(message, pos);
          goto _L1
_L8:
        UnsafeUtil.putLong(message, offset(typeAndOffset), reader.readInt64());
        setFieldPresent(message, pos);
          goto _L1
_L9:
        UnsafeUtil.putLong(message, offset(typeAndOffset), reader.readUInt64());
        setFieldPresent(message, pos);
          goto _L1
_L10:
        UnsafeUtil.putInt(message, offset(typeAndOffset), reader.readInt32());
        setFieldPresent(message, pos);
          goto _L1
_L11:
        UnsafeUtil.putLong(message, offset(typeAndOffset), reader.readFixed64());
        setFieldPresent(message, pos);
          goto _L1
_L12:
        UnsafeUtil.putInt(message, offset(typeAndOffset), reader.readFixed32());
        setFieldPresent(message, pos);
          goto _L1
_L13:
        UnsafeUtil.putBoolean(message, offset(typeAndOffset), reader.readBool());
        setFieldPresent(message, pos);
          goto _L1
_L14:
        readString(message, typeAndOffset, reader);
        setFieldPresent(message, pos);
          goto _L1
_L15:
        MessageLite current = (MessageLite)mutableMessageFieldForMerge(message, pos);
        reader.mergeMessageField(current, getMessageFieldSchema(pos), extensionRegistry);
        storeMessageField(message, pos, current);
          goto _L1
_L16:
        UnsafeUtil.putObject(message, offset(typeAndOffset), reader.readBytes());
        setFieldPresent(message, pos);
          goto _L1
_L17:
        UnsafeUtil.putInt(message, offset(typeAndOffset), reader.readUInt32());
        setFieldPresent(message, pos);
          goto _L1
_L18:
        int enumValue = reader.readEnum();
        Internal.EnumVerifier enumVerifier = getEnumFieldVerifier(pos);
        if(enumVerifier == null || enumVerifier.isInRange(enumValue))
        {
            UnsafeUtil.putInt(message, offset(typeAndOffset), enumValue);
            setFieldPresent(message, pos);
        } else
        {
            unknownFields = SchemaUtil.storeUnknownEnum(message, number, enumValue, unknownFields, unknownFieldSchema);
        }
          goto _L1
_L19:
        UnsafeUtil.putInt(message, offset(typeAndOffset), reader.readSFixed32());
        setFieldPresent(message, pos);
          goto _L1
_L20:
        UnsafeUtil.putLong(message, offset(typeAndOffset), reader.readSFixed64());
        setFieldPresent(message, pos);
          goto _L1
_L21:
        UnsafeUtil.putInt(message, offset(typeAndOffset), reader.readSInt32());
        setFieldPresent(message, pos);
          goto _L1
_L22:
        UnsafeUtil.putLong(message, offset(typeAndOffset), reader.readSInt64());
        setFieldPresent(message, pos);
          goto _L1
_L23:
        MessageLite current = (MessageLite)mutableMessageFieldForMerge(message, pos);
        reader.mergeGroupField(current, getMessageFieldSchema(pos), extensionRegistry);
        storeMessageField(message, pos, current);
          goto _L1
_L24:
        reader.readDoubleList(listFieldSchema.mutableListAt(message, offset(typeAndOffset)));
          goto _L1
_L25:
        reader.readFloatList(listFieldSchema.mutableListAt(message, offset(typeAndOffset)));
          goto _L1
_L26:
        reader.readInt64List(listFieldSchema.mutableListAt(message, offset(typeAndOffset)));
          goto _L1
_L27:
        reader.readUInt64List(listFieldSchema.mutableListAt(message, offset(typeAndOffset)));
          goto _L1
_L28:
        reader.readInt32List(listFieldSchema.mutableListAt(message, offset(typeAndOffset)));
          goto _L1
_L29:
        reader.readFixed64List(listFieldSchema.mutableListAt(message, offset(typeAndOffset)));
          goto _L1
_L30:
        reader.readFixed32List(listFieldSchema.mutableListAt(message, offset(typeAndOffset)));
          goto _L1
_L31:
        reader.readBoolList(listFieldSchema.mutableListAt(message, offset(typeAndOffset)));
          goto _L1
_L32:
        readStringList(message, typeAndOffset, reader);
          goto _L1
_L33:
        readMessageList(message, typeAndOffset, reader, getMessageFieldSchema(pos), extensionRegistry);
          goto _L1
_L34:
        reader.readBytesList(listFieldSchema.mutableListAt(message, offset(typeAndOffset)));
          goto _L1
_L35:
        reader.readUInt32List(listFieldSchema.mutableListAt(message, offset(typeAndOffset)));
          goto _L1
_L36:
        List enumList = listFieldSchema.mutableListAt(message, offset(typeAndOffset));
        reader.readEnumList(enumList);
        unknownFields = SchemaUtil.filterUnknownEnumList(message, number, enumList, getEnumFieldVerifier(pos), unknownFields, unknownFieldSchema);
          goto _L1
_L37:
        reader.readSFixed32List(listFieldSchema.mutableListAt(message, offset(typeAndOffset)));
          goto _L1
_L38:
        reader.readSFixed64List(listFieldSchema.mutableListAt(message, offset(typeAndOffset)));
          goto _L1
_L39:
        reader.readSInt32List(listFieldSchema.mutableListAt(message, offset(typeAndOffset)));
          goto _L1
_L40:
        reader.readSInt64List(listFieldSchema.mutableListAt(message, offset(typeAndOffset)));
          goto _L1
_L41:
        reader.readDoubleList(listFieldSchema.mutableListAt(message, offset(typeAndOffset)));
          goto _L1
_L42:
        reader.readFloatList(listFieldSchema.mutableListAt(message, offset(typeAndOffset)));
          goto _L1
_L43:
        reader.readInt64List(listFieldSchema.mutableListAt(message, offset(typeAndOffset)));
          goto _L1
_L44:
        reader.readUInt64List(listFieldSchema.mutableListAt(message, offset(typeAndOffset)));
          goto _L1
_L45:
        reader.readInt32List(listFieldSchema.mutableListAt(message, offset(typeAndOffset)));
          goto _L1
_L46:
        reader.readFixed64List(listFieldSchema.mutableListAt(message, offset(typeAndOffset)));
          goto _L1
_L47:
        reader.readFixed32List(listFieldSchema.mutableListAt(message, offset(typeAndOffset)));
          goto _L1
_L48:
        reader.readBoolList(listFieldSchema.mutableListAt(message, offset(typeAndOffset)));
          goto _L1
_L49:
        reader.readUInt32List(listFieldSchema.mutableListAt(message, offset(typeAndOffset)));
          goto _L1
_L50:
        List enumList = listFieldSchema.mutableListAt(message, offset(typeAndOffset));
        reader.readEnumList(enumList);
        unknownFields = SchemaUtil.filterUnknownEnumList(message, number, enumList, getEnumFieldVerifier(pos), unknownFields, unknownFieldSchema);
          goto _L1
_L51:
        reader.readSFixed32List(listFieldSchema.mutableListAt(message, offset(typeAndOffset)));
          goto _L1
_L52:
        reader.readSFixed64List(listFieldSchema.mutableListAt(message, offset(typeAndOffset)));
          goto _L1
_L53:
        reader.readSInt32List(listFieldSchema.mutableListAt(message, offset(typeAndOffset)));
          goto _L1
_L54:
        reader.readSInt64List(listFieldSchema.mutableListAt(message, offset(typeAndOffset)));
          goto _L1
_L55:
        readGroupList(message, offset(typeAndOffset), reader, getMessageFieldSchema(pos), extensionRegistry);
          goto _L1
_L56:
        mergeMap(message, pos, getMapFieldDefaultEntry(pos), extensionRegistry, reader);
          goto _L1
_L57:
        UnsafeUtil.putObject(message, offset(typeAndOffset), Double.valueOf(reader.readDouble()));
        setOneofPresent(message, number, pos);
          goto _L1
_L58:
        UnsafeUtil.putObject(message, offset(typeAndOffset), Float.valueOf(reader.readFloat()));
        setOneofPresent(message, number, pos);
          goto _L1
_L59:
        UnsafeUtil.putObject(message, offset(typeAndOffset), Long.valueOf(reader.readInt64()));
        setOneofPresent(message, number, pos);
          goto _L1
_L60:
        UnsafeUtil.putObject(message, offset(typeAndOffset), Long.valueOf(reader.readUInt64()));
        setOneofPresent(message, number, pos);
          goto _L1
_L61:
        UnsafeUtil.putObject(message, offset(typeAndOffset), Integer.valueOf(reader.readInt32()));
        setOneofPresent(message, number, pos);
          goto _L1
_L62:
        UnsafeUtil.putObject(message, offset(typeAndOffset), Long.valueOf(reader.readFixed64()));
        setOneofPresent(message, number, pos);
          goto _L1
_L63:
        UnsafeUtil.putObject(message, offset(typeAndOffset), Integer.valueOf(reader.readFixed32()));
        setOneofPresent(message, number, pos);
          goto _L1
_L64:
        UnsafeUtil.putObject(message, offset(typeAndOffset), Boolean.valueOf(reader.readBool()));
        setOneofPresent(message, number, pos);
          goto _L1
_L65:
        readString(message, typeAndOffset, reader);
        setOneofPresent(message, number, pos);
          goto _L1
_L66:
        MessageLite current = (MessageLite)mutableOneofMessageFieldForMerge(message, number, pos);
        reader.mergeMessageField(current, getMessageFieldSchema(pos), extensionRegistry);
        storeOneofMessageField(message, number, pos, current);
          goto _L1
_L67:
        UnsafeUtil.putObject(message, offset(typeAndOffset), reader.readBytes());
        setOneofPresent(message, number, pos);
          goto _L1
_L68:
        UnsafeUtil.putObject(message, offset(typeAndOffset), Integer.valueOf(reader.readUInt32()));
        setOneofPresent(message, number, pos);
          goto _L1
_L69:
        int enumValue = reader.readEnum();
        Internal.EnumVerifier enumVerifier = getEnumFieldVerifier(pos);
        if(enumVerifier == null || enumVerifier.isInRange(enumValue))
        {
            UnsafeUtil.putObject(message, offset(typeAndOffset), Integer.valueOf(enumValue));
            setOneofPresent(message, number, pos);
        } else
        {
            unknownFields = SchemaUtil.storeUnknownEnum(message, number, enumValue, unknownFields, unknownFieldSchema);
        }
          goto _L1
_L70:
        UnsafeUtil.putObject(message, offset(typeAndOffset), Integer.valueOf(reader.readSFixed32()));
        setOneofPresent(message, number, pos);
          goto _L1
_L71:
        UnsafeUtil.putObject(message, offset(typeAndOffset), Long.valueOf(reader.readSFixed64()));
        setOneofPresent(message, number, pos);
          goto _L1
_L72:
        UnsafeUtil.putObject(message, offset(typeAndOffset), Integer.valueOf(reader.readSInt32()));
        setOneofPresent(message, number, pos);
          goto _L1
_L73:
        UnsafeUtil.putObject(message, offset(typeAndOffset), Long.valueOf(reader.readSInt64()));
        setOneofPresent(message, number, pos);
          goto _L1
_L74:
        MessageLite current = (MessageLite)mutableOneofMessageFieldForMerge(message, number, pos);
        reader.mergeGroupField(current, getMessageFieldSchema(pos), extensionRegistry);
        storeOneofMessageField(message, number, pos, current);
          goto _L1
_L5:
        if(unknownFields == null)
            unknownFields = unknownFieldSchema.getBuilderFromMessage(message);
        if(!unknownFieldSchema.mergeOneFieldFrom(unknownFields, reader))
        {
            for(int i = checkInitializedCount; i < repeatedFieldOffsetStart; i++)
                unknownFields = filterMapUnknownEnumValues(message, intArray[i], unknownFields, unknownFieldSchema, message);

            if(unknownFields != null)
                unknownFieldSchema.setBuilderToMessage(message, unknownFields);
            return;
        }
          goto _L1
        InvalidProtocolBufferException.InvalidWireTypeException e;
        e;
        if(!unknownFieldSchema.shouldDiscardUnknownFields(reader)) goto _L76; else goto _L75
_L75:
        if(reader.skipField()) goto _L1; else goto _L77
_L77:
        for(int i = checkInitializedCount; i < repeatedFieldOffsetStart; i++)
            unknownFields = filterMapUnknownEnumValues(message, intArray[i], unknownFields, unknownFieldSchema, message);

        if(unknownFields != null)
            unknownFieldSchema.setBuilderToMessage(message, unknownFields);
        return;
_L76:
        if(unknownFields == null)
            unknownFields = unknownFieldSchema.getBuilderFromMessage(message);
        if(unknownFieldSchema.mergeOneFieldFrom(unknownFields, reader)) goto _L1; else goto _L78
_L78:
        for(int i = checkInitializedCount; i < repeatedFieldOffsetStart; i++)
            unknownFields = filterMapUnknownEnumValues(message, intArray[i], unknownFields, unknownFieldSchema, message);

        if(unknownFields != null)
            unknownFieldSchema.setBuilderToMessage(message, unknownFields);
        return;
        Exception exception;
        exception;
        for(int i = checkInitializedCount; i < repeatedFieldOffsetStart; i++)
            unknownFields = filterMapUnknownEnumValues(message, intArray[i], unknownFields, unknownFieldSchema, message);

        if(unknownFields != null)
            unknownFieldSchema.setBuilderToMessage(message, unknownFields);
        throw exception;
    }

    static UnknownFieldSetLite getMutableUnknownFields(Object message)
    {
        UnknownFieldSetLite unknownFields = ((GeneratedMessageLite)message).unknownFields;
        if(unknownFields == UnknownFieldSetLite.getDefaultInstance())
        {
            unknownFields = UnknownFieldSetLite.newInstance();
            ((GeneratedMessageLite)message).unknownFields = unknownFields;
        }
        return unknownFields;
    }

    private int decodeMapEntryValue(byte data[], int position, int limit, WireFormat.FieldType fieldType, Class messageType, ArrayDecoders.Registers registers)
        throws IOException
    {
        static class _cls1
        {

            static final int $SwitchMap$com$google$protobuf$WireFormat$FieldType[];

            static 
            {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType = new int[WireFormat.FieldType.values().length];
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BOOL.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BYTES.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.DOUBLE.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 6;
                }
                catch(NoSuchFieldError nosuchfielderror5) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 7;
                }
                catch(NoSuchFieldError nosuchfielderror6) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FLOAT.ordinal()] = 8;
                }
                catch(NoSuchFieldError nosuchfielderror7) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.ENUM.ordinal()] = 9;
                }
                catch(NoSuchFieldError nosuchfielderror8) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT32.ordinal()] = 10;
                }
                catch(NoSuchFieldError nosuchfielderror9) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 11;
                }
                catch(NoSuchFieldError nosuchfielderror10) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT64.ordinal()] = 12;
                }
                catch(NoSuchFieldError nosuchfielderror11) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT64.ordinal()] = 13;
                }
                catch(NoSuchFieldError nosuchfielderror12) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.MESSAGE.ordinal()] = 14;
                }
                catch(NoSuchFieldError nosuchfielderror13) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT32.ordinal()] = 15;
                }
                catch(NoSuchFieldError nosuchfielderror14) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT64.ordinal()] = 16;
                }
                catch(NoSuchFieldError nosuchfielderror15) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.STRING.ordinal()] = 17;
                }
                catch(NoSuchFieldError nosuchfielderror16) { }
            }
        }

        switch(_cls1..SwitchMap.com.google.protobuf.WireFormat.FieldType[fieldType.ordinal()])
        {
        case 1: // '\001'
            position = ArrayDecoders.decodeVarint64(data, position, registers);
            registers.object1 = Boolean.valueOf(registers.long1 != 0L);
            break;

        case 2: // '\002'
            position = ArrayDecoders.decodeBytes(data, position, registers);
            break;

        case 3: // '\003'
            registers.object1 = Double.valueOf(ArrayDecoders.decodeDouble(data, position));
            position += 8;
            break;

        case 4: // '\004'
        case 5: // '\005'
            registers.object1 = Integer.valueOf(ArrayDecoders.decodeFixed32(data, position));
            position += 4;
            break;

        case 6: // '\006'
        case 7: // '\007'
            registers.object1 = Long.valueOf(ArrayDecoders.decodeFixed64(data, position));
            position += 8;
            break;

        case 8: // '\b'
            registers.object1 = Float.valueOf(ArrayDecoders.decodeFloat(data, position));
            position += 4;
            break;

        case 9: // '\t'
        case 10: // '\n'
        case 11: // '\013'
            position = ArrayDecoders.decodeVarint32(data, position, registers);
            registers.object1 = Integer.valueOf(registers.int1);
            break;

        case 12: // '\f'
        case 13: // '\r'
            position = ArrayDecoders.decodeVarint64(data, position, registers);
            registers.object1 = Long.valueOf(registers.long1);
            break;

        case 14: // '\016'
            position = ArrayDecoders.decodeMessageField(Protobuf.getInstance().schemaFor(messageType), data, position, limit, registers);
            break;

        case 15: // '\017'
            position = ArrayDecoders.decodeVarint32(data, position, registers);
            registers.object1 = Integer.valueOf(CodedInputStream.decodeZigZag32(registers.int1));
            break;

        case 16: // '\020'
            position = ArrayDecoders.decodeVarint64(data, position, registers);
            registers.object1 = Long.valueOf(CodedInputStream.decodeZigZag64(registers.long1));
            break;

        case 17: // '\021'
            position = ArrayDecoders.decodeStringRequireUtf8(data, position, registers);
            break;

        default:
            throw new RuntimeException("unsupported field type.");
        }
        return position;
    }

    private int decodeMapEntry(byte data[], int position, int limit, MapEntryLite.Metadata metadata, Map target, ArrayDecoders.Registers registers)
        throws IOException
    {
        position = ArrayDecoders.decodeVarint32(data, position, registers);
        int length = registers.int1;
        if(length < 0 || length > limit - position)
            throw InvalidProtocolBufferException.truncatedMessage();
        int end = position + length;
        Object key = metadata.defaultKey;
        Object value = metadata.defaultValue;
        do
            if(position < end)
            {
                int tag = data[position++];
                if(tag < 0)
                {
                    position = ArrayDecoders.decodeVarint32(tag, data, position, registers);
                    tag = registers.int1;
                }
                int fieldNumber = tag >>> 3;
                int wireType = tag & 7;
                switch(fieldNumber)
                {
                default:
                    break;

                case 1: // '\001'
                    if(wireType == metadata.keyType.getWireType())
                    {
                        position = decodeMapEntryValue(data, position, limit, metadata.keyType, null, registers);
                        key = registers.object1;
                        continue;
                    }
                    break;

                case 2: // '\002'
                    if(wireType != metadata.valueType.getWireType())
                        break;
                    position = decodeMapEntryValue(data, position, limit, metadata.valueType, metadata.defaultValue.getClass(), registers);
                    value = registers.object1;
                    continue;
                }
                position = ArrayDecoders.skipField(tag, data, position, limit, registers);
            } else
            {
                if(position != end)
                    throw InvalidProtocolBufferException.parseFailure();
                target.put(key, value);
                return end;
            }
        while(true);
    }

    private int parseRepeatedField(Object message, byte data[], int position, int limit, int tag, int number, int wireType, 
            int bufferPosition, long typeAndOffset, int fieldType, long fieldOffset, ArrayDecoders.Registers registers)
        throws IOException
    {
        Internal.ProtobufList list = (Internal.ProtobufList)UNSAFE.getObject(message, fieldOffset);
        if(!list.isModifiable())
        {
            int size = list.size();
            list = list.mutableCopyWithCapacity(size != 0 ? size * 2 : 10);
            UNSAFE.putObject(message, fieldOffset, list);
        }
        switch(fieldType)
        {
        default:
            break;

        case 18: // '\022'
        case 35: // '#'
            if(wireType == 2)
            {
                position = ArrayDecoders.decodePackedDoubleList(data, position, list, registers);
                break;
            }
            if(wireType == 1)
                position = ArrayDecoders.decodeDoubleList(tag, data, position, limit, list, registers);
            break;

        case 19: // '\023'
        case 36: // '$'
            if(wireType == 2)
            {
                position = ArrayDecoders.decodePackedFloatList(data, position, list, registers);
                break;
            }
            if(wireType == 5)
                position = ArrayDecoders.decodeFloatList(tag, data, position, limit, list, registers);
            break;

        case 20: // '\024'
        case 21: // '\025'
        case 37: // '%'
        case 38: // '&'
            if(wireType == 2)
            {
                position = ArrayDecoders.decodePackedVarint64List(data, position, list, registers);
                break;
            }
            if(wireType == 0)
                position = ArrayDecoders.decodeVarint64List(tag, data, position, limit, list, registers);
            break;

        case 22: // '\026'
        case 29: // '\035'
        case 39: // '\''
        case 43: // '+'
            if(wireType == 2)
            {
                position = ArrayDecoders.decodePackedVarint32List(data, position, list, registers);
                break;
            }
            if(wireType == 0)
                position = ArrayDecoders.decodeVarint32List(tag, data, position, limit, list, registers);
            break;

        case 23: // '\027'
        case 32: // ' '
        case 40: // '('
        case 46: // '.'
            if(wireType == 2)
            {
                position = ArrayDecoders.decodePackedFixed64List(data, position, list, registers);
                break;
            }
            if(wireType == 1)
                position = ArrayDecoders.decodeFixed64List(tag, data, position, limit, list, registers);
            break;

        case 24: // '\030'
        case 31: // '\037'
        case 41: // ')'
        case 45: // '-'
            if(wireType == 2)
            {
                position = ArrayDecoders.decodePackedFixed32List(data, position, list, registers);
                break;
            }
            if(wireType == 5)
                position = ArrayDecoders.decodeFixed32List(tag, data, position, limit, list, registers);
            break;

        case 25: // '\031'
        case 42: // '*'
            if(wireType == 2)
            {
                position = ArrayDecoders.decodePackedBoolList(data, position, list, registers);
                break;
            }
            if(wireType == 0)
                position = ArrayDecoders.decodeBoolList(tag, data, position, limit, list, registers);
            break;

        case 26: // '\032'
            if(wireType != 2)
                break;
            if((typeAndOffset & 0x20000000L) == 0L)
                position = ArrayDecoders.decodeStringList(tag, data, position, limit, list, registers);
            else
                position = ArrayDecoders.decodeStringListRequireUtf8(tag, data, position, limit, list, registers);
            break;

        case 27: // '\033'
            if(wireType == 2)
                position = ArrayDecoders.decodeMessageList(getMessageFieldSchema(bufferPosition), tag, data, position, limit, list, registers);
            break;

        case 28: // '\034'
            if(wireType == 2)
                position = ArrayDecoders.decodeBytesList(tag, data, position, limit, list, registers);
            break;

        case 30: // '\036'
        case 44: // ','
            if(wireType == 2)
            {
                position = ArrayDecoders.decodePackedVarint32List(data, position, list, registers);
            } else
            {
                if(wireType != 0)
                    break;
                position = ArrayDecoders.decodeVarint32List(tag, data, position, limit, list, registers);
            }
            SchemaUtil.filterUnknownEnumList(message, number, list, getEnumFieldVerifier(bufferPosition), null, unknownFieldSchema);
            break;

        case 33: // '!'
        case 47: // '/'
            if(wireType == 2)
            {
                position = ArrayDecoders.decodePackedSInt32List(data, position, list, registers);
                break;
            }
            if(wireType == 0)
                position = ArrayDecoders.decodeSInt32List(tag, data, position, limit, list, registers);
            break;

        case 34: // '"'
        case 48: // '0'
            if(wireType == 2)
            {
                position = ArrayDecoders.decodePackedSInt64List(data, position, list, registers);
                break;
            }
            if(wireType == 0)
                position = ArrayDecoders.decodeSInt64List(tag, data, position, limit, list, registers);
            break;

        case 49: // '1'
            if(wireType == 3)
                position = ArrayDecoders.decodeGroupList(getMessageFieldSchema(bufferPosition), tag, data, position, limit, list, registers);
            break;
        }
        return position;
    }

    private int parseMapField(Object message, byte data[], int position, int limit, int bufferPosition, long fieldOffset, 
            ArrayDecoders.Registers registers)
        throws IOException
    {
        Unsafe unsafe = UNSAFE;
        Object mapDefaultEntry = getMapFieldDefaultEntry(bufferPosition);
        Object mapField = unsafe.getObject(message, fieldOffset);
        if(mapFieldSchema.isImmutable(mapField))
        {
            Object oldMapField = mapField;
            mapField = mapFieldSchema.newMapField(mapDefaultEntry);
            mapFieldSchema.mergeFrom(mapField, oldMapField);
            unsafe.putObject(message, fieldOffset, mapField);
        }
        return decodeMapEntry(data, position, limit, mapFieldSchema.forMapMetadata(mapDefaultEntry), mapFieldSchema.forMutableMapData(mapField), registers);
    }

    private int parseOneofField(Object message, byte data[], int position, int limit, int tag, int number, int wireType, 
            int typeAndOffset, int fieldType, long fieldOffset, int bufferPosition, ArrayDecoders.Registers registers)
        throws IOException
    {
        Unsafe unsafe = UNSAFE;
        long oneofCaseOffset = buffer[bufferPosition + 2] & 0xfffff;
        switch(fieldType)
        {
        default:
            break;

        case 51: // '3'
            if(wireType == 1)
            {
                unsafe.putObject(message, fieldOffset, Double.valueOf(ArrayDecoders.decodeDouble(data, position)));
                position += 8;
                unsafe.putInt(message, oneofCaseOffset, number);
            }
            break;

        case 52: // '4'
            if(wireType == 5)
            {
                unsafe.putObject(message, fieldOffset, Float.valueOf(ArrayDecoders.decodeFloat(data, position)));
                position += 4;
                unsafe.putInt(message, oneofCaseOffset, number);
            }
            break;

        case 53: // '5'
        case 54: // '6'
            if(wireType == 0)
            {
                position = ArrayDecoders.decodeVarint64(data, position, registers);
                unsafe.putObject(message, fieldOffset, Long.valueOf(registers.long1));
                unsafe.putInt(message, oneofCaseOffset, number);
            }
            break;

        case 55: // '7'
        case 62: // '>'
            if(wireType == 0)
            {
                position = ArrayDecoders.decodeVarint32(data, position, registers);
                unsafe.putObject(message, fieldOffset, Integer.valueOf(registers.int1));
                unsafe.putInt(message, oneofCaseOffset, number);
            }
            break;

        case 56: // '8'
        case 65: // 'A'
            if(wireType == 1)
            {
                unsafe.putObject(message, fieldOffset, Long.valueOf(ArrayDecoders.decodeFixed64(data, position)));
                position += 8;
                unsafe.putInt(message, oneofCaseOffset, number);
            }
            break;

        case 57: // '9'
        case 64: // '@'
            if(wireType == 5)
            {
                unsafe.putObject(message, fieldOffset, Integer.valueOf(ArrayDecoders.decodeFixed32(data, position)));
                position += 4;
                unsafe.putInt(message, oneofCaseOffset, number);
            }
            break;

        case 58: // ':'
            if(wireType == 0)
            {
                position = ArrayDecoders.decodeVarint64(data, position, registers);
                unsafe.putObject(message, fieldOffset, Boolean.valueOf(registers.long1 != 0L));
                unsafe.putInt(message, oneofCaseOffset, number);
            }
            break;

        case 59: // ';'
            if(wireType != 2)
                break;
            position = ArrayDecoders.decodeVarint32(data, position, registers);
            int length = registers.int1;
            if(length == 0)
            {
                unsafe.putObject(message, fieldOffset, "");
            } else
            {
                if((typeAndOffset & 0x20000000) != 0 && !Utf8.isValidUtf8(data, position, position + length))
                    throw InvalidProtocolBufferException.invalidUtf8();
                String value = new String(data, position, length, Internal.UTF_8);
                unsafe.putObject(message, fieldOffset, value);
                position += length;
            }
            unsafe.putInt(message, oneofCaseOffset, number);
            break;

        case 60: // '<'
            if(wireType == 2)
            {
                Object current = mutableOneofMessageFieldForMerge(message, number, bufferPosition);
                position = ArrayDecoders.mergeMessageField(current, getMessageFieldSchema(bufferPosition), data, position, limit, registers);
                storeOneofMessageField(message, number, bufferPosition, current);
            }
            break;

        case 61: // '='
            if(wireType == 2)
            {
                position = ArrayDecoders.decodeBytes(data, position, registers);
                unsafe.putObject(message, fieldOffset, registers.object1);
                unsafe.putInt(message, oneofCaseOffset, number);
            }
            break;

        case 63: // '?'
            if(wireType != 0)
                break;
            position = ArrayDecoders.decodeVarint32(data, position, registers);
            int enumValue = registers.int1;
            Internal.EnumVerifier enumVerifier = getEnumFieldVerifier(bufferPosition);
            if(enumVerifier == null || enumVerifier.isInRange(enumValue))
            {
                unsafe.putObject(message, fieldOffset, Integer.valueOf(enumValue));
                unsafe.putInt(message, oneofCaseOffset, number);
            } else
            {
                getMutableUnknownFields(message).storeField(tag, Long.valueOf(enumValue));
            }
            break;

        case 66: // 'B'
            if(wireType == 0)
            {
                position = ArrayDecoders.decodeVarint32(data, position, registers);
                unsafe.putObject(message, fieldOffset, Integer.valueOf(CodedInputStream.decodeZigZag32(registers.int1)));
                unsafe.putInt(message, oneofCaseOffset, number);
            }
            break;

        case 67: // 'C'
            if(wireType == 0)
            {
                position = ArrayDecoders.decodeVarint64(data, position, registers);
                unsafe.putObject(message, fieldOffset, Long.valueOf(CodedInputStream.decodeZigZag64(registers.long1)));
                unsafe.putInt(message, oneofCaseOffset, number);
            }
            break;

        case 68: // 'D'
            if(wireType == 3)
            {
                Object current = mutableOneofMessageFieldForMerge(message, number, bufferPosition);
                int endTag = tag & -8 | 4;
                position = ArrayDecoders.mergeGroupField(current, getMessageFieldSchema(bufferPosition), data, position, limit, endTag, registers);
                storeOneofMessageField(message, number, bufferPosition, current);
            }
            break;
        }
        return position;
    }

    private Schema getMessageFieldSchema(int pos)
    {
        int index = (pos / 3) * 2;
        Schema schema = (Schema)objects[index];
        if(schema != null)
        {
            return schema;
        } else
        {
            schema = Protobuf.getInstance().schemaFor((Class)objects[index + 1]);
            objects[index] = schema;
            return schema;
        }
    }

    private Object getMapFieldDefaultEntry(int pos)
    {
        return objects[(pos / 3) * 2];
    }

    private Internal.EnumVerifier getEnumFieldVerifier(int pos)
    {
        return (Internal.EnumVerifier)objects[(pos / 3) * 2 + 1];
    }

    int parseProto2Message(Object message, byte data[], int position, int limit, int endGroup, ArrayDecoders.Registers registers)
        throws IOException
    {
        checkMutable(message);
        Unsafe unsafe = UNSAFE;
        int currentPresenceFieldOffset = 0xfffff;
        int currentPresenceField = 0;
        int tag = 0;
        int oldNumber = -1;
        int pos = 0;
        do
        {
            if(position >= limit)
                break;
            tag = data[position++];
            if(tag < 0)
            {
                position = ArrayDecoders.decodeVarint32(tag, data, position, registers);
                tag = registers.int1;
            }
            int number = tag >>> 3;
            int wireType = tag & 7;
            if(number > oldNumber)
                pos = positionForFieldNumber(number, pos / 3);
            else
                pos = positionForFieldNumber(number);
            oldNumber = number;
            if(pos == -1)
            {
                pos = 0;
            } else
            {
                int typeAndOffset = buffer[pos + 1];
                int fieldType = type(typeAndOffset);
                long fieldOffset = offset(typeAndOffset);
                if(fieldType <= 17)
                {
                    int presenceMaskAndOffset = buffer[pos + 2];
                    int presenceMask = 1 << (presenceMaskAndOffset >>> 20);
                    int presenceFieldOffset = presenceMaskAndOffset & 0xfffff;
                    if(presenceFieldOffset != currentPresenceFieldOffset)
                    {
                        if(currentPresenceFieldOffset != 0xfffff)
                            unsafe.putInt(message, currentPresenceFieldOffset, currentPresenceField);
                        currentPresenceFieldOffset = presenceFieldOffset;
                        currentPresenceField = unsafe.getInt(message, presenceFieldOffset);
                    }
                    switch(fieldType)
                    {
                    case 0: // '\0'
                        if(wireType == 1)
                        {
                            UnsafeUtil.putDouble(message, fieldOffset, ArrayDecoders.decodeDouble(data, position));
                            position += 8;
                            currentPresenceField |= presenceMask;
                            continue;
                        }
                        break;

                    case 1: // '\001'
                        if(wireType == 5)
                        {
                            UnsafeUtil.putFloat(message, fieldOffset, ArrayDecoders.decodeFloat(data, position));
                            position += 4;
                            currentPresenceField |= presenceMask;
                            continue;
                        }
                        break;

                    case 2: // '\002'
                    case 3: // '\003'
                        if(wireType == 0)
                        {
                            position = ArrayDecoders.decodeVarint64(data, position, registers);
                            unsafe.putLong(message, fieldOffset, registers.long1);
                            currentPresenceField |= presenceMask;
                            continue;
                        }
                        break;

                    case 4: // '\004'
                    case 11: // '\013'
                        if(wireType == 0)
                        {
                            position = ArrayDecoders.decodeVarint32(data, position, registers);
                            unsafe.putInt(message, fieldOffset, registers.int1);
                            currentPresenceField |= presenceMask;
                            continue;
                        }
                        break;

                    case 5: // '\005'
                    case 14: // '\016'
                        if(wireType == 1)
                        {
                            unsafe.putLong(message, fieldOffset, ArrayDecoders.decodeFixed64(data, position));
                            position += 8;
                            currentPresenceField |= presenceMask;
                            continue;
                        }
                        break;

                    case 6: // '\006'
                    case 13: // '\r'
                        if(wireType == 5)
                        {
                            unsafe.putInt(message, fieldOffset, ArrayDecoders.decodeFixed32(data, position));
                            position += 4;
                            currentPresenceField |= presenceMask;
                            continue;
                        }
                        break;

                    case 7: // '\007'
                        if(wireType == 0)
                        {
                            position = ArrayDecoders.decodeVarint64(data, position, registers);
                            UnsafeUtil.putBoolean(message, fieldOffset, registers.long1 != 0L);
                            currentPresenceField |= presenceMask;
                            continue;
                        }
                        break;

                    case 8: // '\b'
                        if(wireType == 2)
                        {
                            if((typeAndOffset & 0x20000000) == 0)
                                position = ArrayDecoders.decodeString(data, position, registers);
                            else
                                position = ArrayDecoders.decodeStringRequireUtf8(data, position, registers);
                            unsafe.putObject(message, fieldOffset, registers.object1);
                            currentPresenceField |= presenceMask;
                            continue;
                        }
                        break;

                    case 9: // '\t'
                        if(wireType == 2)
                        {
                            Object current = mutableMessageFieldForMerge(message, pos);
                            position = ArrayDecoders.mergeMessageField(current, getMessageFieldSchema(pos), data, position, limit, registers);
                            storeMessageField(message, pos, current);
                            currentPresenceField |= presenceMask;
                            continue;
                        }
                        break;

                    case 10: // '\n'
                        if(wireType == 2)
                        {
                            position = ArrayDecoders.decodeBytes(data, position, registers);
                            unsafe.putObject(message, fieldOffset, registers.object1);
                            currentPresenceField |= presenceMask;
                            continue;
                        }
                        break;

                    case 12: // '\f'
                        if(wireType == 0)
                        {
                            position = ArrayDecoders.decodeVarint32(data, position, registers);
                            int enumValue = registers.int1;
                            Internal.EnumVerifier enumVerifier = getEnumFieldVerifier(pos);
                            if(enumVerifier == null || enumVerifier.isInRange(enumValue))
                            {
                                unsafe.putInt(message, fieldOffset, enumValue);
                                currentPresenceField |= presenceMask;
                            } else
                            {
                                getMutableUnknownFields(message).storeField(tag, Long.valueOf(enumValue));
                            }
                            continue;
                        }
                        break;

                    case 15: // '\017'
                        if(wireType == 0)
                        {
                            position = ArrayDecoders.decodeVarint32(data, position, registers);
                            unsafe.putInt(message, fieldOffset, CodedInputStream.decodeZigZag32(registers.int1));
                            currentPresenceField |= presenceMask;
                            continue;
                        }
                        break;

                    case 16: // '\020'
                        if(wireType == 0)
                        {
                            position = ArrayDecoders.decodeVarint64(data, position, registers);
                            unsafe.putLong(message, fieldOffset, CodedInputStream.decodeZigZag64(registers.long1));
                            currentPresenceField |= presenceMask;
                            continue;
                        }
                        break;

                    case 17: // '\021'
                        if(wireType == 3)
                        {
                            Object current = mutableMessageFieldForMerge(message, pos);
                            int endTag = number << 3 | 4;
                            position = ArrayDecoders.mergeGroupField(current, getMessageFieldSchema(pos), data, position, limit, endTag, registers);
                            storeMessageField(message, pos, current);
                            currentPresenceField |= presenceMask;
                            continue;
                        }
                        break;
                    }
                } else
                if(fieldType == 27)
                {
                    if(wireType == 2)
                    {
                        Internal.ProtobufList list = (Internal.ProtobufList)unsafe.getObject(message, fieldOffset);
                        if(!list.isModifiable())
                        {
                            int size = list.size();
                            list = list.mutableCopyWithCapacity(size != 0 ? size * 2 : 10);
                            unsafe.putObject(message, fieldOffset, list);
                        }
                        position = ArrayDecoders.decodeMessageList(getMessageFieldSchema(pos), tag, data, position, limit, list, registers);
                        continue;
                    }
                } else
                if(fieldType <= 49)
                {
                    int oldPosition = position;
                    position = parseRepeatedField(message, data, position, limit, tag, number, wireType, pos, typeAndOffset, fieldType, fieldOffset, registers);
                    if(position != oldPosition)
                        continue;
                } else
                if(fieldType == 50)
                {
                    if(wireType == 2)
                    {
                        int oldPosition = position;
                        position = parseMapField(message, data, position, limit, pos, fieldOffset, registers);
                        if(position != oldPosition)
                            continue;
                    }
                } else
                {
                    int oldPosition = position;
                    position = parseOneofField(message, data, position, limit, tag, number, wireType, typeAndOffset, fieldType, fieldOffset, pos, registers);
                    if(position != oldPosition)
                        continue;
                }
            }
            if(tag == endGroup && endGroup != 0)
                break;
            if(hasExtensions && registers.extensionRegistry != ExtensionRegistryLite.getEmptyRegistry())
                position = ArrayDecoders.decodeExtensionOrUnknownField(tag, data, position, limit, message, defaultInstance, unknownFieldSchema, registers);
            else
                position = ArrayDecoders.decodeUnknownField(tag, data, position, limit, getMutableUnknownFields(message), registers);
        } while(true);
        if(currentPresenceFieldOffset != 0xfffff)
            unsafe.putInt(message, currentPresenceFieldOffset, currentPresenceField);
        UnknownFieldSetLite unknownFields = null;
        for(int i = checkInitializedCount; i < repeatedFieldOffsetStart; i++)
            unknownFields = (UnknownFieldSetLite)filterMapUnknownEnumValues(message, intArray[i], unknownFields, unknownFieldSchema, message);

        if(unknownFields != null)
            unknownFieldSchema.setBuilderToMessage(message, unknownFields);
        if(endGroup == 0)
        {
            if(position != limit)
                throw InvalidProtocolBufferException.parseFailure();
        } else
        if(position > limit || tag != endGroup)
            throw InvalidProtocolBufferException.parseFailure();
        return position;
    }

    private Object mutableMessageFieldForMerge(Object message, int pos)
    {
        Schema fieldSchema = getMessageFieldSchema(pos);
        long offset = offset(typeAndOffsetAt(pos));
        if(!isFieldPresent(message, pos))
            return fieldSchema.newInstance();
        Object current = UNSAFE.getObject(message, offset);
        if(isMutable(current))
            return current;
        Object newMessage = fieldSchema.newInstance();
        if(current != null)
            fieldSchema.mergeFrom(newMessage, current);
        return newMessage;
    }

    private void storeMessageField(Object message, int pos, Object field)
    {
        UNSAFE.putObject(message, offset(typeAndOffsetAt(pos)), field);
        setFieldPresent(message, pos);
    }

    private Object mutableOneofMessageFieldForMerge(Object message, int fieldNumber, int pos)
    {
        Schema fieldSchema = getMessageFieldSchema(pos);
        if(!isOneofPresent(message, fieldNumber, pos))
            return fieldSchema.newInstance();
        Object current = UNSAFE.getObject(message, offset(typeAndOffsetAt(pos)));
        if(isMutable(current))
            return current;
        Object newMessage = fieldSchema.newInstance();
        if(current != null)
            fieldSchema.mergeFrom(newMessage, current);
        return newMessage;
    }

    private void storeOneofMessageField(Object message, int fieldNumber, int pos, Object field)
    {
        UNSAFE.putObject(message, offset(typeAndOffsetAt(pos)), field);
        setOneofPresent(message, fieldNumber, pos);
    }

    private int parseProto3Message(Object message, byte data[], int position, int limit, ArrayDecoders.Registers registers)
        throws IOException
    {
        checkMutable(message);
        Unsafe unsafe = UNSAFE;
        int currentPresenceFieldOffset = 0xfffff;
        int currentPresenceField = 0;
        int tag = 0;
        int oldNumber = -1;
        int pos = 0;
        do
            if(position < limit)
            {
                tag = data[position++];
                if(tag < 0)
                {
                    position = ArrayDecoders.decodeVarint32(tag, data, position, registers);
                    tag = registers.int1;
                }
                int number = tag >>> 3;
                int wireType = tag & 7;
                if(number > oldNumber)
                    pos = positionForFieldNumber(number, pos / 3);
                else
                    pos = positionForFieldNumber(number);
                oldNumber = number;
                if(pos == -1)
                {
                    pos = 0;
                } else
                {
                    int typeAndOffset = buffer[pos + 1];
                    int fieldType = type(typeAndOffset);
                    long fieldOffset = offset(typeAndOffset);
                    if(fieldType <= 17)
                    {
                        int presenceMaskAndOffset = buffer[pos + 2];
                        int presenceMask = 1 << (presenceMaskAndOffset >>> 20);
                        int presenceFieldOffset = presenceMaskAndOffset & 0xfffff;
                        if(presenceFieldOffset != currentPresenceFieldOffset)
                        {
                            if(currentPresenceFieldOffset != 0xfffff)
                                unsafe.putInt(message, currentPresenceFieldOffset, currentPresenceField);
                            if(presenceFieldOffset != 0xfffff)
                                currentPresenceField = unsafe.getInt(message, presenceFieldOffset);
                            currentPresenceFieldOffset = presenceFieldOffset;
                        }
                        switch(fieldType)
                        {
                        case 0: // '\0'
                            if(wireType == 1)
                            {
                                UnsafeUtil.putDouble(message, fieldOffset, ArrayDecoders.decodeDouble(data, position));
                                position += 8;
                                currentPresenceField |= presenceMask;
                                continue;
                            }
                            break;

                        case 1: // '\001'
                            if(wireType == 5)
                            {
                                UnsafeUtil.putFloat(message, fieldOffset, ArrayDecoders.decodeFloat(data, position));
                                position += 4;
                                currentPresenceField |= presenceMask;
                                continue;
                            }
                            break;

                        case 2: // '\002'
                        case 3: // '\003'
                            if(wireType == 0)
                            {
                                position = ArrayDecoders.decodeVarint64(data, position, registers);
                                unsafe.putLong(message, fieldOffset, registers.long1);
                                currentPresenceField |= presenceMask;
                                continue;
                            }
                            break;

                        case 4: // '\004'
                        case 11: // '\013'
                            if(wireType == 0)
                            {
                                position = ArrayDecoders.decodeVarint32(data, position, registers);
                                unsafe.putInt(message, fieldOffset, registers.int1);
                                currentPresenceField |= presenceMask;
                                continue;
                            }
                            break;

                        case 5: // '\005'
                        case 14: // '\016'
                            if(wireType == 1)
                            {
                                unsafe.putLong(message, fieldOffset, ArrayDecoders.decodeFixed64(data, position));
                                position += 8;
                                currentPresenceField |= presenceMask;
                                continue;
                            }
                            break;

                        case 6: // '\006'
                        case 13: // '\r'
                            if(wireType == 5)
                            {
                                unsafe.putInt(message, fieldOffset, ArrayDecoders.decodeFixed32(data, position));
                                position += 4;
                                currentPresenceField |= presenceMask;
                                continue;
                            }
                            break;

                        case 7: // '\007'
                            if(wireType == 0)
                            {
                                position = ArrayDecoders.decodeVarint64(data, position, registers);
                                UnsafeUtil.putBoolean(message, fieldOffset, registers.long1 != 0L);
                                currentPresenceField |= presenceMask;
                                continue;
                            }
                            break;

                        case 8: // '\b'
                            if(wireType == 2)
                            {
                                if((typeAndOffset & 0x20000000) == 0)
                                    position = ArrayDecoders.decodeString(data, position, registers);
                                else
                                    position = ArrayDecoders.decodeStringRequireUtf8(data, position, registers);
                                unsafe.putObject(message, fieldOffset, registers.object1);
                                currentPresenceField |= presenceMask;
                                continue;
                            }
                            break;

                        case 9: // '\t'
                            if(wireType == 2)
                            {
                                Object current = mutableMessageFieldForMerge(message, pos);
                                position = ArrayDecoders.mergeMessageField(current, getMessageFieldSchema(pos), data, position, limit, registers);
                                storeMessageField(message, pos, current);
                                currentPresenceField |= presenceMask;
                                continue;
                            }
                            break;

                        case 10: // '\n'
                            if(wireType == 2)
                            {
                                position = ArrayDecoders.decodeBytes(data, position, registers);
                                unsafe.putObject(message, fieldOffset, registers.object1);
                                currentPresenceField |= presenceMask;
                                continue;
                            }
                            break;

                        case 12: // '\f'
                            if(wireType == 0)
                            {
                                position = ArrayDecoders.decodeVarint32(data, position, registers);
                                unsafe.putInt(message, fieldOffset, registers.int1);
                                currentPresenceField |= presenceMask;
                                continue;
                            }
                            break;

                        case 15: // '\017'
                            if(wireType == 0)
                            {
                                position = ArrayDecoders.decodeVarint32(data, position, registers);
                                unsafe.putInt(message, fieldOffset, CodedInputStream.decodeZigZag32(registers.int1));
                                currentPresenceField |= presenceMask;
                                continue;
                            }
                            break;

                        case 16: // '\020'
                            if(wireType == 0)
                            {
                                position = ArrayDecoders.decodeVarint64(data, position, registers);
                                unsafe.putLong(message, fieldOffset, CodedInputStream.decodeZigZag64(registers.long1));
                                currentPresenceField |= presenceMask;
                                continue;
                            }
                            break;
                        }
                    } else
                    if(fieldType == 27)
                    {
                        if(wireType == 2)
                        {
                            Internal.ProtobufList list = (Internal.ProtobufList)unsafe.getObject(message, fieldOffset);
                            if(!list.isModifiable())
                            {
                                int size = list.size();
                                list = list.mutableCopyWithCapacity(size != 0 ? size * 2 : 10);
                                unsafe.putObject(message, fieldOffset, list);
                            }
                            position = ArrayDecoders.decodeMessageList(getMessageFieldSchema(pos), tag, data, position, limit, list, registers);
                            continue;
                        }
                    } else
                    if(fieldType <= 49)
                    {
                        int oldPosition = position;
                        position = parseRepeatedField(message, data, position, limit, tag, number, wireType, pos, typeAndOffset, fieldType, fieldOffset, registers);
                        if(position != oldPosition)
                            continue;
                    } else
                    if(fieldType == 50)
                    {
                        if(wireType == 2)
                        {
                            int oldPosition = position;
                            position = parseMapField(message, data, position, limit, pos, fieldOffset, registers);
                            if(position != oldPosition)
                                continue;
                        }
                    } else
                    {
                        int oldPosition = position;
                        position = parseOneofField(message, data, position, limit, tag, number, wireType, typeAndOffset, fieldType, fieldOffset, pos, registers);
                        if(position != oldPosition)
                            continue;
                    }
                }
                position = ArrayDecoders.decodeUnknownField(tag, data, position, limit, getMutableUnknownFields(message), registers);
            } else
            {
                if(currentPresenceFieldOffset != 0xfffff)
                    unsafe.putInt(message, currentPresenceFieldOffset, currentPresenceField);
                if(position != limit)
                    throw InvalidProtocolBufferException.parseFailure();
                return position;
            }
        while(true);
    }

    public void mergeFrom(Object message, byte data[], int position, int limit, ArrayDecoders.Registers registers)
        throws IOException
    {
        if(proto3)
            parseProto3Message(message, data, position, limit, registers);
        else
            parseProto2Message(message, data, position, limit, 0, registers);
    }

    public void makeImmutable(Object message)
    {
        if(!isMutable(message))
            return;
        if(message instanceof GeneratedMessageLite)
        {
            GeneratedMessageLite generatedMessage = (GeneratedMessageLite)message;
            generatedMessage.clearMemoizedSerializedSize();
            generatedMessage.clearMemoizedHashCode();
            generatedMessage.markImmutable();
        }
        int bufferLength = buffer.length;
        for(int pos = 0; pos < bufferLength; pos += 3)
        {
            int typeAndOffset = typeAndOffsetAt(pos);
            long offset = offset(typeAndOffset);
            switch(type(typeAndOffset))
            {
            case 10: // '\n'
            case 11: // '\013'
            case 12: // '\f'
            case 13: // '\r'
            case 14: // '\016'
            case 15: // '\017'
            case 16: // '\020'
            default:
                break;

            case 9: // '\t'
            case 17: // '\021'
                if(isFieldPresent(message, pos))
                    getMessageFieldSchema(pos).makeImmutable(UNSAFE.getObject(message, offset));
                break;

            case 18: // '\022'
            case 19: // '\023'
            case 20: // '\024'
            case 21: // '\025'
            case 22: // '\026'
            case 23: // '\027'
            case 24: // '\030'
            case 25: // '\031'
            case 26: // '\032'
            case 27: // '\033'
            case 28: // '\034'
            case 29: // '\035'
            case 30: // '\036'
            case 31: // '\037'
            case 32: // ' '
            case 33: // '!'
            case 34: // '"'
            case 35: // '#'
            case 36: // '$'
            case 37: // '%'
            case 38: // '&'
            case 39: // '\''
            case 40: // '('
            case 41: // ')'
            case 42: // '*'
            case 43: // '+'
            case 44: // ','
            case 45: // '-'
            case 46: // '.'
            case 47: // '/'
            case 48: // '0'
            case 49: // '1'
                listFieldSchema.makeImmutableListAt(message, offset);
                break;

            case 50: // '2'
                Object mapField = UNSAFE.getObject(message, offset);
                if(mapField != null)
                    UNSAFE.putObject(message, offset, mapFieldSchema.toImmutable(mapField));
                break;
            }
        }

        unknownFieldSchema.makeImmutable(message);
        if(hasExtensions)
            extensionSchema.makeImmutable(message);
    }

    private final void mergeMap(Object message, int pos, Object mapDefaultEntry, ExtensionRegistryLite extensionRegistry, Reader reader)
        throws IOException
    {
        long offset = offset(typeAndOffsetAt(pos));
        Object mapField = UnsafeUtil.getObject(message, offset);
        if(mapField == null)
        {
            mapField = mapFieldSchema.newMapField(mapDefaultEntry);
            UnsafeUtil.putObject(message, offset, mapField);
        } else
        if(mapFieldSchema.isImmutable(mapField))
        {
            Object oldMapField = mapField;
            mapField = mapFieldSchema.newMapField(mapDefaultEntry);
            mapFieldSchema.mergeFrom(mapField, oldMapField);
            UnsafeUtil.putObject(message, offset, mapField);
        }
        reader.readMap(mapFieldSchema.forMutableMapData(mapField), mapFieldSchema.forMapMetadata(mapDefaultEntry), extensionRegistry);
    }

    private Object filterMapUnknownEnumValues(Object message, int pos, Object unknownFields, UnknownFieldSchema unknownFieldSchema, Object containerMessage)
    {
        int fieldNumber = numberAt(pos);
        long offset = offset(typeAndOffsetAt(pos));
        Object mapField = UnsafeUtil.getObject(message, offset);
        if(mapField == null)
            return unknownFields;
        Internal.EnumVerifier enumVerifier = getEnumFieldVerifier(pos);
        if(enumVerifier == null)
        {
            return unknownFields;
        } else
        {
            Map mapData = mapFieldSchema.forMutableMapData(mapField);
            unknownFields = filterUnknownEnumMap(pos, fieldNumber, mapData, enumVerifier, unknownFields, unknownFieldSchema, containerMessage);
            return unknownFields;
        }
    }

    private Object filterUnknownEnumMap(int pos, int number, Map mapData, Internal.EnumVerifier enumVerifier, Object unknownFields, UnknownFieldSchema unknownFieldSchema, Object containerMessage)
    {
        MapEntryLite.Metadata metadata = mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(pos));
        Iterator it = mapData.entrySet().iterator();
        do
        {
            if(!it.hasNext())
                break;
            java.util.Map.Entry entry = (java.util.Map.Entry)it.next();
            if(!enumVerifier.isInRange(((Integer)entry.getValue()).intValue()))
            {
                if(unknownFields == null)
                    unknownFields = unknownFieldSchema.getBuilderFromMessage(containerMessage);
                int entrySize = MapEntryLite.computeSerializedSize(metadata, entry.getKey(), entry.getValue());
                ByteString.CodedBuilder codedBuilder = ByteString.newCodedBuilder(entrySize);
                CodedOutputStream codedOutput = codedBuilder.getCodedOutput();
                try
                {
                    MapEntryLite.writeTo(codedOutput, metadata, entry.getKey(), entry.getValue());
                }
                catch(IOException e)
                {
                    throw new RuntimeException(e);
                }
                unknownFieldSchema.addLengthDelimited(unknownFields, number, codedBuilder.build());
                it.remove();
            }
        } while(true);
        return unknownFields;
    }

    public final boolean isInitialized(Object message)
    {
        int currentPresenceFieldOffset = 0xfffff;
        int currentPresenceField = 0;
        for(int i = 0; i < checkInitializedCount; i++)
        {
            int pos = intArray[i];
            int number = numberAt(pos);
            int typeAndOffset = typeAndOffsetAt(pos);
            int presenceMaskAndOffset = buffer[pos + 2];
            int presenceFieldOffset = presenceMaskAndOffset & 0xfffff;
            int presenceMask = 1 << (presenceMaskAndOffset >>> 20);
            if(presenceFieldOffset != currentPresenceFieldOffset)
            {
                currentPresenceFieldOffset = presenceFieldOffset;
                if(currentPresenceFieldOffset != 0xfffff)
                    currentPresenceField = UNSAFE.getInt(message, presenceFieldOffset);
            }
            if(isRequired(typeAndOffset) && !isFieldPresent(message, pos, currentPresenceFieldOffset, currentPresenceField, presenceMask))
                return false;
            switch(type(typeAndOffset))
            {
            default:
                break;

            case 9: // '\t'
            case 17: // '\021'
                if(isFieldPresent(message, pos, currentPresenceFieldOffset, currentPresenceField, presenceMask) && !isInitialized(message, typeAndOffset, getMessageFieldSchema(pos)))
                    return false;
                break;

            case 27: // '\033'
            case 49: // '1'
                if(!isListInitialized(message, typeAndOffset, pos))
                    return false;
                break;

            case 60: // '<'
            case 68: // 'D'
                if(isOneofPresent(message, number, pos) && !isInitialized(message, typeAndOffset, getMessageFieldSchema(pos)))
                    return false;
                break;

            case 50: // '2'
                if(!isMapInitialized(message, typeAndOffset, pos))
                    return false;
                break;
            }
        }

        return !hasExtensions || extensionSchema.getExtensions(message).isInitialized();
    }

    private static boolean isInitialized(Object message, int typeAndOffset, Schema schema)
    {
        Object nested = UnsafeUtil.getObject(message, offset(typeAndOffset));
        return schema.isInitialized(nested);
    }

    private boolean isListInitialized(Object message, int typeAndOffset, int pos)
    {
        List list = (List)UnsafeUtil.getObject(message, offset(typeAndOffset));
        if(list.isEmpty())
            return true;
        Schema schema = getMessageFieldSchema(pos);
        for(int i = 0; i < list.size(); i++)
        {
            Object nested = list.get(i);
            if(!schema.isInitialized(nested))
                return false;
        }

        return true;
    }

    private boolean isMapInitialized(Object message, int typeAndOffset, int pos)
    {
        Map map = mapFieldSchema.forMapData(UnsafeUtil.getObject(message, offset(typeAndOffset)));
        if(map.isEmpty())
            return true;
        Object mapDefaultEntry = getMapFieldDefaultEntry(pos);
        MapEntryLite.Metadata metadata = mapFieldSchema.forMapMetadata(mapDefaultEntry);
        if(metadata.valueType.getJavaType() != WireFormat.JavaType.MESSAGE)
            return true;
        Schema schema = null;
        for(Iterator iterator = map.values().iterator(); iterator.hasNext();)
        {
            Object nested = iterator.next();
            if(schema == null)
                schema = Protobuf.getInstance().schemaFor(nested.getClass());
            if(!schema.isInitialized(nested))
                return false;
        }

        return true;
    }

    private void writeString(int fieldNumber, Object value, Writer writer)
        throws IOException
    {
        if(value instanceof String)
            writer.writeString(fieldNumber, (String)value);
        else
            writer.writeBytes(fieldNumber, (ByteString)value);
    }

    private void readString(Object message, int typeAndOffset, Reader reader)
        throws IOException
    {
        if(isEnforceUtf8(typeAndOffset))
            UnsafeUtil.putObject(message, offset(typeAndOffset), reader.readStringRequireUtf8());
        else
        if(lite)
            UnsafeUtil.putObject(message, offset(typeAndOffset), reader.readString());
        else
            UnsafeUtil.putObject(message, offset(typeAndOffset), reader.readBytes());
    }

    private void readStringList(Object message, int typeAndOffset, Reader reader)
        throws IOException
    {
        if(isEnforceUtf8(typeAndOffset))
            reader.readStringListRequireUtf8(listFieldSchema.mutableListAt(message, offset(typeAndOffset)));
        else
            reader.readStringList(listFieldSchema.mutableListAt(message, offset(typeAndOffset)));
    }

    private void readMessageList(Object message, int typeAndOffset, Reader reader, Schema schema, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        long offset = offset(typeAndOffset);
        reader.readMessageList(listFieldSchema.mutableListAt(message, offset), schema, extensionRegistry);
    }

    private void readGroupList(Object message, long offset, Reader reader, Schema schema, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        reader.readGroupList(listFieldSchema.mutableListAt(message, offset), schema, extensionRegistry);
    }

    private int numberAt(int pos)
    {
        return buffer[pos];
    }

    private int typeAndOffsetAt(int pos)
    {
        return buffer[pos + 1];
    }

    private int presenceMaskAndOffsetAt(int pos)
    {
        return buffer[pos + 2];
    }

    private static int type(int value)
    {
        return (value & 0xff00000) >>> 20;
    }

    private static boolean isRequired(int value)
    {
        return (value & 0x10000000) != 0;
    }

    private static boolean isEnforceUtf8(int value)
    {
        return (value & 0x20000000) != 0;
    }

    private static long offset(int value)
    {
        return (long)(value & 0xfffff);
    }

    private static boolean isMutable(Object message)
    {
        if(message == null)
            return false;
        if(message instanceof GeneratedMessageLite)
            return ((GeneratedMessageLite)message).isMutable();
        else
            return true;
    }

    private static void checkMutable(Object message)
    {
        if(!isMutable(message))
            throw new IllegalArgumentException((new StringBuilder()).append("Mutating immutable message: ").append(message).toString());
        else
            return;
    }

    private static double doubleAt(Object message, long offset)
    {
        return UnsafeUtil.getDouble(message, offset);
    }

    private static float floatAt(Object message, long offset)
    {
        return UnsafeUtil.getFloat(message, offset);
    }

    private static int intAt(Object message, long offset)
    {
        return UnsafeUtil.getInt(message, offset);
    }

    private static long longAt(Object message, long offset)
    {
        return UnsafeUtil.getLong(message, offset);
    }

    private static boolean booleanAt(Object message, long offset)
    {
        return UnsafeUtil.getBoolean(message, offset);
    }

    private static double oneofDoubleAt(Object message, long offset)
    {
        return ((Double)UnsafeUtil.getObject(message, offset)).doubleValue();
    }

    private static float oneofFloatAt(Object message, long offset)
    {
        return ((Float)UnsafeUtil.getObject(message, offset)).floatValue();
    }

    private static int oneofIntAt(Object message, long offset)
    {
        return ((Integer)UnsafeUtil.getObject(message, offset)).intValue();
    }

    private static long oneofLongAt(Object message, long offset)
    {
        return ((Long)UnsafeUtil.getObject(message, offset)).longValue();
    }

    private static boolean oneofBooleanAt(Object message, long offset)
    {
        return ((Boolean)UnsafeUtil.getObject(message, offset)).booleanValue();
    }

    private boolean arePresentForEquals(Object message, Object other, int pos)
    {
        return isFieldPresent(message, pos) == isFieldPresent(other, pos);
    }

    private boolean isFieldPresent(Object message, int pos, int presenceFieldOffset, int presenceField, int presenceMask)
    {
        if(presenceFieldOffset == 0xfffff)
            return isFieldPresent(message, pos);
        else
            return (presenceField & presenceMask) != 0;
    }

    private boolean isFieldPresent(Object message, int pos)
    {
        int presenceMaskAndOffset = presenceMaskAndOffsetAt(pos);
        long presenceFieldOffset = presenceMaskAndOffset & 0xfffff;
        if(presenceFieldOffset == 0xfffffL)
        {
            int typeAndOffset = typeAndOffsetAt(pos);
            long offset = offset(typeAndOffset);
            switch(type(typeAndOffset))
            {
            case 0: // '\0'
                return Double.doubleToRawLongBits(UnsafeUtil.getDouble(message, offset)) != 0L;

            case 1: // '\001'
                return Float.floatToRawIntBits(UnsafeUtil.getFloat(message, offset)) != 0;

            case 2: // '\002'
                return UnsafeUtil.getLong(message, offset) != 0L;

            case 3: // '\003'
                return UnsafeUtil.getLong(message, offset) != 0L;

            case 4: // '\004'
                return UnsafeUtil.getInt(message, offset) != 0;

            case 5: // '\005'
                return UnsafeUtil.getLong(message, offset) != 0L;

            case 6: // '\006'
                return UnsafeUtil.getInt(message, offset) != 0;

            case 7: // '\007'
                return UnsafeUtil.getBoolean(message, offset);

            case 8: // '\b'
                Object value = UnsafeUtil.getObject(message, offset);
                if(value instanceof String)
                    return !((String)value).isEmpty();
                if(value instanceof ByteString)
                    return !ByteString.EMPTY.equals(value);
                else
                    throw new IllegalArgumentException();

            case 9: // '\t'
                return UnsafeUtil.getObject(message, offset) != null;

            case 10: // '\n'
                return !ByteString.EMPTY.equals(UnsafeUtil.getObject(message, offset));

            case 11: // '\013'
                return UnsafeUtil.getInt(message, offset) != 0;

            case 12: // '\f'
                return UnsafeUtil.getInt(message, offset) != 0;

            case 13: // '\r'
                return UnsafeUtil.getInt(message, offset) != 0;

            case 14: // '\016'
                return UnsafeUtil.getLong(message, offset) != 0L;

            case 15: // '\017'
                return UnsafeUtil.getInt(message, offset) != 0;

            case 16: // '\020'
                return UnsafeUtil.getLong(message, offset) != 0L;

            case 17: // '\021'
                return UnsafeUtil.getObject(message, offset) != null;
            }
            throw new IllegalArgumentException();
        } else
        {
            int presenceMask = 1 << (presenceMaskAndOffset >>> 20);
            return (UnsafeUtil.getInt(message, presenceMaskAndOffset & 0xfffff) & presenceMask) != 0;
        }
    }

    private void setFieldPresent(Object message, int pos)
    {
        int presenceMaskAndOffset = presenceMaskAndOffsetAt(pos);
        long presenceFieldOffset = presenceMaskAndOffset & 0xfffff;
        if(presenceFieldOffset == 0xfffffL)
        {
            return;
        } else
        {
            int presenceMask = 1 << (presenceMaskAndOffset >>> 20);
            UnsafeUtil.putInt(message, presenceFieldOffset, UnsafeUtil.getInt(message, presenceFieldOffset) | presenceMask);
            return;
        }
    }

    private boolean isOneofPresent(Object message, int fieldNumber, int pos)
    {
        int presenceMaskAndOffset = presenceMaskAndOffsetAt(pos);
        return UnsafeUtil.getInt(message, presenceMaskAndOffset & 0xfffff) == fieldNumber;
    }

    private boolean isOneofCaseEqual(Object message, Object other, int pos)
    {
        int presenceMaskAndOffset = presenceMaskAndOffsetAt(pos);
        return UnsafeUtil.getInt(message, presenceMaskAndOffset & 0xfffff) == UnsafeUtil.getInt(other, presenceMaskAndOffset & 0xfffff);
    }

    private void setOneofPresent(Object message, int fieldNumber, int pos)
    {
        int presenceMaskAndOffset = presenceMaskAndOffsetAt(pos);
        UnsafeUtil.putInt(message, presenceMaskAndOffset & 0xfffff, fieldNumber);
    }

    private int positionForFieldNumber(int number)
    {
        if(number >= minFieldNumber && number <= maxFieldNumber)
            return slowPositionForFieldNumber(number, 0);
        else
            return -1;
    }

    private int positionForFieldNumber(int number, int min)
    {
        if(number >= minFieldNumber && number <= maxFieldNumber)
            return slowPositionForFieldNumber(number, min);
        else
            return -1;
    }

    private int slowPositionForFieldNumber(int number, int min)
    {
        for(int max = buffer.length / 3 - 1; min <= max;)
        {
            int mid = max + min >>> 1;
            int pos = mid * 3;
            int midFieldNumber = numberAt(pos);
            if(number == midFieldNumber)
                return pos;
            if(number < midFieldNumber)
                max = mid - 1;
            else
                min = mid + 1;
        }

        return -1;
    }

    int getSchemaSize()
    {
        return buffer.length * 3;
    }

    private static final int INTS_PER_FIELD = 3;
    private static final int OFFSET_BITS = 20;
    private static final int OFFSET_MASK = 0xfffff;
    private static final int FIELD_TYPE_MASK = 0xff00000;
    private static final int REQUIRED_MASK = 0x10000000;
    private static final int ENFORCE_UTF8_MASK = 0x20000000;
    private static final int NO_PRESENCE_SENTINEL = 0xfffff;
    private static final int EMPTY_INT_ARRAY[] = new int[0];
    static final int ONEOF_TYPE_OFFSET = 51;
    private static final Unsafe UNSAFE = UnsafeUtil.getUnsafe();
    private final int buffer[];
    private final Object objects[];
    private final int minFieldNumber;
    private final int maxFieldNumber;
    private final MessageLite defaultInstance;
    private final boolean hasExtensions;
    private final boolean lite;
    private final boolean proto3;
    private final boolean useCachedSizeField;
    private final int intArray[];
    private final int checkInitializedCount;
    private final int repeatedFieldOffsetStart;
    private final NewInstanceSchema newInstanceSchema;
    private final ListFieldSchema listFieldSchema;
    private final UnknownFieldSchema unknownFieldSchema;
    private final ExtensionSchema extensionSchema;
    private final MapFieldSchema mapFieldSchema;

}
