// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ASMifier.java

package org.objectweb.asm.util;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;
import org.objectweb.asm.*;

// Referenced classes of package org.objectweb.asm.util:
//            Printer, ASMifierSupport

public class ASMifier extends Printer
{

    public ASMifier()
    {
        this(0x90000, "classWriter", 0);
        if(getClass() != org/objectweb/asm/util/ASMifier)
            throw new IllegalStateException();
        else
            return;
    }

    protected ASMifier(int api, String visitorVariableName, int annotationVisitorId)
    {
        super(api);
        name = visitorVariableName;
        id = annotationVisitorId;
    }

    public static void main(String args[])
        throws IOException
    {
        main(args, new PrintWriter(System.out, true), new PrintWriter(System.err, true));
    }

    static void main(String args[], PrintWriter output, PrintWriter logger)
        throws IOException
    {
        main(args, "Prints the ASM code to generate the given class.\nUsage: ASMifier [-nodebug] <fully qualified class name or class file name>", ((Printer) (new ASMifier())), output, logger);
    }

    public void visit(int version, int access, String name, String signature, String superName, String interfaces[])
    {
        String simpleName;
        if(name == null)
        {
            simpleName = "module-info";
        } else
        {
            int lastSlashIndex = name.lastIndexOf('/');
            if(lastSlashIndex == -1)
            {
                simpleName = name;
            } else
            {
                text.add((new StringBuilder()).append("package asm.").append(name.substring(0, lastSlashIndex).replace('/', '.')).append(";\n").toString());
                simpleName = name.substring(lastSlashIndex + 1).replaceAll("[-\\(\\)]", "_");
            }
        }
        text.add("import org.objectweb.asm.AnnotationVisitor;\n");
        text.add("import org.objectweb.asm.Attribute;\n");
        text.add("import org.objectweb.asm.ClassReader;\n");
        text.add("import org.objectweb.asm.ClassWriter;\n");
        text.add("import org.objectweb.asm.ConstantDynamic;\n");
        text.add("import org.objectweb.asm.FieldVisitor;\n");
        text.add("import org.objectweb.asm.Handle;\n");
        text.add("import org.objectweb.asm.Label;\n");
        text.add("import org.objectweb.asm.MethodVisitor;\n");
        text.add("import org.objectweb.asm.Opcodes;\n");
        text.add("import org.objectweb.asm.RecordComponentVisitor;\n");
        text.add("import org.objectweb.asm.Type;\n");
        text.add("import org.objectweb.asm.TypePath;\n");
        text.add((new StringBuilder()).append("public class ").append(simpleName).append("Dump implements Opcodes {\n\n").toString());
        text.add("public static byte[] dump () throws Exception {\n\n");
        text.add("ClassWriter classWriter = new ClassWriter(0);\n");
        text.add("FieldVisitor fieldVisitor;\n");
        text.add("RecordComponentVisitor recordComponentVisitor;\n");
        text.add("MethodVisitor methodVisitor;\n");
        text.add("AnnotationVisitor annotationVisitor0;\n\n");
        stringBuilder.setLength(0);
        stringBuilder.append("classWriter.visit(");
        String versionString = (String)CLASS_VERSIONS.get(Integer.valueOf(version));
        if(versionString != null)
            stringBuilder.append(versionString);
        else
            stringBuilder.append(version);
        stringBuilder.append(", ");
        appendAccessFlags(access | 0x40000);
        stringBuilder.append(", ");
        appendConstant(name);
        stringBuilder.append(", ");
        appendConstant(signature);
        stringBuilder.append(", ");
        appendConstant(superName);
        stringBuilder.append(", ");
        if(interfaces != null && interfaces.length > 0)
        {
            stringBuilder.append("new String[] {");
            for(int i = 0; i < interfaces.length; i++)
            {
                stringBuilder.append(i != 0 ? ", " : " ");
                appendConstant(interfaces[i]);
            }

            stringBuilder.append(" }");
        } else
        {
            stringBuilder.append("null");
        }
        stringBuilder.append(");\n\n");
        text.add(stringBuilder.toString());
    }

    public void visitSource(String file, String debug)
    {
        stringBuilder.setLength(0);
        stringBuilder.append("classWriter.visitSource(");
        appendConstant(file);
        stringBuilder.append(", ");
        appendConstant(debug);
        stringBuilder.append(");\n\n");
        text.add(stringBuilder.toString());
    }

    public Printer visitModule(String name, int flags, String version)
    {
        stringBuilder.setLength(0);
        stringBuilder.append("{\n");
        stringBuilder.append("ModuleVisitor moduleVisitor = classWriter.visitModule(");
        appendConstant(name);
        stringBuilder.append(", ");
        appendAccessFlags(flags | 0x200000);
        stringBuilder.append(", ");
        appendConstant(version);
        stringBuilder.append(");\n\n");
        text.add(stringBuilder.toString());
        ASMifier asmifier = createASMifier("moduleVisitor", 0);
        text.add(asmifier.getText());
        text.add("}\n");
        return asmifier;
    }

    public void visitNestHost(String nestHost)
    {
        stringBuilder.setLength(0);
        stringBuilder.append("classWriter.visitNestHost(");
        appendConstant(nestHost);
        stringBuilder.append(");\n\n");
        text.add(stringBuilder.toString());
    }

    public void visitOuterClass(String owner, String name, String descriptor)
    {
        stringBuilder.setLength(0);
        stringBuilder.append("classWriter.visitOuterClass(");
        appendConstant(owner);
        stringBuilder.append(", ");
        appendConstant(name);
        stringBuilder.append(", ");
        appendConstant(descriptor);
        stringBuilder.append(");\n\n");
        text.add(stringBuilder.toString());
    }

    public ASMifier visitClassAnnotation(String descriptor, boolean visible)
    {
        return visitAnnotation(descriptor, visible);
    }

