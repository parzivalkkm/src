// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Textifier.java

package org.objectweb.asm.util;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;
import org.objectweb.asm.*;
import org.objectweb.asm.signature.SignatureReader;

// Referenced classes of package org.objectweb.asm.util:
//            Printer, TextifierSupport, TraceSignatureVisitor

public class Textifier extends Printer
{

    public Textifier()
    {
        this(0x90000);
        if(getClass() != org/objectweb/asm/util/Textifier)
            throw new IllegalStateException();
        else
            return;
    }

    protected Textifier(int api)
    {
        super(api);
        tab = "  ";
        tab2 = "    ";
        tab3 = "      ";
        ltab = "   ";
    }

    public static void main(String args[])
        throws IOException
    {
        main(args, new PrintWriter(System.out, true), new PrintWriter(System.err, true));
    }

    static void main(String args[], PrintWriter output, PrintWriter logger)
        throws IOException
    {
        main(args, "Prints a disassembled view of the given class.\nUsage: Textifier [-nodebug] <fully qualified class name or class file name>", ((Printer) (new Textifier())), output, logger);
    }

    public void visit(int version, int access, String name, String signature, String superName, String interfaces[])
    {
        if((access & 0x8000) != 0)
            return;
        this.access = access;
        int majorVersion = version & 0xffff;
        int minorVersion = version >>> 16;
        stringBuilder.setLength(0);
        stringBuilder.append("// class version ").append(majorVersion).append('.').append(minorVersion).append(" (").append(version).append(")\n");
        if((access & 0x20000) != 0)
            stringBuilder.append("// DEPRECATED\n");
        if((access & 0x10000) != 0)
            stringBuilder.append("// RECORD\n");
        appendRawAccess(access);
        appendDescriptor(5, signature);
        if(signature != null)
            appendJavaDeclaration(name, signature);
        appendAccess(access & 0xffff7fdf);
        if((access & 0x2000) != 0)
            stringBuilder.append("@interface ");
        else
        if((access & 0x200) != 0)
            stringBuilder.append("interface ");
        else
        if((access & 0x4000) == 0)
            stringBuilder.append("class ");
        appendDescriptor(0, name);
        if(superName != null && !"java/lang/Object".equals(superName))
        {
            stringBuilder.append(" extends ");
            appendDescriptor(0, superName);
        }
        if(interfaces != null && interfaces.length > 0)
        {
            stringBuilder.append(" implements ");
            for(int i = 0; i < interfaces.length; i++)
            {
                appendDescriptor(0, interfaces[i]);
                if(i != interfaces.length - 1)
                    stringBuilder.append(' ');
            }

        }
        stringBuilder.append(" {\n\n");
        text.add(stringBuilder.toString());
    }

    public void visitSource(String file, String debug)
    {
        stringBuilder.setLength(0);
        if(file != null)
            stringBuilder.append(tab).append("// compiled from: ").append(file).append('\n');
        if(debug != null)
            stringBuilder.append(tab).append("// debug info: ").append(debug).append('\n');
        if(stringBuilder.length() > 0)
            text.add(stringBuilder.toString());
    }

    public Printer visitModule(String name, int access, String version)
    {
        stringBuilder.setLength(0);
        if((access & 0x20) != 0)
            stringBuilder.append("open ");
        stringBuilder.append("module ").append(name).append(" { ").append(version != null ? (new StringBuilder()).append("// ").append(version).toString() : "").append("\n\n");
        text.add(stringBuilder.toString());
        return addNewTextifier(null);
    }

