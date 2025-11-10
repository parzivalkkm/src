// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationSection.java

package org.jf.dexlib2.writer;

import java.util.Collection;

// Referenced classes of package org.jf.dexlib2.writer:
//            OffsetSection

public interface AnnotationSection
    extends OffsetSection
{

    public abstract int getVisibility(Object obj);

    public abstract Object getType(Object obj);

    public abstract Collection getElements(Object obj);

    public abstract Object getElementName(Object obj);

    public abstract Object getElementValue(Object obj);
}
