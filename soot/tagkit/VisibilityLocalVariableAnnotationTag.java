// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VisibilityLocalVariableAnnotationTag.java

package soot.tagkit;

import java.util.ArrayList;
import java.util.Iterator;

// Referenced classes of package soot.tagkit:
//            VisibilityParameterAnnotationTag, VisibilityAnnotationTag

public class VisibilityLocalVariableAnnotationTag extends VisibilityParameterAnnotationTag
{

    public VisibilityLocalVariableAnnotationTag(int num, int kind)
    {
        super(num, kind);
    }

    public String toString()
    {
        int num_var = getVisibilityAnnotations() == null ? 0 : getVisibilityAnnotations().size();
        StringBuilder sb = new StringBuilder("Visibility LocalVariable Annotation: num Annotation: ");
        sb.append(num_var).append(" kind: ").append(getKind());
        if(num_var > 0)
        {
            Iterator iterator = getVisibilityAnnotations().iterator();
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
        return "VisibilityLocalVariableAnnotationTag";
    }

    public String getInfo()
    {
        return "VisibilityLocalVariableAnnotation";
    }

    public byte[] getValue()
    {
        throw new RuntimeException("VisibilityLocalVariableAnnotationTag has no value for bytecode");
    }

    public static final String NAME = "VisibilityLocalVariableAnnotationTag";
}
