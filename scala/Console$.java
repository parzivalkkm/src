// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Console.scala

package scala;

import java.io.*;
import java.text.MessageFormat;
import scala.collection.IterableLike;
import scala.collection.Seq;
import scala.collection.TraversableLike;
import scala.collection.immutable.List;
import scala.collection.immutable.Nil$;
import scala.collection.immutable.StringLike;
import scala.collection.immutable.StringOps;
import scala.runtime.BoxesRunTime;
import scala.util.DynamicVariable;

// Referenced classes of package scala:
//            Predef$, Tuple2, Tuple3, Function0

public final class Console$
{

    public final String BLACK()
    {
        return "\033[30m";
    }

    public final String RED()
    {
        return "\033[31m";
    }

    public final String GREEN()
    {
        return "\033[32m";
    }

    public final String YELLOW()
    {
        return "\033[33m";
    }

    public final String BLUE()
    {
        return "\033[34m";
    }

    public final String MAGENTA()
    {
        return "\033[35m";
    }

    public final String CYAN()
    {
        return "\033[36m";
    }

    public final String WHITE()
    {
        return "\033[37m";
    }

    public final String BLACK_B()
    {
        return "\033[40m";
    }

    public final String RED_B()
    {
        return "\033[41m";
    }

    public final String GREEN_B()
    {
        return "\033[42m";
    }

    public final String YELLOW_B()
    {
        return "\033[43m";
    }

    public final String BLUE_B()
    {
        return "\033[44m";
    }

    public final String MAGENTA_B()
    {
        return "\033[45m";
    }

    public final String CYAN_B()
    {
        return "\033[46m";
    }

    public final String WHITE_B()
    {
        return "\033[47m";
    }

    public final String RESET()
    {
        return "\033[0m";
    }

    public final String BOLD()
    {
        return "\033[1m";
    }

    public final String UNDERLINED()
    {
        return "\033[4m";
    }

    public final String BLINK()
    {
        return "\033[5m";
    }

    public final String REVERSED()
    {
        return "\033[7m";
    }

    public final String INVISIBLE()
    {
        return "\033[8m";
    }

    private DynamicVariable outVar()
    {
        return outVar;
    }

    private DynamicVariable errVar()
    {
        return errVar;
    }

    private DynamicVariable inVar()
    {
        return inVar;
    }

    public PrintStream out()
    {
        return (PrintStream)outVar().value();
    }

    public PrintStream err()
    {
        return (PrintStream)errVar().value();
    }

    public BufferedReader in()
    {
        return (BufferedReader)inVar().value();
    }

    public void setOut(PrintStream out)
    {
        outVar().value_$eq(out);
    }

    public Object withOut(PrintStream out, Function0 thunk)
    {
        return outVar().withValue(out, thunk);
    }

    public void setOut(OutputStream out)
    {
        setOut(new PrintStream(out));
    }

    public Object withOut(OutputStream out, Function0 thunk)
    {
        PrintStream printstream = new PrintStream(out);
        return outVar().withValue(printstream, thunk);
    }

    public void setErr(PrintStream err)
    {
        errVar().value_$eq(err);
    }

    public Object withErr(PrintStream err, Function0 thunk)
    {
        return errVar().withValue(err, thunk);
    }

    public void setErr(OutputStream err)
    {
        setErr(new PrintStream(err));
    }

    public Object withErr(OutputStream err, Function0 thunk)
    {
        PrintStream printstream = new PrintStream(err);
        return errVar().withValue(printstream, thunk);
    }

    public void setIn(Reader reader)
    {
        inVar().value_$eq(new BufferedReader(reader));
    }

    public Object withIn(Reader reader, Function0 thunk)
    {
        return inVar().withValue(new BufferedReader(reader), thunk);
    }

    public void setIn(InputStream in)
    {
        setIn(((Reader) (new InputStreamReader(in))));
    }

    public Object withIn(InputStream in, Function0 thunk)
    {
        InputStreamReader inputstreamreader = new InputStreamReader(in);
        return inVar().withValue(new BufferedReader(inputstreamreader), thunk);
    }

