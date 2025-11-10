// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JsonFormat.java

package com.google.protobuf.util;

import com.google.common.base.Preconditions;
import com.google.common.io.BaseEncoding;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonIOException;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.google.gson.stream.JsonReader;
import com.google.protobuf.Any;
import com.google.protobuf.BoolValue;
import com.google.protobuf.ByteString;
import com.google.protobuf.BytesValue;
import com.google.protobuf.Descriptors;
import com.google.protobuf.DoubleValue;
import com.google.protobuf.Duration;
import com.google.protobuf.DynamicMessage;
import com.google.protobuf.FieldMask;
import com.google.protobuf.FloatValue;
import com.google.protobuf.Int32Value;
import com.google.protobuf.Int64Value;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.ListValue;
import com.google.protobuf.Message;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.NullValue;
import com.google.protobuf.StringValue;
import com.google.protobuf.Struct;
import com.google.protobuf.Timestamp;
import com.google.protobuf.TypeRegistry;
import com.google.protobuf.UInt32Value;
import com.google.protobuf.UInt64Value;
import com.google.protobuf.Value;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.ParseException;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.logging.Logger;

// Referenced classes of package com.google.protobuf.util:
//            FieldMaskUtil, Timestamps, Durations

public class JsonFormat
{
    private static class ParserImpl
    {
        private static interface WellKnownTypeParser
        {

            public abstract void merge(ParserImpl parserimpl, JsonElement jsonelement, com.google.protobuf.Message.Builder builder)
                throws InvalidProtocolBufferException;
        }


        void merge(Reader json, com.google.protobuf.Message.Builder builder)
            throws IOException
        {
            try
            {
                JsonReader reader = new JsonReader(json);
                reader.setLenient(false);
                merge(JsonParser.parseReader(reader), builder);
            }
            catch(JsonIOException e)
            {
                if(e.getCause() instanceof IOException)
                    throw (IOException)e.getCause();
                else
                    throw new InvalidProtocolBufferException(e.getMessage(), e);
            }
            catch(RuntimeException e)
            {
                throw new InvalidProtocolBufferException(e.getMessage(), e);
            }
        }

        void merge(String json, com.google.protobuf.Message.Builder builder)
            throws InvalidProtocolBufferException
        {
            try
            {
                JsonReader reader = new JsonReader(new StringReader(json));
                reader.setLenient(false);
                merge(JsonParser.parseReader(reader), builder);
            }
            catch(RuntimeException e)
            {
                InvalidProtocolBufferException toThrow = new InvalidProtocolBufferException(e.getMessage());
                toThrow.initCause(e);
                throw toThrow;
            }
        }

        private static Map buildWellKnownTypeParsers()
        {
            Map parsers = new HashMap();
            parsers.put(Any.getDescriptor().getFullName(), new WellKnownTypeParser() {

                public void merge(ParserImpl parser, JsonElement json, com.google.protobuf.Message.Builder builder)
                    throws InvalidProtocolBufferException
                {
                    parser.mergeAny(json, builder);
                }

            }
);
            WellKnownTypeParser wrappersPrinter = new WellKnownTypeParser() {

                public void merge(ParserImpl parser, JsonElement json, com.google.protobuf.Message.Builder builder)
                    throws InvalidProtocolBufferException
                {
                    parser.mergeWrapper(json, builder);
                }

            }
;
            parsers.put(BoolValue.getDescriptor().getFullName(), wrappersPrinter);
            parsers.put(Int32Value.getDescriptor().getFullName(), wrappersPrinter);
            parsers.put(UInt32Value.getDescriptor().getFullName(), wrappersPrinter);
            parsers.put(Int64Value.getDescriptor().getFullName(), wrappersPrinter);
            parsers.put(UInt64Value.getDescriptor().getFullName(), wrappersPrinter);
            parsers.put(StringValue.getDescriptor().getFullName(), wrappersPrinter);
            parsers.put(BytesValue.getDescriptor().getFullName(), wrappersPrinter);
            parsers.put(FloatValue.getDescriptor().getFullName(), wrappersPrinter);
            parsers.put(DoubleValue.getDescriptor().getFullName(), wrappersPrinter);
            parsers.put(Timestamp.getDescriptor().getFullName(), new WellKnownTypeParser() {

                public void merge(ParserImpl parser, JsonElement json, com.google.protobuf.Message.Builder builder)
                    throws InvalidProtocolBufferException
                {
                    parser.mergeTimestamp(json, builder);
                }

            }
);
            parsers.put(Duration.getDescriptor().getFullName(), new WellKnownTypeParser() {

                public void merge(ParserImpl parser, JsonElement json, com.google.protobuf.Message.Builder builder)
                    throws InvalidProtocolBufferException
                {
                    parser.mergeDuration(json, builder);
                }

            }
);
            parsers.put(FieldMask.getDescriptor().getFullName(), new WellKnownTypeParser() {

                public void merge(ParserImpl parser, JsonElement json, com.google.protobuf.Message.Builder builder)
                    throws InvalidProtocolBufferException
                {
                    parser.mergeFieldMask(json, builder);
                }

            }
);
            parsers.put(Struct.getDescriptor().getFullName(), new WellKnownTypeParser() {

                public void merge(ParserImpl parser, JsonElement json, com.google.protobuf.Message.Builder builder)
                    throws InvalidProtocolBufferException
                {
                    parser.mergeStruct(json, builder);
                }

            }
);
            parsers.put(ListValue.getDescriptor().getFullName(), new WellKnownTypeParser() {

                public void merge(ParserImpl parser, JsonElement json, com.google.protobuf.Message.Builder builder)
                    throws InvalidProtocolBufferException
                {
                    parser.mergeListValue(json, builder);
                }

            }
);
            parsers.put(Value.getDescriptor().getFullName(), new WellKnownTypeParser() {

                public void merge(ParserImpl parser, JsonElement json, com.google.protobuf.Message.Builder builder)
                    throws InvalidProtocolBufferException
                {
                    parser.mergeValue(json, builder);
                }

            }
);
            return parsers;
        }

        private void merge(JsonElement json, com.google.protobuf.Message.Builder builder)
            throws InvalidProtocolBufferException
        {
            WellKnownTypeParser specialParser = (WellKnownTypeParser)wellKnownTypeParsers.get(builder.getDescriptorForType().getFullName());
            if(specialParser != null)
            {
                specialParser.merge(this, json, builder);
                return;
            } else
            {
                mergeMessage(json, builder, false);
                return;
            }
        }

        private Map getFieldNameMap(com.google.protobuf.Descriptors.Descriptor descriptor)
        {
            if(!fieldNameMaps.containsKey(descriptor))
            {
                Map fieldNameMap = new HashMap();
                com.google.protobuf.Descriptors.FieldDescriptor field;
                for(Iterator iterator = descriptor.getFields().iterator(); iterator.hasNext(); fieldNameMap.put(field.getJsonName(), field))
                {
                    field = (com.google.protobuf.Descriptors.FieldDescriptor)iterator.next();
                    fieldNameMap.put(field.getName(), field);
                }

                fieldNameMaps.put(descriptor, fieldNameMap);
                return fieldNameMap;
            } else
            {
                return (Map)fieldNameMaps.get(descriptor);
            }
        }

        private void mergeMessage(JsonElement json, com.google.protobuf.Message.Builder builder, boolean skipTypeUrl)
            throws InvalidProtocolBufferException
        {
            if(!(json instanceof JsonObject))
                throw new InvalidProtocolBufferException((new StringBuilder()).append("Expect message object but got: ").append(json).toString());
            JsonObject object = (JsonObject)json;
            Map fieldNameMap = getFieldNameMap(builder.getDescriptorForType());
            Iterator iterator = object.entrySet().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
                if(!skipTypeUrl || !((String)entry.getKey()).equals("@type"))
                {
                    com.google.protobuf.Descriptors.FieldDescriptor field = (com.google.protobuf.Descriptors.FieldDescriptor)fieldNameMap.get(entry.getKey());
                    if(field == null)
                    {
                        if(!ignoringUnknownFields)
                            throw new InvalidProtocolBufferException((new StringBuilder()).append("Cannot find field: ").append((String)entry.getKey()).append(" in message ").append(builder.getDescriptorForType().getFullName()).toString());
                    } else
                    {
                        mergeField(field, (JsonElement)entry.getValue(), builder);
                    }
                }
            } while(true);
        }

