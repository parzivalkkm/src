// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Parser.java

package soot.jimple.parser.parser;

import java.io.*;
import java.util.*;
import soot.jimple.parser.analysis.Analysis;
import soot.jimple.parser.analysis.AnalysisAdapter;
import soot.jimple.parser.lexer.Lexer;
import soot.jimple.parser.lexer.LexerException;
import soot.jimple.parser.node.*;

// Referenced classes of package soot.jimple.parser.parser:
//            TokenIndex, State, ParserException

public class Parser
{

    public Parser(Lexer lexer)
    {
        this.lexer = lexer;
    }

    protected void filter()
        throws ParserException, LexerException, IOException
    {
    }

    private void push(int numstate, ArrayList listNode, boolean hidden)
        throws ParserException, LexerException, IOException
    {
        nodeList = listNode;
        if(!hidden)
            filter();
        if(!stack.hasNext())
        {
            stack.add(new State(numstate, nodeList));
            return;
        } else
        {
            State s = (State)stack.next();
            s.state = numstate;
            s.nodes = nodeList;
            return;
        }
    }

    private int goTo(int index)
    {
        int value;
label0:
        {
            int state = state();
            int low = 1;
            int high = gotoTable[index].length - 1;
            value = gotoTable[index][0][1];
            int middle;
            do
            {
                if(low > high)
                    break label0;
                middle = low + high >>> 1;
                if(state < gotoTable[index][middle][0])
                {
                    high = middle - 1;
                    continue;
                }
                if(state <= gotoTable[index][middle][0])
                    break;
                low = middle + 1;
            } while(true);
            value = gotoTable[index][middle][1];
        }
        return value;
    }

    private int state()
    {
        State s = (State)stack.previous();
        stack.next();
        return s.state;
    }

    private ArrayList pop()
    {
        return ((State)stack.previous()).nodes;
    }

    private int index(Switchable token)
    {
        converter.index = -1;
        token.apply(converter);
        return converter.index;
    }

    public Start parse()
        throws ParserException, LexerException, IOException
    {
        push(0, null, true);
        List ign = null;
        do
        {
label0:
            {
                for(; index(lexer.peek()) == -1; ign.add(lexer.next()))
                    if(ign == null)
                        ign = new LinkedList();

                if(ign != null)
                {
                    ignoredTokens.setIn(lexer.peek(), ign);
                    ign = null;
                }
                last_pos = lexer.peek().getPos();
                last_line = lexer.peek().getLine();
                last_token = lexer.peek();
                int index = index(lexer.peek());
                action[0] = actionTable[state()][0][1];
                action[1] = actionTable[state()][0][2];
                int low = 1;
                int high = actionTable[state()].length - 1;
                int middle;
                do
                {
                    if(low > high)
                        break label0;
                    middle = (low + high) / 2;
                    if(index < actionTable[state()][middle][0])
                    {
                        high = middle - 1;
                        continue;
                    }
                    if(index <= actionTable[state()][middle][0])
                        break;
                    low = middle + 1;
                } while(true);
                action[0] = actionTable[state()][middle][1];
                action[1] = actionTable[state()][middle][2];
            }
            switch(action[0])
            {
            default:
                break;

            case 0: // '\0'
                ArrayList list = new ArrayList();
                list.add(lexer.next());
                push(action[1], list, false);
                continue;

            case 1: // '\001'
                switch(action[1])
                {
                case 0: // '\0'
                {
                    ArrayList list = new0();
                    push(goTo(0), list, false);
                    break;
                }

                case 1: // '\001'
                {
                    ArrayList list = new1();
                    push(goTo(0), list, false);
                    break;
                }

                case 2: // '\002'
                {
                    ArrayList list = new2();
                    push(goTo(0), list, false);
                    break;
                }

                case 3: // '\003'
                {
                    ArrayList list = new3();
                    push(goTo(0), list, false);
                    break;
                }

                case 4: // '\004'
                {
                    ArrayList list = new4();
                    push(goTo(0), list, false);
                    break;
                }

                case 5: // '\005'
                {
                    ArrayList list = new5();
                    push(goTo(0), list, false);
                    break;
                }

                case 6: // '\006'
                {
                    ArrayList list = new6();
                    push(goTo(0), list, false);
                    break;
                }

                case 7: // '\007'
                {
                    ArrayList list = new7();
                    push(goTo(0), list, false);
                    break;
                }

                case 8: // '\b'
                {
                    ArrayList list = new8();
                    push(goTo(1), list, false);
                    break;
                }

                case 9: // '\t'
                {
                    ArrayList list = new9();
                    push(goTo(1), list, false);
                    break;
                }

                case 10: // '\n'
                {
                    ArrayList list = new10();
                    push(goTo(1), list, false);
                    break;
                }

                case 11: // '\013'
                {
                    ArrayList list = new11();
                    push(goTo(1), list, false);
                    break;
                }

                case 12: // '\f'
                {
                    ArrayList list = new12();
                    push(goTo(1), list, false);
                    break;
                }

                case 13: // '\r'
                {
                    ArrayList list = new13();
                    push(goTo(1), list, false);
                    break;
                }

                case 14: // '\016'
                {
                    ArrayList list = new14();
                    push(goTo(1), list, false);
                    break;
                }

                case 15: // '\017'
                {
                    ArrayList list = new15();
                    push(goTo(1), list, false);
                    break;
                }

                case 16: // '\020'
                {
                    ArrayList list = new16();
                    push(goTo(1), list, false);
                    break;
                }

                case 17: // '\021'
                {
                    ArrayList list = new17();
                    push(goTo(1), list, false);
                    break;
                }

                case 18: // '\022'
                {
                    ArrayList list = new18();
                    push(goTo(1), list, false);
                    break;
                }

                case 19: // '\023'
                {
                    ArrayList list = new19();
                    push(goTo(1), list, false);
                    break;
                }

                case 20: // '\024'
                {
                    ArrayList list = new20();
                    push(goTo(1), list, false);
                    break;
                }

                case 21: // '\025'
                {
                    ArrayList list = new21();
                    push(goTo(2), list, false);
                    break;
                }

                case 22: // '\026'
                {
                    ArrayList list = new22();
                    push(goTo(2), list, false);
                    break;
                }

                case 23: // '\027'
                {
                    ArrayList list = new23();
                    push(goTo(3), list, false);
                    break;
                }

                case 24: // '\030'
                {
                    ArrayList list = new24();
                    push(goTo(4), list, false);
                    break;
                }

                case 25: // '\031'
                {
                    ArrayList list = new25();
                    push(goTo(5), list, false);
                    break;
                }

                case 26: // '\032'
                {
                    ArrayList list = new26();
                    push(goTo(5), list, false);
                    break;
                }

                case 27: // '\033'
                {
                    ArrayList list = new27();
                    push(goTo(6), list, false);
                    break;
                }

                case 28: // '\034'
                {
                    ArrayList list = new28();
                    push(goTo(6), list, false);
                    break;
                }

                case 29: // '\035'
                {
                    ArrayList list = new29();
                    push(goTo(7), list, false);
                    break;
                }

                case 30: // '\036'
                {
                    ArrayList list = new30();
                    push(goTo(7), list, false);
                    break;
                }

                case 31: // '\037'
                {
                    ArrayList list = new31();
                    push(goTo(8), list, false);
                    break;
                }

                case 32: // ' '
                {
                    ArrayList list = new32();
                    push(goTo(8), list, false);
                    break;
                }

                case 33: // '!'
                {
                    ArrayList list = new33();
                    push(goTo(8), list, false);
                    break;
                }

                case 34: // '"'
                {
                    ArrayList list = new34();
                    push(goTo(8), list, false);
                    break;
                }

                case 35: // '#'
                {
                    ArrayList list = new35();
                    push(goTo(8), list, false);
                    break;
                }

                case 36: // '$'
                {
                    ArrayList list = new36();
                    push(goTo(8), list, false);
                    break;
                }

                case 37: // '%'
                {
                    ArrayList list = new37();
                    push(goTo(8), list, false);
                    break;
                }

                case 38: // '&'
                {
                    ArrayList list = new38();
                    push(goTo(8), list, false);
                    break;
                }

                case 39: // '\''
                {
                    ArrayList list = new39();
                    push(goTo(8), list, false);
                    break;
                }

                case 40: // '('
                {
                    ArrayList list = new40();
                    push(goTo(8), list, false);
                    break;
                }

                case 41: // ')'
                {
                    ArrayList list = new41();
                    push(goTo(9), list, false);
                    break;
                }

                case 42: // '*'
                {
                    ArrayList list = new42();
                    push(goTo(9), list, false);
                    break;
                }

                case 43: // '+'
                {
                    ArrayList list = new43();
                    push(goTo(10), list, false);
                    break;
                }

                case 44: // ','
                {
                    ArrayList list = new44();
                    push(goTo(10), list, false);
                    break;
                }

                case 45: // '-'
                {
                    ArrayList list = new45();
                    push(goTo(11), list, false);
                    break;
                }

                case 46: // '.'
                {
                    ArrayList list = new46();
                    push(goTo(12), list, false);
                    break;
                }

                case 47: // '/'
                {
                    ArrayList list = new47();
                    push(goTo(13), list, false);
                    break;
                }

                case 48: // '0'
                {
                    ArrayList list = new48();
                    push(goTo(13), list, false);
                    break;
                }

                case 49: // '1'
                {
                    ArrayList list = new49();
                    push(goTo(13), list, false);
                    break;
                }

                case 50: // '2'
                {
                    ArrayList list = new50();
                    push(goTo(13), list, false);
                    break;
                }

                case 51: // '3'
                {
                    ArrayList list = new51();
                    push(goTo(13), list, false);
                    break;
                }

                case 52: // '4'
                {
                    ArrayList list = new52();
                    push(goTo(13), list, false);
                    break;
                }

                case 53: // '5'
                {
                    ArrayList list = new53();
                    push(goTo(13), list, false);
                    break;
                }

                case 54: // '6'
                {
                    ArrayList list = new54();
                    push(goTo(13), list, false);
                    break;
                }

                case 55: // '7'
                {
                    ArrayList list = new55();
                    push(goTo(13), list, false);
                    break;
                }

                case 56: // '8'
                {
                    ArrayList list = new56();
                    push(goTo(14), list, false);
                    break;
                }

                case 57: // '9'
                {
                    ArrayList list = new57();
                    push(goTo(14), list, false);
                    break;
                }

                case 58: // ':'
                {
                    ArrayList list = new58();
                    push(goTo(14), list, false);
                    break;
                }

                case 59: // ';'
                {
                    ArrayList list = new59();
                    push(goTo(14), list, false);
                    break;
                }

                case 60: // '<'
                {
                    ArrayList list = new60();
                    push(goTo(14), list, false);
                    break;
                }

                case 61: // '='
                {
                    ArrayList list = new61();
                    push(goTo(14), list, false);
                    break;
                }

                case 62: // '>'
                {
                    ArrayList list = new62();
                    push(goTo(14), list, false);
                    break;
                }

                case 63: // '?'
                {
                    ArrayList list = new63();
                    push(goTo(14), list, false);
                    break;
                }

                case 64: // '@'
                {
                    ArrayList list = new64();
                    push(goTo(14), list, false);
                    break;
                }

                case 65: // 'A'
                {
                    ArrayList list = new65();
                    push(goTo(14), list, false);
                    break;
                }

                case 66: // 'B'
                {
                    ArrayList list = new66();
                    push(goTo(15), list, false);
                    break;
                }

                case 67: // 'C'
                {
                    ArrayList list = new67();
                    push(goTo(15), list, false);
                    break;
                }

                case 68: // 'D'
                {
                    ArrayList list = new68();
                    push(goTo(15), list, false);
                    break;
                }

                case 69: // 'E'
                {
                    ArrayList list = new69();
                    push(goTo(15), list, false);
                    break;
                }

                case 70: // 'F'
                {
                    ArrayList list = new70();
                    push(goTo(15), list, false);
                    break;
                }

                case 71: // 'G'
                {
                    ArrayList list = new71();
                    push(goTo(15), list, false);
                    break;
                }

                case 72: // 'H'
                {
                    ArrayList list = new72();
                    push(goTo(15), list, false);
                    break;
                }

                case 73: // 'I'
                {
                    ArrayList list = new73();
                    push(goTo(15), list, false);
                    break;
                }

                case 74: // 'J'
                {
                    ArrayList list = new74();
                    push(goTo(16), list, false);
                    break;
                }

                case 75: // 'K'
                {
                    ArrayList list = new75();
                    push(goTo(17), list, false);
                    break;
                }

                case 76: // 'L'
                {
                    ArrayList list = new76();
                    push(goTo(17), list, false);
                    break;
                }

                case 77: // 'M'
                {
                    ArrayList list = new77();
                    push(goTo(17), list, false);
                    break;
                }

                case 78: // 'N'
                {
                    ArrayList list = new78();
                    push(goTo(17), list, false);
                    break;
                }

                case 79: // 'O'
                {
                    ArrayList list = new79();
                    push(goTo(17), list, false);
                    break;
                }

                case 80: // 'P'
                {
                    ArrayList list = new80();
                    push(goTo(17), list, false);
                    break;
                }

                case 81: // 'Q'
                {
                    ArrayList list = new81();
                    push(goTo(17), list, false);
                    break;
                }

                case 82: // 'R'
                {
                    ArrayList list = new82();
                    push(goTo(17), list, false);
                    break;
                }

                case 83: // 'S'
                {
                    ArrayList list = new83();
                    push(goTo(17), list, false);
                    break;
                }

                case 84: // 'T'
                {
                    ArrayList list = new84();
                    push(goTo(18), list, false);
                    break;
                }

                case 85: // 'U'
                {
                    ArrayList list = new85();
                    push(goTo(19), list, false);
                    break;
                }

                case 86: // 'V'
                {
                    ArrayList list = new86();
                    push(goTo(19), list, false);
                    break;
                }

                case 87: // 'W'
                {
                    ArrayList list = new87();
                    push(goTo(20), list, false);
                    break;
                }

                case 88: // 'X'
                {
                    ArrayList list = new88();
                    push(goTo(21), list, false);
                    break;
                }

                case 89: // 'Y'
                {
                    ArrayList list = new89();
                    push(goTo(21), list, false);
                    break;
                }

                case 90: // 'Z'
                {
                    ArrayList list = new90();
                    push(goTo(22), list, false);
                    break;
                }

                case 91: // '['
                {
                    ArrayList list = new91();
                    push(goTo(22), list, false);
                    break;
                }

                case 92: // '\\'
                {
                    ArrayList list = new92();
                    push(goTo(22), list, false);
                    break;
                }

                case 93: // ']'
                {
                    ArrayList list = new93();
                    push(goTo(22), list, false);
                    break;
                }

                case 94: // '^'
                {
                    ArrayList list = new94();
                    push(goTo(22), list, false);
                    break;
                }

                case 95: // '_'
                {
                    ArrayList list = new95();
                    push(goTo(22), list, false);
                    break;
                }

                case 96: // '`'
                {
                    ArrayList list = new96();
                    push(goTo(22), list, false);
                    break;
                }

                case 97: // 'a'
                {
                    ArrayList list = new97();
                    push(goTo(22), list, false);
                    break;
                }

                case 98: // 'b'
                {
                    ArrayList list = new98();
                    push(goTo(22), list, false);
                    break;
                }

                case 99: // 'c'
                {
                    ArrayList list = new99();
                    push(goTo(22), list, false);
                    break;
                }

                case 100: // 'd'
                {
                    ArrayList list = new100();
                    push(goTo(22), list, false);
                    break;
                }

                case 101: // 'e'
                {
                    ArrayList list = new101();
                    push(goTo(22), list, false);
                    break;
                }

                case 102: // 'f'
                {
                    ArrayList list = new102();
                    push(goTo(22), list, false);
                    break;
                }

                case 103: // 'g'
                {
                    ArrayList list = new103();
                    push(goTo(22), list, false);
                    break;
                }

                case 104: // 'h'
                {
                    ArrayList list = new104();
                    push(goTo(22), list, false);
                    break;
                }

                case 105: // 'i'
                {
                    ArrayList list = new105();
                    push(goTo(22), list, false);
                    break;
                }

                case 106: // 'j'
                {
                    ArrayList list = new106();
                    push(goTo(22), list, false);
                    break;
                }

                case 107: // 'k'
                {
                    ArrayList list = new107();
                    push(goTo(22), list, false);
                    break;
                }

                case 108: // 'l'
                {
                    ArrayList list = new108();
                    push(goTo(23), list, false);
                    break;
                }

                case 109: // 'm'
                {
                    ArrayList list = new109();
                    push(goTo(24), list, false);
                    break;
                }

                case 110: // 'n'
                {
                    ArrayList list = new110();
                    push(goTo(25), list, false);
                    break;
                }

                case 111: // 'o'
                {
                    ArrayList list = new111();
                    push(goTo(25), list, false);
                    break;
                }

                case 112: // 'p'
                {
                    ArrayList list = new112();
                    push(goTo(25), list, false);
                    break;
                }

                case 113: // 'q'
                {
                    ArrayList list = new113();
                    push(goTo(26), list, false);
                    break;
                }

                case 114: // 'r'
                {
                    ArrayList list = new114();
                    push(goTo(27), list, false);
                    break;
                }

                case 115: // 's'
                {
                    ArrayList list = new115();
                    push(goTo(28), list, false);
                    break;
                }

                case 116: // 't'
                {
                    ArrayList list = new116();
                    push(goTo(28), list, false);
                    break;
                }

                case 117: // 'u'
                {
                    ArrayList list = new117();
                    push(goTo(28), list, false);
                    break;
                }

                case 118: // 'v'
                {
                    ArrayList list = new118();
                    push(goTo(28), list, false);
                    break;
                }

                case 119: // 'w'
                {
                    ArrayList list = new119();
                    push(goTo(28), list, false);
                    break;
                }

                case 120: // 'x'
                {
                    ArrayList list = new120();
                    push(goTo(28), list, false);
                    break;
                }

                case 121: // 'y'
                {
                    ArrayList list = new121();
                    push(goTo(28), list, false);
                    break;
                }

                case 122: // 'z'
                {
                    ArrayList list = new122();
                    push(goTo(28), list, false);
                    break;
                }

                case 123: // '{'
                {
                    ArrayList list = new123();
                    push(goTo(29), list, false);
                    break;
                }

                case 124: // '|'
                {
                    ArrayList list = new124();
                    push(goTo(29), list, false);
                    break;
                }

                case 125: // '}'
                {
                    ArrayList list = new125();
                    push(goTo(29), list, false);
                    break;
                }

                case 126: // '~'
                {
                    ArrayList list = new126();
                    push(goTo(30), list, false);
                    break;
                }

                case 127: // '\177'
                {
                    ArrayList list = new127();
                    push(goTo(30), list, false);
                    break;
                }

                case 128: 
                {
                    ArrayList list = new128();
                    push(goTo(31), list, false);
                    break;
                }

                case 129: 
                {
                    ArrayList list = new129();
                    push(goTo(31), list, false);
                    break;
                }

                case 130: 
                {
                    ArrayList list = new130();
                    push(goTo(32), list, false);
                    break;
                }

                case 131: 
                {
                    ArrayList list = new131();
                    push(goTo(32), list, false);
                    break;
                }

                case 132: 
                {
                    ArrayList list = new132();
                    push(goTo(33), list, false);
                    break;
                }

                case 133: 
                {
                    ArrayList list = new133();
                    push(goTo(33), list, false);
                    break;
                }

                case 134: 
                {
                    ArrayList list = new134();
                    push(goTo(33), list, false);
                    break;
                }

                case 135: 
                {
                    ArrayList list = new135();
                    push(goTo(33), list, false);
                    break;
                }

                case 136: 
                {
                    ArrayList list = new136();
                    push(goTo(33), list, false);
                    break;
                }

                case 137: 
                {
                    ArrayList list = new137();
                    push(goTo(33), list, false);
                    break;
                }

                case 138: 
                {
                    ArrayList list = new138();
                    push(goTo(33), list, false);
                    break;
                }

                case 139: 
                {
                    ArrayList list = new139();
                    push(goTo(33), list, false);
                    break;
                }

                case 140: 
                {
                    ArrayList list = new140();
                    push(goTo(34), list, false);
                    break;
                }

                case 141: 
                {
                    ArrayList list = new141();
                    push(goTo(35), list, false);
                    break;
                }

                case 142: 
                {
                    ArrayList list = new142();
                    push(goTo(36), list, false);
                    break;
                }

                case 143: 
                {
                    ArrayList list = new143();
                    push(goTo(36), list, false);
                    break;
                }

                case 144: 
                {
                    ArrayList list = new144();
                    push(goTo(36), list, false);
                    break;
                }

                case 145: 
                {
                    ArrayList list = new145();
                    push(goTo(37), list, false);
                    break;
                }

                case 146: 
                {
                    ArrayList list = new146();
                    push(goTo(37), list, false);
                    break;
                }

                case 147: 
                {
                    ArrayList list = new147();
                    push(goTo(38), list, false);
                    break;
                }

                case 148: 
                {
                    ArrayList list = new148();
                    push(goTo(38), list, false);
                    break;
                }

                case 149: 
                {
                    ArrayList list = new149();
                    push(goTo(39), list, false);
                    break;
                }

                case 150: 
                {
                    ArrayList list = new150();
                    push(goTo(39), list, false);
                    break;
                }

                case 151: 
                {
                    ArrayList list = new151();
                    push(goTo(40), list, false);
                    break;
                }

                case 152: 
                {
                    ArrayList list = new152();
                    push(goTo(40), list, false);
                    break;
                }

                case 153: 
                {
                    ArrayList list = new153();
                    push(goTo(41), list, false);
                    break;
                }

                case 154: 
                {
                    ArrayList list = new154();
                    push(goTo(41), list, false);
                    break;
                }

                case 155: 
                {
                    ArrayList list = new155();
                    push(goTo(42), list, false);
                    break;
                }

                case 156: 
                {
                    ArrayList list = new156();
                    push(goTo(43), list, false);
                    break;
                }

                case 157: 
                {
                    ArrayList list = new157();
                    push(goTo(44), list, false);
                    break;
                }

                case 158: 
                {
                    ArrayList list = new158();
                    push(goTo(44), list, false);
                    break;
                }

                case 159: 
                {
                    ArrayList list = new159();
                    push(goTo(45), list, false);
                    break;
                }

                case 160: 
                {
                    ArrayList list = new160();
                    push(goTo(45), list, false);
                    break;
                }

                case 161: 
                {
                    ArrayList list = new161();
                    push(goTo(46), list, false);
                    break;
                }

                case 162: 
                {
                    ArrayList list = new162();
                    push(goTo(46), list, false);
                    break;
                }

                case 163: 
                {
                    ArrayList list = new163();
                    push(goTo(46), list, false);
                    break;
                }

                case 164: 
                {
                    ArrayList list = new164();
                    push(goTo(46), list, false);
                    break;
                }

                case 165: 
                {
                    ArrayList list = new165();
                    push(goTo(46), list, false);
                    break;
                }

                case 166: 
                {
                    ArrayList list = new166();
                    push(goTo(46), list, false);
                    break;
                }

                case 167: 
                {
                    ArrayList list = new167();
                    push(goTo(46), list, false);
                    break;
                }

                case 168: 
                {
                    ArrayList list = new168();
                    push(goTo(47), list, false);
                    break;
                }

                case 169: 
                {
                    ArrayList list = new169();
                    push(goTo(47), list, false);
                    break;
                }

                case 170: 
                {
                    ArrayList list = new170();
                    push(goTo(47), list, false);
                    break;
                }

                case 171: 
                {
                    ArrayList list = new171();
                    push(goTo(47), list, false);
                    break;
                }

                case 172: 
                {
                    ArrayList list = new172();
                    push(goTo(47), list, false);
                    break;
                }

                case 173: 
                {
                    ArrayList list = new173();
                    push(goTo(47), list, false);
                    break;
                }

                case 174: 
                {
                    ArrayList list = new174();
                    push(goTo(47), list, false);
                    break;
                }

                case 175: 
                {
                    ArrayList list = new175();
                    push(goTo(47), list, false);
                    break;
                }

                case 176: 
                {
                    ArrayList list = new176();
                    push(goTo(47), list, false);
                    break;
                }

                case 177: 
                {
                    ArrayList list = new177();
                    push(goTo(47), list, false);
                    break;
                }

                case 178: 
                {
                    ArrayList list = new178();
                    push(goTo(47), list, false);
                    break;
                }

                case 179: 
                {
                    ArrayList list = new179();
                    push(goTo(47), list, false);
                    break;
                }

                case 180: 
                {
                    ArrayList list = new180();
                    push(goTo(47), list, false);
                    break;
                }

                case 181: 
                {
                    ArrayList list = new181();
                    push(goTo(47), list, false);
                    break;
                }

                case 182: 
                {
                    ArrayList list = new182();
                    push(goTo(47), list, false);
                    break;
                }

                case 183: 
                {
                    ArrayList list = new183();
                    push(goTo(47), list, false);
                    break;
                }

                case 184: 
                {
                    ArrayList list = new184();
                    push(goTo(47), list, false);
                    break;
                }

                case 185: 
                {
                    ArrayList list = new185();
                    push(goTo(47), list, false);
                    break;
                }

                case 186: 
                {
                    ArrayList list = new186();
                    push(goTo(47), list, false);
                    break;
                }

                case 187: 
                {
                    ArrayList list = new187();
                    push(goTo(47), list, false);
                    break;
                }

                case 188: 
                {
                    ArrayList list = new188();
                    push(goTo(48), list, false);
                    break;
                }

                case 189: 
                {
                    ArrayList list = new189();
                    push(goTo(48), list, false);
                    break;
                }

                case 190: 
                {
                    ArrayList list = new190();
                    push(goTo(49), list, false);
                    break;
                }

                case 191: 
                {
                    ArrayList list = new191();
                    push(goTo(49), list, false);
                    break;
                }

                case 192: 
                {
                    ArrayList list = new192();
                    push(goTo(49), list, false);
                    break;
                }

                case 193: 
                {
                    ArrayList list = new193();
                    push(goTo(50), list, false);
                    break;
                }

                case 194: 
                {
                    ArrayList list = new194();
                    push(goTo(50), list, false);
                    break;
                }

                case 195: 
                {
                    ArrayList list = new195();
                    push(goTo(51), list, true);
                    break;
                }

                case 196: 
                {
                    ArrayList list = new196();
                    push(goTo(51), list, true);
                    break;
                }

                case 197: 
                {
                    ArrayList list = new197();
                    push(goTo(52), list, true);
                    break;
                }

                case 198: 
                {
                    ArrayList list = new198();
                    push(goTo(52), list, true);
                    break;
                }

                case 199: 
                {
                    ArrayList list = new199();
                    push(goTo(53), list, true);
                    break;
                }

                case 200: 
                {
                    ArrayList list = new200();
                    push(goTo(53), list, true);
                    break;
                }

                case 201: 
                {
                    ArrayList list = new201();
                    push(goTo(54), list, true);
                    break;
                }

                case 202: 
                {
                    ArrayList list = new202();
                    push(goTo(54), list, true);
                    break;
                }

                case 203: 
                {
                    ArrayList list = new203();
                    push(goTo(55), list, true);
                    break;
                }

                case 204: 
                {
                    ArrayList list = new204();
                    push(goTo(55), list, true);
                    break;
                }

                case 205: 
                {
                    ArrayList list = new205();
                    push(goTo(56), list, true);
                    break;
                }

                case 206: 
                {
                    ArrayList list = new206();
                    push(goTo(56), list, true);
                    break;
                }

                case 207: 
                {
                    ArrayList list = new207();
                    push(goTo(57), list, true);
                    break;
                }

                case 208: 
                {
                    ArrayList list = new208();
                    push(goTo(57), list, true);
                    break;
                }

                case 209: 
                {
                    ArrayList list = new209();
                    push(goTo(58), list, true);
                    break;
                }

                case 210: 
                {
                    ArrayList list = new210();
                    push(goTo(58), list, true);
                    break;
                }
                }
                break;

            case 2: // '\002'
                EOF node2 = (EOF)lexer.next();
                PFile node1 = (PFile)pop().get(0);
                Start node = new Start(node1, node2);
                return node;

            case 3: // '\003'
                throw new ParserException(last_token, (new StringBuilder()).append("[").append(last_line).append(",").append(last_pos).append("] ").append(errorMessages[errors[action[1]]]).toString());
            }
        } while(true);
    }

