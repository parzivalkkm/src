// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodBuilder.java

package soot.asm;

import com.google.common.base.Optional;
import java.util.*;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.JSRInlinerAdapter;
import org.objectweb.asm.tree.InsnList;
import soot.*;
import soot.tagkit.*;

// Referenced classes of package soot.asm:
//            TagBuilder, AsmMethodSource, AsmUtil, SootClassBuilder, 
//            AnnotationElemBuilder

public class MethodBuilder extends JSRInlinerAdapter
{

    public MethodBuilder(SootMethod method, SootClassBuilder scb, String desc, String ex[])
    {
        super(0x60000, null, method.getModifiers(), method.getName(), desc, null, ex);
        this.method = method;
        this.scb = scb;
        parameterNames = new String[method.getParameterCount()];
    }

    private Map createSlotToParameterMap()
    {
        int paramCount = method.getParameterCount();
        Map slotMap = new HashMap(paramCount);
        int curSlot = method.isStatic() ? 0 : 1;
        for(int i = 0; i < paramCount; i++)
        {
            slotMap.put(Integer.valueOf(curSlot), Integer.valueOf(i));
            curSlot++;
            if(AsmUtil.isDWord(method.getParameterType(i)))
                curSlot++;
        }

        return slotMap;
    }

    private TagBuilder getTagBuilder()
    {
        TagBuilder t = tb;
        if(t == null)
            t = tb = new TagBuilder(method, scb);
        return t;
    }

    public AnnotationVisitor visitAnnotation(String desc, boolean visible)
    {
        return getTagBuilder().visitAnnotation(desc, visible);
    }

    public AnnotationVisitor visitAnnotationDefault()
    {
        return new AnnotationElemBuilder(1) {

            public void visitEnd()
            {
                method.addTag(new AnnotationDefaultTag((AnnotationElem)elems.get(0)));
            }

            final MethodBuilder this$0;

            
            {
                this.this$0 = MethodBuilder.this;
                super(expected);
            }
        }
;
    }

    public void visitAttribute(Attribute attr)
    {
        getTagBuilder().visitAttribute(attr);
    }

    public void visitLocalVariable(String name, String descriptor, String signature, Label start, Label end, int index)
    {
        super.visitLocalVariable(name, descriptor, signature, start, end, index);
        if(name != null && !name.isEmpty() && index > 0)
        {
            Integer paramIdx = (Integer)slotToParameter.get(Integer.valueOf(index));
            if(paramIdx != null)
                parameterNames[paramIdx.intValue()] = name;
        }
    }

    public AnnotationVisitor visitLocalVariableAnnotation(int typeRef, TypePath typePath, Label start[], Label end[], int index[], String descriptor, boolean visible)
    {
        final VisibilityAnnotationTag vat = new VisibilityAnnotationTag(visible ? 0 : 1);
        if(visible)
        {
            if(visibleLocalVarAnnotations == null)
                visibleLocalVarAnnotations = new ArrayList(2);
            visibleLocalVarAnnotations.add(vat);
        } else
        {
            if(invisibleLocalVarAnnotations == null)
                invisibleLocalVarAnnotations = new ArrayList(2);
            invisibleLocalVarAnnotations.add(vat);
        }
        return new AnnotationElemBuilder() {

            public void visitEnd()
            {
                AnnotationTag annotTag = new AnnotationTag(desc, elems);
                vat.addAnnotation(annotTag);
            }

            final VisibilityAnnotationTag val$vat;
            final MethodBuilder this$0;

            
            {
                this.this$0 = MethodBuilder.this;
                vat = visibilityannotationtag;
                super();
            }
        }
;
    }

