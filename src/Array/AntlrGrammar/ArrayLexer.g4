lexer grammar ArrayLexer;

Array : 'arr';
OpenBraces : '[' -> pushMode(ArrayMode);

mode ArrayMode;
Comma : ',';
CloseBraces : ']' -> popMode;

ArrINT : NUM+;
ArrSTR : String+;

WS : [ \t]+ -> skip;
NL : [\r\n]+ -> skip;


fragment NUM : [0-9];
fragment String : [a-zA-Z];