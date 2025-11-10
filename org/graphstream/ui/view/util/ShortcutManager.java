// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShortcutManager.java

package org.graphstream.ui.view.util;

import java.awt.event.KeyListener;
import org.graphstream.ui.graphicGraph.GraphicGraph;
import org.graphstream.ui.view.View;

public interface ShortcutManager
    extends KeyListener
{

    public abstract void init(GraphicGraph graphicgraph, View view);

    public abstract void release();
}
