// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TokenMgrError.java

package org.graphstream.util.parser;


public class TokenMgrError extends Error
{

    protected static final String addEscapes(String str)
    {
        StringBuffer retval = new StringBuffer();
        for(int i = 0; i < str.length(); i++)
        {
            char ch;
            switch(str.charAt(i))
            {
            case 0: // '\0'
                break;

            case 8: // '\b'
                retval.append("\\b");
                break;

            case 9: // '\t'
                retval.append("\\t");
                break;

            case 10: // '\n'
                retval.append("\\n");
                break;

            case 12: // '\f'
                retval.append("\\f");
                break;

            case 13: // '\r'
                retval.append("\\r");
                break;

            case 34: // '"'
                retval.append("\\\"");
                break;

            case 39: // '\''
                retval.append("\\'");
                break;

            case 92: // '\\'
                retval.append("\\\\");
                break;

            default:
                if((ch = str.charAt(i)) < ' ' || ch > '~')
                {
                    String s = (new StringBuilder()).append("0000").append(Integer.toString(ch, 16)).toString();
                    retval.append((new StringBuilder()).append("\\u").append(s.substring(s.length() - 4, s.length())).toString());
                } else
                {
                    retval.append(ch);
                }
                break;
            }
        }

        return retval.toString();
    }

    protected static String LexicalError(boolean EOFSeen, int lexState, int errorLine, int errorColumn, String errorAfter, char curChar)
    {
        return (new StringBuilder()).append("Lexical error at line ").append(errorLine).append(", column ").append(errorColumn).append(".  Encountered: ").append(EOFSeen ? "<EOF> " : (new StringBuilder()).append("\"").append(addEscapes(String.valueOf(curChar))).append("\"").append(" (").append(curChar).append("), ").toString()).append("after : \"").append(addEscapes(errorAfter)).append("\"").toString();
    }

    public String getMessage()
    {
        return super.getMessage();
    }

    public TokenMgrError()
    {
    }

    public TokenMgrError(String message, int reason)
    {
        super(message);
        errorCode = reason;
    }

    public TokenMgrError(boolean EOFSeen, int lexState, int errorLine, int errorColumn, String errorAfter, char curChar, int reason)
    {
        this(LexicalError(EOFSeen, lexState, errorLine, errorColumn, errorAfter, curChar), reason);
    }

    private static final long serialVersionUID = 1L;
    public static final int LEXICAL_ERROR = 0;
    public static final int STATIC_LEXER_ERROR = 1;
    public static final int INVALID_LEXICAL_STATE = 2;
    public static final int LOOP_DETECTED = 3;
    int errorCode;
}
