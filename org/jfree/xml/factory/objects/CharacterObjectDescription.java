// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CharacterObjectDescription.java

package org.jfree.xml.factory.objects;


// Referenced classes of package org.jfree.xml.factory.objects:
//            AbstractObjectDescription, ObjectFactoryException

public class CharacterObjectDescription extends AbstractObjectDescription
{

    public CharacterObjectDescription()
    {
        super(java.lang.Character.class);
        setParameterDefinition("value", java.lang.String.class);
    }

    public Object createObject()
    {
        String o = (String)getParameter("value");
        if(o == null)
            return null;
        if(o.length() > 0)
            return new Character(o.charAt(0));
        else
            return null;
    }

    public void setParameterFromObject(Object o)
        throws ObjectFactoryException
    {
        if(!(o instanceof Character))
        {
            throw new ObjectFactoryException("The given object is no java.lang.Character.");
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
        if(Character.TYPE.equals(abstractObjectDescription.getObjectClass()))
            return true;
        return (java.lang.Character.class).equals(abstractObjectDescription.getObjectClass());
    }

    public int hashCode()
    {
        return getObjectClass().hashCode();
    }
}
