// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Literal.java

package soot.JastAddJ;

import beaver.Symbol;

// Referenced classes of package soot.JastAddJ:
//            PrimaryExpr, BooleanLiteral, StringLiteral, DoubleLiteral, 
//            NumericLiteral, FloatingPointLiteral, IntegerLiteral, LongLiteral, 
//            Constant, ASTNode, Expr

public abstract class Literal extends PrimaryExpr
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        constant_computed = false;
        constant_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public Literal clone()
        throws CloneNotSupportedException
    {
        Literal node = (Literal)super.clone();
        node.constant_computed = false;
        node.constant_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public static Literal buildBooleanLiteral(boolean value)
    {
        return new BooleanLiteral(value ? "true" : "false");
    }

    public static Literal buildStringLiteral(String value)
    {
        return new StringLiteral(value);
    }

    public void toString(StringBuffer s)
    {
        s.append(getLITERAL());
    }

    protected static String escape(String s)
    {
        StringBuffer result = new StringBuffer();
        for(int i = 0; i < s.length(); i++)
            switch(s.charAt(i))
            {
            case 8: // '\b'
                result.append("\\b");
                break;

            case 9: // '\t'
                result.append("\\t");
                break;

            case 10: // '\n'
                result.append("\\n");
                break;

            case 12: // '\f'
                result.append("\\f");
                break;

            case 13: // '\r'
                result.append("\\r");
                break;

            case 34: // '"'
                result.append("\\\"");
                break;

            case 39: // '\''
                result.append("\\'");
                break;

            case 92: // '\\'
                result.append("\\\\");
                break;

            default:
                int value = s.charAt(i);
                if(value < 32 || value > 126)
                    result.append(asEscape(value));
                else
                    result.append(s.charAt(i));
                break;
            }

        return result.toString();
    }

    protected static String asEscape(int value)
    {
        StringBuffer s = new StringBuffer("\\u");
        String hex = Integer.toHexString(value);
        for(int i = 0; i < 4 - hex.length(); i++)
            s.append("0");

        s.append(hex);
        return s.toString();
    }

    public Literal()
    {
        constant_computed = false;
    }

    public void init$Children()
    {
    }

    public Literal(String p0)
    {
        constant_computed = false;
        setLITERAL(p0);
    }

    public Literal(Symbol p0)
    {
        constant_computed = false;
        setLITERAL(p0);
    }

    protected int numChildren()
    {
        return 0;
    }

    public boolean mayHaveRewrite()
    {
        return false;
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

    public static Literal buildDoubleLiteral(double value)
    {
        String digits = Double.toString(value);
        NumericLiteral lit = new DoubleLiteral(digits);
        lit.setDigits(digits);
        lit.setKind(0);
        return lit;
    }

    public static Literal buildFloatLiteral(float value)
    {
        String digits = Float.toString(value);
        NumericLiteral lit = new FloatingPointLiteral(digits);
        lit.setDigits(digits);
        lit.setKind(0);
        return lit;
    }

    public static Literal buildIntegerLiteral(int value)
    {
        String digits = Integer.toHexString(value);
        NumericLiteral lit = new IntegerLiteral((new StringBuilder()).append("0x").append(digits).toString());
        lit.setDigits(digits.toLowerCase());
        lit.setKind(1);
        return lit;
    }

    public static Literal buildLongLiteral(long value)
    {
        String digits = Long.toHexString(value);
        NumericLiteral lit = new LongLiteral((new StringBuilder()).append("0x").append(digits).toString());
        lit.setDigits(digits.toLowerCase());
        lit.setKind(1);
        return lit;
    }

    public Constant constant()
    {
        if(constant_computed)
            return constant_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        constant_value = constant_compute();
        if(isFinal && num == state().boundariesCrossed)
            constant_computed = true;
        return constant_value;
    }

    private Constant constant_compute()
    {
        throw new UnsupportedOperationException((new StringBuilder()).append("ConstantExpression operation constant not supported for type ").append(getClass().getName()).toString());
    }

    public boolean isConstant()
    {
        ASTNode.State state = state();
        return true;
    }

    public String dumpString()
    {
        ASTNode.State state = state();
        return (new StringBuilder()).append(getClass().getName()).append(" [").append(getLITERAL()).append("]").toString();
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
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

    protected String tokenString_LITERAL;
    public int LITERALstart;
    public int LITERALend;
    protected boolean constant_computed;
    protected Constant constant_value;
}
