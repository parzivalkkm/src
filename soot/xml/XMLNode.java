// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XMLNode.java

package soot.xml;


// Referenced classes of package soot.xml:
//            XMLRoot

public class XMLNode extends XMLRoot
{

    public XMLNode(String in_name, String in_value, String in_attributes[], String in_values[])
    {
        next = null;
        prev = null;
        parent = null;
        child = null;
        root = null;
        name = in_name;
        value = in_value;
        attributes = in_attributes;
        values = in_values;
    }

    public XMLNode(XMLNode node)
    {
        next = null;
        prev = null;
        parent = null;
        child = null;
        root = null;
        if(node != null)
        {
            name = node.name;
            value = node.value;
            attributes = node.attributes;
            values = node.values;
            if(node.child != null)
                child = (XMLNode)node.child.clone();
            if(node.next != null)
                next = (XMLNode)node.next.clone();
        }
    }

    public Object clone()
    {
        return new XMLNode(this);
    }

    public String toPostString()
    {
        return toPostString("");
    }

    public String toPostString(String indent)
    {
        if(next != null)
            return (new StringBuilder()).append(toString(indent)).append(next.toPostString(indent)).toString();
        else
            return toString(indent);
    }

    public int getNumberOfChildren()
    {
        int count = 0;
        for(XMLNode current = child; current != null; current = current.next)
            count++;

        return count;
    }

    public XMLNode addAttribute(String attribute, String value)
    {
        String oldAttrs[] = attributes;
        int oldAttrsLen = oldAttrs.length;
        String newAttrs[] = new String[oldAttrsLen + 1];
        System.arraycopy(oldAttrs, 0, newAttrs, 0, oldAttrsLen);
        newAttrs[oldAttrsLen] = attribute.trim();
        attributes = newAttrs;
        String oldValues[] = values;
        int oldValuesLen = oldValues.length;
        String newValues[] = new String[oldValuesLen + 1];
        System.arraycopy(oldValues, 0, newValues, 0, oldValuesLen);
        newValues[oldValuesLen] = value.trim();
        values = newValues;
        return this;
    }

    public String toString()
    {
        return toString("");
    }

    public String toString(String indent)
    {
        String xmlName = eliminateSpaces(name);
        StringBuilder beginTag = new StringBuilder(4096);
        beginTag.append(indent);
        beginTag.append('<').append(xmlName);
        if(attributes != null)
        {
            for(int i = 0; i < attributes.length; i++)
            {
                if(attributes[i].length() <= 0)
                    continue;
                String attributeName = eliminateSpaces(attributes[i].trim());
                beginTag.append(' ').append(attributeName).append("=\"");
                if(values == null)
                    continue;
                if(i < values.length)
                    beginTag.append(values[i].trim()).append('"');
                else
                    beginTag.append(attributeName.trim()).append('"');
            }

        }
        String endTag;
        if(child == null && value.isEmpty())
        {
            beginTag.append(" />\n");
            endTag = null;
        } else
        {
            beginTag.append('>');
            endTag = (new StringBuilder()).append("</").append(xmlName).append(">\n").toString();
        }
        if(!value.isEmpty())
            beginTag.append(value);
        if(child != null)
        {
            beginTag.append('\n');
            beginTag.append(child.toPostString((new StringBuilder()).append(indent).append("  ").toString()));
            beginTag.append(indent);
        }
        if(endTag != null)
            beginTag.append(endTag);
        return beginTag.toString();
    }

    public XMLNode insertElement(String name)
    {
        return insertElement(name, "", "", "");
    }

    public XMLNode insertElement(String name, String value)
    {
        return insertElement(name, value, "", "");
    }

    public XMLNode insertElement(String name, String value, String attributes[])
    {
        return insertElement(name, value, attributes, ((String []) (null)));
    }

    public XMLNode insertElement(String name, String attributes[], String values[])
    {
        return insertElement(name, "", attributes, values);
    }

    public XMLNode insertElement(String name, String value, String attribute, String attributeValue)
    {
        return insertElement(name, value, new String[] {
            attribute
        }, new String[] {
            attributeValue
        });
    }

    public XMLNode insertElement(String name, String value, String attributes[], String values[])
    {
        XMLNode newnode = new XMLNode(name, value, attributes, values);
        if(parent != null)
        {
            if(parent.child.equals(this))
                parent.child = newnode;
        } else
        if(prev == null)
            root.child = newnode;
        newnode.child = null;
        newnode.parent = parent;
        newnode.prev = prev;
        if(newnode.prev != null)
            newnode.prev.next = newnode;
        prev = newnode;
        newnode.next = this;
        return newnode;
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
        return addElement(newnode);
    }

    public XMLNode addElement(XMLNode node)
    {
        XMLNode current;
        for(current = this; current.next != null; current = current.next);
        current.next = node;
        node.prev = current;
        return node;
    }

    public XMLNode addChildren(XMLNode children)
    {
        for(XMLNode current = children; current != null; current = current.next)
            current.parent = this;

        if(child == null)
        {
            child = children;
        } else
        {
            XMLNode current;
            for(current = child; current.next != null; current = current.next);
            current.next = children;
        }
        return this;
    }

    public XMLNode addChild(String name)
    {
        return addChild(name, "", "", "");
    }

    public XMLNode addChild(String name, String value)
    {
        return addChild(name, value, "", "");
    }

    public XMLNode addChild(String name, String value, String attributes[])
    {
        return addChild(name, value, attributes, ((String []) (null)));
    }

    public XMLNode addChild(String name, String attributes[], String values[])
    {
        return addChild(name, "", attributes, values);
    }

    public XMLNode addChild(String name, String value, String attribute, String attributeValue)
    {
        return addChild(name, value, new String[] {
            attribute
        }, new String[] {
            attributeValue
        });
    }

    public XMLNode addChild(String name, String value, String attributes[], String values[])
    {
        XMLNode newnode = new XMLNode(name, value, attributes, values);
        return addChild(newnode);
    }

    public XMLNode addChild(XMLNode node)
    {
        if(child == null)
        {
            child = node;
            node.parent = this;
        } else
        {
            XMLNode current;
            for(current = child; current.next != null; current = current.next);
            current.next = node;
            node.prev = current;
            node.parent = this;
        }
        return node;
    }

    private String eliminateSpaces(String str)
    {
        return str.trim().replace(' ', '_');
    }

    public static final int TAG_STRING_BUFFER = 4096;
    public XMLNode next;
    public XMLNode prev;
    public XMLNode parent;
    public XMLNode child;
    public XMLRoot root;
}
