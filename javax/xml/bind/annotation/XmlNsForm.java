// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlNsForm.java

package javax.xml.bind.annotation;


public final class XmlNsForm extends Enum
{

    public static XmlNsForm[] values()
    {
        return (XmlNsForm[])$VALUES.clone();
    }

    public static XmlNsForm valueOf(String name)
    {
        return (XmlNsForm)Enum.valueOf(javax/xml/bind/annotation/XmlNsForm, name);
    }

    private XmlNsForm(String s, int i)
    {
        super(s, i);
    }

    public static final XmlNsForm UNQUALIFIED;
    public static final XmlNsForm QUALIFIED;
    public static final XmlNsForm UNSET;
    private static final XmlNsForm $VALUES[];

    static 
    {
        UNQUALIFIED = new XmlNsForm("UNQUALIFIED", 0);
        QUALIFIED = new XmlNsForm("QUALIFIED", 1);
        UNSET = new XmlNsForm("UNSET", 2);
        $VALUES = (new XmlNsForm[] {
            UNQUALIFIED, QUALIFIED, UNSET
        });
    }
}
