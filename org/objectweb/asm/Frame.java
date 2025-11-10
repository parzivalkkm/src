// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Frame.java

package org.objectweb.asm;


// Referenced classes of package org.objectweb.asm:
//            Type, Label, SymbolTable, Opcodes, 
//            Symbol, MethodWriter, ByteVector

class Frame
{

    Frame(Label owner)
    {
        this.owner = owner;
    }

    final void copyFrom(Frame frame)
    {
        inputLocals = frame.inputLocals;
        inputStack = frame.inputStack;
        outputStackStart = 0;
        outputLocals = frame.outputLocals;
        outputStack = frame.outputStack;
        outputStackTop = frame.outputStackTop;
        initializationCount = frame.initializationCount;
        initializations = frame.initializations;
    }

    static int getAbstractTypeFromApiFormat(SymbolTable symbolTable, Object type)
    {
        if(type instanceof Integer)
            return 0x400000 | ((Integer)type).intValue();
        if(type instanceof String)
        {
            String descriptor = Type.getObjectType((String)type).getDescriptor();
            return getAbstractTypeFromDescriptor(symbolTable, descriptor, 0);
        } else
        {
            return 0xc00000 | symbolTable.addUninitializedType("", ((Label)type).bytecodeOffset);
        }
    }

    static int getAbstractTypeFromInternalName(SymbolTable symbolTable, String internalName)
    {
        return 0x800000 | symbolTable.addType(internalName);
    }

    private static int getAbstractTypeFromDescriptor(SymbolTable symbolTable, String buffer, int offset)
    {
        switch(buffer.charAt(offset))
        {
        case 86: // 'V'
            return 0;

        case 66: // 'B'
        case 67: // 'C'
        case 73: // 'I'
        case 83: // 'S'
        case 90: // 'Z'
            return 0x400001;

        case 70: // 'F'
            return 0x400002;

        case 74: // 'J'
            return 0x400004;

        case 68: // 'D'
            return 0x400003;

        case 76: // 'L'
            String internalName = buffer.substring(offset + 1, buffer.length() - 1);
            return 0x800000 | symbolTable.addType(internalName);

        case 91: // '['
            int elementDescriptorOffset;
            for(elementDescriptorOffset = offset + 1; buffer.charAt(elementDescriptorOffset) == '['; elementDescriptorOffset++);
            int typeValue;
            switch(buffer.charAt(elementDescriptorOffset))
            {
            case 90: // 'Z'
                typeValue = 0x400009;
                break;

            case 67: // 'C'
                typeValue = 0x40000b;
                break;

            case 66: // 'B'
                typeValue = 0x40000a;
                break;

            case 83: // 'S'
                typeValue = 0x40000c;
                break;

            case 73: // 'I'
                typeValue = 0x400001;
                break;

            case 70: // 'F'
                typeValue = 0x400002;
                break;

            case 74: // 'J'
                typeValue = 0x400004;
                break;

            case 68: // 'D'
                typeValue = 0x400003;
                break;

            case 76: // 'L'
                String internalName = buffer.substring(elementDescriptorOffset + 1, buffer.length() - 1);
                typeValue = 0x800000 | symbolTable.addType(internalName);
                break;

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
            case 86: // 'V'
            case 87: // 'W'
            case 88: // 'X'
            case 89: // 'Y'
            default:
                throw new IllegalArgumentException();
            }
            return elementDescriptorOffset - offset << 26 | typeValue;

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
            throw new IllegalArgumentException();
        }
    }

    final void setInputFrameFromDescriptor(SymbolTable symbolTable, int access, String descriptor, int maxLocals)
    {
        inputLocals = new int[maxLocals];
        inputStack = new int[0];
        int inputLocalIndex = 0;
        if((access & 8) == 0)
            if((access & 0x40000) == 0)
                inputLocals[inputLocalIndex++] = 0x800000 | symbolTable.addType(symbolTable.getClassName());
            else
                inputLocals[inputLocalIndex++] = 0x400006;
        Type atype[] = Type.getArgumentTypes(descriptor);
        int i = atype.length;
        for(int j = 0; j < i; j++)
        {
            Type argumentType = atype[j];
            int abstractType = getAbstractTypeFromDescriptor(symbolTable, argumentType.getDescriptor(), 0);
            inputLocals[inputLocalIndex++] = abstractType;
            if(abstractType == 0x400004 || abstractType == 0x400003)
                inputLocals[inputLocalIndex++] = 0x400000;
        }

        while(inputLocalIndex < maxLocals) 
            inputLocals[inputLocalIndex++] = 0x400000;
    }

