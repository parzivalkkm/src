// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldMaskTree.java

package com.google.protobuf.util;

import com.google.common.base.Splitter;
import com.google.protobuf.*;
import java.util.*;
import java.util.logging.Logger;

// Referenced classes of package com.google.protobuf.util:
//            FieldMaskUtil

final class FieldMaskTree
{
    private static final class Node
    {

        final SortedMap children;

        private Node()
        {
            children = new TreeMap();
        }

    }


    FieldMaskTree()
    {
        root = new Node();
    }

    FieldMaskTree(FieldMask mask)
    {
        root = new Node();
        mergeFromFieldMask(mask);
    }

    public String toString()
    {
        return FieldMaskUtil.toString(toFieldMask());
    }

    FieldMaskTree addFieldPath(String path)
    {
        String parts[] = path.split("\\.");
        if(parts.length == 0)
            return this;
        Node node = root;
        boolean createNewBranch = false;
        String as[] = parts;
        int i = as.length;
        for(int j = 0; j < i; j++)
        {
            String part = as[j];
            if(!createNewBranch && node != root && node.children.isEmpty())
                return this;
            if(node.children.containsKey(part))
            {
                node = (Node)node.children.get(part);
            } else
            {
                createNewBranch = true;
                Node tmp = new Node();
                node.children.put(part, tmp);
                node = tmp;
            }
        }

        node.children.clear();
        return this;
    }

    FieldMaskTree mergeFromFieldMask(FieldMask mask)
    {
        String path;
        for(Iterator iterator = mask.getPathsList().iterator(); iterator.hasNext(); addFieldPath(path))
            path = (String)iterator.next();

        return this;
    }

    FieldMaskTree removeFieldPath(String path)
    {
        List parts = Splitter.onPattern("\\.").splitToList(path);
        if(parts.isEmpty())
        {
            return this;
        } else
        {
            removeFieldPath(root, parts, 0);
            return this;
        }
    }

    private static boolean removeFieldPath(Node node, List parts, int index)
    {
        String key = (String)parts.get(index);
        if(!node.children.containsKey(key))
            return false;
        if(index == parts.size() - 1)
        {
            node.children.remove(key);
            return node.children.isEmpty();
        }
        if(removeFieldPath((Node)node.children.get(key), parts, index + 1))
            node.children.remove(key);
        return node.children.isEmpty();
    }

    FieldMaskTree removeFromFieldMask(FieldMask mask)
    {
        String path;
        for(Iterator iterator = mask.getPathsList().iterator(); iterator.hasNext(); removeFieldPath(path))
            path = (String)iterator.next();

        return this;
    }

    FieldMask toFieldMask()
    {
        if(root.children.isEmpty())
        {
            return FieldMask.getDefaultInstance();
        } else
        {
            List paths = new ArrayList();
            getFieldPaths(root, "", paths);
            return FieldMask.newBuilder().addAllPaths(paths).build();
        }
    }

    private static void getFieldPaths(Node node, String path, List paths)
    {
        if(node.children.isEmpty())
        {
            paths.add(path);
            return;
        }
        java.util.Map.Entry entry;
        String childPath;
        for(Iterator iterator = node.children.entrySet().iterator(); iterator.hasNext(); getFieldPaths((Node)entry.getValue(), childPath, paths))
        {
            entry = (java.util.Map.Entry)iterator.next();
            childPath = path.isEmpty() ? (String)entry.getKey() : (new StringBuilder()).append(path).append(".").append((String)entry.getKey()).toString();
        }

    }

    void intersectFieldPath(String path, FieldMaskTree output)
    {
        if(root.children.isEmpty())
            return;
        String parts[] = path.split("\\.");
        if(parts.length == 0)
            return;
        Node node = root;
        String as[] = parts;
        int i = as.length;
        for(int j = 0; j < i; j++)
        {
            String part = as[j];
            if(node != root && node.children.isEmpty())
            {
                output.addFieldPath(path);
                return;
            }
            if(node.children.containsKey(part))
                node = (Node)node.children.get(part);
            else
                return;
        }

        List paths = new ArrayList();
        getFieldPaths(node, path, paths);
        String value;
        for(Iterator iterator = paths.iterator(); iterator.hasNext(); output.addFieldPath(value))
            value = (String)iterator.next();

    }

    void merge(Message source, com.google.protobuf.Message.Builder destination, FieldMaskUtil.MergeOptions options)
    {
        if(source.getDescriptorForType() != destination.getDescriptorForType())
            throw new IllegalArgumentException("Cannot merge messages of different types.");
        if(root.children.isEmpty())
        {
            return;
        } else
        {
            merge(root, source, destination, options);
            return;
        }
    }

    private static void merge(Node node, Message source, com.google.protobuf.Message.Builder destination, FieldMaskUtil.MergeOptions options)
    {
        if(source.getDescriptorForType() != destination.getDescriptorForType())
            throw new IllegalArgumentException(String.format("source (%s) and destination (%s) descriptor must be equal", new Object[] {
                source.getDescriptorForType().getFullName(), destination.getDescriptorForType().getFullName()
            }));
        com.google.protobuf.Descriptors.Descriptor descriptor = source.getDescriptorForType();
        Iterator iterator = node.children.entrySet().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            com.google.protobuf.Descriptors.FieldDescriptor field = descriptor.findFieldByName((String)entry.getKey());
            if(field == null)
                logger.warning((new StringBuilder()).append("Cannot find field \"").append((String)entry.getKey()).append("\" in message type ").append(descriptor.getFullName()).toString());
            else
            if(!((Node)entry.getValue()).children.isEmpty())
            {
                if(field.isRepeated() || field.getJavaType() != com.google.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE)
                    logger.warning((new StringBuilder()).append("Field \"").append(field.getFullName()).append("\" is not a singular message field and cannot have sub-fields.").toString());
                else
                if(source.hasField(field) || destination.hasField(field))
                {
                    com.google.protobuf.Message.Builder childBuilder = ((Message)destination.getField(field)).toBuilder();
                    merge((Node)entry.getValue(), (Message)source.getField(field), childBuilder, options);
                    destination.setField(field, childBuilder.buildPartial());
                }
            } else
            if(field.isRepeated())
            {
                if(options.replaceRepeatedFields())
                {
                    destination.setField(field, source.getField(field));
                } else
                {
                    Iterator iterator1 = ((List)source.getField(field)).iterator();
                    while(iterator1.hasNext()) 
                    {
                        Object element = iterator1.next();
                        destination.addRepeatedField(field, element);
                    }
                }
            } else
            if(field.getJavaType() == com.google.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE)
            {
                if(options.replaceMessageFields())
                {
                    if(!source.hasField(field))
                        destination.clearField(field);
                    else
                        destination.setField(field, source.getField(field));
                } else
                if(source.hasField(field))
                    destination.setField(field, ((Message)destination.getField(field)).toBuilder().mergeFrom((Message)source.getField(field)).build());
            } else
            if(source.hasField(field) || !options.replacePrimitiveFields())
                destination.setField(field, source.getField(field));
            else
                destination.clearField(field);
        } while(true);
    }

    private static final Logger logger = Logger.getLogger(com/google/protobuf/util/FieldMaskTree.getName());
    private static final String FIELD_PATH_SEPARATOR_REGEX = "\\.";
    private final Node root;

}
