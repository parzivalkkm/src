// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.xml.simpleparser;

import com.lowagie.text.Chunk;
import com.lowagie.text.Font;
import java.util.HashMap;

public class EntitiesToSymbol
{

    public EntitiesToSymbol()
    {
    }

    public static Chunk get(String s, Font font)
    {
        char c = getCorrespondingSymbol(s);
        if(c == 0)
        {
            try
            {
                return new Chunk(String.valueOf((char)Integer.parseInt(s)), font);
            }
            catch(Exception exception)
            {
                return new Chunk(s, font);
            }
        } else
        {
            Font font1 = new Font(3, font.getSize(), font.getStyle(), font.getColor());
            return new Chunk(String.valueOf(c), font1);
        }
    }

    public static char getCorrespondingSymbol(String s)
    {
        Character character = (Character)map.get(s);
        if(character == null)
            return '\0';
        else
            return character.charValue();
    }

    public static final HashMap map;

    static 
    {
        map = new HashMap();
        map.put("169", new Character('\343'));
        map.put("172", new Character('\330'));
        map.put("174", new Character('\322'));
        map.put("177", new Character('\261'));
        map.put("215", new Character('\264'));
        map.put("247", new Character('\270'));
        map.put("8230", new Character('\274'));
        map.put("8242", new Character('\242'));
        map.put("8243", new Character('\262'));
        map.put("8260", new Character('\244'));
        map.put("8364", new Character('\360'));
        map.put("8465", new Character('\301'));
        map.put("8472", new Character('\303'));
        map.put("8476", new Character('\302'));
        map.put("8482", new Character('\324'));
        map.put("8501", new Character('\300'));
        map.put("8592", new Character('\254'));
        map.put("8593", new Character('\255'));
        map.put("8594", new Character('\256'));
        map.put("8595", new Character('\257'));
        map.put("8596", new Character('\253'));
        map.put("8629", new Character('\277'));
        map.put("8656", new Character('\334'));
        map.put("8657", new Character('\335'));
        map.put("8658", new Character('\336'));
        map.put("8659", new Character('\337'));
        map.put("8660", new Character('\333'));
        map.put("8704", new Character('"'));
        map.put("8706", new Character('\266'));
        map.put("8707", new Character('$'));
        map.put("8709", new Character('\306'));
        map.put("8711", new Character('\321'));
        map.put("8712", new Character('\316'));
        map.put("8713", new Character('\317'));
        map.put("8717", new Character('\''));
        map.put("8719", new Character('\325'));
        map.put("8721", new Character('\345'));
        map.put("8722", new Character('-'));
        map.put("8727", new Character('*'));
        map.put("8729", new Character('\267'));
        map.put("8730", new Character('\326'));
        map.put("8733", new Character('\265'));
        map.put("8734", new Character('\245'));
        map.put("8736", new Character('\320'));
        map.put("8743", new Character('\331'));
        map.put("8744", new Character('\332'));
        map.put("8745", new Character('\307'));
        map.put("8746", new Character('\310'));
        map.put("8747", new Character('\362'));
        map.put("8756", new Character('\\'));
        map.put("8764", new Character('~'));
        map.put("8773", new Character('@'));
        map.put("8776", new Character('\273'));
        map.put("8800", new Character('\271'));
        map.put("8801", new Character('\272'));
        map.put("8804", new Character('\243'));
        map.put("8805", new Character('\263'));
        map.put("8834", new Character('\314'));
        map.put("8835", new Character('\311'));
        map.put("8836", new Character('\313'));
        map.put("8838", new Character('\315'));
        map.put("8839", new Character('\312'));
        map.put("8853", new Character('\305'));
        map.put("8855", new Character('\304'));
        map.put("8869", new Character('^'));
        map.put("8901", new Character('\327'));
        map.put("8992", new Character('\363'));
        map.put("8993", new Character('\365'));
        map.put("9001", new Character('\341'));
        map.put("9002", new Character('\361'));
        map.put("913", new Character('A'));
        map.put("914", new Character('B'));
        map.put("915", new Character('G'));
        map.put("916", new Character('D'));
        map.put("917", new Character('E'));
        map.put("918", new Character('Z'));
        map.put("919", new Character('H'));
        map.put("920", new Character('Q'));
        map.put("921", new Character('I'));
        map.put("922", new Character('K'));
        map.put("923", new Character('L'));
        map.put("924", new Character('M'));
        map.put("925", new Character('N'));
        map.put("926", new Character('X'));
        map.put("927", new Character('O'));
        map.put("928", new Character('P'));
        map.put("929", new Character('R'));
        map.put("931", new Character('S'));
        map.put("932", new Character('T'));
        map.put("933", new Character('U'));
        map.put("934", new Character('F'));
        map.put("935", new Character('C'));
        map.put("936", new Character('Y'));
        map.put("937", new Character('W'));
        map.put("945", new Character('a'));
        map.put("946", new Character('b'));
        map.put("947", new Character('g'));
        map.put("948", new Character('d'));
        map.put("949", new Character('e'));
        map.put("950", new Character('z'));
        map.put("951", new Character('h'));
        map.put("952", new Character('q'));
        map.put("953", new Character('i'));
        map.put("954", new Character('k'));
        map.put("955", new Character('l'));
        map.put("956", new Character('m'));
        map.put("957", new Character('n'));
        map.put("958", new Character('x'));
        map.put("959", new Character('o'));
        map.put("960", new Character('p'));
        map.put("961", new Character('r'));
        map.put("962", new Character('V'));
        map.put("963", new Character('s'));
        map.put("964", new Character('t'));
        map.put("965", new Character('u'));
        map.put("966", new Character('f'));
        map.put("967", new Character('c'));
        map.put("9674", new Character('\340'));
        map.put("968", new Character('y'));
        map.put("969", new Character('w'));
        map.put("977", new Character('J'));
        map.put("978", new Character('\241'));
        map.put("981", new Character('j'));
        map.put("982", new Character('v'));
        map.put("9824", new Character('\252'));
        map.put("9827", new Character('\247'));
        map.put("9829", new Character('\251'));
        map.put("9830", new Character('\250'));
        map.put("Alpha", new Character('A'));
        map.put("Beta", new Character('B'));
        map.put("Chi", new Character('C'));
        map.put("Delta", new Character('D'));
        map.put("Epsilon", new Character('E'));
        map.put("Eta", new Character('H'));
        map.put("Gamma", new Character('G'));
        map.put("Iota", new Character('I'));
        map.put("Kappa", new Character('K'));
        map.put("Lambda", new Character('L'));
        map.put("Mu", new Character('M'));
        map.put("Nu", new Character('N'));
        map.put("Omega", new Character('W'));
        map.put("Omicron", new Character('O'));
        map.put("Phi", new Character('F'));
        map.put("Pi", new Character('P'));
        map.put("Prime", new Character('\262'));
        map.put("Psi", new Character('Y'));
        map.put("Rho", new Character('R'));
        map.put("Sigma", new Character('S'));
        map.put("Tau", new Character('T'));
        map.put("Theta", new Character('Q'));
        map.put("Upsilon", new Character('U'));
        map.put("Xi", new Character('X'));
        map.put("Zeta", new Character('Z'));
        map.put("alefsym", new Character('\300'));
        map.put("alpha", new Character('a'));
        map.put("and", new Character('\331'));
        map.put("ang", new Character('\320'));
        map.put("asymp", new Character('\273'));
        map.put("beta", new Character('b'));
        map.put("cap", new Character('\307'));
        map.put("chi", new Character('c'));
        map.put("clubs", new Character('\247'));
        map.put("cong", new Character('@'));
        map.put("copy", new Character('\323'));
        map.put("crarr", new Character('\277'));
        map.put("cup", new Character('\310'));
        map.put("dArr", new Character('\337'));
        map.put("darr", new Character('\257'));
        map.put("delta", new Character('d'));
        map.put("diams", new Character('\250'));
        map.put("divide", new Character('\270'));
        map.put("empty", new Character('\306'));
        map.put("epsilon", new Character('e'));
        map.put("equiv", new Character('\272'));
        map.put("eta", new Character('h'));
        map.put("euro", new Character('\360'));
        map.put("exist", new Character('$'));
        map.put("forall", new Character('"'));
        map.put("frasl", new Character('\244'));
        map.put("gamma", new Character('g'));
        map.put("ge", new Character('\263'));
        map.put("hArr", new Character('\333'));
        map.put("harr", new Character('\253'));
        map.put("hearts", new Character('\251'));
        map.put("hellip", new Character('\274'));
        map.put("horizontal arrow extender", new Character('\276'));
        map.put("image", new Character('\301'));
        map.put("infin", new Character('\245'));
        map.put("int", new Character('\362'));
        map.put("iota", new Character('i'));
        map.put("isin", new Character('\316'));
        map.put("kappa", new Character('k'));
        map.put("lArr", new Character('\334'));
        map.put("lambda", new Character('l'));
        map.put("lang", new Character('\341'));
        map.put("large brace extender", new Character('\357'));
        map.put("large integral extender", new Character('\364'));
        map.put("large left brace (bottom)", new Character('\356'));
        map.put("large left brace (middle)", new Character('\355'));
        map.put("large left brace (top)", new Character('\354'));
        map.put("large left bracket (bottom)", new Character('\353'));
        map.put("large left bracket (extender)", new Character('\352'));
        map.put("large left bracket (top)", new Character('\351'));
        map.put("large left parenthesis (bottom)", new Character('\350'));
        map.put("large left parenthesis (extender)", new Character('\347'));
        map.put("large left parenthesis (top)", new Character('\346'));
        map.put("large right brace (bottom)", new Character('\376'));
        map.put("large right brace (middle)", new Character('\375'));
        map.put("large right brace (top)", new Character('\374'));
        map.put("large right bracket (bottom)", new Character('\373'));
        map.put("large right bracket (extender)", new Character('\372'));
        map.put("large right bracket (top)", new Character('\371'));
        map.put("large right parenthesis (bottom)", new Character('\370'));
        map.put("large right parenthesis (extender)", new Character('\367'));
        map.put("large right parenthesis (top)", new Character('\366'));
        map.put("larr", new Character('\254'));
        map.put("le", new Character('\243'));
        map.put("lowast", new Character('*'));
        map.put("loz", new Character('\340'));
        map.put("minus", new Character('-'));
        map.put("mu", new Character('m'));
        map.put("nabla", new Character('\321'));
        map.put("ne", new Character('\271'));
        map.put("not", new Character('\330'));
        map.put("notin", new Character('\317'));
        map.put("nsub", new Character('\313'));
        map.put("nu", new Character('n'));
        map.put("omega", new Character('w'));
        map.put("omicron", new Character('o'));
        map.put("oplus", new Character('\305'));
        map.put("or", new Character('\332'));
        map.put("otimes", new Character('\304'));
        map.put("part", new Character('\266'));
        map.put("perp", new Character('^'));
        map.put("phi", new Character('f'));
        map.put("pi", new Character('p'));
        map.put("piv", new Character('v'));
        map.put("plusmn", new Character('\261'));
        map.put("prime", new Character('\242'));
        map.put("prod", new Character('\325'));
        map.put("prop", new Character('\265'));
        map.put("psi", new Character('y'));
        map.put("rArr", new Character('\336'));
        map.put("radic", new Character('\326'));
        map.put("radical extender", new Character('`'));
        map.put("rang", new Character('\361'));
        map.put("rarr", new Character('\256'));
        map.put("real", new Character('\302'));
        map.put("reg", new Character('\322'));
        map.put("rho", new Character('r'));
        map.put("sdot", new Character('\327'));
        map.put("sigma", new Character('s'));
        map.put("sigmaf", new Character('V'));
        map.put("sim", new Character('~'));
        map.put("spades", new Character('\252'));
        map.put("sub", new Character('\314'));
        map.put("sube", new Character('\315'));
        map.put("sum", new Character('\345'));
        map.put("sup", new Character('\311'));
        map.put("supe", new Character('\312'));
        map.put("tau", new Character('t'));
        map.put("there4", new Character('\\'));
        map.put("theta", new Character('q'));
        map.put("thetasym", new Character('J'));
        map.put("times", new Character('\264'));
        map.put("trade", new Character('\324'));
        map.put("uArr", new Character('\335'));
        map.put("uarr", new Character('\255'));
        map.put("upsih", new Character('\241'));
        map.put("upsilon", new Character('u'));
        map.put("vertical arrow extender", new Character('\275'));
        map.put("weierp", new Character('\303'));
        map.put("xi", new Character('x'));
        map.put("zeta", new Character('z'));
    }
}