    final void setInputFrameFromApiFormat(SymbolTable symbolTable, int numLocal, Object local[], int numStack, Object stack[])
    {
        int inputLocalIndex = 0;
        for(int i = 0; i < numLocal; i++)
        {
            inputLocals[inputLocalIndex++] = getAbstractTypeFromApiFormat(symbolTable, local[i]);
            if(local[i] == Opcodes.LONG || local[i] == Opcodes.DOUBLE)
                inputLocals[inputLocalIndex++] = 0x400000;
        }

        while(inputLocalIndex < inputLocals.length) 
            inputLocals[inputLocalIndex++] = 0x400000;
        int numStackTop = 0;
        for(int i = 0; i < numStack; i++)
            if(stack[i] == Opcodes.LONG || stack[i] == Opcodes.DOUBLE)
                numStackTop++;

        inputStack = new int[numStack + numStackTop];
        int inputStackIndex = 0;
        for(int i = 0; i < numStack; i++)
        {
            inputStack[inputStackIndex++] = getAbstractTypeFromApiFormat(symbolTable, stack[i]);
            if(stack[i] == Opcodes.LONG || stack[i] == Opcodes.DOUBLE)
                inputStack[inputStackIndex++] = 0x400000;
        }

        outputStackTop = 0;
        initializationCount = 0;
    }

    final int getInputStackSize()
    {
        return inputStack.length;
    }

    private int getLocal(int localIndex)
    {
        if(outputLocals == null || localIndex >= outputLocals.length)
            return 0x1000000 | localIndex;
        int abstractType = outputLocals[localIndex];
        if(abstractType == 0)
            abstractType = outputLocals[localIndex] = 0x1000000 | localIndex;
        return abstractType;
    }

    private void setLocal(int localIndex, int abstractType)
    {
        if(outputLocals == null)
            outputLocals = new int[10];
        int outputLocalsLength = outputLocals.length;
        if(localIndex >= outputLocalsLength)
        {
            int newOutputLocals[] = new int[Math.max(localIndex + 1, 2 * outputLocalsLength)];
            System.arraycopy(outputLocals, 0, newOutputLocals, 0, outputLocalsLength);
            outputLocals = newOutputLocals;
        }
        outputLocals[localIndex] = abstractType;
    }

    private void push(int abstractType)
    {
        if(outputStack == null)
            outputStack = new int[10];
        int outputStackLength = outputStack.length;
        if(outputStackTop >= outputStackLength)
        {
            int newOutputStack[] = new int[Math.max(outputStackTop + 1, 2 * outputStackLength)];
            System.arraycopy(outputStack, 0, newOutputStack, 0, outputStackLength);
            outputStack = newOutputStack;
        }
        outputStack[outputStackTop++] = abstractType;
        short outputStackSize = (short)(outputStackStart + outputStackTop);
        if(outputStackSize > owner.outputStackMax)
            owner.outputStackMax = outputStackSize;
    }

    private void push(SymbolTable symbolTable, String descriptor)
    {
        int typeDescriptorOffset = descriptor.charAt(0) != '(' ? 0 : Type.getReturnTypeOffset(descriptor);
        int abstractType = getAbstractTypeFromDescriptor(symbolTable, descriptor, typeDescriptorOffset);
        if(abstractType != 0)
        {
            push(abstractType);
            if(abstractType == 0x400004 || abstractType == 0x400003)
                push(0x400000);
        }
    }

    private int pop()
    {
        if(outputStackTop > 0)
            return outputStack[--outputStackTop];
        else
            return 0x1400000 | ---outputStackStart;
    }

    private void pop(int elements)
    {
        if(outputStackTop >= elements)
        {
            outputStackTop -= elements;
        } else
        {
            outputStackStart -= elements - outputStackTop;
            outputStackTop = 0;
        }
    }

