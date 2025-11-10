// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldReferenceRewriter.java

package org.jf.dexlib2.rewriter;

import org.jf.dexlib2.base.reference.BaseFieldReference;
import org.jf.dexlib2.iface.reference.FieldReference;

// Referenced classes of package org.jf.dexlib2.rewriter:
//            Rewriter, Rewriters

public class FieldReferenceRewriter
    implements Rewriter
{
    protected class RewrittenFieldReference extends BaseFieldReference
    {

        public String getDefiningClass()
        {
            return (String)rewriters.getTypeRewriter().rewrite(fieldReference.getDefiningClass());
        }

        public String getName()
        {
            return fieldReference.getName();
        }

        public String getType()
        {
            return (String)rewriters.getTypeRewriter().rewrite(fieldReference.getType());
        }

        protected FieldReference fieldReference;
        final FieldReferenceRewriter this$0;

        public RewrittenFieldReference(FieldReference fieldReference)
        {
            this.this$0 = FieldReferenceRewriter.this;
            super();
            this.fieldReference = fieldReference;
        }
    }


    public FieldReferenceRewriter(Rewriters rewriters)
    {
        this.rewriters = rewriters;
    }

    public FieldReference rewrite(FieldReference fieldReference)
    {
        return new RewrittenFieldReference(fieldReference);
    }

    public volatile Object rewrite(Object obj)
    {
        return rewrite((FieldReference)obj);
    }

    protected final Rewriters rewriters;
}
