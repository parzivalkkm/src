// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VisibilityParameterAnnotationTag.java

package soot.tagkit;

import java.util.ArrayList;
import java.util.Iterator;

// Referenced classes of package soot.tagkit:
//            VisibilityAnnotationTag, Tag

public class VisibilityParameterAnnotationTag
    implements Tag
{

    public VisibilityParameterAnnotationTag(int num, int kind)
    {
        num_params = num;
        this.kind = kind;
    }

    public String toString()
    {
        StringBuilder sb = new StringBuilder("Visibility Param Annotation: num params: ");
        sb.append(num_params).append(" kind: ").append(kind);
        if(visibilityAnnotations != null)
        {
            Iterator iterator = visibilityAnnotations.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                VisibilityAnnotationTag tag = (VisibilityAnnotationTag)iterator.next();
                sb.append('\n');
                if(tag != null)
                    sb.append(tag.toString());
            } while(true);
        }
        sb.append('\n');
        return sb.toString();
    }

    public String getName()
    {
        return "VisibilityParameterAnnotationTag";
    }

    public String getInfo()
    {
        return "VisibilityParameterAnnotation";
    }

    public byte[] getValue()
    {
        throw new RuntimeException("VisibilityParameterAnnotationTag has no value for bytecode");
    }

    public void addVisibilityAnnotation(VisibilityAnnotationTag a)
    {
        if(visibilityAnnotations == null)
            visibilityAnnotations = new ArrayList();
        visibilityAnnotations.add(a);
    }

    public ArrayList getVisibilityAnnotations()
    {
        return visibilityAnnotations;
    }

    public int getKind()
    {
        return kind;
    }

    public int getNumParams()
    {
        return num_params;
    }

    public static final String NAME = "VisibilityParameterAnnotationTag";
    private final int num_params;
    private final int kind;
    private ArrayList visibilityAnnotations;
}
