// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldSet.java

package com.google.protobuf;

import java.io.IOException;
import java.util.*;

// Referenced classes of package com.google.protobuf:
//            GeneratedMessageLite, LazyField, ByteString, MessageLite, 
//            MessageLiteOrBuilder, WireFormat, SmallSortedMap, CodedOutputStream, 
//            Internal, CodedInputStream

final class FieldSet
{
    static final class Builder
    {

        public FieldSet build()
        {
            return buildImpl(false);
        }

        public FieldSet buildPartial()
        {
            return buildImpl(true);
        }

        private FieldSet buildImpl(boolean partial)
        {
            if(fields.isEmpty())
                return FieldSet.emptySet();
            isMutable = false;
            SmallSortedMap fieldsForBuild = fields;
            if(hasNestedBuilders)
            {
                fieldsForBuild = FieldSet.cloneAllFieldsMap(fields, false);
                replaceBuilders(fieldsForBuild, partial);
            }
            FieldSet fieldSet = new FieldSet(fieldsForBuild);
            fieldSet.hasLazyField = hasLazyField;
            return fieldSet;
        }

        private static void replaceBuilders(SmallSortedMap fieldMap, boolean partial)
        {
            for(int i = 0; i < fieldMap.getNumArrayEntries(); i++)
                replaceBuilders(fieldMap.getArrayEntryAt(i), partial);

            java.util.Map.Entry entry;
            for(Iterator iterator1 = fieldMap.getOverflowEntries().iterator(); iterator1.hasNext(); replaceBuilders(entry, partial))
                entry = (java.util.Map.Entry)iterator1.next();

        }

        private static void replaceBuilders(java.util.Map.Entry entry, boolean partial)
        {
            entry.setValue(replaceBuilders((FieldDescriptorLite)entry.getKey(), entry.getValue(), partial));
        }

        private static Object replaceBuilders(FieldDescriptorLite descriptor, Object value, boolean partial)
        {
            if(value == null)
                return value;
            if(descriptor.getLiteJavaType() == WireFormat.JavaType.MESSAGE)
            {
                if(descriptor.isRepeated())
                {
                    if(!(value instanceof List))
                        throw new IllegalStateException((new StringBuilder()).append("Repeated field should contains a List but actually contains type: ").append(value.getClass()).toString());
                    List list = (List)value;
                    for(int i = 0; i < list.size(); i++)
                    {
                        Object oldElement = list.get(i);
                        Object newElement = replaceBuilder(oldElement, partial);
                        if(newElement == oldElement)
                            continue;
                        if(list == value)
                            list = new ArrayList(list);
                        list.set(i, newElement);
                    }

                    return list;
                } else
                {
                    return replaceBuilder(value, partial);
                }
            } else
            {
                return value;
            }
        }

        private static Object replaceBuilder(Object value, boolean partial)
        {
            if(!(value instanceof MessageLite.Builder))
                return value;
            MessageLite.Builder builder = (MessageLite.Builder)value;
            if(partial)
                return builder.buildPartial();
            else
                return builder.build();
        }

        public static Builder fromFieldSet(FieldSet fieldSet)
        {
            Builder builder = new Builder(FieldSet.cloneAllFieldsMap(fieldSet.fields, true));
            builder.hasLazyField = fieldSet.hasLazyField;
            return builder;
        }

        public Map getAllFields()
        {
            if(hasLazyField)
            {
                SmallSortedMap result = FieldSet.cloneAllFieldsMap(fields, false);
                if(fields.isImmutable())
                    result.makeImmutable();
                else
                    replaceBuilders(result, true);
                return result;
            } else
            {
                return ((Map) (fields.isImmutable() ? fields : Collections.unmodifiableMap(fields)));
            }
        }

        public boolean hasField(FieldDescriptorLite descriptor)
        {
            if(descriptor.isRepeated())
                throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
            else
                return fields.get(descriptor) != null;
        }

        public Object getField(FieldDescriptorLite descriptor)
        {
            Object value = getFieldAllowBuilders(descriptor);
            return replaceBuilders(descriptor, value, true);
        }

        Object getFieldAllowBuilders(FieldDescriptorLite descriptor)
        {
            Object o = fields.get(descriptor);
            if(o instanceof LazyField)
                return ((LazyField)o).getValue();
            else
                return o;
        }

        private void ensureIsMutable()
        {
            if(!isMutable)
            {
                fields = FieldSet.cloneAllFieldsMap(fields, true);
                isMutable = true;
            }
        }

