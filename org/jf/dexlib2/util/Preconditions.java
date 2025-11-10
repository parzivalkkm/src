// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Preconditions.java

package org.jf.dexlib2.util;

import java.util.*;
import org.jf.dexlib2.*;
import org.jf.dexlib2.iface.instruction.SwitchElement;
import org.jf.dexlib2.iface.reference.*;

public class Preconditions
{

    public Preconditions()
    {
    }

    public static void checkFormat(Opcode opcode, Format expectedFormat)
    {
        if(opcode.format != expectedFormat)
            throw new IllegalArgumentException(String.format("Invalid opcode %s for %s", new Object[] {
                opcode.name, expectedFormat.name()
            }));
        else
            return;
    }

    public static int checkNibbleRegister(int register)
    {
        if((register & 0xfffffff0) != 0)
            throw new IllegalArgumentException(String.format("Invalid register: v%d. Must be between v0 and v15, inclusive.", new Object[] {
                Integer.valueOf(register)
            }));
        else
            return register;
    }

    public static int checkByteRegister(int register)
    {
        if((register & 0xffffff00) != 0)
            throw new IllegalArgumentException(String.format("Invalid register: v%d. Must be between v0 and v255, inclusive.", new Object[] {
                Integer.valueOf(register)
            }));
        else
            return register;
    }

    public static int checkShortRegister(int register)
    {
        if((register & 0xffff0000) != 0)
            throw new IllegalArgumentException(String.format("Invalid register: v%d. Must be between v0 and v65535, inclusive.", new Object[] {
                Integer.valueOf(register)
            }));
        else
            return register;
    }

    public static int checkNibbleLiteral(int literal)
    {
        if(literal < -8 || literal > 7)
            throw new IllegalArgumentException(String.format("Invalid literal value: %d. Must be between -8 and 7, inclusive.", new Object[] {
                Integer.valueOf(literal)
            }));
        else
            return literal;
    }

    public static int checkByteLiteral(int literal)
    {
        if(literal < -128 || literal > 127)
            throw new IllegalArgumentException(String.format("Invalid literal value: %d. Must be between -128 and 127, inclusive.", new Object[] {
                Integer.valueOf(literal)
            }));
        else
            return literal;
    }

    public static int checkShortLiteral(int literal)
    {
        if(literal < -32768 || literal > 32767)
            throw new IllegalArgumentException(String.format("Invalid literal value: %d. Must be between -32768 and 32767, inclusive.", new Object[] {
                Integer.valueOf(literal)
            }));
        else
            return literal;
    }

    public static int checkIntegerHatLiteral(int literal)
    {
        if((literal & 0xffff) != 0)
            throw new IllegalArgumentException(String.format("Invalid literal value: %d. Low 16 bits must be zeroed out.", new Object[] {
                Integer.valueOf(literal)
            }));
        else
            return literal;
    }

    public static long checkLongHatLiteral(long literal)
    {
        if((literal & 0xffffffffffffL) != 0L)
            throw new IllegalArgumentException(String.format("Invalid literal value: %d. Low 48 bits must be zeroed out.", new Object[] {
                Long.valueOf(literal)
            }));
        else
            return literal;
    }

    public static int checkByteCodeOffset(int offset)
    {
        if(offset < -128 || offset > 127)
            throw new IllegalArgumentException(String.format("Invalid code offset: %d. Must be between -128 and 127, inclusive.", new Object[] {
                Integer.valueOf(offset)
            }));
        else
            return offset;
    }

    public static int checkShortCodeOffset(int offset)
    {
        if(offset < -32768 || offset > 32767)
            throw new IllegalArgumentException(String.format("Invalid code offset: %d. Must be between -32768 and 32767, inclusive.", new Object[] {
                Integer.valueOf(offset)
            }));
        else
            return offset;
    }

    public static int check35cAnd45ccRegisterCount(int registerCount)
    {
        if(registerCount < 0 || registerCount > 5)
            throw new IllegalArgumentException(String.format("Invalid register count: %d. Must be between 0 and 5, inclusive.", new Object[] {
                Integer.valueOf(registerCount)
            }));
        else
            return registerCount;
    }

    public static int checkRegisterRangeCount(int registerCount)
    {
        if((registerCount & 0xffffff00) != 0)
            throw new IllegalArgumentException(String.format("Invalid register count: %d. Must be between 0 and 255, inclusive.", new Object[] {
                Integer.valueOf(registerCount)
            }));
        else
            return registerCount;
    }

