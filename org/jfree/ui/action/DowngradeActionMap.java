// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DowngradeActionMap.java

package org.jfree.ui.action;

import java.util.ArrayList;
import java.util.HashMap;
import javax.swing.Action;

public class DowngradeActionMap
{

    public DowngradeActionMap()
    {
    }

    public void setParent(DowngradeActionMap map)
    {
        parent = map;
    }

    public DowngradeActionMap getParent()
    {
        return parent;
    }

    public void put(Object key, Action action)
    {
        if(action == null)
        {
            remove(key);
        } else
        {
            if(actionMap.containsKey(key))
                remove(key);
            actionMap.put(key, action);
            actionList.add(key);
        }
    }

    public Action get(Object key)
    {
        Action retval = (Action)actionMap.get(key);
        if(retval != null)
            return retval;
        if(parent != null)
            return parent.get(key);
        else
            return null;
    }

    public void remove(Object key)
    {
        actionMap.remove(key);
        actionList.remove(key);
    }

    public void clear()
    {
        actionMap.clear();
        actionList.clear();
    }

    public Object[] keys()
    {
        return actionList.toArray();
    }

    public int size()
    {
        return actionMap.size();
    }

    public Object[] allKeys()
    {
        if(parent == null)
        {
            return keys();
        } else
        {
            Object parentKeys[] = parent.allKeys();
            Object key[] = keys();
            Object retval[] = new Object[parentKeys.length + key.length];
            System.arraycopy(((Object) (key)), 0, ((Object) (retval)), 0, key.length);
            System.arraycopy(((Object) (retval)), 0, ((Object) (retval)), key.length, retval.length);
            return retval;
        }
    }

    private final HashMap actionMap = new HashMap();
    private final ArrayList actionList = new ArrayList();
    private DowngradeActionMap parent;
}
