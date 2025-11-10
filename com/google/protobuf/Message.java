// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Message.java

package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;

// Referenced classes of package com.google.protobuf:
//            MessageLite, MessageOrBuilder, Parser, InvalidProtocolBufferException, 
//            Descriptors, CodedInputStream, ExtensionRegistryLite, UnknownFieldSet, 
//            ByteString

public interface Message
    extends MessageLite, MessageOrBuilder
{
    public static interface Builder
        extends MessageLite.Builder, MessageOrBuilder
    {

        public abstract Builder clear();

        public abstract Builder mergeFrom(Message message);

        public abstract Message build();

        public abstract Message buildPartial();

        public abstract Builder clone();

        public abstract Builder mergeFrom(CodedInputStream codedinputstream)
            throws IOException;

        public abstract Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
            throws IOException;

        public abstract Descriptors.Descriptor getDescriptorForType();

        public abstract Builder newBuilderForField(Descriptors.FieldDescriptor fielddescriptor);

        public abstract Builder getFieldBuilder(Descriptors.FieldDescriptor fielddescriptor);

        public abstract Builder getRepeatedFieldBuilder(Descriptors.FieldDescriptor fielddescriptor, int i);

        public abstract Builder setField(Descriptors.FieldDescriptor fielddescriptor, Object obj);

        public abstract Builder clearField(Descriptors.FieldDescriptor fielddescriptor);

        public abstract Builder clearOneof(Descriptors.OneofDescriptor oneofdescriptor);

        public abstract Builder setRepeatedField(Descriptors.FieldDescriptor fielddescriptor, int i, Object obj);

        public abstract Builder addRepeatedField(Descriptors.FieldDescriptor fielddescriptor, Object obj);

        public abstract Builder setUnknownFields(UnknownFieldSet unknownfieldset);

        public abstract Builder mergeUnknownFields(UnknownFieldSet unknownfieldset);

        public abstract Builder mergeFrom(ByteString bytestring)
            throws InvalidProtocolBufferException;

        public abstract Builder mergeFrom(ByteString bytestring, ExtensionRegistryLite extensionregistrylite)
            throws InvalidProtocolBufferException;

        public abstract Builder mergeFrom(byte abyte0[])
            throws InvalidProtocolBufferException;

        public abstract Builder mergeFrom(byte abyte0[], int i, int j)
            throws InvalidProtocolBufferException;

        public abstract Builder mergeFrom(byte abyte0[], ExtensionRegistryLite extensionregistrylite)
            throws InvalidProtocolBufferException;

        public abstract Builder mergeFrom(byte abyte0[], int i, int j, ExtensionRegistryLite extensionregistrylite)
            throws InvalidProtocolBufferException;

        public abstract Builder mergeFrom(InputStream inputstream)
            throws IOException;

        public abstract Builder mergeFrom(InputStream inputstream, ExtensionRegistryLite extensionregistrylite)
            throws IOException;

        public abstract boolean mergeDelimitedFrom(InputStream inputstream)
            throws IOException;

        public abstract boolean mergeDelimitedFrom(InputStream inputstream, ExtensionRegistryLite extensionregistrylite)
            throws IOException;
    }


    public abstract Parser getParserForType();

    public abstract boolean equals(Object obj);

    public abstract int hashCode();

    public abstract String toString();

    public abstract Builder newBuilderForType();

    public abstract Builder toBuilder();
}
