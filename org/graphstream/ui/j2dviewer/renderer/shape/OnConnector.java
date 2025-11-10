// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShapeParts.scala

package org.graphstream.ui.j2dviewer.renderer.shape;


// Referenced classes of package org.graphstream.ui.j2dviewer.renderer.shape:
//            Connector

public interface OnConnector
{

    public abstract Connector theConnector();

    public abstract void theConnector_$eq(Connector connector);

    public abstract void theConnectorYoureAttachedTo(Connector connector);
}
