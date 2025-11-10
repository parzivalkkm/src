// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Reader.java

package com.google.protobuf;

import java.io.IOException;
import java.util.List;
import java.util.Map;

// Referenced classes of package com.google.protobuf:
//            MapEntryLite, Schema, ExtensionRegistryLite, ByteString

interface Reader
{

    public abstract boolean shouldDiscardUnknownFields();

    public abstract int getFieldNumber()
        throws IOException;

    public abstract int getTag();

    public abstract boolean skipField()
        throws IOException;

    public abstract double readDouble()
        throws IOException;

    public abstract float readFloat()
        throws IOException;

    public abstract long readUInt64()
        throws IOException;

    public abstract long readInt64()
        throws IOException;

    public abstract int readInt32()
        throws IOException;

    public abstract long readFixed64()
        throws IOException;

    public abstract int readFixed32()
        throws IOException;

    public abstract boolean readBool()
        throws IOException;

    public abstract String readString()
        throws IOException;

    public abstract String readStringRequireUtf8()
        throws IOException;

    public abstract Object readMessageBySchemaWithCheck(Schema schema, ExtensionRegistryLite extensionregistrylite)
        throws IOException;

    public abstract Object readMessage(Class class1, ExtensionRegistryLite extensionregistrylite)
        throws IOException;

    /**
     * @deprecated Method readGroup is deprecated
     */

    public abstract Object readGroup(Class class1, ExtensionRegistryLite extensionregistrylite)
        throws IOException;

    /**
     * @deprecated Method readGroupBySchemaWithCheck is deprecated
     */

    public abstract Object readGroupBySchemaWithCheck(Schema schema, ExtensionRegistryLite extensionregistrylite)
        throws IOException;

    public abstract void mergeMessageField(Object obj, Schema schema, ExtensionRegistryLite extensionregistrylite)
        throws IOException;

    public abstract void mergeGroupField(Object obj, Schema schema, ExtensionRegistryLite extensionregistrylite)
        throws IOException;

    public abstract ByteString readBytes()
        throws IOException;

    public abstract int readUInt32()
        throws IOException;

    public abstract int readEnum()
        throws IOException;

    public abstract int readSFixed32()
        throws IOException;

    public abstract long readSFixed64()
        throws IOException;

    public abstract int readSInt32()
        throws IOException;

    public abstract long readSInt64()
        throws IOException;

    public abstract void readDoubleList(List list)
        throws IOException;

    public abstract void readFloatList(List list)
        throws IOException;

    public abstract void readUInt64List(List list)
        throws IOException;

    public abstract void readInt64List(List list)
        throws IOException;

    public abstract void readInt32List(List list)
        throws IOException;

    public abstract void readFixed64List(List list)
        throws IOException;

    public abstract void readFixed32List(List list)
        throws IOException;

    public abstract void readBoolList(List list)
        throws IOException;

    public abstract void readStringList(List list)
        throws IOException;

    public abstract void readStringListRequireUtf8(List list)
        throws IOException;

    public abstract void readMessageList(List list, Schema schema, ExtensionRegistryLite extensionregistrylite)
        throws IOException;

    public abstract void readMessageList(List list, Class class1, ExtensionRegistryLite extensionregistrylite)
        throws IOException;

    /**
     * @deprecated Method readGroupList is deprecated
     */

    public abstract void readGroupList(List list, Class class1, ExtensionRegistryLite extensionregistrylite)
        throws IOException;

    /**
     * @deprecated Method readGroupList is deprecated
     */

    public abstract void readGroupList(List list, Schema schema, ExtensionRegistryLite extensionregistrylite)
        throws IOException;

    public abstract void readBytesList(List list)
        throws IOException;

    public abstract void readUInt32List(List list)
        throws IOException;

    public abstract void readEnumList(List list)
        throws IOException;

    public abstract void readSFixed32List(List list)
        throws IOException;

    public abstract void readSFixed64List(List list)
        throws IOException;

    public abstract void readSInt32List(List list)
        throws IOException;

    public abstract void readSInt64List(List list)
        throws IOException;

    public abstract void readMap(Map map, MapEntryLite.Metadata metadata, ExtensionRegistryLite extensionregistrylite)
        throws IOException;

    public static final int READ_DONE = 0x7fffffff;
    public static final int TAG_UNKNOWN = 0;
}
