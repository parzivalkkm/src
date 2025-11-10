// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TextFormat.java

package com.google.protobuf;

import java.io.IOException;
import java.io.Serializable;
import java.math.BigInteger;
import java.nio.CharBuffer;
import java.util.*;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

// Referenced classes of package com.google.protobuf:
//            ByteString, InvalidProtocolBufferException, UnknownFieldSet, Message, 
//            WireFormat, Internal, TextFormatEscaper, Descriptors, 
//            MessageOrBuilder, ExtensionRegistry, MessageReflection, TextFormatParseLocation, 
//            DynamicMessage, TypeRegistry, TextFormatParseInfoTree, DescriptorProtos, 
//            MapEntry

public final class TextFormat
{
    public static class InvalidEscapeSequenceException extends IOException
    {

        private static final long serialVersionUID = 0x8eb386a66cea3ee8L;

        InvalidEscapeSequenceException(String description)
        {
            super(description);
        }
    }

    public static class Parser
    {
        static final class UnknownField
        {

            final String message;
            final Type type;

            UnknownField(String message, Type type)
            {
                this.message = message;
                this.type = type;
            }
        }

        public static final class SingularOverwritePolicy extends Enum
        {

            public static SingularOverwritePolicy[] values()
            {
                return (SingularOverwritePolicy[])$VALUES.clone();
            }

            public static SingularOverwritePolicy valueOf(String name)
            {
                return (SingularOverwritePolicy)Enum.valueOf(com/google/protobuf/TextFormat$Parser$SingularOverwritePolicy, name);
            }

            public static final SingularOverwritePolicy ALLOW_SINGULAR_OVERWRITES;
            public static final SingularOverwritePolicy FORBID_SINGULAR_OVERWRITES;
            private static final SingularOverwritePolicy $VALUES[];

            static 
            {
                ALLOW_SINGULAR_OVERWRITES = new SingularOverwritePolicy("ALLOW_SINGULAR_OVERWRITES", 0);
                FORBID_SINGULAR_OVERWRITES = new SingularOverwritePolicy("FORBID_SINGULAR_OVERWRITES", 1);
                $VALUES = (new SingularOverwritePolicy[] {
                    ALLOW_SINGULAR_OVERWRITES, FORBID_SINGULAR_OVERWRITES
                });
            }

            private SingularOverwritePolicy(String s, int i)
            {
                super(s, i);
            }
        }


        private void detectSilentMarker(Tokenizer tokenizer1)
        {
        }

        public static Builder newBuilder()
        {
            return new Builder();
        }

        public void merge(Readable input, Message.Builder builder)
            throws IOException
        {
            merge(input, ExtensionRegistry.getEmptyRegistry(), builder);
        }

        public void merge(CharSequence input, Message.Builder builder)
            throws ParseException
        {
            merge(input, ExtensionRegistry.getEmptyRegistry(), builder);
        }

        public void merge(Readable input, ExtensionRegistry extensionRegistry, Message.Builder builder)
            throws IOException
        {
            merge(((CharSequence) (toStringBuilder(input))), extensionRegistry, builder);
        }

        private static StringBuilder toStringBuilder(Readable input)
            throws IOException
        {
            StringBuilder text = new StringBuilder();
            CharBuffer buffer = CharBuffer.allocate(4096);
            do
            {
                int n = input.read(buffer);
                if(n != -1)
                {
                    buffer.flip();
                    text.append(buffer, 0, n);
                } else
                {
                    return text;
                }
            } while(true);
        }

        private void checkUnknownFields(List unknownFields)
            throws ParseException
        {
            if(unknownFields.isEmpty())
                return;
            StringBuilder msg = new StringBuilder("Input contains unknown fields and/or extensions:");
            UnknownField field;
            for(Iterator iterator = unknownFields.iterator(); iterator.hasNext(); msg.append('\n').append(field.message))
                field = (UnknownField)iterator.next();

            if(allowUnknownFields)
            {
                TextFormat.logger.warning(msg.toString());
                return;
            }
            int firstErrorIndex = 0;
            if(allowUnknownExtensions)
            {
                boolean allUnknownExtensions = true;
                Iterator iterator1 = unknownFields.iterator();
                do
                {
                    if(!iterator1.hasNext())
                        break;
                    UnknownField field = (UnknownField)iterator1.next();
                    if(field.type == UnknownField.Type.FIELD)
                    {
                        allUnknownExtensions = false;
                        break;
                    }
                    firstErrorIndex++;
                } while(true);
                if(allUnknownExtensions)
                {
                    TextFormat.logger.warning(msg.toString());
                    return;
                }
            }
            String lineColumn[] = ((UnknownField)unknownFields.get(firstErrorIndex)).message.split(":");
            throw new ParseException(Integer.parseInt(lineColumn[0]), Integer.parseInt(lineColumn[1]), msg.toString());
        }

        public void merge(CharSequence input, ExtensionRegistry extensionRegistry, Message.Builder builder)
            throws ParseException
        {
            Tokenizer tokenizer = new Tokenizer(input);
            MessageReflection.BuilderAdapter target = new MessageReflection.BuilderAdapter(builder);
            List unknownFields = new ArrayList();
            for(; !tokenizer.atEnd(); mergeField(tokenizer, extensionRegistry, target, unknownFields));
            checkUnknownFields(unknownFields);
        }

        private void mergeField(Tokenizer tokenizer, ExtensionRegistry extensionRegistry, MessageReflection.MergeTarget target, List unknownFields)
            throws ParseException
        {
            mergeField(tokenizer, extensionRegistry, target, parseInfoTreeBuilder, unknownFields);
        }

        private void mergeField(Tokenizer tokenizer, ExtensionRegistry extensionRegistry, MessageReflection.MergeTarget target, TextFormatParseInfoTree.Builder parseTreeBuilder, List unknownFields)
            throws ParseException
        {
            Descriptors.FieldDescriptor field = null;
            int startLine = tokenizer.getLine();
            int startColumn = tokenizer.getColumn();
            Descriptors.Descriptor type = target.getDescriptorForType();
            ExtensionRegistry.ExtensionInfo extension = null;
            if("google.protobuf.Any".equals(type.getFullName()) && tokenizer.tryConsume("["))
            {
                mergeAnyFieldValue(tokenizer, extensionRegistry, target, parseTreeBuilder, unknownFields, type);
                return;
            }
            if(tokenizer.tryConsume("["))
            {
                StringBuilder name = new StringBuilder(tokenizer.consumeIdentifier());
                for(; tokenizer.tryConsume("."); name.append(tokenizer.consumeIdentifier()))
                    name.append('.');

                extension = target.findExtensionByName(extensionRegistry, name.toString());
                if(extension == null)
                {
                    String message = (new StringBuilder()).append(tokenizer.getPreviousLine() + 1).append(":").append(tokenizer.getPreviousColumn() + 1).append(":\t").append(type.getFullName()).append(".[").append(name).append("]").toString();
                    unknownFields.add(new UnknownField(message, UnknownField.Type.EXTENSION));
                } else
                {
                    if(extension.descriptor.getContainingType() != type)
                        throw tokenizer.parseExceptionPreviousToken((new StringBuilder()).append("Extension \"").append(name).append("\" does not extend message type \"").append(type.getFullName()).append("\".").toString());
                    field = extension.descriptor;
                }
                tokenizer.consume("]");
            } else
            {
                String name = tokenizer.consumeIdentifier();
                field = type.findFieldByName(name);
                if(field == null)
                {
                    String lowerName = name.toLowerCase(Locale.US);
                    field = type.findFieldByName(lowerName);
                    if(field != null && field.getType() != Descriptors.FieldDescriptor.Type.GROUP)
                        field = null;
                }
                if(field != null && field.getType() == Descriptors.FieldDescriptor.Type.GROUP && !field.getMessageType().getName().equals(name))
                    field = null;
                if(field == null)
                {
                    String message = (new StringBuilder()).append(tokenizer.getPreviousLine() + 1).append(":").append(tokenizer.getPreviousColumn() + 1).append(":\t").append(type.getFullName()).append(".").append(name).toString();
                    unknownFields.add(new UnknownField(message, UnknownField.Type.FIELD));
                }
            }
            if(field == null)
            {
                detectSilentMarker(tokenizer);
                if(tokenizer.tryConsume(":") && !tokenizer.lookingAt("{") && !tokenizer.lookingAt("<"))
                    skipFieldValue(tokenizer);
                else
                    skipFieldMessage(tokenizer);
                return;
            }
            if(field.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE)
            {
                detectSilentMarker(tokenizer);
                tokenizer.tryConsume(":");
                if(parseTreeBuilder != null)
                {
                    TextFormatParseInfoTree.Builder childParseTreeBuilder = parseTreeBuilder.getBuilderForSubMessageField(field);
                    consumeFieldValues(tokenizer, extensionRegistry, target, field, extension, childParseTreeBuilder, unknownFields);
                } else
                {
                    consumeFieldValues(tokenizer, extensionRegistry, target, field, extension, parseTreeBuilder, unknownFields);
                }
            } else
            {
                detectSilentMarker(tokenizer);
                tokenizer.consume(":");
                consumeFieldValues(tokenizer, extensionRegistry, target, field, extension, parseTreeBuilder, unknownFields);
            }
            if(parseTreeBuilder != null)
                parseTreeBuilder.setLocation(field, TextFormatParseLocation.create(startLine, startColumn));
            if(!tokenizer.tryConsume(";"))
                tokenizer.tryConsume(",");
        }