        public void setField(FieldDescriptorLite descriptor, Object value)
        {
            ensureIsMutable();
            if(descriptor.isRepeated())
            {
                if(!(value instanceof List))
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                List newList = new ArrayList((List)value);
                for(Iterator iterator1 = newList.iterator(); iterator1.hasNext();)
                {
                    Object element = iterator1.next();
                    verifyType(descriptor, element);
                    hasNestedBuilders = hasNestedBuilders || (element instanceof MessageLite.Builder);
                }

                value = newList;
            } else
            {
                verifyType(descriptor, value);
            }
            if(value instanceof LazyField)
                hasLazyField = true;
            hasNestedBuilders = hasNestedBuilders || (value instanceof MessageLite.Builder);
            fields.put(descriptor, value);
        }

        public void clearField(FieldDescriptorLite descriptor)
        {
            ensureIsMutable();
            fields.remove(descriptor);
            if(fields.isEmpty())
                hasLazyField = false;
        }

        public int getRepeatedFieldCount(FieldDescriptorLite descriptor)
        {
            if(!descriptor.isRepeated())
                throw new IllegalArgumentException("getRepeatedFieldCount() can only be called on repeated fields.");
            Object value = getFieldAllowBuilders(descriptor);
            if(value == null)
                return 0;
            else
                return ((List)value).size();
        }

        public Object getRepeatedField(FieldDescriptorLite descriptor, int index)
        {
            if(hasNestedBuilders)
                ensureIsMutable();
            Object value = getRepeatedFieldAllowBuilders(descriptor, index);
            return replaceBuilder(value, true);
        }

        Object getRepeatedFieldAllowBuilders(FieldDescriptorLite descriptor, int index)
        {
            if(!descriptor.isRepeated())
                throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            Object value = getFieldAllowBuilders(descriptor);
            if(value == null)
                throw new IndexOutOfBoundsException();
            else
                return ((List)value).get(index);
        }

        public void setRepeatedField(FieldDescriptorLite descriptor, int index, Object value)
        {
            ensureIsMutable();
            if(!descriptor.isRepeated())
                throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            hasNestedBuilders = hasNestedBuilders || (value instanceof MessageLite.Builder);
            Object list = getFieldAllowBuilders(descriptor);
            if(list == null)
            {
                throw new IndexOutOfBoundsException();
            } else
            {
                verifyType(descriptor, value);
                ((List)list).set(index, value);
                return;
            }
        }

        public void addRepeatedField(FieldDescriptorLite descriptor, Object value)
        {
            ensureIsMutable();
            if(!descriptor.isRepeated())
                throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
            hasNestedBuilders = hasNestedBuilders || (value instanceof MessageLite.Builder);
            verifyType(descriptor, value);
            Object existingValue = getFieldAllowBuilders(descriptor);
            List list;
            if(existingValue == null)
            {
                list = new ArrayList();
                fields.put(descriptor, list);
            } else
            {
                list = (List)existingValue;
            }
            list.add(value);
        }

