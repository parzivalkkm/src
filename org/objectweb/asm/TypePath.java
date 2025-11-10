// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypePath.java

package org.objectweb.asm;


// Referenced classes of package org.objectweb.asm:
//            ByteVector

public final class TypePath
{

    TypePath(byte typePathContainer[], int typePathOffset)
    {
        this.typePathContainer = typePathContainer;
        this.typePathOffset = typePathOffset;
    }

    public int getLength()
    {
        return typePathContainer[typePathOffset];
    }

    public int getStep(int index)
    {
        return typePathContainer[typePathOffset + 2 * index + 1];
    }

    public int getStepArgument(int index)
    {
        return typePathContainer[typePathOffset + 2 * index + 2];
    }

    public static TypePath fromString(String typePath)
    {
        ByteVector output;
label0:
        {
            if(typePath == null || typePath.length() == 0)
                return null;
            int typePathLength = typePath.length();
            output = new ByteVector(typePathLength);
            output.putByte(0);
            int typePathIndex = 0;
label1:
            do
            {
                int typeArg;
label2:
                {
                    if(typePathIndex >= typePathLength)
                        break label0;
                    char c = typePath.charAt(typePathIndex++);
                    if(c == '[')
                    {
                        output.put11(0, 0);
                        continue;
                    }
                    if(c == '.')
                    {
                        output.put11(1, 0);
                        continue;
                    }
                    if(c == '*')
                    {
                        output.put11(2, 0);
                        continue;
                    }
                    if(c < '0' || c > '9')
                        break label1;
                    typeArg = c - 48;
                    do
                    {
                        if(typePathIndex >= typePathLength)
                            break label2;
                        c = typePath.charAt(typePathIndex++);
                        if(c < '0' || c > '9')
                            break;
                        typeArg = (typeArg * 10 + c) - 48;
                    } while(true);
                    if(c != ';')
                        throw new IllegalArgumentException();
                }
                output.put11(3, typeArg);
            } while(true);
            throw new IllegalArgumentException();
        }
        output.data[0] = (byte)(output.length / 2);
        return new TypePath(output.data, 0);
    }

    public String toString()
    {
        int length = getLength();
        StringBuilder result = new StringBuilder(length * 2);
        for(int i = 0; i < length; i++)
            switch(getStep(i))
            {
            case 0: // '\0'
                result.append('[');
                break;

            case 1: // '\001'
                result.append('.');
                break;

            case 2: // '\002'
                result.append('*');
                break;

            case 3: // '\003'
                result.append(getStepArgument(i)).append(';');
                break;

            default:
                throw new AssertionError();
            }

        return result.toString();
    }

    static void put(TypePath typePath, ByteVector output)
    {
        if(typePath == null)
        {
            output.putByte(0);
        } else
        {
            int length = typePath.typePathContainer[typePath.typePathOffset] * 2 + 1;
            output.putByteArray(typePath.typePathContainer, typePath.typePathOffset, length);
        }
    }

    public static final int ARRAY_ELEMENT = 0;
    public static final int INNER_TYPE = 1;
    public static final int WILDCARD_BOUND = 2;
    public static final int TYPE_ARGUMENT = 3;
    private final byte typePathContainer[];
    private final int typePathOffset;
}
