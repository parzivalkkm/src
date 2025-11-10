// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntegerObjectDescription.java

package org.jfree.xml.factory.objects;


// Referenced classes of package org.jfree.xml.factory.objects:
//            AbstractObjectDescription, ObjectFactoryException

public class IntegerObjectDescription extends AbstractObjectDescription
{

    public IntegerObjectDescription()
    {
        super(java.lang.Integer.class);
        setParameterDefinition("value", java.lang.String.class);
    }

    public Object createObject()
    {
        String o = (String)getParameter("value");
        return Integer.valueOf(o);
    }

    public void setParameterFromObject(Object o)
        throws ObjectFactoryException
    {
        if(!(o instanceof Integer))
        {
            throw new ObjectFactoryException("The given object is no java.lang.Integer.");
        } else
        {
            setParameter("value", String.valueOf(o));
            return;
        }
    }

    public boolean equals(Object o)
    {
        if(this == o)
            return true;
        if(!(o instanceof AbstractObjectDescription))
            return false;
        AbstractObjectDescription abstractObjectDescription = (AbstractObjectDescription)o;
        if(Integer.TYPE.equals(abstractObjectDescription.getObjectClass()))
            return true;
        return (java.lang.Integer.class).equals(abstractObjectDescription.getObjectClass());
    }

    public int hashCode()
    {
        return getObjectClass().hashCode();
    }
}