    private void pop(String descriptor)
    {
        char firstDescriptorChar = descriptor.charAt(0);
        if(firstDescriptorChar == '(')
            pop((Type.getArgumentsAndReturnSizes(descriptor) >> 2) - 1);
        else
        if(firstDescriptorChar == 'J' || firstDescriptorChar == 'D')
            pop(2);
        else
            pop(1);
    }

    private void addInitializedType(int abstractType)
    {
        if(initializations == null)
            initializations = new int[2];
        int initializationsLength = initializations.length;
        if(initializationCount >= initializationsLength)
        {
            int newInitializations[] = new int[Math.max(initializationCount + 1, 2 * initializationsLength)];
            System.arraycopy(initializations, 0, newInitializations, 0, initializationsLength);
            initializations = newInitializations;
        }
        initializations[initializationCount++] = abstractType;
    }

    private int getInitializedType(SymbolTable symbolTable, int abstractType)
    {
        if(abstractType == 0x400006 || (abstractType & 0xffc00000) == 0xc00000)
        {
            for(int i = 0; i < initializationCount; i++)
            {
                int initializedType = initializations[i];
                int dim = initializedType & 0xfc000000;
                int kind = initializedType & 0x3c00000;
                int value = initializedType & 0xfffff;
                if(kind == 0x1000000)
                    initializedType = dim + inputLocals[value];
                else
                if(kind == 0x1400000)
                    initializedType = dim + inputStack[inputStack.length - value];
                if(abstractType == initializedType)
                    if(abstractType == 0x400006)
                        return 0x800000 | symbolTable.addType(symbolTable.getClassName());
                    else
                        return 0x800000 | symbolTable.addType(symbolTable.getType(abstractType & 0xfffff).value);
            }

        }
        return abstractType;
    }

