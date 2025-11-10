// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExtensionSchema.java

package com.google.protobuf;

import java.io.IOException;
import java.util.Map;

// Referenced classes of package com.google.protobuf:
//            FieldSet, MessageLite, Reader, ExtensionRegistryLite, 
//            UnknownFieldSchema, Writer, ByteString

abstract class ExtensionSchema
{

    ExtensionSchema()
    {
    }

    abstract boolean hasExtensions(MessageLite messagelite);

    abstract FieldSet getExtensions(Object obj);

    abstract void setExtensions(Object obj, FieldSet fieldset);

    abstract FieldSet getMutableExtensions(Object obj);

    abstract void makeImmutable(Object obj);

    abstract Object parseExtension(Object obj, Reader reader, Object obj1, ExtensionRegistryLite extensionregistrylite, FieldSet fieldset, Object obj2, UnknownFieldSchema unknownfieldschema)
        throws IOException;

    abstract int extensionNumber(java.util.Map.Entry entry);

    abstract void serializeExtension(Writer writer, java.util.Map.Entry entry)
        throws IOException;

    abstract Object findExtensionByNumber(ExtensionRegistryLite extensionregistrylite, MessageLite messagelite, int i);

    abstract void parseLengthPrefixedMessageSetItem(Reader reader, Object obj, ExtensionRegistryLite extensionregistrylite, FieldSet fieldset)
        throws IOException;

    abstract void parseMessageSetItem(ByteString bytestring, Object obj, ExtensionRegistryLite extensionregistrylite, FieldSet fieldset)
        throws IOException;
}
