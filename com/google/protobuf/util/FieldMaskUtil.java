// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldMaskUtil.java

package com.google.protobuf.util;

import com.google.common.base.*;
import com.google.common.primitives.Ints;
import com.google.protobuf.*;
import java.util.*;

// Referenced classes of package com.google.protobuf.util:
//            FieldMaskTree

public final class FieldMaskUtil
{
    public static final class MergeOptions
    {

        public boolean replaceMessageFields()
        {
            return replaceMessageFields;
        }

        public boolean replaceRepeatedFields()
        {
            return replaceRepeatedFields;
        }

        public boolean replacePrimitiveFields()
        {
            return replacePrimitiveFields;
        }

        public MergeOptions setReplaceMessageFields(boolean value)
        {
            replaceMessageFields = value;
            return this;
        }

        public MergeOptions setReplaceRepeatedFields(boolean value)
        {
            replaceRepeatedFields = value;
            return this;
        }

        public MergeOptions setReplacePrimitiveFields(boolean value)
        {
            replacePrimitiveFields = value;
            return this;
        }

        private boolean replaceMessageFields;
        private boolean replaceRepeatedFields;
        private boolean replacePrimitiveFields;

        public MergeOptions()
        {
            replaceMessageFields = false;
            replaceRepeatedFields = false;
            replacePrimitiveFields = false;
        }
    }


    private FieldMaskUtil()
    {
    }

