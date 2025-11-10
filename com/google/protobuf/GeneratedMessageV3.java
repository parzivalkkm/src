// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GeneratedMessageV3.java

package com.google.protobuf;

import java.io.*;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.*;

// Referenced classes of package com.google.protobuf:
//            AbstractMessage, InvalidProtocolBufferException, Message, IntArrayList, 
//            AbstractProtobufList, LongArrayList, FloatArrayList, DoubleArrayList, 
//            BooleanArrayList, Extension, ByteString, CodedInputStream, 
//            ExtensionRegistryLite, Schema, CodedOutputStream, MapField, 
//            MapEntry, UnknownFieldSet, Protobuf, CodedInputStreamReader, 
//            Descriptors, Parser, UnsafeUtil, MessageReflection, 
//            GeneratedMessageLite, ExtensionLite, Internal, MessageLite, 
//            AbstractMessageLite, FieldSet, DynamicMessage, GeneratedMessage, 
//            MessageOrBuilder, LazyField, WireFormat

public abstract class GeneratedMessageV3 extends AbstractMessage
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
                    return ((Message.Builder)GeneratedMessageV3.invokeOrDie(newBuilderMethod, null, new Object[0])).mergeFrom((Message)value).build();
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
                return (Message.Builder)GeneratedMessageV3.invokeOrDie(newBuilderMethod, null, new Object[0]);
            }

            public Message.Builder getRepeatedBuilder(Builder builder, int index)
            {
                return (Message.Builder)GeneratedMessageV3.invokeOrDie(getBuilderMethodBuilder, builder, new Object[] {
                    Integer.valueOf(index)
                });
            }

            private final Method newBuilderMethod;
            private final Method getBuilderMethodBuilder;

            RepeatedMessageFieldAccessor(Descriptors.FieldDescriptor descriptor, String camelCaseName, Class messageClass, Class builderClass)
            {
                super(descriptor, camelCaseName, messageClass, builderClass);
                newBuilderMethod = GeneratedMessageV3.getMethodOrDie(type, "newBuilder", new Class[0]);
                getBuilderMethodBuilder = GeneratedMessageV3.getMethodOrDie(builderClass, (new StringBuilder()).append("get").append(camelCaseName).append("Builder").toString(), new Class[] {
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
                    return ((Message.Builder)GeneratedMessageV3.invokeOrDie(newBuilderMethod, null, new Object[0])).mergeFrom((Message)value).buildPartial();
            }

            public void set(Builder builder, Object value)
            {
                super.set(builder, coerceType(value));
            }

            public Message.Builder newBuilder()
            {
                return (Message.Builder)GeneratedMessageV3.invokeOrDie(newBuilderMethod, null, new Object[0]);
            }

            public Message.Builder getBuilder(Builder builder)
            {
                return (Message.Builder)GeneratedMessageV3.invokeOrDie(getBuilderMethodBuilder, builder, new Object[0]);
            }

            private final Method newBuilderMethod;
            private final Method getBuilderMethodBuilder;

            SingularMessageFieldAccessor(Descriptors.FieldDescriptor descriptor, String camelCaseName, Class messageClass, Class builderClass, String containingOneofCamelCaseName)
            {
                super(descriptor, camelCaseName, messageClass, builderClass, containingOneofCamelCaseName);
                newBuilderMethod = GeneratedMessageV3.getMethodOrDie(type, "newBuilder", new Class[0]);
                getBuilderMethodBuilder = GeneratedMessageV3.getMethodOrDie(builderClass, (new StringBuilder()).append("get").append(camelCaseName).append("Builder").toString(), new Class[0]);
            }
        }

        private static final class SingularStringFieldAccessor extends SingularFieldAccessor
        {

            public Object getRaw(GeneratedMessageV3 message)
            {
                return GeneratedMessageV3.invokeOrDie(getBytesMethod, message, new Object[0]);
            }

            public Object getRaw(Builder builder)
            {
                return GeneratedMessageV3.invokeOrDie(getBytesMethodBuilder, builder, new Object[0]);
            }

            public void set(Builder builder, Object value)
            {
                Object obj;
                if(value instanceof ByteString)
                    obj = GeneratedMessageV3.invokeOrDie(setBytesMethodBuilder, builder, new Object[] {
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
                getBytesMethod = GeneratedMessageV3.getMethodOrDie(messageClass, (new StringBuilder()).append("get").append(camelCaseName).append("Bytes").toString(), new Class[0]);
                getBytesMethodBuilder = GeneratedMessageV3.getMethodOrDie(builderClass, (new StringBuilder()).append("get").append(camelCaseName).append("Bytes").toString(), new Class[0]);
                setBytesMethodBuilder = GeneratedMessageV3.getMethodOrDie(builderClass, (new StringBuilder()).append("set").append(camelCaseName).append("Bytes").toString(), new Class[] {
                    com/google/protobuf/ByteString
                });
            }
        }

        private static final class RepeatedEnumFieldAccessor extends RepeatedFieldAccessor
        {

            public Object get(GeneratedMessageV3 message)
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

            public Object getRepeated(GeneratedMessageV3 message, int index)
            {
                if(supportUnknownEnumValue)
                {
                    int value = ((Integer)GeneratedMessageV3.invokeOrDie(getRepeatedValueMethod, message, new Object[] {
                        Integer.valueOf(index)
                    })).intValue();
                    return enumDescriptor.findValueByNumberCreatingIfUnknown(value);
                } else
                {
                    return GeneratedMessageV3.invokeOrDie(getValueDescriptorMethod, getRepeated(message, index), new Object[0]);
                }
            }

            public Object getRepeated(Builder builder, int index)
            {
                if(supportUnknownEnumValue)
                {
                    int value = ((Integer)GeneratedMessageV3.invokeOrDie(getRepeatedValueMethodBuilder, builder, new Object[] {
                        Integer.valueOf(index)
                    })).intValue();
                    return enumDescriptor.findValueByNumberCreatingIfUnknown(value);
                } else
                {
                    return GeneratedMessageV3.invokeOrDie(getValueDescriptorMethod, getRepeated(builder, index), new Object[0]);
                }
            }

            public void setRepeated(Builder builder, int index, Object value)
            {
                if(supportUnknownEnumValue)
                {
                    Object unused = GeneratedMessageV3.invokeOrDie(setRepeatedValueMethod, builder, new Object[] {
                        Integer.valueOf(index), Integer.valueOf(((Descriptors.EnumValueDescriptor)value).getNumber())
                    });
                    return;
                } else
                {
                    super.setRepeated(builder, index, GeneratedMessageV3.invokeOrDie(valueOfMethod, null, new Object[] {
                        value
                    }));
                    return;
                }
            }

            public void addRepeated(Builder builder, Object value)
            {
                if(supportUnknownEnumValue)
                {
                    Object unused = GeneratedMessageV3.invokeOrDie(addRepeatedValueMethod, builder, new Object[] {
                        Integer.valueOf(((Descriptors.EnumValueDescriptor)value).getNumber())
                    });
                    return;
                } else
                {
                    super.addRepeated(builder, GeneratedMessageV3.invokeOrDie(valueOfMethod, null, new Object[] {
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
                valueOfMethod = GeneratedMessageV3.getMethodOrDie(type, "valueOf", new Class[] {
                    com/google/protobuf/Descriptors$EnumValueDescriptor
                });
                getValueDescriptorMethod = GeneratedMessageV3.getMethodOrDie(type, "getValueDescriptor", new Class[0]);
                supportUnknownEnumValue = descriptor.getFile().supportsUnknownEnumValue();
                if(supportUnknownEnumValue)
                {
                    getRepeatedValueMethod = GeneratedMessageV3.getMethodOrDie(messageClass, (new StringBuilder()).append("get").append(camelCaseName).append("Value").toString(), new Class[] {
                        Integer.TYPE
                    });
                    getRepeatedValueMethodBuilder = GeneratedMessageV3.getMethodOrDie(builderClass, (new StringBuilder()).append("get").append(camelCaseName).append("Value").toString(), new Class[] {
                        Integer.TYPE
                    });
                    setRepeatedValueMethod = GeneratedMessageV3.getMethodOrDie(builderClass, (new StringBuilder()).append("set").append(camelCaseName).append("Value").toString(), new Class[] {
                        Integer.TYPE, Integer.TYPE
                    });
                    addRepeatedValueMethod = GeneratedMessageV3.getMethodOrDie(builderClass, (new StringBuilder()).append("add").append(camelCaseName).append("Value").toString(), new Class[] {
                        Integer.TYPE
                    });
                }
            }
        }

        private static final class SingularEnumFieldAccessor extends SingularFieldAccessor
        {

            public Object get(GeneratedMessageV3 message)
            {
                if(supportUnknownEnumValue)
                {
                    int value = ((Integer)GeneratedMessageV3.invokeOrDie(getValueMethod, message, new Object[0])).intValue();
                    return enumDescriptor.findValueByNumberCreatingIfUnknown(value);
                } else
                {
                    return GeneratedMessageV3.invokeOrDie(getValueDescriptorMethod, get(message), new Object[0]);
                }
            }

            public Object get(Builder builder)
            {
                if(supportUnknownEnumValue)
                {
                    int value = ((Integer)GeneratedMessageV3.invokeOrDie(getValueMethodBuilder, builder, new Object[0])).intValue();
                    return enumDescriptor.findValueByNumberCreatingIfUnknown(value);
                } else
                {
                    return GeneratedMessageV3.invokeOrDie(getValueDescriptorMethod, get(builder), new Object[0]);
                }
            }

            public void set(Builder builder, Object value)
            {
                if(supportUnknownEnumValue)
                {
                    Object unused = GeneratedMessageV3.invokeOrDie(setValueMethod, builder, new Object[] {
                        Integer.valueOf(((Descriptors.EnumValueDescriptor)value).getNumber())
                    });
                    return;
                } else
                {
                    super.set(builder, GeneratedMessageV3.invokeOrDie(valueOfMethod, null, new Object[] {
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
                valueOfMethod = GeneratedMessageV3.getMethodOrDie(type, "valueOf", new Class[] {
                    com/google/protobuf/Descriptors$EnumValueDescriptor
                });
                getValueDescriptorMethod = GeneratedMessageV3.getMethodOrDie(type, "getValueDescriptor", new Class[0]);
                supportUnknownEnumValue = descriptor.getFile().supportsUnknownEnumValue();
                if(supportUnknownEnumValue)
                {
                    getValueMethod = GeneratedMessageV3.getMethodOrDie(messageClass, (new StringBuilder()).append("get").append(camelCaseName).append("Value").toString(), new Class[0]);
                    getValueMethodBuilder = GeneratedMessageV3.getMethodOrDie(builderClass, (new StringBuilder()).append("get").append(camelCaseName).append("Value").toString(), new Class[0]);
                    setValueMethod = GeneratedMessageV3.getMethodOrDie(builderClass, (new StringBuilder()).append("set").append(camelCaseName).append("Value").toString(), new Class[] {
                        Integer.TYPE
                    });
                }
            }
        }

        private static class MapFieldAccessor
            implements FieldAccessor
        {

            private MapField getMapField(GeneratedMessageV3 message)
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

            private Message coerceType(Message value)
            {
                if(value == null)
                    return null;
                if(mapEntryMessageDefaultInstance.getClass().isInstance(value))
                    return value;
                else
                    return mapEntryMessageDefaultInstance.toBuilder().mergeFrom(value).build();
            }

            public Object get(GeneratedMessageV3 message)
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

            public Object getRaw(GeneratedMessageV3 message)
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

            public Object getRepeated(GeneratedMessageV3 message, int index)
            {
                return getMapField(message).getList().get(index);
            }

            public Object getRepeated(Builder builder, int index)
            {
                return getMapField(builder).getList().get(index);
            }

            public Object getRepeatedRaw(GeneratedMessageV3 message, int index)
            {
                return getRepeated(message, index);
            }

            public Object getRepeatedRaw(Builder builder, int index)
            {
                return getRepeated(builder, index);
            }

            public void setRepeated(Builder builder, int index, Object value)
            {
                getMutableMapField(builder).getMutableList().set(index, coerceType((Message)value));
            }

            public void addRepeated(Builder builder, Object value)
            {
                getMutableMapField(builder).getMutableList().add(coerceType((Message)value));
            }

            public boolean has(GeneratedMessageV3 message)
            {
                throw new UnsupportedOperationException("hasField() is not supported for repeated fields.");
            }

            public boolean has(Builder builder)
            {
                throw new UnsupportedOperationException("hasField() is not supported for repeated fields.");
            }

            public int getRepeatedCount(GeneratedMessageV3 message)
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
                throw new UnsupportedOperationException("Map fields cannot be repeated");
            }

            private final Descriptors.FieldDescriptor field;
            private final Message mapEntryMessageDefaultInstance;

            MapFieldAccessor(Descriptors.FieldDescriptor descriptor, String camelCaseName, Class messageClass, Class builderClass)
            {
                field = descriptor;
                Method getDefaultInstanceMethod = GeneratedMessageV3.getMethodOrDie(messageClass, "getDefaultInstance", new Class[0]);
                MapField defaultMapField = getMapField((GeneratedMessageV3)GeneratedMessageV3.invokeOrDie(getDefaultInstanceMethod, null, new Object[0]));
                mapEntryMessageDefaultInstance = defaultMapField.getMapEntryMessageDefaultInstance();
            }
        }

        private static class RepeatedFieldAccessor
            implements FieldAccessor
        {
            private static final class ReflectionInvoker
                implements MethodInvoker
            {

                public Object get(GeneratedMessageV3 message)
                {
                    return GeneratedMessageV3.invokeOrDie(getMethod, message, new Object[0]);
                }

                public Object get(Builder builder)
                {
                    return GeneratedMessageV3.invokeOrDie(getMethodBuilder, builder, new Object[0]);
                }

                public Object getRepeated(GeneratedMessageV3 message, int index)
                {
                    return GeneratedMessageV3.invokeOrDie(getRepeatedMethod, message, new Object[] {
                        Integer.valueOf(index)
                    });
                }

                public Object getRepeated(Builder builder, int index)
                {
                    return GeneratedMessageV3.invokeOrDie(getRepeatedMethodBuilder, builder, new Object[] {
                        Integer.valueOf(index)
                    });
                }

                public void setRepeated(Builder builder, int index, Object value)
                {
                    Object unused = GeneratedMessageV3.invokeOrDie(setRepeatedMethod, builder, new Object[] {
                        Integer.valueOf(index), value
                    });
                }

                public void addRepeated(Builder builder, Object value)
                {
                    Object unused = GeneratedMessageV3.invokeOrDie(addRepeatedMethod, builder, new Object[] {
                        value
                    });
                }

                public int getRepeatedCount(GeneratedMessageV3 message)
                {
                    return ((Integer)GeneratedMessageV3.invokeOrDie(getCountMethod, message, new Object[0])).intValue();
                }

                public int getRepeatedCount(Builder builder)
                {
                    return ((Integer)GeneratedMessageV3.invokeOrDie(getCountMethodBuilder, builder, new Object[0])).intValue();
                }

                public void clear(Builder builder)
                {
                    Object unused = GeneratedMessageV3.invokeOrDie(clearMethod, builder, new Object[0]);
                }

                protected final Method getMethod;
                protected final Method getMethodBuilder;
                protected final Method getRepeatedMethod;
                protected final Method getRepeatedMethodBuilder;
                protected final Method setRepeatedMethod;
                protected final Method addRepeatedMethod;
                protected final Method getCountMethod;
                protected final Method getCountMethodBuilder;
                protected final Method clearMethod;

                ReflectionInvoker(Descriptors.FieldDescriptor descriptor, String camelCaseName, Class messageClass, Class builderClass)
                {
                    getMethod = GeneratedMessageV3.getMethodOrDie(messageClass, (new StringBuilder()).append("get").append(camelCaseName).append("List").toString(), new Class[0]);
                    getMethodBuilder = GeneratedMessageV3.getMethodOrDie(builderClass, (new StringBuilder()).append("get").append(camelCaseName).append("List").toString(), new Class[0]);
                    getRepeatedMethod = GeneratedMessageV3.getMethodOrDie(messageClass, (new StringBuilder()).append("get").append(camelCaseName).toString(), new Class[] {
                        Integer.TYPE
                    });
                    getRepeatedMethodBuilder = GeneratedMessageV3.getMethodOrDie(builderClass, (new StringBuilder()).append("get").append(camelCaseName).toString(), new Class[] {
                        Integer.TYPE
                    });
                    Class type = getRepeatedMethod.getReturnType();
                    setRepeatedMethod = GeneratedMessageV3.getMethodOrDie(builderClass, (new StringBuilder()).append("set").append(camelCaseName).toString(), new Class[] {
                        Integer.TYPE, type
                    });
                    addRepeatedMethod = GeneratedMessageV3.getMethodOrDie(builderClass, (new StringBuilder()).append("add").append(camelCaseName).toString(), new Class[] {
                        type
                    });
                    getCountMethod = GeneratedMessageV3.getMethodOrDie(messageClass, (new StringBuilder()).append("get").append(camelCaseName).append("Count").toString(), new Class[0]);
                    getCountMethodBuilder = GeneratedMessageV3.getMethodOrDie(builderClass, (new StringBuilder()).append("get").append(camelCaseName).append("Count").toString(), new Class[0]);
                    clearMethod = GeneratedMessageV3.getMethodOrDie(builderClass, (new StringBuilder()).append("clear").append(camelCaseName).toString(), new Class[0]);
                }
            }

            static interface MethodInvoker
            {

                public abstract Object get(GeneratedMessageV3 generatedmessagev3);

                public abstract Object get(Builder builder);

                public abstract Object getRepeated(GeneratedMessageV3 generatedmessagev3, int i);

                public abstract Object getRepeated(Builder builder, int i);

                public abstract void setRepeated(Builder builder, int i, Object obj);

                public abstract void addRepeated(Builder builder, Object obj);

                public abstract int getRepeatedCount(GeneratedMessageV3 generatedmessagev3);

                public abstract int getRepeatedCount(Builder builder);

                public abstract void clear(Builder builder);
            }


            static MethodInvoker getMethodInvoker(ReflectionInvoker accessor)
            {
                return accessor;
            }

            public Object get(GeneratedMessageV3 message)
            {
                return invoker.get(message);
            }

            public Object get(Builder builder)
            {
                return invoker.get(builder);
            }

            public Object getRaw(GeneratedMessageV3 message)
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

            public Object getRepeated(GeneratedMessageV3 message, int index)
            {
                return invoker.getRepeated(message, index);
            }

            public Object getRepeated(Builder builder, int index)
            {
                return invoker.getRepeated(builder, index);
            }

            public Object getRepeatedRaw(GeneratedMessageV3 message, int index)
            {
                return getRepeated(message, index);
            }

            public Object getRepeatedRaw(Builder builder, int index)
            {
                return getRepeated(builder, index);
            }

            public void setRepeated(Builder builder, int index, Object value)
            {
                invoker.setRepeated(builder, index, value);
            }

            public void addRepeated(Builder builder, Object value)
            {
                invoker.addRepeated(builder, value);
            }

            public boolean has(GeneratedMessageV3 message)
            {
                throw new UnsupportedOperationException("hasField() called on a repeated field.");
            }

            public boolean has(Builder builder)
            {
                throw new UnsupportedOperationException("hasField() called on a repeated field.");
            }

            public int getRepeatedCount(GeneratedMessageV3 message)
            {
                return invoker.getRepeatedCount(message);
            }

            public int getRepeatedCount(Builder builder)
            {
                return invoker.getRepeatedCount(builder);
            }

            public void clear(Builder builder)
            {
                invoker.clear(builder);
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
            protected final MethodInvoker invoker;

            RepeatedFieldAccessor(Descriptors.FieldDescriptor descriptor, String camelCaseName, Class messageClass, Class builderClass)
            {
                ReflectionInvoker reflectionInvoker = new ReflectionInvoker(descriptor, camelCaseName, messageClass, builderClass);
                type = reflectionInvoker.getRepeatedMethod.getReturnType();
                invoker = getMethodInvoker(reflectionInvoker);
            }
        }

        private static class SingularFieldAccessor
            implements FieldAccessor
        {
            private static final class ReflectionInvoker
                implements MethodInvoker
            {

                public Object get(GeneratedMessageV3 message)
                {
                    return GeneratedMessageV3.invokeOrDie(getMethod, message, new Object[0]);
                }

                public Object get(Builder builder)
                {
                    return GeneratedMessageV3.invokeOrDie(getMethodBuilder, builder, new Object[0]);
                }

                public int getOneofFieldNumber(GeneratedMessageV3 message)
                {
                    return ((Internal.EnumLite)GeneratedMessageV3.invokeOrDie(caseMethod, message, new Object[0])).getNumber();
                }

                public int getOneofFieldNumber(Builder builder)
                {
                    return ((Internal.EnumLite)GeneratedMessageV3.invokeOrDie(caseMethodBuilder, builder, new Object[0])).getNumber();
                }

                public void set(Builder builder, Object value)
                {
                    Object unused = GeneratedMessageV3.invokeOrDie(setMethod, builder, new Object[] {
                        value
                    });
                }

                public boolean has(GeneratedMessageV3 message)
                {
                    return ((Boolean)GeneratedMessageV3.invokeOrDie(hasMethod, message, new Object[0])).booleanValue();
                }

                public boolean has(Builder builder)
                {
                    return ((Boolean)GeneratedMessageV3.invokeOrDie(hasMethodBuilder, builder, new Object[0])).booleanValue();
                }

                public void clear(Builder builder)
                {
                    Object unused = GeneratedMessageV3.invokeOrDie(clearMethod, builder, new Object[0]);
                }

                protected final Method getMethod;
                protected final Method getMethodBuilder;
                protected final Method setMethod;
                protected final Method hasMethod;
                protected final Method hasMethodBuilder;
                protected final Method clearMethod;
                protected final Method caseMethod;
                protected final Method caseMethodBuilder;

                ReflectionInvoker(Descriptors.FieldDescriptor descriptor, String camelCaseName, Class messageClass, Class builderClass, String containingOneofCamelCaseName, boolean isOneofField, boolean hasHasMethod)
                {
                    getMethod = GeneratedMessageV3.getMethodOrDie(messageClass, (new StringBuilder()).append("get").append(camelCaseName).toString(), new Class[0]);
                    getMethodBuilder = GeneratedMessageV3.getMethodOrDie(builderClass, (new StringBuilder()).append("get").append(camelCaseName).toString(), new Class[0]);
                    Class type = getMethod.getReturnType();
                    setMethod = GeneratedMessageV3.getMethodOrDie(builderClass, (new StringBuilder()).append("set").append(camelCaseName).toString(), new Class[] {
                        type
                    });
                    hasMethod = hasHasMethod ? GeneratedMessageV3.getMethodOrDie(messageClass, (new StringBuilder()).append("has").append(camelCaseName).toString(), new Class[0]) : null;
                    hasMethodBuilder = hasHasMethod ? GeneratedMessageV3.getMethodOrDie(builderClass, (new StringBuilder()).append("has").append(camelCaseName).toString(), new Class[0]) : null;
                    clearMethod = GeneratedMessageV3.getMethodOrDie(builderClass, (new StringBuilder()).append("clear").append(camelCaseName).toString(), new Class[0]);
                    caseMethod = isOneofField ? GeneratedMessageV3.getMethodOrDie(messageClass, (new StringBuilder()).append("get").append(containingOneofCamelCaseName).append("Case").toString(), new Class[0]) : null;
                    caseMethodBuilder = isOneofField ? GeneratedMessageV3.getMethodOrDie(builderClass, (new StringBuilder()).append("get").append(containingOneofCamelCaseName).append("Case").toString(), new Class[0]) : null;
                }
            }

            private static interface MethodInvoker
            {

                public abstract Object get(GeneratedMessageV3 generatedmessagev3);

                public abstract Object get(Builder builder);

                public abstract int getOneofFieldNumber(GeneratedMessageV3 generatedmessagev3);

                public abstract int getOneofFieldNumber(Builder builder);

                public abstract void set(Builder builder, Object obj);

                public abstract boolean has(GeneratedMessageV3 generatedmessagev3);

                public abstract boolean has(Builder builder);

                public abstract void clear(Builder builder);
            }


            static MethodInvoker getMethodInvoker(ReflectionInvoker accessor)
            {
                return accessor;
            }

            public Object get(GeneratedMessageV3 message)
            {
                return invoker.get(message);
            }

            public Object get(Builder builder)
            {
                return invoker.get(builder);
            }

            public Object getRaw(GeneratedMessageV3 message)
            {
                return get(message);
            }

            public Object getRaw(Builder builder)
            {
                return get(builder);
            }

            public void set(Builder builder, Object value)
            {
                invoker.set(builder, value);
            }

            public Object getRepeated(GeneratedMessageV3 message, int index)
            {
                throw new UnsupportedOperationException("getRepeatedField() called on a singular field.");
            }

            public Object getRepeatedRaw(GeneratedMessageV3 message, int index)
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

            public boolean has(GeneratedMessageV3 message)
            {
                if(!hasHasMethod)
                {
                    if(isOneofField)
                        return invoker.getOneofFieldNumber(message) == field.getNumber();
                    else
                        return !get(message).equals(field.getDefaultValue());
                } else
                {
                    return invoker.has(message);
                }
            }

            public boolean has(Builder builder)
            {
                if(!hasHasMethod)
                {
                    if(isOneofField)
                        return invoker.getOneofFieldNumber(builder) == field.getNumber();
                    else
                        return !get(builder).equals(field.getDefaultValue());
                } else
                {
                    return invoker.has(builder);
                }
            }

            public int getRepeatedCount(GeneratedMessageV3 message)
            {
                throw new UnsupportedOperationException("getRepeatedFieldSize() called on a singular field.");
            }

            public int getRepeatedCount(Builder builder)
            {
                throw new UnsupportedOperationException("getRepeatedFieldSize() called on a singular field.");
            }

            public void clear(Builder builder)
            {
                invoker.clear(builder);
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
            protected final Descriptors.FieldDescriptor field;
            protected final boolean isOneofField;
            protected final boolean hasHasMethod;
            protected final MethodInvoker invoker;

            SingularFieldAccessor(Descriptors.FieldDescriptor descriptor, String camelCaseName, Class messageClass, Class builderClass, String containingOneofCamelCaseName)
            {
                isOneofField = descriptor.getContainingOneof() != null && !descriptor.getContainingOneof().isSynthetic();
                hasHasMethod = descriptor.getFile().getSyntax() == Descriptors.FileDescriptor.Syntax.PROTO2 || descriptor.hasOptionalKeyword() || !isOneofField && descriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE;
                ReflectionInvoker reflectionInvoker = new ReflectionInvoker(descriptor, camelCaseName, messageClass, builderClass, containingOneofCamelCaseName, isOneofField, hasHasMethod);
                field = descriptor;
                type = reflectionInvoker.getMethod.getReturnType();
                invoker = getMethodInvoker(reflectionInvoker);
            }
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
                        if(field.isMapField())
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
                oneofs[i] = new OneofAccessor(descriptor, i, camelCaseNames[i + fieldsSize], messageClass, builderClass);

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

    static interface ExtensionDescriptorRetriever
    {

        public abstract Descriptors.FieldDescriptor getDescriptor();
    }

    public static abstract class ExtendableBuilder extends Builder
        implements ExtendableMessageOrBuilder
    {

        void internalSetExtensionSet(FieldSet extensions)
        {
            this.extensions = FieldSet.Builder.fromFieldSet(extensions);
        }

        public ExtendableBuilder clear()
        {
            extensions = null;
            return (ExtendableBuilder)super.clear();
        }

        private void ensureExtensionsIsMutable()
        {
            if(extensions == null)
                extensions = FieldSet.newBuilder();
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
            Extension extension = GeneratedMessageV3.checkNotLite(extensionLite);
            verifyExtensionContainingType(extension);
            return extensions != null ? extensions.hasField(extension.getDescriptor()) : false;
        }

        public final int getExtensionCount(ExtensionLite extensionLite)
        {
            Extension extension = GeneratedMessageV3.checkNotLite(extensionLite);
            verifyExtensionContainingType(extension);
            Descriptors.FieldDescriptor descriptor = extension.getDescriptor();
            return extensions != null ? extensions.getRepeatedFieldCount(descriptor) : 0;
        }

        public final Object getExtension(ExtensionLite extensionLite)
        {
            Extension extension = GeneratedMessageV3.checkNotLite(extensionLite);
            verifyExtensionContainingType(extension);
            Descriptors.FieldDescriptor descriptor = extension.getDescriptor();
            Object value = extensions != null ? extensions.getField(descriptor) : null;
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
            Extension extension = GeneratedMessageV3.checkNotLite(extensionLite);
            verifyExtensionContainingType(extension);
            Descriptors.FieldDescriptor descriptor = extension.getDescriptor();
            if(extensions == null)
                throw new IndexOutOfBoundsException();
            else
                return extension.singularFromReflectionType(extensions.getRepeatedField(descriptor, index));
        }

        public final ExtendableBuilder setExtension(ExtensionLite extensionLite, Object value)
        {
            Extension extension = GeneratedMessageV3.checkNotLite(extensionLite);
            verifyExtensionContainingType(extension);
            ensureExtensionsIsMutable();
            Descriptors.FieldDescriptor descriptor = extension.getDescriptor();
            extensions.setField(descriptor, extension.toReflectionType(value));
            onChanged();
            return this;
        }

        public final ExtendableBuilder setExtension(ExtensionLite extensionLite, int index, Object value)
        {
            Extension extension = GeneratedMessageV3.checkNotLite(extensionLite);
            verifyExtensionContainingType(extension);
            ensureExtensionsIsMutable();
            Descriptors.FieldDescriptor descriptor = extension.getDescriptor();
            extensions.setRepeatedField(descriptor, index, extension.singularToReflectionType(value));
            onChanged();
            return this;
        }

        public final ExtendableBuilder addExtension(ExtensionLite extensionLite, Object value)
        {
            Extension extension = GeneratedMessageV3.checkNotLite(extensionLite);
            verifyExtensionContainingType(extension);
            ensureExtensionsIsMutable();
            Descriptors.FieldDescriptor descriptor = extension.getDescriptor();
            extensions.addRepeatedField(descriptor, extension.singularToReflectionType(value));
            onChanged();
            return this;
        }

        public final ExtendableBuilder clearExtension(ExtensionLite extensionLite)
        {
            Extension extension = GeneratedMessageV3.checkNotLite(extensionLite);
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

        public final boolean hasExtension(GeneratedMessage.GeneratedExtension extension)
        {
            return hasExtension(((ExtensionLite) (extension)));
        }

        public final int getExtensionCount(Extension extension)
        {
            return getExtensionCount(((ExtensionLite) (extension)));
        }

        public final int getExtensionCount(GeneratedMessage.GeneratedExtension extension)
        {
            return getExtensionCount(((ExtensionLite) (extension)));
        }

        public final Object getExtension(Extension extension)
        {
            return getExtension(((ExtensionLite) (extension)));
        }

        public final Object getExtension(GeneratedMessage.GeneratedExtension extension)
        {
            return getExtension(((ExtensionLite) (extension)));
        }

        public final Object getExtension(Extension extension, int index)
        {
            return getExtension(((ExtensionLite) (extension)), index);
        }

        public final Object getExtension(GeneratedMessage.GeneratedExtension extension, int index)
        {
            return getExtension(((ExtensionLite) (extension)), index);
        }

        public final ExtendableBuilder setExtension(Extension extension, Object value)
        {
            return setExtension(((ExtensionLite) (extension)), value);
        }

        public ExtendableBuilder setExtension(GeneratedMessage.GeneratedExtension extension, Object value)
        {
            return setExtension(((ExtensionLite) (extension)), value);
        }

        public final ExtendableBuilder setExtension(Extension extension, int index, Object value)
        {
            return setExtension(((ExtensionLite) (extension)), index, value);
        }

        public ExtendableBuilder setExtension(GeneratedMessage.GeneratedExtension extension, int index, Object value)
        {
            return setExtension(((ExtensionLite) (extension)), index, value);
        }

        public final ExtendableBuilder addExtension(Extension extension, Object value)
        {
            return addExtension(((ExtensionLite) (extension)), value);
        }

        public ExtendableBuilder addExtension(GeneratedMessage.GeneratedExtension extension, Object value)
        {
            return addExtension(((ExtensionLite) (extension)), value);
        }

        public final ExtendableBuilder clearExtension(Extension extension)
        {
            return clearExtension(((ExtensionLite) (extension)));
        }

        public ExtendableBuilder clearExtension(GeneratedMessage.GeneratedExtension extension)
        {
            return clearExtension(((ExtensionLite) (extension)));
        }

        protected boolean extensionsAreInitialized()
        {
            return extensions != null ? extensions.isInitialized() : true;
        }

        private FieldSet buildExtensions()
        {
            return extensions != null ? extensions.buildPartial() : FieldSet.emptySet();
        }

        public boolean isInitialized()
        {
            return super.isInitialized() && extensionsAreInitialized();
        }

        public Map getAllFields()
        {
            Map result = ((Builder)this).getAllFieldsMutable();
            if(extensions != null)
                result.putAll(extensions.getAllFields());
            return Collections.unmodifiableMap(result);
        }

        public Object getField(Descriptors.FieldDescriptor field)
        {
            if(field.isExtension())
            {
                verifyContainingType(field);
                Object value = extensions != null ? extensions.getField(field) : null;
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

        public Message.Builder getFieldBuilder(Descriptors.FieldDescriptor field)
        {
            if(field.isExtension())
            {
                verifyContainingType(field);
                if(field.getJavaType() != Descriptors.FieldDescriptor.JavaType.MESSAGE)
                    throw new UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
                ensureExtensionsIsMutable();
                Object value = extensions.getFieldAllowBuilders(field);
                if(value == null)
                {
                    Message.Builder builder = DynamicMessage.newBuilder(field.getMessageType());
                    extensions.setField(field, builder);
                    onChanged();
                    return builder;
                }
                if(value instanceof Message.Builder)
                    return (Message.Builder)value;
                if(value instanceof Message)
                {
                    Message.Builder builder = ((Message)value).toBuilder();
                    extensions.setField(field, builder);
                    onChanged();
                    return builder;
                } else
                {
                    throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
                }
            } else
            {
                return super.getFieldBuilder(field);
            }
        }

        public int getRepeatedFieldCount(Descriptors.FieldDescriptor field)
        {
            if(field.isExtension())
            {
                verifyContainingType(field);
                return extensions != null ? extensions.getRepeatedFieldCount(field) : 0;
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
                if(extensions == null)
                    throw new IndexOutOfBoundsException();
                else
                    return extensions.getRepeatedField(field, index);
            } else
            {
                return super.getRepeatedField(field, index);
            }
        }

        public Message.Builder getRepeatedFieldBuilder(Descriptors.FieldDescriptor field, int index)
        {
            if(field.isExtension())
            {
                verifyContainingType(field);
                ensureExtensionsIsMutable();
                if(field.getJavaType() != Descriptors.FieldDescriptor.JavaType.MESSAGE)
                    throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
                Object value = extensions.getRepeatedFieldAllowBuilders(field, index);
                if(value instanceof Message.Builder)
                    return (Message.Builder)value;
                if(value instanceof Message)
                {
                    Message.Builder builder = ((Message)value).toBuilder();
                    extensions.setRepeatedField(field, index, builder);
                    onChanged();
                    return builder;
                } else
                {
                    throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
                }
            } else
            {
                return super.getRepeatedFieldBuilder(field, index);
            }
        }

        public boolean hasField(Descriptors.FieldDescriptor field)
        {
            if(field.isExtension())
            {
                verifyContainingType(field);
                return extensions != null ? extensions.hasField(field) : false;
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

        public Message.Builder newBuilderForField(Descriptors.FieldDescriptor field)
        {
            if(field.isExtension())
                return DynamicMessage.newBuilder(field.getMessageType());
            else
                return super.newBuilderForField(field);
        }

        protected final void mergeExtensionFields(ExtendableMessage other)
        {
            if(other.extensions != null)
            {
                ensureExtensionsIsMutable();
                extensions.mergeFrom(other.extensions);
                onChanged();
            }
        }

        protected boolean parseUnknownField(CodedInputStream input, ExtensionRegistryLite extensionRegistry, int tag)
            throws IOException
        {
            ensureExtensionsIsMutable();
            return MessageReflection.mergeFieldFrom(input, input.shouldDiscardUnknownFields() ? null : getUnknownFieldSetBuilder(), extensionRegistry, getDescriptorForType(), new MessageReflection.ExtensionBuilderAdapter(extensions), tag);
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

        public volatile AbstractMessage.Builder clear()
        {
            return clear();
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

        public volatile Message.Builder clear()
        {
            return clear();
        }

        public volatile MessageLite.Builder clear()
        {
            return clear();
        }

        private FieldSet.Builder extensions;


        protected ExtendableBuilder()
        {
        }

        protected ExtendableBuilder(BuilderParent parent)
        {
            super(parent);
        }
    }

    public static abstract class ExtendableMessage extends GeneratedMessageV3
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
            Extension extension = GeneratedMessageV3.checkNotLite(extensionLite);
            verifyExtensionContainingType(extension);
            return extensions.hasField(extension.getDescriptor());
        }

        public final int getExtensionCount(ExtensionLite extensionLite)
        {
            Extension extension = GeneratedMessageV3.checkNotLite(extensionLite);
            verifyExtensionContainingType(extension);
            Descriptors.FieldDescriptor descriptor = extension.getDescriptor();
            return extensions.getRepeatedFieldCount(descriptor);
        }

        public final Object getExtension(ExtensionLite extensionLite)
        {
            Extension extension = GeneratedMessageV3.checkNotLite(extensionLite);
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
            Extension extension = GeneratedMessageV3.checkNotLite(extensionLite);
            verifyExtensionContainingType(extension);
            Descriptors.FieldDescriptor descriptor = extension.getDescriptor();
            return extension.singularFromReflectionType(extensions.getRepeatedField(descriptor, index));
        }

        public final boolean hasExtension(Extension extension)
        {
            return hasExtension(((ExtensionLite) (extension)));
        }

        public final boolean hasExtension(GeneratedMessage.GeneratedExtension extension)
        {
            return hasExtension(((ExtensionLite) (extension)));
        }

        public final int getExtensionCount(Extension extension)
        {
            return getExtensionCount(((ExtensionLite) (extension)));
        }

        public final int getExtensionCount(GeneratedMessage.GeneratedExtension extension)
        {
            return getExtensionCount(((ExtensionLite) (extension)));
        }

        public final Object getExtension(Extension extension)
        {
            return getExtension(((ExtensionLite) (extension)));
        }

        public final Object getExtension(GeneratedMessage.GeneratedExtension extension)
        {
            return getExtension(((ExtensionLite) (extension)));
        }

        public final Object getExtension(Extension extension, int index)
        {
            return getExtension(((ExtensionLite) (extension)), index);
        }

        public final Object getExtension(GeneratedMessage.GeneratedExtension extension, int index)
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
            return MessageReflection.mergeFieldFrom(input, input.shouldDiscardUnknownFields() ? null : unknownFields, extensionRegistry, getDescriptorForType(), new MessageReflection.ExtensionAdapter(extensions), tag);
        }

        protected boolean parseUnknownFieldProto3(CodedInputStream input, UnknownFieldSet.Builder unknownFields, ExtensionRegistryLite extensionRegistry, int tag)
            throws IOException
        {
            return parseUnknownField(input, unknownFields, extensionRegistry, tag);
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

        public abstract boolean hasExtension(GeneratedMessage.GeneratedExtension generatedextension);

        public abstract int getExtensionCount(Extension extension);

        public abstract int getExtensionCount(GeneratedMessage.GeneratedExtension generatedextension);

        public abstract Object getExtension(Extension extension);

        public abstract Object getExtension(GeneratedMessage.GeneratedExtension generatedextension);

        public abstract Object getExtension(Extension extension, int i);

        public abstract Object getExtension(GeneratedMessage.GeneratedExtension generatedextension, int i);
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
            unknownFieldsOrBuilder = UnknownFieldSet.getDefaultInstance();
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

        private Builder setUnknownFieldsInternal(UnknownFieldSet unknownFields)
        {
            unknownFieldsOrBuilder = unknownFields;
            onChanged();
            return this;
        }

        public Builder setUnknownFields(UnknownFieldSet unknownFields)
        {
            return setUnknownFieldsInternal(unknownFields);
        }

        protected Builder setUnknownFieldsProto3(UnknownFieldSet unknownFields)
        {
            return setUnknownFieldsInternal(unknownFields);
        }

        public Builder mergeUnknownFields(UnknownFieldSet unknownFields)
        {
            if(UnknownFieldSet.getDefaultInstance().equals(unknownFields))
                return this;
            if(UnknownFieldSet.getDefaultInstance().equals(unknownFieldsOrBuilder))
            {
                unknownFieldsOrBuilder = unknownFields;
                onChanged();
                return this;
            } else
            {
                getUnknownFieldSetBuilder().mergeFrom(unknownFields);
                onChanged();
                return this;
            }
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
            if(unknownFieldsOrBuilder instanceof UnknownFieldSet)
                return (UnknownFieldSet)unknownFieldsOrBuilder;
            else
                return ((UnknownFieldSet.Builder)unknownFieldsOrBuilder).buildPartial();
        }

        protected boolean parseUnknownField(CodedInputStream input, ExtensionRegistryLite extensionRegistry, int tag)
            throws IOException
        {
            if(input.shouldDiscardUnknownFields())
                return input.skipField(tag);
            else
                return getUnknownFieldSetBuilder().mergeFieldFrom(tag, input);
        }

        protected final void mergeUnknownLengthDelimitedField(int number, ByteString bytes)
        {
            getUnknownFieldSetBuilder().mergeLengthDelimitedField(number, bytes);
        }

        protected final void mergeUnknownVarintField(int number, int value)
        {
            getUnknownFieldSetBuilder().mergeVarintField(number, value);
        }

        protected UnknownFieldSet.Builder getUnknownFieldSetBuilder()
        {
            if(unknownFieldsOrBuilder instanceof UnknownFieldSet)
                unknownFieldsOrBuilder = ((UnknownFieldSet)unknownFieldsOrBuilder).toBuilder();
            onChanged();
            return (UnknownFieldSet.Builder)unknownFieldsOrBuilder;
        }

        protected void setUnknownFieldSetBuilder(UnknownFieldSet.Builder builder)
        {
            unknownFieldsOrBuilder = builder;
            onChanged();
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
        private Object unknownFieldsOrBuilder;


        protected Builder()
        {
            this(null);
        }

        protected Builder(BuilderParent builderParent)
        {
            unknownFieldsOrBuilder = UnknownFieldSet.getDefaultInstance();
            this.builderParent = builderParent;
        }
    }

    protected static interface BuilderParent
        extends AbstractMessage.BuilderParent
    {
    }

    protected static final class UnusedPrivateParameter
    {

        static final UnusedPrivateParameter INSTANCE = new UnusedPrivateParameter();


        private UnusedPrivateParameter()
        {
        }
    }


    protected GeneratedMessageV3()
    {
        unknownFields = UnknownFieldSet.getDefaultInstance();
    }

    protected GeneratedMessageV3(Builder builder)
    {
        unknownFields = builder.getUnknownFields();
    }

    public Parser getParserForType()
    {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    static void enableAlwaysUseFieldBuildersForTesting()
    {
        setAlwaysUseFieldBuildersForTesting(true);
    }

    static void setAlwaysUseFieldBuildersForTesting(boolean useBuilders)
    {
        alwaysUseFieldBuilders = useBuilders;
    }

    protected abstract FieldAccessorTable internalGetFieldAccessorTable();

    public Descriptors.Descriptor getDescriptorForType()
    {
        return internalGetFieldAccessorTable().descriptor;
    }

    /**
     * @deprecated Method mergeFromAndMakeImmutableInternal is deprecated
     */

    protected void mergeFromAndMakeImmutableInternal(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        Schema schema = Protobuf.getInstance().schemaFor(this);
        try
        {
            schema.mergeFrom(this, CodedInputStreamReader.forCodedInput(input), extensionRegistry);
        }
        catch(InvalidProtocolBufferException e)
        {
            throw e.setUnfinishedMessage(this);
        }
        catch(IOException e)
        {
            throw (new InvalidProtocolBufferException(e)).setUnfinishedMessage(this);
        }
        schema.makeImmutable(this);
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
        return unknownFields;
    }

    protected boolean parseUnknownField(CodedInputStream input, UnknownFieldSet.Builder unknownFields, ExtensionRegistryLite extensionRegistry, int tag)
        throws IOException
    {
        if(input.shouldDiscardUnknownFields())
            return input.skipField(tag);
        else
            return unknownFields.mergeFieldFrom(tag, input);
    }

    protected boolean parseUnknownFieldProto3(CodedInputStream input, UnknownFieldSet.Builder unknownFields, ExtensionRegistryLite extensionRegistry, int tag)
        throws IOException
    {
        return parseUnknownField(input, unknownFields, extensionRegistry, tag);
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

    protected static boolean canUseUnsafe()
    {
        return UnsafeUtil.hasUnsafeArrayOperations() && UnsafeUtil.hasUnsafeByteBufferOperations();
    }

    protected static Internal.IntList emptyIntList()
    {
        return IntArrayList.emptyList();
    }

    protected static Internal.IntList newIntList()
    {
        return new IntArrayList();
    }

    protected static Internal.IntList mutableCopy(Internal.IntList list)
    {
        int size = list.size();
        return list.mutableCopyWithCapacity(size != 0 ? size * 2 : 10);
    }

    protected static Internal.LongList emptyLongList()
    {
        return LongArrayList.emptyList();
    }

    protected static Internal.LongList newLongList()
    {
        return new LongArrayList();
    }

    protected static Internal.LongList mutableCopy(Internal.LongList list)
    {
        int size = list.size();
        return list.mutableCopyWithCapacity(size != 0 ? size * 2 : 10);
    }

    protected static Internal.FloatList emptyFloatList()
    {
        return FloatArrayList.emptyList();
    }

    protected static Internal.FloatList newFloatList()
    {
        return new FloatArrayList();
    }

    protected static Internal.FloatList mutableCopy(Internal.FloatList list)
    {
        int size = list.size();
        return list.mutableCopyWithCapacity(size != 0 ? size * 2 : 10);
    }

    protected static Internal.DoubleList emptyDoubleList()
    {
        return DoubleArrayList.emptyList();
    }

    protected static Internal.DoubleList newDoubleList()
    {
        return new DoubleArrayList();
    }

    protected static Internal.DoubleList mutableCopy(Internal.DoubleList list)
    {
        int size = list.size();
        return list.mutableCopyWithCapacity(size != 0 ? size * 2 : 10);
    }

    protected static Internal.BooleanList emptyBooleanList()
    {
        return BooleanArrayList.emptyList();
    }

    protected static Internal.BooleanList newBooleanList()
    {
        return new BooleanArrayList();
    }

    protected static Internal.BooleanList mutableCopy(Internal.BooleanList list)
    {
        int size = list.size();
        return list.mutableCopyWithCapacity(size != 0 ? size * 2 : 10);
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

    protected Object newInstance(UnusedPrivateParameter unused)
    {
        throw new UnsupportedOperationException("This method must be overridden by the subclass.");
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
            final GeneratedMessageV3 this$0;

            
            {
                this.this$0 = GeneratedMessageV3.this;
                parent = builderparent;
                super();
            }
        }
);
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

    protected static boolean isStringEmpty(Object value)
    {
        if(value instanceof String)
            return ((String)value).isEmpty();
        else
            return ((ByteString)value).isEmpty();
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

    protected static void serializeIntegerMapTo(CodedOutputStream out, MapField field, MapEntry defaultEntry, int fieldNumber)
        throws IOException
    {
        Map m = field.getMap();
        if(!out.isSerializationDeterministic())
        {
            serializeMapTo(out, m, defaultEntry, fieldNumber);
            return;
        }
        int keys[] = new int[m.size()];
        int index = 0;
        for(Iterator iterator = m.keySet().iterator(); iterator.hasNext();)
        {
            int k = ((Integer)iterator.next()).intValue();
            keys[index++] = k;
        }

        Arrays.sort(keys);
        int ai[] = keys;
        int i = ai.length;
        for(int j = 0; j < i; j++)
        {
            int key = ai[j];
            out.writeMessage(fieldNumber, defaultEntry.newBuilderForType().setKey(Integer.valueOf(key)).setValue(m.get(Integer.valueOf(key))).build());
        }

    }

    protected static void serializeLongMapTo(CodedOutputStream out, MapField field, MapEntry defaultEntry, int fieldNumber)
        throws IOException
    {
        Map m = field.getMap();
        if(!out.isSerializationDeterministic())
        {
            serializeMapTo(out, m, defaultEntry, fieldNumber);
            return;
        }
        long keys[] = new long[m.size()];
        int index = 0;
        for(Iterator iterator = m.keySet().iterator(); iterator.hasNext();)
        {
            long k = ((Long)iterator.next()).longValue();
            keys[index++] = k;
        }

        Arrays.sort(keys);
        long al[] = keys;
        int i = al.length;
        for(int j = 0; j < i; j++)
        {
            long key = al[j];
            out.writeMessage(fieldNumber, defaultEntry.newBuilderForType().setKey(Long.valueOf(key)).setValue(m.get(Long.valueOf(key))).build());
        }

    }

    protected static void serializeStringMapTo(CodedOutputStream out, MapField field, MapEntry defaultEntry, int fieldNumber)
        throws IOException
    {
        Map m = field.getMap();
        if(!out.isSerializationDeterministic())
        {
            serializeMapTo(out, m, defaultEntry, fieldNumber);
            return;
        }
        String keys[] = new String[m.size()];
        keys = (String[])m.keySet().toArray(keys);
        Arrays.sort(keys);
        String as[] = keys;
        int i = as.length;
        for(int j = 0; j < i; j++)
        {
            String key = as[j];
            out.writeMessage(fieldNumber, defaultEntry.newBuilderForType().setKey(key).setValue(m.get(key)).build());
        }

    }

    protected static void serializeBooleanMapTo(CodedOutputStream out, MapField field, MapEntry defaultEntry, int fieldNumber)
        throws IOException
    {
        Map m = field.getMap();
        if(!out.isSerializationDeterministic())
        {
            serializeMapTo(out, m, defaultEntry, fieldNumber);
            return;
        } else
        {
            maybeSerializeBooleanEntryTo(out, m, defaultEntry, fieldNumber, false);
            maybeSerializeBooleanEntryTo(out, m, defaultEntry, fieldNumber, true);
            return;
        }
    }

    private static void maybeSerializeBooleanEntryTo(CodedOutputStream out, Map m, MapEntry defaultEntry, int fieldNumber, boolean key)
        throws IOException
    {
        if(m.containsKey(Boolean.valueOf(key)))
            out.writeMessage(fieldNumber, defaultEntry.newBuilderForType().setKey(Boolean.valueOf(key)).setValue(m.get(Boolean.valueOf(key))).build());
    }

    private static void serializeMapTo(CodedOutputStream out, Map m, MapEntry defaultEntry, int fieldNumber)
        throws IOException
    {
        java.util.Map.Entry entry;
        for(Iterator iterator = m.entrySet().iterator(); iterator.hasNext(); out.writeMessage(fieldNumber, defaultEntry.newBuilderForType().setKey(entry.getKey()).setValue(entry.getValue()).build()))
            entry = (java.util.Map.Entry)iterator.next();

    }

    private static final long serialVersionUID = 1L;
    protected static boolean alwaysUseFieldBuilders = false;
    protected UnknownFieldSet unknownFields;





}
