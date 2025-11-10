// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   KeyToGroupMap.java

package org.jfree.data;

import java.io.Serializable;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.*;
import org.jfree.util.ObjectUtilities;
import org.jfree.util.PublicCloneable;

public class KeyToGroupMap
    implements Cloneable, PublicCloneable, Serializable
{

    public KeyToGroupMap()
    {
        this("Default Group");
    }

    public KeyToGroupMap(Comparable defaultGroup)
    {
        if(defaultGroup == null)
        {
            throw new IllegalArgumentException("Null 'defaultGroup' argument.");
        } else
        {
            this.defaultGroup = defaultGroup;
            groups = new ArrayList();
            keyToGroupMap = new HashMap();
            return;
        }
    }

    public int getGroupCount()
    {
        return groups.size() + 1;
    }

    public List getGroups()
    {
        List result = new ArrayList();
        result.add(defaultGroup);
        Iterator iterator = groups.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Comparable group = (Comparable)iterator.next();
            if(!result.contains(group))
                result.add(group);
        } while(true);
        return result;
    }

    public int getGroupIndex(Comparable group)
    {
        int result = groups.indexOf(group);
        if(result < 0)
        {
            if(defaultGroup.equals(group))
                result = 0;
        } else
        {
            result++;
        }
        return result;
    }

    public Comparable getGroup(Comparable key)
    {
        if(key == null)
            throw new IllegalArgumentException("Null 'key' argument.");
        Comparable result = defaultGroup;
        Comparable group = (Comparable)keyToGroupMap.get(key);
        if(group != null)
            result = group;
        return result;
    }

    public void mapKeyToGroup(Comparable key, Comparable group)
    {
        if(key == null)
            throw new IllegalArgumentException("Null 'key' argument.");
        Comparable currentGroup = getGroup(key);
        if(!currentGroup.equals(defaultGroup) && !currentGroup.equals(group))
        {
            int count = getKeyCount(currentGroup);
            if(count == 1)
                groups.remove(currentGroup);
        }
        if(group == null)
        {
            keyToGroupMap.remove(key);
        } else
        {
            if(!groups.contains(group) && !defaultGroup.equals(group))
                groups.add(group);
            keyToGroupMap.put(key, group);
        }
    }

    public int getKeyCount(Comparable group)
    {
        if(group == null)
            throw new IllegalArgumentException("Null 'group' argument.");
        int result = 0;
        Iterator iterator = keyToGroupMap.values().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Comparable g = (Comparable)iterator.next();
            if(group.equals(g))
                result++;
        } while(true);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof KeyToGroupMap))
            return false;
        KeyToGroupMap that = (KeyToGroupMap)obj;
        if(!ObjectUtilities.equal(defaultGroup, that.defaultGroup))
            return false;
        return keyToGroupMap.equals(that.keyToGroupMap);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        KeyToGroupMap result = (KeyToGroupMap)super.clone();
        result.defaultGroup = (Comparable)clone(defaultGroup);
        result.groups = (List)clone(((Collection) (groups)));
        result.keyToGroupMap = (Map)clone(keyToGroupMap);
        return result;
    }

    private static Object clone(Object object)
    {
        if(object == null)
            return null;
        Class c = object.getClass();
        Object result = null;
        try
        {
            Method m = c.getMethod("clone", (Class[])null);
            if(Modifier.isPublic(m.getModifiers()))
                try
                {
                    result = m.invoke(object, (Object[])null);
                }
                catch(Exception e)
                {
                    e.printStackTrace();
                }
        }
        catch(NoSuchMethodException e)
        {
            result = object;
        }
        return result;
    }

    private static Collection clone(Collection list)
        throws CloneNotSupportedException
    {
        Collection result = null;
        if(list != null)
            try
            {
                List clone = (List)list.getClass().newInstance();
                for(Iterator iterator = list.iterator(); iterator.hasNext(); clone.add(clone(iterator.next())));
                result = clone;
            }
            catch(Exception e)
            {
                throw new CloneNotSupportedException("Exception.");
            }
        return result;
    }

    private static final long serialVersionUID = 0xe113f3c91f876ebeL;
    private Comparable defaultGroup;
    private List groups;
    private Map keyToGroupMap;
}
