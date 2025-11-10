// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Ic3Data.java

package soot.jimple.infoflow.android.iccta;

import com.google.protobuf.*;
import java.io.*;
import java.util.*;

// Referenced classes of package soot.jimple.infoflow.android.iccta:
//            App

public final class Ic3Data
{
    public static final class Application extends GeneratedMessage
        implements ApplicationOrBuilder
    {
        public static final class Builder extends com.google.protobuf.GeneratedMessage.Builder
            implements ApplicationOrBuilder
        {

            public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
            {
                return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_descriptor;
            }

            protected com.google.protobuf.GeneratedMessage.FieldAccessorTable internalGetFieldAccessorTable()
            {
                return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/jimple/infoflow/android/iccta/Ic3Data$Application, soot/jimple/infoflow/android/iccta/Ic3Data$Application$Builder);
            }

            private void maybeForceBuilderInitialization()
            {
                if(Builder)
                {
                    getPermissionsFieldBuilder();
                    getComponentsFieldBuilder();
                }
            }

            private static Builder create()
            {
                return new Builder();
            }

            public Builder clear()
            {
                super.clear();
                name_ = "";
                bitField0_ = bitField0_ & -2;
                version_ = 0;
                bitField0_ = bitField0_ & -3;
                if(permissionsBuilder_ == null)
                {
                    permissions_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -5;
                } else
                {
                    permissionsBuilder_.clear();
                }
                usedPermissions_ = LazyStringArrayList.EMPTY;
                bitField0_ = bitField0_ & -9;
                if(componentsBuilder_ == null)
                {
                    components_ = Collections.emptyList();
                    bitField0_ = bitField0_ & 0xffffffef;
                } else
                {
                    componentsBuilder_.clear();
                }
                analysisStart_ = 0L;
                bitField0_ = bitField0_ & 0xffffffdf;
                analysisEnd_ = 0L;
                bitField0_ = bitField0_ & 0xffffffbf;
                sample_ = "";
                bitField0_ = bitField0_ & 0xffffff7f;
                return this;
            }

            public Builder clone()
            {
                return create().mergeFrom(buildPartial());
            }

            public com.google.protobuf.Descriptors.Descriptor getDescriptorForType()
            {
                return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_descriptor;
            }

            public Application getDefaultInstanceForType()
            {
                return Application.getDefaultInstance();
            }

            public Application build()
            {
                Application result = buildPartial();
                if(!result.isInitialized())
                    throw newUninitializedMessageException(result);
                else
                    return result;
            }

            public Application buildPartial()
            {
                Application result = new Application(this);
                int from_bitField0_ = bitField0_;
                int to_bitField0_ = 0;
                if((from_bitField0_ & 1) == 1)
                    to_bitField0_ |= 1;
                result.name_ = name_;
                if((from_bitField0_ & 2) == 2)
                    to_bitField0_ |= 2;
                result.version_ = version_;
                if(permissionsBuilder_ == null)
                {
                    if((bitField0_ & 4) == 4)
                    {
                        permissions_ = Collections.unmodifiableList(permissions_);
                        bitField0_ = bitField0_ & -5;
                    }
                    result.permissions_ = permissions_;
                } else
                {
                    result.permissions_ = permissionsBuilder_.build();
                }
                if((bitField0_ & 8) == 8)
                {
                    usedPermissions_ = new UnmodifiableLazyStringList(usedPermissions_);
                    bitField0_ = bitField0_ & -9;
                }
                result.usedPermissions_ = usedPermissions_;
                if(componentsBuilder_ == null)
                {
                    if((bitField0_ & 0x10) == 16)
                    {
                        components_ = Collections.unmodifiableList(components_);
                        bitField0_ = bitField0_ & 0xffffffef;
                    }
                    result.components_ = components_;
                } else
                {
                    result.components_ = componentsBuilder_.build();
                }
                if((from_bitField0_ & 0x20) == 32)
                    to_bitField0_ |= 4;
                result.analysisStart_ = analysisStart_;
                if((from_bitField0_ & 0x40) == 64)
                    to_bitField0_ |= 8;
                result.analysisEnd_ = analysisEnd_;
                if((from_bitField0_ & 0x80) == 128)
                    to_bitField0_ |= 0x10;
                result.sample_ = sample_;
                result.bitField0_ = to_bitField0_;
                onBuilt();
                return result;
            }

            public Builder mergeFrom(Message other)
            {
                if(other instanceof Application)
                {
                    return mergeFrom((Application)other);
                } else
                {
                    super.mergeFrom(other);
                    return this;
                }
            }

            public Builder mergeFrom(Application other)
            {
                if(other == Application.getDefaultInstance())
                    return this;
                if(other.hasName())
                {
                    bitField0_ |= 1;
                    name_ = other.name_;
                    onChanged();
                }
                if(other.hasVersion())
                    setVersion(other.getVersion());
                if(permissionsBuilder_ == null)
                {
                    if(!other.permissions_.isEmpty())
                    {
                        if(permissions_.isEmpty())
                        {
                            permissions_ = other.permissions_;
                            bitField0_ = bitField0_ & -5;
                        } else
                        {
                            ensurePermissionsIsMutable();
                            permissions_.addAll(other.permissions_);
                        }
                        onChanged();
                    }
                } else
                if(!other.permissions_.isEmpty())
                    if(permissionsBuilder_.isEmpty())
                    {
                        permissionsBuilder_.dispose();
                        permissionsBuilder_ = null;
                        permissions_ = other.permissions_;
                        bitField0_ = bitField0_ & -5;
                        permissionsBuilder_ = Builder ? getPermissionsFieldBuilder() : null;
                    } else
                    {
                        permissionsBuilder_.addAllMessages(other.permissions_);
                    }
                if(!other.usedPermissions_.isEmpty())
                {
                    if(usedPermissions_.isEmpty())
                    {
                        usedPermissions_ = other.usedPermissions_;
                        bitField0_ = bitField0_ & -9;
                    } else
                    {
                        ensureUsedPermissionsIsMutable();
                        usedPermissions_.addAll(other.usedPermissions_);
                    }
                    onChanged();
                }
                if(componentsBuilder_ == null)
                {
                    if(!other.components_.isEmpty())
                    {
                        if(components_.isEmpty())
                        {
                            components_ = other.components_;
                            bitField0_ = bitField0_ & 0xffffffef;
                        } else
                        {
                            ensureComponentsIsMutable();
                            components_.addAll(other.components_);
                        }
                        onChanged();
                    }
                } else
                if(!other.components_.isEmpty())
                    if(componentsBuilder_.isEmpty())
                    {
                        componentsBuilder_.dispose();
                        componentsBuilder_ = null;
                        components_ = other.components_;
                        bitField0_ = bitField0_ & 0xffffffef;
                        componentsBuilder_ = Builder ? getComponentsFieldBuilder() : null;
                    } else
                    {
                        componentsBuilder_.addAllMessages(other.components_);
                    }
                if(other.hasAnalysisStart())
                    setAnalysisStart(other.getAnalysisStart());
                if(other.hasAnalysisEnd())
                    setAnalysisEnd(other.getAnalysisEnd());
                if(other.hasSample())
                {
                    bitField0_ |= 0x80;
                    sample_ = other.sample_;
                    onChanged();
                }
                mergeUnknownFields(other.getUnknownFields());
                return this;
            }

            public final boolean isInitialized()
            {
                return true;
            }

            public Builder mergeFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                throws IOException
            {
                Application parsedMessage = null;
                try
                {
                    parsedMessage = (Application)Application.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch(InvalidProtocolBufferException e)
                {
                    parsedMessage = (Application)e.getUnfinishedMessage();
                    throw e;
                }
                if(parsedMessage != null)
                    mergeFrom(parsedMessage);
                break MISSING_BLOCK_LABEL_58;
                Exception exception;
                exception;
                if(parsedMessage != null)
                    mergeFrom(parsedMessage);
                throw exception;
                return this;
            }

            public boolean hasName()
            {
                return (bitField0_ & 1) == 1;
            }

            public String getName()
            {
                Object ref = name_;
                if(!(ref instanceof String))
                {
                    String s = ((ByteString)ref).toStringUtf8();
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
                name_ = Application.getDefaultInstance().getName();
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

            public boolean hasVersion()
            {
                return (bitField0_ & 2) == 2;
            }

            public int getVersion()
            {
                return version_;
            }

            public Builder setVersion(int value)
            {
                bitField0_ |= 2;
                version_ = value;
                onChanged();
                return this;
            }

            public Builder clearVersion()
            {
                bitField0_ = bitField0_ & -3;
                version_ = 0;
                onChanged();
                return this;
            }

            private void ensurePermissionsIsMutable()
            {
                if((bitField0_ & 4) != 4)
                {
                    permissions_ = new ArrayList(permissions_);
                    bitField0_ |= 4;
                }
            }

            public List getPermissionsList()
            {
                if(permissionsBuilder_ == null)
                    return Collections.unmodifiableList(permissions_);
                else
                    return permissionsBuilder_.getMessageList();
            }

            public int getPermissionsCount()
            {
                if(permissionsBuilder_ == null)
                    return permissions_.size();
                else
                    return permissionsBuilder_.getCount();
            }

            public Permission getPermissions(int index)
            {
                if(permissionsBuilder_ == null)
                    return (Permission)permissions_.get(index);
                else
                    return (Permission)permissionsBuilder_.getMessage(index);
            }

            public Builder setPermissions(int index, Permission value)
            {
                if(permissionsBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensurePermissionsIsMutable();
                    permissions_.set(index, value);
                    onChanged();
                } else
                {
                    permissionsBuilder_.setMessage(index, value);
                }
                return this;
            }

            public Builder setPermissions(int index, Permission.Builder builderForValue)
            {
                if(permissionsBuilder_ == null)
                {
                    ensurePermissionsIsMutable();
                    permissions_.set(index, builderForValue.build());
                    onChanged();
                } else
                {
                    permissionsBuilder_.setMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addPermissions(Permission value)
            {
                if(permissionsBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensurePermissionsIsMutable();
                    permissions_.add(value);
                    onChanged();
                } else
                {
                    permissionsBuilder_.addMessage(value);
                }
                return this;
            }

            public Builder addPermissions(int index, Permission value)
            {
                if(permissionsBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensurePermissionsIsMutable();
                    permissions_.add(index, value);
                    onChanged();
                } else
                {
                    permissionsBuilder_.addMessage(index, value);
                }
                return this;
            }

            public Builder addPermissions(Permission.Builder builderForValue)
            {
                if(permissionsBuilder_ == null)
                {
                    ensurePermissionsIsMutable();
                    permissions_.add(builderForValue.build());
                    onChanged();
                } else
                {
                    permissionsBuilder_.addMessage(builderForValue.build());
                }
                return this;
            }

            public Builder addPermissions(int index, Permission.Builder builderForValue)
            {
                if(permissionsBuilder_ == null)
                {
                    ensurePermissionsIsMutable();
                    permissions_.add(index, builderForValue.build());
                    onChanged();
                } else
                {
                    permissionsBuilder_.addMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addAllPermissions(Iterable values)
            {
                if(permissionsBuilder_ == null)
                {
                    ensurePermissionsIsMutable();
                    com.google.protobuf.GeneratedMessage.Builder.addAll(values, permissions_);
                    onChanged();
                } else
                {
                    permissionsBuilder_.addAllMessages(values);
                }
                return this;
            }

            public Builder clearPermissions()
            {
                if(permissionsBuilder_ == null)
                {
                    permissions_ = Collections.emptyList();
                    bitField0_ = bitField0_ & -5;
                    onChanged();
                } else
                {
                    permissionsBuilder_.clear();
                }
                return this;
            }

            public Builder removePermissions(int index)
            {
                if(permissionsBuilder_ == null)
                {
                    ensurePermissionsIsMutable();
                    permissions_.remove(index);
                    onChanged();
                } else
                {
                    permissionsBuilder_.remove(index);
                }
                return this;
            }

            public Permission.Builder getPermissionsBuilder(int index)
            {
                return (Permission.Builder)getPermissionsFieldBuilder().getBuilder(index);
            }

            public PermissionOrBuilder getPermissionsOrBuilder(int index)
            {
                if(permissionsBuilder_ == null)
                    return (PermissionOrBuilder)permissions_.get(index);
                else
                    return (PermissionOrBuilder)permissionsBuilder_.getMessageOrBuilder(index);
            }

            public List getPermissionsOrBuilderList()
            {
                if(permissionsBuilder_ != null)
                    return permissionsBuilder_.getMessageOrBuilderList();
                else
                    return Collections.unmodifiableList(permissions_);
            }

            public Permission.Builder addPermissionsBuilder()
            {
                return (Permission.Builder)getPermissionsFieldBuilder().addBuilder(Permission.getDefaultInstance());
            }

            public Permission.Builder addPermissionsBuilder(int index)
            {
                return (Permission.Builder)getPermissionsFieldBuilder().addBuilder(index, Permission.getDefaultInstance());
            }

            public List getPermissionsBuilderList()
            {
                return getPermissionsFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilder getPermissionsFieldBuilder()
            {
                if(permissionsBuilder_ == null)
                {
                    permissionsBuilder_ = new RepeatedFieldBuilder(permissions_, (bitField0_ & 4) == 4, getParentForChildren(), isClean());
                    permissions_ = null;
                }
                return permissionsBuilder_;
            }

            private void ensureUsedPermissionsIsMutable()
            {
                if((bitField0_ & 8) != 8)
                {
                    usedPermissions_ = new LazyStringArrayList(usedPermissions_);
                    bitField0_ |= 8;
                }
            }

            public List getUsedPermissionsList()
            {
                return Collections.unmodifiableList(usedPermissions_);
            }

            public int getUsedPermissionsCount()
            {
                return usedPermissions_.size();
            }

            public String getUsedPermissions(int index)
            {
                return (String)usedPermissions_.get(index);
            }

            public ByteString getUsedPermissionsBytes(int index)
            {
                return usedPermissions_.getByteString(index);
            }

            public Builder setUsedPermissions(int index, String value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    ensureUsedPermissionsIsMutable();
                    usedPermissions_.set(index, value);
                    onChanged();
                    return this;
                }
            }

            public Builder addUsedPermissions(String value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    ensureUsedPermissionsIsMutable();
                    usedPermissions_.add(value);
                    onChanged();
                    return this;
                }
            }

            public Builder addAllUsedPermissions(Iterable values)
            {
                ensureUsedPermissionsIsMutable();
                com.google.protobuf.GeneratedMessage.Builder.addAll(values, usedPermissions_);
                onChanged();
                return this;
            }

            public Builder clearUsedPermissions()
            {
                usedPermissions_ = LazyStringArrayList.EMPTY;
                bitField0_ = bitField0_ & -9;
                onChanged();
                return this;
            }

            public Builder addUsedPermissionsBytes(ByteString value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    ensureUsedPermissionsIsMutable();
                    usedPermissions_.add(value);
                    onChanged();
                    return this;
                }
            }

            private void ensureComponentsIsMutable()
            {
                if((bitField0_ & 0x10) != 16)
                {
                    components_ = new ArrayList(components_);
                    bitField0_ |= 0x10;
                }
            }

            public List getComponentsList()
            {
                if(componentsBuilder_ == null)
                    return Collections.unmodifiableList(components_);
                else
                    return componentsBuilder_.getMessageList();
            }

            public int getComponentsCount()
            {
                if(componentsBuilder_ == null)
                    return components_.size();
                else
                    return componentsBuilder_.getCount();
            }

            public Component getComponents(int index)
            {
                if(componentsBuilder_ == null)
                    return (Component)components_.get(index);
                else
                    return (Component)componentsBuilder_.getMessage(index);
            }

            public Builder setComponents(int index, Component value)
            {
                if(componentsBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureComponentsIsMutable();
                    components_.set(index, value);
                    onChanged();
                } else
                {
                    componentsBuilder_.setMessage(index, value);
                }
                return this;
            }

            public Builder setComponents(int index, Component.Builder builderForValue)
            {
                if(componentsBuilder_ == null)
                {
                    ensureComponentsIsMutable();
                    components_.set(index, builderForValue.build());
                    onChanged();
                } else
                {
                    componentsBuilder_.setMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addComponents(Component value)
            {
                if(componentsBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureComponentsIsMutable();
                    components_.add(value);
                    onChanged();
                } else
                {
                    componentsBuilder_.addMessage(value);
                }
                return this;
            }

            public Builder addComponents(int index, Component value)
            {
                if(componentsBuilder_ == null)
                {
                    if(value == null)
                        throw new NullPointerException();
                    ensureComponentsIsMutable();
                    components_.add(index, value);
                    onChanged();
                } else
                {
                    componentsBuilder_.addMessage(index, value);
                }
                return this;
            }

            public Builder addComponents(Component.Builder builderForValue)
            {
                if(componentsBuilder_ == null)
                {
                    ensureComponentsIsMutable();
                    components_.add(builderForValue.build());
                    onChanged();
                } else
                {
                    componentsBuilder_.addMessage(builderForValue.build());
                }
                return this;
            }

            public Builder addComponents(int index, Component.Builder builderForValue)
            {
                if(componentsBuilder_ == null)
                {
                    ensureComponentsIsMutable();
                    components_.add(index, builderForValue.build());
                    onChanged();
                } else
                {
                    componentsBuilder_.addMessage(index, builderForValue.build());
                }
                return this;
            }

            public Builder addAllComponents(Iterable values)
            {
                if(componentsBuilder_ == null)
                {
                    ensureComponentsIsMutable();
                    com.google.protobuf.GeneratedMessage.Builder.addAll(values, components_);
                    onChanged();
                } else
                {
                    componentsBuilder_.addAllMessages(values);
                }
                return this;
            }

            public Builder clearComponents()
            {
                if(componentsBuilder_ == null)
                {
                    components_ = Collections.emptyList();
                    bitField0_ = bitField0_ & 0xffffffef;
                    onChanged();
                } else
                {
                    componentsBuilder_.clear();
                }
                return this;
            }

            public Builder removeComponents(int index)
            {
                if(componentsBuilder_ == null)
                {
                    ensureComponentsIsMutable();
                    components_.remove(index);
                    onChanged();
                } else
                {
                    componentsBuilder_.remove(index);
                }
                return this;
            }

            public Component.Builder getComponentsBuilder(int index)
            {
                return (Component.Builder)getComponentsFieldBuilder().getBuilder(index);
            }

            public ComponentOrBuilder getComponentsOrBuilder(int index)
            {
                if(componentsBuilder_ == null)
                    return (ComponentOrBuilder)components_.get(index);
                else
                    return (ComponentOrBuilder)componentsBuilder_.getMessageOrBuilder(index);
            }

            public List getComponentsOrBuilderList()
            {
                if(componentsBuilder_ != null)
                    return componentsBuilder_.getMessageOrBuilderList();
                else
                    return Collections.unmodifiableList(components_);
            }

            public Component.Builder addComponentsBuilder()
            {
                return (Component.Builder)getComponentsFieldBuilder().addBuilder(Component.getDefaultInstance());
            }

            public Component.Builder addComponentsBuilder(int index)
            {
                return (Component.Builder)getComponentsFieldBuilder().addBuilder(index, Component.getDefaultInstance());
            }

            public List getComponentsBuilderList()
            {
                return getComponentsFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilder getComponentsFieldBuilder()
            {
                if(componentsBuilder_ == null)
                {
                    componentsBuilder_ = new RepeatedFieldBuilder(components_, (bitField0_ & 0x10) == 16, getParentForChildren(), isClean());
                    components_ = null;
                }
                return componentsBuilder_;
            }

            public boolean hasAnalysisStart()
            {
                return (bitField0_ & 0x20) == 32;
            }

            public long getAnalysisStart()
            {
                return analysisStart_;
            }

            public Builder setAnalysisStart(long value)
            {
                bitField0_ |= 0x20;
                analysisStart_ = value;
                onChanged();
                return this;
            }

            public Builder clearAnalysisStart()
            {
                bitField0_ = bitField0_ & 0xffffffdf;
                analysisStart_ = 0L;
                onChanged();
                return this;
            }

            public boolean hasAnalysisEnd()
            {
                return (bitField0_ & 0x40) == 64;
            }

            public long getAnalysisEnd()
            {
                return analysisEnd_;
            }

            public Builder setAnalysisEnd(long value)
            {
                bitField0_ |= 0x40;
                analysisEnd_ = value;
                onChanged();
                return this;
            }

            public Builder clearAnalysisEnd()
            {
                bitField0_ = bitField0_ & 0xffffffbf;
                analysisEnd_ = 0L;
                onChanged();
                return this;
            }

            public boolean hasSample()
            {
                return (bitField0_ & 0x80) == 128;
            }

            public String getSample()
            {
                Object ref = sample_;
                if(!(ref instanceof String))
                {
                    String s = ((ByteString)ref).toStringUtf8();
                    sample_ = s;
                    return s;
                } else
                {
                    return (String)ref;
                }
            }

            public ByteString getSampleBytes()
            {
                Object ref = sample_;
                if(ref instanceof String)
                {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    sample_ = b;
                    return b;
                } else
                {
                    return (ByteString)ref;
                }
            }

            public Builder setSample(String value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    bitField0_ |= 0x80;
                    sample_ = value;
                    onChanged();
                    return this;
                }
            }

            public Builder clearSample()
            {
                bitField0_ = bitField0_ & 0xffffff7f;
                sample_ = Application.getDefaultInstance().getSample();
                onChanged();
                return this;
            }

            public Builder setSampleBytes(ByteString value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    bitField0_ |= 0x80;
                    sample_ = value;
                    onChanged();
                    return this;
                }
            }

            public volatile com.google.protobuf.GeneratedMessage.Builder clear()
            {
                return clear();
            }

            public volatile com.google.protobuf.GeneratedMessage.Builder clone()
            {
                return clone();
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

            public volatile com.google.protobuf.AbstractMessage.Builder clone()
            {
                return clone();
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
            private int version_;
            private List permissions_;
            private RepeatedFieldBuilder permissionsBuilder_;
            private LazyStringList usedPermissions_;
            private List components_;
            private RepeatedFieldBuilder componentsBuilder_;
            private long analysisStart_;
            private long analysisEnd_;
            private Object sample_;


            private Builder()
            {
                name_ = "";
                permissions_ = Collections.emptyList();
                usedPermissions_ = LazyStringArrayList.EMPTY;
                components_ = Collections.emptyList();
                sample_ = "";
                maybeForceBuilderInitialization();
            }

            private Builder(com.google.protobuf.GeneratedMessage.BuilderParent parent)
            {
                super(parent);
                name_ = "";
                permissions_ = Collections.emptyList();
                usedPermissions_ = LazyStringArrayList.EMPTY;
                components_ = Collections.emptyList();
                sample_ = "";
                maybeForceBuilderInitialization();
            }

        }

        public static final class Component extends GeneratedMessage
            implements ComponentOrBuilder
        {
            public static final class Builder extends com.google.protobuf.GeneratedMessage.Builder
                implements ComponentOrBuilder
            {

                public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
                {
                    return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_descriptor;
                }

                protected com.google.protobuf.GeneratedMessage.FieldAccessorTable internalGetFieldAccessorTable()
                {
                    return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/jimple/infoflow/android/iccta/Ic3Data$Application$Component, soot/jimple/infoflow/android/iccta/Ic3Data$Application$Component$Builder);
                }

                private void maybeForceBuilderInitialization()
                {
                    if(Builder)
                    {
                        getExtrasFieldBuilder();
                        getIntentFiltersFieldBuilder();
                        getExitPointsFieldBuilder();
                        getRegistrationInstructionFieldBuilder();
                    }
                }

                private static Builder create()
                {
                    return new Builder();
                }

                public Builder clear()
                {
                    super.clear();
                    name_ = "";
                    bitField0_ = bitField0_ & -2;
                    kind_ = ComponentKind.ACTIVITY;
                    bitField0_ = bitField0_ & -3;
                    exported_ = false;
                    bitField0_ = bitField0_ & -5;
                    permission_ = "";
                    bitField0_ = bitField0_ & -9;
                    missing_ = 0;
                    bitField0_ = bitField0_ & 0xffffffef;
                    if(extrasBuilder_ == null)
                    {
                        extras_ = Collections.emptyList();
                        bitField0_ = bitField0_ & 0xffffffdf;
                    } else
                    {
                        extrasBuilder_.clear();
                    }
                    aliasTarget_ = "";
                    bitField0_ = bitField0_ & 0xffffffbf;
                    grantUriPermissions_ = false;
                    bitField0_ = bitField0_ & 0xffffff7f;
                    readPermission_ = "";
                    bitField0_ = bitField0_ & 0xfffffeff;
                    writePermission_ = "";
                    bitField0_ = bitField0_ & 0xfffffdff;
                    authorities_ = LazyStringArrayList.EMPTY;
                    bitField0_ = bitField0_ & 0xfffffbff;
                    if(intentFiltersBuilder_ == null)
                    {
                        intentFilters_ = Collections.emptyList();
                        bitField0_ = bitField0_ & 0xfffff7ff;
                    } else
                    {
                        intentFiltersBuilder_.clear();
                    }
                    if(exitPointsBuilder_ == null)
                    {
                        exitPoints_ = Collections.emptyList();
                        bitField0_ = bitField0_ & 0xffffefff;
                    } else
                    {
                        exitPointsBuilder_.clear();
                    }
                    if(registrationInstructionBuilder_ == null)
                        registrationInstruction_ = Instruction.getDefaultInstance();
                    else
                        registrationInstructionBuilder_.clear();
                    bitField0_ = bitField0_ & 0xffffdfff;
                    return this;
                }

                public Builder clone()
                {
                    return create().mergeFrom(buildPartial());
                }

                public com.google.protobuf.Descriptors.Descriptor getDescriptorForType()
                {
                    return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_descriptor;
                }

                public Component getDefaultInstanceForType()
                {
                    return Component.getDefaultInstance();
                }

                public Component build()
                {
                    Component result = buildPartial();
                    if(!result.isInitialized())
                        throw newUninitializedMessageException(result);
                    else
                        return result;
                }

                public Component buildPartial()
                {
                    Component result = new Component(this);
                    int from_bitField0_ = bitField0_;
                    int to_bitField0_ = 0;
                    if((from_bitField0_ & 1) == 1)
                        to_bitField0_ |= 1;
                    result.name_ = name_;
                    if((from_bitField0_ & 2) == 2)
                        to_bitField0_ |= 2;
                    result.kind_ = kind_;
                    if((from_bitField0_ & 4) == 4)
                        to_bitField0_ |= 4;
                    result.exported_ = exported_;
                    if((from_bitField0_ & 8) == 8)
                        to_bitField0_ |= 8;
                    result.permission_ = permission_;
                    if((from_bitField0_ & 0x10) == 16)
                        to_bitField0_ |= 0x10;
                    result.missing_ = missing_;
                    if(extrasBuilder_ == null)
                    {
                        if((bitField0_ & 0x20) == 32)
                        {
                            extras_ = Collections.unmodifiableList(extras_);
                            bitField0_ = bitField0_ & 0xffffffdf;
                        }
                        result.extras_ = extras_;
                    } else
                    {
                        result.extras_ = extrasBuilder_.build();
                    }
                    if((from_bitField0_ & 0x40) == 64)
                        to_bitField0_ |= 0x20;
                    result.aliasTarget_ = aliasTarget_;
                    if((from_bitField0_ & 0x80) == 128)
                        to_bitField0_ |= 0x40;
                    result.grantUriPermissions_ = grantUriPermissions_;
                    if((from_bitField0_ & 0x100) == 256)
                        to_bitField0_ |= 0x80;
                    result.readPermission_ = readPermission_;
                    if((from_bitField0_ & 0x200) == 512)
                        to_bitField0_ |= 0x100;
                    result.writePermission_ = writePermission_;
                    if((bitField0_ & 0x400) == 1024)
                    {
                        authorities_ = new UnmodifiableLazyStringList(authorities_);
                        bitField0_ = bitField0_ & 0xfffffbff;
                    }
                    result.authorities_ = authorities_;
                    if(intentFiltersBuilder_ == null)
                    {
                        if((bitField0_ & 0x800) == 2048)
                        {
                            intentFilters_ = Collections.unmodifiableList(intentFilters_);
                            bitField0_ = bitField0_ & 0xfffff7ff;
                        }
                        result.intentFilters_ = intentFilters_;
                    } else
                    {
                        result.intentFilters_ = intentFiltersBuilder_.build();
                    }
                    if(exitPointsBuilder_ == null)
                    {
                        if((bitField0_ & 0x1000) == 4096)
                        {
                            exitPoints_ = Collections.unmodifiableList(exitPoints_);
                            bitField0_ = bitField0_ & 0xffffefff;
                        }
                        result.exitPoints_ = exitPoints_;
                    } else
                    {
                        result.exitPoints_ = exitPointsBuilder_.build();
                    }
                    if((from_bitField0_ & 0x2000) == 8192)
                        to_bitField0_ |= 0x200;
                    if(registrationInstructionBuilder_ == null)
                        result.registrationInstruction_ = registrationInstruction_;
                    else
                        result.registrationInstruction_ = (Instruction)registrationInstructionBuilder_.build();
                    result.bitField0_ = to_bitField0_;
                    onBuilt();
                    return result;
                }

                public Builder mergeFrom(Message other)
                {
                    if(other instanceof Component)
                    {
                        return mergeFrom((Component)other);
                    } else
                    {
                        super.mergeFrom(other);
                        return this;
                    }
                }

                public Builder mergeFrom(Component other)
                {
                    if(other == Component.getDefaultInstance())
                        return this;
                    if(other.hasName())
                    {
                        bitField0_ |= 1;
                        name_ = other.name_;
                        onChanged();
                    }
                    if(other.hasKind())
                        setKind(other.getKind());
                    if(other.hasExported())
                        setExported(other.getExported());
                    if(other.hasPermission())
                    {
                        bitField0_ |= 8;
                        permission_ = other.permission_;
                        onChanged();
                    }
                    if(other.hasMissing())
                        setMissing(other.getMissing());
                    if(extrasBuilder_ == null)
                    {
                        if(!other.extras_.isEmpty())
                        {
                            if(extras_.isEmpty())
                            {
                                extras_ = other.extras_;
                                bitField0_ = bitField0_ & 0xffffffdf;
                            } else
                            {
                                ensureExtrasIsMutable();
                                extras_.addAll(other.extras_);
                            }
                            onChanged();
                        }
                    } else
                    if(!other.extras_.isEmpty())
                        if(extrasBuilder_.isEmpty())
                        {
                            extrasBuilder_.dispose();
                            extrasBuilder_ = null;
                            extras_ = other.extras_;
                            bitField0_ = bitField0_ & 0xffffffdf;
                            extrasBuilder_ = Builder ? getExtrasFieldBuilder() : null;
                        } else
                        {
                            extrasBuilder_.addAllMessages(other.extras_);
                        }
                    if(other.hasAliasTarget())
                    {
                        bitField0_ |= 0x40;
                        aliasTarget_ = other.aliasTarget_;
                        onChanged();
                    }
                    if(other.hasGrantUriPermissions())
                        setGrantUriPermissions(other.getGrantUriPermissions());
                    if(other.hasReadPermission())
                    {
                        bitField0_ |= 0x100;
                        readPermission_ = other.readPermission_;
                        onChanged();
                    }
                    if(other.hasWritePermission())
                    {
                        bitField0_ |= 0x200;
                        writePermission_ = other.writePermission_;
                        onChanged();
                    }
                    if(!other.authorities_.isEmpty())
                    {
                        if(authorities_.isEmpty())
                        {
                            authorities_ = other.authorities_;
                            bitField0_ = bitField0_ & 0xfffffbff;
                        } else
                        {
                            ensureAuthoritiesIsMutable();
                            authorities_.addAll(other.authorities_);
                        }
                        onChanged();
                    }
                    if(intentFiltersBuilder_ == null)
                    {
                        if(!other.intentFilters_.isEmpty())
                        {
                            if(intentFilters_.isEmpty())
                            {
                                intentFilters_ = other.intentFilters_;
                                bitField0_ = bitField0_ & 0xfffff7ff;
                            } else
                            {
                                ensureIntentFiltersIsMutable();
                                intentFilters_.addAll(other.intentFilters_);
                            }
                            onChanged();
                        }
                    } else
                    if(!other.intentFilters_.isEmpty())
                        if(intentFiltersBuilder_.isEmpty())
                        {
                            intentFiltersBuilder_.dispose();
                            intentFiltersBuilder_ = null;
                            intentFilters_ = other.intentFilters_;
                            bitField0_ = bitField0_ & 0xfffff7ff;
                            intentFiltersBuilder_ = Builder ? getIntentFiltersFieldBuilder() : null;
                        } else
                        {
                            intentFiltersBuilder_.addAllMessages(other.intentFilters_);
                        }
                    if(exitPointsBuilder_ == null)
                    {
                        if(!other.exitPoints_.isEmpty())
                        {
                            if(exitPoints_.isEmpty())
                            {
                                exitPoints_ = other.exitPoints_;
                                bitField0_ = bitField0_ & 0xffffefff;
                            } else
                            {
                                ensureExitPointsIsMutable();
                                exitPoints_.addAll(other.exitPoints_);
                            }
                            onChanged();
                        }
                    } else
                    if(!other.exitPoints_.isEmpty())
                        if(exitPointsBuilder_.isEmpty())
                        {
                            exitPointsBuilder_.dispose();
                            exitPointsBuilder_ = null;
                            exitPoints_ = other.exitPoints_;
                            bitField0_ = bitField0_ & 0xffffefff;
                            exitPointsBuilder_ = Builder ? getExitPointsFieldBuilder() : null;
                        } else
                        {
                            exitPointsBuilder_.addAllMessages(other.exitPoints_);
                        }
                    if(other.hasRegistrationInstruction())
                        mergeRegistrationInstruction(other.getRegistrationInstruction());
                    mergeUnknownFields(other.getUnknownFields());
                    return this;
                }

                public final boolean isInitialized()
                {
                    return true;
                }

                public Builder mergeFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                    throws IOException
                {
                    Component parsedMessage = null;
                    try
                    {
                        parsedMessage = (Component)Component.PARSER.parsePartialFrom(input, extensionRegistry);
                    }
                    catch(InvalidProtocolBufferException e)
                    {
                        parsedMessage = (Component)e.getUnfinishedMessage();
                        throw e;
                    }
                    if(parsedMessage != null)
                        mergeFrom(parsedMessage);
                    break MISSING_BLOCK_LABEL_58;
                    Exception exception;
                    exception;
                    if(parsedMessage != null)
                        mergeFrom(parsedMessage);
                    throw exception;
                    return this;
                }

                public boolean hasName()
                {
                    return (bitField0_ & 1) == 1;
                }

                public String getName()
                {
                    Object ref = name_;
                    if(!(ref instanceof String))
                    {
                        String s = ((ByteString)ref).toStringUtf8();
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
                    name_ = Component.getDefaultInstance().getName();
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

                public boolean hasKind()
                {
                    return (bitField0_ & 2) == 2;
                }

                public ComponentKind getKind()
                {
                    return kind_;
                }

                public Builder setKind(ComponentKind value)
                {
                    if(value == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        bitField0_ |= 2;
                        kind_ = value;
                        onChanged();
                        return this;
                    }
                }

                public Builder clearKind()
                {
                    bitField0_ = bitField0_ & -3;
                    kind_ = ComponentKind.ACTIVITY;
                    onChanged();
                    return this;
                }

                public boolean hasExported()
                {
                    return (bitField0_ & 4) == 4;
                }

                public boolean getExported()
                {
                    return exported_;
                }

                public Builder setExported(boolean value)
                {
                    bitField0_ |= 4;
                    exported_ = value;
                    onChanged();
                    return this;
                }

                public Builder clearExported()
                {
                    bitField0_ = bitField0_ & -5;
                    exported_ = false;
                    onChanged();
                    return this;
                }

                public boolean hasPermission()
                {
                    return (bitField0_ & 8) == 8;
                }

                public String getPermission()
                {
                    Object ref = permission_;
                    if(!(ref instanceof String))
                    {
                        String s = ((ByteString)ref).toStringUtf8();
                        permission_ = s;
                        return s;
                    } else
                    {
                        return (String)ref;
                    }
                }

                public ByteString getPermissionBytes()
                {
                    Object ref = permission_;
                    if(ref instanceof String)
                    {
                        ByteString b = ByteString.copyFromUtf8((String)ref);
                        permission_ = b;
                        return b;
                    } else
                    {
                        return (ByteString)ref;
                    }
                }

                public Builder setPermission(String value)
                {
                    if(value == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        bitField0_ |= 8;
                        permission_ = value;
                        onChanged();
                        return this;
                    }
                }

                public Builder clearPermission()
                {
                    bitField0_ = bitField0_ & -9;
                    permission_ = Component.getDefaultInstance().getPermission();
                    onChanged();
                    return this;
                }

                public Builder setPermissionBytes(ByteString value)
                {
                    if(value == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        bitField0_ |= 8;
                        permission_ = value;
                        onChanged();
                        return this;
                    }
                }

                public boolean hasMissing()
                {
                    return (bitField0_ & 0x10) == 16;
                }

                public int getMissing()
                {
                    return missing_;
                }

                public Builder setMissing(int value)
                {
                    bitField0_ |= 0x10;
                    missing_ = value;
                    onChanged();
                    return this;
                }

                public Builder clearMissing()
                {
                    bitField0_ = bitField0_ & 0xffffffef;
                    missing_ = 0;
                    onChanged();
                    return this;
                }

                private void ensureExtrasIsMutable()
                {
                    if((bitField0_ & 0x20) != 32)
                    {
                        extras_ = new ArrayList(extras_);
                        bitField0_ |= 0x20;
                    }
                }

                public List getExtrasList()
                {
                    if(extrasBuilder_ == null)
                        return Collections.unmodifiableList(extras_);
                    else
                        return extrasBuilder_.getMessageList();
                }

                public int getExtrasCount()
                {
                    if(extrasBuilder_ == null)
                        return extras_.size();
                    else
                        return extrasBuilder_.getCount();
                }

                public Extra getExtras(int index)
                {
                    if(extrasBuilder_ == null)
                        return (Extra)extras_.get(index);
                    else
                        return (Extra)extrasBuilder_.getMessage(index);
                }

                public Builder setExtras(int index, Extra value)
                {
                    if(extrasBuilder_ == null)
                    {
                        if(value == null)
                            throw new NullPointerException();
                        ensureExtrasIsMutable();
                        extras_.set(index, value);
                        onChanged();
                    } else
                    {
                        extrasBuilder_.setMessage(index, value);
                    }
                    return this;
                }

                public Builder setExtras(int index, Extra.Builder builderForValue)
                {
                    if(extrasBuilder_ == null)
                    {
                        ensureExtrasIsMutable();
                        extras_.set(index, builderForValue.build());
                        onChanged();
                    } else
                    {
                        extrasBuilder_.setMessage(index, builderForValue.build());
                    }
                    return this;
                }

                public Builder addExtras(Extra value)
                {
                    if(extrasBuilder_ == null)
                    {
                        if(value == null)
                            throw new NullPointerException();
                        ensureExtrasIsMutable();
                        extras_.add(value);
                        onChanged();
                    } else
                    {
                        extrasBuilder_.addMessage(value);
                    }
                    return this;
                }

                public Builder addExtras(int index, Extra value)
                {
                    if(extrasBuilder_ == null)
                    {
                        if(value == null)
                            throw new NullPointerException();
                        ensureExtrasIsMutable();
                        extras_.add(index, value);
                        onChanged();
                    } else
                    {
                        extrasBuilder_.addMessage(index, value);
                    }
                    return this;
                }

                public Builder addExtras(Extra.Builder builderForValue)
                {
                    if(extrasBuilder_ == null)
                    {
                        ensureExtrasIsMutable();
                        extras_.add(builderForValue.build());
                        onChanged();
                    } else
                    {
                        extrasBuilder_.addMessage(builderForValue.build());
                    }
                    return this;
                }

                public Builder addExtras(int index, Extra.Builder builderForValue)
                {
                    if(extrasBuilder_ == null)
                    {
                        ensureExtrasIsMutable();
                        extras_.add(index, builderForValue.build());
                        onChanged();
                    } else
                    {
                        extrasBuilder_.addMessage(index, builderForValue.build());
                    }
                    return this;
                }

                public Builder addAllExtras(Iterable values)
                {
                    if(extrasBuilder_ == null)
                    {
                        ensureExtrasIsMutable();
                        com.google.protobuf.GeneratedMessage.Builder.addAll(values, extras_);
                        onChanged();
                    } else
                    {
                        extrasBuilder_.addAllMessages(values);
                    }
                    return this;
                }

                public Builder clearExtras()
                {
                    if(extrasBuilder_ == null)
                    {
                        extras_ = Collections.emptyList();
                        bitField0_ = bitField0_ & 0xffffffdf;
                        onChanged();
                    } else
                    {
                        extrasBuilder_.clear();
                    }
                    return this;
                }

                public Builder removeExtras(int index)
                {
                    if(extrasBuilder_ == null)
                    {
                        ensureExtrasIsMutable();
                        extras_.remove(index);
                        onChanged();
                    } else
                    {
                        extrasBuilder_.remove(index);
                    }
                    return this;
                }

                public Extra.Builder getExtrasBuilder(int index)
                {
                    return (Extra.Builder)getExtrasFieldBuilder().getBuilder(index);
                }

                public ExtraOrBuilder getExtrasOrBuilder(int index)
                {
                    if(extrasBuilder_ == null)
                        return (ExtraOrBuilder)extras_.get(index);
                    else
                        return (ExtraOrBuilder)extrasBuilder_.getMessageOrBuilder(index);
                }

                public List getExtrasOrBuilderList()
                {
                    if(extrasBuilder_ != null)
                        return extrasBuilder_.getMessageOrBuilderList();
                    else
                        return Collections.unmodifiableList(extras_);
                }

                public Extra.Builder addExtrasBuilder()
                {
                    return (Extra.Builder)getExtrasFieldBuilder().addBuilder(Extra.getDefaultInstance());
                }

                public Extra.Builder addExtrasBuilder(int index)
                {
                    return (Extra.Builder)getExtrasFieldBuilder().addBuilder(index, Extra.getDefaultInstance());
                }

                public List getExtrasBuilderList()
                {
                    return getExtrasFieldBuilder().getBuilderList();
                }

                private RepeatedFieldBuilder getExtrasFieldBuilder()
                {
                    if(extrasBuilder_ == null)
                    {
                        extrasBuilder_ = new RepeatedFieldBuilder(extras_, (bitField0_ & 0x20) == 32, getParentForChildren(), isClean());
                        extras_ = null;
                    }
                    return extrasBuilder_;
                }

                public boolean hasAliasTarget()
                {
                    return (bitField0_ & 0x40) == 64;
                }

                public String getAliasTarget()
                {
                    Object ref = aliasTarget_;
                    if(!(ref instanceof String))
                    {
                        String s = ((ByteString)ref).toStringUtf8();
                        aliasTarget_ = s;
                        return s;
                    } else
                    {
                        return (String)ref;
                    }
                }

                public ByteString getAliasTargetBytes()
                {
                    Object ref = aliasTarget_;
                    if(ref instanceof String)
                    {
                        ByteString b = ByteString.copyFromUtf8((String)ref);
                        aliasTarget_ = b;
                        return b;
                    } else
                    {
                        return (ByteString)ref;
                    }
                }

                public Builder setAliasTarget(String value)
                {
                    if(value == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        bitField0_ |= 0x40;
                        aliasTarget_ = value;
                        onChanged();
                        return this;
                    }
                }

                public Builder clearAliasTarget()
                {
                    bitField0_ = bitField0_ & 0xffffffbf;
                    aliasTarget_ = Component.getDefaultInstance().getAliasTarget();
                    onChanged();
                    return this;
                }

                public Builder setAliasTargetBytes(ByteString value)
                {
                    if(value == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        bitField0_ |= 0x40;
                        aliasTarget_ = value;
                        onChanged();
                        return this;
                    }
                }

                public boolean hasGrantUriPermissions()
                {
                    return (bitField0_ & 0x80) == 128;
                }

                public boolean getGrantUriPermissions()
                {
                    return grantUriPermissions_;
                }

                public Builder setGrantUriPermissions(boolean value)
                {
                    bitField0_ |= 0x80;
                    grantUriPermissions_ = value;
                    onChanged();
                    return this;
                }

                public Builder clearGrantUriPermissions()
                {
                    bitField0_ = bitField0_ & 0xffffff7f;
                    grantUriPermissions_ = false;
                    onChanged();
                    return this;
                }

                public boolean hasReadPermission()
                {
                    return (bitField0_ & 0x100) == 256;
                }

                public String getReadPermission()
                {
                    Object ref = readPermission_;
                    if(!(ref instanceof String))
                    {
                        String s = ((ByteString)ref).toStringUtf8();
                        readPermission_ = s;
                        return s;
                    } else
                    {
                        return (String)ref;
                    }
                }

                public ByteString getReadPermissionBytes()
                {
                    Object ref = readPermission_;
                    if(ref instanceof String)
                    {
                        ByteString b = ByteString.copyFromUtf8((String)ref);
                        readPermission_ = b;
                        return b;
                    } else
                    {
                        return (ByteString)ref;
                    }
                }

                public Builder setReadPermission(String value)
                {
                    if(value == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        bitField0_ |= 0x100;
                        readPermission_ = value;
                        onChanged();
                        return this;
                    }
                }

                public Builder clearReadPermission()
                {
                    bitField0_ = bitField0_ & 0xfffffeff;
                    readPermission_ = Component.getDefaultInstance().getReadPermission();
                    onChanged();
                    return this;
                }

                public Builder setReadPermissionBytes(ByteString value)
                {
                    if(value == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        bitField0_ |= 0x100;
                        readPermission_ = value;
                        onChanged();
                        return this;
                    }
                }

                public boolean hasWritePermission()
                {
                    return (bitField0_ & 0x200) == 512;
                }

                public String getWritePermission()
                {
                    Object ref = writePermission_;
                    if(!(ref instanceof String))
                    {
                        String s = ((ByteString)ref).toStringUtf8();
                        writePermission_ = s;
                        return s;
                    } else
                    {
                        return (String)ref;
                    }
                }

                public ByteString getWritePermissionBytes()
                {
                    Object ref = writePermission_;
                    if(ref instanceof String)
                    {
                        ByteString b = ByteString.copyFromUtf8((String)ref);
                        writePermission_ = b;
                        return b;
                    } else
                    {
                        return (ByteString)ref;
                    }
                }

                public Builder setWritePermission(String value)
                {
                    if(value == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        bitField0_ |= 0x200;
                        writePermission_ = value;
                        onChanged();
                        return this;
                    }
                }

                public Builder clearWritePermission()
                {
                    bitField0_ = bitField0_ & 0xfffffdff;
                    writePermission_ = Component.getDefaultInstance().getWritePermission();
                    onChanged();
                    return this;
                }

                public Builder setWritePermissionBytes(ByteString value)
                {
                    if(value == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        bitField0_ |= 0x200;
                        writePermission_ = value;
                        onChanged();
                        return this;
                    }
                }

                private void ensureAuthoritiesIsMutable()
                {
                    if((bitField0_ & 0x400) != 1024)
                    {
                        authorities_ = new LazyStringArrayList(authorities_);
                        bitField0_ |= 0x400;
                    }
                }

                public List getAuthoritiesList()
                {
                    return Collections.unmodifiableList(authorities_);
                }

                public int getAuthoritiesCount()
                {
                    return authorities_.size();
                }

                public String getAuthorities(int index)
                {
                    return (String)authorities_.get(index);
                }

                public ByteString getAuthoritiesBytes(int index)
                {
                    return authorities_.getByteString(index);
                }

                public Builder setAuthorities(int index, String value)
                {
                    if(value == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        ensureAuthoritiesIsMutable();
                        authorities_.set(index, value);
                        onChanged();
                        return this;
                    }
                }

                public Builder addAuthorities(String value)
                {
                    if(value == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        ensureAuthoritiesIsMutable();
                        authorities_.add(value);
                        onChanged();
                        return this;
                    }
                }

                public Builder addAllAuthorities(Iterable values)
                {
                    ensureAuthoritiesIsMutable();
                    com.google.protobuf.GeneratedMessage.Builder.addAll(values, authorities_);
                    onChanged();
                    return this;
                }

                public Builder clearAuthorities()
                {
                    authorities_ = LazyStringArrayList.EMPTY;
                    bitField0_ = bitField0_ & 0xfffffbff;
                    onChanged();
                    return this;
                }

                public Builder addAuthoritiesBytes(ByteString value)
                {
                    if(value == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        ensureAuthoritiesIsMutable();
                        authorities_.add(value);
                        onChanged();
                        return this;
                    }
                }

                private void ensureIntentFiltersIsMutable()
                {
                    if((bitField0_ & 0x800) != 2048)
                    {
                        intentFilters_ = new ArrayList(intentFilters_);
                        bitField0_ |= 0x800;
                    }
                }

                public List getIntentFiltersList()
                {
                    if(intentFiltersBuilder_ == null)
                        return Collections.unmodifiableList(intentFilters_);
                    else
                        return intentFiltersBuilder_.getMessageList();
                }

                public int getIntentFiltersCount()
                {
                    if(intentFiltersBuilder_ == null)
                        return intentFilters_.size();
                    else
                        return intentFiltersBuilder_.getCount();
                }

                public IntentFilter getIntentFilters(int index)
                {
                    if(intentFiltersBuilder_ == null)
                        return (IntentFilter)intentFilters_.get(index);
                    else
                        return (IntentFilter)intentFiltersBuilder_.getMessage(index);
                }

                public Builder setIntentFilters(int index, IntentFilter value)
                {
                    if(intentFiltersBuilder_ == null)
                    {
                        if(value == null)
                            throw new NullPointerException();
                        ensureIntentFiltersIsMutable();
                        intentFilters_.set(index, value);
                        onChanged();
                    } else
                    {
                        intentFiltersBuilder_.setMessage(index, value);
                    }
                    return this;
                }

                public Builder setIntentFilters(int index, IntentFilter.Builder builderForValue)
                {
                    if(intentFiltersBuilder_ == null)
                    {
                        ensureIntentFiltersIsMutable();
                        intentFilters_.set(index, builderForValue.build());
                        onChanged();
                    } else
                    {
                        intentFiltersBuilder_.setMessage(index, builderForValue.build());
                    }
                    return this;
                }

                public Builder addIntentFilters(IntentFilter value)
                {
                    if(intentFiltersBuilder_ == null)
                    {
                        if(value == null)
                            throw new NullPointerException();
                        ensureIntentFiltersIsMutable();
                        intentFilters_.add(value);
                        onChanged();
                    } else
                    {
                        intentFiltersBuilder_.addMessage(value);
                    }
                    return this;
                }

                public Builder addIntentFilters(int index, IntentFilter value)
                {
                    if(intentFiltersBuilder_ == null)
                    {
                        if(value == null)
                            throw new NullPointerException();
                        ensureIntentFiltersIsMutable();
                        intentFilters_.add(index, value);
                        onChanged();
                    } else
                    {
                        intentFiltersBuilder_.addMessage(index, value);
                    }
                    return this;
                }

                public Builder addIntentFilters(IntentFilter.Builder builderForValue)
                {
                    if(intentFiltersBuilder_ == null)
                    {
                        ensureIntentFiltersIsMutable();
                        intentFilters_.add(builderForValue.build());
                        onChanged();
                    } else
                    {
                        intentFiltersBuilder_.addMessage(builderForValue.build());
                    }
                    return this;
                }

                public Builder addIntentFilters(int index, IntentFilter.Builder builderForValue)
                {
                    if(intentFiltersBuilder_ == null)
                    {
                        ensureIntentFiltersIsMutable();
                        intentFilters_.add(index, builderForValue.build());
                        onChanged();
                    } else
                    {
                        intentFiltersBuilder_.addMessage(index, builderForValue.build());
                    }
                    return this;
                }

                public Builder addAllIntentFilters(Iterable values)
                {
                    if(intentFiltersBuilder_ == null)
                    {
                        ensureIntentFiltersIsMutable();
                        com.google.protobuf.GeneratedMessage.Builder.addAll(values, intentFilters_);
                        onChanged();
                    } else
                    {
                        intentFiltersBuilder_.addAllMessages(values);
                    }
                    return this;
                }

                public Builder clearIntentFilters()
                {
                    if(intentFiltersBuilder_ == null)
                    {
                        intentFilters_ = Collections.emptyList();
                        bitField0_ = bitField0_ & 0xfffff7ff;
                        onChanged();
                    } else
                    {
                        intentFiltersBuilder_.clear();
                    }
                    return this;
                }

                public Builder removeIntentFilters(int index)
                {
                    if(intentFiltersBuilder_ == null)
                    {
                        ensureIntentFiltersIsMutable();
                        intentFilters_.remove(index);
                        onChanged();
                    } else
                    {
                        intentFiltersBuilder_.remove(index);
                    }
                    return this;
                }

                public IntentFilter.Builder getIntentFiltersBuilder(int index)
                {
                    return (IntentFilter.Builder)getIntentFiltersFieldBuilder().getBuilder(index);
                }

                public IntentFilterOrBuilder getIntentFiltersOrBuilder(int index)
                {
                    if(intentFiltersBuilder_ == null)
                        return (IntentFilterOrBuilder)intentFilters_.get(index);
                    else
                        return (IntentFilterOrBuilder)intentFiltersBuilder_.getMessageOrBuilder(index);
                }

                public List getIntentFiltersOrBuilderList()
                {
                    if(intentFiltersBuilder_ != null)
                        return intentFiltersBuilder_.getMessageOrBuilderList();
                    else
                        return Collections.unmodifiableList(intentFilters_);
                }

                public IntentFilter.Builder addIntentFiltersBuilder()
                {
                    return (IntentFilter.Builder)getIntentFiltersFieldBuilder().addBuilder(IntentFilter.getDefaultInstance());
                }

                public IntentFilter.Builder addIntentFiltersBuilder(int index)
                {
                    return (IntentFilter.Builder)getIntentFiltersFieldBuilder().addBuilder(index, IntentFilter.getDefaultInstance());
                }

                public List getIntentFiltersBuilderList()
                {
                    return getIntentFiltersFieldBuilder().getBuilderList();
                }

                private RepeatedFieldBuilder getIntentFiltersFieldBuilder()
                {
                    if(intentFiltersBuilder_ == null)
                    {
                        intentFiltersBuilder_ = new RepeatedFieldBuilder(intentFilters_, (bitField0_ & 0x800) == 2048, getParentForChildren(), isClean());
                        intentFilters_ = null;
                    }
                    return intentFiltersBuilder_;
                }

                private void ensureExitPointsIsMutable()
                {
                    if((bitField0_ & 0x1000) != 4096)
                    {
                        exitPoints_ = new ArrayList(exitPoints_);
                        bitField0_ |= 0x1000;
                    }
                }

                public List getExitPointsList()
                {
                    if(exitPointsBuilder_ == null)
                        return Collections.unmodifiableList(exitPoints_);
                    else
                        return exitPointsBuilder_.getMessageList();
                }

                public int getExitPointsCount()
                {
                    if(exitPointsBuilder_ == null)
                        return exitPoints_.size();
                    else
                        return exitPointsBuilder_.getCount();
                }

                public ExitPoint getExitPoints(int index)
                {
                    if(exitPointsBuilder_ == null)
                        return (ExitPoint)exitPoints_.get(index);
                    else
                        return (ExitPoint)exitPointsBuilder_.getMessage(index);
                }

                public Builder setExitPoints(int index, ExitPoint value)
                {
                    if(exitPointsBuilder_ == null)
                    {
                        if(value == null)
                            throw new NullPointerException();
                        ensureExitPointsIsMutable();
                        exitPoints_.set(index, value);
                        onChanged();
                    } else
                    {
                        exitPointsBuilder_.setMessage(index, value);
                    }
                    return this;
                }

                public Builder setExitPoints(int index, ExitPoint.Builder builderForValue)
                {
                    if(exitPointsBuilder_ == null)
                    {
                        ensureExitPointsIsMutable();
                        exitPoints_.set(index, builderForValue.build());
                        onChanged();
                    } else
                    {
                        exitPointsBuilder_.setMessage(index, builderForValue.build());
                    }
                    return this;
                }

                public Builder addExitPoints(ExitPoint value)
                {
                    if(exitPointsBuilder_ == null)
                    {
                        if(value == null)
                            throw new NullPointerException();
                        ensureExitPointsIsMutable();
                        exitPoints_.add(value);
                        onChanged();
                    } else
                    {
                        exitPointsBuilder_.addMessage(value);
                    }
                    return this;
                }

                public Builder addExitPoints(int index, ExitPoint value)
                {
                    if(exitPointsBuilder_ == null)
                    {
                        if(value == null)
                            throw new NullPointerException();
                        ensureExitPointsIsMutable();
                        exitPoints_.add(index, value);
                        onChanged();
                    } else
                    {
                        exitPointsBuilder_.addMessage(index, value);
                    }
                    return this;
                }

                public Builder addExitPoints(ExitPoint.Builder builderForValue)
                {
                    if(exitPointsBuilder_ == null)
                    {
                        ensureExitPointsIsMutable();
                        exitPoints_.add(builderForValue.build());
                        onChanged();
                    } else
                    {
                        exitPointsBuilder_.addMessage(builderForValue.build());
                    }
                    return this;
                }

                public Builder addExitPoints(int index, ExitPoint.Builder builderForValue)
                {
                    if(exitPointsBuilder_ == null)
                    {
                        ensureExitPointsIsMutable();
                        exitPoints_.add(index, builderForValue.build());
                        onChanged();
                    } else
                    {
                        exitPointsBuilder_.addMessage(index, builderForValue.build());
                    }
                    return this;
                }

                public Builder addAllExitPoints(Iterable values)
                {
                    if(exitPointsBuilder_ == null)
                    {
                        ensureExitPointsIsMutable();
                        com.google.protobuf.GeneratedMessage.Builder.addAll(values, exitPoints_);
                        onChanged();
                    } else
                    {
                        exitPointsBuilder_.addAllMessages(values);
                    }
                    return this;
                }

                public Builder clearExitPoints()
                {
                    if(exitPointsBuilder_ == null)
                    {
                        exitPoints_ = Collections.emptyList();
                        bitField0_ = bitField0_ & 0xffffefff;
                        onChanged();
                    } else
                    {
                        exitPointsBuilder_.clear();
                    }
                    return this;
                }

                public Builder removeExitPoints(int index)
                {
                    if(exitPointsBuilder_ == null)
                    {
                        ensureExitPointsIsMutable();
                        exitPoints_.remove(index);
                        onChanged();
                    } else
                    {
                        exitPointsBuilder_.remove(index);
                    }
                    return this;
                }

                public ExitPoint.Builder getExitPointsBuilder(int index)
                {
                    return (ExitPoint.Builder)getExitPointsFieldBuilder().getBuilder(index);
                }

                public ExitPointOrBuilder getExitPointsOrBuilder(int index)
                {
                    if(exitPointsBuilder_ == null)
                        return (ExitPointOrBuilder)exitPoints_.get(index);
                    else
                        return (ExitPointOrBuilder)exitPointsBuilder_.getMessageOrBuilder(index);
                }

                public List getExitPointsOrBuilderList()
                {
                    if(exitPointsBuilder_ != null)
                        return exitPointsBuilder_.getMessageOrBuilderList();
                    else
                        return Collections.unmodifiableList(exitPoints_);
                }

                public ExitPoint.Builder addExitPointsBuilder()
                {
                    return (ExitPoint.Builder)getExitPointsFieldBuilder().addBuilder(ExitPoint.getDefaultInstance());
                }

                public ExitPoint.Builder addExitPointsBuilder(int index)
                {
                    return (ExitPoint.Builder)getExitPointsFieldBuilder().addBuilder(index, ExitPoint.getDefaultInstance());
                }

                public List getExitPointsBuilderList()
                {
                    return getExitPointsFieldBuilder().getBuilderList();
                }

                private RepeatedFieldBuilder getExitPointsFieldBuilder()
                {
                    if(exitPointsBuilder_ == null)
                    {
                        exitPointsBuilder_ = new RepeatedFieldBuilder(exitPoints_, (bitField0_ & 0x1000) == 4096, getParentForChildren(), isClean());
                        exitPoints_ = null;
                    }
                    return exitPointsBuilder_;
                }

                public boolean hasRegistrationInstruction()
                {
                    return (bitField0_ & 0x2000) == 8192;
                }

                public Instruction getRegistrationInstruction()
                {
                    if(registrationInstructionBuilder_ == null)
                        return registrationInstruction_;
                    else
                        return (Instruction)registrationInstructionBuilder_.getMessage();
                }

                public Builder setRegistrationInstruction(Instruction value)
                {
                    if(registrationInstructionBuilder_ == null)
                    {
                        if(value == null)
                            throw new NullPointerException();
                        registrationInstruction_ = value;
                        onChanged();
                    } else
                    {
                        registrationInstructionBuilder_.setMessage(value);
                    }
                    bitField0_ |= 0x2000;
                    return this;
                }

                public Builder setRegistrationInstruction(Instruction.Builder builderForValue)
                {
                    if(registrationInstructionBuilder_ == null)
                    {
                        registrationInstruction_ = builderForValue.build();
                        onChanged();
                    } else
                    {
                        registrationInstructionBuilder_.setMessage(builderForValue.build());
                    }
                    bitField0_ |= 0x2000;
                    return this;
                }

                public Builder mergeRegistrationInstruction(Instruction value)
                {
                    if(registrationInstructionBuilder_ == null)
                    {
                        if((bitField0_ & 0x2000) == 8192 && registrationInstruction_ != Instruction.getDefaultInstance())
                            registrationInstruction_ = Instruction.newBuilder(registrationInstruction_).mergeFrom(value).buildPartial();
                        else
                            registrationInstruction_ = value;
                        onChanged();
                    } else
                    {
                        registrationInstructionBuilder_.mergeFrom(value);
                    }
                    bitField0_ |= 0x2000;
                    return this;
                }

                public Builder clearRegistrationInstruction()
                {
                    if(registrationInstructionBuilder_ == null)
                    {
                        registrationInstruction_ = Instruction.getDefaultInstance();
                        onChanged();
                    } else
                    {
                        registrationInstructionBuilder_.clear();
                    }
                    bitField0_ = bitField0_ & 0xffffdfff;
                    return this;
                }

                public Instruction.Builder getRegistrationInstructionBuilder()
                {
                    bitField0_ |= 0x2000;
                    onChanged();
                    return (Instruction.Builder)getRegistrationInstructionFieldBuilder().getBuilder();
                }

                public InstructionOrBuilder getRegistrationInstructionOrBuilder()
                {
                    if(registrationInstructionBuilder_ != null)
                        return (InstructionOrBuilder)registrationInstructionBuilder_.getMessageOrBuilder();
                    else
                        return registrationInstruction_;
                }

                private SingleFieldBuilder getRegistrationInstructionFieldBuilder()
                {
                    if(registrationInstructionBuilder_ == null)
                    {
                        registrationInstructionBuilder_ = new SingleFieldBuilder(registrationInstruction_, getParentForChildren(), isClean());
                        registrationInstruction_ = null;
                    }
                    return registrationInstructionBuilder_;
                }

                public volatile com.google.protobuf.GeneratedMessage.Builder clear()
                {
                    return clear();
                }

                public volatile com.google.protobuf.GeneratedMessage.Builder clone()
                {
                    return clone();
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

                public volatile com.google.protobuf.AbstractMessage.Builder clone()
                {
                    return clone();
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
                private ComponentKind kind_;
                private boolean exported_;
                private Object permission_;
                private int missing_;
                private List extras_;
                private RepeatedFieldBuilder extrasBuilder_;
                private Object aliasTarget_;
                private boolean grantUriPermissions_;
                private Object readPermission_;
                private Object writePermission_;
                private LazyStringList authorities_;
                private List intentFilters_;
                private RepeatedFieldBuilder intentFiltersBuilder_;
                private List exitPoints_;
                private RepeatedFieldBuilder exitPointsBuilder_;
                private Instruction registrationInstruction_;
                private SingleFieldBuilder registrationInstructionBuilder_;


                private Builder()
                {
                    name_ = "";
                    kind_ = ComponentKind.ACTIVITY;
                    permission_ = "";
                    extras_ = Collections.emptyList();
                    aliasTarget_ = "";
                    readPermission_ = "";
                    writePermission_ = "";
                    authorities_ = LazyStringArrayList.EMPTY;
                    intentFilters_ = Collections.emptyList();
                    exitPoints_ = Collections.emptyList();
                    registrationInstruction_ = Instruction.getDefaultInstance();
                    maybeForceBuilderInitialization();
                }

                private Builder(com.google.protobuf.GeneratedMessage.BuilderParent parent)
                {
                    super(parent);
                    name_ = "";
                    kind_ = ComponentKind.ACTIVITY;
                    permission_ = "";
                    extras_ = Collections.emptyList();
                    aliasTarget_ = "";
                    readPermission_ = "";
                    writePermission_ = "";
                    authorities_ = LazyStringArrayList.EMPTY;
                    intentFilters_ = Collections.emptyList();
                    exitPoints_ = Collections.emptyList();
                    registrationInstruction_ = Instruction.getDefaultInstance();
                    maybeForceBuilderInitialization();
                }

            }

            public static final class ExitPoint extends GeneratedMessage
                implements ExitPointOrBuilder
            {
                public static final class Builder extends com.google.protobuf.GeneratedMessage.Builder
                    implements ExitPointOrBuilder
                {

                    public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
                    {
                        return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_ExitPoint_descriptor;
                    }

                    protected com.google.protobuf.GeneratedMessage.FieldAccessorTable internalGetFieldAccessorTable()
                    {
                        return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_ExitPoint_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/jimple/infoflow/android/iccta/Ic3Data$Application$Component$ExitPoint, soot/jimple/infoflow/android/iccta/Ic3Data$Application$Component$ExitPoint$Builder);
                    }

                    private void maybeForceBuilderInitialization()
                    {
                        if(Builder)
                        {
                            getInstructionFieldBuilder();
                            getIntentsFieldBuilder();
                            getUrisFieldBuilder();
                        }
                    }

                    private static Builder create()
                    {
                        return new Builder();
                    }

                    public Builder clear()
                    {
                        super.clear();
                        if(instructionBuilder_ == null)
                            instruction_ = Instruction.getDefaultInstance();
                        else
                            instructionBuilder_.clear();
                        bitField0_ = bitField0_ & -2;
                        kind_ = ComponentKind.ACTIVITY;
                        bitField0_ = bitField0_ & -3;
                        missing_ = 0;
                        bitField0_ = bitField0_ & -5;
                        if(intentsBuilder_ == null)
                        {
                            intents_ = Collections.emptyList();
                            bitField0_ = bitField0_ & -9;
                        } else
                        {
                            intentsBuilder_.clear();
                        }
                        if(urisBuilder_ == null)
                        {
                            uris_ = Collections.emptyList();
                            bitField0_ = bitField0_ & 0xffffffef;
                        } else
                        {
                            urisBuilder_.clear();
                        }
                        return this;
                    }

                    public Builder clone()
                    {
                        return create().mergeFrom(buildPartial());
                    }

                    public com.google.protobuf.Descriptors.Descriptor getDescriptorForType()
                    {
                        return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_ExitPoint_descriptor;
                    }

                    public ExitPoint getDefaultInstanceForType()
                    {
                        return ExitPoint.getDefaultInstance();
                    }

                    public ExitPoint build()
                    {
                        ExitPoint result = buildPartial();
                        if(!result.isInitialized())
                            throw newUninitializedMessageException(result);
                        else
                            return result;
                    }

                    public ExitPoint buildPartial()
                    {
                        ExitPoint result = new ExitPoint(this);
                        int from_bitField0_ = bitField0_;
                        int to_bitField0_ = 0;
                        if((from_bitField0_ & 1) == 1)
                            to_bitField0_ |= 1;
                        if(instructionBuilder_ == null)
                            result.instruction_ = instruction_;
                        else
                            result.instruction_ = (Instruction)instructionBuilder_.build();
                        if((from_bitField0_ & 2) == 2)
                            to_bitField0_ |= 2;
                        result.kind_ = kind_;
                        if((from_bitField0_ & 4) == 4)
                            to_bitField0_ |= 4;
                        result.missing_ = missing_;
                        if(intentsBuilder_ == null)
                        {
                            if((bitField0_ & 8) == 8)
                            {
                                intents_ = Collections.unmodifiableList(intents_);
                                bitField0_ = bitField0_ & -9;
                            }
                            result.intents_ = intents_;
                        } else
                        {
                            result.intents_ = intentsBuilder_.build();
                        }
                        if(urisBuilder_ == null)
                        {
                            if((bitField0_ & 0x10) == 16)
                            {
                                uris_ = Collections.unmodifiableList(uris_);
                                bitField0_ = bitField0_ & 0xffffffef;
                            }
                            result.uris_ = uris_;
                        } else
                        {
                            result.uris_ = urisBuilder_.build();
                        }
                        result.bitField0_ = to_bitField0_;
                        onBuilt();
                        return result;
                    }

                    public Builder mergeFrom(Message other)
                    {
                        if(other instanceof ExitPoint)
                        {
                            return mergeFrom((ExitPoint)other);
                        } else
                        {
                            super.mergeFrom(other);
                            return this;
                        }
                    }

                    public Builder mergeFrom(ExitPoint other)
                    {
                        if(other == ExitPoint.getDefaultInstance())
                            return this;
                        if(other.hasInstruction())
                            mergeInstruction(other.getInstruction());
                        if(other.hasKind())
                            setKind(other.getKind());
                        if(other.hasMissing())
                            setMissing(other.getMissing());
                        if(intentsBuilder_ == null)
                        {
                            if(!other.intents_.isEmpty())
                            {
                                if(intents_.isEmpty())
                                {
                                    intents_ = other.intents_;
                                    bitField0_ = bitField0_ & -9;
                                } else
                                {
                                    ensureIntentsIsMutable();
                                    intents_.addAll(other.intents_);
                                }
                                onChanged();
                            }
                        } else
                        if(!other.intents_.isEmpty())
                            if(intentsBuilder_.isEmpty())
                            {
                                intentsBuilder_.dispose();
                                intentsBuilder_ = null;
                                intents_ = other.intents_;
                                bitField0_ = bitField0_ & -9;
                                intentsBuilder_ = Builder ? getIntentsFieldBuilder() : null;
                            } else
                            {
                                intentsBuilder_.addAllMessages(other.intents_);
                            }
                        if(urisBuilder_ == null)
                        {
                            if(!other.uris_.isEmpty())
                            {
                                if(uris_.isEmpty())
                                {
                                    uris_ = other.uris_;
                                    bitField0_ = bitField0_ & 0xffffffef;
                                } else
                                {
                                    ensureUrisIsMutable();
                                    uris_.addAll(other.uris_);
                                }
                                onChanged();
                            }
                        } else
                        if(!other.uris_.isEmpty())
                            if(urisBuilder_.isEmpty())
                            {
                                urisBuilder_.dispose();
                                urisBuilder_ = null;
                                uris_ = other.uris_;
                                bitField0_ = bitField0_ & 0xffffffef;
                                urisBuilder_ = Builder ? getUrisFieldBuilder() : null;
                            } else
                            {
                                urisBuilder_.addAllMessages(other.uris_);
                            }
                        mergeUnknownFields(other.getUnknownFields());
                        return this;
                    }

                    public final boolean isInitialized()
                    {
                        return true;
                    }

                    public Builder mergeFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                        throws IOException
                    {
                        ExitPoint parsedMessage = null;
                        try
                        {
                            parsedMessage = (ExitPoint)ExitPoint.PARSER.parsePartialFrom(input, extensionRegistry);
                        }
                        catch(InvalidProtocolBufferException e)
                        {
                            parsedMessage = (ExitPoint)e.getUnfinishedMessage();
                            throw e;
                        }
                        if(parsedMessage != null)
                            mergeFrom(parsedMessage);
                        break MISSING_BLOCK_LABEL_58;
                        Exception exception;
                        exception;
                        if(parsedMessage != null)
                            mergeFrom(parsedMessage);
                        throw exception;
                        return this;
                    }

                    public boolean hasInstruction()
                    {
                        return (bitField0_ & 1) == 1;
                    }

                    public Instruction getInstruction()
                    {
                        if(instructionBuilder_ == null)
                            return instruction_;
                        else
                            return (Instruction)instructionBuilder_.getMessage();
                    }

                    public Builder setInstruction(Instruction value)
                    {
                        if(instructionBuilder_ == null)
                        {
                            if(value == null)
                                throw new NullPointerException();
                            instruction_ = value;
                            onChanged();
                        } else
                        {
                            instructionBuilder_.setMessage(value);
                        }
                        bitField0_ |= 1;
                        return this;
                    }

                    public Builder setInstruction(Instruction.Builder builderForValue)
                    {
                        if(instructionBuilder_ == null)
                        {
                            instruction_ = builderForValue.build();
                            onChanged();
                        } else
                        {
                            instructionBuilder_.setMessage(builderForValue.build());
                        }
                        bitField0_ |= 1;
                        return this;
                    }

                    public Builder mergeInstruction(Instruction value)
                    {
                        if(instructionBuilder_ == null)
                        {
                            if((bitField0_ & 1) == 1 && instruction_ != Instruction.getDefaultInstance())
                                instruction_ = Instruction.newBuilder(instruction_).mergeFrom(value).buildPartial();
                            else
                                instruction_ = value;
                            onChanged();
                        } else
                        {
                            instructionBuilder_.mergeFrom(value);
                        }
                        bitField0_ |= 1;
                        return this;
                    }

                    public Builder clearInstruction()
                    {
                        if(instructionBuilder_ == null)
                        {
                            instruction_ = Instruction.getDefaultInstance();
                            onChanged();
                        } else
                        {
                            instructionBuilder_.clear();
                        }
                        bitField0_ = bitField0_ & -2;
                        return this;
                    }

                    public Instruction.Builder getInstructionBuilder()
                    {
                        bitField0_ |= 1;
                        onChanged();
                        return (Instruction.Builder)getInstructionFieldBuilder().getBuilder();
                    }

                    public InstructionOrBuilder getInstructionOrBuilder()
                    {
                        if(instructionBuilder_ != null)
                            return (InstructionOrBuilder)instructionBuilder_.getMessageOrBuilder();
                        else
                            return instruction_;
                    }

                    private SingleFieldBuilder getInstructionFieldBuilder()
                    {
                        if(instructionBuilder_ == null)
                        {
                            instructionBuilder_ = new SingleFieldBuilder(instruction_, getParentForChildren(), isClean());
                            instruction_ = null;
                        }
                        return instructionBuilder_;
                    }

                    public boolean hasKind()
                    {
                        return (bitField0_ & 2) == 2;
                    }

                    public ComponentKind getKind()
                    {
                        return kind_;
                    }

                    public Builder setKind(ComponentKind value)
                    {
                        if(value == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            bitField0_ |= 2;
                            kind_ = value;
                            onChanged();
                            return this;
                        }
                    }

                    public Builder clearKind()
                    {
                        bitField0_ = bitField0_ & -3;
                        kind_ = ComponentKind.ACTIVITY;
                        onChanged();
                        return this;
                    }

                    public boolean hasMissing()
                    {
                        return (bitField0_ & 4) == 4;
                    }

                    public int getMissing()
                    {
                        return missing_;
                    }

                    public Builder setMissing(int value)
                    {
                        bitField0_ |= 4;
                        missing_ = value;
                        onChanged();
                        return this;
                    }

                    public Builder clearMissing()
                    {
                        bitField0_ = bitField0_ & -5;
                        missing_ = 0;
                        onChanged();
                        return this;
                    }

                    private void ensureIntentsIsMutable()
                    {
                        if((bitField0_ & 8) != 8)
                        {
                            intents_ = new ArrayList(intents_);
                            bitField0_ |= 8;
                        }
                    }

                    public List getIntentsList()
                    {
                        if(intentsBuilder_ == null)
                            return Collections.unmodifiableList(intents_);
                        else
                            return intentsBuilder_.getMessageList();
                    }

                    public int getIntentsCount()
                    {
                        if(intentsBuilder_ == null)
                            return intents_.size();
                        else
                            return intentsBuilder_.getCount();
                    }

                    public Intent getIntents(int index)
                    {
                        if(intentsBuilder_ == null)
                            return (Intent)intents_.get(index);
                        else
                            return (Intent)intentsBuilder_.getMessage(index);
                    }

                    public Builder setIntents(int index, Intent value)
                    {
                        if(intentsBuilder_ == null)
                        {
                            if(value == null)
                                throw new NullPointerException();
                            ensureIntentsIsMutable();
                            intents_.set(index, value);
                            onChanged();
                        } else
                        {
                            intentsBuilder_.setMessage(index, value);
                        }
                        return this;
                    }

                    public Builder setIntents(int index, Intent.Builder builderForValue)
                    {
                        if(intentsBuilder_ == null)
                        {
                            ensureIntentsIsMutable();
                            intents_.set(index, builderForValue.build());
                            onChanged();
                        } else
                        {
                            intentsBuilder_.setMessage(index, builderForValue.build());
                        }
                        return this;
                    }

                    public Builder addIntents(Intent value)
                    {
                        if(intentsBuilder_ == null)
                        {
                            if(value == null)
                                throw new NullPointerException();
                            ensureIntentsIsMutable();
                            intents_.add(value);
                            onChanged();
                        } else
                        {
                            intentsBuilder_.addMessage(value);
                        }
                        return this;
                    }

                    public Builder addIntents(int index, Intent value)
                    {
                        if(intentsBuilder_ == null)
                        {
                            if(value == null)
                                throw new NullPointerException();
                            ensureIntentsIsMutable();
                            intents_.add(index, value);
                            onChanged();
                        } else
                        {
                            intentsBuilder_.addMessage(index, value);
                        }
                        return this;
                    }

                    public Builder addIntents(Intent.Builder builderForValue)
                    {
                        if(intentsBuilder_ == null)
                        {
                            ensureIntentsIsMutable();
                            intents_.add(builderForValue.build());
                            onChanged();
                        } else
                        {
                            intentsBuilder_.addMessage(builderForValue.build());
                        }
                        return this;
                    }

                    public Builder addIntents(int index, Intent.Builder builderForValue)
                    {
                        if(intentsBuilder_ == null)
                        {
                            ensureIntentsIsMutable();
                            intents_.add(index, builderForValue.build());
                            onChanged();
                        } else
                        {
                            intentsBuilder_.addMessage(index, builderForValue.build());
                        }
                        return this;
                    }

                    public Builder addAllIntents(Iterable values)
                    {
                        if(intentsBuilder_ == null)
                        {
                            ensureIntentsIsMutable();
                            com.google.protobuf.GeneratedMessage.Builder.addAll(values, intents_);
                            onChanged();
                        } else
                        {
                            intentsBuilder_.addAllMessages(values);
                        }
                        return this;
                    }

                    public Builder clearIntents()
                    {
                        if(intentsBuilder_ == null)
                        {
                            intents_ = Collections.emptyList();
                            bitField0_ = bitField0_ & -9;
                            onChanged();
                        } else
                        {
                            intentsBuilder_.clear();
                        }
                        return this;
                    }

                    public Builder removeIntents(int index)
                    {
                        if(intentsBuilder_ == null)
                        {
                            ensureIntentsIsMutable();
                            intents_.remove(index);
                            onChanged();
                        } else
                        {
                            intentsBuilder_.remove(index);
                        }
                        return this;
                    }

                    public Intent.Builder getIntentsBuilder(int index)
                    {
                        return (Intent.Builder)getIntentsFieldBuilder().getBuilder(index);
                    }

                    public IntentOrBuilder getIntentsOrBuilder(int index)
                    {
                        if(intentsBuilder_ == null)
                            return (IntentOrBuilder)intents_.get(index);
                        else
                            return (IntentOrBuilder)intentsBuilder_.getMessageOrBuilder(index);
                    }

                    public List getIntentsOrBuilderList()
                    {
                        if(intentsBuilder_ != null)
                            return intentsBuilder_.getMessageOrBuilderList();
                        else
                            return Collections.unmodifiableList(intents_);
                    }

                    public Intent.Builder addIntentsBuilder()
                    {
                        return (Intent.Builder)getIntentsFieldBuilder().addBuilder(Intent.getDefaultInstance());
                    }

                    public Intent.Builder addIntentsBuilder(int index)
                    {
                        return (Intent.Builder)getIntentsFieldBuilder().addBuilder(index, Intent.getDefaultInstance());
                    }

                    public List getIntentsBuilderList()
                    {
                        return getIntentsFieldBuilder().getBuilderList();
                    }

                    private RepeatedFieldBuilder getIntentsFieldBuilder()
                    {
                        if(intentsBuilder_ == null)
                        {
                            intentsBuilder_ = new RepeatedFieldBuilder(intents_, (bitField0_ & 8) == 8, getParentForChildren(), isClean());
                            intents_ = null;
                        }
                        return intentsBuilder_;
                    }

                    private void ensureUrisIsMutable()
                    {
                        if((bitField0_ & 0x10) != 16)
                        {
                            uris_ = new ArrayList(uris_);
                            bitField0_ |= 0x10;
                        }
                    }

                    public List getUrisList()
                    {
                        if(urisBuilder_ == null)
                            return Collections.unmodifiableList(uris_);
                        else
                            return urisBuilder_.getMessageList();
                    }

                    public int getUrisCount()
                    {
                        if(urisBuilder_ == null)
                            return uris_.size();
                        else
                            return urisBuilder_.getCount();
                    }

                    public Uri getUris(int index)
                    {
                        if(urisBuilder_ == null)
                            return (Uri)uris_.get(index);
                        else
                            return (Uri)urisBuilder_.getMessage(index);
                    }

                    public Builder setUris(int index, Uri value)
                    {
                        if(urisBuilder_ == null)
                        {
                            if(value == null)
                                throw new NullPointerException();
                            ensureUrisIsMutable();
                            uris_.set(index, value);
                            onChanged();
                        } else
                        {
                            urisBuilder_.setMessage(index, value);
                        }
                        return this;
                    }

                    public Builder setUris(int index, Uri.Builder builderForValue)
                    {
                        if(urisBuilder_ == null)
                        {
                            ensureUrisIsMutable();
                            uris_.set(index, builderForValue.build());
                            onChanged();
                        } else
                        {
                            urisBuilder_.setMessage(index, builderForValue.build());
                        }
                        return this;
                    }

                    public Builder addUris(Uri value)
                    {
                        if(urisBuilder_ == null)
                        {
                            if(value == null)
                                throw new NullPointerException();
                            ensureUrisIsMutable();
                            uris_.add(value);
                            onChanged();
                        } else
                        {
                            urisBuilder_.addMessage(value);
                        }
                        return this;
                    }

                    public Builder addUris(int index, Uri value)
                    {
                        if(urisBuilder_ == null)
                        {
                            if(value == null)
                                throw new NullPointerException();
                            ensureUrisIsMutable();
                            uris_.add(index, value);
                            onChanged();
                        } else
                        {
                            urisBuilder_.addMessage(index, value);
                        }
                        return this;
                    }

                    public Builder addUris(Uri.Builder builderForValue)
                    {
                        if(urisBuilder_ == null)
                        {
                            ensureUrisIsMutable();
                            uris_.add(builderForValue.build());
                            onChanged();
                        } else
                        {
                            urisBuilder_.addMessage(builderForValue.build());
                        }
                        return this;
                    }

                    public Builder addUris(int index, Uri.Builder builderForValue)
                    {
                        if(urisBuilder_ == null)
                        {
                            ensureUrisIsMutable();
                            uris_.add(index, builderForValue.build());
                            onChanged();
                        } else
                        {
                            urisBuilder_.addMessage(index, builderForValue.build());
                        }
                        return this;
                    }

                    public Builder addAllUris(Iterable values)
                    {
                        if(urisBuilder_ == null)
                        {
                            ensureUrisIsMutable();
                            com.google.protobuf.GeneratedMessage.Builder.addAll(values, uris_);
                            onChanged();
                        } else
                        {
                            urisBuilder_.addAllMessages(values);
                        }
                        return this;
                    }

                    public Builder clearUris()
                    {
                        if(urisBuilder_ == null)
                        {
                            uris_ = Collections.emptyList();
                            bitField0_ = bitField0_ & 0xffffffef;
                            onChanged();
                        } else
                        {
                            urisBuilder_.clear();
                        }
                        return this;
                    }

                    public Builder removeUris(int index)
                    {
                        if(urisBuilder_ == null)
                        {
                            ensureUrisIsMutable();
                            uris_.remove(index);
                            onChanged();
                        } else
                        {
                            urisBuilder_.remove(index);
                        }
                        return this;
                    }

                    public Uri.Builder getUrisBuilder(int index)
                    {
                        return (Uri.Builder)getUrisFieldBuilder().getBuilder(index);
                    }

                    public UriOrBuilder getUrisOrBuilder(int index)
                    {
                        if(urisBuilder_ == null)
                            return (UriOrBuilder)uris_.get(index);
                        else
                            return (UriOrBuilder)urisBuilder_.getMessageOrBuilder(index);
                    }

                    public List getUrisOrBuilderList()
                    {
                        if(urisBuilder_ != null)
                            return urisBuilder_.getMessageOrBuilderList();
                        else
                            return Collections.unmodifiableList(uris_);
                    }

                    public Uri.Builder addUrisBuilder()
                    {
                        return (Uri.Builder)getUrisFieldBuilder().addBuilder(Uri.getDefaultInstance());
                    }

                    public Uri.Builder addUrisBuilder(int index)
                    {
                        return (Uri.Builder)getUrisFieldBuilder().addBuilder(index, Uri.getDefaultInstance());
                    }

                    public List getUrisBuilderList()
                    {
                        return getUrisFieldBuilder().getBuilderList();
                    }

                    private RepeatedFieldBuilder getUrisFieldBuilder()
                    {
                        if(urisBuilder_ == null)
                        {
                            urisBuilder_ = new RepeatedFieldBuilder(uris_, (bitField0_ & 0x10) == 16, getParentForChildren(), isClean());
                            uris_ = null;
                        }
                        return urisBuilder_;
                    }

                    public volatile com.google.protobuf.GeneratedMessage.Builder clear()
                    {
                        return clear();
                    }

                    public volatile com.google.protobuf.GeneratedMessage.Builder clone()
                    {
                        return clone();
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

                    public volatile com.google.protobuf.AbstractMessage.Builder clone()
                    {
                        return clone();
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
                    private Instruction instruction_;
                    private SingleFieldBuilder instructionBuilder_;
                    private ComponentKind kind_;
                    private int missing_;
                    private List intents_;
                    private RepeatedFieldBuilder intentsBuilder_;
                    private List uris_;
                    private RepeatedFieldBuilder urisBuilder_;


                    private Builder()
                    {
                        instruction_ = Instruction.getDefaultInstance();
                        kind_ = ComponentKind.ACTIVITY;
                        intents_ = Collections.emptyList();
                        uris_ = Collections.emptyList();
                        maybeForceBuilderInitialization();
                    }

                    private Builder(com.google.protobuf.GeneratedMessage.BuilderParent parent)
                    {
                        super(parent);
                        instruction_ = Instruction.getDefaultInstance();
                        kind_ = ComponentKind.ACTIVITY;
                        intents_ = Collections.emptyList();
                        uris_ = Collections.emptyList();
                        maybeForceBuilderInitialization();
                    }

                }

                public static final class Uri extends GeneratedMessage
                    implements UriOrBuilder
                {
                    public static final class Builder extends com.google.protobuf.GeneratedMessage.Builder
                        implements UriOrBuilder
                    {

                        public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
                        {
                            return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_ExitPoint_Uri_descriptor;
                        }

                        protected com.google.protobuf.GeneratedMessage.FieldAccessorTable internalGetFieldAccessorTable()
                        {
                            return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_ExitPoint_Uri_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/jimple/infoflow/android/iccta/Ic3Data$Application$Component$ExitPoint$Uri, soot/jimple/infoflow/android/iccta/Ic3Data$Application$Component$ExitPoint$Uri$Builder);
                        }

                        private void maybeForceBuilderInitialization()
                        {
                            if(Builder)
                                getAttributesFieldBuilder();
                        }

                        private static Builder create()
                        {
                            return new Builder();
                        }

                        public Builder clear()
                        {
                            super.clear();
                            if(attributesBuilder_ == null)
                            {
                                attributes_ = Collections.emptyList();
                                bitField0_ = bitField0_ & -2;
                            } else
                            {
                                attributesBuilder_.clear();
                            }
                            return this;
                        }

                        public Builder clone()
                        {
                            return create().mergeFrom(buildPartial());
                        }

                        public com.google.protobuf.Descriptors.Descriptor getDescriptorForType()
                        {
                            return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_ExitPoint_Uri_descriptor;
                        }

                        public Uri getDefaultInstanceForType()
                        {
                            return Uri.getDefaultInstance();
                        }

                        public Uri build()
                        {
                            Uri result = buildPartial();
                            if(!result.isInitialized())
                                throw newUninitializedMessageException(result);
                            else
                                return result;
                        }

                        public Uri buildPartial()
                        {
                            Uri result = new Uri(this);
                            int from_bitField0_ = bitField0_;
                            if(attributesBuilder_ == null)
                            {
                                if((bitField0_ & 1) == 1)
                                {
                                    attributes_ = Collections.unmodifiableList(attributes_);
                                    bitField0_ = bitField0_ & -2;
                                }
                                result.attributes_ = attributes_;
                            } else
                            {
                                result.attributes_ = attributesBuilder_.build();
                            }
                            onBuilt();
                            return result;
                        }

                        public Builder mergeFrom(Message other)
                        {
                            if(other instanceof Uri)
                            {
                                return mergeFrom((Uri)other);
                            } else
                            {
                                super.mergeFrom(other);
                                return this;
                            }
                        }

                        public Builder mergeFrom(Uri other)
                        {
                            if(other == Uri.getDefaultInstance())
                                return this;
                            if(attributesBuilder_ == null)
                            {
                                if(!other.attributes_.isEmpty())
                                {
                                    if(attributes_.isEmpty())
                                    {
                                        attributes_ = other.attributes_;
                                        bitField0_ = bitField0_ & -2;
                                    } else
                                    {
                                        ensureAttributesIsMutable();
                                        attributes_.addAll(other.attributes_);
                                    }
                                    onChanged();
                                }
                            } else
                            if(!other.attributes_.isEmpty())
                                if(attributesBuilder_.isEmpty())
                                {
                                    attributesBuilder_.dispose();
                                    attributesBuilder_ = null;
                                    attributes_ = other.attributes_;
                                    bitField0_ = bitField0_ & -2;
                                    attributesBuilder_ = Builder ? getAttributesFieldBuilder() : null;
                                } else
                                {
                                    attributesBuilder_.addAllMessages(other.attributes_);
                                }
                            mergeUnknownFields(other.getUnknownFields());
                            return this;
                        }

                        public final boolean isInitialized()
                        {
                            return true;
                        }

                        public Builder mergeFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                            throws IOException
                        {
                            Uri parsedMessage = null;
                            try
                            {
                                parsedMessage = (Uri)Uri.PARSER.parsePartialFrom(input, extensionRegistry);
                            }
                            catch(InvalidProtocolBufferException e)
                            {
                                parsedMessage = (Uri)e.getUnfinishedMessage();
                                throw e;
                            }
                            if(parsedMessage != null)
                                mergeFrom(parsedMessage);
                            break MISSING_BLOCK_LABEL_58;
                            Exception exception;
                            exception;
                            if(parsedMessage != null)
                                mergeFrom(parsedMessage);
                            throw exception;
                            return this;
                        }

                        private void ensureAttributesIsMutable()
                        {
                            if((bitField0_ & 1) != 1)
                            {
                                attributes_ = new ArrayList(attributes_);
                                bitField0_ |= 1;
                            }
                        }

                        public List getAttributesList()
                        {
                            if(attributesBuilder_ == null)
                                return Collections.unmodifiableList(attributes_);
                            else
                                return attributesBuilder_.getMessageList();
                        }

                        public int getAttributesCount()
                        {
                            if(attributesBuilder_ == null)
                                return attributes_.size();
                            else
                                return attributesBuilder_.getCount();
                        }

                        public Attribute getAttributes(int index)
                        {
                            if(attributesBuilder_ == null)
                                return (Attribute)attributes_.get(index);
                            else
                                return (Attribute)attributesBuilder_.getMessage(index);
                        }

                        public Builder setAttributes(int index, Attribute value)
                        {
                            if(attributesBuilder_ == null)
                            {
                                if(value == null)
                                    throw new NullPointerException();
                                ensureAttributesIsMutable();
                                attributes_.set(index, value);
                                onChanged();
                            } else
                            {
                                attributesBuilder_.setMessage(index, value);
                            }
                            return this;
                        }

                        public Builder setAttributes(int index, Attribute.Builder builderForValue)
                        {
                            if(attributesBuilder_ == null)
                            {
                                ensureAttributesIsMutable();
                                attributes_.set(index, builderForValue.build());
                                onChanged();
                            } else
                            {
                                attributesBuilder_.setMessage(index, builderForValue.build());
                            }
                            return this;
                        }

                        public Builder addAttributes(Attribute value)
                        {
                            if(attributesBuilder_ == null)
                            {
                                if(value == null)
                                    throw new NullPointerException();
                                ensureAttributesIsMutable();
                                attributes_.add(value);
                                onChanged();
                            } else
                            {
                                attributesBuilder_.addMessage(value);
                            }
                            return this;
                        }

                        public Builder addAttributes(int index, Attribute value)
                        {
                            if(attributesBuilder_ == null)
                            {
                                if(value == null)
                                    throw new NullPointerException();
                                ensureAttributesIsMutable();
                                attributes_.add(index, value);
                                onChanged();
                            } else
                            {
                                attributesBuilder_.addMessage(index, value);
                            }
                            return this;
                        }

                        public Builder addAttributes(Attribute.Builder builderForValue)
                        {
                            if(attributesBuilder_ == null)
                            {
                                ensureAttributesIsMutable();
                                attributes_.add(builderForValue.build());
                                onChanged();
                            } else
                            {
                                attributesBuilder_.addMessage(builderForValue.build());
                            }
                            return this;
                        }

                        public Builder addAttributes(int index, Attribute.Builder builderForValue)
                        {
                            if(attributesBuilder_ == null)
                            {
                                ensureAttributesIsMutable();
                                attributes_.add(index, builderForValue.build());
                                onChanged();
                            } else
                            {
                                attributesBuilder_.addMessage(index, builderForValue.build());
                            }
                            return this;
                        }

                        public Builder addAllAttributes(Iterable values)
                        {
                            if(attributesBuilder_ == null)
                            {
                                ensureAttributesIsMutable();
                                com.google.protobuf.GeneratedMessage.Builder.addAll(values, attributes_);
                                onChanged();
                            } else
                            {
                                attributesBuilder_.addAllMessages(values);
                            }
                            return this;
                        }

                        public Builder clearAttributes()
                        {
                            if(attributesBuilder_ == null)
                            {
                                attributes_ = Collections.emptyList();
                                bitField0_ = bitField0_ & -2;
                                onChanged();
                            } else
                            {
                                attributesBuilder_.clear();
                            }
                            return this;
                        }

                        public Builder removeAttributes(int index)
                        {
                            if(attributesBuilder_ == null)
                            {
                                ensureAttributesIsMutable();
                                attributes_.remove(index);
                                onChanged();
                            } else
                            {
                                attributesBuilder_.remove(index);
                            }
                            return this;
                        }

                        public Attribute.Builder getAttributesBuilder(int index)
                        {
                            return (Attribute.Builder)getAttributesFieldBuilder().getBuilder(index);
                        }

                        public AttributeOrBuilder getAttributesOrBuilder(int index)
                        {
                            if(attributesBuilder_ == null)
                                return (AttributeOrBuilder)attributes_.get(index);
                            else
                                return (AttributeOrBuilder)attributesBuilder_.getMessageOrBuilder(index);
                        }

                        public List getAttributesOrBuilderList()
                        {
                            if(attributesBuilder_ != null)
                                return attributesBuilder_.getMessageOrBuilderList();
                            else
                                return Collections.unmodifiableList(attributes_);
                        }

                        public Attribute.Builder addAttributesBuilder()
                        {
                            return (Attribute.Builder)getAttributesFieldBuilder().addBuilder(Attribute.getDefaultInstance());
                        }

                        public Attribute.Builder addAttributesBuilder(int index)
                        {
                            return (Attribute.Builder)getAttributesFieldBuilder().addBuilder(index, Attribute.getDefaultInstance());
                        }

                        public List getAttributesBuilderList()
                        {
                            return getAttributesFieldBuilder().getBuilderList();
                        }

                        private RepeatedFieldBuilder getAttributesFieldBuilder()
                        {
                            if(attributesBuilder_ == null)
                            {
                                attributesBuilder_ = new RepeatedFieldBuilder(attributes_, (bitField0_ & 1) == 1, getParentForChildren(), isClean());
                                attributes_ = null;
                            }
                            return attributesBuilder_;
                        }

                        public volatile com.google.protobuf.GeneratedMessage.Builder clear()
                        {
                            return clear();
                        }

                        public volatile com.google.protobuf.GeneratedMessage.Builder clone()
                        {
                            return clone();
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

                        public volatile com.google.protobuf.AbstractMessage.Builder clone()
                        {
                            return clone();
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
                        private List attributes_;
                        private RepeatedFieldBuilder attributesBuilder_;


                        private Builder()
                        {
                            attributes_ = Collections.emptyList();
                            maybeForceBuilderInitialization();
                        }

                        private Builder(com.google.protobuf.GeneratedMessage.BuilderParent parent)
                        {
                            super(parent);
                            attributes_ = Collections.emptyList();
                            maybeForceBuilderInitialization();
                        }

                    }


                    public static Uri getDefaultInstance()
                    {
                        return defaultInstance;
                    }

                    public Uri getDefaultInstanceForType()
                    {
                        return defaultInstance;
                    }

                    public final UnknownFieldSet getUnknownFields()
                    {
                        return unknownFields;
                    }

                    public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
                    {
                        return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_ExitPoint_Uri_descriptor;
                    }

                    protected com.google.protobuf.GeneratedMessage.FieldAccessorTable internalGetFieldAccessorTable()
                    {
                        return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_ExitPoint_Uri_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/jimple/infoflow/android/iccta/Ic3Data$Application$Component$ExitPoint$Uri, soot/jimple/infoflow/android/iccta/Ic3Data$Application$Component$ExitPoint$Uri$Builder);
                    }

                    public Parser getParserForType()
                    {
                        return PARSER;
                    }

                    public List getAttributesList()
                    {
                        return attributes_;
                    }

                    public List getAttributesOrBuilderList()
                    {
                        return attributes_;
                    }

                    public int getAttributesCount()
                    {
                        return attributes_.size();
                    }

                    public Attribute getAttributes(int index)
                    {
                        return (Attribute)attributes_.get(index);
                    }

                    public AttributeOrBuilder getAttributesOrBuilder(int index)
                    {
                        return (AttributeOrBuilder)attributes_.get(index);
                    }

                    private void initFields()
                    {
                        attributes_ = Collections.emptyList();
                    }

                    public final boolean isInitialized()
                    {
                        byte isInitialized = memoizedIsInitialized;
                        if(isInitialized != -1)
                        {
                            return isInitialized == 1;
                        } else
                        {
                            memoizedIsInitialized = 1;
                            return true;
                        }
                    }

                    public void writeTo(CodedOutputStream output)
                        throws IOException
                    {
                        getSerializedSize();
                        for(int i = 0; i < attributes_.size(); i++)
                            output.writeMessage(1, (MessageLite)attributes_.get(i));

                        getUnknownFields().writeTo(output);
                    }

                    public int getSerializedSize()
                    {
                        int size = memoizedSerializedSize;
                        if(size != -1)
                            return size;
                        size = 0;
                        for(int i = 0; i < attributes_.size(); i++)
                            size += CodedOutputStream.computeMessageSize(1, (MessageLite)attributes_.get(i));

                        size += getUnknownFields().getSerializedSize();
                        memoizedSerializedSize = size;
                        return size;
                    }

                    protected Object writeReplace()
                        throws ObjectStreamException
                    {
                        return super.writeReplace();
                    }

                    public static Uri parseFrom(ByteString data)
                        throws InvalidProtocolBufferException
                    {
                        return (Uri)PARSER.parseFrom(data);
                    }

                    public static Uri parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
                        throws InvalidProtocolBufferException
                    {
                        return (Uri)PARSER.parseFrom(data, extensionRegistry);
                    }

                    public static Uri parseFrom(byte data[])
                        throws InvalidProtocolBufferException
                    {
                        return (Uri)PARSER.parseFrom(data);
                    }

                    public static Uri parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
                        throws InvalidProtocolBufferException
                    {
                        return (Uri)PARSER.parseFrom(data, extensionRegistry);
                    }

                    public static Uri parseFrom(InputStream input)
                        throws IOException
                    {
                        return (Uri)PARSER.parseFrom(input);
                    }

                    public static Uri parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
                        throws IOException
                    {
                        return (Uri)PARSER.parseFrom(input, extensionRegistry);
                    }

                    public static Uri parseDelimitedFrom(InputStream input)
                        throws IOException
                    {
                        return (Uri)PARSER.parseDelimitedFrom(input);
                    }

                    public static Uri parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
                        throws IOException
                    {
                        return (Uri)PARSER.parseDelimitedFrom(input, extensionRegistry);
                    }

                    public static Uri parseFrom(CodedInputStream input)
                        throws IOException
                    {
                        return (Uri)PARSER.parseFrom(input);
                    }

                    public static Uri parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                        throws IOException
                    {
                        return (Uri)PARSER.parseFrom(input, extensionRegistry);
                    }

                    public static Builder newBuilder()
                    {
                        return Builder.create();
                    }

                    public Builder newBuilderForType()
                    {
                        return newBuilder();
                    }

                    public static Builder newBuilder(Uri prototype)
                    {
                        return newBuilder().mergeFrom(prototype);
                    }

                    public Builder toBuilder()
                    {
                        return newBuilder(this);
                    }

                    protected Builder newBuilderForType(com.google.protobuf.GeneratedMessage.BuilderParent parent)
                    {
                        Builder builder = new Builder(parent);
                        return builder;
                    }

                    protected volatile com.google.protobuf.Message.Builder newBuilderForType(com.google.protobuf.GeneratedMessage.BuilderParent builderparent)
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

                    private static final Uri defaultInstance;
                    private final UnknownFieldSet unknownFields;
                    public static Parser PARSER = new AbstractParser() {

                        public Uri parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                            throws InvalidProtocolBufferException
                        {
                            return new Uri(input, extensionRegistry);
                        }

                        public volatile Object parsePartialFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                            throws InvalidProtocolBufferException
                        {
                            return parsePartialFrom(codedinputstream, extensionregistrylite);
                        }

                    }
;
                    public static final int ATTRIBUTES_FIELD_NUMBER = 1;
                    private List attributes_;
                    private byte memoizedIsInitialized;
                    private int memoizedSerializedSize;
                    private static final long serialVersionUID = 0L;

                    static 
                    {
                        defaultInstance = new Uri(true);
                        defaultInstance.initFields();
                    }





                    private Uri(com.google.protobuf.GeneratedMessage.Builder builder)
                    {
                        super(builder);
                        memoizedIsInitialized = -1;
                        memoizedSerializedSize = -1;
                        unknownFields = builder.getUnknownFields();
                    }

                    private Uri(boolean noInit)
                    {
                        memoizedIsInitialized = -1;
                        memoizedSerializedSize = -1;
                        unknownFields = UnknownFieldSet.getDefaultInstance();
                    }

                    private Uri(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                        throws InvalidProtocolBufferException
                    {
                        int mutable_bitField0_;
                        com.google.protobuf.UnknownFieldSet.Builder unknownFields;
                        memoizedIsInitialized = -1;
                        memoizedSerializedSize = -1;
                        initFields();
                        mutable_bitField0_ = 0;
                        unknownFields = UnknownFieldSet.newBuilder();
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

                                default:
                                    if(!parseUnknownField(input, unknownFields, extensionRegistry, tag))
                                        done = true;
                                    break;

                                case 10: // '\n'
                                    if((mutable_bitField0_ & 1) != 1)
                                    {
                                        attributes_ = new ArrayList();
                                        mutable_bitField0_ |= 1;
                                    }
                                    attributes_.add(input.readMessage(Attribute.PARSER, extensionRegistry));
                                    break;
                                }
                            } while(true);
                        }
                        catch(InvalidProtocolBufferException e)
                        {
                            throw e.setUnfinishedMessage(this);
                        }
                        catch(IOException e)
                        {
                            throw (new InvalidProtocolBufferException(e.getMessage())).setUnfinishedMessage(this);
                        }
                        if((mutable_bitField0_ & 1) == 1)
                            attributes_ = Collections.unmodifiableList(attributes_);
                        this.unknownFields = unknownFields.build();
                        makeExtensionsImmutable();
                        break MISSING_BLOCK_LABEL_234;
                        Exception exception;
                        exception;
                        if((mutable_bitField0_ & 1) == 1)
                            attributes_ = Collections.unmodifiableList(attributes_);
                        this.unknownFields = unknownFields.build();
                        makeExtensionsImmutable();
                        throw exception;
                    }


                }

                public static interface UriOrBuilder
                    extends MessageOrBuilder
                {

                    public abstract List getAttributesList();

                    public abstract Attribute getAttributes(int i);

                    public abstract int getAttributesCount();

                    public abstract List getAttributesOrBuilderList();

                    public abstract AttributeOrBuilder getAttributesOrBuilder(int i);
                }

                public static final class Intent extends GeneratedMessage
                    implements IntentOrBuilder
                {
                    public static final class Builder extends com.google.protobuf.GeneratedMessage.Builder
                        implements IntentOrBuilder
                    {

                        public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
                        {
                            return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_ExitPoint_Intent_descriptor;
                        }

                        protected com.google.protobuf.GeneratedMessage.FieldAccessorTable internalGetFieldAccessorTable()
                        {
                            return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_ExitPoint_Intent_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/jimple/infoflow/android/iccta/Ic3Data$Application$Component$ExitPoint$Intent, soot/jimple/infoflow/android/iccta/Ic3Data$Application$Component$ExitPoint$Intent$Builder);
                        }

                        private void maybeForceBuilderInitialization()
                        {
                            if(Builder)
                                getAttributesFieldBuilder();
                        }

                        private static Builder create()
                        {
                            return new Builder();
                        }

                        public Builder clear()
                        {
                            super.clear();
                            if(attributesBuilder_ == null)
                            {
                                attributes_ = Collections.emptyList();
                                bitField0_ = bitField0_ & -2;
                            } else
                            {
                                attributesBuilder_.clear();
                            }
                            permission_ = "";
                            bitField0_ = bitField0_ & -3;
                            return this;
                        }

                        public Builder clone()
                        {
                            return create().mergeFrom(buildPartial());
                        }

                        public com.google.protobuf.Descriptors.Descriptor getDescriptorForType()
                        {
                            return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_ExitPoint_Intent_descriptor;
                        }

                        public Intent getDefaultInstanceForType()
                        {
                            return Intent.getDefaultInstance();
                        }

                        public Intent build()
                        {
                            Intent result = buildPartial();
                            if(!result.isInitialized())
                                throw newUninitializedMessageException(result);
                            else
                                return result;
                        }

                        public Intent buildPartial()
                        {
                            Intent result = new Intent(this);
                            int from_bitField0_ = bitField0_;
                            int to_bitField0_ = 0;
                            if(attributesBuilder_ == null)
                            {
                                if((bitField0_ & 1) == 1)
                                {
                                    attributes_ = Collections.unmodifiableList(attributes_);
                                    bitField0_ = bitField0_ & -2;
                                }
                                result.attributes_ = attributes_;
                            } else
                            {
                                result.attributes_ = attributesBuilder_.build();
                            }
                            if((from_bitField0_ & 2) == 2)
                                to_bitField0_ |= 1;
                            result.permission_ = permission_;
                            result.bitField0_ = to_bitField0_;
                            onBuilt();
                            return result;
                        }

                        public Builder mergeFrom(Message other)
                        {
                            if(other instanceof Intent)
                            {
                                return mergeFrom((Intent)other);
                            } else
                            {
                                super.mergeFrom(other);
                                return this;
                            }
                        }

                        public Builder mergeFrom(Intent other)
                        {
                            if(other == Intent.getDefaultInstance())
                                return this;
                            if(attributesBuilder_ == null)
                            {
                                if(!other.attributes_.isEmpty())
                                {
                                    if(attributes_.isEmpty())
                                    {
                                        attributes_ = other.attributes_;
                                        bitField0_ = bitField0_ & -2;
                                    } else
                                    {
                                        ensureAttributesIsMutable();
                                        attributes_.addAll(other.attributes_);
                                    }
                                    onChanged();
                                }
                            } else
                            if(!other.attributes_.isEmpty())
                                if(attributesBuilder_.isEmpty())
                                {
                                    attributesBuilder_.dispose();
                                    attributesBuilder_ = null;
                                    attributes_ = other.attributes_;
                                    bitField0_ = bitField0_ & -2;
                                    attributesBuilder_ = Builder ? getAttributesFieldBuilder() : null;
                                } else
                                {
                                    attributesBuilder_.addAllMessages(other.attributes_);
                                }
                            if(other.hasPermission())
                            {
                                bitField0_ |= 2;
                                permission_ = other.permission_;
                                onChanged();
                            }
                            mergeUnknownFields(other.getUnknownFields());
                            return this;
                        }

                        public final boolean isInitialized()
                        {
                            return true;
                        }

                        public Builder mergeFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                            throws IOException
                        {
                            Intent parsedMessage = null;
                            try
                            {
                                parsedMessage = (Intent)Intent.PARSER.parsePartialFrom(input, extensionRegistry);
                            }
                            catch(InvalidProtocolBufferException e)
                            {
                                parsedMessage = (Intent)e.getUnfinishedMessage();
                                throw e;
                            }
                            if(parsedMessage != null)
                                mergeFrom(parsedMessage);
                            break MISSING_BLOCK_LABEL_58;
                            Exception exception;
                            exception;
                            if(parsedMessage != null)
                                mergeFrom(parsedMessage);
                            throw exception;
                            return this;
                        }

                        private void ensureAttributesIsMutable()
                        {
                            if((bitField0_ & 1) != 1)
                            {
                                attributes_ = new ArrayList(attributes_);
                                bitField0_ |= 1;
                            }
                        }

                        public List getAttributesList()
                        {
                            if(attributesBuilder_ == null)
                                return Collections.unmodifiableList(attributes_);
                            else
                                return attributesBuilder_.getMessageList();
                        }

                        public int getAttributesCount()
                        {
                            if(attributesBuilder_ == null)
                                return attributes_.size();
                            else
                                return attributesBuilder_.getCount();
                        }

                        public Attribute getAttributes(int index)
                        {
                            if(attributesBuilder_ == null)
                                return (Attribute)attributes_.get(index);
                            else
                                return (Attribute)attributesBuilder_.getMessage(index);
                        }

                        public Builder setAttributes(int index, Attribute value)
                        {
                            if(attributesBuilder_ == null)
                            {
                                if(value == null)
                                    throw new NullPointerException();
                                ensureAttributesIsMutable();
                                attributes_.set(index, value);
                                onChanged();
                            } else
                            {
                                attributesBuilder_.setMessage(index, value);
                            }
                            return this;
                        }

                        public Builder setAttributes(int index, Attribute.Builder builderForValue)
                        {
                            if(attributesBuilder_ == null)
                            {
                                ensureAttributesIsMutable();
                                attributes_.set(index, builderForValue.build());
                                onChanged();
                            } else
                            {
                                attributesBuilder_.setMessage(index, builderForValue.build());
                            }
                            return this;
                        }

                        public Builder addAttributes(Attribute value)
                        {
                            if(attributesBuilder_ == null)
                            {
                                if(value == null)
                                    throw new NullPointerException();
                                ensureAttributesIsMutable();
                                attributes_.add(value);
                                onChanged();
                            } else
                            {
                                attributesBuilder_.addMessage(value);
                            }
                            return this;
                        }

                        public Builder addAttributes(int index, Attribute value)
                        {
                            if(attributesBuilder_ == null)
                            {
                                if(value == null)
                                    throw new NullPointerException();
                                ensureAttributesIsMutable();
                                attributes_.add(index, value);
                                onChanged();
                            } else
                            {
                                attributesBuilder_.addMessage(index, value);
                            }
                            return this;
                        }

                        public Builder addAttributes(Attribute.Builder builderForValue)
                        {
                            if(attributesBuilder_ == null)
                            {
                                ensureAttributesIsMutable();
                                attributes_.add(builderForValue.build());
                                onChanged();
                            } else
                            {
                                attributesBuilder_.addMessage(builderForValue.build());
                            }
                            return this;
                        }

                        public Builder addAttributes(int index, Attribute.Builder builderForValue)
                        {
                            if(attributesBuilder_ == null)
                            {
                                ensureAttributesIsMutable();
                                attributes_.add(index, builderForValue.build());
                                onChanged();
                            } else
                            {
                                attributesBuilder_.addMessage(index, builderForValue.build());
                            }
                            return this;
                        }

                        public Builder addAllAttributes(Iterable values)
                        {
                            if(attributesBuilder_ == null)
                            {
                                ensureAttributesIsMutable();
                                com.google.protobuf.GeneratedMessage.Builder.addAll(values, attributes_);
                                onChanged();
                            } else
                            {
                                attributesBuilder_.addAllMessages(values);
                            }
                            return this;
                        }

                        public Builder clearAttributes()
                        {
                            if(attributesBuilder_ == null)
                            {
                                attributes_ = Collections.emptyList();
                                bitField0_ = bitField0_ & -2;
                                onChanged();
                            } else
                            {
                                attributesBuilder_.clear();
                            }
                            return this;
                        }

                        public Builder removeAttributes(int index)
                        {
                            if(attributesBuilder_ == null)
                            {
                                ensureAttributesIsMutable();
                                attributes_.remove(index);
                                onChanged();
                            } else
                            {
                                attributesBuilder_.remove(index);
                            }
                            return this;
                        }

                        public Attribute.Builder getAttributesBuilder(int index)
                        {
                            return (Attribute.Builder)getAttributesFieldBuilder().getBuilder(index);
                        }

                        public AttributeOrBuilder getAttributesOrBuilder(int index)
                        {
                            if(attributesBuilder_ == null)
                                return (AttributeOrBuilder)attributes_.get(index);
                            else
                                return (AttributeOrBuilder)attributesBuilder_.getMessageOrBuilder(index);
                        }

                        public List getAttributesOrBuilderList()
                        {
                            if(attributesBuilder_ != null)
                                return attributesBuilder_.getMessageOrBuilderList();
                            else
                                return Collections.unmodifiableList(attributes_);
                        }

                        public Attribute.Builder addAttributesBuilder()
                        {
                            return (Attribute.Builder)getAttributesFieldBuilder().addBuilder(Attribute.getDefaultInstance());
                        }

                        public Attribute.Builder addAttributesBuilder(int index)
                        {
                            return (Attribute.Builder)getAttributesFieldBuilder().addBuilder(index, Attribute.getDefaultInstance());
                        }

                        public List getAttributesBuilderList()
                        {
                            return getAttributesFieldBuilder().getBuilderList();
                        }

                        private RepeatedFieldBuilder getAttributesFieldBuilder()
                        {
                            if(attributesBuilder_ == null)
                            {
                                attributesBuilder_ = new RepeatedFieldBuilder(attributes_, (bitField0_ & 1) == 1, getParentForChildren(), isClean());
                                attributes_ = null;
                            }
                            return attributesBuilder_;
                        }

                        public boolean hasPermission()
                        {
                            return (bitField0_ & 2) == 2;
                        }

                        public String getPermission()
                        {
                            Object ref = permission_;
                            if(!(ref instanceof String))
                            {
                                String s = ((ByteString)ref).toStringUtf8();
                                permission_ = s;
                                return s;
                            } else
                            {
                                return (String)ref;
                            }
                        }

                        public ByteString getPermissionBytes()
                        {
                            Object ref = permission_;
                            if(ref instanceof String)
                            {
                                ByteString b = ByteString.copyFromUtf8((String)ref);
                                permission_ = b;
                                return b;
                            } else
                            {
                                return (ByteString)ref;
                            }
                        }

                        public Builder setPermission(String value)
                        {
                            if(value == null)
                            {
                                throw new NullPointerException();
                            } else
                            {
                                bitField0_ |= 2;
                                permission_ = value;
                                onChanged();
                                return this;
                            }
                        }

                        public Builder clearPermission()
                        {
                            bitField0_ = bitField0_ & -3;
                            permission_ = Intent.getDefaultInstance().getPermission();
                            onChanged();
                            return this;
                        }

                        public Builder setPermissionBytes(ByteString value)
                        {
                            if(value == null)
                            {
                                throw new NullPointerException();
                            } else
                            {
                                bitField0_ |= 2;
                                permission_ = value;
                                onChanged();
                                return this;
                            }
                        }

                        public volatile com.google.protobuf.GeneratedMessage.Builder clear()
                        {
                            return clear();
                        }

                        public volatile com.google.protobuf.GeneratedMessage.Builder clone()
                        {
                            return clone();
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

                        public volatile com.google.protobuf.AbstractMessage.Builder clone()
                        {
                            return clone();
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
                        private List attributes_;
                        private RepeatedFieldBuilder attributesBuilder_;
                        private Object permission_;


                        private Builder()
                        {
                            attributes_ = Collections.emptyList();
                            permission_ = "";
                            maybeForceBuilderInitialization();
                        }

                        private Builder(com.google.protobuf.GeneratedMessage.BuilderParent parent)
                        {
                            super(parent);
                            attributes_ = Collections.emptyList();
                            permission_ = "";
                            maybeForceBuilderInitialization();
                        }

                    }


                    public static Intent getDefaultInstance()
                    {
                        return defaultInstance;
                    }

                    public Intent getDefaultInstanceForType()
                    {
                        return defaultInstance;
                    }

                    public final UnknownFieldSet getUnknownFields()
                    {
                        return unknownFields;
                    }

                    public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
                    {
                        return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_ExitPoint_Intent_descriptor;
                    }

                    protected com.google.protobuf.GeneratedMessage.FieldAccessorTable internalGetFieldAccessorTable()
                    {
                        return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_ExitPoint_Intent_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/jimple/infoflow/android/iccta/Ic3Data$Application$Component$ExitPoint$Intent, soot/jimple/infoflow/android/iccta/Ic3Data$Application$Component$ExitPoint$Intent$Builder);
                    }

                    public Parser getParserForType()
                    {
                        return PARSER;
                    }

                    public List getAttributesList()
                    {
                        return attributes_;
                    }

                    public List getAttributesOrBuilderList()
                    {
                        return attributes_;
                    }

                    public int getAttributesCount()
                    {
                        return attributes_.size();
                    }

                    public Attribute getAttributes(int index)
                    {
                        return (Attribute)attributes_.get(index);
                    }

                    public AttributeOrBuilder getAttributesOrBuilder(int index)
                    {
                        return (AttributeOrBuilder)attributes_.get(index);
                    }

                    public boolean hasPermission()
                    {
                        return (bitField0_ & 1) == 1;
                    }

                    public String getPermission()
                    {
                        Object ref = permission_;
                        if(ref instanceof String)
                            return (String)ref;
                        ByteString bs = (ByteString)ref;
                        String s = bs.toStringUtf8();
                        if(bs.isValidUtf8())
                            permission_ = s;
                        return s;
                    }

                    public ByteString getPermissionBytes()
                    {
                        Object ref = permission_;
                        if(ref instanceof String)
                        {
                            ByteString b = ByteString.copyFromUtf8((String)ref);
                            permission_ = b;
                            return b;
                        } else
                        {
                            return (ByteString)ref;
                        }
                    }

                    private void initFields()
                    {
                        attributes_ = Collections.emptyList();
                        permission_ = "";
                    }

                    public final boolean isInitialized()
                    {
                        byte isInitialized = memoizedIsInitialized;
                        if(isInitialized != -1)
                        {
                            return isInitialized == 1;
                        } else
                        {
                            memoizedIsInitialized = 1;
                            return true;
                        }
                    }

                    public void writeTo(CodedOutputStream output)
                        throws IOException
                    {
                        getSerializedSize();
                        for(int i = 0; i < attributes_.size(); i++)
                            output.writeMessage(1, (MessageLite)attributes_.get(i));

                        if((bitField0_ & 1) == 1)
                            output.writeBytes(2, getPermissionBytes());
                        getUnknownFields().writeTo(output);
                    }

                    public int getSerializedSize()
                    {
                        int size = memoizedSerializedSize;
                        if(size != -1)
                            return size;
                        size = 0;
                        for(int i = 0; i < attributes_.size(); i++)
                            size += CodedOutputStream.computeMessageSize(1, (MessageLite)attributes_.get(i));

                        if((bitField0_ & 1) == 1)
                            size += CodedOutputStream.computeBytesSize(2, getPermissionBytes());
                        size += getUnknownFields().getSerializedSize();
                        memoizedSerializedSize = size;
                        return size;
                    }

                    protected Object writeReplace()
                        throws ObjectStreamException
                    {
                        return super.writeReplace();
                    }

                    public static Intent parseFrom(ByteString data)
                        throws InvalidProtocolBufferException
                    {
                        return (Intent)PARSER.parseFrom(data);
                    }

                    public static Intent parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
                        throws InvalidProtocolBufferException
                    {
                        return (Intent)PARSER.parseFrom(data, extensionRegistry);
                    }

                    public static Intent parseFrom(byte data[])
                        throws InvalidProtocolBufferException
                    {
                        return (Intent)PARSER.parseFrom(data);
                    }

                    public static Intent parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
                        throws InvalidProtocolBufferException
                    {
                        return (Intent)PARSER.parseFrom(data, extensionRegistry);
                    }

                    public static Intent parseFrom(InputStream input)
                        throws IOException
                    {
                        return (Intent)PARSER.parseFrom(input);
                    }

                    public static Intent parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
                        throws IOException
                    {
                        return (Intent)PARSER.parseFrom(input, extensionRegistry);
                    }

                    public static Intent parseDelimitedFrom(InputStream input)
                        throws IOException
                    {
                        return (Intent)PARSER.parseDelimitedFrom(input);
                    }

                    public static Intent parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
                        throws IOException
                    {
                        return (Intent)PARSER.parseDelimitedFrom(input, extensionRegistry);
                    }

                    public static Intent parseFrom(CodedInputStream input)
                        throws IOException
                    {
                        return (Intent)PARSER.parseFrom(input);
                    }

                    public static Intent parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                        throws IOException
                    {
                        return (Intent)PARSER.parseFrom(input, extensionRegistry);
                    }

                    public static Builder newBuilder()
                    {
                        return Builder.create();
                    }

                    public Builder newBuilderForType()
                    {
                        return newBuilder();
                    }

                    public static Builder newBuilder(Intent prototype)
                    {
                        return newBuilder().mergeFrom(prototype);
                    }

                    public Builder toBuilder()
                    {
                        return newBuilder(this);
                    }

                    protected Builder newBuilderForType(com.google.protobuf.GeneratedMessage.BuilderParent parent)
                    {
                        Builder builder = new Builder(parent);
                        return builder;
                    }

                    protected volatile com.google.protobuf.Message.Builder newBuilderForType(com.google.protobuf.GeneratedMessage.BuilderParent builderparent)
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

                    private static final Intent defaultInstance;
                    private final UnknownFieldSet unknownFields;
                    public static Parser PARSER = new AbstractParser() {

                        public Intent parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                            throws InvalidProtocolBufferException
                        {
                            return new Intent(input, extensionRegistry);
                        }

                        public volatile Object parsePartialFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                            throws InvalidProtocolBufferException
                        {
                            return parsePartialFrom(codedinputstream, extensionregistrylite);
                        }

                    }
;
                    private int bitField0_;
                    public static final int ATTRIBUTES_FIELD_NUMBER = 1;
                    private List attributes_;
                    public static final int PERMISSION_FIELD_NUMBER = 2;
                    private Object permission_;
                    private byte memoizedIsInitialized;
                    private int memoizedSerializedSize;
                    private static final long serialVersionUID = 0L;

                    static 
                    {
                        defaultInstance = new Intent(true);
                        defaultInstance.initFields();
                    }








                    private Intent(com.google.protobuf.GeneratedMessage.Builder builder)
                    {
                        super(builder);
                        memoizedIsInitialized = -1;
                        memoizedSerializedSize = -1;
                        unknownFields = builder.getUnknownFields();
                    }

                    private Intent(boolean noInit)
                    {
                        memoizedIsInitialized = -1;
                        memoizedSerializedSize = -1;
                        unknownFields = UnknownFieldSet.getDefaultInstance();
                    }

                    private Intent(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                        throws InvalidProtocolBufferException
                    {
                        int mutable_bitField0_;
                        com.google.protobuf.UnknownFieldSet.Builder unknownFields;
                        memoizedIsInitialized = -1;
                        memoizedSerializedSize = -1;
                        initFields();
                        mutable_bitField0_ = 0;
                        unknownFields = UnknownFieldSet.newBuilder();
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

                                default:
                                    if(!parseUnknownField(input, unknownFields, extensionRegistry, tag))
                                        done = true;
                                    break;

                                case 10: // '\n'
                                    if((mutable_bitField0_ & 1) != 1)
                                    {
                                        attributes_ = new ArrayList();
                                        mutable_bitField0_ |= 1;
                                    }
                                    attributes_.add(input.readMessage(Attribute.PARSER, extensionRegistry));
                                    break;

                                case 18: // '\022'
                                    bitField0_ |= 1;
                                    permission_ = input.readBytes();
                                    break;
                                }
                            } while(true);
                        }
                        catch(InvalidProtocolBufferException e)
                        {
                            throw e.setUnfinishedMessage(this);
                        }
                        catch(IOException e)
                        {
                            throw (new InvalidProtocolBufferException(e.getMessage())).setUnfinishedMessage(this);
                        }
                        if((mutable_bitField0_ & 1) == 1)
                            attributes_ = Collections.unmodifiableList(attributes_);
                        this.unknownFields = unknownFields.build();
                        makeExtensionsImmutable();
                        break MISSING_BLOCK_LABEL_263;
                        Exception exception;
                        exception;
                        if((mutable_bitField0_ & 1) == 1)
                            attributes_ = Collections.unmodifiableList(attributes_);
                        this.unknownFields = unknownFields.build();
                        makeExtensionsImmutable();
                        throw exception;
                    }


                }

                public static interface IntentOrBuilder
                    extends MessageOrBuilder
                {

                    public abstract List getAttributesList();

                    public abstract Attribute getAttributes(int i);

                    public abstract int getAttributesCount();

                    public abstract List getAttributesOrBuilderList();

                    public abstract AttributeOrBuilder getAttributesOrBuilder(int i);

                    public abstract boolean hasPermission();

                    public abstract String getPermission();

                    public abstract ByteString getPermissionBytes();
                }


                public static ExitPoint getDefaultInstance()
                {
                    return defaultInstance;
                }

                public ExitPoint getDefaultInstanceForType()
                {
                    return defaultInstance;
                }

                public final UnknownFieldSet getUnknownFields()
                {
                    return unknownFields;
                }

                public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
                {
                    return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_ExitPoint_descriptor;
                }

                protected com.google.protobuf.GeneratedMessage.FieldAccessorTable internalGetFieldAccessorTable()
                {
                    return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_ExitPoint_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/jimple/infoflow/android/iccta/Ic3Data$Application$Component$ExitPoint, soot/jimple/infoflow/android/iccta/Ic3Data$Application$Component$ExitPoint$Builder);
                }

                public Parser getParserForType()
                {
                    return PARSER;
                }

                public boolean hasInstruction()
                {
                    return (bitField0_ & 1) == 1;
                }

                public Instruction getInstruction()
                {
                    return instruction_;
                }

                public InstructionOrBuilder getInstructionOrBuilder()
                {
                    return instruction_;
                }

                public boolean hasKind()
                {
                    return (bitField0_ & 2) == 2;
                }

                public ComponentKind getKind()
                {
                    return kind_;
                }

                public boolean hasMissing()
                {
                    return (bitField0_ & 4) == 4;
                }

                public int getMissing()
                {
                    return missing_;
                }

                public List getIntentsList()
                {
                    return intents_;
                }

                public List getIntentsOrBuilderList()
                {
                    return intents_;
                }

                public int getIntentsCount()
                {
                    return intents_.size();
                }

                public Intent getIntents(int index)
                {
                    return (Intent)intents_.get(index);
                }

                public IntentOrBuilder getIntentsOrBuilder(int index)
                {
                    return (IntentOrBuilder)intents_.get(index);
                }

                public List getUrisList()
                {
                    return uris_;
                }

                public List getUrisOrBuilderList()
                {
                    return uris_;
                }

                public int getUrisCount()
                {
                    return uris_.size();
                }

                public Uri getUris(int index)
                {
                    return (Uri)uris_.get(index);
                }

                public UriOrBuilder getUrisOrBuilder(int index)
                {
                    return (UriOrBuilder)uris_.get(index);
                }

                private void initFields()
                {
                    instruction_ = Instruction.getDefaultInstance();
                    kind_ = ComponentKind.ACTIVITY;
                    missing_ = 0;
                    intents_ = Collections.emptyList();
                    uris_ = Collections.emptyList();
                }

                public final boolean isInitialized()
                {
                    byte isInitialized = memoizedIsInitialized;
                    if(isInitialized != -1)
                    {
                        return isInitialized == 1;
                    } else
                    {
                        memoizedIsInitialized = 1;
                        return true;
                    }
                }

                public void writeTo(CodedOutputStream output)
                    throws IOException
                {
                    getSerializedSize();
                    if((bitField0_ & 1) == 1)
                        output.writeMessage(1, instruction_);
                    if((bitField0_ & 2) == 2)
                        output.writeEnum(2, kind_.getNumber());
                    if((bitField0_ & 4) == 4)
                        output.writeUInt32(3, missing_);
                    for(int i = 0; i < intents_.size(); i++)
                        output.writeMessage(4, (MessageLite)intents_.get(i));

                    for(int i = 0; i < uris_.size(); i++)
                        output.writeMessage(5, (MessageLite)uris_.get(i));

                    getUnknownFields().writeTo(output);
                }

                public int getSerializedSize()
                {
                    int size = memoizedSerializedSize;
                    if(size != -1)
                        return size;
                    size = 0;
                    if((bitField0_ & 1) == 1)
                        size += CodedOutputStream.computeMessageSize(1, instruction_);
                    if((bitField0_ & 2) == 2)
                        size += CodedOutputStream.computeEnumSize(2, kind_.getNumber());
                    if((bitField0_ & 4) == 4)
                        size += CodedOutputStream.computeUInt32Size(3, missing_);
                    for(int i = 0; i < intents_.size(); i++)
                        size += CodedOutputStream.computeMessageSize(4, (MessageLite)intents_.get(i));

                    for(int i = 0; i < uris_.size(); i++)
                        size += CodedOutputStream.computeMessageSize(5, (MessageLite)uris_.get(i));

                    size += getUnknownFields().getSerializedSize();
                    memoizedSerializedSize = size;
                    return size;
                }

                protected Object writeReplace()
                    throws ObjectStreamException
                {
                    return super.writeReplace();
                }

                public static ExitPoint parseFrom(ByteString data)
                    throws InvalidProtocolBufferException
                {
                    return (ExitPoint)PARSER.parseFrom(data);
                }

                public static ExitPoint parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
                    throws InvalidProtocolBufferException
                {
                    return (ExitPoint)PARSER.parseFrom(data, extensionRegistry);
                }

                public static ExitPoint parseFrom(byte data[])
                    throws InvalidProtocolBufferException
                {
                    return (ExitPoint)PARSER.parseFrom(data);
                }

                public static ExitPoint parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
                    throws InvalidProtocolBufferException
                {
                    return (ExitPoint)PARSER.parseFrom(data, extensionRegistry);
                }

                public static ExitPoint parseFrom(InputStream input)
                    throws IOException
                {
                    return (ExitPoint)PARSER.parseFrom(input);
                }

                public static ExitPoint parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
                    throws IOException
                {
                    return (ExitPoint)PARSER.parseFrom(input, extensionRegistry);
                }

                public static ExitPoint parseDelimitedFrom(InputStream input)
                    throws IOException
                {
                    return (ExitPoint)PARSER.parseDelimitedFrom(input);
                }

                public static ExitPoint parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
                    throws IOException
                {
                    return (ExitPoint)PARSER.parseDelimitedFrom(input, extensionRegistry);
                }

                public static ExitPoint parseFrom(CodedInputStream input)
                    throws IOException
                {
                    return (ExitPoint)PARSER.parseFrom(input);
                }

                public static ExitPoint parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                    throws IOException
                {
                    return (ExitPoint)PARSER.parseFrom(input, extensionRegistry);
                }

                public static Builder newBuilder()
                {
                    return Builder.create();
                }

                public Builder newBuilderForType()
                {
                    return newBuilder();
                }

                public static Builder newBuilder(ExitPoint prototype)
                {
                    return newBuilder().mergeFrom(prototype);
                }

                public Builder toBuilder()
                {
                    return newBuilder(this);
                }

                protected Builder newBuilderForType(com.google.protobuf.GeneratedMessage.BuilderParent parent)
                {
                    Builder builder = new Builder(parent);
                    return builder;
                }

                protected volatile com.google.protobuf.Message.Builder newBuilderForType(com.google.protobuf.GeneratedMessage.BuilderParent builderparent)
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

                private static final ExitPoint defaultInstance;
                private final UnknownFieldSet unknownFields;
                public static Parser PARSER = new AbstractParser() {

                    public ExitPoint parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                        throws InvalidProtocolBufferException
                    {
                        return new ExitPoint(input, extensionRegistry);
                    }

                    public volatile Object parsePartialFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                        throws InvalidProtocolBufferException
                    {
                        return parsePartialFrom(codedinputstream, extensionregistrylite);
                    }

                }
;
                private int bitField0_;
                public static final int INSTRUCTION_FIELD_NUMBER = 1;
                private Instruction instruction_;
                public static final int KIND_FIELD_NUMBER = 2;
                private ComponentKind kind_;
                public static final int MISSING_FIELD_NUMBER = 3;
                private int missing_;
                public static final int INTENTS_FIELD_NUMBER = 4;
                private List intents_;
                public static final int URIS_FIELD_NUMBER = 5;
                private List uris_;
                private byte memoizedIsInitialized;
                private int memoizedSerializedSize;
                private static final long serialVersionUID = 0L;

                static 
                {
                    defaultInstance = new ExitPoint(true);
                    defaultInstance.initFields();
                }












                private ExitPoint(com.google.protobuf.GeneratedMessage.Builder builder)
                {
                    super(builder);
                    memoizedIsInitialized = -1;
                    memoizedSerializedSize = -1;
                    unknownFields = builder.getUnknownFields();
                }

                private ExitPoint(boolean noInit)
                {
                    memoizedIsInitialized = -1;
                    memoizedSerializedSize = -1;
                    unknownFields = UnknownFieldSet.getDefaultInstance();
                }

                private ExitPoint(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                    throws InvalidProtocolBufferException
                {
                    int mutable_bitField0_;
                    com.google.protobuf.UnknownFieldSet.Builder unknownFields;
                    memoizedIsInitialized = -1;
                    memoizedSerializedSize = -1;
                    initFields();
                    mutable_bitField0_ = 0;
                    unknownFields = UnknownFieldSet.newBuilder();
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

                            default:
                                if(!parseUnknownField(input, unknownFields, extensionRegistry, tag))
                                    done = true;
                                break;

                            case 10: // '\n'
                                Instruction.Builder subBuilder = null;
                                if((bitField0_ & 1) == 1)
                                    subBuilder = instruction_.toBuilder();
                                instruction_ = (Instruction)input.readMessage(Instruction.PARSER, extensionRegistry);
                                if(subBuilder != null)
                                {
                                    subBuilder.mergeFrom(instruction_);
                                    instruction_ = subBuilder.buildPartial();
                                }
                                bitField0_ |= 1;
                                break;

                            case 16: // '\020'
                                int rawValue = input.readEnum();
                                ComponentKind value = ComponentKind.valueOf(rawValue);
                                if(value == null)
                                {
                                    unknownFields.mergeVarintField(2, rawValue);
                                } else
                                {
                                    bitField0_ |= 2;
                                    kind_ = value;
                                }
                                break;

                            case 24: // '\030'
                                bitField0_ |= 4;
                                missing_ = input.readUInt32();
                                break;

                            case 34: // '"'
                                if((mutable_bitField0_ & 8) != 8)
                                {
                                    intents_ = new ArrayList();
                                    mutable_bitField0_ |= 8;
                                }
                                intents_.add(input.readMessage(Intent.PARSER, extensionRegistry));
                                break;

                            case 42: // '*'
                                if((mutable_bitField0_ & 0x10) != 16)
                                {
                                    uris_ = new ArrayList();
                                    mutable_bitField0_ |= 0x10;
                                }
                                uris_.add(input.readMessage(Uri.PARSER, extensionRegistry));
                                break;
                            }
                        } while(true);
                    }
                    catch(InvalidProtocolBufferException e)
                    {
                        throw e.setUnfinishedMessage(this);
                    }
                    catch(IOException e)
                    {
                        throw (new InvalidProtocolBufferException(e.getMessage())).setUnfinishedMessage(this);
                    }
                    if((mutable_bitField0_ & 8) == 8)
                        intents_ = Collections.unmodifiableList(intents_);
                    if((mutable_bitField0_ & 0x10) == 16)
                        uris_ = Collections.unmodifiableList(uris_);
                    this.unknownFields = unknownFields.build();
                    makeExtensionsImmutable();
                    break MISSING_BLOCK_LABEL_503;
                    Exception exception;
                    exception;
                    if((mutable_bitField0_ & 8) == 8)
                        intents_ = Collections.unmodifiableList(intents_);
                    if((mutable_bitField0_ & 0x10) == 16)
                        uris_ = Collections.unmodifiableList(uris_);
                    this.unknownFields = unknownFields.build();
                    makeExtensionsImmutable();
                    throw exception;
                }


            }

            public static interface ExitPointOrBuilder
                extends MessageOrBuilder
            {

                public abstract boolean hasInstruction();

                public abstract Instruction getInstruction();

                public abstract InstructionOrBuilder getInstructionOrBuilder();

                public abstract boolean hasKind();

                public abstract ComponentKind getKind();

                public abstract boolean hasMissing();

                public abstract int getMissing();

                public abstract List getIntentsList();

                public abstract ExitPoint.Intent getIntents(int i);

                public abstract int getIntentsCount();

                public abstract List getIntentsOrBuilderList();

                public abstract ExitPoint.IntentOrBuilder getIntentsOrBuilder(int i);

                public abstract List getUrisList();

                public abstract ExitPoint.Uri getUris(int i);

                public abstract int getUrisCount();

                public abstract List getUrisOrBuilderList();

                public abstract ExitPoint.UriOrBuilder getUrisOrBuilder(int i);
            }

            public static final class Instruction extends GeneratedMessage
                implements InstructionOrBuilder
            {

                public static Instruction getDefaultInstance()
                {
                    return defaultInstance;
                }

                public Instruction getDefaultInstanceForType()
                {
                    return defaultInstance;
                }

                public final UnknownFieldSet getUnknownFields()
                {
                    return unknownFields;
                }

                public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
                {
                    return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_Instruction_descriptor;
                }

                protected com.google.protobuf.GeneratedMessage.FieldAccessorTable internalGetFieldAccessorTable()
                {
                    return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_Instruction_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/jimple/infoflow/android/iccta/Ic3Data$Application$Component$Instruction, soot/jimple/infoflow/android/iccta/Ic3Data$Application$Component$Instruction$Builder);
                }

                public Parser getParserForType()
                {
                    return PARSER;
                }

                public boolean hasStatement()
                {
                    return (bitField0_ & 1) == 1;
                }

                public String getStatement()
                {
                    Object ref = statement_;
                    if(ref instanceof String)
                        return (String)ref;
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    if(bs.isValidUtf8())
                        statement_ = s;
                    return s;
                }

                public ByteString getStatementBytes()
                {
                    Object ref = statement_;
                    if(ref instanceof String)
                    {
                        ByteString b = ByteString.copyFromUtf8((String)ref);
                        statement_ = b;
                        return b;
                    } else
                    {
                        return (ByteString)ref;
                    }
                }

                public boolean hasClassName()
                {
                    return (bitField0_ & 2) == 2;
                }

                public String getClassName()
                {
                    Object ref = className_;
                    if(ref instanceof String)
                        return (String)ref;
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    if(bs.isValidUtf8())
                        className_ = s;
                    return s;
                }

                public ByteString getClassNameBytes()
                {
                    Object ref = className_;
                    if(ref instanceof String)
                    {
                        ByteString b = ByteString.copyFromUtf8((String)ref);
                        className_ = b;
                        return b;
                    } else
                    {
                        return (ByteString)ref;
                    }
                }

                public boolean hasMethod()
                {
                    return (bitField0_ & 4) == 4;
                }

                public String getMethod()
                {
                    Object ref = method_;
                    if(ref instanceof String)
                        return (String)ref;
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    if(bs.isValidUtf8())
                        method_ = s;
                    return s;
                }

                public ByteString getMethodBytes()
                {
                    Object ref = method_;
                    if(ref instanceof String)
                    {
                        ByteString b = ByteString.copyFromUtf8((String)ref);
                        method_ = b;
                        return b;
                    } else
                    {
                        return (ByteString)ref;
                    }
                }

                public boolean hasId()
                {
                    return (bitField0_ & 8) == 8;
                }

                public int getId()
                {
                    return id_;
                }

                private void initFields()
                {
                    statement_ = "";
                    className_ = "";
                    method_ = "";
                    id_ = 0;
                }

                public final boolean isInitialized()
                {
                    byte isInitialized = memoizedIsInitialized;
                    if(isInitialized != -1)
                    {
                        return isInitialized == 1;
                    } else
                    {
                        memoizedIsInitialized = 1;
                        return true;
                    }
                }

                public void writeTo(CodedOutputStream output)
                    throws IOException
                {
                    getSerializedSize();
                    if((bitField0_ & 1) == 1)
                        output.writeBytes(1, getStatementBytes());
                    if((bitField0_ & 2) == 2)
                        output.writeBytes(2, getClassNameBytes());
                    if((bitField0_ & 4) == 4)
                        output.writeBytes(3, getMethodBytes());
                    if((bitField0_ & 8) == 8)
                        output.writeUInt32(4, id_);
                    getUnknownFields().writeTo(output);
                }

                public int getSerializedSize()
                {
                    int size = memoizedSerializedSize;
                    if(size != -1)
                        return size;
                    size = 0;
                    if((bitField0_ & 1) == 1)
                        size += CodedOutputStream.computeBytesSize(1, getStatementBytes());
                    if((bitField0_ & 2) == 2)
                        size += CodedOutputStream.computeBytesSize(2, getClassNameBytes());
                    if((bitField0_ & 4) == 4)
                        size += CodedOutputStream.computeBytesSize(3, getMethodBytes());
                    if((bitField0_ & 8) == 8)
                        size += CodedOutputStream.computeUInt32Size(4, id_);
                    size += getUnknownFields().getSerializedSize();
                    memoizedSerializedSize = size;
                    return size;
                }

                protected Object writeReplace()
                    throws ObjectStreamException
                {
                    return super.writeReplace();
                }

                public static Instruction parseFrom(ByteString data)
                    throws InvalidProtocolBufferException
                {
                    return (Instruction)PARSER.parseFrom(data);
                }

                public static Instruction parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
                    throws InvalidProtocolBufferException
                {
                    return (Instruction)PARSER.parseFrom(data, extensionRegistry);
                }

                public static Instruction parseFrom(byte data[])
                    throws InvalidProtocolBufferException
                {
                    return (Instruction)PARSER.parseFrom(data);
                }

                public static Instruction parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
                    throws InvalidProtocolBufferException
                {
                    return (Instruction)PARSER.parseFrom(data, extensionRegistry);
                }

                public static Instruction parseFrom(InputStream input)
                    throws IOException
                {
                    return (Instruction)PARSER.parseFrom(input);
                }

                public static Instruction parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
                    throws IOException
                {
                    return (Instruction)PARSER.parseFrom(input, extensionRegistry);
                }

                public static Instruction parseDelimitedFrom(InputStream input)
                    throws IOException
                {
                    return (Instruction)PARSER.parseDelimitedFrom(input);
                }

                public static Instruction parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
                    throws IOException
                {
                    return (Instruction)PARSER.parseDelimitedFrom(input, extensionRegistry);
                }

                public static Instruction parseFrom(CodedInputStream input)
                    throws IOException
                {
                    return (Instruction)PARSER.parseFrom(input);
                }

                public static Instruction parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                    throws IOException
                {
                    return (Instruction)PARSER.parseFrom(input, extensionRegistry);
                }

                public static Builder newBuilder()
                {
                    return Builder.access._mth4900();
                }

                public Builder newBuilderForType()
                {
                    return newBuilder();
                }

                public static Builder newBuilder(Instruction prototype)
                {
                    return newBuilder().mergeFrom(prototype);
                }

                public Builder toBuilder()
                {
                    return newBuilder(this);
                }

                protected Builder newBuilderForType(com.google.protobuf.GeneratedMessage.BuilderParent parent)
                {
                    Builder builder = new Builder(parent);
                    return builder;
                }

                protected volatile com.google.protobuf.Message.Builder newBuilderForType(com.google.protobuf.GeneratedMessage.BuilderParent builderparent)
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

                private static final Instruction defaultInstance;
                private final UnknownFieldSet unknownFields;
                public static Parser PARSER = new AbstractParser() {

                    public Instruction parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                        throws InvalidProtocolBufferException
                    {
                        return new Instruction(input, extensionRegistry);
                    }

                    public volatile Object parsePartialFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                        throws InvalidProtocolBufferException
                    {
                        return parsePartialFrom(codedinputstream, extensionregistrylite);
                    }

                }
;
                private int bitField0_;
                public static final int STATEMENT_FIELD_NUMBER = 1;
                private Object statement_;
                public static final int CLASS_NAME_FIELD_NUMBER = 2;
                private Object className_;
                public static final int METHOD_FIELD_NUMBER = 3;
                private Object method_;
                public static final int ID_FIELD_NUMBER = 4;
                private int id_;
                private byte memoizedIsInitialized;
                private int memoizedSerializedSize;
                private static final long serialVersionUID = 0L;

                static 
                {
                    defaultInstance = new Instruction(true);
                    defaultInstance.initFields();
                }










                private Instruction(com.google.protobuf.GeneratedMessage.Builder builder)
                {
                    super(builder);
                    memoizedIsInitialized = -1;
                    memoizedSerializedSize = -1;
                    unknownFields = builder.getUnknownFields();
                }

                private Instruction(boolean noInit)
                {
                    memoizedIsInitialized = -1;
                    memoizedSerializedSize = -1;
                    unknownFields = UnknownFieldSet.getDefaultInstance();
                }

                private Instruction(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                    throws InvalidProtocolBufferException
                {
                    com.google.protobuf.UnknownFieldSet.Builder unknownFields;
                    memoizedIsInitialized = -1;
                    memoizedSerializedSize = -1;
                    initFields();
                    int mutable_bitField0_ = 0;
                    unknownFields = UnknownFieldSet.newBuilder();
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

                            default:
                                if(!parseUnknownField(input, unknownFields, extensionRegistry, tag))
                                    done = true;
                                break;

                            case 10: // '\n'
                                bitField0_ |= 1;
                                statement_ = input.readBytes();
                                break;

                            case 18: // '\022'
                                bitField0_ |= 2;
                                className_ = input.readBytes();
                                break;

                            case 26: // '\032'
                                bitField0_ |= 4;
                                method_ = input.readBytes();
                                break;

                            case 32: // ' '
                                bitField0_ |= 8;
                                id_ = input.readUInt32();
                                break;
                            }
                        } while(true);
                    }
                    catch(InvalidProtocolBufferException e)
                    {
                        throw e.setUnfinishedMessage(this);
                    }
                    catch(IOException e)
                    {
                        throw (new InvalidProtocolBufferException(e.getMessage())).setUnfinishedMessage(this);
                    }
                    this.unknownFields = unknownFields.build();
                    makeExtensionsImmutable();
                    break MISSING_BLOCK_LABEL_264;
                    Exception exception;
                    exception;
                    this.unknownFields = unknownFields.build();
                    makeExtensionsImmutable();
                    throw exception;
                }


            }

            public static interface InstructionOrBuilder
                extends MessageOrBuilder
            {

                public abstract boolean hasStatement();

                public abstract String getStatement();

                public abstract ByteString getStatementBytes();

                public abstract boolean hasClassName();

                public abstract String getClassName();

                public abstract ByteString getClassNameBytes();

                public abstract boolean hasMethod();

                public abstract String getMethod();

                public abstract ByteString getMethodBytes();

                public abstract boolean hasId();

                public abstract int getId();
            }

            public static final class IntentFilter extends GeneratedMessage
                implements IntentFilterOrBuilder
            {
                public static final class Builder extends com.google.protobuf.GeneratedMessage.Builder
                    implements IntentFilterOrBuilder
                {

                    public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
                    {
                        return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_IntentFilter_descriptor;
                    }

                    protected com.google.protobuf.GeneratedMessage.FieldAccessorTable internalGetFieldAccessorTable()
                    {
                        return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_IntentFilter_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/jimple/infoflow/android/iccta/Ic3Data$Application$Component$IntentFilter, soot/jimple/infoflow/android/iccta/Ic3Data$Application$Component$IntentFilter$Builder);
                    }

                    private void maybeForceBuilderInitialization()
                    {
                        if(Builder)
                            getAttributesFieldBuilder();
                    }

                    private static Builder create()
                    {
                        return new Builder();
                    }

                    public Builder clear()
                    {
                        super.clear();
                        if(attributesBuilder_ == null)
                        {
                            attributes_ = Collections.emptyList();
                            bitField0_ = bitField0_ & -2;
                        } else
                        {
                            attributesBuilder_.clear();
                        }
                        return this;
                    }

                    public Builder clone()
                    {
                        return create().mergeFrom(buildPartial());
                    }

                    public com.google.protobuf.Descriptors.Descriptor getDescriptorForType()
                    {
                        return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_IntentFilter_descriptor;
                    }

                    public IntentFilter getDefaultInstanceForType()
                    {
                        return IntentFilter.getDefaultInstance();
                    }

                    public IntentFilter build()
                    {
                        IntentFilter result = buildPartial();
                        if(!result.isInitialized())
                            throw newUninitializedMessageException(result);
                        else
                            return result;
                    }

                    public IntentFilter buildPartial()
                    {
                        IntentFilter result = new IntentFilter(this);
                        int from_bitField0_ = bitField0_;
                        if(attributesBuilder_ == null)
                        {
                            if((bitField0_ & 1) == 1)
                            {
                                attributes_ = Collections.unmodifiableList(attributes_);
                                bitField0_ = bitField0_ & -2;
                            }
                            result.attributes_ = attributes_;
                        } else
                        {
                            result.attributes_ = attributesBuilder_.build();
                        }
                        onBuilt();
                        return result;
                    }

                    public Builder mergeFrom(Message other)
                    {
                        if(other instanceof IntentFilter)
                        {
                            return mergeFrom((IntentFilter)other);
                        } else
                        {
                            super.mergeFrom(other);
                            return this;
                        }
                    }

                    public Builder mergeFrom(IntentFilter other)
                    {
                        if(other == IntentFilter.getDefaultInstance())
                            return this;
                        if(attributesBuilder_ == null)
                        {
                            if(!other.attributes_.isEmpty())
                            {
                                if(attributes_.isEmpty())
                                {
                                    attributes_ = other.attributes_;
                                    bitField0_ = bitField0_ & -2;
                                } else
                                {
                                    ensureAttributesIsMutable();
                                    attributes_.addAll(other.attributes_);
                                }
                                onChanged();
                            }
                        } else
                        if(!other.attributes_.isEmpty())
                            if(attributesBuilder_.isEmpty())
                            {
                                attributesBuilder_.dispose();
                                attributesBuilder_ = null;
                                attributes_ = other.attributes_;
                                bitField0_ = bitField0_ & -2;
                                attributesBuilder_ = Builder ? getAttributesFieldBuilder() : null;
                            } else
                            {
                                attributesBuilder_.addAllMessages(other.attributes_);
                            }
                        mergeUnknownFields(other.getUnknownFields());
                        return this;
                    }

                    public final boolean isInitialized()
                    {
                        return true;
                    }

                    public Builder mergeFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                        throws IOException
                    {
                        IntentFilter parsedMessage = null;
                        try
                        {
                            parsedMessage = (IntentFilter)IntentFilter.PARSER.parsePartialFrom(input, extensionRegistry);
                        }
                        catch(InvalidProtocolBufferException e)
                        {
                            parsedMessage = (IntentFilter)e.getUnfinishedMessage();
                            throw e;
                        }
                        if(parsedMessage != null)
                            mergeFrom(parsedMessage);
                        break MISSING_BLOCK_LABEL_58;
                        Exception exception;
                        exception;
                        if(parsedMessage != null)
                            mergeFrom(parsedMessage);
                        throw exception;
                        return this;
                    }

                    private void ensureAttributesIsMutable()
                    {
                        if((bitField0_ & 1) != 1)
                        {
                            attributes_ = new ArrayList(attributes_);
                            bitField0_ |= 1;
                        }
                    }

                    public List getAttributesList()
                    {
                        if(attributesBuilder_ == null)
                            return Collections.unmodifiableList(attributes_);
                        else
                            return attributesBuilder_.getMessageList();
                    }

                    public int getAttributesCount()
                    {
                        if(attributesBuilder_ == null)
                            return attributes_.size();
                        else
                            return attributesBuilder_.getCount();
                    }

                    public Attribute getAttributes(int index)
                    {
                        if(attributesBuilder_ == null)
                            return (Attribute)attributes_.get(index);
                        else
                            return (Attribute)attributesBuilder_.getMessage(index);
                    }

                    public Builder setAttributes(int index, Attribute value)
                    {
                        if(attributesBuilder_ == null)
                        {
                            if(value == null)
                                throw new NullPointerException();
                            ensureAttributesIsMutable();
                            attributes_.set(index, value);
                            onChanged();
                        } else
                        {
                            attributesBuilder_.setMessage(index, value);
                        }
                        return this;
                    }

                    public Builder setAttributes(int index, Attribute.Builder builderForValue)
                    {
                        if(attributesBuilder_ == null)
                        {
                            ensureAttributesIsMutable();
                            attributes_.set(index, builderForValue.build());
                            onChanged();
                        } else
                        {
                            attributesBuilder_.setMessage(index, builderForValue.build());
                        }
                        return this;
                    }

                    public Builder addAttributes(Attribute value)
                    {
                        if(attributesBuilder_ == null)
                        {
                            if(value == null)
                                throw new NullPointerException();
                            ensureAttributesIsMutable();
                            attributes_.add(value);
                            onChanged();
                        } else
                        {
                            attributesBuilder_.addMessage(value);
                        }
                        return this;
                    }

                    public Builder addAttributes(int index, Attribute value)
                    {
                        if(attributesBuilder_ == null)
                        {
                            if(value == null)
                                throw new NullPointerException();
                            ensureAttributesIsMutable();
                            attributes_.add(index, value);
                            onChanged();
                        } else
                        {
                            attributesBuilder_.addMessage(index, value);
                        }
                        return this;
                    }

                    public Builder addAttributes(Attribute.Builder builderForValue)
                    {
                        if(attributesBuilder_ == null)
                        {
                            ensureAttributesIsMutable();
                            attributes_.add(builderForValue.build());
                            onChanged();
                        } else
                        {
                            attributesBuilder_.addMessage(builderForValue.build());
                        }
                        return this;
                    }

                    public Builder addAttributes(int index, Attribute.Builder builderForValue)
                    {
                        if(attributesBuilder_ == null)
                        {
                            ensureAttributesIsMutable();
                            attributes_.add(index, builderForValue.build());
                            onChanged();
                        } else
                        {
                            attributesBuilder_.addMessage(index, builderForValue.build());
                        }
                        return this;
                    }

                    public Builder addAllAttributes(Iterable values)
                    {
                        if(attributesBuilder_ == null)
                        {
                            ensureAttributesIsMutable();
                            com.google.protobuf.GeneratedMessage.Builder.addAll(values, attributes_);
                            onChanged();
                        } else
                        {
                            attributesBuilder_.addAllMessages(values);
                        }
                        return this;
                    }

                    public Builder clearAttributes()
                    {
                        if(attributesBuilder_ == null)
                        {
                            attributes_ = Collections.emptyList();
                            bitField0_ = bitField0_ & -2;
                            onChanged();
                        } else
                        {
                            attributesBuilder_.clear();
                        }
                        return this;
                    }

                    public Builder removeAttributes(int index)
                    {
                        if(attributesBuilder_ == null)
                        {
                            ensureAttributesIsMutable();
                            attributes_.remove(index);
                            onChanged();
                        } else
                        {
                            attributesBuilder_.remove(index);
                        }
                        return this;
                    }

                    public Attribute.Builder getAttributesBuilder(int index)
                    {
                        return (Attribute.Builder)getAttributesFieldBuilder().getBuilder(index);
                    }

                    public AttributeOrBuilder getAttributesOrBuilder(int index)
                    {
                        if(attributesBuilder_ == null)
                            return (AttributeOrBuilder)attributes_.get(index);
                        else
                            return (AttributeOrBuilder)attributesBuilder_.getMessageOrBuilder(index);
                    }

                    public List getAttributesOrBuilderList()
                    {
                        if(attributesBuilder_ != null)
                            return attributesBuilder_.getMessageOrBuilderList();
                        else
                            return Collections.unmodifiableList(attributes_);
                    }

                    public Attribute.Builder addAttributesBuilder()
                    {
                        return (Attribute.Builder)getAttributesFieldBuilder().addBuilder(Attribute.getDefaultInstance());
                    }

                    public Attribute.Builder addAttributesBuilder(int index)
                    {
                        return (Attribute.Builder)getAttributesFieldBuilder().addBuilder(index, Attribute.getDefaultInstance());
                    }

                    public List getAttributesBuilderList()
                    {
                        return getAttributesFieldBuilder().getBuilderList();
                    }

                    private RepeatedFieldBuilder getAttributesFieldBuilder()
                    {
                        if(attributesBuilder_ == null)
                        {
                            attributesBuilder_ = new RepeatedFieldBuilder(attributes_, (bitField0_ & 1) == 1, getParentForChildren(), isClean());
                            attributes_ = null;
                        }
                        return attributesBuilder_;
                    }

                    public volatile com.google.protobuf.GeneratedMessage.Builder clear()
                    {
                        return clear();
                    }

                    public volatile com.google.protobuf.GeneratedMessage.Builder clone()
                    {
                        return clone();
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

                    public volatile com.google.protobuf.AbstractMessage.Builder clone()
                    {
                        return clone();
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
                    private List attributes_;
                    private RepeatedFieldBuilder attributesBuilder_;


                    private Builder()
                    {
                        attributes_ = Collections.emptyList();
                        maybeForceBuilderInitialization();
                    }

                    private Builder(com.google.protobuf.GeneratedMessage.BuilderParent parent)
                    {
                        super(parent);
                        attributes_ = Collections.emptyList();
                        maybeForceBuilderInitialization();
                    }

                }


                public static IntentFilter getDefaultInstance()
                {
                    return defaultInstance;
                }

                public IntentFilter getDefaultInstanceForType()
                {
                    return defaultInstance;
                }

                public final UnknownFieldSet getUnknownFields()
                {
                    return unknownFields;
                }

                public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
                {
                    return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_IntentFilter_descriptor;
                }

                protected com.google.protobuf.GeneratedMessage.FieldAccessorTable internalGetFieldAccessorTable()
                {
                    return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_IntentFilter_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/jimple/infoflow/android/iccta/Ic3Data$Application$Component$IntentFilter, soot/jimple/infoflow/android/iccta/Ic3Data$Application$Component$IntentFilter$Builder);
                }

                public Parser getParserForType()
                {
                    return PARSER;
                }

                public List getAttributesList()
                {
                    return attributes_;
                }

                public List getAttributesOrBuilderList()
                {
                    return attributes_;
                }

                public int getAttributesCount()
                {
                    return attributes_.size();
                }

                public Attribute getAttributes(int index)
                {
                    return (Attribute)attributes_.get(index);
                }

                public AttributeOrBuilder getAttributesOrBuilder(int index)
                {
                    return (AttributeOrBuilder)attributes_.get(index);
                }

                private void initFields()
                {
                    attributes_ = Collections.emptyList();
                }

                public final boolean isInitialized()
                {
                    byte isInitialized = memoizedIsInitialized;
                    if(isInitialized != -1)
                    {
                        return isInitialized == 1;
                    } else
                    {
                        memoizedIsInitialized = 1;
                        return true;
                    }
                }

                public void writeTo(CodedOutputStream output)
                    throws IOException
                {
                    getSerializedSize();
                    for(int i = 0; i < attributes_.size(); i++)
                        output.writeMessage(1, (MessageLite)attributes_.get(i));

                    getUnknownFields().writeTo(output);
                }

                public int getSerializedSize()
                {
                    int size = memoizedSerializedSize;
                    if(size != -1)
                        return size;
                    size = 0;
                    for(int i = 0; i < attributes_.size(); i++)
                        size += CodedOutputStream.computeMessageSize(1, (MessageLite)attributes_.get(i));

                    size += getUnknownFields().getSerializedSize();
                    memoizedSerializedSize = size;
                    return size;
                }

                protected Object writeReplace()
                    throws ObjectStreamException
                {
                    return super.writeReplace();
                }

                public static IntentFilter parseFrom(ByteString data)
                    throws InvalidProtocolBufferException
                {
                    return (IntentFilter)PARSER.parseFrom(data);
                }

                public static IntentFilter parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
                    throws InvalidProtocolBufferException
                {
                    return (IntentFilter)PARSER.parseFrom(data, extensionRegistry);
                }

                public static IntentFilter parseFrom(byte data[])
                    throws InvalidProtocolBufferException
                {
                    return (IntentFilter)PARSER.parseFrom(data);
                }

                public static IntentFilter parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
                    throws InvalidProtocolBufferException
                {
                    return (IntentFilter)PARSER.parseFrom(data, extensionRegistry);
                }

                public static IntentFilter parseFrom(InputStream input)
                    throws IOException
                {
                    return (IntentFilter)PARSER.parseFrom(input);
                }

                public static IntentFilter parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
                    throws IOException
                {
                    return (IntentFilter)PARSER.parseFrom(input, extensionRegistry);
                }

                public static IntentFilter parseDelimitedFrom(InputStream input)
                    throws IOException
                {
                    return (IntentFilter)PARSER.parseDelimitedFrom(input);
                }

                public static IntentFilter parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
                    throws IOException
                {
                    return (IntentFilter)PARSER.parseDelimitedFrom(input, extensionRegistry);
                }

                public static IntentFilter parseFrom(CodedInputStream input)
                    throws IOException
                {
                    return (IntentFilter)PARSER.parseFrom(input);
                }

                public static IntentFilter parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                    throws IOException
                {
                    return (IntentFilter)PARSER.parseFrom(input, extensionRegistry);
                }

                public static Builder newBuilder()
                {
                    return Builder.create();
                }

                public Builder newBuilderForType()
                {
                    return newBuilder();
                }

                public static Builder newBuilder(IntentFilter prototype)
                {
                    return newBuilder().mergeFrom(prototype);
                }

                public Builder toBuilder()
                {
                    return newBuilder(this);
                }

                protected Builder newBuilderForType(com.google.protobuf.GeneratedMessage.BuilderParent parent)
                {
                    Builder builder = new Builder(parent);
                    return builder;
                }

                protected volatile com.google.protobuf.Message.Builder newBuilderForType(com.google.protobuf.GeneratedMessage.BuilderParent builderparent)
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

                private static final IntentFilter defaultInstance;
                private final UnknownFieldSet unknownFields;
                public static Parser PARSER = new AbstractParser() {

                    public IntentFilter parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                        throws InvalidProtocolBufferException
                    {
                        return new IntentFilter(input, extensionRegistry);
                    }

                    public volatile Object parsePartialFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                        throws InvalidProtocolBufferException
                    {
                        return parsePartialFrom(codedinputstream, extensionregistrylite);
                    }

                }
;
                public static final int ATTRIBUTES_FIELD_NUMBER = 1;
                private List attributes_;
                private byte memoizedIsInitialized;
                private int memoizedSerializedSize;
                private static final long serialVersionUID = 0L;

                static 
                {
                    defaultInstance = new IntentFilter(true);
                    defaultInstance.initFields();
                }





                private IntentFilter(com.google.protobuf.GeneratedMessage.Builder builder)
                {
                    super(builder);
                    memoizedIsInitialized = -1;
                    memoizedSerializedSize = -1;
                    unknownFields = builder.getUnknownFields();
                }

                private IntentFilter(boolean noInit)
                {
                    memoizedIsInitialized = -1;
                    memoizedSerializedSize = -1;
                    unknownFields = UnknownFieldSet.getDefaultInstance();
                }

                private IntentFilter(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                    throws InvalidProtocolBufferException
                {
                    int mutable_bitField0_;
                    com.google.protobuf.UnknownFieldSet.Builder unknownFields;
                    memoizedIsInitialized = -1;
                    memoizedSerializedSize = -1;
                    initFields();
                    mutable_bitField0_ = 0;
                    unknownFields = UnknownFieldSet.newBuilder();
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

                            default:
                                if(!parseUnknownField(input, unknownFields, extensionRegistry, tag))
                                    done = true;
                                break;

                            case 10: // '\n'
                                if((mutable_bitField0_ & 1) != 1)
                                {
                                    attributes_ = new ArrayList();
                                    mutable_bitField0_ |= 1;
                                }
                                attributes_.add(input.readMessage(Attribute.PARSER, extensionRegistry));
                                break;
                            }
                        } while(true);
                    }
                    catch(InvalidProtocolBufferException e)
                    {
                        throw e.setUnfinishedMessage(this);
                    }
                    catch(IOException e)
                    {
                        throw (new InvalidProtocolBufferException(e.getMessage())).setUnfinishedMessage(this);
                    }
                    if((mutable_bitField0_ & 1) == 1)
                        attributes_ = Collections.unmodifiableList(attributes_);
                    this.unknownFields = unknownFields.build();
                    makeExtensionsImmutable();
                    break MISSING_BLOCK_LABEL_234;
                    Exception exception;
                    exception;
                    if((mutable_bitField0_ & 1) == 1)
                        attributes_ = Collections.unmodifiableList(attributes_);
                    this.unknownFields = unknownFields.build();
                    makeExtensionsImmutable();
                    throw exception;
                }


            }

            public static interface IntentFilterOrBuilder
                extends MessageOrBuilder
            {

                public abstract List getAttributesList();

                public abstract Attribute getAttributes(int i);

                public abstract int getAttributesCount();

                public abstract List getAttributesOrBuilderList();

                public abstract AttributeOrBuilder getAttributesOrBuilder(int i);
            }

            public static final class Extra extends GeneratedMessage
                implements ExtraOrBuilder
            {
                public static final class Builder extends com.google.protobuf.GeneratedMessage.Builder
                    implements ExtraOrBuilder
                {

                    public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
                    {
                        return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_Extra_descriptor;
                    }

                    protected com.google.protobuf.GeneratedMessage.FieldAccessorTable internalGetFieldAccessorTable()
                    {
                        return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_Extra_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/jimple/infoflow/android/iccta/Ic3Data$Application$Component$Extra, soot/jimple/infoflow/android/iccta/Ic3Data$Application$Component$Extra$Builder);
                    }

                    private void maybeForceBuilderInitialization()
                    {
                        if(soot.jimple.infoflow.android.iccta.Ic3Data$Application$Component$Extra)
                            getInstructionFieldBuilder();
                    }

                    private static Builder create()
                    {
                        return new Builder();
                    }

                    public Builder clear()
                    {
                        super.clear();
                        extra_ = "";
                        bitField0_ = bitField0_ & -2;
                        if(instructionBuilder_ == null)
                            instruction_ = Instruction.getDefaultInstance();
                        else
                            instructionBuilder_.clear();
                        bitField0_ = bitField0_ & -3;
                        return this;
                    }

                    public Builder clone()
                    {
                        return create().mergeFrom(buildPartial());
                    }

                    public com.google.protobuf.Descriptors.Descriptor getDescriptorForType()
                    {
                        return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_Extra_descriptor;
                    }

                    public Extra getDefaultInstanceForType()
                    {
                        return Extra.getDefaultInstance();
                    }

                    public Extra build()
                    {
                        Extra result = buildPartial();
                        if(!result.isInitialized())
                            throw newUninitializedMessageException(result);
                        else
                            return result;
                    }

                    public Extra buildPartial()
                    {
                        Extra result = new Extra(this);
                        int from_bitField0_ = bitField0_;
                        int to_bitField0_ = 0;
                        if((from_bitField0_ & 1) == 1)
                            to_bitField0_ |= 1;
                        result.extra_ = extra_;
                        if((from_bitField0_ & 2) == 2)
                            to_bitField0_ |= 2;
                        if(instructionBuilder_ == null)
                            result.instruction_ = instruction_;
                        else
                            result.instruction_ = (Instruction)instructionBuilder_.build();
                        result.bitField0_ = to_bitField0_;
                        onBuilt();
                        return result;
                    }

                    public Builder mergeFrom(Message other)
                    {
                        if(other instanceof Extra)
                        {
                            return mergeFrom((Extra)other);
                        } else
                        {
                            super.mergeFrom(other);
                            return this;
                        }
                    }

                    public Builder mergeFrom(Extra other)
                    {
                        if(other == Extra.getDefaultInstance())
                            return this;
                        if(other.hasExtra())
                        {
                            bitField0_ |= 1;
                            extra_ = other.extra_;
                            onChanged();
                        }
                        if(other.hasInstruction())
                            mergeInstruction(other.getInstruction());
                        mergeUnknownFields(other.getUnknownFields());
                        return this;
                    }

                    public final boolean isInitialized()
                    {
                        return true;
                    }

                    public Builder mergeFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                        throws IOException
                    {
                        Extra parsedMessage = null;
                        try
                        {
                            parsedMessage = (Extra)Extra.PARSER.parsePartialFrom(input, extensionRegistry);
                        }
                        catch(InvalidProtocolBufferException e)
                        {
                            parsedMessage = (Extra)e.getUnfinishedMessage();
                            throw e;
                        }
                        if(parsedMessage != null)
                            mergeFrom(parsedMessage);
                        break MISSING_BLOCK_LABEL_58;
                        Exception exception;
                        exception;
                        if(parsedMessage != null)
                            mergeFrom(parsedMessage);
                        throw exception;
                        return this;
                    }

                    public boolean hasExtra()
                    {
                        return (bitField0_ & 1) == 1;
                    }

                    public String getExtra()
                    {
                        Object ref = extra_;
                        if(!(ref instanceof String))
                        {
                            String s = ((ByteString)ref).toStringUtf8();
                            extra_ = s;
                            return s;
                        } else
                        {
                            return (String)ref;
                        }
                    }

                    public ByteString getExtraBytes()
                    {
                        Object ref = extra_;
                        if(ref instanceof String)
                        {
                            ByteString b = ByteString.copyFromUtf8((String)ref);
                            extra_ = b;
                            return b;
                        } else
                        {
                            return (ByteString)ref;
                        }
                    }

                    public Builder setExtra(String value)
                    {
                        if(value == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            bitField0_ |= 1;
                            extra_ = value;
                            onChanged();
                            return this;
                        }
                    }

                    public Builder clearExtra()
                    {
                        bitField0_ = bitField0_ & -2;
                        extra_ = Extra.getDefaultInstance().getExtra();
                        onChanged();
                        return this;
                    }

                    public Builder setExtraBytes(ByteString value)
                    {
                        if(value == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            bitField0_ |= 1;
                            extra_ = value;
                            onChanged();
                            return this;
                        }
                    }

                    public boolean hasInstruction()
                    {
                        return (bitField0_ & 2) == 2;
                    }

                    public Instruction getInstruction()
                    {
                        if(instructionBuilder_ == null)
                            return instruction_;
                        else
                            return (Instruction)instructionBuilder_.getMessage();
                    }

                    public Builder setInstruction(Instruction value)
                    {
                        if(instructionBuilder_ == null)
                        {
                            if(value == null)
                                throw new NullPointerException();
                            instruction_ = value;
                            onChanged();
                        } else
                        {
                            instructionBuilder_.setMessage(value);
                        }
                        bitField0_ |= 2;
                        return this;
                    }

                    public Builder setInstruction(Instruction.Builder builderForValue)
                    {
                        if(instructionBuilder_ == null)
                        {
                            instruction_ = builderForValue.build();
                            onChanged();
                        } else
                        {
                            instructionBuilder_.setMessage(builderForValue.build());
                        }
                        bitField0_ |= 2;
                        return this;
                    }

                    public Builder mergeInstruction(Instruction value)
                    {
                        if(instructionBuilder_ == null)
                        {
                            if((bitField0_ & 2) == 2 && instruction_ != Instruction.getDefaultInstance())
                                instruction_ = Instruction.newBuilder(instruction_).mergeFrom(value).buildPartial();
                            else
                                instruction_ = value;
                            onChanged();
                        } else
                        {
                            instructionBuilder_.mergeFrom(value);
                        }
                        bitField0_ |= 2;
                        return this;
                    }

                    public Builder clearInstruction()
                    {
                        if(instructionBuilder_ == null)
                        {
                            instruction_ = Instruction.getDefaultInstance();
                            onChanged();
                        } else
                        {
                            instructionBuilder_.clear();
                        }
                        bitField0_ = bitField0_ & -3;
                        return this;
                    }

                    public Instruction.Builder getInstructionBuilder()
                    {
                        bitField0_ |= 2;
                        onChanged();
                        return (Instruction.Builder)getInstructionFieldBuilder().getBuilder();
                    }

                    public InstructionOrBuilder getInstructionOrBuilder()
                    {
                        if(instructionBuilder_ != null)
                            return (InstructionOrBuilder)instructionBuilder_.getMessageOrBuilder();
                        else
                            return instruction_;
                    }

                    private SingleFieldBuilder getInstructionFieldBuilder()
                    {
                        if(instructionBuilder_ == null)
                        {
                            instructionBuilder_ = new SingleFieldBuilder(instruction_, getParentForChildren(), isClean());
                            instruction_ = null;
                        }
                        return instructionBuilder_;
                    }

                    public volatile com.google.protobuf.GeneratedMessage.Builder clear()
                    {
                        return clear();
                    }

                    public volatile com.google.protobuf.GeneratedMessage.Builder clone()
                    {
                        return clone();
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

                    public volatile com.google.protobuf.AbstractMessage.Builder clone()
                    {
                        return clone();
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
                    private Object extra_;
                    private Instruction instruction_;
                    private SingleFieldBuilder instructionBuilder_;


                    private Builder()
                    {
                        extra_ = "";
                        instruction_ = Instruction.getDefaultInstance();
                        maybeForceBuilderInitialization();
                    }

                    private Builder(com.google.protobuf.GeneratedMessage.BuilderParent parent)
                    {
                        super(parent);
                        extra_ = "";
                        instruction_ = Instruction.getDefaultInstance();
                        maybeForceBuilderInitialization();
                    }

                }


                public static Extra getDefaultInstance()
                {
                    return defaultInstance;
                }

                public Extra getDefaultInstanceForType()
                {
                    return defaultInstance;
                }

                public final UnknownFieldSet getUnknownFields()
                {
                    return unknownFields;
                }

                public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
                {
                    return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_Extra_descriptor;
                }

                protected com.google.protobuf.GeneratedMessage.FieldAccessorTable internalGetFieldAccessorTable()
                {
                    return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_Extra_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/jimple/infoflow/android/iccta/Ic3Data$Application$Component$Extra, soot/jimple/infoflow/android/iccta/Ic3Data$Application$Component$Extra$Builder);
                }

                public Parser getParserForType()
                {
                    return PARSER;
                }

                public boolean hasExtra()
                {
                    return (bitField0_ & 1) == 1;
                }

                public String getExtra()
                {
                    Object ref = extra_;
                    if(ref instanceof String)
                        return (String)ref;
                    ByteString bs = (ByteString)ref;
                    String s = bs.toStringUtf8();
                    if(bs.isValidUtf8())
                        extra_ = s;
                    return s;
                }

                public ByteString getExtraBytes()
                {
                    Object ref = extra_;
                    if(ref instanceof String)
                    {
                        ByteString b = ByteString.copyFromUtf8((String)ref);
                        extra_ = b;
                        return b;
                    } else
                    {
                        return (ByteString)ref;
                    }
                }

                public boolean hasInstruction()
                {
                    return (bitField0_ & 2) == 2;
                }

                public Instruction getInstruction()
                {
                    return instruction_;
                }

                public InstructionOrBuilder getInstructionOrBuilder()
                {
                    return instruction_;
                }

                private void initFields()
                {
                    extra_ = "";
                    instruction_ = Instruction.getDefaultInstance();
                }

                public final boolean isInitialized()
                {
                    byte isInitialized = memoizedIsInitialized;
                    if(isInitialized != -1)
                    {
                        return isInitialized == 1;
                    } else
                    {
                        memoizedIsInitialized = 1;
                        return true;
                    }
                }

                public void writeTo(CodedOutputStream output)
                    throws IOException
                {
                    getSerializedSize();
                    if((bitField0_ & 1) == 1)
                        output.writeBytes(1, getExtraBytes());
                    if((bitField0_ & 2) == 2)
                        output.writeMessage(2, instruction_);
                    getUnknownFields().writeTo(output);
                }

                public int getSerializedSize()
                {
                    int size = memoizedSerializedSize;
                    if(size != -1)
                        return size;
                    size = 0;
                    if((bitField0_ & 1) == 1)
                        size += CodedOutputStream.computeBytesSize(1, getExtraBytes());
                    if((bitField0_ & 2) == 2)
                        size += CodedOutputStream.computeMessageSize(2, instruction_);
                    size += getUnknownFields().getSerializedSize();
                    memoizedSerializedSize = size;
                    return size;
                }

                protected Object writeReplace()
                    throws ObjectStreamException
                {
                    return super.writeReplace();
                }

                public static Extra parseFrom(ByteString data)
                    throws InvalidProtocolBufferException
                {
                    return (Extra)PARSER.parseFrom(data);
                }

                public static Extra parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
                    throws InvalidProtocolBufferException
                {
                    return (Extra)PARSER.parseFrom(data, extensionRegistry);
                }

                public static Extra parseFrom(byte data[])
                    throws InvalidProtocolBufferException
                {
                    return (Extra)PARSER.parseFrom(data);
                }

                public static Extra parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
                    throws InvalidProtocolBufferException
                {
                    return (Extra)PARSER.parseFrom(data, extensionRegistry);
                }

                public static Extra parseFrom(InputStream input)
                    throws IOException
                {
                    return (Extra)PARSER.parseFrom(input);
                }

                public static Extra parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
                    throws IOException
                {
                    return (Extra)PARSER.parseFrom(input, extensionRegistry);
                }

                public static Extra parseDelimitedFrom(InputStream input)
                    throws IOException
                {
                    return (Extra)PARSER.parseDelimitedFrom(input);
                }

                public static Extra parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
                    throws IOException
                {
                    return (Extra)PARSER.parseDelimitedFrom(input, extensionRegistry);
                }

                public static Extra parseFrom(CodedInputStream input)
                    throws IOException
                {
                    return (Extra)PARSER.parseFrom(input);
                }

                public static Extra parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                    throws IOException
                {
                    return (Extra)PARSER.parseFrom(input, extensionRegistry);
                }

                public static Builder newBuilder()
                {
                    return Builder.create();
                }

                public Builder newBuilderForType()
                {
                    return newBuilder();
                }

                public static Builder newBuilder(Extra prototype)
                {
                    return newBuilder().mergeFrom(prototype);
                }

                public Builder toBuilder()
                {
                    return newBuilder(this);
                }

                protected Builder newBuilderForType(com.google.protobuf.GeneratedMessage.BuilderParent parent)
                {
                    Builder builder = new Builder(parent);
                    return builder;
                }

                protected volatile com.google.protobuf.Message.Builder newBuilderForType(com.google.protobuf.GeneratedMessage.BuilderParent builderparent)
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

                private static final Extra defaultInstance;
                private final UnknownFieldSet unknownFields;
                public static Parser PARSER = new AbstractParser() {

                    public Extra parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                        throws InvalidProtocolBufferException
                    {
                        return new Extra(input, extensionRegistry);
                    }

                    public volatile Object parsePartialFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                        throws InvalidProtocolBufferException
                    {
                        return parsePartialFrom(codedinputstream, extensionregistrylite);
                    }

                }
;
                private int bitField0_;
                public static final int EXTRA_FIELD_NUMBER = 1;
                private Object extra_;
                public static final int INSTRUCTION_FIELD_NUMBER = 2;
                private Instruction instruction_;
                private byte memoizedIsInitialized;
                private int memoizedSerializedSize;
                private static final long serialVersionUID = 0L;

                static 
                {
                    defaultInstance = new Extra(true);
                    defaultInstance.initFields();
                }






                private Extra(com.google.protobuf.GeneratedMessage.Builder builder)
                {
                    super(builder);
                    memoizedIsInitialized = -1;
                    memoizedSerializedSize = -1;
                    unknownFields = builder.getUnknownFields();
                }

                private Extra(boolean noInit)
                {
                    memoizedIsInitialized = -1;
                    memoizedSerializedSize = -1;
                    unknownFields = UnknownFieldSet.getDefaultInstance();
                }

                private Extra(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                    throws InvalidProtocolBufferException
                {
                    com.google.protobuf.UnknownFieldSet.Builder unknownFields;
                    memoizedIsInitialized = -1;
                    memoizedSerializedSize = -1;
                    initFields();
                    int mutable_bitField0_ = 0;
                    unknownFields = UnknownFieldSet.newBuilder();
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

                            default:
                                if(!parseUnknownField(input, unknownFields, extensionRegistry, tag))
                                    done = true;
                                break;

                            case 10: // '\n'
                                bitField0_ |= 1;
                                extra_ = input.readBytes();
                                break;

                            case 18: // '\022'
                                Instruction.Builder subBuilder = null;
                                if((bitField0_ & 2) == 2)
                                    subBuilder = instruction_.toBuilder();
                                instruction_ = (Instruction)input.readMessage(Instruction.PARSER, extensionRegistry);
                                if(subBuilder != null)
                                {
                                    subBuilder.mergeFrom(instruction_);
                                    instruction_ = subBuilder.buildPartial();
                                }
                                bitField0_ |= 2;
                                break;
                            }
                        } while(true);
                    }
                    catch(InvalidProtocolBufferException e)
                    {
                        throw e.setUnfinishedMessage(this);
                    }
                    catch(IOException e)
                    {
                        throw (new InvalidProtocolBufferException(e.getMessage())).setUnfinishedMessage(this);
                    }
                    this.unknownFields = unknownFields.build();
                    makeExtensionsImmutable();
                    break MISSING_BLOCK_LABEL_261;
                    Exception exception;
                    exception;
                    this.unknownFields = unknownFields.build();
                    makeExtensionsImmutable();
                    throw exception;
                }


            }

            public static interface ExtraOrBuilder
                extends MessageOrBuilder
            {

                public abstract boolean hasExtra();

                public abstract String getExtra();

                public abstract ByteString getExtraBytes();

                public abstract boolean hasInstruction();

                public abstract Instruction getInstruction();

                public abstract InstructionOrBuilder getInstructionOrBuilder();
            }

            public static final class ComponentKind extends Enum
                implements ProtocolMessageEnum
            {

                public static ComponentKind[] values()
                {
                    return (ComponentKind[])$VALUES.clone();
                }

                public static ComponentKind valueOf(String name)
                {
                    return (ComponentKind)Enum.valueOf(soot/jimple/infoflow/android/iccta/Ic3Data$Application$Component$ComponentKind, name);
                }

                public final int getNumber()
                {
                    return value;
                }

                public static ComponentKind valueOf(int value)
                {
                    switch(value)
                    {
                    case 0: // '\0'
                        return ACTIVITY;

                    case 1: // '\001'
                        return SERVICE;

                    case 2: // '\002'
                        return RECEIVER;

                    case 3: // '\003'
                        return DYNAMIC_RECEIVER;

                    case 4: // '\004'
                        return PROVIDER;
                    }
                    return null;
                }

                public static com.google.protobuf.Internal.EnumLiteMap internalGetValueMap()
                {
                    return internalValueMap;
                }

                public final com.google.protobuf.Descriptors.EnumValueDescriptor getValueDescriptor()
                {
                    return (com.google.protobuf.Descriptors.EnumValueDescriptor)getDescriptor().getValues().get(index);
                }

                public final com.google.protobuf.Descriptors.EnumDescriptor getDescriptorForType()
                {
                    return getDescriptor();
                }

                public static final com.google.protobuf.Descriptors.EnumDescriptor getDescriptor()
                {
                    return (com.google.protobuf.Descriptors.EnumDescriptor)Component.getDescriptor().getEnumTypes().get(0);
                }

                public static ComponentKind valueOf(com.google.protobuf.Descriptors.EnumValueDescriptor desc)
                {
                    if(desc.getType() != getDescriptor())
                        throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
                    else
                        return VALUES[desc.getIndex()];
                }

                public static final ComponentKind ACTIVITY;
                public static final ComponentKind SERVICE;
                public static final ComponentKind RECEIVER;
                public static final ComponentKind DYNAMIC_RECEIVER;
                public static final ComponentKind PROVIDER;
                public static final int ACTIVITY_VALUE = 0;
                public static final int SERVICE_VALUE = 1;
                public static final int RECEIVER_VALUE = 2;
                public static final int DYNAMIC_RECEIVER_VALUE = 3;
                public static final int PROVIDER_VALUE = 4;
                private static com.google.protobuf.Internal.EnumLiteMap internalValueMap = new com.google.protobuf.Internal.EnumLiteMap() {

                    public ComponentKind findValueByNumber(int number)
                    {
                        return ComponentKind.valueOf(number);
                    }

                    public volatile com.google.protobuf.Internal.EnumLite findValueByNumber(int i)
                    {
                        return findValueByNumber(i);
                    }

                }
;
                private static final ComponentKind VALUES[] = values();
                private final int index;
                private final int value;
                private static final ComponentKind $VALUES[];

                static 
                {
                    ACTIVITY = new ComponentKind("ACTIVITY", 0, 0, 0);
                    SERVICE = new ComponentKind("SERVICE", 1, 1, 1);
                    RECEIVER = new ComponentKind("RECEIVER", 2, 2, 2);
                    DYNAMIC_RECEIVER = new ComponentKind("DYNAMIC_RECEIVER", 3, 3, 3);
                    PROVIDER = new ComponentKind("PROVIDER", 4, 4, 4);
                    $VALUES = (new ComponentKind[] {
                        ACTIVITY, SERVICE, RECEIVER, DYNAMIC_RECEIVER, PROVIDER
                    });
                }

                private ComponentKind(String s, int i, int index, int value)
                {
                    super(s, i);
                    this.index = index;
                    this.value = value;
                }
            }


            public static Component getDefaultInstance()
            {
                return defaultInstance;
            }

            public Component getDefaultInstanceForType()
            {
                return defaultInstance;
            }

            public final UnknownFieldSet getUnknownFields()
            {
                return unknownFields;
            }

            public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
            {
                return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_descriptor;
            }

            protected com.google.protobuf.GeneratedMessage.FieldAccessorTable internalGetFieldAccessorTable()
            {
                return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/jimple/infoflow/android/iccta/Ic3Data$Application$Component, soot/jimple/infoflow/android/iccta/Ic3Data$Application$Component$Builder);
            }

            public Parser getParserForType()
            {
                return PARSER;
            }

            public boolean hasName()
            {
                return (bitField0_ & 1) == 1;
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

            public boolean hasKind()
            {
                return (bitField0_ & 2) == 2;
            }

            public ComponentKind getKind()
            {
                return kind_;
            }

            public boolean hasExported()
            {
                return (bitField0_ & 4) == 4;
            }

            public boolean getExported()
            {
                return exported_;
            }

            public boolean hasPermission()
            {
                return (bitField0_ & 8) == 8;
            }

            public String getPermission()
            {
                Object ref = permission_;
                if(ref instanceof String)
                    return (String)ref;
                ByteString bs = (ByteString)ref;
                String s = bs.toStringUtf8();
                if(bs.isValidUtf8())
                    permission_ = s;
                return s;
            }

            public ByteString getPermissionBytes()
            {
                Object ref = permission_;
                if(ref instanceof String)
                {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    permission_ = b;
                    return b;
                } else
                {
                    return (ByteString)ref;
                }
            }

            public boolean hasMissing()
            {
                return (bitField0_ & 0x10) == 16;
            }

            public int getMissing()
            {
                return missing_;
            }

            public List getExtrasList()
            {
                return extras_;
            }

            public List getExtrasOrBuilderList()
            {
                return extras_;
            }

            public int getExtrasCount()
            {
                return extras_.size();
            }

            public Extra getExtras(int index)
            {
                return (Extra)extras_.get(index);
            }

            public ExtraOrBuilder getExtrasOrBuilder(int index)
            {
                return (ExtraOrBuilder)extras_.get(index);
            }

            public boolean hasAliasTarget()
            {
                return (bitField0_ & 0x20) == 32;
            }

            public String getAliasTarget()
            {
                Object ref = aliasTarget_;
                if(ref instanceof String)
                    return (String)ref;
                ByteString bs = (ByteString)ref;
                String s = bs.toStringUtf8();
                if(bs.isValidUtf8())
                    aliasTarget_ = s;
                return s;
            }

            public ByteString getAliasTargetBytes()
            {
                Object ref = aliasTarget_;
                if(ref instanceof String)
                {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    aliasTarget_ = b;
                    return b;
                } else
                {
                    return (ByteString)ref;
                }
            }

            public boolean hasGrantUriPermissions()
            {
                return (bitField0_ & 0x40) == 64;
            }

            public boolean getGrantUriPermissions()
            {
                return grantUriPermissions_;
            }

            public boolean hasReadPermission()
            {
                return (bitField0_ & 0x80) == 128;
            }

            public String getReadPermission()
            {
                Object ref = readPermission_;
                if(ref instanceof String)
                    return (String)ref;
                ByteString bs = (ByteString)ref;
                String s = bs.toStringUtf8();
                if(bs.isValidUtf8())
                    readPermission_ = s;
                return s;
            }

            public ByteString getReadPermissionBytes()
            {
                Object ref = readPermission_;
                if(ref instanceof String)
                {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    readPermission_ = b;
                    return b;
                } else
                {
                    return (ByteString)ref;
                }
            }

            public boolean hasWritePermission()
            {
                return (bitField0_ & 0x100) == 256;
            }

            public String getWritePermission()
            {
                Object ref = writePermission_;
                if(ref instanceof String)
                    return (String)ref;
                ByteString bs = (ByteString)ref;
                String s = bs.toStringUtf8();
                if(bs.isValidUtf8())
                    writePermission_ = s;
                return s;
            }

            public ByteString getWritePermissionBytes()
            {
                Object ref = writePermission_;
                if(ref instanceof String)
                {
                    ByteString b = ByteString.copyFromUtf8((String)ref);
                    writePermission_ = b;
                    return b;
                } else
                {
                    return (ByteString)ref;
                }
            }

            public List getAuthoritiesList()
            {
                return authorities_;
            }

            public int getAuthoritiesCount()
            {
                return authorities_.size();
            }

            public String getAuthorities(int index)
            {
                return (String)authorities_.get(index);
            }

            public ByteString getAuthoritiesBytes(int index)
            {
                return authorities_.getByteString(index);
            }

            public List getIntentFiltersList()
            {
                return intentFilters_;
            }

            public List getIntentFiltersOrBuilderList()
            {
                return intentFilters_;
            }

            public int getIntentFiltersCount()
            {
                return intentFilters_.size();
            }

            public IntentFilter getIntentFilters(int index)
            {
                return (IntentFilter)intentFilters_.get(index);
            }

            public IntentFilterOrBuilder getIntentFiltersOrBuilder(int index)
            {
                return (IntentFilterOrBuilder)intentFilters_.get(index);
            }

            public List getExitPointsList()
            {
                return exitPoints_;
            }

            public List getExitPointsOrBuilderList()
            {
                return exitPoints_;
            }

            public int getExitPointsCount()
            {
                return exitPoints_.size();
            }

            public ExitPoint getExitPoints(int index)
            {
                return (ExitPoint)exitPoints_.get(index);
            }

            public ExitPointOrBuilder getExitPointsOrBuilder(int index)
            {
                return (ExitPointOrBuilder)exitPoints_.get(index);
            }

            public boolean hasRegistrationInstruction()
            {
                return (bitField0_ & 0x200) == 512;
            }

            public Instruction getRegistrationInstruction()
            {
                return registrationInstruction_;
            }

            public InstructionOrBuilder getRegistrationInstructionOrBuilder()
            {
                return registrationInstruction_;
            }

            private void initFields()
            {
                name_ = "";
                kind_ = ComponentKind.ACTIVITY;
                exported_ = false;
                permission_ = "";
                missing_ = 0;
                extras_ = Collections.emptyList();
                aliasTarget_ = "";
                grantUriPermissions_ = false;
                readPermission_ = "";
                writePermission_ = "";
                authorities_ = LazyStringArrayList.EMPTY;
                intentFilters_ = Collections.emptyList();
                exitPoints_ = Collections.emptyList();
                registrationInstruction_ = Instruction.getDefaultInstance();
            }

            public final boolean isInitialized()
            {
                byte isInitialized = memoizedIsInitialized;
                if(isInitialized != -1)
                {
                    return isInitialized == 1;
                } else
                {
                    memoizedIsInitialized = 1;
                    return true;
                }
            }

            public void writeTo(CodedOutputStream output)
                throws IOException
            {
                getSerializedSize();
                if((bitField0_ & 1) == 1)
                    output.writeBytes(1, getNameBytes());
                if((bitField0_ & 2) == 2)
                    output.writeEnum(2, kind_.getNumber());
                if((bitField0_ & 4) == 4)
                    output.writeBool(3, exported_);
                if((bitField0_ & 8) == 8)
                    output.writeBytes(4, getPermissionBytes());
                if((bitField0_ & 0x10) == 16)
                    output.writeUInt32(5, missing_);
                for(int i = 0; i < extras_.size(); i++)
                    output.writeMessage(6, (MessageLite)extras_.get(i));

                if((bitField0_ & 0x20) == 32)
                    output.writeBytes(7, getAliasTargetBytes());
                if((bitField0_ & 0x40) == 64)
                    output.writeBool(8, grantUriPermissions_);
                if((bitField0_ & 0x80) == 128)
                    output.writeBytes(9, getReadPermissionBytes());
                if((bitField0_ & 0x100) == 256)
                    output.writeBytes(10, getWritePermissionBytes());
                for(int i = 0; i < authorities_.size(); i++)
                    output.writeBytes(11, authorities_.getByteString(i));

                for(int i = 0; i < intentFilters_.size(); i++)
                    output.writeMessage(12, (MessageLite)intentFilters_.get(i));

                for(int i = 0; i < exitPoints_.size(); i++)
                    output.writeMessage(13, (MessageLite)exitPoints_.get(i));

                if((bitField0_ & 0x200) == 512)
                    output.writeMessage(14, registrationInstruction_);
                getUnknownFields().writeTo(output);
            }

            public int getSerializedSize()
            {
                int size = memoizedSerializedSize;
                if(size != -1)
                    return size;
                size = 0;
                if((bitField0_ & 1) == 1)
                    size += CodedOutputStream.computeBytesSize(1, getNameBytes());
                if((bitField0_ & 2) == 2)
                    size += CodedOutputStream.computeEnumSize(2, kind_.getNumber());
                if((bitField0_ & 4) == 4)
                    size += CodedOutputStream.computeBoolSize(3, exported_);
                if((bitField0_ & 8) == 8)
                    size += CodedOutputStream.computeBytesSize(4, getPermissionBytes());
                if((bitField0_ & 0x10) == 16)
                    size += CodedOutputStream.computeUInt32Size(5, missing_);
                for(int i = 0; i < extras_.size(); i++)
                    size += CodedOutputStream.computeMessageSize(6, (MessageLite)extras_.get(i));

                if((bitField0_ & 0x20) == 32)
                    size += CodedOutputStream.computeBytesSize(7, getAliasTargetBytes());
                if((bitField0_ & 0x40) == 64)
                    size += CodedOutputStream.computeBoolSize(8, grantUriPermissions_);
                if((bitField0_ & 0x80) == 128)
                    size += CodedOutputStream.computeBytesSize(9, getReadPermissionBytes());
                if((bitField0_ & 0x100) == 256)
                    size += CodedOutputStream.computeBytesSize(10, getWritePermissionBytes());
                int dataSize = 0;
                for(int i = 0; i < authorities_.size(); i++)
                    dataSize += CodedOutputStream.computeBytesSizeNoTag(authorities_.getByteString(i));

                size += dataSize;
                size += 1 * getAuthoritiesList().size();
                for(int i = 0; i < intentFilters_.size(); i++)
                    size += CodedOutputStream.computeMessageSize(12, (MessageLite)intentFilters_.get(i));

                for(int i = 0; i < exitPoints_.size(); i++)
                    size += CodedOutputStream.computeMessageSize(13, (MessageLite)exitPoints_.get(i));

                if((bitField0_ & 0x200) == 512)
                    size += CodedOutputStream.computeMessageSize(14, registrationInstruction_);
                size += getUnknownFields().getSerializedSize();
                memoizedSerializedSize = size;
                return size;
            }

            protected Object writeReplace()
                throws ObjectStreamException
            {
                return super.writeReplace();
            }

            public static Component parseFrom(ByteString data)
                throws InvalidProtocolBufferException
            {
                return (Component)PARSER.parseFrom(data);
            }

            public static Component parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
                throws InvalidProtocolBufferException
            {
                return (Component)PARSER.parseFrom(data, extensionRegistry);
            }

            public static Component parseFrom(byte data[])
                throws InvalidProtocolBufferException
            {
                return (Component)PARSER.parseFrom(data);
            }

            public static Component parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
                throws InvalidProtocolBufferException
            {
                return (Component)PARSER.parseFrom(data, extensionRegistry);
            }

            public static Component parseFrom(InputStream input)
                throws IOException
            {
                return (Component)PARSER.parseFrom(input);
            }

            public static Component parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
                throws IOException
            {
                return (Component)PARSER.parseFrom(input, extensionRegistry);
            }

            public static Component parseDelimitedFrom(InputStream input)
                throws IOException
            {
                return (Component)PARSER.parseDelimitedFrom(input);
            }

            public static Component parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
                throws IOException
            {
                return (Component)PARSER.parseDelimitedFrom(input, extensionRegistry);
            }

            public static Component parseFrom(CodedInputStream input)
                throws IOException
            {
                return (Component)PARSER.parseFrom(input);
            }

            public static Component parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                throws IOException
            {
                return (Component)PARSER.parseFrom(input, extensionRegistry);
            }

            public static Builder newBuilder()
            {
                return Builder.create();
            }

            public Builder newBuilderForType()
            {
                return newBuilder();
            }

            public static Builder newBuilder(Component prototype)
            {
                return newBuilder().mergeFrom(prototype);
            }

            public Builder toBuilder()
            {
                return newBuilder(this);
            }

            protected Builder newBuilderForType(com.google.protobuf.GeneratedMessage.BuilderParent parent)
            {
                Builder builder = new Builder(parent);
                return builder;
            }

            public App getApp()
            {
                return app;
            }

            public void setApp(App app)
            {
                this.app = app;
            }

            protected volatile com.google.protobuf.Message.Builder newBuilderForType(com.google.protobuf.GeneratedMessage.BuilderParent builderparent)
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

            private static final Component defaultInstance;
            private final UnknownFieldSet unknownFields;
            public static Parser PARSER = new AbstractParser() {

                public Component parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                    throws InvalidProtocolBufferException
                {
                    return new Component(input, extensionRegistry);
                }

                public volatile Object parsePartialFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                    throws InvalidProtocolBufferException
                {
                    return parsePartialFrom(codedinputstream, extensionregistrylite);
                }

            }
;
            private int bitField0_;
            public static final int NAME_FIELD_NUMBER = 1;
            private Object name_;
            public static final int KIND_FIELD_NUMBER = 2;
            private ComponentKind kind_;
            public static final int EXPORTED_FIELD_NUMBER = 3;
            private boolean exported_;
            public static final int PERMISSION_FIELD_NUMBER = 4;
            private Object permission_;
            public static final int MISSING_FIELD_NUMBER = 5;
            private int missing_;
            public static final int EXTRAS_FIELD_NUMBER = 6;
            private List extras_;
            public static final int ALIAS_TARGET_FIELD_NUMBER = 7;
            private Object aliasTarget_;
            public static final int GRANT_URI_PERMISSIONS_FIELD_NUMBER = 8;
            private boolean grantUriPermissions_;
            public static final int READ_PERMISSION_FIELD_NUMBER = 9;
            private Object readPermission_;
            public static final int WRITE_PERMISSION_FIELD_NUMBER = 10;
            private Object writePermission_;
            public static final int AUTHORITIES_FIELD_NUMBER = 11;
            private LazyStringList authorities_;
            public static final int INTENT_FILTERS_FIELD_NUMBER = 12;
            private List intentFilters_;
            public static final int EXIT_POINTS_FIELD_NUMBER = 13;
            private List exitPoints_;
            public static final int REGISTRATION_INSTRUCTION_FIELD_NUMBER = 14;
            private Instruction registrationInstruction_;
            private byte memoizedIsInitialized;
            private int memoizedSerializedSize;
            private App app;
            private static final long serialVersionUID = 0L;

            static 
            {
                defaultInstance = new Component(true);
                defaultInstance.initFields();
            }





























            private Component(com.google.protobuf.GeneratedMessage.Builder builder)
            {
                super(builder);
                memoizedIsInitialized = -1;
                memoizedSerializedSize = -1;
                unknownFields = builder.getUnknownFields();
            }

            private Component(boolean noInit)
            {
                memoizedIsInitialized = -1;
                memoizedSerializedSize = -1;
                unknownFields = UnknownFieldSet.getDefaultInstance();
            }

            private Component(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                throws InvalidProtocolBufferException
            {
                int mutable_bitField0_;
                com.google.protobuf.UnknownFieldSet.Builder unknownFields;
                memoizedIsInitialized = -1;
                memoizedSerializedSize = -1;
                initFields();
                mutable_bitField0_ = 0;
                unknownFields = UnknownFieldSet.newBuilder();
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

                        default:
                            if(!parseUnknownField(input, unknownFields, extensionRegistry, tag))
                                done = true;
                            break;

                        case 10: // '\n'
                            bitField0_ |= 1;
                            name_ = input.readBytes();
                            break;

                        case 16: // '\020'
                            int rawValue = input.readEnum();
                            ComponentKind value = ComponentKind.valueOf(rawValue);
                            if(value == null)
                            {
                                unknownFields.mergeVarintField(2, rawValue);
                            } else
                            {
                                bitField0_ |= 2;
                                kind_ = value;
                            }
                            break;

                        case 24: // '\030'
                            bitField0_ |= 4;
                            exported_ = input.readBool();
                            break;

                        case 34: // '"'
                            bitField0_ |= 8;
                            permission_ = input.readBytes();
                            break;

                        case 40: // '('
                            bitField0_ |= 0x10;
                            missing_ = input.readUInt32();
                            break;

                        case 50: // '2'
                            if((mutable_bitField0_ & 0x20) != 32)
                            {
                                extras_ = new ArrayList();
                                mutable_bitField0_ |= 0x20;
                            }
                            extras_.add(input.readMessage(Extra.PARSER, extensionRegistry));
                            break;

                        case 58: // ':'
                            bitField0_ |= 0x20;
                            aliasTarget_ = input.readBytes();
                            break;

                        case 64: // '@'
                            bitField0_ |= 0x40;
                            grantUriPermissions_ = input.readBool();
                            break;

                        case 74: // 'J'
                            bitField0_ |= 0x80;
                            readPermission_ = input.readBytes();
                            break;

                        case 82: // 'R'
                            bitField0_ |= 0x100;
                            writePermission_ = input.readBytes();
                            break;

                        case 90: // 'Z'
                            if((mutable_bitField0_ & 0x400) != 1024)
                            {
                                authorities_ = new LazyStringArrayList();
                                mutable_bitField0_ |= 0x400;
                            }
                            authorities_.add(input.readBytes());
                            break;

                        case 98: // 'b'
                            if((mutable_bitField0_ & 0x800) != 2048)
                            {
                                intentFilters_ = new ArrayList();
                                mutable_bitField0_ |= 0x800;
                            }
                            intentFilters_.add(input.readMessage(IntentFilter.PARSER, extensionRegistry));
                            break;

                        case 106: // 'j'
                            if((mutable_bitField0_ & 0x1000) != 4096)
                            {
                                exitPoints_ = new ArrayList();
                                mutable_bitField0_ |= 0x1000;
                            }
                            exitPoints_.add(input.readMessage(ExitPoint.PARSER, extensionRegistry));
                            break;

                        case 114: // 'r'
                            Instruction.Builder subBuilder = null;
                            if((bitField0_ & 0x200) == 512)
                                subBuilder = registrationInstruction_.toBuilder();
                            registrationInstruction_ = (Instruction)input.readMessage(Instruction.PARSER, extensionRegistry);
                            if(subBuilder != null)
                            {
                                subBuilder.mergeFrom(registrationInstruction_);
                                registrationInstruction_ = subBuilder.buildPartial();
                            }
                            bitField0_ |= 0x200;
                            break;
                        }
                    } while(true);
                }
                catch(InvalidProtocolBufferException e)
                {
                    throw e.setUnfinishedMessage(this);
                }
                catch(IOException e)
                {
                    throw (new InvalidProtocolBufferException(e.getMessage())).setUnfinishedMessage(this);
                }
                if((mutable_bitField0_ & 0x20) == 32)
                    extras_ = Collections.unmodifiableList(extras_);
                if((mutable_bitField0_ & 0x400) == 1024)
                    authorities_ = new UnmodifiableLazyStringList(authorities_);
                if((mutable_bitField0_ & 0x800) == 2048)
                    intentFilters_ = Collections.unmodifiableList(intentFilters_);
                if((mutable_bitField0_ & 0x1000) == 4096)
                    exitPoints_ = Collections.unmodifiableList(exitPoints_);
                this.unknownFields = unknownFields.build();
                makeExtensionsImmutable();
                break MISSING_BLOCK_LABEL_935;
                Exception exception;
                exception;
                if((mutable_bitField0_ & 0x20) == 32)
                    extras_ = Collections.unmodifiableList(extras_);
                if((mutable_bitField0_ & 0x400) == 1024)
                    authorities_ = new UnmodifiableLazyStringList(authorities_);
                if((mutable_bitField0_ & 0x800) == 2048)
                    intentFilters_ = Collections.unmodifiableList(intentFilters_);
                if((mutable_bitField0_ & 0x1000) == 4096)
                    exitPoints_ = Collections.unmodifiableList(exitPoints_);
                this.unknownFields = unknownFields.build();
                makeExtensionsImmutable();
                throw exception;
            }


        }

        public static interface ComponentOrBuilder
            extends MessageOrBuilder
        {

            public abstract boolean hasName();

            public abstract String getName();

            public abstract ByteString getNameBytes();

            public abstract boolean hasKind();

            public abstract Component.ComponentKind getKind();

            public abstract boolean hasExported();

            public abstract boolean getExported();

            public abstract boolean hasPermission();

            public abstract String getPermission();

            public abstract ByteString getPermissionBytes();

            public abstract boolean hasMissing();

            public abstract int getMissing();

            public abstract List getExtrasList();

            public abstract Component.Extra getExtras(int i);

            public abstract int getExtrasCount();

            public abstract List getExtrasOrBuilderList();

            public abstract Component.ExtraOrBuilder getExtrasOrBuilder(int i);

            public abstract boolean hasAliasTarget();

            public abstract String getAliasTarget();

            public abstract ByteString getAliasTargetBytes();

            public abstract boolean hasGrantUriPermissions();

            public abstract boolean getGrantUriPermissions();

            public abstract boolean hasReadPermission();

            public abstract String getReadPermission();

            public abstract ByteString getReadPermissionBytes();

            public abstract boolean hasWritePermission();

            public abstract String getWritePermission();

            public abstract ByteString getWritePermissionBytes();

            public abstract List getAuthoritiesList();

            public abstract int getAuthoritiesCount();

            public abstract String getAuthorities(int i);

            public abstract ByteString getAuthoritiesBytes(int i);

            public abstract List getIntentFiltersList();

            public abstract Component.IntentFilter getIntentFilters(int i);

            public abstract int getIntentFiltersCount();

            public abstract List getIntentFiltersOrBuilderList();

            public abstract Component.IntentFilterOrBuilder getIntentFiltersOrBuilder(int i);

            public abstract List getExitPointsList();

            public abstract Component.ExitPoint getExitPoints(int i);

            public abstract int getExitPointsCount();

            public abstract List getExitPointsOrBuilderList();

            public abstract Component.ExitPointOrBuilder getExitPointsOrBuilder(int i);

            public abstract boolean hasRegistrationInstruction();

            public abstract Component.Instruction getRegistrationInstruction();

            public abstract Component.InstructionOrBuilder getRegistrationInstructionOrBuilder();
        }

        public static final class Permission extends GeneratedMessage
            implements PermissionOrBuilder
        {
            public static final class Builder extends com.google.protobuf.GeneratedMessage.Builder
                implements PermissionOrBuilder
            {

                public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
                {
                    return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Permission_descriptor;
                }

                protected com.google.protobuf.GeneratedMessage.FieldAccessorTable internalGetFieldAccessorTable()
                {
                    return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Permission_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/jimple/infoflow/android/iccta/Ic3Data$Application$Permission, soot/jimple/infoflow/android/iccta/Ic3Data$Application$Permission$Builder);
                }

                private void maybeForceBuilderInitialization()
                {
                    if(!soot.jimple.infoflow.android.iccta.Ic3Data$Application$Permission);
                }

                private static Builder create()
                {
                    return new Builder();
                }

                public Builder clear()
                {
                    super.clear();
                    name_ = "";
                    bitField0_ = bitField0_ & -2;
                    level_ = Level.NORMAL;
                    bitField0_ = bitField0_ & -3;
                    return this;
                }

                public Builder clone()
                {
                    return create().mergeFrom(buildPartial());
                }

                public com.google.protobuf.Descriptors.Descriptor getDescriptorForType()
                {
                    return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Permission_descriptor;
                }

                public Permission getDefaultInstanceForType()
                {
                    return Permission.getDefaultInstance();
                }

                public Permission build()
                {
                    Permission result = buildPartial();
                    if(!result.isInitialized())
                        throw newUninitializedMessageException(result);
                    else
                        return result;
                }

                public Permission buildPartial()
                {
                    Permission result = new Permission(this);
                    int from_bitField0_ = bitField0_;
                    int to_bitField0_ = 0;
                    if((from_bitField0_ & 1) == 1)
                        to_bitField0_ |= 1;
                    result.name_ = name_;
                    if((from_bitField0_ & 2) == 2)
                        to_bitField0_ |= 2;
                    result.level_ = level_;
                    result.bitField0_ = to_bitField0_;
                    onBuilt();
                    return result;
                }

                public Builder mergeFrom(Message other)
                {
                    if(other instanceof Permission)
                    {
                        return mergeFrom((Permission)other);
                    } else
                    {
                        super.mergeFrom(other);
                        return this;
                    }
                }

                public Builder mergeFrom(Permission other)
                {
                    if(other == Permission.getDefaultInstance())
                        return this;
                    if(other.hasName())
                    {
                        bitField0_ |= 1;
                        name_ = other.name_;
                        onChanged();
                    }
                    if(other.hasLevel())
                        setLevel(other.getLevel());
                    mergeUnknownFields(other.getUnknownFields());
                    return this;
                }

                public final boolean isInitialized()
                {
                    return true;
                }

                public Builder mergeFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                    throws IOException
                {
                    Permission parsedMessage = null;
                    try
                    {
                        parsedMessage = (Permission)Permission.PARSER.parsePartialFrom(input, extensionRegistry);
                    }
                    catch(InvalidProtocolBufferException e)
                    {
                        parsedMessage = (Permission)e.getUnfinishedMessage();
                        throw e;
                    }
                    if(parsedMessage != null)
                        mergeFrom(parsedMessage);
                    break MISSING_BLOCK_LABEL_58;
                    Exception exception;
                    exception;
                    if(parsedMessage != null)
                        mergeFrom(parsedMessage);
                    throw exception;
                    return this;
                }

                public boolean hasName()
                {
                    return (bitField0_ & 1) == 1;
                }

                public String getName()
                {
                    Object ref = name_;
                    if(!(ref instanceof String))
                    {
                        String s = ((ByteString)ref).toStringUtf8();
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
                    name_ = Permission.getDefaultInstance().getName();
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

                public boolean hasLevel()
                {
                    return (bitField0_ & 2) == 2;
                }

                public Level getLevel()
                {
                    return level_;
                }

                public Builder setLevel(Level value)
                {
                    if(value == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        bitField0_ |= 2;
                        level_ = value;
                        onChanged();
                        return this;
                    }
                }

                public Builder clearLevel()
                {
                    bitField0_ = bitField0_ & -3;
                    level_ = Level.NORMAL;
                    onChanged();
                    return this;
                }

                public volatile com.google.protobuf.GeneratedMessage.Builder clear()
                {
                    return clear();
                }

                public volatile com.google.protobuf.GeneratedMessage.Builder clone()
                {
                    return clone();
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

                public volatile com.google.protobuf.AbstractMessage.Builder clone()
                {
                    return clone();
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
                private Level level_;


                private Builder()
                {
                    name_ = "";
                    level_ = Level.NORMAL;
                    maybeForceBuilderInitialization();
                }

                private Builder(com.google.protobuf.GeneratedMessage.BuilderParent parent)
                {
                    super(parent);
                    name_ = "";
                    level_ = Level.NORMAL;
                    maybeForceBuilderInitialization();
                }

            }

            public static final class Level extends Enum
                implements ProtocolMessageEnum
            {

                public static Level[] values()
                {
                    return (Level[])$VALUES.clone();
                }

                public static Level valueOf(String name)
                {
                    return (Level)Enum.valueOf(soot/jimple/infoflow/android/iccta/Ic3Data$Application$Permission$Level, name);
                }

                public final int getNumber()
                {
                    return value;
                }

                public static Level valueOf(int value)
                {
                    switch(value)
                    {
                    case 0: // '\0'
                        return NORMAL;

                    case 1: // '\001'
                        return DANGEROUS;

                    case 2: // '\002'
                        return SIGNATURE;

                    case 3: // '\003'
                        return SIGNATURE_OR_SYSTEM;
                    }
                    return null;
                }

                public static com.google.protobuf.Internal.EnumLiteMap internalGetValueMap()
                {
                    return internalValueMap;
                }

                public final com.google.protobuf.Descriptors.EnumValueDescriptor getValueDescriptor()
                {
                    return (com.google.protobuf.Descriptors.EnumValueDescriptor)getDescriptor().getValues().get(index);
                }

                public final com.google.protobuf.Descriptors.EnumDescriptor getDescriptorForType()
                {
                    return getDescriptor();
                }

                public static final com.google.protobuf.Descriptors.EnumDescriptor getDescriptor()
                {
                    return (com.google.protobuf.Descriptors.EnumDescriptor)Permission.getDescriptor().getEnumTypes().get(0);
                }

                public static Level valueOf(com.google.protobuf.Descriptors.EnumValueDescriptor desc)
                {
                    if(desc.getType() != getDescriptor())
                        throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
                    else
                        return VALUES[desc.getIndex()];
                }

                public static final Level NORMAL;
                public static final Level DANGEROUS;
                public static final Level SIGNATURE;
                public static final Level SIGNATURE_OR_SYSTEM;
                public static final int NORMAL_VALUE = 0;
                public static final int DANGEROUS_VALUE = 1;
                public static final int SIGNATURE_VALUE = 2;
                public static final int SIGNATURE_OR_SYSTEM_VALUE = 3;
                private static com.google.protobuf.Internal.EnumLiteMap internalValueMap = new com.google.protobuf.Internal.EnumLiteMap() {

                    public Level findValueByNumber(int number)
                    {
                        return Level.valueOf(number);
                    }

                    public volatile com.google.protobuf.Internal.EnumLite findValueByNumber(int i)
                    {
                        return findValueByNumber(i);
                    }

                }
;
                private static final Level VALUES[] = values();
                private final int index;
                private final int value;
                private static final Level $VALUES[];

                static 
                {
                    NORMAL = new Level("NORMAL", 0, 0, 0);
                    DANGEROUS = new Level("DANGEROUS", 1, 1, 1);
                    SIGNATURE = new Level("SIGNATURE", 2, 2, 2);
                    SIGNATURE_OR_SYSTEM = new Level("SIGNATURE_OR_SYSTEM", 3, 3, 3);
                    $VALUES = (new Level[] {
                        NORMAL, DANGEROUS, SIGNATURE, SIGNATURE_OR_SYSTEM
                    });
                }

                private Level(String s, int i, int index, int value)
                {
                    super(s, i);
                    this.index = index;
                    this.value = value;
                }
            }


            public static Permission getDefaultInstance()
            {
                return defaultInstance;
            }

            public Permission getDefaultInstanceForType()
            {
                return defaultInstance;
            }

            public final UnknownFieldSet getUnknownFields()
            {
                return unknownFields;
            }

            public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
            {
                return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Permission_descriptor;
            }

            protected com.google.protobuf.GeneratedMessage.FieldAccessorTable internalGetFieldAccessorTable()
            {
                return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Permission_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/jimple/infoflow/android/iccta/Ic3Data$Application$Permission, soot/jimple/infoflow/android/iccta/Ic3Data$Application$Permission$Builder);
            }

            public Parser getParserForType()
            {
                return PARSER;
            }

            public boolean hasName()
            {
                return (bitField0_ & 1) == 1;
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

            public boolean hasLevel()
            {
                return (bitField0_ & 2) == 2;
            }

            public Level getLevel()
            {
                return level_;
            }

            private void initFields()
            {
                name_ = "";
                level_ = Level.NORMAL;
            }

            public final boolean isInitialized()
            {
                byte isInitialized = memoizedIsInitialized;
                if(isInitialized != -1)
                {
                    return isInitialized == 1;
                } else
                {
                    memoizedIsInitialized = 1;
                    return true;
                }
            }

            public void writeTo(CodedOutputStream output)
                throws IOException
            {
                getSerializedSize();
                if((bitField0_ & 1) == 1)
                    output.writeBytes(1, getNameBytes());
                if((bitField0_ & 2) == 2)
                    output.writeEnum(2, level_.getNumber());
                getUnknownFields().writeTo(output);
            }

            public int getSerializedSize()
            {
                int size = memoizedSerializedSize;
                if(size != -1)
                    return size;
                size = 0;
                if((bitField0_ & 1) == 1)
                    size += CodedOutputStream.computeBytesSize(1, getNameBytes());
                if((bitField0_ & 2) == 2)
                    size += CodedOutputStream.computeEnumSize(2, level_.getNumber());
                size += getUnknownFields().getSerializedSize();
                memoizedSerializedSize = size;
                return size;
            }

            protected Object writeReplace()
                throws ObjectStreamException
            {
                return super.writeReplace();
            }

            public static Permission parseFrom(ByteString data)
                throws InvalidProtocolBufferException
            {
                return (Permission)PARSER.parseFrom(data);
            }

            public static Permission parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
                throws InvalidProtocolBufferException
            {
                return (Permission)PARSER.parseFrom(data, extensionRegistry);
            }

            public static Permission parseFrom(byte data[])
                throws InvalidProtocolBufferException
            {
                return (Permission)PARSER.parseFrom(data);
            }

            public static Permission parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
                throws InvalidProtocolBufferException
            {
                return (Permission)PARSER.parseFrom(data, extensionRegistry);
            }

            public static Permission parseFrom(InputStream input)
                throws IOException
            {
                return (Permission)PARSER.parseFrom(input);
            }

            public static Permission parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
                throws IOException
            {
                return (Permission)PARSER.parseFrom(input, extensionRegistry);
            }

            public static Permission parseDelimitedFrom(InputStream input)
                throws IOException
            {
                return (Permission)PARSER.parseDelimitedFrom(input);
            }

            public static Permission parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
                throws IOException
            {
                return (Permission)PARSER.parseDelimitedFrom(input, extensionRegistry);
            }

            public static Permission parseFrom(CodedInputStream input)
                throws IOException
            {
                return (Permission)PARSER.parseFrom(input);
            }

            public static Permission parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                throws IOException
            {
                return (Permission)PARSER.parseFrom(input, extensionRegistry);
            }

            public static Builder newBuilder()
            {
                return Builder.create();
            }

            public Builder newBuilderForType()
            {
                return newBuilder();
            }

            public static Builder newBuilder(Permission prototype)
            {
                return newBuilder().mergeFrom(prototype);
            }

            public Builder toBuilder()
            {
                return newBuilder(this);
            }

            protected Builder newBuilderForType(com.google.protobuf.GeneratedMessage.BuilderParent parent)
            {
                Builder builder = new Builder(parent);
                return builder;
            }

            protected volatile com.google.protobuf.Message.Builder newBuilderForType(com.google.protobuf.GeneratedMessage.BuilderParent builderparent)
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

            private static final Permission defaultInstance;
            private final UnknownFieldSet unknownFields;
            public static Parser PARSER = new AbstractParser() {

                public Permission parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                    throws InvalidProtocolBufferException
                {
                    return new Permission(input, extensionRegistry);
                }

                public volatile Object parsePartialFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                    throws InvalidProtocolBufferException
                {
                    return parsePartialFrom(codedinputstream, extensionregistrylite);
                }

            }
;
            private int bitField0_;
            public static final int NAME_FIELD_NUMBER = 1;
            private Object name_;
            public static final int LEVEL_FIELD_NUMBER = 2;
            private Level level_;
            private byte memoizedIsInitialized;
            private int memoizedSerializedSize;
            private static final long serialVersionUID = 0L;

            static 
            {
                defaultInstance = new Permission(true);
                defaultInstance.initFields();
            }






            private Permission(com.google.protobuf.GeneratedMessage.Builder builder)
            {
                super(builder);
                memoizedIsInitialized = -1;
                memoizedSerializedSize = -1;
                unknownFields = builder.getUnknownFields();
            }

            private Permission(boolean noInit)
            {
                memoizedIsInitialized = -1;
                memoizedSerializedSize = -1;
                unknownFields = UnknownFieldSet.getDefaultInstance();
            }

            private Permission(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                throws InvalidProtocolBufferException
            {
                com.google.protobuf.UnknownFieldSet.Builder unknownFields;
                memoizedIsInitialized = -1;
                memoizedSerializedSize = -1;
                initFields();
                int mutable_bitField0_ = 0;
                unknownFields = UnknownFieldSet.newBuilder();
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

                        default:
                            if(!parseUnknownField(input, unknownFields, extensionRegistry, tag))
                                done = true;
                            break;

                        case 10: // '\n'
                            bitField0_ |= 1;
                            name_ = input.readBytes();
                            break;

                        case 16: // '\020'
                            int rawValue = input.readEnum();
                            Level value = Level.valueOf(rawValue);
                            if(value == null)
                            {
                                unknownFields.mergeVarintField(2, rawValue);
                            } else
                            {
                                bitField0_ |= 2;
                                level_ = value;
                            }
                            break;
                        }
                    } while(true);
                }
                catch(InvalidProtocolBufferException e)
                {
                    throw e.setUnfinishedMessage(this);
                }
                catch(IOException e)
                {
                    throw (new InvalidProtocolBufferException(e.getMessage())).setUnfinishedMessage(this);
                }
                this.unknownFields = unknownFields.build();
                makeExtensionsImmutable();
                break MISSING_BLOCK_LABEL_236;
                Exception exception;
                exception;
                this.unknownFields = unknownFields.build();
                makeExtensionsImmutable();
                throw exception;
            }


        }

        public static interface PermissionOrBuilder
            extends MessageOrBuilder
        {

            public abstract boolean hasName();

            public abstract String getName();

            public abstract ByteString getNameBytes();

            public abstract boolean hasLevel();

            public abstract Permission.Level getLevel();
        }


        public static Application getDefaultInstance()
        {
            return defaultInstance;
        }

        public Application getDefaultInstanceForType()
        {
            return defaultInstance;
        }

        public final UnknownFieldSet getUnknownFields()
        {
            return unknownFields;
        }

        public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
        {
            return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_descriptor;
        }

        protected com.google.protobuf.GeneratedMessage.FieldAccessorTable internalGetFieldAccessorTable()
        {
            return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/jimple/infoflow/android/iccta/Ic3Data$Application, soot/jimple/infoflow/android/iccta/Ic3Data$Application$Builder);
        }

        public Parser getParserForType()
        {
            return PARSER;
        }

        public boolean hasName()
        {
            return (bitField0_ & 1) == 1;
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

        public boolean hasVersion()
        {
            return (bitField0_ & 2) == 2;
        }

        public int getVersion()
        {
            return version_;
        }

        public List getPermissionsList()
        {
            return permissions_;
        }

        public List getPermissionsOrBuilderList()
        {
            return permissions_;
        }

        public int getPermissionsCount()
        {
            return permissions_.size();
        }

        public Permission getPermissions(int index)
        {
            return (Permission)permissions_.get(index);
        }

        public PermissionOrBuilder getPermissionsOrBuilder(int index)
        {
            return (PermissionOrBuilder)permissions_.get(index);
        }

        public List getUsedPermissionsList()
        {
            return usedPermissions_;
        }

        public int getUsedPermissionsCount()
        {
            return usedPermissions_.size();
        }

        public String getUsedPermissions(int index)
        {
            return (String)usedPermissions_.get(index);
        }

        public ByteString getUsedPermissionsBytes(int index)
        {
            return usedPermissions_.getByteString(index);
        }

        public List getComponentsList()
        {
            return components_;
        }

        public List getComponentsOrBuilderList()
        {
            return components_;
        }

        public int getComponentsCount()
        {
            return components_.size();
        }

        public Component getComponents(int index)
        {
            return (Component)components_.get(index);
        }

        public ComponentOrBuilder getComponentsOrBuilder(int index)
        {
            return (ComponentOrBuilder)components_.get(index);
        }

        public boolean hasAnalysisStart()
        {
            return (bitField0_ & 4) == 4;
        }

        public long getAnalysisStart()
        {
            return analysisStart_;
        }

        public boolean hasAnalysisEnd()
        {
            return (bitField0_ & 8) == 8;
        }

        public long getAnalysisEnd()
        {
            return analysisEnd_;
        }

        public boolean hasSample()
        {
            return (bitField0_ & 0x10) == 16;
        }

        public String getSample()
        {
            Object ref = sample_;
            if(ref instanceof String)
                return (String)ref;
            ByteString bs = (ByteString)ref;
            String s = bs.toStringUtf8();
            if(bs.isValidUtf8())
                sample_ = s;
            return s;
        }

        public ByteString getSampleBytes()
        {
            Object ref = sample_;
            if(ref instanceof String)
            {
                ByteString b = ByteString.copyFromUtf8((String)ref);
                sample_ = b;
                return b;
            } else
            {
                return (ByteString)ref;
            }
        }

        private void initFields()
        {
            name_ = "";
            version_ = 0;
            permissions_ = Collections.emptyList();
            usedPermissions_ = LazyStringArrayList.EMPTY;
            components_ = Collections.emptyList();
            analysisStart_ = 0L;
            analysisEnd_ = 0L;
            sample_ = "";
        }

        public final boolean isInitialized()
        {
            byte isInitialized = memoizedIsInitialized;
            if(isInitialized != -1)
            {
                return isInitialized == 1;
            } else
            {
                memoizedIsInitialized = 1;
                return true;
            }
        }

        public void writeTo(CodedOutputStream output)
            throws IOException
        {
            getSerializedSize();
            if((bitField0_ & 1) == 1)
                output.writeBytes(1, getNameBytes());
            if((bitField0_ & 2) == 2)
                output.writeUInt32(2, version_);
            for(int i = 0; i < permissions_.size(); i++)
                output.writeMessage(3, (MessageLite)permissions_.get(i));

            for(int i = 0; i < usedPermissions_.size(); i++)
                output.writeBytes(4, usedPermissions_.getByteString(i));

            for(int i = 0; i < components_.size(); i++)
                output.writeMessage(5, (MessageLite)components_.get(i));

            if((bitField0_ & 4) == 4)
                output.writeInt64(6, analysisStart_);
            if((bitField0_ & 8) == 8)
                output.writeInt64(7, analysisEnd_);
            if((bitField0_ & 0x10) == 16)
                output.writeBytes(8, getSampleBytes());
            getUnknownFields().writeTo(output);
        }

        public int getSerializedSize()
        {
            int size = memoizedSerializedSize;
            if(size != -1)
                return size;
            size = 0;
            if((bitField0_ & 1) == 1)
                size += CodedOutputStream.computeBytesSize(1, getNameBytes());
            if((bitField0_ & 2) == 2)
                size += CodedOutputStream.computeUInt32Size(2, version_);
            for(int i = 0; i < permissions_.size(); i++)
                size += CodedOutputStream.computeMessageSize(3, (MessageLite)permissions_.get(i));

            int dataSize = 0;
            for(int i = 0; i < usedPermissions_.size(); i++)
                dataSize += CodedOutputStream.computeBytesSizeNoTag(usedPermissions_.getByteString(i));

            size += dataSize;
            size += 1 * getUsedPermissionsList().size();
            for(int i = 0; i < components_.size(); i++)
                size += CodedOutputStream.computeMessageSize(5, (MessageLite)components_.get(i));

            if((bitField0_ & 4) == 4)
                size += CodedOutputStream.computeInt64Size(6, analysisStart_);
            if((bitField0_ & 8) == 8)
                size += CodedOutputStream.computeInt64Size(7, analysisEnd_);
            if((bitField0_ & 0x10) == 16)
                size += CodedOutputStream.computeBytesSize(8, getSampleBytes());
            size += getUnknownFields().getSerializedSize();
            memoizedSerializedSize = size;
            return size;
        }

        protected Object writeReplace()
            throws ObjectStreamException
        {
            return super.writeReplace();
        }

        public static Application parseFrom(ByteString data)
            throws InvalidProtocolBufferException
        {
            return (Application)PARSER.parseFrom(data);
        }

        public static Application parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (Application)PARSER.parseFrom(data, extensionRegistry);
        }

        public static Application parseFrom(byte data[])
            throws InvalidProtocolBufferException
        {
            return (Application)PARSER.parseFrom(data);
        }

        public static Application parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (Application)PARSER.parseFrom(data, extensionRegistry);
        }

        public static Application parseFrom(InputStream input)
            throws IOException
        {
            return (Application)PARSER.parseFrom(input);
        }

        public static Application parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (Application)PARSER.parseFrom(input, extensionRegistry);
        }

        public static Application parseDelimitedFrom(InputStream input)
            throws IOException
        {
            return (Application)PARSER.parseDelimitedFrom(input);
        }

        public static Application parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (Application)PARSER.parseDelimitedFrom(input, extensionRegistry);
        }

        public static Application parseFrom(CodedInputStream input)
            throws IOException
        {
            return (Application)PARSER.parseFrom(input);
        }

        public static Application parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (Application)PARSER.parseFrom(input, extensionRegistry);
        }

        public static Builder newBuilder()
        {
            return Builder.create();
        }

        public Builder newBuilderForType()
        {
            return newBuilder();
        }

        public static Builder newBuilder(Application prototype)
        {
            return newBuilder().mergeFrom(prototype);
        }

        public Builder toBuilder()
        {
            return newBuilder(this);
        }

        protected Builder newBuilderForType(com.google.protobuf.GeneratedMessage.BuilderParent parent)
        {
            Builder builder = new Builder(parent);
            return builder;
        }

        protected volatile com.google.protobuf.Message.Builder newBuilderForType(com.google.protobuf.GeneratedMessage.BuilderParent builderparent)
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

        private static final Application defaultInstance;
        private final UnknownFieldSet unknownFields;
        public static Parser PARSER = new AbstractParser() {

            public Application parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                throws InvalidProtocolBufferException
            {
                return new Application(input, extensionRegistry);
            }

            public volatile Object parsePartialFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws InvalidProtocolBufferException
            {
                return parsePartialFrom(codedinputstream, extensionregistrylite);
            }

        }
