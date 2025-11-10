// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EncodedValueRewriter.java

package org.jf.dexlib2.rewriter;

import java.util.List;
import java.util.Set;
import org.jf.dexlib2.base.value.*;
import org.jf.dexlib2.iface.reference.FieldReference;
import org.jf.dexlib2.iface.reference.MethodReference;
import org.jf.dexlib2.iface.value.*;

// Referenced classes of package org.jf.dexlib2.rewriter:
//            Rewriter, Rewriters, RewriterUtils

public class EncodedValueRewriter
    implements Rewriter
{
    protected class RewrittenAnnotationEncodedValue extends BaseAnnotationEncodedValue
    {

        public String getType()
        {
            return (String)rewriters.getTypeRewriter().rewrite(annotationEncodedValue.getType());
        }

        public Set getElements()
        {
            return RewriterUtils.rewriteSet(rewriters.getAnnotationElementRewriter(), annotationEncodedValue.getElements());
        }

        protected AnnotationEncodedValue annotationEncodedValue;
        final EncodedValueRewriter this$0;

        public RewrittenAnnotationEncodedValue(AnnotationEncodedValue annotationEncodedValue)
        {
            this.this$0 = EncodedValueRewriter.this;
            super();
            this.annotationEncodedValue = annotationEncodedValue;
        }
    }

    protected class RewrittenArrayEncodedValue extends BaseArrayEncodedValue
    {

        public List getValue()
        {
            return RewriterUtils.rewriteList(rewriters.getEncodedValueRewriter(), arrayEncodedValue.getValue());
        }

        protected ArrayEncodedValue arrayEncodedValue;
        final EncodedValueRewriter this$0;

        public RewrittenArrayEncodedValue(ArrayEncodedValue arrayEncodedValue)
        {
            this.this$0 = EncodedValueRewriter.this;
            super();
            this.arrayEncodedValue = arrayEncodedValue;
        }
    }

    protected class RewrittenMethodEncodedValue extends BaseMethodEncodedValue
    {

        public MethodReference getValue()
        {
            return (MethodReference)rewriters.getMethodReferenceRewriter().rewrite(methodEncodedValue.getValue());
        }

        protected MethodEncodedValue methodEncodedValue;
        final EncodedValueRewriter this$0;

        public RewrittenMethodEncodedValue(MethodEncodedValue methodEncodedValue)
        {
            this.this$0 = EncodedValueRewriter.this;
            super();
            this.methodEncodedValue = methodEncodedValue;
        }
    }

    protected class RewrittenEnumEncodedValue extends BaseEnumEncodedValue
    {

        public FieldReference getValue()
        {
            return (FieldReference)rewriters.getFieldReferenceRewriter().rewrite(enumEncodedValue.getValue());
        }

        protected EnumEncodedValue enumEncodedValue;
        final EncodedValueRewriter this$0;

        public RewrittenEnumEncodedValue(EnumEncodedValue enumEncodedValue)
        {
            this.this$0 = EncodedValueRewriter.this;
            super();
            this.enumEncodedValue = enumEncodedValue;
        }
    }

    protected class RewrittenFieldEncodedValue extends BaseFieldEncodedValue
    {

        public FieldReference getValue()
        {
            return (FieldReference)rewriters.getFieldReferenceRewriter().rewrite(fieldEncodedValue.getValue());
        }

        protected FieldEncodedValue fieldEncodedValue;
        final EncodedValueRewriter this$0;

        public RewrittenFieldEncodedValue(FieldEncodedValue fieldEncodedValue)
        {
            this.this$0 = EncodedValueRewriter.this;
            super();
            this.fieldEncodedValue = fieldEncodedValue;
        }
    }

    protected class RewrittenTypeEncodedValue extends BaseTypeEncodedValue
    {

        public String getValue()
        {
            return (String)rewriters.getTypeRewriter().rewrite(typeEncodedValue.getValue());
        }

        protected TypeEncodedValue typeEncodedValue;
        final EncodedValueRewriter this$0;

        public RewrittenTypeEncodedValue(TypeEncodedValue typeEncodedValue)
        {
            this.this$0 = EncodedValueRewriter.this;
            super();
            this.typeEncodedValue = typeEncodedValue;
        }
    }


    public EncodedValueRewriter(Rewriters rewriters)
    {
        this.rewriters = rewriters;
    }

    public EncodedValue rewrite(EncodedValue encodedValue)
    {
        switch(encodedValue.getValueType())
        {
        case 24: // '\030'
            return new RewrittenTypeEncodedValue((TypeEncodedValue)encodedValue);

        case 25: // '\031'
            return new RewrittenFieldEncodedValue((FieldEncodedValue)encodedValue);

        case 26: // '\032'
            return new RewrittenMethodEncodedValue((MethodEncodedValue)encodedValue);

        case 27: // '\033'
            return new RewrittenEnumEncodedValue((EnumEncodedValue)encodedValue);

        case 28: // '\034'
            return new RewrittenArrayEncodedValue((ArrayEncodedValue)encodedValue);

        case 29: // '\035'
            return new RewrittenAnnotationEncodedValue((AnnotationEncodedValue)encodedValue);
        }
        return encodedValue;
    }

    public volatile Object rewrite(Object obj)
    {
        return rewrite((EncodedValue)obj);
    }

    protected final Rewriters rewriters;
}
