// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Api.java

package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.*;

// Referenced classes of package com.google.protobuf:
//            GeneratedMessageV3, ByteString, Method, MethodOrBuilder, 
//            Option, OptionOrBuilder, Mixin, MixinOrBuilder, 
//            MessageLite, ApiOrBuilder, SourceContext, Syntax, 
//            InvalidProtocolBufferException, ApiProto, CodedOutputStream, UnknownFieldSet, 
//            Parser, Descriptors, Message, SourceContextOrBuilder, 
//            ExtensionRegistryLite, CodedInputStream, RepeatedFieldBuilderV3, SingleFieldBuilderV3, 
//            AbstractMessageLite, AbstractMessage, AbstractParser, UninitializedMessageException

public final class Api extends GeneratedMessageV3
    implements ApiOrBuilder
{
    public static final class Builder extends GeneratedMessageV3.Builder
        implements ApiOrBuilder
    {

        public static final Descriptors.Descriptor getDescriptor()
        {
            return ApiProto.internal_static_google_protobuf_Api_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
        {
            return ApiProto.internal_static_google_protobuf_Api_fieldAccessorTable.ensureFieldAccessorsInitialized(com/google/protobuf/Api, com/google/protobuf/Api$Builder);
        }

        public Builder clear()
        {
            super.clear();
            name_ = "";
            if(methodsBuilder_ == null)
            {
                methods_ = Collections.emptyList();
            } else
            {
                methods_ = null;
                methodsBuilder_.clear();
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
            version_ = "";
            if(sourceContextBuilder_ == null)
            {
                sourceContext_ = null;
            } else
            {
                sourceContext_ = null;
                sourceContextBuilder_ = null;
            }
            if(mixinsBuilder_ == null)
            {
                mixins_ = Collections.emptyList();
            } else
            {
                mixins_ = null;
                mixinsBuilder_.clear();
            }
            bitField0_ = bitField0_ & -5;
            syntax_ = 0;
            return this;
        }

        public Descriptors.Descriptor getDescriptorForType()
        {
            return ApiProto.internal_static_google_protobuf_Api_descriptor;
        }

        public Api getDefaultInstanceForType()
        {
            return Api.getDefaultInstance();
        }

        public Api build()
        {
            Api result = buildPartial();
            if(!result.isInitialized())
                throw newUninitializedMessageException(result);
            else
                return result;
        }

        public Api buildPartial()
        {
            Api result = new Api(this);
            int from_bitField0_ = bitField0_;
            result.name_ = name_;
            if(methodsBuilder_ == null)
            {
                if((bitField0_ & 1) != 0)
                {
                    methods_ = Collections.unmodifiableList(methods_);
                    bitField0_ = bitField0_ & -2;
                }
                result.methods_ = methods_;
            } else
            {
                result.methods_ = methodsBuilder_.build();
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
            result.version_ = version_;
            if(sourceContextBuilder_ == null)
                result.sourceContext_ = sourceContext_;
            else
                result.sourceContext_ = (SourceContext)sourceContextBuilder_.build();
            if(mixinsBuilder_ == null)
            {
                if((bitField0_ & 4) != 0)
                {
                    mixins_ = Collections.unmodifiableList(mixins_);
                    bitField0_ = bitField0_ & -5;
                }
                result.mixins_ = mixins_;
            } else
            {
                result.mixins_ = mixinsBuilder_.build();
            }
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
            if(other instanceof Api)
            {
                return mergeFrom((Api)other);
            } else
            {
                super.mergeFrom(other);
                return this;
            }
        }

        public Builder mergeFrom(Api other)
        {
            if(other == Api.getDefaultInstance())
                return this;
            if(!other.getName().isEmpty())
            {
                name_ = other.name_;
                onChanged();
            }
            if(methodsBuilder_ == null)
            {
                if(!other.methods_.isEmpty())
                {
                    if(methods_.isEmpty())
                    {
                        methods_ = other.methods_;
                        bitField0_ = bitField0_ & -2;
                    } else
                    {
                        ensureMethodsIsMutable();
                        methods_.addAll(other.methods_);
                    }
                    onChanged();
                }
            } else
            if(!other.methods_.isEmpty())
                if(methodsBuilder_.isEmpty())
                {
                    methodsBuilder_.dispose();
                    methodsBuilder_ = null;
                    methods_ = other.methods_;
                    bitField0_ = bitField0_ & -2;
                    methodsBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getMethodsFieldBuilder() : null;
                } else
                {
                    methodsBuilder_.addAllMessages(other.methods_);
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
            if(!other.getVersion().isEmpty())
            {
                version_ = other.version_;
                onChanged();
            }
            if(other.hasSourceContext())
                mergeSourceContext(other.getSourceContext());
            if(mixinsBuilder_ == null)
            {
                if(!other.mixins_.isEmpty())
                {
                    if(mixins_.isEmpty())
                    {
                        mixins_ = other.mixins_;
                        bitField0_ = bitField0_ & -5;
                    } else
                    {
                        ensureMixinsIsMutable();
                        mixins_.addAll(other.mixins_);
                    }
                    onChanged();
                }
            } else
            if(!other.mixins_.isEmpty())
                if(mixinsBuilder_.isEmpty())
                {
                    mixinsBuilder_.dispose();
                    mixinsBuilder_ = null;
                    mixins_ = other.mixins_;
                    bitField0_ = bitField0_ & -5;
                    mixinsBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getMixinsFieldBuilder() : null;
                } else
                {
                    mixinsBuilder_.addAllMessages(other.mixins_);
                }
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
                        Method m = (Method)input.readMessage(Method.parser(), extensionRegistry);
                        if(methodsBuilder_ == null)
                        {
                            ensureMethodsIsMutable();
                            methods_.add(m);
                        } else
                        {
                            methodsBuilder_.addMessage(m);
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
                        version_ = input.readStringRequireUtf8();
                        break;
                    }

                    case 42: // '*'
                    {
                        input.readMessage(getSourceContextFieldBuilder().getBuilder(), extensionRegistry);
                        break;
                    }

                    case 50: // '2'
                    {
                        Mixin m = (Mixin)input.readMessage(Mixin.parser(), extensionRegistry);
                        if(mixinsBuilder_ == null)
                        {
                            ensureMixinsIsMutable();
                            mixins_.add(m);
                        } else
                        {
                            mixinsBuilder_.addMessage(m);
                        }
                        break;
                    }

                    case 56: // '8'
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
            break MISSING_BLOCK_LABEL_347;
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
            name_ = Api.getDefaultInstance().getName();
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

        private void ensureMethodsIsMutable()
        {
            if((bitField0_ & 1) == 0)
            {
                methods_ = new ArrayList(methods_);
                bitField0_ |= 1;
            }
        }

        public List getMethodsList()
        {
            if(methodsBuilder_ == null)
                return Collections.unmodifiableList(methods_);
            else
                return methodsBuilder_.getMessageList();
        }

        public int getMethodsCount()
        {
            if(methodsBuilder_ == null)
                return methods_.size();
            else
                return methodsBuilder_.getCount();
        }

        public Method getMethods(int index)
        {
            if(methodsBuilder_ == null)
                return (Method)methods_.get(index);
            else
                return (Method)methodsBuilder_.getMessage(index);
        }

        public Builder setMethods(int index, Method value)
        {
            if(methodsBuilder_ == null)
            {
                if(value == null)
                    throw new NullPointerException();
                ensureMethodsIsMutable();
                methods_.set(index, value);
                onChanged();
            } else
            {
                methodsBuilder_.setMessage(index, value);
            }
            return this;
        }

        public Builder setMethods(int index, Method.Builder builderForValue)
        {
            if(methodsBuilder_ == null)
            {
                ensureMethodsIsMutable();
                methods_.set(index, builderForValue.build());
                onChanged();
            } else
            {
                methodsBuilder_.setMessage(index, builderForValue.build());
            }
            return this;
        }

        public Builder addMethods(Method value)
        {
            if(methodsBuilder_ == null)
            {
                if(value == null)
                    throw new NullPointerException();
                ensureMethodsIsMutable();
                methods_.add(value);
                onChanged();
            } else
            {
                methodsBuilder_.addMessage(value);
            }
            return this;
        }

        public Builder addMethods(int index, Method value)
        {
            if(methodsBuilder_ == null)
            {
                if(value == null)
                    throw new NullPointerException();
                ensureMethodsIsMutable();
                methods_.add(index, value);
                onChanged();
            } else
            {
                methodsBuilder_.addMessage(index, value);
            }
            return this;
        }

        public Builder addMethods(Method.Builder builderForValue)
        {
            if(methodsBuilder_ == null)
            {
                ensureMethodsIsMutable();
                methods_.add(builderForValue.build());
                onChanged();
            } else
            {
                methodsBuilder_.addMessage(builderForValue.build());
            }
            return this;
        }

        public Builder addMethods(int index, Method.Builder builderForValue)
        {
            if(methodsBuilder_ == null)
            {
                ensureMethodsIsMutable();
                methods_.add(index, builderForValue.build());
                onChanged();
            } else
            {
                methodsBuilder_.addMessage(index, builderForValue.build());
            }
            return this;
        }

        public Builder addAllMethods(Iterable values)
        {
            if(methodsBuilder_ == null)
            {
                ensureMethodsIsMutable();
                AbstractMessageLite.Builder.addAll(values, methods_);
                onChanged();
            } else
            {
                methodsBuilder_.addAllMessages(values);
            }
            return this;
        }

        public Builder clearMethods()
        {
            if(methodsBuilder_ == null)
            {
                methods_ = Collections.emptyList();
                bitField0_ = bitField0_ & -2;
                onChanged();
            } else
            {
                methodsBuilder_.clear();
            }
            return this;
        }

        public Builder removeMethods(int index)
        {
            if(methodsBuilder_ == null)
            {
                ensureMethodsIsMutable();
                methods_.remove(index);
                onChanged();
            } else
            {
                methodsBuilder_.remove(index);
            }
            return this;
        }

        public Method.Builder getMethodsBuilder(int index)
        {
            return (Method.Builder)getMethodsFieldBuilder().getBuilder(index);
        }

        public MethodOrBuilder getMethodsOrBuilder(int index)
        {
            if(methodsBuilder_ == null)
                return (MethodOrBuilder)methods_.get(index);
            else
                return (MethodOrBuilder)methodsBuilder_.getMessageOrBuilder(index);
        }

        public List getMethodsOrBuilderList()
        {
            if(methodsBuilder_ != null)
                return methodsBuilder_.getMessageOrBuilderList();
            else
                return Collections.unmodifiableList(methods_);
        }

        public Method.Builder addMethodsBuilder()
        {
            return (Method.Builder)getMethodsFieldBuilder().addBuilder(Method.getDefaultInstance());
        }

        public Method.Builder addMethodsBuilder(int index)
        {
            return (Method.Builder)getMethodsFieldBuilder().addBuilder(index, Method.getDefaultInstance());
        }

        public List getMethodsBuilderList()
        {
            return getMethodsFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3 getMethodsFieldBuilder()
        {
            if(methodsBuilder_ == null)
            {
                methodsBuilder_ = new RepeatedFieldBuilderV3(methods_, (bitField0_ & 1) != 0, getParentForChildren(), isClean());
                methods_ = null;
            }
            return methodsBuilder_;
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

        public String getVersion()
        {
            Object ref = version_;
            if(!(ref instanceof String))
            {
                ByteString bs = (ByteString)ref;
                String s = bs.toStringUtf8();
                version_ = s;
                return s;
            } else
            {
                return (String)ref;
            }
        }

        public ByteString getVersionBytes()
        {
            Object ref = version_;
            if(ref instanceof String)
            {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                version_ = b;
                return b;
            } else
            {
                return (ByteString)ref;
            }
        }

        public Builder setVersion(String value)
        {
            if(value == null)
            {
                throw new NullPointerException();
            } else
            {
                version_ = value;
                onChanged();
                return this;
            }
        }

        public Builder clearVersion()
        {
            version_ = Api.getDefaultInstance().getVersion();
            onChanged();
            return this;
        }

        public Builder setVersionBytes(ByteString value)
        {
            if(value == null)
            {
                throw new NullPointerException();
            } else
            {
                AbstractMessageLite.checkByteStringIsUtf8(value);
                version_ = value;
                onChanged();
                return this;
            }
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

        private void ensureMixinsIsMutable()
        {
            if((bitField0_ & 4) == 0)
            {
                mixins_ = new ArrayList(mixins_);
                bitField0_ |= 4;
            }
        }

        public List getMixinsList()
        {
            if(mixinsBuilder_ == null)
                return Collections.unmodifiableList(mixins_);
            else
                return mixinsBuilder_.getMessageList();
        }

        public int getMixinsCount()
        {
            if(mixinsBuilder_ == null)
                return mixins_.size();
            else
                return mixinsBuilder_.getCount();
        }

        public Mixin getMixins(int index)
        {
            if(mixinsBuilder_ == null)
                return (Mixin)mixins_.get(index);
            else
                return (Mixin)mixinsBuilder_.getMessage(index);
        }

        public Builder setMixins(int index, Mixin value)
        {
            if(mixinsBuilder_ == null)
            {
                if(value == null)
                    throw new NullPointerException();
                ensureMixinsIsMutable();
                mixins_.set(index, value);
                onChanged();
            } else
            {
                mixinsBuilder_.setMessage(index, value);
            }
            return this;
        }

        public Builder setMixins(int index, Mixin.Builder builderForValue)
        {
            if(mixinsBuilder_ == null)
            {
                ensureMixinsIsMutable();
                mixins_.set(index, builderForValue.build());
                onChanged();
            } else
            {
                mixinsBuilder_.setMessage(index, builderForValue.build());
            }
            return this;
        }

        public Builder addMixins(Mixin value)
        {
            if(mixinsBuilder_ == null)
            {
                if(value == null)
                    throw new NullPointerException();
                ensureMixinsIsMutable();
                mixins_.add(value);
                onChanged();
            } else
            {
                mixinsBuilder_.addMessage(value);
            }
            return this;
        }

        public Builder addMixins(int index, Mixin value)
        {
            if(mixinsBuilder_ == null)
            {
                if(value == null)
                    throw new NullPointerException();
                ensureMixinsIsMutable();
                mixins_.add(index, value);
                onChanged();
            } else
            {
                mixinsBuilder_.addMessage(index, value);
            }
            return this;
        }

        public Builder addMixins(Mixin.Builder builderForValue)
        {
            if(mixinsBuilder_ == null)
            {
                ensureMixinsIsMutable();
                mixins_.add(builderForValue.build());
                onChanged();
            } else
            {
                mixinsBuilder_.addMessage(builderForValue.build());
            }
            return this;
        }

        public Builder addMixins(int index, Mixin.Builder builderForValue)
        {
            if(mixinsBuilder_ == null)
            {
                ensureMixinsIsMutable();
                mixins_.add(index, builderForValue.build());
                onChanged();
            } else
            {
                mixinsBuilder_.addMessage(index, builderForValue.build());
            }
            return this;
        }

        public Builder addAllMixins(Iterable values)
        {
            if(mixinsBuilder_ == null)
            {
                ensureMixinsIsMutable();
                AbstractMessageLite.Builder.addAll(values, mixins_);
                onChanged();
            } else
            {
                mixinsBuilder_.addAllMessages(values);
            }
            return this;
        }

        public Builder clearMixins()
        {
            if(mixinsBuilder_ == null)
            {
                mixins_ = Collections.emptyList();
                bitField0_ = bitField0_ & -5;
                onChanged();
            } else
            {
                mixinsBuilder_.clear();
            }
            return this;
        }

        public Builder removeMixins(int index)
        {
            if(mixinsBuilder_ == null)
            {
                ensureMixinsIsMutable();
                mixins_.remove(index);
                onChanged();
            } else
            {
                mixinsBuilder_.remove(index);
            }
            return this;
        }

        public Mixin.Builder getMixinsBuilder(int index)
        {
            return (Mixin.Builder)getMixinsFieldBuilder().getBuilder(index);
        }

        public MixinOrBuilder getMixinsOrBuilder(int index)
        {
            if(mixinsBuilder_ == null)
                return (MixinOrBuilder)mixins_.get(index);
            else
                return (MixinOrBuilder)mixinsBuilder_.getMessageOrBuilder(index);
        }

        public List getMixinsOrBuilderList()
        {
            if(mixinsBuilder_ != null)
                return mixinsBuilder_.getMessageOrBuilderList();
            else
                return Collections.unmodifiableList(mixins_);
        }

        public Mixin.Builder addMixinsBuilder()
        {
            return (Mixin.Builder)getMixinsFieldBuilder().addBuilder(Mixin.getDefaultInstance());
        }

        public Mixin.Builder addMixinsBuilder(int index)
        {
            return (Mixin.Builder)getMixinsFieldBuilder().addBuilder(index, Mixin.getDefaultInstance());
        }

        public List getMixinsBuilderList()
        {
            return getMixinsFieldBuilder().getBuilderList();
        }

        private RepeatedFieldBuilderV3 getMixinsFieldBuilder()
        {
            if(mixinsBuilder_ == null)
            {
                mixinsBuilder_ = new RepeatedFieldBuilderV3(mixins_, (bitField0_ & 4) != 0, getParentForChildren(), isClean());
                mixins_ = null;
            }
            return mixinsBuilder_;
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
        private List methods_;
        private RepeatedFieldBuilderV3 methodsBuilder_;
        private List options_;
        private RepeatedFieldBuilderV3 optionsBuilder_;
        private Object version_;
        private SourceContext sourceContext_;
        private SingleFieldBuilderV3 sourceContextBuilder_;
        private List mixins_;
        private RepeatedFieldBuilderV3 mixinsBuilder_;
        private int syntax_;

        private Builder()
        {
            name_ = "";
            methods_ = Collections.emptyList();
            options_ = Collections.emptyList();
            version_ = "";
            mixins_ = Collections.emptyList();
            syntax_ = 0;
        }

        private Builder(GeneratedMessageV3.BuilderParent parent)
        {
            super(parent);
            name_ = "";
            methods_ = Collections.emptyList();
            options_ = Collections.emptyList();
            version_ = "";
            mixins_ = Collections.emptyList();
            syntax_ = 0;
        }


    }


    private Api(GeneratedMessageV3.Builder builder)
    {
        super(builder);
        memoizedIsInitialized = -1;
    }

    private Api()
    {
        memoizedIsInitialized = -1;
        name_ = "";
        methods_ = Collections.emptyList();
        options_ = Collections.emptyList();
        version_ = "";
        mixins_ = Collections.emptyList();
        syntax_ = 0;
    }

    protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unused)
    {
        return new Api();
    }

    public final UnknownFieldSet getUnknownFields()
    {
        return unknownFields;
    }

    public static final Descriptors.Descriptor getDescriptor()
    {
        return ApiProto.internal_static_google_protobuf_Api_descriptor;
    }

    protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable()
    {
        return ApiProto.internal_static_google_protobuf_Api_fieldAccessorTable.ensureFieldAccessorsInitialized(com/google/protobuf/Api, com/google/protobuf/Api$Builder);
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

    public List getMethodsList()
    {
        return methods_;
    }

    public List getMethodsOrBuilderList()
    {
        return methods_;
    }

    public int getMethodsCount()
    {
        return methods_.size();
    }

    public Method getMethods(int index)
    {
        return (Method)methods_.get(index);
    }

    public MethodOrBuilder getMethodsOrBuilder(int index)
    {
        return (MethodOrBuilder)methods_.get(index);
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

    public String getVersion()
    {
        Object ref = version_;
        if(ref instanceof String)
        {
            return (String)ref;
        } else
        {
            ByteString bs = (ByteString)ref;
            String s = bs.toStringUtf8();
            version_ = s;
            return s;
        }
    }

    public ByteString getVersionBytes()
    {
        Object ref = version_;
        if(ref instanceof String)
        {
            ByteString b = ByteString.copyFromUtf8((String)ref);
            version_ = b;
            return b;
        } else
        {
            return (ByteString)ref;
        }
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

    public List getMixinsList()
    {
        return mixins_;
    }

    public List getMixinsOrBuilderList()
    {
        return mixins_;
    }

    public int getMixinsCount()
    {
        return mixins_.size();
    }

    public Mixin getMixins(int index)
    {
        return (Mixin)mixins_.get(index);
    }

    public MixinOrBuilder getMixinsOrBuilder(int index)
    {
        return (MixinOrBuilder)mixins_.get(index);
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
        for(int i = 0; i < methods_.size(); i++)
            output.writeMessage(2, (MessageLite)methods_.get(i));

        for(int i = 0; i < options_.size(); i++)
            output.writeMessage(3, (MessageLite)options_.get(i));

        if(!GeneratedMessageV3.isStringEmpty(version_))
            GeneratedMessageV3.writeString(output, 4, version_);
        if(sourceContext_ != null)
            output.writeMessage(5, getSourceContext());
        for(int i = 0; i < mixins_.size(); i++)
            output.writeMessage(6, (MessageLite)mixins_.get(i));

        if(syntax_ != Syntax.SYNTAX_PROTO2.getNumber())
            output.writeEnum(7, syntax_);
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
        for(int i = 0; i < methods_.size(); i++)
            size += CodedOutputStream.computeMessageSize(2, (MessageLite)methods_.get(i));

        for(int i = 0; i < options_.size(); i++)
            size += CodedOutputStream.computeMessageSize(3, (MessageLite)options_.get(i));

        if(!GeneratedMessageV3.isStringEmpty(version_))
            size += GeneratedMessageV3.computeStringSize(4, version_);
        if(sourceContext_ != null)
            size += CodedOutputStream.computeMessageSize(5, getSourceContext());
        for(int i = 0; i < mixins_.size(); i++)
            size += CodedOutputStream.computeMessageSize(6, (MessageLite)mixins_.get(i));

        if(syntax_ != Syntax.SYNTAX_PROTO2.getNumber())
            size += CodedOutputStream.computeEnumSize(7, syntax_);
        size += getUnknownFields().getSerializedSize();
        memoizedSize = size;
        return size;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof Api))
            return super.equals(obj);
        Api other = (Api)obj;
        if(!getName().equals(other.getName()))
            return false;
        if(!getMethodsList().equals(other.getMethodsList()))
            return false;
        if(!getOptionsList().equals(other.getOptionsList()))
            return false;
        if(!getVersion().equals(other.getVersion()))
            return false;
        if(hasSourceContext() != other.hasSourceContext())
            return false;
        if(hasSourceContext() && !getSourceContext().equals(other.getSourceContext()))
            return false;
        if(!getMixinsList().equals(other.getMixinsList()))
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
        if(getMethodsCount() > 0)
        {
            hash = 37 * hash + 2;
            hash = 53 * hash + getMethodsList().hashCode();
        }
        if(getOptionsCount() > 0)
        {
            hash = 37 * hash + 3;
            hash = 53 * hash + getOptionsList().hashCode();
        }
        hash = 37 * hash + 4;
        hash = 53 * hash + getVersion().hashCode();
        if(hasSourceContext())
        {
            hash = 37 * hash + 5;
            hash = 53 * hash + getSourceContext().hashCode();
        }
        if(getMixinsCount() > 0)
        {
            hash = 37 * hash + 6;
            hash = 53 * hash + getMixinsList().hashCode();
        }
        hash = 37 * hash + 7;
        hash = 53 * hash + syntax_;
        hash = 29 * hash + getUnknownFields().hashCode();
        memoizedHashCode = hash;
        return hash;
    }

    public static Api parseFrom(ByteBuffer data)
        throws InvalidProtocolBufferException
    {
        return (Api)PARSER.parseFrom(data);
    }

    public static Api parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (Api)PARSER.parseFrom(data, extensionRegistry);
    }

    public static Api parseFrom(ByteString data)
        throws InvalidProtocolBufferException
    {
        return (Api)PARSER.parseFrom(data);
    }

    public static Api parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (Api)PARSER.parseFrom(data, extensionRegistry);
    }

    public static Api parseFrom(byte data[])
        throws InvalidProtocolBufferException
    {
        return (Api)PARSER.parseFrom(data);
    }

    public static Api parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
        throws InvalidProtocolBufferException
    {
        return (Api)PARSER.parseFrom(data, extensionRegistry);
    }

    public static Api parseFrom(InputStream input)
        throws IOException
    {
        return (Api)GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static Api parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (Api)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    public static Api parseDelimitedFrom(InputStream input)
        throws IOException
    {
        return (Api)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
    }

    public static Api parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (Api)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
    }

    public static Api parseFrom(CodedInputStream input)
        throws IOException
    {
        return (Api)GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static Api parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
        throws IOException
    {
        return (Api)GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    public Builder newBuilderForType()
    {
        return newBuilder();
    }

    public static Builder newBuilder()
    {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(Api prototype)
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

    public static Api getDefaultInstance()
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

    public Api getDefaultInstanceForType()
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
    public static final int METHODS_FIELD_NUMBER = 2;
    private List methods_;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    private List options_;
    public static final int VERSION_FIELD_NUMBER = 4;
    private volatile Object version_;
    public static final int SOURCE_CONTEXT_FIELD_NUMBER = 5;
    private SourceContext sourceContext_;
    public static final int MIXINS_FIELD_NUMBER = 6;
    private List mixins_;
    public static final int SYNTAX_FIELD_NUMBER = 7;
    private int syntax_;
    private byte memoizedIsInitialized;
    private static final Api DEFAULT_INSTANCE = new Api();
    private static final Parser PARSER = new AbstractParser() {

        public Api parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            Builder builder = Api.newBuilder();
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
