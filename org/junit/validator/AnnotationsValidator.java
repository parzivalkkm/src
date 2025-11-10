// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationsValidator.java

package org.junit.validator;

import java.lang.annotation.Annotation;
import java.util.*;
import org.junit.runners.model.*;

// Referenced classes of package org.junit.validator:
//            TestClassValidator, AnnotationValidator, ValidateWith, AnnotationValidatorFactory

public final class AnnotationsValidator
    implements TestClassValidator
{
    private static class FieldValidator extends AnnotatableValidator
    {

        Iterable getAnnotatablesForTestClass(TestClass testClass)
        {
            return testClass.getAnnotatedFields();
        }

        List validateAnnotatable(AnnotationValidator validator, FrameworkField field)
        {
            return validator.validateAnnotatedField(field);
        }

        volatile List validateAnnotatable(AnnotationValidator x0, Annotatable x1)
        {
            return validateAnnotatable(x0, (FrameworkField)x1);
        }

        private FieldValidator()
        {
        }

    }

    private static class MethodValidator extends AnnotatableValidator
    {

        Iterable getAnnotatablesForTestClass(TestClass testClass)
        {
            return testClass.getAnnotatedMethods();
        }

        List validateAnnotatable(AnnotationValidator validator, FrameworkMethod method)
        {
            return validator.validateAnnotatedMethod(method);
        }

        volatile List validateAnnotatable(AnnotationValidator x0, Annotatable x1)
        {
            return validateAnnotatable(x0, (FrameworkMethod)x1);
        }

        private MethodValidator()
        {
        }

    }

    private static class ClassValidator extends AnnotatableValidator
    {

        Iterable getAnnotatablesForTestClass(TestClass testClass)
        {
            return Collections.singletonList(testClass);
        }

        List validateAnnotatable(AnnotationValidator validator, TestClass testClass)
        {
            return validator.validateAnnotatedClass(testClass);
        }

        volatile List validateAnnotatable(AnnotationValidator x0, Annotatable x1)
        {
            return validateAnnotatable(x0, (TestClass)x1);
        }

        private ClassValidator()
        {
        }

    }

    private static abstract class AnnotatableValidator
    {

        abstract Iterable getAnnotatablesForTestClass(TestClass testclass);

        abstract List validateAnnotatable(AnnotationValidator annotationvalidator, Annotatable annotatable);

        public List validateTestClass(TestClass testClass)
        {
            List validationErrors = new ArrayList();
            List additionalErrors;
            for(Iterator i$ = getAnnotatablesForTestClass(testClass).iterator(); i$.hasNext(); validationErrors.addAll(additionalErrors))
            {
                Annotatable annotatable = (Annotatable)i$.next();
                additionalErrors = validateAnnotatable(annotatable);
            }

            return validationErrors;
        }

        private List validateAnnotatable(Annotatable annotatable)
        {
            List validationErrors = new ArrayList();
            Annotation arr$[] = annotatable.getAnnotations();
            int len$ = arr$.length;
            for(int i$ = 0; i$ < len$; i$++)
            {
                Annotation annotation = arr$[i$];
                Class annotationType = annotation.annotationType();
                ValidateWith validateWith = (ValidateWith)annotationType.getAnnotation(org/junit/validator/ValidateWith);
                if(validateWith != null)
                {
                    AnnotationValidator annotationValidator = ANNOTATION_VALIDATOR_FACTORY.createAnnotationValidator(validateWith);
                    List errors = validateAnnotatable(annotationValidator, annotatable);
                    validationErrors.addAll(errors);
                }
            }

            return validationErrors;
        }

        private static final AnnotationValidatorFactory ANNOTATION_VALIDATOR_FACTORY = new AnnotationValidatorFactory();


        private AnnotatableValidator()
        {
        }

    }


    public AnnotationsValidator()
    {
    }

    public List validateTestClass(TestClass testClass)
    {
        List validationErrors = new ArrayList();
        List additionalErrors;
        for(Iterator i$ = VALIDATORS.iterator(); i$.hasNext(); validationErrors.addAll(additionalErrors))
        {
            AnnotatableValidator validator = (AnnotatableValidator)i$.next();
            additionalErrors = validator.validateTestClass(testClass);
        }

        return validationErrors;
    }

    private static final List VALIDATORS = Arrays.asList(new AnnotatableValidator[] {
        new ClassValidator(), new MethodValidator(), new FieldValidator()
    });

}
