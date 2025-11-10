// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodWriter.java

package org.objectweb.asm;


// Referenced classes of package org.objectweb.asm:
//            MethodVisitor, Attribute, ByteVector, SymbolTable, 
//            Symbol, Type, Label, AnnotationWriter, 
//            CurrentFrame, Frame, Opcodes, Handler, 
//            TypePath, Edge, ClassReader, MethodTooLargeException, 
//            AnnotationVisitor, Handle

final class MethodWriter extends MethodVisitor
{

    MethodWriter(SymbolTable symbolTable, int access, String name, String descriptor, String signature, String exceptions[], int compute)
    {
        super(0x90000);
        this.symbolTable = symbolTable;
        accessFlags = "<init>".equals(name) ? access | 0x40000 : access;
        nameIndex = symbolTable.addConstantUtf8(name);
        this.name = name;
        descriptorIndex = symbolTable.addConstantUtf8(descriptor);
        this.descriptor = descriptor;
        signatureIndex = signature != null ? symbolTable.addConstantUtf8(signature) : 0;
        if(exceptions != null && exceptions.length > 0)
        {
            numberOfExceptions = exceptions.length;
            exceptionIndexTable = new int[numberOfExceptions];
            for(int i = 0; i < numberOfExceptions; i++)
                exceptionIndexTable[i] = symbolTable.addConstantClass(exceptions[i]).index;

        } else
        {
            numberOfExceptions = 0;
            exceptionIndexTable = null;
        }
        this.compute = compute;
        if(compute != 0)
        {
            int argumentsSize = Type.getArgumentsAndReturnSizes(descriptor) >> 2;
            if((access & 8) != 0)
                argumentsSize--;
            maxLocals = argumentsSize;
            currentLocals = argumentsSize;
            firstBasicBlock = new Label();
            visitLabel(firstBasicBlock);
        }
    }

    boolean hasFrames()
    {
        return stackMapTableNumberOfEntries > 0;
    }

    boolean hasAsmInstructions()
    {
        return hasAsmInstructions;
    }

    public void visitParameter(String name, int access)
    {
        if(parameters == null)
            parameters = new ByteVector();
        parametersCount++;
        parameters.putShort(name != null ? symbolTable.addConstantUtf8(name) : 0).putShort(access);
    }

    public AnnotationVisitor visitAnnotationDefault()
    {
        defaultValue = new ByteVector();
        return new AnnotationWriter(symbolTable, false, defaultValue, null);
    }

    public AnnotationVisitor visitAnnotation(String descriptor, boolean visible)
    {
        if(visible)
            return lastRuntimeVisibleAnnotation = AnnotationWriter.create(symbolTable, descriptor, lastRuntimeVisibleAnnotation);
        else
            return lastRuntimeInvisibleAnnotation = AnnotationWriter.create(symbolTable, descriptor, lastRuntimeInvisibleAnnotation);
    }

