// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringSection.java

package org.jf.dexlib2.writer;

import org.jf.dexlib2.iface.reference.StringReference;

// Referenced classes of package org.jf.dexlib2.writer:
//            NullableIndexSection

public interface StringSection
    extends NullableIndexSection
{

    public abstract int getItemIndex(StringReference stringreference);

    public abstract boolean hasJumboIndexes();
}
