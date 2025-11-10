// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Util.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.xml.bind.v2.model.annotation.*;
import com.sun.xml.bind.v2.runtime.IllegalAnnotationException;
import javax.activation.MimeType;
import javax.activation.MimeTypeParseException;
import javax.xml.bind.annotation.*;
import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.bind.v2.model.impl:
//            Messages, ModelBuilder

final class Util
{

    Util()
    {
    }

    static QName calcSchemaType(AnnotationReader reader, AnnotationSource primarySource, Object enclosingClass, Object individualType, Locatable src)
    {
        XmlSchemaType xst = (XmlSchemaType)primarySource.readAnnotation(javax/xml/bind/annotation/XmlSchemaType);
        if(xst != null)
            return new QName(xst.namespace(), xst.name());
        XmlSchemaTypes xsts = (XmlSchemaTypes)reader.getPackageAnnotation(javax/xml/bind/annotation/XmlSchemaTypes, enclosingClass, src);
        XmlSchemaType values[] = null;
        if(xsts != null)
        {
            values = xsts.value();
        } else
        {
            xst = (XmlSchemaType)reader.getPackageAnnotation(javax/xml/bind/annotation/XmlSchemaType, enclosingClass, src);
            if(xst != null)
            {
                values = new XmlSchemaType[1];
                values[0] = xst;
            }
        }
        if(values != null)
        {
            XmlSchemaType axmlschematype[] = values;
            int i = axmlschematype.length;
            for(int j = 0; j < i; j++)
            {
                XmlSchemaType item = axmlschematype[j];
                if(reader.getClassValue(item, "type").equals(individualType))
                    return new QName(item.namespace(), item.name());
            }

        }
        return null;
    }

    static MimeType calcExpectedMediaType(AnnotationSource primarySource, ModelBuilder builder)
    {
        XmlMimeType xmt = (XmlMimeType)primarySource.readAnnotation(javax/xml/bind/annotation/XmlMimeType);
        if(xmt == null)
            return null;
        try
        {
            return new MimeType(xmt.value());
        }
        catch(MimeTypeParseException e)
        {
            builder.reportError(new IllegalAnnotationException(Messages.ILLEGAL_MIME_TYPE.format(new Object[] {
                xmt.value(), e.getMessage()
            }), xmt));
        }
        return null;
    }
}