    public void visitNestHost(String nestHost)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(tab).append("NESTHOST ");
        appendDescriptor(0, nestHost);
        stringBuilder.append('\n');
        text.add(stringBuilder.toString());
    }

    public void visitOuterClass(String owner, String name, String descriptor)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(tab).append("OUTERCLASS ");
        appendDescriptor(0, owner);
        stringBuilder.append(' ');
        if(name != null)
            stringBuilder.append(name).append(' ');
        appendDescriptor(3, descriptor);
        stringBuilder.append('\n');
        text.add(stringBuilder.toString());
    }

    public Textifier visitClassAnnotation(String descriptor, boolean visible)
    {
        text.add("\n");
        return visitAnnotation(descriptor, visible);
    }

    public Printer visitClassTypeAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        text.add("\n");
        return visitTypeAnnotation(typeRef, typePath, descriptor, visible);
    }

    public void visitClassAttribute(Attribute attribute)
    {
        text.add("\n");
        visitAttribute(attribute);
    }

    public void visitNestMember(String nestMember)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(tab).append("NESTMEMBER ");
        appendDescriptor(0, nestMember);
        stringBuilder.append('\n');
        text.add(stringBuilder.toString());
    }

    public void visitPermittedSubclass(String permittedSubclass)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(tab).append("PERMITTEDSUBCLASS ");
        appendDescriptor(0, permittedSubclass);
        stringBuilder.append('\n');
        text.add(stringBuilder.toString());
    }

    public void visitInnerClass(String name, String outerName, String innerName, int access)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(tab);
        appendRawAccess(access & 0xffffffdf);
        stringBuilder.append(tab);
        appendAccess(access);
        stringBuilder.append("INNERCLASS ");
        appendDescriptor(0, name);
        stringBuilder.append(' ');
        appendDescriptor(0, outerName);
        stringBuilder.append(' ');
        appendDescriptor(0, innerName);
        stringBuilder.append('\n');
        text.add(stringBuilder.toString());
    }

    public Printer visitRecordComponent(String name, String descriptor, String signature)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(tab).append("RECORDCOMPONENT ");
        if(signature != null)
        {
            stringBuilder.append(tab);
            appendDescriptor(2, signature);
            stringBuilder.append(tab);
            appendJavaDeclaration(name, signature);
        }
        stringBuilder.append(tab);
        appendDescriptor(1, descriptor);
        stringBuilder.append(' ').append(name);
        stringBuilder.append('\n');
        text.add(stringBuilder.toString());
        return addNewTextifier(null);
    }

    public Textifier visitField(int access, String name, String descriptor, String signature, Object value)
    {
        stringBuilder.setLength(0);
        stringBuilder.append('\n');
        if((access & 0x20000) != 0)
            stringBuilder.append(tab).append("// DEPRECATED\n");
        stringBuilder.append(tab);
        appendRawAccess(access);
        if(signature != null)
        {
            stringBuilder.append(tab);
            appendDescriptor(2, signature);
            stringBuilder.append(tab);
            appendJavaDeclaration(name, signature);
        }
        stringBuilder.append(tab);
        appendAccess(access);
        appendDescriptor(1, descriptor);
        stringBuilder.append(' ').append(name);
        if(value != null)
        {
            stringBuilder.append(" = ");
            if(value instanceof String)
                stringBuilder.append('"').append(value).append('"');
            else
                stringBuilder.append(value);
        }
        stringBuilder.append('\n');
        text.add(stringBuilder.toString());
        return addNewTextifier(null);
    }

    public Textifier visitMethod(int access, String name, String descriptor, String signature, String exceptions[])
    {
        stringBuilder.setLength(0);
        stringBuilder.append('\n');
        if((access & 0x20000) != 0)
            stringBuilder.append(tab).append("// DEPRECATED\n");
        stringBuilder.append(tab);
        appendRawAccess(access);
        if(signature != null)
        {
            stringBuilder.append(tab);
            appendDescriptor(4, signature);
            stringBuilder.append(tab);
            appendJavaDeclaration(name, signature);
        }
        stringBuilder.append(tab);
        appendAccess(access & 0xffffff3f);
        if((access & 0x100) != 0)
            stringBuilder.append("native ");
        if((access & 0x80) != 0)
            stringBuilder.append("varargs ");
        if((access & 0x40) != 0)
            stringBuilder.append("bridge ");
        if((this.access & 0x200) != 0 && (access & 0x408) == 0)
            stringBuilder.append("default ");
        stringBuilder.append(name);
        appendDescriptor(3, descriptor);
        if(exceptions != null && exceptions.length > 0)
        {
            stringBuilder.append(" throws ");
            String as[] = exceptions;
            int i = as.length;
            for(int j = 0; j < i; j++)
            {
                String exception = as[j];
                appendDescriptor(0, exception);
                stringBuilder.append(' ');
            }

        }
        stringBuilder.append('\n');
        text.add(stringBuilder.toString());
        return addNewTextifier(null);
    }

    public void visitClassEnd()
    {
        text.add("}\n");
    }

    public void visitMainClass(String mainClass)
    {
        stringBuilder.setLength(0);
        stringBuilder.append("  // main class ").append(mainClass).append('\n');
        text.add(stringBuilder.toString());
    }

    public void visitPackage(String packaze)
    {
        stringBuilder.setLength(0);
        stringBuilder.append("  // package ").append(packaze).append('\n');
        text.add(stringBuilder.toString());
    }

    public void visitRequire(String require, int access, String version)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(tab).append("requires ");
        if((access & 0x20) != 0)
            stringBuilder.append("transitive ");
        if((access & 0x40) != 0)
            stringBuilder.append("static ");
        stringBuilder.append(require).append(';');
        appendRawAccess(access);
        if(version != null)
            stringBuilder.append("  // version ").append(version).append('\n');
        text.add(stringBuilder.toString());
    }

    public transient void visitExport(String packaze, int access, String modules[])
    {
        visitExportOrOpen("exports ", packaze, access, modules);
    }

    public transient void visitOpen(String packaze, int access, String modules[])
    {
        visitExportOrOpen("opens ", packaze, access, modules);
    }

    private transient void visitExportOrOpen(String method, String packaze, int access, String modules[])
    {
        stringBuilder.setLength(0);
        stringBuilder.append(tab).append(method);
        stringBuilder.append(packaze);
        if(modules != null && modules.length > 0)
            stringBuilder.append(" to");
        else
            stringBuilder.append(';');
        appendRawAccess(access);
        if(modules != null && modules.length > 0)
        {
            for(int i = 0; i < modules.length; i++)
            {
                stringBuilder.append(tab2).append(modules[i]);
                stringBuilder.append(i == modules.length - 1 ? ";\n" : ",\n");
            }

        }
        text.add(stringBuilder.toString());
    }

    public void visitUse(String use)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(tab).append("uses ");
        appendDescriptor(0, use);
        stringBuilder.append(";\n");
        text.add(stringBuilder.toString());
    }

    public transient void visitProvide(String provide, String providers[])
    {
        stringBuilder.setLength(0);
        stringBuilder.append(tab).append("provides ");
        appendDescriptor(0, provide);
        stringBuilder.append(" with\n");
        for(int i = 0; i < providers.length; i++)
        {
            stringBuilder.append(tab2);
            appendDescriptor(0, providers[i]);
            stringBuilder.append(i == providers.length - 1 ? ";\n" : ",\n");
        }

        text.add(stringBuilder.toString());
    }

    public void visitModuleEnd()
    {
    }

    public void visit(String name, Object value)
    {
        visitAnnotationValue(name);
        if(value instanceof String)
            visitString((String)value);
        else
        if(value instanceof Type)
            visitType((Type)value);
        else
        if(value instanceof Byte)
            visitByte(((Byte)value).byteValue());
        else
        if(value instanceof Boolean)
            visitBoolean(((Boolean)value).booleanValue());
        else
        if(value instanceof Short)
            visitShort(((Short)value).shortValue());
        else
        if(value instanceof Character)
            visitChar(((Character)value).charValue());
        else
        if(value instanceof Integer)
            visitInt(((Integer)value).intValue());
        else
        if(value instanceof Float)
            visitFloat(((Float)value).floatValue());
        else
        if(value instanceof Long)
            visitLong(((Long)value).longValue());
        else
        if(value instanceof Double)
            visitDouble(((Double)value).doubleValue());
        else
        if(value.getClass().isArray())
        {
            stringBuilder.append('{');
            if(value instanceof byte[])
            {
                byte byteArray[] = (byte[])value;
                for(int i = 0; i < byteArray.length; i++)
                {
                    maybeAppendComma(i);
                    visitByte(byteArray[i]);
                }

            } else
            if(value instanceof boolean[])
            {
                boolean booleanArray[] = (boolean[])value;
                for(int i = 0; i < booleanArray.length; i++)
                {
                    maybeAppendComma(i);
                    visitBoolean(booleanArray[i]);
                }

            } else
            if(value instanceof short[])
            {
                short shortArray[] = (short[])value;
                for(int i = 0; i < shortArray.length; i++)
                {
                    maybeAppendComma(i);
                    visitShort(shortArray[i]);
                }

            } else
            if(value instanceof char[])
            {
                char charArray[] = (char[])value;
                for(int i = 0; i < charArray.length; i++)
                {
                    maybeAppendComma(i);
                    visitChar(charArray[i]);
                }

            } else
            if(value instanceof int[])
            {
                int intArray[] = (int[])value;
                for(int i = 0; i < intArray.length; i++)
                {
                    maybeAppendComma(i);
                    visitInt(intArray[i]);
                }

            } else
            if(value instanceof long[])
            {
                long longArray[] = (long[])value;
                for(int i = 0; i < longArray.length; i++)
                {
                    maybeAppendComma(i);
                    visitLong(longArray[i]);
                }

            } else
            if(value instanceof float[])
            {
                float floatArray[] = (float[])value;
                for(int i = 0; i < floatArray.length; i++)
                {
                    maybeAppendComma(i);
                    visitFloat(floatArray[i]);
                }

            } else
            if(value instanceof double[])
            {
                double doubleArray[] = (double[])value;
                for(int i = 0; i < doubleArray.length; i++)
                {
                    maybeAppendComma(i);
                    visitDouble(doubleArray[i]);
                }

            }
            stringBuilder.append('}');
        }
        text.add(stringBuilder.toString());
    }

    private void visitInt(int value)
    {
        stringBuilder.append(value);
    }

    private void visitLong(long value)
    {
        stringBuilder.append(value).append('L');
    }

    private void visitFloat(float value)
    {
        stringBuilder.append(value).append('F');
    }

    private void visitDouble(double value)
    {
        stringBuilder.append(value).append('D');
    }

    private void visitChar(char value)
    {
        stringBuilder.append("(char)").append(value);
    }

    private void visitShort(short value)
    {
        stringBuilder.append("(short)").append(value);
    }

    private void visitByte(byte value)
    {
        stringBuilder.append("(byte)").append(value);
    }

    private void visitBoolean(boolean value)
    {
        stringBuilder.append(value);
    }

    private void visitString(String value)
    {
        appendString(stringBuilder, value);
    }

    private void visitType(Type value)
    {
        stringBuilder.append(value.getClassName()).append(".class");
    }

    public void visitEnum(String name, String descriptor, String value)
    {
        visitAnnotationValue(name);
        appendDescriptor(1, descriptor);
        stringBuilder.append('.').append(value);
        text.add(stringBuilder.toString());
    }

    public Textifier visitAnnotation(String name, String descriptor)
    {
        visitAnnotationValue(name);
        stringBuilder.append('@');
        appendDescriptor(1, descriptor);
        stringBuilder.append('(');
        text.add(stringBuilder.toString());
        return addNewTextifier(")");
    }

    public Textifier visitArray(String name)
    {
        visitAnnotationValue(name);
        stringBuilder.append('{');
        text.add(stringBuilder.toString());
        return addNewTextifier("}");
    }

    public void visitAnnotationEnd()
    {
    }

    private void visitAnnotationValue(String name)
    {
        stringBuilder.setLength(0);
        maybeAppendComma(numAnnotationValues++);
        if(name != null)
            stringBuilder.append(name).append('=');
    }

    public Textifier visitRecordComponentAnnotation(String descriptor, boolean visible)
    {
        return visitAnnotation(descriptor, visible);
    }

    public Printer visitRecordComponentTypeAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        return visitTypeAnnotation(typeRef, typePath, descriptor, visible);
    }

    public void visitRecordComponentAttribute(Attribute attribute)
    {
        visitAttribute(attribute);
    }

    public void visitRecordComponentEnd()
    {
    }

    public Textifier visitFieldAnnotation(String descriptor, boolean visible)
    {
        return visitAnnotation(descriptor, visible);
    }

    public Printer visitFieldTypeAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        return visitTypeAnnotation(typeRef, typePath, descriptor, visible);
    }

    public void visitFieldAttribute(Attribute attribute)
    {
        visitAttribute(attribute);
    }

    public void visitFieldEnd()
    {
    }

    public void visitParameter(String name, int access)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(tab2).append("// parameter ");
        appendAccess(access);
        stringBuilder.append(' ').append(name != null ? name : "<no name>").append('\n');
        text.add(stringBuilder.toString());
    }

    public Textifier visitAnnotationDefault()
    {
        text.add((new StringBuilder()).append(tab2).append("default=").toString());
        return addNewTextifier("\n");
    }

    public Textifier visitMethodAnnotation(String descriptor, boolean visible)
    {
        return visitAnnotation(descriptor, visible);
    }

    public Printer visitMethodTypeAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        return visitTypeAnnotation(typeRef, typePath, descriptor, visible);
    }

    public Textifier visitAnnotableParameterCount(int parameterCount, boolean visible)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(tab2).append("// annotable parameter count: ");
        stringBuilder.append(parameterCount);
        stringBuilder.append(visible ? " (visible)\n" : " (invisible)\n");
        text.add(stringBuilder.toString());
        return this;
    }

    public Textifier visitParameterAnnotation(int parameter, String descriptor, boolean visible)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(tab2).append('@');
        appendDescriptor(1, descriptor);
        stringBuilder.append('(');
        text.add(stringBuilder.toString());
        stringBuilder.setLength(0);
        stringBuilder.append(visible ? ") // parameter " : ") // invisible, parameter ").append(parameter).append('\n');
        return addNewTextifier(stringBuilder.toString());
    }

    public void visitMethodAttribute(Attribute attribute)
    {
        visitAttribute(attribute);
    }

    public void visitCode()
    {
    }

    public void visitFrame(int type, int numLocal, Object local[], int numStack, Object stack[])
    {
        stringBuilder.setLength(0);
        stringBuilder.append(ltab);
        stringBuilder.append("FRAME ");
        switch(type)
        {
        case -1: 
        case 0: // '\0'
            stringBuilder.append("FULL [");
            appendFrameTypes(numLocal, local);
            stringBuilder.append("] [");
            appendFrameTypes(numStack, stack);
            stringBuilder.append(']');
            break;

        case 1: // '\001'
            stringBuilder.append("APPEND [");
            appendFrameTypes(numLocal, local);
            stringBuilder.append(']');
            break;

        case 2: // '\002'
            stringBuilder.append("CHOP ").append(numLocal);
            break;

        case 3: // '\003'
            stringBuilder.append("SAME");
            break;

        case 4: // '\004'
            stringBuilder.append("SAME1 ");
            appendFrameTypes(1, stack);
            break;

        default:
            throw new IllegalArgumentException();
        }
        stringBuilder.append('\n');
        text.add(stringBuilder.toString());
    }

    public void visitInsn(int opcode)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(tab2).append(OPCODES[opcode]).append('\n');
        text.add(stringBuilder.toString());
    }

    public void visitIntInsn(int opcode, int operand)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(tab2).append(OPCODES[opcode]).append(' ').append(opcode != 188 ? Integer.toString(operand) : TYPES[operand]).append('\n');
        text.add(stringBuilder.toString());
    }

    public void visitVarInsn(int opcode, int varIndex)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(tab2).append(OPCODES[opcode]).append(' ').append(varIndex).append('\n');
        text.add(stringBuilder.toString());
    }

    public void visitTypeInsn(int opcode, String type)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(tab2).append(OPCODES[opcode]).append(' ');
        appendDescriptor(0, type);
        stringBuilder.append('\n');
        text.add(stringBuilder.toString());
    }

    public void visitFieldInsn(int opcode, String owner, String name, String descriptor)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(tab2).append(OPCODES[opcode]).append(' ');
        appendDescriptor(0, owner);
        stringBuilder.append('.').append(name).append(" : ");
        appendDescriptor(1, descriptor);
        stringBuilder.append('\n');
        text.add(stringBuilder.toString());
    }

    public void visitMethodInsn(int opcode, String owner, String name, String descriptor, boolean isInterface)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(tab2).append(OPCODES[opcode]).append(' ');
        appendDescriptor(0, owner);
        stringBuilder.append('.').append(name).append(' ');
        appendDescriptor(3, descriptor);
        if(isInterface)
            stringBuilder.append(" (itf)");
        stringBuilder.append('\n');
        text.add(stringBuilder.toString());
    }

    public transient void visitInvokeDynamicInsn(String name, String descriptor, Handle bootstrapMethodHandle, Object bootstrapMethodArguments[])
    {
        stringBuilder.setLength(0);
        stringBuilder.append(tab2).append("INVOKEDYNAMIC").append(' ');
        stringBuilder.append(name);
        appendDescriptor(3, descriptor);
        stringBuilder.append(" [");
        stringBuilder.append('\n');
        stringBuilder.append(tab3);
        appendHandle(bootstrapMethodHandle);
        stringBuilder.append('\n');
        stringBuilder.append(tab3).append("// arguments:");
        if(bootstrapMethodArguments.length == 0)
        {
            stringBuilder.append(" none");
        } else
        {
            stringBuilder.append('\n');
            Object aobj[] = bootstrapMethodArguments;
            int i = aobj.length;
            for(int j = 0; j < i; j++)
            {
                Object value = aobj[j];
                stringBuilder.append(tab3);
                if(value instanceof String)
                    Printer.appendString(stringBuilder, (String)value);
                else
                if(value instanceof Type)
                {
                    Type type = (Type)value;
                    if(type.getSort() == 11)
                        appendDescriptor(3, type.getDescriptor());
                    else
                        visitType(type);
                } else
                if(value instanceof Handle)
                    appendHandle((Handle)value);
                else
                    stringBuilder.append(value);
                stringBuilder.append(", \n");
            }

            stringBuilder.setLength(stringBuilder.length() - 3);
        }
        stringBuilder.append('\n');
        stringBuilder.append(tab2).append("]\n");
        text.add(stringBuilder.toString());
    }

    public void visitJumpInsn(int opcode, Label label)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(tab2).append(OPCODES[opcode]).append(' ');
        appendLabel(label);
        stringBuilder.append('\n');
        text.add(stringBuilder.toString());
    }

    public void visitLabel(Label label)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(ltab);
        appendLabel(label);
        stringBuilder.append('\n');
        text.add(stringBuilder.toString());
    }

    public void visitLdcInsn(Object value)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(tab2).append("LDC ");
        if(value instanceof String)
            Printer.appendString(stringBuilder, (String)value);
        else
        if(value instanceof Type)
            stringBuilder.append(((Type)value).getDescriptor()).append(".class");
        else
            stringBuilder.append(value);
        stringBuilder.append('\n');
        text.add(stringBuilder.toString());
    }

    public void visitIincInsn(int varIndex, int increment)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(tab2).append("IINC ").append(varIndex).append(' ').append(increment).append('\n');
        text.add(stringBuilder.toString());
    }

    public transient void visitTableSwitchInsn(int min, int max, Label dflt, Label labels[])
    {
        stringBuilder.setLength(0);
        stringBuilder.append(tab2).append("TABLESWITCH\n");
        for(int i = 0; i < labels.length; i++)
        {
            stringBuilder.append(tab3).append(min + i).append(": ");
            appendLabel(labels[i]);
            stringBuilder.append('\n');
        }

        stringBuilder.append(tab3).append("default: ");
        appendLabel(dflt);
        stringBuilder.append('\n');
        text.add(stringBuilder.toString());
    }

    public void visitLookupSwitchInsn(Label dflt, int keys[], Label labels[])
    {
        stringBuilder.setLength(0);
        stringBuilder.append(tab2).append("LOOKUPSWITCH\n");
        for(int i = 0; i < labels.length; i++)
        {
            stringBuilder.append(tab3).append(keys[i]).append(": ");
            appendLabel(labels[i]);
            stringBuilder.append('\n');
        }

        stringBuilder.append(tab3).append("default: ");
        appendLabel(dflt);
        stringBuilder.append('\n');
        text.add(stringBuilder.toString());
    }

    public void visitMultiANewArrayInsn(String descriptor, int numDimensions)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(tab2).append("MULTIANEWARRAY ");
        appendDescriptor(1, descriptor);
        stringBuilder.append(' ').append(numDimensions).append('\n');
        text.add(stringBuilder.toString());
    }

    public Printer visitInsnAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        return visitTypeAnnotation(typeRef, typePath, descriptor, visible);
    }

    public void visitTryCatchBlock(Label start, Label end, Label handler, String type)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(tab2).append("TRYCATCHBLOCK ");
        appendLabel(start);
        stringBuilder.append(' ');
        appendLabel(end);
        stringBuilder.append(' ');
        appendLabel(handler);
        stringBuilder.append(' ');
        appendDescriptor(0, type);
        stringBuilder.append('\n');
        text.add(stringBuilder.toString());
    }

    public Printer visitTryCatchAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(tab2).append("TRYCATCHBLOCK @");
        appendDescriptor(1, descriptor);
        stringBuilder.append('(');
        text.add(stringBuilder.toString());
        stringBuilder.setLength(0);
        stringBuilder.append(") : ");
        appendTypeReference(typeRef);
        stringBuilder.append(", ").append(typePath);
        stringBuilder.append(visible ? "\n" : " // invisible\n");
        return addNewTextifier(stringBuilder.toString());
    }

    public void visitLocalVariable(String name, String descriptor, String signature, Label start, Label end, int index)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(tab2).append("LOCALVARIABLE ").append(name).append(' ');
        appendDescriptor(1, descriptor);
        stringBuilder.append(' ');
        appendLabel(start);
        stringBuilder.append(' ');
        appendLabel(end);
        stringBuilder.append(' ').append(index).append('\n');
        if(signature != null)
        {
            stringBuilder.append(tab2);
            appendDescriptor(2, signature);
            stringBuilder.append(tab2);
            appendJavaDeclaration(name, signature);
        }
        text.add(stringBuilder.toString());
    }

    public Printer visitLocalVariableAnnotation(int typeRef, TypePath typePath, Label start[], Label end[], int index[], String descriptor, boolean visible)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(tab2).append("LOCALVARIABLE @");
        appendDescriptor(1, descriptor);
        stringBuilder.append('(');
        text.add(stringBuilder.toString());
        stringBuilder.setLength(0);
        stringBuilder.append(") : ");
        appendTypeReference(typeRef);
        stringBuilder.append(", ").append(typePath);
        for(int i = 0; i < start.length; i++)
        {
            stringBuilder.append(" [ ");
            appendLabel(start[i]);
            stringBuilder.append(" - ");
            appendLabel(end[i]);
            stringBuilder.append(" - ").append(index[i]).append(" ]");
        }

        stringBuilder.append(visible ? "\n" : " // invisible\n");
        return addNewTextifier(stringBuilder.toString());
    }

    public void visitLineNumber(int line, Label start)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(tab2).append("LINENUMBER ").append(line).append(' ');
        appendLabel(start);
        stringBuilder.append('\n');
        text.add(stringBuilder.toString());
    }

    public void visitMaxs(int maxStack, int maxLocals)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(tab2).append("MAXSTACK = ").append(maxStack).append('\n');
        text.add(stringBuilder.toString());
        stringBuilder.setLength(0);
        stringBuilder.append(tab2).append("MAXLOCALS = ").append(maxLocals).append('\n');
        text.add(stringBuilder.toString());
    }

    public void visitMethodEnd()
    {
    }

    public Textifier visitAnnotation(String descriptor, boolean visible)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(tab).append('@');
        appendDescriptor(1, descriptor);
        stringBuilder.append('(');
        text.add(stringBuilder.toString());
        return addNewTextifier(visible ? ")\n" : ") // invisible\n");
    }

    public Textifier visitTypeAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(tab).append('@');
        appendDescriptor(1, descriptor);
        stringBuilder.append('(');
        text.add(stringBuilder.toString());
        stringBuilder.setLength(0);
        stringBuilder.append(") : ");
        appendTypeReference(typeRef);
        stringBuilder.append(", ").append(typePath);
        stringBuilder.append(visible ? "\n" : " // invisible\n");
        return addNewTextifier(stringBuilder.toString());
    }

    public void visitAttribute(Attribute attribute)
    {
        stringBuilder.setLength(0);
        stringBuilder.append(tab).append("ATTRIBUTE ");
        appendDescriptor(-1, attribute.type);
        if(attribute instanceof TextifierSupport)
        {
            if(labelNames == null)
                labelNames = new HashMap();
            ((TextifierSupport)attribute).textify(stringBuilder, labelNames);
        } else
        {
            stringBuilder.append(" : unknown\n");
        }
        text.add(stringBuilder.toString());
    }

    private void appendAccess(int accessFlags)
    {
        if((accessFlags & 1) != 0)
            stringBuilder.append("public ");
        if((accessFlags & 2) != 0)
            stringBuilder.append("private ");
        if((accessFlags & 4) != 0)
            stringBuilder.append("protected ");
        if((accessFlags & 0x10) != 0)
            stringBuilder.append("final ");
        if((accessFlags & 8) != 0)
            stringBuilder.append("static ");
        if((accessFlags & 0x20) != 0)
            stringBuilder.append("synchronized ");
        if((accessFlags & 0x40) != 0)
            stringBuilder.append("volatile ");
        if((accessFlags & 0x80) != 0)
            stringBuilder.append("transient ");
        if((accessFlags & 0x400) != 0)
            stringBuilder.append("abstract ");
        if((accessFlags & 0x800) != 0)
            stringBuilder.append("strictfp ");
        if((accessFlags & 0x1000) != 0)
            stringBuilder.append("synthetic ");
        if((accessFlags & 0x8000) != 0)
            stringBuilder.append("mandated ");
        if((accessFlags & 0x4000) != 0)
            stringBuilder.append("enum ");
    }

    private void appendRawAccess(int accessFlags)
    {
        stringBuilder.append("// access flags 0x").append(Integer.toHexString(accessFlags).toUpperCase()).append('\n');
    }

    protected void appendDescriptor(int type, String value)
    {
        if(type == 5 || type == 2 || type == 4)
        {
            if(value != null)
                stringBuilder.append("// signature ").append(value).append('\n');
        } else
        {
            stringBuilder.append(value);
        }
    }

    private void appendJavaDeclaration(String name, String signature)
    {
        TraceSignatureVisitor traceSignatureVisitor = new TraceSignatureVisitor(access);
        (new SignatureReader(signature)).accept(traceSignatureVisitor);
        stringBuilder.append("// declaration: ");
        if(traceSignatureVisitor.getReturnType() != null)
        {
            stringBuilder.append(traceSignatureVisitor.getReturnType());
            stringBuilder.append(' ');
        }
        stringBuilder.append(name);
        stringBuilder.append(traceSignatureVisitor.getDeclaration());
        if(traceSignatureVisitor.getExceptions() != null)
            stringBuilder.append(" throws ").append(traceSignatureVisitor.getExceptions());
        stringBuilder.append('\n');
    }

    protected void appendLabel(Label label)
    {
        if(labelNames == null)
            labelNames = new HashMap();
        String name = (String)labelNames.get(label);
        if(name == null)
        {
            name = (new StringBuilder()).append("L").append(labelNames.size()).toString();
            labelNames.put(label, name);
        }
        stringBuilder.append(name);
    }

    protected void appendHandle(Handle handle)
    {
        int tag = handle.getTag();
        stringBuilder.append("// handle kind 0x").append(Integer.toHexString(tag)).append(" : ");
        boolean isMethodHandle = false;
        switch(tag)
        {
        case 1: // '\001'
            stringBuilder.append("GETFIELD");
            break;

        case 2: // '\002'
            stringBuilder.append("GETSTATIC");
            break;

        case 3: // '\003'
            stringBuilder.append("PUTFIELD");
            break;

        case 4: // '\004'
            stringBuilder.append("PUTSTATIC");
            break;

        case 9: // '\t'
            stringBuilder.append("INVOKEINTERFACE");
            isMethodHandle = true;
            break;

        case 7: // '\007'
            stringBuilder.append("INVOKESPECIAL");
            isMethodHandle = true;
            break;

        case 6: // '\006'
            stringBuilder.append("INVOKESTATIC");
            isMethodHandle = true;
            break;

        case 5: // '\005'
            stringBuilder.append("INVOKEVIRTUAL");
            isMethodHandle = true;
            break;

        case 8: // '\b'
            stringBuilder.append("NEWINVOKESPECIAL");
            isMethodHandle = true;
            break;

        default:
            throw new IllegalArgumentException();
        }
        stringBuilder.append('\n');
        stringBuilder.append(tab3);
        appendDescriptor(0, handle.getOwner());
        stringBuilder.append('.');
        stringBuilder.append(handle.getName());
        if(!isMethodHandle)
            stringBuilder.append('(');
        appendDescriptor(9, handle.getDesc());
        if(!isMethodHandle)
            stringBuilder.append(')');
        if(handle.isInterface())
            stringBuilder.append(" itf");
    }

    private void maybeAppendComma(int numValues)
    {
        if(numValues > 0)
            stringBuilder.append(", ");
    }

    private void appendTypeReference(int typeRef)
    {
        TypeReference typeReference = new TypeReference(typeRef);
        switch(typeReference.getSort())
        {
        case 0: // '\0'
            stringBuilder.append("CLASS_TYPE_PARAMETER ").append(typeReference.getTypeParameterIndex());
            break;

        case 1: // '\001'
            stringBuilder.append("METHOD_TYPE_PARAMETER ").append(typeReference.getTypeParameterIndex());
            break;

        case 16: // '\020'
            stringBuilder.append("CLASS_EXTENDS ").append(typeReference.getSuperTypeIndex());
            break;

        case 17: // '\021'
            stringBuilder.append("CLASS_TYPE_PARAMETER_BOUND ").append(typeReference.getTypeParameterIndex()).append(", ").append(typeReference.getTypeParameterBoundIndex());
            break;

        case 18: // '\022'
            stringBuilder.append("METHOD_TYPE_PARAMETER_BOUND ").append(typeReference.getTypeParameterIndex()).append(", ").append(typeReference.getTypeParameterBoundIndex());
            break;

        case 19: // '\023'
            stringBuilder.append("FIELD");
            break;

        case 20: // '\024'
            stringBuilder.append("METHOD_RETURN");
            break;

        case 21: // '\025'
            stringBuilder.append("METHOD_RECEIVER");
            break;

        case 22: // '\026'
            stringBuilder.append("METHOD_FORMAL_PARAMETER ").append(typeReference.getFormalParameterIndex());
            break;

        case 23: // '\027'
            stringBuilder.append("THROWS ").append(typeReference.getExceptionIndex());
            break;

        case 64: // '@'
            stringBuilder.append("LOCAL_VARIABLE");
            break;

        case 65: // 'A'
            stringBuilder.append("RESOURCE_VARIABLE");
            break;

        case 66: // 'B'
            stringBuilder.append("EXCEPTION_PARAMETER ").append(typeReference.getTryCatchBlockIndex());
            break;

        case 67: // 'C'
            stringBuilder.append("INSTANCEOF");
            break;

        case 68: // 'D'
            stringBuilder.append("NEW");
            break;

        case 69: // 'E'
            stringBuilder.append("CONSTRUCTOR_REFERENCE");
            break;

        case 70: // 'F'
            stringBuilder.append("METHOD_REFERENCE");
            break;

        case 71: // 'G'
            stringBuilder.append("CAST ").append(typeReference.getTypeArgumentIndex());
            break;

        case 72: // 'H'
            stringBuilder.append("CONSTRUCTOR_INVOCATION_TYPE_ARGUMENT ").append(typeReference.getTypeArgumentIndex());
            break;

        case 73: // 'I'
            stringBuilder.append("METHOD_INVOCATION_TYPE_ARGUMENT ").append(typeReference.getTypeArgumentIndex());
            break;

        case 74: // 'J'
            stringBuilder.append("CONSTRUCTOR_REFERENCE_TYPE_ARGUMENT ").append(typeReference.getTypeArgumentIndex());
            break;

        case 75: // 'K'
            stringBuilder.append("METHOD_REFERENCE_TYPE_ARGUMENT ").append(typeReference.getTypeArgumentIndex());
            break;

        case 2: // '\002'
        case 3: // '\003'
        case 4: // '\004'
        case 5: // '\005'
        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
        case 9: // '\t'
        case 10: // '\n'
        case 11: // '\013'
        case 12: // '\f'
        case 13: // '\r'
        case 14: // '\016'
        case 15: // '\017'
        case 24: // '\030'
        case 25: // '\031'
        case 26: // '\032'
        case 27: // '\033'
        case 28: // '\034'
        case 29: // '\035'
        case 30: // '\036'
        case 31: // '\037'
        case 32: // ' '
        case 33: // '!'
        case 34: // '"'
        case 35: // '#'
        case 36: // '$'
        case 37: // '%'
        case 38: // '&'
        case 39: // '\''
        case 40: // '('
        case 41: // ')'
        case 42: // '*'
        case 43: // '+'
        case 44: // ','
        case 45: // '-'
        case 46: // '.'
        case 47: // '/'
        case 48: // '0'
        case 49: // '1'
        case 50: // '2'
        case 51: // '3'
        case 52: // '4'
        case 53: // '5'
        case 54: // '6'
        case 55: // '7'
        case 56: // '8'
        case 57: // '9'
        case 58: // ':'
        case 59: // ';'
        case 60: // '<'
        case 61: // '='
        case 62: // '>'
        case 63: // '?'
        default:
            throw new IllegalArgumentException();
        }
    }

    private void appendFrameTypes(int numTypes, Object frameTypes[])
    {
        for(int i = 0; i < numTypes; i++)
        {
            if(i > 0)
                stringBuilder.append(' ');
            if(frameTypes[i] instanceof String)
            {
                String descriptor = (String)frameTypes[i];
                if(descriptor.charAt(0) == '[')
                    appendDescriptor(1, descriptor);
                else
                    appendDescriptor(0, descriptor);
                continue;
            }
            if(frameTypes[i] instanceof Integer)
                stringBuilder.append((String)FRAME_TYPES.get(((Integer)frameTypes[i]).intValue()));
            else
                appendLabel((Label)frameTypes[i]);
        }

    }

    private Textifier addNewTextifier(String endText)
    {
        Textifier textifier = createTextifier();
        text.add(textifier.getText());
        if(endText != null)
            text.add(endText);
        return textifier;
    }

    protected Textifier createTextifier()
    {
        return new Textifier(api);
    }

    public volatile Printer visitParameterAnnotation(int i, String s, boolean flag)
    {
        return visitParameterAnnotation(i, s, flag);
    }

    public volatile Printer visitAnnotableParameterCount(int i, boolean flag)
    {
        return visitAnnotableParameterCount(i, flag);
    }

    public volatile Printer visitMethodAnnotation(String s, boolean flag)
    {
        return visitMethodAnnotation(s, flag);
    }

    public volatile Printer visitAnnotationDefault()
    {
        return visitAnnotationDefault();
    }

    public volatile Printer visitFieldAnnotation(String s, boolean flag)
    {
        return visitFieldAnnotation(s, flag);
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

    public volatile Printer visitClassAnnotation(String s, boolean flag)
    {
        return visitClassAnnotation(s, flag);
    }

    private static final String USAGE = "Prints a disassembled view of the given class.\nUsage: Textifier [-nodebug] <fully qualified class name or class file name>";
    public static final int INTERNAL_NAME = 0;
    public static final int FIELD_DESCRIPTOR = 1;
    public static final int FIELD_SIGNATURE = 2;
    public static final int METHOD_DESCRIPTOR = 3;
    public static final int METHOD_SIGNATURE = 4;
    public static final int CLASS_SIGNATURE = 5;
    public static final int HANDLE_DESCRIPTOR = 9;
    private static final String CLASS_SUFFIX = ".class";
    private static final String DEPRECATED = "// DEPRECATED\n";
    private static final String RECORD = "// RECORD\n";
    private static final String INVISIBLE = " // invisible\n";
    private static final List FRAME_TYPES = Collections.unmodifiableList(Arrays.asList(new String[] {
        "T", "I", "F", "D", "J", "N", "U"
    }));
    protected String tab;
    protected String tab2;
    protected String tab3;
    protected String ltab;
    protected Map labelNames;
    private int access;
    private int numAnnotationValues;

}
