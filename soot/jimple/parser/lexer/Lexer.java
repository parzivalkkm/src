// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Lexer.java

package soot.jimple.parser.lexer;

import java.io.*;
import soot.jimple.parser.node.*;

// Referenced classes of package soot.jimple.parser.lexer:
//            LexerException

public class Lexer
{
    public static class State
    {

        public int id()
        {
            return id;
        }

        public static final State INITIAL = new State(0);
        private int id;


        private State(int id)
        {
            this.id = id;
        }
    }


    protected void filter()
        throws LexerException, IOException
    {
    }

    public Lexer(PushbackReader in)
    {
        state = State.INITIAL;
        this.in = in;
    }

    public Token peek()
        throws LexerException, IOException
    {
        while(token == null) 
        {
            token = getToken();
            filter();
        }
        return token;
    }

    public Token next()
        throws LexerException, IOException
    {
        while(token == null) 
        {
            token = getToken();
            filter();
        }
        Token result = token;
        token = null;
        return result;
    }

    protected Token getToken()
        throws IOException, LexerException
    {
        int dfa_state = 0;
        int start_pos = pos;
        int start_line = line;
        int accept_state = -1;
        int accept_token = -1;
        int accept_length = -1;
        int accept_pos = -1;
        int accept_line = -1;
        int gotoTable[][][] = gotoTable[state.id()];
        int accept[] = accept[state.id()];
        text.setLength(0);
        do
        {
            do
            {
                int c = getChar();
                if(c != -1)
                {
                    switch(c)
                    {
                    case 10: // '\n'
                        if(cr)
                        {
                            cr = false;
                        } else
                        {
                            line++;
                            pos = 0;
                        }
                        break;

                    case 13: // '\r'
                        line++;
                        pos = 0;
                        cr = true;
                        break;

                    default:
                        pos++;
                        cr = false;
                        break;
                    }
                    text.append((char)c);
label0:
                    do
                    {
                        int oldState = dfa_state >= -1 ? dfa_state : -2 - dfa_state;
                        dfa_state = -1;
                        int tmp1[][] = gotoTable[oldState];
                        int low = 0;
                        int high = tmp1.length - 1;
                        int tmp2[];
                        do
                        {
                            if(low > high)
                                continue label0;
                            int middle = low + high >>> 1;
                            tmp2 = tmp1[middle];
                            if(c < tmp2[0])
                            {
                                high = middle - 1;
                                continue;
                            }
                            if(c <= tmp2[1])
                                break;
                            low = middle + 1;
                        } while(true);
                        dfa_state = tmp2[2];
                    } while(dfa_state < -1);
                } else
                {
                    dfa_state = -1;
                }
                if(dfa_state < 0)
                    break;
                if(accept[dfa_state] != -1)
                {
                    accept_state = dfa_state;
                    accept_token = accept[dfa_state];
                    accept_length = text.length();
                    accept_pos = pos;
                    accept_line = line;
                }
            } while(true);
            if(accept_state == -1)
                break;
            switch(accept_token)
            {
            case 0: // '\0'
            {
                Token token = new0(getText(accept_length), start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 1: // '\001'
            {
                Token token = new1(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 2: // '\002'
            {
                Token token = new2(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 3: // '\003'
            {
                Token token = new3(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 4: // '\004'
            {
                Token token = new4(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 5: // '\005'
            {
                Token token = new5(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 6: // '\006'
            {
                Token token = new6(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 7: // '\007'
            {
                Token token = new7(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 8: // '\b'
            {
                Token token = new8(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 9: // '\t'
            {
                Token token = new9(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 10: // '\n'
            {
                Token token = new10(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 11: // '\013'
            {
                Token token = new11(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 12: // '\f'
            {
                Token token = new12(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 13: // '\r'
            {
                Token token = new13(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 14: // '\016'
            {
                Token token = new14(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 15: // '\017'
            {
                Token token = new15(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 16: // '\020'
            {
                Token token = new16(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 17: // '\021'
            {
                Token token = new17(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 18: // '\022'
            {
                Token token = new18(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 19: // '\023'
            {
                Token token = new19(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 20: // '\024'
            {
                Token token = new20(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 21: // '\025'
            {
                Token token = new21(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 22: // '\026'
            {
                Token token = new22(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 23: // '\027'
            {
                Token token = new23(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 24: // '\030'
            {
                Token token = new24(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 25: // '\031'
            {
                Token token = new25(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 26: // '\032'
            {
                Token token = new26(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 27: // '\033'
            {
                Token token = new27(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 28: // '\034'
            {
                Token token = new28(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 29: // '\035'
            {
                Token token = new29(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 30: // '\036'
            {
                Token token = new30(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 31: // '\037'
            {
                Token token = new31(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 32: // ' '
            {
                Token token = new32(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 33: // '!'
            {
                Token token = new33(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 34: // '"'
            {
                Token token = new34(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 35: // '#'
            {
                Token token = new35(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 36: // '$'
            {
                Token token = new36(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 37: // '%'
            {
                Token token = new37(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 38: // '&'
            {
                Token token = new38(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 39: // '\''
            {
                Token token = new39(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 40: // '('
            {
                Token token = new40(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 41: // ')'
            {
                Token token = new41(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 42: // '*'
            {
                Token token = new42(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 43: // '+'
            {
                Token token = new43(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 44: // ','
            {
                Token token = new44(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 45: // '-'
            {
                Token token = new45(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 46: // '.'
            {
                Token token = new46(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 47: // '/'
            {
                Token token = new47(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 48: // '0'
            {
                Token token = new48(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 49: // '1'
            {
                Token token = new49(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 50: // '2'
            {
                Token token = new50(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 51: // '3'
            {
                Token token = new51(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 52: // '4'
            {
                Token token = new52(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 53: // '5'
            {
                Token token = new53(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 54: // '6'
            {
                Token token = new54(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 55: // '7'
            {
                Token token = new55(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 56: // '8'
            {
                Token token = new56(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 57: // '9'
            {
                Token token = new57(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 58: // ':'
            {
                Token token = new58(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 59: // ';'
            {
                Token token = new59(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 60: // '<'
            {
                Token token = new60(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 61: // '='
            {
                Token token = new61(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 62: // '>'
            {
                Token token = new62(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 63: // '?'
            {
                Token token = new63(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 64: // '@'
            {
                Token token = new64(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 65: // 'A'
            {
                Token token = new65(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 66: // 'B'
            {
                Token token = new66(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 67: // 'C'
            {
                Token token = new67(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 68: // 'D'
            {
                Token token = new68(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 69: // 'E'
            {
                Token token = new69(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 70: // 'F'
            {
                Token token = new70(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 71: // 'G'
            {
                Token token = new71(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 72: // 'H'
            {
                Token token = new72(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 73: // 'I'
            {
                Token token = new73(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 74: // 'J'
            {
                Token token = new74(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 75: // 'K'
            {
                Token token = new75(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 76: // 'L'
            {
                Token token = new76(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 77: // 'M'
            {
                Token token = new77(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 78: // 'N'
            {
                Token token = new78(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 79: // 'O'
            {
                Token token = new79(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 80: // 'P'
            {
                Token token = new80(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 81: // 'Q'
            {
                Token token = new81(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 82: // 'R'
            {
                Token token = new82(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 83: // 'S'
            {
                Token token = new83(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 84: // 'T'
            {
                Token token = new84(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 85: // 'U'
            {
                Token token = new85(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 86: // 'V'
            {
                Token token = new86(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 87: // 'W'
            {
                Token token = new87(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 88: // 'X'
            {
                Token token = new88(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 89: // 'Y'
            {
                Token token = new89(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 90: // 'Z'
            {
                Token token = new90(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 91: // '['
            {
                Token token = new91(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 92: // '\\'
            {
                Token token = new92(start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 93: // ']'
            {
                Token token = new93(getText(accept_length), start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 94: // '^'
            {
                Token token = new94(getText(accept_length), start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 95: // '_'
            {
                Token token = new95(getText(accept_length), start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 96: // '`'
            {
                Token token = new96(getText(accept_length), start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 97: // 'a'
            {
                Token token = new97(getText(accept_length), start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 98: // 'b'
            {
                Token token = new98(getText(accept_length), start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 99: // 'c'
            {
                Token token = new99(getText(accept_length), start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }

            case 100: // 'd'
            {
                Token token = new100(getText(accept_length), start_line + 1, start_pos + 1);
                pushBack(accept_length);
                pos = accept_pos;
                line = accept_line;
                return token;
            }
            }
        } while(true);
        if(text.length() > 0)
        {
            throw new LexerException((new StringBuilder()).append("[").append(start_line + 1).append(",").append(start_pos + 1).append("] Unknown token: ").append(text).toString());
        } else
        {
            EOF token = new EOF(start_line + 1, start_pos + 1);
            return token;
        }
    }

    Token new0(String text, int line, int pos)
    {
        return new TIgnored(text, line, pos);
    }

    Token new1(int line, int pos)
    {
        return new TAbstract(line, pos);
    }

    Token new2(int line, int pos)
    {
        return new TFinal(line, pos);
    }

    Token new3(int line, int pos)
    {
        return new TNative(line, pos);
    }

    Token new4(int line, int pos)
    {
        return new TPublic(line, pos);
    }

    Token new5(int line, int pos)
    {
        return new TProtected(line, pos);
    }

    Token new6(int line, int pos)
    {
        return new TPrivate(line, pos);
    }

    Token new7(int line, int pos)
    {
        return new TStatic(line, pos);
    }

    Token new8(int line, int pos)
    {
        return new TSynchronized(line, pos);
    }

    Token new9(int line, int pos)
    {
        return new TTransient(line, pos);
    }

    Token new10(int line, int pos)
    {
        return new TVolatile(line, pos);
    }

    Token new11(int line, int pos)
    {
        return new TStrictfp(line, pos);
    }

    Token new12(int line, int pos)
    {
        return new TEnum(line, pos);
    }

    Token new13(int line, int pos)
    {
        return new TAnnotation(line, pos);
    }

    Token new14(int line, int pos)
    {
        return new TClass(line, pos);
    }

    Token new15(int line, int pos)
    {
        return new TInterface(line, pos);
    }

    Token new16(int line, int pos)
    {
        return new TVoid(line, pos);
    }

    Token new17(int line, int pos)
    {
        return new TBoolean(line, pos);
    }

    Token new18(int line, int pos)
    {
        return new TByte(line, pos);
    }

    Token new19(int line, int pos)
    {
        return new TShort(line, pos);
    }

    Token new20(int line, int pos)
    {
        return new TChar(line, pos);
    }

    Token new21(int line, int pos)
    {
        return new TInt(line, pos);
    }

    Token new22(int line, int pos)
    {
        return new TLong(line, pos);
    }

    Token new23(int line, int pos)
    {
        return new TFloat(line, pos);
    }

    Token new24(int line, int pos)
    {
        return new TDouble(line, pos);
    }

    Token new25(int line, int pos)
    {
        return new TNullType(line, pos);
    }

    Token new26(int line, int pos)
    {
        return new TUnknown(line, pos);
    }

    Token new27(int line, int pos)
    {
        return new TExtends(line, pos);
    }

    Token new28(int line, int pos)
    {
        return new TImplements(line, pos);
    }

    Token new29(int line, int pos)
    {
        return new TBreakpoint(line, pos);
    }

    Token new30(int line, int pos)
    {
        return new TCase(line, pos);
    }

    Token new31(int line, int pos)
    {
        return new TCatch(line, pos);
    }

    Token new32(int line, int pos)
    {
        return new TCmp(line, pos);
    }

    Token new33(int line, int pos)
    {
        return new TCmpg(line, pos);
    }

    Token new34(int line, int pos)
    {
        return new TCmpl(line, pos);
    }

    Token new35(int line, int pos)
    {
        return new TDefault(line, pos);
    }

    Token new36(int line, int pos)
    {
        return new TEntermonitor(line, pos);
    }

    Token new37(int line, int pos)
    {
        return new TExitmonitor(line, pos);
    }

    Token new38(int line, int pos)
    {
        return new TGoto(line, pos);
    }

    Token new39(int line, int pos)
    {
        return new TIf(line, pos);
    }

    Token new40(int line, int pos)
    {
        return new TInstanceof(line, pos);
    }

    Token new41(int line, int pos)
    {
        return new TInterfaceinvoke(line, pos);
    }

    Token new42(int line, int pos)
    {
        return new TLengthof(line, pos);
    }

    Token new43(int line, int pos)
    {
        return new TLookupswitch(line, pos);
    }

    Token new44(int line, int pos)
    {
        return new TNeg(line, pos);
    }

    Token new45(int line, int pos)
    {
        return new TNew(line, pos);
    }

    Token new46(int line, int pos)
    {
        return new TNewarray(line, pos);
    }

    Token new47(int line, int pos)
    {
        return new TNewmultiarray(line, pos);
    }

    Token new48(int line, int pos)
    {
        return new TNop(line, pos);
    }

    Token new49(int line, int pos)
    {
        return new TRet(line, pos);
    }

    Token new50(int line, int pos)
    {
        return new TReturn(line, pos);
    }

    Token new51(int line, int pos)
    {
        return new TSpecialinvoke(line, pos);
    }

    Token new52(int line, int pos)
    {
        return new TStaticinvoke(line, pos);
    }

    Token new53(int line, int pos)
    {
        return new TDynamicinvoke(line, pos);
    }

    Token new54(int line, int pos)
    {
        return new TTableswitch(line, pos);
    }

    Token new55(int line, int pos)
    {
        return new TThrow(line, pos);
    }

    Token new56(int line, int pos)
    {
        return new TThrows(line, pos);
    }

    Token new57(int line, int pos)
    {
        return new TVirtualinvoke(line, pos);
    }

    Token new58(int line, int pos)
    {
        return new TNull(line, pos);
    }

    Token new59(int line, int pos)
    {
        return new TFrom(line, pos);
    }

    Token new60(int line, int pos)
    {
        return new TTo(line, pos);
    }

    Token new61(int line, int pos)
    {
        return new TWith(line, pos);
    }

    Token new62(int line, int pos)
    {
        return new TCls(line, pos);
    }

    Token new63(int line, int pos)
    {
        return new TComma(line, pos);
    }

    Token new64(int line, int pos)
    {
        return new TLBrace(line, pos);
    }

    Token new65(int line, int pos)
    {
        return new TRBrace(line, pos);
    }

    Token new66(int line, int pos)
    {
        return new TSemicolon(line, pos);
    }

    Token new67(int line, int pos)
    {
        return new TLBracket(line, pos);
    }

    Token new68(int line, int pos)
    {
        return new TRBracket(line, pos);
    }

    Token new69(int line, int pos)
    {
        return new TLParen(line, pos);
    }

    Token new70(int line, int pos)
    {
        return new TRParen(line, pos);
    }

    Token new71(int line, int pos)
    {
        return new TColon(line, pos);
    }

    Token new72(int line, int pos)
    {
        return new TDot(line, pos);
    }

    Token new73(int line, int pos)
    {
        return new TQuote(line, pos);
    }

    Token new74(int line, int pos)
    {
        return new TColonEquals(line, pos);
    }

    Token new75(int line, int pos)
    {
        return new TEquals(line, pos);
    }

    Token new76(int line, int pos)
    {
        return new TAnd(line, pos);
    }

    Token new77(int line, int pos)
    {
        return new TOr(line, pos);
    }

    Token new78(int line, int pos)
    {
        return new TXor(line, pos);
    }

    Token new79(int line, int pos)
    {
        return new TMod(line, pos);
    }

    Token new80(int line, int pos)
    {
        return new TCmpeq(line, pos);
    }

    Token new81(int line, int pos)
    {
        return new TCmpne(line, pos);
    }

    Token new82(int line, int pos)
    {
        return new TCmpgt(line, pos);
    }

    Token new83(int line, int pos)
    {
        return new TCmpge(line, pos);
    }

    Token new84(int line, int pos)
    {
        return new TCmplt(line, pos);
    }

    Token new85(int line, int pos)
    {
        return new TCmple(line, pos);
    }

    Token new86(int line, int pos)
    {
        return new TShl(line, pos);
    }

    Token new87(int line, int pos)
    {
        return new TShr(line, pos);
    }

    Token new88(int line, int pos)
    {
        return new TUshr(line, pos);
    }

    Token new89(int line, int pos)
    {
        return new TPlus(line, pos);
    }

    Token new90(int line, int pos)
    {
        return new TMinus(line, pos);
    }

    Token new91(int line, int pos)
    {
        return new TMult(line, pos);
    }

    Token new92(int line, int pos)
    {
        return new TDiv(line, pos);
    }

    Token new93(String text, int line, int pos)
    {
        return new TQuotedName(text, line, pos);
    }

    Token new94(String text, int line, int pos)
    {
        return new TFullIdentifier(text, line, pos);
    }

    Token new95(String text, int line, int pos)
    {
        return new TIdentifier(text, line, pos);
    }

    Token new96(String text, int line, int pos)
    {
        return new TAtIdentifier(text, line, pos);
    }

    Token new97(String text, int line, int pos)
    {
        return new TBoolConstant(text, line, pos);
    }

    Token new98(String text, int line, int pos)
    {
        return new TIntegerConstant(text, line, pos);
    }

    Token new99(String text, int line, int pos)
    {
        return new TFloatConstant(text, line, pos);
    }

    Token new100(String text, int line, int pos)
    {
        return new TStringConstant(text, line, pos);
    }

    private int getChar()
        throws IOException
    {
        if(eof)
            return -1;
        int result = in.read();
        if(result == -1)
            eof = true;
        return result;
    }

    private void pushBack(int acceptLength)
        throws IOException
    {
        int length = text.length();
        for(int i = length - 1; i >= acceptLength; i--)
        {
            eof = false;
            in.unread(text.charAt(i));
        }

    }

    protected void unread(Token token)
        throws IOException
    {
        String text = token.getText();
        int length = text.length();
        for(int i = length - 1; i >= 0; i--)
        {
            eof = false;
            in.unread(text.charAt(i));
        }

        pos = token.getPos() - 1;
        line = token.getLine() - 1;
    }

    private String getText(int acceptLength)
    {
        StringBuffer s = new StringBuffer(acceptLength);
        for(int i = 0; i < acceptLength; i++)
            s.append(text.charAt(i));

        return s.toString();
    }

    protected Token token;
    protected State state;
    private PushbackReader in;
    private int line;
    private int pos;
    private boolean cr;
    private boolean eof;
    private final StringBuffer text = new StringBuffer();
    private static int gotoTable[][][][];
    private static int accept[][];

    static 
    {
        try
        {
            DataInputStream s = new DataInputStream(new BufferedInputStream(soot/jimple/parser/lexer/Lexer.getResourceAsStream("/lexer.dat")));
            int length = s.readInt();
            gotoTable = new int[length][][][];
            for(int i = 0; i < gotoTable.length; i++)
            {
                length = s.readInt();
                gotoTable[i] = new int[length][][];
                for(int j = 0; j < gotoTable[i].length; j++)
                {
                    length = s.readInt();
                    gotoTable[i][j] = new int[length][3];
                    for(int k = 0; k < gotoTable[i][j].length; k++)
                    {
                        for(int l = 0; l < 3; l++)
                            gotoTable[i][j][k][l] = s.readInt();

                    }

                }

            }

            length = s.readInt();
            accept = new int[length][];
            for(int i = 0; i < accept.length; i++)
            {
                length = s.readInt();
                accept[i] = new int[length];
                for(int j = 0; j < accept[i].length; j++)
                    accept[i][j] = s.readInt();

            }

            s.close();
        }
        catch(Exception e)
        {
            throw new RuntimeException("The file \"lexer.dat\" is either missing or corrupted.");
        }
    }
}
