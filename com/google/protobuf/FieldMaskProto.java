// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldMaskProto.java

package com.google.protobuf;

import java.util.List;

// Referenced classes of package com.google.protobuf:
//            Descriptors, GeneratedMessageV3, ExtensionRegistryLite, ExtensionRegistry

public final class FieldMaskProto
{

    private FieldMaskProto()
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

    static final Descriptors.Descriptor internal_static_google_protobuf_FieldMask_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_google_protobuf_FieldMask_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor;

    static 
    {
        String descriptorData[] = {
            "\n google/protobuf/field_mask.proto\022\017google.protobuf\"\032\n\tFieldMask\022\r\n\005paths\030\001 \003(\tB\205\001\n\023com.google.protobufB\016FieldMaskProtoP\001Z2google.golang.org/protobuf/types/known/fieldmaskpb\370\001\001\242\002\003GPB\252\002\036Google.Protobuf.WellKnownTypesb\006proto3"
        };
        descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(descriptorData, new Descriptors.FileDescriptor[0]);
        internal_static_google_protobuf_FieldMask_descriptor = (Descriptors.Descriptor)getDescriptor().getMessageTypes().get(0);
        internal_static_google_protobuf_FieldMask_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_google_protobuf_FieldMask_descriptor, new String[] {
            "Paths"
        });
    }
}
