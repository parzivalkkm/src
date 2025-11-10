// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MapFieldSchema.java

package com.google.protobuf;

import java.util.Map;

// Referenced classes of package com.google.protobuf:
//            MapEntryLite

interface MapFieldSchema
{

    public abstract Map forMutableMapData(Object obj);

    public abstract Map forMapData(Object obj);

    public abstract boolean isImmutable(Object obj);

    public abstract Object toImmutable(Object obj);

    public abstract Object newMapField(Object obj);

    public abstract MapEntryLite.Metadata forMapMetadata(Object obj);

    public abstract Object mergeFrom(Object obj, Object obj1);

    public abstract int getSerializedSize(int i, Object obj, Object obj1);
}