    public AnnotationVisitor visitParameterAnnotation(int parameter, final String desc, boolean visible)
    {
        VisibilityAnnotationTag vat;
        if(visible)
        {
            VisibilityAnnotationTag vats[] = visibleParamAnnotations;
            if(vats == null)
            {
                vats = new VisibilityAnnotationTag[method.getParameterCount()];
                visibleParamAnnotations = vats;
            }
            vat = vats[parameter];
            if(vat == null)
            {
                vat = new VisibilityAnnotationTag(0);
                vats[parameter] = vat;
            }
        } else
        {
            VisibilityAnnotationTag vats[] = invisibleParamAnnotations;
            if(vats == null)
            {
                vats = new VisibilityAnnotationTag[method.getParameterCount()];
                invisibleParamAnnotations = vats;
            }
            vat = vats[parameter];
            if(vat == null)
            {
                vat = new VisibilityAnnotationTag(1);
                vats[parameter] = vat;
            }
        }
        final VisibilityAnnotationTag _vat = vat;
        return new AnnotationElemBuilder() {

            public void visitEnd()
            {
                AnnotationTag annotTag = new AnnotationTag(desc, elems);
                _vat.addAnnotation(annotTag);
            }

            final String val$desc;
            final VisibilityAnnotationTag val$_vat;
            final MethodBuilder this$0;

            
            {
                this.this$0 = MethodBuilder.this;
                desc = s;
                _vat = visibilityannotationtag;
                super();
            }
        }
;
    }

    public void visitTypeInsn(int op, String t)
    {
        super.visitTypeInsn(op, t);
        Type rt = AsmUtil.toJimpleRefType(t, Optional.fromNullable(scb.getKlass().moduleName));
        if(rt instanceof ArrayType)
            scb.addDep(((ArrayType)rt).baseType);
        else
            scb.addDep(rt);
    }

