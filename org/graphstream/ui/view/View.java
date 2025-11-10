// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   View.java

package org.graphstream.ui.view;

import java.awt.event.*;
import java.util.Collection;
import org.graphstream.ui.graphicGraph.GraphicElement;
import org.graphstream.ui.graphicGraph.GraphicGraph;
import org.graphstream.ui.view.util.MouseManager;
import org.graphstream.ui.view.util.ShortcutManager;

// Referenced classes of package org.graphstream.ui.view:
//            Camera

public interface View
{

    public abstract String getId();

    public abstract Camera getCamera();

    public abstract GraphicElement findNodeOrSpriteAt(double d, double d1);

    public abstract Collection allNodesOrSpritesIn(double d, double d1, double d2, double d3);

    public abstract void display(GraphicGraph graphicgraph, boolean flag);

    public abstract void close(GraphicGraph graphicgraph);

    public abstract void beginSelectionAt(double d, double d1);

    public abstract void selectionGrowsAt(double d, double d1);

    public abstract void endSelectionAt(double d, double d1);

    public abstract void freezeElement(GraphicElement graphicelement, boolean flag);

    public abstract void moveElementAtPx(GraphicElement graphicelement, double d, double d1);

    public abstract void setMouseManager(MouseManager mousemanager);

    public abstract void setShortcutManager(ShortcutManager shortcutmanager);

    public abstract void requestFocus();

    public abstract void addKeyListener(KeyListener keylistener);

    public abstract void removeKeyListener(KeyListener keylistener);

    public abstract void addMouseListener(MouseListener mouselistener);

    public abstract void removeMouseListener(MouseListener mouselistener);

    public abstract void addMouseMotionListener(MouseMotionListener mousemotionlistener);

    public abstract void removeMouseMotionListener(MouseMotionListener mousemotionlistener);
}