        private void consumeFieldValues(Tokenizer tokenizer, ExtensionRegistry extensionRegistry, MessageReflection.MergeTarget target, Descriptors.FieldDescriptor field, ExtensionRegistry.ExtensionInfo extension, TextFormatParseInfoTree.Builder parseTreeBuilder, List unknownFields)
            throws ParseException
        {
            if(field.isRepeated() && tokenizer.tryConsume("["))
            {
                if(!tokenizer.tryConsume("]"))
                    do
                    {
                        consumeFieldValue(tokenizer, extensionRegistry, target, field, extension, parseTreeBuilder, unknownFields);
                        if(tokenizer.tryConsume("]"))
                            break;
                        tokenizer.consume(",");
                    } while(true);
            } else
            {
                consumeFieldValue(tokenizer, extensionRegistry, target, field, extension, parseTreeBuilder, unknownFields);
            }
        }

        private void consumeFieldValue(Tokenizer tokenizer, ExtensionRegistry extensionRegistry, MessageReflection.MergeTarget target, Descriptors.FieldDescriptor field, ExtensionRegistry.ExtensionInfo extension, TextFormatParseInfoTree.Builder parseTreeBuilder, List unknownFields)
            throws ParseException
        {
            if(singularOverwritePolicy == SingularOverwritePolicy.FORBID_SINGULAR_OVERWRITES && !field.isRepeated())
            {
                if(target.hasField(field))
                    throw tokenizer.parseExceptionPreviousToken((new StringBuilder()).append("Non-repeated field \"").append(field.getFullName()).append("\" cannot be overwritten.").toString());
                if(field.getContainingOneof() != null && target.hasOneof(field.getContainingOneof()))
                {
                    Descriptors.OneofDescriptor oneof = field.getContainingOneof();
                    throw tokenizer.parseExceptionPreviousToken((new StringBuilder()).append("Field \"").append(field.getFullName()).append("\" is specified along with field \"").append(target.getOneofFieldDescriptor(oneof).getFullName()).append("\", another member of oneof \"").append(oneof.getName()).append("\".").toString());
                }
            }
            Object value = null;
            static class _cls1
            {

                static final int $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType[];
                static final int $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[];

                static 
                {
                    $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type = new int[Descriptors.FieldDescriptor.Type.values().length];
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.INT32.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError nosuchfielderror) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.SINT32.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError nosuchfielderror1) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.SFIXED32.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError nosuchfielderror2) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.INT64.ordinal()] = 4;
                    }
                    catch(NoSuchFieldError nosuchfielderror3) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.SINT64.ordinal()] = 5;
                    }
                    catch(NoSuchFieldError nosuchfielderror4) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.SFIXED64.ordinal()] = 6;
                    }
                    catch(NoSuchFieldError nosuchfielderror5) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.BOOL.ordinal()] = 7;
                    }
                    catch(NoSuchFieldError nosuchfielderror6) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.FLOAT.ordinal()] = 8;
                    }
                    catch(NoSuchFieldError nosuchfielderror7) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.DOUBLE.ordinal()] = 9;
                    }
                    catch(NoSuchFieldError nosuchfielderror8) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.UINT32.ordinal()] = 10;
                    }
                    catch(NoSuchFieldError nosuchfielderror9) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.FIXED32.ordinal()] = 11;
                    }
                    catch(NoSuchFieldError nosuchfielderror10) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.UINT64.ordinal()] = 12;
                    }
                    catch(NoSuchFieldError nosuchfielderror11) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.FIXED64.ordinal()] = 13;
                    }
                    catch(NoSuchFieldError nosuchfielderror12) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.STRING.ordinal()] = 14;
                    }
                    catch(NoSuchFieldError nosuchfielderror13) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.BYTES.ordinal()] = 15;
                    }
                    catch(NoSuchFieldError nosuchfielderror14) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.ENUM.ordinal()] = 16;
                    }
                    catch(NoSuchFieldError nosuchfielderror15) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.MESSAGE.ordinal()] = 17;
                    }
                    catch(NoSuchFieldError nosuchfielderror16) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[Descriptors.FieldDescriptor.Type.GROUP.ordinal()] = 18;
                    }
                    catch(NoSuchFieldError nosuchfielderror17) { }
                    $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType = new int[Descriptors.FieldDescriptor.JavaType.values().length];
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType[Descriptors.FieldDescriptor.JavaType.BOOLEAN.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError nosuchfielderror18) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType[Descriptors.FieldDescriptor.JavaType.LONG.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError nosuchfielderror19) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType[Descriptors.FieldDescriptor.JavaType.INT.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError nosuchfielderror20) { }
                    try
                    {
                        $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType[Descriptors.FieldDescriptor.JavaType.STRING.ordinal()] = 4;
                    }
                    catch(NoSuchFieldError nosuchfielderror21) { }
                }
            }

            if(field.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE)
            {
                String endToken;
                if(tokenizer.tryConsume("<"))
                {
                    endToken = ">";
                } else
                {
                    tokenizer.consume("{");
                    endToken = "}";
                }
                if(field.getMessageType().getFullName().equals("google.protobuf.Any") && tokenizer.tryConsume("["))
                {
                    Message anyBuilder = DynamicMessage.getDefaultInstance(field.getMessageType());
                    MessageReflection.MergeTarget anyField = target.newMergeTargetForField(field, anyBuilder);
                    mergeAnyFieldValue(tokenizer, extensionRegistry, anyField, parseTreeBuilder, unknownFields, field.getMessageType());
                    value = anyField.finish();
                    tokenizer.consume(endToken);
                } else
                {
                    Message defaultInstance = extension != null ? extension.defaultInstance : null;
                    MessageReflection.MergeTarget subField = target.newMergeTargetForField(field, defaultInstance);
                    for(; !tokenizer.tryConsume(endToken); mergeField(tokenizer, extensionRegistry, subField, parseTreeBuilder, unknownFields))
                        if(tokenizer.atEnd())
                            throw tokenizer.parseException((new StringBuilder()).append("Expected \"").append(endToken).append("\".").toString());

                    value = subField.finish();
                }
            } else
            {
                switch(_cls1..SwitchMap.com.google.protobuf.Descriptors.FieldDescriptor.Type[field.getType().ordinal()])
                {
                default:
                    break;

                case 1: // '\001'
                case 2: // '\002'
                case 3: // '\003'
                    value = Integer.valueOf(tokenizer.consumeInt32());
                    break;

                case 4: // '\004'
                case 5: // '\005'
                case 6: // '\006'
                    value = Long.valueOf(tokenizer.consumeInt64());
                    break;

                case 10: // '\n'
                case 11: // '\013'
                    value = Integer.valueOf(tokenizer.consumeUInt32());
                    break;

                case 12: // '\f'
                case 13: // '\r'
                    value = Long.valueOf(tokenizer.consumeUInt64());
                    break;

                case 8: // '\b'
                    value = Float.valueOf(tokenizer.consumeFloat());
                    break;

                case 9: // '\t'
                    value = Double.valueOf(tokenizer.consumeDouble());
                    break;

                case 7: // '\007'
                    value = Boolean.valueOf(tokenizer.consumeBoolean());
                    break;

                case 14: // '\016'
                    value = tokenizer.consumeString();
                    break;

                case 15: // '\017'
                    value = tokenizer.consumeByteString();
                    break;

                case 16: // '\020'
                    Descriptors.EnumDescriptor enumType = field.getEnumType();
                    String unknownValueMsg;
                    if(tokenizer.lookingAtInteger())
                    {
                        int number = tokenizer.consumeInt32();
                        value = enumType.findValueByNumber(number);
                        if(value != null)
                            break;
                        unknownValueMsg = (new StringBuilder()).append("Enum type \"").append(enumType.getFullName()).append("\" has no value with number ").append(number).append('.').toString();
                        if(allowUnknownEnumValues)
                        {
                            TextFormat.logger.warning(unknownValueMsg);
                            return;
                        } else
                        {
                            throw tokenizer.parseExceptionPreviousToken((new StringBuilder()).append("Enum type \"").append(enumType.getFullName()).append("\" has no value with number ").append(number).append('.').toString());
                        }
                    }
                    String id = tokenizer.consumeIdentifier();
                    value = enumType.findValueByName(id);
                    if(value != null)
                        break;
                    unknownValueMsg = (new StringBuilder()).append("Enum type \"").append(enumType.getFullName()).append("\" has no value named \"").append(id).append("\".").toString();
                    if(allowUnknownEnumValues)
                    {
                        TextFormat.logger.warning(unknownValueMsg);
                        return;
                    } else
                    {
                        throw tokenizer.parseExceptionPreviousToken(unknownValueMsg);
                    }

                case 17: // '\021'
                case 18: // '\022'
                    throw new RuntimeException("Can't get here.");
                }
            }
            if(field.isRepeated())
                target.addRepeatedField(field, value);
            else
                target.setField(field, value);
        }

        private void mergeAnyFieldValue(Tokenizer tokenizer, ExtensionRegistry extensionRegistry, MessageReflection.MergeTarget target, TextFormatParseInfoTree.Builder parseTreeBuilder, List unknownFields, Descriptors.Descriptor anyDescriptor)
            throws ParseException
        {
            StringBuilder typeUrlBuilder = new StringBuilder();
            do
            {
                typeUrlBuilder.append(tokenizer.consumeIdentifier());
                if(tokenizer.tryConsume("]"))
                    break;
                if(tokenizer.tryConsume("/"))
                    typeUrlBuilder.append("/");
                else
                if(tokenizer.tryConsume("."))
                    typeUrlBuilder.append(".");
                else
                    throw tokenizer.parseExceptionPreviousToken("Expected a valid type URL.");
            } while(true);
            detectSilentMarker(tokenizer);
            tokenizer.tryConsume(":");
            String anyEndToken;
            if(tokenizer.tryConsume("<"))
            {
                anyEndToken = ">";
            } else
            {
                tokenizer.consume("{");
                anyEndToken = "}";
            }
            String typeUrl = typeUrlBuilder.toString();
            Descriptors.Descriptor contentType = null;
            try
            {
                contentType = typeRegistry.getDescriptorForTypeUrl(typeUrl);
            }
            catch(InvalidProtocolBufferException e)
            {
                throw tokenizer.parseException((new StringBuilder()).append("Invalid valid type URL. Found: ").append(typeUrl).toString());
            }
            if(contentType == null)
                throw tokenizer.parseException((new StringBuilder()).append("Unable to parse Any of type: ").append(typeUrl).append(". Please make sure that the TypeRegistry contains the descriptors for the given types.").toString());
            Message.Builder contentBuilder = DynamicMessage.getDefaultInstance(contentType).newBuilderForType();
            MessageReflection.BuilderAdapter contentTarget = new MessageReflection.BuilderAdapter(contentBuilder);
            for(; !tokenizer.tryConsume(anyEndToken); mergeField(tokenizer, extensionRegistry, contentTarget, parseTreeBuilder, unknownFields));
            target.setField(anyDescriptor.findFieldByName("type_url"), typeUrlBuilder.toString());
            target.setField(anyDescriptor.findFieldByName("value"), contentBuilder.build().toByteString());
        }

        private void skipField(Tokenizer tokenizer)
            throws ParseException
        {
            if(tokenizer.tryConsume("["))
            {
                do
                    tokenizer.consumeIdentifier();
                while(tokenizer.tryConsume("."));
                tokenizer.consume("]");
            } else
            {
                tokenizer.consumeIdentifier();
            }
            detectSilentMarker(tokenizer);
            if(tokenizer.tryConsume(":") && !tokenizer.lookingAt("<") && !tokenizer.lookingAt("{"))
                skipFieldValue(tokenizer);
            else
                skipFieldMessage(tokenizer);
            if(!tokenizer.tryConsume(";"))
                tokenizer.tryConsume(",");
        }

        private void skipFieldMessage(Tokenizer tokenizer)
            throws ParseException
        {
            String delimiter;
            if(tokenizer.tryConsume("<"))
            {
                delimiter = ">";
            } else
            {
                tokenizer.consume("{");
                delimiter = "}";
            }
            for(; !tokenizer.lookingAt(">") && !tokenizer.lookingAt("}"); skipField(tokenizer));
            tokenizer.consume(delimiter);
        }

        private void skipFieldValue(Tokenizer tokenizer)
            throws ParseException
        {
            if(tokenizer.tryConsumeString())
            {
                while(tokenizer.tryConsumeString()) ;
                return;
            }
            if(!tokenizer.tryConsumeIdentifier() && !tokenizer.tryConsumeInt64() && !tokenizer.tryConsumeUInt64() && !tokenizer.tryConsumeDouble() && !tokenizer.tryConsumeFloat())
                throw tokenizer.parseException((new StringBuilder()).append("Invalid field value: ").append(tokenizer.currentToken).toString());
            else
                return;
        }

        private final TypeRegistry typeRegistry;
        private final boolean allowUnknownFields;
        private final boolean allowUnknownEnumValues;
        private final boolean allowUnknownExtensions;
        private final SingularOverwritePolicy singularOverwritePolicy;
        private TextFormatParseInfoTree.Builder parseInfoTreeBuilder;
        private static final int BUFFER_SIZE = 4096;

        private Parser(TypeRegistry typeRegistry, boolean allowUnknownFields, boolean allowUnknownEnumValues, boolean allowUnknownExtensions, SingularOverwritePolicy singularOverwritePolicy, TextFormatParseInfoTree.Builder parseInfoTreeBuilder)
        {
            this.typeRegistry = typeRegistry;
            this.allowUnknownFields = allowUnknownFields;
            this.allowUnknownEnumValues = allowUnknownEnumValues;
            this.allowUnknownExtensions = allowUnknownExtensions;
            this.singularOverwritePolicy = singularOverwritePolicy;
            this.parseInfoTreeBuilder = parseInfoTreeBuilder;
        }

    }

    public static class UnknownFieldParseException extends ParseException
    {

        public String getUnknownField()
        {
            return unknownField;
        }

        private final String unknownField;

        public UnknownFieldParseException(String message)
        {
            this(-1, -1, "", message);
        }

        public UnknownFieldParseException(int line, int column, String unknownField, String message)
        {
            super(line, column, message);
            this.unknownField = unknownField;
        }
    }

    public static class ParseException extends IOException
    {

        public int getLine()
        {
            return line;
        }

        public int getColumn()
        {
            return column;
        }

        private static final long serialVersionUID = 0x2c5b241b4d0ff6f6L;
        private final int line;
        private final int column;

        public ParseException(String message)
        {
            this(-1, -1, message);
        }

        public ParseException(int line, int column, String message)
        {
            super((new StringBuilder()).append(Integer.toString(line)).append(":").append(column).append(": ").append(message).toString());
            this.line = line;
            this.column = column;
        }
    }

    private static final class Tokenizer
    {

        int getPreviousLine()
        {
            return previousLine;
        }

        int getPreviousColumn()
        {
            return previousColumn;
        }

        int getLine()
        {
            return line;
        }

        int getColumn()
        {
            return column;
        }

        boolean getContainsSilentMarkerAfterCurrentToken()
        {
            return containsSilentMarkerAfterCurrentToken;
        }

        boolean getContainsSilentMarkerAfterPrevToken()
        {
            return containsSilentMarkerAfterPrevToken;
        }

        boolean atEnd()
        {
            return currentToken.length() == 0;
        }

        void nextToken()
        {
            previousLine = line;
            previousColumn = column;
            for(; pos < matcher.regionStart(); pos++)
                if(text.charAt(pos) == '\n')
                {
                    line++;
                    column = 0;
                } else
                {
                    column++;
                }

            if(matcher.regionStart() == matcher.regionEnd())
            {
                currentToken = "";
            } else
            {
                matcher.usePattern(TOKEN);
                if(matcher.lookingAt())
                {
                    currentToken = matcher.group();
                    matcher.region(matcher.end(), matcher.regionEnd());
                } else
                {
                    currentToken = String.valueOf(text.charAt(pos));
                    matcher.region(pos + 1, matcher.regionEnd());
                }
                skipWhitespace();
            }
        }

        private void skipWhitespace()
        {
            matcher.usePattern(WHITESPACE);
            if(matcher.lookingAt())
                matcher.region(matcher.end(), matcher.regionEnd());
        }

        boolean tryConsume(String token)
        {
            if(currentToken.equals(token))
            {
                nextToken();
                return true;
            } else
            {
                return false;
            }
        }

        void consume(String token)
            throws ParseException
        {
            if(!tryConsume(token))
                throw parseException((new StringBuilder()).append("Expected \"").append(token).append("\".").toString());
            else
                return;
        }

        boolean lookingAtInteger()
        {
            if(currentToken.length() == 0)
            {
                return false;
            } else
            {
                char c = currentToken.charAt(0);
                return '0' <= c && c <= '9' || c == '-' || c == '+';
            }
        }

        boolean lookingAt(String text)
        {
            return currentToken.equals(text);
        }

        String consumeIdentifier()
            throws ParseException
        {
            for(int i = 0; i < currentToken.length(); i++)
            {
                char c = currentToken.charAt(i);
                if(('a' > c || c > 'z') && ('A' > c || c > 'Z') && ('0' > c || c > '9') && c != '_' && c != '.')
                    throw parseException((new StringBuilder()).append("Expected identifier. Found '").append(currentToken).append("'").toString());
            }

            String result = currentToken;
            nextToken();
            return result;
        }

        boolean tryConsumeIdentifier()
        {
            try
            {
                consumeIdentifier();
                return true;
            }
            catch(ParseException e)
            {
                return false;
            }
        }

        int consumeInt32()
            throws ParseException
        {
            try
            {
                int result = TextFormat.parseInt32(currentToken);
                nextToken();
                return result;
            }
            catch(NumberFormatException e)
            {
                throw integerParseException(e);
            }
        }

        int consumeUInt32()
            throws ParseException
        {
            try
            {
                int result = TextFormat.parseUInt32(currentToken);
                nextToken();
                return result;
            }
            catch(NumberFormatException e)
            {
                throw integerParseException(e);
            }
        }

        long consumeInt64()
            throws ParseException
        {
            try
            {
                long result = TextFormat.parseInt64(currentToken);
                nextToken();
                return result;
            }
            catch(NumberFormatException e)
            {
                throw integerParseException(e);
            }
        }

        boolean tryConsumeInt64()
        {
            try
            {
                consumeInt64();
                return true;
            }
            catch(ParseException e)
            {
                return false;
            }
        }

        long consumeUInt64()
            throws ParseException
        {
            try
            {
                long result = TextFormat.parseUInt64(currentToken);
                nextToken();
                return result;
            }
            catch(NumberFormatException e)
            {
                throw integerParseException(e);
            }
        }

        public boolean tryConsumeUInt64()
        {
            try
            {
                consumeUInt64();
                return true;
            }
            catch(ParseException e)
            {
                return false;
            }
        }

        public double consumeDouble()
            throws ParseException
        {
            if(DOUBLE_INFINITY.matcher(currentToken).matches())
            {
                boolean negative = currentToken.startsWith("-");
                nextToken();
                return negative ? (-1.0D / 0.0D) : (1.0D / 0.0D);
            }
            if(currentToken.equalsIgnoreCase("nan"))
            {
                nextToken();
                return (0.0D / 0.0D);
            }
            try
            {
                double result = Double.parseDouble(currentToken);
                nextToken();
                return result;
            }
            catch(NumberFormatException e)
            {
                throw floatParseException(e);
            }
        }

        public boolean tryConsumeDouble()
        {
            try
            {
                consumeDouble();
                return true;
            }
            catch(ParseException e)
            {
                return false;
            }
        }

        public float consumeFloat()
            throws ParseException
        {
            if(FLOAT_INFINITY.matcher(currentToken).matches())
            {
                boolean negative = currentToken.startsWith("-");
                nextToken();
                return negative ? (-1.0F / 0.0F) : (1.0F / 0.0F);
            }
            if(FLOAT_NAN.matcher(currentToken).matches())
            {
                nextToken();
                return (0.0F / 0.0F);
            }
            try
            {
                float result = Float.parseFloat(currentToken);
                nextToken();
                return result;
            }
            catch(NumberFormatException e)
            {
                throw floatParseException(e);
            }
        }

        public boolean tryConsumeFloat()
        {
            try
            {
                consumeFloat();
                return true;
            }
            catch(ParseException e)
            {
                return false;
            }
        }

        public boolean consumeBoolean()
            throws ParseException
        {
            if(currentToken.equals("true") || currentToken.equals("True") || currentToken.equals("t") || currentToken.equals("1"))
            {
                nextToken();
                return true;
            }
            if(currentToken.equals("false") || currentToken.equals("False") || currentToken.equals("f") || currentToken.equals("0"))
            {
                nextToken();
                return false;
            } else
            {
                throw parseException((new StringBuilder()).append("Expected \"true\" or \"false\". Found \"").append(currentToken).append("\".").toString());
            }
        }

        public String consumeString()
            throws ParseException
        {
            return consumeByteString().toStringUtf8();
        }

        boolean tryConsumeString()
        {
            try
            {
                consumeString();
                return true;
            }
            catch(ParseException e)
            {
                return false;
            }
        }

        ByteString consumeByteString()
            throws ParseException
        {
            List list = new ArrayList();
            consumeByteString(list);
            for(; currentToken.startsWith("'") || currentToken.startsWith("\""); consumeByteString(list));
            return ByteString.copyFrom(list);
        }

        private void consumeByteString(List list)
            throws ParseException
        {
            char quote = currentToken.length() <= 0 ? '\0' : currentToken.charAt(0);
            if(quote != '"' && quote != '\'')
                throw parseException("Expected string.");
            if(currentToken.length() < 2 || currentToken.charAt(currentToken.length() - 1) != quote)
                throw parseException("String missing ending quote.");
            try
            {
                String escaped = currentToken.substring(1, currentToken.length() - 1);
                ByteString result = TextFormat.unescapeBytes(escaped);
                nextToken();
                list.add(result);
            }
            catch(InvalidEscapeSequenceException e)
            {
                throw parseException(e.getMessage());
            }
        }

        ParseException parseException(String description)
        {
            return new ParseException(line + 1, column + 1, description);
        }

        ParseException parseExceptionPreviousToken(String description)
        {
            return new ParseException(previousLine + 1, previousColumn + 1, description);
        }

        private ParseException integerParseException(NumberFormatException e)
        {
            return parseException((new StringBuilder()).append("Couldn't parse integer: ").append(e.getMessage()).toString());
        }

        private ParseException floatParseException(NumberFormatException e)
        {
            return parseException((new StringBuilder()).append("Couldn't parse number: ").append(e.getMessage()).toString());
        }

        private final CharSequence text;
        private final Matcher matcher;
        private String currentToken;
        private int pos;
        private int line;
        private int column;
        private int previousLine;
        private int previousColumn;
        private static final Pattern WHITESPACE = Pattern.compile("(\\s|(#.*$))++", 8);
        private static final Pattern TOKEN = Pattern.compile("[a-zA-Z_][0-9a-zA-Z_+-]*+|[.]?[0-9+-][0-9a-zA-Z_.+-]*+|\"([^\"\n\\\\]|\\\\.)*+(\"|\\\\?$)|'([^'\n\\\\]|\\\\.)*+('|\\\\?$)", 8);
        private static final Pattern DOUBLE_INFINITY = Pattern.compile("-?inf(inity)?", 2);
        private static final Pattern FLOAT_INFINITY = Pattern.compile("-?inf(inity)?f?", 2);
        private static final Pattern FLOAT_NAN = Pattern.compile("nanf?", 2);
        private boolean containsSilentMarkerAfterCurrentToken;
        private boolean containsSilentMarkerAfterPrevToken;



        private Tokenizer(CharSequence text)
        {
            pos = 0;
            line = 0;
            column = 0;
            previousLine = 0;
            previousColumn = 0;
            containsSilentMarkerAfterCurrentToken = false;
            containsSilentMarkerAfterPrevToken = false;
            this.text = text;
            matcher = WHITESPACE.matcher(text);
            skipWhitespace();
            nextToken();
        }

    }

    private static final class TextGenerator
    {

        public void indent()
        {
            indent.append("  ");
        }

        public void outdent()
        {
            int length = indent.length();
            if(length == 0)
            {
                throw new IllegalArgumentException(" Outdent() without matching Indent().");
            } else
            {
                indent.setLength(length - 2);
                return;
            }
        }

        public void print(CharSequence text)
            throws IOException
        {
            if(atStartOfLine)
            {
                atStartOfLine = false;
                output.append((CharSequence)(singleLineMode ? " " : indent));
            }
            output.append(text);
        }

        public void eol()
            throws IOException
        {
            if(!singleLineMode)
                output.append("\n");
            atStartOfLine = true;
        }

        private final Appendable output;
        private final StringBuilder indent;
        private final boolean singleLineMode;
        private boolean atStartOfLine;

        private TextGenerator(Appendable output, boolean singleLineMode)
        {
            indent = new StringBuilder();
            atStartOfLine = false;
            this.output = output;
            this.singleLineMode = singleLineMode;
        }

    }

    public static final class Printer
    {
        private static class MapEntryAdapter
            implements Comparable
        {

            private static Descriptors.FieldDescriptor.JavaType extractFieldType(Descriptors.FieldDescriptor fieldDescriptor)
            {
                return ((Descriptors.FieldDescriptor)fieldDescriptor.getMessageType().getFields().get(0)).getJavaType();
            }

            Object getKey()
            {
                if(mapEntry != null)
                    return mapEntry.getKey();
                else
                    return null;
            }

            Object getEntry()
            {
                if(mapEntry != null)
                    return mapEntry;
                else
                    return entry;
            }

            public int compareTo(MapEntryAdapter b)
            {
                if(getKey() == null || b.getKey() == null)
                {
                    TextFormat.logger.info("Invalid key for map field.");
                    return -1;
                }
                switch(_cls1..SwitchMap.com.google.protobuf.Descriptors.FieldDescriptor.JavaType[fieldType.ordinal()])
                {
                case 1: // '\001'
                    return Boolean.valueOf(((Boolean)getKey()).booleanValue()).compareTo(Boolean.valueOf(((Boolean)b.getKey()).booleanValue()));

                case 2: // '\002'
                    return Long.valueOf(((Long)getKey()).longValue()).compareTo(Long.valueOf(((Long)b.getKey()).longValue()));

                case 3: // '\003'
                    return Integer.valueOf(((Integer)getKey()).intValue()).compareTo(Integer.valueOf(((Integer)b.getKey()).intValue()));

                case 4: // '\004'
                    String aString = (String)getKey();
                    String bString = (String)b.getKey();
                    if(aString == null && bString == null)
                        return 0;
                    if(aString == null && bString != null)
                        return -1;
                    if(aString != null && bString == null)
                        return 1;
                    else
                        return aString.compareTo(bString);
                }
                return 0;
            }

            public volatile int compareTo(Object obj)
            {
                return compareTo((MapEntryAdapter)obj);
            }

            private Object entry;
            private MapEntry mapEntry;
            private final Descriptors.FieldDescriptor.JavaType fieldType;

            MapEntryAdapter(Object entry, Descriptors.FieldDescriptor fieldDescriptor)
            {
                if(entry instanceof MapEntry)
                    mapEntry = (MapEntry)entry;
                else
                    this.entry = entry;
                fieldType = extractFieldType(fieldDescriptor);
            }
        }


        public Printer escapingNonAscii(boolean escapeNonAscii)
        {
            return new Printer(escapeNonAscii, typeRegistry);
        }

        public Printer usingTypeRegistry(TypeRegistry typeRegistry)
        {
            if(this.typeRegistry != TypeRegistry.getEmptyTypeRegistry())
                throw new IllegalArgumentException("Only one typeRegistry is allowed.");
            else
                return new Printer(escapeNonAscii, typeRegistry);
        }

        public void print(MessageOrBuilder message, Appendable output)
            throws IOException
        {
            print(message, TextFormat.multiLineOutput(output));
        }

        public void print(UnknownFieldSet fields, Appendable output)
            throws IOException
        {
            printUnknownFields(fields, TextFormat.multiLineOutput(output));
        }

        private void print(MessageOrBuilder message, TextGenerator generator)
            throws IOException
        {
            if(message.getDescriptorForType().getFullName().equals("google.protobuf.Any") && printAny(message, generator))
            {
                return;
            } else
            {
                printMessage(message, generator);
                return;
            }
        }

        private boolean printAny(MessageOrBuilder message, TextGenerator generator)
            throws IOException
        {
            String typeUrl;
            Message.Builder contentBuilder;
            Descriptors.Descriptor messageType = message.getDescriptorForType();
            Descriptors.FieldDescriptor typeUrlField = messageType.findFieldByNumber(1);
            Descriptors.FieldDescriptor valueField = messageType.findFieldByNumber(2);
            if(typeUrlField == null || typeUrlField.getType() != Descriptors.FieldDescriptor.Type.STRING || valueField == null || valueField.getType() != Descriptors.FieldDescriptor.Type.BYTES)
                return false;
            typeUrl = (String)message.getField(typeUrlField);
            if(typeUrl.isEmpty())
                return false;
            Object value = message.getField(valueField);
            contentBuilder = null;
            Descriptors.Descriptor contentType;
            try
            {
                contentType = typeRegistry.getDescriptorForTypeUrl(typeUrl);
                if(contentType == null)
                    return false;
            }
            catch(InvalidProtocolBufferException e)
            {
                return false;
            }
            contentBuilder = DynamicMessage.getDefaultInstance(contentType).newBuilderForType();
            contentBuilder.mergeFrom((ByteString)value);
            generator.print("[");
            generator.print(typeUrl);
            generator.print("] {");
            generator.eol();
            generator.indent();
            print(contentBuilder, generator);
            generator.outdent();
            generator.print("}");
            generator.eol();
            return true;
        }

        public String printFieldToString(Descriptors.FieldDescriptor field, Object value)
        {
            try
            {
                StringBuilder text = new StringBuilder();
                printField(field, value, text);
                return text.toString();
            }
            catch(IOException e)
            {
                throw new IllegalStateException(e);
            }
        }

        public void printField(Descriptors.FieldDescriptor field, Object value, Appendable output)
            throws IOException
        {
            printField(field, value, TextFormat.multiLineOutput(output));
        }

        private void printField(Descriptors.FieldDescriptor field, Object value, TextGenerator generator)
            throws IOException
        {
            if(field.isMapField())
            {
                List adapters = new ArrayList();
                Object entry;
                for(Iterator iterator1 = ((List)value).iterator(); iterator1.hasNext(); adapters.add(new MapEntryAdapter(entry, field)))
                    entry = iterator1.next();

                Collections.sort(adapters);
                MapEntryAdapter adapter;
                for(Iterator iterator2 = adapters.iterator(); iterator2.hasNext(); printSingleField(field, adapter.getEntry(), generator))
                    adapter = (MapEntryAdapter)iterator2.next();

            } else
            if(field.isRepeated())
            {
                Object element;
                for(Iterator iterator = ((List)value).iterator(); iterator.hasNext(); printSingleField(field, element, generator))
                    element = iterator.next();

            } else
            {
                printSingleField(field, value, generator);
            }
        }

        public void printFieldValue(Descriptors.FieldDescriptor field, Object value, Appendable output)
            throws IOException
        {
            printFieldValue(field, value, TextFormat.multiLineOutput(output));
        }

        private void printFieldValue(Descriptors.FieldDescriptor field, Object value, TextGenerator generator)
            throws IOException
        {
            switch(_cls1..SwitchMap.com.google.protobuf.Descriptors.FieldDescriptor.Type[field.getType().ordinal()])
            {
            default:
                break;

            case 1: // '\001'
            case 2: // '\002'
            case 3: // '\003'
                generator.print(((Integer)value).toString());
                break;

            case 4: // '\004'
            case 5: // '\005'
            case 6: // '\006'
                generator.print(((Long)value).toString());
                break;

            case 7: // '\007'
                generator.print(((Boolean)value).toString());
                break;

            case 8: // '\b'
                generator.print(((Float)value).toString());
                break;

            case 9: // '\t'
                generator.print(((Double)value).toString());
                break;

            case 10: // '\n'
            case 11: // '\013'
                generator.print(TextFormat.unsignedToString(((Integer)value).intValue()));
                break;

            case 12: // '\f'
            case 13: // '\r'
                generator.print(TextFormat.unsignedToString(((Long)value).longValue()));
                break;

            case 14: // '\016'
                generator.print("\"");
                generator.print(escapeNonAscii ? ((CharSequence) (TextFormatEscaper.escapeText((String)value))) : ((CharSequence) (TextFormat.escapeDoubleQuotesAndBackslashes((String)value).replace("\n", "\\n"))));
                generator.print("\"");
                break;

            case 15: // '\017'
                generator.print("\"");
                if(value instanceof ByteString)
                    generator.print(TextFormat.escapeBytes((ByteString)value));
                else
                    generator.print(TextFormat.escapeBytes((byte[])(byte[])value));
                generator.print("\"");
                break;

            case 16: // '\020'
                generator.print(((Descriptors.EnumValueDescriptor)value).getName());
                break;

            case 17: // '\021'
            case 18: // '\022'
                print((MessageOrBuilder)value, generator);
                break;
            }
        }

        public String printToString(MessageOrBuilder message)
        {
            try
            {
                StringBuilder text = new StringBuilder();
                print(message, text);
                return text.toString();
            }
            catch(IOException e)
            {
                throw new IllegalStateException(e);
            }
        }

        public String printToString(UnknownFieldSet fields)
        {
            try
            {
                StringBuilder text = new StringBuilder();
                print(fields, text);
                return text.toString();
            }
            catch(IOException e)
            {
                throw new IllegalStateException(e);
            }
        }

        public String shortDebugString(MessageOrBuilder message)
        {
            try
            {
                StringBuilder text = new StringBuilder();
                print(message, TextFormat.singleLineOutput(text));
                return text.toString();
            }
            catch(IOException e)
            {
                throw new IllegalStateException(e);
            }
        }

        public String shortDebugString(Descriptors.FieldDescriptor field, Object value)
        {
            try
            {
                StringBuilder text = new StringBuilder();
                printField(field, value, TextFormat.singleLineOutput(text));
                return text.toString();
            }
            catch(IOException e)
            {
                throw new IllegalStateException(e);
            }
        }

        public String shortDebugString(UnknownFieldSet fields)
        {
            try
            {
                StringBuilder text = new StringBuilder();
                printUnknownFields(fields, TextFormat.singleLineOutput(text));
                return text.toString();
            }
            catch(IOException e)
            {
                throw new IllegalStateException(e);
            }
        }

        private static void printUnknownFieldValue(int tag, Object value, TextGenerator generator)
            throws IOException
        {
            switch(WireFormat.getTagWireType(tag))
            {
            case 0: // '\0'
                generator.print(TextFormat.unsignedToString(((Long)value).longValue()));
                break;

            case 5: // '\005'
                generator.print(String.format((Locale)null, "0x%08x", new Object[] {
                    (Integer)value
                }));
                break;

            case 1: // '\001'
                generator.print(String.format((Locale)null, "0x%016x", new Object[] {
                    (Long)value
                }));
                break;

            case 2: // '\002'
                try
                {
                    UnknownFieldSet message = UnknownFieldSet.parseFrom((ByteString)value);
                    generator.print("{");
                    generator.eol();
                    generator.indent();
                    printUnknownFields(message, generator);
                    generator.outdent();
                    generator.print("}");
                    break;
                }
                catch(InvalidProtocolBufferException e)
                {
                    generator.print("\"");
                }
                generator.print(TextFormat.escapeBytes((ByteString)value));
                generator.print("\"");
                break;

            case 3: // '\003'
                printUnknownFields((UnknownFieldSet)value, generator);
                break;

            case 4: // '\004'
            default:
                throw new IllegalArgumentException((new StringBuilder()).append("Bad tag: ").append(tag).toString());
            }
        }

        private void printMessage(MessageOrBuilder message, TextGenerator generator)
            throws IOException
        {
            java.util.Map.Entry field;
            for(Iterator iterator = message.getAllFields().entrySet().iterator(); iterator.hasNext(); printField((Descriptors.FieldDescriptor)field.getKey(), field.getValue(), generator))
                field = (java.util.Map.Entry)iterator.next();

            printUnknownFields(message.getUnknownFields(), generator);
        }

        private void printSingleField(Descriptors.FieldDescriptor field, Object value, TextGenerator generator)
            throws IOException
        {
            if(field.isExtension())
            {
                generator.print("[");
                if(field.getContainingType().getOptions().getMessageSetWireFormat() && field.getType() == Descriptors.FieldDescriptor.Type.MESSAGE && field.isOptional() && field.getExtensionScope() == field.getMessageType())
                    generator.print(field.getMessageType().getFullName());
                else
                    generator.print(field.getFullName());
                generator.print("]");
            } else
            if(field.getType() == Descriptors.FieldDescriptor.Type.GROUP)
                generator.print(field.getMessageType().getName());
            else
                generator.print(field.getName());
            if(field.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE)
            {
                generator.print(" {");
                generator.eol();
                generator.indent();
            } else
            {
                generator.print(": ");
            }
            printFieldValue(field, value, generator);
            if(field.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE)
            {
                generator.outdent();
                generator.print("}");
            }
            generator.eol();
        }

        private static void printUnknownFields(UnknownFieldSet unknownFields, TextGenerator generator)
            throws IOException
        {
            for(Iterator iterator = unknownFields.asMap().entrySet().iterator(); iterator.hasNext();)
            {
                java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
                int number = ((Integer)entry.getKey()).intValue();
                UnknownFieldSet.Field field = (UnknownFieldSet.Field)entry.getValue();
                printUnknownField(number, 0, field.getVarintList(), generator);
                printUnknownField(number, 5, field.getFixed32List(), generator);
                printUnknownField(number, 1, field.getFixed64List(), generator);
                printUnknownField(number, 2, field.getLengthDelimitedList(), generator);
                Iterator iterator1 = field.getGroupList().iterator();
                while(iterator1.hasNext()) 
                {
                    UnknownFieldSet value = (UnknownFieldSet)iterator1.next();
                    generator.print(((Integer)entry.getKey()).toString());
                    generator.print(" {");
                    generator.eol();
                    generator.indent();
                    printUnknownFields(value, generator);
                    generator.outdent();
                    generator.print("}");
                    generator.eol();
                }
            }

        }

        private static void printUnknownField(int number, int wireType, List values, TextGenerator generator)
            throws IOException
        {
            for(Iterator iterator = values.iterator(); iterator.hasNext(); generator.eol())
            {
                Object value = iterator.next();
                generator.print(String.valueOf(number));
                generator.print(": ");
                printUnknownFieldValue(wireType, value, generator);
            }

        }

        private static final Printer DEFAULT = new Printer(true, TypeRegistry.getEmptyTypeRegistry());
        private final boolean escapeNonAscii;
        private final TypeRegistry typeRegistry;




        private Printer(boolean escapeNonAscii, TypeRegistry typeRegistry)
        {
            this.escapeNonAscii = escapeNonAscii;
            this.typeRegistry = typeRegistry;
        }
    }


    private TextFormat()
    {
    }

    /**
     * @deprecated Method print is deprecated
     */

    public static void print(MessageOrBuilder message, Appendable output)
        throws IOException
    {
        printer().print(message, output);
    }

    /**
     * @deprecated Method print is deprecated
     */

    public static void print(UnknownFieldSet fields, Appendable output)
        throws IOException
    {
        printer().print(fields, output);
    }

    /**
     * @deprecated Method printUnicode is deprecated
     */

    public static void printUnicode(MessageOrBuilder message, Appendable output)
        throws IOException
    {
        printer().escapingNonAscii(false).print(message, output);
    }

    /**
     * @deprecated Method printUnicode is deprecated
     */

    public static void printUnicode(UnknownFieldSet fields, Appendable output)
        throws IOException
    {
        printer().escapingNonAscii(false).print(fields, output);
    }

    public static String shortDebugString(MessageOrBuilder message)
    {
        return printer().shortDebugString(message);
    }

    /**
     * @deprecated Method shortDebugString is deprecated
     */

    public static String shortDebugString(Descriptors.FieldDescriptor field, Object value)
    {
        return printer().shortDebugString(field, value);
    }

    /**
     * @deprecated Method shortDebugString is deprecated
     */

    public static String shortDebugString(UnknownFieldSet fields)
    {
        return printer().shortDebugString(fields);
    }

    /**
     * @deprecated Method printToString is deprecated
     */

    public static String printToString(MessageOrBuilder message)
    {
        return printer().printToString(message);
    }

    /**
     * @deprecated Method printToString is deprecated
     */

    public static String printToString(UnknownFieldSet fields)
    {
        return printer().printToString(fields);
    }

    /**
     * @deprecated Method printToUnicodeString is deprecated
     */

    public static String printToUnicodeString(MessageOrBuilder message)
    {
        return printer().escapingNonAscii(false).printToString(message);
    }

    /**
     * @deprecated Method printToUnicodeString is deprecated
     */

    public static String printToUnicodeString(UnknownFieldSet fields)
    {
        return printer().escapingNonAscii(false).printToString(fields);
    }

    /**
     * @deprecated Method printField is deprecated
     */

    public static void printField(Descriptors.FieldDescriptor field, Object value, Appendable output)
        throws IOException
    {
        printer().printField(field, value, output);
    }

    /**
     * @deprecated Method printFieldToString is deprecated
     */

    public static String printFieldToString(Descriptors.FieldDescriptor field, Object value)
    {
        return printer().printFieldToString(field, value);
    }

    /**
     * @deprecated Method printUnicodeFieldValue is deprecated
     */

    public static void printUnicodeFieldValue(Descriptors.FieldDescriptor field, Object value, Appendable output)
        throws IOException
    {
        printer().escapingNonAscii(false).printFieldValue(field, value, output);
    }

    /**
     * @deprecated Method printFieldValue is deprecated
     */

    public static void printFieldValue(Descriptors.FieldDescriptor field, Object value, Appendable output)
        throws IOException
    {
        printer().printFieldValue(field, value, output);
    }

    public static void printUnknownFieldValue(int tag, Object value, Appendable output)
        throws IOException
    {
        printUnknownFieldValue(tag, value, multiLineOutput(output));
    }

    private static void printUnknownFieldValue(int tag, Object value, TextGenerator generator)
        throws IOException
    {
        switch(WireFormat.getTagWireType(tag))
        {
        case 0: // '\0'
            generator.print(unsignedToString(((Long)value).longValue()));
            break;

        case 5: // '\005'
            generator.print(String.format((Locale)null, "0x%08x", new Object[] {
                (Integer)value
            }));
            break;

        case 1: // '\001'
            generator.print(String.format((Locale)null, "0x%016x", new Object[] {
                (Long)value
            }));
            break;

        case 2: // '\002'
            try
            {
                UnknownFieldSet message = UnknownFieldSet.parseFrom((ByteString)value);
                generator.print("{");
                generator.eol();
                generator.indent();
                Printer.printUnknownFields(message, generator);
                generator.outdent();
                generator.print("}");
                break;
            }
            catch(InvalidProtocolBufferException e)
            {
                generator.print("\"");
            }
            generator.print(escapeBytes((ByteString)value));
            generator.print("\"");
            break;

        case 3: // '\003'
            Printer.printUnknownFields((UnknownFieldSet)value, generator);
            break;

        case 4: // '\004'
        default:
            throw new IllegalArgumentException((new StringBuilder()).append("Bad tag: ").append(tag).toString());
        }
    }

    public static Printer printer()
    {
        return Printer.DEFAULT;
    }

    public static String unsignedToString(int value)
    {
        if(value >= 0)
            return Integer.toString(value);
        else
            return Long.toString((long)value & 0xffffffffL);
    }

    public static String unsignedToString(long value)
    {
        if(value >= 0L)
            return Long.toString(value);
        else
            return BigInteger.valueOf(value & 0x7fffffffffffffffL).setBit(63).toString();
    }

    private static TextGenerator multiLineOutput(Appendable output)
    {
        return new TextGenerator(output, false, null);
    }

    private static TextGenerator singleLineOutput(Appendable output)
    {
        return new TextGenerator(output, true, null);
    }

    public static Parser getParser()
    {
        return PARSER;
    }

    public static void merge(Readable input, Message.Builder builder)
        throws IOException
    {
        PARSER.merge(input, builder);
    }

    public static void merge(CharSequence input, Message.Builder builder)
        throws ParseException
    {
        PARSER.merge(input, builder);
    }

    public static Message parse(CharSequence input, Class protoClass)
        throws ParseException
    {
        Message.Builder builder = ((Message)Internal.getDefaultInstance(protoClass)).newBuilderForType();
        merge(input, builder);
        Message output = builder.build();
        return output;
    }

    public static void merge(Readable input, ExtensionRegistry extensionRegistry, Message.Builder builder)
        throws IOException
    {
        PARSER.merge(input, extensionRegistry, builder);
    }

    public static void merge(CharSequence input, ExtensionRegistry extensionRegistry, Message.Builder builder)
        throws ParseException
    {
        PARSER.merge(input, extensionRegistry, builder);
    }

    public static Message parse(CharSequence input, ExtensionRegistry extensionRegistry, Class protoClass)
        throws ParseException
    {
        Message.Builder builder = ((Message)Internal.getDefaultInstance(protoClass)).newBuilderForType();
        merge(input, extensionRegistry, builder);
        Message output = builder.build();
        return output;
    }

    public static String escapeBytes(ByteString input)
    {
        return TextFormatEscaper.escapeBytes(input);
    }

    public static String escapeBytes(byte input[])
    {
        return TextFormatEscaper.escapeBytes(input);
    }

    public static ByteString unescapeBytes(CharSequence charString)
        throws InvalidEscapeSequenceException
    {
        ByteString input = ByteString.copyFromUtf8(charString.toString());
        byte result[] = new byte[input.size()];
        int pos = 0;
        for(int i = 0; i < input.size(); i++)
        {
            byte c = input.byteAt(i);
            if(c == 92)
            {
                if(i + 1 < input.size())
                {
                    i++;
                    c = input.byteAt(i);
                    if(isOctal(c))
                    {
                        int code = digitValue(c);
                        if(i + 1 < input.size() && isOctal(input.byteAt(i + 1)))
                        {
                            i++;
                            code = code * 8 + digitValue(input.byteAt(i));
                        }
                        if(i + 1 < input.size() && isOctal(input.byteAt(i + 1)))
                        {
                            i++;
                            code = code * 8 + digitValue(input.byteAt(i));
                        }
                        result[pos++] = (byte)code;
                        continue;
                    }
                    switch(c)
                    {
                    case 97: // 'a'
                        result[pos++] = 7;
                        continue;

                    case 98: // 'b'
                        result[pos++] = 8;
                        continue;

                    case 102: // 'f'
                        result[pos++] = 12;
                        continue;

                    case 110: // 'n'
                        result[pos++] = 10;
                        continue;

                    case 114: // 'r'
                        result[pos++] = 13;
                        continue;

                    case 116: // 't'
                        result[pos++] = 9;
                        continue;

                    case 118: // 'v'
                        result[pos++] = 11;
                        continue;

                    case 92: // '\\'
                        result[pos++] = 92;
                        continue;

                    case 39: // '\''
                        result[pos++] = 39;
                        continue;

                    case 34: // '"'
                        result[pos++] = 34;
                        continue;

                    case 63: // '?'
                        result[pos++] = 63;
                        continue;

                    case 120: // 'x'
                        int code = 0;
                        if(i + 1 < input.size() && isHex(input.byteAt(i + 1)))
                        {
                            i++;
                            code = digitValue(input.byteAt(i));
                        } else
                        {
                            throw new InvalidEscapeSequenceException("Invalid escape sequence: '\\x' with no digits");
                        }
                        if(i + 1 < input.size() && isHex(input.byteAt(i + 1)))
                        {
                            i++;
                            code = code * 16 + digitValue(input.byteAt(i));
                        }
                        result[pos++] = (byte)code;
                        continue;

                    case 117: // 'u'
                        if(++i + 3 < input.size() && isHex(input.byteAt(i)) && isHex(input.byteAt(i + 1)) && isHex(input.byteAt(i + 2)) && isHex(input.byteAt(i + 3)))
                        {
                            char ch = (char)(digitValue(input.byteAt(i)) << 12 | digitValue(input.byteAt(i + 1)) << 8 | digitValue(input.byteAt(i + 2)) << 4 | digitValue(input.byteAt(i + 3)));
                            if(ch >= '\uD800' && ch <= '\uDFFF')
                                throw new InvalidEscapeSequenceException("Invalid escape sequence: '\\u' refers to a surrogate");
                            byte chUtf8[] = Character.toString(ch).getBytes(Internal.UTF_8);
                            System.arraycopy(chUtf8, 0, result, pos, chUtf8.length);
                            pos += chUtf8.length;
                            i += 3;
                        } else
                        {
                            throw new InvalidEscapeSequenceException("Invalid escape sequence: '\\u' with too few hex chars");
                        }
                        continue;

                    case 85: // 'U'
                        if(++i + 7 >= input.size())
                            throw new InvalidEscapeSequenceException("Invalid escape sequence: '\\U' with too few hex chars");
                        int codepoint = 0;
                        for(int offset = i; offset < i + 8; offset++)
                        {
                            byte b = input.byteAt(offset);
                            if(!isHex(b))
                                throw new InvalidEscapeSequenceException("Invalid escape sequence: '\\U' with too few hex chars");
                            codepoint = codepoint << 4 | digitValue(b);
                        }

                        if(!Character.isValidCodePoint(codepoint))
                            throw new InvalidEscapeSequenceException((new StringBuilder()).append("Invalid escape sequence: '\\U").append(input.substring(i, i + 8).toStringUtf8()).append("' is not a valid code point value").toString());
                        Character.UnicodeBlock unicodeBlock = Character.UnicodeBlock.of(codepoint);
                        if(unicodeBlock != null && (unicodeBlock.equals(Character.UnicodeBlock.LOW_SURROGATES) || unicodeBlock.equals(Character.UnicodeBlock.HIGH_SURROGATES) || unicodeBlock.equals(Character.UnicodeBlock.HIGH_PRIVATE_USE_SURROGATES)))
                            throw new InvalidEscapeSequenceException((new StringBuilder()).append("Invalid escape sequence: '\\U").append(input.substring(i, i + 8).toStringUtf8()).append("' refers to a surrogate code unit").toString());
                        int codepoints[] = new int[1];
                        codepoints[0] = codepoint;
                        byte chUtf8[] = (new String(codepoints, 0, 1)).getBytes(Internal.UTF_8);
                        System.arraycopy(chUtf8, 0, result, pos, chUtf8.length);
                        pos += chUtf8.length;
                        i += 7;
                        break;

                    default:
                        throw new InvalidEscapeSequenceException((new StringBuilder()).append("Invalid escape sequence: '\\").append((char)c).append('\'').toString());
                    }
                } else
                {
                    throw new InvalidEscapeSequenceException("Invalid escape sequence: '\\' at end of string.");
                }
            } else
            {
                result[pos++] = c;
            }
        }

        return result.length != pos ? ByteString.copyFrom(result, 0, pos) : ByteString.wrap(result);
    }

    static String escapeText(String input)
    {
        return escapeBytes(ByteString.copyFromUtf8(input));
    }

    public static String escapeDoubleQuotesAndBackslashes(String input)
    {
        return TextFormatEscaper.escapeDoubleQuotesAndBackslashes(input);
    }

    static String unescapeText(String input)
        throws InvalidEscapeSequenceException
    {
        return unescapeBytes(input).toStringUtf8();
    }

    private static boolean isOctal(byte c)
    {
        return 48 <= c && c <= 55;
    }

    private static boolean isHex(byte c)
    {
        return 48 <= c && c <= 57 || 97 <= c && c <= 102 || 65 <= c && c <= 70;
    }

    private static int digitValue(byte c)
    {
        if(48 <= c && c <= 57)
            return c - 48;
        if(97 <= c && c <= 122)
            return (c - 97) + 10;
        else
            return (c - 65) + 10;
    }

    static int parseInt32(String text)
        throws NumberFormatException
    {
        return (int)parseInteger(text, true, false);
    }

    static int parseUInt32(String text)
        throws NumberFormatException
    {
        return (int)parseInteger(text, false, false);
    }

    static long parseInt64(String text)
        throws NumberFormatException
    {
        return parseInteger(text, true, true);
    }

    static long parseUInt64(String text)
        throws NumberFormatException
    {
        return parseInteger(text, false, true);
    }

    private static long parseInteger(String text, boolean isSigned, boolean isLong)
        throws NumberFormatException
    {
        int pos = 0;
        boolean negative = false;
        if(text.startsWith("-", pos))
        {
            if(!isSigned)
                throw new NumberFormatException((new StringBuilder()).append("Number must be positive: ").append(text).toString());
            pos++;
            negative = true;
        }
        int radix = 10;
        if(text.startsWith("0x", pos))
        {
            pos += 2;
            radix = 16;
        } else
        if(text.startsWith("0", pos))
            radix = 8;
        String numberText = text.substring(pos);
        long result = 0L;
        if(numberText.length() < 16)
        {
            result = Long.parseLong(numberText, radix);
            if(negative)
                result = -result;
            if(!isLong)
                if(isSigned)
                {
                    if(result > 0x7fffffffL || result < 0xffffffff80000000L)
                        throw new NumberFormatException((new StringBuilder()).append("Number out of range for 32-bit signed integer: ").append(text).toString());
                } else
                if(result >= 0x100000000L || result < 0L)
                    throw new NumberFormatException((new StringBuilder()).append("Number out of range for 32-bit unsigned integer: ").append(text).toString());
        } else
        {
            BigInteger bigValue = new BigInteger(numberText, radix);
            if(negative)
                bigValue = bigValue.negate();
            if(!isLong)
            {
                if(isSigned)
                {
                    if(bigValue.bitLength() > 31)
                        throw new NumberFormatException((new StringBuilder()).append("Number out of range for 32-bit signed integer: ").append(text).toString());
                } else
                if(bigValue.bitLength() > 32)
                    throw new NumberFormatException((new StringBuilder()).append("Number out of range for 32-bit unsigned integer: ").append(text).toString());
            } else
            if(isSigned)
            {
                if(bigValue.bitLength() > 63)
                    throw new NumberFormatException((new StringBuilder()).append("Number out of range for 64-bit signed integer: ").append(text).toString());
            } else
            if(bigValue.bitLength() > 64)
                throw new NumberFormatException((new StringBuilder()).append("Number out of range for 64-bit unsigned integer: ").append(text).toString());
            result = bigValue.longValue();
        }
        return result;
    }

    private static final Logger logger = Logger.getLogger(com/google/protobuf/TextFormat.getName());
    private static final String DEBUG_STRING_SILENT_MARKER = "\t ";
    private static final Parser PARSER = Parser.newBuilder().build();




}
