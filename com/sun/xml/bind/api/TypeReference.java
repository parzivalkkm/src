// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeReference.java

package com.sun.xml.bind.api;

import com.sun.xml.bind.v2.model.nav.Navigator;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.bind.api:
//            Messages, Utils

public final class TypeReference
{

    public transient TypeReference(QName tagName, Type type, Annotation annotations[])
    {
        if(tagName == null || type == null || annotations == null)
        {
            String nullArgs = "";
            if(tagName == null)
                nullArgs = "tagName";
            if(type == null)
                nullArgs = (new StringBuilder()).append(nullArgs).append(nullArgs.length() <= 0 ? "type" : ", type").toString();
            if(annotations == null)
                nullArgs = (new StringBuilder()).append(nullArgs).append(nullArgs.length() <= 0 ? "annotations" : ", annotations").toString();
            Messages.ARGUMENT_CANT_BE_NULL.format(new Object[] {
                nullArgs
            });
            throw new IllegalArgumentException(Messages.ARGUMENT_CANT_BE_NULL.format(new Object[] {
                nullArgs
            }));
        } else
        {
            this.tagName = new QName(tagName.getNamespaceURI().intern(), tagName.getLocalPart().intern(), tagName.getPrefix());
            this.type = type;
            this.annotations = annotations;
            return;
        }
    }

    public Annotation get(Class annotationType)
    {
        Annotation aannotation[] = annotations;
        int i = aannotation.length;
        for(int j = 0; j < i; j++)
        {
            Annotation a = aannotation[j];
            if(a.annotationType() == annotationType)
                return (Annotation)annotationType.cast(a);
        }

        return null;
    }

    public TypeReference toItemType()
    {
        Type base = (Type)Utils.REFLECTION_NAVIGATOR.getBaseClass(type, java/util/Collection);
        if(base == null)
            return this;
        else
            return new TypeReference(tagName, (Type)Utils.REFLECTION_NAVIGATOR.getTypeArgument(base, 0), new Annotation[0]);
    }

    public boolean equals(Object o)
    {
        if(this == o)
            return true;
        if(o == null || getClass() != o.getClass())
            return false;
        TypeReference that = (TypeReference)o;
        if(!Arrays.equals(annotations, that.annotations))
            return false;
        if(!tagName.equals(that.tagName))
            return false;
        return type.equals(that.type);
    }

    public int hashCode()
    {
        int result = tagName.hashCode();
        result = 31 * result + type.hashCode();
        result = 31 * result + Arrays.hashCode(annotations);
        return result;
    }

    public final QName tagName;
    public final Type type;
    public final Annotation annotations[];
}
