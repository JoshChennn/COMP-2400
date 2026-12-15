'use strict';

function csvSum(selector, csv, error) {
  const tokens = csv.split(",");
  let sum = 0;

  for (const token of tokens) {
    const value = parseInt(token);
    if (isNaN(value)) {
      error(token);
    } else {
      if (selector(value)) {
        sum += value;
      }
    }
  }
  
  return sum;
}

function main() {
  // select all, only positive, or only negative values to sum
  // (return true or false)
  const selectAll = () => { return true };
  const selectPos = value => { if (value >= 0) { return true } else { return false }};
  const selectNeg = value => { if (value < 0) { return true } else { return false }};

//   // print out a message
  const errorPrint = token => { console.log("invalid value " + token)}; //lamda
  
//   // count the number of errors
  let countedErrors = 0;
  const errorCount = () => { countedErrors += 1 }; //lambda
  
  console.log("Case 1:");
  console.log(csvSum(selectAll, "100,2,-45834,13,7189,-22,0", errorPrint));
  console.log(csvSum(selectPos, "100,2,-45834,13,7189,-22,0", errorPrint));
  console.log(csvSum(selectNeg, "100,2,-45834,13,7189,-22,0", errorPrint));

  console.log("\nCase 2:");
  console.log(csvSum(selectAll, "1,-2,3,-4,5,-6,7,-8,9,-10", errorPrint));
  console.log(csvSum(selectPos, "1,-2,3,-4,5,-6,7,-8,9,-10", errorPrint));
  console.log(csvSum(selectNeg, "1,-2,3,-4,5,-6,7,-8,9,-10", errorCount));

  console.log("\nCase 3:");
  console.log(csvSum(selectAll, "a,999,0", errorPrint));
  console.log(csvSum(selectPos, "a,999,0", errorCount));
  console.log(csvSum(selectNeg, "a,999,0", errorPrint));

  console.log("\nCase 4:");
  console.log(csvSum(selectAll, "a,xyz,b", errorCount));
  console.log(csvSum(selectPos, "a,xyz,b", errorPrint));
  console.log(csvSum(selectNeg, "a,xyz,b", errorCount));
  
  console.log("\nCounted errors: " + countedErrors);
}

main();