    public void visitFieldInsn(int opcode, String owner, String name, String desc)
    {
        super.visitFieldInsn(opcode, owner, name, desc);
        Iterator iterator = AsmUtil.toJimpleDesc(desc, Optional.fromNullable(scb.getKlass().moduleName)).iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Type t = (Type)iterator.next();
            if(t instanceof RefType)
                scb.addDep(t);
        } while(true);
        scb.addDep(AsmUtil.toQualifiedName(owner));
    }

    public void visitMethodInsn(int opcode, String owner, String name, String desc, boolean isInterf)
    {
        super.visitMethodInsn(opcode, owner, name, desc, isInterf);
        Type t;
        for(Iterator iterator = AsmUtil.toJimpleDesc(desc, Optional.fromNullable(scb.getKlass().moduleName)).iterator(); iterator.hasNext(); addDeps(t))
            t = (Type)iterator.next();

        scb.addDep(AsmUtil.toJimpleRefType(owner, Optional.fromNullable(scb.getKlass().moduleName)));
    }

    public void visitLdcInsn(Object cst)
    {
        super.visitLdcInsn(cst);
        if(cst instanceof Handle)
        {
            Handle methodHandle = (Handle)cst;
            scb.addDep(AsmUtil.toBaseType(methodHandle.getOwner(), Optional.fromNullable(scb.getKlass().moduleName)));
        }
    }

    private void addDeps(Type t)
    {
        if(t instanceof RefType)
            scb.addDep(t);
        else
        if(t instanceof ArrayType)
        {
            ArrayType at = (ArrayType)t;
            addDeps(at.getElementType());
        }
    }

    public void visitTryCatchBlock(Label start, Label end, Label handler, String type)
    {
        super.visitTryCatchBlock(start, end, handler, type);
        if(type != null)
            scb.addDep(AsmUtil.toQualifiedName(type));
    }

    public void visitEnd()
    {
        super.visitEnd();
        if(visibleParamAnnotations != null)
        {
            VisibilityParameterAnnotationTag tag = new VisibilityParameterAnnotationTag(visibleParamAnnotations.length, 0);
            VisibilityAnnotationTag avisibilityannotationtag[] = visibleParamAnnotations;
            int i = avisibilityannotationtag.length;
            for(int k = 0; k < i; k++)
            {
                VisibilityAnnotationTag vat = avisibilityannotationtag[k];
                tag.addVisibilityAnnotation(vat);
            }

            method.addTag(tag);
        }
        if(invisibleParamAnnotations != null)
        {
            VisibilityParameterAnnotationTag tag = new VisibilityParameterAnnotationTag(invisibleParamAnnotations.length, 1);
            VisibilityAnnotationTag avisibilityannotationtag1[] = invisibleParamAnnotations;
            int j = avisibilityannotationtag1.length;
            for(int l = 0; l < j; l++)
            {
                VisibilityAnnotationTag vat = avisibilityannotationtag1[l];
                tag.addVisibilityAnnotation(vat);
            }

            method.addTag(tag);
        }
        if(visibleLocalVarAnnotations != null)
        {
            VisibilityLocalVariableAnnotationTag tag = new VisibilityLocalVariableAnnotationTag(visibleLocalVarAnnotations.size(), 0);
            VisibilityAnnotationTag vat;
            for(Iterator iterator = visibleLocalVarAnnotations.iterator(); iterator.hasNext(); tag.addVisibilityAnnotation(vat))
                vat = (VisibilityAnnotationTag)iterator.next();

            method.addTag(tag);
        }
        if(invisibleLocalVarAnnotations != null)
        {
            VisibilityLocalVariableAnnotationTag tag = new VisibilityLocalVariableAnnotationTag(invisibleLocalVarAnnotations.size(), 1);
            VisibilityAnnotationTag vat;
            for(Iterator iterator1 = invisibleLocalVarAnnotations.iterator(); iterator1.hasNext(); tag.addVisibilityAnnotation(vat))
                vat = (VisibilityAnnotationTag)iterator1.next();

            method.addTag(tag);
        }
        if(!isFullyEmpty(parameterNames))
            method.addTag(new ParamNamesTag(parameterNames));
        if(method.isConcrete())
            method.setSource(createAsmMethodSource(maxLocals, instructions, localVariables, tryCatchBlocks, scb.getKlass().moduleName));
    }

    protected MethodSource createAsmMethodSource(int maxLocals, InsnList instructions, List localVariables, List tryCatchBlocks, String moduleName)
    {
        return new AsmMethodSource(maxLocals, instructions, localVariables, tryCatchBlocks, moduleName);
    }

    private boolean isFullyEmpty(String array[])
    {
        for(int i = 0; i < array.length; i++)
            if(array[i] != null && !array[i].isEmpty())
                return false;

        return true;
    }

    public String toString()
    {
        return method.toString();
    }

    public transient void visitInvokeDynamicInsn(String name, String descriptor, Handle bootstrapMethodHandle, Object bootstrapMethodArguments[])
    {
        super.visitInvokeDynamicInsn(name, descriptor, bootstrapMethodHandle, bootstrapMethodArguments);
        String bsmClsName = AsmUtil.toQualifiedName(bootstrapMethodHandle.getOwner());
        scb.addDep(RefType.v(bsmClsName));
        Object aobj[] = bootstrapMethodArguments;
        int i = aobj.length;
        for(int j = 0; j < i; j++)
        {
            Object arg = aobj[j];
            if(arg instanceof Handle)
            {
                Handle argHandle = (Handle)arg;
                String handleClsName = AsmUtil.toQualifiedName(argHandle.getOwner());
                scb.addDep(RefType.v(handleClsName));
            }
        }

    }

    private TagBuilder tb;
    private VisibilityAnnotationTag visibleParamAnnotations[];
    private VisibilityAnnotationTag invisibleParamAnnotations[];
    private List visibleLocalVarAnnotations;
    private List invisibleLocalVarAnnotations;
    private final SootMethod method;
    private final SootClassBuilder scb;
    private final String parameterNames[];
    private final Map slotToParameter = createSlotToParameterMap();

}
