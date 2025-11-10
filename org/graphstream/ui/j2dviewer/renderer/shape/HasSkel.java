// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShapeParts.scala

package org.graphstream.ui.j2dviewer.renderer.shape;

import org.graphstream.ui.j2dviewer.renderer.ConnectorSkeleton;

public interface HasSkel
{

    public abstract ConnectorSkeleton skel();

    public abstract void skel_$eq(ConnectorSkeleton connectorskeleton);
}