    void execute(int opcode, int arg, Symbol argSymbol, SymbolTable symbolTable)
    {
        switch(opcode)
        {
        case 0: // '\0'
        case 116: // 't'
        case 117: // 'u'
        case 118: // 'v'
        case 119: // 'w'
        case 145: 
        case 146: 
        case 147: 
        case 167: 
        case 177: 
            break;

        case 1: // '\001'
        {
            push(0x400005);
            break;
        }

        case 2: // '\002'
        case 3: // '\003'
        case 4: // '\004'
        case 5: // '\005'
        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
        case 16: // '\020'
        case 17: // '\021'
        case 21: // '\025'
        {
            push(0x400001);
            break;
        }

        case 9: // '\t'
        case 10: // '\n'
        case 22: // '\026'
        {
            push(0x400004);
            push(0x400000);
            break;
        }

        case 11: // '\013'
        case 12: // '\f'
        case 13: // '\r'
        case 23: // '\027'
        {
            push(0x400002);
            break;
        }

        case 14: // '\016'
        case 15: // '\017'
        case 24: // '\030'
        {
            push(0x400003);
            push(0x400000);
            break;
        }

        case 18: // '\022'
        {
            switch(argSymbol.tag)
            {
            case 3: // '\003'
                push(0x400001);
                break;

            case 5: // '\005'
                push(0x400004);
                push(0x400000);
                break;

            case 4: // '\004'
                push(0x400002);
                break;

            case 6: // '\006'
                push(0x400003);
                push(0x400000);
                break;

            case 7: // '\007'
                push(0x800000 | symbolTable.addType("java/lang/Class"));
                break;

            case 8: // '\b'
                push(0x800000 | symbolTable.addType("java/lang/String"));
                break;

            case 16: // '\020'
                push(0x800000 | symbolTable.addType("java/lang/invoke/MethodType"));
                break;

            case 15: // '\017'
                push(0x800000 | symbolTable.addType("java/lang/invoke/MethodHandle"));
                break;

            case 17: // '\021'
                push(symbolTable, argSymbol.value);
                break;

            case 9: // '\t'
            case 10: // '\n'
            case 11: // '\013'
            case 12: // '\f'
            case 13: // '\r'
            case 14: // '\016'
            default:
                throw new AssertionError();
            }
            break;
        }

        case 25: // '\031'
        {
            push(getLocal(arg));
            break;
        }

        case 47: // '/'
        case 143: 
        {
            pop(2);
            push(0x400004);
            push(0x400000);
            break;
        }

        case 49: // '1'
        case 138: 
        {
            pop(2);
            push(0x400003);
            push(0x400000);
            break;
        }

        case 50: // '2'
        {
            pop(1);
            int abstractType1 = pop();
            push(abstractType1 != 0x400005 ? 0xfc000000 + abstractType1 : abstractType1);
            break;
        }

        case 54: // '6'
        case 56: // '8'
        case 58: // ':'
        {
            int abstractType1 = pop();
            setLocal(arg, abstractType1);
            if(arg <= 0)
                break;
            int previousLocalType = getLocal(arg - 1);
            if(previousLocalType == 0x400004 || previousLocalType == 0x400003)
            {
                setLocal(arg - 1, 0x400000);
                break;
            }
            if((previousLocalType & 0x3c00000) == 0x1000000 || (previousLocalType & 0x3c00000) == 0x1400000)
                setLocal(arg - 1, previousLocalType | 0x100000);
            break;
        }

        case 55: // '7'
        case 57: // '9'
        {
            pop(1);
            int abstractType1 = pop();
            setLocal(arg, abstractType1);
            setLocal(arg + 1, 0x400000);
            if(arg <= 0)
                break;
            int previousLocalType = getLocal(arg - 1);
            if(previousLocalType == 0x400004 || previousLocalType == 0x400003)
            {
                setLocal(arg - 1, 0x400000);
                break;
            }
            if((previousLocalType & 0x3c00000) == 0x1000000 || (previousLocalType & 0x3c00000) == 0x1400000)
                setLocal(arg - 1, previousLocalType | 0x100000);
            break;
        }

        case 79: // 'O'
        case 81: // 'Q'
        case 83: // 'S'
        case 84: // 'T'
        case 85: // 'U'
        case 86: // 'V'
        {
            pop(3);
            break;
        }

        case 80: // 'P'
        case 82: // 'R'
        {
            pop(4);
            break;
        }

        case 87: // 'W'
        case 153: 
        case 154: 
        case 155: 
        case 156: 
        case 157: 
        case 158: 
        case 170: 
        case 171: 
        case 172: 
        case 174: 
        case 176: 
        case 191: 
        case 194: 
        case 195: 
        case 198: 
        case 199: 
        {
            pop(1);
            break;
        }

        case 88: // 'X'
        case 159: 
        case 160: 
        case 161: 
        case 162: 
        case 163: 
        case 164: 
        case 165: 
        case 166: 
        case 173: 
        case 175: 
        {
            pop(2);
            break;
        }

        case 89: // 'Y'
        {
            int abstractType1 = pop();
            push(abstractType1);
            push(abstractType1);
            break;
        }

        case 90: // 'Z'
        {
            int abstractType1 = pop();
            int abstractType2 = pop();
            push(abstractType1);
            push(abstractType2);
            push(abstractType1);
            break;
        }

        case 91: // '['
        {
            int abstractType1 = pop();
            int abstractType2 = pop();
            int abstractType3 = pop();
            push(abstractType1);
            push(abstractType3);
            push(abstractType2);
            push(abstractType1);
            break;
        }

        case 92: // '\\'
        {
            int abstractType1 = pop();
            int abstractType2 = pop();
            push(abstractType2);
            push(abstractType1);
            push(abstractType2);
            push(abstractType1);
            break;
        }

        case 93: // ']'
        {
            int abstractType1 = pop();
            int abstractType2 = pop();
            int abstractType3 = pop();
            push(abstractType2);
            push(abstractType1);
            push(abstractType3);
            push(abstractType2);
            push(abstractType1);
            break;
        }

        case 94: // '^'
        {
            int abstractType1 = pop();
            int abstractType2 = pop();
            int abstractType3 = pop();
            int abstractType4 = pop();
            push(abstractType2);
            push(abstractType1);
            push(abstractType4);
            push(abstractType3);
            push(abstractType2);
            push(abstractType1);
            break;
        }

        case 95: // '_'
        {
            int abstractType1 = pop();
            int abstractType2 = pop();
            push(abstractType1);
            push(abstractType2);
            break;
        }

        case 46: // '.'
        case 51: // '3'
        case 52: // '4'
        case 53: // '5'
        case 96: // '`'
        case 100: // 'd'
        case 104: // 'h'
        case 108: // 'l'
        case 112: // 'p'
        case 120: // 'x'
        case 122: // 'z'
        case 124: // '|'
        case 126: // '~'
        case 128: 
        case 130: 
        case 136: 
        case 142: 
        case 149: 
        case 150: 
        {
            pop(2);
            push(0x400001);
            break;
        }

        case 97: // 'a'
        case 101: // 'e'
        case 105: // 'i'
        case 109: // 'm'
        case 113: // 'q'
        case 127: // '\177'
        case 129: 
        case 131: 
        {
            pop(4);
            push(0x400004);
            push(0x400000);
            break;
        }

        case 48: // '0'
        case 98: // 'b'
        case 102: // 'f'
        case 106: // 'j'
        case 110: // 'n'
        case 114: // 'r'
        case 137: 
        case 144: 
        {
            pop(2);
            push(0x400002);
            break;
        }

        case 99: // 'c'
        case 103: // 'g'
        case 107: // 'k'
        case 111: // 'o'
        case 115: // 's'
        {
            pop(4);
            push(0x400003);
            push(0x400000);
            break;
        }

        case 121: // 'y'
        case 123: // '{'
        case 125: // '}'
        {
            pop(3);
            push(0x400004);
            push(0x400000);
            break;
        }

        case 132: 
        {
            setLocal(arg, 0x400001);
            break;
        }

        case 133: 
        case 140: 
        {
            pop(1);
            push(0x400004);
            push(0x400000);
            break;
        }

        case 134: 
        {
            pop(1);
            push(0x400002);
            break;
        }

        case 135: 
        case 141: 
        {
            pop(1);
            push(0x400003);
            push(0x400000);
            break;
        }

        case 139: 
        case 190: 
        case 193: 
        {
            pop(1);
            push(0x400001);
            break;
        }

        case 148: 
        case 151: 
        case 152: 
        {
            pop(4);
            push(0x400001);
            break;
        }

        case 168: 
        case 169: 
        {
            throw new IllegalArgumentException("JSR/RET are not supported with computeFrames option");
        }

        case 178: 
        {
            push(symbolTable, argSymbol.value);
            break;
        }

        case 179: 
        {
            pop(argSymbol.value);
            break;
        }

        case 180: 
        {
            pop(1);
            push(symbolTable, argSymbol.value);
            break;
        }

        case 181: 
        {
            pop(argSymbol.value);
            pop();
            break;
        }

        case 182: 
        case 183: 
        case 184: 
        case 185: 
        {
            pop(argSymbol.value);
            if(opcode != 184)
            {
                int abstractType1 = pop();
                if(opcode == 183 && argSymbol.name.charAt(0) == '<')
                    addInitializedType(abstractType1);
            }
            push(symbolTable, argSymbol.value);
            break;
        }

        case 186: 
        {
            pop(argSymbol.value);
            push(symbolTable, argSymbol.value);
            break;
        }

        case 187: 
        {
            push(0xc00000 | symbolTable.addUninitializedType(argSymbol.value, arg));
            break;
        }

        case 188: 
        {
            pop();
            switch(arg)
            {
            case 4: // '\004'
                push(0x4400009);
                break;

            case 5: // '\005'
                push(0x440000b);
                break;

            case 8: // '\b'
                push(0x440000a);
                break;

            case 9: // '\t'
                push(0x440000c);
                break;

            case 10: // '\n'
                push(0x4400001);
                break;

            case 6: // '\006'
                push(0x4400002);
                break;

            case 7: // '\007'
                push(0x4400003);
                break;

            case 11: // '\013'
                push(0x4400004);
                break;

            default:
                throw new IllegalArgumentException();
            }
            break;
        }

        case 189: 
        {
            String arrayElementType = argSymbol.value;
            pop();
            if(arrayElementType.charAt(0) == '[')
                push(symbolTable, (new StringBuilder()).append('[').append(arrayElementType).toString());
            else
                push(0x4800000 | symbolTable.addType(arrayElementType));
            break;
        }

        case 192: 
        {
            String castType = argSymbol.value;
            pop();
            if(castType.charAt(0) == '[')
                push(symbolTable, castType);
            else
                push(0x800000 | symbolTable.addType(castType));
            break;
        }

        case 197: 
        {
            pop(arg);
            push(symbolTable, argSymbol.value);
            break;
        }

        case 19: // '\023'
        case 20: // '\024'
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
        case 59: // ';'
        case 60: // '<'
        case 61: // '='
        case 62: // '>'
        case 63: // '?'
        case 64: // '@'
        case 65: // 'A'
        case 66: // 'B'
        case 67: // 'C'
        case 68: // 'D'
        case 69: // 'E'
        case 70: // 'F'
        case 71: // 'G'
        case 72: // 'H'
        case 73: // 'I'
        case 74: // 'J'
        case 75: // 'K'
        case 76: // 'L'
        case 77: // 'M'
        case 78: // 'N'
        case 196: 
        default:
        {
            throw new IllegalArgumentException();
        }
        }
    }

