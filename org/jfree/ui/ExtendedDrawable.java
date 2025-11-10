// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExtendedDrawable.java

package org.jfree.ui;

import java.awt.Dimension;

// Referenced classes of package org.jfree.ui:
//            Drawable

public interface ExtendedDrawable
    extends Drawable
{

    public abstract Dimension getPreferredSize();

    public abstract boolean isPreserveAspectRatio();
}