    public void print(Object obj)
    {
        out().print(obj != null ? obj.toString() : "null");
    }

    public void flush()
    {
        out().flush();
    }

    public void println()
    {
        out().println();
    }

    public void println(Object x)
    {
        out().println(x);
    }

    public void printf(String text, Seq args)
    {
        Predef$ predef$ = Predef$.MODULE$;
        out().print((new StringOps(text)).format(args));
    }

    public String readLine()
    {
        return in().readLine();
    }

    public String readLine(String text, Seq args)
    {
        printf(text, args);
        return readLine();
    }

    public boolean readBoolean()
    {
        String s1;
        String s = readLine();
        if(s == null)
            throw new EOFException("Console has reached end of input");
        s1 = s.toLowerCase();
        "true";
        if("true" != null)
            break MISSING_BLOCK_LABEL_38;
        JVM INSTR pop ;
        if(s1 != null)
            break MISSING_BLOCK_LABEL_50;
        break MISSING_BLOCK_LABEL_45;
        s1;
        equals();
        JVM INSTR ifeq 50;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_45;
_L2:
        break MISSING_BLOCK_LABEL_50;
        boolean flag;
        flag = true;
        break MISSING_BLOCK_LABEL_130;
        "t";
        if("t" != null)
            break MISSING_BLOCK_LABEL_64;
        JVM INSTR pop ;
        if(s1 != null)
            break MISSING_BLOCK_LABEL_76;
        break MISSING_BLOCK_LABEL_71;
        s1;
        equals();
        JVM INSTR ifeq 76;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_71;
_L4:
        break MISSING_BLOCK_LABEL_76;
        flag = true;
        break MISSING_BLOCK_LABEL_130;
        "yes";
        if("yes" != null)
            break MISSING_BLOCK_LABEL_90;
        JVM INSTR pop ;
        if(s1 != null)
            break MISSING_BLOCK_LABEL_102;
        break MISSING_BLOCK_LABEL_97;
        s1;
        equals();
        JVM INSTR ifeq 102;
           goto _L5 _L6
_L5:
        break MISSING_BLOCK_LABEL_97;
_L6:
        break MISSING_BLOCK_LABEL_102;
        flag = true;
        break MISSING_BLOCK_LABEL_130;
        "y";
        if("y" != null)
            break MISSING_BLOCK_LABEL_116;
        JVM INSTR pop ;
        if(s1 != null)
            break MISSING_BLOCK_LABEL_128;
        break MISSING_BLOCK_LABEL_123;
        s1;
        equals();
        JVM INSTR ifeq 128;
           goto _L7 _L8
_L7:
        break MISSING_BLOCK_LABEL_123;
_L8:
        break MISSING_BLOCK_LABEL_128;
        flag = true;
        break MISSING_BLOCK_LABEL_130;
        flag = false;
        return flag;
    }

    public byte readByte()
    {
        String s = readLine();
        if(s == null)
        {
            throw new EOFException("Console has reached end of input");
        } else
        {
            Predef$ predef$ = Predef$.MODULE$;
            return (new StringOps(s)).toByte();
        }
    }

    public short readShort()
    {
        String s = readLine();
        if(s == null)
        {
            throw new EOFException("Console has reached end of input");
        } else
        {
            Predef$ predef$ = Predef$.MODULE$;
            return (new StringOps(s)).toShort();
        }
    }

    public char readChar()
    {
        String s = readLine();
        if(s == null)
            throw new EOFException("Console has reached end of input");
        else
            return s.charAt(0);
    }

    public int readInt()
    {
        String s = readLine();
        if(s == null)
        {
            throw new EOFException("Console has reached end of input");
        } else
        {
            Predef$ predef$ = Predef$.MODULE$;
            return (new StringOps(s)).toInt();
        }
    }

    public long readLong()
    {
        String s = readLine();
        if(s == null)
        {
            throw new EOFException("Console has reached end of input");
        } else
        {
            Predef$ predef$ = Predef$.MODULE$;
            return (new StringOps(s)).toLong();
        }
    }

