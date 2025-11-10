// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AXmlAttribute.java

package soot.jimple.infoflow.android.axml;


// Referenced classes of package soot.jimple.infoflow.android.axml:
//            AXmlElement, AXmlTypes

public class AXmlAttribute extends AXmlElement
{

    public AXmlAttribute(String name, Object value, String ns)
    {
        this(name, -1, value, ns, true);
    }

    public AXmlAttribute(String name, int resourceId, Object value, String ns)
    {
        this(name, resourceId, value, ns, true);
    }

    public AXmlAttribute(String name, int resourceId, Object value, String ns, boolean added)
    {
        this(name, resourceId, -1, value, ns, added);
    }

    public AXmlAttribute(String name, int resourceId, int type, Object value, String ns, boolean added)
    {
        super(ns, added);
        this.name = name;
        this.resourceId = resourceId;
        this.type = type;
        this.value = value;
    }

    public String getName()
    {
        return name;
    }

    public int getResourceId()
    {
        return resourceId;
    }

    public void setValue(Object value)
    {
        this.value = value;
    }

    public Object getValue()
    {
        return value;
    }

    public int getType()
    {
        if(value instanceof Integer)
            return 17;
        return !(value instanceof Boolean) ? 3 : 18;
    }

    public int getAttributeType()
    {
        return type;
    }

    public String toString()
    {
        return (new StringBuilder()).append(name).append("=\"").append(value).append("\"").toString();
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (name != null ? name.hashCode() : 0);
        result = 31 * result + resourceId;
        result = 31 * result + type;
        result = 31 * result + (value != null ? value.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null)
            return false;
        if(getClass() != obj.getClass())
            return false;
        AXmlAttribute other = (AXmlAttribute)obj;
        if(name == null)
        {
            if(other.name != null)
                return false;
        } else
        if(!name.equals(other.name))
            return false;
        if(resourceId != other.resourceId)
            return false;
        if(type != other.type)
            return false;
        if(value == null)
        {
            if(other.value != null)
                return false;
        } else
        if(!value.equals(other.value))
            return false;
        return true;
    }

    protected String name;
    protected int type;
    protected Object value;
    protected int resourceId;
}