        private void mergeAny(JsonElement json, com.google.protobuf.Message.Builder builder)
            throws InvalidProtocolBufferException
        {
            com.google.protobuf.Descriptors.Descriptor descriptor = builder.getDescriptorForType();
            com.google.protobuf.Descriptors.FieldDescriptor typeUrlField = descriptor.findFieldByName("type_url");
            com.google.protobuf.Descriptors.FieldDescriptor valueField = descriptor.findFieldByName("value");
            if(typeUrlField == null || valueField == null || typeUrlField.getType() != com.google.protobuf.Descriptors.FieldDescriptor.Type.STRING || valueField.getType() != com.google.protobuf.Descriptors.FieldDescriptor.Type.BYTES)
                throw new InvalidProtocolBufferException("Invalid Any type.");
            if(!(json instanceof JsonObject))
                throw new InvalidProtocolBufferException((new StringBuilder()).append("Expect message object but got: ").append(json).toString());
            JsonObject object = (JsonObject)json;
            if(object.entrySet().isEmpty())
                return;
            JsonElement typeUrlElement = object.get("@type");
            if(typeUrlElement == null)
                throw new InvalidProtocolBufferException((new StringBuilder()).append("Missing type url when parsing: ").append(json).toString());
            String typeUrl = typeUrlElement.getAsString();
            com.google.protobuf.Descriptors.Descriptor contentType = registry.getDescriptorForTypeUrl(typeUrl);
            if(contentType == null)
            {
                contentType = oldRegistry.getDescriptorForTypeUrl(typeUrl);
                if(contentType == null)
                    throw new InvalidProtocolBufferException((new StringBuilder()).append("Cannot resolve type: ").append(typeUrl).toString());
            }
            builder.setField(typeUrlField, typeUrl);
            com.google.protobuf.Message.Builder contentBuilder = DynamicMessage.getDefaultInstance(contentType).newBuilderForType();
            WellKnownTypeParser specialParser = (WellKnownTypeParser)wellKnownTypeParsers.get(contentType.getFullName());
            if(specialParser != null)
            {
                JsonElement value = object.get("value");
                if(value != null)
                    specialParser.merge(this, value, contentBuilder);
            } else
            {
                mergeMessage(json, contentBuilder, true);
            }
            builder.setField(valueField, contentBuilder.build().toByteString());
        }

        private void mergeFieldMask(JsonElement json, com.google.protobuf.Message.Builder builder)
            throws InvalidProtocolBufferException
        {
            FieldMask value = FieldMaskUtil.fromJsonString(json.getAsString());
            builder.mergeFrom(value.toByteString());
        }

        private void mergeTimestamp(JsonElement json, com.google.protobuf.Message.Builder builder)
            throws InvalidProtocolBufferException
        {
            try
            {
                Timestamp value = Timestamps.parse(json.getAsString());
                builder.mergeFrom(value.toByteString());
            }
            catch(Exception e)
            {
                InvalidProtocolBufferException ex = new InvalidProtocolBufferException((new StringBuilder()).append("Failed to parse timestamp: ").append(json).toString());
                ex.initCause(e);
                throw ex;
            }
        }

        private void mergeDuration(JsonElement json, com.google.protobuf.Message.Builder builder)
            throws InvalidProtocolBufferException
        {
            try
            {
                Duration value = Durations.parse(json.getAsString());
                builder.mergeFrom(value.toByteString());
            }
            catch(Exception e)
            {
                InvalidProtocolBufferException ex = new InvalidProtocolBufferException((new StringBuilder()).append("Failed to parse duration: ").append(json).toString());
                ex.initCause(e);
                throw ex;
            }
        }

        private void mergeStruct(JsonElement json, com.google.protobuf.Message.Builder builder)
            throws InvalidProtocolBufferException
        {
            com.google.protobuf.Descriptors.Descriptor descriptor = builder.getDescriptorForType();
            com.google.protobuf.Descriptors.FieldDescriptor field = descriptor.findFieldByName("fields");
            if(field == null)
            {
                throw new InvalidProtocolBufferException("Invalid Struct type.");
            } else
            {
                mergeMapField(field, json, builder);
                return;
            }
        }

        private void mergeListValue(JsonElement json, com.google.protobuf.Message.Builder builder)
            throws InvalidProtocolBufferException
        {
            com.google.protobuf.Descriptors.Descriptor descriptor = builder.getDescriptorForType();
            com.google.protobuf.Descriptors.FieldDescriptor field = descriptor.findFieldByName("values");
            if(field == null)
            {
                throw new InvalidProtocolBufferException("Invalid ListValue type.");
            } else
            {
                mergeRepeatedField(field, json, builder);
                return;
            }
        }

        private void mergeValue(JsonElement json, com.google.protobuf.Message.Builder builder)
            throws InvalidProtocolBufferException
        {
            com.google.protobuf.Descriptors.Descriptor type = builder.getDescriptorForType();
            if(json instanceof JsonPrimitive)
            {
                JsonPrimitive primitive = (JsonPrimitive)json;
                if(primitive.isBoolean())
                    builder.setField(type.findFieldByName("bool_value"), Boolean.valueOf(primitive.getAsBoolean()));
                else
                if(primitive.isNumber())
                    builder.setField(type.findFieldByName("number_value"), Double.valueOf(primitive.getAsDouble()));
                else
                    builder.setField(type.findFieldByName("string_value"), primitive.getAsString());
            } else
            if(json instanceof JsonObject)
            {
                com.google.protobuf.Descriptors.FieldDescriptor field = type.findFieldByName("struct_value");
                com.google.protobuf.Message.Builder structBuilder = builder.newBuilderForField(field);
                merge(json, structBuilder);
                builder.setField(field, structBuilder.build());
            } else
            if(json instanceof JsonArray)
            {
                com.google.protobuf.Descriptors.FieldDescriptor field = type.findFieldByName("list_value");
                com.google.protobuf.Message.Builder listBuilder = builder.newBuilderForField(field);
                merge(json, listBuilder);
                builder.setField(field, listBuilder.build());
            } else
            if(json instanceof JsonNull)
                builder.setField(type.findFieldByName("null_value"), NullValue.NULL_VALUE.getValueDescriptor());
            else
                throw new IllegalStateException((new StringBuilder()).append("Unexpected json data: ").append(json).toString());
        }

        private void mergeWrapper(JsonElement json, com.google.protobuf.Message.Builder builder)
            throws InvalidProtocolBufferException
        {
            com.google.protobuf.Descriptors.Descriptor type = builder.getDescriptorForType();
            com.google.protobuf.Descriptors.FieldDescriptor field = type.findFieldByName("value");
            if(field == null)
            {
                throw new InvalidProtocolBufferException((new StringBuilder()).append("Invalid wrapper type: ").append(type.getFullName()).toString());
            } else
            {
                builder.setField(field, parseFieldValue(field, json, builder));
                return;
            }
        }

        private void mergeField(com.google.protobuf.Descriptors.FieldDescriptor field, JsonElement json, com.google.protobuf.Message.Builder builder)
            throws InvalidProtocolBufferException
        {
            if(field.isRepeated())
            {
                if(builder.getRepeatedFieldCount(field) > 0)
                    throw new InvalidProtocolBufferException((new StringBuilder()).append("Field ").append(field.getFullName()).append(" has already been set.").toString());
            } else
            if(builder.hasField(field))
                throw new InvalidProtocolBufferException((new StringBuilder()).append("Field ").append(field.getFullName()).append(" has already been set.").toString());
            if(field.isRepeated() && (json instanceof JsonNull))
                return;
            if(field.isMapField())
                mergeMapField(field, json, builder);
            else
            if(field.isRepeated())
                mergeRepeatedField(field, json, builder);
            else
            if(field.getContainingOneof() != null)
            {
                mergeOneofField(field, json, builder);
            } else
            {
                Object value = parseFieldValue(field, json, builder);
                if(value != null)
                    builder.setField(field, value);
            }
        }

