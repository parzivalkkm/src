// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseMethodParameter.java

package org.jf.dexlib2.base;

import java.util.*;
import org.jf.dexlib2.ValueType;
import org.jf.dexlib2.base.reference.BaseTypeReference;
import org.jf.dexlib2.iface.*;
import org.jf.dexlib2.iface.value.*;

public abstract class BaseMethodParameter extends BaseTypeReference
    implements MethodParameter
{

    public BaseMethodParameter()
    {
    }

    public String getSignature()
    {
        Annotation signatureAnnotation = null;
        ArrayEncodedValue signatureValues = getAnnotations().iterator();
        do
        {
            if(!signatureValues.hasNext())
                break;
            Annotation annotation = (Annotation)signatureValues.next();
            if(!annotation.getType().equals("Ldalvik/annotation/Signature;"))
                continue;
            signatureAnnotation = annotation;
            break;
        } while(true);
        if(signatureAnnotation == null)
            return null;
        signatureValues = null;
        StringBuilder sb = signatureAnnotation.getElements().iterator();
        do
        {
            if(!sb.hasNext())
                break;
            AnnotationElement annotationElement = (AnnotationElement)sb.next();
            if(!annotationElement.getName().equals("value"))
                continue;
            EncodedValue encodedValue = annotationElement.getValue();
            if(encodedValue.getValueType() != 28)
                return null;
            signatureValues = (ArrayEncodedValue)encodedValue;
            break;
        } while(true);
        if(signatureValues == null)
            return null;
        sb = new StringBuilder();
        EncodedValue signatureValue;
        for(Iterator iterator = signatureValues.getValue().iterator(); iterator.hasNext(); sb.append(((StringEncodedValue)signatureValue).getValue()))
        {
            signatureValue = (EncodedValue)iterator.next();
            if(signatureValue.getValueType() != 23)
                return null;
        }

        return sb.toString();
    }
}
