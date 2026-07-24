

#we create a hashmap and store the values of the index 

seen={}

for i in range(len(nums)):
    difference=target-nums[i]

    if difference is seen:
        return[seen[difference],i]