        private void mergeMapField(com.google.protobuf.Descriptors.FieldDescriptor field, JsonElement json, com.google.protobuf.Message.Builder builder)
            throws InvalidProtocolBufferException
        {
            if(!(json instanceof JsonObject))
                throw new InvalidProtocolBufferException((new StringBuilder()).append("Expect a map object but found: ").append(json).toString());
            com.google.protobuf.Descriptors.Descriptor type = field.getMessageType();
            com.google.protobuf.Descriptors.FieldDescriptor keyField = type.findFieldByName("key");
            com.google.protobuf.Descriptors.FieldDescriptor valueField = type.findFieldByName("value");
            if(keyField == null || valueField == null)
                throw new InvalidProtocolBufferException((new StringBuilder()).append("Invalid map field: ").append(field.getFullName()).toString());
            JsonObject object = (JsonObject)json;
            Iterator iterator = object.entrySet().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
                com.google.protobuf.Message.Builder entryBuilder = builder.newBuilderForField(field);
                Object key = parseFieldValue(keyField, new JsonPrimitive((String)entry.getKey()), entryBuilder);
                Object value = parseFieldValue(valueField, (JsonElement)entry.getValue(), entryBuilder);
                if(value == null)
                {
                    if(!ignoringUnknownFields || valueField.getType() != com.google.protobuf.Descriptors.FieldDescriptor.Type.ENUM)
                        throw new InvalidProtocolBufferException("Map value cannot be null.");
                } else
                {
                    entryBuilder.setField(keyField, key);
                    entryBuilder.setField(valueField, value);
                    builder.addRepeatedField(field, entryBuilder.build());
                }
            } while(true);
        }

        private void mergeOneofField(com.google.protobuf.Descriptors.FieldDescriptor field, JsonElement json, com.google.protobuf.Message.Builder builder)
            throws InvalidProtocolBufferException
        {
            Object value = parseFieldValue(field, json, builder);
            if(value == null)
                return;
            if(builder.getOneofFieldDescriptor(field.getContainingOneof()) != null)
            {
                throw new InvalidProtocolBufferException((new StringBuilder()).append("Cannot set field ").append(field.getFullName()).append(" because another field ").append(builder.getOneofFieldDescriptor(field.getContainingOneof()).getFullName()).append(" belonging to the same oneof has already been set ").toString());
            } else
            {
                builder.setField(field, value);
                return;
            }
        }

        private void mergeRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor field, JsonElement json, com.google.protobuf.Message.Builder builder)
            throws InvalidProtocolBufferException
        {
            if(!(json instanceof JsonArray))
                throw new InvalidProtocolBufferException((new StringBuilder()).append("Expected an array for ").append(field.getName()).append(" but found ").append(json).toString());
            JsonArray array = (JsonArray)json;
            for(int i = 0; i < array.size(); i++)
            {
                Object value = parseFieldValue(field, array.get(i), builder);
                if(value == null)
                {
                    if(!ignoringUnknownFields || field.getType() != com.google.protobuf.Descriptors.FieldDescriptor.Type.ENUM)
                        throw new InvalidProtocolBufferException((new StringBuilder()).append("Repeated field elements cannot be null in field: ").append(field.getFullName()).toString());
                } else
                {
                    builder.addRepeatedField(field, value);
                }
            }

        }

        private int parseInt32(JsonElement json)
            throws InvalidProtocolBufferException
        {
            try
            {
                return Integer.parseInt(json.getAsString());
            }
            catch(RuntimeException runtimeexception) { }
            try
            {
                BigDecimal value = new BigDecimal(json.getAsString());
                return value.intValueExact();
            }
            catch(RuntimeException e)
            {
                InvalidProtocolBufferException ex = new InvalidProtocolBufferException((new StringBuilder()).append("Not an int32 value: ").append(json).toString());
                ex.initCause(e);
                throw ex;
            }
        }

        private long parseInt64(JsonElement json)
            throws InvalidProtocolBufferException
        {
            try
            {
                return Long.parseLong(json.getAsString());
            }
            catch(RuntimeException runtimeexception) { }
            try
            {
                BigDecimal value = new BigDecimal(json.getAsString());
                return value.longValueExact();
            }
            catch(RuntimeException e)
            {
                InvalidProtocolBufferException ex = new InvalidProtocolBufferException((new StringBuilder()).append("Not an int64 value: ").append(json).toString());
                ex.initCause(e);
                throw ex;
            }
        }

        private int parseUint32(JsonElement json)
            throws InvalidProtocolBufferException
        {
            try
            {
                long result = Long.parseLong(json.getAsString());
                if(result < 0L || result > 0xffffffffL)
                    throw new InvalidProtocolBufferException((new StringBuilder()).append("Out of range uint32 value: ").append(json).toString());
                else
                    return (int)result;
            }
            catch(RuntimeException runtimeexception) { }
            try
            {
                BigDecimal decimalValue = new BigDecimal(json.getAsString());
                BigInteger value = decimalValue.toBigIntegerExact();
                if(value.signum() < 0 || value.compareTo(new BigInteger("FFFFFFFF", 16)) > 0)
                    throw new InvalidProtocolBufferException((new StringBuilder()).append("Out of range uint32 value: ").append(json).toString());
                else
                    return value.intValue();
            }
            catch(RuntimeException e)
            {
                InvalidProtocolBufferException ex = new InvalidProtocolBufferException((new StringBuilder()).append("Not an uint32 value: ").append(json).toString());
                ex.initCause(e);
                throw ex;
            }
        }

        private long parseUint64(JsonElement json)
            throws InvalidProtocolBufferException
        {
            try
            {
                BigDecimal decimalValue = new BigDecimal(json.getAsString());
                BigInteger value = decimalValue.toBigIntegerExact();
                if(value.compareTo(BigInteger.ZERO) < 0 || value.compareTo(MAX_UINT64) > 0)
                    throw new InvalidProtocolBufferException((new StringBuilder()).append("Out of range uint64 value: ").append(json).toString());
                else
                    return value.longValue();
            }
            catch(RuntimeException e)
            {
                InvalidProtocolBufferException ex = new InvalidProtocolBufferException((new StringBuilder()).append("Not an uint64 value: ").append(json).toString());
                ex.initCause(e);
                throw ex;
            }
        }

        private boolean parseBool(JsonElement json)
            throws InvalidProtocolBufferException
        {
            if(json.getAsString().equals("true"))
                return true;
            if(json.getAsString().equals("false"))
                return false;
            else
                throw new InvalidProtocolBufferException((new StringBuilder()).append("Invalid bool value: ").append(json).toString());
        }

        private float parseFloat(JsonElement json)
            throws InvalidProtocolBufferException
        {
            if(json.getAsString().equals("NaN"))
                return (0.0F / 0.0F);
            if(json.getAsString().equals("Infinity"))
                return (1.0F / 0.0F);
            if(json.getAsString().equals("-Infinity"))
                return (-1.0F / 0.0F);
            try
            {
                double value = Double.parseDouble(json.getAsString());
                if(value > 3.402826869208755E+038D || value < -3.402826869208755E+038D)
                    throw new InvalidProtocolBufferException((new StringBuilder()).append("Out of range float value: ").append(json).toString());
                else
                    return (float)value;
            }
            catch(RuntimeException e)
            {
                InvalidProtocolBufferException ex = new InvalidProtocolBufferException((new StringBuilder()).append("Not a float value: ").append(json).toString());
                ex.initCause(e);
                throw e;
            }
        }

        private double parseDouble(JsonElement json)
            throws InvalidProtocolBufferException
        {
            if(json.getAsString().equals("NaN"))
                return (0.0D / 0.0D);
            if(json.getAsString().equals("Infinity"))
                return (1.0D / 0.0D);
            if(json.getAsString().equals("-Infinity"))
                return (-1.0D / 0.0D);
            try
            {
                BigDecimal value = new BigDecimal(json.getAsString());
                if(value.compareTo(MAX_DOUBLE) > 0 || value.compareTo(MIN_DOUBLE) < 0)
                    throw new InvalidProtocolBufferException((new StringBuilder()).append("Out of range double value: ").append(json).toString());
                else
                    return value.doubleValue();
            }
            catch(RuntimeException e)
            {
                InvalidProtocolBufferException ex = new InvalidProtocolBufferException((new StringBuilder()).append("Not a double value: ").append(json).toString());
                ex.initCause(e);
                throw ex;
            }
        }

        private String parseString(JsonElement json)
        {
            return json.getAsString();
        }

        private ByteString parseBytes(JsonElement json)
        {
            try
            {
                return ByteString.copyFrom(BaseEncoding.base64().decode(json.getAsString()));
            }
            catch(IllegalArgumentException e)
            {
                return ByteString.copyFrom(BaseEncoding.base64Url().decode(json.getAsString()));
            }
        }

        private com.google.protobuf.Descriptors.EnumValueDescriptor parseEnum(com.google.protobuf.Descriptors.EnumDescriptor enumDescriptor, JsonElement json)
            throws InvalidProtocolBufferException
        {
            String value = json.getAsString();
            com.google.protobuf.Descriptors.EnumValueDescriptor result = enumDescriptor.findValueByName(value);
            if(result == null)
            {
                try
                {
                    int numericValue = parseInt32(json);
                    if(enumDescriptor.getFile().getSyntax() == com.google.protobuf.Descriptors.FileDescriptor.Syntax.PROTO3)
                        result = enumDescriptor.findValueByNumberCreatingIfUnknown(numericValue);
                    else
                        result = enumDescriptor.findValueByNumber(numericValue);
                }
                catch(InvalidProtocolBufferException invalidprotocolbufferexception) { }
                if(result == null && !ignoringUnknownFields)
                    throw new InvalidProtocolBufferException((new StringBuilder()).append("Invalid enum value: ").append(value).append(" for enum type: ").append(enumDescriptor.getFullName()).toString());
            }
            return result;
        }

        private Object parseFieldValue(com.google.protobuf.Descriptors.FieldDescriptor field, JsonElement json, com.google.protobuf.Message.Builder builder)
            throws InvalidProtocolBufferException
        {
            if(json instanceof JsonNull)
            {
                if(field.getJavaType() == com.google.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE && field.getMessageType().getFullName().equals(Value.getDescriptor().getFullName()))
                {
                    Value value = Value.newBuilder().setNullValueValue(0).build();
                    return builder.newBuilderForField(field).mergeFrom(value.toByteString()).build();
                }
                if(field.getJavaType() == com.google.protobuf.Descriptors.FieldDescriptor.JavaType.ENUM && field.getEnumType().getFullName().equals(NullValue.getDescriptor().getFullName()))
                    return field.getEnumType().findValueByNumber(0);
                else
                    return null;
            }
            if((json instanceof JsonObject) && field.getType() != com.google.protobuf.Descriptors.FieldDescriptor.Type.MESSAGE && field.getType() != com.google.protobuf.Descriptors.FieldDescriptor.Type.GROUP)
                throw new InvalidProtocolBufferException(String.format("Invalid value: %s for expected type: %s", new Object[] {
                    json, field.getType()
                }));
            static class _cls1
            {

                static final int $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[];

                static 
                {
                    $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type = new int[com.google.protobuf.Descriptors.FieldDescriptor.Type.values().length];
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.protobuf.Descriptors.FieldDescriptor.Type.INT32.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError nosuchfielderror) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.protobuf.Descriptors.FieldDescriptor.Type.SINT32.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError nosuchfielderror1) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.protobuf.Descriptors.FieldDescriptor.Type.SFIXED32.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError nosuchfielderror2) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.protobuf.Descriptors.FieldDescriptor.Type.INT64.ordinal()] = 4;
                    }
                    catch(NoSuchFieldError nosuchfielderror3) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.protobuf.Descriptors.FieldDescriptor.Type.SINT64.ordinal()] = 5;
                    }
                    catch(NoSuchFieldError nosuchfielderror4) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.protobuf.Descriptors.FieldDescriptor.Type.SFIXED64.ordinal()] = 6;
                    }
                    catch(NoSuchFieldError nosuchfielderror5) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.protobuf.Descriptors.FieldDescriptor.Type.BOOL.ordinal()] = 7;
                    }
                    catch(NoSuchFieldError nosuchfielderror6) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.protobuf.Descriptors.FieldDescriptor.Type.FLOAT.ordinal()] = 8;
                    }
                    catch(NoSuchFieldError nosuchfielderror7) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.protobuf.Descriptors.FieldDescriptor.Type.DOUBLE.ordinal()] = 9;
                    }
                    catch(NoSuchFieldError nosuchfielderror8) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.protobuf.Descriptors.FieldDescriptor.Type.UINT32.ordinal()] = 10;
                    }
                    catch(NoSuchFieldError nosuchfielderror9) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.protobuf.Descriptors.FieldDescriptor.Type.FIXED32.ordinal()] = 11;
                    }
                    catch(NoSuchFieldError nosuchfielderror10) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.protobuf.Descriptors.FieldDescriptor.Type.UINT64.ordinal()] = 12;
                    }
                    catch(NoSuchFieldError nosuchfielderror11) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.protobuf.Descriptors.FieldDescriptor.Type.FIXED64.ordinal()] = 13;
                    }
                    catch(NoSuchFieldError nosuchfielderror12) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.protobuf.Descriptors.FieldDescriptor.Type.STRING.ordinal()] = 14;
                    }
                    catch(NoSuchFieldError nosuchfielderror13) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.protobuf.Descriptors.FieldDescriptor.Type.BYTES.ordinal()] = 15;
                    }
                    catch(NoSuchFieldError nosuchfielderror14) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.protobuf.Descriptors.FieldDescriptor.Type.ENUM.ordinal()] = 16;
                    }
                    catch(NoSuchFieldError nosuchfielderror15) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.protobuf.Descriptors.FieldDescriptor.Type.MESSAGE.ordinal()] = 17;
                    }
                    catch(NoSuchFieldError nosuchfielderror16) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.protobuf.Descriptors.FieldDescriptor.Type.GROUP.ordinal()] = 18;
                    }
                    catch(NoSuchFieldError nosuchfielderror17) { }
                }
            }

            switch(_cls1..SwitchMap.com.google.protobuf.Descriptors.FieldDescriptor.Type[field.getType().ordinal()])
            {
            case 1: // '\001'
            case 2: // '\002'
            case 3: // '\003'
                return Integer.valueOf(parseInt32(json));

            case 4: // '\004'
            case 5: // '\005'
            case 6: // '\006'
                return Long.valueOf(parseInt64(json));

            case 7: // '\007'
                return Boolean.valueOf(parseBool(json));

            case 8: // '\b'
                return Float.valueOf(parseFloat(json));

            case 9: // '\t'
                return Double.valueOf(parseDouble(json));

            case 10: // '\n'
            case 11: // '\013'
                return Integer.valueOf(parseUint32(json));

            case 12: // '\f'
            case 13: // '\r'
                return Long.valueOf(parseUint64(json));

            case 14: // '\016'
                return parseString(json);

            case 15: // '\017'
                return parseBytes(json);

            case 16: // '\020'
                return parseEnum(field.getEnumType(), json);

            case 17: // '\021'
            case 18: // '\022'
                if(currentDepth >= recursionLimit)
                {
                    throw new InvalidProtocolBufferException("Hit recursion limit.");
                } else
                {
                    currentDepth++;
                    com.google.protobuf.Message.Builder subBuilder = builder.newBuilderForField(field);
                    merge(json, subBuilder);
                    currentDepth--;
                    return subBuilder.build();
                }
            }
            throw new InvalidProtocolBufferException((new StringBuilder()).append("Invalid field type: ").append(field.getType()).toString());
        }

        private final com.google.protobuf.TypeRegistry registry;
        private final TypeRegistry oldRegistry;
        private final boolean ignoringUnknownFields;
        private final int recursionLimit;
        private int currentDepth;
        private static final Map wellKnownTypeParsers = buildWellKnownTypeParsers();
        private final Map fieldNameMaps = new HashMap();
        private static final BigInteger MAX_UINT64 = new BigInteger("FFFFFFFFFFFFFFFF", 16);
        private static final double EPSILON = 9.9999999999999995E-007D;
        private static final BigDecimal MORE_THAN_ONE;
        private static final BigDecimal MAX_DOUBLE;
        private static final BigDecimal MIN_DOUBLE;

        static 
        {
            MORE_THAN_ONE = new BigDecimal(String.valueOf(1.0000009999999999D));
            MAX_DOUBLE = (new BigDecimal(String.valueOf(1.7976931348623157E+308D))).multiply(MORE_THAN_ONE);
            MIN_DOUBLE = (new BigDecimal(String.valueOf(-1.7976931348623157E+308D))).multiply(MORE_THAN_ONE);
        }









        ParserImpl(com.google.protobuf.TypeRegistry registry, TypeRegistry oldRegistry, boolean ignoreUnknownFields, int recursionLimit)
        {
            this.registry = registry;
            this.oldRegistry = oldRegistry;
            ignoringUnknownFields = ignoreUnknownFields;
            this.recursionLimit = recursionLimit;
            currentDepth = 0;
        }
    }

    private static final class PrinterImpl
    {
        private static interface WellKnownTypePrinter
        {

            public abstract void print(PrinterImpl printerimpl, MessageOrBuilder messageorbuilder)
                throws IOException;
        }

        private static class GsonHolder
        {

            private static final Gson DEFAULT_GSON = (new GsonBuilder()).create();



            private GsonHolder()
            {
            }
        }


        void print(MessageOrBuilder message)
            throws IOException
        {
            WellKnownTypePrinter specialPrinter = (WellKnownTypePrinter)wellKnownTypePrinters.get(message.getDescriptorForType().getFullName());
            if(specialPrinter != null)
            {
                specialPrinter.print(this, message);
                return;
            } else
            {
                print(message, null);
                return;
            }
        }

        private static Map buildWellKnownTypePrinters()
        {
            Map printers = new HashMap();
            printers.put(Any.getDescriptor().getFullName(), new WellKnownTypePrinter() {

                public void print(PrinterImpl printer, MessageOrBuilder message)
                    throws IOException
                {
                    printer.printAny(message);
                }

            }
);
            WellKnownTypePrinter wrappersPrinter = new WellKnownTypePrinter() {

                public void print(PrinterImpl printer, MessageOrBuilder message)
                    throws IOException
                {
                    printer.printWrapper(message);
                }

            }
;
            printers.put(BoolValue.getDescriptor().getFullName(), wrappersPrinter);
            printers.put(Int32Value.getDescriptor().getFullName(), wrappersPrinter);
            printers.put(UInt32Value.getDescriptor().getFullName(), wrappersPrinter);
            printers.put(Int64Value.getDescriptor().getFullName(), wrappersPrinter);
            printers.put(UInt64Value.getDescriptor().getFullName(), wrappersPrinter);
            printers.put(StringValue.getDescriptor().getFullName(), wrappersPrinter);
            printers.put(BytesValue.getDescriptor().getFullName(), wrappersPrinter);
            printers.put(FloatValue.getDescriptor().getFullName(), wrappersPrinter);
            printers.put(DoubleValue.getDescriptor().getFullName(), wrappersPrinter);
            printers.put(Timestamp.getDescriptor().getFullName(), new WellKnownTypePrinter() {

                public void print(PrinterImpl printer, MessageOrBuilder message)
                    throws IOException
                {
                    printer.printTimestamp(message);
                }

            }
);
            printers.put(Duration.getDescriptor().getFullName(), new WellKnownTypePrinter() {

                public void print(PrinterImpl printer, MessageOrBuilder message)
                    throws IOException
                {
                    printer.printDuration(message);
                }

            }
);
            printers.put(FieldMask.getDescriptor().getFullName(), new WellKnownTypePrinter() {

                public void print(PrinterImpl printer, MessageOrBuilder message)
                    throws IOException
                {
                    printer.printFieldMask(message);
                }

            }
);
            printers.put(Struct.getDescriptor().getFullName(), new WellKnownTypePrinter() {

                public void print(PrinterImpl printer, MessageOrBuilder message)
                    throws IOException
                {
                    printer.printStruct(message);
                }

            }
);
            printers.put(Value.getDescriptor().getFullName(), new WellKnownTypePrinter() {

                public void print(PrinterImpl printer, MessageOrBuilder message)
                    throws IOException
                {
                    printer.printValue(message);
                }

            }
);
            printers.put(ListValue.getDescriptor().getFullName(), new WellKnownTypePrinter() {

                public void print(PrinterImpl printer, MessageOrBuilder message)
                    throws IOException
                {
                    printer.printListValue(message);
                }

            }
);
            return printers;
        }

        private void printAny(MessageOrBuilder message)
            throws IOException
        {
            if(Any.getDefaultInstance().equals(message))
            {
                generator.print("{}");
                return;
            }
            com.google.protobuf.Descriptors.Descriptor descriptor = message.getDescriptorForType();
            com.google.protobuf.Descriptors.FieldDescriptor typeUrlField = descriptor.findFieldByName("type_url");
            com.google.protobuf.Descriptors.FieldDescriptor valueField = descriptor.findFieldByName("value");
            if(typeUrlField == null || valueField == null || typeUrlField.getType() != com.google.protobuf.Descriptors.FieldDescriptor.Type.STRING || valueField.getType() != com.google.protobuf.Descriptors.FieldDescriptor.Type.BYTES)
                throw new InvalidProtocolBufferException("Invalid Any type.");
            String typeUrl = (String)message.getField(typeUrlField);
            com.google.protobuf.Descriptors.Descriptor type = registry.getDescriptorForTypeUrl(typeUrl);
            if(type == null)
            {
                type = oldRegistry.getDescriptorForTypeUrl(typeUrl);
                if(type == null)
                    throw new InvalidProtocolBufferException((new StringBuilder()).append("Cannot find type for url: ").append(typeUrl).toString());
            }
            ByteString content = (ByteString)message.getField(valueField);
            Message contentMessage = (Message)DynamicMessage.getDefaultInstance(type).getParserForType().parseFrom(content);
            WellKnownTypePrinter printer = (WellKnownTypePrinter)wellKnownTypePrinters.get(JsonFormat.getTypeName(typeUrl));
            if(printer != null)
            {
                generator.print((new StringBuilder()).append("{").append(blankOrNewLine).toString());
                generator.indent();
                generator.print((new StringBuilder()).append("\"@type\":").append(blankOrSpace).append(gson.toJson(typeUrl)).append(",").append(blankOrNewLine).toString());
                generator.print((new StringBuilder()).append("\"value\":").append(blankOrSpace).toString());
                printer.print(this, contentMessage);
                generator.print(blankOrNewLine);
                generator.outdent();
                generator.print("}");
            } else
            {
                print(contentMessage, typeUrl);
            }
        }

        private void printWrapper(MessageOrBuilder message)
            throws IOException
        {
            com.google.protobuf.Descriptors.Descriptor descriptor = message.getDescriptorForType();
            com.google.protobuf.Descriptors.FieldDescriptor valueField = descriptor.findFieldByName("value");
            if(valueField == null)
            {
                throw new InvalidProtocolBufferException("Invalid Wrapper type.");
            } else
            {
                printSingleFieldValue(valueField, message.getField(valueField));
                return;
            }
        }

        private ByteString toByteString(MessageOrBuilder message)
        {
            if(message instanceof Message)
                return ((Message)message).toByteString();
            else
                return ((com.google.protobuf.Message.Builder)message).build().toByteString();
        }

        private void printTimestamp(MessageOrBuilder message)
            throws IOException
        {
            Timestamp value = Timestamp.parseFrom(toByteString(message));
            generator.print((new StringBuilder()).append("\"").append(Timestamps.toString(value)).append("\"").toString());
        }

        private void printDuration(MessageOrBuilder message)
            throws IOException
        {
            Duration value = Duration.parseFrom(toByteString(message));
            generator.print((new StringBuilder()).append("\"").append(Durations.toString(value)).append("\"").toString());
        }

        private void printFieldMask(MessageOrBuilder message)
            throws IOException
        {
            FieldMask value = FieldMask.parseFrom(toByteString(message));
            generator.print((new StringBuilder()).append("\"").append(FieldMaskUtil.toJsonString(value)).append("\"").toString());
        }

        private void printStruct(MessageOrBuilder message)
            throws IOException
        {
            com.google.protobuf.Descriptors.Descriptor descriptor = message.getDescriptorForType();
            com.google.protobuf.Descriptors.FieldDescriptor field = descriptor.findFieldByName("fields");
            if(field == null)
            {
                throw new InvalidProtocolBufferException("Invalid Struct type.");
            } else
            {
                printMapFieldValue(field, message.getField(field));
                return;
            }
        }

        private void printValue(MessageOrBuilder message)
            throws IOException
        {
            Map fields = message.getAllFields();
            if(fields.isEmpty())
            {
                generator.print("null");
                return;
            }
            if(fields.size() != 1)
                throw new InvalidProtocolBufferException("Invalid Value type.");
            java.util.Map.Entry entry;
            for(Iterator iterator = fields.entrySet().iterator(); iterator.hasNext(); printSingleFieldValue((com.google.protobuf.Descriptors.FieldDescriptor)entry.getKey(), entry.getValue()))
                entry = (java.util.Map.Entry)iterator.next();

        }

        private void printListValue(MessageOrBuilder message)
            throws IOException
        {
            com.google.protobuf.Descriptors.Descriptor descriptor = message.getDescriptorForType();
            com.google.protobuf.Descriptors.FieldDescriptor field = descriptor.findFieldByName("values");
            if(field == null)
            {
                throw new InvalidProtocolBufferException("Invalid ListValue type.");
            } else
            {
                printRepeatedFieldValue(field, message.getField(field));
                return;
            }
        }

        private void print(MessageOrBuilder message, String typeUrl)
            throws IOException
        {
            generator.print((new StringBuilder()).append("{").append(blankOrNewLine).toString());
            generator.indent();
            boolean printedField = false;
            if(typeUrl != null)
            {
                generator.print((new StringBuilder()).append("\"@type\":").append(blankOrSpace).append(gson.toJson(typeUrl)).toString());
                printedField = true;
            }
            Map fieldsToPrint = null;
            if(alwaysOutputDefaultValueFields || !includingDefaultValueFields.isEmpty())
            {
                fieldsToPrint = new TreeMap(message.getAllFields());
                Iterator iterator = message.getDescriptorForType().getFields().iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    com.google.protobuf.Descriptors.FieldDescriptor field = (com.google.protobuf.Descriptors.FieldDescriptor)iterator.next();
                    if(field.isOptional())
                    {
                        if(field.getJavaType() == com.google.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE && !message.hasField(field))
                            continue;
                        com.google.protobuf.Descriptors.OneofDescriptor oneof = field.getContainingOneof();
                        if(oneof != null && !message.hasField(field))
                            continue;
                    }
                    if(!fieldsToPrint.containsKey(field) && (alwaysOutputDefaultValueFields || includingDefaultValueFields.contains(field)))
                        fieldsToPrint.put(field, message.getField(field));
                } while(true);
            } else
            {
                fieldsToPrint = message.getAllFields();
            }
            java.util.Map.Entry field;
            for(Iterator iterator1 = fieldsToPrint.entrySet().iterator(); iterator1.hasNext(); printField((com.google.protobuf.Descriptors.FieldDescriptor)field.getKey(), field.getValue()))
            {
                field = (java.util.Map.Entry)iterator1.next();
                if(printedField)
                    generator.print((new StringBuilder()).append(",").append(blankOrNewLine).toString());
                else
                    printedField = true;
            }

            if(printedField)
                generator.print(blankOrNewLine);
            generator.outdent();
            generator.print("}");
        }

        private void printField(com.google.protobuf.Descriptors.FieldDescriptor field, Object value)
            throws IOException
        {
            if(preservingProtoFieldNames)
                generator.print((new StringBuilder()).append("\"").append(field.getName()).append("\":").append(blankOrSpace).toString());
            else
                generator.print((new StringBuilder()).append("\"").append(field.getJsonName()).append("\":").append(blankOrSpace).toString());
            if(field.isMapField())
                printMapFieldValue(field, value);
            else
            if(field.isRepeated())
                printRepeatedFieldValue(field, value);
            else
                printSingleFieldValue(field, value);
        }

        private void printRepeatedFieldValue(com.google.protobuf.Descriptors.FieldDescriptor field, Object value)
            throws IOException
        {
            generator.print("[");
            boolean printedElement = false;
            Object element;
            for(Iterator iterator = ((List)value).iterator(); iterator.hasNext(); printSingleFieldValue(field, element))
            {
                element = iterator.next();
                if(printedElement)
                    generator.print((new StringBuilder()).append(",").append(blankOrSpace).toString());
                else
                    printedElement = true;
            }

            generator.print("]");
        }

        private void printMapFieldValue(com.google.protobuf.Descriptors.FieldDescriptor field, Object value)
            throws IOException
        {
            com.google.protobuf.Descriptors.Descriptor type = field.getMessageType();
            com.google.protobuf.Descriptors.FieldDescriptor keyField = type.findFieldByName("key");
            com.google.protobuf.Descriptors.FieldDescriptor valueField = type.findFieldByName("value");
            if(keyField == null || valueField == null)
                throw new InvalidProtocolBufferException("Invalid map field.");
            generator.print((new StringBuilder()).append("{").append(blankOrNewLine).toString());
            generator.indent();
            Collection elements = (List)value;
            if(sortingMapKeys && !elements.isEmpty())
            {
                Comparator cmp = null;
                if(keyField.getType() == com.google.protobuf.Descriptors.FieldDescriptor.Type.STRING)
                    cmp = new Comparator() {

                        public int compare(Object o1, Object o2)
                        {
                            ByteString s1 = ByteString.copyFromUtf8((String)o1);
                            ByteString s2 = ByteString.copyFromUtf8((String)o2);
                            return ByteString.unsignedLexicographicalComparator().compare(s1, s2);
                        }

                        final PrinterImpl this$0;

                
                {
                    this.this$0 = PrinterImpl.this;
                    super();
                }
                    }
;
                TreeMap tm = new TreeMap(cmp);
                Object element;
                Object entryKey;
                for(Iterator iterator1 = elements.iterator(); iterator1.hasNext(); tm.put(entryKey, element))
                {
                    element = iterator1.next();
                    Message entry = (Message)element;
                    entryKey = entry.getField(keyField);
                }

                elements = tm.values();
            }
            boolean printedElement = false;
            Object entryValue;
            for(Iterator iterator = elements.iterator(); iterator.hasNext(); printSingleFieldValue(valueField, entryValue))
            {
                Object element = iterator.next();
                Message entry = (Message)element;
                Object entryKey = entry.getField(keyField);
                entryValue = entry.getField(valueField);
                if(printedElement)
                    generator.print((new StringBuilder()).append(",").append(blankOrNewLine).toString());
                else
                    printedElement = true;
                printSingleFieldValue(keyField, entryKey, true);
                generator.print((new StringBuilder()).append(":").append(blankOrSpace).toString());
            }

            if(printedElement)
                generator.print(blankOrNewLine);
            generator.outdent();
            generator.print("}");
        }

        private void printSingleFieldValue(com.google.protobuf.Descriptors.FieldDescriptor field, Object value)
            throws IOException
        {
            printSingleFieldValue(field, value, false);
        }

        private void printSingleFieldValue(com.google.protobuf.Descriptors.FieldDescriptor field, Object value, boolean alwaysWithQuotes)
            throws IOException
        {
            switch(_cls1..SwitchMap.com.google.protobuf.Descriptors.FieldDescriptor.Type[field.getType().ordinal()])
            {
            default:
                break;

            case 1: // '\001'
            case 2: // '\002'
            case 3: // '\003'
                if(alwaysWithQuotes)
                    generator.print("\"");
                generator.print(((Integer)value).toString());
                if(alwaysWithQuotes)
                    generator.print("\"");
                break;

            case 4: // '\004'
            case 5: // '\005'
            case 6: // '\006'
                generator.print((new StringBuilder()).append("\"").append(((Long)value).toString()).append("\"").toString());
                break;

            case 7: // '\007'
                if(alwaysWithQuotes)
                    generator.print("\"");
                if(((Boolean)value).booleanValue())
                    generator.print("true");
                else
                    generator.print("false");
                if(alwaysWithQuotes)
                    generator.print("\"");
                break;

            case 8: // '\b'
                Float floatValue = (Float)value;
                if(floatValue.isNaN())
                {
                    generator.print("\"NaN\"");
                    break;
                }
                if(floatValue.isInfinite())
                {
                    if(floatValue.floatValue() < 0.0F)
                        generator.print("\"-Infinity\"");
                    else
                        generator.print("\"Infinity\"");
                    break;
                }
                if(alwaysWithQuotes)
                    generator.print("\"");
                generator.print(floatValue.toString());
                if(alwaysWithQuotes)
                    generator.print("\"");
                break;

            case 9: // '\t'
                Double doubleValue = (Double)value;
                if(doubleValue.isNaN())
                {
                    generator.print("\"NaN\"");
                    break;
                }
                if(doubleValue.isInfinite())
                {
                    if(doubleValue.doubleValue() < 0.0D)
                        generator.print("\"-Infinity\"");
                    else
                        generator.print("\"Infinity\"");
                    break;
                }
                if(alwaysWithQuotes)
                    generator.print("\"");
                generator.print(doubleValue.toString());
                if(alwaysWithQuotes)
                    generator.print("\"");
                break;

            case 10: // '\n'
            case 11: // '\013'
                if(alwaysWithQuotes)
                    generator.print("\"");
                generator.print(JsonFormat.unsignedToString(((Integer)value).intValue()));
                if(alwaysWithQuotes)
                    generator.print("\"");
                break;

            case 12: // '\f'
            case 13: // '\r'
                generator.print((new StringBuilder()).append("\"").append(JsonFormat.unsignedToString(((Long)value).longValue())).append("\"").toString());
                break;

            case 14: // '\016'
                generator.print(gson.toJson(value));
                break;

            case 15: // '\017'
                generator.print("\"");
                generator.print(BaseEncoding.base64().encode(((ByteString)value).toByteArray()));
                generator.print("\"");
                break;

            case 16: // '\020'
                if(field.getEnumType().getFullName().equals("google.protobuf.NullValue"))
                {
                    if(alwaysWithQuotes)
                        generator.print("\"");
                    generator.print("null");
                    if(alwaysWithQuotes)
                        generator.print("\"");
                    break;
                }
                if(printingEnumsAsInts || ((com.google.protobuf.Descriptors.EnumValueDescriptor)value).getIndex() == -1)
                    generator.print(String.valueOf(((com.google.protobuf.Descriptors.EnumValueDescriptor)value).getNumber()));
                else
                    generator.print((new StringBuilder()).append("\"").append(((com.google.protobuf.Descriptors.EnumValueDescriptor)value).getName()).append("\"").toString());
                break;

            case 17: // '\021'
            case 18: // '\022'
                print((Message)value);
                break;
            }
        }

        private final com.google.protobuf.TypeRegistry registry;
        private final TypeRegistry oldRegistry;
        private final boolean alwaysOutputDefaultValueFields;
        private final Set includingDefaultValueFields;
        private final boolean preservingProtoFieldNames;
        private final boolean printingEnumsAsInts;
        private final boolean sortingMapKeys;
        private final TextGenerator generator;
        private final Gson gson = GsonHolder.DEFAULT_GSON;
        private final CharSequence blankOrSpace;
        private final CharSequence blankOrNewLine;
        private static final Map wellKnownTypePrinters = buildWellKnownTypePrinters();










        PrinterImpl(com.google.protobuf.TypeRegistry registry, TypeRegistry oldRegistry, boolean alwaysOutputDefaultValueFields, Set includingDefaultValueFields, boolean preservingProtoFieldNames, Appendable jsonOutput, boolean omittingInsignificantWhitespace, 
                boolean printingEnumsAsInts, boolean sortingMapKeys)
        {
            this.registry = registry;
            this.oldRegistry = oldRegistry;
            this.alwaysOutputDefaultValueFields = alwaysOutputDefaultValueFields;
            this.includingDefaultValueFields = includingDefaultValueFields;
            this.preservingProtoFieldNames = preservingProtoFieldNames;
            this.printingEnumsAsInts = printingEnumsAsInts;
            this.sortingMapKeys = sortingMapKeys;
            if(omittingInsignificantWhitespace)
            {
                generator = new CompactTextGenerator(jsonOutput);
                blankOrSpace = "";
                blankOrNewLine = "";
            } else
            {
                generator = new PrettyTextGenerator(jsonOutput);
                blankOrSpace = " ";
                blankOrNewLine = "\n";
            }
        }
    }

    private static final class PrettyTextGenerator
        implements TextGenerator
    {

        public void indent()
        {
            indent.append("  ");
        }

        public void outdent()
        {
            int length = indent.length();
            if(length < 2)
            {
                throw new IllegalArgumentException(" Outdent() without matching Indent().");
            } else
            {
                indent.delete(length - 2, length);
                return;
            }
        }

        public void print(CharSequence text)
            throws IOException
        {
            int size = text.length();
            int pos = 0;
            for(int i = 0; i < size; i++)
                if(text.charAt(i) == '\n')
                {
                    write(text.subSequence(pos, i + 1));
                    pos = i + 1;
                    atStartOfLine = true;
                }

            write(text.subSequence(pos, size));
        }

        private void write(CharSequence data)
            throws IOException
        {
            if(data.length() == 0)
                return;
            if(atStartOfLine)
            {
                atStartOfLine = false;
                output.append(indent);
            }
            output.append(data);
        }

        private final Appendable output;
        private final StringBuilder indent;
        private boolean atStartOfLine;

        private PrettyTextGenerator(Appendable output)
        {
            indent = new StringBuilder();
            atStartOfLine = true;
            this.output = output;
        }

    }

    private static final class CompactTextGenerator
        implements TextGenerator
    {

        public void indent()
        {
        }

        public void outdent()
        {
        }

        public void print(CharSequence text)
            throws IOException
        {
            output.append(text);
        }

        private final Appendable output;

        private CompactTextGenerator(Appendable output)
        {
            this.output = output;
        }

    }

    static interface TextGenerator
    {

        public abstract void indent();

        public abstract void outdent();

        public abstract void print(CharSequence charsequence)
            throws IOException;
    }

    public static class TypeRegistry
    {
        public static class Builder
        {

            public Builder add(com.google.protobuf.Descriptors.Descriptor messageType)
            {
                if(built)
                {
                    throw new IllegalStateException("A TypeRegistry.Builder can only be used once.");
                } else
                {
                    addFile(messageType.getFile());
                    return this;
                }
            }

            public Builder add(Iterable messageTypes)
            {
                if(built)
                    throw new IllegalStateException("A TypeRegistry.Builder can only be used once.");
                com.google.protobuf.Descriptors.Descriptor type;
                for(Iterator iterator = messageTypes.iterator(); iterator.hasNext(); addFile(type.getFile()))
                    type = (com.google.protobuf.Descriptors.Descriptor)iterator.next();

                return this;
            }

            public TypeRegistry build()
            {
                built = true;
                return new TypeRegistry(types, null);
            }

            private void addFile(com.google.protobuf.Descriptors.FileDescriptor file)
            {
                if(!files.add(file.getFullName()))
                    return;
                com.google.protobuf.Descriptors.FileDescriptor dependency;
                for(Iterator iterator = file.getDependencies().iterator(); iterator.hasNext(); addFile(dependency))
                    dependency = (com.google.protobuf.Descriptors.FileDescriptor)iterator.next();

                com.google.protobuf.Descriptors.Descriptor message;
                for(Iterator iterator1 = file.getMessageTypes().iterator(); iterator1.hasNext(); addMessage(message))
                    message = (com.google.protobuf.Descriptors.Descriptor)iterator1.next();

            }

            private void addMessage(com.google.protobuf.Descriptors.Descriptor message)
            {
                com.google.protobuf.Descriptors.Descriptor nestedType;
                for(Iterator iterator = message.getNestedTypes().iterator(); iterator.hasNext(); addMessage(nestedType))
                    nestedType = (com.google.protobuf.Descriptors.Descriptor)iterator.next();

                if(types.containsKey(message.getFullName()))
                {
                    JsonFormat.logger.warning((new StringBuilder()).append("Type ").append(message.getFullName()).append(" is added multiple times.").toString());
                    return;
                } else
                {
                    types.put(message.getFullName(), message);
                    return;
                }
            }

            private final Set files;
            private final Map types;
            private boolean built;

            private Builder()
            {
                files = new HashSet();
                types = new HashMap();
                built = false;
            }

        }

        private static class EmptyTypeRegistryHolder
        {

            private static final TypeRegistry EMPTY = new TypeRegistry(Collections.emptyMap(), null);



            private EmptyTypeRegistryHolder()
            {
            }
        }


        public static TypeRegistry getEmptyTypeRegistry()
        {
            return EmptyTypeRegistryHolder.EMPTY;
        }

        public static Builder newBuilder()
        {
            return new Builder(null);
        }

        public com.google.protobuf.Descriptors.Descriptor find(String name)
        {
            return (com.google.protobuf.Descriptors.Descriptor)types.get(name);
        }

        com.google.protobuf.Descriptors.Descriptor getDescriptorForTypeUrl(String typeUrl)
            throws InvalidProtocolBufferException
        {
            return find(JsonFormat.getTypeName(typeUrl));
        }

        private final Map types;

        private TypeRegistry(Map types)
        {
            this.types = types;
        }

    }

    public static class Parser
    {

        public Parser usingTypeRegistry(TypeRegistry oldRegistry)
        {
            if(this.oldRegistry != TypeRegistry.getEmptyTypeRegistry() || registry != com.google.protobuf.TypeRegistry.getEmptyTypeRegistry())
                throw new IllegalArgumentException("Only one registry is allowed.");
            else
                return new Parser(com.google.protobuf.TypeRegistry.getEmptyTypeRegistry(), oldRegistry, ignoringUnknownFields, recursionLimit);
        }

        public Parser usingTypeRegistry(com.google.protobuf.TypeRegistry registry)
        {
            if(oldRegistry != TypeRegistry.getEmptyTypeRegistry() || this.registry != com.google.protobuf.TypeRegistry.getEmptyTypeRegistry())
                throw new IllegalArgumentException("Only one registry is allowed.");
            else
                return new Parser(registry, oldRegistry, ignoringUnknownFields, recursionLimit);
        }

        public Parser ignoringUnknownFields()
        {
            return new Parser(registry, oldRegistry, true, recursionLimit);
        }

        public void merge(String json, com.google.protobuf.Message.Builder builder)
            throws InvalidProtocolBufferException
        {
            (new ParserImpl(registry, oldRegistry, ignoringUnknownFields, recursionLimit)).merge(json, builder);
        }

        public void merge(Reader json, com.google.protobuf.Message.Builder builder)
            throws IOException
        {
            (new ParserImpl(registry, oldRegistry, ignoringUnknownFields, recursionLimit)).merge(json, builder);
        }

        Parser usingRecursionLimit(int recursionLimit)
        {
            return new Parser(registry, oldRegistry, ignoringUnknownFields, recursionLimit);
        }

        private final com.google.protobuf.TypeRegistry registry;
        private final TypeRegistry oldRegistry;
        private final boolean ignoringUnknownFields;
        private final int recursionLimit;
        private static final int DEFAULT_RECURSION_LIMIT = 100;

        private Parser(com.google.protobuf.TypeRegistry registry, TypeRegistry oldRegistry, boolean ignoreUnknownFields, int recursionLimit)
        {
            this.registry = registry;
            this.oldRegistry = oldRegistry;
            ignoringUnknownFields = ignoreUnknownFields;
            this.recursionLimit = recursionLimit;
        }

    }

    public static class Printer
    {

        public Printer usingTypeRegistry(TypeRegistry oldRegistry)
        {
            if(this.oldRegistry != TypeRegistry.getEmptyTypeRegistry() || registry != com.google.protobuf.TypeRegistry.getEmptyTypeRegistry())
                throw new IllegalArgumentException("Only one registry is allowed.");
            else
                return new Printer(com.google.protobuf.TypeRegistry.getEmptyTypeRegistry(), oldRegistry, alwaysOutputDefaultValueFields, includingDefaultValueFields, preservingProtoFieldNames, omittingInsignificantWhitespace, printingEnumsAsInts, sortingMapKeys);
        }

        public Printer usingTypeRegistry(com.google.protobuf.TypeRegistry registry)
        {
            if(oldRegistry != TypeRegistry.getEmptyTypeRegistry() || this.registry != com.google.protobuf.TypeRegistry.getEmptyTypeRegistry())
                throw new IllegalArgumentException("Only one registry is allowed.");
            else
                return new Printer(registry, oldRegistry, alwaysOutputDefaultValueFields, includingDefaultValueFields, preservingProtoFieldNames, omittingInsignificantWhitespace, printingEnumsAsInts, sortingMapKeys);
        }

        public Printer includingDefaultValueFields()
        {
            checkUnsetIncludingDefaultValueFields();
            return new Printer(registry, oldRegistry, true, Collections.emptySet(), preservingProtoFieldNames, omittingInsignificantWhitespace, printingEnumsAsInts, sortingMapKeys);
        }

        public Printer printingEnumsAsInts()
        {
            checkUnsetPrintingEnumsAsInts();
            return new Printer(registry, oldRegistry, alwaysOutputDefaultValueFields, includingDefaultValueFields, preservingProtoFieldNames, omittingInsignificantWhitespace, true, sortingMapKeys);
        }

        private void checkUnsetPrintingEnumsAsInts()
        {
            if(printingEnumsAsInts)
                throw new IllegalStateException("JsonFormat printingEnumsAsInts has already been set.");
            else
                return;
        }

        public Printer includingDefaultValueFields(Set fieldsToAlwaysOutput)
        {
            Preconditions.checkArgument(null != fieldsToAlwaysOutput && !fieldsToAlwaysOutput.isEmpty(), "Non-empty Set must be supplied for includingDefaultValueFields.");
            checkUnsetIncludingDefaultValueFields();
            return new Printer(registry, oldRegistry, false, Collections.unmodifiableSet(new HashSet(fieldsToAlwaysOutput)), preservingProtoFieldNames, omittingInsignificantWhitespace, printingEnumsAsInts, sortingMapKeys);
        }

        private void checkUnsetIncludingDefaultValueFields()
        {
            if(alwaysOutputDefaultValueFields || !includingDefaultValueFields.isEmpty())
                throw new IllegalStateException("JsonFormat includingDefaultValueFields has already been set.");
            else
                return;
        }

        public Printer preservingProtoFieldNames()
        {
            return new Printer(registry, oldRegistry, alwaysOutputDefaultValueFields, includingDefaultValueFields, true, omittingInsignificantWhitespace, printingEnumsAsInts, sortingMapKeys);
        }

        public Printer omittingInsignificantWhitespace()
        {
            return new Printer(registry, oldRegistry, alwaysOutputDefaultValueFields, includingDefaultValueFields, preservingProtoFieldNames, true, printingEnumsAsInts, sortingMapKeys);
        }

        public Printer sortingMapKeys()
        {
            return new Printer(registry, oldRegistry, alwaysOutputDefaultValueFields, includingDefaultValueFields, preservingProtoFieldNames, omittingInsignificantWhitespace, printingEnumsAsInts, true);
        }

        public void appendTo(MessageOrBuilder message, Appendable output)
            throws IOException
        {
            (new PrinterImpl(registry, oldRegistry, alwaysOutputDefaultValueFields, includingDefaultValueFields, preservingProtoFieldNames, output, omittingInsignificantWhitespace, printingEnumsAsInts, sortingMapKeys)).print(message);
        }

        public String print(MessageOrBuilder message)
            throws InvalidProtocolBufferException
        {
            try
            {
                StringBuilder builder = new StringBuilder();
                appendTo(message, builder);
                return builder.toString();
            }
            catch(InvalidProtocolBufferException e)
            {
                throw e;
            }
            catch(IOException e)
            {
                throw new IllegalStateException(e);
            }
        }

        private final com.google.protobuf.TypeRegistry registry;
        private final TypeRegistry oldRegistry;
        private boolean alwaysOutputDefaultValueFields;
        private Set includingDefaultValueFields;
        private final boolean preservingProtoFieldNames;
        private final boolean omittingInsignificantWhitespace;
        private final boolean printingEnumsAsInts;
        private final boolean sortingMapKeys;

        private Printer(com.google.protobuf.TypeRegistry registry, TypeRegistry oldRegistry, boolean alwaysOutputDefaultValueFields, Set includingDefaultValueFields, boolean preservingProtoFieldNames, boolean omittingInsignificantWhitespace, boolean printingEnumsAsInts, 
                boolean sortingMapKeys)
        {
            this.registry = registry;
            this.oldRegistry = oldRegistry;
            this.alwaysOutputDefaultValueFields = alwaysOutputDefaultValueFields;
            this.includingDefaultValueFields = includingDefaultValueFields;
            this.preservingProtoFieldNames = preservingProtoFieldNames;
            this.omittingInsignificantWhitespace = omittingInsignificantWhitespace;
            this.printingEnumsAsInts = printingEnumsAsInts;
            this.sortingMapKeys = sortingMapKeys;
        }

    }


    private JsonFormat()
    {
    }

    public static Printer printer()
    {
        return new Printer(com.google.protobuf.TypeRegistry.getEmptyTypeRegistry(), TypeRegistry.getEmptyTypeRegistry(), false, Collections.emptySet(), false, false, false, false, null);
    }

    public static Parser parser()
    {
        return new Parser(com.google.protobuf.TypeRegistry.getEmptyTypeRegistry(), TypeRegistry.getEmptyTypeRegistry(), false, 100, null);
    }

    private static String unsignedToString(int value)
    {
        if(value >= 0)
            return Integer.toString(value);
        else
            return Long.toString((long)value & 0xffffffffL);
    }

    private static String unsignedToString(long value)
    {
        if(value >= 0L)
            return Long.toString(value);
        else
            return BigInteger.valueOf(value & 0x7fffffffffffffffL).setBit(63).toString();
    }

    private static String getTypeName(String typeUrl)
        throws InvalidProtocolBufferException
    {
        String parts[] = typeUrl.split("/");
        if(parts.length == 1)
            throw new InvalidProtocolBufferException((new StringBuilder()).append("Invalid type url found: ").append(typeUrl).toString());
        else
            return parts[parts.length - 1];
    }

    private static final Logger logger = Logger.getLogger(com/google/protobuf/util/JsonFormat.getName());





}
