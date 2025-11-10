// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EmptyProto.java

package com.google.protobuf;

import java.util.List;

// Referenced classes of package com.google.protobuf:
//            Descriptors, GeneratedMessageV3, ExtensionRegistryLite, ExtensionRegistry

public final class EmptyProto
{

    private EmptyProto()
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

    static final Descriptors.Descriptor internal_static_google_protobuf_Empty_descriptor;
    static final GeneratedMessageV3.FieldAccessorTable internal_static_google_protobuf_Empty_fieldAccessorTable;
    private static Descriptors.FileDescriptor descriptor;

    static 
    {
        String descriptorData[] = {
            "\n\033google/protobuf/empty.proto\022\017google.protobuf\"\007\n\005EmptyB}\n\023com.google.protobufB\nEmptyProtoP\001Z.google.golang.org/protobuf/types/known/emptypb\370\001\001\242\002\003GPB\252\002\036Google.Protobuf.WellKnownTypesb\006proto3"
        };
        descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(descriptorData, new Descriptors.FileDescriptor[0]);
        internal_static_google_protobuf_Empty_descriptor = (Descriptors.Descriptor)getDescriptor().getMessageTypes().get(0);
        internal_static_google_protobuf_Empty_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_google_protobuf_Empty_descriptor, new String[0]);
    }
}
