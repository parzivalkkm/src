// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.xml.sax.helpers;

import java.util.Vector;
import org.xml.sax.AttributeList;

/**
 * @deprecated Class AttributeListImpl is deprecated
 */

public class AttributeListImpl
    implements AttributeList
{

    public AttributeListImpl()
    {
        names = new Vector();
        types = new Vector();
        values = new Vector();
    }

    public AttributeListImpl(AttributeList attributelist)
    {
        names = new Vector();
        types = new Vector();
        values = new Vector();
        setAttributeList(attributelist);
    }

    public void setAttributeList(AttributeList attributelist)
    {
        int i = attributelist.getLength();
        clear();
        for(int j = 0; j < i; j++)
            addAttribute(attributelist.getName(j), attributelist.getType(j), attributelist.getValue(j));

    }

    public void addAttribute(String s, String s1, String s2)
    {
        names.addElement(s);
        types.addElement(s1);
        values.addElement(s2);
    }

    public void removeAttribute(String s)
    {
        int i = names.indexOf(s);
        if(i >= 0)
        {
            names.removeElementAt(i);
            types.removeElementAt(i);
            values.removeElementAt(i);
        }
    }

    public void clear()
    {
        names.removeAllElements();
        types.removeAllElements();
        values.removeAllElements();
    }

    public int getLength()
    {
        return names.size();
    }

    public String getName(int i)
    {
        if(i < 0)
            return null;
        try
        {
            return (String)names.elementAt(i);
        }
        catch(ArrayIndexOutOfBoundsException arrayindexoutofboundsexception)
        {
            return null;
        }
    }

    public String getType(int i)
    {
        if(i < 0)
            return null;
        try
        {
            return (String)types.elementAt(i);
        }
        catch(ArrayIndexOutOfBoundsException arrayindexoutofboundsexception)
        {
            return null;
        }
    }

    public String getValue(int i)
    {
        if(i < 0)
            return null;
        try
        {
            return (String)values.elementAt(i);
        }
        catch(ArrayIndexOutOfBoundsException arrayindexoutofboundsexception)
        {
            return null;
        }
    }

    public String getType(String s)
    {
        return getType(names.indexOf(s));
    }

    public String getValue(String s)
    {
        return getValue(names.indexOf(s));
    }

    Vector names;
    Vector types;
    Vector values;
}
