// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodNode.java

package org.objectweb.asm.tree;

import java.util.ArrayList;
import java.util.List;
import org.objectweb.asm.*;

// Referenced classes of package org.objectweb.asm.tree:
//            InsnList, Util, ParameterNode, AnnotationNode, 
//            TypeAnnotationNode, FrameNode, InsnNode, IntInsnNode, 
//            VarInsnNode, TypeInsnNode, FieldInsnNode, MethodInsnNode, 
//            InvokeDynamicInsnNode, JumpInsnNode, LdcInsnNode, IincInsnNode, 
//            TableSwitchInsnNode, LookupSwitchInsnNode, MultiANewArrayInsnNode, AbstractInsnNode, 
//            TryCatchBlockNode, LocalVariableNode, LocalVariableAnnotationNode, LineNumberNode, 
//            LabelNode, UnsupportedClassVersionException

public class MethodNode extends MethodVisitor
{

    public MethodNode()
    {
        this(0x90000);
        if(getClass() != org/objectweb/asm/tree/MethodNode)
            throw new IllegalStateException();
        else
            return;
    }

    public MethodNode(int api)
    {
        super(api);
        instructions = new InsnList();
    }

    public MethodNode(int access, String name, String descriptor, String signature, String exceptions[])
    {
        this(0x90000, access, name, descriptor, signature, exceptions);
        if(getClass() != org/objectweb/asm/tree/MethodNode)
            throw new IllegalStateException();
        else
            return;
    }

    public MethodNode(int api, int access, String name, String descriptor, String signature, String exceptions[])
    {
        super(api);
        this.access = access;
        this.name = name;
        desc = descriptor;
        this.signature = signature;
        this.exceptions = Util.asArrayList(exceptions);
        if((access & 0x400) == 0)
            localVariables = new ArrayList(5);
        tryCatchBlocks = new ArrayList();
        instructions = new InsnList();
    }

    public void visitParameter(String name, int access)
    {
        if(parameters == null)
            parameters = new ArrayList(5);
        parameters.add(new ParameterNode(name, access));
    }

    public AnnotationVisitor visitAnnotationDefault()
    {
        return new AnnotationNode(new ArrayList(0) {

            public boolean add(Object o)
            {
                annotationDefault = o;
                return super.add(o);
            }

            final MethodNode this$0;

            
            {
                this.this$0 = MethodNode.this;
                super(arg0);
            }
        }
);
    }

    public AnnotationVisitor visitAnnotation(String descriptor, boolean visible)
    {
        AnnotationNode annotation = new AnnotationNode(descriptor);
        if(visible)
            visibleAnnotations = Util.add(visibleAnnotations, annotation);
        else
            invisibleAnnotations = Util.add(invisibleAnnotations, annotation);
        return annotation;
    }

