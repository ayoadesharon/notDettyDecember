const prompt= require("prompt-sync")();
let number=Number(prompt("Enter number : "));

let count=0;

for (let factor =1 ; factor <= number ; factor++){

if (number % factor == 0){
    count++;
}
}
if (count == 2){
    console.log("it is a prime number");
}
else{
    console.log("it is not a prime number");
}

