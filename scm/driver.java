// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   driver.java

package scm;

import jas.RuntimeConstants;
import java.io.*;
import java.util.Hashtable;

// Referenced classes of package scm:
//            Env, Define, Setvar, Lambda, 
//            Quote, Car, Cdr, Cons, 
//            Cond, NumP, StringP, Progn, 
//            Mapcar, Plus, Minus, Mult, 
//            Div, Or, LessP, MoreP, 
//            EqP, Selfrep, InsnProcedure, SchemeError, 
//            Cell, Obj, Symbol, AutoInit

class driver
    implements RuntimeConstants
{

    driver()
    {
    }

    public static void main(String argv[])
        throws Exception
    {
        StreamTokenizer inp;
        if(argv.length == 0)
            inp = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
        else
            inp = new StreamTokenizer(new BufferedReader(new InputStreamReader(new BufferedInputStream(new FileInputStream(argv[0])))));
        inp.resetSyntax();
        inp.wordChars(97, 122);
        inp.wordChars(65, 90);
        inp.wordChars(33, 33);
        inp.wordChars(63, 63);
        inp.wordChars(95, 95);
        inp.wordChars(160, 255);
        inp.whitespaceChars(0, 32);
        inp.quoteChar(34);
        inp.commentChar(59);
        inp.parseNumbers();
        inp.eolIsSignificant(false);
        Env global = new Env();
        global.definevar(Symbol.intern("define"), new Define());
        global.definevar(Symbol.intern("set!"), new Setvar());
        global.definevar(Symbol.intern("lambda"), new Lambda());
        global.definevar(Symbol.intern("quote"), new Quote());
        global.definevar(Symbol.intern("car"), new Car());
        global.definevar(Symbol.intern("cdr"), new Cdr());
        global.definevar(Symbol.intern("cons"), new Cons());
        global.definevar(Symbol.intern("cond"), new Cond());
        global.definevar(Symbol.intern("num?"), new NumP());
        global.definevar(Symbol.intern("string?"), new StringP());
        global.definevar(Symbol.intern("progn"), new Progn());
        global.definevar(Symbol.intern("mapcar"), new Mapcar());
        global.definevar(Symbol.intern("+"), new Plus());
        global.definevar(Symbol.intern("-"), new Minus());
        global.definevar(Symbol.intern("*"), new Mult());
        global.definevar(Symbol.intern("/"), new Div());
        global.definevar(Symbol.intern("|"), new Or());
        global.definevar(Symbol.intern("<"), new LessP());
        global.definevar(Symbol.intern(">"), new MoreP());
        global.definevar(Symbol.intern("eq?"), new EqP());
        global.definevar(Symbol.intern("acc-public"), new Selfrep(1.0D));
        global.definevar(Symbol.intern("acc-private"), new Selfrep(2D));
        global.definevar(Symbol.intern("acc-protected"), new Selfrep(4D));
        global.definevar(Symbol.intern("acc-static"), new Selfrep(8D));
        global.definevar(Symbol.intern("acc-final"), new Selfrep(16D));
        global.definevar(Symbol.intern("acc-synchronized"), new Selfrep(32D));
        global.definevar(Symbol.intern("acc-volatile"), new Selfrep(64D));
        global.definevar(Symbol.intern("acc-transient"), new Selfrep(128D));
        global.definevar(Symbol.intern("acc-native"), new Selfrep(256D));
        global.definevar(Symbol.intern("acc-interface"), new Selfrep(512D));
        global.definevar(Symbol.intern("acc-abstract"), new Selfrep(1024D));
        global.definevar(Symbol.intern("acc-strictfp"), new Selfrep(2048D));
        AutoInit.fillit(global);
        int opc_cnt = opcNames.length;
        int i = 0;
        do
        {
            if(i < opc_cnt)
            {
                switch(i)
                {
                default:
                    global.definevar(Symbol.intern(opcNames[i]), new InsnProcedure(i));
                    // fall through

                case 132: 
                case 170: 
                case 185: 
                case 197: 
                    i++;
                    break;
                }
                continue;
            }
            do
            {
                inp.nextToken();
                Obj c = readinp(inp);
                if(c != null)
                    c = c.eval(global);
                StreamTokenizer _tmp = inp;
            } while(inp.ttype != -1);
            break;
        } while(true);
    }

    static Obj readinp(StreamTokenizer inp)
        throws IOException
    {
        switch(inp.ttype)
        {
        case 40: // '('
            return readparen(inp);

        case 41: // ')'
            throw new SchemeError("Unexpected close paren");
        }
        return readtok(inp);
    }

    static Cell readparen(StreamTokenizer inp)
        throws IOException
    {
        inp.nextToken();
        if(inp.ttype == 41)
            return null;
        else
            return new Cell(readinp(inp), readparen(inp));
    }

    static Obj readtok(StreamTokenizer inp)
    {
        StreamTokenizer _tmp = inp;
        if(inp.ttype == -2)
            return new Selfrep(inp.nval);
        StreamTokenizer _tmp1 = inp;
        if(inp.ttype == -3)
            return Symbol.intern(inp.sval);
        StreamTokenizer _tmp2 = inp;
        if(inp.ttype == -1)
            return null;
        Obj ret;
        switch(inp.ttype)
        {
        case 34: // '"'
            ret = new Selfrep(inp.sval);
            break;

        case 42: // '*'
        case 43: // '+'
        case 45: // '-'
        case 47: // '/'
        case 60: // '<'
        case 62: // '>'
        case 124: // '|'
            ret = Symbol.intern(String.valueOf((char)inp.ttype));
            break;

        default:
            throw new SchemeError("Unexpected parse error");
        }
        return ret;
    }

    static Hashtable syms;
}
