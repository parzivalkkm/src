// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ViewPanel.java

package org.graphstream.ui.swingViewer;

import javax.swing.JPanel;
import org.graphstream.ui.view.View;

public abstract class ViewPanel extends JPanel
    implements View
{

    public ViewPanel(String identifier)
    {
        if(null == identifier || identifier.isEmpty())
        {
            throw new IllegalArgumentException("View id cannot be null/empty.");
        } else
        {
            id = identifier;
            return;
        }
    }

    public String getId()
    {
        return id;
    }

    public abstract void openInAFrame(boolean flag);

    public abstract void resizeFrame(int i, int j);

    private static final long serialVersionUID = 0x3cad513c0b6ffb9dL;
    private final String id;
}
