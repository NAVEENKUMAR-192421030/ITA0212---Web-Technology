function findNearestOdd(number) {
    // If number is already odd, return it
    if (Math.abs(number) % 2 === 1) {
        return number;
    }
    
    // For even numbers or decimals, find nearest odd
    const floor = Math.floor(number);
    const ceil = Math.ceil(number);
    
    // Check floor and ceil for odd numbers
    // Return the nearest odd number
}