    ArrayList new0()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode2 = new LinkedList();
        Object nullNode5 = null;
        Object nullNode6 = null;
        PFileType pfiletypeNode3 = (PFileType)nodeArrayList1.get(0);
        PClassName pclassnameNode4 = (PClassName)nodeArrayList2.get(0);
        PFileBody pfilebodyNode7 = (PFileBody)nodeArrayList3.get(0);
        PFile pfileNode1 = new AFile(listNode2, pfiletypeNode3, pclassnameNode4, null, null, pfilebodyNode7);
        nodeList.add(pfileNode1);
        return nodeList;
    }

    ArrayList new1()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode3 = new LinkedList();
        Object nullNode6 = null;
        Object nullNode7 = null;
        LinkedList listNode2 = new LinkedList();
        listNode2 = (LinkedList)nodeArrayList1.get(0);
        if(listNode2 != null)
            listNode3.addAll(listNode2);
        PFileType pfiletypeNode4 = (PFileType)nodeArrayList2.get(0);
        PClassName pclassnameNode5 = (PClassName)nodeArrayList3.get(0);
        PFileBody pfilebodyNode8 = (PFileBody)nodeArrayList4.get(0);
        PFile pfileNode1 = new AFile(listNode3, pfiletypeNode4, pclassnameNode5, null, null, pfilebodyNode8);
        nodeList.add(pfileNode1);
        return nodeList;
    }

    ArrayList new2()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode2 = new LinkedList();
        Object nullNode6 = null;
        PFileType pfiletypeNode3 = (PFileType)nodeArrayList1.get(0);
        PClassName pclassnameNode4 = (PClassName)nodeArrayList2.get(0);
        PExtendsClause pextendsclauseNode5 = (PExtendsClause)nodeArrayList3.get(0);
        PFileBody pfilebodyNode7 = (PFileBody)nodeArrayList4.get(0);
        PFile pfileNode1 = new AFile(listNode2, pfiletypeNode3, pclassnameNode4, pextendsclauseNode5, null, pfilebodyNode7);
        nodeList.add(pfileNode1);
        return nodeList;
    }

    ArrayList new3()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList5 = pop();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode3 = new LinkedList();
        Object nullNode7 = null;
        LinkedList listNode2 = new LinkedList();
        listNode2 = (LinkedList)nodeArrayList1.get(0);
        if(listNode2 != null)
            listNode3.addAll(listNode2);
        PFileType pfiletypeNode4 = (PFileType)nodeArrayList2.get(0);
        PClassName pclassnameNode5 = (PClassName)nodeArrayList3.get(0);
        PExtendsClause pextendsclauseNode6 = (PExtendsClause)nodeArrayList4.get(0);
        PFileBody pfilebodyNode8 = (PFileBody)nodeArrayList5.get(0);
        PFile pfileNode1 = new AFile(listNode3, pfiletypeNode4, pclassnameNode5, pextendsclauseNode6, null, pfilebodyNode8);
        nodeList.add(pfileNode1);
        return nodeList;
    }

    ArrayList new4()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode2 = new LinkedList();
        Object nullNode5 = null;
        PFileType pfiletypeNode3 = (PFileType)nodeArrayList1.get(0);
        PClassName pclassnameNode4 = (PClassName)nodeArrayList2.get(0);
        PImplementsClause pimplementsclauseNode6 = (PImplementsClause)nodeArrayList3.get(0);
        PFileBody pfilebodyNode7 = (PFileBody)nodeArrayList4.get(0);
        PFile pfileNode1 = new AFile(listNode2, pfiletypeNode3, pclassnameNode4, null, pimplementsclauseNode6, pfilebodyNode7);
        nodeList.add(pfileNode1);
        return nodeList;
    }

    ArrayList new5()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList5 = pop();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode3 = new LinkedList();
        Object nullNode6 = null;
        LinkedList listNode2 = new LinkedList();
        listNode2 = (LinkedList)nodeArrayList1.get(0);
        if(listNode2 != null)
            listNode3.addAll(listNode2);
        PFileType pfiletypeNode4 = (PFileType)nodeArrayList2.get(0);
        PClassName pclassnameNode5 = (PClassName)nodeArrayList3.get(0);
        PImplementsClause pimplementsclauseNode7 = (PImplementsClause)nodeArrayList4.get(0);
        PFileBody pfilebodyNode8 = (PFileBody)nodeArrayList5.get(0);
        PFile pfileNode1 = new AFile(listNode3, pfiletypeNode4, pclassnameNode5, null, pimplementsclauseNode7, pfilebodyNode8);
        nodeList.add(pfileNode1);
        return nodeList;
    }

    ArrayList new6()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList5 = pop();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode2 = new LinkedList();
        PFileType pfiletypeNode3 = (PFileType)nodeArrayList1.get(0);
        PClassName pclassnameNode4 = (PClassName)nodeArrayList2.get(0);
        PExtendsClause pextendsclauseNode5 = (PExtendsClause)nodeArrayList3.get(0);
        PImplementsClause pimplementsclauseNode6 = (PImplementsClause)nodeArrayList4.get(0);
        PFileBody pfilebodyNode7 = (PFileBody)nodeArrayList5.get(0);
        PFile pfileNode1 = new AFile(listNode2, pfiletypeNode3, pclassnameNode4, pextendsclauseNode5, pimplementsclauseNode6, pfilebodyNode7);
        nodeList.add(pfileNode1);
        return nodeList;
    }

    ArrayList new7()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList6 = pop();
        ArrayList nodeArrayList5 = pop();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode3 = new LinkedList();
        LinkedList listNode2 = new LinkedList();
        listNode2 = (LinkedList)nodeArrayList1.get(0);
        if(listNode2 != null)
            listNode3.addAll(listNode2);
        PFileType pfiletypeNode4 = (PFileType)nodeArrayList2.get(0);
        PClassName pclassnameNode5 = (PClassName)nodeArrayList3.get(0);
        PExtendsClause pextendsclauseNode6 = (PExtendsClause)nodeArrayList4.get(0);
        PImplementsClause pimplementsclauseNode7 = (PImplementsClause)nodeArrayList5.get(0);
        PFileBody pfilebodyNode8 = (PFileBody)nodeArrayList6.get(0);
        PFile pfileNode1 = new AFile(listNode3, pfiletypeNode4, pclassnameNode5, pextendsclauseNode6, pimplementsclauseNode7, pfilebodyNode8);
        nodeList.add(pfileNode1);
        return nodeList;
    }

    ArrayList new8()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TAbstract tabstractNode2 = (TAbstract)nodeArrayList1.get(0);
        PModifier pmodifierNode1 = new AAbstractModifier(tabstractNode2);
        nodeList.add(pmodifierNode1);
        return nodeList;
    }

    ArrayList new9()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TFinal tfinalNode2 = (TFinal)nodeArrayList1.get(0);
        PModifier pmodifierNode1 = new AFinalModifier(tfinalNode2);
        nodeList.add(pmodifierNode1);
        return nodeList;
    }

    ArrayList new10()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TNative tnativeNode2 = (TNative)nodeArrayList1.get(0);
        PModifier pmodifierNode1 = new ANativeModifier(tnativeNode2);
        nodeList.add(pmodifierNode1);
        return nodeList;
    }

    ArrayList new11()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TPublic tpublicNode2 = (TPublic)nodeArrayList1.get(0);
        PModifier pmodifierNode1 = new APublicModifier(tpublicNode2);
        nodeList.add(pmodifierNode1);
        return nodeList;
    }

    ArrayList new12()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TProtected tprotectedNode2 = (TProtected)nodeArrayList1.get(0);
        PModifier pmodifierNode1 = new AProtectedModifier(tprotectedNode2);
        nodeList.add(pmodifierNode1);
        return nodeList;
    }

    ArrayList new13()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TPrivate tprivateNode2 = (TPrivate)nodeArrayList1.get(0);
        PModifier pmodifierNode1 = new APrivateModifier(tprivateNode2);
        nodeList.add(pmodifierNode1);
        return nodeList;
    }

    ArrayList new14()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TStatic tstaticNode2 = (TStatic)nodeArrayList1.get(0);
        PModifier pmodifierNode1 = new AStaticModifier(tstaticNode2);
        nodeList.add(pmodifierNode1);
        return nodeList;
    }

    ArrayList new15()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TSynchronized tsynchronizedNode2 = (TSynchronized)nodeArrayList1.get(0);
        PModifier pmodifierNode1 = new ASynchronizedModifier(tsynchronizedNode2);
        nodeList.add(pmodifierNode1);
        return nodeList;
    }

    ArrayList new16()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TTransient ttransientNode2 = (TTransient)nodeArrayList1.get(0);
        PModifier pmodifierNode1 = new ATransientModifier(ttransientNode2);
        nodeList.add(pmodifierNode1);
        return nodeList;
    }

    ArrayList new17()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TVolatile tvolatileNode2 = (TVolatile)nodeArrayList1.get(0);
        PModifier pmodifierNode1 = new AVolatileModifier(tvolatileNode2);
        nodeList.add(pmodifierNode1);
        return nodeList;
    }

    ArrayList new18()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TStrictfp tstrictfpNode2 = (TStrictfp)nodeArrayList1.get(0);
        PModifier pmodifierNode1 = new AStrictfpModifier(tstrictfpNode2);
        nodeList.add(pmodifierNode1);
        return nodeList;
    }

    ArrayList new19()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TEnum tenumNode2 = (TEnum)nodeArrayList1.get(0);
        PModifier pmodifierNode1 = new AEnumModifier(tenumNode2);
        nodeList.add(pmodifierNode1);
        return nodeList;
    }

    ArrayList new20()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TAnnotation tannotationNode2 = (TAnnotation)nodeArrayList1.get(0);
        PModifier pmodifierNode1 = new AAnnotationModifier(tannotationNode2);
        nodeList.add(pmodifierNode1);
        return nodeList;
    }

    ArrayList new21()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TClass tclassNode2 = (TClass)nodeArrayList1.get(0);
        PFileType pfiletypeNode1 = new AClassFileType(tclassNode2);
        nodeList.add(pfiletypeNode1);
        return nodeList;
    }

    ArrayList new22()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TInterface tinterfaceNode2 = (TInterface)nodeArrayList1.get(0);
        PFileType pfiletypeNode1 = new AInterfaceFileType(tinterfaceNode2);
        nodeList.add(pfiletypeNode1);
        return nodeList;
    }

    ArrayList new23()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        TExtends textendsNode2 = (TExtends)nodeArrayList1.get(0);
        PClassName pclassnameNode3 = (PClassName)nodeArrayList2.get(0);
        PExtendsClause pextendsclauseNode1 = new AExtendsClause(textendsNode2, pclassnameNode3);
        nodeList.add(pextendsclauseNode1);
        return nodeList;
    }

    ArrayList new24()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        TImplements timplementsNode2 = (TImplements)nodeArrayList1.get(0);
        PClassNameList pclassnamelistNode3 = (PClassNameList)nodeArrayList2.get(0);
        PImplementsClause pimplementsclauseNode1 = new AImplementsClause(timplementsNode2, pclassnamelistNode3);
        nodeList.add(pimplementsclauseNode1);
        return nodeList;
    }

    ArrayList new25()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode3 = new LinkedList();
        TLBrace tlbraceNode2 = (TLBrace)nodeArrayList1.get(0);
        TRBrace trbraceNode4 = (TRBrace)nodeArrayList2.get(0);
        PFileBody pfilebodyNode1 = new AFileBody(tlbraceNode2, listNode3, trbraceNode4);
        nodeList.add(pfilebodyNode1);
        return nodeList;
    }

    ArrayList new26()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode4 = new LinkedList();
        TLBrace tlbraceNode2 = (TLBrace)nodeArrayList1.get(0);
        LinkedList listNode3 = new LinkedList();
        listNode3 = (LinkedList)nodeArrayList2.get(0);
        if(listNode3 != null)
            listNode4.addAll(listNode3);
        TRBrace trbraceNode5 = (TRBrace)nodeArrayList3.get(0);
        PFileBody pfilebodyNode1 = new AFileBody(tlbraceNode2, listNode4, trbraceNode5);
        nodeList.add(pfilebodyNode1);
        return nodeList;
    }

    ArrayList new27()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        PName pnameNode2 = (PName)nodeArrayList1.get(0);
        PNameList pnamelistNode1 = new ASingleNameList(pnameNode2);
        nodeList.add(pnamelistNode1);
        return nodeList;
    }

    ArrayList new28()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        PName pnameNode2 = (PName)nodeArrayList1.get(0);
        TComma tcommaNode3 = (TComma)nodeArrayList2.get(0);
        PNameList pnamelistNode4 = (PNameList)nodeArrayList3.get(0);
        PNameList pnamelistNode1 = new AMultiNameList(pnameNode2, tcommaNode3, pnamelistNode4);
        nodeList.add(pnamelistNode1);
        return nodeList;
    }

    ArrayList new29()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        PClassName pclassnameNode2 = (PClassName)nodeArrayList1.get(0);
        PClassNameList pclassnamelistNode1 = new AClassNameSingleClassNameList(pclassnameNode2);
        nodeList.add(pclassnamelistNode1);
        return nodeList;
    }

    ArrayList new30()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        PClassName pclassnameNode2 = (PClassName)nodeArrayList1.get(0);
        TComma tcommaNode3 = (TComma)nodeArrayList2.get(0);
        PClassNameList pclassnamelistNode4 = (PClassNameList)nodeArrayList3.get(0);
        PClassNameList pclassnamelistNode1 = new AClassNameMultiClassNameList(pclassnameNode2, tcommaNode3, pclassnamelistNode4);
        nodeList.add(pclassnamelistNode1);
        return nodeList;
    }

    ArrayList new31()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode2 = new LinkedList();
        PType ptypeNode3 = (PType)nodeArrayList1.get(0);
        PName pnameNode4 = (PName)nodeArrayList2.get(0);
        TSemicolon tsemicolonNode5 = (TSemicolon)nodeArrayList3.get(0);
        PMember pmemberNode1 = new AFieldMember(listNode2, ptypeNode3, pnameNode4, tsemicolonNode5);
        nodeList.add(pmemberNode1);
        return nodeList;
    }

    ArrayList new32()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode3 = new LinkedList();
        LinkedList listNode2 = new LinkedList();
        listNode2 = (LinkedList)nodeArrayList1.get(0);
        if(listNode2 != null)
            listNode3.addAll(listNode2);
        PType ptypeNode4 = (PType)nodeArrayList2.get(0);
        PName pnameNode5 = (PName)nodeArrayList3.get(0);
        TSemicolon tsemicolonNode6 = (TSemicolon)nodeArrayList4.get(0);
        PMember pmemberNode1 = new AFieldMember(listNode3, ptypeNode4, pnameNode5, tsemicolonNode6);
        nodeList.add(pmemberNode1);
        return nodeList;
    }

    ArrayList new33()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList5 = pop();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode2 = new LinkedList();
        Object nullNode6 = null;
        Object nullNode8 = null;
        PType ptypeNode3 = (PType)nodeArrayList1.get(0);
        PName pnameNode4 = (PName)nodeArrayList2.get(0);
        TLParen tlparenNode5 = (TLParen)nodeArrayList3.get(0);
        TRParen trparenNode7 = (TRParen)nodeArrayList4.get(0);
        PMethodBody pmethodbodyNode9 = (PMethodBody)nodeArrayList5.get(0);
        PMember pmemberNode1 = new AMethodMember(listNode2, ptypeNode3, pnameNode4, tlparenNode5, null, trparenNode7, null, pmethodbodyNode9);
        nodeList.add(pmemberNode1);
        return nodeList;
    }

    ArrayList new34()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList6 = pop();
        ArrayList nodeArrayList5 = pop();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode3 = new LinkedList();
        Object nullNode7 = null;
        Object nullNode9 = null;
        LinkedList listNode2 = new LinkedList();
        listNode2 = (LinkedList)nodeArrayList1.get(0);
        if(listNode2 != null)
            listNode3.addAll(listNode2);
        PType ptypeNode4 = (PType)nodeArrayList2.get(0);
        PName pnameNode5 = (PName)nodeArrayList3.get(0);
        TLParen tlparenNode6 = (TLParen)nodeArrayList4.get(0);
        TRParen trparenNode8 = (TRParen)nodeArrayList5.get(0);
        PMethodBody pmethodbodyNode10 = (PMethodBody)nodeArrayList6.get(0);
        PMember pmemberNode1 = new AMethodMember(listNode3, ptypeNode4, pnameNode5, tlparenNode6, null, trparenNode8, null, pmethodbodyNode10);
        nodeList.add(pmemberNode1);
        return nodeList;
    }

    ArrayList new35()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList6 = pop();
        ArrayList nodeArrayList5 = pop();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode2 = new LinkedList();
        Object nullNode8 = null;
        PType ptypeNode3 = (PType)nodeArrayList1.get(0);
        PName pnameNode4 = (PName)nodeArrayList2.get(0);
        TLParen tlparenNode5 = (TLParen)nodeArrayList3.get(0);
        PParameterList pparameterlistNode6 = (PParameterList)nodeArrayList4.get(0);
        TRParen trparenNode7 = (TRParen)nodeArrayList5.get(0);
        PMethodBody pmethodbodyNode9 = (PMethodBody)nodeArrayList6.get(0);
        PMember pmemberNode1 = new AMethodMember(listNode2, ptypeNode3, pnameNode4, tlparenNode5, pparameterlistNode6, trparenNode7, null, pmethodbodyNode9);
        nodeList.add(pmemberNode1);
        return nodeList;
    }

    ArrayList new36()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList7 = pop();
        ArrayList nodeArrayList6 = pop();
        ArrayList nodeArrayList5 = pop();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode3 = new LinkedList();
        Object nullNode9 = null;
        LinkedList listNode2 = new LinkedList();
        listNode2 = (LinkedList)nodeArrayList1.get(0);
        if(listNode2 != null)
            listNode3.addAll(listNode2);
        PType ptypeNode4 = (PType)nodeArrayList2.get(0);
        PName pnameNode5 = (PName)nodeArrayList3.get(0);
        TLParen tlparenNode6 = (TLParen)nodeArrayList4.get(0);
        PParameterList pparameterlistNode7 = (PParameterList)nodeArrayList5.get(0);
        TRParen trparenNode8 = (TRParen)nodeArrayList6.get(0);
        PMethodBody pmethodbodyNode10 = (PMethodBody)nodeArrayList7.get(0);
        PMember pmemberNode1 = new AMethodMember(listNode3, ptypeNode4, pnameNode5, tlparenNode6, pparameterlistNode7, trparenNode8, null, pmethodbodyNode10);
        nodeList.add(pmemberNode1);
        return nodeList;
    }

    ArrayList new37()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList6 = pop();
        ArrayList nodeArrayList5 = pop();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode2 = new LinkedList();
        Object nullNode6 = null;
        PType ptypeNode3 = (PType)nodeArrayList1.get(0);
        PName pnameNode4 = (PName)nodeArrayList2.get(0);
        TLParen tlparenNode5 = (TLParen)nodeArrayList3.get(0);
        TRParen trparenNode7 = (TRParen)nodeArrayList4.get(0);
        PThrowsClause pthrowsclauseNode8 = (PThrowsClause)nodeArrayList5.get(0);
        PMethodBody pmethodbodyNode9 = (PMethodBody)nodeArrayList6.get(0);
        PMember pmemberNode1 = new AMethodMember(listNode2, ptypeNode3, pnameNode4, tlparenNode5, null, trparenNode7, pthrowsclauseNode8, pmethodbodyNode9);
        nodeList.add(pmemberNode1);
        return nodeList;
    }

    ArrayList new38()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList7 = pop();
        ArrayList nodeArrayList6 = pop();
        ArrayList nodeArrayList5 = pop();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode3 = new LinkedList();
        Object nullNode7 = null;
        LinkedList listNode2 = new LinkedList();
        listNode2 = (LinkedList)nodeArrayList1.get(0);
        if(listNode2 != null)
            listNode3.addAll(listNode2);
        PType ptypeNode4 = (PType)nodeArrayList2.get(0);
        PName pnameNode5 = (PName)nodeArrayList3.get(0);
        TLParen tlparenNode6 = (TLParen)nodeArrayList4.get(0);
        TRParen trparenNode8 = (TRParen)nodeArrayList5.get(0);
        PThrowsClause pthrowsclauseNode9 = (PThrowsClause)nodeArrayList6.get(0);
        PMethodBody pmethodbodyNode10 = (PMethodBody)nodeArrayList7.get(0);
        PMember pmemberNode1 = new AMethodMember(listNode3, ptypeNode4, pnameNode5, tlparenNode6, null, trparenNode8, pthrowsclauseNode9, pmethodbodyNode10);
        nodeList.add(pmemberNode1);
        return nodeList;
    }

    ArrayList new39()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList7 = pop();
        ArrayList nodeArrayList6 = pop();
        ArrayList nodeArrayList5 = pop();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode2 = new LinkedList();
        PType ptypeNode3 = (PType)nodeArrayList1.get(0);
        PName pnameNode4 = (PName)nodeArrayList2.get(0);
        TLParen tlparenNode5 = (TLParen)nodeArrayList3.get(0);
        PParameterList pparameterlistNode6 = (PParameterList)nodeArrayList4.get(0);
        TRParen trparenNode7 = (TRParen)nodeArrayList5.get(0);
        PThrowsClause pthrowsclauseNode8 = (PThrowsClause)nodeArrayList6.get(0);
        PMethodBody pmethodbodyNode9 = (PMethodBody)nodeArrayList7.get(0);
        PMember pmemberNode1 = new AMethodMember(listNode2, ptypeNode3, pnameNode4, tlparenNode5, pparameterlistNode6, trparenNode7, pthrowsclauseNode8, pmethodbodyNode9);
        nodeList.add(pmemberNode1);
        return nodeList;
    }

    ArrayList new40()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList8 = pop();
        ArrayList nodeArrayList7 = pop();
        ArrayList nodeArrayList6 = pop();
        ArrayList nodeArrayList5 = pop();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode3 = new LinkedList();
        LinkedList listNode2 = new LinkedList();
        listNode2 = (LinkedList)nodeArrayList1.get(0);
        if(listNode2 != null)
            listNode3.addAll(listNode2);
        PType ptypeNode4 = (PType)nodeArrayList2.get(0);
        PName pnameNode5 = (PName)nodeArrayList3.get(0);
        TLParen tlparenNode6 = (TLParen)nodeArrayList4.get(0);
        PParameterList pparameterlistNode7 = (PParameterList)nodeArrayList5.get(0);
        TRParen trparenNode8 = (TRParen)nodeArrayList6.get(0);
        PThrowsClause pthrowsclauseNode9 = (PThrowsClause)nodeArrayList7.get(0);
        PMethodBody pmethodbodyNode10 = (PMethodBody)nodeArrayList8.get(0);
        PMember pmemberNode1 = new AMethodMember(listNode3, ptypeNode4, pnameNode5, tlparenNode6, pparameterlistNode7, trparenNode8, pthrowsclauseNode9, pmethodbodyNode10);
        nodeList.add(pmemberNode1);
        return nodeList;
    }

    ArrayList new41()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TVoid tvoidNode2 = (TVoid)nodeArrayList1.get(0);
        PType ptypeNode1 = new AVoidType(tvoidNode2);
        nodeList.add(ptypeNode1);
        return nodeList;
    }

    ArrayList new42()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        PNonvoidType pnonvoidtypeNode2 = (PNonvoidType)nodeArrayList1.get(0);
        PType ptypeNode1 = new ANovoidType(pnonvoidtypeNode2);
        nodeList.add(ptypeNode1);
        return nodeList;
    }

    ArrayList new43()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        PParameter pparameterNode2 = (PParameter)nodeArrayList1.get(0);
        PParameterList pparameterlistNode1 = new ASingleParameterList(pparameterNode2);
        nodeList.add(pparameterlistNode1);
        return nodeList;
    }

    ArrayList new44()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        PParameter pparameterNode2 = (PParameter)nodeArrayList1.get(0);
        TComma tcommaNode3 = (TComma)nodeArrayList2.get(0);
        PParameterList pparameterlistNode4 = (PParameterList)nodeArrayList3.get(0);
        PParameterList pparameterlistNode1 = new AMultiParameterList(pparameterNode2, tcommaNode3, pparameterlistNode4);
        nodeList.add(pparameterlistNode1);
        return nodeList;
    }

    ArrayList new45()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        PNonvoidType pnonvoidtypeNode2 = (PNonvoidType)nodeArrayList1.get(0);
        PParameter pparameterNode1 = new AParameter(pnonvoidtypeNode2);
        nodeList.add(pparameterNode1);
        return nodeList;
    }

    ArrayList new46()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        TThrows tthrowsNode2 = (TThrows)nodeArrayList1.get(0);
        PClassNameList pclassnamelistNode3 = (PClassNameList)nodeArrayList2.get(0);
        PThrowsClause pthrowsclauseNode1 = new AThrowsClause(tthrowsNode2, pclassnamelistNode3);
        nodeList.add(pthrowsclauseNode1);
        return nodeList;
    }

    ArrayList new47()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TBoolean tbooleanNode2 = (TBoolean)nodeArrayList1.get(0);
        PBaseTypeNoName pbasetypenonameNode1 = new ABooleanBaseTypeNoName(tbooleanNode2);
        nodeList.add(pbasetypenonameNode1);
        return nodeList;
    }

    ArrayList new48()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TByte tbyteNode2 = (TByte)nodeArrayList1.get(0);
        PBaseTypeNoName pbasetypenonameNode1 = new AByteBaseTypeNoName(tbyteNode2);
        nodeList.add(pbasetypenonameNode1);
        return nodeList;
    }

    ArrayList new49()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TChar tcharNode2 = (TChar)nodeArrayList1.get(0);
        PBaseTypeNoName pbasetypenonameNode1 = new ACharBaseTypeNoName(tcharNode2);
        nodeList.add(pbasetypenonameNode1);
        return nodeList;
    }

    ArrayList new50()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TShort tshortNode2 = (TShort)nodeArrayList1.get(0);
        PBaseTypeNoName pbasetypenonameNode1 = new AShortBaseTypeNoName(tshortNode2);
        nodeList.add(pbasetypenonameNode1);
        return nodeList;
    }

    ArrayList new51()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TInt tintNode2 = (TInt)nodeArrayList1.get(0);
        PBaseTypeNoName pbasetypenonameNode1 = new AIntBaseTypeNoName(tintNode2);
        nodeList.add(pbasetypenonameNode1);
        return nodeList;
    }

    ArrayList new52()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TLong tlongNode2 = (TLong)nodeArrayList1.get(0);
        PBaseTypeNoName pbasetypenonameNode1 = new ALongBaseTypeNoName(tlongNode2);
        nodeList.add(pbasetypenonameNode1);
        return nodeList;
    }

    ArrayList new53()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TFloat tfloatNode2 = (TFloat)nodeArrayList1.get(0);
        PBaseTypeNoName pbasetypenonameNode1 = new AFloatBaseTypeNoName(tfloatNode2);
        nodeList.add(pbasetypenonameNode1);
        return nodeList;
    }

    ArrayList new54()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TDouble tdoubleNode2 = (TDouble)nodeArrayList1.get(0);
        PBaseTypeNoName pbasetypenonameNode1 = new ADoubleBaseTypeNoName(tdoubleNode2);
        nodeList.add(pbasetypenonameNode1);
        return nodeList;
    }

    ArrayList new55()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TNullType tnulltypeNode2 = (TNullType)nodeArrayList1.get(0);
        PBaseTypeNoName pbasetypenonameNode1 = new ANullBaseTypeNoName(tnulltypeNode2);
        nodeList.add(pbasetypenonameNode1);
        return nodeList;
    }

    ArrayList new56()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TBoolean tbooleanNode2 = (TBoolean)nodeArrayList1.get(0);
        PBaseType pbasetypeNode1 = new ABooleanBaseType(tbooleanNode2);
        nodeList.add(pbasetypeNode1);
        return nodeList;
    }

    ArrayList new57()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TByte tbyteNode2 = (TByte)nodeArrayList1.get(0);
        PBaseType pbasetypeNode1 = new AByteBaseType(tbyteNode2);
        nodeList.add(pbasetypeNode1);
        return nodeList;
    }

    ArrayList new58()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TChar tcharNode2 = (TChar)nodeArrayList1.get(0);
        PBaseType pbasetypeNode1 = new ACharBaseType(tcharNode2);
        nodeList.add(pbasetypeNode1);
        return nodeList;
    }

    ArrayList new59()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TShort tshortNode2 = (TShort)nodeArrayList1.get(0);
        PBaseType pbasetypeNode1 = new AShortBaseType(tshortNode2);
        nodeList.add(pbasetypeNode1);
        return nodeList;
    }

    ArrayList new60()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TInt tintNode2 = (TInt)nodeArrayList1.get(0);
        PBaseType pbasetypeNode1 = new AIntBaseType(tintNode2);
        nodeList.add(pbasetypeNode1);
        return nodeList;
    }

    ArrayList new61()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TLong tlongNode2 = (TLong)nodeArrayList1.get(0);
        PBaseType pbasetypeNode1 = new ALongBaseType(tlongNode2);
        nodeList.add(pbasetypeNode1);
        return nodeList;
    }

    ArrayList new62()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TFloat tfloatNode2 = (TFloat)nodeArrayList1.get(0);
        PBaseType pbasetypeNode1 = new AFloatBaseType(tfloatNode2);
        nodeList.add(pbasetypeNode1);
        return nodeList;
    }

    ArrayList new63()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TDouble tdoubleNode2 = (TDouble)nodeArrayList1.get(0);
        PBaseType pbasetypeNode1 = new ADoubleBaseType(tdoubleNode2);
        nodeList.add(pbasetypeNode1);
        return nodeList;
    }

    ArrayList new64()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TNullType tnulltypeNode2 = (TNullType)nodeArrayList1.get(0);
        PBaseType pbasetypeNode1 = new ANullBaseType(tnulltypeNode2);
        nodeList.add(pbasetypeNode1);
        return nodeList;
    }

    ArrayList new65()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        PClassName pclassnameNode2 = (PClassName)nodeArrayList1.get(0);
        PBaseType pbasetypeNode1 = new AClassNameBaseType(pclassnameNode2);
        nodeList.add(pbasetypeNode1);
        return nodeList;
    }

    ArrayList new66()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode3 = new LinkedList();
        PBaseTypeNoName pbasetypenonameNode2 = (PBaseTypeNoName)nodeArrayList1.get(0);
        PNonvoidType pnonvoidtypeNode1 = new ABaseNonvoidType(pbasetypenonameNode2, listNode3);
        nodeList.add(pnonvoidtypeNode1);
        return nodeList;
    }

    ArrayList new67()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode4 = new LinkedList();
        PBaseTypeNoName pbasetypenonameNode2 = (PBaseTypeNoName)nodeArrayList1.get(0);
        LinkedList listNode3 = new LinkedList();
        listNode3 = (LinkedList)nodeArrayList2.get(0);
        if(listNode3 != null)
            listNode4.addAll(listNode3);
        PNonvoidType pnonvoidtypeNode1 = new ABaseNonvoidType(pbasetypenonameNode2, listNode4);
        nodeList.add(pnonvoidtypeNode1);
        return nodeList;
    }

    ArrayList new68()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode3 = new LinkedList();
        TQuotedName tquotednameNode2 = (TQuotedName)nodeArrayList1.get(0);
        PNonvoidType pnonvoidtypeNode1 = new AQuotedNonvoidType(tquotednameNode2, listNode3);
        nodeList.add(pnonvoidtypeNode1);
        return nodeList;
    }

    ArrayList new69()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode4 = new LinkedList();
        TQuotedName tquotednameNode2 = (TQuotedName)nodeArrayList1.get(0);
        LinkedList listNode3 = new LinkedList();
        listNode3 = (LinkedList)nodeArrayList2.get(0);
        if(listNode3 != null)
            listNode4.addAll(listNode3);
        PNonvoidType pnonvoidtypeNode1 = new AQuotedNonvoidType(tquotednameNode2, listNode4);
        nodeList.add(pnonvoidtypeNode1);
        return nodeList;
    }

    ArrayList new70()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode3 = new LinkedList();
        TIdentifier tidentifierNode2 = (TIdentifier)nodeArrayList1.get(0);
        PNonvoidType pnonvoidtypeNode1 = new AIdentNonvoidType(tidentifierNode2, listNode3);
        nodeList.add(pnonvoidtypeNode1);
        return nodeList;
    }

    ArrayList new71()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode4 = new LinkedList();
        TIdentifier tidentifierNode2 = (TIdentifier)nodeArrayList1.get(0);
        LinkedList listNode3 = new LinkedList();
        listNode3 = (LinkedList)nodeArrayList2.get(0);
        if(listNode3 != null)
            listNode4.addAll(listNode3);
        PNonvoidType pnonvoidtypeNode1 = new AIdentNonvoidType(tidentifierNode2, listNode4);
        nodeList.add(pnonvoidtypeNode1);
        return nodeList;
    }

    ArrayList new72()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode3 = new LinkedList();
        TFullIdentifier tfullidentifierNode2 = (TFullIdentifier)nodeArrayList1.get(0);
        PNonvoidType pnonvoidtypeNode1 = new AFullIdentNonvoidType(tfullidentifierNode2, listNode3);
        nodeList.add(pnonvoidtypeNode1);
        return nodeList;
    }

    ArrayList new73()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode4 = new LinkedList();
        TFullIdentifier tfullidentifierNode2 = (TFullIdentifier)nodeArrayList1.get(0);
        LinkedList listNode3 = new LinkedList();
        listNode3 = (LinkedList)nodeArrayList2.get(0);
        if(listNode3 != null)
            listNode4.addAll(listNode3);
        PNonvoidType pnonvoidtypeNode1 = new AFullIdentNonvoidType(tfullidentifierNode2, listNode4);
        nodeList.add(pnonvoidtypeNode1);
        return nodeList;
    }

    ArrayList new74()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        TLBracket tlbracketNode2 = (TLBracket)nodeArrayList1.get(0);
        TRBracket trbracketNode3 = (TRBracket)nodeArrayList2.get(0);
        PArrayBrackets parraybracketsNode1 = new AArrayBrackets(tlbracketNode2, trbracketNode3);
        nodeList.add(parraybracketsNode1);
        return nodeList;
    }

    ArrayList new75()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TSemicolon tsemicolonNode2 = (TSemicolon)nodeArrayList1.get(0);
        PMethodBody pmethodbodyNode1 = new AEmptyMethodBody(tsemicolonNode2);
        nodeList.add(pmethodbodyNode1);
        return nodeList;
    }

    ArrayList new76()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode3 = new LinkedList();
        LinkedList listNode4 = new LinkedList();
        LinkedList listNode5 = new LinkedList();
        TLBrace tlbraceNode2 = (TLBrace)nodeArrayList1.get(0);
        TRBrace trbraceNode6 = (TRBrace)nodeArrayList2.get(0);
        PMethodBody pmethodbodyNode1 = new AFullMethodBody(tlbraceNode2, listNode3, listNode4, listNode5, trbraceNode6);
        nodeList.add(pmethodbodyNode1);
        return nodeList;
    }

    ArrayList new77()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode4 = new LinkedList();
        LinkedList listNode5 = new LinkedList();
        LinkedList listNode6 = new LinkedList();
        TLBrace tlbraceNode2 = (TLBrace)nodeArrayList1.get(0);
        LinkedList listNode3 = new LinkedList();
        listNode3 = (LinkedList)nodeArrayList2.get(0);
        if(listNode3 != null)
            listNode4.addAll(listNode3);
        TRBrace trbraceNode7 = (TRBrace)nodeArrayList3.get(0);
        PMethodBody pmethodbodyNode1 = new AFullMethodBody(tlbraceNode2, listNode4, listNode5, listNode6, trbraceNode7);
        nodeList.add(pmethodbodyNode1);
        return nodeList;
    }

    ArrayList new78()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode3 = new LinkedList();
        LinkedList listNode5 = new LinkedList();
        LinkedList listNode6 = new LinkedList();
        TLBrace tlbraceNode2 = (TLBrace)nodeArrayList1.get(0);
        LinkedList listNode4 = new LinkedList();
        listNode4 = (LinkedList)nodeArrayList2.get(0);
        if(listNode4 != null)
            listNode5.addAll(listNode4);
        TRBrace trbraceNode7 = (TRBrace)nodeArrayList3.get(0);
        PMethodBody pmethodbodyNode1 = new AFullMethodBody(tlbraceNode2, listNode3, listNode5, listNode6, trbraceNode7);
        nodeList.add(pmethodbodyNode1);
        return nodeList;
    }

    ArrayList new79()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode4 = new LinkedList();
        LinkedList listNode6 = new LinkedList();
        LinkedList listNode7 = new LinkedList();
        TLBrace tlbraceNode2 = (TLBrace)nodeArrayList1.get(0);
        LinkedList listNode3 = new LinkedList();
        listNode3 = (LinkedList)nodeArrayList2.get(0);
        if(listNode3 != null)
            listNode4.addAll(listNode3);
        LinkedList listNode5 = new LinkedList();
        listNode5 = (LinkedList)nodeArrayList3.get(0);
        if(listNode5 != null)
            listNode6.addAll(listNode5);
        TRBrace trbraceNode8 = (TRBrace)nodeArrayList4.get(0);
        PMethodBody pmethodbodyNode1 = new AFullMethodBody(tlbraceNode2, listNode4, listNode6, listNode7, trbraceNode8);
        nodeList.add(pmethodbodyNode1);
        return nodeList;
    }

    ArrayList new80()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode3 = new LinkedList();
        LinkedList listNode4 = new LinkedList();
        LinkedList listNode6 = new LinkedList();
        TLBrace tlbraceNode2 = (TLBrace)nodeArrayList1.get(0);
        LinkedList listNode5 = new LinkedList();
        listNode5 = (LinkedList)nodeArrayList2.get(0);
        if(listNode5 != null)
            listNode6.addAll(listNode5);
        TRBrace trbraceNode7 = (TRBrace)nodeArrayList3.get(0);
        PMethodBody pmethodbodyNode1 = new AFullMethodBody(tlbraceNode2, listNode3, listNode4, listNode6, trbraceNode7);
        nodeList.add(pmethodbodyNode1);
        return nodeList;
    }

    ArrayList new81()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode4 = new LinkedList();
        LinkedList listNode5 = new LinkedList();
        LinkedList listNode7 = new LinkedList();
        TLBrace tlbraceNode2 = (TLBrace)nodeArrayList1.get(0);
        LinkedList listNode3 = new LinkedList();
        listNode3 = (LinkedList)nodeArrayList2.get(0);
        if(listNode3 != null)
            listNode4.addAll(listNode3);
        LinkedList listNode6 = new LinkedList();
        listNode6 = (LinkedList)nodeArrayList3.get(0);
        if(listNode6 != null)
            listNode7.addAll(listNode6);
        TRBrace trbraceNode8 = (TRBrace)nodeArrayList4.get(0);
        PMethodBody pmethodbodyNode1 = new AFullMethodBody(tlbraceNode2, listNode4, listNode5, listNode7, trbraceNode8);
        nodeList.add(pmethodbodyNode1);
        return nodeList;
    }

    ArrayList new82()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode3 = new LinkedList();
        LinkedList listNode5 = new LinkedList();
        LinkedList listNode7 = new LinkedList();
        TLBrace tlbraceNode2 = (TLBrace)nodeArrayList1.get(0);
        LinkedList listNode4 = new LinkedList();
        listNode4 = (LinkedList)nodeArrayList2.get(0);
        if(listNode4 != null)
            listNode5.addAll(listNode4);
        LinkedList listNode6 = new LinkedList();
        listNode6 = (LinkedList)nodeArrayList3.get(0);
        if(listNode6 != null)
            listNode7.addAll(listNode6);
        TRBrace trbraceNode8 = (TRBrace)nodeArrayList4.get(0);
        PMethodBody pmethodbodyNode1 = new AFullMethodBody(tlbraceNode2, listNode3, listNode5, listNode7, trbraceNode8);
        nodeList.add(pmethodbodyNode1);
        return nodeList;
    }

    ArrayList new83()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList5 = pop();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode4 = new LinkedList();
        LinkedList listNode6 = new LinkedList();
        LinkedList listNode8 = new LinkedList();
        TLBrace tlbraceNode2 = (TLBrace)nodeArrayList1.get(0);
        LinkedList listNode3 = new LinkedList();
        listNode3 = (LinkedList)nodeArrayList2.get(0);
        if(listNode3 != null)
            listNode4.addAll(listNode3);
        LinkedList listNode5 = new LinkedList();
        listNode5 = (LinkedList)nodeArrayList3.get(0);
        if(listNode5 != null)
            listNode6.addAll(listNode5);
        LinkedList listNode7 = new LinkedList();
        listNode7 = (LinkedList)nodeArrayList4.get(0);
        if(listNode7 != null)
            listNode8.addAll(listNode7);
        TRBrace trbraceNode9 = (TRBrace)nodeArrayList5.get(0);
        PMethodBody pmethodbodyNode1 = new AFullMethodBody(tlbraceNode2, listNode4, listNode6, listNode8, trbraceNode9);
        nodeList.add(pmethodbodyNode1);
        return nodeList;
    }

    ArrayList new84()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        PJimpleType pjimpletypeNode2 = (PJimpleType)nodeArrayList1.get(0);
        PLocalNameList plocalnamelistNode3 = (PLocalNameList)nodeArrayList2.get(0);
        TSemicolon tsemicolonNode4 = (TSemicolon)nodeArrayList3.get(0);
        PDeclaration pdeclarationNode1 = new ADeclaration(pjimpletypeNode2, plocalnamelistNode3, tsemicolonNode4);
        nodeList.add(pdeclarationNode1);
        return nodeList;
    }

    ArrayList new85()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TUnknown tunknownNode2 = (TUnknown)nodeArrayList1.get(0);
        PJimpleType pjimpletypeNode1 = new AUnknownJimpleType(tunknownNode2);
        nodeList.add(pjimpletypeNode1);
        return nodeList;
    }

    ArrayList new86()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        PNonvoidType pnonvoidtypeNode2 = (PNonvoidType)nodeArrayList1.get(0);
        PJimpleType pjimpletypeNode1 = new ANonvoidJimpleType(pnonvoidtypeNode2);
        nodeList.add(pjimpletypeNode1);
        return nodeList;
    }

    ArrayList new87()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        PName pnameNode2 = (PName)nodeArrayList1.get(0);
        PLocalName plocalnameNode1 = new ALocalName(pnameNode2);
        nodeList.add(plocalnameNode1);
        return nodeList;
    }

    ArrayList new88()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        PLocalName plocalnameNode2 = (PLocalName)nodeArrayList1.get(0);
        PLocalNameList plocalnamelistNode1 = new ASingleLocalNameList(plocalnameNode2);
        nodeList.add(plocalnamelistNode1);
        return nodeList;
    }

    ArrayList new89()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        PLocalName plocalnameNode2 = (PLocalName)nodeArrayList1.get(0);
        TComma tcommaNode3 = (TComma)nodeArrayList2.get(0);
        PLocalNameList plocalnamelistNode4 = (PLocalNameList)nodeArrayList3.get(0);
        PLocalNameList plocalnamelistNode1 = new AMultiLocalNameList(plocalnameNode2, tcommaNode3, plocalnamelistNode4);
        nodeList.add(plocalnamelistNode1);
        return nodeList;
    }

    ArrayList new90()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        PLabelName plabelnameNode2 = (PLabelName)nodeArrayList1.get(0);
        TColon tcolonNode3 = (TColon)nodeArrayList2.get(0);
        PStatement pstatementNode1 = new ALabelStatement(plabelnameNode2, tcolonNode3);
        nodeList.add(pstatementNode1);
        return nodeList;
    }

    ArrayList new91()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        TBreakpoint tbreakpointNode2 = (TBreakpoint)nodeArrayList1.get(0);
        TSemicolon tsemicolonNode3 = (TSemicolon)nodeArrayList2.get(0);
        PStatement pstatementNode1 = new ABreakpointStatement(tbreakpointNode2, tsemicolonNode3);
        nodeList.add(pstatementNode1);
        return nodeList;
    }

    ArrayList new92()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        TEntermonitor tentermonitorNode2 = (TEntermonitor)nodeArrayList1.get(0);
        PImmediate pimmediateNode3 = (PImmediate)nodeArrayList2.get(0);
        TSemicolon tsemicolonNode4 = (TSemicolon)nodeArrayList3.get(0);
        PStatement pstatementNode1 = new AEntermonitorStatement(tentermonitorNode2, pimmediateNode3, tsemicolonNode4);
        nodeList.add(pstatementNode1);
        return nodeList;
    }

    ArrayList new93()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        TExitmonitor texitmonitorNode2 = (TExitmonitor)nodeArrayList1.get(0);
        PImmediate pimmediateNode3 = (PImmediate)nodeArrayList2.get(0);
        TSemicolon tsemicolonNode4 = (TSemicolon)nodeArrayList3.get(0);
        PStatement pstatementNode1 = new AExitmonitorStatement(texitmonitorNode2, pimmediateNode3, tsemicolonNode4);
        nodeList.add(pstatementNode1);
        return nodeList;
    }

    ArrayList new94()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList8 = pop();
        ArrayList nodeArrayList7 = pop();
        ArrayList nodeArrayList6 = pop();
        ArrayList nodeArrayList5 = pop();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode8 = new LinkedList();
        TTableswitch ttableswitchNode2 = (TTableswitch)nodeArrayList1.get(0);
        TLParen tlparenNode3 = (TLParen)nodeArrayList2.get(0);
        PImmediate pimmediateNode4 = (PImmediate)nodeArrayList3.get(0);
        TRParen trparenNode5 = (TRParen)nodeArrayList4.get(0);
        TLBrace tlbraceNode6 = (TLBrace)nodeArrayList5.get(0);
        LinkedList listNode7 = new LinkedList();
        listNode7 = (LinkedList)nodeArrayList6.get(0);
        if(listNode7 != null)
            listNode8.addAll(listNode7);
        TRBrace trbraceNode9 = (TRBrace)nodeArrayList7.get(0);
        TSemicolon tsemicolonNode10 = (TSemicolon)nodeArrayList8.get(0);
        PStatement pstatementNode1 = new ATableswitchStatement(ttableswitchNode2, tlparenNode3, pimmediateNode4, trparenNode5, tlbraceNode6, listNode8, trbraceNode9, tsemicolonNode10);
        nodeList.add(pstatementNode1);
        return nodeList;
    }

    ArrayList new95()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList8 = pop();
        ArrayList nodeArrayList7 = pop();
        ArrayList nodeArrayList6 = pop();
        ArrayList nodeArrayList5 = pop();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode8 = new LinkedList();
        TLookupswitch tlookupswitchNode2 = (TLookupswitch)nodeArrayList1.get(0);
        TLParen tlparenNode3 = (TLParen)nodeArrayList2.get(0);
        PImmediate pimmediateNode4 = (PImmediate)nodeArrayList3.get(0);
        TRParen trparenNode5 = (TRParen)nodeArrayList4.get(0);
        TLBrace tlbraceNode6 = (TLBrace)nodeArrayList5.get(0);
        LinkedList listNode7 = new LinkedList();
        listNode7 = (LinkedList)nodeArrayList6.get(0);
        if(listNode7 != null)
            listNode8.addAll(listNode7);
        TRBrace trbraceNode9 = (TRBrace)nodeArrayList7.get(0);
        TSemicolon tsemicolonNode10 = (TSemicolon)nodeArrayList8.get(0);
        PStatement pstatementNode1 = new ALookupswitchStatement(tlookupswitchNode2, tlparenNode3, pimmediateNode4, trparenNode5, tlbraceNode6, listNode8, trbraceNode9, tsemicolonNode10);
        nodeList.add(pstatementNode1);
        return nodeList;
    }

    ArrayList new96()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList5 = pop();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        PLocalName plocalnameNode2 = (PLocalName)nodeArrayList1.get(0);
        TColonEquals tcolonequalsNode3 = (TColonEquals)nodeArrayList2.get(0);
        TAtIdentifier tatidentifierNode4 = (TAtIdentifier)nodeArrayList3.get(0);
        PType ptypeNode5 = (PType)nodeArrayList4.get(0);
        TSemicolon tsemicolonNode6 = (TSemicolon)nodeArrayList5.get(0);
        PStatement pstatementNode1 = new AIdentityStatement(plocalnameNode2, tcolonequalsNode3, tatidentifierNode4, ptypeNode5, tsemicolonNode6);
        nodeList.add(pstatementNode1);
        return nodeList;
    }

    ArrayList new97()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        PLocalName plocalnameNode2 = (PLocalName)nodeArrayList1.get(0);
        TColonEquals tcolonequalsNode3 = (TColonEquals)nodeArrayList2.get(0);
        TAtIdentifier tatidentifierNode4 = (TAtIdentifier)nodeArrayList3.get(0);
        TSemicolon tsemicolonNode5 = (TSemicolon)nodeArrayList4.get(0);
        PStatement pstatementNode1 = new AIdentityNoTypeStatement(plocalnameNode2, tcolonequalsNode3, tatidentifierNode4, tsemicolonNode5);
        nodeList.add(pstatementNode1);
        return nodeList;
    }

    ArrayList new98()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        PVariable pvariableNode2 = (PVariable)nodeArrayList1.get(0);
        TEquals tequalsNode3 = (TEquals)nodeArrayList2.get(0);
        PExpression pexpressionNode4 = (PExpression)nodeArrayList3.get(0);
        TSemicolon tsemicolonNode5 = (TSemicolon)nodeArrayList4.get(0);
        PStatement pstatementNode1 = new AAssignStatement(pvariableNode2, tequalsNode3, pexpressionNode4, tsemicolonNode5);
        nodeList.add(pstatementNode1);
        return nodeList;
    }

    ArrayList new99()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        TIf tifNode2 = (TIf)nodeArrayList1.get(0);
        PBoolExpr pboolexprNode3 = (PBoolExpr)nodeArrayList2.get(0);
        PGotoStmt pgotostmtNode4 = (PGotoStmt)nodeArrayList3.get(0);
        PStatement pstatementNode1 = new AIfStatement(tifNode2, pboolexprNode3, pgotostmtNode4);
        nodeList.add(pstatementNode1);
        return nodeList;
    }

    ArrayList new100()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        PGotoStmt pgotostmtNode2 = (PGotoStmt)nodeArrayList1.get(0);
        PStatement pstatementNode1 = new AGotoStatement(pgotostmtNode2);
        nodeList.add(pstatementNode1);
        return nodeList;
    }

    ArrayList new101()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        TNop tnopNode2 = (TNop)nodeArrayList1.get(0);
        TSemicolon tsemicolonNode3 = (TSemicolon)nodeArrayList2.get(0);
        PStatement pstatementNode1 = new ANopStatement(tnopNode2, tsemicolonNode3);
        nodeList.add(pstatementNode1);
        return nodeList;
    }

    ArrayList new102()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        Object nullNode3 = null;
        TRet tretNode2 = (TRet)nodeArrayList1.get(0);
        TSemicolon tsemicolonNode4 = (TSemicolon)nodeArrayList2.get(0);
        PStatement pstatementNode1 = new ARetStatement(tretNode2, null, tsemicolonNode4);
        nodeList.add(pstatementNode1);
        return nodeList;
    }

    ArrayList new103()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        TRet tretNode2 = (TRet)nodeArrayList1.get(0);
        PImmediate pimmediateNode3 = (PImmediate)nodeArrayList2.get(0);
        TSemicolon tsemicolonNode4 = (TSemicolon)nodeArrayList3.get(0);
        PStatement pstatementNode1 = new ARetStatement(tretNode2, pimmediateNode3, tsemicolonNode4);
        nodeList.add(pstatementNode1);
        return nodeList;
    }

    ArrayList new104()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        Object nullNode3 = null;
        TReturn treturnNode2 = (TReturn)nodeArrayList1.get(0);
        TSemicolon tsemicolonNode4 = (TSemicolon)nodeArrayList2.get(0);
        PStatement pstatementNode1 = new AReturnStatement(treturnNode2, null, tsemicolonNode4);
        nodeList.add(pstatementNode1);
        return nodeList;
    }

    ArrayList new105()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        TReturn treturnNode2 = (TReturn)nodeArrayList1.get(0);
        PImmediate pimmediateNode3 = (PImmediate)nodeArrayList2.get(0);
        TSemicolon tsemicolonNode4 = (TSemicolon)nodeArrayList3.get(0);
        PStatement pstatementNode1 = new AReturnStatement(treturnNode2, pimmediateNode3, tsemicolonNode4);
        nodeList.add(pstatementNode1);
        return nodeList;
    }

    ArrayList new106()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        TThrow tthrowNode2 = (TThrow)nodeArrayList1.get(0);
        PImmediate pimmediateNode3 = (PImmediate)nodeArrayList2.get(0);
        TSemicolon tsemicolonNode4 = (TSemicolon)nodeArrayList3.get(0);
        PStatement pstatementNode1 = new AThrowStatement(tthrowNode2, pimmediateNode3, tsemicolonNode4);
        nodeList.add(pstatementNode1);
        return nodeList;
    }

    ArrayList new107()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        PInvokeExpr pinvokeexprNode2 = (PInvokeExpr)nodeArrayList1.get(0);
        TSemicolon tsemicolonNode3 = (TSemicolon)nodeArrayList2.get(0);
        PStatement pstatementNode1 = new AInvokeStatement(pinvokeexprNode2, tsemicolonNode3);
        nodeList.add(pstatementNode1);
        return nodeList;
    }

    ArrayList new108()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TIdentifier tidentifierNode2 = (TIdentifier)nodeArrayList1.get(0);
        PLabelName plabelnameNode1 = new ALabelName(tidentifierNode2);
        nodeList.add(plabelnameNode1);
        return nodeList;
    }

    ArrayList new109()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        PCaseLabel pcaselabelNode2 = (PCaseLabel)nodeArrayList1.get(0);
        TColon tcolonNode3 = (TColon)nodeArrayList2.get(0);
        PGotoStmt pgotostmtNode4 = (PGotoStmt)nodeArrayList3.get(0);
        PCaseStmt pcasestmtNode1 = new ACaseStmt(pcaselabelNode2, tcolonNode3, pgotostmtNode4);
        nodeList.add(pcasestmtNode1);
        return nodeList;
    }

    ArrayList new110()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        Object nullNode3 = null;
        TCase tcaseNode2 = (TCase)nodeArrayList1.get(0);
        TIntegerConstant tintegerconstantNode4 = (TIntegerConstant)nodeArrayList2.get(0);
        PCaseLabel pcaselabelNode1 = new AConstantCaseLabel(tcaseNode2, null, tintegerconstantNode4);
        nodeList.add(pcaselabelNode1);
        return nodeList;
    }

    ArrayList new111()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        TCase tcaseNode2 = (TCase)nodeArrayList1.get(0);
        TMinus tminusNode3 = (TMinus)nodeArrayList2.get(0);
        TIntegerConstant tintegerconstantNode4 = (TIntegerConstant)nodeArrayList3.get(0);
        PCaseLabel pcaselabelNode1 = new AConstantCaseLabel(tcaseNode2, tminusNode3, tintegerconstantNode4);
        nodeList.add(pcaselabelNode1);
        return nodeList;
    }

    ArrayList new112()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TDefault tdefaultNode2 = (TDefault)nodeArrayList1.get(0);
        PCaseLabel pcaselabelNode1 = new ADefaultCaseLabel(tdefaultNode2);
        nodeList.add(pcaselabelNode1);
        return nodeList;
    }

    ArrayList new113()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        TGoto tgotoNode2 = (TGoto)nodeArrayList1.get(0);
        PLabelName plabelnameNode3 = (PLabelName)nodeArrayList2.get(0);
        TSemicolon tsemicolonNode4 = (TSemicolon)nodeArrayList3.get(0);
        PGotoStmt pgotostmtNode1 = new AGotoStmt(tgotoNode2, plabelnameNode3, tsemicolonNode4);
        nodeList.add(pgotostmtNode1);
        return nodeList;
    }

    ArrayList new114()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList9 = pop();
        ArrayList nodeArrayList8 = pop();
        ArrayList nodeArrayList7 = pop();
        ArrayList nodeArrayList6 = pop();
        ArrayList nodeArrayList5 = pop();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        TCatch tcatchNode2 = (TCatch)nodeArrayList1.get(0);
        PClassName pclassnameNode3 = (PClassName)nodeArrayList2.get(0);
        TFrom tfromNode4 = (TFrom)nodeArrayList3.get(0);
        PLabelName plabelnameNode5 = (PLabelName)nodeArrayList4.get(0);
        TTo ttoNode6 = (TTo)nodeArrayList5.get(0);
        PLabelName plabelnameNode7 = (PLabelName)nodeArrayList6.get(0);
        TWith twithNode8 = (TWith)nodeArrayList7.get(0);
        PLabelName plabelnameNode9 = (PLabelName)nodeArrayList8.get(0);
        TSemicolon tsemicolonNode10 = (TSemicolon)nodeArrayList9.get(0);
        PCatchClause pcatchclauseNode1 = new ACatchClause(tcatchNode2, pclassnameNode3, tfromNode4, plabelnameNode5, ttoNode6, plabelnameNode7, twithNode8, plabelnameNode9, tsemicolonNode10);
        nodeList.add(pcatchclauseNode1);
        return nodeList;
    }

    ArrayList new115()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        PNewExpr pnewexprNode2 = (PNewExpr)nodeArrayList1.get(0);
        PExpression pexpressionNode1 = new ANewExpression(pnewexprNode2);
        nodeList.add(pexpressionNode1);
        return nodeList;
    }

    ArrayList new116()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        TLParen tlparenNode2 = (TLParen)nodeArrayList1.get(0);
        PNonvoidType pnonvoidtypeNode3 = (PNonvoidType)nodeArrayList2.get(0);
        TRParen trparenNode4 = (TRParen)nodeArrayList3.get(0);
        PImmediate pimmediateNode5 = (PImmediate)nodeArrayList4.get(0);
        PExpression pexpressionNode1 = new ACastExpression(tlparenNode2, pnonvoidtypeNode3, trparenNode4, pimmediateNode5);
        nodeList.add(pexpressionNode1);
        return nodeList;
    }

    ArrayList new117()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        PImmediate pimmediateNode2 = (PImmediate)nodeArrayList1.get(0);
        TInstanceof tinstanceofNode3 = (TInstanceof)nodeArrayList2.get(0);
        PNonvoidType pnonvoidtypeNode4 = (PNonvoidType)nodeArrayList3.get(0);
        PExpression pexpressionNode1 = new AInstanceofExpression(pimmediateNode2, tinstanceofNode3, pnonvoidtypeNode4);
        nodeList.add(pexpressionNode1);
        return nodeList;
    }

    ArrayList new118()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        PInvokeExpr pinvokeexprNode2 = (PInvokeExpr)nodeArrayList1.get(0);
        PExpression pexpressionNode1 = new AInvokeExpression(pinvokeexprNode2);
        nodeList.add(pexpressionNode1);
        return nodeList;
    }

    ArrayList new119()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        PReference preferenceNode2 = (PReference)nodeArrayList1.get(0);
        PExpression pexpressionNode1 = new AReferenceExpression(preferenceNode2);
        nodeList.add(pexpressionNode1);
        return nodeList;
    }

    ArrayList new120()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        PBinopExpr pbinopexprNode2 = (PBinopExpr)nodeArrayList1.get(0);
        PExpression pexpressionNode1 = new ABinopExpression(pbinopexprNode2);
        nodeList.add(pexpressionNode1);
        return nodeList;
    }

    ArrayList new121()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        PUnopExpr punopexprNode2 = (PUnopExpr)nodeArrayList1.get(0);
        PExpression pexpressionNode1 = new AUnopExpression(punopexprNode2);
        nodeList.add(pexpressionNode1);
        return nodeList;
    }

    ArrayList new122()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        PImmediate pimmediateNode2 = (PImmediate)nodeArrayList1.get(0);
        PExpression pexpressionNode1 = new AImmediateExpression(pimmediateNode2);
        nodeList.add(pexpressionNode1);
        return nodeList;
    }

    ArrayList new123()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        TNew tnewNode2 = (TNew)nodeArrayList1.get(0);
        PBaseType pbasetypeNode3 = (PBaseType)nodeArrayList2.get(0);
        PNewExpr pnewexprNode1 = new ASimpleNewExpr(tnewNode2, pbasetypeNode3);
        nodeList.add(pnewexprNode1);
        return nodeList;
    }

    ArrayList new124()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList5 = pop();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        TNewarray tnewarrayNode2 = (TNewarray)nodeArrayList1.get(0);
        TLParen tlparenNode3 = (TLParen)nodeArrayList2.get(0);
        PNonvoidType pnonvoidtypeNode4 = (PNonvoidType)nodeArrayList3.get(0);
        TRParen trparenNode5 = (TRParen)nodeArrayList4.get(0);
        PFixedArrayDescriptor pfixedarraydescriptorNode6 = (PFixedArrayDescriptor)nodeArrayList5.get(0);
        PNewExpr pnewexprNode1 = new AArrayNewExpr(tnewarrayNode2, tlparenNode3, pnonvoidtypeNode4, trparenNode5, pfixedarraydescriptorNode6);
        nodeList.add(pnewexprNode1);
        return nodeList;
    }

    ArrayList new125()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList5 = pop();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode7 = new LinkedList();
        TNewmultiarray tnewmultiarrayNode2 = (TNewmultiarray)nodeArrayList1.get(0);
        TLParen tlparenNode3 = (TLParen)nodeArrayList2.get(0);
        PBaseType pbasetypeNode4 = (PBaseType)nodeArrayList3.get(0);
        TRParen trparenNode5 = (TRParen)nodeArrayList4.get(0);
        LinkedList listNode6 = new LinkedList();
        listNode6 = (LinkedList)nodeArrayList5.get(0);
        if(listNode6 != null)
            listNode7.addAll(listNode6);
        PNewExpr pnewexprNode1 = new AMultiNewExpr(tnewmultiarrayNode2, tlparenNode3, pbasetypeNode4, trparenNode5, listNode7);
        nodeList.add(pnewexprNode1);
        return nodeList;
    }

    ArrayList new126()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        Object nullNode3 = null;
        TLBracket tlbracketNode2 = (TLBracket)nodeArrayList1.get(0);
        TRBracket trbracketNode4 = (TRBracket)nodeArrayList2.get(0);
        PArrayDescriptor parraydescriptorNode1 = new AArrayDescriptor(tlbracketNode2, null, trbracketNode4);
        nodeList.add(parraydescriptorNode1);
        return nodeList;
    }

    ArrayList new127()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        TLBracket tlbracketNode2 = (TLBracket)nodeArrayList1.get(0);
        PImmediate pimmediateNode3 = (PImmediate)nodeArrayList2.get(0);
        TRBracket trbracketNode4 = (TRBracket)nodeArrayList3.get(0);
        PArrayDescriptor parraydescriptorNode1 = new AArrayDescriptor(tlbracketNode2, pimmediateNode3, trbracketNode4);
        nodeList.add(parraydescriptorNode1);
        return nodeList;
    }

    ArrayList new128()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        PReference preferenceNode2 = (PReference)nodeArrayList1.get(0);
        PVariable pvariableNode1 = new AReferenceVariable(preferenceNode2);
        nodeList.add(pvariableNode1);
        return nodeList;
    }

    ArrayList new129()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        PLocalName plocalnameNode2 = (PLocalName)nodeArrayList1.get(0);
        PVariable pvariableNode1 = new ALocalVariable(plocalnameNode2);
        nodeList.add(pvariableNode1);
        return nodeList;
    }

    ArrayList new130()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        PBinopExpr pbinopexprNode2 = (PBinopExpr)nodeArrayList1.get(0);
        PBoolExpr pboolexprNode1 = new ABinopBoolExpr(pbinopexprNode2);
        nodeList.add(pboolexprNode1);
        return nodeList;
    }

    ArrayList new131()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        PUnopExpr punopexprNode2 = (PUnopExpr)nodeArrayList1.get(0);
        PBoolExpr pboolexprNode1 = new AUnopBoolExpr(punopexprNode2);
        nodeList.add(pboolexprNode1);
        return nodeList;
    }

    ArrayList new132()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList6 = pop();
        ArrayList nodeArrayList5 = pop();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        Object nullNode7 = null;
        PNonstaticInvoke pnonstaticinvokeNode2 = (PNonstaticInvoke)nodeArrayList1.get(0);
        PLocalName plocalnameNode3 = (PLocalName)nodeArrayList2.get(0);
        TDot tdotNode4 = (TDot)nodeArrayList3.get(0);
        PMethodSignature pmethodsignatureNode5 = (PMethodSignature)nodeArrayList4.get(0);
        TLParen tlparenNode6 = (TLParen)nodeArrayList5.get(0);
        TRParen trparenNode8 = (TRParen)nodeArrayList6.get(0);
        PInvokeExpr pinvokeexprNode1 = new ANonstaticInvokeExpr(pnonstaticinvokeNode2, plocalnameNode3, tdotNode4, pmethodsignatureNode5, tlparenNode6, null, trparenNode8);
        nodeList.add(pinvokeexprNode1);
        return nodeList;
    }

    ArrayList new133()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList7 = pop();
        ArrayList nodeArrayList6 = pop();
        ArrayList nodeArrayList5 = pop();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        PNonstaticInvoke pnonstaticinvokeNode2 = (PNonstaticInvoke)nodeArrayList1.get(0);
        PLocalName plocalnameNode3 = (PLocalName)nodeArrayList2.get(0);
        TDot tdotNode4 = (TDot)nodeArrayList3.get(0);
        PMethodSignature pmethodsignatureNode5 = (PMethodSignature)nodeArrayList4.get(0);
        TLParen tlparenNode6 = (TLParen)nodeArrayList5.get(0);
        PArgList parglistNode7 = (PArgList)nodeArrayList6.get(0);
        TRParen trparenNode8 = (TRParen)nodeArrayList7.get(0);
        PInvokeExpr pinvokeexprNode1 = new ANonstaticInvokeExpr(pnonstaticinvokeNode2, plocalnameNode3, tdotNode4, pmethodsignatureNode5, tlparenNode6, parglistNode7, trparenNode8);
        nodeList.add(pinvokeexprNode1);
        return nodeList;
    }

    ArrayList new134()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        Object nullNode5 = null;
        TStaticinvoke tstaticinvokeNode2 = (TStaticinvoke)nodeArrayList1.get(0);
        PMethodSignature pmethodsignatureNode3 = (PMethodSignature)nodeArrayList2.get(0);
        TLParen tlparenNode4 = (TLParen)nodeArrayList3.get(0);
        TRParen trparenNode6 = (TRParen)nodeArrayList4.get(0);
        PInvokeExpr pinvokeexprNode1 = new AStaticInvokeExpr(tstaticinvokeNode2, pmethodsignatureNode3, tlparenNode4, null, trparenNode6);
        nodeList.add(pinvokeexprNode1);
        return nodeList;
    }

    ArrayList new135()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList5 = pop();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        TStaticinvoke tstaticinvokeNode2 = (TStaticinvoke)nodeArrayList1.get(0);
        PMethodSignature pmethodsignatureNode3 = (PMethodSignature)nodeArrayList2.get(0);
        TLParen tlparenNode4 = (TLParen)nodeArrayList3.get(0);
        PArgList parglistNode5 = (PArgList)nodeArrayList4.get(0);
        TRParen trparenNode6 = (TRParen)nodeArrayList5.get(0);
        PInvokeExpr pinvokeexprNode1 = new AStaticInvokeExpr(tstaticinvokeNode2, pmethodsignatureNode3, tlparenNode4, parglistNode5, trparenNode6);
        nodeList.add(pinvokeexprNode1);
        return nodeList;
    }

    ArrayList new136()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList8 = pop();
        ArrayList nodeArrayList7 = pop();
        ArrayList nodeArrayList6 = pop();
        ArrayList nodeArrayList5 = pop();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        Object nullNode6 = null;
        Object nullNode10 = null;
        TDynamicinvoke tdynamicinvokeNode2 = (TDynamicinvoke)nodeArrayList1.get(0);
        TStringConstant tstringconstantNode3 = (TStringConstant)nodeArrayList2.get(0);
        PUnnamedMethodSignature punnamedmethodsignatureNode4 = (PUnnamedMethodSignature)nodeArrayList3.get(0);
        TLParen tlparenNode5 = (TLParen)nodeArrayList4.get(0);
        TRParen trparenNode7 = (TRParen)nodeArrayList5.get(0);
        PMethodSignature pmethodsignatureNode8 = (PMethodSignature)nodeArrayList6.get(0);
        TLParen tlparenNode9 = (TLParen)nodeArrayList7.get(0);
        TRParen trparenNode11 = (TRParen)nodeArrayList8.get(0);
        PInvokeExpr pinvokeexprNode1 = new ADynamicInvokeExpr(tdynamicinvokeNode2, tstringconstantNode3, punnamedmethodsignatureNode4, tlparenNode5, null, trparenNode7, pmethodsignatureNode8, tlparenNode9, null, trparenNode11);
        nodeList.add(pinvokeexprNode1);
        return nodeList;
    }

    ArrayList new137()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList9 = pop();
        ArrayList nodeArrayList8 = pop();
        ArrayList nodeArrayList7 = pop();
        ArrayList nodeArrayList6 = pop();
        ArrayList nodeArrayList5 = pop();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        Object nullNode10 = null;
        TDynamicinvoke tdynamicinvokeNode2 = (TDynamicinvoke)nodeArrayList1.get(0);
        TStringConstant tstringconstantNode3 = (TStringConstant)nodeArrayList2.get(0);
        PUnnamedMethodSignature punnamedmethodsignatureNode4 = (PUnnamedMethodSignature)nodeArrayList3.get(0);
        TLParen tlparenNode5 = (TLParen)nodeArrayList4.get(0);
        PArgList parglistNode6 = (PArgList)nodeArrayList5.get(0);
        TRParen trparenNode7 = (TRParen)nodeArrayList6.get(0);
        PMethodSignature pmethodsignatureNode8 = (PMethodSignature)nodeArrayList7.get(0);
        TLParen tlparenNode9 = (TLParen)nodeArrayList8.get(0);
        TRParen trparenNode11 = (TRParen)nodeArrayList9.get(0);
        PInvokeExpr pinvokeexprNode1 = new ADynamicInvokeExpr(tdynamicinvokeNode2, tstringconstantNode3, punnamedmethodsignatureNode4, tlparenNode5, parglistNode6, trparenNode7, pmethodsignatureNode8, tlparenNode9, null, trparenNode11);
        nodeList.add(pinvokeexprNode1);
        return nodeList;
    }

    ArrayList new138()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList9 = pop();
        ArrayList nodeArrayList8 = pop();
        ArrayList nodeArrayList7 = pop();
        ArrayList nodeArrayList6 = pop();
        ArrayList nodeArrayList5 = pop();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        Object nullNode6 = null;
        TDynamicinvoke tdynamicinvokeNode2 = (TDynamicinvoke)nodeArrayList1.get(0);
        TStringConstant tstringconstantNode3 = (TStringConstant)nodeArrayList2.get(0);
        PUnnamedMethodSignature punnamedmethodsignatureNode4 = (PUnnamedMethodSignature)nodeArrayList3.get(0);
        TLParen tlparenNode5 = (TLParen)nodeArrayList4.get(0);
        TRParen trparenNode7 = (TRParen)nodeArrayList5.get(0);
        PMethodSignature pmethodsignatureNode8 = (PMethodSignature)nodeArrayList6.get(0);
        TLParen tlparenNode9 = (TLParen)nodeArrayList7.get(0);
        PArgList parglistNode10 = (PArgList)nodeArrayList8.get(0);
        TRParen trparenNode11 = (TRParen)nodeArrayList9.get(0);
        PInvokeExpr pinvokeexprNode1 = new ADynamicInvokeExpr(tdynamicinvokeNode2, tstringconstantNode3, punnamedmethodsignatureNode4, tlparenNode5, null, trparenNode7, pmethodsignatureNode8, tlparenNode9, parglistNode10, trparenNode11);
        nodeList.add(pinvokeexprNode1);
        return nodeList;
    }

    ArrayList new139()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList10 = pop();
        ArrayList nodeArrayList9 = pop();
        ArrayList nodeArrayList8 = pop();
        ArrayList nodeArrayList7 = pop();
        ArrayList nodeArrayList6 = pop();
        ArrayList nodeArrayList5 = pop();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        TDynamicinvoke tdynamicinvokeNode2 = (TDynamicinvoke)nodeArrayList1.get(0);
        TStringConstant tstringconstantNode3 = (TStringConstant)nodeArrayList2.get(0);
        PUnnamedMethodSignature punnamedmethodsignatureNode4 = (PUnnamedMethodSignature)nodeArrayList3.get(0);
        TLParen tlparenNode5 = (TLParen)nodeArrayList4.get(0);
        PArgList parglistNode6 = (PArgList)nodeArrayList5.get(0);
        TRParen trparenNode7 = (TRParen)nodeArrayList6.get(0);
        PMethodSignature pmethodsignatureNode8 = (PMethodSignature)nodeArrayList7.get(0);
        TLParen tlparenNode9 = (TLParen)nodeArrayList8.get(0);
        PArgList parglistNode10 = (PArgList)nodeArrayList9.get(0);
        TRParen trparenNode11 = (TRParen)nodeArrayList10.get(0);
        PInvokeExpr pinvokeexprNode1 = new ADynamicInvokeExpr(tdynamicinvokeNode2, tstringconstantNode3, punnamedmethodsignatureNode4, tlparenNode5, parglistNode6, trparenNode7, pmethodsignatureNode8, tlparenNode9, parglistNode10, trparenNode11);
        nodeList.add(pinvokeexprNode1);
        return nodeList;
    }

    ArrayList new140()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        PImmediate pimmediateNode2 = (PImmediate)nodeArrayList1.get(0);
        PBinop pbinopNode3 = (PBinop)nodeArrayList2.get(0);
        PImmediate pimmediateNode4 = (PImmediate)nodeArrayList3.get(0);
        PBinopExpr pbinopexprNode1 = new ABinopExpr(pimmediateNode2, pbinopNode3, pimmediateNode4);
        nodeList.add(pbinopexprNode1);
        return nodeList;
    }

    ArrayList new141()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        PUnop punopNode2 = (PUnop)nodeArrayList1.get(0);
        PImmediate pimmediateNode3 = (PImmediate)nodeArrayList2.get(0);
        PUnopExpr punopexprNode1 = new AUnopExpr(punopNode2, pimmediateNode3);
        nodeList.add(punopexprNode1);
        return nodeList;
    }

    ArrayList new142()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TSpecialinvoke tspecialinvokeNode2 = (TSpecialinvoke)nodeArrayList1.get(0);
        PNonstaticInvoke pnonstaticinvokeNode1 = new ASpecialNonstaticInvoke(tspecialinvokeNode2);
        nodeList.add(pnonstaticinvokeNode1);
        return nodeList;
    }

    ArrayList new143()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TVirtualinvoke tvirtualinvokeNode2 = (TVirtualinvoke)nodeArrayList1.get(0);
        PNonstaticInvoke pnonstaticinvokeNode1 = new AVirtualNonstaticInvoke(tvirtualinvokeNode2);
        nodeList.add(pnonstaticinvokeNode1);
        return nodeList;
    }

    ArrayList new144()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TInterfaceinvoke tinterfaceinvokeNode2 = (TInterfaceinvoke)nodeArrayList1.get(0);
        PNonstaticInvoke pnonstaticinvokeNode1 = new AInterfaceNonstaticInvoke(tinterfaceinvokeNode2);
        nodeList.add(pnonstaticinvokeNode1);
        return nodeList;
    }

    ArrayList new145()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList5 = pop();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        Object nullNode5 = null;
        TCmplt tcmpltNode2 = (TCmplt)nodeArrayList1.get(0);
        PType ptypeNode3 = (PType)nodeArrayList2.get(0);
        TLParen tlparenNode4 = (TLParen)nodeArrayList3.get(0);
        TRParen trparenNode6 = (TRParen)nodeArrayList4.get(0);
        TCmpgt tcmpgtNode7 = (TCmpgt)nodeArrayList5.get(0);
        PUnnamedMethodSignature punnamedmethodsignatureNode1 = new AUnnamedMethodSignature(tcmpltNode2, ptypeNode3, tlparenNode4, null, trparenNode6, tcmpgtNode7);
        nodeList.add(punnamedmethodsignatureNode1);
        return nodeList;
    }

    ArrayList new146()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList6 = pop();
        ArrayList nodeArrayList5 = pop();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        TCmplt tcmpltNode2 = (TCmplt)nodeArrayList1.get(0);
        PType ptypeNode3 = (PType)nodeArrayList2.get(0);
        TLParen tlparenNode4 = (TLParen)nodeArrayList3.get(0);
        PParameterList pparameterlistNode5 = (PParameterList)nodeArrayList4.get(0);
        TRParen trparenNode6 = (TRParen)nodeArrayList5.get(0);
        TCmpgt tcmpgtNode7 = (TCmpgt)nodeArrayList6.get(0);
        PUnnamedMethodSignature punnamedmethodsignatureNode1 = new AUnnamedMethodSignature(tcmpltNode2, ptypeNode3, tlparenNode4, pparameterlistNode5, trparenNode6, tcmpgtNode7);
        nodeList.add(punnamedmethodsignatureNode1);
        return nodeList;
    }

    ArrayList new147()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList8 = pop();
        ArrayList nodeArrayList7 = pop();
        ArrayList nodeArrayList6 = pop();
        ArrayList nodeArrayList5 = pop();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        Object nullNode8 = null;
        TCmplt tcmpltNode2 = (TCmplt)nodeArrayList1.get(0);
        PClassName pclassnameNode3 = (PClassName)nodeArrayList2.get(0);
        TColon tcolonNode4 = (TColon)nodeArrayList3.get(0);
        PType ptypeNode5 = (PType)nodeArrayList4.get(0);
        PName pnameNode6 = (PName)nodeArrayList5.get(0);
        TLParen tlparenNode7 = (TLParen)nodeArrayList6.get(0);
        TRParen trparenNode9 = (TRParen)nodeArrayList7.get(0);
        TCmpgt tcmpgtNode10 = (TCmpgt)nodeArrayList8.get(0);
        PMethodSignature pmethodsignatureNode1 = new AMethodSignature(tcmpltNode2, pclassnameNode3, tcolonNode4, ptypeNode5, pnameNode6, tlparenNode7, null, trparenNode9, tcmpgtNode10);
        nodeList.add(pmethodsignatureNode1);
        return nodeList;
    }

    ArrayList new148()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList9 = pop();
        ArrayList nodeArrayList8 = pop();
        ArrayList nodeArrayList7 = pop();
        ArrayList nodeArrayList6 = pop();
        ArrayList nodeArrayList5 = pop();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        TCmplt tcmpltNode2 = (TCmplt)nodeArrayList1.get(0);
        PClassName pclassnameNode3 = (PClassName)nodeArrayList2.get(0);
        TColon tcolonNode4 = (TColon)nodeArrayList3.get(0);
        PType ptypeNode5 = (PType)nodeArrayList4.get(0);
        PName pnameNode6 = (PName)nodeArrayList5.get(0);
        TLParen tlparenNode7 = (TLParen)nodeArrayList6.get(0);
        PParameterList pparameterlistNode8 = (PParameterList)nodeArrayList7.get(0);
        TRParen trparenNode9 = (TRParen)nodeArrayList8.get(0);
        TCmpgt tcmpgtNode10 = (TCmpgt)nodeArrayList9.get(0);
        PMethodSignature pmethodsignatureNode1 = new AMethodSignature(tcmpltNode2, pclassnameNode3, tcolonNode4, ptypeNode5, pnameNode6, tlparenNode7, pparameterlistNode8, trparenNode9, tcmpgtNode10);
        nodeList.add(pmethodsignatureNode1);
        return nodeList;
    }

    ArrayList new149()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        PArrayRef parrayrefNode2 = (PArrayRef)nodeArrayList1.get(0);
        PReference preferenceNode1 = new AArrayReference(parrayrefNode2);
        nodeList.add(preferenceNode1);
        return nodeList;
    }

    ArrayList new150()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        PFieldRef pfieldrefNode2 = (PFieldRef)nodeArrayList1.get(0);
        PReference preferenceNode1 = new AFieldReference(pfieldrefNode2);
        nodeList.add(preferenceNode1);
        return nodeList;
    }

    ArrayList new151()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        TIdentifier tidentifierNode2 = (TIdentifier)nodeArrayList1.get(0);
        PFixedArrayDescriptor pfixedarraydescriptorNode3 = (PFixedArrayDescriptor)nodeArrayList2.get(0);
        PArrayRef parrayrefNode1 = new AIdentArrayRef(tidentifierNode2, pfixedarraydescriptorNode3);
        nodeList.add(parrayrefNode1);
        return nodeList;
    }

    ArrayList new152()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        TQuotedName tquotednameNode2 = (TQuotedName)nodeArrayList1.get(0);
        PFixedArrayDescriptor pfixedarraydescriptorNode3 = (PFixedArrayDescriptor)nodeArrayList2.get(0);
        PArrayRef parrayrefNode1 = new AQuotedArrayRef(tquotednameNode2, pfixedarraydescriptorNode3);
        nodeList.add(parrayrefNode1);
        return nodeList;
    }

    ArrayList new153()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        PLocalName plocalnameNode2 = (PLocalName)nodeArrayList1.get(0);
        TDot tdotNode3 = (TDot)nodeArrayList2.get(0);
        PFieldSignature pfieldsignatureNode4 = (PFieldSignature)nodeArrayList3.get(0);
        PFieldRef pfieldrefNode1 = new ALocalFieldRef(plocalnameNode2, tdotNode3, pfieldsignatureNode4);
        nodeList.add(pfieldrefNode1);
        return nodeList;
    }

    ArrayList new154()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        PFieldSignature pfieldsignatureNode2 = (PFieldSignature)nodeArrayList1.get(0);
        PFieldRef pfieldrefNode1 = new ASigFieldRef(pfieldsignatureNode2);
        nodeList.add(pfieldrefNode1);
        return nodeList;
    }

    ArrayList new155()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList6 = pop();
        ArrayList nodeArrayList5 = pop();
        ArrayList nodeArrayList4 = pop();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        TCmplt tcmpltNode2 = (TCmplt)nodeArrayList1.get(0);
        PClassName pclassnameNode3 = (PClassName)nodeArrayList2.get(0);
        TColon tcolonNode4 = (TColon)nodeArrayList3.get(0);
        PType ptypeNode5 = (PType)nodeArrayList4.get(0);
        PName pnameNode6 = (PName)nodeArrayList5.get(0);
        TCmpgt tcmpgtNode7 = (TCmpgt)nodeArrayList6.get(0);
        PFieldSignature pfieldsignatureNode1 = new AFieldSignature(tcmpltNode2, pclassnameNode3, tcolonNode4, ptypeNode5, pnameNode6, tcmpgtNode7);
        nodeList.add(pfieldsignatureNode1);
        return nodeList;
    }

    ArrayList new156()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        TLBracket tlbracketNode2 = (TLBracket)nodeArrayList1.get(0);
        PImmediate pimmediateNode3 = (PImmediate)nodeArrayList2.get(0);
        TRBracket trbracketNode4 = (TRBracket)nodeArrayList3.get(0);
        PFixedArrayDescriptor pfixedarraydescriptorNode1 = new AFixedArrayDescriptor(tlbracketNode2, pimmediateNode3, trbracketNode4);
        nodeList.add(pfixedarraydescriptorNode1);
        return nodeList;
    }

    ArrayList new157()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        PImmediate pimmediateNode2 = (PImmediate)nodeArrayList1.get(0);
        PArgList parglistNode1 = new ASingleArgList(pimmediateNode2);
        nodeList.add(parglistNode1);
        return nodeList;
    }

    ArrayList new158()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList3 = pop();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        PImmediate pimmediateNode2 = (PImmediate)nodeArrayList1.get(0);
        TComma tcommaNode3 = (TComma)nodeArrayList2.get(0);
        PArgList parglistNode4 = (PArgList)nodeArrayList3.get(0);
        PArgList parglistNode1 = new AMultiArgList(pimmediateNode2, tcommaNode3, parglistNode4);
        nodeList.add(parglistNode1);
        return nodeList;
    }

    ArrayList new159()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        PLocalName plocalnameNode2 = (PLocalName)nodeArrayList1.get(0);
        PImmediate pimmediateNode1 = new ALocalImmediate(plocalnameNode2);
        nodeList.add(pimmediateNode1);
        return nodeList;
    }

    ArrayList new160()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        PConstant pconstantNode2 = (PConstant)nodeArrayList1.get(0);
        PImmediate pimmediateNode1 = new AConstantImmediate(pconstantNode2);
        nodeList.add(pimmediateNode1);
        return nodeList;
    }

    ArrayList new161()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        Object nullNode2 = null;
        TIntegerConstant tintegerconstantNode3 = (TIntegerConstant)nodeArrayList1.get(0);
        PConstant pconstantNode1 = new AIntegerConstant(null, tintegerconstantNode3);
        nodeList.add(pconstantNode1);
        return nodeList;
    }

    ArrayList new162()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        TMinus tminusNode2 = (TMinus)nodeArrayList1.get(0);
        TIntegerConstant tintegerconstantNode3 = (TIntegerConstant)nodeArrayList2.get(0);
        PConstant pconstantNode1 = new AIntegerConstant(tminusNode2, tintegerconstantNode3);
        nodeList.add(pconstantNode1);
        return nodeList;
    }

    ArrayList new163()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        Object nullNode2 = null;
        TFloatConstant tfloatconstantNode3 = (TFloatConstant)nodeArrayList1.get(0);
        PConstant pconstantNode1 = new AFloatConstant(null, tfloatconstantNode3);
        nodeList.add(pconstantNode1);
        return nodeList;
    }

    ArrayList new164()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        TMinus tminusNode2 = (TMinus)nodeArrayList1.get(0);
        TFloatConstant tfloatconstantNode3 = (TFloatConstant)nodeArrayList2.get(0);
        PConstant pconstantNode1 = new AFloatConstant(tminusNode2, tfloatconstantNode3);
        nodeList.add(pconstantNode1);
        return nodeList;
    }

    ArrayList new165()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TStringConstant tstringconstantNode2 = (TStringConstant)nodeArrayList1.get(0);
        PConstant pconstantNode1 = new AStringConstant(tstringconstantNode2);
        nodeList.add(pconstantNode1);
        return nodeList;
    }

    ArrayList new166()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        TClass tclassNode2 = (TClass)nodeArrayList1.get(0);
        TStringConstant tstringconstantNode3 = (TStringConstant)nodeArrayList2.get(0);
        PConstant pconstantNode1 = new AClzzConstant(tclassNode2, tstringconstantNode3);
        nodeList.add(pconstantNode1);
        return nodeList;
    }

    ArrayList new167()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TNull tnullNode2 = (TNull)nodeArrayList1.get(0);
        PConstant pconstantNode1 = new ANullConstant(tnullNode2);
        nodeList.add(pconstantNode1);
        return nodeList;
    }

    ArrayList new168()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TAnd tandNode2 = (TAnd)nodeArrayList1.get(0);
        PBinop pbinopNode1 = new AAndBinop(tandNode2);
        nodeList.add(pbinopNode1);
        return nodeList;
    }

    ArrayList new169()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TOr torNode2 = (TOr)nodeArrayList1.get(0);
        PBinop pbinopNode1 = new AOrBinop(torNode2);
        nodeList.add(pbinopNode1);
        return nodeList;
    }

    ArrayList new170()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TXor txorNode2 = (TXor)nodeArrayList1.get(0);
        PBinop pbinopNode1 = new AXorBinop(txorNode2);
        nodeList.add(pbinopNode1);
        return nodeList;
    }

    ArrayList new171()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TMod tmodNode2 = (TMod)nodeArrayList1.get(0);
        PBinop pbinopNode1 = new AModBinop(tmodNode2);
        nodeList.add(pbinopNode1);
        return nodeList;
    }

    ArrayList new172()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TCmp tcmpNode2 = (TCmp)nodeArrayList1.get(0);
        PBinop pbinopNode1 = new ACmpBinop(tcmpNode2);
        nodeList.add(pbinopNode1);
        return nodeList;
    }

    ArrayList new173()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TCmpg tcmpgNode2 = (TCmpg)nodeArrayList1.get(0);
        PBinop pbinopNode1 = new ACmpgBinop(tcmpgNode2);
        nodeList.add(pbinopNode1);
        return nodeList;
    }

    ArrayList new174()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TCmpl tcmplNode2 = (TCmpl)nodeArrayList1.get(0);
        PBinop pbinopNode1 = new ACmplBinop(tcmplNode2);
        nodeList.add(pbinopNode1);
        return nodeList;
    }

    ArrayList new175()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TCmpeq tcmpeqNode2 = (TCmpeq)nodeArrayList1.get(0);
        PBinop pbinopNode1 = new ACmpeqBinop(tcmpeqNode2);
        nodeList.add(pbinopNode1);
        return nodeList;
    }

    ArrayList new176()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TCmpne tcmpneNode2 = (TCmpne)nodeArrayList1.get(0);
        PBinop pbinopNode1 = new ACmpneBinop(tcmpneNode2);
        nodeList.add(pbinopNode1);
        return nodeList;
    }

    ArrayList new177()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TCmpgt tcmpgtNode2 = (TCmpgt)nodeArrayList1.get(0);
        PBinop pbinopNode1 = new ACmpgtBinop(tcmpgtNode2);
        nodeList.add(pbinopNode1);
        return nodeList;
    }

    ArrayList new178()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TCmpge tcmpgeNode2 = (TCmpge)nodeArrayList1.get(0);
        PBinop pbinopNode1 = new ACmpgeBinop(tcmpgeNode2);
        nodeList.add(pbinopNode1);
        return nodeList;
    }

    ArrayList new179()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TCmplt tcmpltNode2 = (TCmplt)nodeArrayList1.get(0);
        PBinop pbinopNode1 = new ACmpltBinop(tcmpltNode2);
        nodeList.add(pbinopNode1);
        return nodeList;
    }

    ArrayList new180()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TCmple tcmpleNode2 = (TCmple)nodeArrayList1.get(0);
        PBinop pbinopNode1 = new ACmpleBinop(tcmpleNode2);
        nodeList.add(pbinopNode1);
        return nodeList;
    }

    ArrayList new181()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TShl tshlNode2 = (TShl)nodeArrayList1.get(0);
        PBinop pbinopNode1 = new AShlBinop(tshlNode2);
        nodeList.add(pbinopNode1);
        return nodeList;
    }

    ArrayList new182()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TShr tshrNode2 = (TShr)nodeArrayList1.get(0);
        PBinop pbinopNode1 = new AShrBinop(tshrNode2);
        nodeList.add(pbinopNode1);
        return nodeList;
    }

    ArrayList new183()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TUshr tushrNode2 = (TUshr)nodeArrayList1.get(0);
        PBinop pbinopNode1 = new AUshrBinop(tushrNode2);
        nodeList.add(pbinopNode1);
        return nodeList;
    }

    ArrayList new184()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TPlus tplusNode2 = (TPlus)nodeArrayList1.get(0);
        PBinop pbinopNode1 = new APlusBinop(tplusNode2);
        nodeList.add(pbinopNode1);
        return nodeList;
    }

    ArrayList new185()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TMinus tminusNode2 = (TMinus)nodeArrayList1.get(0);
        PBinop pbinopNode1 = new AMinusBinop(tminusNode2);
        nodeList.add(pbinopNode1);
        return nodeList;
    }

    ArrayList new186()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TMult tmultNode2 = (TMult)nodeArrayList1.get(0);
        PBinop pbinopNode1 = new AMultBinop(tmultNode2);
        nodeList.add(pbinopNode1);
        return nodeList;
    }

    ArrayList new187()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TDiv tdivNode2 = (TDiv)nodeArrayList1.get(0);
        PBinop pbinopNode1 = new ADivBinop(tdivNode2);
        nodeList.add(pbinopNode1);
        return nodeList;
    }

    ArrayList new188()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TLengthof tlengthofNode2 = (TLengthof)nodeArrayList1.get(0);
        PUnop punopNode1 = new ALengthofUnop(tlengthofNode2);
        nodeList.add(punopNode1);
        return nodeList;
    }

    ArrayList new189()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TNeg tnegNode2 = (TNeg)nodeArrayList1.get(0);
        PUnop punopNode1 = new ANegUnop(tnegNode2);
        nodeList.add(punopNode1);
        return nodeList;
    }

    ArrayList new190()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TQuotedName tquotednameNode2 = (TQuotedName)nodeArrayList1.get(0);
        PClassName pclassnameNode1 = new AQuotedClassName(tquotednameNode2);
        nodeList.add(pclassnameNode1);
        return nodeList;
    }

    ArrayList new191()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TIdentifier tidentifierNode2 = (TIdentifier)nodeArrayList1.get(0);
        PClassName pclassnameNode1 = new AIdentClassName(tidentifierNode2);
        nodeList.add(pclassnameNode1);
        return nodeList;
    }

    ArrayList new192()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TFullIdentifier tfullidentifierNode2 = (TFullIdentifier)nodeArrayList1.get(0);
        PClassName pclassnameNode1 = new AFullIdentClassName(tfullidentifierNode2);
        nodeList.add(pclassnameNode1);
        return nodeList;
    }

    ArrayList new193()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TQuotedName tquotednameNode2 = (TQuotedName)nodeArrayList1.get(0);
        PName pnameNode1 = new AQuotedName(tquotednameNode2);
        nodeList.add(pnameNode1);
        return nodeList;
    }

    ArrayList new194()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        TIdentifier tidentifierNode2 = (TIdentifier)nodeArrayList1.get(0);
        PName pnameNode1 = new AIdentName(tidentifierNode2);
        nodeList.add(pnameNode1);
        return nodeList;
    }

    ArrayList new195()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode2 = new LinkedList();
        PModifier pmodifierNode1 = (PModifier)nodeArrayList1.get(0);
        if(pmodifierNode1 != null)
            listNode2.add(pmodifierNode1);
        nodeList.add(listNode2);
        return nodeList;
    }

    ArrayList new196()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode3 = new LinkedList();
        LinkedList listNode1 = new LinkedList();
        listNode1 = (LinkedList)nodeArrayList1.get(0);
        PModifier pmodifierNode2 = (PModifier)nodeArrayList2.get(0);
        if(listNode1 != null)
            listNode3.addAll(listNode1);
        if(pmodifierNode2 != null)
            listNode3.add(pmodifierNode2);
        nodeList.add(listNode3);
        return nodeList;
    }

    ArrayList new197()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode2 = new LinkedList();
        PMember pmemberNode1 = (PMember)nodeArrayList1.get(0);
        if(pmemberNode1 != null)
            listNode2.add(pmemberNode1);
        nodeList.add(listNode2);
        return nodeList;
    }

    ArrayList new198()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode3 = new LinkedList();
        LinkedList listNode1 = new LinkedList();
        listNode1 = (LinkedList)nodeArrayList1.get(0);
        PMember pmemberNode2 = (PMember)nodeArrayList2.get(0);
        if(listNode1 != null)
            listNode3.addAll(listNode1);
        if(pmemberNode2 != null)
            listNode3.add(pmemberNode2);
        nodeList.add(listNode3);
        return nodeList;
    }

    ArrayList new199()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode2 = new LinkedList();
        PArrayBrackets parraybracketsNode1 = (PArrayBrackets)nodeArrayList1.get(0);
        if(parraybracketsNode1 != null)
            listNode2.add(parraybracketsNode1);
        nodeList.add(listNode2);
        return nodeList;
    }

    ArrayList new200()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode3 = new LinkedList();
        LinkedList listNode1 = new LinkedList();
        listNode1 = (LinkedList)nodeArrayList1.get(0);
        PArrayBrackets parraybracketsNode2 = (PArrayBrackets)nodeArrayList2.get(0);
        if(listNode1 != null)
            listNode3.addAll(listNode1);
        if(parraybracketsNode2 != null)
            listNode3.add(parraybracketsNode2);
        nodeList.add(listNode3);
        return nodeList;
    }

    ArrayList new201()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode2 = new LinkedList();
        PDeclaration pdeclarationNode1 = (PDeclaration)nodeArrayList1.get(0);
        if(pdeclarationNode1 != null)
            listNode2.add(pdeclarationNode1);
        nodeList.add(listNode2);
        return nodeList;
    }

    ArrayList new202()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode3 = new LinkedList();
        LinkedList listNode1 = new LinkedList();
        listNode1 = (LinkedList)nodeArrayList1.get(0);
        PDeclaration pdeclarationNode2 = (PDeclaration)nodeArrayList2.get(0);
        if(listNode1 != null)
            listNode3.addAll(listNode1);
        if(pdeclarationNode2 != null)
            listNode3.add(pdeclarationNode2);
        nodeList.add(listNode3);
        return nodeList;
    }

    ArrayList new203()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode2 = new LinkedList();
        PStatement pstatementNode1 = (PStatement)nodeArrayList1.get(0);
        if(pstatementNode1 != null)
            listNode2.add(pstatementNode1);
        nodeList.add(listNode2);
        return nodeList;
    }

    ArrayList new204()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode3 = new LinkedList();
        LinkedList listNode1 = new LinkedList();
        listNode1 = (LinkedList)nodeArrayList1.get(0);
        PStatement pstatementNode2 = (PStatement)nodeArrayList2.get(0);
        if(listNode1 != null)
            listNode3.addAll(listNode1);
        if(pstatementNode2 != null)
            listNode3.add(pstatementNode2);
        nodeList.add(listNode3);
        return nodeList;
    }

    ArrayList new205()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode2 = new LinkedList();
        PCatchClause pcatchclauseNode1 = (PCatchClause)nodeArrayList1.get(0);
        if(pcatchclauseNode1 != null)
            listNode2.add(pcatchclauseNode1);
        nodeList.add(listNode2);
        return nodeList;
    }

    ArrayList new206()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode3 = new LinkedList();
        LinkedList listNode1 = new LinkedList();
        listNode1 = (LinkedList)nodeArrayList1.get(0);
        PCatchClause pcatchclauseNode2 = (PCatchClause)nodeArrayList2.get(0);
        if(listNode1 != null)
            listNode3.addAll(listNode1);
        if(pcatchclauseNode2 != null)
            listNode3.add(pcatchclauseNode2);
        nodeList.add(listNode3);
        return nodeList;
    }

    ArrayList new207()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode2 = new LinkedList();
        PCaseStmt pcasestmtNode1 = (PCaseStmt)nodeArrayList1.get(0);
        if(pcasestmtNode1 != null)
            listNode2.add(pcasestmtNode1);
        nodeList.add(listNode2);
        return nodeList;
    }

    ArrayList new208()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode3 = new LinkedList();
        LinkedList listNode1 = new LinkedList();
        listNode1 = (LinkedList)nodeArrayList1.get(0);
        PCaseStmt pcasestmtNode2 = (PCaseStmt)nodeArrayList2.get(0);
        if(listNode1 != null)
            listNode3.addAll(listNode1);
        if(pcasestmtNode2 != null)
            listNode3.add(pcasestmtNode2);
        nodeList.add(listNode3);
        return nodeList;
    }

    ArrayList new209()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode2 = new LinkedList();
        PArrayDescriptor parraydescriptorNode1 = (PArrayDescriptor)nodeArrayList1.get(0);
        if(parraydescriptorNode1 != null)
            listNode2.add(parraydescriptorNode1);
        nodeList.add(listNode2);
        return nodeList;
    }

    ArrayList new210()
    {
        ArrayList nodeList = new ArrayList();
        ArrayList nodeArrayList2 = pop();
        ArrayList nodeArrayList1 = pop();
        LinkedList listNode3 = new LinkedList();
        LinkedList listNode1 = new LinkedList();
        listNode1 = (LinkedList)nodeArrayList1.get(0);
        PArrayDescriptor parraydescriptorNode2 = (PArrayDescriptor)nodeArrayList2.get(0);
        if(listNode1 != null)
            listNode3.addAll(listNode1);
        if(parraydescriptorNode2 != null)
            listNode3.add(parraydescriptorNode2);
        nodeList.add(listNode3);
        return nodeList;
    }

    public final Analysis ignoredTokens = new AnalysisAdapter();
    protected ArrayList nodeList;
    private final Lexer lexer;
    private final ListIterator stack = (new LinkedList()).listIterator();
    private int last_pos;
    private int last_line;
    private Token last_token;
    private final TokenIndex converter = new TokenIndex();
    private final int action[] = new int[2];
    private static final int SHIFT = 0;
    private static final int REDUCE = 1;
    private static final int ACCEPT = 2;
    private static final int ERROR = 3;
    private static int actionTable[][][];
    private static int gotoTable[][][];
    private static String errorMessages[];
    private static int errors[];

    static 
    {
        try
        {
            DataInputStream s = new DataInputStream(new BufferedInputStream(soot/jimple/parser/parser/Parser.getResourceAsStream("/parser.dat")));
            int length = s.readInt();
            actionTable = new int[length][][];
            for(int i = 0; i < actionTable.length; i++)
            {
                length = s.readInt();
                actionTable[i] = new int[length][3];
                for(int j = 0; j < actionTable[i].length; j++)
                {
                    for(int k = 0; k < 3; k++)
                        actionTable[i][j][k] = s.readInt();

                }

            }

            length = s.readInt();
            gotoTable = new int[length][][];
            for(int i = 0; i < gotoTable.length; i++)
            {
                length = s.readInt();
                gotoTable[i] = new int[length][2];
                for(int j = 0; j < gotoTable[i].length; j++)
                {
                    for(int k = 0; k < 2; k++)
                        gotoTable[i][j][k] = s.readInt();

                }

            }

            length = s.readInt();
            errorMessages = new String[length];
            for(int i = 0; i < errorMessages.length; i++)
            {
                length = s.readInt();
                StringBuffer buffer = new StringBuffer();
                for(int j = 0; j < length; j++)
                    buffer.append(s.readChar());

                errorMessages[i] = buffer.toString();
            }

            length = s.readInt();
            errors = new int[length];
            for(int i = 0; i < errors.length; i++)
                errors[i] = s.readInt();

            s.close();
        }
        catch(Exception e)
        {
            throw new RuntimeException("The file \"parser.dat\" is either missing or corrupted.");
        }
    }
}