        private void verifyType(FieldDescriptorLite descriptor, Object value)
        {
            if(!FieldSet.isValidType(descriptor.getLiteType(), value))
            {
                if(descriptor.getLiteType().getJavaType() == WireFormat.JavaType.MESSAGE && (value instanceof MessageLite.Builder))
                    return;
                else
                    throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[] {
                        Integer.valueOf(descriptor.getNumber()), descriptor.getLiteType().getJavaType(), value.getClass().getName()
                    }));
            } else
            {
                return;
            }
        }

        public boolean isInitialized()
        {
            for(int i = 0; i < fields.getNumArrayEntries(); i++)
                if(!FieldSet.isInitialized(fields.getArrayEntryAt(i)))
                    return false;

            for(Iterator iterator1 = fields.getOverflowEntries().iterator(); iterator1.hasNext();)
            {
                java.util.Map.Entry entry = (java.util.Map.Entry)iterator1.next();
                if(!FieldSet.isInitialized(entry))
                    return false;
            }

            return true;
        }

        public void mergeFrom(FieldSet other)
        {
            ensureIsMutable();
            for(int i = 0; i < other.fields.getNumArrayEntries(); i++)
                mergeFromField(other.fields.getArrayEntryAt(i));

            java.util.Map.Entry entry;
            for(Iterator iterator1 = other.fields.getOverflowEntries().iterator(); iterator1.hasNext(); mergeFromField(entry))
                entry = (java.util.Map.Entry)iterator1.next();

        }

        private void mergeFromField(java.util.Map.Entry entry)
        {
            FieldDescriptorLite descriptor = (FieldDescriptorLite)entry.getKey();
            Object otherValue = entry.getValue();
            if(otherValue instanceof LazyField)
                otherValue = ((LazyField)otherValue).getValue();
            if(descriptor.isRepeated())
            {
                List value = (List)getFieldAllowBuilders(descriptor);
                if(value == null)
                {
                    value = new ArrayList();
                    fields.put(descriptor, value);
                }
                Object element;
                for(Iterator iterator1 = ((List)otherValue).iterator(); iterator1.hasNext(); value.add(FieldSet.cloneIfMutable(element)))
                    element = iterator1.next();

            } else
            if(descriptor.getLiteJavaType() == WireFormat.JavaType.MESSAGE)
            {
                Object value = getFieldAllowBuilders(descriptor);
                if(value == null)
                    fields.put(descriptor, FieldSet.cloneIfMutable(otherValue));
                else
                if(value instanceof MessageLite.Builder)
                {
                    descriptor.internalMergeFrom((MessageLite.Builder)value, (MessageLite)otherValue);
                } else
                {
                    value = descriptor.internalMergeFrom(((MessageLite)value).toBuilder(), (MessageLite)otherValue).build();
                    fields.put(descriptor, value);
                }
            } else
            {
                fields.put(descriptor, FieldSet.cloneIfMutable(otherValue));
            }
        }

        private SmallSortedMap fields;
        private boolean hasLazyField;
        private boolean isMutable;
        private boolean hasNestedBuilders;

        private Builder()
        {
            this(SmallSortedMap.newFieldMap(16));
        }

        private Builder(SmallSortedMap fields)
        {
            this.fields = fields;
            isMutable = true;
        }

    }

    public static interface FieldDescriptorLite
        extends Comparable
    {

        public abstract int getNumber();

        public abstract WireFormat.FieldType getLiteType();

        public abstract WireFormat.JavaType getLiteJavaType();

        public abstract boolean isRepeated();

        public abstract boolean isPacked();

        public abstract Internal.EnumLiteMap getEnumType();

        public abstract MessageLite.Builder internalMergeFrom(MessageLite.Builder builder, MessageLite messagelite);
    }


    private FieldSet()
    {
        fields = SmallSortedMap.newFieldMap(16);
    }

    private FieldSet(boolean dummy)
    {
        this(SmallSortedMap.newFieldMap(0));
        makeImmutable();
    }

    private FieldSet(SmallSortedMap fields)
    {
        this.fields = fields;
        makeImmutable();
    }

    public static FieldSet newFieldSet()
    {
        return new FieldSet();
    }

    public static FieldSet emptySet()
    {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder()
    {
        return new Builder();
    }

    boolean isEmpty()
    {
        return fields.isEmpty();
    }

    public void makeImmutable()
    {
        if(isImmutable)
            return;
        for(int i = 0; i < fields.getNumArrayEntries(); i++)
        {
            java.util.Map.Entry entry = fields.getArrayEntryAt(i);
            if(entry.getValue() instanceof GeneratedMessageLite)
                ((GeneratedMessageLite)entry.getValue()).makeImmutable();
        }

        fields.makeImmutable();
        isImmutable = true;
    }

    public boolean isImmutable()
    {
        return isImmutable;
    }

    public boolean equals(Object o)
    {
        if(this == o)
            return true;
        if(!(o instanceof FieldSet))
        {
            return false;
        } else
        {
            FieldSet other = (FieldSet)o;
            return fields.equals(other.fields);
        }
    }

    public int hashCode()
    {
        return fields.hashCode();
    }

    public FieldSet clone()
    {
        FieldSet clone = newFieldSet();
        for(int i = 0; i < fields.getNumArrayEntries(); i++)
        {
            java.util.Map.Entry entry = fields.getArrayEntryAt(i);
            clone.setField((FieldDescriptorLite)entry.getKey(), entry.getValue());
        }

        java.util.Map.Entry entry;
        for(Iterator iterator1 = fields.getOverflowEntries().iterator(); iterator1.hasNext(); clone.setField((FieldDescriptorLite)entry.getKey(), entry.getValue()))
            entry = (java.util.Map.Entry)iterator1.next();

        clone.hasLazyField = hasLazyField;
        return clone;
    }

    public void clear()
    {
        fields.clear();
        hasLazyField = false;
    }

    public Map getAllFields()
    {
        if(hasLazyField)
        {
            SmallSortedMap result = cloneAllFieldsMap(fields, false);
            if(fields.isImmutable())
                result.makeImmutable();
            return result;
        } else
        {
            return ((Map) (fields.isImmutable() ? fields : Collections.unmodifiableMap(fields)));
        }
    }

    private static SmallSortedMap cloneAllFieldsMap(SmallSortedMap fields, boolean copyList)
    {
        SmallSortedMap result = SmallSortedMap.newFieldMap(16);
        for(int i = 0; i < fields.getNumArrayEntries(); i++)
            cloneFieldEntry(result, fields.getArrayEntryAt(i), copyList);

        java.util.Map.Entry entry;
        for(Iterator iterator1 = fields.getOverflowEntries().iterator(); iterator1.hasNext(); cloneFieldEntry(result, entry, copyList))
            entry = (java.util.Map.Entry)iterator1.next();

        return result;
    }

    private static void cloneFieldEntry(Map map, java.util.Map.Entry entry, boolean copyList)
    {
        FieldDescriptorLite key = (FieldDescriptorLite)entry.getKey();
        Object value = entry.getValue();
        if(value instanceof LazyField)
            map.put(key, ((LazyField)value).getValue());
        else
        if(copyList && (value instanceof List))
            map.put(key, new ArrayList((List)value));
        else
            map.put(key, value);
    }

    public Iterator iterator()
    {
        if(hasLazyField)
            return new LazyField.LazyIterator(fields.entrySet().iterator());
        else
            return fields.entrySet().iterator();
    }

    Iterator descendingIterator()
    {
        if(hasLazyField)
            return new LazyField.LazyIterator(fields.descendingEntrySet().iterator());
        else
            return fields.descendingEntrySet().iterator();
    }

    public boolean hasField(FieldDescriptorLite descriptor)
    {
        if(descriptor.isRepeated())
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        else
            return fields.get(descriptor) != null;
    }

    public Object getField(FieldDescriptorLite descriptor)
    {
        Object o = fields.get(descriptor);
        if(o instanceof LazyField)
            return ((LazyField)o).getValue();
        else
            return o;
    }

    public void setField(FieldDescriptorLite descriptor, Object value)
    {
        if(descriptor.isRepeated())
        {
            if(!(value instanceof List))
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            List newList = new ArrayList();
            newList.addAll((List)value);
            Object element;
            for(Iterator iterator1 = newList.iterator(); iterator1.hasNext(); verifyType(descriptor, element))
                element = iterator1.next();

            value = newList;
        } else
        {
            verifyType(descriptor, value);
        }
        if(value instanceof LazyField)
            hasLazyField = true;
        fields.put(descriptor, value);
    }

    public void clearField(FieldDescriptorLite descriptor)
    {
        fields.remove(descriptor);
        if(fields.isEmpty())
            hasLazyField = false;
    }

    public int getRepeatedFieldCount(FieldDescriptorLite descriptor)
    {
        if(!descriptor.isRepeated())
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        Object value = getField(descriptor);
        if(value == null)
            return 0;
        else
            return ((List)value).size();
    }

    public Object getRepeatedField(FieldDescriptorLite descriptor, int index)
    {
        if(!descriptor.isRepeated())
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        Object value = getField(descriptor);
        if(value == null)
            throw new IndexOutOfBoundsException();
        else
            return ((List)value).get(index);
    }

    public void setRepeatedField(FieldDescriptorLite descriptor, int index, Object value)
    {
        if(!descriptor.isRepeated())
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        Object list = getField(descriptor);
        if(list == null)
        {
            throw new IndexOutOfBoundsException();
        } else
        {
            verifyType(descriptor, value);
            ((List)list).set(index, value);
            return;
        }
    }

    public void addRepeatedField(FieldDescriptorLite descriptor, Object value)
    {
        if(!descriptor.isRepeated())
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        verifyType(descriptor, value);
        Object existingValue = getField(descriptor);
        List list;
        if(existingValue == null)
        {
            list = new ArrayList();
            fields.put(descriptor, list);
        } else
        {
            list = (List)existingValue;
        }
        list.add(value);
    }

    private void verifyType(FieldDescriptorLite descriptor, Object value)
    {
        if(!isValidType(descriptor.getLiteType(), value))
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[] {
                Integer.valueOf(descriptor.getNumber()), descriptor.getLiteType().getJavaType(), value.getClass().getName()
            }));
        else
            return;
    }

    private static boolean isValidType(WireFormat.FieldType type, Object value)
    {
        Internal.checkNotNull(value);
        static class _cls1
        {

            static final int $SwitchMap$com$google$protobuf$WireFormat$JavaType[];
            static final int $SwitchMap$com$google$protobuf$WireFormat$FieldType[];

            static 
            {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType = new int[WireFormat.FieldType.values().length];
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.DOUBLE.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FLOAT.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT64.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT64.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT32.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 6;
                }
                catch(NoSuchFieldError nosuchfielderror5) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 7;
                }
                catch(NoSuchFieldError nosuchfielderror6) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BOOL.ordinal()] = 8;
                }
                catch(NoSuchFieldError nosuchfielderror7) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.GROUP.ordinal()] = 9;
                }
                catch(NoSuchFieldError nosuchfielderror8) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.MESSAGE.ordinal()] = 10;
                }
                catch(NoSuchFieldError nosuchfielderror9) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.STRING.ordinal()] = 11;
                }
                catch(NoSuchFieldError nosuchfielderror10) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BYTES.ordinal()] = 12;
                }
                catch(NoSuchFieldError nosuchfielderror11) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 13;
                }
                catch(NoSuchFieldError nosuchfielderror12) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 14;
                }
                catch(NoSuchFieldError nosuchfielderror13) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 15;
                }
                catch(NoSuchFieldError nosuchfielderror14) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT32.ordinal()] = 16;
                }
                catch(NoSuchFieldError nosuchfielderror15) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT64.ordinal()] = 17;
                }
                catch(NoSuchFieldError nosuchfielderror16) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.ENUM.ordinal()] = 18;
                }
                catch(NoSuchFieldError nosuchfielderror17) { }
                $SwitchMap$com$google$protobuf$WireFormat$JavaType = new int[WireFormat.JavaType.values().length];
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.INT.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror18) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.LONG.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror19) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.FLOAT.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror20) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.DOUBLE.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror21) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.BOOLEAN.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror22) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.STRING.ordinal()] = 6;
                }
                catch(NoSuchFieldError nosuchfielderror23) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.BYTE_STRING.ordinal()] = 7;
                }
                catch(NoSuchFieldError nosuchfielderror24) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.ENUM.ordinal()] = 8;
                }
                catch(NoSuchFieldError nosuchfielderror25) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.MESSAGE.ordinal()] = 9;
                }
                catch(NoSuchFieldError nosuchfielderror26) { }
            }
        }

        switch(_cls1..SwitchMap.com.google.protobuf.WireFormat.JavaType[type.getJavaType().ordinal()])
        {
        case 1: // '\001'
            return value instanceof Integer;

        case 2: // '\002'
            return value instanceof Long;

        case 3: // '\003'
            return value instanceof Float;

        case 4: // '\004'
            return value instanceof Double;

        case 5: // '\005'
            return value instanceof Boolean;

        case 6: // '\006'
            return value instanceof String;

        case 7: // '\007'
            return (value instanceof ByteString) || (value instanceof byte[]);

        case 8: // '\b'
            return (value instanceof Integer) || (value instanceof Internal.EnumLite);

        case 9: // '\t'
            return (value instanceof MessageLite) || (value instanceof LazyField);
        }
        return false;
    }

    public boolean isInitialized()
    {
        for(int i = 0; i < fields.getNumArrayEntries(); i++)
            if(!isInitialized(fields.getArrayEntryAt(i)))
                return false;

        for(Iterator iterator1 = fields.getOverflowEntries().iterator(); iterator1.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator1.next();
            if(!isInitialized(entry))
                return false;
        }

        return true;
    }

    private static boolean isInitialized(java.util.Map.Entry entry)
    {
label0:
        {
            FieldDescriptorLite descriptor = (FieldDescriptorLite)entry.getKey();
            if(descriptor.getLiteJavaType() != WireFormat.JavaType.MESSAGE)
                break label0;
            if(descriptor.isRepeated())
            {
                Iterator iterator1 = ((List)entry.getValue()).iterator();
                Object element;
                do
                {
                    if(!iterator1.hasNext())
                        break label0;
                    element = iterator1.next();
                } while(isMessageFieldValueInitialized(element));
                return false;
            } else
            {
                return isMessageFieldValueInitialized(entry.getValue());
            }
        }
        return true;
    }

    private static boolean isMessageFieldValueInitialized(Object value)
    {
        if(value instanceof MessageLiteOrBuilder)
            return ((MessageLiteOrBuilder)value).isInitialized();
        if(value instanceof LazyField)
            return true;
        else
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    static int getWireFormatForFieldType(WireFormat.FieldType type, boolean isPacked)
    {
        if(isPacked)
            return 2;
        else
            return type.getWireType();
    }

    public void mergeFrom(FieldSet other)
    {
        for(int i = 0; i < other.fields.getNumArrayEntries(); i++)
            mergeFromField(other.fields.getArrayEntryAt(i));

        java.util.Map.Entry entry;
        for(Iterator iterator1 = other.fields.getOverflowEntries().iterator(); iterator1.hasNext(); mergeFromField(entry))
            entry = (java.util.Map.Entry)iterator1.next();

    }

    private static Object cloneIfMutable(Object value)
    {
        if(value instanceof byte[])
        {
            byte bytes[] = (byte[])(byte[])value;
            byte copy[] = new byte[bytes.length];
            System.arraycopy(bytes, 0, copy, 0, bytes.length);
            return copy;
        } else
        {
            return value;
        }
    }

    private void mergeFromField(java.util.Map.Entry entry)
    {
        FieldDescriptorLite descriptor = (FieldDescriptorLite)entry.getKey();
        Object otherValue = entry.getValue();
        if(otherValue instanceof LazyField)
            otherValue = ((LazyField)otherValue).getValue();
        if(descriptor.isRepeated())
        {
            Object value = getField(descriptor);
            if(value == null)
                value = new ArrayList();
            Object element;
            for(Iterator iterator1 = ((List)otherValue).iterator(); iterator1.hasNext(); ((List)value).add(cloneIfMutable(element)))
                element = iterator1.next();

            fields.put(descriptor, value);
        } else
        if(descriptor.getLiteJavaType() == WireFormat.JavaType.MESSAGE)
        {
            Object value = getField(descriptor);
            if(value == null)
            {
                fields.put(descriptor, cloneIfMutable(otherValue));
            } else
            {
                value = descriptor.internalMergeFrom(((MessageLite)value).toBuilder(), (MessageLite)otherValue).build();
                fields.put(descriptor, value);
            }
        } else
        {
            fields.put(descriptor, cloneIfMutable(otherValue));
        }
    }

    public static Object readPrimitiveField(CodedInputStream input, WireFormat.FieldType type, boolean checkUtf8)
        throws IOException
    {
        if(checkUtf8)
            return WireFormat.readPrimitiveField(input, type, WireFormat.Utf8Validation.STRICT);
        else
            return WireFormat.readPrimitiveField(input, type, WireFormat.Utf8Validation.LOOSE);
    }

    public void writeTo(CodedOutputStream output)
        throws IOException
    {
        for(int i = 0; i < fields.getNumArrayEntries(); i++)
        {
            java.util.Map.Entry entry = fields.getArrayEntryAt(i);
            writeField((FieldDescriptorLite)entry.getKey(), entry.getValue(), output);
        }

        java.util.Map.Entry entry;
        for(Iterator iterator1 = fields.getOverflowEntries().iterator(); iterator1.hasNext(); writeField((FieldDescriptorLite)entry.getKey(), entry.getValue(), output))
            entry = (java.util.Map.Entry)iterator1.next();

    }

    public void writeMessageSetTo(CodedOutputStream output)
        throws IOException
    {
        for(int i = 0; i < fields.getNumArrayEntries(); i++)
            writeMessageSetTo(fields.getArrayEntryAt(i), output);

        java.util.Map.Entry entry;
        for(Iterator iterator1 = fields.getOverflowEntries().iterator(); iterator1.hasNext(); writeMessageSetTo(entry, output))
            entry = (java.util.Map.Entry)iterator1.next();

    }

    private void writeMessageSetTo(java.util.Map.Entry entry, CodedOutputStream output)
        throws IOException
    {
        FieldDescriptorLite descriptor = (FieldDescriptorLite)entry.getKey();
        if(descriptor.getLiteJavaType() == WireFormat.JavaType.MESSAGE && !descriptor.isRepeated() && !descriptor.isPacked())
        {
            Object value = entry.getValue();
            if(value instanceof LazyField)
                value = ((LazyField)value).getValue();
            output.writeMessageSetExtension(((FieldDescriptorLite)entry.getKey()).getNumber(), (MessageLite)value);
        } else
        {
            writeField(descriptor, entry.getValue(), output);
        }
    }

    static void writeElement(CodedOutputStream output, WireFormat.FieldType type, int number, Object value)
        throws IOException
    {
        if(type == WireFormat.FieldType.GROUP)
        {
            output.writeGroup(number, (MessageLite)value);
        } else
        {
            output.writeTag(number, getWireFormatForFieldType(type, false));
            writeElementNoTag(output, type, value);
        }
    }

    static void writeElementNoTag(CodedOutputStream output, WireFormat.FieldType type, Object value)
        throws IOException
    {
        switch(_cls1..SwitchMap.com.google.protobuf.WireFormat.FieldType[type.ordinal()])
        {
        default:
            break;

        case 1: // '\001'
            output.writeDoubleNoTag(((Double)value).doubleValue());
            break;

        case 2: // '\002'
            output.writeFloatNoTag(((Float)value).floatValue());
            break;

        case 3: // '\003'
            output.writeInt64NoTag(((Long)value).longValue());
            break;

        case 4: // '\004'
            output.writeUInt64NoTag(((Long)value).longValue());
            break;

        case 5: // '\005'
            output.writeInt32NoTag(((Integer)value).intValue());
            break;

        case 6: // '\006'
            output.writeFixed64NoTag(((Long)value).longValue());
            break;

        case 7: // '\007'
            output.writeFixed32NoTag(((Integer)value).intValue());
            break;

        case 8: // '\b'
            output.writeBoolNoTag(((Boolean)value).booleanValue());
            break;

        case 9: // '\t'
            output.writeGroupNoTag((MessageLite)value);
            break;

        case 10: // '\n'
            output.writeMessageNoTag((MessageLite)value);
            break;

        case 11: // '\013'
            if(value instanceof ByteString)
                output.writeBytesNoTag((ByteString)value);
            else
                output.writeStringNoTag((String)value);
            break;

        case 12: // '\f'
            if(value instanceof ByteString)
                output.writeBytesNoTag((ByteString)value);
            else
                output.writeByteArrayNoTag((byte[])(byte[])value);
            break;

        case 13: // '\r'
            output.writeUInt32NoTag(((Integer)value).intValue());
            break;

        case 14: // '\016'
            output.writeSFixed32NoTag(((Integer)value).intValue());
            break;

        case 15: // '\017'
            output.writeSFixed64NoTag(((Long)value).longValue());
            break;

        case 16: // '\020'
            output.writeSInt32NoTag(((Integer)value).intValue());
            break;

        case 17: // '\021'
            output.writeSInt64NoTag(((Long)value).longValue());
            break;

        case 18: // '\022'
            if(value instanceof Internal.EnumLite)
                output.writeEnumNoTag(((Internal.EnumLite)value).getNumber());
            else
                output.writeEnumNoTag(((Integer)value).intValue());
            break;
        }
    }

    public static void writeField(FieldDescriptorLite descriptor, Object value, CodedOutputStream output)
        throws IOException
    {
        WireFormat.FieldType type = descriptor.getLiteType();
        int number = descriptor.getNumber();
        if(descriptor.isRepeated())
        {
            List valueList = (List)value;
            if(descriptor.isPacked())
            {
                output.writeTag(number, 2);
                int dataSize = 0;
                for(Iterator iterator2 = valueList.iterator(); iterator2.hasNext();)
                {
                    Object element = iterator2.next();
                    dataSize += computeElementSizeNoTag(type, element);
                }

                output.writeUInt32NoTag(dataSize);
                Object element;
                for(Iterator iterator3 = valueList.iterator(); iterator3.hasNext(); writeElementNoTag(output, type, element))
                    element = iterator3.next();

            } else
            {
                Object element;
                for(Iterator iterator1 = valueList.iterator(); iterator1.hasNext(); writeElement(output, type, number, element))
                    element = iterator1.next();

            }
        } else
        if(value instanceof LazyField)
            writeElement(output, type, number, ((LazyField)value).getValue());
        else
            writeElement(output, type, number, value);
    }

    public int getSerializedSize()
    {
        int size = 0;
        for(int i = 0; i < fields.getNumArrayEntries(); i++)
        {
            java.util.Map.Entry entry = fields.getArrayEntryAt(i);
            size += computeFieldSize((FieldDescriptorLite)entry.getKey(), entry.getValue());
        }

        for(Iterator iterator1 = fields.getOverflowEntries().iterator(); iterator1.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator1.next();
            size += computeFieldSize((FieldDescriptorLite)entry.getKey(), entry.getValue());
        }

        return size;
    }

    public int getMessageSetSerializedSize()
    {
        int size = 0;
        for(int i = 0; i < fields.getNumArrayEntries(); i++)
            size += getMessageSetSerializedSize(fields.getArrayEntryAt(i));

        for(Iterator iterator1 = fields.getOverflowEntries().iterator(); iterator1.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator1.next();
            size += getMessageSetSerializedSize(entry);
        }

        return size;
    }

    private int getMessageSetSerializedSize(java.util.Map.Entry entry)
    {
        FieldDescriptorLite descriptor = (FieldDescriptorLite)entry.getKey();
        Object value = entry.getValue();
        if(descriptor.getLiteJavaType() == WireFormat.JavaType.MESSAGE && !descriptor.isRepeated() && !descriptor.isPacked())
        {
            if(value instanceof LazyField)
                return CodedOutputStream.computeLazyFieldMessageSetExtensionSize(((FieldDescriptorLite)entry.getKey()).getNumber(), (LazyField)value);
            else
                return CodedOutputStream.computeMessageSetExtensionSize(((FieldDescriptorLite)entry.getKey()).getNumber(), (MessageLite)value);
        } else
        {
            return computeFieldSize(descriptor, value);
        }
    }

    static int computeElementSize(WireFormat.FieldType type, int number, Object value)
    {
        int tagSize = CodedOutputStream.computeTagSize(number);
        if(type == WireFormat.FieldType.GROUP)
            tagSize *= 2;
        return tagSize + computeElementSizeNoTag(type, value);
    }

    static int computeElementSizeNoTag(WireFormat.FieldType type, Object value)
    {
        switch(_cls1..SwitchMap.com.google.protobuf.WireFormat.FieldType[type.ordinal()])
        {
        case 1: // '\001'
            return CodedOutputStream.computeDoubleSizeNoTag(((Double)value).doubleValue());

        case 2: // '\002'
            return CodedOutputStream.computeFloatSizeNoTag(((Float)value).floatValue());

        case 3: // '\003'
            return CodedOutputStream.computeInt64SizeNoTag(((Long)value).longValue());

        case 4: // '\004'
            return CodedOutputStream.computeUInt64SizeNoTag(((Long)value).longValue());

        case 5: // '\005'
            return CodedOutputStream.computeInt32SizeNoTag(((Integer)value).intValue());

        case 6: // '\006'
            return CodedOutputStream.computeFixed64SizeNoTag(((Long)value).longValue());

        case 7: // '\007'
            return CodedOutputStream.computeFixed32SizeNoTag(((Integer)value).intValue());

        case 8: // '\b'
            return CodedOutputStream.computeBoolSizeNoTag(((Boolean)value).booleanValue());

        case 9: // '\t'
            return CodedOutputStream.computeGroupSizeNoTag((MessageLite)value);

        case 12: // '\f'
            if(value instanceof ByteString)
                return CodedOutputStream.computeBytesSizeNoTag((ByteString)value);
            else
                return CodedOutputStream.computeByteArraySizeNoTag((byte[])(byte[])value);

        case 11: // '\013'
            if(value instanceof ByteString)
                return CodedOutputStream.computeBytesSizeNoTag((ByteString)value);
            else
                return CodedOutputStream.computeStringSizeNoTag((String)value);

        case 13: // '\r'
            return CodedOutputStream.computeUInt32SizeNoTag(((Integer)value).intValue());

        case 14: // '\016'
            return CodedOutputStream.computeSFixed32SizeNoTag(((Integer)value).intValue());

        case 15: // '\017'
            return CodedOutputStream.computeSFixed64SizeNoTag(((Long)value).longValue());

        case 16: // '\020'
            return CodedOutputStream.computeSInt32SizeNoTag(((Integer)value).intValue());

        case 17: // '\021'
            return CodedOutputStream.computeSInt64SizeNoTag(((Long)value).longValue());

        case 10: // '\n'
            if(value instanceof LazyField)
                return CodedOutputStream.computeLazyFieldSizeNoTag((LazyField)value);
            else
                return CodedOutputStream.computeMessageSizeNoTag((MessageLite)value);

        case 18: // '\022'
            if(value instanceof Internal.EnumLite)
                return CodedOutputStream.computeEnumSizeNoTag(((Internal.EnumLite)value).getNumber());
            else
                return CodedOutputStream.computeEnumSizeNoTag(((Integer)value).intValue());
        }
        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
    }

    public static int computeFieldSize(FieldDescriptorLite descriptor, Object value)
    {
        WireFormat.FieldType type = descriptor.getLiteType();
        int number = descriptor.getNumber();
        if(descriptor.isRepeated())
        {
            if(descriptor.isPacked())
            {
                int dataSize = 0;
                for(Iterator iterator1 = ((List)value).iterator(); iterator1.hasNext();)
                {
                    Object element = iterator1.next();
                    dataSize += computeElementSizeNoTag(type, element);
                }

                return dataSize + CodedOutputStream.computeTagSize(number) + CodedOutputStream.computeUInt32SizeNoTag(dataSize);
            }
            int size = 0;
            for(Iterator iterator2 = ((List)value).iterator(); iterator2.hasNext();)
            {
                Object element = iterator2.next();
                size += computeElementSize(type, number, element);
            }

            return size;
        } else
        {
            return computeElementSize(type, number, value);
        }
    }

    public volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    FieldSet(SmallSortedMap x0, _cls1 x1)
    {
        this(x0);
    }

    private static final int DEFAULT_FIELD_MAP_ARRAY_SIZE = 16;
    private final SmallSortedMap fields;
    private boolean isImmutable;
    private boolean hasLazyField;
    private static final FieldSet DEFAULT_INSTANCE = new FieldSet(true);








}
