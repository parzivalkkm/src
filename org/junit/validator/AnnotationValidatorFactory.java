// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationValidatorFactory.java

package org.junit.validator;

import java.util.concurrent.ConcurrentHashMap;

// Referenced classes of package org.junit.validator:
//            AnnotationValidator, ValidateWith

public class AnnotationValidatorFactory
{

    public AnnotationValidatorFactory()
    {
    }

    public AnnotationValidator createAnnotationValidator(ValidateWith validateWithAnnotation)
    {
        AnnotationValidator validator = (AnnotationValidator)VALIDATORS_FOR_ANNOTATION_TYPES.get(validateWithAnnotation);
        if(validator != null)
            return validator;
        Class clazz = validateWithAnnotation.value();
        if(clazz == null)
            throw new IllegalArgumentException((new StringBuilder()).append("Can't create validator, value is null in annotation ").append(validateWithAnnotation.getClass().getName()).toString());
        try
        {
            AnnotationValidator annotationValidator = (AnnotationValidator)clazz.newInstance();
            VALIDATORS_FOR_ANNOTATION_TYPES.putIfAbsent(validateWithAnnotation, annotationValidator);
            return (AnnotationValidator)VALIDATORS_FOR_ANNOTATION_TYPES.get(validateWithAnnotation);
        }
        catch(Exception e)
        {
            throw new RuntimeException((new StringBuilder()).append("Exception received when creating AnnotationValidator class ").append(clazz.getName()).toString(), e);
        }
    }

    private static final ConcurrentHashMap VALIDATORS_FOR_ANNOTATION_TYPES = new ConcurrentHashMap();

}
