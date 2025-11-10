// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   parser.java

package jasmin;

import jas.Base64;
import jas.GenericAttr;
import jas.RuntimeConstants;
import jas.VisibilityAnnotationAttr;
import java.io.ObjectInputStream;
import java.util.Hashtable;
import java.util.Stack;
import java_cup.runtime.Scanner;
import java_cup.runtime.Symbol;
import java_cup.runtime.SymbolFactory;
import java_cup.runtime.lr_parser;

// Referenced classes of package jasmin:
//            sym, Scanner, ClassFile, ScannerUtils

public class parser extends lr_parser
{

    public final Class getSymbolContainer()
    {
        return jasmin/sym;
    }

    /**
     * @deprecated Method parser is deprecated
     */

    public parser()
    {
    }

    /**
     * @deprecated Method parser is deprecated
     */

    public parser(Scanner s)
    {
        super(s);
    }

    public parser(Scanner s, SymbolFactory sf)
    {
        super(s, sf);
    }

    public short[][] production_table()
    {
        return _production_table;
    }

    public static short[][] getFromFile(String filename)
    {
        try
        {
            ClassLoader cl = java_cup/parser.getClassLoader();
            java.io.InputStream is = cl.getResourceAsStream(filename);
            ObjectInputStream ois = new ObjectInputStream(is);
            short sa2[][] = (short[][])(short[][])ois.readObject();
            return sa2;
        }
        catch(Throwable t)
        {
            throw new RuntimeException((new StringBuilder()).append("oups: ").append(t).toString());
        }
    }

    public short[][] action_table()
    {
        return _action_table;
    }

    public short[][] reduce_table()
    {
        return _reduce_table;
    }

