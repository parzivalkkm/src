// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShapeParts.scala

package org.graphstream.ui.j2dviewer.renderer.shape;

import org.graphstream.ui.geom.Point3;
import org.graphstream.ui.graphicGraph.GraphicSprite;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import org.graphstream.ui.graphicGraph.stylesheet.StyleConstants;
import org.graphstream.ui.j2dviewer.Camera;

public interface Orientable
{

    public abstract org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.SpriteOrientation orientation();

    public abstract void orientation_$eq(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.SpriteOrientation spriteorientation);

    public abstract Point3 target();

    public abstract void target_$eq(Point3 point3);

    public abstract void configureOrientableForGroup(Style style, Camera camera);

    public abstract void configureOrientableForElement(Camera camera, GraphicSprite graphicsprite);
}