    private int getConcreteOutputType(int abstractOutputType, int numStack)
    {
        int dim = abstractOutputType & 0xfc000000;
        int kind = abstractOutputType & 0x3c00000;
        if(kind == 0x1000000)
        {
            int concreteOutputType = dim + inputLocals[abstractOutputType & 0xfffff];
            if((abstractOutputType & 0x100000) != 0 && (concreteOutputType == 0x400004 || concreteOutputType == 0x400003))
                concreteOutputType = 0x400000;
            return concreteOutputType;
        }
        if(kind == 0x1400000)
        {
            int concreteOutputType = dim + inputStack[numStack - (abstractOutputType & 0xfffff)];
            if((abstractOutputType & 0x100000) != 0 && (concreteOutputType == 0x400004 || concreteOutputType == 0x400003))
                concreteOutputType = 0x400000;
            return concreteOutputType;
        } else
        {
            return abstractOutputType;
        }
    }

    final boolean merge(SymbolTable symbolTable, Frame dstFrame, int catchTypeIndex)
    {
        boolean frameChanged = false;
        int numLocal = inputLocals.length;
        int numStack = inputStack.length;
        if(dstFrame.inputLocals == null)
        {
            dstFrame.inputLocals = new int[numLocal];
            frameChanged = true;
        }
        for(int i = 0; i < numLocal; i++)
        {
            int concreteOutputType;
            if(outputLocals != null && i < outputLocals.length)
            {
                int abstractOutputType = outputLocals[i];
                if(abstractOutputType == 0)
                    concreteOutputType = inputLocals[i];
                else
                    concreteOutputType = getConcreteOutputType(abstractOutputType, numStack);
            } else
            {
                concreteOutputType = inputLocals[i];
            }
            if(initializations != null)
                concreteOutputType = getInitializedType(symbolTable, concreteOutputType);
            frameChanged |= merge(symbolTable, concreteOutputType, dstFrame.inputLocals, i);
        }

        if(catchTypeIndex > 0)
        {
            for(int i = 0; i < numLocal; i++)
                frameChanged |= merge(symbolTable, inputLocals[i], dstFrame.inputLocals, i);

            if(dstFrame.inputStack == null)
            {
                dstFrame.inputStack = new int[1];
                frameChanged = true;
            }
            frameChanged |= merge(symbolTable, catchTypeIndex, dstFrame.inputStack, 0);
            return frameChanged;
        }
        int numInputStack = inputStack.length + outputStackStart;
        if(dstFrame.inputStack == null)
        {
            dstFrame.inputStack = new int[numInputStack + outputStackTop];
            frameChanged = true;
        }
        for(int i = 0; i < numInputStack; i++)
        {
            int concreteOutputType = inputStack[i];
            if(initializations != null)
                concreteOutputType = getInitializedType(symbolTable, concreteOutputType);
            frameChanged |= merge(symbolTable, concreteOutputType, dstFrame.inputStack, i);
        }

        for(int i = 0; i < outputStackTop; i++)
        {
            int abstractOutputType = outputStack[i];
            int concreteOutputType = getConcreteOutputType(abstractOutputType, numStack);
            if(initializations != null)
                concreteOutputType = getInitializedType(symbolTable, concreteOutputType);
            frameChanged |= merge(symbolTable, concreteOutputType, dstFrame.inputStack, numInputStack + i);
        }

        return frameChanged;
    }

