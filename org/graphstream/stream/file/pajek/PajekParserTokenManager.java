// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PajekParserTokenManager.java

package org.graphstream.stream.file.pajek;

import java.io.IOException;
import java.io.PrintStream;
import org.graphstream.util.parser.*;

// Referenced classes of package org.graphstream.stream.file.pajek:
//            PajekParserConstants

public class PajekParserTokenManager
    implements PajekParserConstants
{

    public void setDebugStream(PrintStream ds)
    {
        debugStream = ds;
    }

    private final int jjStopStringLiteralDfa_0(int pos, long active0)
    {
        switch(pos)
        {
        case 0: // '\0'
            if((active0 & 0x3c03023660000L) != 0L)
            {
                jjmatchedKind = 53;
                return 11;
            }
            if((active0 & 0x20000000000L) != 0L)
                return 17;
            return (active0 & 0x1c3dcfdc180000L) == 0L ? -1 : 11;

        case 1: // '\001'
            if((active0 & 0x30077e0000L) != 0L)
            {
                if(jjmatchedPos != 1)
                {
                    jjmatchedKind = 53;
                    jjmatchedPos = 1;
                }
                return 11;
            }
            return (active0 & 0xfe80fe0000000L) == 0L ? -1 : 11;

        case 2: // '\002'
            if((active0 & 0x1004100000L) != 0L)
                return 11;
            if((active0 & 0x28036e0000L) != 0L)
            {
                jjmatchedKind = 53;
                jjmatchedPos = 2;
                return 11;
            } else
            {
                return -1;
            }

        case 3: // '\003'
            if((active0 & 0x36e0000L) != 0L)
            {
                jjmatchedKind = 53;
                jjmatchedPos = 3;
                return 11;
            }
            return (active0 & 0x2800000000L) == 0L ? -1 : 11;

        case 4: // '\004'
            if((active0 & 0x3260000L) != 0L)
            {
                if(jjmatchedPos != 4)
                {
                    jjmatchedKind = 53;
                    jjmatchedPos = 4;
                }
                return 11;
            }
            return (active0 & 0x480000L) == 0L ? -1 : 11;

        case 5: // '\005'
            if((active0 & 0x3000000L) != 0L)
                return 11;
            if((active0 & 0x260000L) != 0L)
            {
                if(jjmatchedPos != 5)
                {
                    jjmatchedKind = 53;
                    jjmatchedPos = 5;
                }
                return 11;
            } else
            {
                return -1;
            }

        case 6: // '\006'
            if((active0 & 0x60000L) != 0L)
                return 11;
            if((active0 & 0x200000L) != 0L)
            {
                jjmatchedKind = 53;
                jjmatchedPos = 6;
                return 11;
            } else
            {
                return -1;
            }

        case 7: // '\007'
            return (active0 & 0x200000L) == 0L ? -1 : 11;
        }
        return -1;
    }

    private final int jjStartNfa_0(int pos, long active0)
    {
        return jjMoveNfa_0(jjStopStringLiteralDfa_0(pos, active0), pos + 1);
    }

    private int jjStopAtPos(int pos, int kind)
    {
        jjmatchedKind = kind;
        jjmatchedPos = pos;
        return pos + 1;
    }

    private int jjMoveStringLiteralDfa0_0()
    {
        switch(curChar)
        {
        case 42: // '*'
            return jjMoveStringLiteralDfa1_0(65024L);

        case 65: // 'A'
        case 97: // 'a'
            jjmatchedKind = 42;
            return jjMoveStringLiteralDfa1_0(0xc080000000000L);

        case 66: // 'B'
        case 98: // 'b'
            jjmatchedKind = 52;
            return jjMoveStringLiteralDfa1_0(0xc0100000L);

        case 67: // 'C'
        case 99: // 'c'
            jjmatchedKind = 38;
            return jjMoveStringLiteralDfa1_0(0x80000L);

        case 68: // 'D'
        case 100: // 'd'
            return jjMoveStringLiteralDfa1_0(0x40000L);

        case 69: // 'E'
        case 101: // 'e'
            return jjMoveStringLiteralDfa1_0(0x420000L);

        case 70: // 'F'
        case 102: // 'f'
            return jjMoveStringLiteralDfa1_0(0x3000000000L);

        case 72: // 'H'
        case 104: // 'h'
            return jjMoveStringLiteralDfa1_0(0xc00000000000L);

        case 73: // 'I'
        case 105: // 'i'
            return jjMoveStringLiteralDfa1_0(0x20000000L);

        case 75: // 'K'
        case 107: // 'k'
            return jjMoveStringLiteralDfa1_0(0x3000000000000L);

        case 76: // 'L'
        case 108: // 'l'
            jjmatchedKind = 44;
            return jjMoveStringLiteralDfa1_0(0x200f00000000L);

        case 80: // 'P'
        case 112: // 'p'
            jjmatchedKind = 39;
            return jjMoveStringLiteralDfa1_0(0x4000000L);

        case 81: // 'Q'
        case 113: // 'q'
            return jjStartNfaWithStates_0(0, 28, 11);

        case 82: // 'R'
        case 114: // 'r'
            return jjStartNfaWithStates_0(0, 27, 11);

        case 83: // 'S'
        case 115: // 's'
            return jjStartNfaWithStates_0(0, 41, 17);

        case 84: // 'T'
        case 116: // 't'
            return jjMoveStringLiteralDfa1_0(0x200000L);

        case 87: // 'W'
        case 119: // 'w'
            return jjStartNfaWithStates_0(0, 40, 11);

        case 88: // 'X'
        case 120: // 'x'
            return jjMoveStringLiteralDfa1_0(0x1000000L);

        case 89: // 'Y'
        case 121: // 'y'
            return jjMoveStringLiteralDfa1_0(0x2000000L);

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
        case 58: // ':'
        case 59: // ';'
        case 60: // '<'
        case 61: // '='
        case 62: // '>'
        case 63: // '?'
        case 64: // '@'
        case 71: // 'G'
        case 74: // 'J'
        case 77: // 'M'
        case 78: // 'N'
        case 79: // 'O'
        case 85: // 'U'
        case 86: // 'V'
        case 90: // 'Z'
        case 91: // '['
        case 92: // '\\'
        case 93: // ']'
        case 94: // '^'
        case 95: // '_'
        case 96: // '`'
        case 103: // 'g'
        case 106: // 'j'
        case 109: // 'm'
        case 110: // 'n'
        case 111: // 'o'
        case 117: // 'u'
        case 118: // 'v'
        default:
            return jjMoveNfa_0(0, 0);
        }
    }

    private int jjMoveStringLiteralDfa1_0(long active0)
    {
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(0, active0);
            return 1;
        }
        switch(curChar)
        {
        case 51: // '3'
        case 52: // '4'
        case 53: // '5'
        case 54: // '6'
        case 55: // '7'
        case 56: // '8'
        case 57: // '9'
        case 58: // ':'
        case 59: // ';'
        case 60: // '<'
        case 61: // '='
        case 62: // '>'
        case 63: // '?'
        case 64: // '@'
        case 66: // 'B'
        case 68: // 'D'
        case 70: // 'F'
        case 71: // 'G'
        case 74: // 'J'
        case 75: // 'K'
        case 81: // 'Q'
        case 83: // 'S'
        case 84: // 'T'
        case 85: // 'U'
        case 88: // 'X'
        case 89: // 'Y'
        case 90: // 'Z'
        case 91: // '['
        case 92: // '\\'
        case 93: // ']'
        case 94: // '^'
        case 96: // '`'
        case 98: // 'b'
        case 100: // 'd'
        case 102: // 'f'
        case 103: // 'g'
        case 106: // 'j'
        case 107: // 'k'
        case 113: // 'q'
        case 115: // 's'
        case 116: // 't'
        case 117: // 'u'
        default:
            break;

        case 49: // '1'
            if((active0 & 0x400000000000L) != 0L)
                return jjStartNfaWithStates_0(1, 46, 11);
            if((active0 & 0x1000000000000L) != 0L)
                return jjStartNfaWithStates_0(1, 48, 11);
            if((active0 & 0x4000000000000L) != 0L)
                return jjStartNfaWithStates_0(1, 50, 11);
            break;

        case 50: // '2'
            if((active0 & 0x800000000000L) != 0L)
                return jjStartNfaWithStates_0(1, 47, 11);
            if((active0 & 0x2000000000000L) != 0L)
                return jjStartNfaWithStates_0(1, 49, 11);
            if((active0 & 0x8000000000000L) != 0L)
                return jjStartNfaWithStates_0(1, 51, 11);
            break;

        case 95: // '_'
            return jjMoveStringLiteralDfa2_0(active0, 0x3000000L);

        case 65: // 'A'
        case 97: // 'a'
            if((active0 & 0x200000000L) != 0L)
                return jjStartNfaWithStates_0(1, 33, 11);
            else
                return jjMoveStringLiteralDfa2_0(active0, 18432L);

        case 67: // 'C'
        case 99: // 'c'
            if((active0 & 0x20000000L) != 0L)
                return jjStartNfaWithStates_0(1, 29, 11);
            if((active0 & 0x40000000L) != 0L)
                return jjStartNfaWithStates_0(1, 30, 11);
            if((active0 & 0x100000000L) != 0L)
                return jjStartNfaWithStates_0(1, 32, 11);
            break;

        case 69: // 'E'
        case 101: // 'e'
            return jjMoveStringLiteralDfa2_0(active0, 12288L);

        case 72: // 'H'
        case 104: // 'h'
            return jjMoveStringLiteralDfa2_0(active0, 0x4000000L);

        case 73: // 'I'
        case 105: // 'i'
            return jjMoveStringLiteralDfa2_0(active0, 0x40000L);

        case 76: // 'L'
        case 108: // 'l'
            return jjMoveStringLiteralDfa2_0(active0, 0x20000L);

        case 77: // 'M'
        case 109: // 'm'
            return jjMoveStringLiteralDfa2_0(active0, 0x408000L);

        case 78: // 'N'
        case 110: // 'n'
            return jjMoveStringLiteralDfa2_0(active0, 512L);

        case 79: // 'O'
        case 111: // 'o'
            return jjMoveStringLiteralDfa2_0(active0, 0x3000100000L);

        case 80: // 'P'
        case 112: // 'p'
            if((active0 & 0x80000000000L) != 0L)
                return jjStartNfaWithStates_0(1, 43, 11);
            if((active0 & 0x200000000000L) != 0L)
            {
                jjmatchedKind = 45;
                jjmatchedPos = 1;
            }
            return jjMoveStringLiteralDfa2_0(active0, 0x800000000L);

        case 82: // 'R'
        case 114: // 'r'
            if((active0 & 0x400000000L) != 0L)
                return jjStartNfaWithStates_0(1, 34, 11);
            else
                return jjMoveStringLiteralDfa2_0(active0, 0x280000L);

        case 86: // 'V'
        case 118: // 'v'
            return jjMoveStringLiteralDfa2_0(active0, 1024L);

        case 87: // 'W'
        case 119: // 'w'
            if((active0 & 0x80000000L) != 0L)
                return jjStartNfaWithStates_0(1, 31, 11);
            break;
        }
        return jjStartNfa_0(0, active0);
    }

    private int jjMoveStringLiteralDfa2_0(long old0, long active0)
    {
        if((active0 &= old0) == 0L)
            return jjStartNfa_0(0, old0);
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(1, active0);
            return 2;
        }
        switch(curChar)
        {
        case 66: // 'B'
        case 67: // 'C'
        case 71: // 'G'
        case 74: // 'J'
        case 75: // 'K'
        case 77: // 'M'
        case 81: // 'Q'
        case 84: // 'T'
        case 85: // 'U'
        case 86: // 'V'
        case 87: // 'W'
        case 89: // 'Y'
        case 90: // 'Z'
        case 91: // '['
        case 92: // '\\'
        case 93: // ']'
        case 94: // '^'
        case 95: // '_'
        case 96: // '`'
        case 98: // 'b'
        case 99: // 'c'
        case 103: // 'g'
        case 106: // 'j'
        case 107: // 'k'
        case 109: // 'm'
        case 113: // 'q'
        case 116: // 't'
        case 117: // 'u'
        case 118: // 'v'
        case 119: // 'w'
        default:
            break;

        case 65: // 'A'
        case 97: // 'a'
            return jjMoveStringLiteralDfa3_0(active0, 0x48000L);

        case 68: // 'D'
        case 100: // 'd'
            return jjMoveStringLiteralDfa3_0(active0, 12288L);

        case 69: // 'E'
        case 101: // 'e'
            return jjMoveStringLiteralDfa3_0(active0, 1536L);

        case 70: // 'F'
        case 102: // 'f'
            return jjMoveStringLiteralDfa3_0(active0, 0x3000000L);

        case 72: // 'H'
        case 104: // 'h'
            return jjMoveStringLiteralDfa3_0(active0, 0x800000000L);

        case 73: // 'I'
        case 105: // 'i'
            if((active0 & 0x4000000L) != 0L)
                return jjStartNfaWithStates_0(2, 26, 11);
            else
                return jjMoveStringLiteralDfa3_0(active0, 0x200000L);

        case 76: // 'L'
        case 108: // 'l'
            return jjMoveStringLiteralDfa3_0(active0, 0x20000L);

        case 78: // 'N'
        case 110: // 'n'
            return jjMoveStringLiteralDfa3_0(active0, 0x2000000000L);

        case 79: // 'O'
        case 111: // 'o'
            return jjMoveStringLiteralDfa3_0(active0, 0x80000L);

        case 80: // 'P'
        case 112: // 'p'
            return jjMoveStringLiteralDfa3_0(active0, 0x400000L);

        case 82: // 'R'
        case 114: // 'r'
            return jjMoveStringLiteralDfa3_0(active0, 18432L);

        case 83: // 'S'
        case 115: // 's'
            if((active0 & 0x1000000000L) != 0L)
                return jjStartNfaWithStates_0(2, 36, 11);
            break;

        case 88: // 'X'
        case 120: // 'x'
            if((active0 & 0x100000L) != 0L)
                return jjStartNfaWithStates_0(2, 20, 11);
            break;
        }
        return jjStartNfa_0(1, active0);
    }

    private int jjMoveStringLiteralDfa3_0(long old0, long active0)
    {
        if((active0 &= old0) == 0L)
            return jjStartNfa_0(1, old0);
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(2, active0);
            return 3;
        }
        switch(curChar)
        {
        case 65: // 'A'
        case 97: // 'a'
            return jjMoveStringLiteralDfa4_0(active0, 0x3200000L);

        case 67: // 'C'
        case 99: // 'c'
            return jjMoveStringLiteralDfa4_0(active0, 18432L);

        case 71: // 'G'
        case 103: // 'g'
            return jjMoveStringLiteralDfa4_0(active0, 12288L);

        case 73: // 'I'
        case 105: // 'i'
            if((active0 & 0x800000000L) != 0L)
                return jjStartNfaWithStates_0(3, 35, 11);
            else
                return jjMoveStringLiteralDfa4_0(active0, 0x20000L);

        case 77: // 'M'
        case 109: // 'm'
            return jjMoveStringLiteralDfa4_0(active0, 0x40000L);

        case 82: // 'R'
        case 114: // 'r'
            return jjMoveStringLiteralDfa4_0(active0, 1024L);

        case 83: // 'S'
        case 115: // 's'
            return jjMoveStringLiteralDfa4_0(active0, 0x80000L);

        case 84: // 'T'
        case 116: // 't'
            if((active0 & 0x2000000000L) != 0L)
                return jjStartNfaWithStates_0(3, 37, 11);
            else
                return jjMoveStringLiteralDfa4_0(active0, 0x408200L);

        case 66: // 'B'
        case 68: // 'D'
        case 69: // 'E'
        case 70: // 'F'
        case 72: // 'H'
        case 74: // 'J'
        case 75: // 'K'
        case 76: // 'L'
        case 78: // 'N'
        case 79: // 'O'
        case 80: // 'P'
        case 81: // 'Q'
        case 85: // 'U'
        case 86: // 'V'
        case 87: // 'W'
        case 88: // 'X'
        case 89: // 'Y'
        case 90: // 'Z'
        case 91: // '['
        case 92: // '\\'
        case 93: // ']'
        case 94: // '^'
        case 95: // '_'
        case 96: // '`'
        case 98: // 'b'
        case 100: // 'd'
        case 101: // 'e'
        case 102: // 'f'
        case 104: // 'h'
        case 106: // 'j'
        case 107: // 'k'
        case 108: // 'l'
        case 110: // 'n'
        case 111: // 'o'
        case 112: // 'p'
        case 113: // 'q'
        default:
            return jjStartNfa_0(2, active0);
        }
    }

    private int jjMoveStringLiteralDfa4_0(long old0, long active0)
    {
        if((active0 &= old0) == 0L)
            return jjStartNfa_0(2, old0);
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(3, active0);
            return 4;
        }
        switch(curChar)
        {
        case 67: // 'C'
        case 99: // 'c'
            return jjMoveStringLiteralDfa5_0(active0, 0x3000000L);

        case 69: // 'E'
        case 101: // 'e'
            return jjMoveStringLiteralDfa5_0(active0, 12288L);

        case 78: // 'N'
        case 110: // 'n'
            return jjMoveStringLiteralDfa5_0(active0, 0x200000L);

        case 79: // 'O'
        case 111: // 'o'
            return jjMoveStringLiteralDfa5_0(active0, 0x40000L);

        case 80: // 'P'
        case 112: // 'p'
            return jjMoveStringLiteralDfa5_0(active0, 0x20000L);

        case 82: // 'R'
        case 114: // 'r'
            return jjMoveStringLiteralDfa5_0(active0, 32768L);

        case 83: // 'S'
        case 115: // 's'
            if((active0 & 2048L) != 0L)
            {
                jjmatchedKind = 11;
                jjmatchedPos = 4;
            } else
            if((active0 & 0x80000L) != 0L)
                return jjStartNfaWithStates_0(4, 19, 11);
            return jjMoveStringLiteralDfa5_0(active0, 16384L);

        case 84: // 'T'
        case 116: // 't'
            return jjMoveStringLiteralDfa5_0(active0, 1024L);

        case 87: // 'W'
        case 119: // 'w'
            return jjMoveStringLiteralDfa5_0(active0, 512L);

        case 89: // 'Y'
        case 121: // 'y'
            if((active0 & 0x400000L) != 0L)
                return jjStartNfaWithStates_0(4, 22, 11);
            // fall through

        case 68: // 'D'
        case 70: // 'F'
        case 71: // 'G'
        case 72: // 'H'
        case 73: // 'I'
        case 74: // 'J'
        case 75: // 'K'
        case 76: // 'L'
        case 77: // 'M'
        case 81: // 'Q'
        case 85: // 'U'
        case 86: // 'V'
        case 88: // 'X'
        case 90: // 'Z'
        case 91: // '['
        case 92: // '\\'
        case 93: // ']'
        case 94: // '^'
        case 95: // '_'
        case 96: // '`'
        case 97: // 'a'
        case 98: // 'b'
        case 100: // 'd'
        case 102: // 'f'
        case 103: // 'g'
        case 104: // 'h'
        case 105: // 'i'
        case 106: // 'j'
        case 107: // 'k'
        case 108: // 'l'
        case 109: // 'm'
        case 113: // 'q'
        case 117: // 'u'
        case 118: // 'v'
        case 120: // 'x'
        default:
            return jjStartNfa_0(3, active0);
        }
    }

    private int jjMoveStringLiteralDfa5_0(long old0, long active0)
    {
        if((active0 &= old0) == 0L)
            return jjStartNfa_0(3, old0);
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(4, active0);
            return 5;
        }
        switch(curChar)
        {
        case 71: // 'G'
        case 103: // 'g'
            return jjMoveStringLiteralDfa6_0(active0, 0x200000L);

        case 73: // 'I'
        case 105: // 'i'
            return jjMoveStringLiteralDfa6_0(active0, 33792L);

        case 76: // 'L'
        case 108: // 'l'
            return jjMoveStringLiteralDfa6_0(active0, 16384L);

        case 78: // 'N'
        case 110: // 'n'
            return jjMoveStringLiteralDfa6_0(active0, 0x40000L);

        case 79: // 'O'
        case 111: // 'o'
            return jjMoveStringLiteralDfa6_0(active0, 512L);

        case 83: // 'S'
        case 115: // 's'
            if((active0 & 4096L) != 0L)
            {
                jjmatchedKind = 12;
                jjmatchedPos = 5;
            }
            return jjMoveStringLiteralDfa6_0(active0, 0x22000L);

        case 84: // 'T'
        case 116: // 't'
            if((active0 & 0x1000000L) != 0L)
                return jjStartNfaWithStates_0(5, 24, 11);
            if((active0 & 0x2000000L) != 0L)
                return jjStartNfaWithStates_0(5, 25, 11);
            // fall through

        case 72: // 'H'
        case 74: // 'J'
        case 75: // 'K'
        case 77: // 'M'
        case 80: // 'P'
        case 81: // 'Q'
        case 82: // 'R'
        case 85: // 'U'
        case 86: // 'V'
        case 87: // 'W'
        case 88: // 'X'
        case 89: // 'Y'
        case 90: // 'Z'
        case 91: // '['
        case 92: // '\\'
        case 93: // ']'
        case 94: // '^'
        case 95: // '_'
        case 96: // '`'
        case 97: // 'a'
        case 98: // 'b'
        case 99: // 'c'
        case 100: // 'd'
        case 101: // 'e'
        case 102: // 'f'
        case 104: // 'h'
        case 106: // 'j'
        case 107: // 'k'
        case 109: // 'm'
        case 112: // 'p'
        case 113: // 'q'
        case 114: // 'r'
        default:
            return jjStartNfa_0(4, active0);
        }
    }

    private int jjMoveStringLiteralDfa6_0(long old0, long active0)
    {
        if((active0 &= old0) == 0L)
            return jjStartNfa_0(4, old0);
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(5, active0);
            return 6;
        }
        switch(curChar)
        {
        case 70: // 'F'
        case 71: // 'G'
        case 72: // 'H'
        case 74: // 'J'
        case 75: // 'K'
        case 77: // 'M'
        case 78: // 'N'
        case 79: // 'O'
        case 80: // 'P'
        case 81: // 'Q'
        case 83: // 'S'
        case 84: // 'T'
        case 85: // 'U'
        case 86: // 'V'
        case 87: // 'W'
        case 89: // 'Y'
        case 90: // 'Z'
        case 91: // '['
        case 92: // '\\'
        case 93: // ']'
        case 94: // '^'
        case 95: // '_'
        case 96: // '`'
        case 97: // 'a'
        case 98: // 'b'
        case 102: // 'f'
        case 103: // 'g'
        case 104: // 'h'
        case 106: // 'j'
        case 107: // 'k'
        case 109: // 'm'
        case 110: // 'n'
        case 111: // 'o'
        case 112: // 'p'
        case 113: // 'q'
        case 115: // 's'
        case 116: // 't'
        case 117: // 'u'
        case 118: // 'v'
        case 119: // 'w'
        default:
            break;

        case 67: // 'C'
        case 99: // 'c'
            return jjMoveStringLiteralDfa7_0(active0, 1024L);

        case 68: // 'D'
        case 100: // 'd'
            if((active0 & 0x40000L) != 0L)
                return jjStartNfaWithStates_0(6, 18, 11);
            break;

        case 69: // 'E'
        case 101: // 'e'
            if((active0 & 0x20000L) != 0L)
                return jjStartNfaWithStates_0(6, 17, 11);
            break;

        case 73: // 'I'
        case 105: // 'i'
            return jjMoveStringLiteralDfa7_0(active0, 16384L);

        case 76: // 'L'
        case 108: // 'l'
            return jjMoveStringLiteralDfa7_0(active0, 0x202000L);

        case 82: // 'R'
        case 114: // 'r'
            return jjMoveStringLiteralDfa7_0(active0, 512L);

        case 88: // 'X'
        case 120: // 'x'
            if((active0 & 32768L) != 0L)
                return jjStopAtPos(6, 15);
            break;
        }
        return jjStartNfa_0(5, active0);
    }

    private int jjMoveStringLiteralDfa7_0(long old0, long active0)
    {
        if((active0 &= old0) == 0L)
            return jjStartNfa_0(5, old0);
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(6, active0);
            return 7;
        }
        switch(curChar)
        {
        case 69: // 'E'
        case 101: // 'e'
            if((active0 & 0x200000L) != 0L)
                return jjStartNfaWithStates_0(7, 21, 11);
            else
                return jjMoveStringLiteralDfa8_0(active0, 1024L);

        case 73: // 'I'
        case 105: // 'i'
            return jjMoveStringLiteralDfa8_0(active0, 8192L);

        case 75: // 'K'
        case 107: // 'k'
            if((active0 & 512L) != 0L)
                return jjStopAtPos(7, 9);
            break;

        case 83: // 'S'
        case 115: // 's'
            return jjMoveStringLiteralDfa8_0(active0, 16384L);
        }
        return jjStartNfa_0(6, active0);
    }

    private int jjMoveStringLiteralDfa8_0(long old0, long active0)
    {
        if((active0 &= old0) == 0L)
            return jjStartNfa_0(6, old0);
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(7, active0);
            return 8;
        }
        switch(curChar)
        {
        case 83: // 'S'
        case 115: // 's'
            if((active0 & 1024L) != 0L)
                return jjStopAtPos(8, 10);
            else
                return jjMoveStringLiteralDfa9_0(active0, 8192L);

        case 84: // 'T'
        case 116: // 't'
            if((active0 & 16384L) != 0L)
                return jjStopAtPos(8, 14);
            break;
        }
        return jjStartNfa_0(7, active0);
    }

    private int jjMoveStringLiteralDfa9_0(long old0, long active0)
    {
        if((active0 &= old0) == 0L)
            return jjStartNfa_0(7, old0);
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            jjStopStringLiteralDfa_0(8, active0);
            return 9;
        }
        switch(curChar)
        {
        case 84: // 'T'
        case 116: // 't'
            if((active0 & 8192L) != 0L)
                return jjStopAtPos(9, 13);
            break;
        }
        return jjStartNfa_0(8, active0);
    }

    private int jjStartNfaWithStates_0(int pos, int kind, int state)
    {
        jjmatchedKind = kind;
        jjmatchedPos = pos;
        try
        {
            curChar = input_stream.readChar();
        }
        catch(IOException e)
        {
            return pos + 1;
        }
        return jjMoveNfa_0(state, pos + 1);
    }

    private int jjMoveNfa_0(int startState, int curPos)
    {
        int startsAt = 0;
        jjnewStateCnt = 26;
        int i = 1;
        jjstateSet[0] = startState;
        int kind = 0x7fffffff;
        do
        {
            if(++jjround == 0x7fffffff)
                ReInitRounds();
            if(curChar < '@')
            {
                long l = 1L << curChar;
                do
                    switch(jjstateSet[--i])
                    {
                    case 0: // '\0'
                        if((0x3ff400000000000L & l) != 0L)
                        {
                            if(kind > 53)
                                kind = 53;
                            jjCheckNAdd(11);
                        } else
                        if((0x280000000000L & l) != 0L)
                            jjCheckNAddTwoStates(21, 22);
                        else
                        if((9216L & l) != 0L)
                        {
                            if(kind > 3)
                                kind = 3;
                        } else
                        if(curChar == '%')
                            jjCheckNAddTwoStates(8, 9);
                        else
                        if(curChar == '\'')
                            jjCheckNAddTwoStates(5, 6);
                        else
                        if(curChar == '"')
                            jjCheckNAddTwoStates(2, 3);
                        if((0x3ff000000000000L & l) != 0L)
                        {
                            if(kind > 6)
                                kind = 6;
                            jjCheckNAddStates(0, 2);
                        }
                        break;

                    case 11: // '\013'
                    case 17: // '\021'
                        if((0x7ff600800000000L & l) != 0L)
                        {
                            if(kind > 53)
                                kind = 53;
                            jjCheckNAdd(11);
                        }
                        break;

                    case 1: // '\001'
                        if(curChar == '"')
                            jjCheckNAddTwoStates(2, 3);
                        break;

                    case 2: // '\002'
                        if((0xfffffffbffffffffL & l) != 0L)
                            jjCheckNAddTwoStates(2, 3);
                        break;

                    case 3: // '\003'
                        if(curChar == '"' && kind > 8)
                            kind = 8;
                        break;

                    case 4: // '\004'
                        if(curChar == '\'')
                            jjCheckNAddTwoStates(5, 6);
                        break;

                    case 5: // '\005'
                        if((0xffffff7fffffffffL & l) != 0L)
                            jjCheckNAddTwoStates(5, 6);
                        break;

                    case 6: // '\006'
                        if(curChar == '\'' && kind > 8)
                            kind = 8;
                        break;

                    case 7: // '\007'
                        if(curChar == '%')
                            jjCheckNAddTwoStates(8, 9);
                        break;

                    case 8: // '\b'
                        if((-9217L & l) != 0L)
                            jjCheckNAddTwoStates(8, 9);
                        break;

                    case 9: // '\t'
                        if((9216L & l) != 0L)
                        {
                            if(kind > 16)
                                kind = 16;
                            jjCheckNAdd(9);
                        }
                        break;

                    case 10: // '\n'
                        if((0x3ff400000000000L & l) != 0L)
                        {
                            if(kind > 53)
                                kind = 53;
                            jjCheckNAdd(11);
                        }
                        break;

                    case 20: // '\024'
                        if((0x280000000000L & l) != 0L)
                            jjCheckNAddTwoStates(21, 22);
                        break;

                    case 21: // '\025'
                        if((0x3ff000000000000L & l) != 0L)
                        {
                            if(kind > 6)
                                kind = 6;
                            jjCheckNAdd(21);
                        }
                        break;

                    case 22: // '\026'
                        if((0x3ff000000000000L & l) != 0L)
                        {
                            if(kind > 7)
                                kind = 7;
                            jjCheckNAddTwoStates(22, 23);
                        }
                        break;

                    case 23: // '\027'
                        if(curChar == '.')
                            jjCheckNAdd(24);
                        break;

                    case 24: // '\030'
                        if((0x3ff000000000000L & l) != 0L)
                        {
                            if(kind > 7)
                                kind = 7;
                            jjCheckNAdd(24);
                        }
                        break;

                    case 25: // '\031'
                        if((0x3ff000000000000L & l) != 0L)
                        {
                            if(kind > 6)
                                kind = 6;
                            jjCheckNAddStates(0, 2);
                        }
                        break;
                    }
                while(i != startsAt);
            } else
            if(curChar < '\200')
            {
                long l = 1L << (curChar & 0x3f);
                do
                    switch(jjstateSet[--i])
                    {
                    case 0: // '\0'
                        if((0x7fffffe07fffffeL & l) != 0L)
                        {
                            if(kind > 53)
                                kind = 53;
                            jjCheckNAdd(11);
                        }
                        if((0x8000000080000L & l) != 0L)
                            jjAddStates(3, 4);
                        break;

                    case 17: // '\021'
                        if((0x7fffffe87ffffffL & l) != 0L)
                        {
                            if(kind > 53)
                                kind = 53;
                            jjCheckNAdd(11);
                        }
                        if((0x20000000200L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 18;
                        else
                        if(curChar == '_')
                            jjstateSet[jjnewStateCnt++] = 16;
                        break;

                    case 2: // '\002'
                        jjAddStates(5, 6);
                        break;

                    case 5: // '\005'
                        jjAddStates(7, 8);
                        break;

                    case 8: // '\b'
                        jjAddStates(9, 10);
                        break;

                    case 10: // '\n'
                        if((0x7fffffe07fffffeL & l) != 0L)
                        {
                            if(kind > 53)
                                kind = 53;
                            jjCheckNAdd(11);
                        }
                        break;

                    case 11: // '\013'
                        if((0x7fffffe87ffffffL & l) != 0L)
                        {
                            if(kind > 53)
                                kind = 53;
                            jjCheckNAdd(11);
                        }
                        break;

                    case 12: // '\f'
                        if((0x8000000080000L & l) != 0L)
                            jjAddStates(3, 4);
                        break;

                    case 13: // '\r'
                        if((0x2000000020L & l) != 0L && kind > 23)
                            kind = 23;
                        break;

                    case 14: // '\016'
                    case 18: // '\022'
                        if((0x400000004000000L & l) != 0L)
                            jjCheckNAdd(13);
                        break;

                    case 15: // '\017'
                        if((0x20000000200L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 14;
                        break;

                    case 16: // '\020'
                        if((0x8000000080000L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 15;
                        break;

                    case 19: // '\023'
                        if((0x20000000200L & l) != 0L)
                            jjstateSet[jjnewStateCnt++] = 18;
                        break;
                    }
                while(i != startsAt);
            } else
            {
                int i2 = (curChar & 0xff) >> 6;
                long l2 = 1L << (curChar & 0x3f);
                do
                    switch(jjstateSet[--i])
                    {
                    case 2: // '\002'
                        if((jjbitVec0[i2] & l2) != 0L)
                            jjAddStates(5, 6);
                        break;

                    case 5: // '\005'
                        if((jjbitVec0[i2] & l2) != 0L)
                            jjAddStates(7, 8);
                        break;

                    case 8: // '\b'
                        if((jjbitVec0[i2] & l2) != 0L)
                            jjAddStates(9, 10);
                        break;
                    }
                while(i != startsAt);
            }
            if(kind != 0x7fffffff)
            {
                jjmatchedKind = kind;
                jjmatchedPos = curPos;
                kind = 0x7fffffff;
            }
            curPos++;
            if((i = jjnewStateCnt) == (startsAt = 26 - (jjnewStateCnt = startsAt)))
                return curPos;
            try
            {
                curChar = input_stream.readChar();
            }
            catch(IOException e)
            {
                return curPos;
            }
        } while(true);
    }

    public PajekParserTokenManager(SimpleCharStream stream)
    {
        debugStream = System.out;
        jjrounds = new int[26];
        jjstateSet = new int[52];
        curLexState = 0;
        defaultLexState = 0;
        input_stream = stream;
    }

    public PajekParserTokenManager(SimpleCharStream stream, int lexState)
    {
        this(stream);
        SwitchTo(lexState);
    }

    public void ReInit(SimpleCharStream stream)
    {
        jjmatchedPos = jjnewStateCnt = 0;
        curLexState = defaultLexState;
        input_stream = stream;
        ReInitRounds();
    }

    private void ReInitRounds()
    {
        jjround = 0x80000001;
        for(int i = 26; i-- > 0;)
            jjrounds[i] = 0x80000000;

    }

    public void ReInit(SimpleCharStream stream, int lexState)
    {
        ReInit(stream);
        SwitchTo(lexState);
    }

    public void SwitchTo(int lexState)
    {
        if(lexState >= 1 || lexState < 0)
        {
            throw new TokenMgrError((new StringBuilder()).append("Error: Ignoring invalid lexical state : ").append(lexState).append(". State unchanged.").toString(), 2);
        } else
        {
            curLexState = lexState;
            return;
        }
    }

    protected Token jjFillToken()
    {
        String im = jjstrLiteralImages[jjmatchedKind];
        String curTokenImage = im != null ? im : input_stream.GetImage();
        int beginLine = input_stream.getBeginLine();
        int beginColumn = input_stream.getBeginColumn();
        int endLine = input_stream.getEndLine();
        int endColumn = input_stream.getEndColumn();
        Token t = Token.newToken(jjmatchedKind, curTokenImage);
        t.beginLine = beginLine;
        t.endLine = endLine;
        t.beginColumn = beginColumn;
        t.endColumn = endColumn;
        return t;
    }

    public Token getNextToken()
    {
        int curPos = 0;
        do
        {
            do
            {
                try
                {
                    curChar = input_stream.BeginToken();
                }
                catch(IOException e)
                {
                    jjmatchedKind = 0;
                    Token matchedToken = jjFillToken();
                    return matchedToken;
                }
                try
                {
                    input_stream.backup(0);
                    for(; curChar <= ' ' && (0x100000200L & 1L << curChar) != 0L; curChar = input_stream.BeginToken());
                    break;
                }
                catch(IOException e1) { }
            } while(true);
            jjmatchedKind = 0x7fffffff;
            jjmatchedPos = 0;
            curPos = jjMoveStringLiteralDfa0_0();
            if(jjmatchedKind != 0x7fffffff)
            {
                if(jjmatchedPos + 1 < curPos)
                    input_stream.backup(curPos - jjmatchedPos - 1);
                if((jjtoToken[jjmatchedKind >> 6] & 1L << (jjmatchedKind & 0x3f)) != 0L)
                {
                    Token matchedToken = jjFillToken();
                    return matchedToken;
                }
            } else
            {
                int error_line = input_stream.getEndLine();
                int error_column = input_stream.getEndColumn();
                String error_after = null;
                boolean EOFSeen = false;
                try
                {
                    input_stream.readChar();
                    input_stream.backup(1);
                }
                catch(IOException e1)
                {
                    EOFSeen = true;
                    error_after = curPos > 1 ? input_stream.GetImage() : "";
                    if(curChar == '\n' || curChar == '\r')
                    {
                        error_line++;
                        error_column = 0;
                    } else
                    {
                        error_column++;
                    }
                }
                if(!EOFSeen)
                {
                    input_stream.backup(1);
                    error_after = curPos > 1 ? input_stream.GetImage() : "";
                }
                throw new TokenMgrError(EOFSeen, curLexState, error_line, error_column, error_after, curChar, 0);
            }
        } while(true);
    }

    private void jjCheckNAdd(int state)
    {
        if(jjrounds[state] != jjround)
        {
            jjstateSet[jjnewStateCnt++] = state;
            jjrounds[state] = jjround;
        }
    }

    private void jjAddStates(int start, int end)
    {
        do
            jjstateSet[jjnewStateCnt++] = jjnextStates[start];
        while(start++ != end);
    }

    private void jjCheckNAddTwoStates(int state1, int state2)
    {
        jjCheckNAdd(state1);
        jjCheckNAdd(state2);
    }

    private void jjCheckNAddStates(int start, int end)
    {
        do
            jjCheckNAdd(jjnextStates[start]);
        while(start++ != end);
    }

    public PrintStream debugStream;
    static final long jjbitVec0[] = {
        0L, 0L, -1L, -1L
    };
    static final int jjnextStates[] = {
        21, 22, 23, 17, 19, 2, 3, 5, 6, 8, 
        9
    };
    public static final String jjstrLiteralImages[] = {
        "", null, null, null, null, null, null, null, null, null, 
        null, null, null, null, null, null, null, null, null, null, 
        null, null, null, null, null, null, null, null, null, null, 
        null, null, null, null, null, null, null, null, null, null, 
        null, null, null, null, null, null, null, null, null, null, 
        null, null, null, null
    };
    public static final String lexStateNames[] = {
        "DEFAULT"
    };
    static final long jjtoToken[] = {
        0x3fffffffffffc9L
    };
    static final long jjtoSkip[] = {
        6L
    };
    protected SimpleCharStream input_stream;
    private final int jjrounds[];
    private final int jjstateSet[];
    protected char curChar;
    int curLexState;
    int defaultLexState;
    int jjnewStateCnt;
    int jjround;
    int jjmatchedPos;
    int jjmatchedKind;

}
