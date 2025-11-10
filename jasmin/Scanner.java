// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Scanner.java

package jasmin;

import jas.jasError;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Hashtable;
import java_cup.runtime.Symbol;

// Referenced classes of package jasmin:
//            sym, ReservedWords, ReservedInstructions, ScannerUtils

class Scanner
    implements java_cup.runtime.Scanner
{

    protected static boolean whitespace(int c)
    {
        return " \n\t\r".indexOf(c) != -1;
    }

    protected static boolean separator(int c)
    {
        return " \n\t\r:=".indexOf(c) != -1;
    }

    protected void advance()
        throws IOException
    {
        next_char = inp.read();
        if(next_char == 10)
        {
            line_num++;
            char_num = 0;
            line.setLength(0);
        } else
        {
            line.append((char)next_char);
            char_num++;
        }
    }

    public Scanner(InputStream i)
        throws IOException
    {
        dict = new Hashtable();
        inp = new InputStreamReader(i);
        line_num = 1;
        char_num = 0;
        line = new StringBuffer();
        chars = new char[65000];
        secondChars = new char[65000];
        unicodeBuffer = new char[4];
        is_first_sep = true;
        advance();
    }

    int readOctal(int firstChar)
        throws IOException
    {
        int d1 = firstChar;
        advance();
        int d2 = next_char;
        advance();
        int d3 = next_char;
        return (d1 - 48 & 7) * 64 + (d2 - 48 & 7) * 8 + (d3 - 48 & 7);
    }

    public Symbol next_token()
        throws IOException, jasError
    {
        token_line_num = line_num;
        int pos;
label0:
        do
            switch(next_char)
            {
            case 59: // ';'
                do
                    advance();
                while(next_char != 10);
                // fall through

            case 10: // '\n'
                do
                {
                    do
                        advance();
                    while(whitespace(next_char));
                    if(next_char != 59)
                        break;
                    do
                        advance();
                    while(next_char != 10);
                } while(true);
                if(is_first_sep)
                {
                    return next_token();
                } else
                {
                    token_line_num = line_num;
                    return new Symbol(74);
                }

            case 34: // '"'
                pos = 0;
                is_first_sep = false;
                do
                {
                    advance();
                    if(next_char == 92)
                    {
                        advance();
                        switch(next_char)
                        {
                        case 110: // 'n'
                            next_char = 10;
                            break;

                        case 114: // 'r'
                            next_char = 13;
                            break;

                        case 116: // 't'
                            next_char = 9;
                            break;

                        case 102: // 'f'
                            next_char = 12;
                            break;

                        case 98: // 'b'
                            next_char = 8;
                            break;

                        case 117: // 'u'
                            advance();
                            unicodeBuffer[0] = (char)next_char;
                            advance();
                            unicodeBuffer[1] = (char)next_char;
                            advance();
                            unicodeBuffer[2] = (char)next_char;
                            advance();
                            unicodeBuffer[3] = (char)next_char;
                            next_char = (char)Integer.parseInt(new String(unicodeBuffer, 0, 4), 16);
                            break;

                        case 34: // '"'
                            next_char = 34;
                            break;

                        case 39: // '\''
                            next_char = 39;
                            break;

                        case 92: // '\\'
                            next_char = 92;
                            break;

                        case 48: // '0'
                        case 49: // '1'
                        case 50: // '2'
                        case 51: // '3'
                        case 52: // '4'
                        case 53: // '5'
                        case 54: // '6'
                        case 55: // '7'
                            next_char = readOctal(next_char);
                            break;

                        default:
                            throw new jasError("Bad backslash escape sequence");
                        }
                    } else
                    if(next_char == 34 || next_char < 0)
                        break;
                    try
                    {
                        if(chars.length == pos)
                        {
                            char newChars[] = new char[chars.length * 2];
                            System.arraycopy(chars, 0, newChars, 0, chars.length);
                            chars = newChars;
                        }
                        chars[pos] = (char)next_char;
                    }
                    catch(ArrayIndexOutOfBoundsException abe)
                    {
                        char tmparray[] = new char[chars.length * 2];
                        System.arraycopy(chars, 0, tmparray, 0, chars.length);
                        chars = tmparray;
                        chars[pos] = (char)next_char;
                    }
                    pos++;
                } while(true);
                advance();
                return new Symbol(284, new String(chars, 0, pos));

            case 9: // '\t'
            case 13: // '\r'
            case 32: // ' '
                advance();
                break;

            case 61: // '='
                advance();
                is_first_sep = false;
                return new Symbol(73);

            case 58: // ':'
                advance();
                is_first_sep = false;
                return new Symbol(75);

            case -1: 
                is_first_sep = false;
                char_num = -1;
                line.setLength(0);
                return new Symbol(0);

            case 0: // '\0'
            case 1: // '\001'
            case 2: // '\002'
            case 3: // '\003'
            case 4: // '\004'
            case 5: // '\005'
            case 6: // '\006'
            case 7: // '\007'
            case 8: // '\b'
            case 11: // '\013'
            case 12: // '\f'
            case 14: // '\016'
            case 15: // '\017'
            case 16: // '\020'
            case 17: // '\021'
            case 18: // '\022'
            case 19: // '\023'
            case 20: // '\024'
            case 21: // '\025'
            case 22: // '\026'
            case 23: // '\027'
            case 24: // '\030'
            case 25: // '\031'
            case 26: // '\032'
            case 27: // '\033'
            case 28: // '\034'
            case 29: // '\035'
            case 30: // '\036'
            case 31: // '\037'
            case 33: // '!'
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
            case 46: // '.'
            case 47: // '/'
            case 48: // '0'
            case 49: // '1'
            case 50: // '2'
            case 51: // '3'
            case 52: // '4'
            case 53: // '5'
            case 54: // '6'
            case 55: // '7'
            case 56: // '8'
            case 57: // '9'
            case 60: // '<'
            default:
                pos = 0;
                chars[0] = (char)next_char;
                is_first_sep = false;
                pos++;
                break label0;
            }
        while(true);
        do
        {
            advance();
            if(separator(next_char))
                break;
            try
            {
                chars[pos] = (char)next_char;
            }
            catch(ArrayIndexOutOfBoundsException abe)
            {
                char tmparray[] = new char[chars.length * 2];
                System.arraycopy(chars, 0, tmparray, 0, chars.length);
                chars = tmparray;
                chars[pos] = (char)next_char;
            }
            pos++;
        } while(true);
        int secondPos = translateUnicodeCharacters(pos);
        String str = new String(secondChars, 0, secondPos);
        Symbol tok;
        if((tok = tryParseAsNumber(str)) != null)
            return tok;
        if((tok = ReservedWords.get(str)) != null || (tok = ReservedInstructions.get(str)) != null)
            return tok;
        else
            return new Symbol(285, str);
    }

    private Symbol tryParseAsNumber(String str)
        throws jasError
    {
        if(str.isEmpty())
            return null;
        if(str.equals("+DoubleInfinity"))
            return new Symbol(287, new Double((1.0D / 0.0D)));
        if(str.equals("+DoubleNaN"))
            return new Symbol(287, new Double((0.0D / 0.0D)));
        if(str.equals("+FloatNaN"))
            return new Symbol(287, new Float((0.0D / 0.0D)));
        if(str.equals("-DoubleInfinity"))
            return new Symbol(287, new Double((-1.0D / 0.0D)));
        if(str.equals("+FloatInfinity"))
            return new Symbol(287, new Float((1.0F / 0.0F)));
        if(str.equals("-FloatInfinity"))
            return new Symbol(287, new Float((-1.0F / 0.0F)));
        Symbol tok;
        if((tok = ReservedWords.get(str)) != null)
            return tok;
        int idxOpen = str.indexOf("(");
        int idxClose = str.indexOf(")");
        if(idxOpen > 0 && idxClose > idxOpen)
            return null;
        char c = str.charAt(0);
        if(c == '0' || c == '1' || c == '2' || c == '3' || c == '4' || c == '5' || c == '6' || c == '7' || c == '8' || c == '9' || c == '-' || c == '+' || c == '.')
        {
            Number num;
            try
            {
                num = ScannerUtils.convertNumber(str);
            }
            catch(NumberFormatException e)
            {
                if(chars[0] == '.')
                    throw new jasError("Unknown directive or badly formed number.");
                else
                    throw new jasError((new StringBuilder()).append("Badly formatted number: ").append(str).toString());
            }
            if(num instanceof Integer)
                return new Symbol(286, new Integer(num.intValue()));
            else
                return new Symbol(287, num);
        } else
        {
            return null;
        }
    }

    private int translateUnicodeCharacters(int pos)
    {
        int secondPos = 0;
        for(int i = 0; i < pos; i++)
        {
            if(chars[i] == '\\' && i + 5 < pos && chars[i + 1] == 'u')
            {
                int intValue = Integer.parseInt(new String(chars, i + 2, 4), 16);
                try
                {
                    secondChars[secondPos] = (char)intValue;
                }
                catch(ArrayIndexOutOfBoundsException abe)
                {
                    char tmparray[] = new char[secondChars.length * 2];
                    System.arraycopy(secondChars, 0, tmparray, 0, secondChars.length);
                    secondChars = tmparray;
                    secondChars[secondPos] = (char)intValue;
                }
                secondPos++;
                i += 5;
                continue;
            }
            try
            {
                secondChars[secondPos] = chars[i];
            }
            catch(ArrayIndexOutOfBoundsException abe)
            {
                char tmparray[] = new char[secondChars.length * 2];
                System.arraycopy(secondChars, 0, tmparray, 0, secondChars.length);
                secondChars = tmparray;
                secondChars[secondPos] = chars[i];
            }
            secondPos++;
        }

        return secondPos;
    }

    InputStreamReader inp;
    int next_char;
    char chars[];
    char secondChars[];
    char unicodeBuffer[];
    boolean is_first_sep;
    static final String WHITESPACE = " \n\t\r";
    static final String SEPARATORS = " \n\t\r:=";
    public int line_num;
    public int char_num;
    public int token_line_num;
    public StringBuffer line;
    public Hashtable dict;
    static final int BIGNUM = 65000;
}
