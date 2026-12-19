/**
 * @param {number[]} nums
 * @param {number} target
 * @return {number[]}
 */
var twoSum = function(nums, target) {
    let numbers = new Map();
    for(let i=0;i<nums.length;i++){
        numbers.set(nums[i],i)
    }
    for(let i=0;i<nums.length;i++){
        let diff = target - nums[i];
        if(numbers.has(diff) && numbers.get(diff)!==i){
            return [numbers.get(diff),i];
        }
        else{
            continue;
        }
    }
};