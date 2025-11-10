// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CheckMethodAdapter.java

package org.objectweb.asm.util;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.analysis.*;

// Referenced classes of package org.objectweb.asm.util:
//            CheckClassAdapter, CheckAnnotationAdapter, CheckFrameAnalyzer

public class CheckMethodAdapter extends MethodVisitor
{
    private static final class Method extends Enum
    {

        public static Method[] values()
        {
            return (Method[])$VALUES.clone();
        }

        public static Method valueOf(String name)
        {
            return (Method)Enum.valueOf(org/objectweb/asm/util/CheckMethodAdapter$Method, name);
        }

        private static Method[] $values()
        {
            return (new Method[] {
                VISIT_INSN, VISIT_INT_INSN, VISIT_VAR_INSN, VISIT_TYPE_INSN, VISIT_FIELD_INSN, VISIT_METHOD_INSN, VISIT_JUMP_INSN
            });
        }

        public static final Method VISIT_INSN = new Method("VISIT_INSN", 0);
        public static final Method VISIT_INT_INSN = new Method("VISIT_INT_INSN", 1);
        public static final Method VISIT_VAR_INSN = new Method("VISIT_VAR_INSN", 2);
        public static final Method VISIT_TYPE_INSN = new Method("VISIT_TYPE_INSN", 3);
        public static final Method VISIT_FIELD_INSN = new Method("VISIT_FIELD_INSN", 4);
        public static final Method VISIT_METHOD_INSN = new Method("VISIT_METHOD_INSN", 5);
        public static final Method VISIT_JUMP_INSN = new Method("VISIT_JUMP_INSN", 6);
        private static final Method $VALUES[] = $values();


        private Method(String s, int i)
        {
            super(s, i);
        }
    }

    static class MethodWriterWrapper extends MethodVisitor
    {

        boolean computesMaxs()
        {
            return owner.hasFlags(1) || owner.hasFlags(2);
        }

        boolean computesFrames()
        {
            return owner.hasFlags(2);
        }

        boolean requiresFrames()
        {
            return (version & 0xffff) >= 51;
        }

        private final int version;
        private final ClassWriter owner;

        MethodWriterWrapper(int api, int version, ClassWriter owner, MethodVisitor methodWriter)
        {
            super(api, methodWriter);
            this.version = version;
            this.owner = owner;
        }
    }


    public CheckMethodAdapter(MethodVisitor methodvisitor)
    {
        this(methodvisitor, ((Map) (new HashMap())));
    }

    public CheckMethodAdapter(MethodVisitor methodVisitor, Map labelInsnIndices)
    {
        this(0x90000, methodVisitor, labelInsnIndices);
        if(getClass() != org/objectweb/asm/util/CheckMethodAdapter)
            throw new IllegalStateException();
        else
            return;
    }

    protected CheckMethodAdapter(int api, MethodVisitor methodVisitor, Map labelInsnIndices)
    {
        super(api, methodVisitor);
        lastFrameInsnIndex = -1;
        this.labelInsnIndices = labelInsnIndices;
        referencedLabels = new HashSet();
        handlers = new ArrayList();
    }

    public CheckMethodAdapter(int access, String name, String descriptor, MethodVisitor methodVisitor, Map labelInsnIndices)
    {
        this(0x90000, access, name, descriptor, methodVisitor, labelInsnIndices);
        if(getClass() != org/objectweb/asm/util/CheckMethodAdapter)
            throw new IllegalStateException();
        else
            return;
    }

    protected CheckMethodAdapter(final int api, int access, String name, String descriptor, MethodVisitor methodVisitor, Map labelInsnIndices)
    {
        this(api, ((MethodVisitor) (new MethodNode(access, name, descriptor, null, null, methodVisitor) {

            public void visitEnd()
            {
                int originalMaxLocals;
                int originalMaxStack;
                boolean checkMaxStackAndLocals;
                Analyzer analyzer;
                originalMaxLocals = maxLocals;
                originalMaxStack = maxStack;
                checkMaxStackAndLocals = false;
                boolean checkFrames = false;
                if(methodVisitor instanceof MethodWriterWrapper)
                {
                    MethodWriterWrapper methodWriter = (MethodWriterWrapper)methodVisitor;
                    checkMaxStackAndLocals = !methodWriter.computesMaxs();
                    checkFrames = methodWriter.requiresFrames() && !methodWriter.computesFrames();
                }
                analyzer = ((Analyzer) (checkFrames ? ((Analyzer) (new CheckFrameAnalyzer(new BasicVerifier()))) : new Analyzer(new BasicVerifier())));
                try
                {
                    if(checkMaxStackAndLocals)
                        analyzer.analyze("dummy", this);
                    else
                        analyzer.analyzeAndComputeMaxs("dummy", this);
                }
                catch(Exception e)
                {
                    throwError(analyzer, e);
                }
                if(methodVisitor != null)
                {
                    maxLocals = originalMaxLocals;
                    maxStack = originalMaxStack;
                    accept(methodVisitor);
                }
                return;
            }

            private void throwError(Analyzer analyzer, Exception e)
            {
                StringWriter stringWriter = new StringWriter();
                PrintWriter printWriter = new PrintWriter(stringWriter, true);
                CheckClassAdapter.printAnalyzerResult(this, analyzer, printWriter);
                printWriter.close();
                throw new IllegalArgumentException((new StringBuilder()).append(e.getMessage()).append(' ').append(stringWriter.toString()).toString(), e);
            }

            final MethodVisitor val$methodVisitor;

            
            {
                methodVisitor = methodvisitor;
                super(arg0, arg1, arg2, arg3, arg4, arg5);
            }
        }
)), labelInsnIndices);
        this.access = access;
    }

