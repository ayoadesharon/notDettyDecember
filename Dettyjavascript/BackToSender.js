const prompt= require("prompt-sync")();
let delivery=Number(prompt("Enter delivery: "));

if (delivery<50){
let  total=delivery * 160  + 5000;
console.log(total);
}

else if ( delivery>= 50 && delivery <= 59){
let  total=delivery * 200  + 5000;
console.log(total);
}

else if ( delivery>= 60 && delivery <= 69){
let  total=delivery * 250  + 5000;
console.log(total);
}


else if ( delivery>=70 && delivery <=100){
let  total=delivery * 500 + 5000;
console.log(total);
}

else {
console.log("invalid");
}
