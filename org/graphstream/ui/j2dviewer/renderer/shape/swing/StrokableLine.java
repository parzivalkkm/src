// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShapeParts.scala

package org.graphstream.ui.j2dviewer.renderer.shape.swing;

import org.graphstream.ui.graphicGraph.stylesheet.Style;
import org.graphstream.ui.j2dviewer.Camera;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer.shape.swing:
//            Strokable

public interface StrokableLine
    extends Strokable
{

    public abstract void configureStrokableForGroup(Style style, Camera camera);

    public abstract void configureStrokableLineForGroup(Style style, Camera camera);
}