    public void visitParameter(String name, int access)
    {
        if(name != null)
            checkUnqualifiedName(version, name, "name");
        CheckClassAdapter.checkAccess(access, 36880);
        super.visitParameter(name, access);
    }

    public AnnotationVisitor visitAnnotation(String descriptor, boolean visible)
    {
        checkVisitEndNotCalled();
        checkDescriptor(version, descriptor, false);
        return new CheckAnnotationAdapter(super.visitAnnotation(descriptor, visible));
    }

    public AnnotationVisitor visitTypeAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        checkVisitEndNotCalled();
        int sort = (new TypeReference(typeRef)).getSort();
        if(sort != 1 && sort != 18 && sort != 20 && sort != 21 && sort != 22 && sort != 23)
        {
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid type reference sort 0x").append(Integer.toHexString(sort)).toString());
        } else
        {
            CheckClassAdapter.checkTypeRef(typeRef);
            checkDescriptor(version, descriptor, false);
            return new CheckAnnotationAdapter(super.visitTypeAnnotation(typeRef, typePath, descriptor, visible));
        }
    }

    public AnnotationVisitor visitAnnotationDefault()
    {
        checkVisitEndNotCalled();
        return new CheckAnnotationAdapter(super.visitAnnotationDefault(), false);
    }

    public void visitAnnotableParameterCount(int parameterCount, boolean visible)
    {
        checkVisitEndNotCalled();
        if(visible)
            visibleAnnotableParameterCount = parameterCount;
        else
            invisibleAnnotableParameterCount = parameterCount;
        super.visitAnnotableParameterCount(parameterCount, visible);
    }

    public AnnotationVisitor visitParameterAnnotation(int parameter, String descriptor, boolean visible)
    {
        checkVisitEndNotCalled();
        if(visible && visibleAnnotableParameterCount > 0 && parameter >= visibleAnnotableParameterCount || !visible && invisibleAnnotableParameterCount > 0 && parameter >= invisibleAnnotableParameterCount)
        {
            throw new IllegalArgumentException("Invalid parameter index");
        } else
        {
            checkDescriptor(version, descriptor, false);
            return new CheckAnnotationAdapter(super.visitParameterAnnotation(parameter, descriptor, visible));
        }
    }

    public void visitAttribute(Attribute attribute)
    {
        checkVisitEndNotCalled();
        if(attribute == null)
        {
            throw new IllegalArgumentException("Invalid attribute (must not be null)");
        } else
        {
            super.visitAttribute(attribute);
            return;
        }
    }

    public void visitCode()
    {
        if((access & 0x400) != 0)
        {
            throw new UnsupportedOperationException("Abstract methods cannot have code");
        } else
        {
            visitCodeCalled = true;
            super.visitCode();
            return;
        }
    }

    public void visitFrame(int type, int numLocal, Object local[], int numStack, Object stack[])
    {
        if(insnCount == lastFrameInsnIndex)
            throw new IllegalStateException("At most one frame can be visited at a given code location.");
        lastFrameInsnIndex = insnCount;
        int maxNumLocal;
        int maxNumStack;
        switch(type)
        {
        case -1: 
        case 0: // '\0'
            maxNumLocal = 0x7fffffff;
            maxNumStack = 0x7fffffff;
            break;

        case 3: // '\003'
            maxNumLocal = 0;
            maxNumStack = 0;
            break;

        case 4: // '\004'
            maxNumLocal = 0;
            maxNumStack = 1;
            break;

        case 1: // '\001'
        case 2: // '\002'
            maxNumLocal = 3;
            maxNumStack = 0;
            break;

        default:
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid frame type ").append(type).toString());
        }
        if(numLocal > maxNumLocal)
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid numLocal=").append(numLocal).append(" for frame type ").append(type).toString());
        if(numStack > maxNumStack)
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid numStack=").append(numStack).append(" for frame type ").append(type).toString());
        if(type != 2)
        {
            if(numLocal > 0 && (local == null || local.length < numLocal))
                throw new IllegalArgumentException("Array local[] is shorter than numLocal");
            for(int i = 0; i < numLocal; i++)
                checkFrameValue(local[i]);

        }
        if(numStack > 0 && (stack == null || stack.length < numStack))
            throw new IllegalArgumentException("Array stack[] is shorter than numStack");
        for(int i = 0; i < numStack; i++)
            checkFrameValue(stack[i]);

        if(type == -1)
            numExpandedFrames++;
        else
            numCompressedFrames++;
        if(numExpandedFrames > 0 && numCompressedFrames > 0)
        {
            throw new IllegalArgumentException("Expanded and compressed frames must not be mixed.");
        } else
        {
            super.visitFrame(type, numLocal, local, numStack, stack);
            return;
        }
    }

    public void visitInsn(int opcode)
    {
        checkVisitCodeCalled();
        checkVisitMaxsNotCalled();
        checkOpcodeMethod(opcode, Method.VISIT_INSN);
        super.visitInsn(opcode);
        insnCount++;
    }

    public void visitIntInsn(int opcode, int operand)
    {
        checkVisitCodeCalled();
        checkVisitMaxsNotCalled();
        checkOpcodeMethod(opcode, Method.VISIT_INT_INSN);
        switch(opcode)
        {
        case 16: // '\020'
            checkSignedByte(operand, "Invalid operand");
            break;

        case 17: // '\021'
            checkSignedShort(operand, "Invalid operand");
            break;

        case 188: 
            if(operand < 4 || operand > 11)
                throw new IllegalArgumentException((new StringBuilder()).append("Invalid operand (must be an array type code T_...): ").append(operand).toString());
            break;

        default:
            throw new AssertionError();
        }
        super.visitIntInsn(opcode, operand);
        insnCount++;
    }

    public void visitVarInsn(int opcode, int varIndex)
    {
        checkVisitCodeCalled();
        checkVisitMaxsNotCalled();
        checkOpcodeMethod(opcode, Method.VISIT_VAR_INSN);
        checkUnsignedShort(varIndex, "Invalid local variable index");
        super.visitVarInsn(opcode, varIndex);
        insnCount++;
    }

    public void visitTypeInsn(int opcode, String type)
    {
        checkVisitCodeCalled();
        checkVisitMaxsNotCalled();
        checkOpcodeMethod(opcode, Method.VISIT_TYPE_INSN);
        checkInternalName(version, type, "type");
        if(opcode == 187 && type.charAt(0) == '[')
        {
            throw new IllegalArgumentException((new StringBuilder()).append("NEW cannot be used to create arrays: ").append(type).toString());
        } else
        {
            super.visitTypeInsn(opcode, type);
            insnCount++;
            return;
        }
    }

    public void visitFieldInsn(int opcode, String owner, String name, String descriptor)
    {
        checkVisitCodeCalled();
        checkVisitMaxsNotCalled();
        checkOpcodeMethod(opcode, Method.VISIT_FIELD_INSN);
        checkInternalName(version, owner, "owner");
        checkUnqualifiedName(version, name, "name");
        checkDescriptor(version, descriptor, false);
        super.visitFieldInsn(opcode, owner, name, descriptor);
        insnCount++;
    }

    public void visitMethodInsn(int opcodeAndSource, String owner, String name, String descriptor, boolean isInterface)
    {
        if(api < 0x50000 && (opcodeAndSource & 0x100) == 0)
        {
            super.visitMethodInsn(opcodeAndSource, owner, name, descriptor, isInterface);
            return;
        }
        int opcode = opcodeAndSource & 0xfffffeff;
        checkVisitCodeCalled();
        checkVisitMaxsNotCalled();
        checkOpcodeMethod(opcode, Method.VISIT_METHOD_INSN);
        if(opcode != 183 || !"<init>".equals(name))
            checkMethodIdentifier(version, name, "name");
        checkInternalName(version, owner, "owner");
        checkMethodDescriptor(version, descriptor);
        if(opcode == 182 && isInterface)
            throw new IllegalArgumentException("INVOKEVIRTUAL can't be used with interfaces");
        if(opcode == 185 && !isInterface)
            throw new IllegalArgumentException("INVOKEINTERFACE can't be used with classes");
        if(opcode == 183 && isInterface && (version & 0xffff) < 52)
        {
            throw new IllegalArgumentException("INVOKESPECIAL can't be used with interfaces prior to Java 8");
        } else
        {
            super.visitMethodInsn(opcodeAndSource, owner, name, descriptor, isInterface);
            insnCount++;
            return;
        }
    }

    public transient void visitInvokeDynamicInsn(String name, String descriptor, Handle bootstrapMethodHandle, Object bootstrapMethodArguments[])
    {
        checkVisitCodeCalled();
        checkVisitMaxsNotCalled();
        checkMethodIdentifier(version, name, "name");
        checkMethodDescriptor(version, descriptor);
        if(bootstrapMethodHandle.getTag() != 6 && bootstrapMethodHandle.getTag() != 8)
            throw new IllegalArgumentException((new StringBuilder()).append("invalid handle tag ").append(bootstrapMethodHandle.getTag()).toString());
        Object aobj[] = bootstrapMethodArguments;
        int i = aobj.length;
        for(int j = 0; j < i; j++)
        {
            Object bootstrapMethodArgument = aobj[j];
            checkLdcConstant(bootstrapMethodArgument);
        }

        super.visitInvokeDynamicInsn(name, descriptor, bootstrapMethodHandle, bootstrapMethodArguments);
        insnCount++;
    }

    public void visitJumpInsn(int opcode, Label label)
    {
        checkVisitCodeCalled();
        checkVisitMaxsNotCalled();
        checkOpcodeMethod(opcode, Method.VISIT_JUMP_INSN);
        checkLabel(label, false, "label");
        super.visitJumpInsn(opcode, label);
        insnCount++;
    }

    public void visitLabel(Label label)
    {
        checkVisitCodeCalled();
        checkVisitMaxsNotCalled();
        checkLabel(label, false, "label");
        if(labelInsnIndices.get(label) != null)
        {
            throw new IllegalStateException("Already visited label");
        } else
        {
            labelInsnIndices.put(label, Integer.valueOf(insnCount));
            super.visitLabel(label);
            return;
        }
    }

    public void visitLdcInsn(Object value)
    {
        checkVisitCodeCalled();
        checkVisitMaxsNotCalled();
        checkLdcConstant(value);
        super.visitLdcInsn(value);
        insnCount++;
    }

    public void visitIincInsn(int varIndex, int increment)
    {
        checkVisitCodeCalled();
        checkVisitMaxsNotCalled();
        checkUnsignedShort(varIndex, "Invalid local variable index");
        checkSignedShort(increment, "Invalid increment");
        super.visitIincInsn(varIndex, increment);
        insnCount++;
    }

    public transient void visitTableSwitchInsn(int min, int max, Label dflt, Label labels[])
    {
        checkVisitCodeCalled();
        checkVisitMaxsNotCalled();
        if(max < min)
            throw new IllegalArgumentException((new StringBuilder()).append("Max = ").append(max).append(" must be greater than or equal to min = ").append(min).toString());
        checkLabel(dflt, false, "default label");
        if(labels == null || labels.length != (max - min) + 1)
            throw new IllegalArgumentException("There must be max - min + 1 labels");
        for(int i = 0; i < labels.length; i++)
            checkLabel(labels[i], false, (new StringBuilder()).append("label at index ").append(i).toString());

        super.visitTableSwitchInsn(min, max, dflt, labels);
        insnCount++;
    }

    public void visitLookupSwitchInsn(Label dflt, int keys[], Label labels[])
    {
        checkVisitMaxsNotCalled();
        checkVisitCodeCalled();
        checkLabel(dflt, false, "default label");
        if(keys == null || labels == null || keys.length != labels.length)
            throw new IllegalArgumentException("There must be the same number of keys and labels");
        for(int i = 0; i < labels.length; i++)
            checkLabel(labels[i], false, (new StringBuilder()).append("label at index ").append(i).toString());

        super.visitLookupSwitchInsn(dflt, keys, labels);
        insnCount++;
    }

    public void visitMultiANewArrayInsn(String descriptor, int numDimensions)
    {
        checkVisitCodeCalled();
        checkVisitMaxsNotCalled();
        checkDescriptor(version, descriptor, false);
        if(descriptor.charAt(0) != '[')
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid descriptor (must be an array type descriptor): ").append(descriptor).toString());
        if(numDimensions < 1)
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid dimensions (must be greater than 0): ").append(numDimensions).toString());
        if(numDimensions > descriptor.lastIndexOf('[') + 1)
        {
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid dimensions (must not be greater than numDimensions(descriptor)): ").append(numDimensions).toString());
        } else
        {
            super.visitMultiANewArrayInsn(descriptor, numDimensions);
            insnCount++;
            return;
        }
    }

    public AnnotationVisitor visitInsnAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        checkVisitCodeCalled();
        checkVisitMaxsNotCalled();
        int sort = (new TypeReference(typeRef)).getSort();
        if(sort != 67 && sort != 68 && sort != 69 && sort != 70 && sort != 71 && sort != 72 && sort != 73 && sort != 74 && sort != 75)
        {
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid type reference sort 0x").append(Integer.toHexString(sort)).toString());
        } else
        {
            CheckClassAdapter.checkTypeRef(typeRef);
            checkDescriptor(version, descriptor, false);
            return new CheckAnnotationAdapter(super.visitInsnAnnotation(typeRef, typePath, descriptor, visible));
        }
    }

    public void visitTryCatchBlock(Label start, Label end, Label handler, String type)
    {
        checkVisitCodeCalled();
        checkVisitMaxsNotCalled();
        checkLabel(start, false, "start label");
        checkLabel(end, false, "end label");
        checkLabel(handler, false, "handler label");
        if(labelInsnIndices.get(start) != null || labelInsnIndices.get(end) != null || labelInsnIndices.get(handler) != null)
            throw new IllegalStateException("Try catch blocks must be visited before their labels");
        if(type != null)
            checkInternalName(version, type, "type");
        super.visitTryCatchBlock(start, end, handler, type);
        handlers.add(start);
        handlers.add(end);
    }

    public AnnotationVisitor visitTryCatchAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        checkVisitCodeCalled();
        checkVisitMaxsNotCalled();
        int sort = (new TypeReference(typeRef)).getSort();
        if(sort != 66)
        {
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid type reference sort 0x").append(Integer.toHexString(sort)).toString());
        } else
        {
            CheckClassAdapter.checkTypeRef(typeRef);
            checkDescriptor(version, descriptor, false);
            return new CheckAnnotationAdapter(super.visitTryCatchAnnotation(typeRef, typePath, descriptor, visible));
        }
    }

    public void visitLocalVariable(String name, String descriptor, String signature, Label start, Label end, int index)
    {
        checkVisitCodeCalled();
        checkVisitMaxsNotCalled();
        checkUnqualifiedName(version, name, "name");
        checkDescriptor(version, descriptor, false);
        if(signature != null)
            CheckClassAdapter.checkFieldSignature(signature);
        checkLabel(start, true, "start label");
        checkLabel(end, true, "end label");
        checkUnsignedShort(index, "Invalid local variable index");
        int startInsnIndex = ((Integer)labelInsnIndices.get(start)).intValue();
        int endInsnIndex = ((Integer)labelInsnIndices.get(end)).intValue();
        if(endInsnIndex < startInsnIndex)
        {
            throw new IllegalArgumentException("Invalid start and end labels (end must be greater than start)");
        } else
        {
            super.visitLocalVariable(name, descriptor, signature, start, end, index);
            return;
        }
    }

    public AnnotationVisitor visitLocalVariableAnnotation(int typeRef, TypePath typePath, Label start[], Label end[], int index[], String descriptor, boolean visible)
    {
        checkVisitCodeCalled();
        checkVisitMaxsNotCalled();
        int sort = (new TypeReference(typeRef)).getSort();
        if(sort != 64 && sort != 65)
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid type reference sort 0x").append(Integer.toHexString(sort)).toString());
        CheckClassAdapter.checkTypeRef(typeRef);
        checkDescriptor(version, descriptor, false);
        if(start == null || end == null || index == null || end.length != start.length || index.length != start.length)
            throw new IllegalArgumentException("Invalid start, end and index arrays (must be non null and of identical length");
        for(int i = 0; i < start.length; i++)
        {
            checkLabel(start[i], true, "start label");
            checkLabel(end[i], true, "end label");
            checkUnsignedShort(index[i], "Invalid local variable index");
            int startInsnIndex = ((Integer)labelInsnIndices.get(start[i])).intValue();
            int endInsnIndex = ((Integer)labelInsnIndices.get(end[i])).intValue();
            if(endInsnIndex < startInsnIndex)
                throw new IllegalArgumentException("Invalid start and end labels (end must be greater than start)");
        }

        return super.visitLocalVariableAnnotation(typeRef, typePath, start, end, index, descriptor, visible);
    }

    public void visitLineNumber(int line, Label start)
    {
        checkVisitCodeCalled();
        checkVisitMaxsNotCalled();
        checkUnsignedShort(line, "Invalid line number");
        checkLabel(start, true, "start label");
        super.visitLineNumber(line, start);
    }

    public void visitMaxs(int maxStack, int maxLocals)
    {
        checkVisitCodeCalled();
        checkVisitMaxsNotCalled();
        visitMaxCalled = true;
        for(Iterator iterator = referencedLabels.iterator(); iterator.hasNext();)
        {
            Label l = (Label)iterator.next();
            if(labelInsnIndices.get(l) == null)
                throw new IllegalStateException("Undefined label used");
        }

        for(int i = 0; i < handlers.size(); i += 2)
        {
            Integer startInsnIndex = (Integer)labelInsnIndices.get(handlers.get(i));
            Integer endInsnIndex = (Integer)labelInsnIndices.get(handlers.get(i + 1));
            if(endInsnIndex.intValue() <= startInsnIndex.intValue())
                throw new IllegalStateException("Empty try catch block handler range");
        }

        checkUnsignedShort(maxStack, "Invalid max stack");
        checkUnsignedShort(maxLocals, "Invalid max locals");
        super.visitMaxs(maxStack, maxLocals);
    }

    public void visitEnd()
    {
        checkVisitEndNotCalled();
        visitEndCalled = true;
        super.visitEnd();
    }

    private void checkVisitCodeCalled()
    {
        if(!visitCodeCalled)
            throw new IllegalStateException("Cannot visit instructions before visitCode has been called.");
        else
            return;
    }

    private void checkVisitMaxsNotCalled()
    {
        if(visitMaxCalled)
            throw new IllegalStateException("Cannot visit instructions after visitMaxs has been called.");
        else
            return;
    }

    private void checkVisitEndNotCalled()
    {
        if(visitEndCalled)
            throw new IllegalStateException("Cannot visit elements after visitEnd has been called.");
        else
            return;
    }

    private void checkFrameValue(Object value)
    {
        if(value == Opcodes.TOP || value == Opcodes.INTEGER || value == Opcodes.FLOAT || value == Opcodes.LONG || value == Opcodes.DOUBLE || value == Opcodes.NULL || value == Opcodes.UNINITIALIZED_THIS)
            return;
        if(value instanceof String)
            checkInternalName(version, (String)value, "Invalid stack frame value");
        else
        if(value instanceof Label)
            checkLabel((Label)value, false, "label");
        else
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid stack frame value: ").append(value).toString());
    }

    private static void checkOpcodeMethod(int opcode, Method method)
    {
        if(opcode < 0 || opcode > 199 || OPCODE_METHODS[opcode] != method)
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid opcode: ").append(opcode).toString());
        else
            return;
    }

    private static void checkSignedByte(int value, String message)
    {
        if(value < -128 || value > 127)
            throw new IllegalArgumentException((new StringBuilder()).append(message).append(" (must be a signed byte): ").append(value).toString());
        else
            return;
    }

    private static void checkSignedShort(int value, String message)
    {
        if(value < -32768 || value > 32767)
            throw new IllegalArgumentException((new StringBuilder()).append(message).append(" (must be a signed short): ").append(value).toString());
        else
            return;
    }

    private static void checkUnsignedShort(int value, String message)
    {
        if(value < 0 || value > 65535)
            throw new IllegalArgumentException((new StringBuilder()).append(message).append(" (must be an unsigned short): ").append(value).toString());
        else
            return;
    }

    static void checkConstant(Object value)
    {
        if(!(value instanceof Integer) && !(value instanceof Float) && !(value instanceof Long) && !(value instanceof Double) && !(value instanceof String))
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid constant: ").append(value).toString());
        else
            return;
    }

    private void checkLdcConstant(Object value)
    {
        if(value instanceof Type)
        {
            int sort = ((Type)value).getSort();
            if(sort != 10 && sort != 9 && sort != 11)
                throw new IllegalArgumentException("Illegal LDC constant value");
            if(sort != 11 && (version & 0xffff) < 49)
                throw new IllegalArgumentException("ldc of a constant class requires at least version 1.5");
            if(sort == 11 && (version & 0xffff) < 51)
                throw new IllegalArgumentException("ldc of a method type requires at least version 1.7");
        } else
        if(value instanceof Handle)
        {
            if((version & 0xffff) < 51)
                throw new IllegalArgumentException("ldc of a Handle requires at least version 1.7");
            Handle handle = (Handle)value;
            int tag = handle.getTag();
            if(tag < 1 || tag > 9)
                throw new IllegalArgumentException((new StringBuilder()).append("invalid handle tag ").append(tag).toString());
            checkInternalName(version, handle.getOwner(), "handle owner");
            if(tag <= 4)
                checkDescriptor(version, handle.getDesc(), false);
            else
                checkMethodDescriptor(version, handle.getDesc());
            String handleName = handle.getName();
            if(!"<init>".equals(handleName) || tag != 8)
                checkMethodIdentifier(version, handleName, "handle name");
        } else
        if(value instanceof ConstantDynamic)
        {
            if((version & 0xffff) < 55)
                throw new IllegalArgumentException("ldc of a ConstantDynamic requires at least version 11");
            ConstantDynamic constantDynamic = (ConstantDynamic)value;
            checkMethodIdentifier(version, constantDynamic.getName(), "constant dynamic name");
            checkDescriptor(version, constantDynamic.getDescriptor(), false);
            checkLdcConstant(constantDynamic.getBootstrapMethod());
            int bootstrapMethodArgumentCount = constantDynamic.getBootstrapMethodArgumentCount();
            for(int i = 0; i < bootstrapMethodArgumentCount; i++)
                checkLdcConstant(constantDynamic.getBootstrapMethodArgument(i));

        } else
        {
            checkConstant(value);
        }
    }

    static void checkUnqualifiedName(int version, String name, String message)
    {
        checkIdentifier(version, name, 0, -1, message);
    }

    static void checkIdentifier(int version, String name, int startPos, int endPos, String message)
    {
        if(name == null || (endPos != -1 ? endPos <= startPos : name.length() <= startPos))
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid ").append(message).append(" (must not be null or empty)").toString());
        int max = endPos != -1 ? endPos : name.length();
        if((version & 0xffff) >= 49)
        {
            for(int i = startPos; i < max; i = name.offsetByCodePoints(i, 1))
                if(".;[/".indexOf(name.codePointAt(i)) != -1)
                    throw new IllegalArgumentException((new StringBuilder()).append("Invalid ").append(message).append(" (must not contain . ; [ or /): ").append(name).toString());

            return;
        }
        for(int i = startPos; i < max; i = name.offsetByCodePoints(i, 1))
            if(i != startPos ? !Character.isJavaIdentifierPart(name.codePointAt(i)) : !Character.isJavaIdentifierStart(name.codePointAt(i)))
                throw new IllegalArgumentException((new StringBuilder()).append("Invalid ").append(message).append(" (must be a valid Java identifier): ").append(name).toString());

    }

    static void checkMethodIdentifier(int version, String name, String message)
    {
        if(name == null || name.length() == 0)
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid ").append(message).append(" (must not be null or empty)").toString());
        if((version & 0xffff) >= 49)
        {
            for(int i = 0; i < name.length(); i = name.offsetByCodePoints(i, 1))
                if(".;[/<>".indexOf(name.codePointAt(i)) != -1)
                    throw new IllegalArgumentException((new StringBuilder()).append("Invalid ").append(message).append(" (must be a valid unqualified name): ").append(name).toString());

            return;
        }
        for(int i = 0; i < name.length(); i = name.offsetByCodePoints(i, 1))
            if(i != 0 ? !Character.isJavaIdentifierPart(name.codePointAt(i)) : !Character.isJavaIdentifierStart(name.codePointAt(i)))
                throw new IllegalArgumentException((new StringBuilder()).append("Invalid ").append(message).append(" (must be a '<init>', '<clinit>' or a valid Java identifier): ").append(name).toString());

    }

    static void checkInternalName(int version, String name, String message)
    {
        if(name == null || name.length() == 0)
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid ").append(message).append(" (must not be null or empty)").toString());
        if(name.charAt(0) == '[')
            checkDescriptor(version, name, false);
        else
            checkInternalClassName(version, name, message);
    }

    private static void checkInternalClassName(int version, String name, String message)
    {
        try
        {
            int startIndex;
            int slashIndex;
            for(startIndex = 0; (slashIndex = name.indexOf('/', startIndex + 1)) != -1; startIndex = slashIndex + 1)
                checkIdentifier(version, name, startIndex, slashIndex, null);

            checkIdentifier(version, name, startIndex, name.length(), null);
        }
        catch(IllegalArgumentException e)
        {
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid ").append(message).append(" (must be an internal class name): ").append(name).toString(), e);
        }
    }

    static void checkDescriptor(int version, String descriptor, boolean canBeVoid)
    {
        int endPos = checkDescriptor(version, descriptor, 0, canBeVoid);
        if(endPos != descriptor.length())
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid descriptor: ").append(descriptor).toString());
        else
            return;
    }

    private static int checkDescriptor(int version, String descriptor, int startPos, boolean canBeVoid)
    {
        if(descriptor == null || startPos >= descriptor.length())
            throw new IllegalArgumentException("Invalid type descriptor (must not be null or empty)");
        switch(descriptor.charAt(startPos))
        {
        case 86: // 'V'
            if(canBeVoid)
                return startPos + 1;
            else
                throw new IllegalArgumentException((new StringBuilder()).append("Invalid descriptor: ").append(descriptor).toString());

        case 66: // 'B'
        case 67: // 'C'
        case 68: // 'D'
        case 70: // 'F'
        case 73: // 'I'
        case 74: // 'J'
        case 83: // 'S'
        case 90: // 'Z'
            return startPos + 1;

        case 91: // '['
            int pos;
            for(pos = startPos + 1; pos < descriptor.length() && descriptor.charAt(pos) == '['; pos++);
            if(pos < descriptor.length())
                return checkDescriptor(version, descriptor, pos, false);
            else
                throw new IllegalArgumentException((new StringBuilder()).append("Invalid descriptor: ").append(descriptor).toString());

        case 76: // 'L'
            int endPos = descriptor.indexOf(';', startPos);
            if(startPos == -1 || endPos - startPos < 2)
                throw new IllegalArgumentException((new StringBuilder()).append("Invalid descriptor: ").append(descriptor).toString());
            try
            {
                checkInternalClassName(version, descriptor.substring(startPos + 1, endPos), null);
            }
            catch(IllegalArgumentException e)
            {
                throw new IllegalArgumentException((new StringBuilder()).append("Invalid descriptor: ").append(descriptor).toString(), e);
            }
            return endPos + 1;

        case 69: // 'E'
        case 71: // 'G'
        case 72: // 'H'
        case 75: // 'K'
        case 77: // 'M'
        case 78: // 'N'
        case 79: // 'O'
        case 80: // 'P'
        case 81: // 'Q'
        case 82: // 'R'
        case 84: // 'T'
        case 85: // 'U'
        case 87: // 'W'
        case 88: // 'X'
        case 89: // 'Y'
        default:
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid descriptor: ").append(descriptor).toString());
        }
    }

    static void checkMethodDescriptor(int version, String descriptor)
    {
        if(descriptor == null || descriptor.length() == 0)
            throw new IllegalArgumentException("Invalid method descriptor (must not be null or empty)");
        if(descriptor.charAt(0) != '(' || descriptor.length() < 3)
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid descriptor: ").append(descriptor).toString());
        int pos = 1;
        if(descriptor.charAt(pos) != ')')
            do
            {
                if(descriptor.charAt(pos) == 'V')
                    throw new IllegalArgumentException((new StringBuilder()).append("Invalid descriptor: ").append(descriptor).toString());
                pos = checkDescriptor(version, descriptor, pos, false);
            } while(pos < descriptor.length() && descriptor.charAt(pos) != ')');
        pos = checkDescriptor(version, descriptor, pos + 1, true);
        if(pos != descriptor.length())
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid descriptor: ").append(descriptor).toString());
        else
            return;
    }

    private void checkLabel(Label label, boolean checkVisited, String message)
    {
        if(label == null)
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid ").append(message).append(" (must not be null)").toString());
        if(checkVisited && labelInsnIndices.get(label) == null)
        {
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid ").append(message).append(" (must be visited first)").toString());
        } else
        {
            referencedLabels.add(label);
            return;
        }
    }

    private static final Method OPCODE_METHODS[];
    private static final String INVALID = "Invalid ";
    private static final String INVALID_DESCRIPTOR = "Invalid descriptor: ";
    private static final String INVALID_TYPE_REFERENCE = "Invalid type reference sort 0x";
    private static final String INVALID_LOCAL_VARIABLE_INDEX = "Invalid local variable index";
    private static final String MUST_NOT_BE_NULL_OR_EMPTY = " (must not be null or empty)";
    private static final String START_LABEL = "start label";
    private static final String END_LABEL = "end label";
    public int version;
    private int access;
    private int visibleAnnotableParameterCount;
    private int invisibleAnnotableParameterCount;
    private boolean visitCodeCalled;
    private boolean visitMaxCalled;
    private boolean visitEndCalled;
    private int insnCount;
    private final Map labelInsnIndices;
    private Set referencedLabels;
    private int lastFrameInsnIndex;
    private int numExpandedFrames;
    private int numCompressedFrames;
    private List handlers;

    static 
    {
        OPCODE_METHODS = (new Method[] {
            Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, 
            Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INT_INSN, Method.VISIT_INT_INSN, null, null, 
            null, Method.VISIT_VAR_INSN, Method.VISIT_VAR_INSN, Method.VISIT_VAR_INSN, Method.VISIT_VAR_INSN, Method.VISIT_VAR_INSN, null, null, null, null, 
            null, null, null, null, null, null, null, null, null, null, 
            null, null, null, null, null, null, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, 
            Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_VAR_INSN, Method.VISIT_VAR_INSN, Method.VISIT_VAR_INSN, Method.VISIT_VAR_INSN, Method.VISIT_VAR_INSN, null, 
            null, null, null, null, null, null, null, null, null, null, 
            null, null, null, null, null, null, null, null, null, Method.VISIT_INSN, 
            Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, 
            Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, 
            Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, 
            Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, 
            Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, 
            Method.VISIT_INSN, Method.VISIT_INSN, null, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, 
            Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, 
            Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_JUMP_INSN, Method.VISIT_JUMP_INSN, Method.VISIT_JUMP_INSN, Method.VISIT_JUMP_INSN, Method.VISIT_JUMP_INSN, Method.VISIT_JUMP_INSN, Method.VISIT_JUMP_INSN, 
            Method.VISIT_JUMP_INSN, Method.VISIT_JUMP_INSN, Method.VISIT_JUMP_INSN, Method.VISIT_JUMP_INSN, Method.VISIT_JUMP_INSN, Method.VISIT_JUMP_INSN, Method.VISIT_JUMP_INSN, Method.VISIT_JUMP_INSN, Method.VISIT_JUMP_INSN, Method.VISIT_VAR_INSN, 
            null, null, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_FIELD_INSN, Method.VISIT_FIELD_INSN, 
            Method.VISIT_FIELD_INSN, Method.VISIT_FIELD_INSN, Method.VISIT_METHOD_INSN, Method.VISIT_METHOD_INSN, Method.VISIT_METHOD_INSN, Method.VISIT_METHOD_INSN, null, Method.VISIT_TYPE_INSN, Method.VISIT_INT_INSN, Method.VISIT_TYPE_INSN, 
            Method.VISIT_INSN, Method.VISIT_INSN, Method.VISIT_TYPE_INSN, Method.VISIT_TYPE_INSN, Method.VISIT_INSN, Method.VISIT_INSN, null, null, Method.VISIT_JUMP_INSN, Method.VISIT_JUMP_INSN
        });
    }
}
