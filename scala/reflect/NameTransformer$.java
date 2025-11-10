// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NameTransformer.scala

package scala.reflect;

import scala.LowPriorityImplicits;
import scala.Predef$;
import scala.collection.MapLike;
import scala.collection.immutable.StringLike;
import scala.collection.immutable.StringOps;
import scala.collection.mutable.StringBuilder;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;
import scala.sys.package$;

// Referenced classes of package scala.reflect:
//            NameTransformer

public final class NameTransformer$
{

    public String MODULE_SUFFIX_STRING()
    {
        return MODULE_SUFFIX_STRING;
    }

    public String NAME_JOIN_STRING()
    {
        return NAME_JOIN_STRING;
    }

    public String MODULE_INSTANCE_NAME()
    {
        return MODULE_INSTANCE_NAME;
    }

    private int nops()
    {
        return nops;
    }

    private int ncodes()
    {
        return ncodes;
    }

    private String[] op2code()
    {
        return op2code;
    }

    private NameTransformer.OpCodes[] code2op()
    {
        return code2op;
    }

    private void enterOp(char op, String code)
    {
        op2code()[op] = code;
        int c = ((code.charAt(1) - 97) * 26 + code.charAt(2)) - 97;
        code2op()[c] = new NameTransformer.OpCodes(op, code, code2op()[c]);
    }

    public String encode(String name)
    {
        int len;
        int i;
        StringBuilder buf;
        buf = null;
        len = name.length();
        i = 0;
_L7:
        char c;
        if(i >= len)
            break; /* Loop/switch isn't completed */
        c = name.charAt(i);
        if(c >= nops() || op2code()[c] == null) goto _L2; else goto _L1
_L1:
        buf != null ? BoxedUnit.UNIT : (buf = new StringBuilder()).append(name.substring(0, i));
        buf.append(op2code()[c]);
          goto _L3
_L2:
        if(!Character.isJavaIdentifierPart(c)) goto _L5; else goto _L4
_L4:
        buf == null ? BoxedUnit.UNIT : buf.append(c);
          goto _L3
_L5:
        buf != null ? BoxedUnit.UNIT : (buf = new StringBuilder()).append(name.substring(0, i));
        Predef$ predef$ = Predef$.MODULE$;
        buf.append((new StringOps("$u%04X")).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            BoxesRunTime.boxToInteger(c)
        })))));
_L3:
        JVM INSTR pop ;
        i++;
        if(true) goto _L7; else goto _L6
_L6:
        return buf != null ? buf.toString() : name;
    }

    public String decode(String name0)
    {
        String name;
        StringBuilder buf;
        int len;
        int i;
        NameTransformer.OpCodes ops;
        boolean flag;
        char c1;
        name = name0.endsWith("<init>") ? (new StringBuilder()).append(name0.substring(0, name0.length() - "<init>".length())).append("this").toString() : name0;
        buf = null;
        len = name.length();
        i = 0;
_L4:
        if(i >= len)
            break; /* Loop/switch isn't completed */
        ops = null;
        flag = false;
        c1 = name.charAt(i);
        if(c1 == '$' && i + 2 < len)
        {
            char ch1 = name.charAt(i + 1);
            if('a' <= ch1 && ch1 <= 'z')
            {
                char ch2 = name.charAt(i + 2);
                if('a' <= ch2 && ch2 <= 'z')
                {
                    for(ops = code2op()[((ch1 - 97) * 26 + ch2) - 97]; ops != null && !name.startsWith(ops.code(), i); ops = ops.next());
                    if(ops != null)
                    {
                        buf != null ? BoxedUnit.UNIT : (buf = new StringBuilder()).append(name.substring(0, i));
                        buf.append(ops.op());
                        i += ops.code().length();
                    }
                } else
                if(len - i >= 6 && ch1 == 'u' && (Character.isDigit(ch2) || 'A' <= ch2 && ch2 <= 'F'))
                {
                    String hex = name.substring(i + 2, i + 6);
                    try
                    {
                        char str = (char)Integer.parseInt(hex, 16);
                        buf != null ? BoxedUnit.UNIT : (buf = new StringBuilder()).append(name.substring(0, i));
                        buf.append(str);
                        i += 6;
                        flag = true;
                    }
                    catch(NumberFormatException _ex) { }
                }
            }
        }
        if(true) goto _L2; else goto _L1
_L1:
        break; /* Loop/switch isn't completed */
_L2:
        if(ops == null && !flag)
        {
            buf == null ? BoxedUnit.UNIT : buf.append(c1);
            i++;
        }
        if(true) goto _L4; else goto _L3
_L3:
        return buf != null ? buf.toString() : name;
    }

    private NameTransformer$()
    {
        MODULE_SUFFIX_STRING = (String)package$.MODULE$.props().getOrElse("SCALA_MODULE_SUFFIX_STRING", new anonfun._cls1());
        NAME_JOIN_STRING = (String)package$.MODULE$.props().getOrElse("SCALA_NAME_JOIN_STRING", new anonfun._cls2());
        enterOp('~', "$tilde");
        enterOp('=', "$eq");
        enterOp('<', "$less");
        enterOp('>', "$greater");
        enterOp('!', "$bang");
        enterOp('#', "$hash");
        enterOp('%', "$percent");
        enterOp('^', "$up");
        enterOp('&', "$amp");
        enterOp('|', "$bar");
        enterOp('*', "$times");
        enterOp('/', "$div");
        enterOp('+', "$plus");
        enterOp('-', "$minus");
        enterOp(':', "$colon");
        enterOp('\\', "$bslash");
        enterOp('?', "$qmark");
        enterOp('@', "$at");
    }

    public static final NameTransformer$ MODULE$ = this;
    private final String MODULE_SUFFIX_STRING;
    private final String NAME_JOIN_STRING;
    private final String MODULE_INSTANCE_NAME = "MODULE$";
    private final int nops = 128;
    private final int ncodes = 676;
    private final String op2code[] = new String[nops()];
    private final NameTransformer.OpCodes code2op[] = new NameTransformer.OpCodes[ncodes()];

    static 
    {
        new NameTransformer$();
    }
}
