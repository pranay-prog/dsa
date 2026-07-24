
l=0
mid=0
r=len(nums)-1

while l<=r:
    if nums[mid]==0:
        nums[l],nums[mid]=nums[mid],nums[l]
        l=l+1
        mid=mid+1

    elif nums[mid]==1:
        mid=mid+1

    else:
        nums[mid],nums[r]=nums[r],nums[mid]
        r=r-1
        