    public static String toString(FieldMask fieldMask)
    {
        StringBuilder result = new StringBuilder();
        boolean first = true;
        Iterator iterator = fieldMask.getPathsList().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            String value = (String)iterator.next();
            if(!value.isEmpty())
            {
                if(first)
                    first = false;
                else
                    result.append(",");
                result.append(value);
            }
        } while(true);
        return result.toString();
    }

    public static FieldMask fromString(String value)
    {
        return fromStringList(Arrays.asList(value.split(",")));
    }

    public static FieldMask fromString(Class type, String value)
    {
        return fromStringList(type, Arrays.asList(value.split(",")));
    }

    public static FieldMask fromStringList(Class type, Iterable paths)
    {
        return fromStringList(((Message)Internal.getDefaultInstance(type)).getDescriptorForType(), paths);
    }

    public static FieldMask fromStringList(com.google.protobuf.Descriptors.Descriptor descriptor, Iterable paths)
    {
        return fromStringList(Optional.of(descriptor), paths);
    }

    public static FieldMask fromStringList(Iterable paths)
    {
        return fromStringList(Optional.absent(), paths);
    }

    private static FieldMask fromStringList(Optional descriptor, Iterable paths)
    {
        com.google.protobuf.FieldMask.Builder builder = FieldMask.newBuilder();
        Iterator iterator = paths.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            String path = (String)iterator.next();
            if(!path.isEmpty())
            {
                if(descriptor.isPresent() && !isValid((com.google.protobuf.Descriptors.Descriptor)descriptor.get(), path))
                    throw new IllegalArgumentException((new StringBuilder()).append(path).append(" is not a valid path for ").append(((com.google.protobuf.Descriptors.Descriptor)descriptor.get()).getFullName()).toString());
                builder.addPaths(path);
            }
        } while(true);
        return builder.build();
    }

    public static transient FieldMask fromFieldNumbers(Class type, int fieldNumbers[])
    {
        return fromFieldNumbers(type, ((Iterable) (Ints.asList(fieldNumbers))));
    }

    public static FieldMask fromFieldNumbers(Class type, Iterable fieldNumbers)
    {
        com.google.protobuf.Descriptors.Descriptor descriptor = ((Message)Internal.getDefaultInstance(type)).getDescriptorForType();
        com.google.protobuf.FieldMask.Builder builder = FieldMask.newBuilder();
        com.google.protobuf.Descriptors.FieldDescriptor field;
        for(Iterator iterator = fieldNumbers.iterator(); iterator.hasNext(); builder.addPaths(field.getName()))
        {
            Integer fieldNumber = (Integer)iterator.next();
            field = descriptor.findFieldByNumber(fieldNumber.intValue());
            Preconditions.checkArgument(field != null, String.format("%s is not a valid field number for %s.", new Object[] {
                fieldNumber, type
            }));
        }

        return builder.build();
    }

    public static String toJsonString(FieldMask fieldMask)
    {
        List paths = new ArrayList(fieldMask.getPathsCount());
        Iterator iterator = fieldMask.getPathsList().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            String path = (String)iterator.next();
            if(!path.isEmpty())
                paths.add(CaseFormat.LOWER_UNDERSCORE.to(CaseFormat.LOWER_CAMEL, path));
        } while(true);
        return Joiner.on(",").join(paths);
    }

    public static FieldMask fromJsonString(String value)
    {
        Iterable paths = Splitter.on(",").split(value);
        com.google.protobuf.FieldMask.Builder builder = FieldMask.newBuilder();
        Iterator iterator = paths.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            String path = (String)iterator.next();
            if(!path.isEmpty())
                builder.addPaths(CaseFormat.LOWER_CAMEL.to(CaseFormat.LOWER_UNDERSCORE, path));
        } while(true);
        return builder.build();
    }

    public static boolean isValid(Class type, FieldMask fieldMask)
    {
        com.google.protobuf.Descriptors.Descriptor descriptor = ((Message)Internal.getDefaultInstance(type)).getDescriptorForType();
        return isValid(descriptor, fieldMask);
    }

    public static boolean isValid(com.google.protobuf.Descriptors.Descriptor descriptor, FieldMask fieldMask)
    {
        for(Iterator iterator = fieldMask.getPathsList().iterator(); iterator.hasNext();)
        {
            String path = (String)iterator.next();
            if(!isValid(descriptor, path))
                return false;
        }

        return true;
    }

    public static boolean isValid(Class type, String path)
    {
        com.google.protobuf.Descriptors.Descriptor descriptor = ((Message)Internal.getDefaultInstance(type)).getDescriptorForType();
        return isValid(descriptor, path);
    }

    public static boolean isValid(com.google.protobuf.Descriptors.Descriptor descriptor, String path)
    {
        String parts[] = path.split("\\.");
        if(parts.length == 0)
            return false;
        String as[] = parts;
        int i = as.length;
        for(int j = 0; j < i; j++)
        {
            String name = as[j];
            if(descriptor == null)
                return false;
            com.google.protobuf.Descriptors.FieldDescriptor field = descriptor.findFieldByName(name);
            if(field == null)
                return false;
            if(!field.isRepeated() && field.getJavaType() == com.google.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE)
                descriptor = field.getMessageType();
            else
                descriptor = null;
        }

        return true;
    }

    public static FieldMask normalize(FieldMask mask)
    {
        return (new FieldMaskTree(mask)).toFieldMask();
    }

    public static transient FieldMask union(FieldMask firstMask, FieldMask secondMask, FieldMask otherMasks[])
    {
        FieldMaskTree maskTree = (new FieldMaskTree(firstMask)).mergeFromFieldMask(secondMask);
        FieldMask afieldmask[] = otherMasks;
        int i = afieldmask.length;
        for(int j = 0; j < i; j++)
        {
            FieldMask mask = afieldmask[j];
            maskTree.mergeFromFieldMask(mask);
        }

        return maskTree.toFieldMask();
    }

    public static transient FieldMask subtract(FieldMask firstMask, FieldMask secondMask, FieldMask otherMasks[])
    {
        FieldMaskTree maskTree = (new FieldMaskTree(firstMask)).removeFromFieldMask(secondMask);
        FieldMask afieldmask[] = otherMasks;
        int i = afieldmask.length;
        for(int j = 0; j < i; j++)
        {
            FieldMask mask = afieldmask[j];
            maskTree.removeFromFieldMask(mask);
        }

        return maskTree.toFieldMask();
    }

    public static FieldMask intersection(FieldMask mask1, FieldMask mask2)
    {
        FieldMaskTree tree = new FieldMaskTree(mask1);
        FieldMaskTree result = new FieldMaskTree();
        String path;
        for(Iterator iterator = mask2.getPathsList().iterator(); iterator.hasNext(); tree.intersectFieldPath(path, result))
            path = (String)iterator.next();

        return result.toFieldMask();
    }

    public static void merge(FieldMask mask, Message source, com.google.protobuf.Message.Builder destination, MergeOptions options)
    {
        (new FieldMaskTree(mask)).merge(source, destination, options);
    }

    public static void merge(FieldMask mask, Message source, com.google.protobuf.Message.Builder destination)
    {
        merge(mask, source, destination, new MergeOptions());
    }

    public static Message trim(FieldMask mask, Message source)
    {
        com.google.protobuf.Message.Builder destination = source.newBuilderForType();
        merge(mask, source, destination);
        return destination.build();
    }

    private static final String FIELD_PATH_SEPARATOR = ",";
    private static final String FIELD_PATH_SEPARATOR_REGEX = ",";
    private static final String FIELD_SEPARATOR_REGEX = "\\.";
}
