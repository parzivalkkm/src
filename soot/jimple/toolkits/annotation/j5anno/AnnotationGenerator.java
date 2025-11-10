// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationGenerator.java

package soot.jimple.toolkits.annotation.j5anno;

import java.lang.annotation.*;
import java.util.*;
import soot.*;
import soot.tagkit.*;

public class AnnotationGenerator
{

    public AnnotationGenerator(soot.Singletons.Global g)
    {
    }

    public static AnnotationGenerator v()
    {
        return G.v().soot_jimple_toolkits_annotation_j5anno_AnnotationGenerator();
    }

    public transient void annotate(Host h, Class klass, AnnotationElem elems[])
    {
        annotate(h, klass, Arrays.asList(elems));
    }

    public void annotate(Host h, Class klass, List elems)
    {
        Target t = (Target)klass.getAnnotation(java/lang/annotation/Target);
        Collection elementTypes = Arrays.asList(t.value());
        String ERR = (new StringBuilder()).append("Annotation class ").append(klass).append(" not applicable to host of type ").append(h.getClass()).append(".").toString();
        if(h instanceof SootClass)
        {
            if(!elementTypes.contains(ElementType.TYPE))
                throw new RuntimeException(ERR);
        } else
        if(h instanceof SootMethod)
        {
            if(!elementTypes.contains(ElementType.METHOD))
                throw new RuntimeException(ERR);
        } else
        if(h instanceof SootField)
        {
            if(!elementTypes.contains(ElementType.FIELD))
                throw new RuntimeException(ERR);
        } else
        {
            throw new RuntimeException((new StringBuilder()).append("Tried to attach annotation to host of type ").append(h.getClass()).append(".").toString());
        }
        Retention r = (Retention)klass.getAnnotation(java/lang/annotation/Retention);
        int retPolicy = 1;
        static class _cls1
        {

            static final int $SwitchMap$java$lang$annotation$RetentionPolicy[];

            static 
            {
                $SwitchMap$java$lang$annotation$RetentionPolicy = new int[RetentionPolicy.values().length];
                try
                {
                    $SwitchMap$java$lang$annotation$RetentionPolicy[RetentionPolicy.CLASS.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$java$lang$annotation$RetentionPolicy[RetentionPolicy.RUNTIME.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
            }
        }

        if(r != null)
            switch(_cls1..SwitchMap.java.lang.annotation.RetentionPolicy[r.value().ordinal()])
            {
            case 1: // '\001'
                retPolicy = 1;
                break;

            case 2: // '\002'
                retPolicy = 0;
                break;

            default:
                throw new RuntimeException((new StringBuilder()).append("Unexpected retention policy: ").append(retPolicy).toString());
            }
        annotate(h, klass.getCanonicalName(), retPolicy, elems);
    }

    public void annotate(Host h, String annotationName, int visibility, List elems)
    {
        annotationName = annotationName.replace('.', '/');
        if(!annotationName.endsWith(";"))
            annotationName = (new StringBuilder()).append("L").append(annotationName).append(';').toString();
        VisibilityAnnotationTag tagToAdd = findOrAdd(h, visibility);
        AnnotationTag at = new AnnotationTag(annotationName, elems);
        tagToAdd.addAnnotation(at);
    }

    private VisibilityAnnotationTag findOrAdd(Host h, int visibility)
    {
        ArrayList va_tags = new ArrayList();
        Iterator iterator = h.getTags().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Tag t = (Tag)iterator.next();
            if(t instanceof VisibilityAnnotationTag)
            {
                VisibilityAnnotationTag vat = (VisibilityAnnotationTag)t;
                if(vat.getVisibility() == visibility)
                    va_tags.add(vat);
            }
        } while(true);
        if(va_tags.isEmpty())
        {
            VisibilityAnnotationTag vat = new VisibilityAnnotationTag(visibility);
            h.addTag(vat);
            return vat;
        } else
        {
            return (VisibilityAnnotationTag)va_tags.get(0);
        }
    }
}
