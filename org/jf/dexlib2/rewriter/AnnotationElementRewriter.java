// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationElementRewriter.java

package org.jf.dexlib2.rewriter;

import org.jf.dexlib2.base.BaseAnnotationElement;
import org.jf.dexlib2.iface.AnnotationElement;
import org.jf.dexlib2.iface.value.EncodedValue;

// Referenced classes of package org.jf.dexlib2.rewriter:
//            Rewriter, Rewriters

public class AnnotationElementRewriter
    implements Rewriter
{
    protected class RewrittenAnnotationElement extends BaseAnnotationElement
    {

        public String getName()
        {
            return annotationElement.getName();
        }

        public EncodedValue getValue()
        {
            return (EncodedValue)rewriters.getEncodedValueRewriter().rewrite(annotationElement.getValue());
        }

        protected AnnotationElement annotationElement;
        final AnnotationElementRewriter this$0;

        public RewrittenAnnotationElement(AnnotationElement annotationElement)
        {
            this.this$0 = AnnotationElementRewriter.this;
            super();
            this.annotationElement = annotationElement;
        }
    }


    public AnnotationElementRewriter(Rewriters rewriters)
    {
        this.rewriters = rewriters;
    }

    public AnnotationElement rewrite(AnnotationElement annotationElement)
    {
        return new RewrittenAnnotationElement(annotationElement);
    }

    public volatile Object rewrite(Object obj)
    {
        return rewrite((AnnotationElement)obj);
    }

    protected final Rewriters rewriters;
}
