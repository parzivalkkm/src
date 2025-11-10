// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EdgeRenderer.scala

package org.graphstream.ui.j2dviewer.renderer;

import org.graphstream.ui.graphicGraph.StyleGroup;
import org.graphstream.ui.j2dviewer.J2DGraphRenderer;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer:
//            EdgeRenderer, StyleRenderer

public final class EdgeRenderer$
{

    public StyleRenderer apply(StyleGroup style, J2DGraphRenderer mainRenderer)
    {
        return new EdgeRenderer(style);
    }

    private EdgeRenderer$()
    {
    }

    public static final EdgeRenderer$ MODULE$ = this;

    static 
    {
        new EdgeRenderer$();
    }
}
