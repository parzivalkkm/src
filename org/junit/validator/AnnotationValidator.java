// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationValidator.java

package org.junit.validator;

import java.util.Collections;
import java.util.List;
import org.junit.runners.model.*;

public abstract class AnnotationValidator
{

    public AnnotationValidator()
    {
    }

    public List validateAnnotatedClass(TestClass testClass)
    {
        return NO_VALIDATION_ERRORS;
    }

    public List validateAnnotatedField(FrameworkField field)
    {
        return NO_VALIDATION_ERRORS;
    }

    public List validateAnnotatedMethod(FrameworkMethod method)
    {
        return NO_VALIDATION_ERRORS;
    }

    private static final List NO_VALIDATION_ERRORS = Collections.emptyList();

}
