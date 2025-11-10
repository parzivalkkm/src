// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Type.java

package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.*;

// Referenced classes of package com.google.protobuf:
//            GeneratedMessageV3, ByteString, Field, FieldOrBuilder, 
//            Option, OptionOrBuilder, MessageLite, TypeOrBuilder, 
//            SourceContext, Syntax, InvalidProtocolBufferException, LazyStringArrayList, 
//            TypeProto, LazyStringList, CodedOutputStream, UnknownFieldSet, 
//            ProtocolStringList, Parser, Descriptors, Message, 
//            SourceContextOrBuilder, ExtensionRegistryLite, CodedInputStream, RepeatedFieldBuilderV3, 
//            SingleFieldBuilderV3, AbstractMessageLite, AbstractMessage, AbstractParser, 
//            UninitializedMessageException

public final class Type extends GeneratedMessageV3
    implements TypeOrBuilder
{
    public static final class Builder extends GeneratedMessageV3.Builder
        implements TypeOrBuilder
    {

        public static final Descriptors.Descriptor getDescriptor()
        {
            return TypeProto.internal_static_google_protobuf_Type_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
        {
            return TypeProto.internal_static_google_protobuf_Type_fieldAccessorTable.ensureFieldAccessorsInitialized(com/google/protobuf/Type, com/google/protobuf/Type$Builder);
        }

        public Builder clear()
        {
            super.clear();
            name_ = "";
            if(fieldsBuilder_ == null)
            {
                fields_ = Collections.emptyList();
            } else
            {
                fields_ = null;
                fieldsBuilder_.clear();
            }
            bitField0_ = bitField0_ & -2;
            oneofs_ = LazyStringArrayList.EMPTY;
            bitField0_ = bitField0_ & -3;
            if(optionsBuilder_ == null)
            {
                options_ = Collections.emptyList();
            } else
            {
                options_ = null;
                optionsBuilder_.clear();
            }
            bitField0_ = bitField0_ & -5;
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
            return TypeProto.internal_static_google_protobuf_Type_descriptor;
        }

        public Type getDefaultInstanceForType()
        {
            return Type.getDefaultInstance();
        }

        public Type build()
        {
            Type result = buildPartial();
            if(!result.isInitialized())
                throw newUninitializedMessageException(result);
            else
                return result;
        }

        public Type buildPartial()
        {
            Type result = new Type(this);
            int from_bitField0_ = bitField0_;
            result.name_ = name_;
            if(fieldsBuilder_ == null)
            {
                if((bitField0_ & 1) != 0)
                {
                    fields_ = Collections.unmodifiableList(fields_);
                    bitField0_ = bitField0_ & -2;
                }
                result.fields_ = fields_;
            } else
            {
                result.fields_ = fieldsBuilder_.build();
            }
            if((bitField0_ & 2) != 0)
            {
                oneofs_ = oneofs_.getUnmodifiableView();
                bitField0_ = bitField0_ & -3;
            }
            result.oneofs_ = oneofs_;
            if(optionsBuilder_ == null)
            {
                if((bitField0_ & 4) != 0)
                {
                    options_ = Collections.unmodifiableList(options_);
                    bitField0_ = bitField0_ & -5;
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
            if(other instanceof Type)
            {
                return mergeFrom((Type)other);
            } else
            {
                super.mergeFrom(other);
                return this;
            }
        }

        public Builder mergeFrom(Type other)
        {
            if(other == Type.getDefaultInstance())
                return this;
            if(!other.getName().isEmpty())
            {
                name_ = other.name_;
                onChanged();
            }
            if(fieldsBuilder_ == null)
            {
                if(!other.fields_.isEmpty())
                {
                    if(fields_.isEmpty())
                    {
                        fields_ = other.fields_;
                        bitField0_ = bitField0_ & -2;
                    } else
                    {
                        ensureFieldsIsMutable();
                        fields_.addAll(other.fields_);
                    }
                    onChanged();
                }
            } else
            if(!other.fields_.isEmpty())
                if(fieldsBuilder_.isEmpty())
                {
                    fieldsBuilder_.dispose();
                    fieldsBuilder_ = null;
                    fields_ = other.fields_;
                    bitField0_ = bitField0_ & -2;
                    fieldsBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getFieldsFieldBuilder() : null;
                } else
                {
                    fieldsBuilder_.addAllMessages(other.fields_);
                }
            if(!other.oneofs_.isEmpty())
            {
                if(oneofs_.isEmpty())
                {
                    oneofs_ = other.oneofs_;
                    bitField0_ = bitField0_ & -3;
                } else
                {
                    ensureOneofsIsMutable();
                    oneofs_.addAll(other.oneofs_);
                }
                onChanged();
            }
            if(optionsBuilder_ == null)
            {
                if(!other.options_.isEmpty())
                {
                    if(options_.isEmpty())
                    {
                        options_ = other.options_;
                        bitField0_ = bitField0_ & -5;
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
                    bitField0_ = bitField0_ & -5;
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
                        Field m = (Field)input.readMessage(Field.parser(), extensionRegistry);
                        if(fieldsBuilder_ == null)
                        {
                            ensureFieldsIsMutable();
                            fields_.add(m);
                        } else
                        {
                            fieldsBuilder_.addMessage(m);
                        }
                        break;
                    }

                    case 26: // '\032'
                    {
                        String s = input.readStringRequireUtf8();
                        ensureOneofsIsMutable();
                        oneofs_.add(s);
                        break;
                    }

                    case 34: // '"'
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

                    case 42: // '*'
                    {
                        input.readMessage(getSourceContextFieldBuilder().getBuilder(), extensionRegistry);
                        break;
                    }

                    case 48: // '0'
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
            break MISSING_BLOCK_LABEL_301;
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
            name_ = Type.getDefaultInstance().getName();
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

        private void ensureFieldsIsMutable()
        {
            if((bitField0_ & 1) == 0)
            {
                fields_ = new ArrayList(fields_);
                bitField0_ |= 1;
            }
        }

        public List getFieldsList()
        {
            if(fieldsBuilder_ == null)
                return Collections.unmodifiableList(fields_);
            else
                return fieldsBuilder_.getMessageList();
        }

        public int getFieldsCount()
        {
            if(fieldsBuilder_ == null)
                return fields_.size();
            else
                return fieldsBuilder_.getCount();
        }

        public Field getFields(int index)
        {
            if(fieldsBuilder_ == null)
                return (Field)fields_.get(index);
            else
                return (Field)fieldsBuilder_.getMessage(index);
        }

        public Builder setFields(int index, Field value)
        {
            if(fieldsBuilder_ == null)
            {
                if(value == null)
                    throw new NullPointerException();
                ensureFieldsIsMutable();
                fields_.set(index, value);
                onChanged();
            } else
            {
                fieldsBuilder_.setMessage(index, value);
            }
            return this;
        }

        public Builder setFields(int index, Field.Builder builderForValue)
        {
            if(fieldsBuilder_ == null)
            {
                ensureFieldsIsMutable();
                fields_.set(index, builderForValue.build());
                onChanged();
            } else
            {
                fieldsBuilder_.setMessage(index, builderForValue.build());
            }
            return this;
        }

        public Builder addFields(Field value)
        {
            if(fieldsBuilder_ == null)
            {
                if(value == null)
                    throw new NullPointerException();
                ensureFieldsIsMutable();
                fields_.add(value);
                onChanged();
            } else
            {
                fieldsBuilder_.addMessage(value);
            }
            return this;
        }

        public Builder addFields(int index, Field value)
        {
            if(fieldsBuilder_ == null)
            {
                if(value == null)
                    throw new NullPointerException();
                ensureFieldsIsMutable();
                fields_.add(index, value);
                onChanged();
            } else
            {
                fieldsBuilder_.addMessage(index, value);
            }
            return this;
        }

        public Builder addFields(Field.Builder builderForValue)
        {
            if(fieldsBuilder_ == null)
            {
                ensureFieldsIsMutable();
                fields_.add(builderForValue.build());
                onChanged();
            } else
            {
                fieldsBuilder_.addMessage(builderForValue.build());
            }
            return this;
        }

        public Builder addFields(int index, Field.Builder builderForValue)
        {
            if(fieldsBuilder_ == null)
            {
                ensureFieldsIsMutable();
                fields_.add(index, builderForValue.build());
                onChanged();
            } else
            {
                fieldsBuilder_.addMessage(index, builderForValue.build());
            }
            return this;
        }

        public Builder addAllFields(Iterable values)
        {
            if(fieldsBuilder_ == null)
            {
                ensureFieldsIsMutable();
                AbstractMessageLite.Builder.addAll(values, fields_);
                onChanged();
            } else
            {
                fieldsBuilder_.addAllMessages(values);
            }
            return this;
        }

        public Builder clearFields()
        {
            if(fieldsBuilder_ == null)
            {
                fields_ = Collections.emptyList();
                bitField0_ = bitField0_ & -2;
                onChanged();
            } else
            {
                fieldsBuilder_.clear();
            }
            return this;
        }

        public Builder removeFields(int index)
        {
            if(fieldsBuilder_ == null)
            {
                ensureFieldsIsMutable();
                fields_.remove(index);
                onChanged();
            } else
            {
                fieldsBuilder_.remove(index);
            }
            return this;
        }

        public Field.Builder getFieldsBuilder(int index)
        {
            return (Field.Builder)getFieldsFieldBuilder().getBuilder(index);
        }

        public FieldOrBuilder getFieldsOrBuilder(int index)
        {
            if(fieldsBuilder_ == null)
                return (FieldOrBuilder)fields_.get(index);
            else
                return (FieldOrBuilder)fieldsBuilder_.getMessageOrBuilder(index);
        }

        public List getFieldsOrBuilderList()
        {
            if(fieldsBuilder_ != null)
                return fieldsBuilder_.getMessageOrBuilderList();
            else
                return Collections.unmodifiableList(fields_);
        }

        public Field.Builder addFieldsBuilder()
        {
            return (Field.Builder)getFieldsFieldBuilder().addBuilder(Field.getDefaultInstance());
        }

        public Field.Builder addFieldsBuilder(int index)
        {
            return (Field.Builder)getFieldsFieldBuilder().addBuilder(index, Field.getDefaultInstance());
        }

        public List getFieldsBuilderList()
        {
            return getFieldsFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3 getFieldsFieldBuilder()
        {
            if(fieldsBuilder_ == null)
            {
                fieldsBuilder_ = new RepeatedFieldBuilderV3(fields_, (bitField0_ & 1) != 0, getParentForChildren(), isClean());
                fields_ = null;
            }
            return fieldsBuilder_;
        }

        private void ensureOneofsIsMutable()
        {
            if((bitField0_ & 2) == 0)
            {
                oneofs_ = new LazyStringArrayList(oneofs_);
                bitField0_ |= 2;
            }
        }

        public ProtocolStringList getOneofsList()
        {
            return oneofs_.getUnmodifiableView();
        }

        public int getOneofsCount()
        {
            return oneofs_.size();
        }

        public String getOneofs(int index)
        {
            return (String)oneofs_.get(index);
        }

        public ByteString getOneofsBytes(int index)
        {
            return oneofs_.getByteString(index);
        }

        public Builder setOneofs(int index, String value)
        {
            if(value == null)
            {
                throw new NullPointerException();
            } else
            {
                ensureOneofsIsMutable();
                oneofs_.set(index, value);
                onChanged();
                return this;
            }
        }

        public Builder addOneofs(String value)
        {
            if(value == null)
            {
                throw new NullPointerException();
            } else
            {
                ensureOneofsIsMutable();
                oneofs_.add(value);
                onChanged();
                return this;
            }
        }

        public Builder addAllOneofs(Iterable values)
        {
            ensureOneofsIsMutable();
            AbstractMessageLite.Builder.addAll(values, oneofs_);
            onChanged();
            return this;
        }

        public Builder clearOneofs()
        {
            oneofs_ = LazyStringArrayList.EMPTY;
            bitField0_ = bitField0_ & -3;
            onChanged();
            return this;
        }

        public Builder addOneofsBytes(ByteString value)
        {
            if(value == null)
            {
                throw new NullPointerException();
            } else
            {
                AbstractMessageLite.checkByteStringIsUtf8(value);
                ensureOneofsIsMutable();
                oneofs_.add(value);
                onChanged();
                return this;
            }
        }

        private void ensureOptionsIsMutable()
        {
            if((bitField0_ & 4) == 0)
            {
                options_ = new ArrayList(options_);
                bitField0_ |= 4;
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
                bitField0_ = bitField0_ & -5;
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
                optionsBuilder_ = new RepeatedFieldBuilderV3(options_, (bitField0_ & 4) != 0, getParentForChildren(), isClean());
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

        public volatile List getOneofsList()
        {
            return getOneofsList();
        }

        private int bitField0_;
        private Object name_;
        private List fields_;
        private RepeatedFieldBuilderV3 fieldsBuilder_;
        private LazyStringList oneofs_;
        private List options_;
        private RepeatedFieldBuilderV3 optionsBuilder_;
        private SourceContext sourceContext_;
        private SingleFieldBuilderV3 sourceContextBuilder_;
        private int syntax_;

        private Builder()
        {
            name_ = "";
            fields_ = Collections.emptyList();
            oneofs_ = LazyStringArrayList.EMPTY;
            options_ = Collections.emptyList();
            syntax_ = 0;
        }

        private Builder(GeneratedMessageV3.BuilderParent parent)
        {
            super(parent);
            name_ = "";
            fields_ = Collections.emptyList();
            oneofs_ = LazyStringArrayList.EMPTY;
            options_ = Collections.emptyList();
            syntax_ = 0;
        }


    }


    private Type(GeneratedMessageV3.Builder builder)
    {
        super(builder);
        memoizedIsInitialized = -1;
    }

    private Type()
    {
        memoizedIsInitialized = -1;
        name_ = "";
        fields_ = Collections.emptyList();
        oneofs_ = LazyStringArrayList.EMPTY;
        options_ = Collections.emptyList();
        syntax_ = 0;
    }

    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unused)
    {
        return new Type();
    }

    public final UnknownFieldSet getUnknownFields()
    {
        return unknownFields;
    }

    public static final Descriptors.Descriptor getDescriptor()
    {
        return TypeProto.internal_static_google_protobuf_Type_descriptor;
    }

    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
    {
        return TypeProto.internal_static_google_protobuf_Type_fieldAccessorTable.ensureFieldAccessorsInitialized(com/google/protobuf/Type, com/google/protobuf/Type$Builder);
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

    public List getFieldsList()
    {
        return fields_;
    }

    public List getFieldsOrBuilderList()
    {
        return fields_;
    }

    public int getFieldsCount()
    {
        return fields_.size();
    }

    public Field getFields(int index)
    {
        return (Field)fields_.get(index);
    }

    public FieldOrBuilder getFieldsOrBuilder(int index)
    {
        return (FieldOrBuilder)fields_.get(index);
    }

    public ProtocolStringList getOneofsList()
    {
        return oneofs_;
    }

    public int getOneofsCount()
    {
        return oneofs_.size();
    }

    public String getOneofs(int index)
    {
        return (String)oneofs_.get(index);
    }

    public ByteString getOneofsBytes(int index)
    {
        return oneofs_.getByteString(index);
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
        for(int i = 0; i < fields_.size(); i++)
            output.writeMessage(2, (MessageLite)fields_.get(i));

        for(int i = 0; i < oneofs_.size(); i++)
            GeneratedMessageV3.writeString(output, 3, oneofs_.getRaw(i));

        for(int i = 0; i < options_.size(); i++)
            output.writeMessage(4, (MessageLite)options_.get(i));

        if(sourceContext_ != null)
            output.writeMessage(5, getSourceContext());
        if(syntax_ != Syntax.SYNTAX_PROTO2.getNumber())
            output.writeEnum(6, syntax_);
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
        for(int i = 0; i < fields_.size(); i++)
            size += CodedOutputStream.computeMessageSize(2, (MessageLite)fields_.get(i));

        int dataSize = 0;
        for(int i = 0; i < oneofs_.size(); i++)
            dataSize += computeStringSizeNoTag(oneofs_.getRaw(i));

        size += dataSize;
        size += 1 * getOneofsList().size();
        for(int i = 0; i < options_.size(); i++)
            size += CodedOutputStream.computeMessageSize(4, (MessageLite)options_.get(i));

        if(sourceContext_ != null)
            size += CodedOutputStream.computeMessageSize(5, getSourceContext());
        if(syntax_ != Syntax.SYNTAX_PROTO2.getNumber())
            size += CodedOutputStream.computeEnumSize(6, syntax_);
        size += getUnknownFields().getSerializedSize();
        memoizedSize = size;
        return size;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof Type))
            return super.equals(obj);
        Type other = (Type)obj;
        if(!getName().equals(other.getName()))
            return false;
        if(!getFieldsList().equals(other.getFieldsList()))
            return false;
        if(!getOneofsList().equals(other.getOneofsList()))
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
        if(getFieldsCount() > 0)
        {
            hash = 37 * hash + 2;
            hash = 53 * hash + getFieldsList().hashCode();
        }
        if(getOneofsCount() > 0)
        {
            hash = 37 * hash + 3;
            hash = 53 * hash + getOneofsList().hashCode();
        }
        if(getOptionsCount() > 0)
        {
            hash = 37 * hash + 4;
            hash = 53 * hash + getOptionsList().hashCode();
        }
        if(hasSourceContext())
        {
            hash = 37 * hash + 5;
            hash = 53 * hash + getSourceContext().hashCode();
        }
        hash = 37 * hash + 6;
        hash = 53 * hash + syntax_;
        hash = 29 * hash + getUnknownFields().hashCode();
        memoizedHashCode = hash;
        return hash;
    }

    public static Type parseFrom(ByteBuffer data)
        throws InvalidProtocolBufferException
    {
        return (Type)PARSER.parseFrom(data);
    }

    public static Type parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (Type)PARSER.parseFrom(data, extensionRegistry);
    }

    public static Type parseFrom(ByteString data)
        throws InvalidProtocolBufferException
    {
        return (Type)PARSER.parseFrom(data);
    }

    public static Type parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (Type)PARSER.parseFrom(data, extensionRegistry);
    }

    public static Type parseFrom(byte data[])
        throws InvalidProtocolBufferException
    {
        return (Type)PARSER.parseFrom(data);
    }

    public static Type parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (Type)PARSER.parseFrom(data, extensionRegistry);
    }

    public static Type parseFrom(InputStream input)
        throws IOException
    {
        return (Type)GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static Type parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (Type)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    public static Type parseDelimitedFrom(InputStream input)
        throws IOException
    {
        return (Type)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
    }

    public static Type parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (Type)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
    }

    public static Type parseFrom(CodedInputStream input)
        throws IOException
    {
        return (Type)GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static Type parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (Type)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    public Builder newBuilderForType()
    {
        return newBuilder();
    }

    public static Builder newBuilder()
    {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(Type prototype)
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

    public static Type getDefaultInstance()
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

    public Type getDefaultInstanceForType()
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

    public volatile List getOneofsList()
    {
        return getOneofsList();
    }


    private static final long serialVersionUID = 0L;
    public static final int NAME_FIELD_NUMBER = 1;
    private volatile Object name_;
    public static final int FIELDS_FIELD_NUMBER = 2;
    private List fields_;
    public static final int ONEOFS_FIELD_NUMBER = 3;
    private LazyStringList oneofs_;
    public static final int OPTIONS_FIELD_NUMBER = 4;
    private List options_;
    public static final int SOURCE_CONTEXT_FIELD_NUMBER = 5;
    private SourceContext sourceContext_;
    public static final int SYNTAX_FIELD_NUMBER = 6;
    private int syntax_;
    private byte memoizedIsInitialized;
    private static final Type DEFAULT_INSTANCE = new Type();
    private static final Parser PARSER = new AbstractParser() {

        public Type parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            Builder builder = Type.newBuilder();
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