    private static boolean merge(SymbolTable symbolTable, int sourceType, int dstTypes[], int dstIndex)
    {
        int dstType = dstTypes[dstIndex];
        if(dstType == sourceType)
            return false;
        int srcType = sourceType;
        if((sourceType & 0x3ffffff) == 0x400005)
        {
            if(dstType == 0x400005)
                return false;
            srcType = 0x400005;
        }
        if(dstType == 0)
        {
            dstTypes[dstIndex] = srcType;
            return true;
        }
        int mergedType;
        if((dstType & 0xfc000000) != 0 || (dstType & 0x3c00000) == 0x800000)
        {
            if(srcType == 0x400005)
                return false;
            if((srcType & 0xffc00000) == (dstType & 0xffc00000))
            {
                if((dstType & 0x3c00000) == 0x800000)
                {
                    mergedType = srcType & 0xfc000000 | 0x800000 | symbolTable.addMergedType(srcType & 0xfffff, dstType & 0xfffff);
                } else
                {
                    int mergedDim = 0xfc000000 + (srcType & 0xfc000000);
                    mergedType = mergedDim | 0x800000 | symbolTable.addType("java/lang/Object");
                }
            } else
            if((srcType & 0xfc000000) != 0 || (srcType & 0x3c00000) == 0x800000)
            {
                int srcDim = srcType & 0xfc000000;
                if(srcDim != 0 && (srcType & 0x3c00000) != 0x800000)
                    srcDim = 0xfc000000 + srcDim;
                int dstDim = dstType & 0xfc000000;
                if(dstDim != 0 && (dstType & 0x3c00000) != 0x800000)
                    dstDim = 0xfc000000 + dstDim;
                mergedType = Math.min(srcDim, dstDim) | 0x800000 | symbolTable.addType("java/lang/Object");
            } else
            {
                mergedType = 0x400000;
            }
        } else
        if(dstType == 0x400005)
            mergedType = (srcType & 0xfc000000) == 0 && (srcType & 0x3c00000) != 0x800000 ? 0x400000 : srcType;
        else
            mergedType = 0x400000;
        if(mergedType != dstType)
        {
            dstTypes[dstIndex] = mergedType;
            return true;
        } else
        {
            return false;
        }
    }

