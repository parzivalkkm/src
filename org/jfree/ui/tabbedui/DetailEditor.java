// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DetailEditor.java

package org.jfree.ui.tabbedui;

import javax.swing.JComponent;

public abstract class DetailEditor extends JComponent
{

    public DetailEditor()
    {
    }

    public void update()
    {
        if(object == null)
        {
            throw new IllegalStateException();
        } else
        {
            updateObject(object);
            setConfirmed(false);
            return;
        }
    }

    public Object getObject()
    {
        return object;
    }

    public void setObject(Object object)
    {
        if(object == null)
        {
            throw new NullPointerException();
        } else
        {
            this.object = object;
            setConfirmed(false);
            fillObject();
            return;
        }
    }

    protected static int parseInt(String text, int def)
    {
        return Integer.parseInt(text);
        NumberFormatException fe;
        fe;
        return def;
    }

    public abstract void clear();

    protected abstract void fillObject();

    protected abstract void updateObject(Object obj);

    public boolean isConfirmed()
    {
        return confirmed;
    }

    protected void setConfirmed(boolean confirmed)
    {
        boolean oldConfirmed = this.confirmed;
        this.confirmed = confirmed;
        firePropertyChange("confirmed", oldConfirmed, confirmed);
    }

    private Object object;
    private boolean confirmed;
}
