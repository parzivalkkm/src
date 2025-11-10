// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldBuilder.java

package soot.asm;

import org.objectweb.asm.*;
import soot.SootField;

// Referenced classes of package soot.asm:
//            TagBuilder, SootClassBuilder

final class FieldBuilder extends FieldVisitor
{

    FieldBuilder(SootField field, SootClassBuilder scb)
    {
        super(0x50000);
        this.field = field;
        this.scb = scb;
    }

    private TagBuilder getTagBuilder()
    {
        TagBuilder t = tb;
        if(t == null)
            t = tb = new TagBuilder(field, scb);
        return t;
    }

    public AnnotationVisitor visitAnnotation(String desc, boolean visible)
    {
        return getTagBuilder().visitAnnotation(desc, visible);
    }

    public void visitAttribute(Attribute attr)
    {
        getTagBuilder().visitAttribute(attr);
    }

    private TagBuilder tb;
    private final SootField field;
    private final SootClassBuilder scb;
}
