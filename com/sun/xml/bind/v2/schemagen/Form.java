// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Form.java

package com.sun.xml.bind.v2.schemagen;

import com.sun.xml.bind.v2.schemagen.xmlschema.LocalAttribute;
import com.sun.xml.bind.v2.schemagen.xmlschema.LocalElement;
import com.sun.xml.bind.v2.schemagen.xmlschema.Schema;
import com.sun.xml.txw2.TypedXmlWriter;
import javax.xml.bind.annotation.XmlNsForm;
import javax.xml.namespace.QName;

abstract class Form extends Enum
{

    public static Form[] values()
    {
        return (Form[])$VALUES.clone();
    }

    public static Form valueOf(String name)
    {
        return (Form)Enum.valueOf(com/sun/xml/bind/v2/schemagen/Form, name);
    }

    private Form(String s, int i, XmlNsForm xnf, boolean effectivelyQualified)
    {
        super(s, i);
        this.xnf = xnf;
        isEffectivelyQualified = effectivelyQualified;
    }

    abstract void declare(String s, Schema schema);

    public void writeForm(LocalElement e, QName tagName)
    {
        _writeForm(e, tagName);
    }

    public void writeForm(LocalAttribute a, QName tagName)
    {
        _writeForm(a, tagName);
    }

    private void _writeForm(TypedXmlWriter e, QName tagName)
    {
        boolean qualified = tagName.getNamespaceURI().length() > 0;
        if(qualified && this != QUALIFIED)
            e._attribute("form", "qualified");
        else
        if(!qualified && this == QUALIFIED)
            e._attribute("form", "unqualified");
    }

    public static Form get(XmlNsForm xnf)
    {
        Form aform[] = values();
        int i = aform.length;
        for(int j = 0; j < i; j++)
        {
            Form v = aform[j];
            if(v.xnf == xnf)
                return v;
        }

        throw new IllegalArgumentException();
    }


    public static final Form QUALIFIED;
    public static final Form UNQUALIFIED;
    public static final Form UNSET;
    private final XmlNsForm xnf;
    public final boolean isEffectivelyQualified;
    private static final Form $VALUES[];

    static 
    {
        QUALIFIED = new Form("QUALIFIED", 0, XmlNsForm.QUALIFIED, true) {

            void declare(String attName, Schema schema)
            {
                schema._attribute(attName, "qualified");
            }

        }
;
        UNQUALIFIED = new Form("UNQUALIFIED", 1, XmlNsForm.UNQUALIFIED, false) {

            void declare(String attName, Schema schema)
            {
                schema._attribute(attName, "unqualified");
            }

        }
;
        UNSET = new Form("UNSET", 2, XmlNsForm.UNSET, false) {

            void declare(String s, Schema schema1)
            {
            }

        }
;
        $VALUES = (new Form[] {
            QUALIFIED, UNQUALIFIED, UNSET
        });
    }
}
