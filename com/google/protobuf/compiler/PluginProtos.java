// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PluginProtos.java

package com.google.protobuf.compiler;

import com.google.protobuf.*;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.*;

public final class PluginProtos
{
    public static final class CodeGeneratorResponse extends GeneratedMessageV3
        implements CodeGeneratorResponseOrBuilder
    {
        public static final class Builder extends com.google.protobuf.GeneratedMessageV3.Builder
            implements CodeGeneratorResponseOrBuilder
        {

            public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
            {
                return PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorResponse_descriptor;
            }

            protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
            {
                return PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(com/google/protobuf/compiler/PluginProtos$CodeGeneratorResponse, com/google/protobuf/compiler/PluginProtos$CodeGeneratorResponse$Builder);
            }

            public Builder clear()
            {
                super.clear();
                error_ = "";
                bitField0_ = bitField0_ & -2;
                supportedFeatures_ = 0L;
                bitField0_ = bitField0_ & -3;
                if(fileBuilder_ == null)
                {
                    file_ = Collections.emptyList();
                } else
                {
                    file_ = null;
                    fileBuilder_.clear();
                }
                bitField0_ = bitField0_ & -5;
                return this;
            }

            public com.google.protobuf.Descriptors.Descriptor getDescriptorForType()
            {
                return PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorResponse_descriptor;
            }

            public CodeGeneratorResponse getDefaultInstanceForType()
            {
                return CodeGeneratorResponse.getDefaultInstance();
            }

            public CodeGeneratorResponse build()
            {
                CodeGeneratorResponse result = buildPartial();
                if(!result.isInitialized())
                    throw newUninitializedMessageException(result);
                else
                    return result;
            }

            public CodeGeneratorResponse buildPartial()
            {
                CodeGeneratorResponse result = new CodeGeneratorResponse(this);
                int from_bitField0_ = bitField0_;
                int to_bitField0_ = 0;
                if((from_bitField0_ & 1) != 0)
                    to_bitField0_ |= 1;
                result.error_ = error_;
                if((from_bitField0_ & 2) != 0)
                {
                    result.supportedFeatures_ = supportedFeatures_;
                    to_bitField0_ |= 2;
                }
                if(fileBuilder_ == null)
                {
                    if((bitField0_ & 4) != 0)
                    {
                        file_ = Collections.unmodifiableList(file_);
                        bitField0_ = bitField0_ & -5;
                    }
                    result.file_ = file_;
                } else
                {
                    result.file_ = fileBuilder_.build();
                }
                result.bitField0_ = to_bitField0_;
                onBuilt();
                return result;
            }

            public Builder clone()
            {
                return (Builder)super.clone();
            }

            public Builder setField(com.google.protobuf.Descriptors.FieldDescriptor field, Object value)
            {
                return (Builder)super.setField(field, value);
            }

            public Builder clearField(com.google.protobuf.Descriptors.FieldDescriptor field)
            {
                return (Builder)super.clearField(field);
            }

            public Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneof)
            {
                return (Builder)super.clearOneof(oneof);
            }

            public Builder setRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor field, int index, Object value)
            {
                return (Builder)super.setRepeatedField(field, index, value);
            }