    public AnnotationVisitor visitTypeAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        TypeAnnotationNode typeAnnotation = new TypeAnnotationNode(typeRef, typePath, descriptor);
        if(visible)
            visibleTypeAnnotations = Util.add(visibleTypeAnnotations, typeAnnotation);
        else
            invisibleTypeAnnotations = Util.add(invisibleTypeAnnotations, typeAnnotation);
        return typeAnnotation;
    }

    public void visitAnnotableParameterCount(int parameterCount, boolean visible)
    {
        if(visible)
            visibleAnnotableParameterCount = parameterCount;
        else
            invisibleAnnotableParameterCount = parameterCount;
    }

    public AnnotationVisitor visitParameterAnnotation(int parameter, String descriptor, boolean visible)
    {
        AnnotationNode annotation = new AnnotationNode(descriptor);
        if(visible)
        {
            if(visibleParameterAnnotations == null)
            {
                int params = Type.getArgumentTypes(desc).length;
                visibleParameterAnnotations = new List[params];
            }
            visibleParameterAnnotations[parameter] = Util.add(visibleParameterAnnotations[parameter], annotation);
        } else
        {
            if(invisibleParameterAnnotations == null)
            {
                int params = Type.getArgumentTypes(desc).length;
                invisibleParameterAnnotations = new List[params];
            }
            invisibleParameterAnnotations[parameter] = Util.add(invisibleParameterAnnotations[parameter], annotation);
        }
        return annotation;
    }

    public void visitAttribute(Attribute attribute)
    {
        attrs = Util.add(attrs, attribute);
    }

    public void visitCode()
    {
    }

    public void visitFrame(int type, int numLocal, Object local[], int numStack, Object stack[])
    {
        instructions.add(new FrameNode(type, numLocal, local != null ? getLabelNodes(local) : null, numStack, stack != null ? getLabelNodes(stack) : null));
    }

    public void visitInsn(int opcode)
    {
        instructions.add(new InsnNode(opcode));
    }

    public void visitIntInsn(int opcode, int operand)
    {
        instructions.add(new IntInsnNode(opcode, operand));
    }

    public void visitVarInsn(int opcode, int varIndex)
    {
        instructions.add(new VarInsnNode(opcode, varIndex));
    }

    public void visitTypeInsn(int opcode, String type)
    {
        instructions.add(new TypeInsnNode(opcode, type));
    }

    public void visitFieldInsn(int opcode, String owner, String name, String descriptor)
    {
        instructions.add(new FieldInsnNode(opcode, owner, name, descriptor));
    }

    public void visitMethodInsn(int opcodeAndSource, String owner, String name, String descriptor, boolean isInterface)
    {
        if(api < 0x50000 && (opcodeAndSource & 0x100) == 0)
        {
            super.visitMethodInsn(opcodeAndSource, owner, name, descriptor, isInterface);
            return;
        } else
        {
            int opcode = opcodeAndSource & 0xfffffeff;
            instructions.add(new MethodInsnNode(opcode, owner, name, descriptor, isInterface));
            return;
        }
    }

    public transient void visitInvokeDynamicInsn(String name, String descriptor, Handle bootstrapMethodHandle, Object bootstrapMethodArguments[])
    {
        instructions.add(new InvokeDynamicInsnNode(name, descriptor, bootstrapMethodHandle, bootstrapMethodArguments));
    }

    public void visitJumpInsn(int opcode, Label label)
    {
        instructions.add(new JumpInsnNode(opcode, getLabelNode(label)));
    }

    public void visitLabel(Label label)
    {
        instructions.add(getLabelNode(label));
    }

    public void visitLdcInsn(Object value)
    {
        instructions.add(new LdcInsnNode(value));
    }

    public void visitIincInsn(int varIndex, int increment)
    {
        instructions.add(new IincInsnNode(varIndex, increment));
    }

    public transient void visitTableSwitchInsn(int min, int max, Label dflt, Label labels[])
    {
        instructions.add(new TableSwitchInsnNode(min, max, getLabelNode(dflt), getLabelNodes(labels)));
    }

    public void visitLookupSwitchInsn(Label dflt, int keys[], Label labels[])
    {
        instructions.add(new LookupSwitchInsnNode(getLabelNode(dflt), keys, getLabelNodes(labels)));
    }

    public void visitMultiANewArrayInsn(String descriptor, int numDimensions)
    {
        instructions.add(new MultiANewArrayInsnNode(descriptor, numDimensions));
    }

    public AnnotationVisitor visitInsnAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        AbstractInsnNode currentInsn;
        for(currentInsn = instructions.getLast(); currentInsn.getOpcode() == -1; currentInsn = currentInsn.getPrevious());
        TypeAnnotationNode typeAnnotation = new TypeAnnotationNode(typeRef, typePath, descriptor);
        if(visible)
            currentInsn.visibleTypeAnnotations = Util.add(currentInsn.visibleTypeAnnotations, typeAnnotation);
        else
            currentInsn.invisibleTypeAnnotations = Util.add(currentInsn.invisibleTypeAnnotations, typeAnnotation);
        return typeAnnotation;
    }

    public void visitTryCatchBlock(Label start, Label end, Label handler, String type)
    {
        TryCatchBlockNode tryCatchBlock = new TryCatchBlockNode(getLabelNode(start), getLabelNode(end), getLabelNode(handler), type);
        tryCatchBlocks = Util.add(tryCatchBlocks, tryCatchBlock);
    }

    public AnnotationVisitor visitTryCatchAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        TryCatchBlockNode tryCatchBlock = (TryCatchBlockNode)tryCatchBlocks.get((typeRef & 0xffff00) >> 8);
        TypeAnnotationNode typeAnnotation = new TypeAnnotationNode(typeRef, typePath, descriptor);
        if(visible)
            tryCatchBlock.visibleTypeAnnotations = Util.add(tryCatchBlock.visibleTypeAnnotations, typeAnnotation);
        else
            tryCatchBlock.invisibleTypeAnnotations = Util.add(tryCatchBlock.invisibleTypeAnnotations, typeAnnotation);
        return typeAnnotation;
    }

    public void visitLocalVariable(String name, String descriptor, String signature, Label start, Label end, int index)
    {
        LocalVariableNode localVariable = new LocalVariableNode(name, descriptor, signature, getLabelNode(start), getLabelNode(end), index);
        localVariables = Util.add(localVariables, localVariable);
    }

    public AnnotationVisitor visitLocalVariableAnnotation(int typeRef, TypePath typePath, Label start[], Label end[], int index[], String descriptor, boolean visible)
    {
        LocalVariableAnnotationNode localVariableAnnotation = new LocalVariableAnnotationNode(typeRef, typePath, getLabelNodes(start), getLabelNodes(end), index, descriptor);
        if(visible)
            visibleLocalVariableAnnotations = Util.add(visibleLocalVariableAnnotations, localVariableAnnotation);
        else
            invisibleLocalVariableAnnotations = Util.add(invisibleLocalVariableAnnotations, localVariableAnnotation);
        return localVariableAnnotation;
    }

    public void visitLineNumber(int line, Label start)
    {
        instructions.add(new LineNumberNode(line, getLabelNode(start)));
    }

    public void visitMaxs(int maxStack, int maxLocals)
    {
        this.maxStack = maxStack;
        this.maxLocals = maxLocals;
    }

    public void visitEnd()
    {
    }

    protected LabelNode getLabelNode(Label label)
    {
        if(!(label.info instanceof LabelNode))
            label.info = new LabelNode();
        return (LabelNode)label.info;
    }

    private LabelNode[] getLabelNodes(Label labels[])
    {
        LabelNode labelNodes[] = new LabelNode[labels.length];
        int i = 0;
        for(int n = labels.length; i < n; i++)
            labelNodes[i] = getLabelNode(labels[i]);

        return labelNodes;
    }

    private Object[] getLabelNodes(Object objects[])
    {
        Object labelNodes[] = new Object[objects.length];
        int i = 0;
        for(int n = objects.length; i < n; i++)
        {
            Object o = objects[i];
            if(o instanceof Label)
                o = getLabelNode((Label)o);
            labelNodes[i] = o;
        }

        return labelNodes;
    }

    public void check(int api)
    {
        if(api == 0x40000)
        {
            if(parameters != null && !parameters.isEmpty())
                throw new UnsupportedClassVersionException();
            if(visibleTypeAnnotations != null && !visibleTypeAnnotations.isEmpty())
                throw new UnsupportedClassVersionException();
            if(invisibleTypeAnnotations != null && !invisibleTypeAnnotations.isEmpty())
                throw new UnsupportedClassVersionException();
            if(tryCatchBlocks != null)
            {
                for(int i = tryCatchBlocks.size() - 1; i >= 0; i--)
                {
                    TryCatchBlockNode tryCatchBlock = (TryCatchBlockNode)tryCatchBlocks.get(i);
                    if(tryCatchBlock.visibleTypeAnnotations != null && !tryCatchBlock.visibleTypeAnnotations.isEmpty())
                        throw new UnsupportedClassVersionException();
                    if(tryCatchBlock.invisibleTypeAnnotations != null && !tryCatchBlock.invisibleTypeAnnotations.isEmpty())
                        throw new UnsupportedClassVersionException();
                }

            }
            for(int i = instructions.size() - 1; i >= 0; i--)
            {
                AbstractInsnNode insn = instructions.get(i);
                if(insn.visibleTypeAnnotations != null && !insn.visibleTypeAnnotations.isEmpty())
                    throw new UnsupportedClassVersionException();
                if(insn.invisibleTypeAnnotations != null && !insn.invisibleTypeAnnotations.isEmpty())
                    throw new UnsupportedClassVersionException();
                if(insn instanceof MethodInsnNode)
                {
                    boolean isInterface = ((MethodInsnNode)insn).itf;
                    if(isInterface != (insn.opcode == 185))
                        throw new UnsupportedClassVersionException();
                    continue;
                }
                if(!(insn instanceof LdcInsnNode))
                    continue;
                Object value = ((LdcInsnNode)insn).cst;
                if((value instanceof Handle) || (value instanceof Type) && ((Type)value).getSort() == 11)
                    throw new UnsupportedClassVersionException();
            }

            if(visibleLocalVariableAnnotations != null && !visibleLocalVariableAnnotations.isEmpty())
                throw new UnsupportedClassVersionException();
            if(invisibleLocalVariableAnnotations != null && !invisibleLocalVariableAnnotations.isEmpty())
                throw new UnsupportedClassVersionException();
        }
        if(api < 0x70000)
        {
            for(int i = instructions.size() - 1; i >= 0; i--)
            {
                AbstractInsnNode insn = instructions.get(i);
                if(!(insn instanceof LdcInsnNode))
                    continue;
                Object value = ((LdcInsnNode)insn).cst;
                if(value instanceof ConstantDynamic)
                    throw new UnsupportedClassVersionException();
            }

        }
    }

    public void accept(ClassVisitor classVisitor)
    {
        String exceptionsArray[] = exceptions != null ? (String[])exceptions.toArray(new String[0]) : null;
        MethodVisitor methodVisitor = classVisitor.visitMethod(access, name, desc, signature, exceptionsArray);
        if(methodVisitor != null)
            accept(methodVisitor);
    }

    public void accept(MethodVisitor methodVisitor)
    {
        if(parameters != null)
        {
            int i = 0;
            for(int n = parameters.size(); i < n; i++)
                ((ParameterNode)parameters.get(i)).accept(methodVisitor);

        }
        if(annotationDefault != null)
        {
            AnnotationVisitor annotationVisitor = methodVisitor.visitAnnotationDefault();
            AnnotationNode.accept(annotationVisitor, null, annotationDefault);
            if(annotationVisitor != null)
                annotationVisitor.visitEnd();
        }
        if(visibleAnnotations != null)
        {
            int i = 0;
            for(int n = visibleAnnotations.size(); i < n; i++)
            {
                AnnotationNode annotation = (AnnotationNode)visibleAnnotations.get(i);
                annotation.accept(methodVisitor.visitAnnotation(annotation.desc, true));
            }

        }
        if(invisibleAnnotations != null)
        {
            int i = 0;
            for(int n = invisibleAnnotations.size(); i < n; i++)
            {
                AnnotationNode annotation = (AnnotationNode)invisibleAnnotations.get(i);
                annotation.accept(methodVisitor.visitAnnotation(annotation.desc, false));
            }

        }
        if(visibleTypeAnnotations != null)
        {
            int i = 0;
            for(int n = visibleTypeAnnotations.size(); i < n; i++)
            {
                TypeAnnotationNode typeAnnotation = (TypeAnnotationNode)visibleTypeAnnotations.get(i);
                typeAnnotation.accept(methodVisitor.visitTypeAnnotation(typeAnnotation.typeRef, typeAnnotation.typePath, typeAnnotation.desc, true));
            }

        }
        if(invisibleTypeAnnotations != null)
        {
            int i = 0;
            for(int n = invisibleTypeAnnotations.size(); i < n; i++)
            {
                TypeAnnotationNode typeAnnotation = (TypeAnnotationNode)invisibleTypeAnnotations.get(i);
                typeAnnotation.accept(methodVisitor.visitTypeAnnotation(typeAnnotation.typeRef, typeAnnotation.typePath, typeAnnotation.desc, false));
            }

        }
        if(visibleAnnotableParameterCount > 0)
            methodVisitor.visitAnnotableParameterCount(visibleAnnotableParameterCount, true);
        if(visibleParameterAnnotations != null)
        {
            int i = 0;
            for(int n = visibleParameterAnnotations.length; i < n; i++)
            {
                List parameterAnnotations = visibleParameterAnnotations[i];
                if(parameterAnnotations == null)
                    continue;
                int j = 0;
                for(int m = parameterAnnotations.size(); j < m; j++)
                {
                    AnnotationNode annotation = (AnnotationNode)parameterAnnotations.get(j);
                    annotation.accept(methodVisitor.visitParameterAnnotation(i, annotation.desc, true));
                }

            }

        }
        if(invisibleAnnotableParameterCount > 0)
            methodVisitor.visitAnnotableParameterCount(invisibleAnnotableParameterCount, false);
        if(invisibleParameterAnnotations != null)
        {
            int i = 0;
            for(int n = invisibleParameterAnnotations.length; i < n; i++)
            {
                List parameterAnnotations = invisibleParameterAnnotations[i];
                if(parameterAnnotations == null)
                    continue;
                int j = 0;
                for(int m = parameterAnnotations.size(); j < m; j++)
                {
                    AnnotationNode annotation = (AnnotationNode)parameterAnnotations.get(j);
                    annotation.accept(methodVisitor.visitParameterAnnotation(i, annotation.desc, false));
                }

            }

        }
        if(visited)
            instructions.resetLabels();
        if(attrs != null)
        {
            int i = 0;
            for(int n = attrs.size(); i < n; i++)
                methodVisitor.visitAttribute((Attribute)attrs.get(i));

        }
        if(instructions.size() > 0)
        {
            methodVisitor.visitCode();
            if(tryCatchBlocks != null)
            {
                int i = 0;
                for(int n = tryCatchBlocks.size(); i < n; i++)
                {
                    ((TryCatchBlockNode)tryCatchBlocks.get(i)).updateIndex(i);
                    ((TryCatchBlockNode)tryCatchBlocks.get(i)).accept(methodVisitor);
                }

            }
            instructions.accept(methodVisitor);
            if(localVariables != null)
            {
                int i = 0;
                for(int n = localVariables.size(); i < n; i++)
                    ((LocalVariableNode)localVariables.get(i)).accept(methodVisitor);

            }
            if(visibleLocalVariableAnnotations != null)
            {
                int i = 0;
                for(int n = visibleLocalVariableAnnotations.size(); i < n; i++)
                    ((LocalVariableAnnotationNode)visibleLocalVariableAnnotations.get(i)).accept(methodVisitor, true);

            }
            if(invisibleLocalVariableAnnotations != null)
            {
                int i = 0;
                for(int n = invisibleLocalVariableAnnotations.size(); i < n; i++)
                    ((LocalVariableAnnotationNode)invisibleLocalVariableAnnotations.get(i)).accept(methodVisitor, false);

            }
            methodVisitor.visitMaxs(maxStack, maxLocals);
            visited = true;
        }
        methodVisitor.visitEnd();
    }

    public int access;
    public String name;
    public String desc;
    public String signature;
    public List exceptions;
    public List parameters;
    public List visibleAnnotations;
    public List invisibleAnnotations;
    public List visibleTypeAnnotations;
    public List invisibleTypeAnnotations;
    public List attrs;
    public Object annotationDefault;
    public int visibleAnnotableParameterCount;
    public List visibleParameterAnnotations[];
    public int invisibleAnnotableParameterCount;
    public List invisibleParameterAnnotations[];
    public InsnList instructions;
    public List tryCatchBlocks;
    public int maxStack;
    public int maxLocals;
    public List localVariables;
    public List visibleLocalVariableAnnotations;
    public List invisibleLocalVariableAnnotations;
    private boolean visited;
}
