// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Token.java

package polyglot.lex;

import java_cup.runtime.Symbol;
import polyglot.util.Position;

public abstract class Token
{

    public Token(Position position, int symbol)
    {
        this.position = position;
        this.symbol = symbol;
    }

    public Position getPosition()
    {
        return position;
    }

    public Symbol symbol()
    {
        return new Symbol(symbol, this);
    }

    protected static String escape(String s)
    {
        StringBuffer sb = new StringBuffer();
        for(int i = 0; i < s.length(); i++)
            switch(s.charAt(i))
            {
            case 9: // '\t'
                sb.append("\\t");
                break;

            case 12: // '\f'
                sb.append("\\f");
                break;

            case 10: // '\n'
                sb.append("\\n");
                break;

            case 11: // '\013'
            default:
                if(s.charAt(i) < ' ' || s.charAt(i) > '~' && s.charAt(i) < '\377')
                    sb.append("\\" + Integer.toOctalString(s.charAt(i)));
                else
                    sb.append(s.charAt(i));
                break;
            }

        return sb.toString();
    }

    Position position;
    int symbol;
}
