// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EncodedArraySection.java

package org.jf.dexlib2.writer;

import java.util.List;

// Referenced classes of package org.jf.dexlib2.writer:
//            OffsetSection

public interface EncodedArraySection
    extends OffsetSection
{

    public abstract List getEncodedValueList(Object obj);
}
