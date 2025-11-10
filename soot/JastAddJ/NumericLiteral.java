// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NumericLiteral.java

package soot.JastAddJ;

import beaver.Symbol;

// Referenced classes of package soot.JastAddJ:
//            Literal, IllegalLiteral, LongLiteral, IntegerLiteral, 
//            FloatingPointLiteral, DoubleLiteral, ASTNode, TypeDecl, 
//            PrimaryExpr, Expr

public class NumericLiteral extends Literal
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        type_computed = false;
        type_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public NumericLiteral clone()
        throws CloneNotSupportedException
    {
        NumericLiteral node = (NumericLiteral)super.clone();
        node.type_computed = false;
        node.type_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public NumericLiteral copy()
    {
        try
        {
            NumericLiteral node = clone();
            node.parent = null;
            if(children != null)
                node.children = (ASTNode[])(ASTNode[])children.clone();
            return node;
        }
        catch(CloneNotSupportedException e)
        {
            throw new Error((new StringBuilder()).append("Error: clone not supported for ").append(getClass().getName()).toString());
        }
    }

    public NumericLiteral fullCopy()
    {
        NumericLiteral tree = copy();
        if(children != null)
        {
            for(int i = 0; i < children.length; i++)
            {
                ASTNode child = children[i];
                if(child != null)
                {
                    child = child.fullCopy();
                    tree.setChild(child, i);
                }
            }

        }
        return tree;
    }

    public void setDigits(String digits)
    {
        this.digits = digits;
    }

    public void setKind(int kind)
    {
        this.kind = kind;
    }

    private String name()
    {
        String name;
        switch(kind)
        {
        case 0: // '\0'
            name = "decimal";
            break;

        case 1: // '\001'
            name = "hexadecimal";
            break;

        case 2: // '\002'
            name = "octal";
            break;

        case 3: // '\003'
        default:
            name = "binary";
            break;
        }
        if(floating)
            return (new StringBuilder()).append(name).append(" floating point").toString();
        else
            return name;
    }

    private void pushChar()
    {
        buf.append(getLITERAL().charAt(idx++));
    }

    private void skip(int n)
    {
        idx += n;
    }

    private boolean have(int n)
    {
        return getLITERAL().length() >= idx + n;
    }

    private char peek(int n)
    {
        return getLITERAL().charAt(idx + n);
    }

    private static final boolean isDecimalDigit(char c)
    {
        return c == '_' || c >= '0' && c <= '9';
    }

    private static final boolean isHexadecimalDigit(char c)
    {
        return c == '_' || c >= '0' && c <= '9' || c >= 'a' && c <= 'f' || c >= 'A' && c <= 'F';
    }

    private static final boolean isBinaryDigit(char c)
    {
        return c == '_' || c == '0' || c == '1';
    }

    private static final boolean isUnderscore(char c)
    {
        return c == '_';
    }

    public Literal parse()
    {
        if(getLITERAL().length() == 0)
            throw new IllegalStateException("Empty NumericLiteral");
        kind = classifyLiteral();
        Literal literal;
        if(!floating)
            literal = parseDigits();
        else
            literal = parseFractionPart();
        literal.setStart(LITERALstart);
        literal.setEnd(LITERALend);
        return literal;
    }

    private int classifyLiteral()
    {
        if(peek(0) == '.')
        {
            floating = true;
            return 0;
        }
        if(peek(0) == '0')
        {
            if(!have(2))
                return 0;
            if(peek(1) == 'x' || peek(1) == 'X')
            {
                skip(2);
                return 1;
            }
            if(peek(1) == 'b' || peek(1) == 'B')
            {
                skip(2);
                return 3;
            } else
            {
                return 0;
            }
        } else
        {
            return 0;
        }
    }

    private boolean misplacedUnderscore()
    {
        if(idx == 0 || idx + 1 == getLITERAL().length())
            return true;
        switch(kind)
        {
        case 0: // '\0'
            return !isDecimalDigit(peek(-1)) || !isDecimalDigit(peek(1));

        case 1: // '\001'
            return !isHexadecimalDigit(peek(-1)) || !isHexadecimalDigit(peek(1));

        case 3: // '\003'
            return !isBinaryDigit(peek(-1)) || !isBinaryDigit(peek(1));

        case 2: // '\002'
        default:
            throw new IllegalStateException("Unexpected literal kind");
        }
    }

    private Literal syntaxError(String msg)
    {
        String err = (new StringBuilder()).append("in ").append(name()).append(" literal \"").append(getLITERAL()).append("\": ").append(msg).toString();
        return new IllegalLiteral(err);
    }

    private Literal unexpectedCharacter(char c)
    {
        return syntaxError((new StringBuilder()).append("unexpected character '").append(c).append("'; not a valid digit").toString());
    }

    private String getLiteralString()
    {
        return buf.toString().toLowerCase();
    }

    private Literal buildLiteral()
    {
        setDigits(buf.toString().toLowerCase());
        NumericLiteral literal;
        if(!floating)
        {
            if(!whole)
                return syntaxError("at least one digit is required");
            if(kind == 0 && digits.charAt(0) == '0')
            {
                kind = 2;
                for(int idx = 1; idx < digits.length(); idx++)
                {
                    char c = digits.charAt(idx);
                    if(c < '0' || c > '7')
                        return unexpectedCharacter(c);
                }

            }
            if(isLong)
                literal = new LongLiteral(getLITERAL());
            else
                literal = new IntegerLiteral(getLITERAL());
        } else
        {
            if(kind == 1 && !exponent)
                return syntaxError("exponent is required");
            if(!whole && !fraction)
                return syntaxError("at least one digit is required in either the whole or fraction part");
            if(kind == 1)
                digits = (new StringBuilder()).append("0x").append(digits).toString();
            if(isFloat)
                literal = new FloatingPointLiteral(getLITERAL());
            else
                literal = new DoubleLiteral(getLITERAL());
        }
        literal.setDigits(getDigits());
        literal.setKind(getKind());
        return literal;
    }

    private Literal parseDigits()
    {
label0:
        do
            do
                if(have(1))
                {
                    char c = peek(0);
                    switch(c)
                    {
                    case 95: // '_'
                        if(misplacedUnderscore())
                            return syntaxError("misplaced underscore - underscores may only be used within sequences of digits");
                        skip(1);
                        break;

                    case 46: // '.'
                        if(kind != 0 && kind != 1)
                            return unexpectedCharacter(c);
                        else
                            return parseFractionPart();

                    case 76: // 'L'
                    case 108: // 'l'
                        if(have(2))
                            return syntaxError((new StringBuilder()).append("extra digits/characters after suffix ").append(c).toString());
                        isLong = true;
                        skip(1);
                        break;

                    case 70: // 'F'
                    case 102: // 'f'
                        if(kind == 3)
                            return unexpectedCharacter(c);
                        isFloat = true;
                        // fall through

                    case 68: // 'D'
                    case 100: // 'd'
                        if(kind == 3)
                            return unexpectedCharacter(c);
                        if(kind != 1)
                        {
                            if(have(2))
                                return syntaxError((new StringBuilder()).append("extra digits/characters after type suffix ").append(c).toString());
                            floating = true;
                            skip(1);
                        } else
                        {
                            whole = true;
                            pushChar();
                        }
                        break;

                    default:
                        switch(kind)
                        {
                        case 0: // '\0'
                            if(c == 'e' || c == 'E')
                                return parseExponentPart();
                            if(c == 'f' || c == 'F')
                            {
                                if(have(2))
                                    return syntaxError((new StringBuilder()).append("extra digits/characters after type suffix ").append(c).toString());
                                floating = true;
                                isFloat = true;
                                skip(1);
                            } else
                            if(c == 'd' || c == 'D')
                            {
                                if(have(2))
                                    return syntaxError((new StringBuilder()).append("extra digits/characters after type suffix ").append(c).toString());
                                floating = true;
                                skip(1);
                            } else
                            {
                                if(!isDecimalDigit(c))
                                    return unexpectedCharacter(c);
                                whole = true;
                                pushChar();
                            }
                            break;

                        case 1: // '\001'
                            if(c == 'p' || c == 'P')
                                return parseExponentPart();
                            if(!isHexadecimalDigit(c))
                                return unexpectedCharacter(c);
                            whole = true;
                            pushChar();
                            break;

                        case 3: // '\003'
                            if(!isBinaryDigit(c))
                                return unexpectedCharacter(c);
                            whole = true;
                            pushChar();
                            break;
                        }
                        continue label0;
                    }
                } else
                {
                    return buildLiteral();
                }
            while(true);
        while(true);
    }

    private Literal parseFractionPart()
    {
        floating = true;
        pushChar();
        do
        {
            if(!have(1))
                break;
            char c = peek(0);
            switch(c)
            {
            case 95: // '_'
                if(misplacedUnderscore())
                    return syntaxError("misplaced underscore - underscores may only be used as separators within sequences of valid digits");
                skip(1);
                break;

            case 46: // '.'
                return syntaxError("multiple decimal periods are not allowed");

            default:
                if(kind == 0)
                {
                    if(c == 'e' || c == 'E')
                        return parseExponentPart();
                    if(c == 'f' || c == 'F')
                    {
                        if(have(2))
                            return syntaxError((new StringBuilder()).append("extra digits/characters after type suffix ").append(c).toString());
                        floating = true;
                        isFloat = true;
                        skip(1);
                    } else
                    if(c == 'd' || c == 'D')
                    {
                        if(have(2))
                            return syntaxError((new StringBuilder()).append("extra digits/characters after type suffix ").append(c).toString());
                        floating = true;
                        skip(1);
                    } else
                    {
                        if(!isDecimalDigit(c))
                            return unexpectedCharacter(c);
                        pushChar();
                        fraction = true;
                    }
                } else
                {
                    if(c == 'p' || c == 'P')
                        return parseExponentPart();
                    if(!isHexadecimalDigit(c))
                        return unexpectedCharacter(c);
                    fraction = true;
                    pushChar();
                }
                break;
            }
        } while(true);
        return buildLiteral();
    }

    private Literal parseExponentPart()
    {
        floating = true;
        pushChar();
        if(have(1) && (peek(0) == '+' || peek(0) == '-'))
            pushChar();
        do
            if(have(1))
            {
                char c = peek(0);
                switch(c)
                {
                case 95: // '_'
                    if(misplacedUnderscore())
                        return syntaxError("misplaced underscore - underscores may only be used as separators within sequences of valid digits");
                    skip(1);
                    break;

                case 43: // '+'
                case 45: // '-'
                    return syntaxError("exponent sign character is only allowed as the first character of the exponent part of a floating point literal");

                case 46: // '.'
                    return syntaxError("multiple decimal periods are not allowed");

                case 80: // 'P'
                case 112: // 'p'
                    return syntaxError("multiple exponent specifiers are not allowed");

                case 70: // 'F'
                case 102: // 'f'
                    isFloat = true;
                    // fall through

                case 68: // 'D'
                case 100: // 'd'
                    if(have(2))
                        return syntaxError((new StringBuilder()).append("extra digits/characters after type suffix ").append(c).toString());
                    skip(1);
                    break;

                default:
                    if(!isDecimalDigit(c))
                        return unexpectedCharacter(c);
                    pushChar();
                    exponent = true;
                    break;
                }
            } else
            {
                return buildLiteral();
            }
        while(true);
    }

    public NumericLiteral()
    {
        digits = "";
        kind = 0;
        buf = new StringBuffer();
        idx = 0;
        type_computed = false;
    }

    public void init$Children()
    {
    }

    public NumericLiteral(String p0)
    {
        digits = "";
        kind = 0;
        buf = new StringBuffer();
        idx = 0;
        type_computed = false;
        setLITERAL(p0);
    }

    public NumericLiteral(Symbol p0)
    {
        digits = "";
        kind = 0;
        buf = new StringBuffer();
        idx = 0;
        type_computed = false;
        setLITERAL(p0);
    }

    protected int numChildren()
    {
        return 0;
    }

    public boolean mayHaveRewrite()
    {
        return true;
    }

    public void setLITERAL(String value)
    {
        tokenString_LITERAL = value;
    }

    public void setLITERAL(Symbol symbol)
    {
        if(symbol.value != null && !(symbol.value instanceof String))
        {
            throw new UnsupportedOperationException("setLITERAL is only valid for String lexemes");
        } else
        {
            tokenString_LITERAL = (String)symbol.value;
            LITERALstart = symbol.getStart();
            LITERALend = symbol.getEnd();
            return;
        }
    }

    public String getLITERAL()
    {
        return tokenString_LITERAL == null ? "" : tokenString_LITERAL;
    }

    public long parseLong()
    {
        ASTNode.State state = state();
        switch(getKind())
        {
        case 1: // '\001'
            return parseLongHexadecimal();

        case 2: // '\002'
            return parseLongOctal();

        case 3: // '\003'
            return parseLongBinary();

        case 0: // '\0'
        default:
            return parseLongDecimal();
        }
    }

    public long parseLongHexadecimal()
    {
        ASTNode.State state = state();
        long val = 0L;
        if(digits.length() > 16)
        {
            for(int i = 0; i < digits.length() - 16; i++)
                if(digits.charAt(i) != '0')
                    throw new NumberFormatException("");

        }
        for(int i = 0; i < digits.length(); i++)
        {
            int c = digits.charAt(i);
            if(c >= 97 && c <= 102)
                c = (c - 97) + 10;
            else
                c -= 48;
            val = val * 16L + (long)c;
        }

        return val;
    }

    public long parseLongOctal()
    {
        ASTNode.State state = state();
        long val = 0L;
        if(digits.length() > 21)
        {
            for(int i = 0; i < digits.length() - 21; i++)
            {
                if(i == digits.length() - 21 - 1)
                {
                    if(digits.charAt(i) != '0' && digits.charAt(i) != '1')
                        throw new NumberFormatException("");
                    continue;
                }
                if(digits.charAt(i) != '0')
                    throw new NumberFormatException("");
            }

        }
        for(int i = 0; i < digits.length(); i++)
        {
            int c = digits.charAt(i) - 48;
            val = val * 8L + (long)c;
        }

        return val;
    }

    public long parseLongBinary()
    {
        ASTNode.State state = state();
        long val = 0L;
        if(digits.length() > 64)
        {
            for(int i = 0; i < digits.length() - 64; i++)
                if(digits.charAt(i) != '0')
                    throw new NumberFormatException("");

        }
        for(int i = 0; i < digits.length(); i++)
            if(digits.charAt(i) == '1')
                val |= 1L << digits.length() - i - 1;

        return val;
    }

    public long parseLongDecimal()
    {
        ASTNode.State state = state();
        long val = 0L;
        long prev = 0L;
        for(int i = 0; i < digits.length(); i++)
        {
            prev = val;
            int c = digits.charAt(i);
            if(c >= 48 && c <= 57)
                c -= 48;
            else
                throw new NumberFormatException("");
            val = val * 10L + (long)c;
            if(val >= prev)
                continue;
            boolean negMinValue = i == digits.length() - 1 && isNegative() && val == 0x8000000000000000L;
            if(!negMinValue)
                throw new NumberFormatException("");
        }

        if(val == 0x8000000000000000L)
            return val;
        if(val < 0L)
            throw new NumberFormatException("");
        else
            return isNegative() ? -val : val;
    }

    public boolean needsRewrite()
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean isNegative()
    {
        ASTNode.State state = state();
        return getLITERAL().charAt(0) == '-';
    }

    public String getDigits()
    {
        ASTNode.State state = state();
        return digits;
    }

    public int getKind()
    {
        ASTNode.State state = state();
        return kind;
    }

    public int getRadix()
    {
        ASTNode.State state = state();
        switch(kind)
        {
        case 1: // '\001'
            return 16;

        case 2: // '\002'
            return 8;

        case 3: // '\003'
            return 2;

        case 0: // '\0'
        default:
            return 10;
        }
    }

    public boolean isDecimal()
    {
        ASTNode.State state = state();
        return kind == 0;
    }

    public boolean isHex()
    {
        ASTNode.State state = state();
        return kind == 1;
    }

    public boolean isOctal()
    {
        ASTNode.State state = state();
        return kind == 2;
    }

    public boolean isBinary()
    {
        ASTNode.State state = state();
        return kind == 3;
    }

    public TypeDecl type()
    {
        if(type_computed)
            return type_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        type_value = type_compute();
        if(isFinal && num == state().boundariesCrossed)
            type_computed = true;
        return type_value;
    }

    private TypeDecl type_compute()
    {
        return unknownType();
    }

    public ASTNode rewriteTo()
    {
        if(needsRewrite())
        {
            state().duringLiterals++;
            ASTNode result = rewriteRule0();
            state().duringLiterals--;
            return result;
        } else
        {
            return super.rewriteTo();
        }
    }

    private Literal rewriteRule0()
    {
        return parse();
    }

    public volatile Literal clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile PrimaryExpr clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile Expr clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile ASTNode fullCopy()
    {
        return fullCopy();
    }

    public volatile ASTNode copy()
    {
        return copy();
    }

    public volatile ASTNode clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile Symbol clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public static final int DECIMAL = 0;
    public static final int HEXADECIMAL = 1;
    public static final int OCTAL = 2;
    public static final int BINARY = 3;
    protected String digits;
    protected int kind;
    private StringBuffer buf;
    private int idx;
    private boolean whole;
    private boolean fraction;
    private boolean exponent;
    private boolean floating;
    private boolean isFloat;
    private boolean isLong;
    protected boolean type_computed;
    protected TypeDecl type_value;
}