    final void accept(MethodWriter methodWriter)
    {
        int localTypes[] = inputLocals;
        int numLocal = 0;
        int numTrailingTop = 0;
        int i;
        for(i = 0; i < localTypes.length;)
        {
            int localType = localTypes[i];
            i += localType != 0x400004 && localType != 0x400003 ? 1 : 2;
            if(localType == 0x400000)
            {
                numTrailingTop++;
            } else
            {
                numLocal += numTrailingTop + 1;
                numTrailingTop = 0;
            }
        }

        int stackTypes[] = inputStack;
        int numStack = 0;
        for(i = 0; i < stackTypes.length;)
        {
            int stackType = stackTypes[i];
            i += stackType != 0x400004 && stackType != 0x400003 ? 1 : 2;
            numStack++;
        }

        int frameIndex = methodWriter.visitFrameStart(owner.bytecodeOffset, numLocal, numStack);
        i = 0;
        while(numLocal-- > 0) 
        {
            int localType = localTypes[i];
            i += localType != 0x400004 && localType != 0x400003 ? 1 : 2;
            methodWriter.visitAbstractType(frameIndex++, localType);
        }
        i = 0;
        while(numStack-- > 0) 
        {
            int stackType = stackTypes[i];
            i += stackType != 0x400004 && stackType != 0x400003 ? 1 : 2;
            methodWriter.visitAbstractType(frameIndex++, stackType);
        }
        methodWriter.visitFrameEnd();
    }

