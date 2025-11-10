// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationRewriter.java

package org.jf.dexlib2.rewriter;

import java.util.Set;
import org.jf.dexlib2.base.BaseAnnotation;
import org.jf.dexlib2.iface.Annotation;

// Referenced classes of package org.jf.dexlib2.rewriter:
//            Rewriter, Rewriters, RewriterUtils

public class AnnotationRewriter
    implements Rewriter
{
    protected class RewrittenAnnotation extends BaseAnnotation
    {

        public int getVisibility()
        {
            return annotation.getVisibility();
        }

        public String getType()
        {
            return (String)rewriters.getTypeRewriter().rewrite(annotation.getType());
        }

        public Set getElements()
        {
            return RewriterUtils.rewriteSet(rewriters.getAnnotationElementRewriter(), annotation.getElements());
        }

        protected Annotation annotation;
        final AnnotationRewriter this$0;

        public RewrittenAnnotation(Annotation annotation)
        {
            this.this$0 = AnnotationRewriter.this;
            super();
            this.annotation = annotation;
        }
    }


    public AnnotationRewriter(Rewriters rewriters)
    {
        this.rewriters = rewriters;
    }

    public Annotation rewrite(Annotation value)
    {
        return new RewrittenAnnotation(value);
    }

    public volatile Object rewrite(Object obj)
    {
        return rewrite((Annotation)obj);
    }

    protected final Rewriters rewriters;
}
