// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GeneratedMessage.java

package com.google.protobuf;

import java.io.*;
import java.lang.reflect.*;
import java.util.*;

// Referenced classes of package com.google.protobuf:
//            AbstractMessage, Message, InvalidProtocolBufferException, Extension, 
//            ByteString, UnknownFieldSet, Descriptors, Parser, 
//            MessageReflection, GeneratedMessageLite, ExtensionLite, CodedOutputStream, 
//            CodedInputStream, ExtensionRegistryLite, MapField, MessageLite, 
//            AbstractMessageLite, Internal, ProtocolMessageEnum, WireFormat, 
//            FieldSet, DynamicMessage, MessageOrBuilder, LazyField

public abstract class GeneratedMessage extends AbstractMessage
    implements Serializable
{
    public static final class FieldAccessorTable
    {
        private static final class RepeatedMessageFieldAccessor extends RepeatedFieldAccessor
        {

            private Object coerceType(Object value)
            {
                if(type.isInstance(value))
                    return value;
                else
                    return ((Message.Builder)GeneratedMessage.invokeOrDie(newBuilderMethod, null, new Object[0])).mergeFrom((Message)value).build();
            }

            public void setRepeated(Builder builder, int index, Object value)
            {
                super.setRepeated(builder, index, coerceType(value));
            }

            public void addRepeated(Builder builder, Object value)
            {
                super.addRepeated(builder, coerceType(value));
            }

            public Message.Builder newBuilder()
            {
                return (Message.Builder)GeneratedMessage.invokeOrDie(newBuilderMethod, null, new Object[0]);
            }

            public Message.Builder getRepeatedBuilder(Builder builder, int index)
            {
                return (Message.Builder)GeneratedMessage.invokeOrDie(getBuilderMethodBuilder, builder, new Object[] {
                    Integer.valueOf(index)
                });
            }

            private final Method newBuilderMethod;
            private final Method getBuilderMethodBuilder;

            RepeatedMessageFieldAccessor(Descriptors.FieldDescriptor descriptor, String camelCaseName, Class messageClass, Class builderClass)
            {
                super(descriptor, camelCaseName, messageClass, builderClass);
                newBuilderMethod = GeneratedMessage.getMethodOrDie(type, "newBuilder", new Class[0]);
                getBuilderMethodBuilder = GeneratedMessage.getMethodOrDie(builderClass, (new StringBuilder()).append("get").append(camelCaseName).append("Builder").toString(), new Class[] {
                    Integer.TYPE
                });
            }
        }

        private static final class SingularMessageFieldAccessor extends SingularFieldAccessor
        {

            private Object coerceType(Object value)
            {
                if(type.isInstance(value))
                    return value;
                else
                    return ((Message.Builder)GeneratedMessage.invokeOrDie(newBuilderMethod, null, new Object[0])).mergeFrom((Message)value).buildPartial();
            }

            public void set(Builder builder, Object value)
            {
                super.set(builder, coerceType(value));
            }

            public Message.Builder newBuilder()
            {
                return (Message.Builder)GeneratedMessage.invokeOrDie(newBuilderMethod, null, new Object[0]);
            }

            public Message.Builder getBuilder(Builder builder)
            {
                return (Message.Builder)GeneratedMessage.invokeOrDie(getBuilderMethodBuilder, builder, new Object[0]);
            }

            private final Method newBuilderMethod;
            private final Method getBuilderMethodBuilder;

            SingularMessageFieldAccessor(Descriptors.FieldDescriptor descriptor, String camelCaseName, Class messageClass, Class builderClass, String containingOneofCamelCaseName)
            {
                super(descriptor, camelCaseName, messageClass, builderClass, containingOneofCamelCaseName);
                newBuilderMethod = GeneratedMessage.getMethodOrDie(type, "newBuilder", new Class[0]);
                getBuilderMethodBuilder = GeneratedMessage.getMethodOrDie(builderClass, (new StringBuilder()).append("get").append(camelCaseName).append("Builder").toString(), new Class[0]);
            }
        }

        private static final class SingularStringFieldAccessor extends SingularFieldAccessor
        {

            public Object getRaw(GeneratedMessage message)
            {
                return GeneratedMessage.invokeOrDie(getBytesMethod, message, new Object[0]);
            }

            public Object getRaw(Builder builder)
            {
                return GeneratedMessage.invokeOrDie(getBytesMethodBuilder, builder, new Object[0]);
            }

            public void set(Builder builder, Object value)
            {
                if(value instanceof ByteString)
                    GeneratedMessage.invokeOrDie(setBytesMethodBuilder, builder, new Object[] {
                        value
                    });
                else
                    super.set(builder, value);
            }

            private final Method getBytesMethod;
            private final Method getBytesMethodBuilder;
            private final Method setBytesMethodBuilder;

            SingularStringFieldAccessor(Descriptors.FieldDescriptor descriptor, String camelCaseName, Class messageClass, Class builderClass, String containingOneofCamelCaseName)
            {
                super(descriptor, camelCaseName, messageClass, builderClass, containingOneofCamelCaseName);
                getBytesMethod = GeneratedMessage.getMethodOrDie(messageClass, (new StringBuilder()).append("get").append(camelCaseName).append("Bytes").toString(), new Class[0]);
                getBytesMethodBuilder = GeneratedMessage.getMethodOrDie(builderClass, (new StringBuilder()).append("get").append(camelCaseName).append("Bytes").toString(), new Class[0]);
                setBytesMethodBuilder = GeneratedMessage.getMethodOrDie(builderClass, (new StringBuilder()).append("set").append(camelCaseName).append("Bytes").toString(), new Class[] {
                    com/google/protobuf/ByteString
                });
            }
        }

        private static final class RepeatedEnumFieldAccessor extends RepeatedFieldAccessor
        {

            public Object get(GeneratedMessage message)
            {
                List newList = new ArrayList();
                int size = getRepeatedCount(message);
                for(int i = 0; i < size; i++)
                    newList.add(getRepeated(message, i));

                return Collections.unmodifiableList(newList);
            }

            public Object get(Builder builder)
            {
                List newList = new ArrayList();
                int size = getRepeatedCount(builder);
                for(int i = 0; i < size; i++)
                    newList.add(getRepeated(builder, i));

                return Collections.unmodifiableList(newList);
            }

            public Object getRepeated(GeneratedMessage message, int index)
            {
                if(supportUnknownEnumValue)
                {
                    int value = ((Integer)GeneratedMessage.invokeOrDie(getRepeatedValueMethod, message, new Object[] {
                        Integer.valueOf(index)
                    })).intValue();
                    return enumDescriptor.findValueByNumberCreatingIfUnknown(value);
                } else
                {
                    return GeneratedMessage.invokeOrDie(getValueDescriptorMethod, getRepeated(message, index), new Object[0]);
                }
            }

            public Object getRepeated(Builder builder, int index)
            {
                if(supportUnknownEnumValue)
                {
                    int value = ((Integer)GeneratedMessage.invokeOrDie(getRepeatedValueMethodBuilder, builder, new Object[] {
                        Integer.valueOf(index)
                    })).intValue();
                    return enumDescriptor.findValueByNumberCreatingIfUnknown(value);
                } else
                {
                    return GeneratedMessage.invokeOrDie(getValueDescriptorMethod, getRepeated(builder, index), new Object[0]);
                }
            }

            public void setRepeated(Builder builder, int index, Object value)
            {
                if(supportUnknownEnumValue)
                {
                    GeneratedMessage.invokeOrDie(setRepeatedValueMethod, builder, new Object[] {
                        Integer.valueOf(index), Integer.valueOf(((Descriptors.EnumValueDescriptor)value).getNumber())
                    });
                    return;
                } else
                {
                    super.setRepeated(builder, index, GeneratedMessage.invokeOrDie(valueOfMethod, null, new Object[] {
                        value
                    }));
                    return;
                }
            }

            public void addRepeated(Builder builder, Object value)
            {
                if(supportUnknownEnumValue)
                {
                    GeneratedMessage.invokeOrDie(addRepeatedValueMethod, builder, new Object[] {
                        Integer.valueOf(((Descriptors.EnumValueDescriptor)value).getNumber())
                    });
                    return;
                } else
                {
                    super.addRepeated(builder, GeneratedMessage.invokeOrDie(valueOfMethod, null, new Object[] {
                        value
                    }));
                    return;
                }
            }

            private Descriptors.EnumDescriptor enumDescriptor;
            private final Method valueOfMethod;
            private final Method getValueDescriptorMethod;
            private boolean supportUnknownEnumValue;
            private Method getRepeatedValueMethod;
            private Method getRepeatedValueMethodBuilder;
            private Method setRepeatedValueMethod;
            private Method addRepeatedValueMethod;

            RepeatedEnumFieldAccessor(Descriptors.FieldDescriptor descriptor, String camelCaseName, Class messageClass, Class builderClass)
            {
                super(descriptor, camelCaseName, messageClass, builderClass);
                enumDescriptor = descriptor.getEnumType();
                valueOfMethod = GeneratedMessage.getMethodOrDie(type, "valueOf", new Class[] {
                    com/google/protobuf/Descriptors$EnumValueDescriptor
                });
                getValueDescriptorMethod = GeneratedMessage.getMethodOrDie(type, "getValueDescriptor", new Class[0]);
                supportUnknownEnumValue = descriptor.getFile().supportsUnknownEnumValue();
                if(supportUnknownEnumValue)
                {
                    getRepeatedValueMethod = GeneratedMessage.getMethodOrDie(messageClass, (new StringBuilder()).append("get").append(camelCaseName).append("Value").toString(), new Class[] {
                        Integer.TYPE
                    });
                    getRepeatedValueMethodBuilder = GeneratedMessage.getMethodOrDie(builderClass, (new StringBuilder()).append("get").append(camelCaseName).append("Value").toString(), new Class[] {
                        Integer.TYPE
                    });
                    setRepeatedValueMethod = GeneratedMessage.getMethodOrDie(builderClass, (new StringBuilder()).append("set").append(camelCaseName).append("Value").toString(), new Class[] {
                        Integer.TYPE, Integer.TYPE
                    });
                    addRepeatedValueMethod = GeneratedMessage.getMethodOrDie(builderClass, (new StringBuilder()).append("add").append(camelCaseName).append("Value").toString(), new Class[] {
                        Integer.TYPE
                    });
                }
            }
        }

        private static final class SingularEnumFieldAccessor extends SingularFieldAccessor
        {

            public Object get(GeneratedMessage message)
            {
                if(supportUnknownEnumValue)
                {
                    int value = ((Integer)GeneratedMessage.invokeOrDie(getValueMethod, message, new Object[0])).intValue();
                    return enumDescriptor.findValueByNumberCreatingIfUnknown(value);
                } else
                {
                    return GeneratedMessage.invokeOrDie(getValueDescriptorMethod, get(message), new Object[0]);
                }
            }

            public Object get(Builder builder)
            {
                if(supportUnknownEnumValue)
                {
                    int value = ((Integer)GeneratedMessage.invokeOrDie(getValueMethodBuilder, builder, new Object[0])).intValue();
                    return enumDescriptor.findValueByNumberCreatingIfUnknown(value);
                } else
                {
                    return GeneratedMessage.invokeOrDie(getValueDescriptorMethod, get(builder), new Object[0]);
                }
            }

            public void set(Builder builder, Object value)
            {
                if(supportUnknownEnumValue)
                {
                    GeneratedMessage.invokeOrDie(setValueMethod, builder, new Object[] {
                        Integer.valueOf(((Descriptors.EnumValueDescriptor)value).getNumber())
                    });
                    return;
                } else
                {
                    super.set(builder, GeneratedMessage.invokeOrDie(valueOfMethod, null, new Object[] {
                        value
                    }));
                    return;
                }
            }

            private Descriptors.EnumDescriptor enumDescriptor;
            private Method valueOfMethod;
            private Method getValueDescriptorMethod;
            private boolean supportUnknownEnumValue;
            private Method getValueMethod;
            private Method getValueMethodBuilder;
            private Method setValueMethod;

            SingularEnumFieldAccessor(Descriptors.FieldDescriptor descriptor, String camelCaseName, Class messageClass, Class builderClass, String containingOneofCamelCaseName)
            {
                super(descriptor, camelCaseName, messageClass, builderClass, containingOneofCamelCaseName);
                enumDescriptor = descriptor.getEnumType();
                valueOfMethod = GeneratedMessage.getMethodOrDie(type, "valueOf", new Class[] {
                    com/google/protobuf/Descriptors$EnumValueDescriptor
                });
                getValueDescriptorMethod = GeneratedMessage.getMethodOrDie(type, "getValueDescriptor", new Class[0]);
                supportUnknownEnumValue = descriptor.getFile().supportsUnknownEnumValue();
                if(supportUnknownEnumValue)
                {
                    getValueMethod = GeneratedMessage.getMethodOrDie(messageClass, (new StringBuilder()).append("get").append(camelCaseName).append("Value").toString(), new Class[0]);
                    getValueMethodBuilder = GeneratedMessage.getMethodOrDie(builderClass, (new StringBuilder()).append("get").append(camelCaseName).append("Value").toString(), new Class[0]);
                    setValueMethod = GeneratedMessage.getMethodOrDie(builderClass, (new StringBuilder()).append("set").append(camelCaseName).append("Value").toString(), new Class[] {
                        Integer.TYPE
                    });
                }
            }
        }

        private static class MapFieldAccessor
            implements FieldAccessor
        {

            private MapField getMapField(GeneratedMessage message)
            {
                return message.internalGetMapField(field.getNumber());
            }

            private MapField getMapField(Builder builder)
            {
                return builder.internalGetMapField(field.getNumber());
            }

            private MapField getMutableMapField(Builder builder)
            {
                return builder.internalGetMutableMapField(field.getNumber());
            }

            public Object get(GeneratedMessage message)
            {
                List result = new ArrayList();
                for(int i = 0; i < getRepeatedCount(message); i++)
                    result.add(getRepeated(message, i));

                return Collections.unmodifiableList(result);
            }

            public Object get(Builder builder)
            {
                List result = new ArrayList();
                for(int i = 0; i < getRepeatedCount(builder); i++)
                    result.add(getRepeated(builder, i));

                return Collections.unmodifiableList(result);
            }

            public Object getRaw(GeneratedMessage message)
            {
                return get(message);
            }

            public Object getRaw(Builder builder)
            {
                return get(builder);
            }

            public void set(Builder builder, Object value)
            {
                clear(builder);
                Object entry;
                for(Iterator iterator = ((List)value).iterator(); iterator.hasNext(); addRepeated(builder, entry))
                    entry = iterator.next();

            }

            public Object getRepeated(GeneratedMessage message, int index)
            {
                return getMapField(message).getList().get(index);
            }

            public Object getRepeated(Builder builder, int index)
            {
                return getMapField(builder).getList().get(index);
            }

            public Object getRepeatedRaw(GeneratedMessage message, int index)
            {
                return getRepeated(message, index);
            }

            public Object getRepeatedRaw(Builder builder, int index)
            {
                return getRepeated(builder, index);
            }

            public void setRepeated(Builder builder, int index, Object value)
            {
                getMutableMapField(builder).getMutableList().set(index, (Message)value);
            }

            public void addRepeated(Builder builder, Object value)
            {
                getMutableMapField(builder).getMutableList().add((Message)value);
            }

            public boolean has(GeneratedMessage message)
            {
                throw new UnsupportedOperationException("hasField() is not supported for repeated fields.");
            }

            public boolean has(Builder builder)
            {
                throw new UnsupportedOperationException("hasField() is not supported for repeated fields.");
            }

            public int getRepeatedCount(GeneratedMessage message)
            {
                return getMapField(message).getList().size();
            }

            public int getRepeatedCount(Builder builder)
            {
                return getMapField(builder).getList().size();
            }

            public void clear(Builder builder)
            {
                getMutableMapField(builder).getMutableList().clear();
            }

            public Message.Builder newBuilder()
            {
                return mapEntryMessageDefaultInstance.newBuilderForType();
            }

            public Message.Builder getBuilder(Builder builder)
            {
                throw new UnsupportedOperationException("Nested builder not supported for map fields.");
            }

            public Message.Builder getRepeatedBuilder(Builder builder, int index)
            {
                throw new UnsupportedOperationException("Nested builder not supported for map fields.");
            }

            private final Descriptors.FieldDescriptor field;
            private final Message mapEntryMessageDefaultInstance;

            MapFieldAccessor(Descriptors.FieldDescriptor descriptor, String camelCaseName, Class messageClass, Class builderClass)
            {
                field = descriptor;
                Method getDefaultInstanceMethod = GeneratedMessage.getMethodOrDie(messageClass, "getDefaultInstance", new Class[0]);
                MapField defaultMapField = getMapField((GeneratedMessage)GeneratedMessage.invokeOrDie(getDefaultInstanceMethod, null, new Object[0]));
                mapEntryMessageDefaultInstance = defaultMapField.getMapEntryMessageDefaultInstance();
            }
        }

        private static class RepeatedFieldAccessor
            implements FieldAccessor
        {

            public Object get(GeneratedMessage message)
            {
                return GeneratedMessage.invokeOrDie(getMethod, message, new Object[0]);
            }

            public Object get(Builder builder)
            {
                return GeneratedMessage.invokeOrDie(getMethodBuilder, builder, new Object[0]);
            }

            public Object getRaw(GeneratedMessage message)
            {
                return get(message);
            }

            public Object getRaw(Builder builder)
            {
                return get(builder);
            }

            public void set(Builder builder, Object value)
            {
                clear(builder);
                Object element;
                for(Iterator iterator = ((List)value).iterator(); iterator.hasNext(); addRepeated(builder, element))
                    element = iterator.next();

            }

            public Object getRepeated(GeneratedMessage message, int index)
            {
                return GeneratedMessage.invokeOrDie(getRepeatedMethod, message, new Object[] {
                    Integer.valueOf(index)
                });
            }

            public Object getRepeated(Builder builder, int index)
            {
                return GeneratedMessage.invokeOrDie(getRepeatedMethodBuilder, builder, new Object[] {
                    Integer.valueOf(index)
                });
            }

            public Object getRepeatedRaw(GeneratedMessage message, int index)
            {
                return getRepeated(message, index);
            }

            public Object getRepeatedRaw(Builder builder, int index)
            {
                return getRepeated(builder, index);
            }

            public void setRepeated(Builder builder, int index, Object value)
            {
                GeneratedMessage.invokeOrDie(setRepeatedMethod, builder, new Object[] {
                    Integer.valueOf(index), value
                });
            }

            public void addRepeated(Builder builder, Object value)
            {
                GeneratedMessage.invokeOrDie(addRepeatedMethod, builder, new Object[] {
                    value
                });
            }

            public boolean has(GeneratedMessage message)
            {
                throw new UnsupportedOperationException("hasField() called on a repeated field.");
            }

            public boolean has(Builder builder)
            {
                throw new UnsupportedOperationException("hasField() called on a repeated field.");
            }

            public int getRepeatedCount(GeneratedMessage message)
            {
                return ((Integer)GeneratedMessage.invokeOrDie(getCountMethod, message, new Object[0])).intValue();
            }

            public int getRepeatedCount(Builder builder)
            {
                return ((Integer)GeneratedMessage.invokeOrDie(getCountMethodBuilder, builder, new Object[0])).intValue();
            }

            public void clear(Builder builder)
            {
                GeneratedMessage.invokeOrDie(clearMethod, builder, new Object[0]);
            }

            public Message.Builder newBuilder()
            {
                throw new UnsupportedOperationException("newBuilderForField() called on a non-Message type.");
            }

            public Message.Builder getBuilder(Builder builder)
            {
                throw new UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
            }

            public Message.Builder getRepeatedBuilder(Builder builder, int index)
            {
                throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
            }

            protected final Class type;
            protected final Method getMethod;
            protected final Method getMethodBuilder;
            protected final Method getRepeatedMethod;
            protected final Method getRepeatedMethodBuilder;
            protected final Method setRepeatedMethod;
            protected final Method addRepeatedMethod;
            protected final Method getCountMethod;
            protected final Method getCountMethodBuilder;
            protected final Method clearMethod;

            RepeatedFieldAccessor(Descriptors.FieldDescriptor descriptor, String camelCaseName, Class messageClass, Class builderClass)
            {
                getMethod = GeneratedMessage.getMethodOrDie(messageClass, (new StringBuilder()).append("get").append(camelCaseName).append("List").toString(), new Class[0]);
                getMethodBuilder = GeneratedMessage.getMethodOrDie(builderClass, (new StringBuilder()).append("get").append(camelCaseName).append("List").toString(), new Class[0]);
                getRepeatedMethod = GeneratedMessage.getMethodOrDie(messageClass, (new StringBuilder()).append("get").append(camelCaseName).toString(), new Class[] {
                    Integer.TYPE
                });
                getRepeatedMethodBuilder = GeneratedMessage.getMethodOrDie(builderClass, (new StringBuilder()).append("get").append(camelCaseName).toString(), new Class[] {
                    Integer.TYPE
                });
                type = getRepeatedMethod.getReturnType();
                setRepeatedMethod = GeneratedMessage.getMethodOrDie(builderClass, (new StringBuilder()).append("set").append(camelCaseName).toString(), new Class[] {
                    Integer.TYPE, type
                });
                addRepeatedMethod = GeneratedMessage.getMethodOrDie(builderClass, (new StringBuilder()).append("add").append(camelCaseName).toString(), new Class[] {
                    type
                });
                getCountMethod = GeneratedMessage.getMethodOrDie(messageClass, (new StringBuilder()).append("get").append(camelCaseName).append("Count").toString(), new Class[0]);
                getCountMethodBuilder = GeneratedMessage.getMethodOrDie(builderClass, (new StringBuilder()).append("get").append(camelCaseName).append("Count").toString(), new Class[0]);
                clearMethod = GeneratedMessage.getMethodOrDie(builderClass, (new StringBuilder()).append("clear").append(camelCaseName).toString(), new Class[0]);
            }
        }

        private static class SingularFieldAccessor
            implements FieldAccessor
        {

            private int getOneofFieldNumber(GeneratedMessage message)
            {
                return ((Internal.EnumLite)GeneratedMessage.invokeOrDie(caseMethod, message, new Object[0])).getNumber();
            }

            private int getOneofFieldNumber(Builder builder)
            {
                return ((Internal.EnumLite)GeneratedMessage.invokeOrDie(caseMethodBuilder, builder, new Object[0])).getNumber();
            }

            public Object get(GeneratedMessage message)
            {
                return GeneratedMessage.invokeOrDie(getMethod, message, new Object[0]);
            }

            public Object get(Builder builder)
            {
                return GeneratedMessage.invokeOrDie(getMethodBuilder, builder, new Object[0]);
            }

            public Object getRaw(GeneratedMessage message)
            {
                return get(message);
            }

            public Object getRaw(Builder builder)
            {
                return get(builder);
            }

            public void set(Builder builder, Object value)
            {
                GeneratedMessage.invokeOrDie(setMethod, builder, new Object[] {
                    value
                });
            }

            public Object getRepeated(GeneratedMessage message, int index)
            {
                throw new UnsupportedOperationException("getRepeatedField() called on a singular field.");
            }

            public Object getRepeatedRaw(GeneratedMessage message, int index)
            {
                throw new UnsupportedOperationException("getRepeatedFieldRaw() called on a singular field.");
            }

            public Object getRepeated(Builder builder, int index)
            {
                throw new UnsupportedOperationException("getRepeatedField() called on a singular field.");
            }

            public Object getRepeatedRaw(Builder builder, int index)
            {
                throw new UnsupportedOperationException("getRepeatedFieldRaw() called on a singular field.");
            }

            public void setRepeated(Builder builder, int index, Object value)
            {
                throw new UnsupportedOperationException("setRepeatedField() called on a singular field.");
            }

            public void addRepeated(Builder builder, Object value)
            {
                throw new UnsupportedOperationException("addRepeatedField() called on a singular field.");
            }

            public boolean has(GeneratedMessage message)
            {
                if(!hasHasMethod)
                {
                    if(isOneofField)
                        return getOneofFieldNumber(message) == field.getNumber();
                    else
                        return !get(message).equals(field.getDefaultValue());
                } else
                {
                    return ((Boolean)GeneratedMessage.invokeOrDie(hasMethod, message, new Object[0])).booleanValue();
                }
            }

            public boolean has(Builder builder)
            {
                if(!hasHasMethod)
                {
                    if(isOneofField)
                        return getOneofFieldNumber(builder) == field.getNumber();
                    else
                        return !get(builder).equals(field.getDefaultValue());
                } else
                {
                    return ((Boolean)GeneratedMessage.invokeOrDie(hasMethodBuilder, builder, new Object[0])).booleanValue();
                }
            }

            public int getRepeatedCount(GeneratedMessage message)
            {
                throw new UnsupportedOperationException("getRepeatedFieldSize() called on a singular field.");
            }

            public int getRepeatedCount(Builder builder)
            {
                throw new UnsupportedOperationException("getRepeatedFieldSize() called on a singular field.");
            }

            public void clear(Builder builder)
            {
                GeneratedMessage.invokeOrDie(clearMethod, builder, new Object[0]);
            }

            public Message.Builder newBuilder()
            {
                throw new UnsupportedOperationException("newBuilderForField() called on a non-Message type.");
            }

            public Message.Builder getBuilder(Builder builder)
            {
                throw new UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
            }

            public Message.Builder getRepeatedBuilder(Builder builder, int index)
            {
                throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
            }

            protected final Class type;
            protected final Method getMethod;
            protected final Method getMethodBuilder;
            protected final Method setMethod;
            protected final Method hasMethod;
            protected final Method hasMethodBuilder;
            protected final Method clearMethod;
            protected final Method caseMethod;
            protected final Method caseMethodBuilder;
            protected final Descriptors.FieldDescriptor field;
            protected final boolean isOneofField;
            protected final boolean hasHasMethod;

            SingularFieldAccessor(Descriptors.FieldDescriptor descriptor, String camelCaseName, Class messageClass, Class builderClass, String containingOneofCamelCaseName)
            {
                field = descriptor;
                isOneofField = descriptor.getContainingOneof() != null;
                hasHasMethod = FieldAccessorTable.supportFieldPresence(descriptor.getFile()) || !isOneofField && descriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE;
                getMethod = GeneratedMessage.getMethodOrDie(messageClass, (new StringBuilder()).append("get").append(camelCaseName).toString(), new Class[0]);
                getMethodBuilder = GeneratedMessage.getMethodOrDie(builderClass, (new StringBuilder()).append("get").append(camelCaseName).toString(), new Class[0]);
                type = getMethod.getReturnType();
                setMethod = GeneratedMessage.getMethodOrDie(builderClass, (new StringBuilder()).append("set").append(camelCaseName).toString(), new Class[] {
                    type
                });
                hasMethod = hasHasMethod ? GeneratedMessage.getMethodOrDie(messageClass, (new StringBuilder()).append("has").append(camelCaseName).toString(), new Class[0]) : null;
                hasMethodBuilder = hasHasMethod ? GeneratedMessage.getMethodOrDie(builderClass, (new StringBuilder()).append("has").append(camelCaseName).toString(), new Class[0]) : null;
                clearMethod = GeneratedMessage.getMethodOrDie(builderClass, (new StringBuilder()).append("clear").append(camelCaseName).toString(), new Class[0]);
                caseMethod = isOneofField ? GeneratedMessage.getMethodOrDie(messageClass, (new StringBuilder()).append("get").append(containingOneofCamelCaseName).append("Case").toString(), new Class[0]) : null;
                caseMethodBuilder = isOneofField ? GeneratedMessage.getMethodOrDie(builderClass, (new StringBuilder()).append("get").append(containingOneofCamelCaseName).append("Case").toString(), new Class[0]) : null;
            }
        }


        private boolean isMapFieldEnabled(Descriptors.FieldDescriptor field)
        {
            boolean result = true;
            return result;
        }

        public FieldAccessorTable ensureFieldAccessorsInitialized(Class messageClass, Class builderClass)
        {
            if(initialized)
                return this;
            FieldAccessorTable fieldaccessortable = this;
            JVM INSTR monitorenter ;
            if(initialized)
                return this;
            int fieldsSize = fields.length;
            for(int i = 0; i < fieldsSize; i++)
            {
                Descriptors.FieldDescriptor field = (Descriptors.FieldDescriptor)descriptor.getFields().get(i);
                String containingOneofCamelCaseName = null;
                if(field.getContainingOneof() != null)
                    containingOneofCamelCaseName = camelCaseNames[fieldsSize + field.getContainingOneof().getIndex()];
                if(field.isRepeated())
                {
                    if(field.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE)
                    {
                        if(field.isMapField() && isMapFieldEnabled(field))
                            fields[i] = new MapFieldAccessor(field, camelCaseNames[i], messageClass, builderClass);
                        else
                            fields[i] = new RepeatedMessageFieldAccessor(field, camelCaseNames[i], messageClass, builderClass);
                        continue;
                    }
                    if(field.getJavaType() == Descriptors.FieldDescriptor.JavaType.ENUM)
                        fields[i] = new RepeatedEnumFieldAccessor(field, camelCaseNames[i], messageClass, builderClass);
                    else
                        fields[i] = new RepeatedFieldAccessor(field, camelCaseNames[i], messageClass, builderClass);
                    continue;
                }
                if(field.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE)
                {
                    fields[i] = new SingularMessageFieldAccessor(field, camelCaseNames[i], messageClass, builderClass, containingOneofCamelCaseName);
                    continue;
                }
                if(field.getJavaType() == Descriptors.FieldDescriptor.JavaType.ENUM)
                {
                    fields[i] = new SingularEnumFieldAccessor(field, camelCaseNames[i], messageClass, builderClass, containingOneofCamelCaseName);
                    continue;
                }
                if(field.getJavaType() == Descriptors.FieldDescriptor.JavaType.STRING)
                    fields[i] = new SingularStringFieldAccessor(field, camelCaseNames[i], messageClass, builderClass, containingOneofCamelCaseName);
                else
                    fields[i] = new SingularFieldAccessor(field, camelCaseNames[i], messageClass, builderClass, containingOneofCamelCaseName);
            }

            int oneofsSize = oneofs.length;
            for(int i = 0; i < oneofsSize; i++)
                oneofs[i] = new OneofAccessor(descriptor, camelCaseNames[i + fieldsSize], messageClass, builderClass);

            initialized = true;
            camelCaseNames = null;
            this;
            fieldaccessortable;
            JVM INSTR monitorexit ;
            return;
            Exception exception;
            exception;
            throw exception;
        }

        private FieldAccessor getField(Descriptors.FieldDescriptor field)
        {
            if(field.getContainingType() != descriptor)
                throw new IllegalArgumentException("FieldDescriptor does not match message type.");
            if(field.isExtension())
                throw new IllegalArgumentException("This type does not have extensions.");
            else
                return fields[field.getIndex()];
        }

        private OneofAccessor getOneof(Descriptors.OneofDescriptor oneof)
        {
            if(oneof.getContainingType() != descriptor)
                throw new IllegalArgumentException("OneofDescriptor does not match message type.");
            else
                return oneofs[oneof.getIndex()];
        }

        private static boolean supportFieldPresence(Descriptors.FileDescriptor file)
        {
            return file.getSyntax() == Descriptors.FileDescriptor.Syntax.PROTO2;
        }

        private final Descriptors.Descriptor descriptor;
        private final FieldAccessor fields[];
        private String camelCaseNames[];
        private final OneofAccessor oneofs[];
        private volatile boolean initialized;





        public FieldAccessorTable(Descriptors.Descriptor descriptor, String camelCaseNames[], Class messageClass, Class builderClass)
        {
            this(descriptor, camelCaseNames);
            ensureFieldAccessorsInitialized(messageClass, builderClass);
        }

        public FieldAccessorTable(Descriptors.Descriptor descriptor, String camelCaseNames[])
        {
            this.descriptor = descriptor;
            this.camelCaseNames = camelCaseNames;
            fields = new FieldAccessor[descriptor.getFields().size()];
            oneofs = new OneofAccessor[descriptor.getOneofs().size()];
            initialized = false;
        }
    }

    public static class GeneratedExtension extends Extension
    {

        public void internalInit(final Descriptors.FieldDescriptor descriptor)
        {
            if(descriptorRetriever != null)
            {
                throw new IllegalStateException("Already initialized.");
            } else
            {
                descriptorRetriever = new ExtensionDescriptorRetriever() {

                    public Descriptors.FieldDescriptor getDescriptor()
                    {
                        return descriptor;
                    }

                    final Descriptors.FieldDescriptor val$descriptor;
                    final GeneratedExtension this$0;

                
                {
                    this.this$0 = GeneratedExtension.this;
                    descriptor = fielddescriptor;
                    super();
                }
                }
;
                return;
            }
        }

        public Descriptors.FieldDescriptor getDescriptor()
        {
            if(descriptorRetriever == null)
                throw new IllegalStateException("getDescriptor() called before internalInit()");
            else
                return descriptorRetriever.getDescriptor();
        }

        public Message getMessageDefaultInstance()
        {
            return messageDefaultInstance;
        }

        protected Extension.ExtensionType getExtensionType()
        {
            return extensionType;
        }

        protected Object fromReflectionType(Object value)
        {
            Descriptors.FieldDescriptor descriptor = getDescriptor();
            if(descriptor.isRepeated())
            {
                if(descriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE || descriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.ENUM)
                {
                    List result = new ArrayList();
                    Object element;
                    for(Iterator iterator = ((List)value).iterator(); iterator.hasNext(); result.add(singularFromReflectionType(element)))
                        element = iterator.next();

                    return result;
                } else
                {
                    return value;
                }
            } else
            {
                return singularFromReflectionType(value);
            }
        }

        protected Object singularFromReflectionType(Object value)
        {
            Descriptors.FieldDescriptor descriptor = getDescriptor();
            static class _cls5
            {

                static final int $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType[];

                static 
                {
                    $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType = new int[Descriptors.FieldDescriptor.JavaType.values().length];
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType[Descriptors.FieldDescriptor.JavaType.MESSAGE.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError nosuchfielderror) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType[Descriptors.FieldDescriptor.JavaType.ENUM.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError nosuchfielderror1) { }
                }
            }

            switch(_cls5..SwitchMap.com.google.protobuf.Descriptors.FieldDescriptor.JavaType[descriptor.getJavaType().ordinal()])
            {
            case 1: // '\001'
                if(singularType.isInstance(value))
                    return value;
                else
                    return messageDefaultInstance.newBuilderForType().mergeFrom((Message)value).build();

            case 2: // '\002'
                return GeneratedMessage.invokeOrDie(enumValueOf, null, new Object[] {
                    (Descriptors.EnumValueDescriptor)value
                });
            }
            return value;
        }

        protected Object toReflectionType(Object value)
        {
            Descriptors.FieldDescriptor descriptor = getDescriptor();
            if(descriptor.isRepeated())
            {
                if(descriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.ENUM)
                {
                    List result = new ArrayList();
                    Object element;
                    for(Iterator iterator = ((List)value).iterator(); iterator.hasNext(); result.add(singularToReflectionType(element)))
                        element = iterator.next();

                    return result;
                } else
                {
                    return value;
                }
            } else
            {
                return singularToReflectionType(value);
            }
        }

        protected Object singularToReflectionType(Object value)
        {
            Descriptors.FieldDescriptor descriptor = getDescriptor();
            switch(_cls5..SwitchMap.com.google.protobuf.Descriptors.FieldDescriptor.JavaType[descriptor.getJavaType().ordinal()])
            {
            case 2: // '\002'
                return GeneratedMessage.invokeOrDie(enumGetValueDescriptor, value, new Object[0]);
            }
            return value;
        }

        public int getNumber()
        {
            return getDescriptor().getNumber();
        }

        public WireFormat.FieldType getLiteType()
        {
            return getDescriptor().getLiteType();
        }

        public boolean isRepeated()
        {
            return getDescriptor().isRepeated();
        }

        public Object getDefaultValue()
        {
            if(isRepeated())
                return Collections.emptyList();
            if(getDescriptor().getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE)
                return messageDefaultInstance;
            else
                return singularFromReflectionType(getDescriptor().getDefaultValue());
        }

        public volatile MessageLite getMessageDefaultInstance()
        {
            return getMessageDefaultInstance();
        }

        private ExtensionDescriptorRetriever descriptorRetriever;
        private final Class singularType;
        private final Message messageDefaultInstance;
        private final Method enumValueOf;
        private final Method enumGetValueDescriptor;
        private final Extension.ExtensionType extensionType;

        GeneratedExtension(ExtensionDescriptorRetriever descriptorRetriever, Class singularType, Message messageDefaultInstance, Extension.ExtensionType extensionType)
        {
            if(com/google/protobuf/Message.isAssignableFrom(singularType) && !singularType.isInstance(messageDefaultInstance))
                throw new IllegalArgumentException((new StringBuilder()).append("Bad messageDefaultInstance for ").append(singularType.getName()).toString());
            this.descriptorRetriever = descriptorRetriever;
            this.singularType = singularType;
            this.messageDefaultInstance = messageDefaultInstance;
            if(com/google/protobuf/ProtocolMessageEnum.isAssignableFrom(singularType))
            {
                enumValueOf = GeneratedMessage.getMethodOrDie(singularType, "valueOf", new Class[] {
                    com/google/protobuf/Descriptors$EnumValueDescriptor
                });
                enumGetValueDescriptor = GeneratedMessage.getMethodOrDie(singularType, "getValueDescriptor", new Class[0]);
            } else
            {
                enumValueOf = null;
                enumGetValueDescriptor = null;
            }
            this.extensionType = extensionType;
        }
    }

    private static abstract class CachedDescriptorRetriever
        implements ExtensionDescriptorRetriever
    {

        protected abstract Descriptors.FieldDescriptor loadDescriptor();

        public Descriptors.FieldDescriptor getDescriptor()
        {
            if(descriptor == null)
                synchronized(this)
                {
                    if(descriptor == null)
                        descriptor = loadDescriptor();
                }
            return descriptor;
        }

        private volatile Descriptors.FieldDescriptor descriptor;

        private CachedDescriptorRetriever()
        {
        }

    }

    static interface ExtensionDescriptorRetriever
    {

        public abstract Descriptors.FieldDescriptor getDescriptor();
    }

    public static abstract class ExtendableBuilder extends Builder
        implements ExtendableMessageOrBuilder
    {

        void internalSetExtensionSet(FieldSet extensions)
        {
            this.extensions = extensions;
        }

        public ExtendableBuilder clear()
        {
            extensions = FieldSet.emptySet();
            return (ExtendableBuilder)super.clear();
        }

        public ExtendableBuilder clone()
        {
            return (ExtendableBuilder)super.clone();
        }

        private void ensureExtensionsIsMutable()
        {
            if(extensions.isImmutable())
                extensions = extensions.clone();
        }

        private void verifyExtensionContainingType(Extension extension)
        {
            if(extension.getDescriptor().getContainingType() != getDescriptorForType())
                throw new IllegalArgumentException((new StringBuilder()).append("Extension is for type \"").append(extension.getDescriptor().getContainingType().getFullName()).append("\" which does not match message type \"").append(getDescriptorForType().getFullName()).append("\".").toString());
            else
                return;
        }

        public final boolean hasExtension(ExtensionLite extensionLite)
        {
            Extension extension = GeneratedMessage.checkNotLite(extensionLite);
            verifyExtensionContainingType(extension);
            return extensions.hasField(extension.getDescriptor());
        }

        public final int getExtensionCount(ExtensionLite extensionLite)
        {
            Extension extension = GeneratedMessage.checkNotLite(extensionLite);
            verifyExtensionContainingType(extension);
            Descriptors.FieldDescriptor descriptor = extension.getDescriptor();
            return extensions.getRepeatedFieldCount(descriptor);
        }

        public final Object getExtension(ExtensionLite extensionLite)
        {
            Extension extension = GeneratedMessage.checkNotLite(extensionLite);
            verifyExtensionContainingType(extension);
            Descriptors.FieldDescriptor descriptor = extension.getDescriptor();
            Object value = extensions.getField(descriptor);
            if(value == null)
            {
                if(descriptor.isRepeated())
                    return Collections.emptyList();
                if(descriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE)
                    return extension.getMessageDefaultInstance();
                else
                    return extension.fromReflectionType(descriptor.getDefaultValue());
            } else
            {
                return extension.fromReflectionType(value);
            }
        }

        public final Object getExtension(ExtensionLite extensionLite, int index)
        {
            Extension extension = GeneratedMessage.checkNotLite(extensionLite);
            verifyExtensionContainingType(extension);
            Descriptors.FieldDescriptor descriptor = extension.getDescriptor();
            return extension.singularFromReflectionType(extensions.getRepeatedField(descriptor, index));
        }

        public final ExtendableBuilder setExtension(ExtensionLite extensionLite, Object value)
        {
            Extension extension = GeneratedMessage.checkNotLite(extensionLite);
            verifyExtensionContainingType(extension);
            ensureExtensionsIsMutable();
            Descriptors.FieldDescriptor descriptor = extension.getDescriptor();
            extensions.setField(descriptor, extension.toReflectionType(value));
            onChanged();
            return this;
        }

        public final ExtendableBuilder setExtension(ExtensionLite extensionLite, int index, Object value)
        {
            Extension extension = GeneratedMessage.checkNotLite(extensionLite);
            verifyExtensionContainingType(extension);
            ensureExtensionsIsMutable();
            Descriptors.FieldDescriptor descriptor = extension.getDescriptor();
            extensions.setRepeatedField(descriptor, index, extension.singularToReflectionType(value));
            onChanged();
            return this;
        }

        public final ExtendableBuilder addExtension(ExtensionLite extensionLite, Object value)
        {
            Extension extension = GeneratedMessage.checkNotLite(extensionLite);
            verifyExtensionContainingType(extension);
            ensureExtensionsIsMutable();
            Descriptors.FieldDescriptor descriptor = extension.getDescriptor();
            extensions.addRepeatedField(descriptor, extension.singularToReflectionType(value));
            onChanged();
            return this;
        }

        public final ExtendableBuilder clearExtension(ExtensionLite extensionLite)
        {
            Extension extension = GeneratedMessage.checkNotLite(extensionLite);
            verifyExtensionContainingType(extension);
            ensureExtensionsIsMutable();
            extensions.clearField(extension.getDescriptor());
            onChanged();
            return this;
        }

        public final boolean hasExtension(Extension extension)
        {
            return hasExtension(((ExtensionLite) (extension)));
        }

        public final boolean hasExtension(GeneratedExtension extension)
        {
            return hasExtension(((ExtensionLite) (extension)));
        }

        public final int getExtensionCount(Extension extension)
        {
            return getExtensionCount(((ExtensionLite) (extension)));
        }

        public final int getExtensionCount(GeneratedExtension extension)
        {
            return getExtensionCount(((ExtensionLite) (extension)));
        }

        public final Object getExtension(Extension extension)
        {
            return getExtension(((ExtensionLite) (extension)));
        }

        public final Object getExtension(GeneratedExtension extension)
        {
            return getExtension(((ExtensionLite) (extension)));
        }

        public final Object getExtension(Extension extension, int index)
        {
            return getExtension(((ExtensionLite) (extension)), index);
        }

        public final Object getExtension(GeneratedExtension extension, int index)
        {
            return getExtension(((ExtensionLite) (extension)), index);
        }

        public final ExtendableBuilder setExtension(Extension extension, Object value)
        {
            return setExtension(((ExtensionLite) (extension)), value);
        }

        public ExtendableBuilder setExtension(GeneratedExtension extension, Object value)
        {
            return setExtension(((ExtensionLite) (extension)), value);
        }

        public final ExtendableBuilder setExtension(Extension extension, int index, Object value)
        {
            return setExtension(((ExtensionLite) (extension)), index, value);
        }

        public ExtendableBuilder setExtension(GeneratedExtension extension, int index, Object value)
        {
            return setExtension(((ExtensionLite) (extension)), index, value);
        }

        public final ExtendableBuilder addExtension(Extension extension, Object value)
        {
            return addExtension(((ExtensionLite) (extension)), value);
        }

        public ExtendableBuilder addExtension(GeneratedExtension extension, Object value)
        {
            return addExtension(((ExtensionLite) (extension)), value);
        }

        public final ExtendableBuilder clearExtension(Extension extension)
        {
            return clearExtension(((ExtensionLite) (extension)));
        }

        public ExtendableBuilder clearExtension(GeneratedExtension extension)
        {
            return clearExtension(((ExtensionLite) (extension)));
        }

        protected boolean extensionsAreInitialized()
        {
            return extensions.isInitialized();
        }

        private FieldSet buildExtensions()
        {
            extensions.makeImmutable();
            return extensions;
        }

        public boolean isInitialized()
        {
            return super.isInitialized() && extensionsAreInitialized();
        }

        protected boolean parseUnknownField(CodedInputStream input, UnknownFieldSet.Builder unknownFields, ExtensionRegistryLite extensionRegistry, int tag)
            throws IOException
        {
            return MessageReflection.mergeFieldFrom(input, unknownFields, extensionRegistry, getDescriptorForType(), new MessageReflection.BuilderAdapter(this), tag);
        }

        public Map getAllFields()
        {
            Map result = ((Builder)this).getAllFieldsMutable();
            result.putAll(extensions.getAllFields());
            return Collections.unmodifiableMap(result);
        }

        public Object getField(Descriptors.FieldDescriptor field)
        {
            if(field.isExtension())
            {
                verifyContainingType(field);
                Object value = extensions.getField(field);
                if(value == null)
                {
                    if(field.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE)
                        return DynamicMessage.getDefaultInstance(field.getMessageType());
                    else
                        return field.getDefaultValue();
                } else
                {
                    return value;
                }
            } else
            {
                return super.getField(field);
            }
        }

        public int getRepeatedFieldCount(Descriptors.FieldDescriptor field)
        {
            if(field.isExtension())
            {
                verifyContainingType(field);
                return extensions.getRepeatedFieldCount(field);
            } else
            {
                return super.getRepeatedFieldCount(field);
            }
        }

        public Object getRepeatedField(Descriptors.FieldDescriptor field, int index)
        {
            if(field.isExtension())
            {
                verifyContainingType(field);
                return extensions.getRepeatedField(field, index);
            } else
            {
                return super.getRepeatedField(field, index);
            }
        }

        public boolean hasField(Descriptors.FieldDescriptor field)
        {
            if(field.isExtension())
            {
                verifyContainingType(field);
                return extensions.hasField(field);
            } else
            {
                return super.hasField(field);
            }
        }

        public ExtendableBuilder setField(Descriptors.FieldDescriptor field, Object value)
        {
            if(field.isExtension())
            {
                verifyContainingType(field);
                ensureExtensionsIsMutable();
                extensions.setField(field, value);
                onChanged();
                return this;
            } else
            {
                return (ExtendableBuilder)super.setField(field, value);
            }
        }

        public ExtendableBuilder clearField(Descriptors.FieldDescriptor field)
        {
            if(field.isExtension())
            {
                verifyContainingType(field);
                ensureExtensionsIsMutable();
                extensions.clearField(field);
                onChanged();
                return this;
            } else
            {
                return (ExtendableBuilder)super.clearField(field);
            }
        }

        public ExtendableBuilder setRepeatedField(Descriptors.FieldDescriptor field, int index, Object value)
        {
            if(field.isExtension())
            {
                verifyContainingType(field);
                ensureExtensionsIsMutable();
                extensions.setRepeatedField(field, index, value);
                onChanged();
                return this;
            } else
            {
                return (ExtendableBuilder)super.setRepeatedField(field, index, value);
            }
        }

        public ExtendableBuilder addRepeatedField(Descriptors.FieldDescriptor field, Object value)
        {
            if(field.isExtension())
            {
                verifyContainingType(field);
                ensureExtensionsIsMutable();
                extensions.addRepeatedField(field, value);
                onChanged();
                return this;
            } else
            {
                return (ExtendableBuilder)super.addRepeatedField(field, value);
            }
        }

        protected final void mergeExtensionFields(ExtendableMessage other)
        {
            ensureExtensionsIsMutable();
            extensions.mergeFrom(other.extensions);
            onChanged();
        }

        private void verifyContainingType(Descriptors.FieldDescriptor field)
        {
            if(field.getContainingType() != getDescriptorForType())
                throw new IllegalArgumentException("FieldDescriptor does not match message type.");
            else
                return;
        }

        public volatile Builder addRepeatedField(Descriptors.FieldDescriptor fielddescriptor, Object obj)
        {
            return addRepeatedField(fielddescriptor, obj);
        }

        public volatile Builder setRepeatedField(Descriptors.FieldDescriptor fielddescriptor, int i, Object obj)
        {
            return setRepeatedField(fielddescriptor, i, obj);
        }

        public volatile Builder clearField(Descriptors.FieldDescriptor fielddescriptor)
        {
            return clearField(fielddescriptor);
        }

        public volatile Builder setField(Descriptors.FieldDescriptor fielddescriptor, Object obj)
        {
            return setField(fielddescriptor, obj);
        }

        public volatile Builder clear()
        {
            return clear();
        }

        public volatile Builder clone()
        {
            return clone();
        }

        public volatile AbstractMessage.Builder clear()
        {
            return clear();
        }

        public volatile AbstractMessage.Builder clone()
        {
            return clone();
        }

        public volatile Message.Builder addRepeatedField(Descriptors.FieldDescriptor fielddescriptor, Object obj)
        {
            return addRepeatedField(fielddescriptor, obj);
        }

        public volatile Message.Builder setRepeatedField(Descriptors.FieldDescriptor fielddescriptor, int i, Object obj)
        {
            return setRepeatedField(fielddescriptor, i, obj);
        }

        public volatile Message.Builder clearField(Descriptors.FieldDescriptor fielddescriptor)
        {
            return clearField(fielddescriptor);
        }

        public volatile Message.Builder setField(Descriptors.FieldDescriptor fielddescriptor, Object obj)
        {
            return setField(fielddescriptor, obj);
        }

        public volatile Message.Builder clone()
        {
            return clone();
        }

        public volatile Message.Builder clear()
        {
            return clear();
        }

        public volatile MessageLite.Builder clone()
        {
            return clone();
        }

        public volatile MessageLite.Builder clear()
        {
            return clear();
        }

        public volatile AbstractMessageLite.Builder clone()
        {
            return clone();
        }

        public volatile Object clone()
            throws CloneNotSupportedException
        {
            return clone();
        }

        private FieldSet extensions;


        protected ExtendableBuilder()
        {
            extensions = FieldSet.emptySet();
        }

        protected ExtendableBuilder(BuilderParent parent)
        {
            super(parent);
            extensions = FieldSet.emptySet();
        }
    }

    public static abstract class ExtendableMessage extends GeneratedMessage
        implements ExtendableMessageOrBuilder
    {
        protected class ExtensionWriter
        {

            public void writeUntil(int end, CodedOutputStream output)
                throws IOException
            {
                while(next != null && ((Descriptors.FieldDescriptor)next.getKey()).getNumber() < end) 
                {
                    Descriptors.FieldDescriptor descriptor = (Descriptors.FieldDescriptor)next.getKey();
                    if(messageSetWireFormat && descriptor.getLiteJavaType() == WireFormat.JavaType.MESSAGE && !descriptor.isRepeated())
                    {
                        if(next instanceof LazyField.LazyEntry)
                            output.writeRawMessageSetExtension(descriptor.getNumber(), ((LazyField.LazyEntry)next).getField().toByteString());
                        else
                            output.writeMessageSetExtension(descriptor.getNumber(), (Message)next.getValue());
                    } else
                    {
                        FieldSet.writeField(descriptor, next.getValue(), output);
                    }
                    if(iter.hasNext())
                        next = (java.util.Map.Entry)iter.next();
                    else
                        next = null;
                }
            }

            private final Iterator iter;
            private java.util.Map.Entry next;
            private final boolean messageSetWireFormat;
            final ExtendableMessage this$0;

            private ExtensionWriter(boolean messageSetWireFormat)
            {
                this.this$0 = ExtendableMessage.this;
                super();
                iter = extensions.iterator();
                if(iter.hasNext())
                    next = (java.util.Map.Entry)iter.next();
                this.messageSetWireFormat = messageSetWireFormat;
            }

        }


        private void verifyExtensionContainingType(Extension extension)
        {
            if(extension.getDescriptor().getContainingType() != getDescriptorForType())
                throw new IllegalArgumentException((new StringBuilder()).append("Extension is for type \"").append(extension.getDescriptor().getContainingType().getFullName()).append("\" which does not match message type \"").append(getDescriptorForType().getFullName()).append("\".").toString());
            else
                return;
        }

        public final boolean hasExtension(ExtensionLite extensionLite)
        {
            Extension extension = GeneratedMessage.checkNotLite(extensionLite);
            verifyExtensionContainingType(extension);
            return extensions.hasField(extension.getDescriptor());
        }

        public final int getExtensionCount(ExtensionLite extensionLite)
        {
            Extension extension = GeneratedMessage.checkNotLite(extensionLite);
            verifyExtensionContainingType(extension);
            Descriptors.FieldDescriptor descriptor = extension.getDescriptor();
            return extensions.getRepeatedFieldCount(descriptor);
        }

        public final Object getExtension(ExtensionLite extensionLite)
        {
            Extension extension = GeneratedMessage.checkNotLite(extensionLite);
            verifyExtensionContainingType(extension);
            Descriptors.FieldDescriptor descriptor = extension.getDescriptor();
            Object value = extensions.getField(descriptor);
            if(value == null)
            {
                if(descriptor.isRepeated())
                    return Collections.emptyList();
                if(descriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE)
                    return extension.getMessageDefaultInstance();
                else
                    return extension.fromReflectionType(descriptor.getDefaultValue());
            } else
            {
                return extension.fromReflectionType(value);
            }
        }

        public final Object getExtension(ExtensionLite extensionLite, int index)
        {
            Extension extension = GeneratedMessage.checkNotLite(extensionLite);
            verifyExtensionContainingType(extension);
            Descriptors.FieldDescriptor descriptor = extension.getDescriptor();
            return extension.singularFromReflectionType(extensions.getRepeatedField(descriptor, index));
        }

        public final boolean hasExtension(Extension extension)
        {
            return hasExtension(((ExtensionLite) (extension)));
        }

        public final boolean hasExtension(GeneratedExtension extension)
        {
            return hasExtension(((ExtensionLite) (extension)));
        }

        public final int getExtensionCount(Extension extension)
        {
            return getExtensionCount(((ExtensionLite) (extension)));
        }

        public final int getExtensionCount(GeneratedExtension extension)
        {
            return getExtensionCount(((ExtensionLite) (extension)));
        }

        public final Object getExtension(Extension extension)
        {
            return getExtension(((ExtensionLite) (extension)));
        }

        public final Object getExtension(GeneratedExtension extension)
        {
            return getExtension(((ExtensionLite) (extension)));
        }

        public final Object getExtension(Extension extension, int index)
        {
            return getExtension(((ExtensionLite) (extension)), index);
        }

        public final Object getExtension(GeneratedExtension extension, int index)
        {
            return getExtension(((ExtensionLite) (extension)), index);
        }

        protected boolean extensionsAreInitialized()
        {
            return extensions.isInitialized();
        }

        public boolean isInitialized()
        {
            return isInitialized() && extensionsAreInitialized();
        }

        protected boolean parseUnknownField(CodedInputStream input, UnknownFieldSet.Builder unknownFields, ExtensionRegistryLite extensionRegistry, int tag)
            throws IOException
        {
            return MessageReflection.mergeFieldFrom(input, unknownFields, extensionRegistry, getDescriptorForType(), new MessageReflection.ExtensionAdapter(extensions), tag);
        }

        protected void makeExtensionsImmutable()
        {
            extensions.makeImmutable();
        }

        protected ExtensionWriter newExtensionWriter()
        {
            return new ExtensionWriter(false);
        }

        protected ExtensionWriter newMessageSetExtensionWriter()
        {
            return new ExtensionWriter(true);
        }

        protected int extensionsSerializedSize()
        {
            return extensions.getSerializedSize();
        }

        protected int extensionsSerializedSizeAsMessageSet()
        {
            return extensions.getMessageSetSerializedSize();
        }

        protected Map getExtensionFields()
        {
            return extensions.getAllFields();
        }

        public Map getAllFields()
        {
            Map result = getAllFieldsMutable(false);
            result.putAll(getExtensionFields());
            return Collections.unmodifiableMap(result);
        }

        public Map getAllFieldsRaw()
        {
            Map result = getAllFieldsMutable(false);
            result.putAll(getExtensionFields());
            return Collections.unmodifiableMap(result);
        }

        public boolean hasField(Descriptors.FieldDescriptor field)
        {
            if(field.isExtension())
            {
                verifyContainingType(field);
                return extensions.hasField(field);
            } else
            {
                return hasField(field);
            }
        }

        public Object getField(Descriptors.FieldDescriptor field)
        {
            if(field.isExtension())
            {
                verifyContainingType(field);
                Object value = extensions.getField(field);
                if(value == null)
                {
                    if(field.isRepeated())
                        return Collections.emptyList();
                    if(field.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE)
                        return DynamicMessage.getDefaultInstance(field.getMessageType());
                    else
                        return field.getDefaultValue();
                } else
                {
                    return value;
                }
            } else
            {
                return getField(field);
            }
        }

        public int getRepeatedFieldCount(Descriptors.FieldDescriptor field)
        {
            if(field.isExtension())
            {
                verifyContainingType(field);
                return extensions.getRepeatedFieldCount(field);
            } else
            {
                return getRepeatedFieldCount(field);
            }
        }

        public Object getRepeatedField(Descriptors.FieldDescriptor field, int index)
        {
            if(field.isExtension())
            {
                verifyContainingType(field);
                return extensions.getRepeatedField(field, index);
            } else
            {
                return getRepeatedField(field, index);
            }
        }

        private void verifyContainingType(Descriptors.FieldDescriptor field)
        {
            if(field.getContainingType() != getDescriptorForType())
                throw new IllegalArgumentException("FieldDescriptor does not match message type.");
            else
                return;
        }

        private static final long serialVersionUID = 1L;
        private final FieldSet extensions;


        protected ExtendableMessage()
        {
            extensions = FieldSet.newFieldSet();
        }

        protected ExtendableMessage(ExtendableBuilder builder)
        {
            super(builder);
            extensions = builder.buildExtensions();
        }
    }

    public static interface ExtendableMessageOrBuilder
        extends MessageOrBuilder
    {

        public abstract Message getDefaultInstanceForType();

        public abstract boolean hasExtension(ExtensionLite extensionlite);

        public abstract int getExtensionCount(ExtensionLite extensionlite);

        public abstract Object getExtension(ExtensionLite extensionlite);

        public abstract Object getExtension(ExtensionLite extensionlite, int i);

        public abstract boolean hasExtension(Extension extension);

        public abstract boolean hasExtension(GeneratedExtension generatedextension);

        public abstract int getExtensionCount(Extension extension);

        public abstract int getExtensionCount(GeneratedExtension generatedextension);

        public abstract Object getExtension(Extension extension);

        public abstract Object getExtension(GeneratedExtension generatedextension);

        public abstract Object getExtension(Extension extension, int i);

        public abstract Object getExtension(GeneratedExtension generatedextension, int i);
    }

    public static abstract class Builder extends AbstractMessage.Builder
    {
        private class BuilderParentImpl
            implements BuilderParent
        {

            public void markDirty()
            {
                onChanged();
            }

            final Builder this$0;

            private BuilderParentImpl()
            {
                this$0 = Builder.this;
                super();
            }

        }


        void dispose()
        {
            builderParent = null;
        }

        protected void onBuilt()
        {
            if(builderParent != null)
                markClean();
        }

        protected void markClean()
        {
            isClean = true;
        }

        protected boolean isClean()
        {
            return isClean;
        }

        public Builder clone()
        {
            Builder builder = (Builder)getDefaultInstanceForType().newBuilderForType();
            builder.mergeFrom(buildPartial());
            return builder;
        }

        public Builder clear()
        {
            unknownFields = UnknownFieldSet.getDefaultInstance();
            onChanged();
            return this;
        }

        protected abstract FieldAccessorTable internalGetFieldAccessorTable();

        public Descriptors.Descriptor getDescriptorForType()
        {
            return internalGetFieldAccessorTable().descriptor;
        }

        public Map getAllFields()
        {
            return Collections.unmodifiableMap(getAllFieldsMutable());
        }

        private Map getAllFieldsMutable()
        {
            TreeMap result = new TreeMap();
            Descriptors.Descriptor descriptor = internalGetFieldAccessorTable().descriptor;
            List fields = descriptor.getFields();
            for(int i = 0; i < fields.size(); i++)
            {
                Descriptors.FieldDescriptor field = (Descriptors.FieldDescriptor)fields.get(i);
                Descriptors.OneofDescriptor oneofDescriptor = field.getContainingOneof();
                if(oneofDescriptor != null)
                {
                    i += oneofDescriptor.getFieldCount() - 1;
                    if(!hasOneof(oneofDescriptor))
                        continue;
                    field = getOneofFieldDescriptor(oneofDescriptor);
                } else
                {
                    if(field.isRepeated())
                    {
                        List value = (List)getField(field);
                        if(!value.isEmpty())
                            result.put(field, value);
                        continue;
                    }
                    if(!hasField(field))
                        continue;
                }
                result.put(field, getField(field));
            }

            return result;
        }

        public Message.Builder newBuilderForField(Descriptors.FieldDescriptor field)
        {
            return internalGetFieldAccessorTable().getField(field).newBuilder();
        }

        public Message.Builder getFieldBuilder(Descriptors.FieldDescriptor field)
        {
            return internalGetFieldAccessorTable().getField(field).getBuilder(this);
        }

        public Message.Builder getRepeatedFieldBuilder(Descriptors.FieldDescriptor field, int index)
        {
            return internalGetFieldAccessorTable().getField(field).getRepeatedBuilder(this, index);
        }

        public boolean hasOneof(Descriptors.OneofDescriptor oneof)
        {
            return internalGetFieldAccessorTable().getOneof(oneof).has(this);
        }

        public Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneof)
        {
            return internalGetFieldAccessorTable().getOneof(oneof).get(this);
        }

        public boolean hasField(Descriptors.FieldDescriptor field)
        {
            return internalGetFieldAccessorTable().getField(field).has(this);
        }

        public Object getField(Descriptors.FieldDescriptor field)
        {
            Object object = internalGetFieldAccessorTable().getField(field).get(this);
            if(field.isRepeated())
                return Collections.unmodifiableList((List)object);
            else
                return object;
        }

        public Builder setField(Descriptors.FieldDescriptor field, Object value)
        {
            internalGetFieldAccessorTable().getField(field).set(this, value);
            return this;
        }

        public Builder clearField(Descriptors.FieldDescriptor field)
        {
            internalGetFieldAccessorTable().getField(field).clear(this);
            return this;
        }

        public Builder clearOneof(Descriptors.OneofDescriptor oneof)
        {
            internalGetFieldAccessorTable().getOneof(oneof).clear(this);
            return this;
        }

        public int getRepeatedFieldCount(Descriptors.FieldDescriptor field)
        {
            return internalGetFieldAccessorTable().getField(field).getRepeatedCount(this);
        }

        public Object getRepeatedField(Descriptors.FieldDescriptor field, int index)
        {
            return internalGetFieldAccessorTable().getField(field).getRepeated(this, index);
        }

        public Builder setRepeatedField(Descriptors.FieldDescriptor field, int index, Object value)
        {
            internalGetFieldAccessorTable().getField(field).setRepeated(this, index, value);
            return this;
        }

        public Builder addRepeatedField(Descriptors.FieldDescriptor field, Object value)
        {
            internalGetFieldAccessorTable().getField(field).addRepeated(this, value);
            return this;
        }

        public Builder setUnknownFields(UnknownFieldSet unknownFields)
        {
            this.unknownFields = unknownFields;
            onChanged();
            return this;
        }

        public Builder mergeUnknownFields(UnknownFieldSet unknownFields)
        {
            this.unknownFields = UnknownFieldSet.newBuilder(this.unknownFields).mergeFrom(unknownFields).build();
            onChanged();
            return this;
        }

        public boolean isInitialized()
        {
            Iterator iterator = getDescriptorForType().getFields().iterator();
label0:
            do
            {
                Descriptors.FieldDescriptor field;
label1:
                do
                    if(iterator.hasNext())
                    {
                        field = (Descriptors.FieldDescriptor)iterator.next();
                        if(field.isRequired() && !hasField(field))
                            return false;
                        if(field.getJavaType() != Descriptors.FieldDescriptor.JavaType.MESSAGE)
                            continue;
                        if(!field.isRepeated())
                            continue label0;
                        List messageList = (List)getField(field);
                        Iterator iterator1 = messageList.iterator();
                        Message element;
                        do
                        {
                            if(!iterator1.hasNext())
                                continue label1;
                            element = (Message)iterator1.next();
                        } while(element.isInitialized());
                        break;
                    } else
                    {
                        return true;
                    }
                while(true);
                return false;
            } while(!hasField(field) || ((Message)getField(field)).isInitialized());
            return false;
        }

        public final UnknownFieldSet getUnknownFields()
        {
            return unknownFields;
        }

        protected boolean parseUnknownField(CodedInputStream input, UnknownFieldSet.Builder unknownFields, ExtensionRegistryLite extensionRegistry, int tag)
            throws IOException
        {
            return unknownFields.mergeFieldFrom(tag, input);
        }

        protected BuilderParent getParentForChildren()
        {
            if(meAsParent == null)
                meAsParent = new BuilderParentImpl();
            return meAsParent;
        }

        protected final void onChanged()
        {
            if(isClean && builderParent != null)
            {
                builderParent.markDirty();
                isClean = false;
            }
        }

        protected MapField internalGetMapField(int fieldNumber)
        {
            throw new RuntimeException((new StringBuilder()).append("No map fields found in ").append(getClass().getName()).toString());
        }

        protected MapField internalGetMutableMapField(int fieldNumber)
        {
            throw new RuntimeException((new StringBuilder()).append("No map fields found in ").append(getClass().getName()).toString());
        }

        public volatile AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
        {
            return mergeUnknownFields(unknownfieldset);
        }

        public volatile AbstractMessage.Builder clear()
        {
            return clear();
        }

        public volatile AbstractMessage.Builder clearOneof(Descriptors.OneofDescriptor oneofdescriptor)
        {
            return clearOneof(oneofdescriptor);
        }

        public volatile AbstractMessage.Builder clone()
        {
            return clone();
        }

        public volatile Message.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
        {
            return mergeUnknownFields(unknownfieldset);
        }

        public volatile Message.Builder setUnknownFields(UnknownFieldSet unknownfieldset)
        {
            return setUnknownFields(unknownfieldset);
        }

        public volatile Message.Builder addRepeatedField(Descriptors.FieldDescriptor fielddescriptor, Object obj)
        {
            return addRepeatedField(fielddescriptor, obj);
        }

        public volatile Message.Builder setRepeatedField(Descriptors.FieldDescriptor fielddescriptor, int i, Object obj)
        {
            return setRepeatedField(fielddescriptor, i, obj);
        }

        public volatile Message.Builder clearOneof(Descriptors.OneofDescriptor oneofdescriptor)
        {
            return clearOneof(oneofdescriptor);
        }

        public volatile Message.Builder clearField(Descriptors.FieldDescriptor fielddescriptor)
        {
            return clearField(fielddescriptor);
        }

        public volatile Message.Builder setField(Descriptors.FieldDescriptor fielddescriptor, Object obj)
        {
            return setField(fielddescriptor, obj);
        }

        public volatile Message.Builder clone()
        {
            return clone();
        }

        public volatile Message.Builder clear()
        {
            return clear();
        }

        public volatile MessageLite.Builder clone()
        {
            return clone();
        }

        public volatile MessageLite.Builder clear()
        {
            return clear();
        }

        public volatile AbstractMessageLite.Builder clone()
        {
            return clone();
        }

        public volatile Object clone()
            throws CloneNotSupportedException
        {
            return clone();
        }

        private BuilderParent builderParent;
        private BuilderParentImpl meAsParent;
        private boolean isClean;
        private UnknownFieldSet unknownFields;


        protected Builder()
        {
            this(null);
        }

        protected Builder(BuilderParent builderParent)
        {
            unknownFields = UnknownFieldSet.getDefaultInstance();
            this.builderParent = builderParent;
        }
    }

    protected static interface BuilderParent
        extends AbstractMessage.BuilderParent
    {
    }


    protected GeneratedMessage()
    {
        unknownFields = UnknownFieldSet.getDefaultInstance();
    }

    protected GeneratedMessage(Builder builder)
    {
        unknownFields = builder.getUnknownFields();
    }

    public Parser getParserForType()
    {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    static void enableAlwaysUseFieldBuildersForTesting()
    {
        alwaysUseFieldBuilders = true;
    }

    protected abstract FieldAccessorTable internalGetFieldAccessorTable();

    public Descriptors.Descriptor getDescriptorForType()
    {
        return internalGetFieldAccessorTable().descriptor;
    }

    private Map getAllFieldsMutable(boolean getBytesForString)
    {
        TreeMap result = new TreeMap();
        Descriptors.Descriptor descriptor = internalGetFieldAccessorTable().descriptor;
        List fields = descriptor.getFields();
        for(int i = 0; i < fields.size(); i++)
        {
            Descriptors.FieldDescriptor field = (Descriptors.FieldDescriptor)fields.get(i);
            Descriptors.OneofDescriptor oneofDescriptor = field.getContainingOneof();
            if(oneofDescriptor != null)
            {
                i += oneofDescriptor.getFieldCount() - 1;
                if(!hasOneof(oneofDescriptor))
                    continue;
                field = getOneofFieldDescriptor(oneofDescriptor);
            } else
            {
                if(field.isRepeated())
                {
                    List value = (List)getField(field);
                    if(!value.isEmpty())
                        result.put(field, value);
                    continue;
                }
                if(!hasField(field))
                    continue;
            }
            if(getBytesForString && field.getJavaType() == Descriptors.FieldDescriptor.JavaType.STRING)
                result.put(field, getFieldRaw(field));
            else
                result.put(field, getField(field));
        }

        return result;
    }

    public boolean isInitialized()
    {
        Iterator iterator = getDescriptorForType().getFields().iterator();
label0:
        do
        {
            Descriptors.FieldDescriptor field;
label1:
            do
                if(iterator.hasNext())
                {
                    field = (Descriptors.FieldDescriptor)iterator.next();
                    if(field.isRequired() && !hasField(field))
                        return false;
                    if(field.getJavaType() != Descriptors.FieldDescriptor.JavaType.MESSAGE)
                        continue;
                    if(!field.isRepeated())
                        continue label0;
                    List messageList = (List)getField(field);
                    Iterator iterator1 = messageList.iterator();
                    Message element;
                    do
                    {
                        if(!iterator1.hasNext())
                            continue label1;
                        element = (Message)iterator1.next();
                    } while(element.isInitialized());
                    break;
                } else
                {
                    return true;
                }
            while(true);
            return false;
        } while(!hasField(field) || ((Message)getField(field)).isInitialized());
        return false;
    }

    public Map getAllFields()
    {
        return Collections.unmodifiableMap(getAllFieldsMutable(false));
    }

    Map getAllFieldsRaw()
    {
        return Collections.unmodifiableMap(getAllFieldsMutable(true));
    }

    public boolean hasOneof(Descriptors.OneofDescriptor oneof)
    {
        return internalGetFieldAccessorTable().getOneof(oneof).has(this);
    }

    public Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneof)
    {
        return internalGetFieldAccessorTable().getOneof(oneof).get(this);
    }

    public boolean hasField(Descriptors.FieldDescriptor field)
    {
        return internalGetFieldAccessorTable().getField(field).has(this);
    }

    public Object getField(Descriptors.FieldDescriptor field)
    {
        return internalGetFieldAccessorTable().getField(field).get(this);
    }

    Object getFieldRaw(Descriptors.FieldDescriptor field)
    {
        return internalGetFieldAccessorTable().getField(field).getRaw(this);
    }

    public int getRepeatedFieldCount(Descriptors.FieldDescriptor field)
    {
        return internalGetFieldAccessorTable().getField(field).getRepeatedCount(this);
    }

    public Object getRepeatedField(Descriptors.FieldDescriptor field, int index)
    {
        return internalGetFieldAccessorTable().getField(field).getRepeated(this, index);
    }

    public UnknownFieldSet getUnknownFields()
    {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    protected boolean parseUnknownField(CodedInputStream input, UnknownFieldSet.Builder unknownFields, ExtensionRegistryLite extensionRegistry, int tag)
        throws IOException
    {
        return unknownFields.mergeFieldFrom(tag, input);
    }

    protected static Message parseWithIOException(Parser parser, InputStream input)
        throws IOException
    {
        try
        {
            return (Message)parser.parseFrom(input);
        }
        catch(InvalidProtocolBufferException e)
        {
            throw e.unwrapIOException();
        }
    }

    protected static Message parseWithIOException(Parser parser, InputStream input, ExtensionRegistryLite extensions)
        throws IOException
    {
        try
        {
            return (Message)parser.parseFrom(input, extensions);
        }
        catch(InvalidProtocolBufferException e)
        {
            throw e.unwrapIOException();
        }
    }

    protected static Message parseWithIOException(Parser parser, CodedInputStream input)
        throws IOException
    {
        try
        {
            return (Message)parser.parseFrom(input);
        }
        catch(InvalidProtocolBufferException e)
        {
            throw e.unwrapIOException();
        }
    }

    protected static Message parseWithIOException(Parser parser, CodedInputStream input, ExtensionRegistryLite extensions)
        throws IOException
    {
        try
        {
            return (Message)parser.parseFrom(input, extensions);
        }
        catch(InvalidProtocolBufferException e)
        {
            throw e.unwrapIOException();
        }
    }

    protected static Message parseDelimitedWithIOException(Parser parser, InputStream input)
        throws IOException
    {
        try
        {
            return (Message)parser.parseDelimitedFrom(input);
        }
        catch(InvalidProtocolBufferException e)
        {
            throw e.unwrapIOException();
        }
    }

    protected static Message parseDelimitedWithIOException(Parser parser, InputStream input, ExtensionRegistryLite extensions)
        throws IOException
    {
        try
        {
            return (Message)parser.parseDelimitedFrom(input, extensions);
        }
        catch(InvalidProtocolBufferException e)
        {
            throw e.unwrapIOException();
        }
    }

    public void writeTo(CodedOutputStream output)
        throws IOException
    {
        MessageReflection.writeMessageTo(this, getAllFieldsRaw(), output, false);
    }

    public int getSerializedSize()
    {
        int size = memoizedSize;
        if(size != -1)
        {
            return size;
        } else
        {
            memoizedSize = MessageReflection.getSerializedSize(this, getAllFieldsRaw());
            return memoizedSize;
        }
    }

    protected void makeExtensionsImmutable()
    {
    }

    protected abstract Message.Builder newBuilderForType(BuilderParent builderparent);

    protected Message.Builder newBuilderForType(final AbstractMessage.BuilderParent parent)
    {
        return newBuilderForType(new BuilderParent() {

            public void markDirty()
            {
                parent.markDirty();
            }

            final AbstractMessage.BuilderParent val$parent;
            final GeneratedMessage this$0;

            
            {
                this.this$0 = GeneratedMessage.this;
                parent = builderparent;
                super();
            }
        }
);
    }

    public static GeneratedExtension newMessageScopedGeneratedExtension(Message scope, int descriptorIndex, Class singularType, Message defaultInstance)
    {
        return new GeneratedExtension(new CachedDescriptorRetriever(scope, descriptorIndex) {

            public Descriptors.FieldDescriptor loadDescriptor()
            {
                return (Descriptors.FieldDescriptor)scope.getDescriptorForType().getExtensions().get(descriptorIndex);
            }

            final Message val$scope;
            final int val$descriptorIndex;

            
            {
                scope = message;
                descriptorIndex = i;
                super();
            }
        }
, singularType, defaultInstance, Extension.ExtensionType.IMMUTABLE);
    }

    public static GeneratedExtension newFileScopedGeneratedExtension(Class singularType, Message defaultInstance)
    {
        return new GeneratedExtension(null, singularType, defaultInstance, Extension.ExtensionType.IMMUTABLE);
    }

    public static GeneratedExtension newMessageScopedGeneratedExtension(Message scope, String name, Class singularType, Message defaultInstance)
    {
        return new GeneratedExtension(new CachedDescriptorRetriever(scope, name) {

            protected Descriptors.FieldDescriptor loadDescriptor()
            {
                return scope.getDescriptorForType().findFieldByName(name);
            }

            final Message val$scope;
            final String val$name;

            
            {
                scope = message;
                name = s;
                super();
            }
        }
, singularType, defaultInstance, Extension.ExtensionType.MUTABLE);
    }

    public static GeneratedExtension newFileScopedGeneratedExtension(Class singularType, Message defaultInstance, String descriptorOuterClass, String extensionName)
    {
        return new GeneratedExtension(new CachedDescriptorRetriever(singularType, descriptorOuterClass, extensionName) {

            protected Descriptors.FieldDescriptor loadDescriptor()
            {
                try
                {
                    Class clazz = singularType.getClassLoader().loadClass(descriptorOuterClass);
                    Descriptors.FileDescriptor file = (Descriptors.FileDescriptor)clazz.getField("descriptor").get(null);
                    return file.findExtensionByName(extensionName);
                }
                catch(Exception e)
                {
                    throw new RuntimeException((new StringBuilder()).append("Cannot load descriptors: ").append(descriptorOuterClass).append(" is not a valid descriptor class name").toString(), e);
                }
            }

            final Class val$singularType;
            final String val$descriptorOuterClass;
            final String val$extensionName;

            
            {
                singularType = class1;
                descriptorOuterClass = s;
                extensionName = s1;
                super();
            }
        }
, singularType, defaultInstance, Extension.ExtensionType.MUTABLE);
    }

    private static transient Method getMethodOrDie(Class clazz, String name, Class params[])
    {
        try
        {
            return clazz.getMethod(name, params);
        }
        catch(NoSuchMethodException e)
        {
            throw new RuntimeException((new StringBuilder()).append("Generated message class \"").append(clazz.getName()).append("\" missing method \"").append(name).append("\".").toString(), e);
        }
    }

    private static transient Object invokeOrDie(Method method, Object object, Object params[])
    {
        try
        {
            return method.invoke(object, params);
        }
        catch(IllegalAccessException e)
        {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        }
        catch(InvocationTargetException e)
        {
            Throwable cause = e.getCause();
            if(cause instanceof RuntimeException)
                throw (RuntimeException)cause;
            if(cause instanceof Error)
                throw (Error)cause;
            else
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected MapField internalGetMapField(int fieldNumber)
    {
        throw new RuntimeException((new StringBuilder()).append("No map fields found in ").append(getClass().getName()).toString());
    }

    protected Object writeReplace()
        throws ObjectStreamException
    {
        return new GeneratedMessageLite.SerializedForm(this);
    }

    private static Extension checkNotLite(ExtensionLite extension)
    {
        if(extension.isLite())
            throw new IllegalArgumentException("Expected non-lite extension.");
        else
            return (Extension)extension;
    }

    protected static int computeStringSize(int fieldNumber, Object value)
    {
        if(value instanceof String)
            return CodedOutputStream.computeStringSize(fieldNumber, (String)value);
        else
            return CodedOutputStream.computeBytesSize(fieldNumber, (ByteString)value);
    }

    protected static int computeStringSizeNoTag(Object value)
    {
        if(value instanceof String)
            return CodedOutputStream.computeStringSizeNoTag((String)value);
        else
            return CodedOutputStream.computeBytesSizeNoTag((ByteString)value);
    }

    protected static void writeString(CodedOutputStream output, int fieldNumber, Object value)
        throws IOException
    {
        if(value instanceof String)
            output.writeString(fieldNumber, (String)value);
        else
            output.writeBytes(fieldNumber, (ByteString)value);
    }

    protected static void writeStringNoTag(CodedOutputStream output, Object value)
        throws IOException
    {
        if(value instanceof String)
            output.writeStringNoTag((String)value);
        else
            output.writeBytesNoTag((ByteString)value);
    }

    private static final long serialVersionUID = 1L;
    protected static boolean alwaysUseFieldBuilders = false;
    protected UnknownFieldSet unknownFields;





}
