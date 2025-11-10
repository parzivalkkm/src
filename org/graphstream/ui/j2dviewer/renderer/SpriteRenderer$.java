// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SpriteRenderer.scala

package org.graphstream.ui.j2dviewer.renderer;

import org.graphstream.ui.graphicGraph.StyleGroup;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import org.graphstream.ui.graphicGraph.stylesheet.StyleConstants;
import org.graphstream.ui.j2dviewer.J2DGraphRenderer;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer:
//            JComponentRenderer, SpriteRenderer, StyleRenderer

public final class SpriteRenderer$
{

    public StyleRenderer apply(StyleGroup style, J2DGraphRenderer mainRenderer)
    {
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape1 = style.getShape();
        shape1;
        shape1;
        shape = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.JCOMPONENT;
        JVM INSTR ifnonnull 20;
           goto _L1 _L2
_L1:
        JVM INSTR pop ;
        if(shape == null) goto _L4; else goto _L3
_L2:
        shape;
        equals();
        JVM INSTR ifeq 39;
           goto _L4 _L3
_L4:
        new JComponentRenderer(style, mainRenderer);
          goto _L5
_L3:
        new SpriteRenderer(style);
_L5:
        return;
    }

    private SpriteRenderer$()
    {
    }

    public static final SpriteRenderer$ MODULE$ = this;

    static 
    {
        new SpriteRenderer$();
    }
}