;
        private int bitField0_;
        public static final int NAME_FIELD_NUMBER = 1;
        private Object name_;
        public static final int VERSION_FIELD_NUMBER = 2;
        private int version_;
        public static final int PERMISSIONS_FIELD_NUMBER = 3;
        private List permissions_;
        public static final int USED_PERMISSIONS_FIELD_NUMBER = 4;
        private LazyStringList usedPermissions_;
        public static final int COMPONENTS_FIELD_NUMBER = 5;
        private List components_;
        public static final int ANALYSIS_START_FIELD_NUMBER = 6;
        private long analysisStart_;
        public static final int ANALYSIS_END_FIELD_NUMBER = 7;
        private long analysisEnd_;
        public static final int SAMPLE_FIELD_NUMBER = 8;
        private Object sample_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private static final long serialVersionUID = 0L;

        static 
        {
            defaultInstance = new Application(true);
            defaultInstance.initFields();
        }


















        private Application(com.google.protobuf.GeneratedMessage.Builder builder)
        {
            super(builder);
            memoizedIsInitialized = -1;
            memoizedSerializedSize = -1;
            unknownFields = builder.getUnknownFields();
        }

        private Application(boolean noInit)
        {
            memoizedIsInitialized = -1;
            memoizedSerializedSize = -1;
            unknownFields = UnknownFieldSet.getDefaultInstance();
        }

        private Application(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            int mutable_bitField0_;
            com.google.protobuf.UnknownFieldSet.Builder unknownFields;
            memoizedIsInitialized = -1;
            memoizedSerializedSize = -1;
            initFields();
            mutable_bitField0_ = 0;
            unknownFields = UnknownFieldSet.newBuilder();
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

                    default:
                        if(!parseUnknownField(input, unknownFields, extensionRegistry, tag))
                            done = true;
                        break;

                    case 10: // '\n'
                        bitField0_ |= 1;
                        name_ = input.readBytes();
                        break;

                    case 16: // '\020'
                        bitField0_ |= 2;
                        version_ = input.readUInt32();
                        break;

                    case 26: // '\032'
                        if((mutable_bitField0_ & 4) != 4)
                        {
                            permissions_ = new ArrayList();
                            mutable_bitField0_ |= 4;
                        }
                        permissions_.add(input.readMessage(Permission.PARSER, extensionRegistry));
                        break;

                    case 34: // '"'
                        if((mutable_bitField0_ & 8) != 8)
                        {
                            usedPermissions_ = new LazyStringArrayList();
                            mutable_bitField0_ |= 8;
                        }
                        usedPermissions_.add(input.readBytes());
                        break;

                    case 42: // '*'
                        if((mutable_bitField0_ & 0x10) != 16)
                        {
                            components_ = new ArrayList();
                            mutable_bitField0_ |= 0x10;
                        }
                        components_.add(input.readMessage(Component.PARSER, extensionRegistry));
                        break;

                    case 48: // '0'
                        bitField0_ |= 4;
                        analysisStart_ = input.readInt64();
                        break;

                    case 56: // '8'
                        bitField0_ |= 8;
                        analysisEnd_ = input.readInt64();
                        break;

                    case 66: // 'B'
                        bitField0_ |= 0x10;
                        sample_ = input.readBytes();
                        break;
                    }
                } while(true);
            }
            catch(InvalidProtocolBufferException e)
            {
                throw e.setUnfinishedMessage(this);
            }
            catch(IOException e)
            {
                throw (new InvalidProtocolBufferException(e.getMessage())).setUnfinishedMessage(this);
            }
            if((mutable_bitField0_ & 4) == 4)
                permissions_ = Collections.unmodifiableList(permissions_);
            if((mutable_bitField0_ & 8) == 8)
                usedPermissions_ = new UnmodifiableLazyStringList(usedPermissions_);
            if((mutable_bitField0_ & 0x10) == 16)
                components_ = Collections.unmodifiableList(components_);
            this.unknownFields = unknownFields.build();
            makeExtensionsImmutable();
            break MISSING_BLOCK_LABEL_572;
            Exception exception;
            exception;
            if((mutable_bitField0_ & 4) == 4)
                permissions_ = Collections.unmodifiableList(permissions_);
            if((mutable_bitField0_ & 8) == 8)
                usedPermissions_ = new UnmodifiableLazyStringList(usedPermissions_);
            if((mutable_bitField0_ & 0x10) == 16)
                components_ = Collections.unmodifiableList(components_);
            this.unknownFields = unknownFields.build();
            makeExtensionsImmutable();
            throw exception;
        }


    }

    public static interface ApplicationOrBuilder
        extends MessageOrBuilder
    {

        public abstract boolean hasName();

        public abstract String getName();

        public abstract ByteString getNameBytes();

        public abstract boolean hasVersion();

        public abstract int getVersion();

        public abstract List getPermissionsList();

        public abstract Application.Permission getPermissions(int i);

        public abstract int getPermissionsCount();

        public abstract List getPermissionsOrBuilderList();

        public abstract Application.PermissionOrBuilder getPermissionsOrBuilder(int i);

        public abstract List getUsedPermissionsList();

        public abstract int getUsedPermissionsCount();

        public abstract String getUsedPermissions(int i);

        public abstract ByteString getUsedPermissionsBytes(int i);

        public abstract List getComponentsList();

        public abstract Application.Component getComponents(int i);

        public abstract int getComponentsCount();

        public abstract List getComponentsOrBuilderList();

        public abstract Application.ComponentOrBuilder getComponentsOrBuilder(int i);

        public abstract boolean hasAnalysisStart();

        public abstract long getAnalysisStart();

        public abstract boolean hasAnalysisEnd();

        public abstract long getAnalysisEnd();

        public abstract boolean hasSample();

        public abstract String getSample();

        public abstract ByteString getSampleBytes();
    }

    public static final class Attribute extends GeneratedMessage
        implements AttributeOrBuilder
    {
        public static final class Builder extends com.google.protobuf.GeneratedMessage.Builder
            implements AttributeOrBuilder
        {

            public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
            {
                return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Attribute_descriptor;
            }

            protected com.google.protobuf.GeneratedMessage.FieldAccessorTable internalGetFieldAccessorTable()
            {
                return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Attribute_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/jimple/infoflow/android/iccta/Ic3Data$Attribute, soot/jimple/infoflow/android/iccta/Ic3Data$Attribute$Builder);
            }

            private void maybeForceBuilderInitialization()
            {
                if(!
// JavaClassFileOutputException: get_constant: invalid index for tag

            private static Builder create()
            {
                return new Builder();
            }

            public Builder clear()
            {
                clear();
                kind_ = AttributeKind.ACTION;
                bitField0_ = bitField0_ & -2;
                value_ = LazyStringArrayList.EMPTY;
                bitField0_ = bitField0_ & -3;
                intValue_ = Collections.emptyList();
                bitField0_ = bitField0_ & -5;
                return this;
            }

            public Builder clone()
            {
                return create().mergeFrom(buildPartial());
            }

            public com.google.protobuf.Descriptors.Descriptor getDescriptorForType()
            {
                return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Attribute_descriptor;
            }

            public Attribute getDefaultInstanceForType()
            {
                return Attribute.getDefaultInstance();
            }

            public Attribute build()
            {
                Attribute result = buildPartial();
                if(!result.isInitialized())
                    throw newUninitializedMessageException(result);
                else
                    return result;
            }

            public Attribute buildPartial()
            {
                Attribute result = new Attribute(this);
                int from_bitField0_ = bitField0_;
                int to_bitField0_ = 0;
                if((from_bitField0_ & 1) == 1)
                    to_bitField0_ |= 1;
                result.kind_ = kind_;
                if((bitField0_ & 2) == 2)
                {
                    value_ = new UnmodifiableLazyStringList(value_);
                    bitField0_ = bitField0_ & -3;
                }
                result.value_ = value_;
                if((bitField0_ & 4) == 4)
                {
                    intValue_ = Collections.unmodifiableList(intValue_);
                    bitField0_ = bitField0_ & -5;
                }
                result.intValue_ = intValue_;
                result.bitField0_ = to_bitField0_;
                onBuilt();
                return result;
            }

            public Builder mergeFrom(Message other)
            {
                if(other instanceof Attribute)
                {
                    return mergeFrom((Attribute)other);
                } else
                {
                    mergeFrom(other);
                    return this;
                }
            }

            public Builder mergeFrom(Attribute other)
            {
                if(other == Attribute.getDefaultInstance())
                    return this;
                if(other.hasKind())
                    setKind(other.getKind());
                if(!other.value_.isEmpty())
                {
                    if(value_.isEmpty())
                    {
                        value_ = other.value_;
                        bitField0_ = bitField0_ & -3;
                    } else
                    {
                        ensureValueIsMutable();
                        value_.addAll(other.value_);
                    }
                    onChanged();
                }
                if(!other.intValue_.isEmpty())
                {
                    if(intValue_.isEmpty())
                    {
                        intValue_ = other.intValue_;
                        bitField0_ = bitField0_ & -5;
                    } else
                    {
                        ensureIntValueIsMutable();
                        intValue_.addAll(other.intValue_);
                    }
                    onChanged();
                }
                mergeUnknownFields(other.getUnknownFields());
                return this;
            }

            public final boolean isInitialized()
            {
                return true;
            }

            public Builder mergeFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                throws IOException
            {
                Attribute parsedMessage = null;
                try
                {
                    parsedMessage = (Attribute)Attribute.PARSER.parsePartialFrom(input, extensionRegistry);
                }
                catch(InvalidProtocolBufferException e)
                {
                    parsedMessage = (Attribute)e.getUnfinishedMessage();
                    throw e;
                }
                if(parsedMessage != null)
                    mergeFrom(parsedMessage);
                break MISSING_BLOCK_LABEL_58;
                Exception exception;
                exception;
                if(parsedMessage != null)
                    mergeFrom(parsedMessage);
                throw exception;
                return this;
            }

            public boolean hasKind()
            {
                return (bitField0_ & 1) == 1;
            }

            public AttributeKind getKind()
            {
                return kind_;
            }

            public Builder setKind(AttributeKind value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    bitField0_ |= 1;
                    kind_ = value;
                    onChanged();
                    return this;
                }
            }

            public Builder clearKind()
            {
                bitField0_ = bitField0_ & -2;
                kind_ = AttributeKind.ACTION;
                onChanged();
                return this;
            }

            private void ensureValueIsMutable()
            {
                if((bitField0_ & 2) != 2)
                {
                    value_ = new LazyStringArrayList(value_);
                    bitField0_ |= 2;
                }
            }

            public List getValueList()
            {
                return Collections.unmodifiableList(value_);
            }

            public int getValueCount()
            {
                return value_.size();
            }

            public String getValue(int index)
            {
                return (String)value_.get(index);
            }

            public ByteString getValueBytes(int index)
            {
                return value_.getByteString(index);
            }

            public Builder setValue(int index, String value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    ensureValueIsMutable();
                    value_.set(index, value);
                    onChanged();
                    return this;
                }
            }

            public Builder addValue(String value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    ensureValueIsMutable();
                    value_.add(value);
                    onChanged();
                    return this;
                }
            }

            public Builder addAllValue(Iterable values)
            {
                ensureValueIsMutable();
                com.google.protobuf.GeneratedMessage.Builder.addAll(values, value_);
                onChanged();
                return this;
            }

            public Builder clearValue()
            {
                value_ = LazyStringArrayList.EMPTY;
                bitField0_ = bitField0_ & -3;
                onChanged();
                return this;
            }

            public Builder addValueBytes(ByteString value)
            {
                if(value == null)
                {
                    throw new NullPointerException();
                } else
                {
                    ensureValueIsMutable();
                    value_.add(value);
                    onChanged();
                    return this;
                }
            }

            private void ensureIntValueIsMutable()
            {
                if((bitField0_ & 4) != 4)
                {
                    intValue_ = new ArrayList(intValue_);
                    bitField0_ |= 4;
                }
            }

            public List getIntValueList()
            {
                return Collections.unmodifiableList(intValue_);
            }

            public int getIntValueCount()
            {
                return intValue_.size();
            }

            public int getIntValue(int index)
            {
                return ((Integer)intValue_.get(index)).intValue();
            }

            public Builder setIntValue(int index, int value)
            {
                ensureIntValueIsMutable();
                intValue_.set(index, Integer.valueOf(value));
                onChanged();
                return this;
            }

            public Builder addIntValue(int value)
            {
                ensureIntValueIsMutable();
                intValue_.add(Integer.valueOf(value));
                onChanged();
                return this;
            }

            public Builder addAllIntValue(Iterable values)
            {
                ensureIntValueIsMutable();
                com.google.protobuf.GeneratedMessage.Builder.addAll(values, intValue_);
                onChanged();
                return this;
            }

            public Builder clearIntValue()
            {
                intValue_ = Collections.emptyList();
                bitField0_ = bitField0_ & -5;
                onChanged();
                return this;
            }

            public volatile com.google.protobuf.GeneratedMessage.Builder clear()
            {
                return clear();
            }

            public volatile com.google.protobuf.GeneratedMessage.Builder clone()
            {
                return clone();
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

            public volatile com.google.protobuf.AbstractMessage.Builder clone()
            {
                return clone();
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
            private AttributeKind kind_;
            private LazyStringList value_;
            private List intValue_;


            private Builder()
            {
                kind_ = AttributeKind.ACTION;
                value_ = LazyStringArrayList.EMPTY;
                intValue_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private Builder(com.google.protobuf.GeneratedMessage.BuilderParent parent)
            {
                super(parent);
                kind_ = AttributeKind.ACTION;
                value_ = LazyStringArrayList.EMPTY;
                intValue_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

        }


        public static Attribute getDefaultInstance()
        {
            return defaultInstance;
        }

        public Attribute getDefaultInstanceForType()
        {
            return defaultInstance;
        }

        public final UnknownFieldSet getUnknownFields()
        {
            return unknownFields;
        }

        public static final com.google.protobuf.Descriptors.Descriptor getDescriptor()
        {
            return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Attribute_descriptor;
        }

        protected com.google.protobuf.GeneratedMessage.FieldAccessorTable internalGetFieldAccessorTable()
        {
            return Ic3Data.internal_static_edu_psu_cse_siis_ic3_Attribute_fieldAccessorTable.ensureFieldAccessorsInitialized(soot/jimple/infoflow/android/iccta/Ic3Data$Attribute, soot/jimple/infoflow/android/iccta/Ic3Data$Attribute$Builder);
        }

        public Parser getParserForType()
        {
            return PARSER;
        }

        public boolean hasKind()
        {
            return (bitField0_ & 1) == 1;
        }

        public AttributeKind getKind()
        {
            return kind_;
        }

        public List getValueList()
        {
            return value_;
        }

        public int getValueCount()
        {
            return value_.size();
        }

        public String getValue(int index)
        {
            return (String)value_.get(index);
        }

        public ByteString getValueBytes(int index)
        {
            return value_.getByteString(index);
        }

        public List getIntValueList()
        {
            return intValue_;
        }

        public int getIntValueCount()
        {
            return intValue_.size();
        }

        public int getIntValue(int index)
        {
            return ((Integer)intValue_.get(index)).intValue();
        }

        private void initFields()
        {
            kind_ = AttributeKind.ACTION;
            value_ = LazyStringArrayList.EMPTY;
            intValue_ = Collections.emptyList();
        }

        public final boolean isInitialized()
        {
            byte isInitialized = memoizedIsInitialized;
            if(isInitialized != -1)
            {
                return isInitialized == 1;
            } else
            {
                memoizedIsInitialized = 1;
                return true;
            }
        }

        public void writeTo(CodedOutputStream output)
            throws IOException
        {
            getSerializedSize();
            if((bitField0_ & 1) == 1)
                output.writeEnum(1, kind_.getNumber());
            for(int i = 0; i < value_.size(); i++)
                output.writeBytes(2, value_.getByteString(i));

            for(int i = 0; i < intValue_.size(); i++)
                output.writeInt32(3, ((Integer)intValue_.get(i)).intValue());

            getUnknownFields().writeTo(output);
        }

        public int getSerializedSize()
        {
            int size = memoizedSerializedSize;
            if(size != -1)
                return size;
            size = 0;
            if((bitField0_ & 1) == 1)
                size += CodedOutputStream.computeEnumSize(1, kind_.getNumber());
            int dataSize = 0;
            for(int i = 0; i < value_.size(); i++)
                dataSize += CodedOutputStream.computeBytesSizeNoTag(value_.getByteString(i));

            size += dataSize;
            size += 1 * getValueList().size();
            dataSize = 0;
            for(int i = 0; i < intValue_.size(); i++)
                dataSize += CodedOutputStream.computeInt32SizeNoTag(((Integer)intValue_.get(i)).intValue());

            size += dataSize;
            size += 1 * getIntValueList().size();
            size += getUnknownFields().getSerializedSize();
            memoizedSerializedSize = size;
            return size;
        }

        protected Object writeReplace()
            throws ObjectStreamException
        {
            return writeReplace();
        }

        public static Attribute parseFrom(ByteString data)
            throws InvalidProtocolBufferException
        {
            return (Attribute)PARSER.parseFrom(data);
        }

        public static Attribute parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (Attribute)PARSER.parseFrom(data, extensionRegistry);
        }

        public static Attribute parseFrom(byte data[])
            throws InvalidProtocolBufferException
        {
            return (Attribute)PARSER.parseFrom(data);
        }

        public static Attribute parseFrom(byte data[], ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            return (Attribute)PARSER.parseFrom(data, extensionRegistry);
        }

        public static Attribute parseFrom(InputStream input)
            throws IOException
        {
            return (Attribute)PARSER.parseFrom(input);
        }

        public static Attribute parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (Attribute)PARSER.parseFrom(input, extensionRegistry);
        }

        public static Attribute parseDelimitedFrom(InputStream input)
            throws IOException
        {
            return (Attribute)PARSER.parseDelimitedFrom(input);
        }

        public static Attribute parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (Attribute)PARSER.parseDelimitedFrom(input, extensionRegistry);
        }

        public static Attribute parseFrom(CodedInputStream input)
            throws IOException
        {
            return (Attribute)PARSER.parseFrom(input);
        }

        public static Attribute parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws IOException
        {
            return (Attribute)PARSER.parseFrom(input, extensionRegistry);
        }

        public static Builder newBuilder()
        {
            return Builder.create();
        }

        public Builder newBuilderForType()
        {
            return newBuilder();
        }

        public static Builder newBuilder(Attribute prototype)
        {
            return newBuilder().mergeFrom(prototype);
        }

        public Builder toBuilder()
        {
            return newBuilder(this);
        }

        protected Builder newBuilderForType(com.google.protobuf.GeneratedMessage.BuilderParent parent)
        {
            Builder builder = new Builder(parent);
            return builder;
        }

        protected volatile com.google.protobuf.Message.Builder newBuilderForType(com.google.protobuf.GeneratedMessage.BuilderParent builderparent)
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

        private static final Attribute defaultInstance;
        private final UnknownFieldSet unknownFields;
        public static Parser PARSER = new AbstractParser() {

            public Attribute parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                throws InvalidProtocolBufferException
            {
                return new Attribute(input, extensionRegistry);
            }

            public volatile Object parsePartialFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws InvalidProtocolBufferException
            {
                return parsePartialFrom(codedinputstream, extensionregistrylite);
            }

        }
