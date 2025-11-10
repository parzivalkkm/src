// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShapeParts.scala

package org.graphstream.ui.j2dviewer.renderer.shape;

import java.awt.Shape;
import org.graphstream.ui.graphicGraph.GraphicElement;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import org.graphstream.ui.j2dviewer.Backend;
import org.graphstream.ui.j2dviewer.Camera;
import org.graphstream.ui.j2dviewer.renderer.Skeleton;
import org.graphstream.ui.j2dviewer.renderer.shape.swing.IconAndText;
import org.graphstream.ui.j2dviewer.renderer.shape.swing.ShapeDecor;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer.shape:
//            HasSkel

public interface Decorable
    extends HasSkel
{

    public abstract String text();

    public abstract void text_$eq(String s);

    public abstract ShapeDecor theDecor();

    public abstract void theDecor_$eq(ShapeDecor shapedecor);

    public abstract void decorArea(Backend backend, Camera camera, IconAndText iconandtext, GraphicElement graphicelement, Shape shape);

    public abstract void decorConnector(Backend backend, Camera camera, IconAndText iconandtext, GraphicElement graphicelement, Shape shape);

    public abstract void configureDecorableForGroup(Style style, Camera camera);

    public abstract void configureDecorableForElement(Backend backend, Camera camera, GraphicElement graphicelement, Skeleton skeleton);
}