    public AnnotationVisitor visitTypeAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        if(visible)
            return lastRuntimeVisibleTypeAnnotation = AnnotationWriter.create(symbolTable, typeRef, typePath, descriptor, lastRuntimeVisibleTypeAnnotation);
        else
            return lastRuntimeInvisibleTypeAnnotation = AnnotationWriter.create(symbolTable, typeRef, typePath, descriptor, lastRuntimeInvisibleTypeAnnotation);
    }

    public void visitAnnotableParameterCount(int parameterCount, boolean visible)
    {
        if(visible)
            visibleAnnotableParameterCount = parameterCount;
        else
            invisibleAnnotableParameterCount = parameterCount;
    }

    public AnnotationVisitor visitParameterAnnotation(int parameter, String annotationDescriptor, boolean visible)
    {
        if(visible)
        {
            if(lastRuntimeVisibleParameterAnnotations == null)
                lastRuntimeVisibleParameterAnnotations = new AnnotationWriter[Type.getArgumentTypes(descriptor).length];
            return lastRuntimeVisibleParameterAnnotations[parameter] = AnnotationWriter.create(symbolTable, annotationDescriptor, lastRuntimeVisibleParameterAnnotations[parameter]);
        }
        if(lastRuntimeInvisibleParameterAnnotations == null)
            lastRuntimeInvisibleParameterAnnotations = new AnnotationWriter[Type.getArgumentTypes(descriptor).length];
        return lastRuntimeInvisibleParameterAnnotations[parameter] = AnnotationWriter.create(symbolTable, annotationDescriptor, lastRuntimeInvisibleParameterAnnotations[parameter]);
    }

    public void visitAttribute(Attribute attribute)
    {
        if(attribute.isCodeAttribute())
        {
            attribute.nextAttribute = firstCodeAttribute;
            firstCodeAttribute = attribute;
        } else
        {
            attribute.nextAttribute = firstAttribute;
            firstAttribute = attribute;
        }
    }

    public void visitCode()
    {
    }

    public void visitFrame(int type, int numLocal, Object local[], int numStack, Object stack[])
    {
        if(compute == 4)
            return;
        if(compute == 3)
        {
            if(currentBasicBlock.frame == null)
            {
                currentBasicBlock.frame = new CurrentFrame(currentBasicBlock);
                currentBasicBlock.frame.setInputFrameFromDescriptor(symbolTable, accessFlags, descriptor, numLocal);
                currentBasicBlock.frame.accept(this);
            } else
            {
                if(type == -1)
                    currentBasicBlock.frame.setInputFrameFromApiFormat(symbolTable, numLocal, local, numStack, stack);
                currentBasicBlock.frame.accept(this);
            }
        } else
        if(type == -1)
        {
            if(previousFrame == null)
            {
                int argumentsSize = Type.getArgumentsAndReturnSizes(descriptor) >> 2;
                Frame implicitFirstFrame = new Frame(new Label());
                implicitFirstFrame.setInputFrameFromDescriptor(symbolTable, accessFlags, descriptor, argumentsSize);
                implicitFirstFrame.accept(this);
            }
            currentLocals = numLocal;
            int frameIndex = visitFrameStart(code.length, numLocal, numStack);
            for(int i = 0; i < numLocal; i++)
                currentFrame[frameIndex++] = Frame.getAbstractTypeFromApiFormat(symbolTable, local[i]);

            for(int i = 0; i < numStack; i++)
                currentFrame[frameIndex++] = Frame.getAbstractTypeFromApiFormat(symbolTable, stack[i]);

            visitFrameEnd();
        } else
        {
            if(symbolTable.getMajorVersion() < 50)
                throw new IllegalArgumentException("Class versions V1_5 or less must use F_NEW frames.");
            int offsetDelta;
            if(stackMapTableEntries == null)
            {
                stackMapTableEntries = new ByteVector();
                offsetDelta = code.length;
            } else
            {
                offsetDelta = code.length - previousFrameOffset - 1;
                if(offsetDelta < 0)
                    if(type == 3)
                        return;
                    else
                        throw new IllegalStateException();
            }
            switch(type)
            {
            case 0: // '\0'
                currentLocals = numLocal;
                stackMapTableEntries.putByte(255).putShort(offsetDelta).putShort(numLocal);
                for(int i = 0; i < numLocal; i++)
                    putFrameType(local[i]);

                stackMapTableEntries.putShort(numStack);
                for(int i = 0; i < numStack; i++)
                    putFrameType(stack[i]);

                break;

            case 1: // '\001'
                currentLocals += numLocal;
                stackMapTableEntries.putByte(251 + numLocal).putShort(offsetDelta);
                for(int i = 0; i < numLocal; i++)
                    putFrameType(local[i]);

                break;

            case 2: // '\002'
                currentLocals -= numLocal;
                stackMapTableEntries.putByte(251 - numLocal).putShort(offsetDelta);
                break;

            case 3: // '\003'
                if(offsetDelta < 64)
                    stackMapTableEntries.putByte(offsetDelta);
                else
                    stackMapTableEntries.putByte(251).putShort(offsetDelta);
                break;

            case 4: // '\004'
                if(offsetDelta < 64)
                    stackMapTableEntries.putByte(64 + offsetDelta);
                else
                    stackMapTableEntries.putByte(247).putShort(offsetDelta);
                putFrameType(stack[0]);
                break;

            default:
                throw new IllegalArgumentException();
            }
            previousFrameOffset = code.length;
            stackMapTableNumberOfEntries++;
        }
        if(compute == 2)
        {
            relativeStackSize = numStack;
            for(int i = 0; i < numStack; i++)
                if(stack[i] == Opcodes.LONG || stack[i] == Opcodes.DOUBLE)
                    relativeStackSize++;

            if(relativeStackSize > maxRelativeStackSize)
                maxRelativeStackSize = relativeStackSize;
        }
        maxStack = Math.max(maxStack, numStack);
        maxLocals = Math.max(maxLocals, currentLocals);
    }

    public void visitInsn(int opcode)
    {
        lastBytecodeOffset = code.length;
        code.putByte(opcode);
        if(currentBasicBlock != null)
        {
            if(compute == 4 || compute == 3)
            {
                currentBasicBlock.frame.execute(opcode, 0, null, null);
            } else
            {
                int size = relativeStackSize + STACK_SIZE_DELTA[opcode];
                if(size > maxRelativeStackSize)
                    maxRelativeStackSize = size;
                relativeStackSize = size;
            }
            if(opcode >= 172 && opcode <= 177 || opcode == 191)
                endCurrentBasicBlockWithNoSuccessor();
        }
    }

    public void visitIntInsn(int opcode, int operand)
    {
        lastBytecodeOffset = code.length;
        if(opcode == 17)
            code.put12(opcode, operand);
        else
            code.put11(opcode, operand);
        if(currentBasicBlock != null)
            if(compute == 4 || compute == 3)
                currentBasicBlock.frame.execute(opcode, operand, null, null);
            else
            if(opcode != 188)
            {
                int size = relativeStackSize + 1;
                if(size > maxRelativeStackSize)
                    maxRelativeStackSize = size;
                relativeStackSize = size;
            }
    }

    public void visitVarInsn(int opcode, int varIndex)
    {
        lastBytecodeOffset = code.length;
        if(varIndex < 4 && opcode != 169)
        {
            int optimizedOpcode;
            if(opcode < 54)
                optimizedOpcode = 26 + (opcode - 21 << 2) + varIndex;
            else
                optimizedOpcode = 59 + (opcode - 54 << 2) + varIndex;
            code.putByte(optimizedOpcode);
        } else
        if(varIndex >= 256)
            code.putByte(196).put12(opcode, varIndex);
        else
            code.put11(opcode, varIndex);
        if(currentBasicBlock != null)
            if(compute == 4 || compute == 3)
                currentBasicBlock.frame.execute(opcode, varIndex, null, null);
            else
            if(opcode == 169)
            {
                currentBasicBlock.flags |= 0x40;
                currentBasicBlock.outputStackSize = (short)relativeStackSize;
                endCurrentBasicBlockWithNoSuccessor();
            } else
            {
                int size = relativeStackSize + STACK_SIZE_DELTA[opcode];
                if(size > maxRelativeStackSize)
                    maxRelativeStackSize = size;
                relativeStackSize = size;
            }
        if(compute != 0)
        {
            int currentMaxLocals;
            if(opcode == 22 || opcode == 24 || opcode == 55 || opcode == 57)
                currentMaxLocals = varIndex + 2;
            else
                currentMaxLocals = varIndex + 1;
            if(currentMaxLocals > maxLocals)
                maxLocals = currentMaxLocals;
        }
        if(opcode >= 54 && compute == 4 && firstHandler != null)
            visitLabel(new Label());
    }

    public void visitTypeInsn(int opcode, String type)
    {
        lastBytecodeOffset = code.length;
        Symbol typeSymbol = symbolTable.addConstantClass(type);
        code.put12(opcode, typeSymbol.index);
        if(currentBasicBlock != null)
            if(compute == 4 || compute == 3)
                currentBasicBlock.frame.execute(opcode, lastBytecodeOffset, typeSymbol, symbolTable);
            else
            if(opcode == 187)
            {
                int size = relativeStackSize + 1;
                if(size > maxRelativeStackSize)
                    maxRelativeStackSize = size;
                relativeStackSize = size;
            }
    }

    public void visitFieldInsn(int opcode, String owner, String name, String descriptor)
    {
        lastBytecodeOffset = code.length;
        Symbol fieldrefSymbol = symbolTable.addConstantFieldref(owner, name, descriptor);
        code.put12(opcode, fieldrefSymbol.index);
        if(currentBasicBlock != null)
            if(compute == 4 || compute == 3)
            {
                currentBasicBlock.frame.execute(opcode, 0, fieldrefSymbol, symbolTable);
            } else
            {
                char firstDescChar = descriptor.charAt(0);
                int size;
                switch(opcode)
                {
                case 178: 
                    size = relativeStackSize + (firstDescChar != 'D' && firstDescChar != 'J' ? 1 : 2);
                    break;

                case 179: 
                    size = relativeStackSize + (firstDescChar != 'D' && firstDescChar != 'J' ? -1 : -2);
                    break;

                case 180: 
                    size = relativeStackSize + (firstDescChar != 'D' && firstDescChar != 'J' ? 0 : 1);
                    break;

                case 181: 
                default:
                    size = relativeStackSize + (firstDescChar != 'D' && firstDescChar != 'J' ? -2 : -3);
                    break;
                }
                if(size > maxRelativeStackSize)
                    maxRelativeStackSize = size;
                relativeStackSize = size;
            }
    }

    public void visitMethodInsn(int opcode, String owner, String name, String descriptor, boolean isInterface)
    {
        lastBytecodeOffset = code.length;
        Symbol methodrefSymbol = symbolTable.addConstantMethodref(owner, name, descriptor, isInterface);
        if(opcode == 185)
            code.put12(185, methodrefSymbol.index).put11(methodrefSymbol.getArgumentsAndReturnSizes() >> 2, 0);
        else
            code.put12(opcode, methodrefSymbol.index);
        if(currentBasicBlock != null)
            if(compute == 4 || compute == 3)
            {
                currentBasicBlock.frame.execute(opcode, 0, methodrefSymbol, symbolTable);
            } else
            {
                int argumentsAndReturnSize = methodrefSymbol.getArgumentsAndReturnSizes();
                int stackSizeDelta = (argumentsAndReturnSize & 3) - (argumentsAndReturnSize >> 2);
                int size;
                if(opcode == 184)
                    size = relativeStackSize + stackSizeDelta + 1;
                else
                    size = relativeStackSize + stackSizeDelta;
                if(size > maxRelativeStackSize)
                    maxRelativeStackSize = size;
                relativeStackSize = size;
            }
    }

    public transient void visitInvokeDynamicInsn(String name, String descriptor, Handle bootstrapMethodHandle, Object bootstrapMethodArguments[])
    {
        lastBytecodeOffset = code.length;
        Symbol invokeDynamicSymbol = symbolTable.addConstantInvokeDynamic(name, descriptor, bootstrapMethodHandle, bootstrapMethodArguments);
        code.put12(186, invokeDynamicSymbol.index);
        code.putShort(0);
        if(currentBasicBlock != null)
            if(compute == 4 || compute == 3)
            {
                currentBasicBlock.frame.execute(186, 0, invokeDynamicSymbol, symbolTable);
            } else
            {
                int argumentsAndReturnSize = invokeDynamicSymbol.getArgumentsAndReturnSizes();
                int stackSizeDelta = ((argumentsAndReturnSize & 3) - (argumentsAndReturnSize >> 2)) + 1;
                int size = relativeStackSize + stackSizeDelta;
                if(size > maxRelativeStackSize)
                    maxRelativeStackSize = size;
                relativeStackSize = size;
            }
    }

    public void visitJumpInsn(int opcode, Label label)
    {
        lastBytecodeOffset = code.length;
        int baseOpcode = opcode < 200 ? opcode : opcode - 33;
        boolean nextInsnIsJumpTarget = false;
        if((label.flags & 4) != 0 && label.bytecodeOffset - code.length < -32768)
        {
            if(baseOpcode == 167)
                code.putByte(200);
            else
            if(baseOpcode == 168)
            {
                code.putByte(201);
            } else
            {
                code.putByte(baseOpcode < 198 ? (baseOpcode + 1 ^ 1) - 1 : baseOpcode ^ 1);
                code.putShort(8);
                code.putByte(220);
                hasAsmInstructions = true;
                nextInsnIsJumpTarget = true;
            }
            label.put(code, code.length - 1, true);
        } else
        if(baseOpcode != opcode)
        {
            code.putByte(opcode);
            label.put(code, code.length - 1, true);
        } else
        {
            code.putByte(baseOpcode);
            label.put(code, code.length - 1, false);
        }
        if(currentBasicBlock != null)
        {
            Label nextBasicBlock = null;
            if(compute == 4)
            {
                currentBasicBlock.frame.execute(baseOpcode, 0, null, null);
                label.getCanonicalInstance().flags |= 2;
                addSuccessorToCurrentBasicBlock(0, label);
                if(baseOpcode != 167)
                    nextBasicBlock = new Label();
            } else
            if(compute == 3)
                currentBasicBlock.frame.execute(baseOpcode, 0, null, null);
            else
            if(compute == 2)
                relativeStackSize += STACK_SIZE_DELTA[baseOpcode];
            else
            if(baseOpcode == 168)
            {
                if((label.flags & 0x20) == 0)
                {
                    label.flags |= 0x20;
                    hasSubroutines = true;
                }
                currentBasicBlock.flags |= 0x10;
                addSuccessorToCurrentBasicBlock(relativeStackSize + 1, label);
                nextBasicBlock = new Label();
            } else
            {
                relativeStackSize += STACK_SIZE_DELTA[baseOpcode];
                addSuccessorToCurrentBasicBlock(relativeStackSize, label);
            }
            if(nextBasicBlock != null)
            {
                if(nextInsnIsJumpTarget)
                    nextBasicBlock.flags |= 2;
                visitLabel(nextBasicBlock);
            }
            if(baseOpcode == 167)
                endCurrentBasicBlockWithNoSuccessor();
        }
    }

    public void visitLabel(Label label)
    {
        hasAsmInstructions |= label.resolve(code.data, code.length);
        if((label.flags & 1) != 0)
            return;
        if(compute == 4)
        {
            if(currentBasicBlock != null)
            {
                if(label.bytecodeOffset == currentBasicBlock.bytecodeOffset)
                {
                    currentBasicBlock.flags |= label.flags & 2;
                    label.frame = currentBasicBlock.frame;
                    return;
                }
                addSuccessorToCurrentBasicBlock(0, label);
            }
            if(lastBasicBlock != null)
            {
                if(label.bytecodeOffset == lastBasicBlock.bytecodeOffset)
                {
                    lastBasicBlock.flags |= label.flags & 2;
                    label.frame = lastBasicBlock.frame;
                    currentBasicBlock = lastBasicBlock;
                    return;
                }
                lastBasicBlock.nextBasicBlock = label;
            }
            lastBasicBlock = label;
            currentBasicBlock = label;
            label.frame = new Frame(label);
        } else
        if(compute == 3)
        {
            if(currentBasicBlock == null)
                currentBasicBlock = label;
            else
                currentBasicBlock.frame.owner = label;
        } else
        if(compute == 1)
        {
            if(currentBasicBlock != null)
            {
                currentBasicBlock.outputStackMax = (short)maxRelativeStackSize;
                addSuccessorToCurrentBasicBlock(relativeStackSize, label);
            }
            currentBasicBlock = label;
            relativeStackSize = 0;
            maxRelativeStackSize = 0;
            if(lastBasicBlock != null)
                lastBasicBlock.nextBasicBlock = label;
            lastBasicBlock = label;
        } else
        if(compute == 2 && currentBasicBlock == null)
            currentBasicBlock = label;
    }

    public void visitLdcInsn(Object value)
    {
        lastBytecodeOffset = code.length;
        Symbol constantSymbol = symbolTable.addConstant(value);
        int constantIndex = constantSymbol.index;
        char firstDescriptorChar;
        boolean isLongOrDouble = constantSymbol.tag == 5 || constantSymbol.tag == 6 || constantSymbol.tag == 17 && ((firstDescriptorChar = constantSymbol.value.charAt(0)) == 'J' || firstDescriptorChar == 'D');
        if(isLongOrDouble)
            code.put12(20, constantIndex);
        else
        if(constantIndex >= 256)
            code.put12(19, constantIndex);
        else
            code.put11(18, constantIndex);
        if(currentBasicBlock != null)
            if(compute == 4 || compute == 3)
            {
                currentBasicBlock.frame.execute(18, 0, constantSymbol, symbolTable);
            } else
            {
                int size = relativeStackSize + (isLongOrDouble ? 2 : 1);
                if(size > maxRelativeStackSize)
                    maxRelativeStackSize = size;
                relativeStackSize = size;
            }
    }

    public void visitIincInsn(int varIndex, int increment)
    {
        lastBytecodeOffset = code.length;
        if(varIndex > 255 || increment > 127 || increment < -128)
            code.putByte(196).put12(132, varIndex).putShort(increment);
        else
            code.putByte(132).put11(varIndex, increment);
        if(currentBasicBlock != null && (compute == 4 || compute == 3))
            currentBasicBlock.frame.execute(132, varIndex, null, null);
        if(compute != 0)
        {
            int currentMaxLocals = varIndex + 1;
            if(currentMaxLocals > maxLocals)
                maxLocals = currentMaxLocals;
        }
    }

    public transient void visitTableSwitchInsn(int min, int max, Label dflt, Label labels[])
    {
        lastBytecodeOffset = code.length;
        code.putByte(170).putByteArray(null, 0, (4 - code.length % 4) % 4);
        dflt.put(code, lastBytecodeOffset, true);
        code.putInt(min).putInt(max);
        Label alabel[] = labels;
        int i = alabel.length;
        for(int j = 0; j < i; j++)
        {
            Label label = alabel[j];
            label.put(code, lastBytecodeOffset, true);
        }

        visitSwitchInsn(dflt, labels);
    }

    public void visitLookupSwitchInsn(Label dflt, int keys[], Label labels[])
    {
        lastBytecodeOffset = code.length;
        code.putByte(171).putByteArray(null, 0, (4 - code.length % 4) % 4);
        dflt.put(code, lastBytecodeOffset, true);
        code.putInt(labels.length);
        for(int i = 0; i < labels.length; i++)
        {
            code.putInt(keys[i]);
            labels[i].put(code, lastBytecodeOffset, true);
        }

        visitSwitchInsn(dflt, labels);
    }

    private void visitSwitchInsn(Label dflt, Label labels[])
    {
        if(currentBasicBlock != null)
        {
            if(compute == 4)
            {
                currentBasicBlock.frame.execute(171, 0, null, null);
                addSuccessorToCurrentBasicBlock(0, dflt);
                dflt.getCanonicalInstance().flags |= 2;
                Label alabel[] = labels;
                int i = alabel.length;
                for(int k = 0; k < i; k++)
                {
                    Label label = alabel[k];
                    addSuccessorToCurrentBasicBlock(0, label);
                    label.getCanonicalInstance().flags |= 2;
                }

            } else
            if(compute == 1)
            {
                relativeStackSize--;
                addSuccessorToCurrentBasicBlock(relativeStackSize, dflt);
                Label alabel1[] = labels;
                int j = alabel1.length;
                for(int l = 0; l < j; l++)
                {
                    Label label = alabel1[l];
                    addSuccessorToCurrentBasicBlock(relativeStackSize, label);
                }

            }
            endCurrentBasicBlockWithNoSuccessor();
        }
    }

    public void visitMultiANewArrayInsn(String descriptor, int numDimensions)
    {
        lastBytecodeOffset = code.length;
        Symbol descSymbol = symbolTable.addConstantClass(descriptor);
        code.put12(197, descSymbol.index).putByte(numDimensions);
        if(currentBasicBlock != null)
            if(compute == 4 || compute == 3)
                currentBasicBlock.frame.execute(197, numDimensions, descSymbol, symbolTable);
            else
                relativeStackSize += 1 - numDimensions;
    }

    public AnnotationVisitor visitInsnAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        if(visible)
            return lastCodeRuntimeVisibleTypeAnnotation = AnnotationWriter.create(symbolTable, typeRef & 0xff0000ff | lastBytecodeOffset << 8, typePath, descriptor, lastCodeRuntimeVisibleTypeAnnotation);
        else
            return lastCodeRuntimeInvisibleTypeAnnotation = AnnotationWriter.create(symbolTable, typeRef & 0xff0000ff | lastBytecodeOffset << 8, typePath, descriptor, lastCodeRuntimeInvisibleTypeAnnotation);
    }

    public void visitTryCatchBlock(Label start, Label end, Label handler, String type)
    {
        Handler newHandler = new Handler(start, end, handler, type == null ? 0 : symbolTable.addConstantClass(type).index, type);
        if(firstHandler == null)
            firstHandler = newHandler;
        else
            lastHandler.nextHandler = newHandler;
        lastHandler = newHandler;
    }

    public AnnotationVisitor visitTryCatchAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        if(visible)
            return lastCodeRuntimeVisibleTypeAnnotation = AnnotationWriter.create(symbolTable, typeRef, typePath, descriptor, lastCodeRuntimeVisibleTypeAnnotation);
        else
            return lastCodeRuntimeInvisibleTypeAnnotation = AnnotationWriter.create(symbolTable, typeRef, typePath, descriptor, lastCodeRuntimeInvisibleTypeAnnotation);
    }

    public void visitLocalVariable(String name, String descriptor, String signature, Label start, Label end, int index)
    {
        if(signature != null)
        {
            if(localVariableTypeTable == null)
                localVariableTypeTable = new ByteVector();
            localVariableTypeTableLength++;
            localVariableTypeTable.putShort(start.bytecodeOffset).putShort(end.bytecodeOffset - start.bytecodeOffset).putShort(symbolTable.addConstantUtf8(name)).putShort(symbolTable.addConstantUtf8(signature)).putShort(index);
        }
        if(localVariableTable == null)
            localVariableTable = new ByteVector();
        localVariableTableLength++;
        localVariableTable.putShort(start.bytecodeOffset).putShort(end.bytecodeOffset - start.bytecodeOffset).putShort(symbolTable.addConstantUtf8(name)).putShort(symbolTable.addConstantUtf8(descriptor)).putShort(index);
        if(compute != 0)
        {
            char firstDescChar = descriptor.charAt(0);
            int currentMaxLocals = index + (firstDescChar != 'J' && firstDescChar != 'D' ? 1 : 2);
            if(currentMaxLocals > maxLocals)
                maxLocals = currentMaxLocals;
        }
    }

    public AnnotationVisitor visitLocalVariableAnnotation(int typeRef, TypePath typePath, Label start[], Label end[], int index[], String descriptor, boolean visible)
    {
        ByteVector typeAnnotation = new ByteVector();
        typeAnnotation.putByte(typeRef >>> 24).putShort(start.length);
        for(int i = 0; i < start.length; i++)
            typeAnnotation.putShort(start[i].bytecodeOffset).putShort(end[i].bytecodeOffset - start[i].bytecodeOffset).putShort(index[i]);

        TypePath.put(typePath, typeAnnotation);
        typeAnnotation.putShort(symbolTable.addConstantUtf8(descriptor)).putShort(0);
        if(visible)
            return lastCodeRuntimeVisibleTypeAnnotation = new AnnotationWriter(symbolTable, true, typeAnnotation, lastCodeRuntimeVisibleTypeAnnotation);
        else
            return lastCodeRuntimeInvisibleTypeAnnotation = new AnnotationWriter(symbolTable, true, typeAnnotation, lastCodeRuntimeInvisibleTypeAnnotation);
    }

    public void visitLineNumber(int line, Label start)
    {
        if(lineNumberTable == null)
            lineNumberTable = new ByteVector();
        lineNumberTableLength++;
        lineNumberTable.putShort(start.bytecodeOffset);
        lineNumberTable.putShort(line);
    }

    public void visitMaxs(int maxStack, int maxLocals)
    {
        if(compute == 4)
            computeAllFrames();
        else
        if(compute == 1)
            computeMaxStackAndLocal();
        else
        if(compute == 2)
        {
            this.maxStack = maxRelativeStackSize;
        } else
        {
            this.maxStack = maxStack;
            this.maxLocals = maxLocals;
        }
    }

    private void computeAllFrames()
    {
        for(Handler handler = firstHandler; handler != null; handler = handler.nextHandler)
        {
            String catchTypeDescriptor = handler.catchTypeDescriptor != null ? handler.catchTypeDescriptor : "java/lang/Throwable";
            int catchType = Frame.getAbstractTypeFromInternalName(symbolTable, catchTypeDescriptor);
            Label handlerBlock = handler.handlerPc.getCanonicalInstance();
            handlerBlock.flags |= 2;
            Label handlerRangeBlock = handler.startPc.getCanonicalInstance();
            for(Label handlerRangeEnd = handler.endPc.getCanonicalInstance(); handlerRangeBlock != handlerRangeEnd; handlerRangeBlock = handlerRangeBlock.nextBasicBlock)
                handlerRangeBlock.outgoingEdges = new Edge(catchType, handlerBlock, handlerRangeBlock.outgoingEdges);

        }

        Frame firstFrame = firstBasicBlock.frame;
        firstFrame.setInputFrameFromDescriptor(symbolTable, accessFlags, descriptor, maxLocals);
        firstFrame.accept(this);
        Label listOfBlocksToProcess = firstBasicBlock;
        listOfBlocksToProcess.nextListElement = Label.EMPTY_LIST;
        int maxStackSize = 0;
        while(listOfBlocksToProcess != Label.EMPTY_LIST) 
        {
            Label basicBlock = listOfBlocksToProcess;
            listOfBlocksToProcess = listOfBlocksToProcess.nextListElement;
            basicBlock.nextListElement = null;
            basicBlock.flags |= 8;
            int maxBlockStackSize = basicBlock.frame.getInputStackSize() + basicBlock.outputStackMax;
            if(maxBlockStackSize > maxStackSize)
                maxStackSize = maxBlockStackSize;
            Edge outgoingEdge = basicBlock.outgoingEdges;
            while(outgoingEdge != null) 
            {
                Label successorBlock = outgoingEdge.successor.getCanonicalInstance();
                boolean successorBlockChanged = basicBlock.frame.merge(symbolTable, successorBlock.frame, outgoingEdge.info);
                if(successorBlockChanged && successorBlock.nextListElement == null)
                {
                    successorBlock.nextListElement = listOfBlocksToProcess;
                    listOfBlocksToProcess = successorBlock;
                }
                outgoingEdge = outgoingEdge.nextEdge;
            }
        }
        for(Label basicBlock = firstBasicBlock; basicBlock != null; basicBlock = basicBlock.nextBasicBlock)
        {
            if((basicBlock.flags & 0xa) == 10)
                basicBlock.frame.accept(this);
            if((basicBlock.flags & 8) != 0)
                continue;
            Label nextBasicBlock = basicBlock.nextBasicBlock;
            int startOffset = basicBlock.bytecodeOffset;
            int endOffset = (nextBasicBlock != null ? nextBasicBlock.bytecodeOffset : code.length) - 1;
            if(endOffset < startOffset)
                continue;
            for(int i = startOffset; i < endOffset; i++)
                code.data[i] = 0;

            code.data[endOffset] = -65;
            int frameIndex = visitFrameStart(startOffset, 0, 1);
            currentFrame[frameIndex] = Frame.getAbstractTypeFromInternalName(symbolTable, "java/lang/Throwable");
            visitFrameEnd();
            firstHandler = Handler.removeRange(firstHandler, basicBlock, nextBasicBlock);
            maxStackSize = Math.max(maxStackSize, 1);
        }

        maxStack = maxStackSize;
    }

    private void computeMaxStackAndLocal()
    {
        for(Handler handler = firstHandler; handler != null; handler = handler.nextHandler)
        {
            Label handlerBlock = handler.handlerPc;
            Label handlerRangeBlock = handler.startPc;
            for(Label handlerRangeEnd = handler.endPc; handlerRangeBlock != handlerRangeEnd; handlerRangeBlock = handlerRangeBlock.nextBasicBlock)
                if((handlerRangeBlock.flags & 0x10) == 0)
                    handlerRangeBlock.outgoingEdges = new Edge(0x7fffffff, handlerBlock, handlerRangeBlock.outgoingEdges);
                else
                    handlerRangeBlock.outgoingEdges.nextEdge.nextEdge = new Edge(0x7fffffff, handlerBlock, handlerRangeBlock.outgoingEdges.nextEdge.nextEdge);

        }

        if(hasSubroutines)
        {
            short numSubroutines = 1;
            firstBasicBlock.markSubroutine(numSubroutines);
            for(short currentSubroutine = 1; currentSubroutine <= numSubroutines; currentSubroutine++)
            {
                for(Label basicBlock = firstBasicBlock; basicBlock != null; basicBlock = basicBlock.nextBasicBlock)
                {
                    if((basicBlock.flags & 0x10) == 0 || basicBlock.subroutineId != currentSubroutine)
                        continue;
                    Label jsrTarget = basicBlock.outgoingEdges.nextEdge.successor;
                    if(jsrTarget.subroutineId == 0)
                        jsrTarget.markSubroutine(numSubroutines++);
                }

            }

            for(Label basicBlock = firstBasicBlock; basicBlock != null; basicBlock = basicBlock.nextBasicBlock)
                if((basicBlock.flags & 0x10) != 0)
                {
                    Label subroutine = basicBlock.outgoingEdges.nextEdge.successor;
                    subroutine.addSubroutineRetSuccessors(basicBlock);
                }

        }
        Label listOfBlocksToProcess = firstBasicBlock;
        listOfBlocksToProcess.nextListElement = Label.EMPTY_LIST;
        int maxStackSize = maxStack;
        while(listOfBlocksToProcess != Label.EMPTY_LIST) 
        {
            Label basicBlock = listOfBlocksToProcess;
            listOfBlocksToProcess = listOfBlocksToProcess.nextListElement;
            int inputStackTop = basicBlock.inputStackSize;
            int maxBlockStackSize = inputStackTop + basicBlock.outputStackMax;
            if(maxBlockStackSize > maxStackSize)
                maxStackSize = maxBlockStackSize;
            Edge outgoingEdge = basicBlock.outgoingEdges;
            if((basicBlock.flags & 0x10) != 0)
                outgoingEdge = outgoingEdge.nextEdge;
            while(outgoingEdge != null) 
            {
                Label successorBlock = outgoingEdge.successor;
                if(successorBlock.nextListElement == null)
                {
                    successorBlock.inputStackSize = (short)(outgoingEdge.info != 0x7fffffff ? inputStackTop + outgoingEdge.info : 1);
                    successorBlock.nextListElement = listOfBlocksToProcess;
                    listOfBlocksToProcess = successorBlock;
                }
                outgoingEdge = outgoingEdge.nextEdge;
            }
        }
        maxStack = maxStackSize;
    }

    public void visitEnd()
    {
    }

    private void addSuccessorToCurrentBasicBlock(int info, Label successor)
    {
        currentBasicBlock.outgoingEdges = new Edge(info, successor, currentBasicBlock.outgoingEdges);
    }

    private void endCurrentBasicBlockWithNoSuccessor()
    {
        if(compute == 4)
        {
            Label nextBasicBlock = new Label();
            nextBasicBlock.frame = new Frame(nextBasicBlock);
            nextBasicBlock.resolve(code.data, code.length);
            lastBasicBlock.nextBasicBlock = nextBasicBlock;
            lastBasicBlock = nextBasicBlock;
            currentBasicBlock = null;
        } else
        if(compute == 1)
        {
            currentBasicBlock.outputStackMax = (short)maxRelativeStackSize;
            currentBasicBlock = null;
        }
    }

    int visitFrameStart(int offset, int numLocal, int numStack)
    {
        int frameLength = 3 + numLocal + numStack;
        if(currentFrame == null || currentFrame.length < frameLength)
            currentFrame = new int[frameLength];
        currentFrame[0] = offset;
        currentFrame[1] = numLocal;
        currentFrame[2] = numStack;
        return 3;
    }

    void visitAbstractType(int frameIndex, int abstractType)
    {
        currentFrame[frameIndex] = abstractType;
    }

    void visitFrameEnd()
    {
        if(previousFrame != null)
        {
            if(stackMapTableEntries == null)
                stackMapTableEntries = new ByteVector();
            putFrame();
            stackMapTableNumberOfEntries++;
        }
        previousFrame = currentFrame;
        currentFrame = null;
    }

    private void putFrame()
    {
        int numLocal = currentFrame[1];
        int numStack = currentFrame[2];
        if(symbolTable.getMajorVersion() < 50)
        {
            stackMapTableEntries.putShort(currentFrame[0]).putShort(numLocal);
            putAbstractTypes(3, 3 + numLocal);
            stackMapTableEntries.putShort(numStack);
            putAbstractTypes(3 + numLocal, 3 + numLocal + numStack);
            return;
        }
        int offsetDelta = stackMapTableNumberOfEntries != 0 ? currentFrame[0] - previousFrame[0] - 1 : currentFrame[0];
        int previousNumlocal = previousFrame[1];
        int numLocalDelta = numLocal - previousNumlocal;
        int type = 255;
        if(numStack == 0)
            switch(numLocalDelta)
            {
            case -3: 
            case -2: 
            case -1: 
                type = 248;
                break;

            case 0: // '\0'
                type = offsetDelta >= 64 ? 251 : 0;
                break;

            case 1: // '\001'
            case 2: // '\002'
            case 3: // '\003'
                type = 252;
                break;
            }
        else
        if(numLocalDelta == 0 && numStack == 1)
            type = offsetDelta >= 63 ? 247 : 64;
        if(type != 255)
        {
            int frameIndex = 3;
            int i = 0;
            do
            {
                if(i >= previousNumlocal || i >= numLocal)
                    break;
                if(currentFrame[frameIndex] != previousFrame[frameIndex])
                {
                    type = 255;
                    break;
                }
                frameIndex++;
                i++;
            } while(true);
        }
        switch(type)
        {
        case 0: // '\0'
            stackMapTableEntries.putByte(offsetDelta);
            break;

        case 64: // '@'
            stackMapTableEntries.putByte(64 + offsetDelta);
            putAbstractTypes(3 + numLocal, 4 + numLocal);
            break;

        case 247: 
            stackMapTableEntries.putByte(247).putShort(offsetDelta);
            putAbstractTypes(3 + numLocal, 4 + numLocal);
            break;

        case 251: 
            stackMapTableEntries.putByte(251).putShort(offsetDelta);
            break;

        case 248: 
            stackMapTableEntries.putByte(251 + numLocalDelta).putShort(offsetDelta);
            break;

        case 252: 
            stackMapTableEntries.putByte(251 + numLocalDelta).putShort(offsetDelta);
            putAbstractTypes(3 + previousNumlocal, 3 + numLocal);
            break;

        case 255: 
        default:
            stackMapTableEntries.putByte(255).putShort(offsetDelta).putShort(numLocal);
            putAbstractTypes(3, 3 + numLocal);
            stackMapTableEntries.putShort(numStack);
            putAbstractTypes(3 + numLocal, 3 + numLocal + numStack);
            break;
        }
    }

    private void putAbstractTypes(int start, int end)
    {
        for(int i = start; i < end; i++)
            Frame.putAbstractType(symbolTable, currentFrame[i], stackMapTableEntries);

    }

    private void putFrameType(Object type)
    {
        if(type instanceof Integer)
            stackMapTableEntries.putByte(((Integer)type).intValue());
        else
        if(type instanceof String)
            stackMapTableEntries.putByte(7).putShort(symbolTable.addConstantClass((String)type).index);
        else
            stackMapTableEntries.putByte(8).putShort(((Label)type).bytecodeOffset);
    }

    boolean canCopyMethodAttributes(ClassReader source, boolean hasSyntheticAttribute, boolean hasDeprecatedAttribute, int descriptorIndex, int signatureIndex, int exceptionsOffset)
    {
        if(source != symbolTable.getSource() || descriptorIndex != this.descriptorIndex || signatureIndex != this.signatureIndex || hasDeprecatedAttribute != ((accessFlags & 0x20000) != 0))
            return false;
        boolean needSyntheticAttribute = symbolTable.getMajorVersion() < 49 && (accessFlags & 0x1000) != 0;
        if(hasSyntheticAttribute != needSyntheticAttribute)
            return false;
        if(exceptionsOffset == 0)
        {
            if(numberOfExceptions != 0)
                return false;
        } else
        if(source.readUnsignedShort(exceptionsOffset) == numberOfExceptions)
        {
            int currentExceptionOffset = exceptionsOffset + 2;
            for(int i = 0; i < numberOfExceptions; i++)
            {
                if(source.readUnsignedShort(currentExceptionOffset) != exceptionIndexTable[i])
                    return false;
                currentExceptionOffset += 2;
            }

        }
        return true;
    }

    void setMethodAttributesSource(int methodInfoOffset, int methodInfoLength)
    {
        sourceOffset = methodInfoOffset + 6;
        sourceLength = methodInfoLength - 6;
    }

    int computeMethodInfoSize()
    {
        if(sourceOffset != 0)
            return 6 + sourceLength;
        int size = 8;
        if(code.length > 0)
        {
            if(code.length > 65535)
                throw new MethodTooLargeException(symbolTable.getClassName(), name, descriptor, code.length);
            symbolTable.addConstantUtf8("Code");
            size += 16 + code.length + Handler.getExceptionTableSize(firstHandler);
            if(stackMapTableEntries != null)
            {
                boolean useStackMapTable = symbolTable.getMajorVersion() >= 50;
                symbolTable.addConstantUtf8(useStackMapTable ? "StackMapTable" : "StackMap");
                size += 8 + stackMapTableEntries.length;
            }
            if(lineNumberTable != null)
            {
                symbolTable.addConstantUtf8("LineNumberTable");
                size += 8 + lineNumberTable.length;
            }
            if(localVariableTable != null)
            {
                symbolTable.addConstantUtf8("LocalVariableTable");
                size += 8 + localVariableTable.length;
            }
            if(localVariableTypeTable != null)
            {
                symbolTable.addConstantUtf8("LocalVariableTypeTable");
                size += 8 + localVariableTypeTable.length;
            }
            if(lastCodeRuntimeVisibleTypeAnnotation != null)
                size += lastCodeRuntimeVisibleTypeAnnotation.computeAnnotationsSize("RuntimeVisibleTypeAnnotations");
            if(lastCodeRuntimeInvisibleTypeAnnotation != null)
                size += lastCodeRuntimeInvisibleTypeAnnotation.computeAnnotationsSize("RuntimeInvisibleTypeAnnotations");
            if(firstCodeAttribute != null)
                size += firstCodeAttribute.computeAttributesSize(symbolTable, code.data, code.length, maxStack, maxLocals);
        }
        if(numberOfExceptions > 0)
        {
            symbolTable.addConstantUtf8("Exceptions");
            size += 8 + 2 * numberOfExceptions;
        }
        size += Attribute.computeAttributesSize(symbolTable, accessFlags, signatureIndex);
        size += AnnotationWriter.computeAnnotationsSize(lastRuntimeVisibleAnnotation, lastRuntimeInvisibleAnnotation, lastRuntimeVisibleTypeAnnotation, lastRuntimeInvisibleTypeAnnotation);
        if(lastRuntimeVisibleParameterAnnotations != null)
            size += AnnotationWriter.computeParameterAnnotationsSize("RuntimeVisibleParameterAnnotations", lastRuntimeVisibleParameterAnnotations, visibleAnnotableParameterCount != 0 ? visibleAnnotableParameterCount : lastRuntimeVisibleParameterAnnotations.length);
        if(lastRuntimeInvisibleParameterAnnotations != null)
            size += AnnotationWriter.computeParameterAnnotationsSize("RuntimeInvisibleParameterAnnotations", lastRuntimeInvisibleParameterAnnotations, invisibleAnnotableParameterCount != 0 ? invisibleAnnotableParameterCount : lastRuntimeInvisibleParameterAnnotations.length);
        if(defaultValue != null)
        {
            symbolTable.addConstantUtf8("AnnotationDefault");
            size += 6 + defaultValue.length;
        }
        if(parameters != null)
        {
            symbolTable.addConstantUtf8("MethodParameters");
            size += 7 + parameters.length;
        }
        if(firstAttribute != null)
            size += firstAttribute.computeAttributesSize(symbolTable);
        return size;
    }

    void putMethodInfo(ByteVector output)
    {
        boolean useSyntheticAttribute = symbolTable.getMajorVersion() < 49;
        int mask = useSyntheticAttribute ? 4096 : 0;
        output.putShort(accessFlags & ~mask).putShort(nameIndex).putShort(descriptorIndex);
        if(sourceOffset != 0)
        {
            output.putByteArray(symbolTable.getSource().classFileBuffer, sourceOffset, sourceLength);
            return;
        }
        int attributeCount = 0;
        if(code.length > 0)
            attributeCount++;
        if(numberOfExceptions > 0)
            attributeCount++;
        if((accessFlags & 0x1000) != 0 && useSyntheticAttribute)
            attributeCount++;
        if(signatureIndex != 0)
            attributeCount++;
        if((accessFlags & 0x20000) != 0)
            attributeCount++;
        if(lastRuntimeVisibleAnnotation != null)
            attributeCount++;
        if(lastRuntimeInvisibleAnnotation != null)
            attributeCount++;
        if(lastRuntimeVisibleParameterAnnotations != null)
            attributeCount++;
        if(lastRuntimeInvisibleParameterAnnotations != null)
            attributeCount++;
        if(lastRuntimeVisibleTypeAnnotation != null)
            attributeCount++;
        if(lastRuntimeInvisibleTypeAnnotation != null)
            attributeCount++;
        if(defaultValue != null)
            attributeCount++;
        if(parameters != null)
            attributeCount++;
        if(firstAttribute != null)
            attributeCount += firstAttribute.getAttributeCount();
        output.putShort(attributeCount);
        if(code.length > 0)
        {
            int size = 10 + code.length + Handler.getExceptionTableSize(firstHandler);
            int codeAttributeCount = 0;
            if(stackMapTableEntries != null)
            {
                size += 8 + stackMapTableEntries.length;
                codeAttributeCount++;
            }
            if(lineNumberTable != null)
            {
                size += 8 + lineNumberTable.length;
                codeAttributeCount++;
            }
            if(localVariableTable != null)
            {
                size += 8 + localVariableTable.length;
                codeAttributeCount++;
            }
            if(localVariableTypeTable != null)
            {
                size += 8 + localVariableTypeTable.length;
                codeAttributeCount++;
            }
            if(lastCodeRuntimeVisibleTypeAnnotation != null)
            {
                size += lastCodeRuntimeVisibleTypeAnnotation.computeAnnotationsSize("RuntimeVisibleTypeAnnotations");
                codeAttributeCount++;
            }
            if(lastCodeRuntimeInvisibleTypeAnnotation != null)
            {
                size += lastCodeRuntimeInvisibleTypeAnnotation.computeAnnotationsSize("RuntimeInvisibleTypeAnnotations");
                codeAttributeCount++;
            }
            if(firstCodeAttribute != null)
            {
                size += firstCodeAttribute.computeAttributesSize(symbolTable, code.data, code.length, maxStack, maxLocals);
                codeAttributeCount += firstCodeAttribute.getAttributeCount();
            }
            output.putShort(symbolTable.addConstantUtf8("Code")).putInt(size).putShort(maxStack).putShort(maxLocals).putInt(code.length).putByteArray(code.data, 0, code.length);
            Handler.putExceptionTable(firstHandler, output);
            output.putShort(codeAttributeCount);
            if(stackMapTableEntries != null)
            {
                boolean useStackMapTable = symbolTable.getMajorVersion() >= 50;
                output.putShort(symbolTable.addConstantUtf8(useStackMapTable ? "StackMapTable" : "StackMap")).putInt(2 + stackMapTableEntries.length).putShort(stackMapTableNumberOfEntries).putByteArray(stackMapTableEntries.data, 0, stackMapTableEntries.length);
            }
            if(lineNumberTable != null)
                output.putShort(symbolTable.addConstantUtf8("LineNumberTable")).putInt(2 + lineNumberTable.length).putShort(lineNumberTableLength).putByteArray(lineNumberTable.data, 0, lineNumberTable.length);
            if(localVariableTable != null)
                output.putShort(symbolTable.addConstantUtf8("LocalVariableTable")).putInt(2 + localVariableTable.length).putShort(localVariableTableLength).putByteArray(localVariableTable.data, 0, localVariableTable.length);
            if(localVariableTypeTable != null)
                output.putShort(symbolTable.addConstantUtf8("LocalVariableTypeTable")).putInt(2 + localVariableTypeTable.length).putShort(localVariableTypeTableLength).putByteArray(localVariableTypeTable.data, 0, localVariableTypeTable.length);
            if(lastCodeRuntimeVisibleTypeAnnotation != null)
                lastCodeRuntimeVisibleTypeAnnotation.putAnnotations(symbolTable.addConstantUtf8("RuntimeVisibleTypeAnnotations"), output);
            if(lastCodeRuntimeInvisibleTypeAnnotation != null)
                lastCodeRuntimeInvisibleTypeAnnotation.putAnnotations(symbolTable.addConstantUtf8("RuntimeInvisibleTypeAnnotations"), output);
            if(firstCodeAttribute != null)
                firstCodeAttribute.putAttributes(symbolTable, code.data, code.length, maxStack, maxLocals, output);
        }
        if(numberOfExceptions > 0)
        {
            output.putShort(symbolTable.addConstantUtf8("Exceptions")).putInt(2 + 2 * numberOfExceptions).putShort(numberOfExceptions);
            int ai[] = exceptionIndexTable;
            int i = ai.length;
            for(int j = 0; j < i; j++)
            {
                int exceptionIndex = ai[j];
                output.putShort(exceptionIndex);
            }

        }
        Attribute.putAttributes(symbolTable, accessFlags, signatureIndex, output);
        AnnotationWriter.putAnnotations(symbolTable, lastRuntimeVisibleAnnotation, lastRuntimeInvisibleAnnotation, lastRuntimeVisibleTypeAnnotation, lastRuntimeInvisibleTypeAnnotation, output);
        if(lastRuntimeVisibleParameterAnnotations != null)
            AnnotationWriter.putParameterAnnotations(symbolTable.addConstantUtf8("RuntimeVisibleParameterAnnotations"), lastRuntimeVisibleParameterAnnotations, visibleAnnotableParameterCount != 0 ? visibleAnnotableParameterCount : lastRuntimeVisibleParameterAnnotations.length, output);
        if(lastRuntimeInvisibleParameterAnnotations != null)
            AnnotationWriter.putParameterAnnotations(symbolTable.addConstantUtf8("RuntimeInvisibleParameterAnnotations"), lastRuntimeInvisibleParameterAnnotations, invisibleAnnotableParameterCount != 0 ? invisibleAnnotableParameterCount : lastRuntimeInvisibleParameterAnnotations.length, output);
        if(defaultValue != null)
            output.putShort(symbolTable.addConstantUtf8("AnnotationDefault")).putInt(defaultValue.length).putByteArray(defaultValue.data, 0, defaultValue.length);
        if(parameters != null)
            output.putShort(symbolTable.addConstantUtf8("MethodParameters")).putInt(1 + parameters.length).putByte(parametersCount).putByteArray(parameters.data, 0, parameters.length);
        if(firstAttribute != null)
            firstAttribute.putAttributes(symbolTable, output);
    }

    final void collectAttributePrototypes(Attribute.Set attributePrototypes)
    {
        attributePrototypes.addAttributes(firstAttribute);
        attributePrototypes.addAttributes(firstCodeAttribute);
    }

    static final int COMPUTE_NOTHING = 0;
    static final int COMPUTE_MAX_STACK_AND_LOCAL = 1;
    static final int COMPUTE_MAX_STACK_AND_LOCAL_FROM_FRAMES = 2;
    static final int COMPUTE_INSERTED_FRAMES = 3;
    static final int COMPUTE_ALL_FRAMES = 4;
    private static final int NA = 0;
    private static final int STACK_SIZE_DELTA[] = {
        0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 
        2, 1, 1, 1, 2, 2, 1, 1, 1, 0, 
        0, 1, 2, 1, 2, 1, 0, 0, 0, 0, 
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
        0, 0, 0, 0, 0, 0, -1, 0, -1, 0, 
        -1, -1, -1, -1, -1, -2, -1, -2, -1, 0, 
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
        0, 0, 0, 0, 0, 0, 0, 0, 0, -3, 
        -4, -3, -4, -3, -3, -3, -3, -1, -2, 1, 
        1, 1, 2, 2, 2, 0, -1, -2, -1, -2, 
        -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, 
        -1, -2, -1, -2, -1, -2, 0, 0, 0, 0, 
        -1, -1, -1, -1, -1, -1, -1, -2, -1, -2, 
        -1, -2, 0, 1, 0, 1, -1, -1, 0, 0, 
        1, 1, -1, 0, -1, 0, 0, 0, -3, -1, 
        -1, -3, -3, -1, -1, -1, -1, -1, -1, -2, 
        -2, -2, -2, -2, -2, -2, -2, 0, 1, 0, 
        -1, -1, -1, -2, -1, -2, -1, 0, 0, 0, 
        0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 
        0, 0, 0, 0, -1, -1, 0, 0, -1, -1, 
        0, 0
    };
    private final SymbolTable symbolTable;
    private final int accessFlags;
    private final int nameIndex;
    private final String name;
    private final int descriptorIndex;
    private final String descriptor;
    private int maxStack;
    private int maxLocals;
    private final ByteVector code = new ByteVector();
    private Handler firstHandler;
    private Handler lastHandler;
    private int lineNumberTableLength;
    private ByteVector lineNumberTable;
    private int localVariableTableLength;
    private ByteVector localVariableTable;
    private int localVariableTypeTableLength;
    private ByteVector localVariableTypeTable;
    private int stackMapTableNumberOfEntries;
    private ByteVector stackMapTableEntries;
    private AnnotationWriter lastCodeRuntimeVisibleTypeAnnotation;
    private AnnotationWriter lastCodeRuntimeInvisibleTypeAnnotation;
    private Attribute firstCodeAttribute;
    private final int numberOfExceptions;
    private final int exceptionIndexTable[];
    private final int signatureIndex;
    private AnnotationWriter lastRuntimeVisibleAnnotation;
    private AnnotationWriter lastRuntimeInvisibleAnnotation;
    private int visibleAnnotableParameterCount;
    private AnnotationWriter lastRuntimeVisibleParameterAnnotations[];
    private int invisibleAnnotableParameterCount;
    private AnnotationWriter lastRuntimeInvisibleParameterAnnotations[];
    private AnnotationWriter lastRuntimeVisibleTypeAnnotation;
    private AnnotationWriter lastRuntimeInvisibleTypeAnnotation;
    private ByteVector defaultValue;
    private int parametersCount;
    private ByteVector parameters;
    private Attribute firstAttribute;
    private final int compute;
    private Label firstBasicBlock;
    private Label lastBasicBlock;
    private Label currentBasicBlock;
    private int relativeStackSize;
    private int maxRelativeStackSize;
    private int currentLocals;
    private int previousFrameOffset;
    private int previousFrame[];
    private int currentFrame[];
    private boolean hasSubroutines;
    private boolean hasAsmInstructions;
    private int lastBytecodeOffset;
    private int sourceOffset;
    private int sourceLength;

}
