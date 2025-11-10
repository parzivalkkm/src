// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DiscardUnknownFieldsParser.java

package com.google.protobuf;


// Referenced classes of package com.google.protobuf:
//            Parser, AbstractParser, Message, InvalidProtocolBufferException, 
//            CodedInputStream, ExtensionRegistryLite

public final class DiscardUnknownFieldsParser
{

    public static final Parser wrap(Parser parser)
    {
        return new AbstractParser(parser) {

            public Message parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                throws InvalidProtocolBufferException
            {
                Message message;
                input.discardUnknownFields();
                message = (Message)parser.parsePartialFrom(input, extensionRegistry);
                input.unsetDiscardUnknownFields();
                return message;
                Exception exception;
                exception;
                input.unsetDiscardUnknownFields();
                throw exception;
            }

            public volatile Object parsePartialFrom(CodedInputStream codedinputstream, ExtensionRegistryLite extensionregistrylite)
                throws InvalidProtocolBufferException
            {
                return parsePartialFrom(codedinputstream, extensionregistrylite);
            }

            final Parser val$parser;

            
            {
                parser = parser1;
                super();
            }
        }
;
    }

    private DiscardUnknownFieldsParser()
    {
    }
}