;
        private int bitField0_;
        public static final int KIND_FIELD_NUMBER = 1;
        private AttributeKind kind_;
        public static final int VALUE_FIELD_NUMBER = 2;
        private LazyStringList value_;
        public static final int INT_VALUE_FIELD_NUMBER = 3;
        private List intValue_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private static final long serialVersionUID = 0L;

        static 
        {
            defaultInstance = new Attribute(true);
            defaultInstance.initFields();
        }








        private Attribute(com.google.protobuf.GeneratedMessage.Builder builder)
        {
            super(builder);
            memoizedIsInitialized = -1;
            memoizedSerializedSize = -1;
            unknownFields = builder.getUnknownFields();
        }

        private Attribute(boolean noInit)
        {
            memoizedIsInitialized = -1;
            memoizedSerializedSize = -1;
            unknownFields = UnknownFieldSet.getDefaultInstance();
        }

        private Attribute(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
            throws InvalidProtocolBufferException
        {
            int mutable_bitField0_;
            com.google.protobuf.UnknownFieldSet.Builder unknownFields;
            memoizedIsInitialized = -1;
            memoizedSerializedSize = -1;
            initFields();
            mutable_bitField0_ = 0;
            unknownFields = UnknownFieldSet.newBuilder();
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

                    default:
                        if(!parseUnknownField(input, unknownFields, extensionRegistry, tag))
                            done = true;
                        break;

                    case 8: // '\b'
                        int rawValue = input.readEnum();
                        AttributeKind value = AttributeKind.valueOf(rawValue);
                        if(value == null)
                        {
                            unknownFields.mergeVarintField(1, rawValue);
                        } else
                        {
                            bitField0_ |= 1;
                            kind_ = value;
                        }
                        break;

                    case 18: // '\022'
                        if((mutable_bitField0_ & 2) != 2)
                        {
                            value_ = new LazyStringArrayList();
                            mutable_bitField0_ |= 2;
                        }
                        value_.add(input.readBytes());
                        break;

                    case 24: // '\030'
                        if((mutable_bitField0_ & 4) != 4)
                        {
                            intValue_ = new ArrayList();
                            mutable_bitField0_ |= 4;
                        }
                        intValue_.add(Integer.valueOf(input.readInt32()));
                        break;

                    case 26: // '\032'
                        int length = input.readRawVarint32();
                        int limit = input.pushLimit(length);
                        if((mutable_bitField0_ & 4) != 4 && input.getBytesUntilLimit() > 0)
                        {
                            intValue_ = new ArrayList();
                            mutable_bitField0_ |= 4;
                        }
                        for(; input.getBytesUntilLimit() > 0; intValue_.add(Integer.valueOf(input.readInt32())));
                        input.popLimit(limit);
                        break;
                    }
                } while(true);
            }
            catch(InvalidProtocolBufferException e)
            {
                throw e.setUnfinishedMessage(this);
            }
            catch(IOException e)
            {
                throw (new InvalidProtocolBufferException(e.getMessage())).setUnfinishedMessage(this);
            }
            if((mutable_bitField0_ & 2) == 2)
                value_ = new UnmodifiableLazyStringList(value_);
            if((mutable_bitField0_ & 4) == 4)
                intValue_ = Collections.unmodifiableList(intValue_);
            this.unknownFields = unknownFields.build();
            makeExtensionsImmutable();
            break MISSING_BLOCK_LABEL_470;
            Exception exception;
            exception;
            if((mutable_bitField0_ & 2) == 2)
                value_ = new UnmodifiableLazyStringList(value_);
            if((mutable_bitField0_ & 4) == 4)
                intValue_ = Collections.unmodifiableList(intValue_);
            this.unknownFields = unknownFields.build();
            makeExtensionsImmutable();
            throw exception;
        }


    }

    public static interface AttributeOrBuilder
        extends MessageOrBuilder
    {

        public abstract boolean hasKind();

        public abstract AttributeKind getKind();

        public abstract List getValueList();

        public abstract int getValueCount();

        public abstract String getValue(int i);

        public abstract ByteString getValueBytes(int i);

        public abstract List getIntValueList();

        public abstract int getIntValueCount();

        public abstract int getIntValue(int i);
    }

    public static final class AttributeKind extends Enum
        implements ProtocolMessageEnum
    {

        public static AttributeKind[] values()
        {
            return (AttributeKind[])$VALUES.clone();
        }

        public static AttributeKind valueOf(String name)
        {
            return (AttributeKind)Enum.valueOf(soot/jimple/infoflow/android/iccta/Ic3Data$AttributeKind, name);
        }

        public final int getNumber()
        {
            return value;
        }

        public static AttributeKind valueOf(int value)
        {
            switch(value)
            {
            case 0: // '\0'
                return ACTION;

            case 1: // '\001'
                return CATEGORY;

            case 2: // '\002'
                return PACKAGE;

            case 3: // '\003'
                return CLASS;

            case 4: // '\004'
                return TYPE;

            case 5: // '\005'
                return URI;

            case 6: // '\006'
                return SCHEME;

            case 7: // '\007'
                return EXTRA;

            case 8: // '\b'
                return AUTHORITY;

            case 9: // '\t'
                return HOST;

            case 10: // '\n'
                return PATH;

            case 11: // '\013'
                return PORT;

            case 12: // '\f'
                return SSP;

            case 13: // '\r'
                return QUERY;

            case 14: // '\016'
                return FLAG;

            case 15: // '\017'
                return PRIORITY;
            }
            return null;
        }

        public static com.google.protobuf.Internal.EnumLiteMap internalGetValueMap()
        {
            return internalValueMap;
        }

        public final com.google.protobuf.Descriptors.EnumValueDescriptor getValueDescriptor()
        {
            return (com.google.protobuf.Descriptors.EnumValueDescriptor)getDescriptor().getValues().get(index);
        }

        public final com.google.protobuf.Descriptors.EnumDescriptor getDescriptorForType()
        {
            return getDescriptor();
        }

        public static final com.google.protobuf.Descriptors.EnumDescriptor getDescriptor()
        {
            return (com.google.protobuf.Descriptors.EnumDescriptor)Ic3Data.getDescriptor().getEnumTypes().get(0);
        }

        public static AttributeKind valueOf(com.google.protobuf.Descriptors.EnumValueDescriptor desc)
        {
            if(desc.getType() != getDescriptor())
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            else
                return VALUES[desc.getIndex()];
        }

        public static final AttributeKind ACTION;
        public static final AttributeKind CATEGORY;
        public static final AttributeKind PACKAGE;
        public static final AttributeKind CLASS;
        public static final AttributeKind TYPE;
        public static final AttributeKind URI;
        public static final AttributeKind SCHEME;
        public static final AttributeKind EXTRA;
        public static final AttributeKind AUTHORITY;
        public static final AttributeKind HOST;
        public static final AttributeKind PATH;
        public static final AttributeKind PORT;
        public static final AttributeKind SSP;
        public static final AttributeKind QUERY;
        public static final AttributeKind FLAG;
        public static final AttributeKind PRIORITY;
        public static final int ACTION_VALUE = 0;
        public static final int CATEGORY_VALUE = 1;
        public static final int PACKAGE_VALUE = 2;
        public static final int CLASS_VALUE = 3;
        public static final int TYPE_VALUE = 4;
        public static final int URI_VALUE = 5;
        public static final int SCHEME_VALUE = 6;
        public static final int EXTRA_VALUE = 7;
        public static final int AUTHORITY_VALUE = 8;
        public static final int HOST_VALUE = 9;
        public static final int PATH_VALUE = 10;
        public static final int PORT_VALUE = 11;
        public static final int SSP_VALUE = 12;
        public static final int QUERY_VALUE = 13;
        public static final int FLAG_VALUE = 14;
        public static final int PRIORITY_VALUE = 15;
        private static com.google.protobuf.Internal.EnumLiteMap internalValueMap = new com.google.protobuf.Internal.EnumLiteMap() {

            public AttributeKind findValueByNumber(int number)
            {
                return AttributeKind.valueOf(number);
            }

            public volatile com.google.protobuf.Internal.EnumLite findValueByNumber(int i)
            {
                return findValueByNumber(i);
            }

        }
;
        private static final AttributeKind VALUES[] = values();
        private final int index;
        private final int value;
        private static final AttributeKind $VALUES[];

        static 
        {
            ACTION = new AttributeKind("ACTION", 0, 0, 0);
            CATEGORY = new AttributeKind("CATEGORY", 1, 1, 1);
            PACKAGE = new AttributeKind("PACKAGE", 2, 2, 2);
            CLASS = new AttributeKind("CLASS", 3, 3, 3);
            TYPE = new AttributeKind("TYPE", 4, 4, 4);
            URI = new AttributeKind("URI", 5, 5, 5);
            SCHEME = new AttributeKind("SCHEME", 6, 6, 6);
            EXTRA = new AttributeKind("EXTRA", 7, 7, 7);
            AUTHORITY = new AttributeKind("AUTHORITY", 8, 8, 8);
            HOST = new AttributeKind("HOST", 9, 9, 9);
            PATH = new AttributeKind("PATH", 10, 10, 10);
            PORT = new AttributeKind("PORT", 11, 11, 11);
            SSP = new AttributeKind("SSP", 12, 12, 12);
            QUERY = new AttributeKind("QUERY", 13, 13, 13);
            FLAG = new AttributeKind("FLAG", 14, 14, 14);
            PRIORITY = new AttributeKind("PRIORITY", 15, 15, 15);
            $VALUES = (new AttributeKind[] {
                ACTION, CATEGORY, PACKAGE, CLASS, TYPE, URI, SCHEME, EXTRA, AUTHORITY, HOST, 
                PATH, PORT, SSP, QUERY, FLAG, PRIORITY
            });
        }

        private AttributeKind(String s, int i, int index, int value)
        {
            super(s, i);
            this.index = index;
            this.value = value;
        }
    }


    private Ic3Data()
    {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionregistry)
    {
    }

    public static com.google.protobuf.Descriptors.FileDescriptor getDescriptor()
    {
        return descriptor;
    }

    private static com.google.protobuf.Descriptors.Descriptor internal_static_edu_psu_cse_siis_ic3_Attribute_descriptor;
    private static com.google.protobuf.GeneratedMessage.FieldAccessorTable internal_static_edu_psu_cse_siis_ic3_Attribute_fieldAccessorTable;
    private static com.google.protobuf.Descriptors.Descriptor internal_static_edu_psu_cse_siis_ic3_Application_descriptor;
    private static com.google.protobuf.GeneratedMessage.FieldAccessorTable internal_static_edu_psu_cse_siis_ic3_Application_fieldAccessorTable;
    private static com.google.protobuf.Descriptors.Descriptor internal_static_edu_psu_cse_siis_ic3_Application_Permission_descriptor;
    private static com.google.protobuf.GeneratedMessage.FieldAccessorTable internal_static_edu_psu_cse_siis_ic3_Application_Permission_fieldAccessorTable;
    private static com.google.protobuf.Descriptors.Descriptor internal_static_edu_psu_cse_siis_ic3_Application_Component_descriptor;
    private static com.google.protobuf.GeneratedMessage.FieldAccessorTable internal_static_edu_psu_cse_siis_ic3_Application_Component_fieldAccessorTable;
    private static com.google.protobuf.Descriptors.Descriptor internal_static_edu_psu_cse_siis_ic3_Application_Component_Extra_descriptor;
    private static com.google.protobuf.GeneratedMessage.FieldAccessorTable internal_static_edu_psu_cse_siis_ic3_Application_Component_Extra_fieldAccessorTable;
    private static com.google.protobuf.Descriptors.Descriptor internal_static_edu_psu_cse_siis_ic3_Application_Component_IntentFilter_descriptor;
    private static com.google.protobuf.GeneratedMessage.FieldAccessorTable internal_static_edu_psu_cse_siis_ic3_Application_Component_IntentFilter_fieldAccessorTable;
    private static com.google.protobuf.Descriptors.Descriptor internal_static_edu_psu_cse_siis_ic3_Application_Component_Instruction_descriptor;
    private static com.google.protobuf.GeneratedMessage.FieldAccessorTable internal_static_edu_psu_cse_siis_ic3_Application_Component_Instruction_fieldAccessorTable;
    private static com.google.protobuf.Descriptors.Descriptor internal_static_edu_psu_cse_siis_ic3_Application_Component_ExitPoint_descriptor;
    private static com.google.protobuf.GeneratedMessage.FieldAccessorTable internal_static_edu_psu_cse_siis_ic3_Application_Component_ExitPoint_fieldAccessorTable;
    private static com.google.protobuf.Descriptors.Descriptor internal_static_edu_psu_cse_siis_ic3_Application_Component_ExitPoint_Intent_descriptor;
    private static com.google.protobuf.GeneratedMessage.FieldAccessorTable internal_static_edu_psu_cse_siis_ic3_Application_Component_ExitPoint_Intent_fieldAccessorTable;
    private static com.google.protobuf.Descriptors.Descriptor internal_static_edu_psu_cse_siis_ic3_Application_Component_ExitPoint_Uri_descriptor;
    private static com.google.protobuf.GeneratedMessage.FieldAccessorTable internal_static_edu_psu_cse_siis_ic3_Application_Component_ExitPoint_Uri_fieldAccessorTable;
    private static com.google.protobuf.Descriptors.FileDescriptor descriptor;

    static 
    {
        String descriptorData[] = {
            "\n\027protobuf/ic3_data.proto\022\024edu.psu.cse.siis.ic3\"`\n\tAttribute\0221\n\004kind\030\001 \001(\0162#.edu.psu.cse.siis.ic3.AttributeKind\022\r\n\005value\030\002 \003(\t\022\021\n\tint_value\030\003 \003(\005\"\301\016\n\013Application\022\f\n\004name\030\001 \001(\t\022\017\n\007version\030\002 \001(\r\022A\n\013permissions\030\003 \003(\0132,.edu.psu.cse.siis.ic3.Application.Permission\022\030\n\020used_permissions\030\004 \003(\t\022?\n\ncomponents\030\005 \003(\0132+.edu.psu.cse.siis.ic3.Application.Component\022\026\n\016analysis_start\030\006 \001(\003\022\024\n\fanalysis_end\030\007 \001(\003\022\016\n\006", "sample\030\b \001(\t\032\251\001\n\nPermission\022\f\n\004name\030\001 \001(\t\022A\n\005level\030\002 \001(\01622.edu.psu.cse.siis.ic3.Application.Permission.Level\"J\n\005Level\022\n\n\006NORMAL\020\000\022\r\n\tDANGEROUS\020\001\022\r\n\tSIGNATURE\020\002\022\027\n\023SIGNATURE_OR_SYSTEM\020\003\032\212\013\n\tComponent\022\f\n\004name\030\001 \001(\t\022G\n\004kind\030\002 \001(\01629.edu.psu.cse.siis.ic3.Application.Component.ComponentKind\022\020\n\bexported\030\003 \001(\b\022\022\n\npermission\030\004 \001(\t\022\017\n\007missing\030\005 \001(\r\022A\n\006extras\030\006 \003(\01321.edu.psu.cse.siis.ic3.Application.Componen", "t.Extra\022\024\n\falias_target\030\007 \001(\t\022\035\n\025grant_uri_permissions\030\b \001(\b\022\027\n\017read_permission\030\t \001(\t\022\030\n\020write_permission\030\n \001(\t\022\023\n\013authorities\030\013 \003(\t\022P\n\016intent_filters\030\f \003(\01328.edu.psu.cse.siis.ic3.Application.Component.IntentFilter\022J\n\013exit_points\030\r \003(\01325.edu.psu.cse.siis.ic3.Application.Component.ExitPoint\022Y\n\030registration_instruction\030\016 \001(\01327.edu.psu.cse.siis.ic3.Application.Component.Instruction\032d\n\005Extra\022\r\n\005extra\030", "\001 \001(\t\022L\n\013instruction\030\002 \001(\01327.edu.psu.cse.siis.ic3.Application.Component.Instruction\032C\n\fIntentFilter\0223\n\nattributes\030\001 \003(\0132\037.edu.psu.cse.siis.ic3.Attribute\032P\n\013Instruction\022\021\n\tstatement\030\001 \001(\t\022\022\n\nclass_name\030\002 \001(\t\022\016\n\006method\030\003 \001(\t\022\n\n\002id\030\004 \001(\r\032\332\003\n\tExitPoint\022L\n\013instruction\030\001 \001(\01327.edu.psu.cse.siis.ic3.Application.Component.Instruction\022G\n\004kind\030\002 \001(\01629.edu.psu.cse.siis.ic3.Application.Component.ComponentKind\022", "\017\n\007missing\030\003 \001(\r\022M\n\007intents\030\004 \003(\0132<.edu.psu.cse.siis.ic3.Application.Component.ExitPoint.Intent\022G\n\004uris\030\005 \003(\01329.edu.psu.cse.siis.ic3.Application.Component.ExitPoint.Uri\032Q\n\006Intent\0223\n\nattributes\030\001 \003(\0132\037.edu.psu.cse.siis.ic3.Attribute\022\022\n\npermission\030\002 \001(\t\032:\n\003Uri\0223\n\nattributes\030\001 \003(\0132\037.edu.psu.cse.siis.ic3.Attribute\"\\\n\rComponentKind\022\f\n\bACTIVITY\020\000\022\013\n\007SERVICE\020\001\022\f\n\bRECEIVER\020\002\022\024\n\020DYNAMIC_RECEIVER\020\003\022\f\n\bPROVI", "DER\020\004*\304\001\n\rAttributeKind\022\n\n\006ACTION\020\000\022\f\n\bCATEGORY\020\001\022\013\n\007PACKAGE\020\002\022\t\n\005CLASS\020\003\022\b\n\004TYPE\020\004\022\007\n\003URI\020\005\022\n\n\006SCHEME\020\006\022\t\n\005EXTRA\020\007\022\r\n\tAUTHORITY\020\b\022\b\n\004HOST\020\t\022\b\n\004PATH\020\n\022\b\n\004PORT\020\013\022\007\n\003SSP\020\f\022\t\n\005QUERY\020\r\022\b\n\004FLAG\020\016\022\f\n\bPRIORITY\020\017"
        };
        com.google.protobuf.Descriptors.FileDescriptor.InternalDescriptorAssigner assigner = new com.google.protobuf.Descriptors.FileDescriptor.InternalDescriptorAssigner() {

            public ExtensionRegistry assignDescriptors(com.google.protobuf.Descriptors.FileDescriptor root)
            {
                Ic3Data.descriptor = root;
                Ic3Data.internal_static_edu_psu_cse_siis_ic3_Attribute_descriptor = (com.google.protobuf.Descriptors.Descriptor)Ic3Data.getDescriptor().getMessageTypes().get(0);
                Ic3Data.internal_static_edu_psu_cse_siis_ic3_Attribute_fieldAccessorTable = new com.google.protobuf.GeneratedMessage.FieldAccessorTable(Ic3Data.internal_static_edu_psu_cse_siis_ic3_Attribute_descriptor, new String[] {
                    "Kind", "Value", "IntValue"
                });
                Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_descriptor = (com.google.protobuf.Descriptors.Descriptor)Ic3Data.getDescriptor().getMessageTypes().get(1);
                Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_fieldAccessorTable = new com.google.protobuf.GeneratedMessage.FieldAccessorTable(Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_descriptor, new String[] {
                    "Name", "Version", "Permissions", "UsedPermissions", "Components", "AnalysisStart", "AnalysisEnd", "Sample"
                });
                Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Permission_descriptor = (com.google.protobuf.Descriptors.Descriptor)Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_descriptor.getNestedTypes().get(0);
                Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Permission_fieldAccessorTable = new com.google.protobuf.GeneratedMessage.FieldAccessorTable(Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Permission_descriptor, new String[] {
                    "Name", "Level"
                });
                Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_descriptor = (com.google.protobuf.Descriptors.Descriptor)Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_descriptor.getNestedTypes().get(1);
                Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_fieldAccessorTable = new com.google.protobuf.GeneratedMessage.FieldAccessorTable(Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_descriptor, new String[] {
                    "Name", "Kind", "Exported", "Permission", "Missing", "Extras", "AliasTarget", "GrantUriPermissions", "ReadPermission", "WritePermission", 
                    "Authorities", "IntentFilters", "ExitPoints", "RegistrationInstruction"
                });
                Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_Extra_descriptor = (com.google.protobuf.Descriptors.Descriptor)Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_descriptor.getNestedTypes().get(0);
                Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_Extra_fieldAccessorTable = new com.google.protobuf.GeneratedMessage.FieldAccessorTable(Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_Extra_descriptor, new String[] {
                    "Extra", "Instruction"
                });
                Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_IntentFilter_descriptor = (com.google.protobuf.Descriptors.Descriptor)Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_descriptor.getNestedTypes().get(1);
                Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_IntentFilter_fieldAccessorTable = new com.google.protobuf.GeneratedMessage.FieldAccessorTable(Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_IntentFilter_descriptor, new String[] {
                    "Attributes"
                });
                Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_Instruction_descriptor = (com.google.protobuf.Descriptors.Descriptor)Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_descriptor.getNestedTypes().get(2);
                Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_Instruction_fieldAccessorTable = new com.google.protobuf.GeneratedMessage.FieldAccessorTable(Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_Instruction_descriptor, new String[] {
                    "Statement", "ClassName", "Method", "Id"
                });
                Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_ExitPoint_descriptor = (com.google.protobuf.Descriptors.Descriptor)Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_descriptor.getNestedTypes().get(3);
                Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_ExitPoint_fieldAccessorTable = new com.google.protobuf.GeneratedMessage.FieldAccessorTable(Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_ExitPoint_descriptor, new String[] {
                    "Instruction", "Kind", "Missing", "Intents", "Uris"
                });
                Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_ExitPoint_Intent_descriptor = (com.google.protobuf.Descriptors.Descriptor)Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_ExitPoint_descriptor.getNestedTypes().get(0);
                Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_ExitPoint_Intent_fieldAccessorTable = new com.google.protobuf.GeneratedMessage.FieldAccessorTable(Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_ExitPoint_Intent_descriptor, new String[] {
                    "Attributes", "Permission"
                });
                Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_ExitPoint_Uri_descriptor = (com.google.protobuf.Descriptors.Descriptor)Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_ExitPoint_descriptor.getNestedTypes().get(1);
                Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_ExitPoint_Uri_fieldAccessorTable = new com.google.protobuf.GeneratedMessage.FieldAccessorTable(Ic3Data.internal_static_edu_psu_cse_siis_ic3_Application_Component_ExitPoint_Uri_descriptor, new String[] {
                    "Attributes"
                });
                return null;
            }

        }
;
        com.google.protobuf.Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(descriptorData, new com.google.protobuf.Descriptors.FileDescriptor[0], assigner);
    }









































}
