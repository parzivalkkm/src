// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CharacterAttributeHandler.java

package org.jfree.xml.attributehandlers;


// Referenced classes of package org.jfree.xml.attributehandlers:
//            AttributeHandler

public class CharacterAttributeHandler
    implements AttributeHandler
{

    public CharacterAttributeHandler()
    {
    }

    public String toAttributeValue(Object o)
    {
        Character in = (Character)o;
        return in.toString();
    }

    public Object toPropertyValue(String s)
    {
        if(s.length() == 0)
            throw new RuntimeException("Ugly, no char set!");
        else
            return new Character(s.charAt(0));
    }
}