    public static void checkValueArg(int valueArg, int maxValue)
    {
        if(valueArg > maxValue)
        {
            if(maxValue == 0)
                throw new IllegalArgumentException(String.format("Invalid value_arg value %d for an encoded_value. Expecting 0", new Object[] {
                    Integer.valueOf(valueArg)
                }));
            else
                throw new IllegalArgumentException(String.format("Invalid value_arg value %d for an encoded_value. Expecting 0..%d, inclusive", new Object[] {
                    Integer.valueOf(valueArg), Integer.valueOf(maxValue)
                }));
        } else
        {
            return;
        }
    }

    public static int checkFieldOffset(int fieldOffset)
    {
        if(fieldOffset < 0 || fieldOffset > 65535)
            throw new IllegalArgumentException(String.format("Invalid field offset: 0x%x. Must be between 0x0000 and 0xFFFF inclusive", new Object[] {
                Integer.valueOf(fieldOffset)
            }));
        else
            return fieldOffset;
    }

    public static int checkVtableIndex(int vtableIndex)
    {
        if(vtableIndex < 0 || vtableIndex > 65535)
            throw new IllegalArgumentException(String.format("Invalid vtable index: %d. Must be between 0 and 65535, inclusive", new Object[] {
                Integer.valueOf(vtableIndex)
            }));
        else
            return vtableIndex;
    }

    public static int checkInlineIndex(int inlineIndex)
    {
        if(inlineIndex < 0 || inlineIndex > 65535)
            throw new IllegalArgumentException(String.format("Invalid inline index: %d. Must be between 0 and 65535, inclusive", new Object[] {
                Integer.valueOf(inlineIndex)
            }));
        else
            return inlineIndex;
    }

    public static int checkVerificationError(int verificationError)
    {
        if(!VerificationError.isValidVerificationError(verificationError))
            throw new IllegalArgumentException(String.format("Invalid verification error value: %d. Must be between 1 and 9, inclusive", new Object[] {
                Integer.valueOf(verificationError)
            }));
        else
            return verificationError;
    }

    public static Collection checkSequentialOrderedKeys(Collection elements)
    {
        Integer previousKey = null;
        for(Iterator iterator = elements.iterator(); iterator.hasNext();)
        {
            SwitchElement element = (SwitchElement)iterator.next();
            int key = element.getKey();
            if(previousKey != null && previousKey.intValue() + 1 != key)
                throw new IllegalArgumentException("SwitchElement set is not sequential and ordered");
            previousKey = Integer.valueOf(key);
        }

        return elements;
    }

    public static int checkArrayPayloadElementWidth(int elementWidth)
    {
        switch(elementWidth)
        {
        case 1: // '\001'
        case 2: // '\002'
        case 4: // '\004'
        case 8: // '\b'
            return elementWidth;

        case 3: // '\003'
        case 5: // '\005'
        case 6: // '\006'
        case 7: // '\007'
        default:
            throw new IllegalArgumentException(String.format("Not a valid element width: %d", new Object[] {
                Integer.valueOf(elementWidth)
            }));
        }
    }

    public static List checkArrayPayloadElements(int elementWidth, List elements)
    {
        long maxValue = (1L << 8 * elementWidth - 1) - 1L;
        long minValue = -maxValue - 1L;
        for(Iterator iterator = elements.iterator(); iterator.hasNext();)
        {
            Number element = (Number)iterator.next();
            if(element.longValue() < minValue || element.longValue() > maxValue)
                throw new IllegalArgumentException(String.format("%d does not fit into a %d-byte signed integer", new Object[] {
                    Long.valueOf(element.longValue()), Integer.valueOf(elementWidth)
                }));
        }

        return elements;
    }

    public static Reference checkReference(int referenceType, Reference reference)
    {
        switch(referenceType)
        {
        case 0: // '\0'
            if(!(reference instanceof StringReference))
                throw new IllegalArgumentException("Invalid reference type, expecting a string reference");
            break;

        case 1: // '\001'
            if(!(reference instanceof TypeReference))
                throw new IllegalArgumentException("Invalid reference type, expecting a type reference");
            break;

        case 2: // '\002'
            if(!(reference instanceof FieldReference))
                throw new IllegalArgumentException("Invalid reference type, expecting a field reference");
            break;

        case 3: // '\003'
            if(!(reference instanceof MethodReference))
                throw new IllegalArgumentException("Invalid reference type, expecting a method reference");
            break;

        default:
            throw new IllegalArgumentException(String.format("Not a valid reference type: %d", new Object[] {
                Integer.valueOf(referenceType)
            }));
        }
        return reference;
    }
}
