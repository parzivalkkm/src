// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlAccessType.java

package javax.xml.bind.annotation;


public final class XmlAccessType extends Enum
{

    public static XmlAccessType[] values()
    {
        return (XmlAccessType[])$VALUES.clone();
    }

    public static XmlAccessType valueOf(String name)
    {
        return (XmlAccessType)Enum.valueOf(javax/xml/bind/annotation/XmlAccessType, name);
    }

    private XmlAccessType(String s, int i)
    {
        super(s, i);
    }

    public static final XmlAccessType PROPERTY;
    public static final XmlAccessType FIELD;
    public static final XmlAccessType PUBLIC_MEMBER;
    public static final XmlAccessType NONE;
    private static final XmlAccessType $VALUES[];

    static 
    {
        PROPERTY = new XmlAccessType("PROPERTY", 0);
        FIELD = new XmlAccessType("FIELD", 1);
        PUBLIC_MEMBER = new XmlAccessType("PUBLIC_MEMBER", 2);
        NONE = new XmlAccessType("NONE", 3);
        $VALUES = (new XmlAccessType[] {
            PROPERTY, FIELD, PUBLIC_MEMBER, NONE
        });
    }
}
