// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SignatureReader.java

package org.objectweb.asm.signature;


// Referenced classes of package org.objectweb.asm.signature:
//            SignatureVisitor

public class SignatureReader
{

    public SignatureReader(String signature)
    {
        signatureValue = signature;
    }

    public void accept(SignatureVisitor signatureVistor)
    {
        String signature = signatureValue;
        int length = signature.length();
        int offset;
        if(signature.charAt(0) == '<')
        {
            offset = 2;
            char currentChar;
            do
            {
                int classBoundStartOffset = signature.indexOf(':', offset);
                signatureVistor.visitFormalTypeParameter(signature.substring(offset - 1, classBoundStartOffset));
                offset = classBoundStartOffset + 1;
                currentChar = signature.charAt(offset);
                if(currentChar == 'L' || currentChar == '[' || currentChar == 'T')
                    offset = parseType(signature, offset, signatureVistor.visitClassBound());
                while((currentChar = signature.charAt(offset++)) == ':') 
                    offset = parseType(signature, offset, signatureVistor.visitInterfaceBound());
            } while(currentChar != '>');
        } else
        {
            offset = 0;
        }
        if(signature.charAt(offset) == '(')
        {
            for(offset++; signature.charAt(offset) != ')'; offset = parseType(signature, offset, signatureVistor.visitParameterType()));
            for(offset = parseType(signature, offset + 1, signatureVistor.visitReturnType()); offset < length; offset = parseType(signature, offset + 1, signatureVistor.visitExceptionType()));
        } else
        {
            for(offset = parseType(signature, offset, signatureVistor.visitSuperclass()); offset < length; offset = parseType(signature, offset, signatureVistor.visitInterface()));
        }
    }

    public void acceptType(SignatureVisitor signatureVisitor)
    {
        parseType(signatureValue, 0, signatureVisitor);
    }

    private static int parseType(String signature, int startOffset, SignatureVisitor signatureVisitor)
    {
        int offset = startOffset;
        char currentChar = signature.charAt(offset++);
        switch(currentChar)
        {
        case 66: // 'B'
        case 67: // 'C'
        case 68: // 'D'
        case 70: // 'F'
        case 73: // 'I'
        case 74: // 'J'
        case 83: // 'S'
        case 86: // 'V'
        case 90: // 'Z'
            signatureVisitor.visitBaseType(currentChar);
            return offset;

        case 91: // '['
            return parseType(signature, offset, signatureVisitor.visitArrayType());

        case 84: // 'T'
            int endOffset = signature.indexOf(';', offset);
            signatureVisitor.visitTypeVariable(signature.substring(offset, endOffset));
            return endOffset + 1;

        case 76: // 'L'
            int start = offset;
            boolean visited = false;
            boolean inner = false;
label0:
            do
            {
                String name;
                do
                {
                    currentChar = signature.charAt(offset++);
                    if(currentChar != '.' && currentChar != ';')
                        continue;
                    if(!visited)
                    {
                        name = signature.substring(start, offset - 1);
                        if(inner)
                            signatureVisitor.visitInnerClassType(name);
                        else
                            signatureVisitor.visitClassType(name);
                    }
                    if(currentChar == ';')
                    {
                        signatureVisitor.visitEnd();
                        break label0;
                    }
                    start = offset;
                    visited = false;
                    inner = true;
                    continue label0;
                } while(currentChar != '<');
                name = signature.substring(start, offset - 1);
                if(inner)
                    signatureVisitor.visitInnerClassType(name);
                else
                    signatureVisitor.visitClassType(name);
                visited = true;
                while((currentChar = signature.charAt(offset)) != '>') 
                    switch(currentChar)
                    {
                    case 42: // '*'
                        offset++;
                        signatureVisitor.visitTypeArgument();
                        break;

                    case 43: // '+'
                    case 45: // '-'
                        offset = parseType(signature, offset + 1, signatureVisitor.visitTypeArgument(currentChar));
                        break;

                    case 44: // ','
                    default:
                        offset = parseType(signature, offset, signatureVisitor.visitTypeArgument('='));
                        break;
                    }
            } while(true);
            return offset;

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
        case 85: // 'U'
        case 87: // 'W'
        case 88: // 'X'
        case 89: // 'Y'
        default:
            throw new IllegalArgumentException();
        }
    }

    private final String signatureValue;
}
