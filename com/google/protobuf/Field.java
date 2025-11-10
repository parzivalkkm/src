// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Field.java

package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.*;

// Referenced classes of package com.google.protobuf:
//            GeneratedMessageV3, ByteString, Option, OptionOrBuilder, 
//            MessageLite, FieldOrBuilder, InvalidProtocolBufferException, TypeProto, 
//            CodedOutputStream, UnknownFieldSet, Internal, Parser, 
//            Descriptors, Message, ExtensionRegistryLite, CodedInputStream, 
//            RepeatedFieldBuilderV3, AbstractMessageLite, AbstractMessage, ProtocolMessageEnum, 
//            AbstractParser, UninitializedMessageException

public final class Field extends GeneratedMessageV3
    implements FieldOrBuilder
{
    public static final class Builder extends GeneratedMessageV3.Builder
        implements FieldOrBuilder
    {

        public static final Descriptors.Descriptor getDescriptor()
        {
            return TypeProto.internal_static_google_protobuf_Field_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
        {
            return TypeProto.internal_static_google_protobuf_Field_fieldAccessorTable.ensureFieldAccessorsInitialized(com/google/protobuf/Field, com/google/protobuf/Field$Builder);
        }

        public Builder clear()
        {
            super.clear();
            kind_ = 0;
            cardinality_ = 0;
            number_ = 0;
            name_ = "";
            typeUrl_ = "";
            oneofIndex_ = 0;
            packed_ = false;
            if(optionsBuilder_ == null)
            {
                options_ = Collections.emptyList();
            } else
            {
                options_ = null;
                optionsBuilder_.clear();
            }
            bitField0_ = bitField0_ & -2;
            jsonName_ = "";
            defaultValue_ = "";
            return this;
        }

        public Descriptors.Descriptor getDescriptorForType()
        {
            return TypeProto.internal_static_google_protobuf_Field_descriptor;
        }

        public Field getDefaultInstanceForType()
        {
            return Field.getDefaultInstance();
        }

        public Field build()
        {
            Field result = buildPartial();
            if(!result.isInitialized())
                throw newUninitializedMessageException(result);
            else
                return result;
        }

        public Field buildPartial()
        {
            Field result = new Field(this);
            int from_bitField0_ = bitField0_;
            result.kind_ = kind_;
            result.cardinality_ = cardinality_;
            result.number_ = number_;
            result.name_ = name_;
            result.typeUrl_ = typeUrl_;
            result.oneofIndex_ = oneofIndex_;
            result.packed_ = packed_;
            if(optionsBuilder_ == null)
            {
                if((bitField0_ & 1) != 0)
                {
                    options_ = Collections.unmodifiableList(options_);
                    bitField0_ = bitField0_ & -2;
                }
                result.options_ = options_;
            } else
            {
                result.options_ = optionsBuilder_.build();
            }
            result.jsonName_ = jsonName_;
            result.defaultValue_ = defaultValue_;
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
            if(other instanceof Field)
            {
                return mergeFrom((Field)other);
            } else
            {
                super.mergeFrom(other);
                return this;
            }
        }

        public Builder mergeFrom(Field other)
        {
            if(other == Field.getDefaultInstance())
                return this;
            if(other.kind_ != 0)
                setKindValue(other.getKindValue());
            if(other.cardinality_ != 0)
                setCardinalityValue(other.getCardinalityValue());
            if(other.getNumber() != 0)
                setNumber(other.getNumber());
            if(!other.getName().isEmpty())
            {
                name_ = other.name_;
                onChanged();
            }
            if(!other.getTypeUrl().isEmpty())
            {
                typeUrl_ = other.typeUrl_;
                onChanged();
            }
            if(other.getOneofIndex() != 0)
                setOneofIndex(other.getOneofIndex());
            if(other.getPacked())
                setPacked(other.getPacked());
            if(optionsBuilder_ == null)
            {
                if(!other.options_.isEmpty())
                {
                    if(options_.isEmpty())
                    {
                        options_ = other.options_;
                        bitField0_ = bitField0_ & -2;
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
                    bitField0_ = bitField0_ & -2;
                    optionsBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getOptionsFieldBuilder() : null;
                } else
                {
                    optionsBuilder_.addAllMessages(other.options_);
                }
            if(!other.getJsonName().isEmpty())
            {
                jsonName_ = other.jsonName_;
                onChanged();
            }
            if(!other.getDefaultValue().isEmpty())
            {
                defaultValue_ = other.defaultValue_;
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
                        kind_ = input.readEnum();
                        break;

                    case 16: // '\020'
                        cardinality_ = input.readEnum();
                        break;

                    case 24: // '\030'
                        number_ = input.readInt32();
                        break;

                    case 34: // '"'
                        name_ = input.readStringRequireUtf8();
                        break;

                    case 50: // '2'
                        typeUrl_ = input.readStringRequireUtf8();
                        break;

                    case 56: // '8'
                        oneofIndex_ = input.readInt32();
                        break;

                    case 64: // '@'
                        packed_ = input.readBool();
                        break;

                    case 74: // 'J'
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

                    case 82: // 'R'
                        jsonName_ = input.readStringRequireUtf8();
                        break;

                    case 90: // 'Z'
                        defaultValue_ = input.readStringRequireUtf8();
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
            break MISSING_BLOCK_LABEL_318;
            Exception exception;
            exception;
            onChanged();
            throw exception;
            return this;
        }

        public int getKindValue()
        {
            return kind_;
        }

        public Builder setKindValue(int value)
        {
            kind_ = value;
            onChanged();
            return this;
        }

        public Kind getKind()
        {
            Kind result = Kind.valueOf(kind_);
            return result != null ? result : Kind.UNRECOGNIZED;
        }

        public Builder setKind(Kind value)
        {
            if(value == null)
            {
                throw new NullPointerException();
            } else
            {
                kind_ = value.getNumber();
                onChanged();
                return this;
            }
        }

        public Builder clearKind()
        {
            kind_ = 0;
            onChanged();
            return this;
        }

        public int getCardinalityValue()
        {
            return cardinality_;
        }

        public Builder setCardinalityValue(int value)
        {
            cardinality_ = value;
            onChanged();
            return this;
        }

        public Cardinality getCardinality()
        {
            Cardinality result = Cardinality.valueOf(cardinality_);
            return result != null ? result : Cardinality.UNRECOGNIZED;
        }

        public Builder setCardinality(Cardinality value)
        {
            if(value == null)
            {
                throw new NullPointerException();
            } else
            {
                cardinality_ = value.getNumber();
                onChanged();
                return this;
            }
        }

        public Builder clearCardinality()
        {
            cardinality_ = 0;
            onChanged();
            return this;
        }

        public int getNumber()
        {
            return number_;
        }

        public Builder setNumber(int value)
        {
            number_ = value;
            onChanged();
            return this;
        }

        public Builder clearNumber()
        {
            number_ = 0;
            onChanged();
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
            name_ = Field.getDefaultInstance().getName();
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

        public String getTypeUrl()
        {
            Object ref = typeUrl_;
            if(!(ref instanceof String))
            {
                ByteString bs = (ByteString)ref;
                String s = bs.toStringUtf8();
                typeUrl_ = s;
                return s;
            } else
            {
                return (String)ref;
            }
        }

        public ByteString getTypeUrlBytes()
        {
            Object ref = typeUrl_;
            if(ref instanceof String)
            {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                typeUrl_ = b;
                return b;
            } else
            {
                return (ByteString)ref;
            }
        }

        public Builder setTypeUrl(String value)
        {
            if(value == null)
            {
                throw new NullPointerException();
            } else
            {
                typeUrl_ = value;
                onChanged();
                return this;
            }
        }

        public Builder clearTypeUrl()
        {
            typeUrl_ = Field.getDefaultInstance().getTypeUrl();
            onChanged();
            return this;
        }

        public Builder setTypeUrlBytes(ByteString value)
        {
            if(value == null)
            {
                throw new NullPointerException();
            } else
            {
                AbstractMessageLite.checkByteStringIsUtf8(value);
                typeUrl_ = value;
                onChanged();
                return this;
            }
        }

        public int getOneofIndex()
        {
            return oneofIndex_;
        }

        public Builder setOneofIndex(int value)
        {
            oneofIndex_ = value;
            onChanged();
            return this;
        }

        public Builder clearOneofIndex()
        {
            oneofIndex_ = 0;
            onChanged();
            return this;
        }

        public boolean getPacked()
        {
            return packed_;
        }

        public Builder setPacked(boolean value)
        {
            packed_ = value;
            onChanged();
            return this;
        }

        public Builder clearPacked()
        {
            packed_ = false;
            onChanged();
            return this;
        }

        private void ensureOptionsIsMutable()
        {
            if((bitField0_ & 1) == 0)
            {
                options_ = new ArrayList(options_);
                bitField0_ |= 1;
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
                bitField0_ = bitField0_ & -2;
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
                optionsBuilder_ = new RepeatedFieldBuilderV3(options_, (bitField0_ & 1) != 0, getParentForChildren(), isClean());
                options_ = null;
            }
            return optionsBuilder_;
        }

        public String getJsonName()
        {
            Object ref = jsonName_;
            if(!(ref instanceof String))
            {
                ByteString bs = (ByteString)ref;
                String s = bs.toStringUtf8();
                jsonName_ = s;
                return s;
            } else
            {
                return (String)ref;
            }
        }

        public ByteString getJsonNameBytes()
        {
            Object ref = jsonName_;
            if(ref instanceof String)
            {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                jsonName_ = b;
                return b;
            } else
            {
                return (ByteString)ref;
            }
        }

        public Builder setJsonName(String value)
        {
            if(value == null)
            {
                throw new NullPointerException();
            } else
            {
                jsonName_ = value;
                onChanged();
                return this;
            }
        }

        public Builder clearJsonName()
        {
            jsonName_ = Field.getDefaultInstance().getJsonName();
            onChanged();
            return this;
        }

        public Builder setJsonNameBytes(ByteString value)
        {
            if(value == null)
            {
                throw new NullPointerException();
            } else
            {
                AbstractMessageLite.checkByteStringIsUtf8(value);
                jsonName_ = value;
                onChanged();
                return this;
            }
        }

        public String getDefaultValue()
        {
            Object ref = defaultValue_;
            if(!(ref instanceof String))
            {
                ByteString bs = (ByteString)ref;
                String s = bs.toStringUtf8();
                defaultValue_ = s;
                return s;
            } else
            {
                return (String)ref;
            }
        }

        public ByteString getDefaultValueBytes()
        {
            Object ref = defaultValue_;
            if(ref instanceof String)
            {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                defaultValue_ = b;
                return b;
            } else
            {
                return (ByteString)ref;
            }
        }

        public Builder setDefaultValue(String value)
        {
            if(value == null)
            {
                throw new NullPointerException();
            } else
            {
                defaultValue_ = value;
                onChanged();
                return this;
            }
        }

        public Builder clearDefaultValue()
        {
            defaultValue_ = Field.getDefaultInstance().getDefaultValue();
            onChanged();
            return this;
        }

        public Builder setDefaultValueBytes(ByteString value)
        {
            if(value == null)
            {
                throw new NullPointerException();
            } else
            {
                AbstractMessageLite.checkByteStringIsUtf8(value);
                defaultValue_ = value;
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
        private int kind_;
        private int cardinality_;
        private int number_;
        private Object name_;
        private Object typeUrl_;
        private int oneofIndex_;
        private boolean packed_;
        private List options_;
        private RepeatedFieldBuilderV3 optionsBuilder_;
        private Object jsonName_;
        private Object defaultValue_;

        private Builder()
        {
            kind_ = 0;
            cardinality_ = 0;
            name_ = "";
            typeUrl_ = "";
            options_ = Collections.emptyList();
            jsonName_ = "";
            defaultValue_ = "";
        }

        private Builder(GeneratedMessageV3.BuilderParent parent)
        {
            super(parent);
            kind_ = 0;
            cardinality_ = 0;
            name_ = "";
            typeUrl_ = "";
            options_ = Collections.emptyList();
            jsonName_ = "";
            defaultValue_ = "";
        }


    }

    public static final class Cardinality extends Enum
        implements ProtocolMessageEnum
    {

        public static Cardinality[] values()
        {
            return (Cardinality[])$VALUES.clone();
        }

        public static Cardinality valueOf(String name)
        {
            return (Cardinality)Enum.valueOf(com/google/protobuf/Field$Cardinality, name);
        }

        public final int getNumber()
        {
            if(this == UNRECOGNIZED)
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            else
                return value;
        }

        /**
         * @deprecated Method valueOf is deprecated
         */

        public static Cardinality valueOf(int value)
        {
            return forNumber(value);
        }

        public static Cardinality forNumber(int value)
        {
            switch(value)
            {
            case 0: // '\0'
                return CARDINALITY_UNKNOWN;

            case 1: // '\001'
                return CARDINALITY_OPTIONAL;

            case 2: // '\002'
                return CARDINALITY_REQUIRED;

            case 3: // '\003'
                return CARDINALITY_REPEATED;
            }
            return null;
        }

        public static Internal.EnumLiteMap internalGetValueMap()
        {
            return internalValueMap;
        }

        public final Descriptors.EnumValueDescriptor getValueDescriptor()
        {
            if(this == UNRECOGNIZED)
                throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
            else
                return (Descriptors.EnumValueDescriptor)getDescriptor().getValues().get(ordinal());
        }

        public final Descriptors.EnumDescriptor getDescriptorForType()
        {
            return getDescriptor();
        }

        public static final Descriptors.EnumDescriptor getDescriptor()
        {
            return (Descriptors.EnumDescriptor)Field.getDescriptor().getEnumTypes().get(1);
        }

        public static Cardinality valueOf(Descriptors.EnumValueDescriptor desc)
        {
            if(desc.getType() != getDescriptor())
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            if(desc.getIndex() == -1)
                return UNRECOGNIZED;
            else
                return VALUES[desc.getIndex()];
        }

        public static final Cardinality CARDINALITY_UNKNOWN;
        public static final Cardinality CARDINALITY_OPTIONAL;
        public static final Cardinality CARDINALITY_REQUIRED;
        public static final Cardinality CARDINALITY_REPEATED;
        public static final Cardinality UNRECOGNIZED;
        public static final int CARDINALITY_UNKNOWN_VALUE = 0;
        public static final int CARDINALITY_OPTIONAL_VALUE = 1;
        public static final int CARDINALITY_REQUIRED_VALUE = 2;
        public static final int CARDINALITY_REPEATED_VALUE = 3;
        private static final Internal.EnumLiteMap internalValueMap = new Internal.EnumLiteMap() {

            public Cardinality findValueByNumber(int number)
            {
                return Cardinality.forNumber(number);
            }

            public volatile Internal.EnumLite findValueByNumber(int i)
            {
                return findValueByNumber(i);
            }

        }
;
        private static final Cardinality VALUES[] = values();
        private final int value;
        private static final Cardinality $VALUES[];

        static 
        {
            CARDINALITY_UNKNOWN = new Cardinality("CARDINALITY_UNKNOWN", 0, 0);
            CARDINALITY_OPTIONAL = new Cardinality("CARDINALITY_OPTIONAL", 1, 1);
            CARDINALITY_REQUIRED = new Cardinality("CARDINALITY_REQUIRED", 2, 2);
            CARDINALITY_REPEATED = new Cardinality("CARDINALITY_REPEATED", 3, 3);
            UNRECOGNIZED = new Cardinality("UNRECOGNIZED", 4, -1);
            $VALUES = (new Cardinality[] {
                CARDINALITY_UNKNOWN, CARDINALITY_OPTIONAL, CARDINALITY_REQUIRED, CARDINALITY_REPEATED, UNRECOGNIZED
            });
        }

        private Cardinality(String s, int i, int value)
        {
            super(s, i);
            this.value = value;
        }
    }

    public static final class Kind extends Enum
        implements ProtocolMessageEnum
    {

        public static Kind[] values()
        {
            return (Kind[])$VALUES.clone();
        }

        public static Kind valueOf(String name)
        {
            return (Kind)Enum.valueOf(com/google/protobuf/Field$Kind, name);
        }

        public final int getNumber()
        {
            if(this == UNRECOGNIZED)
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            else
                return value;
        }

        /**
         * @deprecated Method valueOf is deprecated
         */

        public static Kind valueOf(int value)
        {
            return forNumber(value);
        }

        public static Kind forNumber(int value)
        {
            switch(value)
            {
            case 0: // '\0'
                return TYPE_UNKNOWN;

            case 1: // '\001'
                return TYPE_DOUBLE;

            case 2: // '\002'
                return TYPE_FLOAT;

            case 3: // '\003'
                return TYPE_INT64;

            case 4: // '\004'
                return TYPE_UINT64;

            case 5: // '\005'
                return TYPE_INT32;

            case 6: // '\006'
                return TYPE_FIXED64;

            case 7: // '\007'
                return TYPE_FIXED32;

            case 8: // '\b'
                return TYPE_BOOL;

            case 9: // '\t'
                return TYPE_STRING;

            case 10: // '\n'
                return TYPE_GROUP;

            case 11: // '\013'
                return TYPE_MESSAGE;

            case 12: // '\f'
                return TYPE_BYTES;

            case 13: // '\r'
                return TYPE_UINT32;

            case 14: // '\016'
                return TYPE_ENUM;

            case 15: // '\017'
                return TYPE_SFIXED32;

            case 16: // '\020'
                return TYPE_SFIXED64;

            case 17: // '\021'
                return TYPE_SINT32;

            case 18: // '\022'
                return TYPE_SINT64;
            }
            return null;
        }

        public static Internal.EnumLiteMap internalGetValueMap()
        {
            return internalValueMap;
        }

        public final Descriptors.EnumValueDescriptor getValueDescriptor()
        {
            if(this == UNRECOGNIZED)
                throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
            else
                return (Descriptors.EnumValueDescriptor)getDescriptor().getValues().get(ordinal());
        }

        public final Descriptors.EnumDescriptor getDescriptorForType()
        {
            return getDescriptor();
        }

        public static final Descriptors.EnumDescriptor getDescriptor()
        {
            return (Descriptors.EnumDescriptor)Field.getDescriptor().getEnumTypes().get(0);
        }

        public static Kind valueOf(Descriptors.EnumValueDescriptor desc)
        {
            if(desc.getType() != getDescriptor())
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            if(desc.getIndex() == -1)
                return UNRECOGNIZED;
            else
                return VALUES[desc.getIndex()];
        }

        public static final Kind TYPE_UNKNOWN;
        public static final Kind TYPE_DOUBLE;
        public static final Kind TYPE_FLOAT;
        public static final Kind TYPE_INT64;
        public static final Kind TYPE_UINT64;
        public static final Kind TYPE_INT32;
        public static final Kind TYPE_FIXED64;
        public static final Kind TYPE_FIXED32;
        public static final Kind TYPE_BOOL;
        public static final Kind TYPE_STRING;
        public static final Kind TYPE_GROUP;
        public static final Kind TYPE_MESSAGE;
        public static final Kind TYPE_BYTES;
        public static final Kind TYPE_UINT32;
        public static final Kind TYPE_ENUM;
        public static final Kind TYPE_SFIXED32;
        public static final Kind TYPE_SFIXED64;
        public static final Kind TYPE_SINT32;
        public static final Kind TYPE_SINT64;
        public static final Kind UNRECOGNIZED;
        public static final int TYPE_UNKNOWN_VALUE = 0;
        public static final int TYPE_DOUBLE_VALUE = 1;
        public static final int TYPE_FLOAT_VALUE = 2;
        public static final int TYPE_INT64_VALUE = 3;
        public static final int TYPE_UINT64_VALUE = 4;
        public static final int TYPE_INT32_VALUE = 5;
        public static final int TYPE_FIXED64_VALUE = 6;
        public static final int TYPE_FIXED32_VALUE = 7;
        public static final int TYPE_BOOL_VALUE = 8;
        public static final int TYPE_STRING_VALUE = 9;
        public static final int TYPE_GROUP_VALUE = 10;
        public static final int TYPE_MESSAGE_VALUE = 11;
        public static final int TYPE_BYTES_VALUE = 12;
        public static final int TYPE_UINT32_VALUE = 13;
        public static final int TYPE_ENUM_VALUE = 14;
        public static final int TYPE_SFIXED32_VALUE = 15;
        public static final int TYPE_SFIXED64_VALUE = 16;
        public static final int TYPE_SINT32_VALUE = 17;
        public static final int TYPE_SINT64_VALUE = 18;
        private static final Internal.EnumLiteMap internalValueMap = new Internal.EnumLiteMap() {

            public Kind findValueByNumber(int number)
            {
                return Kind.forNumber(number);
            }

            public volatile Internal.EnumLite findValueByNumber(int i)
            {
                return findValueByNumber(i);
            }

        }
;
        private static final Kind VALUES[] = values();
        private final int value;
        private static final Kind $VALUES[];

        static 
        {
            TYPE_UNKNOWN = new Kind("TYPE_UNKNOWN", 0, 0);
            TYPE_DOUBLE = new Kind("TYPE_DOUBLE", 1, 1);
            TYPE_FLOAT = new Kind("TYPE_FLOAT", 2, 2);
            TYPE_INT64 = new Kind("TYPE_INT64", 3, 3);
            TYPE_UINT64 = new Kind("TYPE_UINT64", 4, 4);
            TYPE_INT32 = new Kind("TYPE_INT32", 5, 5);
            TYPE_FIXED64 = new Kind("TYPE_FIXED64", 6, 6);
            TYPE_FIXED32 = new Kind("TYPE_FIXED32", 7, 7);
            TYPE_BOOL = new Kind("TYPE_BOOL", 8, 8);
            TYPE_STRING = new Kind("TYPE_STRING", 9, 9);
            TYPE_GROUP = new Kind("TYPE_GROUP", 10, 10);
            TYPE_MESSAGE = new Kind("TYPE_MESSAGE", 11, 11);
            TYPE_BYTES = new Kind("TYPE_BYTES", 12, 12);
            TYPE_UINT32 = new Kind("TYPE_UINT32", 13, 13);
            TYPE_ENUM = new Kind("TYPE_ENUM", 14, 14);
            TYPE_SFIXED32 = new Kind("TYPE_SFIXED32", 15, 15);
            TYPE_SFIXED64 = new Kind("TYPE_SFIXED64", 16, 16);
            TYPE_SINT32 = new Kind("TYPE_SINT32", 17, 17);
            TYPE_SINT64 = new Kind("TYPE_SINT64", 18, 18);
            UNRECOGNIZED = new Kind("UNRECOGNIZED", 19, -1);
            $VALUES = (new Kind[] {
                TYPE_UNKNOWN, TYPE_DOUBLE, TYPE_FLOAT, TYPE_INT64, TYPE_UINT64, TYPE_INT32, TYPE_FIXED64, TYPE_FIXED32, TYPE_BOOL, TYPE_STRING, 
                TYPE_GROUP, TYPE_MESSAGE, TYPE_BYTES, TYPE_UINT32, TYPE_ENUM, TYPE_SFIXED32, TYPE_SFIXED64, TYPE_SINT32, TYPE_SINT64, UNRECOGNIZED
            });
        }

        private Kind(String s, int i, int value)
        {
            super(s, i);
            this.value = value;
        }
    }


    private Field(GeneratedMessageV3.Builder builder)
    {
        super(builder);
        memoizedIsInitialized = -1;
    }

    private Field()
    {
        memoizedIsInitialized = -1;
        kind_ = 0;
        cardinality_ = 0;
        name_ = "";
        typeUrl_ = "";
        options_ = Collections.emptyList();
        jsonName_ = "";
        defaultValue_ = "";
    }

    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unused)
    {
        return new Field();
    }

    public final UnknownFieldSet getUnknownFields()
    {
        return unknownFields;
    }

    public static final Descriptors.Descriptor getDescriptor()
    {
        return TypeProto.internal_static_google_protobuf_Field_descriptor;
    }

    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
    {
        return TypeProto.internal_static_google_protobuf_Field_fieldAccessorTable.ensureFieldAccessorsInitialized(com/google/protobuf/Field, com/google/protobuf/Field$Builder);
    }

    public int getKindValue()
    {
        return kind_;
    }

    public Kind getKind()
    {
        Kind result = Kind.valueOf(kind_);
        return result != null ? result : Kind.UNRECOGNIZED;
    }

    public int getCardinalityValue()
    {
        return cardinality_;
    }

    public Cardinality getCardinality()
    {
        Cardinality result = Cardinality.valueOf(cardinality_);
        return result != null ? result : Cardinality.UNRECOGNIZED;
    }

    public int getNumber()
    {
        return number_;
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

    public String getTypeUrl()
    {
        Object ref = typeUrl_;
        if(ref instanceof String)
        {
            return (String)ref;
        } else
        {
            ByteString bs = (ByteString)ref;
            String s = bs.toStringUtf8();
            typeUrl_ = s;
            return s;
        }
    }

    public ByteString getTypeUrlBytes()
    {
        Object ref = typeUrl_;
        if(ref instanceof String)
        {
            ByteString b = ByteString.copyFromUtf8((String)ref);
            typeUrl_ = b;
            return b;
        } else
        {
            return (ByteString)ref;
        }
    }

    public int getOneofIndex()
    {
        return oneofIndex_;
    }

    public boolean getPacked()
    {
        return packed_;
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

    public String getJsonName()
    {
        Object ref = jsonName_;
        if(ref instanceof String)
        {
            return (String)ref;
        } else
        {
            ByteString bs = (ByteString)ref;
            String s = bs.toStringUtf8();
            jsonName_ = s;
            return s;
        }
    }

    public ByteString getJsonNameBytes()
    {
        Object ref = jsonName_;
        if(ref instanceof String)
        {
            ByteString b = ByteString.copyFromUtf8((String)ref);
            jsonName_ = b;
            return b;
        } else
        {
            return (ByteString)ref;
        }
    }

    public String getDefaultValue()
    {
        Object ref = defaultValue_;
        if(ref instanceof String)
        {
            return (String)ref;
        } else
        {
            ByteString bs = (ByteString)ref;
            String s = bs.toStringUtf8();
            defaultValue_ = s;
            return s;
        }
    }

    public ByteString getDefaultValueBytes()
    {
        Object ref = defaultValue_;
        if(ref instanceof String)
        {
            ByteString b = ByteString.copyFromUtf8((String)ref);
            defaultValue_ = b;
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
        if(kind_ != Kind.TYPE_UNKNOWN.getNumber())
            output.writeEnum(1, kind_);
        if(cardinality_ != Cardinality.CARDINALITY_UNKNOWN.getNumber())
            output.writeEnum(2, cardinality_);
        if(number_ != 0)
            output.writeInt32(3, number_);
        if(!GeneratedMessageV3.isStringEmpty(name_))
            GeneratedMessageV3.writeString(output, 4, name_);
        if(!GeneratedMessageV3.isStringEmpty(typeUrl_))
            GeneratedMessageV3.writeString(output, 6, typeUrl_);
        if(oneofIndex_ != 0)
            output.writeInt32(7, oneofIndex_);
        if(packed_)
            output.writeBool(8, packed_);
        for(int i = 0; i < options_.size(); i++)
            output.writeMessage(9, (MessageLite)options_.get(i));

        if(!GeneratedMessageV3.isStringEmpty(jsonName_))
            GeneratedMessageV3.writeString(output, 10, jsonName_);
        if(!GeneratedMessageV3.isStringEmpty(defaultValue_))
            GeneratedMessageV3.writeString(output, 11, defaultValue_);
        getUnknownFields().writeTo(output);
    }

    public int getSerializedSize()
    {
        int size = memoizedSize;
        if(size != -1)
            return size;
        size = 0;
        if(kind_ != Kind.TYPE_UNKNOWN.getNumber())
            size += CodedOutputStream.computeEnumSize(1, kind_);
        if(cardinality_ != Cardinality.CARDINALITY_UNKNOWN.getNumber())
            size += CodedOutputStream.computeEnumSize(2, cardinality_);
        if(number_ != 0)
            size += CodedOutputStream.computeInt32Size(3, number_);
        if(!GeneratedMessageV3.isStringEmpty(name_))
            size += GeneratedMessageV3.computeStringSize(4, name_);
        if(!GeneratedMessageV3.isStringEmpty(typeUrl_))
            size += GeneratedMessageV3.computeStringSize(6, typeUrl_);
        if(oneofIndex_ != 0)
            size += CodedOutputStream.computeInt32Size(7, oneofIndex_);
        if(packed_)
            size += CodedOutputStream.computeBoolSize(8, packed_);
        for(int i = 0; i < options_.size(); i++)
            size += CodedOutputStream.computeMessageSize(9, (MessageLite)options_.get(i));

        if(!GeneratedMessageV3.isStringEmpty(jsonName_))
            size += GeneratedMessageV3.computeStringSize(10, jsonName_);
        if(!GeneratedMessageV3.isStringEmpty(defaultValue_))
            size += GeneratedMessageV3.computeStringSize(11, defaultValue_);
        size += getUnknownFields().getSerializedSize();
        memoizedSize = size;
        return size;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof Field))
            return super.equals(obj);
        Field other = (Field)obj;
        if(kind_ != other.kind_)
            return false;
        if(cardinality_ != other.cardinality_)
            return false;
        if(getNumber() != other.getNumber())
            return false;
        if(!getName().equals(other.getName()))
            return false;
        if(!getTypeUrl().equals(other.getTypeUrl()))
            return false;
        if(getOneofIndex() != other.getOneofIndex())
            return false;
        if(getPacked() != other.getPacked())
            return false;
        if(!getOptionsList().equals(other.getOptionsList()))
            return false;
        if(!getJsonName().equals(other.getJsonName()))
            return false;
        if(!getDefaultValue().equals(other.getDefaultValue()))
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
        hash = 53 * hash + kind_;
        hash = 37 * hash + 2;
        hash = 53 * hash + cardinality_;
        hash = 37 * hash + 3;
        hash = 53 * hash + getNumber();
        hash = 37 * hash + 4;
        hash = 53 * hash + getName().hashCode();
        hash = 37 * hash + 6;
        hash = 53 * hash + getTypeUrl().hashCode();
        hash = 37 * hash + 7;
        hash = 53 * hash + getOneofIndex();
        hash = 37 * hash + 8;
        hash = 53 * hash + Internal.hashBoolean(getPacked());
        if(getOptionsCount() > 0)
        {
            hash = 37 * hash + 9;
            hash = 53 * hash + getOptionsList().hashCode();
        }
        hash = 37 * hash + 10;
        hash = 53 * hash + getJsonName().hashCode();
        hash = 37 * hash + 11;
        hash = 53 * hash + getDefaultValue().hashCode();
        hash = 29 * hash + getUnknownFields().hashCode();
        memoizedHashCode = hash;
        return hash;
    }

    public static Field parseFrom(ByteBuffer data)
        throws InvalidProtocolBufferException
    {
        return (Field)PARSER.parseFrom(data);
    }

    public static Field parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (Field)PARSER.parseFrom(data, extensionRegistry);
    }

    public static Field parseFrom(ByteString data)
        throws InvalidProtocolBufferException
    {
        return (Field)PARSER.parseFrom(data);
    }

    public static Field parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (Field)PARSER.parseFrom(data, extensionRegistry);
    }

    public static Field parseFrom(byte data[])
        throws InvalidProtocolBufferException
    {
        return (Field)PARSER.parseFrom(data);
    }

    public static Field parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (Field)PARSER.parseFrom(data, extensionRegistry);
    }

    public static Field parseFrom(InputStream input)
        throws IOException
    {
        return (Field)GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static Field parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (Field)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    public static Field parseDelimitedFrom(InputStream input)
        throws IOException
    {
        return (Field)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
    }

    public static Field parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (Field)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
    }

    public static Field parseFrom(CodedInputStream input)
        throws IOException
    {
        return (Field)GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static Field parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (Field)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    public Builder newBuilderForType()
    {
        return newBuilder();
    }

    public static Builder newBuilder()
    {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(Field prototype)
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

    public static Field getDefaultInstance()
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

    public Field getDefaultInstanceForType()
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
    public static final int KIND_FIELD_NUMBER = 1;
    private int kind_;
    public static final int CARDINALITY_FIELD_NUMBER = 2;
    private int cardinality_;
    public static final int NUMBER_FIELD_NUMBER = 3;
    private int number_;
    public static final int NAME_FIELD_NUMBER = 4;
    private volatile Object name_;
    public static final int TYPE_URL_FIELD_NUMBER = 6;
    private volatile Object typeUrl_;
    public static final int ONEOF_INDEX_FIELD_NUMBER = 7;
    private int oneofIndex_;
    public static final int PACKED_FIELD_NUMBER = 8;
    private boolean packed_;
    public static final int OPTIONS_FIELD_NUMBER = 9;
    private List options_;
    public static final int JSON_NAME_FIELD_NUMBER = 10;
    private volatile Object jsonName_;
    public static final int DEFAULT_VALUE_FIELD_NUMBER = 11;
    private volatile Object defaultValue_;
    private byte memoizedIsInitialized;
    private static final Field DEFAULT_INSTANCE = new Field();
    private static final Parser PARSER = new AbstractParser() {

        public Field parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            Builder builder = Field.newBuilder();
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
