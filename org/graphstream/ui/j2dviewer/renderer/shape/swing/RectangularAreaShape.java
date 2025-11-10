// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseShapes.scala

package org.graphstream.ui.j2dviewer.renderer.shape.swing;

import java.awt.geom.RectangularShape;
import org.graphstream.ui.graphicGraph.GraphicElement;
import org.graphstream.ui.j2dviewer.Backend;
import org.graphstream.ui.j2dviewer.Camera;
import org.graphstream.ui.j2dviewer.renderer.Skeleton;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer.shape.swing:
//            AreaShape

public interface RectangularAreaShape
    extends AreaShape
{

    public abstract RectangularShape theShape();

    public abstract void make(Backend backend, Camera camera);

    public abstract void makeShadow(Backend backend, Camera camera);

    public abstract void renderShadow(Backend backend, Camera camera, GraphicElement graphicelement, Skeleton skeleton);

    public abstract void render(Backend backend, Camera camera, GraphicElement graphicelement, Skeleton skeleton);
}
