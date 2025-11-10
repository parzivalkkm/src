// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CategoryValidator.java

package org.junit.experimental.categories;

import java.lang.annotation.Annotation;
import java.util.*;
import org.junit.*;
import org.junit.runners.model.FrameworkMethod;
import org.junit.validator.AnnotationValidator;

public final class CategoryValidator extends AnnotationValidator
{

    public CategoryValidator()
    {
    }

    public List validateAnnotatedMethod(FrameworkMethod method)
    {
        List errors = new ArrayList();
        Annotation annotations[] = method.getAnnotations();
        Annotation arr$[] = annotations;
        int len$ = arr$.length;
label0:
        for(int i$ = 0; i$ < len$; i$++)
        {
            Annotation annotation = arr$[i$];
            Iterator i$ = INCOMPATIBLE_ANNOTATIONS.iterator();
            do
            {
                if(!i$.hasNext())
                    continue label0;
                Class clazz = (Class)i$.next();
                if(annotation.annotationType().isAssignableFrom(clazz))
                    addErrorMessage(errors, clazz);
            } while(true);
        }

        return Collections.unmodifiableList(errors);
    }

    private void addErrorMessage(List errors, Class clazz)
    {
        String message = String.format("@%s can not be combined with @Category", new Object[] {
            clazz.getSimpleName()
        });
        errors.add(new Exception(message));
    }

    private static final Set INCOMPATIBLE_ANNOTATIONS = Collections.unmodifiableSet(new HashSet(Arrays.asList(new Class[] {
        org/junit/BeforeClass, org/junit/AfterClass, org/junit/Before, org/junit/After
    })));

}
