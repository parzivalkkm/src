// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldRewriter.java

package org.jf.dexlib2.rewriter;

import java.util.Set;
import org.jf.dexlib2.base.reference.BaseFieldReference;
import org.jf.dexlib2.iface.Field;
import org.jf.dexlib2.iface.reference.FieldReference;
import org.jf.dexlib2.iface.value.EncodedValue;

// Referenced classes of package org.jf.dexlib2.rewriter:
//            Rewriter, Rewriters, RewriterUtils

public class FieldRewriter
    implements Rewriter
{
    protected class RewrittenField extends BaseFieldReference
        implements Field
    {

        public String getDefiningClass()
        {
            return ((FieldReference)rewriters.getFieldReferenceRewriter().rewrite(field)).getDefiningClass();
        }

        public String getName()
        {
            return ((FieldReference)rewriters.getFieldReferenceRewriter().rewrite(field)).getName();
        }

        public String getType()
        {
            return ((FieldReference)rewriters.getFieldReferenceRewriter().rewrite(field)).getType();
        }

        public int getAccessFlags()
        {
            return field.getAccessFlags();
        }

        public EncodedValue getInitialValue()
        {
            return (EncodedValue)RewriterUtils.rewriteNullable(rewriters.getEncodedValueRewriter(), field.getInitialValue());
        }

        public Set getAnnotations()
        {
            return RewriterUtils.rewriteSet(rewriters.getAnnotationRewriter(), field.getAnnotations());
        }

        public Set getHiddenApiRestrictions()
        {
            return field.getHiddenApiRestrictions();
        }

        protected Field field;
        final FieldRewriter this$0;

        public RewrittenField(Field field)
        {
            this.this$0 = FieldRewriter.this;
            super();
            this.field = field;
        }
    }


    public FieldRewriter(Rewriters rewriters)
    {
        this.rewriters = rewriters;
    }

    public Field rewrite(Field field)
    {
        return new RewrittenField(field);
    }

    public volatile Object rewrite(Object obj)
    {
        return rewrite((Field)obj);
    }

    protected final Rewriters rewriters;
}