    public float readFloat()
    {
        String s = readLine();
        if(s == null)
        {
            throw new EOFException("Console has reached end of input");
        } else
        {
            Predef$ predef$ = Predef$.MODULE$;
            return (new StringOps(s)).toFloat();
        }
    }

    public double readDouble()
    {
        String s = readLine();
        if(s == null)
        {
            throw new EOFException("Console has reached end of input");
        } else
        {
            Predef$ predef$ = Predef$.MODULE$;
            return (new StringOps(s)).toDouble();
        }
    }

    public List readf(String format)
    {
        String s = readLine();
        if(s == null)
            throw new EOFException("Console has reached end of input");
        else
            return textComponents((new MessageFormat(format)).parse(s));
    }

    public Object readf1(String format)
    {
        return readf(format).head();
    }

    public Tuple2 readf2(String format)
    {
        List res = readf(format);
        return new Tuple2(res.head(), ((IterableLike)res.tail()).head());
    }

    public Tuple3 readf3(String format)
    {
        List res = readf(format);
        return new Tuple3(res.head(), ((IterableLike)res.tail()).head(), ((IterableLike)((TraversableLike)res.tail()).tail()).head());
    }

    private List textComponents(Object a[])
    {
        int i = a.length - 1;
        List res = Nil$.MODULE$;
        for(; i >= 0; i--)
        {
            Object obj = a[i];
            Object obj1;
            if(obj instanceof Boolean)
            {
                Boolean boolean1 = (Boolean)obj;
                obj1 = BoxesRunTime.boxToBoolean(boolean1.booleanValue());
            } else
            if(obj instanceof Byte)
            {
                Byte byte1 = (Byte)obj;
                obj1 = BoxesRunTime.boxToByte(byte1.byteValue());
            } else
            if(obj instanceof Short)
            {
                Short short1 = (Short)obj;
                obj1 = BoxesRunTime.boxToShort(short1.shortValue());
            } else
            if(obj instanceof Character)
            {
                Character character = (Character)obj;
                obj1 = BoxesRunTime.boxToCharacter(character.charValue());
            } else
            if(obj instanceof Integer)
            {
                Integer integer = (Integer)obj;
                obj1 = BoxesRunTime.boxToInteger(integer.intValue());
            } else
            if(obj instanceof Long)
            {
                Long long1 = (Long)obj;
                obj1 = BoxesRunTime.boxToLong(long1.longValue());
            } else
            if(obj instanceof Float)
            {
                Float float1 = (Float)obj;
                obj1 = BoxesRunTime.boxToFloat(float1.floatValue());
            } else
            if(obj instanceof Double)
            {
                Double double1 = (Double)obj;
                obj1 = BoxesRunTime.boxToDouble(double1.doubleValue());
            } else
            {
                obj1 = obj;
            }
            res = res.$colon$colon(obj1);
        }

        return res;
    }

    private Console$()
    {
        outVar = new DynamicVariable(System.out);
        errVar = new DynamicVariable(System.err);
        inVar = new DynamicVariable(new BufferedReader(new InputStreamReader(System.in)));
    }

    public static final Console$ MODULE$ = this;
    private final String BLACK;
    private final String RED;
    private final String GREEN;
    private final String YELLOW;
    private final String BLUE;
    private final String MAGENTA;
    private final String CYAN;
    private final String WHITE;
    private final String BLACK_B;
    private final String RED_B;
    private final String GREEN_B;
    private final String YELLOW_B;
    private final String BLUE_B;
    private final String MAGENTA_B;
    private final String CYAN_B;
    private final String WHITE_B;
    private final String RESET;
    private final String BOLD;
    private final String UNDERLINED;
    private final String BLINK;
    private final String REVERSED;
    private final String INVISIBLE;
    private final DynamicVariable outVar;
    private final DynamicVariable errVar;
    private final DynamicVariable inVar;

    static 
    {
        new Console$();
    }
}
