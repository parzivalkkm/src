// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CollectedCallbacksSerializer.java

package soot.jimple.infoflow.android.callbacks.xml;

import com.esotericsoftware.kryo.*;
import com.esotericsoftware.kryo.io.Input;
import com.esotericsoftware.kryo.io.Output;
import java.io.*;
import java.util.HashMap;
import java.util.HashSet;
import soot.*;
import soot.jimple.infoflow.android.InfoflowAndroidConfiguration;
import soot.jimple.infoflow.android.callbacks.AndroidCallbackDefinition;
import soot.util.HashMultiMap;

// Referenced classes of package soot.jimple.infoflow.android.callbacks.xml:
//            CollectedCallbacks

public class CollectedCallbacksSerializer
{
    private static class AndroidCallbackDefinitionSerializer extends Serializer
    {

        public void write(Kryo kryo, Output output, AndroidCallbackDefinition object)
        {
            kryo.writeClassAndObject(output, object.getTargetMethod());
            kryo.writeClassAndObject(output, object.getParentMethod());
            kryo.writeClassAndObject(output, object.getCallbackType());
        }

        public AndroidCallbackDefinition read(Kryo kryo, Input input, Class type)
        {
            SootMethod targetMethod = (SootMethod)kryo.readClassAndObject(input);
            SootMethod parentMethod = (SootMethod)kryo.readClassAndObject(input);
            soot.jimple.infoflow.android.callbacks.AndroidCallbackDefinition.CallbackType callbackType = (soot.jimple.infoflow.android.callbacks.AndroidCallbackDefinition.CallbackType)kryo.readClassAndObject(input);
            return new AndroidCallbackDefinition(targetMethod, parentMethod, callbackType);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (AndroidCallbackDefinition)obj);
        }

        private AndroidCallbackDefinitionSerializer()
        {
        }

    }

    private static class SootClassSerializer extends Serializer
    {

        public void write(Kryo kryo, Output output, SootClass object)
        {
            output.writeString(object.getName());
        }

        public SootClass read(Kryo kryo, Input input, Class type)
        {
            String className = input.readString();
            return Scene.v().getSootClassUnsafe(className);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (SootClass)obj);
        }

        private SootClassSerializer()
        {
        }

    }

    private static class SootMethodSerializer extends Serializer
    {

        public void write(Kryo kryo, Output output, SootMethod object)
        {
            output.writeString(object.getSignature());
        }

        public SootMethod read(Kryo kryo, Input input, Class type)
        {
            String sig = input.readString();
            return Scene.v().grabMethod(sig);
        }

        public volatile Object read(Kryo kryo, Input input, Class class1)
        {
            return read(kryo, input, class1);
        }

        public volatile void write(Kryo kryo, Output output, Object obj)
        {
            write(kryo, output, (SootMethod)obj);
        }

        private SootMethodSerializer()
        {
        }

    }


    public CollectedCallbacksSerializer()
    {
    }

    public static void serialize(CollectedCallbacks callbacks, soot.jimple.infoflow.android.InfoflowAndroidConfiguration.CallbackConfiguration config)
        throws IOException
    {
        Kryo kryo;
        Output output;
        Throwable throwable;
        kryo = initializeKryo();
        output = new Output(new FileOutputStream(config.getCallbacksFile()));
        throwable = null;
        try
        {
            kryo.writeClassAndObject(output, callbacks);
        }
        catch(Throwable throwable2)
        {
            throwable = throwable2;
            throw throwable2;
        }
        if(output != null)
            if(throwable != null)
                try
                {
                    output.close();
                }
                catch(Throwable throwable1)
                {
                    throwable.addSuppressed(throwable1);
                }
            else
                output.close();
        break MISSING_BLOCK_LABEL_113;
        Exception exception;
        exception;
        if(output != null)
            if(throwable != null)
                try
                {
                    output.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                output.close();
        throw exception;
    }

    public static CollectedCallbacks deserialize(File callbackFile)
        throws KryoException, FileNotFoundException
    {
        Kryo kryo;
        Input input;
        Throwable throwable;
        kryo = initializeKryo();
        input = new Input(new FileInputStream(callbackFile));
        throwable = null;
        CollectedCallbacks collectedcallbacks;
        try
        {
            collectedcallbacks = (CollectedCallbacks)kryo.readClassAndObject(input);
        }
        catch(Throwable throwable1)
        {
            throwable = throwable1;
            throw throwable1;
        }
        if(input != null)
            if(throwable != null)
                try
                {
                    input.close();
                }
                catch(Throwable throwable2)
                {
                    throwable.addSuppressed(throwable2);
                }
            else
                input.close();
        return collectedcallbacks;
        Exception exception;
        exception;
        if(input != null)
            if(throwable != null)
                try
                {
                    input.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                input.close();
        throw exception;
    }

    public static CollectedCallbacks deserialize(soot.jimple.infoflow.android.InfoflowAndroidConfiguration.CallbackConfiguration config)
        throws KryoException, FileNotFoundException
    {
        return deserialize(new File(config.getCallbacksFile()));
    }

    protected static Kryo initializeKryo()
    {
        Kryo kryo = new Kryo();
        kryo.register(soot/jimple/infoflow/android/callbacks/xml/CollectedCallbacks);
        kryo.register(soot/jimple/infoflow/android/callbacks/AndroidCallbackDefinition, new AndroidCallbackDefinitionSerializer());
        kryo.register(soot/jimple/infoflow/android/callbacks/AndroidCallbackDefinition$CallbackType);
        kryo.register(soot/util/HashMultiMap);
        kryo.register(java/util/HashMap);
        kryo.register(java/util/HashSet);
        kryo.register(soot/SootMethod, new SootMethodSerializer());
        kryo.register(soot/SootClass, new SootClassSerializer());
        return kryo;
    }
}
