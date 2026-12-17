const prompt = require("prompt-sync")();
console.log(" ___Welcome to Sharon Airline___ ");

let number1=Number(prompt(1 +": Please type 1 for First class   "));
let number2=Number(prompt(2 +": Please type 2 for Economy   "));

if ( number1 = 1){
console.log(" First class section ");
for (seat=1 ; seat <= 5; seat++){
let person = prompt("enter person for seat " + seat);
console.log(seat + person);
}
}

if( number2 = 2){
console.log(" Economy section ");
for (seat=6 ; seat <= 10; seat++){
let person = prompt("enter person for seat " + seat);
console.log(seat);
}
}