            public Builder addRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor field, Object value)
            {
                return (Builder)super.addRepeatedField(field, value);
            }

            public Builder mergeFrom(Message other)
            {
                if(other instanceof CodeGeneratorResponse)
                {
                    return mergeFrom((CodeGeneratorResponse)other);
                } else
                {
                    super.mergeFrom(other);
                    return this;
                }
            }

            public Builder mergeFrom(CodeGeneratorResponse other)
            {
                if(other == CodeGeneratorResponse.getDefaultInstance())
                    return this;
                if(other.hasError())
                {
                    bitField0_ |= 1;
                    error_ = other.error_;
                    onChanged();
                }
                if(other.hasSupportedFeatures())
                    setSupportedFeatures(other.getSupportedFeatures());
                if(fileBuilder_ == null)
                {
                    if(!other.file_.isEmpty())
                    {
                        if(file_.isEmpty())
                        {
                            file_ = other.file_;
                            bitField0_ = bitField0_ & -5;
                        } else
                        {
                            ensureFileIsMutable();
                            file_.addAll(other.file_);
                        }
                        onChanged();
                    }
                } else
                if(!other.file_.isEmpty())
                    if(fileBuilder_.isEmpty())
                    {
                        fileBuilder_.dispose();
                        fileBuilder_ = null;
                        file_ = other.file_;
                        bitField0_ = bitField0_ & -5;
                        fileBuilder_ = Builder ? getFileFieldBuilder() : null;
                    } else
                    {
                        fileBuilder_.addAllMessages(other.file_);
                    }
                mergeUnknownFields(other.getUnknownFields());
                onChanged();
                return this;
            }

            public final boolean isInitialized()
            {
                return true;
            }

            public Builder mergeFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                throws IOException
            {
                if(extensionRegistry == null)
                    throw new NullPointerException();
                try
                {
                    boolean done = false;
                    do
                    {
                        if(done)
                            break;
                        int tag = input.readTag();
                        switch(tag)
                        {
                        case 0: // '\0'
                            done = true;
                            break;

                        case 10: // '\n'
                            error_ = input.readBytes();
                            bitField0_ |= 1;
                            break;

                        case 16: // '\020'
                            supportedFeatures_ = input.readUInt64();
                            bitField0_ |= 2;
                            break;

                        case 122: // 'z'
                            File m = (File)input.readMessage(File.PARSER, extensionRegistry);
                            if(fileBuilder_ == null)
                            {
                                ensureFileIsMutable();
                                file_.add(m);
                            } else
                            {
                                fileBuilder_.addMessage(m);
                            }
                            break;

                        default:
                            if(!super.parseUnknownField(input, extensionRegistry, tag))
                                done = true;
                            break;
                        }
                    } while(true);
                }
                catch(InvalidProtocolBufferException e)
                {
                    throw e.unwrapIOException();
                }
                onChanged();
                break MISSING_BLOCK_LABEL_205;
                Exception exception;
                exception;
                onChanged();
                throw exception;
                return this;
            }

            public boolean hasError()
            {
                return (bitField0_ & 1) != 0;
            }

            public String getError()
            {
                Object ref = error_;
                if(!(ref instanceof String))
                {
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    if(bs.isValidUtf8())
                        error_ = s;
                    return s;
                } else
                {
                    return (String)ref;
                }
            }

            public ByteString getErrorBytes()
            {
                Object ref = error_;
                if(ref instanceof String)
                {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    error_ = b;
                    return b;
                } else
                {
                    return (ByteString)ref;
                }
            }

            public Builder setError(String value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    bitField0_ |= 1;
                    error_ = value;
                    onChanged();
                    return this;
                }
            }

            public Builder clearError()
            {
                bitField0_ = bitField0_ & -2;
                error_ = CodeGeneratorResponse.getDefaultInstance().getError();
                onChanged();
                return this;
            }

            public Builder setErrorBytes(ByteString value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    bitField0_ |= 1;
                    error_ = value;
                    onChanged();
                    return this;
                }
            }

            public boolean hasSupportedFeatures()
            {
                return (bitField0_ & 2) != 0;
            }

            public long getSupportedFeatures()
            {
                return supportedFeatures_;
            }

            public Builder setSupportedFeatures(long value)
            {
                bitField0_ |= 2;
                supportedFeatures_ = value;
                onChanged();
                return this;
            }

            public Builder clearSupportedFeatures()
            {
                bitField0_ = bitField0_ & -3;
                supportedFeatures_ = 0L;
                onChanged();
                return this;
            }

            private void ensureFileIsMutable()
            {
                if((bitField0_ & 4) == 0)
                {
                    file_ = new ArrayList(file_);
                    bitField0_ |= 4;
                }
            }

            public List getFileList()
            {
                if(fileBuilder_ == null)
                    return Collections.unmodifiableList(file_);
                else
                    return fileBuilder_.getMessageList();
            }

            public int getFileCount()
            {
                if(fileBuilder_ == null)
                    return file_.size();
                else
                    return fileBuilder_.getCount();
            }

            public File getFile(int index)
            {
                if(fileBuilder_ == null)
                    return (File)file_.get(index);
                else
                    return (File)fileBuilder_.getMessage(index);
            }

            public Builder setFile(int index, File value)
            {
                if(fileBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureFileIsMutable();
                    file_.set(index, value);
                    onChanged();
                } else
                {
                    fileBuilder_.setMessage(index, value);
                }
                return this;
            }

            public Builder setFile(int index, File.Builder builderForValue)
            {
                if(fileBuilder_ == null)
                {
                    ensureFileIsMutable();
                    file_.set(index, builderForValue.build());
                    onChanged();
                } else
                {
                    fileBuilder_.setMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addFile(File value)
            {
                if(fileBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureFileIsMutable();
                    file_.add(value);
                    onChanged();
                } else
                {
                    fileBuilder_.addMessage(value);
                }
                return this;
            }

            public Builder addFile(int index, File value)
            {
                if(fileBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureFileIsMutable();
                    file_.add(index, value);
                    onChanged();
                } else
                {
                    fileBuilder_.addMessage(index, value);
                }
                return this;
            }

            public Builder addFile(File.Builder builderForValue)
            {
                if(fileBuilder_ == null)
                {
                    ensureFileIsMutable();
                    file_.add(builderForValue.build());
                    onChanged();
                } else
                {
                    fileBuilder_.addMessage(builderForValue.build());
                }
                return this;
            }

            public Builder addFile(int index, File.Builder builderForValue)
            {
                if(fileBuilder_ == null)
                {
                    ensureFileIsMutable();
                    file_.add(index, builderForValue.build());
                    onChanged();
                } else
                {
                    fileBuilder_.addMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addAllFile(Iterable values)
            {
                if(fileBuilder_ == null)
                {
                    ensureFileIsMutable();
                    com.google.protobuf.AbstractMessageLite.Builder.addAll(values, file_);
                    onChanged();
                } else
                {
                    fileBuilder_.addAllMessages(values);
                }
                return this;
            }

            public Builder clearFile()
            {
                if(fileBuilder_ == null)
                {
                    file_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -5;
                    onChanged();
                } else
                {
                    fileBuilder_.clear();
                }
                return this;
            }

            public Builder removeFile(int index)
            {
                if(fileBuilder_ == null)
                {
                    ensureFileIsMutable();
                    file_.remove(index);
                    onChanged();
                } else
                {
                    fileBuilder_.remove(index);
                }
                return this;
            }

            public File.Builder getFileBuilder(int index)
            {
                return (File.Builder)getFileFieldBuilder().getBuilder(index);
            }

            public FileOrBuilder getFileOrBuilder(int index)
            {
                if(fileBuilder_ == null)
                    return (FileOrBuilder)file_.get(index);
                else
                    return (FileOrBuilder)fileBuilder_.getMessageOrBuilder(index);
            }

            public List getFileOrBuilderList()
            {
                if(fileBuilder_ != null)
                    return fileBuilder_.getMessageOrBuilderList();
                else
                    return Collections.unmodifiableList(file_);
            }

            public File.Builder addFileBuilder()
            {
                return (File.Builder)getFileFieldBuilder().addBuilder(File.getDefaultInstance());
            }

            public File.Builder addFileBuilder(int index)
            {
                return (File.Builder)getFileFieldBuilder().addBuilder(index, File.getDefaultInstance());
            }

            public List getFileBuilderList()
            {
                return getFileFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3 getFileFieldBuilder()
            {
                if(fileBuilder_ == null)
                {
                    fileBuilder_ = new RepeatedFieldBuilderV3(file_, (bitField0_ & 4) != 0, getParentForChildren(), isClean());
                    file_ = null;
                }
                return fileBuilder_;
            }

            public final Builder setUnknownFields(UnknownFieldSet unknownFields)
            {
                return (Builder)super.setUnknownFields(unknownFields);
            }

            public final Builder mergeUnknownFields(UnknownFieldSet unknownFields)
            {
                return (Builder)super.mergeUnknownFields(unknownFields);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return mergeUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return setUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder addRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return addRepeatedField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder setRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, int i, Object obj)
            {
                return setRepeatedField(fielddescriptor, i, obj);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneofdescriptor)
            {
                return clearOneof(oneofdescriptor);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clearField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor)
            {
                return clearField(fielddescriptor);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder setField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return setField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clear()
            {
                return clear();
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clone()
            {
                return clone();
            }

            public volatile com.google.protobuf.AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return mergeUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder mergeFrom(Message message)
            {
                return mergeFrom(message);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder clear()
            {
                return clear();
            }

            public volatile com.google.protobuf.AbstractMessage.Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneofdescriptor)
            {
                return clearOneof(oneofdescriptor);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder clone()
            {
                return clone();
            }

            public volatile com.google.protobuf.Message.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return mergeUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.Message.Builder setUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return setUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.Message.Builder addRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return addRepeatedField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.Message.Builder setRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, int i, Object obj)
            {
                return setRepeatedField(fielddescriptor, i, obj);
            }

            public volatile com.google.protobuf.Message.Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneofdescriptor)
            {
                return clearOneof(oneofdescriptor);
            }

            public volatile com.google.protobuf.Message.Builder clearField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor)
            {
                return clearField(fielddescriptor);
            }

            public volatile com.google.protobuf.Message.Builder setField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return setField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.Message.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.Message.Builder clone()
            {
                return clone();
            }

            public volatile Message buildPartial()
            {
                return buildPartial();
            }

            public volatile Message build()
            {
                return build();
            }

            public volatile com.google.protobuf.Message.Builder mergeFrom(Message message)
            {
                return mergeFrom(message);
            }

            public volatile com.google.protobuf.Message.Builder clear()
            {
                return clear();
            }

            public volatile com.google.protobuf.MessageLite.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.MessageLite.Builder clone()
            {
                return clone();
            }

            public volatile MessageLite buildPartial()
            {
                return buildPartial();
            }

            public volatile MessageLite build()
            {
                return build();
            }

            public volatile com.google.protobuf.MessageLite.Builder clear()
            {
                return clear();
            }

            public volatile MessageLite getDefaultInstanceForType()
            {
                return getDefaultInstanceForType();
            }

            public volatile Message getDefaultInstanceForType()
            {
                return getDefaultInstanceForType();
            }

            public volatile com.google.protobuf.AbstractMessageLite.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.AbstractMessageLite.Builder clone()
            {
                return clone();
            }

            public volatile Object clone()
                throws CloneNotSupportedException
            {
                return clone();
            }

            private int bitField0_;
            private Object error_;
            private long supportedFeatures_;
            private List file_;
            private RepeatedFieldBuilderV3 fileBuilder_;

            private Builder()
            {
                error_ = "";
                file_ = Collections.emptyList();
            }

            private Builder(com.google.protobuf.GeneratedMessageV3.BuilderParent parent)
            {
                super(parent);
                error_ = "";
                file_ = Collections.emptyList();
            }


        }

        public static final class File extends GeneratedMessageV3
            implements FileOrBuilder
        {
            public static final class Builder extends com.google.protobuf.GeneratedMessageV3.Builder
                implements FileOrBuilder
            {

                public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
                {
                    return PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorResponse_File_descriptor;
                }

                protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
                {
                    return PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorResponse_File_fieldAccessorTable.ensureFieldAccessorsInitialized(com/google/protobuf/compiler/PluginProtos$CodeGeneratorResponse$File, com/google/protobuf/compiler/PluginProtos$CodeGeneratorResponse$File$Builder);
                }

                private void maybeForceBuilderInitialization()
                {
                    if(com.google.protobuf.GeneratedMessageV3.FieldAccessorTable.ensureFieldAccessorsInitialized)
                        getGeneratedCodeInfoFieldBuilder();
                }

                public Builder clear()
                {
                    super.clear();
                    name_ = "";
                    bitField0_ = bitField0_ & -2;
                    insertionPoint_ = "";
                    bitField0_ = bitField0_ & -3;
                    content_ = "";
                    bitField0_ = bitField0_ & -5;
                    if(generatedCodeInfoBuilder_ == null)
                        generatedCodeInfo_ = null;
                    else
                        generatedCodeInfoBuilder_.clear();
                    bitField0_ = bitField0_ & -9;
                    return this;
                }

                public com.google.protobuf.Descriptors.Descriptor getDescriptorForType()
                {
                    return PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorResponse_File_descriptor;
                }

                public File getDefaultInstanceForType()
                {
                    return File.getDefaultInstance();
                }

                public File build()
                {
                    File result = buildPartial();
                    if(!result.isInitialized())
                        throw newUninitializedMessageException(result);
                    else
                        return result;
                }

                public File buildPartial()
                {
                    File result = new File(this);
                    int from_bitField0_ = bitField0_;
                    int to_bitField0_ = 0;
                    if((from_bitField0_ & 1) != 0)
                        to_bitField0_ |= 1;
                    result.name_ = name_;
                    if((from_bitField0_ & 2) != 0)
                        to_bitField0_ |= 2;
                    result.insertionPoint_ = insertionPoint_;
                    if((from_bitField0_ & 4) != 0)
                        to_bitField0_ |= 4;
                    result.content_ = content_;
                    if((from_bitField0_ & 8) != 0)
                    {
                        if(generatedCodeInfoBuilder_ == null)
                            result.generatedCodeInfo_ = generatedCodeInfo_;
                        else
                            result.generatedCodeInfo_ = (com.google.protobuf.DescriptorProtos.GeneratedCodeInfo)generatedCodeInfoBuilder_.build();
                        to_bitField0_ |= 8;
                    }
                    result.bitField0_ = to_bitField0_;
                    onBuilt();
                    return result;
                }

                public Builder clone()
                {
                    return (Builder)super.clone();
                }

                public Builder setField(com.google.protobuf.Descriptors.FieldDescriptor field, Object value)
                {
                    return (Builder)super.setField(field, value);
                }

                public Builder clearField(com.google.protobuf.Descriptors.FieldDescriptor field)
                {
                    return (Builder)super.clearField(field);
                }

                public Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneof)
                {
                    return (Builder)super.clearOneof(oneof);
                }

                public Builder setRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor field, int index, Object value)
                {
                    return (Builder)super.setRepeatedField(field, index, value);
                }

                public Builder addRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor field, Object value)
                {
                    return (Builder)super.addRepeatedField(field, value);
                }

                public Builder mergeFrom(Message other)
                {
                    if(other instanceof File)
                    {
                        return mergeFrom((File)other);
                    } else
                    {
                        super.mergeFrom(other);
                        return this;
                    }
                }

                public Builder mergeFrom(File other)
                {
                    if(other == File.getDefaultInstance())
                        return this;
                    if(other.hasName())
                    {
                        bitField0_ |= 1;
                        name_ = other.name_;
                        onChanged();
                    }
                    if(other.hasInsertionPoint())
                    {
                        bitField0_ |= 2;
                        insertionPoint_ = other.insertionPoint_;
                        onChanged();
                    }
                    if(other.hasContent())
                    {
                        bitField0_ |= 4;
                        content_ = other.content_;
                        onChanged();
                    }
                    if(other.hasGeneratedCodeInfo())
                        mergeGeneratedCodeInfo(other.getGeneratedCodeInfo());
                    mergeUnknownFields(other.getUnknownFields());
                    onChanged();
                    return this;
                }

                public final boolean isInitialized()
                {
                    return true;
                }

                public Builder mergeFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                    throws IOException
                {
                    if(extensionRegistry == null)
                        throw new NullPointerException();
                    try
                    {
                        boolean done = false;
                        do
                        {
                            if(done)
                                break;
                            int tag = input.readTag();
                            switch(tag)
                            {
                            case 0: // '\0'
                                done = true;
                                break;

                            case 10: // '\n'
                                name_ = input.readBytes();
                                bitField0_ |= 1;
                                break;

                            case 18: // '\022'
                                insertionPoint_ = input.readBytes();
                                bitField0_ |= 2;
                                break;

                            case 122: // 'z'
                                content_ = input.readBytes();
                                bitField0_ |= 4;
                                break;

                            case 130: 
                                input.readMessage(getGeneratedCodeInfoFieldBuilder().getBuilder(), extensionRegistry);
                                bitField0_ |= 8;
                                break;

                            default:
                                if(!super.parseUnknownField(input, extensionRegistry, tag))
                                    done = true;
                                break;
                            }
                        } while(true);
                    }
                    catch(InvalidProtocolBufferException e)
                    {
                        throw e.unwrapIOException();
                    }
                    onChanged();
                    break MISSING_BLOCK_LABEL_208;
                    Exception exception;
                    exception;
                    onChanged();
                    throw exception;
                    return this;
                }

                public boolean hasName()
                {
                    return (bitField0_ & 1) != 0;
                }

                public String getName()
                {
                    Object ref = name_;
                    if(!(ref instanceof String))
                    {
                        ByteString bs = (ByteString)ref;
                        String s = bs.toStringUtf8();
                        if(bs.isValidUtf8())
                            name_ = s;
                        return s;
                    } else
                    {
                        return (String)ref;
                    }
                }

                public ByteString getNameBytes()
                {
                    Object ref = name_;
                    if(ref instanceof String)
                    {
                        ByteString b = ByteString.copyFromUtf8((String)ref);
                        name_ = b;
                        return b;
                    } else
                    {
                        return (ByteString)ref;
                    }
                }

                public Builder setName(String value)
                {
                    if(value == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        bitField0_ |= 1;
                        name_ = value;
                        onChanged();
                        return this;
                    }
                }

                public Builder clearName()
                {
                    bitField0_ = bitField0_ & -2;
                    name_ = File.getDefaultInstance().getName();
                    onChanged();
                    return this;
                }

                public Builder setNameBytes(ByteString value)
                {
                    if(value == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        bitField0_ |= 1;
                        name_ = value;
                        onChanged();
                        return this;
                    }
                }

                public boolean hasInsertionPoint()
                {
                    return (bitField0_ & 2) != 0;
                }

                public String getInsertionPoint()
                {
                    Object ref = insertionPoint_;
                    if(!(ref instanceof String))
                    {
                        ByteString bs = (ByteString)ref;
                        String s = bs.toStringUtf8();
                        if(bs.isValidUtf8())
                            insertionPoint_ = s;
                        return s;
                    } else
                    {
                        return (String)ref;
                    }
                }

                public ByteString getInsertionPointBytes()
                {
                    Object ref = insertionPoint_;
                    if(ref instanceof String)
                    {
                        ByteString b = ByteString.copyFromUtf8((String)ref);
                        insertionPoint_ = b;
                        return b;
                    } else
                    {
                        return (ByteString)ref;
                    }
                }

                public Builder setInsertionPoint(String value)
                {
                    if(value == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        bitField0_ |= 2;
                        insertionPoint_ = value;
                        onChanged();
                        return this;
                    }
                }

                public Builder clearInsertionPoint()
                {
                    bitField0_ = bitField0_ & -3;
                    insertionPoint_ = File.getDefaultInstance().getInsertionPoint();
                    onChanged();
                    return this;
                }

                public Builder setInsertionPointBytes(ByteString value)
                {
                    if(value == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        bitField0_ |= 2;
                        insertionPoint_ = value;
                        onChanged();
                        return this;
                    }
                }

                public boolean hasContent()
                {
                    return (bitField0_ & 4) != 0;
                }

                public String getContent()
                {
                    Object ref = content_;
                    if(!(ref instanceof String))
                    {
                        ByteString bs = (ByteString)ref;
                        String s = bs.toStringUtf8();
                        if(bs.isValidUtf8())
                            content_ = s;
                        return s;
                    } else
                    {
                        return (String)ref;
                    }
                }

                public ByteString getContentBytes()
                {
                    Object ref = content_;
                    if(ref instanceof String)
                    {
                        ByteString b = ByteString.copyFromUtf8((String)ref);
                        content_ = b;
                        return b;
                    } else
                    {
                        return (ByteString)ref;
                    }
                }

                public Builder setContent(String value)
                {
                    if(value == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        bitField0_ |= 4;
                        content_ = value;
                        onChanged();
                        return this;
                    }
                }

                public Builder clearContent()
                {
                    bitField0_ = bitField0_ & -5;
                    content_ = File.getDefaultInstance().getContent();
                    onChanged();
                    return this;
                }

                public Builder setContentBytes(ByteString value)
                {
                    if(value == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        bitField0_ |= 4;
                        content_ = value;
                        onChanged();
                        return this;
                    }
                }

                public boolean hasGeneratedCodeInfo()
                {
                    return (bitField0_ & 8) != 0;
                }

                public com.google.protobuf.DescriptorProtos.GeneratedCodeInfo getGeneratedCodeInfo()
                {
                    if(generatedCodeInfoBuilder_ == null)
                        return generatedCodeInfo_ != null ? generatedCodeInfo_ : com.google.protobuf.DescriptorProtos.GeneratedCodeInfo.getDefaultInstance();
                    else
                        return (com.google.protobuf.DescriptorProtos.GeneratedCodeInfo)generatedCodeInfoBuilder_.getMessage();
                }

                public Builder setGeneratedCodeInfo(com.google.protobuf.DescriptorProtos.GeneratedCodeInfo value)
                {
                    if(generatedCodeInfoBuilder_ == null)
                    {
                        if(value == null)
                            throw new NullPointerException();
                        generatedCodeInfo_ = value;
                        onChanged();
                    } else
                    {
                        generatedCodeInfoBuilder_.setMessage(value);
                    }
                    bitField0_ |= 8;
                    return this;
                }

                public Builder setGeneratedCodeInfo(com.google.protobuf.DescriptorProtos.GeneratedCodeInfo.Builder builderForValue)
                {
                    if(generatedCodeInfoBuilder_ == null)
                    {
                        generatedCodeInfo_ = builderForValue.build();
                        onChanged();
                    } else
                    {
                        generatedCodeInfoBuilder_.setMessage(builderForValue.build());
                    }
                    bitField0_ |= 8;
                    return this;
                }

                public Builder mergeGeneratedCodeInfo(com.google.protobuf.DescriptorProtos.GeneratedCodeInfo value)
                {
                    if(generatedCodeInfoBuilder_ == null)
                    {
                        if((bitField0_ & 8) != 0 && generatedCodeInfo_ != null && generatedCodeInfo_ != com.google.protobuf.DescriptorProtos.GeneratedCodeInfo.getDefaultInstance())
                            generatedCodeInfo_ = com.google.protobuf.DescriptorProtos.GeneratedCodeInfo.newBuilder(generatedCodeInfo_).mergeFrom(value).buildPartial();
                        else
                            generatedCodeInfo_ = value;
                        onChanged();
                    } else
                    {
                        generatedCodeInfoBuilder_.mergeFrom(value);
                    }
                    bitField0_ |= 8;
                    return this;
                }

                public Builder clearGeneratedCodeInfo()
                {
                    if(generatedCodeInfoBuilder_ == null)
                    {
                        generatedCodeInfo_ = null;
                        onChanged();
                    } else
                    {
                        generatedCodeInfoBuilder_.clear();
                    }
                    bitField0_ = bitField0_ & -9;
                    return this;
                }

                public com.google.protobuf.DescriptorProtos.GeneratedCodeInfo.Builder getGeneratedCodeInfoBuilder()
                {
                    bitField0_ |= 8;
                    onChanged();
                    return (com.google.protobuf.DescriptorProtos.GeneratedCodeInfo.Builder)getGeneratedCodeInfoFieldBuilder().getBuilder();
                }

                public com.google.protobuf.DescriptorProtos.GeneratedCodeInfoOrBuilder getGeneratedCodeInfoOrBuilder()
                {
                    if(generatedCodeInfoBuilder_ != null)
                        return (com.google.protobuf.DescriptorProtos.GeneratedCodeInfoOrBuilder)generatedCodeInfoBuilder_.getMessageOrBuilder();
                    else
                        return generatedCodeInfo_ != null ? generatedCodeInfo_ : com.google.protobuf.DescriptorProtos.GeneratedCodeInfo.getDefaultInstance();
                }

                private SingleFieldBuilderV3 getGeneratedCodeInfoFieldBuilder()
                {
                    if(generatedCodeInfoBuilder_ == null)
                    {
                        generatedCodeInfoBuilder_ = new SingleFieldBuilderV3(getGeneratedCodeInfo(), getParentForChildren(), isClean());
                        generatedCodeInfo_ = null;
                    }
                    return generatedCodeInfoBuilder_;
                }

                public final Builder setUnknownFields(UnknownFieldSet unknownFields)
                {
                    return (Builder)super.setUnknownFields(unknownFields);
                }

                public final Builder mergeUnknownFields(UnknownFieldSet unknownFields)
                {
                    return (Builder)super.mergeUnknownFields(unknownFields);
                }

                public volatile com.google.protobuf.GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
                {
                    return mergeUnknownFields(unknownfieldset);
                }

                public volatile com.google.protobuf.GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownfieldset)
                {
                    return setUnknownFields(unknownfieldset);
                }

                public volatile com.google.protobuf.GeneratedMessageV3.Builder addRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
                {
                    return addRepeatedField(fielddescriptor, obj);
                }

                public volatile com.google.protobuf.GeneratedMessageV3.Builder setRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, int i, Object obj)
                {
                    return setRepeatedField(fielddescriptor, i, obj);
                }

                public volatile com.google.protobuf.GeneratedMessageV3.Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneofdescriptor)
                {
                    return clearOneof(oneofdescriptor);
                }

                public volatile com.google.protobuf.GeneratedMessageV3.Builder clearField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor)
                {
                    return clearField(fielddescriptor);
                }

                public volatile com.google.protobuf.GeneratedMessageV3.Builder setField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
                {
                    return setField(fielddescriptor, obj);
                }

                public volatile com.google.protobuf.GeneratedMessageV3.Builder clear()
                {
                    return clear();
                }

                public volatile com.google.protobuf.GeneratedMessageV3.Builder clone()
                {
                    return clone();
                }

                public volatile com.google.protobuf.AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
                {
                    return mergeUnknownFields(unknownfieldset);
                }

                public volatile com.google.protobuf.AbstractMessage.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                    throws IOException
                {
                    return mergeFrom(codedinputstream, extensionregistrylite);
                }

                public volatile com.google.protobuf.AbstractMessage.Builder mergeFrom(Message message)
                {
                    return mergeFrom(message);
                }

                public volatile com.google.protobuf.AbstractMessage.Builder clear()
                {
                    return clear();
                }

                public volatile com.google.protobuf.AbstractMessage.Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneofdescriptor)
                {
                    return clearOneof(oneofdescriptor);
                }

                public volatile com.google.protobuf.AbstractMessage.Builder clone()
                {
                    return clone();
                }

                public volatile com.google.protobuf.Message.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
                {
                    return mergeUnknownFields(unknownfieldset);
                }

                public volatile com.google.protobuf.Message.Builder setUnknownFields(UnknownFieldSet unknownfieldset)
                {
                    return setUnknownFields(unknownfieldset);
                }

                public volatile com.google.protobuf.Message.Builder addRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
                {
                    return addRepeatedField(fielddescriptor, obj);
                }

                public volatile com.google.protobuf.Message.Builder setRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, int i, Object obj)
                {
                    return setRepeatedField(fielddescriptor, i, obj);
                }

                public volatile com.google.protobuf.Message.Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneofdescriptor)
                {
                    return clearOneof(oneofdescriptor);
                }

                public volatile com.google.protobuf.Message.Builder clearField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor)
                {
                    return clearField(fielddescriptor);
                }

                public volatile com.google.protobuf.Message.Builder setField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
                {
                    return setField(fielddescriptor, obj);
                }

                public volatile com.google.protobuf.Message.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                    throws IOException
                {
                    return mergeFrom(codedinputstream, extensionregistrylite);
                }

                public volatile com.google.protobuf.Message.Builder clone()
                {
                    return clone();
                }

                public volatile Message buildPartial()
                {
                    return buildPartial();
                }

                public volatile Message build()
                {
                    return build();
                }

                public volatile com.google.protobuf.Message.Builder mergeFrom(Message message)
                {
                    return mergeFrom(message);
                }

                public volatile com.google.protobuf.Message.Builder clear()
                {
                    return clear();
                }

                public volatile com.google.protobuf.MessageLite.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                    throws IOException
                {
                    return mergeFrom(codedinputstream, extensionregistrylite);
                }

                public volatile com.google.protobuf.MessageLite.Builder clone()
                {
                    return clone();
                }

                public volatile MessageLite buildPartial()
                {
                    return buildPartial();
                }

                public volatile MessageLite build()
                {
                    return build();
                }

                public volatile com.google.protobuf.MessageLite.Builder clear()
                {
                    return clear();
                }

                public volatile MessageLite getDefaultInstanceForType()
                {
                    return getDefaultInstanceForType();
                }

                public volatile Message getDefaultInstanceForType()
                {
                    return getDefaultInstanceForType();
                }

                public volatile com.google.protobuf.AbstractMessageLite.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                    throws IOException
                {
                    return mergeFrom(codedinputstream, extensionregistrylite);
                }

                public volatile com.google.protobuf.AbstractMessageLite.Builder clone()
                {
                    return clone();
                }

                public volatile Object clone()
                    throws CloneNotSupportedException
                {
                    return clone();
                }

                private int bitField0_;
                private Object name_;
                private Object insertionPoint_;
                private Object content_;
                private com.google.protobuf.DescriptorProtos.GeneratedCodeInfo generatedCodeInfo_;
                private SingleFieldBuilderV3 generatedCodeInfoBuilder_;

                private Builder()
                {
                    name_ = "";
                    insertionPoint_ = "";
                    content_ = "";
                    maybeForceBuilderInitialization();
                }

                private Builder(com.google.protobuf.GeneratedMessageV3.BuilderParent parent)
                {
                    super(parent);
                    name_ = "";
                    insertionPoint_ = "";
                    content_ = "";
                    maybeForceBuilderInitialization();
                }


            }


            protected Object newInstance(com.google.protobuf.GeneratedMessageV3.UnusedPrivateParameter unused)
            {
                return new File();
            }

            public final UnknownFieldSet getUnknownFields()
            {
                return unknownFields;
            }

            public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
            {
                return PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorResponse_File_descriptor;
            }

            protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
            {
                return PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorResponse_File_fieldAccessorTable.ensureFieldAccessorsInitialized(com/google/protobuf/compiler/PluginProtos$CodeGeneratorResponse$File, com/google/protobuf/compiler/PluginProtos$CodeGeneratorResponse$File$Builder);
            }

            public boolean hasName()
            {
                return (bitField0_ & 1) != 0;
            }

            public String getName()
            {
                Object ref = name_;
                if(ref instanceof String)
                    return (String)ref;
                ByteString bs = (ByteString)ref;
                String s = bs.toStringUtf8();
                if(bs.isValidUtf8())
                    name_ = s;
                return s;
            }

            public ByteString getNameBytes()
            {
                Object ref = name_;
                if(ref instanceof String)
                {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    name_ = b;
                    return b;
                } else
                {
                    return (ByteString)ref;
                }
            }

            public boolean hasInsertionPoint()
            {
                return (bitField0_ & 2) != 0;
            }

            public String getInsertionPoint()
            {
                Object ref = insertionPoint_;
                if(ref instanceof String)
                    return (String)ref;
                ByteString bs = (ByteString)ref;
                String s = bs.toStringUtf8();
                if(bs.isValidUtf8())
                    insertionPoint_ = s;
                return s;
            }

            public ByteString getInsertionPointBytes()
            {
                Object ref = insertionPoint_;
                if(ref instanceof String)
                {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    insertionPoint_ = b;
                    return b;
                } else
                {
                    return (ByteString)ref;
                }
            }

            public boolean hasContent()
            {
                return (bitField0_ & 4) != 0;
            }

            public String getContent()
            {
                Object ref = content_;
                if(ref instanceof String)
                    return (String)ref;
                ByteString bs = (ByteString)ref;
                String s = bs.toStringUtf8();
                if(bs.isValidUtf8())
                    content_ = s;
                return s;
            }

            public ByteString getContentBytes()
            {
                Object ref = content_;
                if(ref instanceof String)
                {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    content_ = b;
                    return b;
                } else
                {
                    return (ByteString)ref;
                }
            }

            public boolean hasGeneratedCodeInfo()
            {
                return (bitField0_ & 8) != 0;
            }

            public com.google.protobuf.DescriptorProtos.GeneratedCodeInfo getGeneratedCodeInfo()
            {
                return generatedCodeInfo_ != null ? generatedCodeInfo_ : com.google.protobuf.DescriptorProtos.GeneratedCodeInfo.getDefaultInstance();
            }

            public com.google.protobuf.DescriptorProtos.GeneratedCodeInfoOrBuilder getGeneratedCodeInfoOrBuilder()
            {
                return generatedCodeInfo_ != null ? generatedCodeInfo_ : com.google.protobuf.DescriptorProtos.GeneratedCodeInfo.getDefaultInstance();
            }

            public final boolean isInitialized()
            {
                byte isInitialized = memoizedIsInitialized;
                if(isInitialized == 1)
                    return true;
                if(isInitialized == 0)
                {
                    return false;
                } else
                {
                    memoizedIsInitialized = 1;
                    return true;
                }
            }

            public void writeTo(CodedOutputStream output)
                throws IOException
            {
                if((bitField0_ & 1) != 0)
                    GeneratedMessageV3.writeString(output, 1, name_);
                if((bitField0_ & 2) != 0)
                    GeneratedMessageV3.writeString(output, 2, insertionPoint_);
                if((bitField0_ & 4) != 0)
                    GeneratedMessageV3.writeString(output, 15, content_);
                if((bitField0_ & 8) != 0)
                    output.writeMessage(16, getGeneratedCodeInfo());
                getUnknownFields().writeTo(output);
            }

            public int getSerializedSize()
            {
                int size = memoizedSize;
                if(size != -1)
                    return size;
                size = 0;
                if((bitField0_ & 1) != 0)
                    size += GeneratedMessageV3.computeStringSize(1, name_);
                if((bitField0_ & 2) != 0)
                    size += GeneratedMessageV3.computeStringSize(2, insertionPoint_);
                if((bitField0_ & 4) != 0)
                    size += GeneratedMessageV3.computeStringSize(15, content_);
                if((bitField0_ & 8) != 0)
                    size += CodedOutputStream.computeMessageSize(16, getGeneratedCodeInfo());
                size += getUnknownFields().getSerializedSize();
                memoizedSize = size;
                return size;
            }

            public boolean equals(Object obj)
            {
                if(obj == this)
                    return true;
                if(!(obj instanceof File))
                    return super.equals(obj);
                File other = (File)obj;
                if(hasName() != other.hasName())
                    return false;
                if(hasName() && !getName().equals(other.getName()))
                    return false;
                if(hasInsertionPoint() != other.hasInsertionPoint())
                    return false;
                if(hasInsertionPoint() && !getInsertionPoint().equals(other.getInsertionPoint()))
                    return false;
                if(hasContent() != other.hasContent())
                    return false;
                if(hasContent() && !getContent().equals(other.getContent()))
                    return false;
                if(hasGeneratedCodeInfo() != other.hasGeneratedCodeInfo())
                    return false;
                if(hasGeneratedCodeInfo() && !getGeneratedCodeInfo().equals(other.getGeneratedCodeInfo()))
                    return false;
                return getUnknownFields().equals(other.getUnknownFields());
            }

            public int hashCode()
            {
                if(memoizedHashCode != 0)
                    return memoizedHashCode;
                int hash = 41;
                hash = 19 * hash + getDescriptor().hashCode();
                if(hasName())
                {
                    hash = 37 * hash + 1;
                    hash = 53 * hash + getName().hashCode();
                }
                if(hasInsertionPoint())
                {
                    hash = 37 * hash + 2;
                    hash = 53 * hash + getInsertionPoint().hashCode();
                }
                if(hasContent())
                {
                    hash = 37 * hash + 15;
                    hash = 53 * hash + getContent().hashCode();
                }
                if(hasGeneratedCodeInfo())
                {
                    hash = 37 * hash + 16;
                    hash = 53 * hash + getGeneratedCodeInfo().hashCode();
                }
                hash = 29 * hash + getUnknownFields().hashCode();
                memoizedHashCode = hash;
                return hash;
            }

            public static File parseFrom(ByteBuffer data)
                throws InvalidProtocolBufferException
            {
                return (File)PARSER.parseFrom(data);
            }

            public static File parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry)
                throws InvalidProtocolBufferException
            {
                return (File)PARSER.parseFrom(data, extensionRegistry);
            }

            public static File parseFrom(ByteString data)
                throws InvalidProtocolBufferException
            {
                return (File)PARSER.parseFrom(data);
            }

            public static File parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
                throws InvalidProtocolBufferException
            {
                return (File)PARSER.parseFrom(data, extensionRegistry);
            }

            public static File parseFrom(byte data[])
                throws InvalidProtocolBufferException
            {
                return (File)PARSER.parseFrom(data);
            }

            public static File parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
                throws InvalidProtocolBufferException
            {
                return (File)PARSER.parseFrom(data, extensionRegistry);
            }

            public static File parseFrom(InputStream input)
                throws IOException
            {
                return (File)GeneratedMessageV3.parseWithIOException(PARSER, input);
            }

            public static File parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
                throws IOException
            {
                return (File)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
            }

            public static File parseDelimitedFrom(InputStream input)
                throws IOException
            {
                return (File)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
            }

            public static File parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
                throws IOException
            {
                return (File)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
            }

            public static File parseFrom(CodedInputStream input)
                throws IOException
            {
                return (File)GeneratedMessageV3.parseWithIOException(PARSER, input);
            }

            public static File parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                throws IOException
            {
                return (File)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
            }

            public Builder newBuilderForType()
            {
                return newBuilder();
            }

            public static Builder newBuilder()
            {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static Builder newBuilder(File prototype)
            {
                return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
            }

            public Builder toBuilder()
            {
                return this != DEFAULT_INSTANCE ? (new Builder()).mergeFrom(this) : new Builder();
            }

            protected Builder newBuilderForType(com.google.protobuf.GeneratedMessageV3.BuilderParent parent)
            {
                Builder builder = new Builder(parent);
                return builder;
            }

            public static File getDefaultInstance()
            {
                return DEFAULT_INSTANCE;
            }

            public static Parser parser()
            {
                return PARSER;
            }

            public Parser getParserForType()
            {
                return PARSER;
            }

            public File getDefaultInstanceForType()
            {
                return DEFAULT_INSTANCE;
            }

            protected volatile com.google.protobuf.Message.Builder newBuilderForType(com.google.protobuf.GeneratedMessageV3.BuilderParent builderparent)
            {
                return newBuilderForType(builderparent);
            }

            public volatile com.google.protobuf.Message.Builder toBuilder()
            {
                return toBuilder();
            }

            public volatile com.google.protobuf.Message.Builder newBuilderForType()
            {
                return newBuilderForType();
            }

            public volatile com.google.protobuf.MessageLite.Builder toBuilder()
            {
                return toBuilder();
            }

            public volatile com.google.protobuf.MessageLite.Builder newBuilderForType()
            {
                return newBuilderForType();
            }

            public volatile MessageLite getDefaultInstanceForType()
            {
                return getDefaultInstanceForType();
            }

            public volatile Message getDefaultInstanceForType()
            {
                return getDefaultInstanceForType();
            }

            private static final long serialVersionUID = 0L;
            private int bitField0_;
            public static final int NAME_FIELD_NUMBER = 1;
            private volatile Object name_;
            public static final int INSERTION_POINT_FIELD_NUMBER = 2;
            private volatile Object insertionPoint_;
            public static final int CONTENT_FIELD_NUMBER = 15;
            private volatile Object content_;
            public static final int GENERATED_CODE_INFO_FIELD_NUMBER = 16;
            private com.google.protobuf.DescriptorProtos.GeneratedCodeInfo generatedCodeInfo_;
            private byte memoizedIsInitialized;
            private static final File DEFAULT_INSTANCE = new File();
            /**
             * @deprecated Field PARSER is deprecated
             */
            public static final Parser PARSER = new AbstractParser() {

                public File parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                    throws InvalidProtocolBufferException
                {
                    Builder builder = File.newBuilder();
                    try
                    {
                        builder.mergeFrom(input, extensionRegistry);
                    }
                    catch(InvalidProtocolBufferException e)
                    {
                        throw e.setUnfinishedMessage(builder.buildPartial());
                    }
                    catch(UninitializedMessageException e)
                    {
                        throw e.asInvalidProtocolBufferException().setUnfinishedMessage(builder.buildPartial());
                    }
                    catch(IOException e)
                    {
                        throw (new InvalidProtocolBufferException(e)).setUnfinishedMessage(builder.buildPartial());
                    }
                    return builder.buildPartial();
                }

                public volatile Object parsePartialFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                    throws InvalidProtocolBufferException
                {
                    return parsePartialFrom(codedinputstream, extensionregistrylite);
                }

            }
;











            private File(com.google.protobuf.GeneratedMessageV3.Builder builder)
            {
                super(builder);
                memoizedIsInitialized = -1;
            }

            private File()
            {
                memoizedIsInitialized = -1;
                name_ = "";
                insertionPoint_ = "";
                content_ = "";
            }

        }

        public static interface FileOrBuilder
            extends MessageOrBuilder
        {

            public abstract boolean hasName();

            public abstract String getName();

            public abstract ByteString getNameBytes();

            public abstract boolean hasInsertionPoint();

            public abstract String getInsertionPoint();

            public abstract ByteString getInsertionPointBytes();

            public abstract boolean hasContent();

            public abstract String getContent();

            public abstract ByteString getContentBytes();

            public abstract boolean hasGeneratedCodeInfo();

            public abstract com.google.protobuf.DescriptorProtos.GeneratedCodeInfo getGeneratedCodeInfo();

            public abstract com.google.protobuf.DescriptorProtos.GeneratedCodeInfoOrBuilder getGeneratedCodeInfoOrBuilder();
        }

        public static final class Feature extends Enum
            implements ProtocolMessageEnum
        {

            public static Feature[] values()
            {
                return (Feature[])$VALUES.clone();
            }

            public static Feature valueOf(String name)
            {
                return (Feature)Enum.valueOf(com/google/protobuf/compiler/PluginProtos$CodeGeneratorResponse$Feature, name);
            }

            public final int getNumber()
            {
                return value;
            }

            /**
             * @deprecated Method valueOf is deprecated
             */

            public static Feature valueOf(int value)
            {
                return forNumber(value);
            }

            public static Feature forNumber(int value)
            {
                switch(value)
                {
                case 0: // '\0'
                    return FEATURE_NONE;

                case 1: // '\001'
                    return FEATURE_PROTO3_OPTIONAL;
                }
                return null;
            }

            public static com.google.protobuf.Internal.EnumLiteMap internalGetValueMap()
            {
                return internalValueMap;
            }

            public final com.google.protobuf.Descriptors.EnumValueDescriptor getValueDescriptor()
            {
                return (com.google.protobuf.Descriptors.EnumValueDescriptor)getDescriptor().getValues().get(ordinal());
            }

            public final com.google.protobuf.Descriptors.EnumDescriptor getDescriptorForType()
            {
                return getDescriptor();
            }

            public static final com.google.protobuf.Descriptors.EnumDescriptor getDescriptor()
            {
                return (com.google.protobuf.Descriptors.EnumDescriptor)CodeGeneratorResponse.getDescriptor().getEnumTypes().get(0);
            }

            public static Feature valueOf(com.google.protobuf.Descriptors.EnumValueDescriptor desc)
            {
                if(desc.getType() != getDescriptor())
                    throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
                else
                    return VALUES[desc.getIndex()];
            }

            public static final Feature FEATURE_NONE;
            public static final Feature FEATURE_PROTO3_OPTIONAL;
            public static final int FEATURE_NONE_VALUE = 0;
            public static final int FEATURE_PROTO3_OPTIONAL_VALUE = 1;
            private static final com.google.protobuf.Internal.EnumLiteMap internalValueMap = new com.google.protobuf.Internal.EnumLiteMap() {

                public Feature findValueByNumber(int number)
                {
                    return Feature.forNumber(number);
                }

                public volatile com.google.protobuf.Internal.EnumLite findValueByNumber(int i)
                {
                    return findValueByNumber(i);
                }

            }
;
            private static final Feature VALUES[] = values();
            private final int value;
            private static final Feature $VALUES[];

            static 
            {
                FEATURE_NONE = new Feature("FEATURE_NONE", 0, 0);
                FEATURE_PROTO3_OPTIONAL = new Feature("FEATURE_PROTO3_OPTIONAL", 1, 1);
                $VALUES = (new Feature[] {
                    FEATURE_NONE, FEATURE_PROTO3_OPTIONAL
                });
            }

            private Feature(String s, int i, int value)
            {
                super(s, i);
                this.value = value;
            }
        }


        protected Object newInstance(com.google.protobuf.GeneratedMessageV3.UnusedPrivateParameter unused)
        {
            return new CodeGeneratorResponse();
        }

        public final UnknownFieldSet getUnknownFields()
        {
            return unknownFields;
        }

        public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
        {
            return PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorResponse_descriptor;
        }

        protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
        {
            return PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(com/google/protobuf/compiler/PluginProtos$CodeGeneratorResponse, com/google/protobuf/compiler/PluginProtos$CodeGeneratorResponse$Builder);
        }

        public boolean hasError()
        {
            return (bitField0_ & 1) != 0;
        }

        public String getError()
        {
            Object ref = error_;
            if(ref instanceof String)
                return (String)ref;
            ByteString bs = (ByteString)ref;
            String s = bs.toStringUtf8();
            if(bs.isValidUtf8())
                error_ = s;
            return s;
        }

        public ByteString getErrorBytes()
        {
            Object ref = error_;
            if(ref instanceof String)
            {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                error_ = b;
                return b;
            } else
            {
                return (ByteString)ref;
            }
        }

        public boolean hasSupportedFeatures()
        {
            return (bitField0_ & 2) != 0;
        }

        public long getSupportedFeatures()
        {
            return supportedFeatures_;
        }

        public List getFileList()
        {
            return file_;
        }

        public List getFileOrBuilderList()
        {
            return file_;
        }

        public int getFileCount()
        {
            return file_.size();
        }

        public File getFile(int index)
        {
            return (File)file_.get(index);
        }

        public FileOrBuilder getFileOrBuilder(int index)
        {
            return (FileOrBuilder)file_.get(index);
        }

        public final boolean isInitialized()
        {
            byte isInitialized = memoizedIsInitialized;
            if(isInitialized == 1)
                return true;
            if(isInitialized == 0)
            {
                return false;
            } else
            {
                memoizedIsInitialized = 1;
                return true;
            }
        }

        public void writeTo(CodedOutputStream output)
            throws IOException
        {
            if((bitField0_ & 1) != 0)
                GeneratedMessageV3.writeString(output, 1, error_);
            if((bitField0_ & 2) != 0)
                output.writeUInt64(2, supportedFeatures_);
            for(int i = 0; i < file_.size(); i++)
                output.writeMessage(15, (MessageLite)file_.get(i));

            getUnknownFields().writeTo(output);
        }

        public int getSerializedSize()
        {
            int size = memoizedSize;
            if(size != -1)
                return size;
            size = 0;
            if((bitField0_ & 1) != 0)
                size += GeneratedMessageV3.computeStringSize(1, error_);
            if((bitField0_ & 2) != 0)
                size += CodedOutputStream.computeUInt64Size(2, supportedFeatures_);
            for(int i = 0; i < file_.size(); i++)
                size += CodedOutputStream.computeMessageSize(15, (MessageLite)file_.get(i));

            size += getUnknownFields().getSerializedSize();
            memoizedSize = size;
            return size;
        }

        public boolean equals(Object obj)
        {
            if(obj == this)
                return true;
            if(!(obj instanceof CodeGeneratorResponse))
                return super.equals(obj);
            CodeGeneratorResponse other = (CodeGeneratorResponse)obj;
            if(hasError() != other.hasError())
                return false;
            if(hasError() && !getError().equals(other.getError()))
                return false;
            if(hasSupportedFeatures() != other.hasSupportedFeatures())
                return false;
            if(hasSupportedFeatures() && getSupportedFeatures() != other.getSupportedFeatures())
                return false;
            if(!getFileList().equals(other.getFileList()))
                return false;
            return getUnknownFields().equals(other.getUnknownFields());
        }

        public int hashCode()
        {
            if(memoizedHashCode != 0)
                return memoizedHashCode;
            int hash = 41;
            hash = 19 * hash + getDescriptor().hashCode();
            if(hasError())
            {
                hash = 37 * hash + 1;
                hash = 53 * hash + getError().hashCode();
            }
            if(hasSupportedFeatures())
            {
                hash = 37 * hash + 2;
                hash = 53 * hash + Internal.hashLong(getSupportedFeatures());
            }
            if(getFileCount() > 0)
            {
                hash = 37 * hash + 15;
                hash = 53 * hash + getFileList().hashCode();
            }
            hash = 29 * hash + getUnknownFields().hashCode();
            memoizedHashCode = hash;
            return hash;
        }

        public static CodeGeneratorResponse parseFrom(ByteBuffer data)
            throws InvalidProtocolBufferException
        {
            return (CodeGeneratorResponse)PARSER.parseFrom(data);
        }

        public static CodeGeneratorResponse parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (CodeGeneratorResponse)PARSER.parseFrom(data, extensionRegistry);
        }

        public static CodeGeneratorResponse parseFrom(ByteString data)
            throws InvalidProtocolBufferException
        {
            return (CodeGeneratorResponse)PARSER.parseFrom(data);
        }

        public static CodeGeneratorResponse parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (CodeGeneratorResponse)PARSER.parseFrom(data, extensionRegistry);
        }

        public static CodeGeneratorResponse parseFrom(byte data[])
            throws InvalidProtocolBufferException
        {
            return (CodeGeneratorResponse)PARSER.parseFrom(data);
        }

        public static CodeGeneratorResponse parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (CodeGeneratorResponse)PARSER.parseFrom(data, extensionRegistry);
        }

        public static CodeGeneratorResponse parseFrom(InputStream input)
            throws IOException
        {
            return (CodeGeneratorResponse)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static CodeGeneratorResponse parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (CodeGeneratorResponse)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static CodeGeneratorResponse parseDelimitedFrom(InputStream input)
            throws IOException
        {
            return (CodeGeneratorResponse)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
        }

        public static CodeGeneratorResponse parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (CodeGeneratorResponse)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static CodeGeneratorResponse parseFrom(CodedInputStream input)
            throws IOException
        {
            return (CodeGeneratorResponse)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static CodeGeneratorResponse parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (CodeGeneratorResponse)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public Builder newBuilderForType()
        {
            return newBuilder();
        }

        public static Builder newBuilder()
        {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(CodeGeneratorResponse prototype)
        {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
        }

        public Builder toBuilder()
        {
            return this != DEFAULT_INSTANCE ? (new Builder()).mergeFrom(this) : new Builder();
        }

        protected Builder newBuilderForType(com.google.protobuf.GeneratedMessageV3.BuilderParent parent)
        {
            Builder builder = new Builder(parent);
            return builder;
        }

        public static CodeGeneratorResponse getDefaultInstance()
        {
            return DEFAULT_INSTANCE;
        }

        public static Parser parser()
        {
            return PARSER;
        }

        public Parser getParserForType()
        {
            return PARSER;
        }

        public CodeGeneratorResponse getDefaultInstanceForType()
        {
            return DEFAULT_INSTANCE;
        }

        protected volatile com.google.protobuf.Message.Builder newBuilderForType(com.google.protobuf.GeneratedMessageV3.BuilderParent builderparent)
        {
            return newBuilderForType(builderparent);
        }

        public volatile com.google.protobuf.Message.Builder toBuilder()
        {
            return toBuilder();
        }

        public volatile com.google.protobuf.Message.Builder newBuilderForType()
        {
            return newBuilderForType();
        }

        public volatile com.google.protobuf.MessageLite.Builder toBuilder()
        {
            return toBuilder();
        }

        public volatile com.google.protobuf.MessageLite.Builder newBuilderForType()
        {
            return newBuilderForType();
        }

        public volatile MessageLite getDefaultInstanceForType()
        {
            return getDefaultInstanceForType();
        }

        public volatile Message getDefaultInstanceForType()
        {
            return getDefaultInstanceForType();
        }

        private static final long serialVersionUID = 0L;
        private int bitField0_;
        public static final int ERROR_FIELD_NUMBER = 1;
        private volatile Object error_;
        public static final int SUPPORTED_FEATURES_FIELD_NUMBER = 2;
        private long supportedFeatures_;
        public static final int FILE_FIELD_NUMBER = 15;
        private List file_;
        private byte memoizedIsInitialized;
        private static final CodeGeneratorResponse DEFAULT_INSTANCE = new CodeGeneratorResponse();
        /**
         * @deprecated Field PARSER is deprecated
         */
        public static final Parser PARSER = new AbstractParser() {

            public CodeGeneratorResponse parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                throws InvalidProtocolBufferException
            {
                Builder builder = CodeGeneratorResponse.newBuilder();
                try
                {
                    builder.mergeFrom(input, extensionRegistry);
                }
                catch(InvalidProtocolBufferException e)
                {
                    throw e.setUnfinishedMessage(builder.buildPartial());
                }
                catch(UninitializedMessageException e)
                {
                    throw e.asInvalidProtocolBufferException().setUnfinishedMessage(builder.buildPartial());
                }
                catch(IOException e)
                {
                    throw (new InvalidProtocolBufferException(e)).setUnfinishedMessage(builder.buildPartial());
                }
                return builder.buildPartial();
            }

            public volatile Object parsePartialFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws InvalidProtocolBufferException
            {
                return parsePartialFrom(codedinputstream, extensionregistrylite);
            }

        }
;









        private CodeGeneratorResponse(com.google.protobuf.GeneratedMessageV3.Builder builder)
        {
            super(builder);
            memoizedIsInitialized = -1;
        }

        private CodeGeneratorResponse()
        {
            memoizedIsInitialized = -1;
            error_ = "";
            file_ = Collections.emptyList();
        }

    }

    public static interface CodeGeneratorResponseOrBuilder
        extends MessageOrBuilder
    {

        public abstract boolean hasError();

        public abstract String getError();

        public abstract ByteString getErrorBytes();

        public abstract boolean hasSupportedFeatures();

        public abstract long getSupportedFeatures();

        public abstract List getFileList();

        public abstract CodeGeneratorResponse.File getFile(int i);

        public abstract int getFileCount();

        public abstract List getFileOrBuilderList();

        public abstract CodeGeneratorResponse.FileOrBuilder getFileOrBuilder(int i);
    }

    public static final class CodeGeneratorRequest extends GeneratedMessageV3
        implements CodeGeneratorRequestOrBuilder
    {
        public static final class Builder extends com.google.protobuf.GeneratedMessageV3.Builder
            implements CodeGeneratorRequestOrBuilder
        {

            public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
            {
                return PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorRequest_descriptor;
            }

            protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
            {
                return PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(com/google/protobuf/compiler/PluginProtos$CodeGeneratorRequest, com/google/protobuf/compiler/PluginProtos$CodeGeneratorRequest$Builder);
            }

            private void maybeForceBuilderInitialization()
            {
                if(Builder)
                {
                    getProtoFileFieldBuilder();
                    getCompilerVersionFieldBuilder();
                }
            }

            public Builder clear()
            {
                super.clear();
                fileToGenerate_ = LazyStringArrayList.EMPTY;
                bitField0_ = bitField0_ & -2;
                parameter_ = "";
                bitField0_ = bitField0_ & -3;
                if(protoFileBuilder_ == null)
                {
                    protoFile_ = Collections.emptyList();
                } else
                {
                    protoFile_ = null;
                    protoFileBuilder_.clear();
                }
                bitField0_ = bitField0_ & -5;
                if(compilerVersionBuilder_ == null)
                    compilerVersion_ = null;
                else
                    compilerVersionBuilder_.clear();
                bitField0_ = bitField0_ & -9;
                return this;
            }

            public com.google.protobuf.Descriptors.Descriptor getDescriptorForType()
            {
                return PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorRequest_descriptor;
            }

            public CodeGeneratorRequest getDefaultInstanceForType()
            {
                return CodeGeneratorRequest.getDefaultInstance();
            }

            public CodeGeneratorRequest build()
            {
                CodeGeneratorRequest result = buildPartial();
                if(!result.isInitialized())
                    throw newUninitializedMessageException(result);
                else
                    return result;
            }

            public CodeGeneratorRequest buildPartial()
            {
                CodeGeneratorRequest result = new CodeGeneratorRequest(this);
                int from_bitField0_ = bitField0_;
                int to_bitField0_ = 0;
                if((bitField0_ & 1) != 0)
                {
                    fileToGenerate_ = fileToGenerate_.getUnmodifiableView();
                    bitField0_ = bitField0_ & -2;
                }
                result.fileToGenerate_ = fileToGenerate_;
                if((from_bitField0_ & 2) != 0)
                    to_bitField0_ |= 1;
                result.parameter_ = parameter_;
                if(protoFileBuilder_ == null)
                {
                    if((bitField0_ & 4) != 0)
                    {
                        protoFile_ = Collections.unmodifiableList(protoFile_);
                        bitField0_ = bitField0_ & -5;
                    }
                    result.protoFile_ = protoFile_;
                } else
                {
                    result.protoFile_ = protoFileBuilder_.build();
                }
                if((from_bitField0_ & 8) != 0)
                {
                    if(compilerVersionBuilder_ == null)
                        result.compilerVersion_ = compilerVersion_;
                    else
                        result.compilerVersion_ = (Version)compilerVersionBuilder_.build();
                    to_bitField0_ |= 2;
                }
                result.bitField0_ = to_bitField0_;
                onBuilt();
                return result;
            }

            public Builder clone()
            {
                return (Builder)super.clone();
            }

            public Builder setField(com.google.protobuf.Descriptors.FieldDescriptor field, Object value)
            {
                return (Builder)super.setField(field, value);
            }

            public Builder clearField(com.google.protobuf.Descriptors.FieldDescriptor field)
            {
                return (Builder)super.clearField(field);
            }

            public Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneof)
            {
                return (Builder)super.clearOneof(oneof);
            }

            public Builder setRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor field, int index, Object value)
            {
                return (Builder)super.setRepeatedField(field, index, value);
            }

            public Builder addRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor field, Object value)
            {
                return (Builder)super.addRepeatedField(field, value);
            }

            public Builder mergeFrom(Message other)
            {
                if(other instanceof CodeGeneratorRequest)
                {
                    return mergeFrom((CodeGeneratorRequest)other);
                } else
                {
                    super.mergeFrom(other);
                    return this;
                }
            }

            public Builder mergeFrom(CodeGeneratorRequest other)
            {
                if(other == CodeGeneratorRequest.getDefaultInstance())
                    return this;
                if(!other.fileToGenerate_.isEmpty())
                {
                    if(fileToGenerate_.isEmpty())
                    {
                        fileToGenerate_ = other.fileToGenerate_;
                        bitField0_ = bitField0_ & -2;
                    } else
                    {
                        ensureFileToGenerateIsMutable();
                        fileToGenerate_.addAll(other.fileToGenerate_);
                    }
                    onChanged();
                }
                if(other.hasParameter())
                {
                    bitField0_ |= 2;
                    parameter_ = other.parameter_;
                    onChanged();
                }
                if(protoFileBuilder_ == null)
                {
                    if(!other.protoFile_.isEmpty())
                    {
                        if(protoFile_.isEmpty())
                        {
                            protoFile_ = other.protoFile_;
                            bitField0_ = bitField0_ & -5;
                        } else
                        {
                            ensureProtoFileIsMutable();
                            protoFile_.addAll(other.protoFile_);
                        }
                        onChanged();
                    }
                } else
                if(!other.protoFile_.isEmpty())
                    if(protoFileBuilder_.isEmpty())
                    {
                        protoFileBuilder_.dispose();
                        protoFileBuilder_ = null;
                        protoFile_ = other.protoFile_;
                        bitField0_ = bitField0_ & -5;
                        protoFileBuilder_ = Builder ? getProtoFileFieldBuilder() : null;
                    } else
                    {
                        protoFileBuilder_.addAllMessages(other.protoFile_);
                    }
                if(other.hasCompilerVersion())
                    mergeCompilerVersion(other.getCompilerVersion());
                mergeUnknownFields(other.getUnknownFields());
                onChanged();
                return this;
            }

            public final boolean isInitialized()
            {
                for(int i = 0; i < getProtoFileCount(); i++)
                    if(!getProtoFile(i).isInitialized())
                        return false;

                return true;
            }

            public Builder mergeFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                throws IOException
            {
                if(extensionRegistry == null)
                    throw new NullPointerException();
                try
                {
                    boolean done = false;
                    do
                    {
                        if(done)
                            break;
                        int tag = input.readTag();
                        switch(tag)
                        {
                        case 0: // '\0'
                            done = true;
                            break;

                        case 10: // '\n'
                            ByteString bs = input.readBytes();
                            ensureFileToGenerateIsMutable();
                            fileToGenerate_.add(bs);
                            break;

                        case 18: // '\022'
                            parameter_ = input.readBytes();
                            bitField0_ |= 2;
                            break;

                        case 26: // '\032'
                            input.readMessage(getCompilerVersionFieldBuilder().getBuilder(), extensionRegistry);
                            bitField0_ |= 8;
                            break;

                        case 122: // 'z'
                            com.google.protobuf.DescriptorProtos.FileDescriptorProto m = (com.google.protobuf.DescriptorProtos.FileDescriptorProto)input.readMessage(com.google.protobuf.DescriptorProtos.FileDescriptorProto.PARSER, extensionRegistry);
                            if(protoFileBuilder_ == null)
                            {
                                ensureProtoFileIsMutable();
                                protoFile_.add(m);
                            } else
                            {
                                protoFileBuilder_.addMessage(m);
                            }
                            break;

                        default:
                            if(!super.parseUnknownField(input, extensionRegistry, tag))
                                done = true;
                            break;
                        }
                    } while(true);
                }
                catch(InvalidProtocolBufferException e)
                {
                    throw e.unwrapIOException();
                }
                onChanged();
                break MISSING_BLOCK_LABEL_242;
                Exception exception;
                exception;
                onChanged();
                throw exception;
                return this;
            }

            private void ensureFileToGenerateIsMutable()
            {
                if((bitField0_ & 1) == 0)
                {
                    fileToGenerate_ = new LazyStringArrayList(fileToGenerate_);
                    bitField0_ |= 1;
                }
            }

            public ProtocolStringList getFileToGenerateList()
            {
                return fileToGenerate_.getUnmodifiableView();
            }

            public int getFileToGenerateCount()
            {
                return fileToGenerate_.size();
            }

            public String getFileToGenerate(int index)
            {
                return (String)fileToGenerate_.get(index);
            }

            public ByteString getFileToGenerateBytes(int index)
            {
                return fileToGenerate_.getByteString(index);
            }

            public Builder setFileToGenerate(int index, String value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    ensureFileToGenerateIsMutable();
                    fileToGenerate_.set(index, value);
                    onChanged();
                    return this;
                }
            }

            public Builder addFileToGenerate(String value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    ensureFileToGenerateIsMutable();
                    fileToGenerate_.add(value);
                    onChanged();
                    return this;
                }
            }

            public Builder addAllFileToGenerate(Iterable values)
            {
                ensureFileToGenerateIsMutable();
                com.google.protobuf.AbstractMessageLite.Builder.addAll(values, fileToGenerate_);
                onChanged();
                return this;
            }

            public Builder clearFileToGenerate()
            {
                fileToGenerate_ = LazyStringArrayList.EMPTY;
                bitField0_ = bitField0_ & -2;
                onChanged();
                return this;
            }

            public Builder addFileToGenerateBytes(ByteString value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    ensureFileToGenerateIsMutable();
                    fileToGenerate_.add(value);
                    onChanged();
                    return this;
                }
            }

            public boolean hasParameter()
            {
                return (bitField0_ & 2) != 0;
            }

            public String getParameter()
            {
                Object ref = parameter_;
                if(!(ref instanceof String))
                {
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    if(bs.isValidUtf8())
                        parameter_ = s;
                    return s;
                } else
                {
                    return (String)ref;
                }
            }

            public ByteString getParameterBytes()
            {
                Object ref = parameter_;
                if(ref instanceof String)
                {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    parameter_ = b;
                    return b;
                } else
                {
                    return (ByteString)ref;
                }
            }

            public Builder setParameter(String value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    bitField0_ |= 2;
                    parameter_ = value;
                    onChanged();
                    return this;
                }
            }

            public Builder clearParameter()
            {
                bitField0_ = bitField0_ & -3;
                parameter_ = CodeGeneratorRequest.getDefaultInstance().getParameter();
                onChanged();
                return this;
            }

            public Builder setParameterBytes(ByteString value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    bitField0_ |= 2;
                    parameter_ = value;
                    onChanged();
                    return this;
                }
            }

            private void ensureProtoFileIsMutable()
            {
                if((bitField0_ & 4) == 0)
                {
                    protoFile_ = new ArrayList(protoFile_);
                    bitField0_ |= 4;
                }
            }

            public List getProtoFileList()
            {
                if(protoFileBuilder_ == null)
                    return Collections.unmodifiableList(protoFile_);
                else
                    return protoFileBuilder_.getMessageList();
            }

            public int getProtoFileCount()
            {
                if(protoFileBuilder_ == null)
                    return protoFile_.size();
                else
                    return protoFileBuilder_.getCount();
            }

            public com.google.protobuf.DescriptorProtos.FileDescriptorProto getProtoFile(int index)
            {
                if(protoFileBuilder_ == null)
                    return (com.google.protobuf.DescriptorProtos.FileDescriptorProto)protoFile_.get(index);
                else
                    return (com.google.protobuf.DescriptorProtos.FileDescriptorProto)protoFileBuilder_.getMessage(index);
            }

            public Builder setProtoFile(int index, com.google.protobuf.DescriptorProtos.FileDescriptorProto value)
            {
                if(protoFileBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureProtoFileIsMutable();
                    protoFile_.set(index, value);
                    onChanged();
                } else
                {
                    protoFileBuilder_.setMessage(index, value);
                }
                return this;
            }

            public Builder setProtoFile(int index, com.google.protobuf.DescriptorProtos.FileDescriptorProto.Builder builderForValue)
            {
                if(protoFileBuilder_ == null)
                {
                    ensureProtoFileIsMutable();
                    protoFile_.set(index, builderForValue.build());
                    onChanged();
                } else
                {
                    protoFileBuilder_.setMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addProtoFile(com.google.protobuf.DescriptorProtos.FileDescriptorProto value)
            {
                if(protoFileBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureProtoFileIsMutable();
                    protoFile_.add(value);
                    onChanged();
                } else
                {
                    protoFileBuilder_.addMessage(value);
                }
                return this;
            }

            public Builder addProtoFile(int index, com.google.protobuf.DescriptorProtos.FileDescriptorProto value)
            {
                if(protoFileBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureProtoFileIsMutable();
                    protoFile_.add(index, value);
                    onChanged();
                } else
                {
                    protoFileBuilder_.addMessage(index, value);
                }
                return this;
            }

            public Builder addProtoFile(com.google.protobuf.DescriptorProtos.FileDescriptorProto.Builder builderForValue)
            {
                if(protoFileBuilder_ == null)
                {
                    ensureProtoFileIsMutable();
                    protoFile_.add(builderForValue.build());
                    onChanged();
                } else
                {
                    protoFileBuilder_.addMessage(builderForValue.build());
                }
                return this;
            }

            public Builder addProtoFile(int index, com.google.protobuf.DescriptorProtos.FileDescriptorProto.Builder builderForValue)
            {
                if(protoFileBuilder_ == null)
                {
                    ensureProtoFileIsMutable();
                    protoFile_.add(index, builderForValue.build());
                    onChanged();
                } else
                {
                    protoFileBuilder_.addMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addAllProtoFile(Iterable values)
            {
                if(protoFileBuilder_ == null)
                {
                    ensureProtoFileIsMutable();
                    com.google.protobuf.AbstractMessageLite.Builder.addAll(values, protoFile_);
                    onChanged();
                } else
                {
                    protoFileBuilder_.addAllMessages(values);
                }
                return this;
            }

            public Builder clearProtoFile()
            {
                if(protoFileBuilder_ == null)
                {
                    protoFile_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -5;
                    onChanged();
                } else
                {
                    protoFileBuilder_.clear();
                }
                return this;
            }

            public Builder removeProtoFile(int index)
            {
                if(protoFileBuilder_ == null)
                {
                    ensureProtoFileIsMutable();
                    protoFile_.remove(index);
                    onChanged();
                } else
                {
                    protoFileBuilder_.remove(index);
                }
                return this;
            }

            public com.google.protobuf.DescriptorProtos.FileDescriptorProto.Builder getProtoFileBuilder(int index)
            {
                return (com.google.protobuf.DescriptorProtos.FileDescriptorProto.Builder)getProtoFileFieldBuilder().getBuilder(index);
            }

            public com.google.protobuf.DescriptorProtos.FileDescriptorProtoOrBuilder getProtoFileOrBuilder(int index)
            {
                if(protoFileBuilder_ == null)
                    return (com.google.protobuf.DescriptorProtos.FileDescriptorProtoOrBuilder)protoFile_.get(index);
                else
                    return (com.google.protobuf.DescriptorProtos.FileDescriptorProtoOrBuilder)protoFileBuilder_.getMessageOrBuilder(index);
            }

            public List getProtoFileOrBuilderList()
            {
                if(protoFileBuilder_ != null)
                    return protoFileBuilder_.getMessageOrBuilderList();
                else
                    return Collections.unmodifiableList(protoFile_);
            }

            public com.google.protobuf.DescriptorProtos.FileDescriptorProto.Builder addProtoFileBuilder()
            {
                return (com.google.protobuf.DescriptorProtos.FileDescriptorProto.Builder)getProtoFileFieldBuilder().addBuilder(com.google.protobuf.DescriptorProtos.FileDescriptorProto.getDefaultInstance());
            }

            public com.google.protobuf.DescriptorProtos.FileDescriptorProto.Builder addProtoFileBuilder(int index)
            {
                return (com.google.protobuf.DescriptorProtos.FileDescriptorProto.Builder)getProtoFileFieldBuilder().addBuilder(index, com.google.protobuf.DescriptorProtos.FileDescriptorProto.getDefaultInstance());
            }

            public List getProtoFileBuilderList()
            {
                return getProtoFileFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3 getProtoFileFieldBuilder()
            {
                if(protoFileBuilder_ == null)
                {
                    protoFileBuilder_ = new RepeatedFieldBuilderV3(protoFile_, (bitField0_ & 4) != 0, getParentForChildren(), isClean());
                    protoFile_ = null;
                }
                return protoFileBuilder_;
            }

            public boolean hasCompilerVersion()
            {
                return (bitField0_ & 8) != 0;
            }

            public Version getCompilerVersion()
            {
                if(compilerVersionBuilder_ == null)
                    return compilerVersion_ != null ? compilerVersion_ : Version.getDefaultInstance();
                else
                    return (Version)compilerVersionBuilder_.getMessage();
            }

            public Builder setCompilerVersion(Version value)
            {
                if(compilerVersionBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    compilerVersion_ = value;
                    onChanged();
                } else
                {
                    compilerVersionBuilder_.setMessage(value);
                }
                bitField0_ |= 8;
                return this;
            }

            public Builder setCompilerVersion(Version.Builder builderForValue)
            {
                if(compilerVersionBuilder_ == null)
                {
                    compilerVersion_ = builderForValue.build();
                    onChanged();
                } else
                {
                    compilerVersionBuilder_.setMessage(builderForValue.build());
                }
                bitField0_ |= 8;
                return this;
            }

            public Builder mergeCompilerVersion(Version value)
            {
                if(compilerVersionBuilder_ == null)
                {
                    if((bitField0_ & 8) != 0 && compilerVersion_ != null && compilerVersion_ != Version.getDefaultInstance())
                        compilerVersion_ = Version.newBuilder(compilerVersion_).mergeFrom(value).buildPartial();
                    else
                        compilerVersion_ = value;
                    onChanged();
                } else
                {
                    compilerVersionBuilder_.mergeFrom(value);
                }
                bitField0_ |= 8;
                return this;
            }

            public Builder clearCompilerVersion()
            {
                if(compilerVersionBuilder_ == null)
                {
                    compilerVersion_ = null;
                    onChanged();
                } else
                {
                    compilerVersionBuilder_.clear();
                }
                bitField0_ = bitField0_ & -9;
                return this;
            }

            public Version.Builder getCompilerVersionBuilder()
            {
                bitField0_ |= 8;
                onChanged();
                return (Version.Builder)getCompilerVersionFieldBuilder().getBuilder();
            }

            public VersionOrBuilder getCompilerVersionOrBuilder()
            {
                if(compilerVersionBuilder_ != null)
                    return (VersionOrBuilder)compilerVersionBuilder_.getMessageOrBuilder();
                else
                    return compilerVersion_ != null ? compilerVersion_ : Version.getDefaultInstance();
            }

            private SingleFieldBuilderV3 getCompilerVersionFieldBuilder()
            {
                if(compilerVersionBuilder_ == null)
                {
                    compilerVersionBuilder_ = new SingleFieldBuilderV3(getCompilerVersion(), getParentForChildren(), isClean());
                    compilerVersion_ = null;
                }
                return compilerVersionBuilder_;
            }

            public final Builder setUnknownFields(UnknownFieldSet unknownFields)
            {
                return (Builder)super.setUnknownFields(unknownFields);
            }

            public final Builder mergeUnknownFields(UnknownFieldSet unknownFields)
            {
                return (Builder)super.mergeUnknownFields(unknownFields);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return mergeUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return setUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder addRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return addRepeatedField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder setRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, int i, Object obj)
            {
                return setRepeatedField(fielddescriptor, i, obj);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneofdescriptor)
            {
                return clearOneof(oneofdescriptor);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clearField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor)
            {
                return clearField(fielddescriptor);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder setField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return setField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clear()
            {
                return clear();
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clone()
            {
                return clone();
            }

            public volatile com.google.protobuf.AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return mergeUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder mergeFrom(Message message)
            {
                return mergeFrom(message);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder clear()
            {
                return clear();
            }

            public volatile com.google.protobuf.AbstractMessage.Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneofdescriptor)
            {
                return clearOneof(oneofdescriptor);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder clone()
            {
                return clone();
            }

            public volatile com.google.protobuf.Message.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return mergeUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.Message.Builder setUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return setUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.Message.Builder addRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return addRepeatedField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.Message.Builder setRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, int i, Object obj)
            {
                return setRepeatedField(fielddescriptor, i, obj);
            }

            public volatile com.google.protobuf.Message.Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneofdescriptor)
            {
                return clearOneof(oneofdescriptor);
            }

            public volatile com.google.protobuf.Message.Builder clearField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor)
            {
                return clearField(fielddescriptor);
            }

            public volatile com.google.protobuf.Message.Builder setField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return setField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.Message.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.Message.Builder clone()
            {
                return clone();
            }

            public volatile Message buildPartial()
            {
                return buildPartial();
            }

            public volatile Message build()
            {
                return build();
            }

            public volatile com.google.protobuf.Message.Builder mergeFrom(Message message)
            {
                return mergeFrom(message);
            }

            public volatile com.google.protobuf.Message.Builder clear()
            {
                return clear();
            }

            public volatile com.google.protobuf.MessageLite.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.MessageLite.Builder clone()
            {
                return clone();
            }

            public volatile MessageLite buildPartial()
            {
                return buildPartial();
            }

            public volatile MessageLite build()
            {
                return build();
            }

            public volatile com.google.protobuf.MessageLite.Builder clear()
            {
                return clear();
            }

            public volatile MessageLite getDefaultInstanceForType()
            {
                return getDefaultInstanceForType();
            }

            public volatile Message getDefaultInstanceForType()
            {
                return getDefaultInstanceForType();
            }

            public volatile com.google.protobuf.AbstractMessageLite.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.AbstractMessageLite.Builder clone()
            {
                return clone();
            }

            public volatile Object clone()
                throws CloneNotSupportedException
            {
                return clone();
            }

            public volatile List getFileToGenerateList()
            {
                return getFileToGenerateList();
            }

            private int bitField0_;
            private LazyStringList fileToGenerate_;
            private Object parameter_;
            private List protoFile_;
            private RepeatedFieldBuilderV3 protoFileBuilder_;
            private Version compilerVersion_;
            private SingleFieldBuilderV3 compilerVersionBuilder_;

            private Builder()
            {
                fileToGenerate_ = LazyStringArrayList.EMPTY;
                parameter_ = "";
                protoFile_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private Builder(com.google.protobuf.GeneratedMessageV3.BuilderParent parent)
            {
                super(parent);
                fileToGenerate_ = LazyStringArrayList.EMPTY;
                parameter_ = "";
                protoFile_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }


        }


        protected Object newInstance(com.google.protobuf.GeneratedMessageV3.UnusedPrivateParameter unused)
        {
            return new CodeGeneratorRequest();
        }

        public final UnknownFieldSet getUnknownFields()
        {
            return unknownFields;
        }

        public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
        {
            return PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorRequest_descriptor;
        }

        protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
        {
            return PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(com/google/protobuf/compiler/PluginProtos$CodeGeneratorRequest, com/google/protobuf/compiler/PluginProtos$CodeGeneratorRequest$Builder);
        }

        public ProtocolStringList getFileToGenerateList()
        {
            return fileToGenerate_;
        }

        public int getFileToGenerateCount()
        {
            return fileToGenerate_.size();
        }

        public String getFileToGenerate(int index)
        {
            return (String)fileToGenerate_.get(index);
        }

        public ByteString getFileToGenerateBytes(int index)
        {
            return fileToGenerate_.getByteString(index);
        }

        public boolean hasParameter()
        {
            return (bitField0_ & 1) != 0;
        }

        public String getParameter()
        {
            Object ref = parameter_;
            if(ref instanceof String)
                return (String)ref;
            ByteString bs = (ByteString)ref;
            String s = bs.toStringUtf8();
            if(bs.isValidUtf8())
                parameter_ = s;
            return s;
        }

        public ByteString getParameterBytes()
        {
            Object ref = parameter_;
            if(ref instanceof String)
            {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                parameter_ = b;
                return b;
            } else
            {
                return (ByteString)ref;
            }
        }

        public List getProtoFileList()
        {
            return protoFile_;
        }

        public List getProtoFileOrBuilderList()
        {
            return protoFile_;
        }

        public int getProtoFileCount()
        {
            return protoFile_.size();
        }

        public com.google.protobuf.DescriptorProtos.FileDescriptorProto getProtoFile(int index)
        {
            return (com.google.protobuf.DescriptorProtos.FileDescriptorProto)protoFile_.get(index);
        }

        public com.google.protobuf.DescriptorProtos.FileDescriptorProtoOrBuilder getProtoFileOrBuilder(int index)
        {
            return (com.google.protobuf.DescriptorProtos.FileDescriptorProtoOrBuilder)protoFile_.get(index);
        }

        public boolean hasCompilerVersion()
        {
            return (bitField0_ & 2) != 0;
        }

        public Version getCompilerVersion()
        {
            return compilerVersion_ != null ? compilerVersion_ : Version.getDefaultInstance();
        }

        public VersionOrBuilder getCompilerVersionOrBuilder()
        {
            return compilerVersion_ != null ? compilerVersion_ : Version.getDefaultInstance();
        }

        public final boolean isInitialized()
        {
            byte isInitialized = memoizedIsInitialized;
            if(isInitialized == 1)
                return true;
            if(isInitialized == 0)
                return false;
            for(int i = 0; i < getProtoFileCount(); i++)
                if(!getProtoFile(i).isInitialized())
                {
                    memoizedIsInitialized = 0;
                    return false;
                }

            memoizedIsInitialized = 1;
            return true;
        }

        public void writeTo(CodedOutputStream output)
            throws IOException
        {
            for(int i = 0; i < fileToGenerate_.size(); i++)
                GeneratedMessageV3.writeString(output, 1, fileToGenerate_.getRaw(i));

            if((bitField0_ & 1) != 0)
                GeneratedMessageV3.writeString(output, 2, parameter_);
            if((bitField0_ & 2) != 0)
                output.writeMessage(3, getCompilerVersion());
            for(int i = 0; i < protoFile_.size(); i++)
                output.writeMessage(15, (MessageLite)protoFile_.get(i));

            getUnknownFields().writeTo(output);
        }

        public int getSerializedSize()
        {
            int size = memoizedSize;
            if(size != -1)
                return size;
            size = 0;
            int dataSize = 0;
            for(int i = 0; i < fileToGenerate_.size(); i++)
                dataSize += computeStringSizeNoTag(fileToGenerate_.getRaw(i));

            size += dataSize;
            size += 1 * getFileToGenerateList().size();
            if((bitField0_ & 1) != 0)
                size += GeneratedMessageV3.computeStringSize(2, parameter_);
            if((bitField0_ & 2) != 0)
                size += CodedOutputStream.computeMessageSize(3, getCompilerVersion());
            for(int i = 0; i < protoFile_.size(); i++)
                size += CodedOutputStream.computeMessageSize(15, (MessageLite)protoFile_.get(i));

            size += getUnknownFields().getSerializedSize();
            memoizedSize = size;
            return size;
        }

        public boolean equals(Object obj)
        {
            if(obj == this)
                return true;
            if(!(obj instanceof CodeGeneratorRequest))
                return super.equals(obj);
            CodeGeneratorRequest other = (CodeGeneratorRequest)obj;
            if(!getFileToGenerateList().equals(other.getFileToGenerateList()))
                return false;
            if(hasParameter() != other.hasParameter())
                return false;
            if(hasParameter() && !getParameter().equals(other.getParameter()))
                return false;
            if(!getProtoFileList().equals(other.getProtoFileList()))
                return false;
            if(hasCompilerVersion() != other.hasCompilerVersion())
                return false;
            if(hasCompilerVersion() && !getCompilerVersion().equals(other.getCompilerVersion()))
                return false;
            return getUnknownFields().equals(other.getUnknownFields());
        }

        public int hashCode()
        {
            if(memoizedHashCode != 0)
                return memoizedHashCode;
            int hash = 41;
            hash = 19 * hash + getDescriptor().hashCode();
            if(getFileToGenerateCount() > 0)
            {
                hash = 37 * hash + 1;
                hash = 53 * hash + getFileToGenerateList().hashCode();
            }
            if(hasParameter())
            {
                hash = 37 * hash + 2;
                hash = 53 * hash + getParameter().hashCode();
            }
            if(getProtoFileCount() > 0)
            {
                hash = 37 * hash + 15;
                hash = 53 * hash + getProtoFileList().hashCode();
            }
            if(hasCompilerVersion())
            {
                hash = 37 * hash + 3;
                hash = 53 * hash + getCompilerVersion().hashCode();
            }
            hash = 29 * hash + getUnknownFields().hashCode();
            memoizedHashCode = hash;
            return hash;
        }

        public static CodeGeneratorRequest parseFrom(ByteBuffer data)
            throws InvalidProtocolBufferException
        {
            return (CodeGeneratorRequest)PARSER.parseFrom(data);
        }

        public static CodeGeneratorRequest parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (CodeGeneratorRequest)PARSER.parseFrom(data, extensionRegistry);
        }

        public static CodeGeneratorRequest parseFrom(ByteString data)
            throws InvalidProtocolBufferException
        {
            return (CodeGeneratorRequest)PARSER.parseFrom(data);
        }

        public static CodeGeneratorRequest parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (CodeGeneratorRequest)PARSER.parseFrom(data, extensionRegistry);
        }

        public static CodeGeneratorRequest parseFrom(byte data[])
            throws InvalidProtocolBufferException
        {
            return (CodeGeneratorRequest)PARSER.parseFrom(data);
        }

        public static CodeGeneratorRequest parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (CodeGeneratorRequest)PARSER.parseFrom(data, extensionRegistry);
        }

        public static CodeGeneratorRequest parseFrom(InputStream input)
            throws IOException
        {
            return (CodeGeneratorRequest)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static CodeGeneratorRequest parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (CodeGeneratorRequest)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static CodeGeneratorRequest parseDelimitedFrom(InputStream input)
            throws IOException
        {
            return (CodeGeneratorRequest)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
        }

        public static CodeGeneratorRequest parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (CodeGeneratorRequest)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static CodeGeneratorRequest parseFrom(CodedInputStream input)
            throws IOException
        {
            return (CodeGeneratorRequest)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static CodeGeneratorRequest parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (CodeGeneratorRequest)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public Builder newBuilderForType()
        {
            return newBuilder();
        }

        public static Builder newBuilder()
        {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(CodeGeneratorRequest prototype)
        {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
        }

        public Builder toBuilder()
        {
            return this != DEFAULT_INSTANCE ? (new Builder()).mergeFrom(this) : new Builder();
        }

        protected Builder newBuilderForType(com.google.protobuf.GeneratedMessageV3.BuilderParent parent)
        {
            Builder builder = new Builder(parent);
            return builder;
        }

        public static CodeGeneratorRequest getDefaultInstance()
        {
            return DEFAULT_INSTANCE;
        }

        public static Parser parser()
        {
            return PARSER;
        }

        public Parser getParserForType()
        {
            return PARSER;
        }

        public CodeGeneratorRequest getDefaultInstanceForType()
        {
            return DEFAULT_INSTANCE;
        }

        protected volatile com.google.protobuf.Message.Builder newBuilderForType(com.google.protobuf.GeneratedMessageV3.BuilderParent builderparent)
        {
            return newBuilderForType(builderparent);
        }

        public volatile com.google.protobuf.Message.Builder toBuilder()
        {
            return toBuilder();
        }

        public volatile com.google.protobuf.Message.Builder newBuilderForType()
        {
            return newBuilderForType();
        }

        public volatile com.google.protobuf.MessageLite.Builder toBuilder()
        {
            return toBuilder();
        }

        public volatile com.google.protobuf.MessageLite.Builder newBuilderForType()
        {
            return newBuilderForType();
        }

        public volatile MessageLite getDefaultInstanceForType()
        {
            return getDefaultInstanceForType();
        }

        public volatile Message getDefaultInstanceForType()
        {
            return getDefaultInstanceForType();
        }

        public volatile List getFileToGenerateList()
        {
            return getFileToGenerateList();
        }

        private static final long serialVersionUID = 0L;
        private int bitField0_;
        public static final int FILE_TO_GENERATE_FIELD_NUMBER = 1;
        private LazyStringList fileToGenerate_;
        public static final int PARAMETER_FIELD_NUMBER = 2;
        private volatile Object parameter_;
        public static final int PROTO_FILE_FIELD_NUMBER = 15;
        private List protoFile_;
        public static final int COMPILER_VERSION_FIELD_NUMBER = 3;
        private Version compilerVersion_;
        private byte memoizedIsInitialized;
        private static final CodeGeneratorRequest DEFAULT_INSTANCE = new CodeGeneratorRequest();
        /**
         * @deprecated Field PARSER is deprecated
         */
        public static final Parser PARSER = new AbstractParser() {

            public CodeGeneratorRequest parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                throws InvalidProtocolBufferException
            {
                Builder builder = CodeGeneratorRequest.newBuilder();
                try
                {
                    builder.mergeFrom(input, extensionRegistry);
                }
                catch(InvalidProtocolBufferException e)
                {
                    throw e.setUnfinishedMessage(builder.buildPartial());
                }
                catch(UninitializedMessageException e)
                {
                    throw e.asInvalidProtocolBufferException().setUnfinishedMessage(builder.buildPartial());
                }
                catch(IOException e)
                {
                    throw (new InvalidProtocolBufferException(e)).setUnfinishedMessage(builder.buildPartial());
                }
                return builder.buildPartial();
            }

            public volatile Object parsePartialFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws InvalidProtocolBufferException
            {
                return parsePartialFrom(codedinputstream, extensionregistrylite);
            }

        }
;












        private CodeGeneratorRequest(com.google.protobuf.GeneratedMessageV3.Builder builder)
        {
            super(builder);
            memoizedIsInitialized = -1;
        }

        private CodeGeneratorRequest()
        {
            memoizedIsInitialized = -1;
            fileToGenerate_ = LazyStringArrayList.EMPTY;
            parameter_ = "";
            protoFile_ = Collections.emptyList();
        }

    }

    public static interface CodeGeneratorRequestOrBuilder
        extends MessageOrBuilder
    {

        public abstract List getFileToGenerateList();

        public abstract int getFileToGenerateCount();

        public abstract String getFileToGenerate(int i);

        public abstract ByteString getFileToGenerateBytes(int i);

        public abstract boolean hasParameter();

        public abstract String getParameter();

        public abstract ByteString getParameterBytes();

        public abstract List getProtoFileList();

        public abstract com.google.protobuf.DescriptorProtos.FileDescriptorProto getProtoFile(int i);

        public abstract int getProtoFileCount();

        public abstract List getProtoFileOrBuilderList();

        public abstract com.google.protobuf.DescriptorProtos.FileDescriptorProtoOrBuilder getProtoFileOrBuilder(int i);

        public abstract boolean hasCompilerVersion();

        public abstract Version getCompilerVersion();

        public abstract VersionOrBuilder getCompilerVersionOrBuilder();
    }

    public static final class Version extends GeneratedMessageV3
        implements VersionOrBuilder
    {
        public static final class Builder extends com.google.protobuf.GeneratedMessageV3.Builder
            implements VersionOrBuilder
        {

            public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
            {
                return PluginProtos.internal_static_google_protobuf_compiler_Version_descriptor;
            }

            protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
            {
                return PluginProtos.internal_static_google_protobuf_compiler_Version_fieldAccessorTable.ensureFieldAccessorsInitialized(com/google/protobuf/compiler/PluginProtos$Version, com/google/protobuf/compiler/PluginProtos$Version$Builder);
            }

            public Builder clear()
            {
                super.clear();
                major_ = 0;
                bitField0_ = bitField0_ & -2;
                minor_ = 0;
                bitField0_ = bitField0_ & -3;
                patch_ = 0;
                bitField0_ = bitField0_ & -5;
                suffix_ = "";
                bitField0_ = bitField0_ & -9;
                return this;
            }

            public com.google.protobuf.Descriptors.Descriptor getDescriptorForType()
            {
                return PluginProtos.internal_static_google_protobuf_compiler_Version_descriptor;
            }

            public Version getDefaultInstanceForType()
            {
                return Version.getDefaultInstance();
            }

            public Version build()
            {
                Version result = buildPartial();
                if(!result.isInitialized())
                    throw newUninitializedMessageException(result);
                else
                    return result;
            }

            public Version buildPartial()
            {
                Version result = new Version(this);
                int from_bitField0_ = bitField0_;
                int to_bitField0_ = 0;
                if((from_bitField0_ & 1) != 0)
                {
                    result.major_ = major_;
                    to_bitField0_ |= 1;
                }
                if((from_bitField0_ & 2) != 0)
                {
                    result.minor_ = minor_;
                    to_bitField0_ |= 2;
                }
                if((from_bitField0_ & 4) != 0)
                {
                    result.patch_ = patch_;
                    to_bitField0_ |= 4;
                }
                if((from_bitField0_ & 8) != 0)
                    to_bitField0_ |= 8;
                result.suffix_ = suffix_;
                result.bitField0_ = to_bitField0_;
                onBuilt();
                return result;
            }

            public Builder clone()
            {
                return (Builder)super.clone();
            }

            public Builder setField(com.google.protobuf.Descriptors.FieldDescriptor field, Object value)
            {
                return (Builder)super.setField(field, value);
            }

            public Builder clearField(com.google.protobuf.Descriptors.FieldDescriptor field)
            {
                return (Builder)super.clearField(field);
            }

            public Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneof)
            {
                return (Builder)super.clearOneof(oneof);
            }

            public Builder setRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor field, int index, Object value)
            {
                return (Builder)super.setRepeatedField(field, index, value);
            }

            public Builder addRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor field, Object value)
            {
                return (Builder)super.addRepeatedField(field, value);
            }

            public Builder mergeFrom(Message other)
            {
                if(other instanceof Version)
                {
                    return mergeFrom((Version)other);
                } else
                {
                    super.mergeFrom(other);
                    return this;
                }
            }

            public Builder mergeFrom(Version other)
            {
                if(other == Version.getDefaultInstance())
                    return this;
                if(other.hasMajor())
                    setMajor(other.getMajor());
                if(other.hasMinor())
                    setMinor(other.getMinor());
                if(other.hasPatch())
                    setPatch(other.getPatch());
                if(other.hasSuffix())
                {
                    bitField0_ |= 8;
                    suffix_ = other.suffix_;
                    onChanged();
                }
                mergeUnknownFields(other.getUnknownFields());
                onChanged();
                return this;
            }

            public final boolean isInitialized()
            {
                return true;
            }

            public Builder mergeFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                throws IOException
            {
                if(extensionRegistry == null)
                    throw new NullPointerException();
                try
                {
                    boolean done = false;
                    do
                    {
                        if(done)
                            break;
                        int tag = input.readTag();
                        switch(tag)
                        {
                        case 0: // '\0'
                            done = true;
                            break;

                        case 8: // '\b'
                            major_ = input.readInt32();
                            bitField0_ |= 1;
                            break;

                        case 16: // '\020'
                            minor_ = input.readInt32();
                            bitField0_ |= 2;
                            break;

                        case 24: // '\030'
                            patch_ = input.readInt32();
                            bitField0_ |= 4;
                            break;

                        case 34: // '"'
                            suffix_ = input.readBytes();
                            bitField0_ |= 8;
                            break;

                        default:
                            if(!super.parseUnknownField(input, extensionRegistry, tag))
                                done = true;
                            break;
                        }
                    } while(true);
                }
                catch(InvalidProtocolBufferException e)
                {
                    throw e.unwrapIOException();
                }
                onChanged();
                break MISSING_BLOCK_LABEL_204;
                Exception exception;
                exception;
                onChanged();
                throw exception;
                return this;
            }

            public boolean hasMajor()
            {
                return (bitField0_ & 1) != 0;
            }

            public int getMajor()
            {
                return major_;
            }

            public Builder setMajor(int value)
            {
                bitField0_ |= 1;
                major_ = value;
                onChanged();
                return this;
            }

            public Builder clearMajor()
            {
                bitField0_ = bitField0_ & -2;
                major_ = 0;
                onChanged();
                return this;
            }

            public boolean hasMinor()
            {
                return (bitField0_ & 2) != 0;
            }

            public int getMinor()
            {
                return minor_;
            }

            public Builder setMinor(int value)
            {
                bitField0_ |= 2;
                minor_ = value;
                onChanged();
                return this;
            }

            public Builder clearMinor()
            {
                bitField0_ = bitField0_ & -3;
                minor_ = 0;
                onChanged();
                return this;
            }

            public boolean hasPatch()
            {
                return (bitField0_ & 4) != 0;
            }

            public int getPatch()
            {
                return patch_;
            }

            public Builder setPatch(int value)
            {
                bitField0_ |= 4;
                patch_ = value;
                onChanged();
                return this;
            }

            public Builder clearPatch()
            {
                bitField0_ = bitField0_ & -5;
                patch_ = 0;
                onChanged();
                return this;
            }

            public boolean hasSuffix()
            {
                return (bitField0_ & 8) != 0;
            }

            public String getSuffix()
            {
                Object ref = suffix_;
                if(!(ref instanceof String))
                {
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    if(bs.isValidUtf8())
                        suffix_ = s;
                    return s;
                } else
                {
                    return (String)ref;
                }
            }

            public ByteString getSuffixBytes()
            {
                Object ref = suffix_;
                if(ref instanceof String)
                {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    suffix_ = b;
                    return b;
                } else
                {
                    return (ByteString)ref;
                }
            }

            public Builder setSuffix(String value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    bitField0_ |= 8;
                    suffix_ = value;
                    onChanged();
                    return this;
                }
            }

            public Builder clearSuffix()
            {
                bitField0_ = bitField0_ & -9;
                suffix_ = Version.getDefaultInstance().getSuffix();
                onChanged();
                return this;
            }

            public Builder setSuffixBytes(ByteString value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    bitField0_ |= 8;
                    suffix_ = value;
                    onChanged();
                    return this;
                }
            }

            public final Builder setUnknownFields(UnknownFieldSet unknownFields)
            {
                return (Builder)super.setUnknownFields(unknownFields);
            }

            public final Builder mergeUnknownFields(UnknownFieldSet unknownFields)
            {
                return (Builder)super.mergeUnknownFields(unknownFields);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return mergeUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return setUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder addRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return addRepeatedField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder setRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, int i, Object obj)
            {
                return setRepeatedField(fielddescriptor, i, obj);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneofdescriptor)
            {
                return clearOneof(oneofdescriptor);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clearField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor)
            {
                return clearField(fielddescriptor);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder setField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return setField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clear()
            {
                return clear();
            }

            public volatile com.google.protobuf.GeneratedMessageV3.Builder clone()
            {
                return clone();
            }

            public volatile com.google.protobuf.AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return mergeUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder mergeFrom(Message message)
            {
                return mergeFrom(message);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder clear()
            {
                return clear();
            }

            public volatile com.google.protobuf.AbstractMessage.Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneofdescriptor)
            {
                return clearOneof(oneofdescriptor);
            }

            public volatile com.google.protobuf.AbstractMessage.Builder clone()
            {
                return clone();
            }

            public volatile com.google.protobuf.Message.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return mergeUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.Message.Builder setUnknownFields(UnknownFieldSet unknownfieldset)
            {
                return setUnknownFields(unknownfieldset);
            }

            public volatile com.google.protobuf.Message.Builder addRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return addRepeatedField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.Message.Builder setRepeatedField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, int i, Object obj)
            {
                return setRepeatedField(fielddescriptor, i, obj);
            }

            public volatile com.google.protobuf.Message.Builder clearOneof(com.google.protobuf.Descriptors.OneofDescriptor oneofdescriptor)
            {
                return clearOneof(oneofdescriptor);
            }

            public volatile com.google.protobuf.Message.Builder clearField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor)
            {
                return clearField(fielddescriptor);
            }

            public volatile com.google.protobuf.Message.Builder setField(com.google.protobuf.Descriptors.FieldDescriptor fielddescriptor, Object obj)
            {
                return setField(fielddescriptor, obj);
            }

            public volatile com.google.protobuf.Message.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.Message.Builder clone()
            {
                return clone();
            }

            public volatile Message buildPartial()
            {
                return buildPartial();
            }

            public volatile Message build()
            {
                return build();
            }

            public volatile com.google.protobuf.Message.Builder mergeFrom(Message message)
            {
                return mergeFrom(message);
            }

            public volatile com.google.protobuf.Message.Builder clear()
            {
                return clear();
            }

            public volatile com.google.protobuf.MessageLite.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.MessageLite.Builder clone()
            {
                return clone();
            }

            public volatile MessageLite buildPartial()
            {
                return buildPartial();
            }

            public volatile MessageLite build()
            {
                return build();
            }

            public volatile com.google.protobuf.MessageLite.Builder clear()
            {
                return clear();
            }

            public volatile MessageLite getDefaultInstanceForType()
            {
                return getDefaultInstanceForType();
            }

            public volatile Message getDefaultInstanceForType()
            {
                return getDefaultInstanceForType();
            }

            public volatile com.google.protobuf.AbstractMessageLite.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws IOException
            {
                return mergeFrom(codedinputstream, extensionregistrylite);
            }

            public volatile com.google.protobuf.AbstractMessageLite.Builder clone()
            {
                return clone();
            }

            public volatile Object clone()
                throws CloneNotSupportedException
            {
                return clone();
            }

            private int bitField0_;
            private int major_;
            private int minor_;
            private int patch_;
            private Object suffix_;

            private Builder()
            {
                suffix_ = "";
            }

            private Builder(com.google.protobuf.GeneratedMessageV3.BuilderParent parent)
            {
                super(parent);
                suffix_ = "";
            }


        }


        protected Object newInstance(com.google.protobuf.GeneratedMessageV3.UnusedPrivateParameter unused)
        {
            return new Version();
        }

        public final UnknownFieldSet getUnknownFields()
        {
            return unknownFields;
        }

        public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
        {
            return PluginProtos.internal_static_google_protobuf_compiler_Version_descriptor;
        }

        protected com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
        {
            return PluginProtos.internal_static_google_protobuf_compiler_Version_fieldAccessorTable.ensureFieldAccessorsInitialized(com/google/protobuf/compiler/PluginProtos$Version, com/google/protobuf/compiler/PluginProtos$Version$Builder);
        }

        public boolean hasMajor()
        {
            return (bitField0_ & 1) != 0;
        }

        public int getMajor()
        {
            return major_;
        }

        public boolean hasMinor()
        {
            return (bitField0_ & 2) != 0;
        }

        public int getMinor()
        {
            return minor_;
        }

        public boolean hasPatch()
        {
            return (bitField0_ & 4) != 0;
        }

        public int getPatch()
        {
            return patch_;
        }

        public boolean hasSuffix()
        {
            return (bitField0_ & 8) != 0;
        }

        public String getSuffix()
        {
            Object ref = suffix_;
            if(ref instanceof String)
                return (String)ref;
            ByteString bs = (ByteString)ref;
            String s = bs.toStringUtf8();
            if(bs.isValidUtf8())
                suffix_ = s;
            return s;
        }

        public ByteString getSuffixBytes()
        {
            Object ref = suffix_;
            if(ref instanceof String)
            {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                suffix_ = b;
                return b;
            } else
            {
                return (ByteString)ref;
            }
        }

        public final boolean isInitialized()
        {
            byte isInitialized = memoizedIsInitialized;
            if(isInitialized == 1)
                return true;
            if(isInitialized == 0)
            {
                return false;
            } else
            {
                memoizedIsInitialized = 1;
                return true;
            }
        }

        public void writeTo(CodedOutputStream output)
            throws IOException
        {
            if((bitField0_ & 1) != 0)
                output.writeInt32(1, major_);
            if((bitField0_ & 2) != 0)
                output.writeInt32(2, minor_);
            if((bitField0_ & 4) != 0)
                output.writeInt32(3, patch_);
            if((bitField0_ & 8) != 0)
                GeneratedMessageV3.writeString(output, 4, suffix_);
            getUnknownFields().writeTo(output);
        }

        public int getSerializedSize()
        {
            int size = memoizedSize;
            if(size != -1)
                return size;
            size = 0;
            if((bitField0_ & 1) != 0)
                size += CodedOutputStream.computeInt32Size(1, major_);
            if((bitField0_ & 2) != 0)
                size += CodedOutputStream.computeInt32Size(2, minor_);
            if((bitField0_ & 4) != 0)
                size += CodedOutputStream.computeInt32Size(3, patch_);
            if((bitField0_ & 8) != 0)
                size += GeneratedMessageV3.computeStringSize(4, suffix_);
            size += getUnknownFields().getSerializedSize();
            memoizedSize = size;
            return size;
        }

        public boolean equals(Object obj)
        {
            if(obj == this)
                return true;
            if(!(obj instanceof Version))
                return super.equals(obj);
            Version other = (Version)obj;
            if(hasMajor() != other.hasMajor())
                return false;
            if(hasMajor() && getMajor() != other.getMajor())
                return false;
            if(hasMinor() != other.hasMinor())
                return false;
            if(hasMinor() && getMinor() != other.getMinor())
                return false;
            if(hasPatch() != other.hasPatch())
                return false;
            if(hasPatch() && getPatch() != other.getPatch())
                return false;
            if(hasSuffix() != other.hasSuffix())
                return false;
            if(hasSuffix() && !getSuffix().equals(other.getSuffix()))
                return false;
            return getUnknownFields().equals(other.getUnknownFields());
        }

        public int hashCode()
        {
            if(memoizedHashCode != 0)
                return memoizedHashCode;
            int hash = 41;
            hash = 19 * hash + getDescriptor().hashCode();
            if(hasMajor())
            {
                hash = 37 * hash + 1;
                hash = 53 * hash + getMajor();
            }
            if(hasMinor())
            {
                hash = 37 * hash + 2;
                hash = 53 * hash + getMinor();
            }
            if(hasPatch())
            {
                hash = 37 * hash + 3;
                hash = 53 * hash + getPatch();
            }
            if(hasSuffix())
            {
                hash = 37 * hash + 4;
                hash = 53 * hash + getSuffix().hashCode();
            }
            hash = 29 * hash + getUnknownFields().hashCode();
            memoizedHashCode = hash;
            return hash;
        }

        public static Version parseFrom(ByteBuffer data)
            throws InvalidProtocolBufferException
        {
            return (Version)PARSER.parseFrom(data);
        }

        public static Version parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (Version)PARSER.parseFrom(data, extensionRegistry);
        }

        public static Version parseFrom(ByteString data)
            throws InvalidProtocolBufferException
        {
            return (Version)PARSER.parseFrom(data);
        }

        public static Version parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (Version)PARSER.parseFrom(data, extensionRegistry);
        }

        public static Version parseFrom(byte data[])
            throws InvalidProtocolBufferException
        {
            return (Version)PARSER.parseFrom(data);
        }

        public static Version parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (Version)PARSER.parseFrom(data, extensionRegistry);
        }

        public static Version parseFrom(InputStream input)
            throws IOException
        {
            return (Version)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static Version parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (Version)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static Version parseDelimitedFrom(InputStream input)
            throws IOException
        {
            return (Version)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
        }

        public static Version parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (Version)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static Version parseFrom(CodedInputStream input)
            throws IOException
        {
            return (Version)GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static Version parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (Version)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public Builder newBuilderForType()
        {
            return newBuilder();
        }

        public static Builder newBuilder()
        {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(Version prototype)
        {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
        }

        public Builder toBuilder()
        {
            return this != DEFAULT_INSTANCE ? (new Builder()).mergeFrom(this) : new Builder();
        }

        protected Builder newBuilderForType(com.google.protobuf.GeneratedMessageV3.BuilderParent parent)
        {
            Builder builder = new Builder(parent);
            return builder;
        }

        public static Version getDefaultInstance()
        {
            return DEFAULT_INSTANCE;
        }

        public static Parser parser()
        {
            return PARSER;
        }

        public Parser getParserForType()
        {
            return PARSER;
        }

        public Version getDefaultInstanceForType()
        {
            return DEFAULT_INSTANCE;
        }

        protected volatile com.google.protobuf.Message.Builder newBuilderForType(com.google.protobuf.GeneratedMessageV3.BuilderParent builderparent)
        {
            return newBuilderForType(builderparent);
        }

        public volatile com.google.protobuf.Message.Builder toBuilder()
        {
            return toBuilder();
        }

        public volatile com.google.protobuf.Message.Builder newBuilderForType()
        {
            return newBuilderForType();
        }

        public volatile com.google.protobuf.MessageLite.Builder toBuilder()
        {
            return toBuilder();
        }

        public volatile com.google.protobuf.MessageLite.Builder newBuilderForType()
        {
            return newBuilderForType();
        }

        public volatile MessageLite getDefaultInstanceForType()
        {
            return getDefaultInstanceForType();
        }

        public volatile Message getDefaultInstanceForType()
        {
            return getDefaultInstanceForType();
        }

        private static final long serialVersionUID = 0L;
        private int bitField0_;
        public static final int MAJOR_FIELD_NUMBER = 1;
        private int major_;
        public static final int MINOR_FIELD_NUMBER = 2;
        private int minor_;
        public static final int PATCH_FIELD_NUMBER = 3;
        private int patch_;
        public static final int SUFFIX_FIELD_NUMBER = 4;
        private volatile Object suffix_;
        private byte memoizedIsInitialized;
        private static final Version DEFAULT_INSTANCE = new Version();
        /**
         * @deprecated Field PARSER is deprecated
         */
        public static final Parser PARSER = new AbstractParser() {

            public Version parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                throws InvalidProtocolBufferException
            {
                Builder builder = Version.newBuilder();
                try
                {
                    builder.mergeFrom(input, extensionRegistry);
                }
                catch(InvalidProtocolBufferException e)
                {
                    throw e.setUnfinishedMessage(builder.buildPartial());
                }
                catch(UninitializedMessageException e)
                {
                    throw e.asInvalidProtocolBufferException().setUnfinishedMessage(builder.buildPartial());
                }
                catch(IOException e)
                {
                    throw (new InvalidProtocolBufferException(e)).setUnfinishedMessage(builder.buildPartial());
                }
                return builder.buildPartial();
            }

            public volatile Object parsePartialFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws InvalidProtocolBufferException
            {
                return parsePartialFrom(codedinputstream, extensionregistrylite);
            }

        }
;








        private Version(com.google.protobuf.GeneratedMessageV3.Builder builder)
        {
            super(builder);
            memoizedIsInitialized = -1;
        }

        private Version()
        {
            memoizedIsInitialized = -1;
            suffix_ = "";
        }

    }

    public static interface VersionOrBuilder
        extends MessageOrBuilder
    {

        public abstract boolean hasMajor();

        public abstract int getMajor();

        public abstract boolean hasMinor();

        public abstract int getMinor();

        public abstract boolean hasPatch();

        public abstract int getPatch();

        public abstract boolean hasSuffix();

        public abstract String getSuffix();

        public abstract ByteString getSuffixBytes();
    }


    private PluginProtos()
    {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionregistrylite)
    {
    }

    public static void registerAllExtensions(ExtensionRegistry registry)
    {
        registerAllExtensions(((ExtensionRegistryLite) (registry)));
    }

    public static com.google.protobuf.Descriptors.FileDescriptor getDescriptor()
    {
        return descriptor;
    }

    private static final com.google.protobuf.Descriptors.Descriptor internal_static_google_protobuf_compiler_Version_descriptor;
    private static final com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internal_static_google_protobuf_compiler_Version_fieldAccessorTable;
    private static final com.google.protobuf.Descriptors.Descriptor internal_static_google_protobuf_compiler_CodeGeneratorRequest_descriptor;
    private static final com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internal_static_google_protobuf_compiler_CodeGeneratorRequest_fieldAccessorTable;
    private static final com.google.protobuf.Descriptors.Descriptor internal_static_google_protobuf_compiler_CodeGeneratorResponse_descriptor;
    private static final com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internal_static_google_protobuf_compiler_CodeGeneratorResponse_fieldAccessorTable;
    private static final com.google.protobuf.Descriptors.Descriptor internal_static_google_protobuf_compiler_CodeGeneratorResponse_File_descriptor;
    private static final com.google.protobuf.GeneratedMessageV3.FieldAccessorTable internal_static_google_protobuf_compiler_CodeGeneratorResponse_File_fieldAccessorTable;
    private static com.google.protobuf.Descriptors.FileDescriptor descriptor;

    static 
    {
        String descriptorData[] = {
            "\n%google/protobuf/compiler/plugin.proto\022\030google.protobuf.compiler\032 google/protobuf/descriptor.proto\"F\n\007Version\022\r\n\005major\030\001 \001(\005\022\r\n\005minor\030\002 \001(\005\022\r\n\005patch\030\003 \001(\005\022\016\n\006suffix\030\004 \001(\t\"\272\001\n\024CodeGeneratorRequest\022\030\n\020file_to_generate\030\001 \003(\t\022\021\n\tparameter\030\002 \001(\t\0228\n\nproto_file\030\017 \003(\0132$.google.protobuf.FileDescriptorProto\022;\n\020compiler_version\030\003 \001(\0132!.google.protobuf.compiler.Version\"\301\002\n\025CodeGeneratorResponse\022\r\n\005error\030\001 \001(\t\022\032\n\022supported_features\030\002 \001(\004\022B\n\004file\030\017 \003(\01324.google.protobuf.compiler.CodeGeneratorResponse.File\032\177\n\004File\022\f\n\004name\030\001 \001(\t\022\027\n\017insertion_point\030\002 \001(\t\022\017\n\007content\030\017 \001(\t\022?\n\023generated_code_info\030\020 \001(\0132\".google.protobuf.GeneratedCodeInfo\"8\n\007Feature\022\020\n\fFEATURE_NONE\020\000\022\033\n\027FEATURE_PROTO3_OPTIONAL\020\001BW\n\034com.google.protobuf.compilerB\fPluginProtosZ)google.golang.org/protobuf/types/pluginpb"
        };
        descriptor = com.google.protobuf.Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(descriptorData, new com.google.protobuf.Descriptors.FileDescriptor[] {
            DescriptorProtos.getDescriptor()
        });
        internal_static_google_protobuf_compiler_Version_descriptor = (com.google.protobuf.Descriptors.Descriptor)getDescriptor().getMessageTypes().get(0);
        internal_static_google_protobuf_compiler_Version_fieldAccessorTable = new com.google.protobuf.GeneratedMessageV3.FieldAccessorTable(internal_static_google_protobuf_compiler_Version_descriptor, new String[] {
            "Major", "Minor", "Patch", "Suffix"
        });
        internal_static_google_protobuf_compiler_CodeGeneratorRequest_descriptor = (com.google.protobuf.Descriptors.Descriptor)getDescriptor().getMessageTypes().get(1);
        internal_static_google_protobuf_compiler_CodeGeneratorRequest_fieldAccessorTable = new com.google.protobuf.GeneratedMessageV3.FieldAccessorTable(internal_static_google_protobuf_compiler_CodeGeneratorRequest_descriptor, new String[] {
            "FileToGenerate", "Parameter", "ProtoFile", "CompilerVersion"
        });
        internal_static_google_protobuf_compiler_CodeGeneratorResponse_descriptor = (com.google.protobuf.Descriptors.Descriptor)getDescriptor().getMessageTypes().get(2);
        internal_static_google_protobuf_compiler_CodeGeneratorResponse_fieldAccessorTable = new com.google.protobuf.GeneratedMessageV3.FieldAccessorTable(internal_static_google_protobuf_compiler_CodeGeneratorResponse_descriptor, new String[] {
            "Error", "SupportedFeatures", "File"
        });
        internal_static_google_protobuf_compiler_CodeGeneratorResponse_File_descriptor = (com.google.protobuf.Descriptors.Descriptor)internal_static_google_protobuf_compiler_CodeGeneratorResponse_descriptor.getNestedTypes().get(0);
        internal_static_google_protobuf_compiler_CodeGeneratorResponse_File_fieldAccessorTable = new com.google.protobuf.GeneratedMessageV3.FieldAccessorTable(internal_static_google_protobuf_compiler_CodeGeneratorResponse_File_descriptor, new String[] {
            "Name", "InsertionPoint", "Content", "GeneratedCodeInfo"
        });
        DescriptorProtos.getDescriptor();
    }








}
