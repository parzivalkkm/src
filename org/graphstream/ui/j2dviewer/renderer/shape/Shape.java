// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Shape.scala

package org.graphstream.ui.j2dviewer.renderer.shape;

import org.graphstream.ui.graphicGraph.GraphicElement;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import org.graphstream.ui.j2dviewer.Backend;
import org.graphstream.ui.j2dviewer.Camera;
import org.graphstream.ui.j2dviewer.renderer.Skeleton;

public interface Shape
{

    public abstract void configureForGroup(Backend backend, Style style, Camera camera);

    public abstract void configureForElement(Backend backend, GraphicElement graphicelement, Skeleton skeleton, Camera camera);

    public abstract void make(Backend backend, Camera camera);

    public abstract void makeShadow(Backend backend, Camera camera);

    public abstract void render(Backend backend, Camera camera, GraphicElement graphicelement, Skeleton skeleton);

    public abstract void renderShadow(Backend backend, Camera camera, GraphicElement graphicelement, Skeleton skeleton);
}
