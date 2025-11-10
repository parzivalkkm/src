// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TextFormatParseInfoTree.java

package com.google.protobuf;

import java.util.*;

// Referenced classes of package com.google.protobuf:
//            TextFormatParseLocation, Descriptors

public class TextFormatParseInfoTree
{
    public static class Builder
    {

        public Builder setLocation(Descriptors.FieldDescriptor fieldDescriptor, TextFormatParseLocation location)
        {
            List fieldLocations = (List)locationsFromField.get(fieldDescriptor);
            if(fieldLocations == null)
            {
                fieldLocations = new ArrayList();
                locationsFromField.put(fieldDescriptor, fieldLocations);
            }
            fieldLocations.add(location);
            return this;
        }

        public Builder getBuilderForSubMessageField(Descriptors.FieldDescriptor fieldDescriptor)
        {
            List submessageBuilders = (List)subtreeBuildersFromField.get(fieldDescriptor);
            if(submessageBuilders == null)
            {
                submessageBuilders = new ArrayList();
                subtreeBuildersFromField.put(fieldDescriptor, submessageBuilders);
            }
            Builder subtreeBuilder = new Builder();
            submessageBuilders.add(subtreeBuilder);
            return subtreeBuilder;
        }

        public TextFormatParseInfoTree build()
        {
            return new TextFormatParseInfoTree(locationsFromField, subtreeBuildersFromField);
        }

        private Map locationsFromField;
        private Map subtreeBuildersFromField;

        private Builder()
        {
            locationsFromField = new HashMap();
            subtreeBuildersFromField = new HashMap();
        }

    }


    private TextFormatParseInfoTree(Map locationsFromField, Map subtreeBuildersFromField)
    {
        Map locs = new HashMap();
        java.util.Map.Entry kv;
        for(Iterator iterator = locationsFromField.entrySet().iterator(); iterator.hasNext(); locs.put(kv.getKey(), Collections.unmodifiableList((List)kv.getValue())))
            kv = (java.util.Map.Entry)iterator.next();

        this.locationsFromField = Collections.unmodifiableMap(locs);
        Map subs = new HashMap();
        java.util.Map.Entry kv;
        List submessagesOfField;
        for(Iterator iterator1 = subtreeBuildersFromField.entrySet().iterator(); iterator1.hasNext(); subs.put(kv.getKey(), Collections.unmodifiableList(submessagesOfField)))
        {
            kv = (java.util.Map.Entry)iterator1.next();
            submessagesOfField = new ArrayList();
            Builder subBuilder;
            for(Iterator iterator2 = ((List)kv.getValue()).iterator(); iterator2.hasNext(); submessagesOfField.add(subBuilder.build()))
                subBuilder = (Builder)iterator2.next();

        }

        subtreesFromField = Collections.unmodifiableMap(subs);
    }

    public List getLocations(Descriptors.FieldDescriptor fieldDescriptor)
    {
        List result = (List)locationsFromField.get(fieldDescriptor);
        return result != null ? result : Collections.emptyList();
    }

    public TextFormatParseLocation getLocation(Descriptors.FieldDescriptor fieldDescriptor, int index)
    {
        return (TextFormatParseLocation)getFromList(getLocations(fieldDescriptor), index, fieldDescriptor);
    }

    public List getNestedTrees(Descriptors.FieldDescriptor fieldDescriptor)
    {
        List result = (List)subtreesFromField.get(fieldDescriptor);
        return result != null ? result : Collections.emptyList();
    }

    public TextFormatParseInfoTree getNestedTree(Descriptors.FieldDescriptor fieldDescriptor, int index)
    {
        return (TextFormatParseInfoTree)getFromList(getNestedTrees(fieldDescriptor), index, fieldDescriptor);
    }

    public static Builder builder()
    {
        return new Builder();
    }

    private static Object getFromList(List list, int index, Descriptors.FieldDescriptor fieldDescriptor)
    {
        if(index >= list.size() || index < 0)
            throw new IllegalArgumentException(String.format("Illegal index field: %s, index %d", new Object[] {
                fieldDescriptor != null ? fieldDescriptor.getName() : "<null>", Integer.valueOf(index)
            }));
        else
            return list.get(index);
    }


    private Map locationsFromField;
    Map subtreesFromField;
}
