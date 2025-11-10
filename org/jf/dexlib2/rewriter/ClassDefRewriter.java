// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassDefRewriter.java

package org.jf.dexlib2.rewriter;

import com.google.common.collect.Iterators;
import java.util.*;
import org.jf.dexlib2.base.reference.BaseTypeReference;
import org.jf.dexlib2.iface.ClassDef;

// Referenced classes of package org.jf.dexlib2.rewriter:
//            Rewriter, Rewriters, RewriterUtils

public class ClassDefRewriter
    implements Rewriter
{
    protected class RewrittenClassDef extends BaseTypeReference
        implements ClassDef
    {

        public String getType()
        {
            return (String)rewriters.getTypeRewriter().rewrite(classDef.getType());
        }

        public int getAccessFlags()
        {
            return classDef.getAccessFlags();
        }

        public String getSuperclass()
        {
            return (String)RewriterUtils.rewriteNullable(rewriters.getTypeRewriter(), classDef.getSuperclass());
        }

        public List getInterfaces()
        {
            return RewriterUtils.rewriteList(rewriters.getTypeRewriter(), classDef.getInterfaces());
        }

        public String getSourceFile()
        {
            return classDef.getSourceFile();
        }

        public Set getAnnotations()
        {
            return RewriterUtils.rewriteSet(rewriters.getAnnotationRewriter(), classDef.getAnnotations());
        }

        public Iterable getStaticFields()
        {
            return RewriterUtils.rewriteIterable(rewriters.getFieldRewriter(), classDef.getStaticFields());
        }

        public Iterable getInstanceFields()
        {
            return RewriterUtils.rewriteIterable(rewriters.getFieldRewriter(), classDef.getInstanceFields());
        }

        public Iterable getFields()
        {
            return new Iterable() {

                public Iterator iterator()
                {
                    return Iterators.concat(getStaticFields().iterator(), getInstanceFields().iterator());
                }

                final RewrittenClassDef this$1;

                
                {
                    this.this$1 = RewrittenClassDef.this;
                    super();
                }
            }
;
        }

        public Iterable getDirectMethods()
        {
            return RewriterUtils.rewriteIterable(rewriters.getMethodRewriter(), classDef.getDirectMethods());
        }

        public Iterable getVirtualMethods()
        {
            return RewriterUtils.rewriteIterable(rewriters.getMethodRewriter(), classDef.getVirtualMethods());
        }

        public Iterable getMethods()
        {
            return new Iterable() {

                public Iterator iterator()
                {
                    return Iterators.concat(getDirectMethods().iterator(), getVirtualMethods().iterator());
                }

                final RewrittenClassDef this$1;

                
                {
                    this.this$1 = RewrittenClassDef.this;
                    super();
                }
            }
;
        }

        protected ClassDef classDef;
        final ClassDefRewriter this$0;

        public RewrittenClassDef(ClassDef classdef)
        {
            this.this$0 = ClassDefRewriter.this;
            super();
            classDef = classdef;
        }
    }


    public ClassDefRewriter(Rewriters rewriters)
    {
        this.rewriters = rewriters;
    }

    public ClassDef rewrite(ClassDef classDef)
    {
        return new RewrittenClassDef(classDef);
    }

    public volatile Object rewrite(Object obj)
    {
        return rewrite((ClassDef)obj);
    }

    protected final Rewriters rewriters;
}
