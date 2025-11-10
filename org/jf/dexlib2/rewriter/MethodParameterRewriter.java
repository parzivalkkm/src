// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodParameterRewriter.java

package org.jf.dexlib2.rewriter;

import java.util.Set;
import org.jf.dexlib2.base.BaseMethodParameter;
import org.jf.dexlib2.iface.MethodParameter;

// Referenced classes of package org.jf.dexlib2.rewriter:
//            Rewriter, Rewriters, RewriterUtils

public class MethodParameterRewriter
    implements Rewriter
{
    protected class RewrittenMethodParameter extends BaseMethodParameter
    {

        public String getType()
        {
            return (String)rewriters.getTypeRewriter().rewrite(methodParameter.getType());
        }

        public Set getAnnotations()
        {
            return RewriterUtils.rewriteSet(rewriters.getAnnotationRewriter(), methodParameter.getAnnotations());
        }

        public String getName()
        {
            return methodParameter.getName();
        }

        public String getSignature()
        {
            return methodParameter.getSignature();
        }

        protected MethodParameter methodParameter;
        final MethodParameterRewriter this$0;

        public RewrittenMethodParameter(MethodParameter methodParameter)
        {
            this.this$0 = MethodParameterRewriter.this;
            super();
            this.methodParameter = methodParameter;
        }
    }


    public MethodParameterRewriter(Rewriters rewriters)
    {
        this.rewriters = rewriters;
    }

    public MethodParameter rewrite(MethodParameter methodParameter)
    {
        return new RewrittenMethodParameter(methodParameter);
    }

    public volatile Object rewrite(Object obj)
    {
        return rewrite((MethodParameter)obj);
    }

    protected final Rewriters rewriters;
}
