// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Skeletons.scala

package org.graphstream.ui.j2dviewer.renderer;

import org.graphstream.ui.j2dviewer.renderer.shape.swing.IconAndText;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer:
//            Skeleton$

public class Skeleton
{

    public static String attributeName()
    {
        return Skeleton$.MODULE$.attributeName();
    }

    public IconAndText iconAndText()
    {
        return iconAndText;
    }

    public void iconAndText_$eq(IconAndText x$1)
    {
        iconAndText = x$1;
    }

    public Skeleton()
    {
        Object _tmp = null;
        iconAndText = null;
    }

    private IconAndText iconAndText;
}
