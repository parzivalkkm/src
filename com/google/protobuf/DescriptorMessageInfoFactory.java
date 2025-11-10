// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DescriptorMessageInfoFactory.java

package com.google.protobuf;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

// Referenced classes of package com.google.protobuf:
//            GeneratedMessageV3, Message, ByteString, MessageInfoFactory, 
//            FieldType, StructuralMessageInfo, ProtoSyntax, Descriptors, 
//            SchemaUtil, FieldInfo, JavaType, Internal, 
//            DescriptorProtos, MessageInfo, OneofInfo

final class DescriptorMessageInfoFactory
    implements MessageInfoFactory
{
    private static final class OneofState
    {

        OneofInfo getOneof(Class messageType, Descriptors.OneofDescriptor desc)
        {
            int index = desc.getIndex();
            if(index >= oneofs.length)
                oneofs = (OneofInfo[])Arrays.copyOf(oneofs, index * 2);
            OneofInfo info = oneofs[index];
            if(info == null)
            {
                info = newInfo(messageType, desc);
                oneofs[index] = info;
            }
            return info;
        }

        private static OneofInfo newInfo(Class messageType, Descriptors.OneofDescriptor desc)
        {
            String camelCase = DescriptorMessageInfoFactory.snakeCaseToLowerCamelCase(desc.getName());
            String valueFieldName = (new StringBuilder()).append(camelCase).append("_").toString();
            String caseFieldName = (new StringBuilder()).append(camelCase).append("Case_").toString();
            return new OneofInfo(desc.getIndex(), DescriptorMessageInfoFactory.field(messageType, caseFieldName), DescriptorMessageInfoFactory.field(messageType, valueFieldName));
        }

        private OneofInfo oneofs[];

        private OneofState()
        {
            oneofs = new OneofInfo[2];
        }

    }

    static class IsInitializedCheckAnalyzer
    {
        private static class StronglyConnectedComponent
        {

            final List messages;
            boolean needsIsInitializedCheck;

            private StronglyConnectedComponent()
            {
                messages = new ArrayList();
                needsIsInitializedCheck = false;
            }

        }

        private static class Node
        {

            final Descriptors.Descriptor descriptor;
            final int index;
            int lowLink;
            StronglyConnectedComponent component;

            Node(Descriptors.Descriptor descriptor, int index)
            {
                this.descriptor = descriptor;
                this.index = index;
                lowLink = index;
                component = null;
            }
        }


        public boolean needsIsInitializedCheck(Descriptors.Descriptor descriptor)
        {
            Boolean cachedValue = (Boolean)resultCache.get(descriptor);
            if(cachedValue != null)
                return cachedValue.booleanValue();
            IsInitializedCheckAnalyzer isinitializedcheckanalyzer = this;
            JVM INSTR monitorenter ;
            Boolean cachedValue = (Boolean)resultCache.get(descriptor);
            if(cachedValue != null)
                return cachedValue.booleanValue();
            dfs(descriptor).component.needsIsInitializedCheck;
            isinitializedcheckanalyzer;
            JVM INSTR monitorexit ;
            return;
            Exception exception;
            exception;
            throw exception;
        }

        private Node dfs(Descriptors.Descriptor descriptor)
        {
            Node result = new Node(descriptor, index++);
            stack.push(result);
            nodeCache.put(descriptor, result);
            Iterator iterator = descriptor.getFields().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Descriptors.FieldDescriptor field = (Descriptors.FieldDescriptor)iterator.next();
                if(field.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE)
                {
                    Node child = (Node)nodeCache.get(field.getMessageType());
                    if(child == null)
                    {
                        child = dfs(field.getMessageType());
                        result.lowLink = Math.min(result.lowLink, child.lowLink);
                    } else
                    if(child.component == null)
                        result.lowLink = Math.min(result.lowLink, child.lowLink);
                }
            } while(true);
            if(result.index == result.lowLink)
            {
                StronglyConnectedComponent component = new StronglyConnectedComponent();
                Node node;
                do
                {
                    node = (Node)stack.pop();
                    node.component = component;
                    component.messages.add(node.descriptor);
                } while(node != result);
                analyze(component);
            }
            return result;
        }

        private void analyze(StronglyConnectedComponent component)
        {
            boolean needsIsInitializedCheck;
            Iterator iterator;
            needsIsInitializedCheck = false;
            iterator = component.messages.iterator();
_L2:
            Iterator iterator2;
            if(!iterator.hasNext())
                break MISSING_BLOCK_LABEL_153;
            Descriptors.Descriptor descriptor = (Descriptors.Descriptor)iterator.next();
            if(descriptor.isExtendable())
            {
                needsIsInitializedCheck = true;
                break MISSING_BLOCK_LABEL_153;
            }
            iterator2 = descriptor.getFields().iterator();
_L4:
            if(!iterator2.hasNext()) goto _L2; else goto _L1
_L1:
            Descriptors.FieldDescriptor field;
            field = (Descriptors.FieldDescriptor)iterator2.next();
            if(field.isRequired())
            {
                needsIsInitializedCheck = true;
                break MISSING_BLOCK_LABEL_153;
            }
            if(field.getJavaType() != Descriptors.FieldDescriptor.JavaType.MESSAGE) goto _L4; else goto _L3
_L3:
            Node node = (Node)nodeCache.get(field.getMessageType());
            if(node.component == component || !node.component.needsIsInitializedCheck) goto _L4; else goto _L5
_L5:
            needsIsInitializedCheck = true;
            component.needsIsInitializedCheck = needsIsInitializedCheck;
            Descriptors.Descriptor descriptor;
            for(Iterator iterator1 = component.messages.iterator(); iterator1.hasNext(); resultCache.put(descriptor, Boolean.valueOf(component.needsIsInitializedCheck)))
                descriptor = (Descriptors.Descriptor)iterator1.next();

            return;
        }

        private final Map resultCache = new ConcurrentHashMap();
        private int index;
        private final Stack stack = new Stack();
        private final Map nodeCache = new HashMap();

        IsInitializedCheckAnalyzer()
        {
            index = 0;
        }
    }


    private DescriptorMessageInfoFactory()
    {
    }

    public static DescriptorMessageInfoFactory getInstance()
    {
        return instance;
    }

    public boolean isSupported(Class messageType)
    {
        return com/google/protobuf/GeneratedMessageV3.isAssignableFrom(messageType);
    }

    public MessageInfo messageInfoFor(Class messageType)
    {
        if(!com/google/protobuf/GeneratedMessageV3.isAssignableFrom(messageType))
            throw new IllegalArgumentException((new StringBuilder()).append("Unsupported message type: ").append(messageType.getName()).toString());
        else
            return convert(messageType, descriptorForType(messageType));
    }

    private static Message getDefaultInstance(Class messageType)
    {
        try
        {
            Method method = messageType.getDeclaredMethod("getDefaultInstance", new Class[0]);
            return (Message)method.invoke(null, new Object[0]);
        }
        catch(Exception e)
        {
            throw new IllegalArgumentException((new StringBuilder()).append("Unable to get default instance for message class ").append(messageType.getName()).toString(), e);
        }
    }

    private static Descriptors.Descriptor descriptorForType(Class messageType)
    {
        return getDefaultInstance(messageType).getDescriptorForType();
    }

    private static MessageInfo convert(Class messageType, Descriptors.Descriptor messageDescriptor)
    {
        static class _cls3
        {

            static final int $SwitchMap$com$google$protobuf$Descriptors$FileDescriptor$Syntax[];
            static final int $SwitchMap$com$google$protobuf$JavaType[];
            static final int $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[];

            static 
            {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type = new int[Descriptors.FieldDescriptor.Type.values().length];
                try
                {
                    $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.BOOL.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.BYTES.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.DOUBLE.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.ENUM.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.FIXED32.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
                try
                {
                    $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.FIXED64.ordinal()] = 6;
                }
                catch(NoSuchFieldError nosuchfielderror5) { }
                try
                {
                    $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.FLOAT.ordinal()] = 7;
                }
                catch(NoSuchFieldError nosuchfielderror6) { }
                try
                {
                    $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.GROUP.ordinal()] = 8;
                }
                catch(NoSuchFieldError nosuchfielderror7) { }
                try
                {
                    $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.INT32.ordinal()] = 9;
                }
                catch(NoSuchFieldError nosuchfielderror8) { }
                try
                {
                    $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.INT64.ordinal()] = 10;
                }
                catch(NoSuchFieldError nosuchfielderror9) { }
                try
                {
                    $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.MESSAGE.ordinal()] = 11;
                }
                catch(NoSuchFieldError nosuchfielderror10) { }
                try
                {
                    $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.SFIXED32.ordinal()] = 12;
                }
                catch(NoSuchFieldError nosuchfielderror11) { }
                try
                {
                    $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.SFIXED64.ordinal()] = 13;
                }
                catch(NoSuchFieldError nosuchfielderror12) { }
                try
                {
                    $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.SINT32.ordinal()] = 14;
                }
                catch(NoSuchFieldError nosuchfielderror13) { }
                try
                {
                    $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.SINT64.ordinal()] = 15;
                }
                catch(NoSuchFieldError nosuchfielderror14) { }
                try
                {
                    $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.STRING.ordinal()] = 16;
                }
                catch(NoSuchFieldError nosuchfielderror15) { }
                try
                {
                    $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.UINT32.ordinal()] = 17;
                }
                catch(NoSuchFieldError nosuchfielderror16) { }
                try
                {
                    $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.UINT64.ordinal()] = 18;
                }
                catch(NoSuchFieldError nosuchfielderror17) { }
                $SwitchMap$com$google$protobuf$JavaType = new int[com.google.protobuf.JavaType.values().length];
                try
                {
                    $SwitchMap$com$google$protobuf$JavaType[JavaType.BOOLEAN.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror18) { }
                try
                {
                    $SwitchMap$com$google$protobuf$JavaType[JavaType.BYTE_STRING.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror19) { }
                try
                {
                    $SwitchMap$com$google$protobuf$JavaType[JavaType.DOUBLE.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror20) { }
                try
                {
                    $SwitchMap$com$google$protobuf$JavaType[JavaType.FLOAT.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror21) { }
                try
                {
                    $SwitchMap$com$google$protobuf$JavaType[JavaType.ENUM.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror22) { }
                try
                {
                    $SwitchMap$com$google$protobuf$JavaType[JavaType.INT.ordinal()] = 6;
                }
                catch(NoSuchFieldError nosuchfielderror23) { }
                try
                {
                    $SwitchMap$com$google$protobuf$JavaType[JavaType.LONG.ordinal()] = 7;
                }
                catch(NoSuchFieldError nosuchfielderror24) { }
                try
                {
                    $SwitchMap$com$google$protobuf$JavaType[JavaType.STRING.ordinal()] = 8;
                }
                catch(NoSuchFieldError nosuchfielderror25) { }
                try
                {
                    $SwitchMap$com$google$protobuf$JavaType[JavaType.MESSAGE.ordinal()] = 9;
                }
                catch(NoSuchFieldError nosuchfielderror26) { }
                $SwitchMap$com$google$protobuf$Descriptors$FileDescriptor$Syntax = new int[Descriptors.FileDescriptor.Syntax.values().length];
                try
                {
                    $SwitchMap$com$google$protobuf$Descriptors$FileDescriptor$Syntax[Descriptors.FileDescriptor.Syntax.PROTO2.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror27) { }
                try
                {
                    $SwitchMap$com$google$protobuf$Descriptors$FileDescriptor$Syntax[Descriptors.FileDescriptor.Syntax.PROTO3.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror28) { }
            }
        }

        switch(_cls3..SwitchMap.com.google.protobuf.Descriptors.FileDescriptor.Syntax[messageDescriptor.getFile().getSyntax().ordinal()])
        {
        case 1: // '\001'
            return convertProto2(messageType, messageDescriptor);

        case 2: // '\002'
            return convertProto3(messageType, messageDescriptor);
        }
        throw new IllegalArgumentException((new StringBuilder()).append("Unsupported syntax: ").append(messageDescriptor.getFile().getSyntax()).toString());
    }

    private static boolean needsIsInitializedCheck(Descriptors.Descriptor descriptor)
    {
        return isInitializedCheckAnalyzer.needsIsInitializedCheck(descriptor);
    }

    private static StructuralMessageInfo convertProto2(Class messageType, Descriptors.Descriptor messageDescriptor)
    {
        List fieldDescriptors = messageDescriptor.getFields();
        StructuralMessageInfo.Builder builder = StructuralMessageInfo.newBuilder(fieldDescriptors.size());
        builder.withDefaultInstance(getDefaultInstance(messageType));
        builder.withSyntax(ProtoSyntax.PROTO2);
        builder.withMessageSetWireFormat(messageDescriptor.getOptions().getMessageSetWireFormat());
        OneofState oneofState = new OneofState();
        int bitFieldIndex = 0;
        int presenceMask = 1;
        Field bitField = null;
        for(int i = 0; i < fieldDescriptors.size(); i++)
        {
            Descriptors.FieldDescriptor fd = (Descriptors.FieldDescriptor)fieldDescriptors.get(i);
            boolean enforceUtf8 = fd.getFile().getOptions().getJavaStringCheckUtf8();
            Internal.EnumVerifier enumVerifier = null;
            if(fd.getJavaType() == Descriptors.FieldDescriptor.JavaType.ENUM)
                enumVerifier = new Internal.EnumVerifier(fd) {

                    public boolean isInRange(int number)
                    {
                        return fd.getEnumType().findValueByNumber(number) != null;
                    }

                    final Descriptors.FieldDescriptor val$fd;

            
            {
                fd = fielddescriptor;
                super();
            }
                }
;
            if(fd.getContainingOneof() != null)
            {
                builder.withField(buildOneofMember(messageType, fd, oneofState, enforceUtf8, enumVerifier));
            } else
            {
                Field field = field(messageType, fd);
                int number = fd.getNumber();
                FieldType type = getFieldType(fd);
                if(fd.isMapField())
                {
                    Descriptors.FieldDescriptor valueField = fd.getMessageType().findFieldByNumber(2);
                    if(valueField.getJavaType() == Descriptors.FieldDescriptor.JavaType.ENUM)
                        enumVerifier = new Internal.EnumVerifier(valueField) {

                            public boolean isInRange(int number)
                            {
                                return valueField.getEnumType().findValueByNumber(number) != null;
                            }

                            final Descriptors.FieldDescriptor val$valueField;

            
            {
                valueField = fielddescriptor;
                super();
            }
                        }
;
                    builder.withField(FieldInfo.forMapField(field, number, SchemaUtil.getMapDefaultEntry(messageType, fd.getName()), enumVerifier));
                    continue;
                }
                if(fd.isRepeated())
                {
                    if(enumVerifier != null)
                    {
                        if(fd.isPacked())
                            builder.withField(FieldInfo.forPackedFieldWithEnumVerifier(field, number, type, enumVerifier, cachedSizeField(messageType, fd)));
                        else
                            builder.withField(FieldInfo.forFieldWithEnumVerifier(field, number, type, enumVerifier));
                        continue;
                    }
                    if(fd.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE)
                    {
                        builder.withField(FieldInfo.forRepeatedMessageField(field, number, type, getTypeForRepeatedMessageField(messageType, fd)));
                        continue;
                    }
                    if(fd.isPacked())
                        builder.withField(FieldInfo.forPackedField(field, number, type, cachedSizeField(messageType, fd)));
                    else
                        builder.withField(FieldInfo.forField(field, number, type, enforceUtf8));
                    continue;
                }
                if(bitField == null)
                    bitField = bitField(messageType, bitFieldIndex);
                if(fd.isRequired())
                    builder.withField(FieldInfo.forProto2RequiredField(field, number, type, bitField, presenceMask, enforceUtf8, enumVerifier));
                else
                    builder.withField(FieldInfo.forProto2OptionalField(field, number, type, bitField, presenceMask, enforceUtf8, enumVerifier));
            }
            presenceMask <<= 1;
            if(presenceMask == 0)
            {
                bitField = null;
                presenceMask = 1;
                bitFieldIndex++;
            }
        }

        List fieldsToCheckIsInitialized = new ArrayList();
        for(int i = 0; i < fieldDescriptors.size(); i++)
        {
            Descriptors.FieldDescriptor fd = (Descriptors.FieldDescriptor)fieldDescriptors.get(i);
            if(fd.isRequired() || fd.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE && needsIsInitializedCheck(fd.getMessageType()))
                fieldsToCheckIsInitialized.add(Integer.valueOf(fd.getNumber()));
        }

        int numbers[] = new int[fieldsToCheckIsInitialized.size()];
        for(int i = 0; i < fieldsToCheckIsInitialized.size(); i++)
            numbers[i] = ((Integer)fieldsToCheckIsInitialized.get(i)).intValue();

        builder.withCheckInitialized(numbers);
        return builder.build();
    }

    private static StructuralMessageInfo convertProto3(Class messageType, Descriptors.Descriptor messageDescriptor)
    {
        List fieldDescriptors = messageDescriptor.getFields();
        StructuralMessageInfo.Builder builder = StructuralMessageInfo.newBuilder(fieldDescriptors.size());
        builder.withDefaultInstance(getDefaultInstance(messageType));
        builder.withSyntax(ProtoSyntax.PROTO3);
        OneofState oneofState = new OneofState();
        boolean enforceUtf8 = true;
        for(int i = 0; i < fieldDescriptors.size(); i++)
        {
            Descriptors.FieldDescriptor fd = (Descriptors.FieldDescriptor)fieldDescriptors.get(i);
            if(fd.getContainingOneof() != null && !fd.getContainingOneof().isSynthetic())
            {
                builder.withField(buildOneofMember(messageType, fd, oneofState, enforceUtf8, null));
                continue;
            }
            if(fd.isMapField())
            {
                builder.withField(FieldInfo.forMapField(field(messageType, fd), fd.getNumber(), SchemaUtil.getMapDefaultEntry(messageType, fd.getName()), null));
                continue;
            }
            if(fd.isRepeated() && fd.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE)
            {
                builder.withField(FieldInfo.forRepeatedMessageField(field(messageType, fd), fd.getNumber(), getFieldType(fd), getTypeForRepeatedMessageField(messageType, fd)));
                continue;
            }
            if(fd.isPacked())
                builder.withField(FieldInfo.forPackedField(field(messageType, fd), fd.getNumber(), getFieldType(fd), cachedSizeField(messageType, fd)));
            else
                builder.withField(FieldInfo.forField(field(messageType, fd), fd.getNumber(), getFieldType(fd), enforceUtf8));
        }

        return builder.build();
    }

    private static FieldInfo buildOneofMember(Class messageType, Descriptors.FieldDescriptor fd, OneofState oneofState, boolean enforceUtf8, Internal.EnumVerifier enumVerifier)
    {
        OneofInfo oneof = oneofState.getOneof(messageType, fd.getContainingOneof());
        FieldType type = getFieldType(fd);
        Class oneofStoredType = getOneofStoredType(messageType, fd, type);
        return FieldInfo.forOneofMemberField(fd.getNumber(), type, oneof, oneofStoredType, enforceUtf8, enumVerifier);
    }

    private static Class getOneofStoredType(Class messageType, Descriptors.FieldDescriptor fd, FieldType type)
    {
        switch(_cls3..SwitchMap.com.google.protobuf.JavaType[type.getJavaType().ordinal()])
        {
        case 1: // '\001'
            return java/lang/Boolean;

        case 2: // '\002'
            return com/google/protobuf/ByteString;

        case 3: // '\003'
            return java/lang/Double;

        case 4: // '\004'
            return java/lang/Float;

        case 5: // '\005'
        case 6: // '\006'
            return java/lang/Integer;

        case 7: // '\007'
            return java/lang/Long;

        case 8: // '\b'
            return java/lang/String;

        case 9: // '\t'
            return getOneofStoredTypeForMessage(messageType, fd);
        }
        throw new IllegalArgumentException((new StringBuilder()).append("Invalid type for oneof: ").append(type).toString());
    }

    private static FieldType getFieldType(Descriptors.FieldDescriptor fd)
    {
        switch(_cls3..SwitchMap.com.google.protobuf.Descriptors.FieldDescriptor.Type[fd.getType().ordinal()])
        {
        case 1: // '\001'
            if(!fd.isRepeated())
                return FieldType.BOOL;
            else
                return fd.isPacked() ? FieldType.BOOL_LIST_PACKED : FieldType.BOOL_LIST;

        case 2: // '\002'
            return fd.isRepeated() ? FieldType.BYTES_LIST : FieldType.BYTES;

        case 3: // '\003'
            if(!fd.isRepeated())
                return FieldType.DOUBLE;
            else
                return fd.isPacked() ? FieldType.DOUBLE_LIST_PACKED : FieldType.DOUBLE_LIST;

        case 4: // '\004'
            if(!fd.isRepeated())
                return FieldType.ENUM;
            else
                return fd.isPacked() ? FieldType.ENUM_LIST_PACKED : FieldType.ENUM_LIST;

        case 5: // '\005'
            if(!fd.isRepeated())
                return FieldType.FIXED32;
            else
                return fd.isPacked() ? FieldType.FIXED32_LIST_PACKED : FieldType.FIXED32_LIST;

        case 6: // '\006'
            if(!fd.isRepeated())
                return FieldType.FIXED64;
            else
                return fd.isPacked() ? FieldType.FIXED64_LIST_PACKED : FieldType.FIXED64_LIST;

        case 7: // '\007'
            if(!fd.isRepeated())
                return FieldType.FLOAT;
            else
                return fd.isPacked() ? FieldType.FLOAT_LIST_PACKED : FieldType.FLOAT_LIST;

        case 8: // '\b'
            return fd.isRepeated() ? FieldType.GROUP_LIST : FieldType.GROUP;

        case 9: // '\t'
            if(!fd.isRepeated())
                return FieldType.INT32;
            else
                return fd.isPacked() ? FieldType.INT32_LIST_PACKED : FieldType.INT32_LIST;

        case 10: // '\n'
            if(!fd.isRepeated())
                return FieldType.INT64;
            else
                return fd.isPacked() ? FieldType.INT64_LIST_PACKED : FieldType.INT64_LIST;

        case 11: // '\013'
            if(fd.isMapField())
                return FieldType.MAP;
            else
                return fd.isRepeated() ? FieldType.MESSAGE_LIST : FieldType.MESSAGE;

        case 12: // '\f'
            if(!fd.isRepeated())
                return FieldType.SFIXED32;
            else
                return fd.isPacked() ? FieldType.SFIXED32_LIST_PACKED : FieldType.SFIXED32_LIST;

        case 13: // '\r'
            if(!fd.isRepeated())
                return FieldType.SFIXED64;
            else
                return fd.isPacked() ? FieldType.SFIXED64_LIST_PACKED : FieldType.SFIXED64_LIST;

        case 14: // '\016'
            if(!fd.isRepeated())
                return FieldType.SINT32;
            else
                return fd.isPacked() ? FieldType.SINT32_LIST_PACKED : FieldType.SINT32_LIST;

        case 15: // '\017'
            if(!fd.isRepeated())
                return FieldType.SINT64;
            else
                return fd.isPacked() ? FieldType.SINT64_LIST_PACKED : FieldType.SINT64_LIST;

        case 16: // '\020'
            return fd.isRepeated() ? FieldType.STRING_LIST : FieldType.STRING;

        case 17: // '\021'
            if(!fd.isRepeated())
                return FieldType.UINT32;
            else
                return fd.isPacked() ? FieldType.UINT32_LIST_PACKED : FieldType.UINT32_LIST;

        case 18: // '\022'
            if(!fd.isRepeated())
                return FieldType.UINT64;
            else
                return fd.isPacked() ? FieldType.UINT64_LIST_PACKED : FieldType.UINT64_LIST;
        }
        throw new IllegalArgumentException((new StringBuilder()).append("Unsupported field type: ").append(fd.getType()).toString());
    }

    private static Field bitField(Class messageType, int index)
    {
        return field(messageType, (new StringBuilder()).append("bitField").append(index).append("_").toString());
    }

    private static Field field(Class messageType, Descriptors.FieldDescriptor fd)
    {
        return field(messageType, getFieldName(fd));
    }

    private static Field cachedSizeField(Class messageType, Descriptors.FieldDescriptor fd)
    {
        return field(messageType, getCachedSizeFieldName(fd));
    }

    private static Field field(Class messageType, String fieldName)
    {
        try
        {
            return messageType.getDeclaredField(fieldName);
        }
        catch(Exception e)
        {
            throw new IllegalArgumentException((new StringBuilder()).append("Unable to find field ").append(fieldName).append(" in message class ").append(messageType.getName()).toString());
        }
    }

    static String getFieldName(Descriptors.FieldDescriptor fd)
    {
        String name = fd.getType() != Descriptors.FieldDescriptor.Type.GROUP ? fd.getName() : fd.getMessageType().getName();
        String upperCamelCaseName = snakeCaseToUpperCamelCase(name);
        String suffix;
        if(specialFieldNames.contains(upperCamelCaseName))
            suffix = "__";
        else
            suffix = "_";
        return (new StringBuilder()).append(snakeCaseToLowerCamelCase(name)).append(suffix).toString();
    }

    private static String getCachedSizeFieldName(Descriptors.FieldDescriptor fd)
    {
        return (new StringBuilder()).append(snakeCaseToLowerCamelCase(fd.getName())).append("MemoizedSerializedSize").toString();
    }

    private static String snakeCaseToLowerCamelCase(String snakeCase)
    {
        return snakeCaseToCamelCase(snakeCase, false);
    }

    private static String snakeCaseToUpperCamelCase(String snakeCase)
    {
        return snakeCaseToCamelCase(snakeCase, true);
    }

    private static String snakeCaseToCamelCase(String snakeCase, boolean capFirst)
    {
        StringBuilder sb = new StringBuilder(snakeCase.length() + 1);
        boolean capNext = capFirst;
        for(int ctr = 0; ctr < snakeCase.length(); ctr++)
        {
            char next = snakeCase.charAt(ctr);
            if(next == '_')
            {
                capNext = true;
                continue;
            }
            if(Character.isDigit(next))
            {
                sb.append(next);
                capNext = true;
                continue;
            }
            if(capNext)
            {
                sb.append(Character.toUpperCase(next));
                capNext = false;
                continue;
            }
            if(ctr == 0)
                sb.append(Character.toLowerCase(next));
            else
                sb.append(next);
        }

        return sb.toString();
    }

    private static Class getOneofStoredTypeForMessage(Class messageType, Descriptors.FieldDescriptor fd)
    {
        try
        {
            String name = fd.getType() != Descriptors.FieldDescriptor.Type.GROUP ? fd.getName() : fd.getMessageType().getName();
            Method getter = messageType.getDeclaredMethod(getterForField(name), new Class[0]);
            return getter.getReturnType();
        }
        catch(Exception e)
        {
            throw new RuntimeException(e);
        }
    }

    private static Class getTypeForRepeatedMessageField(Class messageType, Descriptors.FieldDescriptor fd)
    {
        try
        {
            String name = fd.getType() != Descriptors.FieldDescriptor.Type.GROUP ? fd.getName() : fd.getMessageType().getName();
            Method getter = messageType.getDeclaredMethod(getterForField(name), new Class[] {
                Integer.TYPE
            });
            return getter.getReturnType();
        }
        catch(Exception e)
        {
            throw new RuntimeException(e);
        }
    }

    private static String getterForField(String snakeCase)
    {
        String camelCase = snakeCaseToLowerCamelCase(snakeCase);
        StringBuilder builder = new StringBuilder("get");
        builder.append(Character.toUpperCase(camelCase.charAt(0)));
        builder.append(camelCase.substring(1, camelCase.length()));
        return builder.toString();
    }

    private static final String GET_DEFAULT_INSTANCE_METHOD_NAME = "getDefaultInstance";
    private static final DescriptorMessageInfoFactory instance = new DescriptorMessageInfoFactory();
    private static final Set specialFieldNames = new HashSet(Arrays.asList(new String[] {
        "Class", "DefaultInstanceForType", "ParserForType", "SerializedSize", "AllFields", "DescriptorForType", "InitializationErrorString", "UnknownFields", "CachedSize"
    }));
    private static IsInitializedCheckAnalyzer isInitializedCheckAnalyzer = new IsInitializedCheckAnalyzer();



}
