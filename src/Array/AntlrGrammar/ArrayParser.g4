parser grammar ArrayParser;


options{tokenVocab = ArrayLexer;}

arr : arrDef+ EOF;

arrDef : Array OpenBraces arrBody CloseBraces;

arrBody : ArrINT (Comma ArrINT)*    #ArrayInteger
        | ArrSTR (Comma ArrSTR)*    #ArrayString
        ;