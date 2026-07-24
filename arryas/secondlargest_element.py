largest=float("-inf")
second_largest=float("-inf")

arr=[6,6,6,6,6,4]

for nums in arr:
    if nums>largest:
        second_largest=largest
        largest=nums
        

    elif nums>second_largest and nums!=largest:
        second_largest=nums


print(second_largest)
