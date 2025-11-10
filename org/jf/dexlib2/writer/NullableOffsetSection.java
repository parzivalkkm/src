// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NullableOffsetSection.java

package org.jf.dexlib2.writer;


// Referenced classes of package org.jf.dexlib2.writer:
//            OffsetSection

public interface NullableOffsetSection
    extends OffsetSection
{

    public abstract int getNullableItemOffset(Object obj);
}
