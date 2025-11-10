// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodReferenceRewriter.java

package org.jf.dexlib2.rewriter;

import com.google.common.base.Function;
import com.google.common.collect.Lists;
import java.util.List;
import org.jf.dexlib2.base.reference.BaseMethodReference;
import org.jf.dexlib2.iface.reference.MethodReference;

// Referenced classes of package org.jf.dexlib2.rewriter:
//            Rewriter, Rewriters, RewriterUtils

public class MethodReferenceRewriter
    implements Rewriter
{
    protected class RewrittenMethodReference extends BaseMethodReference
    {

        public String getDefiningClass()
        {
            return (String)rewriters.getTypeRewriter().rewrite(methodReference.getDefiningClass());
        }

        public String getName()
        {
            return methodReference.getName();
        }

        public List getParameterTypes()
        {
            return RewriterUtils.rewriteList(rewriters.getTypeRewriter(), Lists.transform(methodReference.getParameterTypes(), new Function() {

                public String apply(CharSequence input)
                {
                    return input.toString();
                }

                public volatile Object apply(Object obj)
                {
                    return apply((CharSequence)obj);
                }

                final RewrittenMethodReference this$1;

                
                {
                    this.this$1 = RewrittenMethodReference.this;
                    super();
                }
            }
));
        }

        public String getReturnType()
        {
            return (String)rewriters.getTypeRewriter().rewrite(methodReference.getReturnType());
        }

        protected MethodReference methodReference;
        final MethodReferenceRewriter this$0;

        public RewrittenMethodReference(MethodReference methodReference)
        {
            this.this$0 = MethodReferenceRewriter.this;
            super();
            this.methodReference = methodReference;
        }
    }


    public MethodReferenceRewriter(Rewriters rewriters)
    {
        this.rewriters = rewriters;
    }

    public MethodReference rewrite(MethodReference methodReference)
    {
        return new RewrittenMethodReference(methodReference);
    }

    public volatile Object rewrite(Object obj)
    {
        return rewrite((MethodReference)obj);
    }

    protected final Rewriters rewriters;
}
