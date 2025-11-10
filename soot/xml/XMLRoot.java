// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XMLRoot.java

package soot.xml;


// Referenced classes of package soot.xml:
//            XMLPrinter, XMLNode

public class XMLRoot
{

    XMLRoot()
    {
        name = "";
        value = "";
        child = null;
    }

    public String toString()
    {
        return (new StringBuilder()).append("<?xml version=\"1.0\" ?>\n<!DOCTYPE jil SYSTEM \"http://www.sable.mcgill.ca/~flynn/jil/jil10.dtd\">\n").append(child.toPostString()).toString();
    }

    public XMLNode addElement(String name)
    {
        return addElement(name, "", "", "");
    }

    public XMLNode addElement(String name, String value)
    {
        return addElement(name, value, "", "");
    }

    public XMLNode addElement(String name, String value, String attributes[])
    {
        return addElement(name, value, attributes, ((String []) (null)));
    }

    public XMLNode addElement(String name, String attributes[], String values[])
    {
        return addElement(name, "", attributes, values);
    }

    public XMLNode addElement(String name, String value, String attribute, String attributeValue)
    {
        return addElement(name, value, new String[] {
            attribute
        }, new String[] {
            attributeValue
        });
    }

    public XMLNode addElement(String name, String value, String attributes[], String values[])
    {
        XMLNode newnode = new XMLNode(name, value, attributes, values);
        newnode.root = this;
        if(child == null)
        {
            child = newnode;
            newnode.parent = null;
        } else
        {
            XMLNode current;
            for(current = child; current.next != null; current = current.next);
            current.next = newnode;
            newnode.prev = current;
        }
        return newnode;
    }

    public String name;
    public String value;
    public String attributes[] = {
        ""
    };
    public String values[] = {
        ""
    };
    protected XMLNode child;
}
