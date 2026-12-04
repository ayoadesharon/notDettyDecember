let number1=1;
let number2=1;

while(number1<=100){
  console.log(number1 + " ");
  let total = number1 + number2;
  number1=number2;
  number2=total;
}

