// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeDumper.java

package polyglot.util.typedump;

import java.io.IOException;
import java.lang.reflect.*;
import java.util.*;
import polyglot.types.Type;
import polyglot.types.TypeSystem;
import polyglot.util.CodeWriter;
import polyglot.util.TypeEncoder;

class TypeDumper
{

    TypeDumper(String rawName, Type t, String compilerVersion, Long timestamp)
    {
        theType = t;
        this.rawName = rawName;
        this.compilerVersion = compilerVersion;
        this.timestamp = new Date(timestamp.longValue());
    }

    public static TypeDumper load(String name, TypeSystem ts)
        throws ClassNotFoundException, NoSuchFieldException, IOException, SecurityException
    {
        Class c = Class.forName(name);
        Field jlcVersion;
        Field jlcTimestamp;
        String t;
        TypeEncoder te;
        jlcVersion = c.getDeclaredField("jlc$CompilerVersion");
        jlcTimestamp = c.getDeclaredField("jlc$SourceLastModified");
        Field jlcType = c.getDeclaredField("jlc$ClassType");
        t = (String)jlcType.get(null);
        te = new TypeEncoder(ts);
        return new TypeDumper(name, te.decode(t), (String)jlcVersion.get(null), (Long)jlcTimestamp.get(null));
        IllegalAccessException exn;
        exn;
        throw new SecurityException("illegal access: " + exn.getMessage());
    }

    public void dump(CodeWriter w)
    {
        Map cache = new HashMap();
        cache.put(theType, theType);
        w.write("Type " + rawName + " {");
        w.allowBreak(2);
        w.begin(0);
        w.write("Compiled with polyglot version " + compilerVersion + ".  ");
        w.allowBreak(0);
        w.write("Last modified: " + timestamp.toString() + ".  ");
        w.allowBreak(0);
        w.write(theType.toString());
        w.allowBreak(4);
        w.write("<" + theType.getClass().toString() + ">");
        w.allowBreak(0);
        dumpObject(w, theType, cache);
        w.allowBreak(0);
        w.end();
        w.allowBreak(0);
        w.write("}");
        w.newline(0);
    }

    protected void dumpObject(CodeWriter w, Object obj, Map cache)
    {
        w.write(" fields {");
        w.allowBreak(2);
        w.begin(0);
        try
        {
            Field declaredFields[] = obj.getClass().getDeclaredFields();
            AccessibleObject.setAccessible(declaredFields, true);
            for(int i = 0; i < declaredFields.length; i++)
            {
                if(Modifier.isStatic(declaredFields[i].getModifiers()))
                    continue;
                w.begin(4);
                w.write(declaredFields[i].getName() + ": ");
                w.allowBreak(0);
                try
                {
                    Object o = declaredFields[i].get(obj);
                    if(o != null)
                    {
                        Class rtType = o.getClass();
                        w.write("<" + rtType.toString() + ">:");
                        w.allowBreak(0);
                        w.write(o.toString());
                        w.allowBreak(4);
                        if(!(java.lang.Object.class).equals(rtType) && (!dontDump(rtType) && !rtType.isArray() && (!cache.containsKey(o) || cache.get(o) != o)))
                        {
                            cache.put(o, o);
                            dumpObject(w, o, cache);
                        }
                    } else
                    {
                        w.write("null");
                    }
                }
                catch(IllegalAccessException exn)
                {
                    w.write("##[" + exn.getMessage() + "]");
                }
                w.end();
                w.allowBreak(0);
            }

        }
        catch(SecurityException exn) { }
        finally
        {
            w.end();
            w.allowBreak(0);
            w.write("}");
        }
    }

    static boolean dontDump(Class c)
    {
        return dontExpand.contains(c);
    }

    static Set dontExpand;
    Type theType;
    String rawName;
    String compilerVersion;
    Date timestamp;

    static 
    {
        Object primitiveLike[] = {
            java.lang.Void.class, java.lang.Boolean.class, java.lang.Short.class, java.lang.Integer.class, java.lang.Long.class, java.lang.Float.class, java.lang.Double.class, java.lang.Class.class, java.lang.String.class
        };
        dontExpand = new HashSet(Arrays.asList(primitiveLike));
    }
}