    static void putAbstractType(SymbolTable symbolTable, int abstractType, ByteVector output)
    {
        int arrayDimensions = (abstractType & 0xfc000000) >> 26;
        if(arrayDimensions == 0)
        {
            int typeValue = abstractType & 0xfffff;
            switch(abstractType & 0x3c00000)
            {
            case 4194304: 
                output.putByte(typeValue);
                break;

            case 8388608: 
                output.putByte(7).putShort(symbolTable.addConstantClass(symbolTable.getType(typeValue).value).index);
                break;

            case 12582912: 
                output.putByte(8).putShort((int)symbolTable.getType(typeValue).data);
                break;

            default:
                throw new AssertionError();
            }
        } else
        {
            StringBuilder typeDescriptor = new StringBuilder();
            while(arrayDimensions-- > 0) 
                typeDescriptor.append('[');
            if((abstractType & 0x3c00000) == 0x800000)
                typeDescriptor.append('L').append(symbolTable.getType(abstractType & 0xfffff).value).append(';');
            else
                switch(abstractType & 0xfffff)
                {
                case 9: // '\t'
                    typeDescriptor.append('Z');
                    break;

                case 10: // '\n'
                    typeDescriptor.append('B');
                    break;

                case 11: // '\013'
                    typeDescriptor.append('C');
                    break;

                case 12: // '\f'
                    typeDescriptor.append('S');
                    break;

                case 1: // '\001'
                    typeDescriptor.append('I');
                    break;

                case 2: // '\002'
                    typeDescriptor.append('F');
                    break;

                case 4: // '\004'
                    typeDescriptor.append('J');
                    break;

                case 3: // '\003'
                    typeDescriptor.append('D');
                    break;

                case 5: // '\005'
                case 6: // '\006'
                case 7: // '\007'
                case 8: // '\b'
                default:
                    throw new AssertionError();
                }
            output.putByte(7).putShort(symbolTable.addConstantClass(typeDescriptor.toString()).index);
        }
    }

    static final int SAME_FRAME = 0;
    static final int SAME_LOCALS_1_STACK_ITEM_FRAME = 64;
    static final int RESERVED = 128;
    static final int SAME_LOCALS_1_STACK_ITEM_FRAME_EXTENDED = 247;
    static final int CHOP_FRAME = 248;
    static final int SAME_FRAME_EXTENDED = 251;
    static final int APPEND_FRAME = 252;
    static final int FULL_FRAME = 255;
    static final int ITEM_TOP = 0;
    static final int ITEM_INTEGER = 1;
    static final int ITEM_FLOAT = 2;
    static final int ITEM_DOUBLE = 3;
    static final int ITEM_LONG = 4;
    static final int ITEM_NULL = 5;
    static final int ITEM_UNINITIALIZED_THIS = 6;
    static final int ITEM_OBJECT = 7;
    static final int ITEM_UNINITIALIZED = 8;
    private static final int ITEM_ASM_BOOLEAN = 9;
    private static final int ITEM_ASM_BYTE = 10;
    private static final int ITEM_ASM_CHAR = 11;
    private static final int ITEM_ASM_SHORT = 12;
    private static final int DIM_SIZE = 6;
    private static final int KIND_SIZE = 4;
    private static final int FLAGS_SIZE = 2;
    private static final int VALUE_SIZE = 20;
    private static final int DIM_SHIFT = 26;
    private static final int KIND_SHIFT = 22;
    private static final int FLAGS_SHIFT = 20;
    private static final int DIM_MASK = 0xfc000000;
    private static final int KIND_MASK = 0x3c00000;
    private static final int VALUE_MASK = 0xfffff;
    private static final int ARRAY_OF = 0x4000000;
    private static final int ELEMENT_OF = 0xfc000000;
    private static final int CONSTANT_KIND = 0x400000;
    private static final int REFERENCE_KIND = 0x800000;
    private static final int UNINITIALIZED_KIND = 0xc00000;
    private static final int LOCAL_KIND = 0x1000000;
    private static final int STACK_KIND = 0x1400000;
    private static final int TOP_IF_LONG_OR_DOUBLE_FLAG = 0x100000;
    private static final int TOP = 0x400000;
    private static final int BOOLEAN = 0x400009;
    private static final int BYTE = 0x40000a;
    private static final int CHAR = 0x40000b;
    private static final int SHORT = 0x40000c;
    private static final int INTEGER = 0x400001;
    private static final int FLOAT = 0x400002;
    private static final int LONG = 0x400004;
    private static final int DOUBLE = 0x400003;
    private static final int NULL = 0x400005;
    private static final int UNINITIALIZED_THIS = 0x400006;
    Label owner;
    private int inputLocals[];
    private int inputStack[];
    private int outputLocals[];
    private int outputStack[];
    private short outputStackStart;
    private short outputStackTop;
    private int initializationCount;
    private int initializations[];
}