    protected void init_actions()
    {
        class CUP.parser.actions
        {

            public final Symbol CUP$parser$do_action_part00000000(int CUP$parser$act_num, lr_parser CUP$parser$parser, Stack CUP$parser$stack, int CUP$parser$top)
                throws Exception
            {
                switch(CUP$parser$act_num)
                {
                case 0: // '\0'
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("jas_file", 22, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 12), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 1: // '\001'
                {
                    Object RESULT = null;
                    int start_valleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int start_valright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    Object start_val = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    RESULT = start_val;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("$START", 0, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    CUP$parser$parser.done_parsing();
                    return CUP$parser$result;
                }

                case 2: // '\002'
                {
                    Object RESULT = null;
                    int wleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int wright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    String w = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    classFile.setSource(w);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("source_spec", 36, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 3: // '\003'
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("source_spec", 36, (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 4: // '\004'
                {
                    Object RESULT = null;
                    int aleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).left;
                    int aright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).right;
                    Short a = (Short)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).value;
                    int nameleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int nameright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    String name = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    classFile.setClass(name, (short)(a.intValue() | 0x20));
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("class_spec", 10, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 5: // '\005'
                {
                    Object RESULT = null;
                    int aleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).left;
                    int aright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).right;
                    Short a = (Short)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).value;
                    int nameleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int nameright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    String name = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    classFile.setClass(name, (short)(a.intValue() | 0x200));
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("class_spec", 10, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 6: // '\006'
                {
                    String RESULT = null;
                    int wleft = ((Symbol)CUP$parser$stack.peek()).left;
                    int wright = ((Symbol)CUP$parser$stack.peek()).right;
                    String w = (String)((Symbol)CUP$parser$stack.peek()).value;
                    RESULT = ScannerUtils.convertDots(w);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Word_plus_keywords", 1, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 7: // '\007'
                {
                    String RESULT = null;
                    RESULT = "from";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Word_plus_keywords", 1, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 8: // '\b'
                {
                    String RESULT = null;
                    RESULT = "to";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Word_plus_keywords", 1, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 9: // '\t'
                {
                    String RESULT = null;
                    RESULT = "using";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Word_plus_keywords", 1, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 10: // '\n'
                {
                    String RESULT = null;
                    RESULT = "is";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Word_plus_keywords", 1, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 11: // '\013'
                {
                    String RESULT = null;
                    RESULT = "method";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Word_plus_keywords", 1, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 12: // '\f'
                {
                    String RESULT = null;
                    RESULT = "lookupswitch";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Word_plus_keywords", 1, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 13: // '\r'
                {
                    String RESULT = null;
                    RESULT = "tableswitch";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Word_plus_keywords", 1, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 14: // '\016'
                {
                    String RESULT = null;
                    RESULT = "default";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Word_plus_keywords", 1, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 15: // '\017'
                {
                    String RESULT = null;
                    int ileft = ((Symbol)CUP$parser$stack.peek()).left;
                    int iright = ((Symbol)CUP$parser$stack.peek()).right;
                    String i = (String)((Symbol)CUP$parser$stack.peek()).value;
                    RESULT = i;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Word_plus_keywords", 1, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 16: // '\020'
                {
                    String RESULT = null;
                    RESULT = "aaload";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 17: // '\021'
                {
                    String RESULT = null;
                    RESULT = "aastore";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 18: // '\022'
                {
                    String RESULT = null;
                    RESULT = "aconst_null";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 19: // '\023'
                {
                    String RESULT = null;
                    RESULT = "aload";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 20: // '\024'
                {
                    String RESULT = null;
                    RESULT = "aload_0";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 21: // '\025'
                {
                    String RESULT = null;
                    RESULT = "aload_1";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 22: // '\026'
                {
                    String RESULT = null;
                    RESULT = "aload_2";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 23: // '\027'
                {
                    String RESULT = null;
                    RESULT = "aload_3";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 24: // '\030'
                {
                    String RESULT = null;
                    RESULT = "anewarray";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 25: // '\031'
                {
                    String RESULT = null;
                    RESULT = "areturn";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 26: // '\032'
                {
                    String RESULT = null;
                    RESULT = "arraylength";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 27: // '\033'
                {
                    String RESULT = null;
                    RESULT = "astore";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 28: // '\034'
                {
                    String RESULT = null;
                    RESULT = "astore_0";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 29: // '\035'
                {
                    String RESULT = null;
                    RESULT = "astore_1";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 30: // '\036'
                {
                    String RESULT = null;
                    RESULT = "astore_2";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 31: // '\037'
                {
                    String RESULT = null;
                    RESULT = "astore_3";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 32: // ' '
                {
                    String RESULT = null;
                    RESULT = "athrow";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 33: // '!'
                {
                    String RESULT = null;
                    RESULT = "baload";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 34: // '"'
                {
                    String RESULT = null;
                    RESULT = "bastore";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 35: // '#'
                {
                    String RESULT = null;
                    RESULT = "bipush";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 36: // '$'
                {
                    String RESULT = null;
                    RESULT = "breakpoint";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 37: // '%'
                {
                    String RESULT = null;
                    RESULT = "caload";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 38: // '&'
                {
                    String RESULT = null;
                    RESULT = "castore";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 39: // '\''
                {
                    String RESULT = null;
                    RESULT = "checkcast";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 40: // '('
                {
                    String RESULT = null;
                    RESULT = "d2f";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 41: // ')'
                {
                    String RESULT = null;
                    RESULT = "d2i";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 42: // '*'
                {
                    String RESULT = null;
                    RESULT = "d2l";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 43: // '+'
                {
                    String RESULT = null;
                    RESULT = "dadd";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 44: // ','
                {
                    String RESULT = null;
                    RESULT = "daload";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 45: // '-'
                {
                    String RESULT = null;
                    RESULT = "dastore";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 46: // '.'
                {
                    String RESULT = null;
                    RESULT = "dcmpg";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 47: // '/'
                {
                    String RESULT = null;
                    RESULT = "dcmpl";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 48: // '0'
                {
                    String RESULT = null;
                    RESULT = "dconst_0";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 49: // '1'
                {
                    String RESULT = null;
                    RESULT = "dconst_1";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 50: // '2'
                {
                    String RESULT = null;
                    RESULT = "ddiv";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 51: // '3'
                {
                    String RESULT = null;
                    RESULT = "dload";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 52: // '4'
                {
                    String RESULT = null;
                    RESULT = "dload_0";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 53: // '5'
                {
                    String RESULT = null;
                    RESULT = "dload_1";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 54: // '6'
                {
                    String RESULT = null;
                    RESULT = "dload_2";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 55: // '7'
                {
                    String RESULT = null;
                    RESULT = "dload_3";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 56: // '8'
                {
                    String RESULT = null;
                    RESULT = "dmul";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 57: // '9'
                {
                    String RESULT = null;
                    RESULT = "dneg";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 58: // ':'
                {
                    String RESULT = null;
                    RESULT = "drem";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 59: // ';'
                {
                    String RESULT = null;
                    RESULT = "dreturn";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 60: // '<'
                {
                    String RESULT = null;
                    RESULT = "dstore";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 61: // '='
                {
                    String RESULT = null;
                    RESULT = "dstore_0";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 62: // '>'
                {
                    String RESULT = null;
                    RESULT = "dstore_1";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 63: // '?'
                {
                    String RESULT = null;
                    RESULT = "dstore_2";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 64: // '@'
                {
                    String RESULT = null;
                    RESULT = "dstore_3";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 65: // 'A'
                {
                    String RESULT = null;
                    RESULT = "dsub";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 66: // 'B'
                {
                    String RESULT = null;
                    RESULT = "dup";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 67: // 'C'
                {
                    String RESULT = null;
                    RESULT = "dup2";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 68: // 'D'
                {
                    String RESULT = null;
                    RESULT = "dup2_x1";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 69: // 'E'
                {
                    String RESULT = null;
                    RESULT = "dup2_x2";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 70: // 'F'
                {
                    String RESULT = null;
                    RESULT = "dup_x1";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 71: // 'G'
                {
                    String RESULT = null;
                    RESULT = "dup_x2";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 72: // 'H'
                {
                    String RESULT = null;
                    RESULT = "f2d";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 73: // 'I'
                {
                    String RESULT = null;
                    RESULT = "f2i";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 74: // 'J'
                {
                    String RESULT = null;
                    RESULT = "f2l";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 75: // 'K'
                {
                    String RESULT = null;
                    RESULT = "fadd";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 76: // 'L'
                {
                    String RESULT = null;
                    RESULT = "faload";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 77: // 'M'
                {
                    String RESULT = null;
                    RESULT = "fastore";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 78: // 'N'
                {
                    String RESULT = null;
                    RESULT = "fcmpg";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 79: // 'O'
                {
                    String RESULT = null;
                    RESULT = "fcmpl";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 80: // 'P'
                {
                    String RESULT = null;
                    RESULT = "fconst_0";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 81: // 'Q'
                {
                    String RESULT = null;
                    RESULT = "fconst_1";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 82: // 'R'
                {
                    String RESULT = null;
                    RESULT = "fconst_2";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 83: // 'S'
                {
                    String RESULT = null;
                    RESULT = "fdiv";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 84: // 'T'
                {
                    String RESULT = null;
                    RESULT = "fload";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 85: // 'U'
                {
                    String RESULT = null;
                    RESULT = "fload_0";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 86: // 'V'
                {
                    String RESULT = null;
                    RESULT = "fload_1";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 87: // 'W'
                {
                    String RESULT = null;
                    RESULT = "fload_2";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 88: // 'X'
                {
                    String RESULT = null;
                    RESULT = "fload_3";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 89: // 'Y'
                {
                    String RESULT = null;
                    RESULT = "fmul";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 90: // 'Z'
                {
                    String RESULT = null;
                    RESULT = "fneg";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 91: // '['
                {
                    String RESULT = null;
                    RESULT = "frem";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 92: // '\\'
                {
                    String RESULT = null;
                    RESULT = "freturn";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 93: // ']'
                {
                    String RESULT = null;
                    RESULT = "fstore";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 94: // '^'
                {
                    String RESULT = null;
                    RESULT = "fstore_0";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 95: // '_'
                {
                    String RESULT = null;
                    RESULT = "fstore_1";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 96: // '`'
                {
                    String RESULT = null;
                    RESULT = "fstore_2";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 97: // 'a'
                {
                    String RESULT = null;
                    RESULT = "fstore_3";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 98: // 'b'
                {
                    String RESULT = null;
                    RESULT = "fsub";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 99: // 'c'
                {
                    String RESULT = null;
                    RESULT = "getfield";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 100: // 'd'
                {
                    String RESULT = null;
                    RESULT = "getstatic";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 101: // 'e'
                {
                    String RESULT = null;
                    RESULT = "goto";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 102: // 'f'
                {
                    String RESULT = null;
                    RESULT = "goto_w";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 103: // 'g'
                {
                    String RESULT = null;
                    RESULT = "i2d";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 104: // 'h'
                {
                    String RESULT = null;
                    RESULT = "i2f";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 105: // 'i'
                {
                    String RESULT = null;
                    RESULT = "i2l";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 106: // 'j'
                {
                    String RESULT = null;
                    RESULT = "iadd";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 107: // 'k'
                {
                    String RESULT = null;
                    RESULT = "iaload";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 108: // 'l'
                {
                    String RESULT = null;
                    RESULT = "iand";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 109: // 'm'
                {
                    String RESULT = null;
                    RESULT = "iastore";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 110: // 'n'
                {
                    String RESULT = null;
                    RESULT = "iconst_0";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 111: // 'o'
                {
                    String RESULT = null;
                    RESULT = "iconst_1";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 112: // 'p'
                {
                    String RESULT = null;
                    RESULT = "iconst_2";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 113: // 'q'
                {
                    String RESULT = null;
                    RESULT = "iconst_3";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 114: // 'r'
                {
                    String RESULT = null;
                    RESULT = "iconst_4";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 115: // 's'
                {
                    String RESULT = null;
                    RESULT = "iconst_5";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 116: // 't'
                {
                    String RESULT = null;
                    RESULT = "iconst_m1";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 117: // 'u'
                {
                    String RESULT = null;
                    RESULT = "idiv";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 118: // 'v'
                {
                    String RESULT = null;
                    RESULT = "if_acmpeq";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 119: // 'w'
                {
                    String RESULT = null;
                    RESULT = "if_acmpne";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 120: // 'x'
                {
                    String RESULT = null;
                    RESULT = "if_icmpeq";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 121: // 'y'
                {
                    String RESULT = null;
                    RESULT = "if_icmpge";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 122: // 'z'
                {
                    String RESULT = null;
                    RESULT = "if_icmpgt";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 123: // '{'
                {
                    String RESULT = null;
                    RESULT = "if_icmple";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 124: // '|'
                {
                    String RESULT = null;
                    RESULT = "if_icmplt";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 125: // '}'
                {
                    String RESULT = null;
                    RESULT = "if_icmpne";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 126: // '~'
                {
                    String RESULT = null;
                    RESULT = "ifeq";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 127: // '\177'
                {
                    String RESULT = null;
                    RESULT = "ifge";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 128: 
                {
                    String RESULT = null;
                    RESULT = "ifgt";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 129: 
                {
                    String RESULT = null;
                    RESULT = "ifle";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 130: 
                {
                    String RESULT = null;
                    RESULT = "iflt";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 131: 
                {
                    String RESULT = null;
                    RESULT = "ifne";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 132: 
                {
                    String RESULT = null;
                    RESULT = "ifnonnull";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 133: 
                {
                    String RESULT = null;
                    RESULT = "ifnull";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 134: 
                {
                    String RESULT = null;
                    RESULT = "iinc";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 135: 
                {
                    String RESULT = null;
                    RESULT = "iload";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 136: 
                {
                    String RESULT = null;
                    RESULT = "iload_0";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 137: 
                {
                    String RESULT = null;
                    RESULT = "iload_1";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 138: 
                {
                    String RESULT = null;
                    RESULT = "iload_2";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 139: 
                {
                    String RESULT = null;
                    RESULT = "iload_3";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 140: 
                {
                    String RESULT = null;
                    RESULT = "imul";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 141: 
                {
                    String RESULT = null;
                    RESULT = "ineg";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 142: 
                {
                    String RESULT = null;
                    RESULT = "instanceof";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 143: 
                {
                    String RESULT = null;
                    RESULT = "int2byte";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 144: 
                {
                    String RESULT = null;
                    RESULT = "int2char";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 145: 
                {
                    String RESULT = null;
                    RESULT = "int2short";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 146: 
                {
                    String RESULT = null;
                    RESULT = "i2b";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 147: 
                {
                    String RESULT = null;
                    RESULT = "i2c";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 148: 
                {
                    String RESULT = null;
                    RESULT = "i2s";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 149: 
                {
                    String RESULT = null;
                    RESULT = "invokeinterface";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 150: 
                {
                    String RESULT = null;
                    RESULT = "invokenonvirtual";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 151: 
                {
                    String RESULT = null;
                    RESULT = "invokespecial";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 152: 
                {
                    String RESULT = null;
                    RESULT = "invokestatic";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 153: 
                {
                    String RESULT = null;
                    RESULT = "invokevirtual";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 154: 
                {
                    String RESULT = null;
                    RESULT = "invokedynamic";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 155: 
                {
                    String RESULT = null;
                    RESULT = "ior";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 156: 
                {
                    String RESULT = null;
                    RESULT = "irem";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 157: 
                {
                    String RESULT = null;
                    RESULT = "ireturn";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 158: 
                {
                    String RESULT = null;
                    RESULT = "ishl";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 159: 
                {
                    String RESULT = null;
                    RESULT = "ishr";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 160: 
                {
                    String RESULT = null;
                    RESULT = "istore";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 161: 
                {
                    String RESULT = null;
                    RESULT = "istore_0";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 162: 
                {
                    String RESULT = null;
                    RESULT = "istore_1";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 163: 
                {
                    String RESULT = null;
                    RESULT = "istore_2";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 164: 
                {
                    String RESULT = null;
                    RESULT = "istore_3";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 165: 
                {
                    String RESULT = null;
                    RESULT = "isub";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 166: 
                {
                    String RESULT = null;
                    RESULT = "iushr";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 167: 
                {
                    String RESULT = null;
                    RESULT = "ixor";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 168: 
                {
                    String RESULT = null;
                    RESULT = "jsr";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 169: 
                {
                    String RESULT = null;
                    RESULT = "jsr_w";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 170: 
                {
                    String RESULT = null;
                    RESULT = "l2d";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 171: 
                {
                    String RESULT = null;
                    RESULT = "l2f";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 172: 
                {
                    String RESULT = null;
                    RESULT = "l2i";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 173: 
                {
                    String RESULT = null;
                    RESULT = "ladd";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 174: 
                {
                    String RESULT = null;
                    RESULT = "laload";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 175: 
                {
                    String RESULT = null;
                    RESULT = "land";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 176: 
                {
                    String RESULT = null;
                    RESULT = "lastore";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 177: 
                {
                    String RESULT = null;
                    RESULT = "lcmp";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 178: 
                {
                    String RESULT = null;
                    RESULT = "lconst_0";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 179: 
                {
                    String RESULT = null;
                    RESULT = "lconst_1";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 180: 
                {
                    String RESULT = null;
                    RESULT = "ldc";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 181: 
                {
                    String RESULT = null;
                    RESULT = "ldc_w";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 182: 
                {
                    String RESULT = null;
                    RESULT = "ldc2_w";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 183: 
                {
                    String RESULT = null;
                    RESULT = "ldiv";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 184: 
                {
                    String RESULT = null;
                    RESULT = "lload";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 185: 
                {
                    String RESULT = null;
                    RESULT = "lload_0";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 186: 
                {
                    String RESULT = null;
                    RESULT = "lload_1";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 187: 
                {
                    String RESULT = null;
                    RESULT = "lload_2";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 188: 
                {
                    String RESULT = null;
                    RESULT = "lload_3";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 189: 
                {
                    String RESULT = null;
                    RESULT = "lmul";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 190: 
                {
                    String RESULT = null;
                    RESULT = "lneg";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 191: 
                {
                    String RESULT = null;
                    RESULT = "lookupswitch";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 192: 
                {
                    String RESULT = null;
                    RESULT = "lor";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 193: 
                {
                    String RESULT = null;
                    RESULT = "lrem";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 194: 
                {
                    String RESULT = null;
                    RESULT = "lreturn";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 195: 
                {
                    String RESULT = null;
                    RESULT = "lshl";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 196: 
                {
                    String RESULT = null;
                    RESULT = "lshr";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 197: 
                {
                    String RESULT = null;
                    RESULT = "lstore";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 198: 
                {
                    String RESULT = null;
                    RESULT = "lstore_0";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 199: 
                {
                    String RESULT = null;
                    RESULT = "lstore_1";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 200: 
                {
                    String RESULT = null;
                    RESULT = "lstore_2";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 201: 
                {
                    String RESULT = null;
                    RESULT = "lstore_3";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 202: 
                {
                    String RESULT = null;
                    RESULT = "lsub";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 203: 
                {
                    String RESULT = null;
                    RESULT = "lushr";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 204: 
                {
                    String RESULT = null;
                    RESULT = "lxor";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 205: 
                {
                    String RESULT = null;
                    RESULT = "monitorenter";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 206: 
                {
                    String RESULT = null;
                    RESULT = "monitorexit";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 207: 
                {
                    String RESULT = null;
                    RESULT = "multianewarray";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 208: 
                {
                    String RESULT = null;
                    RESULT = "new";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 209: 
                {
                    String RESULT = null;
                    RESULT = "newarray";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 210: 
                {
                    String RESULT = null;
                    RESULT = "nop";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 211: 
                {
                    String RESULT = null;
                    RESULT = "pop";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 212: 
                {
                    String RESULT = null;
                    RESULT = "pop2";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 213: 
                {
                    String RESULT = null;
                    RESULT = "putfield";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 214: 
                {
                    String RESULT = null;
                    RESULT = "putstatic";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 215: 
                {
                    String RESULT = null;
                    RESULT = "ret";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 216: 
                {
                    String RESULT = null;
                    RESULT = "ret_w";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 217: 
                {
                    String RESULT = null;
                    RESULT = "return";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 218: 
                {
                    String RESULT = null;
                    RESULT = "saload";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 219: 
                {
                    String RESULT = null;
                    RESULT = "sastore";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 220: 
                {
                    String RESULT = null;
                    RESULT = "sipush";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 221: 
                {
                    String RESULT = null;
                    RESULT = "swap";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 222: 
                {
                    String RESULT = null;
                    RESULT = "tableswitch";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 223: 
                {
                    String RESULT = null;
                    RESULT = "wide";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("Insn", 0, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 224: 
                {
                    Short RESULT = null;
                    access_val = 0;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("NT$0", 89, (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 225: 
                {
                    Short RESULT = null;
                    RESULT = (Short)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    RESULT = new Short(access_val);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("access", 88, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 226: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("access_list", 8, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 227: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("access_list", 8, (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 228: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("access_items", 7, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 229: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("access_items", 7, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 230: 
                {
                    Object RESULT = null;
                    access_val |= 1;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("access_item", 6, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 231: 
                {
                    Object RESULT = null;
                    access_val |= 2;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("access_item", 6, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 232: 
                {
                    Object RESULT = null;
                    access_val |= 4;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("access_item", 6, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 233: 
                {
                    Object RESULT = null;
                    access_val |= 8;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("access_item", 6, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 234: 
                {
                    Object RESULT = null;
                    access_val |= 0x10;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("access_item", 6, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 235: 
                {
                    Object RESULT = null;
                    access_val |= 0x20;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("access_item", 6, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 236: 
                {
                    Object RESULT = null;
                    access_val |= 0x40;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("access_item", 6, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 237: 
                {
                    Object RESULT = null;
                    access_val |= 0x80;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("access_item", 6, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 238: 
                {
                    Object RESULT = null;
                    access_val |= 0x100;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("access_item", 6, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 239: 
                {
                    Object RESULT = null;
                    access_val |= 0x200;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("access_item", 6, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 240: 
                {
                    Object RESULT = null;
                    access_val |= 0x400;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("access_item", 6, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 241: 
                {
                    Object RESULT = null;
                    access_val |= 0x800;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("access_item", 6, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 242: 
                {
                    Object RESULT = null;
                    access_val |= 0x2000;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("access_item", 6, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 243: 
                {
                    Object RESULT = null;
                    access_val |= 0x4000;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("access_item", 6, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 244: 
                {
                    Object RESULT = null;
                    int nameleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int nameright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    String name = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    classFile.setSuperClass(name);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("super_spec", 40, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 245: 
                {
                    Object RESULT = null;
                    classFile.setNoSuperClass();
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("super_spec", 40, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 246: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("impls", 19, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 247: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("impls", 19, (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 248: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("implements_list", 20, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 249: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("implements_list", 20, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 250: 
                {
                    Object RESULT = null;
                    int nameleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int nameright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    String name = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    classFile.addInterface(name);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("implements_spec", 21, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 251: 
                {
                    Object RESULT = null;
                    int dep_attrleft = ((Symbol)CUP$parser$stack.peek()).left;
                    int dep_attrright = ((Symbol)CUP$parser$stack.peek()).right;
                    Object dep_attr = ((Symbol)CUP$parser$stack.peek()).value;
                    classFile.addClassDeprAttr(dep_attr);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("class_depr_attr", 71, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 252: 
                {
                    Object RESULT = null;
                    int sig_attrleft = ((Symbol)CUP$parser$stack.peek()).left;
                    int sig_attrright = ((Symbol)CUP$parser$stack.peek()).right;
                    Object sig_attr = ((Symbol)CUP$parser$stack.peek()).value;
                    classFile.addClassSigAttr(sig_attr);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("class_sig_attr", 72, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 253: 
                {
                    Object RESULT = null;
                    int annot_attrleft = ((Symbol)CUP$parser$stack.peek()).left;
                    int annot_attrright = ((Symbol)CUP$parser$stack.peek()).right;
                    Object annot_attr = ((Symbol)CUP$parser$stack.peek()).value;
                    if(annot_attr != null)
                        if(((VisibilityAnnotationAttr)annot_attr).getKind().equals("RuntimeVisible"))
                            classFile.addClassAnnotAttrVisible(annot_attr);
                        else
                            classFile.addClassAnnotAttrInvisible(annot_attr);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("class_annotation_attr", 79, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 254: 
                {
                    Object RESULT = null;
                    int annot_attrleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int annot_attrright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    Object annot_attr = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    int annot_attr2left = ((Symbol)CUP$parser$stack.peek()).left;
                    int annot_attr2right = ((Symbol)CUP$parser$stack.peek()).right;
                    Object annot_attr2 = ((Symbol)CUP$parser$stack.peek()).value;
                    if(((VisibilityAnnotationAttr)annot_attr).getKind().equals("RuntimeVisible"))
                        classFile.addClassAnnotAttrVisible(annot_attr);
                    else
                        classFile.addClassAnnotAttrInvisible(annot_attr);
                    if(((VisibilityAnnotationAttr)annot_attr2).getKind().equals("RuntimeVisible"))
                        classFile.addClassAnnotAttrVisible(annot_attr2);
                    else
                        classFile.addClassAnnotAttrInvisible(annot_attr2);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("class_annotation_attr", 79, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 255: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("fields", 17, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 256: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("fields", 17, (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 257: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("field_list", 15, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 258: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("field_list", 15, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 259: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("field_item", 58, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 260: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("field_item", 58, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 261: 
                {
                    Object RESULT = null;
                    int aleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 7)).left;
                    int aright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 7)).right;
                    Short a = (Short)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 7)).value;
                    int nameleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 6)).left;
                    int nameright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 6)).right;
                    String name = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 6)).value;
                    int sigleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 5)).left;
                    int sigright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 5)).right;
                    String sig = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 5)).value;
                    int vleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 4)).left;
                    int vright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 4)).right;
                    Object v = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 4)).value;
                    int dep_attrleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).left;
                    int dep_attrright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).right;
                    Object dep_attr = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).value;
                    int sig_attrleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int sig_attrright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    Object sig_attr = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    int vis_annot_attrleft = ((Symbol)CUP$parser$stack.peek()).left;
                    int vis_annot_attrright = ((Symbol)CUP$parser$stack.peek()).right;
                    Object vis_annot_attr = ((Symbol)CUP$parser$stack.peek()).value;
                    classFile.addField((short)a.intValue(), name, sig, v, dep_attr, sig_attr, vis_annot_attr, null);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("field_spec", 16, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 8), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 262: 
                {
                    Object RESULT = null;
                    int aleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 8)).left;
                    int aright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 8)).right;
                    Short a = (Short)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 8)).value;
                    int nameleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 7)).left;
                    int nameright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 7)).right;
                    String name = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 7)).value;
                    int sigleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 6)).left;
                    int sigright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 6)).right;
                    String sig = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 6)).value;
                    int vleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 5)).left;
                    int vright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 5)).right;
                    Object v = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 5)).value;
                    int dep_attrleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).left;
                    int dep_attrright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).right;
                    Object dep_attr = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).value;
                    int sig_attrleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int sig_attrright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    Object sig_attr = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    int vis_annot_attrleft = ((Symbol)CUP$parser$stack.peek()).left;
                    int vis_annot_attrright = ((Symbol)CUP$parser$stack.peek()).right;
                    Object vis_annot_attr = ((Symbol)CUP$parser$stack.peek()).value;
                    classFile.addField((short)a.intValue(), name, sig, v, "synth", dep_attr, sig_attr, vis_annot_attr, null);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("field_spec", 16, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 9), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 263: 
                {
                    Object RESULT = null;
                    int aleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 8)).left;
                    int aright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 8)).right;
                    Short a = (Short)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 8)).value;
                    int nameleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 7)).left;
                    int nameright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 7)).right;
                    String name = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 7)).value;
                    int sigleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 6)).left;
                    int sigright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 6)).right;
                    String sig = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 6)).value;
                    int vleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 5)).left;
                    int vright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 5)).right;
                    Object v = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 5)).value;
                    int dep_attrleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3)).left;
                    int dep_attrright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3)).right;
                    Object dep_attr = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3)).value;
                    int sig_attrleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).left;
                    int sig_attrright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).right;
                    Object sig_attr = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).value;
                    int vis_annot_attr1left = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int vis_annot_attr1right = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    Object vis_annot_attr1 = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    int vis_annot_attr2left = ((Symbol)CUP$parser$stack.peek()).left;
                    int vis_annot_attr2right = ((Symbol)CUP$parser$stack.peek()).right;
                    Object vis_annot_attr2 = ((Symbol)CUP$parser$stack.peek()).value;
                    classFile.addField((short)a.intValue(), name, sig, v, dep_attr, sig_attr, vis_annot_attr1, vis_annot_attr2);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("field_spec", 16, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 9), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 264: 
                {
                    Object RESULT = null;
                    int aleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 9)).left;
                    int aright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 9)).right;
                    Short a = (Short)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 9)).value;
                    int nameleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 8)).left;
                    int nameright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 8)).right;
                    String name = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 8)).value;
                    int sigleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 7)).left;
                    int sigright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 7)).right;
                    String sig = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 7)).value;
                    int vleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 6)).left;
                    int vright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 6)).right;
                    Object v = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 6)).value;
                    int dep_attrleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3)).left;
                    int dep_attrright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3)).right;
                    Object dep_attr = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3)).value;
                    int sig_attrleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).left;
                    int sig_attrright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).right;
                    Object sig_attr = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).value;
                    int vis_annot_attr1left = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int vis_annot_attr1right = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    Object vis_annot_attr1 = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    int vis_annot_attr2left = ((Symbol)CUP$parser$stack.peek()).left;
                    int vis_annot_attr2right = ((Symbol)CUP$parser$stack.peek()).right;
                    Object vis_annot_attr2 = ((Symbol)CUP$parser$stack.peek()).value;
                    classFile.addField((short)a.intValue(), name, sig, v, "synth", dep_attr, sig_attr, vis_annot_attr1, vis_annot_attr2);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("field_spec", 16, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 10), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 265: 
                {
                    Object RESULT = null;
                    int vleft = ((Symbol)CUP$parser$stack.peek()).left;
                    int vright = ((Symbol)CUP$parser$stack.peek()).right;
                    Object v = ((Symbol)CUP$parser$stack.peek()).value;
                    RESULT = v;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("optional_default", 2, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 266: 
                {
                    Object RESULT = null;
                    RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("optional_default", 2, (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 267: 
                {
                    Object RESULT = null;
                    int ileft = ((Symbol)CUP$parser$stack.peek()).left;
                    int iright = ((Symbol)CUP$parser$stack.peek()).right;
                    Integer i = (Integer)((Symbol)CUP$parser$stack.peek()).value;
                    RESULT = i;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("item", 3, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 268: 
                {
                    Object RESULT = null;
                    int nleft = ((Symbol)CUP$parser$stack.peek()).left;
                    int nright = ((Symbol)CUP$parser$stack.peek()).right;
                    Number n = (Number)((Symbol)CUP$parser$stack.peek()).value;
                    RESULT = n;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("item", 3, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 269: 
                {
                    Object RESULT = null;
                    int sleft = ((Symbol)CUP$parser$stack.peek()).left;
                    int sright = ((Symbol)CUP$parser$stack.peek()).right;
                    String s = (String)((Symbol)CUP$parser$stack.peek()).value;
                    RESULT = s;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("item", 3, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 270: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("methods", 33, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 271: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("methods", 33, (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 272: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("method_list", 31, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 273: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("method_list", 31, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 274: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("method_item", 54, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 275: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("method_item", 54, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 276: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("method_spec", 32, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 277: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("method_spec", 32, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 278: 
                {
                    Object RESULT = null;
                    int ileft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).left;
                    int iright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).right;
                    Short i = (Short)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).value;
                    int nameleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int nameright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    String name = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    String split[] = ScannerUtils.splitMethodSignature(name);
                    classFile.newMethod(split[0], split[1], i.intValue());
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("defmethod", 12, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 279: 
                {
                    Object RESULT = null;
                    classFile.endMethod();
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("endmethod", 14, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 280: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("statements", 38, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 281: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("statements", 38, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 282: 
                {
                    Object RESULT = null;
                    classFile.setLine(scanner.token_line_num);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("NT$1", 90, (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 283: 
                {
                    Object RESULT = null;
                    RESULT = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).value;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("statement", 37, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 284: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("stmnt", 39, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 285: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("stmnt", 39, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 286: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("stmnt", 39, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 287: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("stmnt", 39, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 288: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("stmnt", 39, (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 289: 
                {
                    Object RESULT = null;
                    int labelleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int labelright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    String label = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    classFile.plantLabel(label);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("label", 23, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 290: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("directive", 13, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 291: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("directive", 13, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 292: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("directive", 13, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 293: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("directive", 13, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 294: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("directive", 13, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 295: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("directive", 13, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 296: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("directive", 13, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 297: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("directive", 13, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 298: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("directive", 13, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 299: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("directive", 13, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }
                }
                throw new Exception((new StringBuilder()).append("Invalid action number ").append(CUP$parser$act_num).append("found in internal parse table").toString());
            }

            public final Symbol CUP$parser$do_action_part00000001(int CUP$parser$act_num, lr_parser CUP$parser$parser, Stack CUP$parser$stack, int CUP$parser$top)
                throws Exception
            {
                switch(CUP$parser$act_num)
                {
                case 300: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("directive", 13, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 301: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("directive", 13, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 302: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("directive", 13, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 303: 
                {
                    Object RESULT = null;
                    classFile.addMethSynthAttr();
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("meth_synth_attr", 68, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 304: 
                {
                    Object RESULT = null;
                    classFile.addMethDeprAttr();
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("meth_depr_attr", 69, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 305: 
                {
                    Object RESULT = null;
                    int sleft = ((Symbol)CUP$parser$stack.peek()).left;
                    int sright = ((Symbol)CUP$parser$stack.peek()).right;
                    String s = (String)((Symbol)CUP$parser$stack.peek()).value;
                    classFile.addMethSigAttr(s);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("meth_sig_attr", 70, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 306: 
                {
                    Object RESULT = null;
                    int tvalleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 4)).left;
                    int tvalright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 4)).right;
                    Object tval = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 4)).value;
                    int listleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).left;
                    int listright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).right;
                    Object list = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).value;
                    RESULT = classFile.makeVisibilityAnnotation(tval, list);
                    if(tval.equals("RuntimeVisible"))
                        classFile.addMethAnnotAttrVisible(RESULT);
                    else
                        classFile.addMethAnnotAttrInvisible(RESULT);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("meth_annotation_attr", 78, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 4), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 307: 
                {
                    Object RESULT = null;
                    int kindleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 4)).left;
                    int kindright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 4)).right;
                    Object kind = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 4)).value;
                    int listleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).left;
                    int listright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).right;
                    Object list = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).value;
                    RESULT = classFile.makeParameterVisibilityAnnotation(kind, list);
                    if(kind.equals("RuntimeVisible"))
                        classFile.addMethParamAnnotAttrVisible(RESULT);
                    else
                        classFile.addMethParamAnnotAttrInvisible(RESULT);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("meth_param_annotation_attr", 82, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 5), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 308: 
                {
                    Object RESULT = null;
                    int listleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int listright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    Object list = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    int elemleft = ((Symbol)CUP$parser$stack.peek()).left;
                    int elemright = ((Symbol)CUP$parser$stack.peek()).right;
                    Object elem = ((Symbol)CUP$parser$stack.peek()).value;
                    RESULT = classFile.mergeNewAnnotAttr(list, elem);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("annotation_attr_list", 83, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 309: 
                {
                    Object RESULT = null;
                    int elemleft = ((Symbol)CUP$parser$stack.peek()).left;
                    int elemright = ((Symbol)CUP$parser$stack.peek()).right;
                    Object elem = ((Symbol)CUP$parser$stack.peek()).value;
                    RESULT = classFile.makeNewAnnotAttrList(elem);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("annotation_attr_list", 83, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 310: 
                {
                    Object RESULT = null;
                    int defleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).left;
                    int defright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).right;
                    Object def = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).value;
                    classFile.addMethAnnotDefault(def);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("meth_annotation_default_attr", 81, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 311: 
                {
                    Object RESULT = null;
                    int wleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int wright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    String w = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    int vleft = ((Symbol)CUP$parser$stack.peek()).left;
                    int vright = ((Symbol)CUP$parser$stack.peek()).right;
                    String v = (String)((Symbol)CUP$parser$stack.peek()).value;
                    classFile.addSootCodeAttr(w, v);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("code_attr_expr", 50, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 312: 
                {
                    Object RESULT = null;
                    int regleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 7)).left;
                    int regright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 7)).right;
                    Integer reg = (Integer)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 7)).value;
                    int nameleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 5)).left;
                    int nameright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 5)).right;
                    String name = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 5)).value;
                    int sigleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 4)).left;
                    int sigright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 4)).right;
                    String sig = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 4)).value;
                    int slableft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).left;
                    int slabright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).right;
                    String slab = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).value;
                    int elableft = ((Symbol)CUP$parser$stack.peek()).left;
                    int elabright = ((Symbol)CUP$parser$stack.peek()).right;
                    String elab = (String)((Symbol)CUP$parser$stack.peek()).value;
                    classFile.addVar(slab, elab, name, sig, reg.intValue());
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("var_expr", 49, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 7), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 313: 
                {
                    Object RESULT = null;
                    int regleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3)).left;
                    int regright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3)).right;
                    Integer reg = (Integer)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3)).value;
                    int nameleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int nameright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    String name = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    int sigleft = ((Symbol)CUP$parser$stack.peek()).left;
                    int sigright = ((Symbol)CUP$parser$stack.peek()).right;
                    String sig = (String)((Symbol)CUP$parser$stack.peek()).value;
                    classFile.addVar(null, null, name, sig, reg.intValue());
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("var_expr", 49, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 314: 
                {
                    Object RESULT = null;
                    int wleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int wright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    String w = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    int vleft = ((Symbol)CUP$parser$stack.peek()).left;
                    int vright = ((Symbol)CUP$parser$stack.peek()).right;
                    Integer v = (Integer)((Symbol)CUP$parser$stack.peek()).value;
                    if(w.equals("locals") || w.equals("vars"))
                        classFile.setVarSize((short)v.intValue());
                    else
                    if(w.equals("stack"))
                        classFile.setStackSize((short)v.intValue());
                    else
                        classFile.report_error((new StringBuilder()).append(".limit expected \"stack\" or \"locals\", but got ").append(w).toString());
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("limit_expr", 24, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 315: 
                {
                    Object RESULT = null;
                    int vleft = ((Symbol)CUP$parser$stack.peek()).left;
                    int vright = ((Symbol)CUP$parser$stack.peek()).right;
                    Integer v = (Integer)((Symbol)CUP$parser$stack.peek()).value;
                    classFile.addLine(v.intValue());
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("line_expr", 43, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 316: 
                {
                    Object RESULT = null;
                    int sleft = ((Symbol)CUP$parser$stack.peek()).left;
                    int sright = ((Symbol)CUP$parser$stack.peek()).right;
                    String s = (String)((Symbol)CUP$parser$stack.peek()).value;
                    classFile.addThrow(s);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("throws_expr", 48, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 317: 
                {
                    Object RESULT = null;
                    int aclassleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 6)).left;
                    int aclassright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 6)).right;
                    String aclass = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 6)).value;
                    int fromlableft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 4)).left;
                    int fromlabright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 4)).right;
                    String fromlab = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 4)).value;
                    int tolableft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).left;
                    int tolabright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).right;
                    String tolab = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).value;
                    int branchlableft = ((Symbol)CUP$parser$stack.peek()).left;
                    int branchlabright = ((Symbol)CUP$parser$stack.peek()).right;
                    String branchlab = (String)((Symbol)CUP$parser$stack.peek()).value;
                    classFile.addCatch(aclass, fromlab, tolab, branchlab);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("catch_expr", 9, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 6), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 318: 
                {
                    Object RESULT = null;
                    int nameleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int nameright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    String name = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    int vleft = ((Symbol)CUP$parser$stack.peek()).left;
                    int vright = ((Symbol)CUP$parser$stack.peek()).right;
                    Integer v = (Integer)((Symbol)CUP$parser$stack.peek()).value;
                    scanner.dict.put(name, v);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("set_expr", 34, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 319: 
                {
                    Object RESULT = null;
                    int nameleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int nameright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    String name = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    int vleft = ((Symbol)CUP$parser$stack.peek()).left;
                    int vright = ((Symbol)CUP$parser$stack.peek()).right;
                    String v = (String)((Symbol)CUP$parser$stack.peek()).value;
                    scanner.dict.put(name, v);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("set_expr", 34, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 320: 
                {
                    Object RESULT = null;
                    int nameleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int nameright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    String name = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    int vleft = ((Symbol)CUP$parser$stack.peek()).left;
                    int vright = ((Symbol)CUP$parser$stack.peek()).right;
                    Number v = (Number)((Symbol)CUP$parser$stack.peek()).value;
                    scanner.dict.put(name, v);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("set_expr", 34, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 321: 
                {
                    Object RESULT = null;
                    int nameleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int nameright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    String name = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    int vleft = ((Symbol)CUP$parser$stack.peek()).left;
                    int vright = ((Symbol)CUP$parser$stack.peek()).right;
                    String v = (String)((Symbol)CUP$parser$stack.peek()).value;
                    scanner.dict.put(name, v);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("set_expr", 34, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 322: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("instruction", 18, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 323: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("instruction", 18, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 324: 
                {
                    Object RESULT = null;
                    int ileft = ((Symbol)CUP$parser$stack.peek()).left;
                    int iright = ((Symbol)CUP$parser$stack.peek()).right;
                    String i = (String)((Symbol)CUP$parser$stack.peek()).value;
                    classFile.plant(i);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("simple_instruction", 35, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 325: 
                {
                    Object RESULT = null;
                    int ileft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).left;
                    int iright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).right;
                    String i = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).value;
                    int n1left = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int n1right = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    Integer n1 = (Integer)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    int n2left = ((Symbol)CUP$parser$stack.peek()).left;
                    int n2right = ((Symbol)CUP$parser$stack.peek()).right;
                    Integer n2 = (Integer)((Symbol)CUP$parser$stack.peek()).value;
                    classFile.plant(i, n1.intValue(), n2.intValue());
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("simple_instruction", 35, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 326: 
                {
                    Object RESULT = null;
                    int ileft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int iright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    String i = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    int nleft = ((Symbol)CUP$parser$stack.peek()).left;
                    int nright = ((Symbol)CUP$parser$stack.peek()).right;
                    Integer n = (Integer)((Symbol)CUP$parser$stack.peek()).value;
                    classFile.plant(i, n.intValue());
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("simple_instruction", 35, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 327: 
                {
                    Object RESULT = null;
                    int ileft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int iright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    String i = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    int nleft = ((Symbol)CUP$parser$stack.peek()).left;
                    int nright = ((Symbol)CUP$parser$stack.peek()).right;
                    Number n = (Number)((Symbol)CUP$parser$stack.peek()).value;
                    classFile.plant(i, n);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("simple_instruction", 35, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 328: 
                {
                    Object RESULT = null;
                    int ileft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int iright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    String i = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    int nleft = ((Symbol)CUP$parser$stack.peek()).left;
                    int nright = ((Symbol)CUP$parser$stack.peek()).right;
                    String n = (String)((Symbol)CUP$parser$stack.peek()).value;
                    classFile.plant(i, n);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("simple_instruction", 35, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 329: 
                {
                    Object RESULT = null;
                    int ileft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).left;
                    int iright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).right;
                    String i = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).value;
                    int nleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int nright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    String n = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    int n2left = ((Symbol)CUP$parser$stack.peek()).left;
                    int n2right = ((Symbol)CUP$parser$stack.peek()).right;
                    Integer n2 = (Integer)((Symbol)CUP$parser$stack.peek()).value;
                    classFile.plant(i, n, n2.intValue());
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("simple_instruction", 35, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 330: 
                {
                    Object RESULT = null;
                    int ileft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).left;
                    int iright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).right;
                    String i = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).value;
                    int n1left = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int n1right = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    String n1 = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    int n2left = ((Symbol)CUP$parser$stack.peek()).left;
                    int n2right = ((Symbol)CUP$parser$stack.peek()).right;
                    String n2 = (String)((Symbol)CUP$parser$stack.peek()).value;
                    classFile.plant(i, n1, n2);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("simple_instruction", 35, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 331: 
                {
                    Object RESULT = null;
                    int ileft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3)).left;
                    int iright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3)).right;
                    String i = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3)).value;
                    int n1left = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).left;
                    int n1right = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).right;
                    String n1 = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).value;
                    int n2left = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int n2right = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    String n2 = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    int n3left = ((Symbol)CUP$parser$stack.peek()).left;
                    int n3right = ((Symbol)CUP$parser$stack.peek()).right;
                    String n3 = (String)((Symbol)CUP$parser$stack.peek()).value;
                    classFile.plant(i, n1, n2, n3);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("simple_instruction", 35, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 332: 
                {
                    Object RESULT = null;
                    int ileft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int iright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    String i = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    int nleft = ((Symbol)CUP$parser$stack.peek()).left;
                    int nright = ((Symbol)CUP$parser$stack.peek()).right;
                    String n = (String)((Symbol)CUP$parser$stack.peek()).value;
                    classFile.plantString(i, n);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("simple_instruction", 35, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 333: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("complex_instruction", 11, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 334: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("complex_instruction", 11, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 335: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("lookup", 25, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 336: 
                {
                    Object RESULT = null;
                    classFile.newLookupswitch();
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("lookup_args", 26, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 337: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("lookup_list_t", 29, (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 338: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("lookup_list_t", 29, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 339: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("lookup_list", 30, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 340: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("lookup_list", 30, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 341: 
                {
                    Object RESULT = null;
                    int ileft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3)).left;
                    int iright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3)).right;
                    Integer i = (Integer)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3)).value;
                    int wleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int wright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    String w = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    classFile.addLookupswitch(i.intValue(), w);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("lookup_entry", 28, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 342: 
                {
                    Object RESULT = null;
                    int wleft = ((Symbol)CUP$parser$stack.peek()).left;
                    int wright = ((Symbol)CUP$parser$stack.peek()).right;
                    String w = (String)((Symbol)CUP$parser$stack.peek()).value;
                    classFile.endLookupswitch(w);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("lookup_default", 27, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 343: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("table", 41, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 344: 
                {
                    Object RESULT = null;
                    int lowleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int lowright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    Integer low = (Integer)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    classFile.newTableswitch(low.intValue());
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("table_args", 42, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 345: 
                {
                    Object RESULT = null;
                    int lowleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).left;
                    int lowright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).right;
                    Integer low = (Integer)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).value;
                    int highleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int highright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    Integer high = (Integer)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    classFile.newTableswitch(low.intValue(), high.intValue());
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("table_args", 42, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 346: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("table_list_t", 46, (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 347: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("table_list_t", 46, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 348: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("table_list", 47, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 349: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("table_list", 47, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 350: 
                {
                    Object RESULT = null;
                    int wleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int wright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    String w = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    classFile.addTableswitch(w);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("table_entry", 45, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 351: 
                {
                    Object RESULT = null;
                    int wleft = ((Symbol)CUP$parser$stack.peek()).left;
                    int wright = ((Symbol)CUP$parser$stack.peek()).right;
                    String w = (String)((Symbol)CUP$parser$stack.peek()).value;
                    classFile.endTableswitch(w);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("table_default", 44, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 352: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("class_attrs", 51, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 353: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("class_attrs", 51, (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 354: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("class_attr_list", 52, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 355: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("class_attr_list", 52, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 356: 
                {
                    Object RESULT = null;
                    int wleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).left;
                    int wright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).right;
                    String w = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).value;
                    int vleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int vright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    String v = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    byte data[] = Base64.decode(v.toCharArray());
                    classFile.addGenericAttrToClass(new GenericAttr(w, data));
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("class_attr_spec", 53, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 357: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("method_attrs", 55, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 358: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("method_attr_list", 56, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 359: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("method_attr_list", 56, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 360: 
                {
                    Object RESULT = null;
                    int wleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).left;
                    int wright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).right;
                    String w = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).value;
                    int vleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int vright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    String v = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    byte data[] = Base64.decode(v.toCharArray());
                    classFile.addGenericAttrToMethod(w, data);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("method_attr_spec", 57, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 361: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("field_attrs", 59, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 362: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("field_attr_list", 60, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 363: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("field_attr_list", 60, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 364: 
                {
                    Object RESULT = null;
                    int wleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).left;
                    int wright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).right;
                    String w = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).value;
                    int vleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int vright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    String v = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    byte data[] = Base64.decode(v.toCharArray());
                    classFile.addGenericAttrToField(w, data);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("field_attr_spec", 61, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 365: 
                {
                    Object RESULT = null;
                    classFile.addInnerClassAttr();
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("inner_class_attr", 62, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 366: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("inner_class_attr", 62, (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 367: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("inner_class_attr_list", 63, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 368: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("inner_class_attr_list", 63, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 369: 
                {
                    Object RESULT = null;
                    int aleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 6)).left;
                    int aright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 6)).right;
                    String a = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 6)).value;
                    int bleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 5)).left;
                    int bright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 5)).right;
                    String b = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 5)).value;
                    int cleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 4)).left;
                    int cright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 4)).right;
                    String c = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 4)).value;
                    int dleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3)).left;
                    int dright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3)).right;
                    Short d = (Short)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3)).value;
                    classFile.addInnerClassSpec(a, b, c, (short)d.intValue());
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("inner_class_attr_spec", 64, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 7), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 370: 
                {
                    Object RESULT = null;
                    classFile.endInnerClassAttr();
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("end_inner_class_attr", 65, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 371: 
                {
                    Object RESULT = null;
                    classFile.addClassSynthAttr();
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("synth_attr", 66, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 372: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("synth_attr", 66, (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 373: 
                {
                    Object RESULT = null;
                    int cleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3)).left;
                    int cright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3)).right;
                    String c = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3)).value;
                    int mleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).left;
                    int mright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).right;
                    String m = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).value;
                    int sleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int sright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    String s = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    classFile.addEnclMethAttr(c, m, s);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("encl_meth_attr", 67, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 4), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 374: 
                {
                    Object RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("encl_meth_attr", 67, (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 375: 
                {
                    Object RESULT = null;
                    RESULT = "deprecated";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("deprecated_attr", 4, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 376: 
                {
                    Object RESULT = null;
                    RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("deprecated_attr", 4, (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 377: 
                {
                    Object RESULT = null;
                    int sigleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int sigright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    String sig = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    RESULT = sig;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("signature_attr", 5, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 378: 
                {
                    Object RESULT = null;
                    RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("signature_attr", 5, (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 379: 
                {
                    Object RESULT = null;
                    RESULT = "RuntimeVisible";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("visibility_type", 73, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 380: 
                {
                    Object RESULT = null;
                    RESULT = "RuntimeInvisible";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("visibility_type", 73, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 381: 
                {
                    Object RESULT = null;
                    RESULT = "RuntimeVisibleParameter";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("param_visibility_type", 84, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 382: 
                {
                    Object RESULT = null;
                    RESULT = "RuntimeInvisibleParameter";
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("param_visibility_type", 84, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 383: 
                {
                    Object RESULT = null;
                    int attrleft = ((Symbol)CUP$parser$stack.peek()).left;
                    int attrright = ((Symbol)CUP$parser$stack.peek()).right;
                    Object attr = ((Symbol)CUP$parser$stack.peek()).value;
                    RESULT = attr;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("annotation_attr_opt", 85, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 384: 
                {
                    Object RESULT = null;
                    RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("annotation_attr_opt", 85, (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 385: 
                {
                    Object RESULT = null;
                    int tvalleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 5)).left;
                    int tvalright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 5)).right;
                    Object tval = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 5)).value;
                    int listleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3)).left;
                    int listright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3)).right;
                    Object list = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3)).value;
                    RESULT = classFile.makeVisibilityAnnotation(tval, list);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("annotation_attr", 74, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 5), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 386: 
                {
                    Object RESULT = null;
                    int listleft = ((Symbol)CUP$parser$stack.peek()).left;
                    int listright = ((Symbol)CUP$parser$stack.peek()).right;
                    Object list = ((Symbol)CUP$parser$stack.peek()).value;
                    RESULT = list;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("annotation_list_opt", 86, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 387: 
                {
                    Object RESULT = null;
                    RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("annotation_list_opt", 86, (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 388: 
                {
                    Object RESULT = null;
                    int listleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int listright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    Object list = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    int elemleft = ((Symbol)CUP$parser$stack.peek()).left;
                    int elemright = ((Symbol)CUP$parser$stack.peek()).right;
                    Object elem = ((Symbol)CUP$parser$stack.peek()).value;
                    RESULT = classFile.mergeNewAnnotation(list, elem);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("annotation_list", 75, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 389: 
                {
                    Object RESULT = null;
                    int elemleft = ((Symbol)CUP$parser$stack.peek()).left;
                    int elemright = ((Symbol)CUP$parser$stack.peek()).right;
                    Object elem = ((Symbol)CUP$parser$stack.peek()).value;
                    RESULT = classFile.makeNewAnnotationList(elem);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("annotation_list", 75, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 390: 
                {
                    Object RESULT = null;
                    int annotation_typeleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 5)).left;
                    int annotation_typeright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 5)).right;
                    String annotation_type = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 5)).value;
                    int elemsleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3)).left;
                    int elemsright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3)).right;
                    Object elems = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3)).value;
                    RESULT = classFile.makeAnnotation(annotation_type, elems);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("annotation", 76, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 6), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 391: 
                {
                    Object RESULT = null;
                    int listleft = ((Symbol)CUP$parser$stack.peek()).left;
                    int listright = ((Symbol)CUP$parser$stack.peek()).right;
                    Object list = ((Symbol)CUP$parser$stack.peek()).value;
                    RESULT = list;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("elem_val_pair_list_opt", 87, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 392: 
                {
                    Object RESULT = null;
                    RESULT = null;
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("elem_val_pair_list_opt", 87, (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 393: 
                {
                    Object RESULT = null;
                    int listleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int listright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    Object list = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    int elemleft = ((Symbol)CUP$parser$stack.peek()).left;
                    int elemright = ((Symbol)CUP$parser$stack.peek()).right;
                    Object elem = ((Symbol)CUP$parser$stack.peek()).value;
                    RESULT = classFile.mergeNewElemValPair(list, elem);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("elem_val_pair_list", 77, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 394: 
                {
                    Object RESULT = null;
                    int elemleft = ((Symbol)CUP$parser$stack.peek()).left;
                    int elemright = ((Symbol)CUP$parser$stack.peek()).right;
                    Object elem = ((Symbol)CUP$parser$stack.peek()).value;
                    RESULT = classFile.makeNewElemValPairList(elem);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("elem_val_pair_list", 77, (Symbol)CUP$parser$stack.peek(), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 395: 
                {
                    Object RESULT = null;
                    int nameleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).left;
                    int nameright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).right;
                    String name = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).value;
                    int valleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int valright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    Integer val = (Integer)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    RESULT = classFile.makeConstantElem(name, 'I', val);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("elem_val_pair", 80, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 4), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 396: 
                {
                    Object RESULT = null;
                    int nameleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).left;
                    int nameright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).right;
                    String name = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).value;
                    int valleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int valright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    Integer val = (Integer)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    RESULT = classFile.makeConstantElem(name, 'S', val);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("elem_val_pair", 80, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 4), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 397: 
                {
                    Object RESULT = null;
                    int nameleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).left;
                    int nameright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).right;
                    String name = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).value;
                    int valleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int valright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    Integer val = (Integer)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    RESULT = classFile.makeConstantElem(name, 'B', val);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("elem_val_pair", 80, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 4), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 398: 
                {
                    Object RESULT = null;
                    int nameleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).left;
                    int nameright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).right;
                    String name = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).value;
                    int valleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int valright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    Integer val = (Integer)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    RESULT = classFile.makeConstantElem(name, 'C', val);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("elem_val_pair", 80, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 4), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 399: 
                {
                    Object RESULT = null;
                    int nameleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).left;
                    int nameright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).right;
                    String name = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).value;
                    int valleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int valright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    Integer val = (Integer)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    RESULT = classFile.makeConstantElem(name, 'Z', val);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("elem_val_pair", 80, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 4), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 400: 
                {
                    Object RESULT = null;
                    int nameleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).left;
                    int nameright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).right;
                    String name = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).value;
                    int valleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int valright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    Object val = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    RESULT = classFile.makeConstantElem(name, 'J', val);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("elem_val_pair", 80, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 4), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 401: 
                {
                    Object RESULT = null;
                    int nameleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).left;
                    int nameright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).right;
                    String name = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).value;
                    int valleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int valright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    Object val = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    RESULT = classFile.makeConstantElem(name, 'F', val);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("elem_val_pair", 80, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 4), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 402: 
                {
                    Object RESULT = null;
                    int nameleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).left;
                    int nameright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).right;
                    String name = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).value;
                    int valleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int valright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    Object val = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    RESULT = classFile.makeConstantElem(name, 'D', val);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("elem_val_pair", 80, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 4), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 403: 
                {
                    Object RESULT = null;
                    int nameleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).left;
                    int nameright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).right;
                    String name = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).value;
                    int valleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int valright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    String val = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    RESULT = classFile.makeConstantElem(name, 's', val);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("elem_val_pair", 80, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 4), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 404: 
                {
                    Object RESULT = null;
                    int nameleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3)).left;
                    int nameright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3)).right;
                    String name = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3)).value;
                    int tnameleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).left;
                    int tnameright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).right;
                    String tname = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).value;
                    int cnameleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int cnameright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    String cname = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    RESULT = classFile.makeEnumElem(name, 'e', tname, cname);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("elem_val_pair", 80, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 5), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 405: 
                {
                    Object RESULT = null;
                    int nameleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).left;
                    int nameright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).right;
                    String name = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 2)).value;
                    int descleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).left;
                    int descright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).right;
                    String desc = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 1)).value;
                    RESULT = classFile.makeClassElem(name, 'c', desc);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("elem_val_pair", 80, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 4), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 406: 
                {
                    Object RESULT = null;
                    int nameleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 5)).left;
                    int nameright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 5)).right;
                    String name = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 5)).value;
                    int listleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3)).left;
                    int listright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3)).right;
                    Object list = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3)).value;
                    RESULT = classFile.makeArrayElem(name, '[', list);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("elem_val_pair", 80, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 7), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }

                case 407: 
                {
                    Object RESULT = null;
                    int nameleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 5)).left;
                    int nameright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 5)).right;
                    String name = (String)((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 5)).value;
                    int attrleft = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3)).left;
                    int attrright = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3)).right;
                    Object attr = ((Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 3)).value;
                    RESULT = classFile.makeAnnotElem(name, '@', attr);
                    Symbol CUP$parser$result = parser.getSymbolFactory().newSymbol("elem_val_pair", 80, (Symbol)CUP$parser$stack.elementAt(CUP$parser$top - 7), (Symbol)CUP$parser$stack.peek(), RESULT);
                    return CUP$parser$result;
                }
                }
                throw new Exception((new StringBuilder()).append("Invalid action number ").append(CUP$parser$act_num).append("found in internal parse table").toString());
            }

            public final Symbol CUP$parser$do_action(int CUP$parser$act_num, lr_parser CUP$parser$parser, Stack CUP$parser$stack, int CUP$parser$top)
                throws Exception
            {
                switch(CUP$parser$act_num / 300)
                {
                case 0: // '\0'
                    return CUP$parser$do_action_part00000000(CUP$parser$act_num, CUP$parser$parser, CUP$parser$stack, CUP$parser$top);

                case 1: // '\001'
                    return CUP$parser$do_action_part00000001(CUP$parser$act_num, CUP$parser$parser, CUP$parser$stack, CUP$parser$top);
                }
                throw new Exception("Invalid action number found in internal parse table");
            }

            short access_val;
            public jasmin.Scanner scanner;
            public ClassFile classFile;
            private final parser parser;
            final parser this$0;

            CUP.parser.actions(parser parser)
            {
                this.this$0 = parser.this;
                super();
                this.parser = parser;
            }
        }

        action_obj = new CUP.parser.actions(this);
    }

    public Symbol do_action(int act_num, lr_parser parser, Stack stack, int top)
        throws Exception
    {
        return action_obj.do_action(act_num, parser, stack, top);
    }

    public int start_state()
    {
        return 0;
    }

    public int start_production()
    {
        return 1;
    }

    public int EOF_sym()
    {
        return 0;
    }

    public int error_sym()
    {
        return 1;
    }

    public void user_init()
        throws Exception
    {
        action_obj.scanner = scanner;
        action_obj.classFile = classFile;
    }

    public Symbol scan()
        throws Exception
    {
        return scanner.next_token();
    }

    public void report_error(String message, Object info)
    {
        classFile.report_error((new StringBuilder()).append("Warning - ").append(message).toString());
    }

    public void report_fatal_error(String message, Object info)
    {
        classFile.report_error((new StringBuilder()).append("Error - ").append(message).toString());
    }

    parser(ClassFile classFile, jasmin.Scanner scanner)
    {
        this.scanner = scanner;
        this.classFile = classFile;
    }

    protected static final short _production_table[][] = getFromFile("tables.out/shortarray_0.obj");
    protected static final short _action_table[][] = getFromFile("tables.out/shortarray_1.obj");
    protected static final short _reduce_table[][] = getFromFile("tables.out/shortarray_2.obj");
    protected CUP.parser.actions action_obj;
    public jasmin.Scanner scanner;
    public ClassFile classFile;

}
