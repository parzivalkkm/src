// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalNameStandardizer.java

package soot.jimple.toolkits.scalar;

import java.util.*;
import soot.*;
import soot.util.Chain;

public class LocalNameStandardizer extends BodyTransformer
{

    public LocalNameStandardizer(soot.Singletons.Global g)
    {
    }

    public static LocalNameStandardizer v()
    {
        return G.v().soot_jimple_toolkits_scalar_LocalNameStandardizer();
    }

    private static int digits(int n)
    {
        int len = String.valueOf(n).length();
        return n >= 0 ? len : len - 1;
    }

    private static String genName(String prefix, String type, int n, int digits)
    {
        return String.format((new StringBuilder()).append("%s%s%0").append(digits).append("d").toString(), new Object[] {
            prefix, type, Integer.valueOf(n)
        });
    }

    protected void internalTransform(final Body body, String phaseName, Map options)
    {
        boolean sortLocals = PhaseOptions.getBoolean(options, "sort-locals");
        if(sortLocals)
        {
            Chain locals = body.getLocals();
            ArrayList sortedLocals = new ArrayList(locals);
            Collections.sort(sortedLocals, new Comparator() {

                public int compare(Local arg0, Local arg1)
                {
                    int ret = arg0.getType().toString().compareTo(arg1.getType().toString());
                    if(ret == 0)
                        ret = Integer.compare(getFirstOccurance(arg0), getFirstOccurance(arg1));
                    return ret;
                }

                private int getFirstOccurance(Local l)
                {
                    Integer cur = (Integer)firstOccuranceCache.get(l);
                    if(cur != null)
                        return cur.intValue();
                    int count = 0;
                    int first = -1;
                    Iterator iterator1 = defs.iterator();
                    do
                    {
                        if(!iterator1.hasNext())
                            break;
                        ValueBox vb = (ValueBox)iterator1.next();
                        Value v = vb.getValue();
                        if((v instanceof Local) && l.equals(v))
                        {
                            first = count;
                            break;
                        }
                        count++;
                    } while(true);
                    firstOccuranceCache.put(l, Integer.valueOf(first));
                    return first;
                }

                public volatile int compare(Object obj, Object obj1)
                {
                    return compare((Local)obj, (Local)obj1);
                }

                private Map firstOccuranceCache;
                private final List defs;
                final Body val$body;
                final LocalNameStandardizer this$0;

            
            {
                this.this$0 = LocalNameStandardizer.this;
                body = body1;
                super();
                firstOccuranceCache = new HashMap();
                defs = body.getDefBoxes();
            }
            }
);
            locals.clear();
            locals.addAll(sortedLocals);
        }
        if(!PhaseOptions.getBoolean(options, "only-stack-locals"))
        {
            BooleanType booleanType = BooleanType.v();
            ByteType byteType = ByteType.v();
            ShortType shortType = ShortType.v();
            CharType charType = CharType.v();
            IntType intType = IntType.v();
            LongType longType = LongType.v();
            DoubleType doubleType = DoubleType.v();
            FloatType floatType = FloatType.v();
            ErroneousType erroneousType = ErroneousType.v();
            UnknownType unknownType = UnknownType.v();
            StmtAddressType stmtAddressType = StmtAddressType.v();
            NullType nullType = NullType.v();
            Chain locals = body.getLocals();
            int maxDigits = sortLocals ? digits(locals.size()) : 1;
            int objectCount = 0;
            int intCount = 0;
            int longCount = 0;
            int floatCount = 0;
            int doubleCount = 0;
            int addressCount = 0;
            int errorCount = 0;
            int nullCount = 0;
            for(Iterator iterator = locals.iterator(); iterator.hasNext();)
            {
                Local l = (Local)iterator.next();
                String prefix = l.getName().startsWith("$") ? "$" : "";
                Type type = l.getType();
                if(booleanType.equals(type))
                    l.setName(genName(prefix, "z", intCount++, maxDigits));
                else
                if(byteType.equals(type))
                    l.setName(genName(prefix, "b", longCount++, maxDigits));
                else
                if(shortType.equals(type))
                    l.setName(genName(prefix, "s", longCount++, maxDigits));
                else
                if(charType.equals(type))
                    l.setName(genName(prefix, "c", longCount++, maxDigits));
                else
                if(intType.equals(type))
                    l.setName(genName(prefix, "i", longCount++, maxDigits));
                else
                if(longType.equals(type))
                    l.setName(genName(prefix, "l", longCount++, maxDigits));
                else
                if(doubleType.equals(type))
                    l.setName(genName(prefix, "d", doubleCount++, maxDigits));
                else
                if(floatType.equals(type))
                    l.setName(genName(prefix, "f", floatCount++, maxDigits));
                else
                if(stmtAddressType.equals(type))
                    l.setName(genName(prefix, "a", addressCount++, maxDigits));
                else
                if(erroneousType.equals(type) || unknownType.equals(type))
                    l.setName(genName(prefix, "e", errorCount++, maxDigits));
                else
                if(nullType.equals(type))
                    l.setName(genName(prefix, "n", nullCount++, maxDigits));
                else
                    l.setName(genName(prefix, "r", objectCount++, maxDigits));
            }

        }
    }
}
