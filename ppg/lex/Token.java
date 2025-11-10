// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Token.java

package ppg.lex;

import java.io.*;
import java_cup.runtime.Symbol;

// Referenced classes of package ppg.lex:
//            LexerResult

public class Token
    implements LexerResult
{

    public Token(String filename, int lineno, Object value)
    {
        this(-1, filename, lineno, -1, -1, value);
    }

    public Token(int id, String filename, int lineno, int left, int right, Object value)
    {
        symbol = new Symbol(id, left, right, this);
        lastID = id;
        this.filename = filename;
        this.lineno = lineno;
        this.value = value;
    }

    public int getCode()
    {
        return symbol.sym;
    }

    public Symbol getSymbol()
    {
        return symbol;
    }

    public Object getValue()
    {
        return value;
    }

    public String getID()
    {
        return toString(symbol.sym);
    }

    public static String toString(int type)
    {
        switch(type)
        {
        case 2: // '\002'
            return "INCLUDE";

        case 39: // '\''
            return "EXTEND";

        case 4: // '\004'
            return "DROP";

        case 40: // '('
            return "OVERRIDE";

        case 5: // '\005'
            return "TRANSFER";

        case 22: // '\026'
            return "IMPORT";

        case 13: // '\r'
            return "CCEQ";

        case 11: // '\013'
            return "SEMI";

        case 10: // '\n'
            return "COMMA";

        case 18: // '\022'
            return "DOT";

        case 12: // '\f'
            return "COLON";

        case 6: // '\006'
            return "LBRACE";

        case 7: // '\007'
            return "RBRACE";

        case 19: // '\023'
            return "LBRACK";

        case 20: // '\024'
            return "RBRACK";

        case 37: // '%'
            return "ID";

        case 38: // '&'
            return "CODE_STR";

        case 36: // '$'
            return "STRING_CONST";

        case 29: // '\035'
            return "WITH";

        case 25: // '\031'
            return "PARSER";

        case 27: // '\033'
            return "INIT";

        case 31: // '\037'
            return "STAR";

        case 14: // '\016'
            return "BAR";

        case 28: // '\034'
            return "SCAN";

        case 26: // '\032'
            return "NON";

        case 23: // '\027'
            return "CODE";

        case 33: // '!'
            return "LEFT";

        case 30: // '\036'
            return "START";

        case 16: // '\020'
            return "NONTERMINAL";

        case 24: // '\030'
            return "ACTION";

        case 3: // '\003'
            return "TO";

        case 21: // '\025'
            return "PACKAGE";

        case 35: // '#'
            return "NONASSOC";

        case 32: // ' '
            return "PRECEDENCE";

        case 17: // '\021'
            return "PRECEDENCE";

        case 15: // '\017'
            return "TERMINAL";

        case 34: // '"'
            return "RIGHT";

        case 0: // '\0'
            return "EOF";

        case 1: // '\001'
            return "ERROR";

        case 8: // '\b'
        case 9: // '\t'
        default:
            System.out.println("Invalid token conversion: " + type);
            break;
        }
        System.exit(2);
        return null;
    }

    public String toString()
    {
        return (String)value;
    }

    public void unparse(OutputStream o)
    {
        if(value != null)
            try
            {
                o.write((filename + ":" + lineno + ": " + getID() + ": \"" + value + "\"").getBytes());
            }
            catch(IOException e) { }
    }

    public String getFilename()
    {
        return filename;
    }

    public int lineNumber()
    {
        return lineno;
    }

    public int getLineno()
    {
        return lineno;
    }

    public void setLineno(int i)
    {
        lineno = i;
    }

    private Symbol symbol;
    private String filename;
    private int lineno;
    private Object value;
    static int lastID;
}