    public ASMifier visitClassTypeAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        return visitTypeAnnotation(typeRef, typePath, descriptor, visible);
    }

    public void visitClassAttribute(Attribute attribute)
    {
        visitAttribute(attribute);
    }

    public void visitNestMember(String nestMember)
    {
        stringBuilder.setLength(0);
        stringBuilder.append("classWriter.visitNestMember(");
        appendConstant(nestMember);
        stringBuilder.append(");\n\n");
        text.add(stringBuilder.toString());
    }

    public void visitPermittedSubclass(String permittedSubclass)
    {
        stringBuilder.setLength(0);
        stringBuilder.append("classWriter.visitPermittedSubclass(");
        appendConstant(permittedSubclass);
        stringBuilder.append(");\n\n");
        text.add(stringBuilder.toString());
    }

    public void visitInnerClass(String name, String outerName, String innerName, int access)
    {
        stringBuilder.setLength(0);
        stringBuilder.append("classWriter.visitInnerClass(");
        appendConstant(name);
        stringBuilder.append(", ");
        appendConstant(outerName);
        stringBuilder.append(", ");
        appendConstant(innerName);
        stringBuilder.append(", ");
        appendAccessFlags(access | 0x100000);
        stringBuilder.append(");\n\n");
        text.add(stringBuilder.toString());
    }

    public ASMifier visitRecordComponent(String name, String descriptor, String signature)
    {
        stringBuilder.setLength(0);
        stringBuilder.append("{\n");
        stringBuilder.append("recordComponentVisitor = classWriter.visitRecordComponent(");
        appendConstant(name);
        stringBuilder.append(", ");
        appendConstant(descriptor);
        stringBuilder.append(", ");
        appendConstant(signature);
        stringBuilder.append(");\n");
        text.add(stringBuilder.toString());
        ASMifier asmifier = createASMifier("recordComponentVisitor", 0);
        text.add(asmifier.getText());
        text.add("}\n");
        return asmifier;
    }

    public ASMifier visitField(int access, String name, String descriptor, String signature, Object value)
    {
        stringBuilder.setLength(0);
        stringBuilder.append("{\n");
        stringBuilder.append("fieldVisitor = classWriter.visitField(");
        appendAccessFlags(access | 0x80000);
        stringBuilder.append(", ");
        appendConstant(name);
        stringBuilder.append(", ");
        appendConstant(descriptor);
        stringBuilder.append(", ");
        appendConstant(signature);
        stringBuilder.append(", ");
        appendConstant(value);
        stringBuilder.append(");\n");
        text.add(stringBuilder.toString());
        ASMifier asmifier = createASMifier("fieldVisitor", 0);
        text.add(asmifier.getText());
        text.add("}\n");
        return asmifier;
    }

    public ASMifier visitMethod(int access, String name, String descriptor, String signature, String exceptions[])
    {
        stringBuilder.setLength(0);
        stringBuilder.append("{\n");
        stringBuilder.append("methodVisitor = classWriter.visitMethod(");
        appendAccessFlags(access);
        stringBuilder.append(", ");
        appendConstant(name);
        stringBuilder.append(", ");
        appendConstant(descriptor);
        stringBuilder.append(", ");
        appendConstant(signature);
        stringBuilder.append(", ");
        if(exceptions != null && exceptions.length > 0)
        {
            stringBuilder.append("new String[] {");
            for(int i = 0; i < exceptions.length; i++)
            {
                stringBuilder.append(i != 0 ? ", " : " ");
                appendConstant(exceptions[i]);
            }

            stringBuilder.append(" }");
        } else
        {
            stringBuilder.append("null");
        }
        stringBuilder.append(");\n");
        text.add(stringBuilder.toString());
        ASMifier asmifier = createASMifier("methodVisitor", 0);
        text.add(asmifier.getText());
        text.add("}\n");
        return asmifier;
    }

    public void visitClassEnd()
    {
        text.add("classWriter.visitEnd();\n\n");
        text.add("return classWriter.toByteArray();\n");
        text.add("}\n");
        text.add("}\n");
    }

    public void visitMainClass(String mainClass)
    {
        stringBuilder.setLength(0);
        stringBuilder.append("moduleVisitor.visitMainClass(");
        appendConstant(mainClass);
        stringBuilder.append(");\n");
        text.add(stringBuilder.toString());
    }

    public void visitPackage(String packaze)
    {
        stringBuilder.setLength(0);
        stringBuilder.append("moduleVisitor.visitPackage(");
        appendConstant(packaze);
        stringBuilder.append(");\n");
        text.add(stringBuilder.toString());
    }

    public void visitRequire(String module, int access, String version)
    {
        stringBuilder.setLength(0);
        stringBuilder.append("moduleVisitor.visitRequire(");
        appendConstant(module);
        stringBuilder.append(", ");
        appendAccessFlags(access | 0x200000);
        stringBuilder.append(", ");
        appendConstant(version);
        stringBuilder.append(");\n");
        text.add(stringBuilder.toString());
    }

    public transient void visitExport(String packaze, int access, String modules[])
    {
        visitExportOrOpen("moduleVisitor.visitExport(", packaze, access, modules);
    }

    public transient void visitOpen(String packaze, int access, String modules[])
    {
        visitExportOrOpen("moduleVisitor.visitOpen(", packaze, access, modules);
    }

    private transient void visitExportOrOpen(String visitMethod, String packaze, int access, String modules[])
    {
        stringBuilder.setLength(0);
        stringBuilder.append(visitMethod);
        appendConstant(packaze);
        stringBuilder.append(", ");
        appendAccessFlags(access | 0x200000);
        if(modules != null && modules.length > 0)
        {
            stringBuilder.append(", new String[] {");
            for(int i = 0; i < modules.length; i++)
            {
                stringBuilder.append(i != 0 ? ", " : " ");
                appendConstant(modules[i]);
            }

            stringBuilder.append(" }");
        }
        stringBuilder.append(");\n");
        text.add(stringBuilder.toString());
    }

    public void visitUse(String service)
    {
        stringBuilder.setLength(0);
        stringBuilder.append("moduleVisitor.visitUse(");
        appendConstant(service);
        stringBuilder.append(");\n");
        text.add(stringBuilder.toString());
    }

    public transient void visitProvide(String service, String providers[])
    {
        stringBuilder.setLength(0);
        stringBuilder.append("moduleVisitor.visitProvide(");
        appendConstant(service);
        stringBuilder.append(",  new String[] {");
        for(int i = 0; i < providers.length; i++)
        {
            stringBuilder.append(i != 0 ? ", " : " ");
            appendConstant(providers[i]);
        }

        stringBuilder.append(" });\n");
        text.add(stringBuilder.toString());
    }

    public void visitModuleEnd()
    {
        text.add("moduleVisitor.visitEnd();\n");
    }

    public void visit(String name, Object value)
    {
        stringBuilder.setLength(0);
        stringBuilder.append("annotationVisitor").append(id).append(".visit(");
        appendConstant(name);
        stringBuilder.append(", ");
        appendConstant(value);
        stringBuilder.append(");\n");
        text.add(stringBuilder.toString());
    }

    public void visitEnum(String name, String descriptor, String value)
    {
        stringBuilder.setLength(0);
        stringBuilder.append("annotationVisitor").append(id).append(".visitEnum(");
        appendConstant(name);
        stringBuilder.append(", ");
        appendConstant(descriptor);
        stringBuilder.append(", ");
        appendConstant(value);
        stringBuilder.append(");\n");
        text.add(stringBuilder.toString());
    }

    public ASMifier visitAnnotation(String name, String descriptor)
    {
        stringBuilder.setLength(0);
        stringBuilder.append("{\n").append("AnnotationVisitor annotationVisitor").append(id + 1).append(" = annotationVisitor");
        stringBuilder.append(id).append(".visitAnnotation(");
        appendConstant(name);
        stringBuilder.append(", ");
        appendConstant(descriptor);
        stringBuilder.append(");\n");
        text.add(stringBuilder.toString());
        ASMifier asmifier = createASMifier("annotationVisitor", id + 1);
        text.add(asmifier.getText());
        text.add("}\n");
        return asmifier;
    }

    public ASMifier visitArray(String name)
    {
        stringBuilder.setLength(0);
        stringBuilder.append("{\n");
        stringBuilder.append("AnnotationVisitor annotationVisitor").append(id + 1).append(" = annotationVisitor");
        stringBuilder.append(id).append(".visitArray(");
        appendConstant(name);
        stringBuilder.append(");\n");
        text.add(stringBuilder.toString());
        ASMifier asmifier = createASMifier("annotationVisitor", id + 1);
        text.add(asmifier.getText());
        text.add("}\n");
        return asmifier;
    }

    public void visitAnnotationEnd()
    {
        stringBuilder.setLength(0);
        stringBuilder.append("annotationVisitor").append(id).append(".visitEnd();\n");
        text.add(stringBuilder.toString());
    }

    public ASMifier visitRecordComponentAnnotation(String descriptor, boolean visible)
    {
        return visitAnnotation(descriptor, visible);
    }

    public ASMifier visitRecordComponentTypeAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        return visitTypeAnnotation(typeRef, typePath, descriptor, visible);
    }

    public void visitRecordComponentAttribute(Attribute attribute)
    {
        visitAttribute(attribute);
    }

    public void visitRecordComponentEnd()
    {
        visitMemberEnd();
    }

    public ASMifier visitFieldAnnotation(String descriptor, boolean visible)
    {
        return visitAnnotation(descriptor, visible);
    }

    public ASMifier visitFieldTypeAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        return visitTypeAnnotation(typeRef, typePath, descriptor, visible);
    }

    public void visitFieldAttribute(Attribute attribute)
    {
        visitAttribute(attribute);
    }

    public void visitFieldEnd()
    {
        visitMemberEnd();
    }

    public void visitParameter(String parameterName, int access)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(name).append(".visitParameter(");
        appendString(stringBuilder, parameterName);
        stringBuilder.append(", ");
        appendAccessFlags(access);
        text.add(stringBuilder.append(");\n").toString());
    }

    public ASMifier visitAnnotationDefault()
    {
        stringBuilder.setLength(0);
        stringBuilder.append("{\n").append("annotationVisitor0 = ").append(name).append(".visitAnnotationDefault();\n");
        text.add(stringBuilder.toString());
        ASMifier asmifier = createASMifier("annotationVisitor", 0);
        text.add(asmifier.getText());
        text.add("}\n");
        return asmifier;
    }

    public ASMifier visitMethodAnnotation(String descriptor, boolean visible)
    {
        return visitAnnotation(descriptor, visible);
    }

    public ASMifier visitMethodTypeAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        return visitTypeAnnotation(typeRef, typePath, descriptor, visible);
    }

    public ASMifier visitAnnotableParameterCount(int parameterCount, boolean visible)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(name).append(".visitAnnotableParameterCount(").append(parameterCount).append(", ").append(visible).append(");\n");
        text.add(stringBuilder.toString());
        return this;
    }

    public ASMifier visitParameterAnnotation(int parameter, String descriptor, boolean visible)
    {
        stringBuilder.setLength(0);
        stringBuilder.append("{\n").append("annotationVisitor0 = ").append(name).append(".visitParameterAnnotation(").append(parameter).append(", ");
        appendConstant(descriptor);
        stringBuilder.append(", ").append(visible).append(");\n");
        text.add(stringBuilder.toString());
        ASMifier asmifier = createASMifier("annotationVisitor", 0);
        text.add(asmifier.getText());
        text.add("}\n");
        return asmifier;
    }

    public void visitMethodAttribute(Attribute attribute)
    {
        visitAttribute(attribute);
    }

    public void visitCode()
    {
        text.add((new StringBuilder()).append(name).append(".visitCode();\n").toString());
    }

    public void visitFrame(int type, int numLocal, Object local[], int numStack, Object stack[])
    {
        stringBuilder.setLength(0);
        switch(type)
        {
        case -1: 
        case 0: // '\0'
            declareFrameTypes(numLocal, local);
            declareFrameTypes(numStack, stack);
            if(type == -1)
                stringBuilder.append(name).append(".visitFrame(Opcodes.F_NEW, ");
            else
                stringBuilder.append(name).append(".visitFrame(Opcodes.F_FULL, ");
            stringBuilder.append(numLocal).append(", new Object[] {");
            appendFrameTypes(numLocal, local);
            stringBuilder.append("}, ").append(numStack).append(", new Object[] {");
            appendFrameTypes(numStack, stack);
            stringBuilder.append('}');
            break;

        case 1: // '\001'
            declareFrameTypes(numLocal, local);
            stringBuilder.append(name).append(".visitFrame(Opcodes.F_APPEND,").append(numLocal).append(", new Object[] {");
            appendFrameTypes(numLocal, local);
            stringBuilder.append("}, 0, null");
            break;

        case 2: // '\002'
            stringBuilder.append(name).append(".visitFrame(Opcodes.F_CHOP,").append(numLocal).append(", null, 0, null");
            break;

        case 3: // '\003'
            stringBuilder.append(name).append(".visitFrame(Opcodes.F_SAME, 0, null, 0, null");
            break;

        case 4: // '\004'
            declareFrameTypes(1, stack);
            stringBuilder.append(name).append(".visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {");
            appendFrameTypes(1, stack);
            stringBuilder.append('}');
            break;

        default:
            throw new IllegalArgumentException();
        }
        stringBuilder.append(");\n");
        text.add(stringBuilder.toString());
    }

    public void visitInsn(int opcode)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(name).append(".visitInsn(").append(OPCODES[opcode]).append(");\n");
        text.add(stringBuilder.toString());
    }

    public void visitIntInsn(int opcode, int operand)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(name).append(".visitIntInsn(").append(OPCODES[opcode]).append(", ").append(opcode != 188 ? Integer.toString(operand) : TYPES[operand]).append(");\n");
        text.add(stringBuilder.toString());
    }

    public void visitVarInsn(int opcode, int varIndex)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(name).append(".visitVarInsn(").append(OPCODES[opcode]).append(", ").append(varIndex).append(");\n");
        text.add(stringBuilder.toString());
    }

    public void visitTypeInsn(int opcode, String type)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(name).append(".visitTypeInsn(").append(OPCODES[opcode]).append(", ");
        appendConstant(type);
        stringBuilder.append(");\n");
        text.add(stringBuilder.toString());
    }

    public void visitFieldInsn(int opcode, String owner, String name, String descriptor)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(this.name).append(".visitFieldInsn(").append(OPCODES[opcode]).append(", ");
        appendConstant(owner);
        stringBuilder.append(", ");
        appendConstant(name);
        stringBuilder.append(", ");
        appendConstant(descriptor);
        stringBuilder.append(");\n");
        text.add(stringBuilder.toString());
    }

    public void visitMethodInsn(int opcode, String owner, String name, String descriptor, boolean isInterface)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(this.name).append(".visitMethodInsn(").append(OPCODES[opcode]).append(", ");
        appendConstant(owner);
        stringBuilder.append(", ");
        appendConstant(name);
        stringBuilder.append(", ");
        appendConstant(descriptor);
        stringBuilder.append(", ");
        stringBuilder.append(isInterface ? "true" : "false");
        stringBuilder.append(");\n");
        text.add(stringBuilder.toString());
    }

    public transient void visitInvokeDynamicInsn(String name, String descriptor, Handle bootstrapMethodHandle, Object bootstrapMethodArguments[])
    {
        stringBuilder.setLength(0);
        stringBuilder.append(this.name).append(".visitInvokeDynamicInsn(");
        appendConstant(name);
        stringBuilder.append(", ");
        appendConstant(descriptor);
        stringBuilder.append(", ");
        appendConstant(bootstrapMethodHandle);
        stringBuilder.append(", new Object[]{");
        for(int i = 0; i < bootstrapMethodArguments.length; i++)
        {
            appendConstant(bootstrapMethodArguments[i]);
            if(i != bootstrapMethodArguments.length - 1)
                stringBuilder.append(", ");
        }

        stringBuilder.append("});\n");
        text.add(stringBuilder.toString());
    }

    public void visitJumpInsn(int opcode, Label label)
    {
        stringBuilder.setLength(0);
        declareLabel(label);
        stringBuilder.append(name).append(".visitJumpInsn(").append(OPCODES[opcode]).append(", ");
        appendLabel(label);
        stringBuilder.append(");\n");
        text.add(stringBuilder.toString());
    }

    public void visitLabel(Label label)
    {
        stringBuilder.setLength(0);
        declareLabel(label);
        stringBuilder.append(name).append(".visitLabel(");
        appendLabel(label);
        stringBuilder.append(");\n");
        text.add(stringBuilder.toString());
    }

    public void visitLdcInsn(Object value)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(name).append(".visitLdcInsn(");
        appendConstant(value);
        stringBuilder.append(");\n");
        text.add(stringBuilder.toString());
    }

    public void visitIincInsn(int varIndex, int increment)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(name).append(".visitIincInsn(").append(varIndex).append(", ").append(increment).append(");\n");
        text.add(stringBuilder.toString());
    }

    public transient void visitTableSwitchInsn(int min, int max, Label dflt, Label labels[])
    {
        stringBuilder.setLength(0);
        Label alabel[] = labels;
        int j = alabel.length;
        for(int k = 0; k < j; k++)
        {
            Label label = alabel[k];
            declareLabel(label);
        }

        declareLabel(dflt);
        stringBuilder.append(name).append(".visitTableSwitchInsn(").append(min).append(", ").append(max).append(", ");
        appendLabel(dflt);
        stringBuilder.append(", new Label[] {");
        for(int i = 0; i < labels.length; i++)
        {
            stringBuilder.append(i != 0 ? ", " : " ");
            appendLabel(labels[i]);
        }

        stringBuilder.append(" });\n");
        text.add(stringBuilder.toString());
    }

    public void visitLookupSwitchInsn(Label dflt, int keys[], Label labels[])
    {
        stringBuilder.setLength(0);
        Label alabel[] = labels;
        int j = alabel.length;
        for(int k = 0; k < j; k++)
        {
            Label label = alabel[k];
            declareLabel(label);
        }

        declareLabel(dflt);
        stringBuilder.append(name).append(".visitLookupSwitchInsn(");
        appendLabel(dflt);
        stringBuilder.append(", new int[] {");
        for(int i = 0; i < keys.length; i++)
            stringBuilder.append(i != 0 ? ", " : " ").append(keys[i]);

        stringBuilder.append(" }, new Label[] {");
        for(int i = 0; i < labels.length; i++)
        {
            stringBuilder.append(i != 0 ? ", " : " ");
            appendLabel(labels[i]);
        }

        stringBuilder.append(" });\n");
        text.add(stringBuilder.toString());
    }

    public void visitMultiANewArrayInsn(String descriptor, int numDimensions)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(name).append(".visitMultiANewArrayInsn(");
        appendConstant(descriptor);
        stringBuilder.append(", ").append(numDimensions).append(");\n");
        text.add(stringBuilder.toString());
    }

    public ASMifier visitInsnAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        return visitTypeAnnotation("visitInsnAnnotation", typeRef, typePath, descriptor, visible);
    }

    public void visitTryCatchBlock(Label start, Label end, Label handler, String type)
    {
        stringBuilder.setLength(0);
        declareLabel(start);
        declareLabel(end);
        declareLabel(handler);
        stringBuilder.append(name).append(".visitTryCatchBlock(");
        appendLabel(start);
        stringBuilder.append(", ");
        appendLabel(end);
        stringBuilder.append(", ");
        appendLabel(handler);
        stringBuilder.append(", ");
        appendConstant(type);
        stringBuilder.append(");\n");
        text.add(stringBuilder.toString());
    }

    public ASMifier visitTryCatchAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        return visitTypeAnnotation("visitTryCatchAnnotation", typeRef, typePath, descriptor, visible);
    }

    public void visitLocalVariable(String name, String descriptor, String signature, Label start, Label end, int index)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(this.name).append(".visitLocalVariable(");
        appendConstant(name);
        stringBuilder.append(", ");
        appendConstant(descriptor);
        stringBuilder.append(", ");
        appendConstant(signature);
        stringBuilder.append(", ");
        appendLabel(start);
        stringBuilder.append(", ");
        appendLabel(end);
        stringBuilder.append(", ").append(index).append(");\n");
        text.add(stringBuilder.toString());
    }

    public Printer visitLocalVariableAnnotation(int typeRef, TypePath typePath, Label start[], Label end[], int index[], String descriptor, boolean visible)
    {
        stringBuilder.setLength(0);
        stringBuilder.append("{\n").append("annotationVisitor0 = ").append(name).append(".visitLocalVariableAnnotation(").append(typeRef);
        if(typePath == null)
            stringBuilder.append(", null, ");
        else
            stringBuilder.append(", TypePath.fromString(\"").append(typePath).append("\"), ");
        stringBuilder.append("new Label[] {");
        for(int i = 0; i < start.length; i++)
        {
            stringBuilder.append(i != 0 ? ", " : " ");
            appendLabel(start[i]);
        }

        stringBuilder.append(" }, new Label[] {");
        for(int i = 0; i < end.length; i++)
        {
            stringBuilder.append(i != 0 ? ", " : " ");
            appendLabel(end[i]);
        }

        stringBuilder.append(" }, new int[] {");
        for(int i = 0; i < index.length; i++)
            stringBuilder.append(i != 0 ? ", " : " ").append(index[i]);

        stringBuilder.append(" }, ");
        appendConstant(descriptor);
        stringBuilder.append(", ").append(visible).append(");\n");
        text.add(stringBuilder.toString());
        ASMifier asmifier = createASMifier("annotationVisitor", 0);
        text.add(asmifier.getText());
        text.add("}\n");
        return asmifier;
    }

    public void visitLineNumber(int line, Label start)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(name).append(".visitLineNumber(").append(line).append(", ");
        appendLabel(start);
        stringBuilder.append(");\n");
        text.add(stringBuilder.toString());
    }

    public void visitMaxs(int maxStack, int maxLocals)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(name).append(".visitMaxs(").append(maxStack).append(", ").append(maxLocals).append(");\n");
        text.add(stringBuilder.toString());
    }

    public void visitMethodEnd()
    {
        visitMemberEnd();
    }

    public ASMifier visitAnnotation(String descriptor, boolean visible)
    {
        stringBuilder.setLength(0);
        stringBuilder.append("{\n").append("annotationVisitor0 = ").append(name).append(".visitAnnotation(");
        appendConstant(descriptor);
        stringBuilder.append(", ").append(visible).append(");\n");
        text.add(stringBuilder.toString());
        ASMifier asmifier = createASMifier("annotationVisitor", 0);
        text.add(asmifier.getText());
        text.add("}\n");
        return asmifier;
    }

    public ASMifier visitTypeAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        return visitTypeAnnotation("visitTypeAnnotation", typeRef, typePath, descriptor, visible);
    }

    public ASMifier visitTypeAnnotation(String method, int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        stringBuilder.setLength(0);
        stringBuilder.append("{\n").append("annotationVisitor0 = ").append(name).append('.').append(method).append('(').append(typeRef);
        if(typePath == null)
            stringBuilder.append(", null, ");
        else
            stringBuilder.append(", TypePath.fromString(\"").append(typePath).append("\"), ");
        appendConstant(descriptor);
        stringBuilder.append(", ").append(visible).append(");\n");
        text.add(stringBuilder.toString());
        ASMifier asmifier = createASMifier("annotationVisitor", 0);
        text.add(asmifier.getText());
        text.add("}\n");
        return asmifier;
    }

    public void visitAttribute(Attribute attribute)
    {
        stringBuilder.setLength(0);
        stringBuilder.append("// ATTRIBUTE ").append(attribute.type).append('\n');
        if(attribute instanceof ASMifierSupport)
        {
            if(labelNames == null)
                labelNames = new HashMap();
            stringBuilder.append("{\n");
            ((ASMifierSupport)attribute).asmify(stringBuilder, "attribute", labelNames);
            stringBuilder.append(name).append(".visitAttribute(attribute);\n");
            stringBuilder.append("}\n");
        }
        text.add(stringBuilder.toString());
    }

    private void visitMemberEnd()
    {
        stringBuilder.setLength(0);
        stringBuilder.append(name).append(".visitEnd();\n");
        text.add(stringBuilder.toString());
    }

    protected ASMifier createASMifier(String visitorVariableName, int annotationVisitorId)
    {
        return new ASMifier(api, visitorVariableName, annotationVisitorId);
    }

    private void appendAccessFlags(int accessFlags)
    {
        boolean isEmpty = true;
        if((accessFlags & 1) != 0)
        {
            stringBuilder.append("ACC_PUBLIC");
            isEmpty = false;
        }
        if((accessFlags & 2) != 0)
        {
            stringBuilder.append("ACC_PRIVATE");
            isEmpty = false;
        }
        if((accessFlags & 4) != 0)
        {
            stringBuilder.append("ACC_PROTECTED");
            isEmpty = false;
        }
        if((accessFlags & 0x10) != 0)
        {
            if(!isEmpty)
                stringBuilder.append(" | ");
            stringBuilder.append("ACC_FINAL");
            isEmpty = false;
        }
        if((accessFlags & 8) != 0)
        {
            if(!isEmpty)
                stringBuilder.append(" | ");
            stringBuilder.append("ACC_STATIC");
            isEmpty = false;
        }
        if((accessFlags & 0x20) != 0)
        {
            if(!isEmpty)
                stringBuilder.append(" | ");
            if((accessFlags & 0x40000) == 0)
            {
                if((accessFlags & 0x200000) == 0)
                    stringBuilder.append("ACC_SYNCHRONIZED");
                else
                    stringBuilder.append("ACC_TRANSITIVE");
            } else
            {
                stringBuilder.append("ACC_SUPER");
            }
            isEmpty = false;
        }
        if((accessFlags & 0x40) != 0)
        {
            if(!isEmpty)
                stringBuilder.append(" | ");
            if((accessFlags & 0x80000) == 0)
            {
                if((accessFlags & 0x200000) == 0)
                    stringBuilder.append("ACC_BRIDGE");
                else
                    stringBuilder.append("ACC_STATIC_PHASE");
            } else
            {
                stringBuilder.append("ACC_VOLATILE");
            }
            isEmpty = false;
        }
        if((accessFlags & 0x80) != 0 && (accessFlags & 0xc0000) == 0)
        {
            if(!isEmpty)
                stringBuilder.append(" | ");
            stringBuilder.append("ACC_VARARGS");
            isEmpty = false;
        }
        if((accessFlags & 0x80) != 0 && (accessFlags & 0x80000) != 0)
        {
            if(!isEmpty)
                stringBuilder.append(" | ");
            stringBuilder.append("ACC_TRANSIENT");
            isEmpty = false;
        }
        if((accessFlags & 0x100) != 0 && (accessFlags & 0xc0000) == 0)
        {
            if(!isEmpty)
                stringBuilder.append(" | ");
            stringBuilder.append("ACC_NATIVE");
            isEmpty = false;
        }
        if((accessFlags & 0x4000) != 0 && (accessFlags & 0x1c0000) != 0)
        {
            if(!isEmpty)
                stringBuilder.append(" | ");
            stringBuilder.append("ACC_ENUM");
            isEmpty = false;
        }
        if((accessFlags & 0x2000) != 0 && (accessFlags & 0x140000) != 0)
        {
            if(!isEmpty)
                stringBuilder.append(" | ");
            stringBuilder.append("ACC_ANNOTATION");
            isEmpty = false;
        }
        if((accessFlags & 0x400) != 0)
        {
            if(!isEmpty)
                stringBuilder.append(" | ");
            stringBuilder.append("ACC_ABSTRACT");
            isEmpty = false;
        }
        if((accessFlags & 0x200) != 0)
        {
            if(!isEmpty)
                stringBuilder.append(" | ");
            stringBuilder.append("ACC_INTERFACE");
            isEmpty = false;
        }
        if((accessFlags & 0x800) != 0)
        {
            if(!isEmpty)
                stringBuilder.append(" | ");
            stringBuilder.append("ACC_STRICT");
            isEmpty = false;
        }
        if((accessFlags & 0x1000) != 0)
        {
            if(!isEmpty)
                stringBuilder.append(" | ");
            stringBuilder.append("ACC_SYNTHETIC");
            isEmpty = false;
        }
        if((accessFlags & 0x20000) != 0)
        {
            if(!isEmpty)
                stringBuilder.append(" | ");
            stringBuilder.append("ACC_DEPRECATED");
            isEmpty = false;
        }
        if((accessFlags & 0x10000) != 0)
        {
            if(!isEmpty)
                stringBuilder.append(" | ");
            stringBuilder.append("ACC_RECORD");
            isEmpty = false;
        }
        if((accessFlags & 0x8000) != 0)
        {
            if(!isEmpty)
                stringBuilder.append(" | ");
            if((accessFlags & 0x40000) == 0)
                stringBuilder.append("ACC_MANDATED");
            else
                stringBuilder.append("ACC_MODULE");
            isEmpty = false;
        }
        if(isEmpty)
            stringBuilder.append('0');
    }

    protected void appendConstant(Object value)
    {
        if(value == null)
            stringBuilder.append("null");
        else
        if(value instanceof String)
            appendString(stringBuilder, (String)value);
        else
        if(value instanceof Type)
        {
            stringBuilder.append("Type.getType(\"");
            stringBuilder.append(((Type)value).getDescriptor());
            stringBuilder.append("\")");
        } else
        if(value instanceof Handle)
        {
            stringBuilder.append("new Handle(");
            Handle handle = (Handle)value;
            stringBuilder.append("Opcodes.").append(HANDLE_TAG[handle.getTag()]).append(", \"");
            stringBuilder.append(handle.getOwner()).append("\", \"");
            stringBuilder.append(handle.getName()).append("\", \"");
            stringBuilder.append(handle.getDesc()).append("\", ");
            stringBuilder.append(handle.isInterface()).append(')');
        } else
        if(value instanceof ConstantDynamic)
        {
            stringBuilder.append("new ConstantDynamic(\"");
            ConstantDynamic constantDynamic = (ConstantDynamic)value;
            stringBuilder.append(constantDynamic.getName()).append("\", \"");
            stringBuilder.append(constantDynamic.getDescriptor()).append("\", ");
            appendConstant(constantDynamic.getBootstrapMethod());
            stringBuilder.append(", new Object[] {");
            int bootstrapMethodArgumentCount = constantDynamic.getBootstrapMethodArgumentCount();
            for(int i = 0; i < bootstrapMethodArgumentCount; i++)
            {
                appendConstant(constantDynamic.getBootstrapMethodArgument(i));
                if(i != bootstrapMethodArgumentCount - 1)
                    stringBuilder.append(", ");
            }

            stringBuilder.append("})");
        } else
        if(value instanceof Byte)
            stringBuilder.append("new Byte((byte)").append(value).append(')');
        else
        if(value instanceof Boolean)
            stringBuilder.append(((Boolean)value).booleanValue() ? "Boolean.TRUE" : "Boolean.FALSE");
        else
        if(value instanceof Short)
            stringBuilder.append("new Short((short)").append(value).append(')');
        else
        if(value instanceof Character)
            stringBuilder.append("new Character((char)").append(((Character)value).charValue()).append(')');
        else
        if(value instanceof Integer)
            stringBuilder.append("new Integer(").append(value).append(')');
        else
        if(value instanceof Float)
            stringBuilder.append("new Float(\"").append(value).append("\")");
        else
        if(value instanceof Long)
            stringBuilder.append("new Long(").append(value).append("L)");
        else
        if(value instanceof Double)
            stringBuilder.append("new Double(\"").append(value).append("\")");
        else
        if(value instanceof byte[])
        {
            byte byteArray[] = (byte[])value;
            stringBuilder.append("new byte[] {");
            for(int i = 0; i < byteArray.length; i++)
                stringBuilder.append(i != 0 ? "," : "").append(byteArray[i]);

            stringBuilder.append('}');
        } else
        if(value instanceof boolean[])
        {
            boolean booleanArray[] = (boolean[])value;
            stringBuilder.append("new boolean[] {");
            for(int i = 0; i < booleanArray.length; i++)
                stringBuilder.append(i != 0 ? "," : "").append(booleanArray[i]);

            stringBuilder.append('}');
        } else
        if(value instanceof short[])
        {
            short shortArray[] = (short[])value;
            stringBuilder.append("new short[] {");
            for(int i = 0; i < shortArray.length; i++)
                stringBuilder.append(i != 0 ? "," : "").append("(short)").append(shortArray[i]);

            stringBuilder.append('}');
        } else
        if(value instanceof char[])
        {
            char charArray[] = (char[])value;
            stringBuilder.append("new char[] {");
            for(int i = 0; i < charArray.length; i++)
                stringBuilder.append(i != 0 ? "," : "").append("(char)").append(charArray[i]);

            stringBuilder.append('}');
        } else
        if(value instanceof int[])
        {
            int intArray[] = (int[])value;
            stringBuilder.append("new int[] {");
            for(int i = 0; i < intArray.length; i++)
                stringBuilder.append(i != 0 ? "," : "").append(intArray[i]);

            stringBuilder.append('}');
        } else
        if(value instanceof long[])
        {
            long longArray[] = (long[])value;
            stringBuilder.append("new long[] {");
            for(int i = 0; i < longArray.length; i++)
                stringBuilder.append(i != 0 ? "," : "").append(longArray[i]).append('L');

            stringBuilder.append('}');
        } else
        if(value instanceof float[])
        {
            float floatArray[] = (float[])value;
            stringBuilder.append("new float[] {");
            for(int i = 0; i < floatArray.length; i++)
                stringBuilder.append(i != 0 ? "," : "").append(floatArray[i]).append('f');

            stringBuilder.append('}');
        } else
        if(value instanceof double[])
        {
            double doubleArray[] = (double[])value;
            stringBuilder.append("new double[] {");
            for(int i = 0; i < doubleArray.length; i++)
                stringBuilder.append(i != 0 ? "," : "").append(doubleArray[i]).append('d');

            stringBuilder.append('}');
        }
    }

    private void declareFrameTypes(int numTypes, Object frameTypes[])
    {
        for(int i = 0; i < numTypes; i++)
            if(frameTypes[i] instanceof Label)
                declareLabel((Label)frameTypes[i]);

    }

    private void appendFrameTypes(int numTypes, Object frameTypes[])
    {
        for(int i = 0; i < numTypes; i++)
        {
            if(i > 0)
                stringBuilder.append(", ");
            if(frameTypes[i] instanceof String)
            {
                appendConstant(frameTypes[i]);
                continue;
            }
            if(frameTypes[i] instanceof Integer)
                stringBuilder.append((String)FRAME_TYPES.get(((Integer)frameTypes[i]).intValue()));
            else
                appendLabel((Label)frameTypes[i]);
        }

    }

    protected void declareLabel(Label label)
    {
        if(labelNames == null)
            labelNames = new HashMap();
        String labelName = (String)labelNames.get(label);
        if(labelName == null)
        {
            labelName = (new StringBuilder()).append("label").append(labelNames.size()).toString();
            labelNames.put(label, labelName);
            stringBuilder.append("Label ").append(labelName).append(" = new Label();\n");
        }
    }

    protected void appendLabel(Label label)
    {
        stringBuilder.append((String)labelNames.get(label));
    }

    public volatile Printer visitTryCatchAnnotation(int i, TypePath typepath, String s, boolean flag)
    {
        return visitTryCatchAnnotation(i, typepath, s, flag);
    }

    public volatile Printer visitInsnAnnotation(int i, TypePath typepath, String s, boolean flag)
    {
        return visitInsnAnnotation(i, typepath, s, flag);
    }

    public volatile Printer visitParameterAnnotation(int i, String s, boolean flag)
    {
        return visitParameterAnnotation(i, s, flag);
    }

    public volatile Printer visitAnnotableParameterCount(int i, boolean flag)
    {
        return visitAnnotableParameterCount(i, flag);
    }

    public volatile Printer visitMethodTypeAnnotation(int i, TypePath typepath, String s, boolean flag)
    {
        return visitMethodTypeAnnotation(i, typepath, s, flag);
    }

    public volatile Printer visitMethodAnnotation(String s, boolean flag)
    {
        return visitMethodAnnotation(s, flag);
    }

    public volatile Printer visitAnnotationDefault()
    {
        return visitAnnotationDefault();
    }

    public volatile Printer visitFieldTypeAnnotation(int i, TypePath typepath, String s, boolean flag)
    {
        return visitFieldTypeAnnotation(i, typepath, s, flag);
    }

    public volatile Printer visitFieldAnnotation(String s, boolean flag)
    {
        return visitFieldAnnotation(s, flag);
    }

    public volatile Printer visitRecordComponentTypeAnnotation(int i, TypePath typepath, String s, boolean flag)
    {
        return visitRecordComponentTypeAnnotation(i, typepath, s, flag);
    }

    public volatile Printer visitRecordComponentAnnotation(String s, boolean flag)
    {
        return visitRecordComponentAnnotation(s, flag);
    }

    public volatile Printer visitArray(String s)
    {
        return visitArray(s);
    }

    public volatile Printer visitAnnotation(String s, String s1)
    {
        return visitAnnotation(s, s1);
    }

    public volatile Printer visitMethod(int i, String s, String s1, String s2, String as[])
    {
        return visitMethod(i, s, s1, s2, as);
    }

    public volatile Printer visitField(int i, String s, String s1, String s2, Object obj)
    {
        return visitField(i, s, s1, s2, obj);
    }

    public volatile Printer visitRecordComponent(String s, String s1, String s2)
    {
        return visitRecordComponent(s, s1, s2);
    }

    public volatile Printer visitClassTypeAnnotation(int i, TypePath typepath, String s, boolean flag)
    {
        return visitClassTypeAnnotation(i, typepath, s, flag);
    }

    public volatile Printer visitClassAnnotation(String s, boolean flag)
    {
        return visitClassAnnotation(s, flag);
    }

    private static final String USAGE = "Prints the ASM code to generate the given class.\nUsage: ASMifier [-nodebug] <fully qualified class name or class file name>";
    private static final int ACCESS_CLASS = 0x40000;
    private static final int ACCESS_FIELD = 0x80000;
    private static final int ACCESS_INNER = 0x100000;
    private static final int ACCESS_MODULE = 0x200000;
    private static final String ANNOTATION_VISITOR = "annotationVisitor";
    private static final String ANNOTATION_VISITOR0 = "annotationVisitor0 = ";
    private static final String COMMA = "\", \"";
    private static final String END_ARRAY = " });\n";
    private static final String END_PARAMETERS = ");\n\n";
    private static final String NEW_OBJECT_ARRAY = ", new Object[] {";
    private static final String VISIT_END = ".visitEnd();\n";
    private static final List FRAME_TYPES = Collections.unmodifiableList(Arrays.asList(new String[] {
        "Opcodes.TOP", "Opcodes.INTEGER", "Opcodes.FLOAT", "Opcodes.DOUBLE", "Opcodes.LONG", "Opcodes.NULL", "Opcodes.UNINITIALIZED_THIS"
    }));
    private static final Map CLASS_VERSIONS;
    protected final String name;
    protected final int id;
    protected Map labelNames;

    static 
    {
        HashMap classVersions = new HashMap();
        classVersions.put(Integer.valueOf(0x3002d), "V1_1");
        classVersions.put(Integer.valueOf(46), "V1_2");
        classVersions.put(Integer.valueOf(47), "V1_3");
        classVersions.put(Integer.valueOf(48), "V1_4");
        classVersions.put(Integer.valueOf(49), "V1_5");
        classVersions.put(Integer.valueOf(50), "V1_6");
        classVersions.put(Integer.valueOf(51), "V1_7");
        classVersions.put(Integer.valueOf(52), "V1_8");
        classVersions.put(Integer.valueOf(53), "V9");
        classVersions.put(Integer.valueOf(54), "V10");
        classVersions.put(Integer.valueOf(55), "V11");
        classVersions.put(Integer.valueOf(56), "V12");
        classVersions.put(Integer.valueOf(57), "V13");
        classVersions.put(Integer.valueOf(58), "V14");
        classVersions.put(Integer.valueOf(59), "V15");
        classVersions.put(Integer.valueOf(60), "V16");
        classVersions.put(Integer.valueOf(61), "V17");
        classVersions.put(Integer.valueOf(62), "V18");
        classVersions.put(Integer.valueOf(63), "V19");
        classVersions.put(Integer.valueOf(64), "V20");
        CLASS_VERSIONS = Collections.unmodifiableMap(classVersions);
    }
}
