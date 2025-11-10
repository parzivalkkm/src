// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VisibilityAnnotationTag.java

package soot.tagkit;

import java.util.ArrayList;
import java.util.Iterator;

// Referenced classes of package soot.tagkit:
//            AnnotationTag, Tag

public class VisibilityAnnotationTag
    implements Tag
{

    public VisibilityAnnotationTag(int vis)
    {
        visibility = vis;
    }

    public String toString()
    {
        StringBuilder sb = new StringBuilder("Visibility Annotation: level: ");
        switch(visibility)
        {
        case 1: // '\001'
            sb.append("CLASS (runtime-invisible)");
            break;

        case 0: // '\0'
            sb.append("RUNTIME (runtime-visible)");
            break;

        case 2: // '\002'
            sb.append("SOURCE");
            break;
        }
        sb.append("\n Annotations:");
        if(annotations != null)
        {
            AnnotationTag tag;
            for(Iterator iterator = annotations.iterator(); iterator.hasNext(); sb.append(tag.toString()))
            {
                tag = (AnnotationTag)iterator.next();
                sb.append('\n');
            }

        }
        sb.append('\n');
        return sb.toString();
    }

    public String getName()
    {
        return "VisibilityAnnotationTag";
    }

    public String getInfo()
    {
        return "VisibilityAnnotation";
    }

    public int getVisibility()
    {
        return visibility;
    }

    public byte[] getValue()
    {
        throw new RuntimeException("VisibilityAnnotationTag has no value for bytecode");
    }

    public void addAnnotation(AnnotationTag a)
    {
        if(annotations == null)
            annotations = new ArrayList();
        annotations.add(a);
    }

    public ArrayList getAnnotations()
    {
        return annotations;
    }

    public boolean hasAnnotations()
    {
        return annotations != null && !annotations.isEmpty();
    }

    public static final String NAME = "VisibilityAnnotationTag";
    private final int visibility;
    private ArrayList annotations;
}
