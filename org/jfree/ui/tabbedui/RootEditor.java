// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RootEditor.java

package org.jfree.ui.tabbedui;

import java.beans.PropertyChangeListener;
import javax.swing.JComponent;
import javax.swing.JMenu;

public interface RootEditor
{

    public abstract void setActive(boolean flag);

    public abstract boolean isActive();

    public abstract String getEditorName();

    public abstract JMenu[] getMenus();

    public abstract JComponent getToolbar();

    public abstract JComponent getMainPanel();

    public abstract boolean isEnabled();

    public abstract void addPropertyChangeListener(String s, PropertyChangeListener propertychangelistener);

    public abstract void removePropertyChangeListener(String s, PropertyChangeListener propertychangelistener);

    public abstract void addPropertyChangeListener(PropertyChangeListener propertychangelistener);

    public abstract void removePropertyChangeListener(PropertyChangeListener propertychangelistener);
}
