// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InputType.java

package soot.jimple.infoflow.android.axml.flags;

import java.util.Collection;

// Referenced classes of package soot.jimple.infoflow.android.axml.flags:
//            BitwiseFlagSystem

public class InputType
{

    public InputType()
    {
    }

    public static transient boolean isSet(int inputValue, Integer flag[])
    {
        return FLAG_SYSTEM.isSet(inputValue, flag);
    }

    public static Collection getFlags(int inputValue)
    {
        return FLAG_SYSTEM.getFlags(inputValue);
    }

    private static final BitwiseFlagSystem FLAG_SYSTEM;
    public static int textFilter;
    public static int textPostalAddress;
    public static int textWebEmailAddress;
    public static int textWebPassword;
    public static int textEmailSubject;
    public static int textLongMessage;
    public static int textPersonName;
    public static int textPhonetic;
    public static int textVisiblePassword;
    public static int textWebEditText;
    public static int date;
    public static int numberDecimal;
    public static int numberPassword;
    public static int numberSigned;
    public static int phone;
    public static int textAutoComplete;
    public static int textAutoCorrect;
    public static int textCapCharacters;
    public static int textCapWords;
    public static int textEmailAddress;
    public static int textCapSentences;
    public static int textImeMultiLine;
    public static int textMultiLine;
    public static int textNoSuggestions;
    public static int textPassword;
    public static int textShortMessage;
    public static int textUri;
    public static int time;
    public static int datetime;
    public static int number;
    public static int text;

    static 
    {
        FLAG_SYSTEM = new BitwiseFlagSystem();
        textFilter = 177;
        textPostalAddress = 113;
        textWebEmailAddress = 209;
        textWebPassword = 225;
        textEmailSubject = 49;
        textLongMessage = 81;
        textPersonName = 97;
        textPhonetic = 193;
        textVisiblePassword = 145;
        textWebEditText = 161;
        date = 20;
        numberDecimal = 8194;
        numberPassword = 225;
        numberSigned = 4098;
        phone = 3;
        textAutoComplete = 0x10001;
        textAutoCorrect = 32769;
        textCapCharacters = 4097;
        textCapWords = 8193;
        textEmailAddress = 33;
        textCapSentences = 16385;
        textImeMultiLine = 0x40001;
        textMultiLine = 0x20001;
        textNoSuggestions = 0x80001;
        textPassword = 129;
        textShortMessage = 65;
        textUri = 27;
        time = 36;
        datetime = 4;
        number = 2;
        text = 1;
        FLAG_SYSTEM.register(Integer.valueOf(textFilter), 177);
        FLAG_SYSTEM.register(Integer.valueOf(textPostalAddress), 113);
        FLAG_SYSTEM.register(Integer.valueOf(textWebEmailAddress), 209);
        FLAG_SYSTEM.register(Integer.valueOf(textWebPassword), 225);
        FLAG_SYSTEM.register(Integer.valueOf(textEmailSubject), 49);
        FLAG_SYSTEM.register(Integer.valueOf(textLongMessage), 81);
        FLAG_SYSTEM.register(Integer.valueOf(textPersonName), 97);
        FLAG_SYSTEM.register(Integer.valueOf(textPhonetic), 193);
        FLAG_SYSTEM.register(Integer.valueOf(textVisiblePassword), 145);
        FLAG_SYSTEM.register(Integer.valueOf(textWebEditText), 161);
        FLAG_SYSTEM.register(Integer.valueOf(date), 20);
        FLAG_SYSTEM.register(Integer.valueOf(numberDecimal), 8194);
        FLAG_SYSTEM.register(Integer.valueOf(numberPassword), 18);
        FLAG_SYSTEM.register(Integer.valueOf(numberSigned), 4098);
        FLAG_SYSTEM.register(Integer.valueOf(phone), 3);
        FLAG_SYSTEM.register(Integer.valueOf(textAutoComplete), 0x10001);
        FLAG_SYSTEM.register(Integer.valueOf(textAutoCorrect), 32769);
        FLAG_SYSTEM.register(Integer.valueOf(textCapCharacters), 4097);
        FLAG_SYSTEM.register(Integer.valueOf(textCapSentences), 16385);
        FLAG_SYSTEM.register(Integer.valueOf(textCapWords), 8193);
        FLAG_SYSTEM.register(Integer.valueOf(textEmailAddress), 33);
        FLAG_SYSTEM.register(Integer.valueOf(textImeMultiLine), 0x40001);
        FLAG_SYSTEM.register(Integer.valueOf(textMultiLine), 0x20001);
        FLAG_SYSTEM.register(Integer.valueOf(textNoSuggestions), 0x80001);
        FLAG_SYSTEM.register(Integer.valueOf(textPassword), 129);
        FLAG_SYSTEM.register(Integer.valueOf(textShortMessage), 65);
        FLAG_SYSTEM.register(Integer.valueOf(textUri), 17);
        FLAG_SYSTEM.register(Integer.valueOf(time), 36);
        FLAG_SYSTEM.register(Integer.valueOf(datetime), 4);
        FLAG_SYSTEM.register(Integer.valueOf(number), 2);
        FLAG_SYSTEM.register(Integer.valueOf(text), 1);
    }
}
