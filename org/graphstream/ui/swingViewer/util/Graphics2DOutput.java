// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Graphics2DOutput.java

package org.graphstream.ui.swingViewer.util;

import java.awt.Graphics2D;
import java.io.IOException;

public interface Graphics2DOutput
{

    public abstract Graphics2D getGraphics();

    public abstract void outputTo(String s)
        throws IOException;
}
