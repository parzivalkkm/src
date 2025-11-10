// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeEncoder.java

package polyglot.util;

import java.io.*;
import polyglot.main.Report;
import polyglot.types.Type;
import polyglot.types.TypeSystem;

// Referenced classes of package polyglot.util:
//            TypeOutputStream, TypeInputStream, InternalCompilerError, Base64

public class TypeEncoder
{

    public TypeEncoder(TypeSystem ts)
    {
        this.ts = ts;
    }

    public String encode(Type t)
        throws IOException
    {
        if(Report.should_report("serialize", 1))
            Report.report(1, "Encoding type " + t);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new TypeOutputStream(baos, ts, t);
        oos.writeObject(t);
        oos.flush();
        oos.close();
        byte b[] = baos.toByteArray();
        if(Report.should_report("serialize", 2))
            Report.report(2, "Size of serialization (without zipping) is " + b.length + " bytes");
        String s = new String(Base64.encode(b));
        if(Report.should_report("serialize", 2))
            Report.report(2, "Size of serialization after conversion to string is " + s.length() + " characters");
        return s;
    }

    public Type decode(String s)
        throws InvalidClassException
    {
        byte b[] = Base64.decode(s.toCharArray());
        ObjectInputStream ois = new TypeInputStream(new ByteArrayInputStream(b), ts);
        return (Type)ois.readObject();
        InvalidClassException e;
        e;
        throw e;
        e;
        throw new InternalCompilerError("IOException thrown while decoding serialized type info: " + e.getMessage(), e);
        e;
        throw new InternalCompilerError("Unable to find one of the classes for the serialized type info: " + e.getMessage(), e);
    }

    protected TypeSystem ts;
    protected final boolean zip = false;
    protected final boolean base64 = true;
    protected final boolean test = false;
}
