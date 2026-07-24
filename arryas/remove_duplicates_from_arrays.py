# if a array is sorted the first thing that needs to come in mind is of two pointers methods or any poitners 
# or if the array is sorted we can use binary search 

#Example 1:
#Input: nums = [1,1,2]
#Output: 2, nums = [1,2,_]
#Explanation: Your function should return k = 2, with the first two elements of nums being 1 and 2 respectively.
#It does not matter what you leave beyond the returned k (hence they are underscores).

nums=[1,2,2,4,5,5,6,]

left=1
for right in range(1,len(nums)):
    if nums[right]!=nums[right+1]:
        nums[left]=nums[right]
        left+=1

     return nums[left]

#leetcode26  

