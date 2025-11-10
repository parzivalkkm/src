// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Enum.java

package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.*;

// Referenced classes of package com.google.protobuf:
//            GeneratedMessageV3, ByteString, EnumValue, EnumValueOrBuilder, 
//            Option, OptionOrBuilder, MessageLite, EnumOrBuilder, 
//            SourceContext, Syntax, InvalidProtocolBufferException, TypeProto, 
//            CodedOutputStream, UnknownFieldSet, Parser, Descriptors, 
//            Message, SourceContextOrBuilder, ExtensionRegistryLite, CodedInputStream, 
//            RepeatedFieldBuilderV3, SingleFieldBuilderV3, AbstractMessageLite, AbstractMessage, 
//            AbstractParser, UninitializedMessageException

public final class Enum extends GeneratedMessageV3
    implements EnumOrBuilder
{
    public static final class Builder extends GeneratedMessageV3.Builder
        implements EnumOrBuilder
    {

        public static final Descriptors.Descriptor getDescriptor()
        {
            return TypeProto.internal_static_google_protobuf_Enum_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
        {
            return TypeProto.internal_static_google_protobuf_Enum_fieldAccessorTable.ensureFieldAccessorsInitialized(com/google/protobuf/Enum, com/google/protobuf/Enum$Builder);
        }

        public Builder clear()
        {
            super.clear();
            name_ = "";
            if(enumvalueBuilder_ == null)
            {
                enumvalue_ = Collections.emptyList();
            } else
            {
                enumvalue_ = null;
                enumvalueBuilder_.clear();
            }
            bitField0_ = bitField0_ & -2;
            if(optionsBuilder_ == null)
            {
                options_ = Collections.emptyList();
            } else
            {
                options_ = null;
                optionsBuilder_.clear();
            }
            bitField0_ = bitField0_ & -3;
            if(sourceContextBuilder_ == null)
            {
                sourceContext_ = null;
            } else
            {
                sourceContext_ = null;
                sourceContextBuilder_ = null;
            }
            syntax_ = 0;
            return this;
        }

        public Descriptors.Descriptor getDescriptorForType()
        {
            return TypeProto.internal_static_google_protobuf_Enum_descriptor;
        }

        public Enum getDefaultInstanceForType()
        {
            return Enum.getDefaultInstance();
        }

        public Enum build()
        {
            Enum result = buildPartial();
            if(!result.isInitialized())
                throw newUninitializedMessageException(result);
            else
                return result;
        }

        public Enum buildPartial()
        {
            Enum result = new Enum(this);
            int from_bitField0_ = bitField0_;
            result.name_ = name_;
            if(enumvalueBuilder_ == null)
            {
                if((bitField0_ & 1) != 0)
                {
                    enumvalue_ = Collections.unmodifiableList(enumvalue_);
                    bitField0_ = bitField0_ & -2;
                }
                result.enumvalue_ = enumvalue_;
            } else
            {
                result.enumvalue_ = enumvalueBuilder_.build();
            }
            if(optionsBuilder_ == null)
            {
                if((bitField0_ & 2) != 0)
                {
                    options_ = Collections.unmodifiableList(options_);
                    bitField0_ = bitField0_ & -3;
                }
                result.options_ = options_;
            } else
            {
                result.options_ = optionsBuilder_.build();
            }
            if(sourceContextBuilder_ == null)
                result.sourceContext_ = sourceContext_;
            else
                result.sourceContext_ = (SourceContext)sourceContextBuilder_.build();
            result.syntax_ = syntax_;
            onBuilt();
            return result;
        }

        public Builder clone()
        {
            return (Builder)super.clone();
        }

        public Builder setField(Descriptors.FieldDescriptor field, Object value)
        {
            return (Builder)super.setField(field, value);
        }

        public Builder clearField(Descriptors.FieldDescriptor field)
        {
            return (Builder)super.clearField(field);
        }

        public Builder clearOneof(Descriptors.OneofDescriptor oneof)
        {
            return (Builder)super.clearOneof(oneof);
        }

        public Builder setRepeatedField(Descriptors.FieldDescriptor field, int index, Object value)
        {
            return (Builder)super.setRepeatedField(field, index, value);
        }

        public Builder addRepeatedField(Descriptors.FieldDescriptor field, Object value)
        {
            return (Builder)super.addRepeatedField(field, value);
        }

        public Builder mergeFrom(Message other)
        {
            if(other instanceof Enum)
            {
                return mergeFrom((Enum)other);
            } else
            {
                super.mergeFrom(other);
                return this;
            }
        }

        public Builder mergeFrom(Enum other)
        {
            if(other == Enum.getDefaultInstance())
                return this;
            if(!other.getName().isEmpty())
            {
                name_ = other.name_;
                onChanged();
            }
            if(enumvalueBuilder_ == null)
            {
                if(!other.enumvalue_.isEmpty())
                {
                    if(enumvalue_.isEmpty())
                    {
                        enumvalue_ = other.enumvalue_;
                        bitField0_ = bitField0_ & -2;
                    } else
                    {
                        ensureEnumvalueIsMutable();
                        enumvalue_.addAll(other.enumvalue_);
                    }
                    onChanged();
                }
            } else
            if(!other.enumvalue_.isEmpty())
                if(enumvalueBuilder_.isEmpty())
                {
                    enumvalueBuilder_.dispose();
                    enumvalueBuilder_ = null;
                    enumvalue_ = other.enumvalue_;
                    bitField0_ = bitField0_ & -2;
                    enumvalueBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getEnumvalueFieldBuilder() : null;
                } else
                {
                    enumvalueBuilder_.addAllMessages(other.enumvalue_);
                }
            if(optionsBuilder_ == null)
            {
                if(!other.options_.isEmpty())
                {
                    if(options_.isEmpty())
                    {
                        options_ = other.options_;
                        bitField0_ = bitField0_ & -3;
                    } else
                    {
                        ensureOptionsIsMutable();
                        options_.addAll(other.options_);
                    }
                    onChanged();
                }
            } else
            if(!other.options_.isEmpty())
                if(optionsBuilder_.isEmpty())
                {
                    optionsBuilder_.dispose();
                    optionsBuilder_ = null;
                    options_ = other.options_;
                    bitField0_ = bitField0_ & -3;
                    optionsBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getOptionsFieldBuilder() : null;
                } else
                {
                    optionsBuilder_.addAllMessages(other.options_);
                }
            if(other.hasSourceContext())
                mergeSourceContext(other.getSourceContext());
            if(other.syntax_ != 0)
                setSyntaxValue(other.getSyntaxValue());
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
                    {
                        done = true;
                        break;
                    }

                    case 10: // '\n'
                    {
                        name_ = input.readStringRequireUtf8();
                        break;
                    }

                    case 18: // '\022'
                    {
                        EnumValue m = (EnumValue)input.readMessage(EnumValue.parser(), extensionRegistry);
                        if(enumvalueBuilder_ == null)
                        {
                            ensureEnumvalueIsMutable();
                            enumvalue_.add(m);
                        } else
                        {
                            enumvalueBuilder_.addMessage(m);
                        }
                        break;
                    }

                    case 26: // '\032'
                    {
                        Option m = (Option)input.readMessage(Option.parser(), extensionRegistry);
                        if(optionsBuilder_ == null)
                        {
                            ensureOptionsIsMutable();
                            options_.add(m);
                        } else
                        {
                            optionsBuilder_.addMessage(m);
                        }
                        break;
                    }

                    case 34: // '"'
                    {
                        input.readMessage(getSourceContextFieldBuilder().getBuilder(), extensionRegistry);
                        break;
                    }

                    case 40: // '('
                    {
                        syntax_ = input.readEnum();
                        break;
                    }

                    default:
                    {
                        if(!super.parseUnknownField(input, extensionRegistry, tag))
                            done = true;
                        break;
                    }
                    }
                } while(true);
            }
            catch(InvalidProtocolBufferException e)
            {
                throw e.unwrapIOException();
            }
            onChanged();
            break MISSING_BLOCK_LABEL_268;
            Exception exception;
            exception;
            onChanged();
            throw exception;
            return this;
        }

        public String getName()
        {
            Object ref = name_;
            if(!(ref instanceof String))
            {
                ByteString bs = (ByteString)ref;
                String s = bs.toStringUtf8();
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
                name_ = value;
                onChanged();
                return this;
            }
        }

        public Builder clearName()
        {
            name_ = Enum.getDefaultInstance().getName();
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
                AbstractMessageLite.checkByteStringIsUtf8(value);
                name_ = value;
                onChanged();
                return this;
            }
        }

        private void ensureEnumvalueIsMutable()
        {
            if((bitField0_ & 1) == 0)
            {
                enumvalue_ = new ArrayList(enumvalue_);
                bitField0_ |= 1;
            }
        }

        public List getEnumvalueList()
        {
            if(enumvalueBuilder_ == null)
                return Collections.unmodifiableList(enumvalue_);
            else
                return enumvalueBuilder_.getMessageList();
        }

        public int getEnumvalueCount()
        {
            if(enumvalueBuilder_ == null)
                return enumvalue_.size();
            else
                return enumvalueBuilder_.getCount();
        }

        public EnumValue getEnumvalue(int index)
        {
            if(enumvalueBuilder_ == null)
                return (EnumValue)enumvalue_.get(index);
            else
                return (EnumValue)enumvalueBuilder_.getMessage(index);
        }

        public Builder setEnumvalue(int index, EnumValue value)
        {
            if(enumvalueBuilder_ == null)
            {
                if(value == null)
                    throw new NullPointerException();
                ensureEnumvalueIsMutable();
                enumvalue_.set(index, value);
                onChanged();
            } else
            {
                enumvalueBuilder_.setMessage(index, value);
            }
            return this;
        }

        public Builder setEnumvalue(int index, EnumValue.Builder builderForValue)
        {
            if(enumvalueBuilder_ == null)
            {
                ensureEnumvalueIsMutable();
                enumvalue_.set(index, builderForValue.build());
                onChanged();
            } else
            {
                enumvalueBuilder_.setMessage(index, builderForValue.build());
            }
            return this;
        }

        public Builder addEnumvalue(EnumValue value)
        {
            if(enumvalueBuilder_ == null)
            {
                if(value == null)
                    throw new NullPointerException();
                ensureEnumvalueIsMutable();
                enumvalue_.add(value);
                onChanged();
            } else
            {
                enumvalueBuilder_.addMessage(value);
            }
            return this;
        }

        public Builder addEnumvalue(int index, EnumValue value)
        {
            if(enumvalueBuilder_ == null)
            {
                if(value == null)
                    throw new NullPointerException();
                ensureEnumvalueIsMutable();
                enumvalue_.add(index, value);
                onChanged();
            } else
            {
                enumvalueBuilder_.addMessage(index, value);
            }
            return this;
        }

        public Builder addEnumvalue(EnumValue.Builder builderForValue)
        {
            if(enumvalueBuilder_ == null)
            {
                ensureEnumvalueIsMutable();
                enumvalue_.add(builderForValue.build());
                onChanged();
            } else
            {
                enumvalueBuilder_.addMessage(builderForValue.build());
            }
            return this;
        }

        public Builder addEnumvalue(int index, EnumValue.Builder builderForValue)
        {
            if(enumvalueBuilder_ == null)
            {
                ensureEnumvalueIsMutable();
                enumvalue_.add(index, builderForValue.build());
                onChanged();
            } else
            {
                enumvalueBuilder_.addMessage(index, builderForValue.build());
            }
            return this;
        }

        public Builder addAllEnumvalue(Iterable values)
        {
            if(enumvalueBuilder_ == null)
            {
                ensureEnumvalueIsMutable();
                AbstractMessageLite.Builder.addAll(values, enumvalue_);
                onChanged();
            } else
            {
                enumvalueBuilder_.addAllMessages(values);
            }
            return this;
        }

        public Builder clearEnumvalue()
        {
            if(enumvalueBuilder_ == null)
            {
                enumvalue_ = Collections.emptyList();
                bitField0_ = bitField0_ & -2;
                onChanged();
            } else
            {
                enumvalueBuilder_.clear();
            }
            return this;
        }

        public Builder removeEnumvalue(int index)
        {
            if(enumvalueBuilder_ == null)
            {
                ensureEnumvalueIsMutable();
                enumvalue_.remove(index);
                onChanged();
            } else
            {
                enumvalueBuilder_.remove(index);
            }
            return this;
        }

        public EnumValue.Builder getEnumvalueBuilder(int index)
        {
            return (EnumValue.Builder)getEnumvalueFieldBuilder().getBuilder(index);
        }

        public EnumValueOrBuilder getEnumvalueOrBuilder(int index)
        {
            if(enumvalueBuilder_ == null)
                return (EnumValueOrBuilder)enumvalue_.get(index);
            else
                return (EnumValueOrBuilder)enumvalueBuilder_.getMessageOrBuilder(index);
        }

        public List getEnumvalueOrBuilderList()
        {
            if(enumvalueBuilder_ != null)
                return enumvalueBuilder_.getMessageOrBuilderList();
            else
                return Collections.unmodifiableList(enumvalue_);
        }

        public EnumValue.Builder addEnumvalueBuilder()
        {
            return (EnumValue.Builder)getEnumvalueFieldBuilder().addBuilder(EnumValue.getDefaultInstance());
        }

        public EnumValue.Builder addEnumvalueBuilder(int index)
        {
            return (EnumValue.Builder)getEnumvalueFieldBuilder().addBuilder(index, EnumValue.getDefaultInstance());
        }

        public List getEnumvalueBuilderList()
        {
            return getEnumvalueFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3 getEnumvalueFieldBuilder()
        {
            if(enumvalueBuilder_ == null)
            {
                enumvalueBuilder_ = new RepeatedFieldBuilderV3(enumvalue_, (bitField0_ & 1) != 0, getParentForChildren(), isClean());
                enumvalue_ = null;
            }
            return enumvalueBuilder_;
        }

        private void ensureOptionsIsMutable()
        {
            if((bitField0_ & 2) == 0)
            {
                options_ = new ArrayList(options_);
                bitField0_ |= 2;
            }
        }

        public List getOptionsList()
        {
            if(optionsBuilder_ == null)
                return Collections.unmodifiableList(options_);
            else
                return optionsBuilder_.getMessageList();
        }

        public int getOptionsCount()
        {
            if(optionsBuilder_ == null)
                return options_.size();
            else
                return optionsBuilder_.getCount();
        }

        public Option getOptions(int index)
        {
            if(optionsBuilder_ == null)
                return (Option)options_.get(index);
            else
                return (Option)optionsBuilder_.getMessage(index);
        }

        public Builder setOptions(int index, Option value)
        {
            if(optionsBuilder_ == null)
            {
                if(value == null)
                    throw new NullPointerException();
                ensureOptionsIsMutable();
                options_.set(index, value);
                onChanged();
            } else
            {
                optionsBuilder_.setMessage(index, value);
            }
            return this;
        }

        public Builder setOptions(int index, Option.Builder builderForValue)
        {
            if(optionsBuilder_ == null)
            {
                ensureOptionsIsMutable();
                options_.set(index, builderForValue.build());
                onChanged();
            } else
            {
                optionsBuilder_.setMessage(index, builderForValue.build());
            }
            return this;
        }

        public Builder addOptions(Option value)
        {
            if(optionsBuilder_ == null)
            {
                if(value == null)
                    throw new NullPointerException();
                ensureOptionsIsMutable();
                options_.add(value);
                onChanged();
            } else
            {
                optionsBuilder_.addMessage(value);
            }
            return this;
        }

        public Builder addOptions(int index, Option value)
        {
            if(optionsBuilder_ == null)
            {
                if(value == null)
                    throw new NullPointerException();
                ensureOptionsIsMutable();
                options_.add(index, value);
                onChanged();
            } else
            {
                optionsBuilder_.addMessage(index, value);
            }
            return this;
        }

        public Builder addOptions(Option.Builder builderForValue)
        {
            if(optionsBuilder_ == null)
            {
                ensureOptionsIsMutable();
                options_.add(builderForValue.build());
                onChanged();
            } else
            {
                optionsBuilder_.addMessage(builderForValue.build());
            }
            return this;
        }

        public Builder addOptions(int index, Option.Builder builderForValue)
        {
            if(optionsBuilder_ == null)
            {
                ensureOptionsIsMutable();
                options_.add(index, builderForValue.build());
                onChanged();
            } else
            {
                optionsBuilder_.addMessage(index, builderForValue.build());
            }
            return this;
        }

        public Builder addAllOptions(Iterable values)
        {
            if(optionsBuilder_ == null)
            {
                ensureOptionsIsMutable();
                AbstractMessageLite.Builder.addAll(values, options_);
                onChanged();
            } else
            {
                optionsBuilder_.addAllMessages(values);
            }
            return this;
        }

        public Builder clearOptions()
        {
            if(optionsBuilder_ == null)
            {
                options_ = Collections.emptyList();
                bitField0_ = bitField0_ & -3;
                onChanged();
            } else
            {
                optionsBuilder_.clear();
            }
            return this;
        }

        public Builder removeOptions(int index)
        {
            if(optionsBuilder_ == null)
            {
                ensureOptionsIsMutable();
                options_.remove(index);
                onChanged();
            } else
            {
                optionsBuilder_.remove(index);
            }
            return this;
        }

        public Option.Builder getOptionsBuilder(int index)
        {
            return (Option.Builder)getOptionsFieldBuilder().getBuilder(index);
        }

        public OptionOrBuilder getOptionsOrBuilder(int index)
        {
            if(optionsBuilder_ == null)
                return (OptionOrBuilder)options_.get(index);
            else
                return (OptionOrBuilder)optionsBuilder_.getMessageOrBuilder(index);
        }

        public List getOptionsOrBuilderList()
        {
            if(optionsBuilder_ != null)
                return optionsBuilder_.getMessageOrBuilderList();
            else
                return Collections.unmodifiableList(options_);
        }

        public Option.Builder addOptionsBuilder()
        {
            return (Option.Builder)getOptionsFieldBuilder().addBuilder(Option.getDefaultInstance());
        }

        public Option.Builder addOptionsBuilder(int index)
        {
            return (Option.Builder)getOptionsFieldBuilder().addBuilder(index, Option.getDefaultInstance());
        }

        public List getOptionsBuilderList()
        {
            return getOptionsFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3 getOptionsFieldBuilder()
        {
            if(optionsBuilder_ == null)
            {
                optionsBuilder_ = new RepeatedFieldBuilderV3(options_, (bitField0_ & 2) != 0, getParentForChildren(), isClean());
                options_ = null;
            }
            return optionsBuilder_;
        }

        public boolean hasSourceContext()
        {
            return sourceContextBuilder_ != null || sourceContext_ != null;
        }

        public SourceContext getSourceContext()
        {
            if(sourceContextBuilder_ == null)
                return sourceContext_ != null ? sourceContext_ : SourceContext.getDefaultInstance();
            else
                return (SourceContext)sourceContextBuilder_.getMessage();
        }

        public Builder setSourceContext(SourceContext value)
        {
            if(sourceContextBuilder_ == null)
            {
                if(value == null)
                    throw new NullPointerException();
                sourceContext_ = value;
                onChanged();
            } else
            {
                sourceContextBuilder_.setMessage(value);
            }
            return this;
        }

        public Builder setSourceContext(SourceContext.Builder builderForValue)
        {
            if(sourceContextBuilder_ == null)
            {
                sourceContext_ = builderForValue.build();
                onChanged();
            } else
            {
                sourceContextBuilder_.setMessage(builderForValue.build());
            }
            return this;
        }

        public Builder mergeSourceContext(SourceContext value)
        {
            if(sourceContextBuilder_ == null)
            {
                if(sourceContext_ != null)
                    sourceContext_ = SourceContext.newBuilder(sourceContext_).mergeFrom(value).buildPartial();
                else
                    sourceContext_ = value;
                onChanged();
            } else
            {
                sourceContextBuilder_.mergeFrom(value);
            }
            return this;
        }

        public Builder clearSourceContext()
        {
            if(sourceContextBuilder_ == null)
            {
                sourceContext_ = null;
                onChanged();
            } else
            {
                sourceContext_ = null;
                sourceContextBuilder_ = null;
            }
            return this;
        }

        public SourceContext.Builder getSourceContextBuilder()
        {
            onChanged();
            return (SourceContext.Builder)getSourceContextFieldBuilder().getBuilder();
        }

        public SourceContextOrBuilder getSourceContextOrBuilder()
        {
            if(sourceContextBuilder_ != null)
                return (SourceContextOrBuilder)sourceContextBuilder_.getMessageOrBuilder();
            else
                return sourceContext_ != null ? sourceContext_ : SourceContext.getDefaultInstance();
        }

        private SingleFieldBuilderV3 getSourceContextFieldBuilder()
        {
            if(sourceContextBuilder_ == null)
            {
                sourceContextBuilder_ = new SingleFieldBuilderV3(getSourceContext(), getParentForChildren(), isClean());
                sourceContext_ = null;
            }
            return sourceContextBuilder_;
        }

        public int getSyntaxValue()
        {
            return syntax_;
        }

        public Builder setSyntaxValue(int value)
        {
            syntax_ = value;
            onChanged();
            return this;
        }

        public Syntax getSyntax()
        {
            Syntax result = Syntax.valueOf(syntax_);
            return result != null ? result : Syntax.UNRECOGNIZED;
        }

        public Builder setSyntax(Syntax value)
        {
            if(value == null)
            {
                throw new NullPointerException();
            } else
            {
                syntax_ = value.getNumber();
                onChanged();
                return this;
            }
        }

        public Builder clearSyntax()
        {
            syntax_ = 0;
            onChanged();
            return this;
        }

        public final Builder setUnknownFields(UnknownFieldSet unknownFields)
        {
            return (Builder)super.setUnknownFields(unknownFields);
        }

        public final Builder mergeUnknownFields(UnknownFieldSet unknownFields)
        {
            return (Builder)super.mergeUnknownFields(unknownFields);
        }

        public volatile GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
        {
            return mergeUnknownFields(unknownfieldset);
        }

        public volatile GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownfieldset)
        {
            return setUnknownFields(unknownfieldset);
        }

        public volatile GeneratedMessageV3.Builder addRepeatedField(Descriptors.FieldDescriptor fielddescriptor, Object obj)
        {
            return addRepeatedField(fielddescriptor, obj);
        }

        public volatile GeneratedMessageV3.Builder setRepeatedField(Descriptors.FieldDescriptor fielddescriptor, int i, Object obj)
        {
            return setRepeatedField(fielddescriptor, i, obj);
        }

        public volatile GeneratedMessageV3.Builder clearOneof(Descriptors.OneofDescriptor oneofdescriptor)
        {
            return clearOneof(oneofdescriptor);
        }

        public volatile GeneratedMessageV3.Builder clearField(Descriptors.FieldDescriptor fielddescriptor)
        {
            return clearField(fielddescriptor);
        }

        public volatile GeneratedMessageV3.Builder setField(Descriptors.FieldDescriptor fielddescriptor, Object obj)
        {
            return setField(fielddescriptor, obj);
        }

        public volatile GeneratedMessageV3.Builder clear()
        {
            return clear();
        }

        public volatile GeneratedMessageV3.Builder clone()
        {
            return clone();
        }

        public volatile AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
        {
            return mergeUnknownFields(unknownfieldset);
        }

        public volatile AbstractMessage.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
            throws IOException
        {
            return mergeFrom(codedinputstream, extensionregistrylite);
        }

        public volatile AbstractMessage.Builder mergeFrom(Message message)
        {
            return mergeFrom(message);
        }

        public volatile AbstractMessage.Builder clear()
        {
            return clear();
        }

        public volatile AbstractMessage.Builder clearOneof(Descriptors.OneofDescriptor oneofdescriptor)
        {
            return clearOneof(oneofdescriptor);
        }

        public volatile AbstractMessage.Builder clone()
        {
            return clone();
        }

        public volatile Message.Builder mergeUnknownFields(UnknownFieldSet unknownfieldset)
        {
            return mergeUnknownFields(unknownfieldset);
        }

        public volatile Message.Builder setUnknownFields(UnknownFieldSet unknownfieldset)
        {
            return setUnknownFields(unknownfieldset);
        }

        public volatile Message.Builder addRepeatedField(Descriptors.FieldDescriptor fielddescriptor, Object obj)
        {
            return addRepeatedField(fielddescriptor, obj);
        }

        public volatile Message.Builder setRepeatedField(Descriptors.FieldDescriptor fielddescriptor, int i, Object obj)
        {
            return setRepeatedField(fielddescriptor, i, obj);
        }

        public volatile Message.Builder clearOneof(Descriptors.OneofDescriptor oneofdescriptor)
        {
            return clearOneof(oneofdescriptor);
        }

        public volatile Message.Builder clearField(Descriptors.FieldDescriptor fielddescriptor)
        {
            return clearField(fielddescriptor);
        }

        public volatile Message.Builder setField(Descriptors.FieldDescriptor fielddescriptor, Object obj)
        {
            return setField(fielddescriptor, obj);
        }

        public volatile Message.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
            throws IOException
        {
            return mergeFrom(codedinputstream, extensionregistrylite);
        }

        public volatile Message.Builder clone()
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

        public volatile Message.Builder mergeFrom(Message message)
        {
            return mergeFrom(message);
        }

        public volatile Message.Builder clear()
        {
            return clear();
        }

        public volatile MessageLite.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
            throws IOException
        {
            return mergeFrom(codedinputstream, extensionregistrylite);
        }

        public volatile MessageLite.Builder clone()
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

        public volatile MessageLite.Builder clear()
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

        public volatile AbstractMessageLite.Builder mergeFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
            throws IOException
        {
            return mergeFrom(codedinputstream, extensionregistrylite);
        }

        public volatile AbstractMessageLite.Builder clone()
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
        private List enumvalue_;
        private RepeatedFieldBuilderV3 enumvalueBuilder_;
        private List options_;
        private RepeatedFieldBuilderV3 optionsBuilder_;
        private SourceContext sourceContext_;
        private SingleFieldBuilderV3 sourceContextBuilder_;
        private int syntax_;

        private Builder()
        {
            name_ = "";
            enumvalue_ = Collections.emptyList();
            options_ = Collections.emptyList();
            syntax_ = 0;
        }

        private Builder(GeneratedMessageV3.BuilderParent parent)
        {
            super(parent);
            name_ = "";
            enumvalue_ = Collections.emptyList();
            options_ = Collections.emptyList();
            syntax_ = 0;
        }


    }


    private Enum(GeneratedMessageV3.Builder builder)
    {
        super(builder);
        memoizedIsInitialized = -1;
    }

    private Enum()
    {
        memoizedIsInitialized = -1;
        name_ = "";
        enumvalue_ = Collections.emptyList();
        options_ = Collections.emptyList();
        syntax_ = 0;
    }

    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unused)
    {
        return new Enum();
    }

    public final UnknownFieldSet getUnknownFields()
    {
        return unknownFields;
    }

    public static final Descriptors.Descriptor getDescriptor()
    {
        return TypeProto.internal_static_google_protobuf_Enum_descriptor;
    }

    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
    {
        return TypeProto.internal_static_google_protobuf_Enum_fieldAccessorTable.ensureFieldAccessorsInitialized(com/google/protobuf/Enum, com/google/protobuf/Enum$Builder);
    }

    public String getName()
    {
        Object ref = name_;
        if(ref instanceof String)
        {
            return (String)ref;
        } else
        {
            ByteString bs = (ByteString)ref;
            String s = bs.toStringUtf8();
            name_ = s;
            return s;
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

    public List getEnumvalueList()
    {
        return enumvalue_;
    }

    public List getEnumvalueOrBuilderList()
    {
        return enumvalue_;
    }

    public int getEnumvalueCount()
    {
        return enumvalue_.size();
    }

    public EnumValue getEnumvalue(int index)
    {
        return (EnumValue)enumvalue_.get(index);
    }

    public EnumValueOrBuilder getEnumvalueOrBuilder(int index)
    {
        return (EnumValueOrBuilder)enumvalue_.get(index);
    }

    public List getOptionsList()
    {
        return options_;
    }

    public List getOptionsOrBuilderList()
    {
        return options_;
    }

    public int getOptionsCount()
    {
        return options_.size();
    }

    public Option getOptions(int index)
    {
        return (Option)options_.get(index);
    }

    public OptionOrBuilder getOptionsOrBuilder(int index)
    {
        return (OptionOrBuilder)options_.get(index);
    }

    public boolean hasSourceContext()
    {
        return sourceContext_ != null;
    }

    public SourceContext getSourceContext()
    {
        return sourceContext_ != null ? sourceContext_ : SourceContext.getDefaultInstance();
    }

    public SourceContextOrBuilder getSourceContextOrBuilder()
    {
        return getSourceContext();
    }

    public int getSyntaxValue()
    {
        return syntax_;
    }

    public Syntax getSyntax()
    {
        Syntax result = Syntax.valueOf(syntax_);
        return result != null ? result : Syntax.UNRECOGNIZED;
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
        if(!GeneratedMessageV3.isStringEmpty(name_))
            GeneratedMessageV3.writeString(output, 1, name_);
        for(int i = 0; i < enumvalue_.size(); i++)
            output.writeMessage(2, (MessageLite)enumvalue_.get(i));

        for(int i = 0; i < options_.size(); i++)
            output.writeMessage(3, (MessageLite)options_.get(i));

        if(sourceContext_ != null)
            output.writeMessage(4, getSourceContext());
        if(syntax_ != Syntax.SYNTAX_PROTO2.getNumber())
            output.writeEnum(5, syntax_);
        getUnknownFields().writeTo(output);
    }

    public int getSerializedSize()
    {
        int size = memoizedSize;
        if(size != -1)
            return size;
        size = 0;
        if(!GeneratedMessageV3.isStringEmpty(name_))
            size += GeneratedMessageV3.computeStringSize(1, name_);
        for(int i = 0; i < enumvalue_.size(); i++)
            size += CodedOutputStream.computeMessageSize(2, (MessageLite)enumvalue_.get(i));

        for(int i = 0; i < options_.size(); i++)
            size += CodedOutputStream.computeMessageSize(3, (MessageLite)options_.get(i));

        if(sourceContext_ != null)
            size += CodedOutputStream.computeMessageSize(4, getSourceContext());
        if(syntax_ != Syntax.SYNTAX_PROTO2.getNumber())
            size += CodedOutputStream.computeEnumSize(5, syntax_);
        size += getUnknownFields().getSerializedSize();
        memoizedSize = size;
        return size;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof Enum))
            return super.equals(obj);
        Enum other = (Enum)obj;
        if(!getName().equals(other.getName()))
            return false;
        if(!getEnumvalueList().equals(other.getEnumvalueList()))
            return false;
        if(!getOptionsList().equals(other.getOptionsList()))
            return false;
        if(hasSourceContext() != other.hasSourceContext())
            return false;
        if(hasSourceContext() && !getSourceContext().equals(other.getSourceContext()))
            return false;
        if(syntax_ != other.syntax_)
            return false;
        return getUnknownFields().equals(other.getUnknownFields());
    }

    public int hashCode()
    {
        if(memoizedHashCode != 0)
            return memoizedHashCode;
        int hash = 41;
        hash = 19 * hash + getDescriptor().hashCode();
        hash = 37 * hash + 1;
        hash = 53 * hash + getName().hashCode();
        if(getEnumvalueCount() > 0)
        {
            hash = 37 * hash + 2;
            hash = 53 * hash + getEnumvalueList().hashCode();
        }
        if(getOptionsCount() > 0)
        {
            hash = 37 * hash + 3;
            hash = 53 * hash + getOptionsList().hashCode();
        }
        if(hasSourceContext())
        {
            hash = 37 * hash + 4;
            hash = 53 * hash + getSourceContext().hashCode();
        }
        hash = 37 * hash + 5;
        hash = 53 * hash + syntax_;
        hash = 29 * hash + getUnknownFields().hashCode();
        memoizedHashCode = hash;
        return hash;
    }

    public static Enum parseFrom(ByteBuffer data)
        throws InvalidProtocolBufferException
    {
        return (Enum)PARSER.parseFrom(data);
    }

    public static Enum parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (Enum)PARSER.parseFrom(data, extensionRegistry);
    }

    public static Enum parseFrom(ByteString data)
        throws InvalidProtocolBufferException
    {
        return (Enum)PARSER.parseFrom(data);
    }

    public static Enum parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (Enum)PARSER.parseFrom(data, extensionRegistry);
    }

    public static Enum parseFrom(byte data[])
        throws InvalidProtocolBufferException
    {
        return (Enum)PARSER.parseFrom(data);
    }

    public static Enum parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (Enum)PARSER.parseFrom(data, extensionRegistry);
    }

    public static Enum parseFrom(InputStream input)
        throws IOException
    {
        return (Enum)GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static Enum parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (Enum)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    public static Enum parseDelimitedFrom(InputStream input)
        throws IOException
    {
        return (Enum)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
    }

    public static Enum parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (Enum)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
    }

    public static Enum parseFrom(CodedInputStream input)
        throws IOException
    {
        return (Enum)GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static Enum parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (Enum)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    public Builder newBuilderForType()
    {
        return newBuilder();
    }

    public static Builder newBuilder()
    {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(Enum prototype)
    {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
    }

    public Builder toBuilder()
    {
        return this != DEFAULT_INSTANCE ? (new Builder()).mergeFrom(this) : new Builder();
    }

    protected Builder newBuilderForType(GeneratedMessageV3.BuilderParent parent)
    {
        Builder builder = new Builder(parent);
        return builder;
    }

    public static Enum getDefaultInstance()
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

    public Enum getDefaultInstanceForType()
    {
        return DEFAULT_INSTANCE;
    }

    protected volatile Message.Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderparent)
    {
        return newBuilderForType(builderparent);
    }

    public volatile Message.Builder toBuilder()
    {
        return toBuilder();
    }

    public volatile Message.Builder newBuilderForType()
    {
        return newBuilderForType();
    }

    public volatile MessageLite.Builder toBuilder()
    {
        return toBuilder();
    }

    public volatile MessageLite.Builder newBuilderForType()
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
    public static final int NAME_FIELD_NUMBER = 1;
    private volatile Object name_;
    public static final int ENUMVALUE_FIELD_NUMBER = 2;
    private List enumvalue_;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    private List options_;
    public static final int SOURCE_CONTEXT_FIELD_NUMBER = 4;
    private SourceContext sourceContext_;
    public static final int SYNTAX_FIELD_NUMBER = 5;
    private int syntax_;
    private byte memoizedIsInitialized;
    private static final Enum DEFAULT_INSTANCE = new Enum();
    private static final Parser PARSER = new AbstractParser() {

        public Enum parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            Builder builder = Enum.newBuilder();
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










}
