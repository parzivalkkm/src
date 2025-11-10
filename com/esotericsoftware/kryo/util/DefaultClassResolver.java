// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultClassResolver.java

package com.esotericsoftware.kryo.util;

import com.esotericsoftware.kryo.*;
import com.esotericsoftware.kryo.io.Input;
import com.esotericsoftware.kryo.io.Output;
import com.esotericsoftware.minlog.Log;

// Referenced classes of package com.esotericsoftware.kryo.util:
//            IntMap, IdentityMap, IdentityObjectIntMap, ObjectMap, 
//            Util

public class DefaultClassResolver
    implements ClassResolver
{

    public DefaultClassResolver()
    {
        memoizedClassId = -1;
    }

    public void setKryo(Kryo kryo)
    {
        this.kryo = kryo;
    }

    public Registration register(Registration registration)
    {
        memoizedClassId = -1;
        memoizedClass = null;
        if(registration == null)
            throw new IllegalArgumentException("registration cannot be null.");
        if(registration.getId() != -1)
        {
            if(Log.TRACE)
                Log.trace("kryo", (new StringBuilder()).append("Register class ID ").append(registration.getId()).append(": ").append(Util.className(registration.getType())).append(" (").append(registration.getSerializer().getClass().getName()).append(")").toString());
            idToRegistration.put(registration.getId(), registration);
        } else
        if(Log.TRACE)
            Log.trace("kryo", (new StringBuilder()).append("Register class name: ").append(Util.className(registration.getType())).append(" (").append(registration.getSerializer().getClass().getName()).append(")").toString());
        classToRegistration.put(registration.getType(), registration);
        Class wrapperClass = Util.getWrapperClass(registration.getType());
        if(wrapperClass != registration.getType())
            classToRegistration.put(wrapperClass, registration);
        return registration;
    }

    public Registration unregister(int classID)
    {
        Registration registration = (Registration)idToRegistration.remove(classID);
        if(registration != null)
        {
            classToRegistration.remove(registration.getType());
            memoizedClassId = -1;
            memoizedClass = null;
            Class wrapperClass = Util.getWrapperClass(registration.getType());
            if(wrapperClass != registration.getType())
                classToRegistration.remove(wrapperClass);
        }
        return registration;
    }

    public Registration registerImplicit(Class type)
    {
        return register(new Registration(type, kryo.getDefaultSerializer(type), -1));
    }

    public Registration getRegistration(Class type)
    {
        if(type == memoizedClass)
            return memoizedClassValue;
        Registration registration = (Registration)classToRegistration.get(type);
        if(registration != null)
        {
            memoizedClass = type;
            memoizedClassValue = registration;
        }
        return registration;
    }

    public Registration getRegistration(int classID)
    {
        return (Registration)idToRegistration.get(classID);
    }

    public Registration writeClass(Output output, Class type)
    {
        if(type == null)
        {
            if(Log.TRACE || Log.DEBUG && kryo.getDepth() == 1)
                Util.log("Write", null, output.position());
            output.writeByte((byte)0);
            return null;
        }
        Registration registration = kryo.getRegistration(type);
        if(registration.getId() == -1)
        {
            writeName(output, type, registration);
        } else
        {
            if(Log.TRACE)
                Log.trace("kryo", (new StringBuilder()).append("Write class ").append(registration.getId()).append(": ").append(Util.className(type)).append(Util.pos(output.position())).toString());
            output.writeVarInt(registration.getId() + 2, true);
        }
        return registration;
    }

    protected void writeName(Output output, Class type, Registration registration)
    {
        output.writeByte(1);
        int nameId;
        if(classToNameId != null)
        {
            nameId = classToNameId.get(type, -1);
            if(nameId != -1)
            {
                if(Log.TRACE)
                    Log.trace("kryo", (new StringBuilder()).append("Write class name reference ").append(nameId).append(": ").append(Util.className(type)).append(Util.pos(output.position())).toString());
                output.writeVarInt(nameId, true);
                return;
            }
        }
        if(Log.TRACE)
            Log.trace("kryo", (new StringBuilder()).append("Write class name: ").append(Util.className(type)).append(Util.pos(output.position())).toString());
        nameId = nextNameId++;
        if(classToNameId == null)
            classToNameId = new IdentityObjectIntMap();
        classToNameId.put(type, nameId);
        output.writeVarInt(nameId, true);
        if(registration.isTypeNameAscii())
            output.writeAscii(type.getName());
        else
            output.writeString(type.getName());
    }

    public Registration readClass(Input input)
    {
        int classID = input.readVarInt(true);
        switch(classID)
        {
        case 0: // '\0'
            if(Log.TRACE || Log.DEBUG && kryo.getDepth() == 1)
                Util.log("Read", null, input.position());
            return null;

        case 1: // '\001'
            return readName(input);
        }
        if(classID == memoizedClassId)
        {
            if(Log.TRACE)
                Log.trace("kryo", (new StringBuilder()).append("Read class ").append(classID - 2).append(": ").append(Util.className(memoizedClassIdValue.getType())).append(Util.pos(input.position())).toString());
            return memoizedClassIdValue;
        }
        Registration registration = (Registration)idToRegistration.get(classID - 2);
        if(registration == null)
            throw new KryoException((new StringBuilder()).append("Encountered unregistered class ID: ").append(classID - 2).toString());
        if(Log.TRACE)
            Log.trace("kryo", (new StringBuilder()).append("Read class ").append(classID - 2).append(": ").append(Util.className(registration.getType())).append(Util.pos(input.position())).toString());
        memoizedClassId = classID;
        memoizedClassIdValue = registration;
        return registration;
    }

    protected Registration readName(Input input)
    {
        int nameId = input.readVarInt(true);
        if(nameIdToClass == null)
            nameIdToClass = new IntMap();
        Class type = (Class)nameIdToClass.get(nameId);
        if(type == null)
        {
            String className = input.readString();
            type = getTypeByName(className);
            if(type == null)
            {
                try
                {
                    type = Class.forName(className, false, kryo.getClassLoader());
                }
                catch(ClassNotFoundException ex)
                {
                    try
                    {
                        type = Class.forName(className, false, com/esotericsoftware/kryo/Kryo.getClassLoader());
                    }
                    catch(ClassNotFoundException ex2)
                    {
                        throw new KryoException((new StringBuilder()).append("Unable to find class: ").append(className).toString(), ex);
                    }
                }
                if(nameToClass == null)
                    nameToClass = new ObjectMap();
                nameToClass.put(className, type);
            }
            nameIdToClass.put(nameId, type);
            if(Log.TRACE)
                Log.trace("kryo", (new StringBuilder()).append("Read class name: ").append(className).append(Util.pos(input.position())).toString());
        } else
        if(Log.TRACE)
            Log.trace("kryo", (new StringBuilder()).append("Read class name reference ").append(nameId).append(": ").append(Util.className(type)).append(Util.pos(input.position())).toString());
        return kryo.getRegistration(type);
    }

    protected Class getTypeByName(String className)
    {
        return nameToClass == null ? null : (Class)nameToClass.get(className);
    }

    public void reset()
    {
        if(!kryo.isRegistrationRequired())
        {
            if(classToNameId != null)
                classToNameId.clear(2048);
            if(nameIdToClass != null)
                nameIdToClass.clear();
            nextNameId = 0;
        }
    }

    public static final byte NAME = -1;
    protected Kryo kryo;
    protected final IntMap idToRegistration = new IntMap();
    protected final IdentityMap classToRegistration = new IdentityMap();
    protected IdentityObjectIntMap classToNameId;
    protected IntMap nameIdToClass;
    protected ObjectMap nameToClass;
    protected int nextNameId;
    private int memoizedClassId;
    private Registration memoizedClassIdValue;
    private Class memoizedClass;
    private Registration memoizedClassValue;
}
