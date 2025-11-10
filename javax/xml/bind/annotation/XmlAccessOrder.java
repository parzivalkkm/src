// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlAccessOrder.java

package javax.xml.bind.annotation;


public final class XmlAccessOrder extends Enum
{

    public static XmlAccessOrder[] values()
    {
        return (XmlAccessOrder[])$VALUES.clone();
    }

    public static XmlAccessOrder valueOf(String name)
    {
        return (XmlAccessOrder)Enum.valueOf(javax/xml/bind/annotation/XmlAccessOrder, name);
    }

    private XmlAccessOrder(String s, int i)
    {
        super(s, i);
    }

    public static final XmlAccessOrder UNDEFINED;
    public static final XmlAccessOrder ALPHABETICAL;
    private static final XmlAccessOrder $VALUES[];

    static 
    {
        UNDEFINED = new XmlAccessOrder("UNDEFINED", 0);
        ALPHABETICAL = new XmlAccessOrder("ALPHABETICAL", 1);
        $VALUES = (new XmlAccessOrder[] {
            UNDEFINED, ALPHABETICAL
        });
    }
}
