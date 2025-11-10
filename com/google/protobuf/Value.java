// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Value.java

package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

// Referenced classes of package com.google.protobuf:
//            GeneratedMessageV3, ByteString, Struct, ListValue, 
//            ValueOrBuilder, NullValue, InvalidProtocolBufferException, StructProto, 
//            CodedOutputStream, UnknownFieldSet, Internal, Parser, 
//            Descriptors, Message, MessageLite, StructOrBuilder, 
//            ListValueOrBuilder, ExtensionRegistryLite, CodedInputStream, SingleFieldBuilderV3, 
//            AbstractMessageLite, AbstractMessage, AbstractParser, UninitializedMessageException

public final class Value extends GeneratedMessageV3
    implements ValueOrBuilder
{
    public static final class Builder extends GeneratedMessageV3.Builder
        implements ValueOrBuilder
    {

        public static final Descriptors.Descriptor getDescriptor()
        {
            return StructProto.internal_static_google_protobuf_Value_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
        {
            return StructProto.internal_static_google_protobuf_Value_fieldAccessorTable.ensureFieldAccessorsInitialized(com/google/protobuf/Value, com/google/protobuf/Value$Builder);
        }

        public Builder clear()
        {
            super.clear();
            if(structValueBuilder_ != null)
                structValueBuilder_.clear();
            if(listValueBuilder_ != null)
                listValueBuilder_.clear();
            kindCase_ = 0;
            kind_ = null;
            return this;
        }

        public Descriptors.Descriptor getDescriptorForType()
        {
            return StructProto.internal_static_google_protobuf_Value_descriptor;
        }

        public Value getDefaultInstanceForType()
        {
            return Value.getDefaultInstance();
        }

        public Value build()
        {
            Value result = buildPartial();
            if(!result.isInitialized())
                throw newUninitializedMessageException(result);
            else
                return result;
        }

        public Value buildPartial()
        {
            Value result = new Value(this);
            if(kindCase_ == 1)
                result.kind_ = kind_;
            if(kindCase_ == 2)
                result.kind_ = kind_;
            if(kindCase_ == 3)
                result.kind_ = kind_;
            if(kindCase_ == 4)
                result.kind_ = kind_;
            if(kindCase_ == 5)
                if(structValueBuilder_ == null)
                    result.kind_ = kind_;
                else
                    result.kind_ = structValueBuilder_.build();
            if(kindCase_ == 6)
                if(listValueBuilder_ == null)
                    result.kind_ = kind_;
                else
                    result.kind_ = listValueBuilder_.build();
            result.kindCase_ = kindCase_;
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
            if(other instanceof Value)
            {
                return mergeFrom((Value)other);
            } else
            {
                super.mergeFrom(other);
                return this;
            }
        }

        public Builder mergeFrom(Value other)
        {
            if(other == Value.getDefaultInstance())
                return this;
            static class _cls2
            {

                static final int $SwitchMap$com$google$protobuf$Value$KindCase[];

                static 
                {
                    $SwitchMap$com$google$protobuf$Value$KindCase = new int[KindCase.values().length];
                    try
                    {
                        $SwitchMap$com$google$protobuf$Value$KindCase[KindCase.NULL_VALUE.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError nosuchfielderror) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Value$KindCase[KindCase.NUMBER_VALUE.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError nosuchfielderror1) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Value$KindCase[KindCase.STRING_VALUE.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError nosuchfielderror2) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Value$KindCase[KindCase.BOOL_VALUE.ordinal()] = 4;
                    }
                    catch(NoSuchFieldError nosuchfielderror3) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Value$KindCase[KindCase.STRUCT_VALUE.ordinal()] = 5;
                    }
                    catch(NoSuchFieldError nosuchfielderror4) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Value$KindCase[KindCase.LIST_VALUE.ordinal()] = 6;
                    }
                    catch(NoSuchFieldError nosuchfielderror5) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Value$KindCase[KindCase.KIND_NOT_SET.ordinal()] = 7;
                    }
                    catch(NoSuchFieldError nosuchfielderror6) { }
                }
            }

            switch(_cls2..SwitchMap.com.google.protobuf.Value.KindCase[other.getKindCase().ordinal()])
            {
            case 1: // '\001'
                setNullValueValue(other.getNullValueValue());
                break;

            case 2: // '\002'
                setNumberValue(other.getNumberValue());
                break;

            case 3: // '\003'
                kindCase_ = 3;
                kind_ = other.kind_;
                onChanged();
                break;

            case 4: // '\004'
                setBoolValue(other.getBoolValue());
                break;

            case 5: // '\005'
                mergeStructValue(other.getStructValue());
                break;

            case 6: // '\006'
                mergeListValue(other.getListValue());
                break;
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
                        int rawValue = input.readEnum();
                        kindCase_ = 1;
                        kind_ = Integer.valueOf(rawValue);
                        break;

                    case 17: // '\021'
                        kind_ = Double.valueOf(input.readDouble());
                        kindCase_ = 2;
                        break;

                    case 26: // '\032'
                        String s = input.readStringRequireUtf8();
                        kindCase_ = 3;
                        kind_ = s;
                        break;

                    case 32: // ' '
                        kind_ = Boolean.valueOf(input.readBool());
                        kindCase_ = 4;
                        break;

                    case 42: // '*'
                        input.readMessage(getStructValueFieldBuilder().getBuilder(), extensionRegistry);
                        kindCase_ = 5;
                        break;

                    case 50: // '2'
                        input.readMessage(getListValueFieldBuilder().getBuilder(), extensionRegistry);
                        kindCase_ = 6;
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
            break MISSING_BLOCK_LABEL_257;
            Exception exception;
            exception;
            onChanged();
            throw exception;
            return this;
        }

        public KindCase getKindCase()
        {
            return KindCase.forNumber(kindCase_);
        }

        public Builder clearKind()
        {
            kindCase_ = 0;
            kind_ = null;
            onChanged();
            return this;
        }

        public boolean hasNullValue()
        {
            return kindCase_ == 1;
        }

        public int getNullValueValue()
        {
            if(kindCase_ == 1)
                return ((Integer)kind_).intValue();
            else
                return 0;
        }

        public Builder setNullValueValue(int value)
        {
            kindCase_ = 1;
            kind_ = Integer.valueOf(value);
            onChanged();
            return this;
        }

        public NullValue getNullValue()
        {
            if(kindCase_ == 1)
            {
                NullValue result = NullValue.valueOf(((Integer)kind_).intValue());
                return result != null ? result : NullValue.UNRECOGNIZED;
            } else
            {
                return NullValue.NULL_VALUE;
            }
        }

        public Builder setNullValue(NullValue value)
        {
            if(value == null)
            {
                throw new NullPointerException();
            } else
            {
                kindCase_ = 1;
                kind_ = Integer.valueOf(value.getNumber());
                onChanged();
                return this;
            }
        }

        public Builder clearNullValue()
        {
            if(kindCase_ == 1)
            {
                kindCase_ = 0;
                kind_ = null;
                onChanged();
            }
            return this;
        }

        public boolean hasNumberValue()
        {
            return kindCase_ == 2;
        }

        public double getNumberValue()
        {
            if(kindCase_ == 2)
                return ((Double)kind_).doubleValue();
            else
                return 0.0D;
        }

        public Builder setNumberValue(double value)
        {
            kindCase_ = 2;
            kind_ = Double.valueOf(value);
            onChanged();
            return this;
        }

        public Builder clearNumberValue()
        {
            if(kindCase_ == 2)
            {
                kindCase_ = 0;
                kind_ = null;
                onChanged();
            }
            return this;
        }

        public boolean hasStringValue()
        {
            return kindCase_ == 3;
        }

        public String getStringValue()
        {
            Object ref = "";
            if(kindCase_ == 3)
                ref = kind_;
            if(!(ref instanceof String))
            {
                ByteString bs = (ByteString)ref;
                String s = bs.toStringUtf8();
                if(kindCase_ == 3)
                    kind_ = s;
                return s;
            } else
            {
                return (String)ref;
            }
        }

        public ByteString getStringValueBytes()
        {
            Object ref = "";
            if(kindCase_ == 3)
                ref = kind_;
            if(ref instanceof String)
            {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                if(kindCase_ == 3)
                    kind_ = b;
                return b;
            } else
            {
                return (ByteString)ref;
            }
        }

        public Builder setStringValue(String value)
        {
            if(value == null)
            {
                throw new NullPointerException();
            } else
            {
                kindCase_ = 3;
                kind_ = value;
                onChanged();
                return this;
            }
        }

        public Builder clearStringValue()
        {
            if(kindCase_ == 3)
            {
                kindCase_ = 0;
                kind_ = null;
                onChanged();
            }
            return this;
        }

        public Builder setStringValueBytes(ByteString value)
        {
            if(value == null)
            {
                throw new NullPointerException();
            } else
            {
                AbstractMessageLite.checkByteStringIsUtf8(value);
                kindCase_ = 3;
                kind_ = value;
                onChanged();
                return this;
            }
        }

        public boolean hasBoolValue()
        {
            return kindCase_ == 4;
        }

        public boolean getBoolValue()
        {
            if(kindCase_ == 4)
                return ((Boolean)kind_).booleanValue();
            else
                return false;
        }

        public Builder setBoolValue(boolean value)
        {
            kindCase_ = 4;
            kind_ = Boolean.valueOf(value);
            onChanged();
            return this;
        }

        public Builder clearBoolValue()
        {
            if(kindCase_ == 4)
            {
                kindCase_ = 0;
                kind_ = null;
                onChanged();
            }
            return this;
        }

        public boolean hasStructValue()
        {
            return kindCase_ == 5;
        }

        public Struct getStructValue()
        {
            if(structValueBuilder_ == null)
                if(kindCase_ == 5)
                    return (Struct)kind_;
                else
                    return Struct.getDefaultInstance();
            if(kindCase_ == 5)
                return (Struct)structValueBuilder_.getMessage();
            else
                return Struct.getDefaultInstance();
        }

        public Builder setStructValue(Struct value)
        {
            if(structValueBuilder_ == null)
            {
                if(value == null)
                    throw new NullPointerException();
                kind_ = value;
                onChanged();
            } else
            {
                structValueBuilder_.setMessage(value);
            }
            kindCase_ = 5;
            return this;
        }

        public Builder setStructValue(Struct.Builder builderForValue)
        {
            if(structValueBuilder_ == null)
            {
                kind_ = builderForValue.build();
                onChanged();
            } else
            {
                structValueBuilder_.setMessage(builderForValue.build());
            }
            kindCase_ = 5;
            return this;
        }

        public Builder mergeStructValue(Struct value)
        {
            if(structValueBuilder_ == null)
            {
                if(kindCase_ == 5 && kind_ != Struct.getDefaultInstance())
                    kind_ = Struct.newBuilder((Struct)kind_).mergeFrom(value).buildPartial();
                else
                    kind_ = value;
                onChanged();
            } else
            if(kindCase_ == 5)
                structValueBuilder_.mergeFrom(value);
            else
                structValueBuilder_.setMessage(value);
            kindCase_ = 5;
            return this;
        }

        public Builder clearStructValue()
        {
            if(structValueBuilder_ == null)
            {
                if(kindCase_ == 5)
                {
                    kindCase_ = 0;
                    kind_ = null;
                    onChanged();
                }
            } else
            {
                if(kindCase_ == 5)
                {
                    kindCase_ = 0;
                    kind_ = null;
                }
                structValueBuilder_.clear();
            }
            return this;
        }

        public Struct.Builder getStructValueBuilder()
        {
            return (Struct.Builder)getStructValueFieldBuilder().getBuilder();
        }

        public StructOrBuilder getStructValueOrBuilder()
        {
            if(kindCase_ == 5 && structValueBuilder_ != null)
                return (StructOrBuilder)structValueBuilder_.getMessageOrBuilder();
            if(kindCase_ == 5)
                return (Struct)kind_;
            else
                return Struct.getDefaultInstance();
        }

        private SingleFieldBuilderV3 getStructValueFieldBuilder()
        {
            if(structValueBuilder_ == null)
            {
                if(kindCase_ != 5)
                    kind_ = Struct.getDefaultInstance();
                structValueBuilder_ = new SingleFieldBuilderV3((Struct)kind_, getParentForChildren(), isClean());
                kind_ = null;
            }
            kindCase_ = 5;
            onChanged();
            return structValueBuilder_;
        }

        public boolean hasListValue()
        {
            return kindCase_ == 6;
        }

        public ListValue getListValue()
        {
            if(listValueBuilder_ == null)
                if(kindCase_ == 6)
                    return (ListValue)kind_;
                else
                    return ListValue.getDefaultInstance();
            if(kindCase_ == 6)
                return (ListValue)listValueBuilder_.getMessage();
            else
                return ListValue.getDefaultInstance();
        }

        public Builder setListValue(ListValue value)
        {
            if(listValueBuilder_ == null)
            {
                if(value == null)
                    throw new NullPointerException();
                kind_ = value;
                onChanged();
            } else
            {
                listValueBuilder_.setMessage(value);
            }
            kindCase_ = 6;
            return this;
        }

        public Builder setListValue(ListValue.Builder builderForValue)
        {
            if(listValueBuilder_ == null)
            {
                kind_ = builderForValue.build();
                onChanged();
            } else
            {
                listValueBuilder_.setMessage(builderForValue.build());
            }
            kindCase_ = 6;
            return this;
        }

        public Builder mergeListValue(ListValue value)
        {
            if(listValueBuilder_ == null)
            {
                if(kindCase_ == 6 && kind_ != ListValue.getDefaultInstance())
                    kind_ = ListValue.newBuilder((ListValue)kind_).mergeFrom(value).buildPartial();
                else
                    kind_ = value;
                onChanged();
            } else
            if(kindCase_ == 6)
                listValueBuilder_.mergeFrom(value);
            else
                listValueBuilder_.setMessage(value);
            kindCase_ = 6;
            return this;
        }

        public Builder clearListValue()
        {
            if(listValueBuilder_ == null)
            {
                if(kindCase_ == 6)
                {
                    kindCase_ = 0;
                    kind_ = null;
                    onChanged();
                }
            } else
            {
                if(kindCase_ == 6)
                {
                    kindCase_ = 0;
                    kind_ = null;
                }
                listValueBuilder_.clear();
            }
            return this;
        }

        public ListValue.Builder getListValueBuilder()
        {
            return (ListValue.Builder)getListValueFieldBuilder().getBuilder();
        }

        public ListValueOrBuilder getListValueOrBuilder()
        {
            if(kindCase_ == 6 && listValueBuilder_ != null)
                return (ListValueOrBuilder)listValueBuilder_.getMessageOrBuilder();
            if(kindCase_ == 6)
                return (ListValue)kind_;
            else
                return ListValue.getDefaultInstance();
        }

        private SingleFieldBuilderV3 getListValueFieldBuilder()
        {
            if(listValueBuilder_ == null)
            {
                if(kindCase_ != 6)
                    kind_ = ListValue.getDefaultInstance();
                listValueBuilder_ = new SingleFieldBuilderV3((ListValue)kind_, getParentForChildren(), isClean());
                kind_ = null;
            }
            kindCase_ = 6;
            onChanged();
            return listValueBuilder_;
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

        private int kindCase_;
        private Object kind_;
        private SingleFieldBuilderV3 structValueBuilder_;
        private SingleFieldBuilderV3 listValueBuilder_;

        private Builder()
        {
            kindCase_ = 0;
        }

        private Builder(GeneratedMessageV3.BuilderParent parent)
        {
            super(parent);
            kindCase_ = 0;
        }


    }

    public static final class KindCase extends Enum
        implements Internal.EnumLite, AbstractMessageLite.InternalOneOfEnum
    {

        public static KindCase[] values()
        {
            return (KindCase[])$VALUES.clone();
        }

        public static KindCase valueOf(String name)
        {
            return (KindCase)Enum.valueOf(com/google/protobuf/Value$KindCase, name);
        }

        /**
         * @deprecated Method valueOf is deprecated
         */

        public static KindCase valueOf(int value)
        {
            return forNumber(value);
        }

        public static KindCase forNumber(int value)
        {
            switch(value)
            {
            case 1: // '\001'
                return NULL_VALUE;

            case 2: // '\002'
                return NUMBER_VALUE;

            case 3: // '\003'
                return STRING_VALUE;

            case 4: // '\004'
                return BOOL_VALUE;

            case 5: // '\005'
                return STRUCT_VALUE;

            case 6: // '\006'
                return LIST_VALUE;

            case 0: // '\0'
                return KIND_NOT_SET;
            }
            return null;
        }

        public int getNumber()
        {
            return value;
        }

        public static final KindCase NULL_VALUE;
        public static final KindCase NUMBER_VALUE;
        public static final KindCase STRING_VALUE;
        public static final KindCase BOOL_VALUE;
        public static final KindCase STRUCT_VALUE;
        public static final KindCase LIST_VALUE;
        public static final KindCase KIND_NOT_SET;
        private final int value;
        private static final KindCase $VALUES[];

        static 
        {
            NULL_VALUE = new KindCase("NULL_VALUE", 0, 1);
            NUMBER_VALUE = new KindCase("NUMBER_VALUE", 1, 2);
            STRING_VALUE = new KindCase("STRING_VALUE", 2, 3);
            BOOL_VALUE = new KindCase("BOOL_VALUE", 3, 4);
            STRUCT_VALUE = new KindCase("STRUCT_VALUE", 4, 5);
            LIST_VALUE = new KindCase("LIST_VALUE", 5, 6);
            KIND_NOT_SET = new KindCase("KIND_NOT_SET", 6, 0);
            $VALUES = (new KindCase[] {
                NULL_VALUE, NUMBER_VALUE, STRING_VALUE, BOOL_VALUE, STRUCT_VALUE, LIST_VALUE, KIND_NOT_SET
            });
        }

        private KindCase(String s, int i, int value)
        {
            super(s, i);
            this.value = value;
        }
    }


    private Value(GeneratedMessageV3.Builder builder)
    {
        super(builder);
        kindCase_ = 0;
        memoizedIsInitialized = -1;
    }

    private Value()
    {
        kindCase_ = 0;
        memoizedIsInitialized = -1;
    }

    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unused)
    {
        return new Value();
    }

    public final UnknownFieldSet getUnknownFields()
    {
        return unknownFields;
    }

    public static final Descriptors.Descriptor getDescriptor()
    {
        return StructProto.internal_static_google_protobuf_Value_descriptor;
    }

    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
    {
        return StructProto.internal_static_google_protobuf_Value_fieldAccessorTable.ensureFieldAccessorsInitialized(com/google/protobuf/Value, com/google/protobuf/Value$Builder);
    }

    public KindCase getKindCase()
    {
        return KindCase.forNumber(kindCase_);
    }

    public boolean hasNullValue()
    {
        return kindCase_ == 1;
    }

    public int getNullValueValue()
    {
        if(kindCase_ == 1)
            return ((Integer)kind_).intValue();
        else
            return 0;
    }

    public NullValue getNullValue()
    {
        if(kindCase_ == 1)
        {
            NullValue result = NullValue.valueOf(((Integer)kind_).intValue());
            return result != null ? result : NullValue.UNRECOGNIZED;
        } else
        {
            return NullValue.NULL_VALUE;
        }
    }

    public boolean hasNumberValue()
    {
        return kindCase_ == 2;
    }

    public double getNumberValue()
    {
        if(kindCase_ == 2)
            return ((Double)kind_).doubleValue();
        else
            return 0.0D;
    }

    public boolean hasStringValue()
    {
        return kindCase_ == 3;
    }

    public String getStringValue()
    {
        Object ref = "";
        if(kindCase_ == 3)
            ref = kind_;
        if(ref instanceof String)
            return (String)ref;
        ByteString bs = (ByteString)ref;
        String s = bs.toStringUtf8();
        if(kindCase_ == 3)
            kind_ = s;
        return s;
    }

    public ByteString getStringValueBytes()
    {
        Object ref = "";
        if(kindCase_ == 3)
            ref = kind_;
        if(ref instanceof String)
        {
            ByteString b = ByteString.copyFromUtf8((String)ref);
            if(kindCase_ == 3)
                kind_ = b;
            return b;
        } else
        {
            return (ByteString)ref;
        }
    }

    public boolean hasBoolValue()
    {
        return kindCase_ == 4;
    }

    public boolean getBoolValue()
    {
        if(kindCase_ == 4)
            return ((Boolean)kind_).booleanValue();
        else
            return false;
    }

    public boolean hasStructValue()
    {
        return kindCase_ == 5;
    }

    public Struct getStructValue()
    {
        if(kindCase_ == 5)
            return (Struct)kind_;
        else
            return Struct.getDefaultInstance();
    }

    public StructOrBuilder getStructValueOrBuilder()
    {
        if(kindCase_ == 5)
            return (Struct)kind_;
        else
            return Struct.getDefaultInstance();
    }

    public boolean hasListValue()
    {
        return kindCase_ == 6;
    }

    public ListValue getListValue()
    {
        if(kindCase_ == 6)
            return (ListValue)kind_;
        else
            return ListValue.getDefaultInstance();
    }

    public ListValueOrBuilder getListValueOrBuilder()
    {
        if(kindCase_ == 6)
            return (ListValue)kind_;
        else
            return ListValue.getDefaultInstance();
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
        if(kindCase_ == 1)
            output.writeEnum(1, ((Integer)kind_).intValue());
        if(kindCase_ == 2)
            output.writeDouble(2, ((Double)kind_).doubleValue());
        if(kindCase_ == 3)
            GeneratedMessageV3.writeString(output, 3, kind_);
        if(kindCase_ == 4)
            output.writeBool(4, ((Boolean)kind_).booleanValue());
        if(kindCase_ == 5)
            output.writeMessage(5, (Struct)kind_);
        if(kindCase_ == 6)
            output.writeMessage(6, (ListValue)kind_);
        getUnknownFields().writeTo(output);
    }

    public int getSerializedSize()
    {
        int size = memoizedSize;
        if(size != -1)
            return size;
        size = 0;
        if(kindCase_ == 1)
            size += CodedOutputStream.computeEnumSize(1, ((Integer)kind_).intValue());
        if(kindCase_ == 2)
            size += CodedOutputStream.computeDoubleSize(2, ((Double)kind_).doubleValue());
        if(kindCase_ == 3)
            size += GeneratedMessageV3.computeStringSize(3, kind_);
        if(kindCase_ == 4)
            size += CodedOutputStream.computeBoolSize(4, ((Boolean)kind_).booleanValue());
        if(kindCase_ == 5)
            size += CodedOutputStream.computeMessageSize(5, (Struct)kind_);
        if(kindCase_ == 6)
            size += CodedOutputStream.computeMessageSize(6, (ListValue)kind_);
        size += getUnknownFields().getSerializedSize();
        memoizedSize = size;
        return size;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof Value))
            return super.equals(obj);
        Value other = (Value)obj;
        if(!getKindCase().equals(other.getKindCase()))
            return false;
        switch(kindCase_)
        {
        case 1: // '\001'
            if(getNullValueValue() != other.getNullValueValue())
                return false;
            break;

        case 2: // '\002'
            if(Double.doubleToLongBits(getNumberValue()) != Double.doubleToLongBits(other.getNumberValue()))
                return false;
            break;

        case 3: // '\003'
            if(!getStringValue().equals(other.getStringValue()))
                return false;
            break;

        case 4: // '\004'
            if(getBoolValue() != other.getBoolValue())
                return false;
            break;

        case 5: // '\005'
            if(!getStructValue().equals(other.getStructValue()))
                return false;
            break;

        case 6: // '\006'
            if(!getListValue().equals(other.getListValue()))
                return false;
            break;
        }
        return getUnknownFields().equals(other.getUnknownFields());
    }

    public int hashCode()
    {
        if(memoizedHashCode != 0)
            return memoizedHashCode;
        int hash = 41;
        hash = 19 * hash + getDescriptor().hashCode();
        switch(kindCase_)
        {
        case 1: // '\001'
            hash = 37 * hash + 1;
            hash = 53 * hash + getNullValueValue();
            break;

        case 2: // '\002'
            hash = 37 * hash + 2;
            hash = 53 * hash + Internal.hashLong(Double.doubleToLongBits(getNumberValue()));
            break;

        case 3: // '\003'
            hash = 37 * hash + 3;
            hash = 53 * hash + getStringValue().hashCode();
            break;

        case 4: // '\004'
            hash = 37 * hash + 4;
            hash = 53 * hash + Internal.hashBoolean(getBoolValue());
            break;

        case 5: // '\005'
            hash = 37 * hash + 5;
            hash = 53 * hash + getStructValue().hashCode();
            break;

        case 6: // '\006'
            hash = 37 * hash + 6;
            hash = 53 * hash + getListValue().hashCode();
            break;
        }
        hash = 29 * hash + getUnknownFields().hashCode();
        memoizedHashCode = hash;
        return hash;
    }

    public static Value parseFrom(ByteBuffer data)
        throws InvalidProtocolBufferException
    {
        return (Value)PARSER.parseFrom(data);
    }

    public static Value parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (Value)PARSER.parseFrom(data, extensionRegistry);
    }

    public static Value parseFrom(ByteString data)
        throws InvalidProtocolBufferException
    {
        return (Value)PARSER.parseFrom(data);
    }

    public static Value parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (Value)PARSER.parseFrom(data, extensionRegistry);
    }

    public static Value parseFrom(byte data[])
        throws InvalidProtocolBufferException
    {
        return (Value)PARSER.parseFrom(data);
    }

    public static Value parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (Value)PARSER.parseFrom(data, extensionRegistry);
    }

    public static Value parseFrom(InputStream input)
        throws IOException
    {
        return (Value)GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static Value parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (Value)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    public static Value parseDelimitedFrom(InputStream input)
        throws IOException
    {
        return (Value)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
    }

    public static Value parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (Value)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
    }

    public static Value parseFrom(CodedInputStream input)
        throws IOException
    {
        return (Value)GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static Value parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (Value)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    public Builder newBuilderForType()
    {
        return newBuilder();
    }

    public static Builder newBuilder()
    {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(Value prototype)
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

    public static Value getDefaultInstance()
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

    public Value getDefaultInstanceForType()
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
    private int kindCase_;
    private Object kind_;
    public static final int NULL_VALUE_FIELD_NUMBER = 1;
    public static final int NUMBER_VALUE_FIELD_NUMBER = 2;
    public static final int STRING_VALUE_FIELD_NUMBER = 3;
    public static final int BOOL_VALUE_FIELD_NUMBER = 4;
    public static final int STRUCT_VALUE_FIELD_NUMBER = 5;
    public static final int LIST_VALUE_FIELD_NUMBER = 6;
    private byte memoizedIsInitialized;
    private static final Value DEFAULT_INSTANCE = new Value();
    private static final Parser PARSER = new AbstractParser() {

        public Value parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            Builder builder = Value.newBuilder();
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
