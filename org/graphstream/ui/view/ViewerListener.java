// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ViewerListener.java

package org.graphstream.ui.view;


public interface ViewerListener
{

    public abstract void viewClosed(String s);

    public abstract void buttonPushed(String s);

    public abstract void buttonReleased(String s);
}
