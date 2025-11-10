// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Printer.java

package org.objectweb.asm.util;

import java.io.*;
import java.util.*;
import org.objectweb.asm.*;

// Referenced classes of package org.objectweb.asm.util:
//            TraceClassVisitor

public abstract class Printer
{

    protected Printer(int api)
    {
        this.api = api;
    }

    public abstract void visit(int i, int j, String s, String s1, String s2, String as[]);

    public abstract void visitSource(String s, String s1);

    public Printer visitModule(String name, int access, String version)
    {
        throw new UnsupportedOperationException("Must be overridden");
    }

    public void visitNestHost(String nestHost)
    {
        throw new UnsupportedOperationException("Must be overridden");
    }

    public abstract void visitOuterClass(String s, String s1, String s2);

    public abstract Printer visitClassAnnotation(String s, boolean flag);

    public Printer visitClassTypeAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        throw new UnsupportedOperationException("Must be overridden");
    }

    public abstract void visitClassAttribute(Attribute attribute);

    public void visitNestMember(String nestMember)
    {
        throw new UnsupportedOperationException("Must be overridden");
    }

    public void visitPermittedSubclass(String permittedSubclass)
    {
        throw new UnsupportedOperationException("Must be overridden");
    }

    public abstract void visitInnerClass(String s, String s1, String s2, int i);

    public Printer visitRecordComponent(String name, String descriptor, String signature)
    {
        throw new UnsupportedOperationException("Must be overridden");
    }

    public abstract Printer visitField(int i, String s, String s1, String s2, Object obj);

    public abstract Printer visitMethod(int i, String s, String s1, String s2, String as[]);

    public abstract void visitClassEnd();

    public void visitMainClass(String mainClass)
    {
        throw new UnsupportedOperationException("Must be overridden");
    }

    public void visitPackage(String packaze)
    {
        throw new UnsupportedOperationException("Must be overridden");
    }

    public void visitRequire(String module, int access, String version)
    {
        throw new UnsupportedOperationException("Must be overridden");
    }

    public transient void visitExport(String packaze, int access, String modules[])
    {
        throw new UnsupportedOperationException("Must be overridden");
    }

    public transient void visitOpen(String packaze, int access, String modules[])
    {
        throw new UnsupportedOperationException("Must be overridden");
    }

    public void visitUse(String service)
    {
        throw new UnsupportedOperationException("Must be overridden");
    }

    public transient void visitProvide(String service, String providers[])
    {
        throw new UnsupportedOperationException("Must be overridden");
    }

    public void visitModuleEnd()
    {
        throw new UnsupportedOperationException("Must be overridden");
    }

    public abstract void visit(String s, Object obj);

    public abstract void visitEnum(String s, String s1, String s2);

    public abstract Printer visitAnnotation(String s, String s1);

    public abstract Printer visitArray(String s);

    public abstract void visitAnnotationEnd();

    public Printer visitRecordComponentAnnotation(String descriptor, boolean visible)
    {
        throw new UnsupportedOperationException("Must be overridden");
    }

    public Printer visitRecordComponentTypeAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        throw new UnsupportedOperationException("Must be overridden");
    }

    public void visitRecordComponentAttribute(Attribute attribute)
    {
        throw new UnsupportedOperationException("Must be overridden");
    }

    public void visitRecordComponentEnd()
    {
        throw new UnsupportedOperationException("Must be overridden");
    }

    public abstract Printer visitFieldAnnotation(String s, boolean flag);

    public Printer visitFieldTypeAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        throw new UnsupportedOperationException("Must be overridden");
    }

    public abstract void visitFieldAttribute(Attribute attribute);

    public abstract void visitFieldEnd();

    public void visitParameter(String name, int access)
    {
        throw new UnsupportedOperationException("Must be overridden");
    }

    public abstract Printer visitAnnotationDefault();

    public abstract Printer visitMethodAnnotation(String s, boolean flag);

    public Printer visitMethodTypeAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        throw new UnsupportedOperationException("Must be overridden");
    }

    public Printer visitAnnotableParameterCount(int parameterCount, boolean visible)
    {
        throw new UnsupportedOperationException("Must be overridden");
    }

    public abstract Printer visitParameterAnnotation(int i, String s, boolean flag);

    public abstract void visitMethodAttribute(Attribute attribute);

    public abstract void visitCode();

    public abstract void visitFrame(int i, int j, Object aobj[], int k, Object aobj1[]);

    public abstract void visitInsn(int i);

    public abstract void visitIntInsn(int i, int j);

    public abstract void visitVarInsn(int i, int j);

    public abstract void visitTypeInsn(int i, String s);

    public abstract void visitFieldInsn(int i, String s, String s1, String s2);

    /**
     * @deprecated Method visitMethodInsn is deprecated
     */

    public void visitMethodInsn(int opcode, String owner, String name, String descriptor)
    {
        visitMethodInsn(opcode, owner, name, descriptor, opcode == 185);
    }

    public void visitMethodInsn(int opcode, String owner, String name, String descriptor, boolean isInterface)
    {
        throw new UnsupportedOperationException("Must be overridden");
    }

    public transient abstract void visitInvokeDynamicInsn(String s, String s1, Handle handle, Object aobj[]);

    public abstract void visitJumpInsn(int i, Label label);

    public abstract void visitLabel(Label label);

    public abstract void visitLdcInsn(Object obj);

    public abstract void visitIincInsn(int i, int j);

    public transient abstract void visitTableSwitchInsn(int i, int j, Label label, Label alabel[]);

    public abstract void visitLookupSwitchInsn(Label label, int ai[], Label alabel[]);

    public abstract void visitMultiANewArrayInsn(String s, int i);

    public Printer visitInsnAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        throw new UnsupportedOperationException("Must be overridden");
    }

    public abstract void visitTryCatchBlock(Label label, Label label1, Label label2, String s);

    public Printer visitTryCatchAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        throw new UnsupportedOperationException("Must be overridden");
    }

    public abstract void visitLocalVariable(String s, String s1, String s2, Label label, Label label1, int i);

    public Printer visitLocalVariableAnnotation(int typeRef, TypePath typePath, Label start[], Label end[], int index[], String descriptor, boolean visible)
    {
        throw new UnsupportedOperationException("Must be overridden");
    }

    public abstract void visitLineNumber(int i, Label label);

    public abstract void visitMaxs(int i, int j);

    public abstract void visitMethodEnd();

    public List getText()
    {
        return text;
    }

    public void print(PrintWriter printWriter)
    {
        printList(printWriter, text);
    }

    static void printList(PrintWriter printWriter, List list)
    {
        for(Iterator iterator = list.iterator(); iterator.hasNext();)
        {
            Object o = iterator.next();
            if(o instanceof List)
                printList(printWriter, (List)o);
            else
                printWriter.print(o.toString());
        }

    }

    public static void appendString(StringBuilder stringBuilder, String string)
    {
        stringBuilder.append('"');
        for(int i = 0; i < string.length(); i++)
        {
            char c = string.charAt(i);
            if(c == '\n')
            {
                stringBuilder.append("\\n");
                continue;
            }
            if(c == '\r')
            {
                stringBuilder.append("\\r");
                continue;
            }
            if(c == '\\')
            {
                stringBuilder.append("\\\\");
                continue;
            }
            if(c == '"')
            {
                stringBuilder.append("\\\"");
                continue;
            }
            if(c < ' ' || c > '\177')
            {
                stringBuilder.append("\\u");
                if(c < '\020')
                    stringBuilder.append("000");
                else
                if(c < '\u0100')
                    stringBuilder.append("00");
                else
                if(c < '\u1000')
                    stringBuilder.append('0');
                stringBuilder.append(Integer.toString(c, 16));
            } else
            {
                stringBuilder.append(c);
            }
        }

        stringBuilder.append('"');
    }

    static void main(String args[], String usage, Printer printer, PrintWriter output, PrintWriter logger)
        throws IOException
    {
        TraceClassVisitor traceClassVisitor;
        String className;
        int parsingOptions;
        InputStream inputStream;
        if(args.length < 1 || args.length > 2 || (args[0].equals("-debug") || args[0].equals("-nodebug")) && args.length != 2)
        {
            logger.println(usage);
            return;
        }
        traceClassVisitor = new TraceClassVisitor(null, printer, output);
        if(args[0].equals("-nodebug"))
        {
            className = args[1];
            parsingOptions = 2;
        } else
        {
            className = args[0];
            parsingOptions = 0;
        }
        if(!className.endsWith(".class") && className.indexOf('\\') == -1 && className.indexOf('/') == -1)
            break MISSING_BLOCK_LABEL_183;
        inputStream = new FileInputStream(className);
        (new ClassReader(inputStream)).accept(traceClassVisitor, parsingOptions);
        inputStream.close();
        break MISSING_BLOCK_LABEL_199;
        Throwable throwable;
        throwable;
        inputStream.close();
          goto _L1
        Throwable throwable1;
        throwable1;
        throwable;
        throwable1;
        JVM INSTR pop2 ;
_L1:
        throw throwable;
        (new ClassReader(className)).accept(traceClassVisitor, parsingOptions);
    }

    public static final String OPCODES[] = {
        "NOP", "ACONST_NULL", "ICONST_M1", "ICONST_0", "ICONST_1", "ICONST_2", "ICONST_3", "ICONST_4", "ICONST_5", "LCONST_0", 
        "LCONST_1", "FCONST_0", "FCONST_1", "FCONST_2", "DCONST_0", "DCONST_1", "BIPUSH", "SIPUSH", "LDC", "LDC_W", 
        "LDC2_W", "ILOAD", "LLOAD", "FLOAD", "DLOAD", "ALOAD", "ILOAD_0", "ILOAD_1", "ILOAD_2", "ILOAD_3", 
        "LLOAD_0", "LLOAD_1", "LLOAD_2", "LLOAD_3", "FLOAD_0", "FLOAD_1", "FLOAD_2", "FLOAD_3", "DLOAD_0", "DLOAD_1", 
        "DLOAD_2", "DLOAD_3", "ALOAD_0", "ALOAD_1", "ALOAD_2", "ALOAD_3", "IALOAD", "LALOAD", "FALOAD", "DALOAD", 
        "AALOAD", "BALOAD", "CALOAD", "SALOAD", "ISTORE", "LSTORE", "FSTORE", "DSTORE", "ASTORE", "ISTORE_0", 
        "ISTORE_1", "ISTORE_2", "ISTORE_3", "LSTORE_0", "LSTORE_1", "LSTORE_2", "LSTORE_3", "FSTORE_0", "FSTORE_1", "FSTORE_2", 
        "FSTORE_3", "DSTORE_0", "DSTORE_1", "DSTORE_2", "DSTORE_3", "ASTORE_0", "ASTORE_1", "ASTORE_2", "ASTORE_3", "IASTORE", 
        "LASTORE", "FASTORE", "DASTORE", "AASTORE", "BASTORE", "CASTORE", "SASTORE", "POP", "POP2", "DUP", 
        "DUP_X1", "DUP_X2", "DUP2", "DUP2_X1", "DUP2_X2", "SWAP", "IADD", "LADD", "FADD", "DADD", 
        "ISUB", "LSUB", "FSUB", "DSUB", "IMUL", "LMUL", "FMUL", "DMUL", "IDIV", "LDIV", 
        "FDIV", "DDIV", "IREM", "LREM", "FREM", "DREM", "INEG", "LNEG", "FNEG", "DNEG", 
        "ISHL", "LSHL", "ISHR", "LSHR", "IUSHR", "LUSHR", "IAND", "LAND", "IOR", "LOR", 
        "IXOR", "LXOR", "IINC", "I2L", "I2F", "I2D", "L2I", "L2F", "L2D", "F2I", 
        "F2L", "F2D", "D2I", "D2L", "D2F", "I2B", "I2C", "I2S", "LCMP", "FCMPL", 
        "FCMPG", "DCMPL", "DCMPG", "IFEQ", "IFNE", "IFLT", "IFGE", "IFGT", "IFLE", "IF_ICMPEQ", 
        "IF_ICMPNE", "IF_ICMPLT", "IF_ICMPGE", "IF_ICMPGT", "IF_ICMPLE", "IF_ACMPEQ", "IF_ACMPNE", "GOTO", "JSR", "RET", 
        "TABLESWITCH", "LOOKUPSWITCH", "IRETURN", "LRETURN", "FRETURN", "DRETURN", "ARETURN", "RETURN", "GETSTATIC", "PUTSTATIC", 
        "GETFIELD", "PUTFIELD", "INVOKEVIRTUAL", "INVOKESPECIAL", "INVOKESTATIC", "INVOKEINTERFACE", "INVOKEDYNAMIC", "NEW", "NEWARRAY", "ANEWARRAY", 
        "ARRAYLENGTH", "ATHROW", "CHECKCAST", "INSTANCEOF", "MONITORENTER", "MONITOREXIT", "WIDE", "MULTIANEWARRAY", "IFNULL", "IFNONNULL"
    };
    public static final String TYPES[] = {
        "", "", "", "", "T_BOOLEAN", "T_CHAR", "T_FLOAT", "T_DOUBLE", "T_BYTE", "T_SHORT", 
        "T_INT", "T_LONG"
    };
    public static final String HANDLE_TAG[] = {
        "", "H_GETFIELD", "H_GETSTATIC", "H_PUTFIELD", "H_PUTSTATIC", "H_INVOKEVIRTUAL", "H_INVOKESTATIC", "H_INVOKESPECIAL", "H_NEWINVOKESPECIAL", "H_INVOKEINTERFACE"
    };
    private static final String UNSUPPORTED_OPERATION = "Must be overridden";
    protected final int api;
    protected final StringBuilder stringBuilder = new StringBuilder();
    public final List text = new ArrayList();

}
