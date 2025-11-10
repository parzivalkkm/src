// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WrappersProto.java

package com.google.protobuf;

import java.util.List;

// Referenced classes of package com.google.protobuf:
//            Descriptors, GeneratedMessageV3, ExtensionRegistryLite, ExtensionRegistry

public final class WrappersProto
{

    private WrappersProto()
    {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionregistrylite)
    {
    }

    public static void registerAllExtensions(ExtensionRegistry registry)
    {
        registerAllExtensions(((ExtensionRegistryLite) (registry)));
    }

    public static Descriptors.FileDescriptor getDescriptor()
    {
        return descriptor;
    }

    static final Descriptors.Descriptor internal_static_google_protobuf_DoubleValue_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_google_protobuf_DoubleValue_fieldAccessorTable;
    static final Descriptors.Descriptor internal_static_google_protobuf_FloatValue_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_google_protobuf_FloatValue_fieldAccessorTable;
    static final Descriptors.Descriptor internal_static_google_protobuf_Int64Value_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_google_protobuf_Int64Value_fieldAccessorTable;
    static final Descriptors.Descriptor internal_static_google_protobuf_UInt64Value_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_google_protobuf_UInt64Value_fieldAccessorTable;
    static final Descriptors.Descriptor internal_static_google_protobuf_Int32Value_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_google_protobuf_Int32Value_fieldAccessorTable;
    static final Descriptors.Descriptor internal_static_google_protobuf_UInt32Value_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_google_protobuf_UInt32Value_fieldAccessorTable;
    static final Descriptors.Descriptor internal_static_google_protobuf_BoolValue_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_google_protobuf_BoolValue_fieldAccessorTable;
    static final Descriptors.Descriptor internal_static_google_protobuf_StringValue_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_google_protobuf_StringValue_fieldAccessorTable;
    static final Descriptors.Descriptor internal_static_google_protobuf_BytesValue_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_google_protobuf_BytesValue_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor;

    static 
    {
        String descriptorData[] = {
            "\n\036google/protobuf/wrappers.proto\022\017google.protobuf\"\034\n\013DoubleValue\022\r\n\005value\030\001 \001(\001\"\033\n\nFloatValue\022\r\n\005value\030\001 \001(\002\"\033\n\nInt64Value\022\r\n\005value\030\001 \001(\003\"\034\n\013UInt64Value\022\r\n\005value\030\001 \001(\004\"\033\n\nInt32Value\022\r\n\005value\030\001 \001(\005\"\034\n\013UInt32Value\022\r\n\005value\030\001 \001(\r\"\032\n\tBoolValue\022\r\n\005value\030\001 \001(\b\"\034\n\013StringValue\022\r\n\005value\030\001 \001(\t\"\033\n\nBytesValue\022\r\n\005value\030\001 \001(\fB\203\001\n\023com.google.protobufB\rWrappersProtoP\001Z1google.golang.org/protobuf/types/known/wrapperspb\370\001\001\242\002\003GPB\252\002\036Google.Protobuf.WellKnownTypesb\006proto3"
        };
        descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(descriptorData, new Descriptors.FileDescriptor[0]);
        internal_static_google_protobuf_DoubleValue_descriptor = (Descriptors.Descriptor)getDescriptor().getMessageTypes().get(0);
        internal_static_google_protobuf_DoubleValue_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_google_protobuf_DoubleValue_descriptor, new String[] {
            "Value"
        });
        internal_static_google_protobuf_FloatValue_descriptor = (Descriptors.Descriptor)getDescriptor().getMessageTypes().get(1);
        internal_static_google_protobuf_FloatValue_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_google_protobuf_FloatValue_descriptor, new String[] {
            "Value"
        });
        internal_static_google_protobuf_Int64Value_descriptor = (Descriptors.Descriptor)getDescriptor().getMessageTypes().get(2);
        internal_static_google_protobuf_Int64Value_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_google_protobuf_Int64Value_descriptor, new String[] {
            "Value"
        });
        internal_static_google_protobuf_UInt64Value_descriptor = (Descriptors.Descriptor)getDescriptor().getMessageTypes().get(3);
        internal_static_google_protobuf_UInt64Value_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_google_protobuf_UInt64Value_descriptor, new String[] {
            "Value"
        });
        internal_static_google_protobuf_Int32Value_descriptor = (Descriptors.Descriptor)getDescriptor().getMessageTypes().get(4);
        internal_static_google_protobuf_Int32Value_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_google_protobuf_Int32Value_descriptor, new String[] {
            "Value"
        });
        internal_static_google_protobuf_UInt32Value_descriptor = (Descriptors.Descriptor)getDescriptor().getMessageTypes().get(5);
        internal_static_google_protobuf_UInt32Value_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_google_protobuf_UInt32Value_descriptor, new String[] {
            "Value"
        });
        internal_static_google_protobuf_BoolValue_descriptor = (Descriptors.Descriptor)getDescriptor().getMessageTypes().get(6);
        internal_static_google_protobuf_BoolValue_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_google_protobuf_BoolValue_descriptor, new String[] {
            "Value"
        });
        internal_static_google_protobuf_StringValue_descriptor = (Descriptors.Descriptor)getDescriptor().getMessageTypes().get(7);
        internal_static_google_protobuf_StringValue_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_google_protobuf_StringValue_descriptor, new String[] {
            "Value"
        });
        internal_static_google_protobuf_BytesValue_descriptor = (Descriptors.Descriptor)getDescriptor().getMessageTypes().get(8);
        internal_static_google_protobuf_BytesValue_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_google_protobuf_BytesValue_descriptor, new String[] {
            "Value"
        });
    }
}
