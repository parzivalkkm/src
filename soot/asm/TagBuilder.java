// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TagBuilder.java

package soot.asm;

import java.lang.reflect.Field;
import org.objectweb.asm.AnnotationVisitor;
import org.objectweb.asm.Attribute;
import soot.tagkit.*;

// Referenced classes of package soot.asm:
//            AsmUtil, SootClassBuilder, AnnotationElemBuilder

final class TagBuilder
{

    TagBuilder(Host host, SootClassBuilder scb)
    {
        this.host = host;
        this.scb = scb;
    }

    public AnnotationVisitor visitAnnotation(final String desc, boolean visible)
    {
        VisibilityAnnotationTag tag;
        if(visible)
        {
            tag = visibleTag;
            if(tag == null)
            {
                visibleTag = tag = new VisibilityAnnotationTag(0);
                host.addTag(tag);
            }
        } else
        {
            tag = invisibleTag;
            if(tag == null)
            {
                invisibleTag = tag = new VisibilityAnnotationTag(1);
                host.addTag(tag);
            }
        }
        scb.addDep(AsmUtil.toQualifiedName(desc.substring(1, desc.length() - 1)));
        final VisibilityAnnotationTag _tag = tag;
        return new AnnotationElemBuilder() {

            public void visitEnd()
            {
                _tag.addAnnotation(new AnnotationTag(desc, elems));
            }

            final VisibilityAnnotationTag val$_tag;
            final String val$desc;
            final TagBuilder this$0;

            
            {
                this.this$0 = TagBuilder.this;
                _tag = visibilityannotationtag;
                desc = s;
                super();
            }
        }
;
    }

    public void visitAttribute(Attribute attr)
    {
        byte value[] = null;
        try
        {
            Field fld = org/objectweb/asm/Attribute.getDeclaredField("content");
            fld.setAccessible(true);
            value = (byte[])(byte[])fld.get(attr);
        }
        catch(Exception exception) { }
        host.addTag(new GenericAttribute(attr.type, value));
    }

    private VisibilityAnnotationTag invisibleTag;
    private VisibilityAnnotationTag visibleTag;
    private final Host host;
    private final SootClassBuilder scb;
}
