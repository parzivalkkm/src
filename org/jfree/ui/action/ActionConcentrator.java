// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ActionConcentrator.java

package org.jfree.ui.action;

import java.util.ArrayList;
import javax.swing.Action;

public class ActionConcentrator
{

    public ActionConcentrator()
    {
    }

    public void addAction(Action a)
    {
        if(a == null)
        {
            throw new NullPointerException();
        } else
        {
            actions.add(a);
            return;
        }
    }

    public void removeAction(Action a)
    {
        if(a == null)
        {
            throw new NullPointerException();
        } else
        {
            actions.remove(a);
            return;
        }
    }

    public void setEnabled(boolean b)
    {
        for(int i = 0; i < actions.size(); i++)
        {
            Action a = (Action)actions.get(i);
            a.setEnabled(b);
        }

    }

    public boolean isEnabled()
    {
        for(int i = 0; i < actions.size(); i++)
        {
            Action a = (Action)actions.get(i);
            if(a.isEnabled())
                return true;
        }

        return false;
    }

    private final ArrayList actions = new ArrayList();
}
