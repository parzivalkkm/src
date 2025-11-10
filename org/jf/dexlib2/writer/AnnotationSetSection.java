// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationSetSection.java

package org.jf.dexlib2.writer;

import java.util.Collection;

// Referenced classes of package org.jf.dexlib2.writer:
//            NullableOffsetSection

public interface AnnotationSetSection
    extends NullableOffsetSection
{

    public abstract Collection getAnnotations(Object obj);
}
